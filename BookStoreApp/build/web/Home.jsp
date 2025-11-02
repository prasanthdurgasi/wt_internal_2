<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>AMAZON Bookstore - Home</title>
    <link rel="stylesheet" href="styles/style1.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <!-- Top Header -->
    <header class="amazon-header d-flex align-items-center justify-content-between px-3 py-2">
        <div class="brand-name">Amazon</div>
        <form class="d-flex amazon-search" action="SearchServlet" method="get">
            <input class="form-control rounded-0" type="search" name="query" placeholder="Search Amazon.in">
            <button class="btn btn-warning rounded-0 px-3" type="submit">
                <img src="https://img.icons8.com/ios-filled/20/000000/search--v1.png"/>
            </button>
        </form>
        <a href="cart.jsp" class="cart-link text-white text-decoration-none d-flex align-items-center">
            <img src="https://img.icons8.com/material-rounded/24/ffffff/shopping-cart.png" alt="Cart">
        </a>
    </header>

    <!-- Navigation Bar -->
    <nav class="sub-nav">
        <a href="Home.jsp">Home</a>
        <a href="register.jsp">Register</a>
        <a href="login.jsp">Login</a>
        <a href="catalog.jsp">Books Catalog</a>
        <a href="cart.jsp">Shopping Cart</a>
    </nav>

    <!-- Carousel -->
    <main class="container-fluid p-0">
        <div id="carouselExampleIndicators" class="carousel slide" data-bs-ride="carousel">
            <div class="carousel-inner">
                <div class="carousel-item active">
                    <img src="https://images-na.ssl-images-amazon.com/images/G/31/img21/Fashion/Event/Jupiter_21/Wave1/AF_Page/PCheaders_1500x400/main-pc-header-without-prime._CB639979085_.jpg" class="d-block w-100" alt="Banner 1">
                </div>
                <div class="carousel-item">
                    <img src="https://www.india.com/wp-content/uploads/2023/07/amazon-poster.jpg" class="d-block w-100" alt="Banner 2">
                </div>
                <div class="carousel-item">
                    <img src="https://cdn.zeebiz.com/sites/default/files/2017/09/20/23943-amazon-official-website.jpg?im=FitAndFill=(1200,900)" class="d-block w-100" alt="Banner 3">
                </div>
            </div>
            <button class="carousel-control-prev" type="button" data-bs-target="#carouselExampleIndicators" data-bs-slide="prev">
                <span class="carousel-control-prev-icon"></span>
            </button>
            <button class="carousel-control-next" type="button" data-bs-target="#carouselExampleIndicators" data-bs-slide="next">
                <span class="carousel-control-next-icon"></span>
            </button>
        </div>
    </main>

    <!-- Footer -->
    <footer class="bg-dark text-white text-center p-3">
        <p>&copy; 2025 AMAZON Bookstore</p>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
