-- Tạo database ShopDB
USE master;
GO

-- Xóa database cũ nếu tồn tại
IF EXISTS (SELECT name FROM sys.databases WHERE name = 'ShopDB')
BEGIN
    ALTER DATABASE ShopDB SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE ShopDB;
END
GO

-- Tạo database mới
CREATE DATABASE ShopDB;
GO

USE ShopDB;
GO

-- Bảng Category (Danh mục sản phẩm)
CREATE TABLE Category (
    CategoryID INT PRIMARY KEY IDENTITY(1,1),
    CategoryName NVARCHAR(100) NOT NULL,
    Description NVARCHAR(255)
);
GO

-- Bảng Product (Sản phẩm)
CREATE TABLE Product (
    ProductID INT PRIMARY KEY IDENTITY(1,1),
    ProductName NVARCHAR(200) NOT NULL,
    Price DECIMAL(18,2) NOT NULL,
    Image NVARCHAR(255),
    Description NVARCHAR(500),
    CategoryID INT,
    FOREIGN KEY (CategoryID) REFERENCES Category(CategoryID)
);
GO

-- Thêm dữ liệu mẫu cho Category
INSERT INTO Category (CategoryName, Description) VALUES
(N'Nike', N'Giày thể thao Nike chính hãng'),
(N'Adidas', N'Giày thể thao Adidas chính hãng'),
(N'Puma', N'Giày thể thao Puma chính hãng'),
(N'Converse', N'Giày thể thao Converse chính hãng');
GO

-- Thêm dữ liệu mẫu cho Product
INSERT INTO Product (ProductName, Price, Image, Description, CategoryID) VALUES
(N'Nike Air Max 2024', 1990000, 'shoes.jpg', N'Giày Nike Air Max phiên bản mới nhất', 1),
(N'Nike Revolution 6', 1590000, 'shoes.jpg', N'Giày chạy bộ Nike Revolution', 1),
(N'Adidas Ultraboost', 2490000, 'shoes.jpg', N'Giày chạy bộ Adidas Ultraboost', 2),
(N'Adidas Superstar', 1790000, 'shoes.jpg', N'Giày Adidas Superstar classic', 2),
(N'Puma RS-X', 1690000, 'shoes.jpg', N'Giày Puma RS-X thời trang', 3),
(N'Puma Suede Classic', 1490000, 'shoes.jpg', N'Giày Puma Suede Classic', 3),
(N'Converse Chuck Taylor', 890000, 'shoes.jpg', N'Giày Converse Chuck Taylor All Star', 4),
(N'Converse One Star', 1190000, 'shoes.jpg', N'Giày Converse One Star', 4);
GO

-- Kiểm tra dữ liệu
SELECT * FROM Category;
SELECT * FROM Product;
GO

