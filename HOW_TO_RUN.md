# How to Run the Bypass ATM System

## Current Situation

✅ **Java JDK 21** is installed and working
✅ **Project code** is complete and compiled
❌ **Maven** is NOT installed (required to download dependencies)
❌ **MySQL** command line not in PATH (but MySQL Workbench can be used)

## ⚡ QUICKEST WAY: Use an IDE (Recommended)

### IntelliJ IDEA (Free Community Edition)

1. **Download**: https://www.jetbrains.com/idea/download/
2. **Install** and open IntelliJ IDEA
3. **Open Project**:
   - File → Open
   - Select: `C:\Users\RESHMA SHARMA\OneDrive\Documents\Desktop\Bypass ATM`
   - Click OK
4. **Import Maven Project**: IntelliJ will detect pom.xml and ask to import - click "Import Maven Project"
5. **Wait for Dependencies**: IntelliJ will automatically download MySQL Connector
6. **Set Up Database** (see Database Setup below)
7. **Run**: 
   - Navigate to `src/main/java/com/bypass/atm/ui/ATMLoginFrame.java`
   - Right-click → Run 'ATMLoginFrame.main()'
   - OR click the green ▶ button

### Eclipse IDE (Free)

1. **Download**: https://www.eclipse.org/downloads/
2. **Install Eclipse IDE for Java Developers**
3. **Import Project**:
   - File → Import → Maven → Existing Maven Projects
   - Select project folder
   - Click Finish
4. **Wait for Maven**: Dependencies will download automatically
5. **Set Up Database** (see below)
6. **Run**: Right-click `ATMLoginFrame.java` → Run As → Java Application

---

## 🔧 Alternative: Install Maven

### Step 1: Download Maven
- Go to: https://maven.apache.org/download.cgi
- Download: `apache-maven-3.9.x-bin.zip` (latest version)

### Step 2: Install Maven
1. Extract the ZIP to `C:\Program Files\Apache\maven`
2. Add to PATH:
   - Press `Win + X` → System → Advanced System Settings
   - Environment Variables → System Variables → Path → Edit
   - New → Add: `C:\Program Files\Apache\maven\bin`
   - OK → OK → OK
3. **Restart Command Prompt/PowerShell**

### Step 3: Verify
```bash
mvn -version
```

### Step 4: Build and Run
```bash
cd "C:\Users\RESHMA SHARMA\OneDrive\Documents\Desktop\Bypass ATM"
mvn clean compile
mvn exec:java -Dexec.mainClass="com.bypass.atm.ui.ATMLoginFrame"
```

---

## 🗄️ Database Setup (REQUIRED BEFORE RUNNING)

You MUST set up the database first, otherwise the application will fail to connect.

### Option 1: MySQL Workbench (Easiest)

1. **Open MySQL Workbench**
2. **Connect** to your MySQL server (usually localhost, user: root)
3. **Open SQL Script**:
   - File → Open SQL Script
   - Navigate to: `Database/schema.sql`
   - Click Open
4. **Execute**:
   - Click the lightning bolt icon (⚡) or press Ctrl+Shift+Enter
   - Wait for "Query OK" messages
5. **Repeat for sample data**:
   - File → Open SQL Script → `Database/sample_data.sql`
   - Execute the script
6. **Verify**: You should see database `atm_bypass_db` with tables: users, permissions, transactions

### Option 2: MySQL Command Line

1. Find MySQL installation (usually `C:\Program Files\MySQL\MySQL Server X.X\bin\mysql.exe`)
2. Open Command Prompt in that directory
3. Run:
   ```bash
   mysql -u root -p
   ```
4. Enter your MySQL password
5. Copy and paste the contents of `Database/schema.sql`
6. Copy and paste the contents of `Database/sample_data.sql`

### Option 3: Copy-Paste SQL

1. Open `Database/schema.sql` in Notepad
2. Copy ALL content
3. Open MySQL Workbench
4. Paste into Query window
5. Execute (⚡ button)
6. Repeat for `Database/sample_data.sql`

### Update Database Credentials (if needed)

If your MySQL password is NOT "root", edit:
- `src/main/java/com/bypass/atm/util/DatabaseConnection.java` (line 15)
- `atmservice-website/config.php` (line 7)

---

## 🚀 Running the Application

### After Database Setup:

1. **Start Java Application** (using IDE or Maven command)
2. **Login Screen** appears
3. **Test Login**:
   - Account: `ACC001`
   - Click Login
4. **Try Features**:
   - Check Balance
   - Withdraw (requires permission - see below)
   - View Transaction History

### Testing Withdrawal (Requires Permission):

1. **Start Web Interface** (optional):
   ```bash
   cd atmservice-website
   php -S localhost:8000
   ```
   Open browser: http://localhost:8000

2. **Request Permission**:
   - Go to "Request Permission" tab
   - Account: ACC001
   - Amount: 100
   - Details: Test withdrawal
   - Submit

3. **Approve Permission**:
   - Go to "Pending Requests" tab
   - Click "Approve"

4. **Withdraw at ATM**:
   - Login with ACC001
   - Click "Withdraw"
   - Enter amount (must be ≤ permitted amount)
   - Withdrawal should succeed

---

## 📋 Test Accounts

The sample data includes:
- **ACC001** - John Doe ($5000.00) - Has active permission for $500
- **ACC002** - Jane Smith ($7500.50) - Has active permission for $1000
- **ACC003** - Robert Johnson ($3200.75)
- **ACC004** - Emily Davis ($8900.25)
- **ACC005** - Michael Brown ($1500.00)

---

## ❗ Troubleshooting

### "Maven not found"
- Install Maven (see above) OR use an IDE (recommended)

### "ClassNotFoundException: com.mysql.cj.jdbc.Driver"
- Maven dependencies not downloaded
- Use IDE (automatically downloads) OR install Maven

### "Access denied for user 'root'@'localhost'"
- Update database password in `DatabaseConnection.java`
- OR create MySQL user with password "root"

### "Unknown database 'atm_bypass_db'"
- Database not created - run `schema.sql` first

### "Table 'users' doesn't exist"
- Database schema not executed - run `schema.sql`

### Application starts but can't connect to database
- Check MySQL service is running
- Verify database credentials
- Ensure database `atm_bypass_db` exists

---

## 🎯 Recommended Next Steps

1. **Install IntelliJ IDEA Community Edition** (free, easiest option)
2. **Set up database** using MySQL Workbench
3. **Open project in IntelliJ**
4. **Run the application**
5. **Test with sample accounts**

The IDE approach is the fastest and most reliable way to run this project!

