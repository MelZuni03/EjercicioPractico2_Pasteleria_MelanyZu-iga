@echo off
echo Iniciando Dulce Antojo con Spring Boot...
where mvn >nul 2>nul
if errorlevel 1 (
  echo No se encontro Maven. Abra el proyecto desde NetBeans o instale Maven.
  pause
  exit /b 1
)
call mvn spring-boot:run
pause
