package dao;

import context.DbContext;
import model.Category;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAO {

    // Lấy tất cả categories
    public List<Category> getAllCategories() {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM TheLoai";

        try {
            Connection conn = new DbContext().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Category c = new Category();
                c.setMaLoai(rs.getInt("MaLoai"));
                c.setTenLoai(rs.getString("TenLoai"));
                list.add(c);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            System.out.println("Error in getAllCategories: " + e.getMessage());
        }

        return list;
    }

    // Lấy category theo ID
    public Category getCategoryByID(int id) {
        String sql = "SELECT * FROM TheLoai WHERE MaLoai = ?";

        try {
            Connection conn = new DbContext().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Category c = new Category();
                c.setMaLoai(rs.getInt("MaLoai"));
                c.setTenLoai(rs.getString("TenLoai"));

                rs.close();
                ps.close();
                conn.close();
                return c;
            }

        } catch (Exception e) {
            System.out.println("Error in getCategoryByID: " + e.getMessage());
        }

        return null;
    }

    // Test DAO
    public static void main(String[] args) {
        CategoryDAO dao = new CategoryDAO();

        // Test lấy tất cả categories
        List<Category> list = dao.getAllCategories();
        System.out.println("=== Danh sách TheLoai ===");
        for (Category c : list) {
            System.out.println(c);
        }
    }
}

