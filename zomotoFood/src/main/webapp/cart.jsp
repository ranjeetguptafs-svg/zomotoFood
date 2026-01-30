<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.Cart, com.tap.model.CartItem" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Cart</title>

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family: Arial, Helvetica, sans-serif;
}

body{
    background:#f5f5f5;
}

/* Container */
.container{
    width:520px;
    margin:60px auto;
    background:#fff;
    padding:25px;
    border-radius:12px;
    box-shadow:0 8px 25px rgba(0,0,0,0.15);
}

h2{
    text-align:center;
    color:#e63946;
    margin-bottom:20px;
}

/* Cart item */
.card{
    display:flex;
    justify-content:space-between;
    align-items:center;
    padding:15px 0;
    border-bottom:1px solid #ddd;
}

.card:last-child{
    border-bottom:none;
}

.item{
    flex:1;
}

.item h3{
    font-size:16px;
    margin-bottom:5px;
}

.item p{
    font-size:13px;
    color:gray;
}

/* Quantity */
.btn{
    display:flex;
    align-items:center;
    gap:8px;
}

.btn button{
    width:28px;
    height:28px;
    border:none;
    border-radius:6px;
    background:#e63946;
    color:#fff;
    font-size:18px;
    cursor:pointer;
}

.btn button:disabled{
    background:#ccc;
    cursor:not-allowed;
}

/* Remove */
.remove-btn{
    background:none;
    border:none;
    color:#e63946;
    cursor:pointer;
}

.remove-btn:hover{
    text-decoration:underline;
}

/* Total */
.total{
    text-align:right;
    font-size:18px;
    margin-top:20px;
    font-weight:bold;
}

/* Checkout button */
.btn1{
    width:100%;
    height:40px;
    background:#e63946;
    color:#fff;
    border:none;
    border-radius:10px;
    margin-top:15px;
    cursor:pointer;
}

.btn1:hover{
    background:#c1121f;
}

.empty{
    text-align:center;
    font-size:18px;
    margin-top:20px;
}
</style>
</head>

<body>

<div class="container">
<h2>Your Cart</h2>

<%
Cart cart = (Cart) session.getAttribute("cart");
Integer restaurantId = (Integer) session.getAttribute("oldRestaurantId");

if(cart != null && !cart.getItems().isEmpty()){
    for(CartItem item : cart.getItems().values()){
%>

<div class="card">

    <div class="item">
        <h3><%= item.getItemName() %></h3>
        <p>Price: ₹ <%= item.getPrice() %></p>
        
    </div>

    <div class="btn">
        <!-- Increase -->
        <form action="cart" method="post">
            <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="restaurantId" value="<%=restaurantId%>">
            <input type="hidden" name="quantity" value="<%= item.getQuantity()+1 %>">
            <button type="submit">+</button>
        </form>

        <span><%= item.getQuantity() %></span>

        <!-- Decrease -->
        <form action="cart" method="post">
            <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="restaurantId" value="<%=restaurantId%>">
            <input type="hidden" name="quantity" value="<%= item.getQuantity()-1 %>">
            <button type="submit" <%= item.getQuantity()==1 ? "disabled" : "" %>>-</button>
        </form>
    </div>

    <!-- Remove -->
    <form action="cart" method="post">
        <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
          <input type="hidden" name="restaurantId" value="<%=restaurantId%>">
        <input type="hidden" name="action" value="remove">
        <button class="remove-btn" type="submit">Remove</button>
    </form>

</div>

<%
    }
%>

<div class="total">
    Grand Total: ₹ <%= cart.getTotalPrice() %>
</div>


<div class="add-more-items">
       <a href="menu?restaurantId=<%=session.getAttribute("oldRestaurantId")%>"
       class="btn add-more-items-btn"> Add More Items</a>
</div>


<%
} else { 
%>

<div class="empty">
    <p>Your cart is empty 😔</p>
    <a href="home">Add Items</a>
</div>

<%
}
%>
<%
if(session.getAttribute("cart")!=null){
	%> 
	<form action="checkout.jsp" method="post"> 
	<input type="submit" value="Proceed to Checkout" class="btn proceed-to-checkout-btn"> 
	</form>
	<% 
}
%>
</div>
</body>
</html>
