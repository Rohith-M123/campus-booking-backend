$headers = @{ "Content-Type" = "application/json" }
$baseUrl = "http://localhost:9090/api/auth/register"

# Admin
$admin = @{
    name = "System Administrator"
    email = "admin@cutm.ac.in"
    password = "admin123"
    role = "ADMIN"
}
try {
    Invoke-RestMethod -Uri $baseUrl -Method Post -Headers $headers -Body ($admin | ConvertTo-Json)
    Write-Host "Created Admin User: admin@cutm.ac.in" -ForegroundColor Green
} catch {
    Write-Host "Admin User might already exist." -ForegroundColor Yellow
}

# Faculty
$faculty = @{
    name = "Dr. Rajesh Kumar"
    email = "faculty@cutm.ac.in"
    password = "faculty123"
    role = "FACULTY"
}
try {
    Invoke-RestMethod -Uri $baseUrl -Method Post -Headers $headers -Body ($faculty | ConvertTo-Json)
    Write-Host "Created Faculty User: faculty@cutm.ac.in" -ForegroundColor Green
} catch {
    Write-Host "Faculty User might already exist." -ForegroundColor Yellow
}

# Coordinator
$coord = @{
    name = "Student Coordinator"
    email = "coordinator@cutm.ac.in"
    password = "coordinator123"
    role = "COORDINATOR"
}
try {
    Invoke-RestMethod -Uri $baseUrl -Method Post -Headers $headers -Body ($coord | ConvertTo-Json)
    Write-Host "Created Coordinator User: coordinator@cutm.ac.in" -ForegroundColor Green
} catch {
    Write-Host "Coordinator User might already exist." -ForegroundColor Yellow
}
