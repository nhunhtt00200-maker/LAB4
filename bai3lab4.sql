IF NOT EXISTS (SELECT * FROM sys.databases WHERE name = 'EmployeeDB')
BEGIN
    CREATE DATABASE EmployeeDB;
END
GO

USE EmployeeDB;
GO

IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'employees' AND type = 'U')
BEGIN
    CREATE TABLE employees (
        emp_code VARCHAR(50) PRIMARY KEY,
        full_name NVARCHAR(100) NOT NULL, 
        email VARCHAR(100) NOT NULL UNIQUE
    );
END
GO

INSERT INTO employees (emp_code, full_name, email) VALUES 
('NV001', N'Nguyen Van A', 'a@example.com'),
('NV002', N'Trần Thị B', 'b@example.com');
GO