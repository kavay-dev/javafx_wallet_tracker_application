@echo off
REM SmartWallet Build Script for Windows
REM Compiles and runs the JavaFX application

echo ========================================
echo SmartWallet Build Script
echo ========================================

REM Set JavaFX SDK path (modify this to your JavaFX SDK location)
set JAVAFX_SDK=C:\javafx-sdk-26\javafx-sdk-26

REM Set JDK path
set JDK_HOME=C:\Program Files\Java\jdk-24

REM Check if JavaFX SDK exists
if not exist "%JAVAFX_SDK%" (
    echo ERROR: JavaFX SDK not found at %JAVAFX_SDK%
    echo Please download JavaFX SDK from: https://gluonhq.com/products/javafx/
    echo Then update the JAVAFX_SDK variable in this script.
    pause
    exit /b 1
)

REM Check if JDK exists
if not exist "%JDK_HOME%" (
    echo ERROR: JDK not found at %JDK_HOME%
    echo Please download JDK 22 from: https://www.oracle.com/java/technologies/javase/jdk22-archive-downloads.html
    echo Then update the JDK_HOME variable in this script.
    pause
    exit /b 1
)

REM Navigate to src directory
cd /d "%~dp0src"

echo.
echo Compiling Java files...
echo.

REM Compile all Java files
"%JDK_HOME%\bin\javac.exe" --module-path "%JAVAFX_SDK%\lib" --add-modules javafx.controls *.java

if %errorlevel% neq 0 (
    echo ERROR: Compilation failed!
    pause
    exit /b 1
)

echo.
echo ========================================
echo Compilation successful!
echo ========================================
echo.
echo Running application...
echo.

REM Run the application
"%JDK_HOME%\bin\java.exe" --module-path "%JAVAFX_SDK%\lib" --add-modules javafx.controls Main

pause
