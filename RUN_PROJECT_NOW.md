# How to Run the Project RIGHT NOW

## ❌ Current Problem
Maven is not in your system PATH, so we cannot build/run from command line.

## ✅ Solution: Two Options

### Option 1: Use IntelliJ IDEA (EASIEST - Recommended)

**Steps:**
1. **Download IntelliJ IDEA Community Edition** (FREE)
   - Go to: https://www.jetbrains.com/idea/download/
   - Download the Windows installer
   - File size: ~650 MB

2. **Install IntelliJ IDEA**
   - Run the installer
   - Follow the installation wizard
   - Launch IntelliJ IDEA

3. **Open the Project**
   - Click "Open" or File → Open
   - Navigate to: `C:\Users\RESHMA SHARMA\OneDrive\Documents\Desktop\Bypass ATM`
   - Click OK

4. **Wait for Maven Sync**
   - IntelliJ will detect `pom.xml`
   - It will ask to import Maven project - click "Import"
   - Wait for dependencies to download (MySQL Connector will download automatically)
   - This may take 1-2 minutes

5. **Set Up Database** (REQUIRED BEFORE RUNNING)
   - Open MySQL Workbench (or install MySQL if not installed)
   - Execute `Database/schema.sql`
   - Execute `Database/sample_data.sql`
   - See database setup instructions below

6. **Run the Application**
   - Navigate to: `src/main/java/com/bypass/atm/ui/ATMLoginFrame.java`
   - Right-click on the file
   - Select "Run 'ATMLoginFrame.main()'"
   - OR click the green ▶ button next to the `main` method

**That's it!** IntelliJ handles everything automatically.

---

### Option 2: Fix Maven PATH (Command Line)

**Steps:**
1. **Find Maven Installation**
   - Check: `C:\Program Files\Apache\maven\bin`
   - Check: `C:\apache-maven\bin`
   - Or search for `mvn.cmd` on your computer

2. **Add to System PATH**
   - Press `Win + X` → System
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Under "System variables", find "Path" → Click "Edit"
   - Click "New"
   - Add the path to Maven's `bin` folder (e.g., `C:\Program Files\Apache\maven\bin`)
   - Click OK on all dialogs

3. **RESTART PowerShell/Terminal**
   - Close ALL PowerShell/terminal windows
   - Open a NEW PowerShell window
   - This is IMPORTANT - PATH changes require restart

4. **Verify Maven**
   ```powershell
   mvn -version
   ```
   Should show Maven version

5. **Build and Run**
   ```powershell
   cd "C:\Users\RESHMA SHARMA\OneDrive\Documents\Desktop\Bypass ATM"
   mvn clean compile
   mvn exec:java -Dexec.mainClass="com.bypass.atm.ui.ATMLoginFrame"
   ```

---

## 🗄️ Database Setup (REQUIRED!)

**Before running the application, you MUST set up the database:**

### Step 1: Install MySQL (if not installed)
- Download: https://dev.mysql.com/downloads/installer/
- Install MySQL Server
- Remember your root password

### Step 2: Create Database and Tables
1. Open MySQL Workbench
2. Connect to MySQL (usually localhost, user: root)
3. File → Open SQL Script → Select `Database/schema.sql`
4. Click Execute (⚡ button) or press Ctrl+Shift+Enter
5. Repeat for `Database/sample_data.sql`

### Step 3: Update Credentials (if needed)
If your MySQL password is NOT "root", edit:
- `src/main/java/com/bypass/atm/util/DatabaseConnection.java` (line 15)
- Change `DB_PASSWORD = "root"` to your password

---

## 🎯 Quick Summary

**FASTEST WAY:**
1. Download IntelliJ IDEA (5 min download)
2. Open project in IntelliJ (auto-handles Maven)
3. Set up MySQL database
4. Run the application

**COMMAND LINE WAY:**
1. Add Maven to PATH
2. Restart terminal
3. Set up MySQL database
4. Run Maven commands

---

## ⚠️ Important Notes

- **Database MUST be set up first** - application will fail to connect without it
- **Maven dependencies** need to be downloaded (IntelliJ does this automatically)
- **MySQL service** must be running

---

## Need Help?

- See `HOW_TO_RUN.md` for detailed instructions
- See `WHAT_TO_INSTALL.md` for installation checklist
- See `README.md` for complete documentation

