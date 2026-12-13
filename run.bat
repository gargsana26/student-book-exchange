@echo off
setlocal
if not exist bin mkdir bin
if not exist lib\mysql-connector-j-9.7.0.jar (
  echo ERROR: MySQL Connector/J JAR is missing from the lib folder.
  echo Follow README.md - Step 3 to download and copy the JAR.
  exit /b 1
)
dir /s /b src\*.java > sources.txt
javac -encoding UTF-8 -cp "lib/*" -d bin @sources.txt
if errorlevel 1 (
  echo Compilation failed. Check the errors above.
  exit /b 1
)
if /I "%1"=="compile" exit /b 0
java -cp "bin;lib/*" Main
endlocal
