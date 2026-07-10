<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.NaturalFoodOrder.model.Restaurant"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home - Restaurants</title>

<style>

body{
    margin:0;
    padding:0;
    font-family:Arial,sans-serif;
    background:#f5f5f5;
}

h1{
    text-align:center;
    color:#333;
    margin:25px 0;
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

<h1>Available Restaurants</h1>

<%
List<Restaurant> restaurantList =
(List<Restaurant>)request.getAttribute("restaurantList");

if(restaurantList != null && !restaurantList.isEmpty()){
%>

<div class="container">

<%
for(Restaurant restaurant : restaurantList){
%>

<div class="card">

    <img src="<%=restaurant.getImagePath()%>"
         alt="<%=restaurant.getRestaurantName()%>">

    <div class="card-body">

        <h2><%=restaurant.getRestaurantName()%></h2>

        <p><b>Cuisine :</b> <%=restaurant.getCuisineType()%></p>

        <p><b>Address :</b> <%=restaurant.getAddress()%></p>

        <p><b>Phone :</b> <%=restaurant.getPhone()%></p>

        <p><b>Rating :</b> ⭐ <%=restaurant.getRating()%></p>

        <form action="MenuServlet" method="get">

            <input type="hidden"
                   name="restaurantId"
                   value="<%=restaurant.getRestaurantId()%>">

            <button type="submit">
                View Menu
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
    No Restaurants Found
</h2>

<%
}
%>

</body>
</html>