@echo off
setlocal

if not exist out mkdir out

echo Compiling University Management System...
javac -Xlint:all -cp "lib/*" -d out src\*.java

if %ERRORLEVEL% NEQ 0 (
    echo Build failed!
    exit /b %ERRORLEVEL%
)

echo Build succeeded. Output written to out\
