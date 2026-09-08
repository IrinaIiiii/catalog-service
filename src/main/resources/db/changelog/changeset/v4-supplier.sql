create table if not exists suppliers(
    id UUID primary key default gen_random_uuid(),
    name varchar(150) not null,
    email varchar(150) not null,
    phone varchar(150) not null
);

