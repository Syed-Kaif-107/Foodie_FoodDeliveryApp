<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.List,com.foodie.model.menu"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" href="https://cdn-icons-png.flaticon.com/128/3063/3063829.png">
    <title>Foodie | Explore Our Menu</title>
    <style>
        :root {
            --primary: #ff4757;
            --secondary: #2f3542;
            --accent: #ffa502;
            --glass: rgba(255, 255, 255, 0.85);
            --shadow: 0 10px 30px rgba(0, 0, 0, 0.08);
            --success: #2ed573;
        }

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Inter', -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif;
        }

        body {
            background-color: #ffffff;
            background-image: 
                radial-gradient(at 0% 0%, hsla(353,100%,95%,1) 0, transparent 50%), 
                radial-gradient(at 50% 0%, hsla(20,100%,96%,1) 0, transparent 50%), 
                radial-gradient(at 100% 0%, hsla(339,100%,95%,1) 0, transparent 50%);
            background-attachment: fixed;
            color: var(--secondary);
            min-height: 100vh;
        }

        /* Navbar */
        nav {
            background: var(--glass);
            backdrop-filter: blur(10px);
            -webkit-backdrop-filter: blur(10px);
            padding: 18px 10%;
            display: flex;
            justify-content: space-between;
            align-items: center;
            position: sticky;
            top: 0;
            z-index: 1000;
            border-bottom: 1px solid rgba(255, 255, 255, 0.3);
        }

        .logo {
            font-size: 26px;
            font-weight: 800;
            color: var(--primary);
            letter-spacing: -1px;
            text-decoration: none;
        }

        .nav-links {
            display: flex;
            list-style: none;
            gap: 35px;
        }

        .nav-links a {
            text-decoration: none;
            color: var(--secondary);
            font-weight: 500;
            font-size: 15px;
            transition: 0.3s;
        }

        /* Container */
        .container {
            padding: 50px 10%;
        }

        .menu-header {
            margin-bottom: 40px;
        }

        .menu-header h2 {
            font-size: 32px;
            font-weight: 800;
        }

        /* Grid System */
        .menu-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
            gap: 30px;
        }

        /* Menu Card */
        .menu-card {
            background: #fff;
            border-radius: 24px;
            overflow: hidden;
            transition: all 0.4s ease;
            box-shadow: var(--shadow);
            border: 1px solid rgba(255, 255, 255, 0.2);
            display: flex;
            flex-direction: column;
        }

        .menu-card:hover {
            transform: translateY(-10px);
            box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1);
        }

        .image-box {
            position: relative;
            height: 180px;
            overflow: hidden;
        }

        .image-box img {
            width: 100%;
            height: 100%;
            object-fit: cover;
        }

        .price-tag {
            position: absolute;
            bottom: 15px;
            right: 15px;
            background: var(--secondary);
            color: white;
            padding: 6px 12px;
            border-radius: 10px;
            font-weight: 700;
            font-size: 14px;
        }

        .card-body {
            padding: 20px;
            flex-grow: 1;
            display: flex;
            flex-direction: column;
        }

        .item-info {
            display: flex;
            justify-content: space-between;
            align-items: flex-start;
            margin-bottom: 10px;
        }

        .item-name {
            font-size: 18px;
            font-weight: 700;
        }

        .rating-chip {
            background: #fff9e6;
            color: var(--accent);
            padding: 2px 8px;
            border-radius: 6px;
            font-size: 12px;
            font-weight: 800;
            display: flex;
            align-items: center;
            gap: 4px;
        }

        .item-desc {
            font-size: 13px;
            color: #747d8c;
            line-height: 1.5;
            margin-bottom: 20px;
        }

        /* Button Styling */
        .add-btn {
            width: 100%;
            padding: 12px;
            border: none;
            border-radius: 12px;
            background: var(--primary);
            color: white;
            font-weight: 700;
            cursor: pointer;
            transition: 0.3s;
            display: flex;
            justify-content: center;
            align-items: center;
            gap: 8px;
        }

        .add-btn:hover {
            background: #ff3344;
            box-shadow: 0 5px 15px rgba(255, 71, 87, 0.3);
        }

        .add-btn:active {
            transform: scale(0.98);
        }
    </style>
</head>
<body>

    <nav>
        <a href="restaurant" class="logo">Foodie<span>.</span></a>
        <ul class="nav-links">
            <li><a href="restaurant">Home</a></li>
            <li><a href="#">Menu</a></li>
            <li><a href="#">Cart</a></li>
        </ul>
    </nav>

    <div class="container">
        <div class="menu-header">
            <p style="color: var(--primary); font-weight: 700;">Fresh Ingredients</p>
            <h2>Our Signature Menu</h2>
        </div>

        <div class="menu-grid">
        
            <% List<menu> getallmenu =(List<menu>)request.getAttribute("getallmenu");
            for (menu menu : getallmenu) {
    		%>
           
            <div class="menu-card">
                <div class="image-box">
                    <img src="<%=menu.getImagepath() %>" alt="Burger">
                    <div class="price-tag">₹<%=menu.getPrice() %></div>
                </div>
                <div class="card-body">
                    <div class="item-info">
                        <span class="item-name"><%=menu.getItemname() %></span>
                        <div class="rating-chip">★ <%=menu.getRating() %></div>
                    </div>
                    <p class="item-desc"><%=menu.getDescription() %>.</p>
                  <form action="cartservlet">
                  <input type="hidden" name="itemid" value="<%=menu.getMenuid()%>">
                  <input type="hidden" name="restaurantid" value="<%=menu.getRestaurantid()%>">
                  <input type="hidden" name="quantity" value="1">
                  <input type="hidden" name="action" value="add">
                  <button class="add-btn"><span>+</span> Add to Cart</button>
                  </form>
                </div>
            </div>
           <% }%>

            

        </div>
    </div>

</body>
</html>