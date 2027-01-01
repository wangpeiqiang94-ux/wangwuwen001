create table if not exists public.rihe_v1 (
 owner uuid primary key default auth.uid() references auth.users on delete cascade,
 body jsonb not null,
 rev integer not null default 1
);
alter table public.rihe_v1 enable row level security;
revoke all on public.rihe_v1 from anon, authenticated;
grant select,insert,update on public.rihe_v1 to authenticated;
drop policy if exists rihe_self on public.rihe_v1;
create policy rihe_self on public.rihe_v1 for all to authenticated
using (owner = auth.uid()) with check (owner = auth.uid());
