<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

    <style>
        *{
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body{
            background-color: #f4f4f4;
        }

        .container{
            width: 380px;
            padding: 25px;
            background: white;
            margin: 60px auto;
            border-radius: 10px;
            box-shadow: 0 0 15px rgba(0,0,0,0.2);
        }

        h2{
            text-align: center;
            color: #e23744;
            margin-bottom: 20px;
            text-shadow: 2px 2px 4px rgba(0,0,0,0.3);
        }

        label{
            font-size: 16px;
            font-weight: bold;
        }

        input{
            width: 100%;
            padding: 12px;
            margin-top: 6px;
            margin-bottom: 15px;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 14px;
        }

        input[type="submit"]{
            background-color: #e23744;
            color: white;
            font-size: 18px;
            border: none;
            cursor: pointer;
            transition: 0.2s;
        }

        input[type="submit"]:hover{
            background-color: #b91f2f;
        }

        .login-link{
            text-align: center;
            margin-top: 10px;
        }

        .login-link a{
            color: #e23744;
            text-decoration: none;
            font-weight: bold;
        }
    </style>


</head>
<body>

       <div class="container">
        <h2>Create Zomato Account</h2>

        <form action="user" method="post">
        
            <label>Full Name</label>
            <input type="text" name="name" placeholder="Enter your name" required>
        
        
            <label>Full Name</label>
            <input type="text" name="username" placeholder="Enter your username" required>

            <label>Email</label>
            <input type="email" name="email" placeholder="Enter your email" required>

            <label>Phone Number</label>
            <input type="number" name="phone" placeholder="Enter phone number" required>
            
            <label>Password</label>
            <input type="password" name="password" placeholder="Enter password" required>
            
            
             <label>Address</label>
            <input type="text" name="phone" placeholder="Enter address" required>
            
            <label>Role</label>
            <input type="text" name="role" placeholder="Enter role" required>
            


            <input type="submit"  value="Create Account">
        </form>

        <div class="login-link">
            Already have an account? <a href="login.jsp">Login</a>
        </div>
    </div>

</body>
</html>