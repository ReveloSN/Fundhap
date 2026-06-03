@echo off
setlocal
cd /d "%~dp0"
call mvnw.cmd package
if errorlevel 1 exit /b %errorlevel%
java -jar target\fundasoft-ai-0.0.1-SNAPSHOT.jar
