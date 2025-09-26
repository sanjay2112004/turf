# Turf Booking System (JDBC + MySQL)

## 1) Prepare MySQL
1. Start MySQL locally on port 3306.
2. Create schema and tables:
   - Open MySQL client and run:
```
mysql -u root -p
source setup_database.sql
```

## 2) Configure credentials
If needed, edit `DBConnection.java`:
- URL: `jdbc:mysql://localhost:3306/turfbookingsystem?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`
- USER: `root`
- PASSWORD: `your_mysql_password`

## 3) Compile and Run (Windows)
Option A (PowerShell):
```
./run.ps1
```

Option B (CMD):
```
run.bat
```

Option C (Manual):
```
javac -cp "mysql-connector-j-9.4.0.jar" *.java
java -cp ".;mysql-connector-j-9.4.0.jar" TurfBookingSystem
```

Notes:
- You must run with the classpath that includes `mysql-connector-j-9.4.0.jar`.
- Do NOT run `java TurfBookingSystem.java` (that runs source launcher without your JAR on classpath).
- Always run `java -cp ".;mysql-connector-j-9.4.0.jar" TurfBookingSystem`.
