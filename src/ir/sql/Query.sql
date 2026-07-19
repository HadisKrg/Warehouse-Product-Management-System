create table product(
id BIGSERIAL primary key ,
name VARCHAR not null ,
price DECIMAL not null ,
quantity INTEGER not null
);

create table supplier(
id BIGSERIAL primary key ,
company_name VARCHAR not null ,
phone VARCHAR not null );
