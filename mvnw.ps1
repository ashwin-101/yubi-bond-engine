param([Parameter(ValueFromRemainingArguments=$true)][string[]]$MavenArgs)
$ErrorActionPreference='Stop'
$root=Split-Path -Parent $MyInvocation.MyCommand.Path
$version='3.9.9'; $mavenHome=Join-Path $root ".maven\apache-maven-$version"; $zip=Join-Path $root ".maven\apache-maven-$version-bin.zip"
if (!(Test-Path (Join-Path $mavenHome 'bin\mvn.cmd'))) { New-Item -ItemType Directory -Force (Join-Path $root '.maven') | Out-Null; if (!(Test-Path $zip)) { Invoke-WebRequest "https://archive.apache.org/dist/maven/maven-3/$version/binaries/apache-maven-$version-bin.zip" -OutFile $zip }; Expand-Archive -LiteralPath $zip -DestinationPath (Join-Path $root '.maven') -Force }
if (!$env:MAVEN_USER_HOME) {$env:MAVEN_USER_HOME=Join-Path $root '.m2'}
& (Join-Path $mavenHome 'bin\mvn.cmd') @MavenArgs
exit $LASTEXITCODE
