@echo off
where mvn >nul 2>nul
if errorlevel 1 (
  echo ERRO: Maven nao encontrado no PATH. Configure o Maven do IntelliJ ou instale o Maven antes da prova.
  exit /b 1
)
mvn %*
