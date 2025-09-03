# Git Commands to Push to Repository

## Step 1: Create Repository on GitHub
1. Go to https://github.com
2. Click "+" → "New repository"
3. Name it (e.g., `java-multithreaded-demo`)
4. Don't initialize with README/gitignore
5. Click "Create repository"

## Step 2: Add Remote and Push

Replace `YOUR_USERNAME` and `REPO_NAME` with your actual values:

```bash
# Add remote repository
git remote add origin https://github.com/YOUR_USERNAME/REPO_NAME.git

# Rename branch to main (if needed)
git branch -M main

# Push to GitHub
git push -u origin main
```

## Alternative: Using SSH (if you have SSH keys set up)

```bash
# Add remote with SSH
git remote add origin git@github.com:YOUR_USERNAME/REPO_NAME.git

# Push to GitHub
git push -u origin main
```

## If you get authentication errors:

### Option A: Use GitHub CLI
```bash
# Install GitHub CLI first, then:
gh auth login
git push -u origin main
```

### Option B: Use Personal Access Token
1. Go to GitHub → Settings → Developer settings → Personal access tokens
2. Generate new token with repo permissions
3. Use token as password when prompted

### Option C: Use SSH Keys
1. Generate SSH key: `ssh-keygen -t ed25519 -C "your_email@example.com"`
2. Add to GitHub: Settings → SSH and GPG keys
3. Use SSH URL for remote

## Verify your push:
```bash
# Check remote configuration
git remote -v

# Check status
git status

# View commit history
git log --oneline
```

## Your repository will be available at:
`https://github.com/YOUR_USERNAME/REPO_NAME`
