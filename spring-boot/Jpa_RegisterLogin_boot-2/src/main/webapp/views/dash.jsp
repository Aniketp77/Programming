<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Flipkart Dashboard Clone</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Poppins', sans-serif;
        }
        body {
            background-color: #f1f3f6;
            overflow-x: hidden;
        }
        .navbar {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 15px 20px;
            background-color: #2874f0;
            color: white;
            position: fixed;
            width: 100%;
            top: 0;
            z-index: 1000;
        }
        .navbar .logo {
            font-size: 22px;
            font-weight: bold;
        }
        .search-bar {
            flex-grow: 1;
            margin: 0 15px;
        }
        .search-bar input {
            width: 100%;
            padding: 8px;
            border: none;
            border-radius: 4px;
        }
        .cart {
            font-size: 18px;
            cursor: pointer;
        }
        .logout {
            font-size: 18px;
            cursor: pointer;
            margin-left: 15px;
            background: red;
            padding: 5px 10px;
            border-radius: 5px;
            text-decoration : none;
        }
        .categories {
            display: flex;
            justify-content: space-around;
            background: white;
            padding: 15px 0;
            box-shadow: 0px 4px 6px rgba(0, 0, 0, 0.1);
            margin-top: 60px;
        }
        .categories div {
            position: relative;
            cursor: pointer;
            font-weight: 600;
            padding: 10px;
            transition: background-color 0.3s ease;
        }
        .categories div:hover {
            background-color: #e0e0e0;
            border-radius: 5px;
        }
        .dropdown {
            display: none;
            position: absolute;
            background: white;
            box-shadow: 0px 4px 6px rgba(0, 0, 0, 0.1);
            min-width: 150px;
            top: 35px;
            left: 0;
            padding: 10px;
            opacity: 0;
            transition: opacity 0.3s ease-in-out;
        }
        .categories div:hover .dropdown {
            display: block;
            opacity: 1;
        }
        .products {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 20px;
            padding: 20px;
            margin-top: 20px;
        }
        .product-card {
            background: white;
            padding: 15px;
            border-radius: 8px;
            box-shadow: 0px 4px 6px rgba(0, 0, 0, 0.1);
            text-align: center;
        }
        .product-card img {
            width: 100%;
            height: auto;
            border-radius: 5px;
        }
        .product-card h3 {
            margin: 10px 0;
            font-size: 16px;
        }
        .product-card p {
            color: green;
            font-weight: bold;
        }
        .scrolling-container {
            height: 80vh;
            overflow-y: scroll;
            padding: 20px;
        }
    </style>
</head>
<body>
    <div class="navbar">
        <div class="logo">Flipkart</div>
        <div class="search-bar">
            <input type="text" placeholder="Search for products, brands and more">
        </div>
        <div class="cart">🛒 Cart</div>
         <a href="logout" class="logout" type="button" >🚪 Logout</a>
    </div>
    <div class="categories">
        <div>Electronics
            <div class="dropdown">
                <p>Laptops</p>
                <p>Mobiles</p>
                <p>Cameras</p>
            </div>
        </div>
        <div>Fashion
            <div class="dropdown">
                <p>Men</p>
                <p>Women</p>
                <p>Kids</p>
            </div>
        </div>
        <div>Home & Furniture
            <div class="dropdown">
                <p>Furniture</p>
                <p>Decor</p>
                <p>Lighting</p>
            </div>
        </div>
        <div>Appliances
            <div class="dropdown">
                <p>TVs</p>
                <p>Refrigerators</p>
                <p>Washing Machines</p>
            </div>
        </div>
        <div>Grocery
            <div class="dropdown">
                <p>Vegetables</p>
                <p>Fruits</p>
                <p>Dairy</p>
            </div>
        </div>
        <div>Mobiles
            <div class="dropdown">
                <p>Samsung</p>
                <p>Apple</p>
                <p>OnePlus</p>
            </div>
        </div>
    </div>
    <div class="scrolling-container">
        <div class="products">
            <div class="product-card">
                <img src="https://via.placeholder.com/150" alt="Laptop">
                <h3>Laptop</h3>
                <p>$499</p>
            </div>
            <div class="product-card">
                <img src="https://via.placeholder.com/150" alt="Smartphone">
                <h3>Smartphone</h3>
                <p>$299</p>
            </div>
            <div class="product-card">
                <img src="https://via.placeholder.com/150" alt="Headphones">
                <h3>Headphones</h3>
                <p>$99</p>
            </div>
            <div class="product-card">
                <img src="https://via.placeholder.com/150" alt="Smartwatch">
                <h3>Smartwatch</h3>
                <p>$199</p>
            </div>
            <div class="product-card">
                <img src="https://via.placeholder.com/150" alt="Camera">
                <h3>Camera</h3>
                <p>$399</p>
            </div>
        </div>
    </div>
</body>
</html>

