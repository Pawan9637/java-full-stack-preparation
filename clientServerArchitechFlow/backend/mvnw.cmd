@echo off
setlocal

set SCRIPT_DIR=%~dp0
set MAVEN_WRAPPER_DIR=%SCRIPT_DIR%.mvn\wrapper
set MAVEN_WRAPPER_JAR=%MAVEN_WRAPPER_DIR%\maven-wrapper.jar
set MAVEN_HOME=%SCRIPT_DIR%.mvn\wrapper\maven

REM Check JAVA_HOME
if "%JAVA_HOME%" == "" (
    echo Error: JAVA_HOME is not set
    echo Please set JAVA_HOME to your Java installation directory
    exit /B 1
)

if not exist "%JAVA_HOME%\bin\java.exe" (
    echo Error: JAVA_HOME is set to an invalid directory: %JAVA_HOME%
    exit /B 1
)

REM Download Maven if not exists
if not exist "%MAVEN_HOME%\bin\mvn.cmd" (
    echo Downloading Maven...
    if not exist "%MAVEN_HOME%" mkdir "%MAVEN_HOME%"
    powershell -Command "Invoke-WebRequest -Uri 'https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.5/apache-maven-3.9.5-bin.zip' -OutFile '%TEMP%\maven.zip'"
    powershell -Command "Expand-Archive -Path '%TEMP%\maven.zip' -DestinationPath '%MAVEN_HOME%' -Force"
    move "%MAVEN_HOME%\apache-maven-3.9.5\*" "%MAVEN_HOME%\"
    rmdir "%MAVEN_HOME%\apache-maven-3.9.5"
    del "%TEMP%\maven.zip"
    echo Maven downloaded successfully
)

REM Run Maven with the arguments
"%MAVEN_HOME%\bin\mvn.cmd" %*
