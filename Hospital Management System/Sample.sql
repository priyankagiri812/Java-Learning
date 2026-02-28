create database hospital;

show tables;
use hospital;

create table patients (
ID INT auto_increment primary key,
Name varchar(255) not null,
Age INT not null,
Gender varchar(255) not null,
Address varchar(255) not null
);

create table doctors (
ID INT auto_increment primary key,
Name varchar(255) not null,
Age INT not null,
Specialization varchar(255),
Gender varchar(255) not null
);

insert into doctors(ID, Name, Age, Specialization, Gender) values(001,"Vishrant Bharati",45,"Cardiologist","Male");
insert into doctors(ID, Name, Age, Specialization, Gender) values(002,"Omkar Giri",32,"Orthodontist","Male");
insert into doctors(ID, Name, Age, Specialization, Gender) values(003,"Mayur Giri",28,"Dentist","Male");

create table appointments (
ID INT auto_increment primary key,
patient_id int not null,
doctor_id INT not null,
appointment_date DATE not null,
foreign key (patient_id) references patients(ID),
foreign key (doctor_id) references doctors(ID)
);

select * from patients;
select * from doctors;
select * from appointments;