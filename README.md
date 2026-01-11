# Bypass ATM Access System

A secure ATM system that allows users to withdraw money without using an ATM PIN, only after getting explicit permission from the account owner. This system focuses on social welfare, emergency access, and secure authorization.

## Project Overview

This is a complete full-stack application built with:
- **Java Swing** for desktop ATM interface
- **JDBC & MySQL** for database connectivity
- **PHP** for web-based permission management
- **HTML/CSS** for web interface
- **Maven** for project build and dependency management

## Features

### Desktop Application (Java Swing)
- User authentication using account number
- Balance inquiry
- PIN-less withdrawal with permission verification
- Transaction history viewing
- Modern, user-friendly GUI

### Web Application (PHP)
- Request permission for withdrawal
- View and manage pending permission requests
- Approve/Reject permission requests
- Check active permissions for accounts

## Project Structure

```
Bypass ATM/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/bypass/atm/
│       │       ├── model/          # Model classes (User, Permission, Transaction)
│       │       ├── dao/            # Data Access Object classes
│       │       ├── service/        # Service layer (business logic)
│       │       ├── ui/             # Swing UI components
│       │       └── util/           # Utility classes (DatabaseConnection)
│       └── resources/              # Configuration files
├── Database/                       # MySQL database scripts
│   ├── schema.sql                  # Database schema
│   └── sample_data.sql             # Sample data for testing
├── atmservice-website/             # Web interface
│   ├── index.html                  # Main web page
│   ├── styles.css                  # Stylesheet
│   ├── script.js                   # JavaScript functionality
│   ├── config.php                  # Database configuration
│   ├── request_permission.php      # API endpoint for permission requests
│   ├── check_permission.php        # API endpoint for checking permissions
│   ├── approve_permission.php      # API endpoint for approving permissions
│   ├── reject_permission.php       # API endpoint for rejecting permissions
│   └── get_pending_requests.php    # API endpoint for pending requests
├── pom.xml                         # Maven configuration
└── README.md                       # This file
```

## Prerequisites

Before running this project, ensure you have the following installed:

1. **Java JDK 11 or higher**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Verify installation: `java -version`

2. **Apache Maven**
   - Download from: https://maven.apache.org/download.cgi
   - Verify installation: `mvn -version`

3. **MySQL Server 5.7 or higher**
   - Download from: https://dev.mysql.com/downloads/mysql/
   - Make sure MySQL service is running

4. **PHP 7.4 or higher** (for web interface)
   - Download from: https://www.php.net/downloads.php
   - Verify installation: `php -v`

5. **Apache/Nginx Web Server** (for PHP web interface)
   - Or use PHP's built-in server for development

## Installation & Setup

### Step 1: Database Setup

1. Open MySQL command line or MySQL Workbench
2. Run the schema script to create the database and tables:
   ```sql
   source Database/schema.sql
   ```
   Or manually execute the SQL file in MySQL Workbench

3. (Optional) Load sample data for testing:
   ```sql
   source Database/sample_data.sql
   ```

4. Update database credentials in:
   - `src/main/java/com/bypass/atm/util/DatabaseConnection.java`
   - `atmservice-website/config.php`

### Step 2: Configure Database Connection

#### For Java Application:
Edit `src/main/java/com/bypass/atm/util/DatabaseConnection.java`:
```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/atm_bypass_db";
private static final String DB_USER = "root";        // Your MySQL username
private static final String DB_PASSWORD = "root";    // Your MySQL password
```

#### For PHP Web Interface:
Edit `atmservice-website/config.php`:
```php
define('DB_HOST', 'localhost');
define('DB_USER', 'root');      // Your MySQL username
define('DB_PASS', 'root');      // Your MySQL password
define('DB_NAME', 'atm_bypass_db');
```

### Step 3: Build Java Application

1. Open terminal/command prompt in the project root directory
2. Build the project using Maven:
   ```bash
   mvn clean compile
   ```

3. Create executable JAR file:
   ```bash
   mvn package
   ```

4. The JAR file will be created in `target/bypass-atm-system-1.0.0.jar`

### Step 4: Run Java Application

**Option 1: Run using Maven**
```bash
mvn exec:java -Dexec.mainClass="com.bypass.atm.ui.ATMLoginFrame"
```

**Option 2: Run the JAR file**
```bash
java -jar target/bypass-atm-system-1.0.0.jar
```

**Option 3: Run from IDE**
- Import the project in your IDE (Eclipse, IntelliJ IDEA, NetBeans)
- Run `ATMLoginFrame.java` as the main class

### Step 5: Setup Web Interface

**Option 1: Using PHP Built-in Server (Development)**
1. Open terminal in `atmservice-website` directory
2. Run:
   ```bash
   php -S localhost:8000
   ```
3. Open browser and navigate to: `http://localhost:8000`

**Option 2: Using Apache/Nginx (Production)**
1. Copy `atmservice-website` folder to your web server directory
2. Configure Apache/Nginx to serve PHP files
3. Access through your web server URL

## Usage Guide

### Desktop Application Usage

1. **Login**
   - Enter account number (e.g., "ACC001")
   - Click "Login" button

2. **Check Balance**
   - Click "Check Balance" button
   - Current balance will be displayed

3. **Withdraw Money**
   - Click "Withdraw" button
   - Enter withdrawal amount
   - System will check for active permission
   - If permission exists and amount is valid, withdrawal will be processed
   - New balance will be updated

4. **View Transaction History**
   - Click "Transaction History" button
   - View list of recent transactions

5. **Exit**
   - Click "Exit" button to logout

### Web Interface Usage

1. **Request Permission**
   - Navigate to "Request Permission" tab
   - Enter account number, requested amount, and requester details
   - Click "Submit Request"
   - Note the Request ID for reference

2. **Approve/Reject Requests**
   - Navigate to "Pending Requests" tab
   - View all pending permission requests
   - Click "Approve" to grant permission
   - Click "Reject" to deny permission

3. **Check Permission Status**
   - Navigate to "Check Permission" tab
   - Enter account number
   - Click "Check Permission"
   - View active permission details if available

## Workflow Example

1. **Account Owner** receives a request for withdrawal (via phone, email, etc.)
2. **Account Owner** logs into web interface and requests permission OR approves pending request
3. **Requester** goes to ATM and enters account number
4. **System** checks for active permission
5. **If permission exists**: Requester can withdraw money (up to permitted amount)
6. **Transaction** is recorded in database
7. **Permission** is marked as expired after use

## Sample Accounts

The sample data includes these test accounts:
- **ACC001** - John Doe (Balance: $5000.00) - Has active permission for $500
- **ACC002** - Jane Smith (Balance: $7500.50) - Has active permission for $1000
- **ACC003** - Robert Johnson (Balance: $3200.75)
- **ACC004** - Emily Davis (Balance: $8900.25)
- **ACC005** - Michael Brown (Balance: $1500.00)

## Security Features

- Account number validation
- Permission expiry mechanism (1 hour default)
- Balance validation before withdrawal
- Amount limit validation (cannot exceed permitted amount)
- Transaction logging for audit trail
- Status tracking (PENDING, APPROVED, REJECTED, EXPIRED)

## Troubleshooting

### Database Connection Issues
- Verify MySQL service is running
- Check database credentials in configuration files
- Ensure database `atm_bypass_db` exists
- Verify MySQL user has proper permissions

### Java Application Won't Start
- Check Java version: `java -version` (should be 11+)
- Verify Maven dependencies: `mvn dependency:resolve`
- Check database connection settings
- Ensure MySQL connector JAR is downloaded by Maven

### Web Interface Issues
- Verify PHP is installed and configured
- Check database connection in `config.php`
- Ensure all PHP files are in the same directory
- Check web server error logs

### Permission Not Working
- Verify permission is in "APPROVED" status
- Check expiry date (permissions expire after 1 hour)
- Ensure account number matches exactly
- Verify requested amount doesn't exceed permitted amount

## Development Notes

- The system uses JDBC PreparedStatement to prevent SQL injection
- Transactions are logged for audit purposes
- Permissions expire after 1 hour (configurable in database)
- The system follows MVC/layered architecture pattern
- All database operations use connection pooling (single connection for simplicity)

## Future Enhancements

- Add PIN-based authentication option
- Implement email/SMS notifications for permission requests
- Add multi-factor authentication
- Implement role-based access control
- Add transaction limits and daily withdrawal limits
- Implement encryption for sensitive data
- Add comprehensive logging and monitoring
- Create mobile application interface

## License

This project is developed for educational purposes.

## Author

Developed as a complete full-stack Java project demonstrating:
- Java Swing GUI development
- JDBC database connectivity
- MySQL database design
- PHP web API development
- Maven project management
- Software architecture patterns

## Support

For issues or questions, please check:
1. Database connection settings
2. Java and MySQL installation
3. Maven dependencies
4. PHP configuration

---

**Note**: This system is designed for demonstration purposes. For production use, additional security measures should be implemented.

