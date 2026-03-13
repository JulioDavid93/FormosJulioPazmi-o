@echo off
REM Build script - requires Maven (mvn) in PATH
echo Building Formos Fruit Drinks...
call mvn clean compile -q
if %ERRORLEVEL% EQU 0 (
    echo Build successful. Classes in target\classes
) else (
    echo Build failed. Ensure Maven is installed and in PATH.
    exit /b 1
)
