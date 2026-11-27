# LOOP — zero-budget operating plan

## Cost target

Initial target: ₹0 cash spend, using free tiers and local development.

Free plans have quotas, fair-use limits, eligibility rules and changing terms. This is
not a promise of unlimited service or zero cost at every scale.

## Proposed stack

| Need | Initial option | Cost target |
|---|---|---:|
| Android app | Kotlin + Jetpack Compose | ₹0 |
| Source hosting | GitHub public/private repo | Free tier |
| CI APK builds | GitHub Actions | Free minutes within quota |
| Auth/database/storage | Supabase Free | Free quota |
| App distribution | GitHub Releases/artifacts | Free tier |
| Design | Compose + locally-created assets | ₹0 |
| Domain | Use GitHub/project links initially | ₹0 |

## Operating rules

- Do not add paid APIs or subscriptions without explicit approval.
- Do not use a paid AI API for core app functionality.
- Do not commit API keys, service-role keys, signing keys or passwords.
- Monitor free-tier usage and configure limits/alerts where available.
- Keep media upload size and video duration constrained in the MVP.
- Add rate limiting, spam controls and moderation before public onboarding.
- Back up schema and migration files in Git.
- Do not promise millions of users on free infrastructure.

## Important release costs

Publishing on Google Play may require a developer account fee. For a ₹0 launch, distribute
a signed APK through a trusted project website or GitHub Releases while following Android
security and distribution requirements. A production signing key must be securely backed up.
