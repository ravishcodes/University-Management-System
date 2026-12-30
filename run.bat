@echo off
setlocal

if not exist out\Splash.class (
    call build.bat
    if %ERRORLEVEL% NEQ 0 exit /b %ERRORLEVEL%
)

set MAIN_CLASS=%1
if "%MAIN_CLASS%"=="" set MAIN_CLASS=Splash

echo Starting %MAIN_CLASS%...
java -cp "out;lib/*;resources" %MAIN_CLASS%
