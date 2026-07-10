<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.NaturalFoodOrder.model.Menu"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Restaurant Menu</title>

<style>

body{
    margin:0;
    padding:0;
    font-family:Arial,sans-serif;
    background:#f5f5f5;
}

h1{
    text-align:center;
    margin:25px;
    color:#333;
}

.container{
    width:90%;
    margin:auto;
    display:flex;
    flex-wrap:wrap;
    justify-content:center;
    gap:20px;
}

.card{
    width:300px;
    background:white;
    border-radius:10px;
    overflow:hidden;
    box-shadow:0 3px 10px rgba(0,0,0,0.2);
    transition:0.3s;
}

.card:hover{
    transform:scale(1.03);
}

.card img{
    width:100%;
    height:200px;
    object-fit:cover;
}

.card-body{
    padding:15px;
}

.card-body h2{
    margin-top:0;
    color:#333;
}

.card-body p{
    margin:8px 0;
    color:#555;
}

.price{
    font-size:20px;
    color:green;
    font-weight:bold;
}

button{
    width:100%;
    padding:12px;
    background:#ff6600;
    color:white;
    border:none;
    border-radius:5px;
    cursor:pointer;
    font-size:16px;
}

button:hover{
    background:#e65c00;
}

</style>

</head>

<body>

<h1>Restaurant Menu</h1>

<%
List<Menu> menuList = (List<Menu>)request.getAttribute("menuList");

if(menuList != null && !menuList.isEmpty()){
%>

<div class="container">

<%
for(Menu menu : menuList){
%>

<div class="card">

    <img src="<%=menu.getImagePath()%>" alt="<%=menu.getItemName()%>">

    <div class="card-body">

        <h2><%=menu.getItemName()%></h2>

        <p><%=menu.getDescription()%></p>

        <p><b>Category :</b> <%=menu.getCategory()%></p>

        <p class="price">₹ <%=menu.getPrice()%></p>

        <form action="AddToCartServlet" method="post">

            <input type="hidden"
                   name="menuId"
                   value="<%=menu.getMenuId()%>">

            <button type="submit">
                Add To Cart
            </button>

        </form>

    </div>

</div>

<%
}
%>

</div>

<%
}
else{
%>

<h2 style="text-align:center;color:red;">
    No Menu Items Available
</h2>

<%
}
%>

</body>
</html>