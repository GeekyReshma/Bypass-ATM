# Installation Checklist - Bypass ATM System

## Current Status Check

Run this to see what's installed:
```powershell
.\check_requirements.ps1
```

## What You Need to Install/Setup

### ✅ 1. Java JDK (ALREADY INSTALLED!)
- ✅ Java 21 is installed and working
- **Status**: DONE ✅

### ⚠️ 2. Maven (NEEDS SETUP)

**Status**: Installed but not in PATH

**What to do:**
1. Find where Maven is installed
   - Common locations:
     - `C:\Program Files\Apache\maven\bin`
     - `C:\apache-maven\bin`
     - Check your Downloads folder if you just installed it

2. Add Maven to PATH:
   - Press `Win + X` → System
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Under "System variables", find "Path" → Click "Edit"
   - Click "New" → Add the path to Maven's `bin` folder
   - Click OK on all dialogs
   - **Close and restart PowerShell/terminal**

3. Verify:
   ```powershell
   mvn -version
   ```

**Alternative**: Use an IDE (IntelliJ IDEA/Eclipse) which handles Maven automatically

### ❓ 3. MySQL Database (NEEDS CHECKING)

**Check if installed:**
- Look for "MySQL" in Start Menu
- Check for MySQL Workbench
- Check Services (Win+R → services.msc → look for MySQL)

**If NOT installed:**
1. Download MySQL Installer: https://dev.mysql.com/downloads/installer/
2. Choose "MySQL Installer for Windows"
3. Select "Developer Default" or "Server only"
4. Install with root password (remember this password!)
5. Make sure MySQL service is running

**If ALREADY installed:**
- Just need to set up the database (see step 4)

### 📋 4. Database Setup (REQUIRED AFTER MySQL)

Once MySQL is installed/running:

1. Open MySQL Workbench (or command line)
2. Connect to MySQL server
3. Run the SQL scripts:
   - Execute `Database/schema.sql` (creates database and tables)
   - Execute `Database/sample_data.sql` (adds test data)

**Detailed instructions**: See `HOW_TO_RUN.md`

### 🎯 Priority Order

1. **FIRST**: Set up Maven (add to PATH and restart terminal)
2. **SECOND**: Install/verify MySQL is running
3. **THIRD**: Set up the database (run SQL scripts)
4. **FOURTH**: Build and run the project

---

## Quick Setup Guide

### Step 1: Fix Maven PATH
- Find Maven installation folder
- Add `bin` folder to System PATH
- Restart terminal
- Verify with `mvn -version`

### Step 2: Install/Verify MySQL
- Download MySQL if not installed
- Make sure MySQL service is running
- Note your MySQL root password

### Step 3: Set Up Database
- Open MySQL Workbench
- Execute `Database/schema.sql`
- Execute `Database/sample_data.sql`

### Step 4: Build & Run
```powershell
cd "C:\Users\RESHMA SHARMA\OneDrive\Documents\Desktop\Bypass ATM"
mvn clean compile
mvn exec:java -Dexec.mainClass="com.bypass.atm.ui.ATMLoginFrame"
```

---

## Alternative: Use IDE (Easiest Option)

If Maven PATH setup is difficult, use an IDE instead:

1. **Download IntelliJ IDEA Community** (free): https://www.jetbrains.com/idea/download/
2. Open the project folder
3. IntelliJ will automatically handle Maven
4. Just set up MySQL database
5. Run the application

See `HOW_TO_RUN.md` for detailed IDE instructions.

