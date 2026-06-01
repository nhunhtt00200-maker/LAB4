CREATE DATABASE UserRegistrationDB;
GO

USE UserRegistrationDB;
GO

CREATE TABLE users (
    id INT IDENTITY(1,1) PRIMARY KEY,
    ho_ten NVARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    tuoi INT,
    gioi_tinh NVARCHAR(10),
    chuyen_nganh NVARCHAR(100)
);
GO