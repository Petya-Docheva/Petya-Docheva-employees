rem CLEAN
rd /s /q %CLASSDIR%\com\sirma\empl
del employees.jar

rem COMPILE
dir /b /s src\*.java >.sourcelist
javac -g:none -Xlint:all -classpath %CLASSPATH% -d "%CLASSDIR%" -sourcepath src @.sourcelist
del .sourcelist

rem PACK
jar cf employees.jar -C %CLASSDIR% com/sirma/empl

