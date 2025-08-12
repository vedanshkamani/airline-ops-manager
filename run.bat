@echo off
echo Compiling Java files...
javac -cp ".;pdfbox-2.0.29.jar;fontbox-2.0.29.jar;commons-logging-1.2.jar;mysql-connector-j-9.3.0.jar;zxing-core-3.5.2.jar;zxing-javase-3.5.2.jar" *.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful! Running the program...
    echo.
    java -cp ".;pdfbox-2.0.29.jar;fontbox-2.0.29.jar;commons-logging-1.2.jar;mysql-connector-j-9.3.0.jar;zxing-core-3.5.2.jar;zxing-javase-3.5.2.jar" Main
) else (
    echo Compilation failed! Please check your code.
    pause
)
