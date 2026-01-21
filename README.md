# Hospital Management System (HMS)

A comprehensive web-based Hospital Management System built with Java Servlets, JSP, and MySQL. This system streamlines hospital operations by managing patients, doctors, appointments, and medical records through an intuitive web interface.

## 📋 Features

### Patient Management
- Patient registration and profile management
- View and update personal information
- Access to medical records and history
- Appointment booking and tracking

### Doctor Management
- Doctor profile management
- View assigned patients
- Manage appointments
- Create and update medical records
- Department assignment

### Appointment System
- Schedule appointments with doctors
- View upcoming and past appointments
- Appointment status tracking
- Calendar integration

### Medical Records
- Create and maintain patient medical records
- Diagnosis and prescription management
- Medical history tracking
- Secure record access

### Admin Dashboard
- User management (Patients, Doctors, Admin)
- Department management
- System-wide appointment oversight
- Analytics and reporting

## 🛠️ Technology Stack

- **Backend**: Java Servlets (Jakarta EE)
- **Frontend**: JSP, HTML, CSS, JavaScript
- **Database**: MySQL
- **Server**: Apache Tomcat / Jakarta EE compatible server
- **Architecture**: MVC (Model-View-Controller)

## 📁 Project Structure

```
HMS_FINAL/
├── src/
│   └── main/
│       ├── java/
│       │   ├── Controller/       # Servlet controllers
│       │   ├── DAO/              # Data Access Objects
│       │   ├── Model/            # Entity models
│       │   └── Utils/            # Utility classes
│       └── webapp/
│           ├── WEB-INF/          # Configuration files
│           ├── views/            # JSP views
│           ├── appointment/      # Appointment pages
│           ├── doctor/           # Doctor pages
│           ├── patient/          # Patient pages
│           ├── medical-record/   # Medical record pages
│           └── includes/         # Reusable components
├── build/                        # Compiled classes
└── README.md
```

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 17 or higher
- Apache Tomcat 10+ or any Jakarta EE compatible server
- MySQL 8.0 or higher
- IDE (Eclipse, IntelliJ IDEA, or NetBeans)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/HMS_FINAL.git
   cd HMS_FINAL
   ```

2. **Database Setup**
   - Create a MySQL database named `hms_db`
   - Run the SQL script to create tables:
   ```sql
   CREATE DATABASE hms_db;
   USE hms_db;
   -- Run your schema.sql file here
   ```

3. **Configure Database Connection**
   - Update database credentials in `src/main/java/Utils/DatabaseUtil.java`
   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/hms_db";
   private static final String USER = "your_username";
   private static final String PASSWORD = "your_password";
   ```

4. **Deploy to Server**
   - Build the project in your IDE
   - Deploy the WAR file to your Tomcat server
   - Or configure the server in your IDE and run the project

5. **Access the Application**
   - Open your browser and navigate to: `http://localhost:8080/HMS_FINAL`

## 👥 User Roles

### Admin
- Full system access
- Manage users, doctors, patients, and departments
- View all appointments and medical records

### Doctor
- View assigned patients
- Manage appointments
- Create and update medical records
- Update profile information

### Patient
- Book appointments
- View medical records
- Manage personal profile
- View appointment history

## 🔐 Security Features

- Password encryption using secure hashing
- Role-based access control
- Session management
- Input validation and sanitization

## 📊 Database Schema

### Main Tables
- `users` - User authentication and roles
- `patients` - Patient information
- `doctors` - Doctor profiles and specializations
- `departments` - Hospital departments
- `appointments` - Appointment scheduling
- `medical_records` - Patient medical history

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE.md](LICENSE.md) file for details.

## 📧 Contact

Project Link: [https://github.com/yourusername/HMS_FINAL](https://github.com/yourusername/HMS_FINAL)

## 🙏 Acknowledgments

- Jakarta EE community
- MySQL documentation
- Open source contributors

## 📸 Screenshots

_(Add screenshots of your application here)_

## 🔄 Future Enhancements

- [ ] Email notifications for appointments
- [ ] SMS reminders
- [ ] Payment integration
- [ ] Lab test management
- [ ] Pharmacy module
- [ ] Report generation (PDF)
- [ ] Mobile application
- [ ] Telemedicine features

## ⚠️ Known Issues

_(Document any known issues or limitations)_

## 🐛 Bug Reports

If you discover any bugs, please create an issue on GitHub with detailed information about the problem.

---

**Note**: Remember to update database credentials before deploying to production and never commit sensitive information to the repository.
