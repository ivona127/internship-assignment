create database users;

create table user(
	id int not null auto_increment primary key,
    first_name varchar(15) not null,
    last_name varchar(15) not null,
    email varchar(25) not null unique,
    password varchar(50) not null,
    role enum('admin', 'user')
);

insert into user(firs_name, last_name, email, password, role) value ("Ivona", "Valcheva", "ivona12717@gmail.com", "TGlsaUBQZXNoZXZhMTIzNDU=",'admin');
