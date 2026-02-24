create database Quan_ly_nhan_su;
Go

use Quan_ly_nhan_su

Go

create table PhongBan(
	MaPB int identity(1,1) primary key not null,
	TenPB nvarchar (50) not null
);

create table NhanVien(
	MaNV int identity(1,1) primary key not null, 
	HoTen nvarchar (50) not null,
	NgaySinh date not null,
	GioiTinh nvarchar (10) check (GioiTinh in (N'Nam', N'Nữ')),
	HinhAnh nvarchar (255), 

	MaPB int not null,
	CONSTRAINT FK_NhanVien_PhongBan
	FOREIGN KEY (MaPB) REFERENCES PhongBan(MaPB)
);

-- Bảng Luong: MaLuong (PK), MaNV (FK), LuongCoBan, HeSoLuong, PhuCap, Thang, Nam.


Create table Luong (
	MaLuong int identity(1,1) primary key not null,

	MaNV int not null,
	Constraint FK_Luong_NhanVien
	foreign key (MaNV) references NhanVien(MaNV),

	LuongCoBan Decimal (18,2) not null,

	HeSoLuong float not null check (HeSoLuong > 0),
	PhuCap Decimal(18,2) default 0,
	Thang int check (Thang Between 1 and 12),
	Nam int check (Nam > 1600) ,

	CONSTRAINT UQ_Luong_MaNV_Thang_Nam
        UNIQUE (MaNV, Thang, Nam)
);


CREATE TABLE NguoiDung (
    TenDangNhap VARCHAR(50) PRIMARY KEY,
    MatKhau VARCHAR(50) NOT NULL,
    VaiTro NVARCHAR(20) NOT NULL
        CHECK (VaiTro IN (N'Admin', N'Nhân viên')),
    MaNV INT NOT NULL,

    CONSTRAINT FK_NguoiDung_NhanVien
        FOREIGN KEY (MaNV) REFERENCES NhanVien(MaNV)
);


INSERT INTO PhongBan (TenPB) VALUES
    (N'Phòng Nhân Sự'),
    (N'Phòng Kế Toán'),
    (N'Phòng Kỹ Thuật'),
    (N'Phòng Kinh Doanh');


INSERT INTO NhanVien (HoTen, NgaySinh, GioiTinh, HinhAnh, MaPB) VALUES
    (N'Nguyễn Văn An', '1998-05-12', N'Nam',  N'images/an.jpg', 1),
    (N'Trần Thị Bình', '1999-08-20', N'Nữ',  N'images/binh.jpg', 2),
    (N'Lê Văn Cường',  '1997-03-15', N'Nam',  N'images/cuong.jpg', 3),
    (N'Phạm Thị Dung', '2000-11-02', N'Nữ',  N'images/dung.jpg', 4);

INSERT INTO Luong (MaNV, LuongCoBan, HeSoLuong, PhuCap, Thang, Nam) VALUES
    (1, 5000000, 2.5,  500000, 1, 2025),
    (2, 4500000, 2.3,  300000, 1, 2025),
    (3, 6000000, 2.8, 1000000, 1, 2025),
    (4, 5500000, 2.6,  700000, 1, 2025);



INSERT INTO NguoiDung (TenDangNhap, MatKhau, VaiTro, MaNV) VALUES
    ('admin', '123456', N'Admin', 1),
    ('binhkt', '123456', N'Nhân viên', 2),
    ('cuongkt', '123456', N'Nhân viên', 3),
    ('dungkd', '123456', N'Nhân viên', 4);


select * from NhanVien


SELECT pb.TenPB, 
       COUNT(nv.MaNV) AS SoLuongNV, 
       SUM(l.LuongCoBan * l.HeSoLuong + l.PhuCap) AS TongLuong
FROM PhongBan pb
LEFT JOIN NhanVien nv ON pb.MaPB = nv.MaPB
LEFT JOIN Luong l ON nv.MaNV = l.MaNV
GROUP BY pb.TenPB;


Select * from NhanVien 
join Luong on NhanVien.MaNV = Luong.MaNV


update NhanVien set  HinhAnh = 'images/person8.jpg' where MaNV = 2


SELECT definition 
FROM sys.check_constraints 
WHERE name = 'CK__Luong__HeSoLuong__3F466844';


update NhanVien set HinhAnh = 'person7.jpg' where MaNV = 4