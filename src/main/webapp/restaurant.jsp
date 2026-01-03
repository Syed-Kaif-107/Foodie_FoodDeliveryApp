<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.List,com.foodie.model.restaurant"%>
   
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" href="https://cdn-icons-png.flaticon.com/128/3063/3063829.png">
    <title>Foodie | Restaurants</title>
    <style>
        :root {
            --primary: #ff4757;
            --secondary: #2f3542;
            --accent: #ffa502;
            --glass: rgba(255, 255, 255, 0.85);
            --shadow: 0 10px 30px rgba(0, 0, 0, 0.08);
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

        /* --- Search Bar Styling --- */
        .search-container {
            flex: 1;
            margin: 0 40px;
            max-width: 400px;
            position: relative;
        }

        .search-bar {
            width: 100%;
            padding: 10px 15px 10px 40px;
            border-radius: 12px;
            border: 1px solid rgba(0,0,0,0.1);
            background: white;
            outline: none;
            transition: all 0.3s ease;
        }

        .search-bar:focus {
            border-color: var(--primary);
            box-shadow: 0 0 0 4px rgba(255, 71, 87, 0.1);
        }

        .search-icon {
            position: absolute;
            left: 15px;
            top: 50%;
            transform: translateY(-50%);
            font-size: 14px;
            opacity: 0.5;
        }
        /* -------------------------- */

        .logo {
            font-size: 26px;
            font-weight: 800;
            color: var(--primary);
            letter-spacing: -1px;
            display: flex;
            align-items: center;
            gap: 5px;
        }

        .logo span { color: var(--secondary); }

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
            transition: all 0.3s ease;
        }

        .nav-links a:hover { color: var(--primary); }

        .container { padding: 50px 10%; }

        .header-flex {
            display: flex;
            justify-content: space-between;
            align-items: flex-end;
            margin-bottom: 40px;
        }

        .header-flex h2 {
            font-size: 32px;
            font-weight: 800;
            letter-spacing: -0.5px;
        }

        .restaurant-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
            gap: 40px;
        }

        .card {
            background: #fff;
            border-radius: 24px;
            overflow: hidden;
            transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
            box-shadow: var(--shadow);
            position: relative;
            border: 1px solid rgba(255, 255, 255, 0.2);
        }

        .card:hover {
            transform: translateY(-10px);
            box-shadow: 0 20px 40px rgba(255, 71, 87, 0.15);
        }

        .image-container {
            position: relative;
            height: 200px;
            overflow: hidden;
        }

        .card img {
            width: 100%;
            height: 100%;
            object-fit: cover;
            transition: transform 0.5s ease;
        }

        .card:hover img { transform: scale(1.1); }

        .favorite-btn {
            position: absolute;
            top: 15px;
            right: 15px;
            background: white;
            border-radius: 50%;
            width: 35px;
            height: 35px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 18px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            color: #ccc;
            cursor: pointer;
        }

        .card-content { padding: 20px; }

        .res-name { font-size: 20px; font-weight: 700; margin-bottom: 4px; }

        .cuisine {
            color: #747d8c;
            font-size: 14px;
            margin-bottom: 12px;
            display: block;
        }

        .description {
            font-size: 14px;
            color: #57606f;
            margin-bottom: 20px;
            line-height: 1.5;
            display: -webkit-box;
            -webkit-line-clamp: 2;
            -webkit-box-orient: vertical;
            overflow: hidden;
        }

        .card-footer {
            display: flex;
            justify-content: space-between;
            align-items: center;
            font-size: 13px;
            font-weight: 700;
        }

        .rating-chip {
            background: #2ed573;
            color: white;
            padding: 4px 10px;
            border-radius: 8px;
            display: flex;
            align-items: center;
            gap: 4px;
        }

        .eta-chip {
            background: #f1f2f6;
            padding: 4px 10px;
            border-radius: 8px;
            color: var(--secondary);
        }

        .location-text {
            color: #a4b0be;
            font-weight: 500;
        }
     
	a {
	  text-decoration: none;   /* removes underline */
	  color: inherit;          /* uses parent text color */
	}

    </style>
</head>
<body>

    <form action="search" method="GET">
        <nav>
            <div class="logo">Foodie<span>.</span></div>

            <div class="search-container">
                <span class="search-icon">🔍</span>
                <input type="text" name="query" class="search-bar" placeholder="Search restaurants or cuisines...">
            </div>

            <ul class="nav-links">
                <li><a href="#">Home</a></li>
              
                <li><a href="cartservlet">Cart</a></li>
                <li><a href="#">Profile</a></li>
            </ul>
        </nav>

        <div class="container">
            <div class="header-flex">
                <div>
                    <p style="color: var(--primary); font-weight: 700; margin-bottom: 5px;">Premium Choices</p>
                    <h2>All Restaurants</h2>
                </div>
            </div>

    <div class="restaurant-grid">

<%
List<restaurant> AllRestaurant =
        (List<restaurant>) request.getAttribute("AllRestaurant");

if (AllRestaurant != null && !AllRestaurant.isEmpty()) {
    for (restaurant rest : AllRestaurant) {
%>

<a href="menu?restaurantid=<%=rest.getRestaurantId()%>">
    <div class="card">
        <div class="image-container">
            <div class="favorite-btn" style="color: var(--primary);">❤</div>
            <img src="<%=rest.getImagePath()%>" alt="<%=rest.getName()%>">
        </div>
        <div class="card-content">
            <div class="res-name"><%=rest.getName()%></div>
            <span class="cuisine">• <%=rest.getCuisineType()%></span>
            <p class="description">
                Smash burgers with our signature secret sauce and crispy golden fries.
            </p>
            <div class="card-footer">
                <div class="rating-chip">★ <%=rest.getRating()%></div>
                <div class="eta-chip"><%=rest.getDeliveryTime()%></div>
                <div class="location-text"><%=rest.getAddress()%></div>
            </div>
        </div>
    </div>
</a>

<%
    }
} else {
%>

<h3 style="color:red;">No restaurants available</h3>

<%
}
%>

</div>

        </div>
    </form>

</body>
</html>