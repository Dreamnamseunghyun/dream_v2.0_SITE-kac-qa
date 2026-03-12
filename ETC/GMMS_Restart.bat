@echo off
REM - File: cfmxrestart.bat
REM - Description: Restart's ColdFusion MX Services
REM - Author: Pete Freitag
echo Restarting ColdFusion MX...
echo ======================================================
net stop "Apache Tomcat 7.0 Tomcat7"
net start "Apache Tomcat 7.0 Tomcat7"
echo ======================================================
echo ColdFusion MX Restarted