create table if not exists categories(
    id UUID primary key default gen_random_uuid(),
    name varchar(150) not null,
    category_id UUID,

    FOREIGN KEY (category_id) REFERENCES categories(id)
);