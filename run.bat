@echo off
echo ========================================
echo Student Management System
echo ========================================
echo.
echo Compiling Java files...
javac src/com/studentmanagement/*.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo.
    echo Running application...
    echo.
    java -cp src com.studentmanagement.StudentManagementGUI
) else (
    echo Compilation failed!
    pause
)
