@echo off
setlocal
cd /d "%~dp0"
where javac >nul 2>nul
if errorlevel 1 (
  echo Nie znaleziono javac. Zainstaluj JDK 8 lub nowsze i dodaj je do PATH.
  pause
  exit /b 1
)
powershell -NoProfile -ExecutionPolicy Bypass -File "%~dp0build-run.ps1"
if errorlevel 1 (
  echo Budowanie lub uruchomienie nie powiodlo sie.
  pause
  exit /b 1
)
