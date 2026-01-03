<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Checkout Form</title>
    <style>
        :root {
            --primary-color: #2563eb;
            --bg-color: #f3f4f6;
            --text-color: #1f2937;
            --border-color: #d1d5db;
            --card-bg: #ffffff;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: var(--bg-color);
            color: var(--text-color);
            display: flex;
            justify-content: center;
            padding: 40px 20px;
        }

        .checkout-container {
            background: var(--card-bg);
            max-width: 600px;
            width: 100%;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1);
        }

        h2 {
            margin-top: 0;
            border-bottom: 2px solid var(--bg-color);
            padding-bottom: 10px;
        }

        .section-title {
            font-size: 1.1rem;
            font-weight: 600;
            margin: 25px 0 15px;
            display: flex;
            align-items: center;
        }

        .form-group {
            margin-bottom: 15px;
        }

        label {
            display: block;
            font-size: 0.9rem;
            margin-bottom: 5px;
            font-weight: 500;
        }

        input[type="text"],
        input[type="email"],
        select,
        textarea {
            width: 100%;
            padding: 10px;
            border: 1px solid var(--border-color);
            border-radius: 6px;
            box-sizing: border-box; /* Ensures padding doesn't affect width */
            font-size: 1rem;
        }

        .grid-2 {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 15px;
        }

        /* Payment Options Styling */
        .payment-methods {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 10px;
        }

        .payment-option {
            border: 2px solid var(--bg-color);
            border-radius: 8px;
            padding: 12px;
            display: flex;
            align-items: center;
            cursor: pointer;
            transition: all 0.2s;
        }

        .payment-option:hover {
            border-color: var(--border-color);
        }

        .payment-option input {
            margin-right: 10px;
        }

        input[type="radio"]:checked + span {
            font-weight: bold;
            color: var(--primary-color);
        }

        .checkout-btn {
            width: 100%;
            background-color: var(--primary-color);
            color: white;
            padding: 14px;
            border: none;
            border-radius: 8px;
            font-size: 1.1rem;
            font-weight: 600;
            margin-top: 30px;
            cursor: pointer;
            transition: background 0.3s;
        }

        .checkout-btn:hover {
            background-color: #1d4ed8;
        }
    </style>
</head>
<body>

<div class="checkout-container">
    <form action="checkout" method="post">
        <h2>Checkout</h2>

        <div class="section-title">1. Delivery Address</div>
        
        <div class="form-group">
            <label for="full-name">Full Name</label>
            <input type="text" id="full-name" placeholder="John Doe" required>
        </div>

        <div class="form-group">
            <label for="address">Street Address</label>
            <input type="text" name="address" id="address" placeholder="123 Main St" required>
        </div>

       

        <div class="section-title">2. Payment Method</div>
        
        <div class="payment-methods">
            <label class="payment-option">
                <input type="radio" name="payment" value="credit" checked>
                <span>Credit Card</span>
            </label>
            <label class="payment-option">
                <input type="radio" name="payment" value="debit">
                <span>Debit Card</span>
            </label>
            <label class="payment-option">
                <input type="radio" name="payment" value="upi">
                <span>UPI</span>
            </label>
            <label class="payment-option">
                <input type="radio" name="payment" value="cash">
                <span>Cash on Delivery</span>
            </label>
        </div>

        <button type="submit" class="checkout-btn">Complete Purchase</button>
    </form>
</div>

</body>
</html>