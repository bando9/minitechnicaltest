-- question 5
-- drop database IF EXISTS koda_tech;
-- create database koda_tech;

create table customers(
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name varchar(100) not null
);

insert into customers (name) values
    ('Ana'), ('Budi'), ('Citra'), ('Dimas'), ('Eka'), ('Fajar');

create table products (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(100) not null,
    category VARCHAR(100) not null,
    price bigint NOT NULL,

    CONSTRAINT chk_products
        CHECK (price >= 0)
);

insert into products (name, category, price) VALUES
    ('Keyboard', 'Accessories', 300000),
    ('Mouse', 'Accessories', 150000),
    ('Headset', 'Accessories', 450000),
    ('Monitor', 'Electronics', 1500000),
    ('Webcam', 'Electronics', 500000),
    ('Laptop', 'Electronics', 7000000),
    ('USB Cable', 'Accessories', 50000);


create table orders(
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    customer_id bigint not null,
    status VARCHAR(20) NOT NULL,

    CONSTRAINT fk_orders_customer
        FOREIGN KEY (customer_id) REFERENCES customers(id),
    CONSTRAINT chk_orders_status 
        CHECK (status IN ('COMPLETED', 'CANCELLED', 'PENDING'))
);

INSERT into orders (customer_id, status) VALUES
    (1,'COMPLETED'),
    (1,'COMPLETED'),
    (2,'COMPLETED'),
    (3,'CANCELLED'),
    (2,'COMPLETED'),
    (5,'PENDING'),
    (6,'COMPLETED');

create table order_items(
    order_id BIGINT,
    product_id bigint,
    quantity int not null, 
    unit_price bigint not null,

    CONSTRAINT chk_order_items_quantity
        CHECK (quantity > 0),
    CONSTRAINT chk_order_items_price
        CHECK (unit_price >= 0),
    CONSTRAINT fk_order_items_order
        FOREIGN KEY (order_id) REFERENCES  orders (id),
    CONSTRAINT fk_order_items_product
        FOREIGN KEY (product_id) REFERENCES products (id)
);

CREATE INDEX idx_order_items_order_product ON order_items (product_id, order_id);

INSERT INTO order_items (order_id, product_id, quantity, unit_price) VALUES
    (1,1,1,300000),
    (1,2,2,150000),
    (2,4,1,1500000),
    (3,3,2,450000),
    (3,5,1,500000),
    (4,4,2,1500000),
    (5,2,2,150000),
    (6,6,1,7000000),
    (7,7,2,50000);

-- question 6

select o.id, c.name, sum(oi.quantity * oi.unit_price) as total_spent
from customers c
join  orders o ON o.customer_id = c.id
join order_items oi on oi.order_id = o.id
where o.status = 'COMPLETED'
group by o.id, c.name
order by o.id asc;


-- question 7

select c.id, c.name, sum(oi.quantity*oi.unit_price) as total_spending
from customers c
join orders o on o.customer_id = c.id
join order_items oi on oi.order_id=o.id
where o.status = 'COMPLETED'
group by c.id, c.name
having sum(oi.quantity*oi.unit_price) > 1000000
order by total_spending DESC,
        c.id asc;


-- question 8

select p.id, p.name, p.price 
from products p
where price > (
    select avg(price)
    from products
)
order by price desc;


-- question 9

select c.id, c.name
from customers c
where not EXISTS (
    select 1 
    from orders o
    join order_items oi on oi.order_id = o.id
    where o.customer_id = c.id
        and o.status = 'COMPLETED'
) 
order by c.id asc;


-- question 10

with best_selling as (
    select p.category as category, p.name, sum(oi.quantity) as total_sold
    from products p
    join order_items oi ON oi.product_id = p.id
    join orders o on o.id = oi.order_id
    where o.status = 'COMPLETED'
    group by p.category, p.name
)
select category, name, total_sold
from best_selling bs1
where total_sold = (
    select max(total_sold)
    from best_selling bs2
    where bs2.category = bs1.category
)
group by category,name,total_sold
order by category asc,
     name asc;

select * from customers;
select * from orders;