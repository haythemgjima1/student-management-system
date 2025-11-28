# Student Management System

A comprehensive Java Swing desktop application for managing students and groups with integrated database management tools.

## 🎯 Features

### Student Management
- **Add Students**: Create new student records with personal information
- **View Students**: Browse all students in the database
- **Modify Students**: Update existing student information
- **Group Management**: Organize students into groups
- **Filter by Group**: View students filtered by their assigned groups

### Database Management Tools
- **Database Explorer**: Visual interface to explore database structure
- **Entity Generator**: Automatically generate Java entity classes from database tables
- **Code Generator**: Generate DAO (Data Access Object) code from database schema
- **SQL Script Executor**: Execute SQL scripts directly from the application
- **Class Diagram Generator**: Visualize database structure as UML class diagrams
- **Database Connection Manager**: Configure and manage database connections

## 🛠️ Technology Stack

- **Language**: Java
- **GUI Framework**: Swing
- **Architecture**: MVC (Model-View-Controller)
- **Database**: JDBC-compatible databases (MySQL, PostgreSQL, etc.)
- **Design Patterns**: DAO Pattern, Singleton Pattern

## 📁 Project Structure

```
TP8VersionEtudiant/
├── src/
│   ├── com/
│   │   ├── controllers/          # Controller layer
│   │   │   └── EtudiantControleur.java
│   │   ├── dao/                  # Data Access Objects
│   │   │   ├── DAOEtudiant.java
│   │   │   ├── DAOGroupe.java
│   │   │   └── IDAO.java
│   │   ├── models/               # Data models
│   │   │   ├── Etudiant.java
│   │   │   └── Groupe.java
│   │   ├── views/                # User interface
│   │   │   ├── AjoutEtudiant.java
│   │   │   ├── ListEtudiants.java
│   │   │   ├── ListEtudiantsParGroupe.java
│   │   │   └── ModifEtudiant.java
│   │   ├── utilitaires/          # Utility classes
│   │   │   └── Utilitaire.java
│   │   └── dbmanager/            # Database management module
│   │       ├── main/
│   │       │   └── Application.java
│   │       ├── controller/
│   │       ├── model/
│   │       ├── view/
│   │       └── util/
│   │           ├── CodeGenerator.java
│   │           ├── EntityGenerator.java
│   │           └── SQLParser.java
└── bin/                          # Compiled classes
```

## 🚀 Installation

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- JDBC-compatible database (MySQL, PostgreSQL, etc.)
- IDE (Eclipse, IntelliJ IDEA, NetBeans) or command line

### Setup Steps

1. **Clone or download the project**
   ```bash
   git clone https://github.com/haythemgjima1/student-management-system.git
   cd student-management-system
   ```

2. **Configure Database Connection**
   - Update database connection settings in the application
   - Ensure your database server is running
   - Create necessary database schema

3. **Compile the Project**
   ```bash
   # Using command line
   javac -d bin -sourcepath src src/com/dbmanager/main/Application.java
   
   # Or import into your IDE and build
   ```

4. **Run the Application**
   ```bash
   java -cp bin com.dbmanager.main.Application
   ```

## 💻 Usage

### Student Management Module

1. **Adding a Student**
   - Navigate to "Ajouter Étudiant" (Add Student)
   - Fill in student information
   - Select a group
   - Click "Save"

2. **Viewing Students**
   - Navigate to "Liste Étudiants" (Student List)
   - Browse all registered students
   - Use filters to search

3. **Modifying Student Information**
   - Select a student from the list
   - Click "Modify"
   - Update information
   - Save changes

4. **Group Management**
   - View students by group
   - Assign students to groups
   - Manage group information

### Database Management Module

1. **Database Explorer**
   - Connect to your database
   - Browse tables, columns, and relationships
   - View table data

2. **Entity Generator**
   - Select database tables
   - Generate Java entity classes automatically
   - Customize generation options

3. **Code Generator**
   - Generate DAO classes from database schema
   - Create CRUD operations automatically
   - Export generated code

4. **SQL Script Executor**
   - Write or load SQL scripts
   - Execute scripts against the database
   - View execution results

## 🏗️ Architecture

The application follows the **MVC (Model-View-Controller)** pattern:

- **Models** (`models/`): Represent data entities (Student, Group)
- **Views** (`views/`): User interface components (Swing forms)
- **Controllers** (`controllers/`): Business logic and coordination
- **DAO** (`dao/`): Database access layer with CRUD operations

## 🔧 Configuration

Database connection settings can be configured in the application's connection dialog:
- **Host**: Database server address
- **Port**: Database port (default: 3306 for MySQL)
- **Database Name**: Target database
- **Username**: Database user
- **Password**: Database password

## 📝 License

This project is available for educational purposes.

## 👨‍💻 Author

**Haythem Gjima**
- GitHub: [@haythemgjima1](https://github.com/haythemgjima1)

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

---

**Note**: This is an educational project demonstrating Java Swing GUI development, MVC architecture, and database management concepts.
