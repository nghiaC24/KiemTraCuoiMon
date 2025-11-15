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

@WebServlet(name = "SearchServlet", urlPatterns = {"/search"})
public class SearchServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Set encoding
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        // Lấy từ khóa tìm kiếm
        String keyword = request.getParameter("keyword");
        
        ProductDAO productDAO = new ProductDAO();
        CategoryDAO categoryDAO = new CategoryDAO();
        
        List<Product> listProducts;
        List<Category> listCategories = categoryDAO.getAllCategories();
        
        // Nếu có từ khóa thì tìm kiếm, không thì lấy tất cả
        if (keyword != null && !keyword.trim().isEmpty()) {
            listProducts = productDAO.searchProducts(keyword.trim());
        } else {
            listProducts = productDAO.getAllProducts();
        }
        
        // Gửi dữ liệu sang JSP
        request.setAttribute("listP", listProducts);
        request.setAttribute("listC", listCategories);
        request.setAttribute("keyword", keyword);
        
        // Forward sang search.jsp
        request.getRequestDispatcher("search.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}

