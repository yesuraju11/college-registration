drop SCHEMA if exists infycollege_db;
create SCHEMA infycollege_db;
use  infycollege_db;

create table teachers(
   teacher_id int auto_increment,
   name varchar(50) not null,
   email_id varchar(50) unique not null,
   contact varchar(15) not null,
   password varchar(20) not null,
   subject varchar(20) not null,
   department varchar(20) not null,
   designation varchar(20) not null,
   gender varchar(20) not null,
   experience varchar(20) not null,
   joining_date date not null,
   constraint teacher_id_pk primary key (teacher_id)
);

create table students(
   student_id int auto_increment,
   name varchar(50) not null,
   email_id varchar(50) unique not null,
   contact varchar(15) not null,
   password varchar(20) not null,
   courses varchar(20) not null,
   gender varchar(20) not null,
   dob date not null,
   joining_date date not null,
   year int not null,
   fee int not null,
   constraint student_id_pk primary key (student_id)
);

create table courses(
course_id int auto_increment,
course varchar(20) not null,
student_id int not null,
constraint course_id_pk primary key (course_id),
 FOREIGN KEY(student_id) references student(student_id)
);

insert into teachers values(1,'Mukesh','mukesh@gmail.com','9087654321','Muk@123','Computer','MCA','Teacher','Male','1','2025-06-05');
insert into teachers values(2,'Mani','mani@gmail.com','9087654324','Mani@123','Commers','MBA','Teacher','Male','1','2025-04-05');

insert into students values(1,'Raja','raja@gmail.com','7890654321','Raj@123','MCA','Male','2000-01-03','2025-05-04','1',25000);
insert into students values(2,'Pavan','pavan@gmail.com','7890654321','Rav@123','MBA','Male','2000-01-03','2025-05-04','1',25000);

select * from teachers;
select * from students;


