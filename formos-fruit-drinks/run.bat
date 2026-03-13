@echo off
REM Run script - requires Java in PATH
REM Run build.bat first if you have not compiled yet
if not exist "target\classes\com\formos\fruitdrinks\Main.class" (
    echo Compiling first...
    call mvn clean compile -q
)
java -cp target/classes com.formos.fruitdrinks.Main
