<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>

<style>

body{
    font-family:Arial,sans-serif;
    background:#f4f4f4;
}

.container{
    width:500px;
    margin:50px auto;
    background:white;
    padding:30px;
    border-radius:10px;
    box-shadow:0px 0px 10px gray;
}

h2{
    text-align:center;
    color:green;
}

label{
    font-weight:bold;
}

input,textarea,select{

    width:100%;
    padding:10px;
    margin-top:5px;
    margin-bottom:15px;
}

button{

    width:100%;
    padding:12px;
    background:green;
    color:white;
    border:none;
    font-size:16px;
    cursor:pointer;
}

button:hover{

    background:darkgreen;
}

</style>

</head>
<body>

<div class="container">

<h2>Checkout</h2>

<form action="PlaceOrderServlet" method="post">

<label>Delivery Address</label>

<textarea name="address" rows="4" required></textarea>

<label>Payment Method</label>

<select name="paymentMode">

<option value="Cash On Delivery">Cash On Delivery</option>

<option value="UPI">UPI</option>

<option value="Card">Card</option>

</select>

<button type="submit">

Place Order

</button>

</form>

</div>

</body>
</html>