# Run on a trusted Windows PC with Java JDK and authenticated GitHub CLI.
# Never put this signing directory in Git or a shared/cloud folder.
$ErrorActionPreference = 'Stop'
$repo = 'Chasmet/Sync-30-Intervention'
$dir = Join-Path $env:LOCALAPPDATA 'Sync30\Signing\Intervention'
$ks = Join-Path $dir 'intervention.jks'
$pw = Join-Path $dir 'password.dpapi.xml'
$alias = 'intervention'
$null = Get-Command gh -ErrorAction Stop
$null = Get-Command keytool -ErrorAction Stop
gh auth status
if ($LASTEXITCODE -ne 0) { throw 'Authenticate gh first: gh auth login' }
$existing = @(gh secret list --repo $repo --json name --jq '.[].name')
if ($LASTEXITCODE -ne 0) { throw 'Cannot inspect repository secrets.' }
New-Item -ItemType Directory -Force -Path $dir | Out-Null
if ((Test-Path $ks) -xor (Test-Path $pw)) { throw 'Incomplete local key backup; recover before proceeding.' }
if (!(Test-Path $ks)) {
 if ($existing -match '^ANDROID_(KEYSTORE_BASE64|KEYSTORE_PASSWORD|KEY_ALIAS|KEY_PASSWORD)$') { throw 'Existing signing secrets found. Recover existing key; never replace it.' }
 $random = New-Object byte[] 32
 $rng = [Security.Cryptography.RandomNumberGenerator]::Create()
 $rng.GetBytes($random); $rng.Dispose()
 $secret = [Convert]::ToBase64String($random)
 $secure = ConvertTo-SecureString $secret -AsPlainText -Force
 $secure | Export-Clixml -Path $pw
 $env:SYNC30_KEY_PASS = $secret
 try {
  & keytool -genkeypair -storetype JKS -keystore $ks -alias $alias -keyalg RSA -keysize 3072 -validity 10000 -dname 'CN=Sync 30 Intervention, O=Sync 30 Numerique, C=FR' '-storepass:env' SYNC30_KEY_PASS '-keypass:env' SYNC30_KEY_PASS
  if ($LASTEXITCODE -ne 0) { throw 'Key generation failed. Review backup folder before retry.' }
 } finally { Remove-Item Env:SYNC30_KEY_PASS -ErrorAction SilentlyContinue }
} else {
 $secure = Import-Clixml $pw
 $secret = [Net.NetworkCredential]::new('', $secure).Password
}
function Set-RepoSecret([string]$name,[string]$value) {
 $value | gh secret set $name --repo $repo
 if ($LASTEXITCODE -ne 0) { throw "Cannot configure secret $name" }
}
try {
 $env:SYNC30_KEY_PASS = $secret
 & keytool -list -keystore $ks -alias $alias '-storepass:env' SYNC30_KEY_PASS
 if ($LASTEXITCODE -ne 0) { throw 'Invalid key.' }
 Set-RepoSecret 'ANDROID_KEYSTORE_BASE64' ([Convert]::ToBase64String([IO.File]::ReadAllBytes($ks)))
 Set-RepoSecret 'ANDROID_KEYSTORE_PASSWORD' $secret
 Set-RepoSecret 'ANDROID_KEY_ALIAS' $alias
 Set-RepoSecret 'ANDROID_KEY_PASSWORD' $secret
 gh secret list --repo $repo
 gh workflow run android.yml --repo $repo --ref main
 if ($LASTEXITCODE -ne 0) { throw 'Workflow launch failed.' }
 Write-Host "Signing configured. Keep an encrypted backup of the JKS and password in your own password vault. Local DPAPI backup is tied to this Windows account. Never delete or regenerate the key."
} finally {
 Remove-Item Env:SYNC30_KEY_PASS -ErrorAction SilentlyContinue
 $secret = $null
}
