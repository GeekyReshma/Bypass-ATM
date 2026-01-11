# Quick Start Guide - Bypass ATM Access System

## Prerequisites Checklist
- [ ] Java JDK 11+ installed
- [ ] Apache Maven installed
- [ ] MySQL Server running
- [ ] PHP 7.4+ installed (for web interface)

## Quick Setup (5 Steps)

### Step 1: Database Setup
```sql
-- Run in MySQL:
source Database/schema.sql;
source Database/sample_data.sql;
```

### Step 2: Update Database Credentials
- **Java**: Edit `src/main/java/com/bypass/atm/util/DatabaseConnection.java`
- **PHP**: Edit `atmservice-website/config.php`

### Step 3: Build Java Application
```bash
mvn clean package
```

### Step 4: Run Java Application
```bash
java -jar target/bypass-atm-system-1.0.0.jar
```
OR
```bash
mvn exec:java -Dexec.mainClass="com.bypass.atm.ui.ATMLoginFrame"
```

### Step 5: Start Web Interface
```bash
cd atmservice-website
php -S localhost:8000
```
Then open: http://localhost:8000

## Test Accounts
- **ACC001** - John Doe (Balance: $5000.00) - Has active permission
- **ACC002** - Jane Smith (Balance: $7500.50) - Has active permission

## Quick Test Workflow
1. Start web interface → Request permission for ACC001 → Approve it
2. Start Java application → Login with ACC001 → Withdraw money
3. Check transaction history

## Troubleshooting
- **Database connection failed**: Check MySQL is running and credentials are correct
- **Java app won't start**: Verify JDK 11+ is installed and Maven dependencies downloaded
- **Web interface errors**: Check PHP is installed and database connection in config.php

For detailed instructions, see README.md

