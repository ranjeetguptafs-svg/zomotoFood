<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List,com.tap.model.Menu" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
    <style>
           *{
              padding: 0px;
              margin: 0px;
              box-sizing: border-box;
           }


           h1{

              text-align: center;
              margin-top: 20px;
              color: red;
           }

           .card{
                border: 1px solid white;
                width: 300px;
                height: 250px;
                box-shadow: 0px 0px 15px;
                position: relative;
                left: 40px;
                top: 50px;
           }

           img{
                    
                height: 165px;
                width: 299px;
           }

           h3{
              position: relative;
              left: 70px;
           }

           p{
               position: relative;
               left: 60px;
           }

           .price{
                     position: relative;
                     left: 110px;
           }

           button{
                  position: relative;
                  left: 80px;
                  width: 150px;
                  height: 20px;
                  font-size: medium;
           }


         .menu-container{
            width: 90%;
            margin: auto;
             display: grid;
             grid-template-columns: repeat(3,1fr);
             gap: 25px;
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
    </style>
</head>
<body>

      <div class="navbar">
        <div class="logo">Zomato</div>
        <ul>
            <li>Home</li>
            <li>Restaurants</li>
            <li><a class="cart" href="cart.jsp">Cart</a></li>
            <li>Login</li>
        </ul>
    </div>

        <h1>Our Menu</h1>

    
     <div class="menu-container">
   
       <%
       
           List<Menu> menuList=(List<Menu>)request.getAttribute("menus");
           for(Menu m: menuList){
       
       %>

        <div class="card">
            <img src="<%= m.getImgPath() %>" alt="Food Item">
            <h3><%= m.getItemName() %></h3>
            <p><%= m.getDescription() %></p>
            <p class="price"><%= m.getPrice() %></p>
            
            <form action="cart" method="post">
                 <input type="hidden" name="restaurantId" value="<%= m.getRestaurantId() %>"> 
                 <input type="hidden" name="itemId" value="<%= m.getMenuId() %>">
                 <input type="hidden" name="quantity" value="1" min="1"> 
                 <input type="hidden" name="action" value="add"> 
                 <button class="add-to-cart-btn">Add to Cart</button>      
            </form>
            
         </div>

      <%
           }
      %>

     </div>

</body>
</html>
    