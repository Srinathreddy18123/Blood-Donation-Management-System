const API_BASE = 'http://localhost:8080/api';

// Tab navigation
document.querySelectorAll('.tab-btn').forEach(btn => {
    btn.addEventListener('click', () => {
        document.querySelectorAll('.tab-btn').forEach(b => b.classList.remove('active'));
        document.querySelectorAll('.tab-content').forEach(c => c.classList.remove('active'));
        btn.classList.add('active');
        document.getElementById(btn.dataset.tab).classList.add('active');

        if (btn.dataset.tab === 'donors') loadDonors();
        if (btn.dataset.tab === 'inventory') loadInventory();
        if (btn.dataset.tab === 'donate') loadDonorsForSelect();
    });
});

// Show message
function showMessage(text, type = 'success') {
    const msg = document.getElementById('message');
    msg.textContent = text;
    msg.className = `message ${type}`;
    setTimeout(() => msg.classList.add('hidden'), 3000);
}

// Load all donors
async function loadDonors() {
    try {
        const res = await fetch(`${API_BASE}/donors`);
        const donors = await res.json();
        displayDonors(donors);
    } catch (err) {
        showMessage('Error loading donors', 'error');
    }
}

// Display donors
function displayDonors(donors) {
    const list = document.getElementById('donorsList');
    if (donors.length === 0) {
        list.innerHTML = '<p>No donors found.</p>';
        return;
    }
    list.innerHTML = donors.map(d => `
        <div class="card">
            <h3>${d.name}</h3>
            <p><strong>Email:</strong> ${d.email}</p>
            <p><strong>Phone:</strong> ${d.phone}</p>
            <p><strong>Blood Group:</strong> ${d.bloodGroup}</p>
            <p><strong>Last Donation:</strong> ${d.lastDonationDate || 'Never'}</p>
            <p class="${d.eligible ? 'eligible' : 'not-eligible'}">
                ${d.eligible ? 'Eligible to Donate' : 'Not Eligible'}
            </p>
            <button class="delete-btn" onclick="deleteDonor(${d.id})">Delete</button>
        </div>
    `).join('');
}

// Filter donors
document.getElementById('showAll').addEventListener('click', loadDonors);
document.getElementById('showEligible').addEventListener('click', async () => {
    try {
        const res = await fetch(`${API_BASE}/donors/eligible`);
        const donors = await res.json();
        displayDonors(donors);
    } catch (err) {
        showMessage('Error loading eligible donors', 'error');
    }
});
document.getElementById('filterBloodGroup').addEventListener('change', async (e) => {
    if (!e.target.value) {
        loadDonors();
        return;
    }
    try {
        const res = await fetch(`${API_BASE}/donors/blood-group/${e.target.value}`);
        const donors = await res.json();
        displayDonors(donors);
    } catch (err) {
        showMessage('Error filtering donors', 'error');
    }
});

// Register donor
document.getElementById('donorForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const donor = {
        name: document.getElementById('name').value,
        email: document.getElementById('email').value,
        phone: document.getElementById('phone').value,
        bloodGroup: document.getElementById('bloodGroup').value,
        dateOfBirth: document.getElementById('dateOfBirth').value,
        address: document.getElementById('address').value
    };
    try {
        const res = await fetch(`${API_BASE}/donors`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(donor)
        });
        if (res.ok) {
            showMessage('Donor registered successfully!');
            document.getElementById('donorForm').reset();
            document.querySelector('[data-tab="donors"]').click();
        }
    } catch (err) {
        showMessage('Error registering donor', 'error');
    }
});

// Load donors for select dropdown
async function loadDonorsForSelect() {
    try {
        const res = await fetch(`${API_BASE}/donors`);
        const donors = await res.json();
        const select = document.getElementById('donorSelect');
        select.innerHTML = '<option value="">Select Donor</option>' +
            donors.map(d => `<option value="${d.id}">${d.name} (${d.bloodGroup})</option>`).join('');
    } catch (err) {
        showMessage('Error loading donors', 'error');
    }
}

// Record donation
document.getElementById('donationForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const donorId = document.getElementById('donorSelect').value;
    if (!donorId) {
        showMessage('Please select a donor', 'error');
        return;
    }
    const donation = {
        donor: { id: donorId },
        unitsDonated: parseInt(document.getElementById('units').value),
        donationDate: document.getElementById('donationDate').value,
        notes: document.getElementById('notes').value
    };
    try {
        const res = await fetch(`${API_BASE}/donations`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(donation)
        });
        if (res.ok) {
            showMessage('Donation recorded successfully!');
            document.getElementById('donationForm').reset();
            document.getElementById('donationDate').value = new Date().toISOString().split('T')[0];
        }
    } catch (err) {
        showMessage('Error recording donation', 'error');
    }
});

// Load inventory
async function loadInventory() {
    const bloodGroups = ['A+', 'A-', 'B+', 'B-', 'AB+', 'AB-', 'O+', 'O-'];
    const list = document.getElementById('inventoryList');
    list.innerHTML = '';

    for (const bg of bloodGroups) {
        try {
            const res = await fetch(`${API_BASE}/blood-bank/${bg}/units`);
            const units = await res.json();
            const status = units < 5 ? 'low' : units < 10 ? 'medium' : 'good';
            list.innerHTML += `
                <div class="inventory-card ${status}">
                    <h3>${bg}</h3>
                    <div class="units">${units}</div>
                    <p>Units Available</p>
                </div>
            `;
        } catch (err) {
            console.error(`Error loading ${bg} inventory`);
        }
    }
}

// Delete donor
async function deleteDonor(id) {
    if (!confirm('Are you sure you want to delete this donor?')) return;
    try {
        const res = await fetch(`${API_BASE}/donors/${id}`, { method: 'DELETE' });
        if (res.ok) {
            showMessage('Donor deleted successfully!');
            loadDonors();
        }
    } catch (err) {
        showMessage('Error deleting donor', 'error');
    }
}

// Initialize
document.getElementById('donationDate').value = new Date().toISOString().split('T')[0];
loadDonors();
