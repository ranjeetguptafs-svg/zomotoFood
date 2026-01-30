<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

    
<form action="checkout" method="post">
  <label for="address">Address</label>
  <textarea id="address" name="address" placeholder="Address"></textarea><br><br>

  <label for="paymentMethod">Payment Method</label>
  <select id="paymentMethod" name="paymentMethod">
    <option value="cash">Cash on Delivery</option>
    <option value="upi">UPI Payment</option>
    <option value="card">Credit/Debit Card</option>
  </select><br><br>

  <input type="submit" value="Place Order">
</form>

</body>
</html>