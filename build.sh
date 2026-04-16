#!/bin/bash

# Novel CRUD Application Build Script

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed"
    exit 1
fi

echo "Java version:"
java -version

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "Maven not found. Installing Maven..."
    
    # Try apt installation
    if command -v apt-get &> /dev/null; then
        echo "Installing Maven via apt-get..."
        sudo apt-get update
        sudo apt-get install -y maven
    else
        echo "Please install Maven: https://maven.apache.org/install.html"
        exit 1
    fi
fi

echo "Maven version:"
mvn -version

echo ""
echo "Building Novel CRUD Application..."
mvn clean package

if [ $? -eq 0 ]; then
    echo ""
    echo "Build successful!"
    echo "Run the application with: java -jar target/novel-crud-app-1.0.0.jar"
    echo "Or use: mvn spring-boot:run"
else
    echo "Build failed!"
    exit 1
fi
