# Running Without Maven - Alternative Methods

Since Maven is not installed, here are alternative ways to run the project:

## Option 1: Install Maven (Recommended)

1. Download Maven from: https://maven.apache.org/download.cgi
2. Extract and add to PATH
3. Then run:
   ```bash
   mvn clean compile
   mvn exec:java -Dexec.mainClass="com.bypass.atm.ui.ATMLoginFrame"
   ```

## Option 2: Use an IDE (Easiest)

### Using IntelliJ IDEA:
1. Open IntelliJ IDEA
2. File → Open → Select project folder
3. Wait for Maven to sync dependencies (it will auto-download)
4. Right-click on `ATMLoginFrame.java` → Run 'ATMLoginFrame.main()'

### Using Eclipse:
1. File → Import → Existing Maven Projects
2. Select project folder
3. Wait for Maven to download dependencies
4. Right-click on `ATMLoginFrame.java` → Run As → Java Application

### Using NetBeans:
1. File → Open Project
2. Select project folder
3. Wait for Maven to download dependencies
4. Right-click on `ATMLoginFrame.java` → Run File

## Option 3: Manual Setup (Advanced)

1. Download MySQL Connector JAR manually:
   - https://dev.mysql.com/downloads/connector/j/
   - Download: mysql-connector-java-8.0.33.jar

2. Create a lib folder and place the JAR there

3. Run with:
   ```bash
   java -cp "target/classes;lib/mysql-connector-java-8.0.33.jar" com.bypass.atm.ui.ATMLoginFrame
   ```

## Database Setup (Required First!)

Before running, you MUST set up the database:

1. Open MySQL Workbench or MySQL command line
2. Run: `source Database/schema.sql;`
3. Run: `source Database/sample_data.sql;`
4. Update credentials in DatabaseConnection.java if needed

