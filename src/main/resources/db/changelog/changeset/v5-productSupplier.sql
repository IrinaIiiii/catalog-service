create table if not exists product_supplier(
    id UUID primary key default gen_random_uuid(),
    product_id UUID  not null,
    supplier_id UUID not null,
    supplier_price numeric not null,
    lead_time_Days int not null,

    FOREIGN KEY (product_id) REFERENCES products(id),
    FOREIGN KEY (supplier_id) REFERENCES suppliers(id)
);


