#!/bin/bash

echo "======================================"
echo "  MikHmon V3 Android Build Script"
echo "======================================"
echo ""

# Colors
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Check if gradlew exists
if [ ! -f "./gradlew" ]; then
    echo -e "${RED}Error: gradlew not found!${NC}"
    echo "Please make sure you're in the android-app directory"
    exit 1
fi

# Make gradlew executable
chmod +x ./gradlew

echo -e "${YELLOW}What do you want to build?${NC}"
echo "1) Debug APK (for testing)"
echo "2) Release APK (for production)"
echo "3) Clean build"
echo "4) Install on connected device"
echo ""
read -p "Enter your choice (1-4): " choice

case $choice in
    1)
        echo -e "${GREEN}Building Debug APK...${NC}"
        ./gradlew assembleDebug
        if [ $? -eq 0 ]; then
            echo -e "${GREEN}✓ Debug APK built successfully!${NC}"
            echo -e "Location: ${YELLOW}app/build/outputs/apk/debug/app-debug.apk${NC}"
        else
            echo -e "${RED}✗ Build failed!${NC}"
            exit 1
        fi
        ;;
    2)
        echo -e "${GREEN}Building Release APK...${NC}"
        ./gradlew assembleRelease
        if [ $? -eq 0 ]; then
            echo -e "${GREEN}✓ Release APK built successfully!${NC}"
            echo -e "Location: ${YELLOW}app/build/outputs/apk/release/app-release.apk${NC}"
            echo -e "${YELLOW}Note: Don't forget to sign the APK before distribution!${NC}"
        else
            echo -e "${RED}✗ Build failed!${NC}"
            exit 1
        fi
        ;;
    3)
        echo -e "${GREEN}Cleaning build...${NC}"
        ./gradlew clean
        echo -e "${GREEN}✓ Clean completed!${NC}"
        ;;
    4)
        echo -e "${GREEN}Installing on connected device...${NC}"
        ./gradlew installDebug
        if [ $? -eq 0 ]; then
            echo -e "${GREEN}✓ App installed successfully!${NC}"
        else
            echo -e "${RED}✗ Installation failed!${NC}"
            echo "Make sure:"
            echo "  - Your device is connected via USB"
            echo "  - USB debugging is enabled"
            echo "  - ADB is properly configured"
            exit 1
        fi
        ;;
    *)
        echo -e "${RED}Invalid choice!${NC}"
        exit 1
        ;;
esac

echo ""
echo -e "${GREEN}======================================"
echo "  Build process completed!"
echo "======================================${NC}"
