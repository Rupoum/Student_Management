#!/bin/bash
echo "========================================"
echo "Student Management System"
echo "========================================"
echo ""
echo "Compiling Java files..."
javac src/com/studentmanagement/*.java

if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo ""
    echo "Running application..."
    echo ""
    java -cp src com.studentmanagement.StudentManagementGUI
else
    echo "Compilation failed!"
fi
