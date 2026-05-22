# Blood Donation and Management System

A full-stack web application for managing blood donors, donations, and blood bank inventory built with Spring Boot, JavaScript, and MySQL.

## Features

- **Donor Management**: Register new donors, view all donors, check eligibility
- **Donation Tracking**: Record blood donations and track donation history
- **Blood Bank Inventory**: Real-time tracking of blood units by blood group
- **Eligibility Check**: Automatically checks if donors are eligible (3-month gap)

## Technologies Used

### Backend
- Spring Boot 3.1.5
- Spring Data JPA
- MySQL Database
- Java 17

### Frontend
- HTML5, CSS3, JavaScript (Vanilla)
- Responsive design

## Prerequisites

- Java 17 or higher
- Maven
- MySQL Server 8.0+
- Node.js (optional, for development)

## Setup Instructions

### 1. Database Setup

Create the MySQL database:

```sql
CREATE DATABASE blood_donation_db;
```

Or run the provided SQL script:
```bash
mysql -u root -p < database.sql
```

### 2. Configure Database Connection

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/blood_donation_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

Default configuration uses:
- Username: `root`
- Password: `root`

### 3. Build and Run the Application

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Access the Application

Open your browser and navigate to:
```
http://localhost:8080
```

## API Endpoints

### Donors
- `GET /api/donors` - Get all donors
- `GET /api/donors/{id}` - Get donor by ID
- `POST /api/donors` - Register new donor
- `PUT /api/donors/{id}` - Update donor
- `DELETE /api/donors/{id}` - Delete donor
- `GET /api/donors/eligible` - Get eligible donors
- `GET /api/donors/blood-group/{group}` - Filter by blood group

### Donations
- `GET /api/donations` - Get all donations
- `POST /api/donations` - Record new donation
- `DELETE /api/donations/{id}` - Delete donation
- `GET /api/donations/donor/{donorId}` - Get donations by donor

### Blood Bank
- `GET /api/blood-bank` - Get all blood bank inventory
- `GET /api/blood-bank/{bloodGroup}` - Get inventory by blood group
- `GET /api/blood-bank/{bloodGroup}/units` - Get available units

## Project Structure

```
blood-donation-system/
├── src/main/java/com/blooddonation/
│   ├── entity/           # JPA Entities
│   ├── repository/       # Data Repositories
│   ├── service/          # Business Logic
│   ├── controller/       # REST Controllers
│   └── BloodDonationApplication.java
├── src/main/resources/
│   ├── static/          # Frontend files
│   │   ├── index.html
│   │   ├── style.css
│   │   └── app.js
│   └── application.properties
├── database.sql
├── pom.xml
└── README.md
```

## Blood Groups Supported

- A+ (A Positive)
- A- (A Negative)
- B+ (B Positive)
- B- (B Negative)
- AB+ (AB Positive)
- AB- (AB Negative)
- O+ (O Positive)
- O- (O Negative)

## Notes

- Donors become eligible to donate again 3 months after their last donation
- The system automatically updates blood bank inventory when donations are recorded
- All API endpoints support CORS for frontend integration

## License

MIT License
