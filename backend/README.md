# LOOP backend setup notes

Supabase is the proposed zero-budget backend for the early prototype.

`supabase/schema.sql` defines initial tables and starter RLS policies. It is not a complete
production authorization model.

Before connecting a client:
- Test policies with anonymous, owner, follower and non-follower accounts.
- Implement correct private-account and follower-only visibility.
- Filter blocked users in all relevant read/write paths.
- Implement safe follow-request acceptance/rejection.
- Configure private Storage buckets and storage.objects policies.
- Add upload limits, MIME validation, rate limits and abuse controls.
- Add account deletion and data export workflows.
- Keep the service-role key on a trusted server only.

Do not place backend credentials in source code. The Android app currently has no backend
connection.
