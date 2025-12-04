create database if not exists shop;
use shop;

create table products(
id int primary key auto_increment,
name varchar(30) not null,
price float not null,
quantity int not null);

select * from products;