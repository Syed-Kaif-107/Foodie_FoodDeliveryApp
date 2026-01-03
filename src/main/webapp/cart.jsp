<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.foodie.model.cart,com.foodie.model.cartItems,java.util.*" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Your Cart | Foodie</title>
     <link rel="icon" href="https://cdn-icons-png.flaticon.com/128/3063/3063829.png">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
    
    <style>
        :root {
            --primary-color: #ff4757;
            --secondary-color: #2ed573;
            --bg-color: #f8f9fa;
            --text-dark: #2f3542;
            --border-light: #f1f2f6;
            --shadow: 0 4px 15px rgba(0,0,0,0.08);
        }

        body { 
            font-family: 'Poppins', sans-serif; 
            background-color: var(--bg-color); 
            color: var(--text-dark);
            margin: 0;
            padding: 20px;
        }

        .cart-container { 
            max-width: 900px; 
            margin: 40px auto; 
            background: white; 
            padding: 30px; 
            border-radius: 16px; 
            box-shadow: var(--shadow);
        }

        h2 { 
            border-bottom: 2px solid var(--bg-color); 
            padding-bottom: 15px; 
            color: var(--primary-color);
            margin-top: 0;
        }

        table { 
            width: 100%; 
            border-collapse: collapse; 
            margin-top: 10px;
        }

        th { 
            text-align: left; 
            color: #747d8c; 
            font-weight: 400;
            padding: 15px 10px;
            border-bottom: 2px solid var(--border-light);
        }

        td { 
            padding: 20px 10px; 
            border-bottom: 1px solid var(--border-light); 
            vertical-align: middle;
        }

        /* Quantity Controls */
        .qty-wrapper {
            display: inline-flex;
            align-items: center;
            background: #f1f2f6;
            padding: 5px;
            border-radius: 8px;
        }

        .qty-btn {
            width: 30px;
            height: 30px;
            text-decoration: none;
            display: flex;
            align-items: center;
            justify-content: center;
            color: var(--text-dark);
            font-weight: bold;
            border-radius: 6px;
            background: white;
            transition: 0.2s;
        }

        .qty-btn:hover { background: var(--primary-color); color: white; }

        .qty-count { padding: 0 15px; font-weight: 600; }

        /* Remove Button */
        .remove-link {
            color: #ff4757;
            text-decoration: none;
            font-size: 0.85rem;
            font-weight: 600;
            border: 1px solid #ff4757;
            padding: 5px 12px;
            border-radius: 6px;
        }

        .remove-link:hover { background: #ff4757; color: white; }

        /* Footer */
        .cart-footer {
            margin-top: 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .total-box { text-align: right; }

        .total-price { 
            font-size: 28px; 
            font-weight: 600; 
            margin: 5px 0 15px 0;
        }

        /* Pure CSS Buttons */
        .btn {
            padding: 12px 25px;
            border-radius: 8px;
            text-decoration: none;
            font-weight: 600;
            display: inline-block;
            border: none;
            cursor: pointer;
        }

        .btn-back {
            background: transparent;
            color: #747d8c;
            border: 1px solid #ced6e0;
        }

        .btn-back:hover { background: #f1f2f6; }

        .btn-checkout {
            background: var(--secondary-color);
            color: white;
            box-shadow: 0 4px 12px rgba(46, 213, 115, 0.2);
        }

        .btn-checkout:hover { transform: translateY(-1px); filter: brightness(0.9); }

        .empty-view { text-align: center; padding: 60px 0; }
    </style>
</head>
<body>

<div class="cart-container">
    <h2>Your Basket</h2>

    <%
        cart cart1 = (cart) session.getAttribute("cart");
        Object restId = session.getAttribute("oldrestaurantid");
        
        if (cart1 == null || cart1.getItems().isEmpty()) {
    %>
        <div class="empty-view">
            <h3 style="color: #ccc;">Your cart is empty</h3>
            <p>Go back and add some tasty food!</p>
            <br>
            <a href="restaurant" class="btn btn-checkout">View All Restaurants</a>
        </div>
    <%
        } else {
    %>
        <table>
            <thead>
                <tr>
                    <th>Item</th>
                    <th>Price</th>
                    <th style="text-align: center;">Quantity</th>
                    <th style="text-align: right;">Total</th>
                    <th style="text-align: right;">Action</th>
                </tr>
            </thead>
            <tbody>
                <%
                    for (cartItems item : cart1.getItems().values()) {
                %>
                <tr>
                    <td><strong><%= item.getItemname() %></strong></td>
                    <td>₹<%= item.getItemprice() %></td>
                    <td style="text-align: center;">
                        <div class="qty-wrapper">
                            <a href="cartservlet?action=update&itemid=<%=item.getItemid()%>&quantity=<%=item.getQuantity()-1%>&restaurantid=<%=restId%>" class="qty-btn">−</a>
                            <span class="qty-count"><%= item.getQuantity() %></span>
                            <a href="cartservlet?action=update&itemid=<%=item.getItemid()%>&quantity=<%=item.getQuantity()+1%>&restaurantid=<%=restId%>" class="qty-btn">+</a>
                        </div>
                    </td>
                    <td style="text-align: right;">₹<%= (int)(item.getItemprice() * item.getQuantity()) %></td>
                    <td style="text-align: right;">
                        <a href="cartservlet?action=delete&itemid=<%=item.getItemid()%>&restaurantid=<%=restId%>" class="remove-link">Remove</a>
                    </td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>

        <div class="cart-footer">
            <a href="menu?restaurantid=<%=restId%>" class="btn btn-back">← Back to Menu</a>
            
            <div class="total-box">
                <span style="color: #747d8c;">Grand Total</span>
                <div class="total-price">₹<%= (int)cart1.gettotalprice() %></div>
                
                
                
                
                
                
                
                
                
                
                
                <form action="checkout.jsp" method="POST">
                    <button type="submit" class="btn btn-checkout">Confirm & Pay</button>
                    
                    
                    
                    
                    
                    
                    
                    
                </form>
            </div>
        </div>
    <%
        }
    %>
</div>

</body>
</html>