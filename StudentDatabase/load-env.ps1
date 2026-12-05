Get-Content .env | ForEach-Object {
    if ($_ -match '^\s*([^#=\s]+)\s*=\s*(.*)\s*$') {
        $name = $matches[1]
        $value = $matches[2].Trim().Trim('"').Trim("'")

        Set-Item -Path "Env:$name" -Value $value
    }
}

Write-Host "Environment variables loaded successfully!"