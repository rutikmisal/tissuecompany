@echo off
echo Starting without wrapper...
mvn clean spring-boot:run
if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERROR: Maven is not installed globally or PowerShell is missing.
    echo Please follow the instructions to add PowerShell to your Path.
)
pause
