@echo off
setlocal
cd /d "%~dp0"
if defined VERTEX_JDK21 (
    set "JAVA_HOME=%VERTEX_JDK21%"
) else if exist "%ProgramFiles%\Java\jdk-21\bin\javac.exe" (
    set "JAVA_HOME=%ProgramFiles%\Java\jdk-21"
)
if not exist "%JAVA_HOME%\bin\javac.exe" (
    echo Set VERTEX_JDK21 or JAVA_HOME to your JDK 21 installation.
    exit /b 2
)
set "PATH=%JAVA_HOME%\bin;%PATH%"
set "JAVA_TOOL_OPTIONS=%JAVA_TOOL_OPTIONS% -Djava.net.preferIPv4Stack=true -Djdk.net.unixdomain.tmpdir=%SystemRoot%\Temp"
call gradlew.bat clean build %*
exit /b %ERRORLEVEL%
