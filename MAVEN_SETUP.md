# Maven Setup Help

If Maven is installed but not recognized, you need to:

## Option 1: Restart Terminal/PowerShell
After installing Maven and adding it to PATH, **close and reopen** your terminal/PowerShell window.

## Option 2: Check Maven Installation Location

Maven is typically installed in one of these locations:
- `C:\Program Files\Apache\maven\bin`
- `C:\apache-maven\bin`
- Custom location you chose during installation

## Option 3: Add Maven to PATH Manually

1. Find where Maven is installed (look for `mvn.cmd` or `mvn.bat`)
2. Press `Win + X` → System → Advanced System Settings
3. Environment Variables → System Variables → Path → Edit
4. Add new entry with the path to Maven's `bin` folder
5. Click OK on all dialogs
6. **Close and reopen** PowerShell/Command Prompt

## Option 4: Use Full Path

If Maven is installed but not in PATH, you can use the full path:
```powershell
& "C:\Program Files\Apache\maven\bin\mvn.cmd" -version
```

## Verify Installation

After adding to PATH and restarting terminal, verify with:
```powershell
mvn -version
```

You should see output like:
```
Apache Maven 3.9.x
Maven home: C:\Program Files\Apache\maven
Java version: 21.0.7
```

