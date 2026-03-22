# Exam Hall Allocation System (Java CLI)
Terminal-based Exam Hall Allocation System for Windows.

## Requirements
- Java 8+ (or higher)
- H2 Database (driver included in `bin/h2-2.4.240.jar`)

## Compile
```bash
javac -cp "bin;bin\h2-2.4.240.jar" -d bin src\main\java\com\mohan\examhall\*.java
```

## Run
```bash
java -cp "bin;bin\h2-2.4.240.jar" com.mohan.examhall.MainCLI
```

## Database Setup
The project uses an embedded **H2 Database**, so no external SQL server installation is required. Data is stored locally in `examhallDB.mv.db`.
- **Automatic Setup:** The database schema (`students`, `halls`, `allocations`) is automatically initialized on the first run.
- **Sample Data:** To insert 10 sample students into the database, compile the project and run the setup script:
```bash
java -cp "bin;bin\h2-2.4.240.jar" com.mohan.examhall.DBSetup
```

## JDBC Configuration
- **Default URL:** `jdbc:h2:./examhallDB`
- **Default DB user/password:** `sa` / *(empty password)*

## Login Modes (App)
**Admin mode credentials:**
- **Username:** `admin`
- **Password:** `admin123`

**User mode credentials:**
- **Username:** `user`
- **Password:** `password`

## Included Data
- Database automatically creates tables upon initialization.
- Seeding script (`DBSetup`) provides 10 sample students across different groups (Science, Arts, Commerce).
- **Note:** Hall capacity is strictly fixed to **24 members** per hall during creation.

## Core Features
**Admin:**
- Add, Edit, Delete, Show, and Search Students
- Add, Edit, Delete, Show, and Search Halls
- Allocate Seats (Options for Automatic, Manual, or Random allocation)
- View Allocated Seats (All or by specific Hall)

**User:**
- Show and Search Students
- Show and Search Halls
- View Allocated Seats (All or by specific Hall)

## Notes
- App runtime data relies on the local `examhallDB.mv.db` H2 database file; data persists across app restarts.
- Automatic table instantiation ensures the application runs perfectly out-of-the-box without manual SQL scripts.
