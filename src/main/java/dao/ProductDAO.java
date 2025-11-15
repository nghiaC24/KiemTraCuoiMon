package dao;

import context.DbContext;
import model.Product;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    // Lấy tất cả products
    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM SanPham";

        try {
            Connection conn = new DbContext().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product();
                p.setMaSP(rs.getInt("MaSP"));
                p.setTenSP(rs.getString("TenSP"));
                p.setDonGia(rs.getDouble("DonGia"));
                p.setHinh(rs.getString("Hinh"));
                p.setMaLoai(rs.getInt("MaLoai"));
                p.setNgayCapNhat(rs.getDate("NgayCapNhat"));
                p.setKhuyenMai(rs.getBoolean("KhuyenMai"));
                list.add(p);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Error in getAllProducts: " + e.getMessage());
        }

        return list;
    }

    // Lấy products theo CategoryID
    public List<Product> getProductsByCategoryID(int maLoai) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM SanPham WHERE MaLoai = ?";

        try {
            Connection conn = new DbContext().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, maLoai);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product();
                p.setMaSP(rs.getInt("MaSP"));
                p.setTenSP(rs.getString("TenSP"));
                p.setDonGia(rs.getDouble("DonGia"));
                p.setHinh(rs.getString("Hinh"));
                p.setMaLoai(rs.getInt("MaLoai"));
                p.setNgayCapNhat(rs.getDate("NgayCapNhat"));
                p.setKhuyenMai(rs.getBoolean("KhuyenMai"));
                list.add(p);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Error in getProductsByCategoryID: " + e.getMessage());
        }

        return list;
    }

    // Lấy product theo ID
    public Product getProductByID(int id) {
        String sql = "SELECT * FROM SanPham WHERE MaSP = ?";

        try {
            Connection conn = new DbContext().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Product p = new Product();
                p.setMaSP(rs.getInt("MaSP"));
                p.setTenSP(rs.getString("TenSP"));
                p.setDonGia(rs.getDouble("DonGia"));
                p.setHinh(rs.getString("Hinh"));
                p.setMaLoai(rs.getInt("MaLoai"));
                p.setNgayCapNhat(rs.getDate("NgayCapNhat"));
                p.setKhuyenMai(rs.getBoolean("KhuyenMai"));

                rs.close();
                ps.close();
                conn.close();
                return p;
            }

        } catch (Exception e) {
            System.out.println("Error in getProductByID: " + e.getMessage());
        }

        return null;
    }

    // Tìm kiếm sản phẩm theo tên
    public List<Product> searchProducts(String keyword) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM SanPham WHERE TenSP LIKE ?";

        try {
            Connection conn = new DbContext().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product();
                p.setMaSP(rs.getInt("MaSP"));
                p.setTenSP(rs.getString("TenSP"));
                p.setDonGia(rs.getDouble("DonGia"));
                p.setHinh(rs.getString("Hinh"));
                p.setMaLoai(rs.getInt("MaLoai"));
                p.setNgayCapNhat(rs.getDate("NgayCapNhat"));
                p.setKhuyenMai(rs.getBoolean("KhuyenMai"));
                list.add(p);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Error in searchProducts: " + e.getMessage());
        }

        return list;
    }

    // Test DAO
    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();

        // Test lấy tất cả products
        List<Product> list = dao.getAllProducts();
        System.out.println("=== Danh sách SanPham ===");
        for (Product p : list) {
            System.out.println(p);
        }

        System.out.println("\n=== SanPham của MaLoai 1 (Tập luyện) ===");
        List<Product> tapLuyenProducts = dao.getProductsByCategoryID(1);
        for (Product p : tapLuyenProducts) {
            System.out.println(p);
        }
    }
}

