<%@page import="com.tap.model.Restaurant"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List,com.tap.model.Restaurant" %>  

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Zomato | Restaurants</title>

    <style>
        * {
            padding: 0;
            margin: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            background: #f8f8f8;
        }

        /* Navigation Bar */
        .navbar {
            width: 100%;
            background: #e23744;
            color: white;
            padding: 15px 40px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            position: sticky;
            top: 0;
            z-index: 100;
        }

        .navbar .logo {
            font-size: 28px;
            font-weight: bold;
        }

        .navbar ul {
            list-style: none;
            display: flex;
            gap: 25px;
        }

        .navbar ul li {
            cursor: pointer;
            font-size: 18px;
            transition: 0.3s;
        }

        .navbar ul li:hover {
            color: #ffd2d7;
        }

        /* Search Section */
        .search-area {
            text-align: center;
            margin-top: 30px;
        }

        .search-area input {
            width: 45%;
            padding: 15px;
            font-size: 18px;
            border-radius: 30px;
            border: 1px solid #ccc;
            box-shadow: 0 3px 8px rgba(0,0,0,0.2);
            outline: none;
        }

        .search-area input:focus {
            border-color: #e23744;
            transform: scale(1.02);
            transition: 0.2s;
        }

        /* Title */
        h1 {
            text-align: center;
            margin-top: 25px;
            font-size: 32px;
            color: #e23744;
        }

        /* Restaurant Grid */
        .container {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 25px;
            padding: 40px;
        }

        .card {
            background: white;
            border-radius: 15px;
            overflow: hidden;
            box-shadow: 0px 5px 18px rgba(0,0,0,0.2);
            transition: 0.3s ease-in-out;
        }

        .card:hover {
            transform: translateY(-10px);
            box-shadow: 0px 10px 25px rgba(0,0,0,0.3);
        }

        .card img {
            width: 100%;
            height: 180px;
            object-fit: cover;
        }

        .info {
            padding: 15px;
        }

        .info h2 {
            font-size: 22px;
            margin-bottom: 5px;
        }

        .rating {
            background: #48c479;
            color: white;
            padding: 5px 10px;
            font-size: 14px;
            border-radius: 5px;
            width: fit-content;
            margin-bottom: 5px;
        }

        .details {
            color: #555;
            margin: 5px 0;
        }

        .price {
            font-weight: bold;
            margin: 8px 0;
        }

        .btn {
            background: #e23744;
            color: white;
            padding: 10px 15px;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            margin-top: 8px;
            transition: 0.2s;
        }

        .btn:hover {
            background: #bb1c2c;
        }
    </style>
</head>

<body>

    <!-- NAVBAR -->
    <div class="navbar">
        <div class="logo">Zomato344</div>
        <ul>
            <li>Home</li>
            <li>Restaurants</li>
            <li><a class="cart" href="cart.jsp">Cart</a></li>
            <li>Login</li>
        </ul>
    </div>

    <!-- SEARCH BAR -->
    <div class="search-area">
        <input type="text" placeholder="Search for restaurants, dishes or cuisines...">
    </div>

    <!-- Page Title -->
    <h1>Top Restaurants Near You</h1>

    <!-- Restaurant Cards -->
    <div class="container">

         <%
List<Restaurant> restaurants =
    (List<Restaurant>) request.getAttribute("restaurants");

if (restaurants != null && !restaurants.isEmpty()) {
    for (Restaurant r : restaurants) {
%>
     
    <div class="card">
        <a href="menu?restaurantId=<%= r.getRestaurantId() %>">
            <img src="<%= r.getImagePath() %>" alt="image">
            <div class="info">
                <h2><%= r.getName() %></h2>
                <p class="restaurant-cuisine"><%= r.getCuisineType() %></p>
                <div class="restaurant-metadata">
                    <span class="rating"><%= r.getRating() %></span>
                    <span><%= r.getDeliveryTime() %></span>
                    <span><%= r.getRestaurantId() %></span>
                </div>
            </div>
        </a>
    </div>

<%
    }   
}      
%>
         

    </div>

</body>
</html>    