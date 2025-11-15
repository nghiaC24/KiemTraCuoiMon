<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!--nhung noi dung header.jsp-->
<jsp:include page="shared/header.jsp" />
<!--nhung noi dung nav.jsp-->
<jsp:include page="shared/nav.jsp" />

<section class="bg-body-secondary text-center">
    <div class="container">
        <h1 class="jumbotron-heading text-muted">Kết quả tìm kiếm</h1>
        <p class="lead text-muted mb-0">
            <c:if test="${keyword != null && !keyword.isEmpty()}">
                Tìm kiếm: "<strong>${keyword}</strong>"
            </c:if>
        </p>
    </div>
</section>

<div class="container mt-4" id="main-content">
    <div class="row">
        <div class="col-sm-2">
            <jsp:include page="shared/category.jsp" />             
        </div>
        <div class="col-sm-10">          
            <div class="row">                 
                <div class="col-sm-12">
                    <c:if test="${listP.size() == 0}">
                        <div class="alert alert-warning text-center">
                            <h4>Không tìm thấy sản phẩm nào!</h4>
                            <p>Vui lòng thử lại với từ khóa khác.</p>
                            <a href="product" class="btn btn-primary">Xem tất cả sản phẩm</a>
                        </div>
                    </c:if>
                    
                    <c:if test="${listP.size() > 0}">
                        <h4 class="alert alert-success">
                            Tìm thấy ${listP.size()} sản phẩm
                        </h4>
                        <div class="row">   
                            <!-- Lặp qua danh sách sản phẩm -->
                            <c:forEach items="${listP}" var="p">
                                <div class="col-12 col-md-6 col-lg-4">
                                    <div class="card mb-2">
                                        <div class="card-header">
                                            ${p.tenSP}
                                            <c:if test="${p.khuyenMai}">
                                                <span class="badge bg-danger">Khuyến mãi</span>
                                            </c:if>
                                        </div>
                                        <div class="card-body">
                                            <img class="card-img" src="assets/images/products/${p.hinh}" alt="${p.tenSP}">                         
                                        </div>
                                        <div class="card-footer">
                                            <div class="row">
                                                <div class="col">
                                                    <p class="btn btn-danger btn-block">
                                                        <fmt:formatNumber value="${p.donGia}" pattern="#,###" /> đ
                                                    </p>
                                                </div>
                                                <div class="col">
                                                    <button class="btn btn-success btn-block" disabled>
                                                        <i class="bi bi-cart-plus"></i> Giỏ hàng
                                                    </button>
                                                </div>
                                            </div>
                                        </div>
                                    </div>              
                                </div>
                            </c:forEach>
                        </div>
                    </c:if>
                </div>
            </div>              
        </div>
    </div>
</div><!-- /.container -->

<!--nhung noi dung footer.jsp-->
<jsp:include page="shared/footer.jsp" />

