# LOOP

**Share life. Stay connected.**

LOOP is a privacy-first social networking Android project by NARO STUDIOS.

## Download the project

This ZIP contains the complete starter repository. Extract it, create a GitHub repository
named `LOOP`, then upload/push the contents.

## Current implementation status

Included:
- Kotlin + Jetpack Compose Android app
- Adaptive system light/dark theme
- Starter feed preview with demo posts and local like toggles
- Bottom navigation for Home, Explore, Create, Activity and Profile
- Initial Supabase PostgreSQL schema
- GitHub Actions debug APK workflow
- Zero-budget plan, feature roadmap, privacy and E2EE design documents

Not yet implemented:
- Real authentication or user accounts
- Backend-connected profiles, feed, likes, follows or comments
- Actual photo/video upload and storage
- Push notifications
- Working messaging
- End-to-end encryption

**The current app is a local UI preview, not a production social network.**
The schema is a starting point and its RLS policies require further security review.
Do not advertise E2EE until a reviewed protocol is integrated and audited.

## Technology

- Kotlin
- Jetpack Compose + Material 3
- Android SDK 36; minimum Android 8.0 (API 26)
- Java 17
- Supabase planned for authentication, PostgreSQL and media storage
- GitHub Actions for automated debug APK builds

## Build with GitHub Actions (phone-friendly)

1. Create a GitHub repository named `LOOP`.
2. Extract this ZIP.
3. Upload all files and folders inside the `LOOP-Zero-Budget` folder to the repository root.
4. Commit to the `main` branch.
5. Open the repository's **Actions** tab.
6. Open **Android APK** and wait for the workflow to finish.
7. Open the successful run and download the `LOOP-debug-apk` artifact.

The artifact is a debug APK for testing. A public release requires a protected release-signing setup.

## Build locally

Requires JDK 17, Android SDK 36 and Gradle 8.13.

```bash
gradle --no-daemon :app:assembleDebug
```

APK output:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Supabase setup (later phase)

1. Create a Supabase project on its free plan.
2. Open SQL Editor.
3. Review `backend/supabase/schema.sql` and apply it to a development project.
4. Configure private Storage buckets and object-level RLS separately.
5. Integrate Auth and database access in the Android app.
6. Keep the service-role key server-side only. Never put it in Android code or GitHub.

The Android app in this ZIP does not yet connect to Supabase.

## ₹0 operating policy

See `docs/ZERO_BUDGET_PLAN.md`. Free plans have quotas, fair-use restrictions and changing
terms. They are suitable for a small prototype, not a guarantee of unlimited production scale.

## Security

Read `docs/SECURITY_AND_E2EE.md` before implementing messaging. Do not invent cryptography.
Use a mature reviewed protocol and obtain an independent security review before making E2EE
claims.

## Branding

- App: LOOP
- Package: `com.naro.loop`
- Developer: NARO STUDIOS
- Tagline: Share life. Stay connected.

The name LOOP has not been trademark/domain-cleared. Check availability before public launch.

## License

All rights reserved. See `LICENSE`.
