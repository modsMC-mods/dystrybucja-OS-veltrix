$ErrorActionPreference = 'Stop'
Set-Location -LiteralPath $PSScriptRoot
if (-not (Get-Command javac -ErrorAction SilentlyContinue)) {
    throw 'Nie znaleziono javac. Zainstaluj JDK 8 lub nowsze i dodaj je do PATH.'
}
if (-not (Get-Command java -ErrorAction SilentlyContinue)) {
    throw 'Nie znaleziono java. Dodaj katalog bin JDK do PATH.'
}
$build = Join-Path $PSScriptRoot 'build'
$sourceDir = Join-Path $build 'src'
$classDir = Join-Path $build 'classes'
New-Item -ItemType Directory -Force -Path $sourceDir, $classDir | Out-Null
$source = [System.IO.File]::ReadAllText((Join-Path $PSScriptRoot 'NovaraOS.java'))
# Swing's moveToFront method belongs to JLayeredPane, not JPanel. Keep the fix in the build copy.
$fixed = $source.Replace('startMenu.moveToFront();', 'desktop.moveToFront(startMenu);')
if ($fixed -eq $source -and $source.Contains('startMenu.moveToFront();')) {
    throw 'Nie udało się poprawić wywołania moveToFront w kopii źródła.'
}
$encoding = New-Object System.Text.UTF8Encoding($false)
$buildSource = Join-Path $sourceDir 'NovaraOS.java'
[System.IO.File]::WriteAllText($buildSource, $fixed, $encoding)
& javac -encoding UTF-8 -d $classDir $buildSource
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
& java -cp $classDir NovaraOS
exit $LASTEXITCODE
