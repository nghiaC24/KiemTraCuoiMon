<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="card mb-3">
    <h3 class="card-header">Danh Mục</h3>
        <div class="list-group">
            <a href="product" class="list-group-item list-group-item-action ${selectedCid == null ? 'active' : ''}">
                <i class="bi bi-arrow-right-circle"></i> Tất cả
            </a>
            <c:forEach items="${listC}" var="c">
                <a href="product?cid=${c.maLoai}" class="list-group-item list-group-item-action ${selectedCid == c.maLoai ? 'active' : ''}">
                    <i class="bi bi-arrow-right-circle"></i> ${c.tenLoai}
                </a>
            </c:forEach>
       </div>
</div>
