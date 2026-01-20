@echo off
echo Starting E-Commerce Backend...
echo Ensure MongoDB is running on port 27017
.\mvnw.cmd spring-boot:run
pause
