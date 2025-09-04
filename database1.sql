CREATE DATABASE bms;
SHOW DATABASES;
USE bms;

CREATE TABLE signup(
form_no VARCHAR(4),
name VARCHAR(50),
father_name VARCHAR(50),
dob VARCHAR(20),
gender VARCHAR(6),
email_address VARCHAR(100),
marital_status VARCHAR(9),
address VARCHAR(100),
city VARCHAR(50),
state VARCHAR(50),
pin_code VARCHAR(10)
);

CREATE TABLE signuptwo(
form_no VARCHAR(4),
relegion VARCHAR(10),
category VARCHAR(10),
occupation VARCHAR(15),
education VARCHAR(20),
pan_no VARCHAR(20),
aadhar_no VARCHAR(20),
sinior_citizen VARCHAR(5),
existing_account VARCHAR(5),
income VARCHAR(20)
);

CREATE TABLE signupthree(
form_no VARCHAR(4),
Account_type VARCHAR(30),
card_no VARCHAR(16),
pin_no VARCHAR(4),
Service_required VARCHAR(120),
declaration VARCHAR(10)
);

CREATE TABLE login(
form_no VARCHAR(4),
card_no VARCHAR(16),
pin_no VARCHAR(4)
);

CREATE TABLE bank(
pin_no VARCHAR(4),
date VARCHAR(50),
type VARCHAR(20),
ammount VARCHAR(10)
);

SHOW TABLES;

SELECT * FROM signup;

SELECT * FROM signuptwo;

SELECT * FROM signupthree;

SELECT * FROM login;

SELECT * FROM bank;