@echo off
echo ========================================================
echo   Starting RM Premium Tissue Industries Production System
echo ========================================================
echo.
echo Running Maven Build and Starting Spring Boot Server...
echo.

call mvnw.cmd clean spring-boot:run

echo.
pause