#!/bin/bash

# Update packages
yum update -y

# Install Apache and Git
yum install -y httpd git

# Start Apache
systemctl start httpd
systemctl enable httpd

# Remove old files
rm -rf /var/www/html/*

# Create folders
mkdir -p /var/www/html/app1
mkdir -p /var/www/html/app2

# Clone repositories
git clone https://github.com/my-company-org-95/my-app1.git /tmp/app1
git clone https://github.com/my-company-org-95/my-app2.git /tmp/app2

# Copy files
cp -r /tmp/app1/* /var/www/html/app1/
cp -r /tmp/app2/* /var/www/html/app2/

# Create homepage
cat <<EOF > /var/www/html/index.html
<!DOCTYPE html>
<html>
<head>
<title>My Applications</title>

<style>
body{
    font-family: Arial;
    text-align:center;
    margin-top:100px;
    background:#f5f5f5;
}

a{
    display:inline-block;
    margin:20px;
    padding:20px 40px;
    background:#007bff;
    color:white;
    text-decoration:none;
    font-size:24px;
    border-radius:10px;
}
</style>
</head>

<body>

<h1>Welcome to My Applications</h1>

<a href="/app1/">Open App1</a>
<a href="/app2/">Open App2</a>

</body>
</html>
EOF

# Permissions
chmod -R 755 /var/www/html

# Restart Apache
systemctl restart httpd
