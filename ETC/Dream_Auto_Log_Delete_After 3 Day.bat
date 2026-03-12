REM - 로그 Directory경로 지정
REM - 
REM - Dream log파일 경로
forfiles /p "C:\Java\apache-tomcat-7.0.67\logs" /s /m *.log /d -3 /c "cmd /c del @path"
REM -
REM -
REM - Mobile log파일 경로
forfiles /p "C:\Java\Tomcat 6.0\logs" /s /m *.log /d -3 /c "cmd /c del @path"
