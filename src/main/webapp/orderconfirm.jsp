<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Placed | Foodie</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        body {
            background-color: #fdfdfd;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
        }

        .container {
            text-align: center;
            padding: 40px;
            background: white;
            border-radius: 20px;
            box-shadow: 0 15px 35px rgba(0,0,0,0.05);
            max-width: 500px;
            width: 90%;
            border: 1px solid #eee;
        }

        .success-icon {
            width: 100px;
            height: 100px;
            background: #27ae60;
            color: white;
            border-radius: 50%;
            display: flex;
            justify-content: center;
            align-items: center;
            font-size: 50px;
            margin: 0 auto 20px;
            animation: pop 0.5s cubic-bezier(0.175, 0.885, 0.32, 1.275);
        }

        @keyframes pop {
            0% { transform: scale(0); }
            100% { transform: scale(1); }
        }

        h1 {
            color: #2c3e50;
            margin-bottom: 15px;
            font-size: 2rem;
        }

        p {
            color: #7f8c8d;
            font-size: 1.1rem;
            line-height: 1.6;
            margin-bottom: 30px;
        }

        .order-badge {
            background: #f1f2f6;
            padding: 10px 20px;
            border-radius: 50px;
            color: #2f3542;
            font-weight: bold;
            display: inline-block;
            margin-bottom: 30px;
        }

        .btn-group {
            display: flex;
            flex-direction: column;
            gap: 10px;
        }

        .btn {
            padding: 15px 25px;
            border-radius: 12px;
            text-decoration: none;
            font-weight: 600;
            transition: 0.3s;
        }

        .btn-home {
            background: #ff4757;
            color: white;
        }

        .btn-home:hover {
            background: #ff6b81;
            transform: translateY(-2px);
        }

        .btn-orders {
            background: #f1f2f6;
            color: #2f3542;
        }

        .btn-orders:hover {
            background: #dfe4ea;
        }

        .delivery-img {
            width: 150px;
            margin-top: 20px;
            opacity: 0.8;
        }
    </style>
</head>
<body>

    <div class="container">
        <div class="success-icon">✓</div>
        
        <h1>Order Placed!</h1>
        <p>Deliciousness is on its way. We have received your order and the restaurant is starting to prepare your meal.</p>
        
        <div class="order-badge">
            Status: Preparing Your Food
        </div>

        <div class="btn-group">
            <a href="restaurant" class="btn btn-home">Order More Food</a>
        </div>

        <img src="https://cdn-icons-png.flaticon.com/512/2972/2972185.png" alt="delivery" class="delivery-img">
    </div>

</body>
</html>