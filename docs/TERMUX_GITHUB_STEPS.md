# Phone-only workflow: Termux + GitHub

The simplest first build is GitHub Actions, which avoids installing the Android SDK on the
phone.

1. Extract `LOOP-Zero-Budget.zip`.
2. Create a GitHub repository called `LOOP`.
3. Upload the contents of the extracted project folder to the repository root.
4. Commit to `main`.
5. Open GitHub → repository → Actions → Android APK.
6. Download the `LOOP-debug-apk` artifact after a successful run.

If using Termux Git:
```bash
pkg update
pkg install git
cd ~/LOOP-Zero-Budget
git init
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/LOOP.git
git add .
git commit -m "Create LOOP Android foundation"
git push -u origin main
```

Replace `YOUR-USERNAME` with your GitHub username. If the repository already has a remote,
check it with `git remote -v` before adding another.

Never commit passwords, Supabase service-role keys, signing keystores or private keys.
