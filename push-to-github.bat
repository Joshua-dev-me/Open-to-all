@echo off
echo ========================================
echo Push to GitHub Repository
echo ========================================
echo.

echo Please create a new repository on GitHub first:
echo 1. Go to https://github.com
echo 2. Click the + icon and select "New repository"
echo 3. Name it (e.g., java-multithreaded-demo)
echo 4. Don't initialize with README/gitignore
echo 5. Click "Create repository"
echo.

set /p username="Enter your GitHub username: "
set /p reponame="Enter your repository name: "

if "%username%"=="" (
    echo ERROR: Username cannot be empty
    pause
    exit /b 1
)

if "%reponame%"=="" (
    echo ERROR: Repository name cannot be empty
    pause
    exit /b 1
)

echo.
echo Adding remote origin...
git remote add origin https://github.com/%username%/%reponame%.git

echo.
echo Pushing to GitHub...
git branch -M main
git push -u origin main

if %errorlevel% equ 0 (
    echo.
    echo ========================================
    echo SUCCESS! Repository pushed to GitHub
    echo ========================================
    echo.
    echo Your repository is now available at:
    echo https://github.com/%username%/%reponame%
    echo.
) else (
    echo.
    echo ========================================
    echo ERROR: Failed to push to GitHub
    echo ========================================
    echo.
    echo Possible issues:
    echo 1. Repository doesn't exist on GitHub
    echo 2. Authentication required (use GitHub CLI or SSH)
    echo 3. Network connectivity issues
    echo.
    echo Try running: git remote -v
    echo to check your remote configuration
    echo.
)

pause
