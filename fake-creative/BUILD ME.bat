@echo off
cd /d "%~dp0"
call gradlew.bat build
echo.
echo If it says BUILD SUCCESSFUL, the mod is build\libs\fakecreative-1.0.0.jar
pause
