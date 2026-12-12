# 🩸 Blood Bank Management System

A web-based Blood Bank Management System built with **Java Servlets, JSP, JDBC and MySQL**. It helps a blood bank manage donors, track blood stock by group, and handle blood requests from recipients, all from a single dashboard.

## 🎥 Demo Video
Watch the demo in the media folder.


## 📖 What is this system?
Blood banks need to know three things at any moment: **who can donate**, **how much blood is in stock**, and **who is asking for it**. This system keeps all three in one place.
Staff can register donors, update stock levels for each of the 8 blood groups, and record and process blood requests. The dashboard shows live statistics and flags blood groups that are running low.

## ✨ Features
- 🔐 **Authentication**: user registration, login and logout with session handling (roles: `admin` and `user`)
- 🧑‍🤝‍🧑 **Donor management**: add, view, edit, delete and search donors by blood group
- 🏥 **Blood inventory**: view and update available units for all blood groups in one transaction
- 📨 **Blood requests**: create, edit, delete and track requests (Pending / Approved / Rejected)
- 📊 **Dashboard**: total donors, total units, pending requests, low-stock alerts, a per-group stock overview with status bars, and a request status breakdown
- ✅ **Validation**: donor age must be 18–65, stock units cannot be negative, and client-side form validation
- ⚠️ **Low stock warning**: any blood group with fewer than 10 units is flagged "Low"

## 🛠️ Tech Stack

| Layer      | Technology                                 |
|------------|--------------------------------------------|
| Frontend   | JSP, JSTL, HTML5, CSS3, JavaScript         |
| Backend    | Java 21, Jakarta Servlets (Jakarta EE 10)  |
| Database   | MySQL 8                                    |
| Server     | Apache Tomcat 10.1                         |
| Connectivity | JDBC (MySQL Connector/J)                 |
| IDE        | Eclipse IDE for Enterprise Java            |

## 🏗️ Project Structure

```
BloodBank/
├── src/main/java/com/bloodbank/
│   ├── controller/   # Servlets (Login, Register, Donor, Inventory, Request, Dashboard, Logout)
│   ├── service/      # Business logic and validation
│   ├── dao/          # Database access (interfaces + JDBC implementations)
│   ├── model/        # Donor, User, Request, Inventory, DashboardStats
│   └── util/         # DBUtil (connection), Constants
└── src/main/webapp/
    ├── *.jsp         # Views (login, register, dashboard, donors, inventory, requests)
    ├── css/ js/ images/
    └── WEB-INF/      # web.xml, JSP fragments, libraries
```

The project follows a layered **Controller → Service → DAO → Database** architecture (MVC).

## ⚙️ Prerequisites
Install the following before running:
- [JDK 21](https://adoptium.net/)
- [Apache Tomcat 10.1](https://tomcat.apache.org/download-10.cgi)
- [MySQL Server 8](https://dev.mysql.com/downloads/mysql/) (or XAMPP/WAMP with MySQL)
- [Eclipse IDE for Enterprise Java and Web Developers](https://www.eclipse.org/downloads/)

> ⚠️ Use **Tomcat 10.1** (Jakarta namespace). Tomcat 9 or older will not work because the project uses `jakarta.servlet.*`.

## 🚀 How to Run

### 1. Clone the repository
```bash
git clone https://github.com/YOUR_USERNAME/BloodBank.git
```

### 2. Create the database
Open MySQL (command line, Workbench or phpMyAdmin) and run:

```sql
CREATE DATABASE IF NOT EXISTS bloodbank;
USE bloodbank;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'user'
);

CREATE TABLE donors (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    blood_group VARCHAR(5) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100),
    address VARCHAR(255),
    last_donation DATE NULL
);

CREATE TABLE inventory (
    blood_group VARCHAR(5) PRIMARY KEY,
    available_units INT NOT NULL DEFAULT 0
);

CREATE TABLE requests (
    id INT AUTO_INCREMENT PRIMARY KEY,
    recipient_name VARCHAR(100) NOT NULL,
    blood_group VARCHAR(5) NOT NULL,
    quantity INT NOT NULL,
    request_date DATE,
    status VARCHAR(20) NOT NULL DEFAULT 'Pending'
);

-- Start stock at 0 for every blood group
INSERT INTO inventory (blood_group, available_units) VALUES
('A+',0),('A-',0),('B+',0),('B-',0),('AB+',0),('AB-',0),('O+',0),('O-',0);

-- Optional: a ready-made admin login (username: admin / password: admin123)
INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'admin');
```

### 3. Configure the database connection
Open `src/main/java/com/bloodbank/util/DBUtil.java` and set your MySQL details:

```java
private static final String URL = "jdbc:mysql://localhost:3306/bloodbank?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
private static final String USERNAME = "root";
private static final String PASSWORD = "";   // put your MySQL password here
```

### 4. Import into Eclipse
1. Open Eclipse and choose **File → Import → General → Existing Projects into Workspace**.
2. Select the cloned `BloodBank` folder and click **Finish**.
3. Make sure the project uses **JavaSE-21** and the **Apache Tomcat v10.1** runtime
   (*Right-click project → Properties → Targeted Runtimes*).

### 5. Run on Tomcat
1. Right-click the project → **Run As → Run on Server**.
2. Choose **Apache Tomcat v10.1** and click **Finish**.
3. Open your browser at:

```
http://localhost:8080/BloodBank/
```

### 6. First use
1. Click **Register** and create an account (choose the `admin` role for full access).
2. Log in. You will land on the dashboard.
3. Go to **Inventory** to enter stock, **Donors** to add donors, and **Requests** to log blood requests.

## 🧪 Test the Database Connection
Run `DBUtil.java` as a Java Application. It prints `✅ Database connection successful!` if everything is set up correctly.

## 🔧 Troubleshooting

| Problem | Fix |
|---------|-----|
| `Failed to load JDBC driver` | Make sure `mysql-connector-j-9.4.0.jar` is in `WEB-INF/lib` |
| `Access denied for user 'root'` | Update the username and password in `DBUtil.java` |
| `Unknown database 'bloodbank'` | Run the SQL script in step 2 |
| 404 on every page | Confirm you are running on Tomcat 10.1 and the URL includes `/BloodBank/` |
| Servlet classes not found | Run **Project → Clean** in Eclipse, then restart the server |

## 🔒 Known Limitations / Future Improvements
- Passwords are currently stored as plain text. Hash them (e.g. BCrypt) before any real-world use.
- Database credentials are hard-coded. Move them to a config file or environment variables.
- Possible additions: email notifications for low stock, donor eligibility reminders, report export (PDF/Excel).
