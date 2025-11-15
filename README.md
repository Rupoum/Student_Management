# 🎓 Student Management System

A comprehensive Java Swing application for managing student records with a modern GUI interface.

## 📋 Project Overview

This Student Management System is a desktop application built using Java Swing that allows users to:
- Add new student records
- Update existing student information
- Delete student records
- Search students by name
- View statistics (total students, average GPA)
- Display all records in a clean table format

## ✨ Features

1. **CRUD Operations**
   - Create: Add new students with name, email, course, and GPA
   - Read: View all students in a table format
   - Update: Edit existing student information
   - Delete: Remove student records with confirmation

2. **Search Functionality**
   - Real-time search as you type
   - Search by student name (partial match supported)

3. **Data Validation**
   - Email format validation
   - GPA range validation (0.0 - 10.0)
   - Required field checks

4. **Statistics Dashboard**
   - Total student count
   - Average GPA calculation
   - Top performers tracking

5. **User-Friendly Interface**
   - Color-coded buttons for different actions
   - Table row selection for easy editing
   - Clear and intuitive layout
   - Responsive design

## 🛠️ Technologies Used

- **Language**: Java (JDK 8+)
- **GUI Framework**: Java Swing
- **Data Structure**: ArrayList
- **Design Pattern**: MVC (Model-View-Controller)

## 📁 Project Structure

```
StudentManagementSystem/
├── src/
│   └── com/
│       └── studentmanagement/
│           ├── Student.java              # Model class
│           ├── StudentDatabase.java      # Data management
│           └── StudentManagementGUI.java # GUI and Controller
└── README.md
```

## 🚀 How to Run

### Method 1: Using Command Line

```bash
# Navigate to the project directory
cd StudentManagementSystem

# Compile the Java files
javac src/com/studentmanagement/*.java

# Run the application
java -cp src com.studentmanagement.StudentManagementGUI
```

### Method 2: Using an IDE (Eclipse/IntelliJ/NetBeans)

1. Import the project as a Java project
2. Locate `StudentManagementGUI.java`
3. Run the main method

## 📸 Features Demonstration

### Add Student
1. Fill in the student details (Name, Email, Course, GPA)
2. Click "Add" button
3. Student will be added to the table

### Update Student
1. Click on a student row in the table
2. Modify the details in the input fields
3. Click "Update" button

### Delete Student
1. Select a student from the table
2. Click "Delete" button
3. Confirm the deletion

### Search Student
1. Type student name in the "Quick Search" field
2. Results update automatically as you type

## 🎯 Key Concepts Demonstrated

1. **Object-Oriented Programming**
   - Encapsulation (Student class with private fields)
   - Data abstraction
   - Method overriding (toString method)

2. **Java Collections**
   - ArrayList for dynamic data storage
   - Iterating through collections
   - Sorting and filtering

3. **Event Handling**
   - ActionListener for button clicks
   - MouseListener for table selection
   - KeyListener for real-time search

4. **GUI Development**
   - Layout managers (BorderLayout, BoxLayout, GridLayout)
   - JTable with DefaultTableModel
   - Custom styling and colors

5. **Error Handling**
   - Try-catch blocks for exception handling
   - Input validation
   - User-friendly error messages

## 💡 Learning Outcomes

- Understanding of Java Swing components
- Implementation of CRUD operations
- Data validation techniques
- Event-driven programming
- User interface design principles
- Code organization and structure

## 🔧 Possible Enhancements

- Database integration (MySQL/SQLite)
- Export to CSV/PDF functionality
- Advanced filtering options
- Student photo upload
- Attendance tracking
- Grade management
- Report generation

## 👨‍💻 Author

Created for Cognizant Application Portfolio

## 📝 License

This project is created for educational and demonstration purposes.

---

**Note**: This is a desktop application showcasing core Java skills including OOP, GUI development, and data management.
