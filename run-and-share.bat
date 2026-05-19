@echo off
echo ========================================================
echo Starting your Spring Boot Application...
echo Please do not close this window!
echo ========================================================

start /b mvnw.cmd clean spring-boot:run

echo.
echo Waiting 20 seconds for the application to fully start...
timeout /t 20 /nobreak > nul

echo.
echo ========================================================
echo Generating your live website URL...
echo ========================================================

:: We will use Pinggy for a very reliable tunnel that also prints a QR code!
ssh -p 443 -R0:localhost:8080 a.pinggy.io

pause
