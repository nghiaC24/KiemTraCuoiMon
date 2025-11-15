package controller;

import dao.CategoryDAO;
import dao.ProductDAO;
import model.Category;
import model.Product;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProductServlet", urlPatterns = {"/product"})
public class ProductServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Set encoding
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        // Lấy tham số categoryID từ URL (nếu có)
        String categoryID = request.getParameter("cid");
        
        ProductDAO productDAO = new ProductDAO();
        CategoryDAO categoryDAO = new CategoryDAO();
        
        List<Product> listProducts;
        List<Category> listCategories = categoryDAO.getAllCategories();
        
        // Nếu có categoryID thì lọc theo category, không thì lấy tất cả
        if (categoryID != null && !categoryID.isEmpty()) {
            int cid = Integer.parseInt(categoryID);
            listProducts = productDAO.getProductsByCategoryID(cid);
        } else {
            listProducts = productDAO.getAllProducts();
        }
        
        // Gửi dữ liệu sang JSP
        request.setAttribute("listP", listProducts);
        request.setAttribute("listC", listCategories);
        request.setAttribute("selectedCid", categoryID);
        
        // Forward sang product.jsp
        request.getRequestDispatcher("product.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}

