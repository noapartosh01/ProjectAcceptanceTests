$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot
$jar = 'lib/junit-platform-console-standalone-1.11.4.jar'
New-Item -ItemType Directory -Force lib, out | Out-Null
if (!(Test-Path $jar)) {
    Invoke-WebRequest -Uri 'https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/1.11.4/junit-platform-console-standalone-1.11.4.jar' -OutFile $jar
}
$src = @(Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
& javac -encoding UTF-8 -cp $jar -d out $src
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
& java -jar $jar execute --class-path out --scan-class-path --disable-ansi-colors
exit $LASTEXITCODE
