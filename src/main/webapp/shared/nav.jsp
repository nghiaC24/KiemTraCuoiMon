<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<nav class="navbar navbar-expand-lg bg-primary" data-bs-theme="dark">
  <div class="container">
    <a class="navbar-brand" href="home"></a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarColor01" aria-controls="navbarColor01" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="navbarColor01">
      <ul class="navbar-nav me-auto">
        <li class="nav-item">
          <a class="nav-link" href="home">TRANG CHỦ</a>
        </li>
        <li class="nav-item">
          <a class="nav-link" href="product">SẢN PHẨM </a>
        </li>
      </ul>

      <!-- Form tìm kiếm -->
      <form class="d-flex" action="search" method="get">
        <input class="form-control me-2" type="search" name="keyword"
               placeholder="Tìm kiếm sản phẩm..." value="${keyword}">
        <button class="btn btn-outline-light" type="submit">
          <i class="bi bi-search"></i> Tìm
        </button>
      </form>
    </div>
  </div>
</nav>