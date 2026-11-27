-- LOOP starter schema for Supabase PostgreSQL.
-- Review and test all RLS policies before any public deployment.
create extension if not exists pgcrypto;

create table if not exists public.profiles (
    id uuid primary key references auth.users(id) on delete cascade,
    username text unique not null check (char_length(username) between 3 and 30),
    display_name text not null default '',
    bio text not null default '' check (char_length(bio) <= 160),
    avatar_path text,
    is_private boolean not null default false,
    created_at timestamptz not null default now()
);

create table if not exists public.posts (
    id uuid primary key default gen_random_uuid(),
    author_id uuid not null references public.profiles(id) on delete cascade,
    caption text not null default '' check (char_length(caption) <= 2200),
    media_path text not null,
    media_type text not null check (media_type in ('image', 'video')),
    visibility text not null default 'public'
        check (visibility in ('public', 'followers', 'private')),
    created_at timestamptz not null default now()
);

create table if not exists public.follow_requests (
    requester_id uuid not null references public.profiles(id) on delete cascade,
    requested_id uuid not null references public.profiles(id) on delete cascade,
    status text not null default 'pending' check (status in ('pending', 'accepted', 'rejected')),
    created_at timestamptz not null default now(),
    primary key (requester_id, requested_id),
    check (requester_id <> requested_id)
);

create table if not exists public.follows (
    follower_id uuid not null references public.profiles(id) on delete cascade,
    followed_id uuid not null references public.profiles(id) on delete cascade,
    created_at timestamptz not null default now(),
    primary key (follower_id, followed_id),
    check (follower_id <> followed_id)
);

create table if not exists public.likes (
    user_id uuid not null references public.profiles(id) on delete cascade,
    post_id uuid not null references public.posts(id) on delete cascade,
    created_at timestamptz not null default now(),
    primary key (user_id, post_id)
);

create table if not exists public.comments (
    id uuid primary key default gen_random_uuid(),
    post_id uuid not null references public.posts(id) on delete cascade,
    author_id uuid not null references public.profiles(id) on delete cascade,
    body text not null check (char_length(body) between 1 and 2000),
    created_at timestamptz not null default now()
);

create table if not exists public.saved_posts (
    user_id uuid not null references public.profiles(id) on delete cascade,
    post_id uuid not null references public.posts(id) on delete cascade,
    created_at timestamptz not null default now(),
    primary key (user_id, post_id)
);

create table if not exists public.blocks (
    blocker_id uuid not null references public.profiles(id) on delete cascade,
    blocked_id uuid not null references public.profiles(id) on delete cascade,
    created_at timestamptz not null default now(),
    primary key (blocker_id, blocked_id),
    check (blocker_id <> blocked_id)
);

create table if not exists public.reports (
    id uuid primary key default gen_random_uuid(),
    reporter_id uuid not null references public.profiles(id) on delete cascade,
    target_type text not null check (target_type in ('profile', 'post', 'comment', 'message')),
    target_id uuid not null,
    reason text not null check (char_length(reason) between 3 and 1000),
    status text not null default 'pending'
        check (status in ('pending', 'reviewing', 'resolved', 'dismissed')),
    created_at timestamptz not null default now()
);

create table if not exists public.conversations (
    id uuid primary key default gen_random_uuid(),
    created_at timestamptz not null default now()
);

create table if not exists public.conversation_members (
    conversation_id uuid not null references public.conversations(id) on delete cascade,
    user_id uuid not null references public.profiles(id) on delete cascade,
    joined_at timestamptz not null default now(),
    primary key (conversation_id, user_id)
);

-- Ciphertext only. Message plaintext and private keys must never be stored here.
create table if not exists public.encrypted_messages (
    id uuid primary key default gen_random_uuid(),
    conversation_id uuid not null references public.conversations(id) on delete cascade,
    sender_id uuid not null references public.profiles(id) on delete cascade,
    ciphertext text not null,
    protocol_version text not null,
    created_at timestamptz not null default now()
);

alter table public.profiles enable row level security;
alter table public.posts enable row level security;
alter table public.follow_requests enable row level security;
alter table public.follows enable row level security;
alter table public.likes enable row level security;
alter table public.comments enable row level security;
alter table public.saved_posts enable row level security;
alter table public.blocks enable row level security;
alter table public.reports enable row level security;
alter table public.conversations enable row level security;
alter table public.conversation_members enable row level security;
alter table public.encrypted_messages enable row level security;

-- Starter policies only. More restrictive profile/follower visibility rules are needed
-- before private accounts and follower-only content can be released.
create policy "profiles_select_authenticated" on public.profiles
for select to authenticated using (true);
create policy "profiles_insert_self" on public.profiles
for insert to authenticated with check (auth.uid() = id);
create policy "profiles_update_self" on public.profiles
for update to authenticated using (auth.uid() = id) with check (auth.uid() = id);

create policy "posts_select_public_or_owner" on public.posts
for select to authenticated using (visibility = 'public' or author_id = auth.uid());
create policy "posts_insert_owner" on public.posts
for insert to authenticated with check (author_id = auth.uid());
create policy "posts_update_owner" on public.posts
for update to authenticated using (author_id = auth.uid()) with check (author_id = auth.uid());
create policy "posts_delete_owner" on public.posts
for delete to authenticated using (author_id = auth.uid());

create policy "follow_requests_select_participant" on public.follow_requests
for select to authenticated using (requester_id = auth.uid() or requested_id = auth.uid());
create policy "follow_requests_insert_requester" on public.follow_requests
for insert to authenticated with check (requester_id = auth.uid());
create policy "follow_requests_update_recipient" on public.follow_requests
for update to authenticated using (requested_id = auth.uid()) with check (requested_id = auth.uid());

create policy "follows_select_authenticated" on public.follows
for select to authenticated using (true);
create policy "follows_insert_self" on public.follows
for insert to authenticated with check (follower_id = auth.uid());
create policy "follows_delete_self" on public.follows
for delete to authenticated using (follower_id = auth.uid());

create policy "likes_select_authenticated" on public.likes
for select to authenticated using (true);
create policy "likes_insert_self" on public.likes
for insert to authenticated with check (user_id = auth.uid());
create policy "likes_delete_self" on public.likes
for delete to authenticated using (user_id = auth.uid());

create policy "comments_select_authenticated" on public.comments
for select to authenticated using (true);
create policy "comments_insert_self" on public.comments
for insert to authenticated with check (author_id = auth.uid());
create policy "comments_delete_self" on public.comments
for delete to authenticated using (author_id = auth.uid());

create policy "saved_posts_owner_all" on public.saved_posts
for all to authenticated using (user_id = auth.uid()) with check (user_id = auth.uid());

create policy "blocks_owner_all" on public.blocks
for all to authenticated using (blocker_id = auth.uid()) with check (blocker_id = auth.uid());

create policy "reports_insert_self" on public.reports
for insert to authenticated with check (reporter_id = auth.uid());
create policy "reports_select_self" on public.reports
for select to authenticated using (reporter_id = auth.uid());

create policy "conversation_members_select_self" on public.conversation_members
for select to authenticated using (user_id = auth.uid());

create policy "conversations_select_member" on public.conversations
for select to authenticated using (
    exists (
        select 1 from public.conversation_members cm
        where cm.conversation_id = id and cm.user_id = auth.uid()
    )
);

create policy "encrypted_messages_select_member" on public.encrypted_messages
for select to authenticated using (
    exists (
        select 1 from public.conversation_members cm
        where cm.conversation_id = conversation_id and cm.user_id = auth.uid()
    )
);
create policy "encrypted_messages_insert_member_sender" on public.encrypted_messages
for insert to authenticated with check (
    sender_id = auth.uid()
    and exists (
        select 1 from public.conversation_members cm
        where cm.conversation_id = conversation_id and cm.user_id = auth.uid()
    )
);

-- IMPORTANT:
-- 1. These are starter policies, not a production-complete authorization model.
-- 2. Private/follower-only visibility, block filtering, membership creation,
--    group membership changes and storage object access need server-side design.
-- 3. Configure private Supabase Storage buckets and storage.objects RLS separately.
-- 4. Never place the Supabase service_role key in the Android app.
