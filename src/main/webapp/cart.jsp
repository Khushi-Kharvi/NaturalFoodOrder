<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.Collection"%>
<%@ page import="com.NaturalFoodOrder.model.Cart"%>
<%@ page import="com.NaturalFoodOrder.model.CartItem"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Cart</title>

<style>

body{
    font-family: Arial;
    background:#f5f5f5;
    margin:0;
    padding:20px;
}

h1{
    text-align:center;
}

table{
    width:90%;
    margin:auto;
    border-collapse:collapse;
    background:white;
}

th,td{
    border:1px solid #ddd;
    padding:12px;
    text-align:center;
}

th{
    background:#ff6600;
    color:white;
}

img{
    width:80px;
    height:80px;
    object-fit:cover;
}

.total{
    width:90%;
    margin:auto;
    text-align:right;
    font-size:22px;
    margin-top:20px;
    font-weight:bold;
}

.empty{
    text-align:center;
    color:red;
    font-size:22px;
}

.checkout{
    width:90%;
    margin:30px auto;
    text-align:right;
}

.checkout a{
    background:green;
    color:white;
    padding:12px 25px;
    text-decoration:none;
    border-radius:5px;
    font-size:18px;
}

.checkout a:hover{
    background:darkgreen;
}

</style>

</head>

<body>

<h1>My Cart</h1>

<%

Cart cart = (Cart)session.getAttribute("cart");

if(cart != null && !cart.isEmpty()){

Collection<CartItem> items = cart.getItems();

%>

<table>

<tr>
    <th>Image</th>
    <th>Item Name</th>
    <th>Price</th>
    <th>Quantity</th>
    <th>Subtotal</th>
</tr>

<%

for(CartItem item : items){

%>

<tr>

<td>
<img src="<%=item.getImagePath()%>" width="80" height="80">
</td>

<td>
<%=item.getItemName()%>
</td>

<td>
₹ <%=item.getPrice()%>
</td>

<td>
<%=item.getQuantity()%>
</td>

<td>
₹ <%=item.getTotalPrice()%>
</td>

</tr>

<%

}

%>

</table>

<div class="total">

Total : ₹ <%=cart.getTotalPrice()%>

</div>

<div class="checkout">

<a href="checkout.jsp">

Proceed To Checkout

</a>

</div>

<%

}else{

%>

<h2 class="empty">

Your Cart is Empty

</h2>

<%

}

%>

</body>
</html>