create table if not exists products(
    id UUID primary key default gen_random_uuid(),
    name varchar(50) not null,
    description varchar(150),
    price bigint not null,
    created_at timestamp not null,
    product_status varchar(10) not null,
    category_id UUID,

    FOREIGN KEY (category_id) REFERENCES categories(id)

);



