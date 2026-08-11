<%@page import="com.example.demo.bean.RentOrders"%>
<%@page import="com.example.demo.bean.User"%>
<%@page import="com.example.demo.bean.FinalOrders"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>

<style type="text/css">
.form-style-9{
	    max-width: 450px;
    background: #FAFAFA;
    padding: 30px;
    margin: 50px auto;
    box-shadow: 1px 1px 25px rgba(0, 0, 0, 0.35);
    border-radius: 10px;
    border: 6px solid #26a726;
   
}
.form-style-9 ul{
	padding:0;
	margin:0;
	list-style:none;
}
.form-style-9 ul li{
	display: block;
	margin-bottom: 10px;
	min-height: 35px;
}
.form-style-9 ul li  .field-style{
	box-sizing: border-box; 
	-webkit-box-sizing: border-box;
	-moz-box-sizing: border-box; 
	padding: 8px;
	outline: none;
	border: 1px solid #B0CFE0;
	-webkit-transition: all 0.30s ease-in-out;
	-moz-transition: all 0.30s ease-in-out;
	-ms-transition: all 0.30s ease-in-out;
	-o-transition: all 0.30s ease-in-out;

}.form-style-9 ul li  .field-style:focus{
	box-shadow: 0 0 5px #B0CFE0;
	border:1px solid #B0CFE0;
}
.form-style-9 ul li .field-split{
	width: 49%;
}
.form-style-9 ul li .field-full{
	width: 100%;
}
.form-style-9 ul li input.align-left{
	float:left;
}
.form-style-9 ul li input.align-right{
	float:right;
}
.form-style-9 ul li textarea{
	width: 100%;
	height: 100px;
}
.form-style-9 ul li input[type="button"], 
.form-style-9 ul li input[type="submit"] {
	-moz-box-shadow: inset 0px 1px 0px 0px #3985B1;
	-webkit-box-shadow: inset 0px 1px 0px 0px #3985B1;
	box-shadow: inset 0px 1px 0px 0px #3985B1;
	    background-color: #249a24;
    border: 1px solid #27b627;
	display: inline-block;
	cursor: pointer;
	color: #FFFFFF;
	padding: 8px 18px;
	text-decoration: none;
	font: 12px Arial, Helvetica, sans-serif;
}
.form-style-9 ul li input[type="button"]:hover, 
.form-style-9 ul li input[type="submit"]:hover {
	background: linear-gradient(to bottom, #2D77A2 5%, #337DA8 100%);
	background-color: #28739E;
}
</style>
<style>
		.popup {
			position: fixed;
			z-index: 1;
			left: 0;
			top: 0;
			width: 100%;
			height: 100%;
			overflow: auto;
			background-color: rgba(0, 0, 0, 0.4);
			display: none;
		}
		.popup-content {
			background-color: white;
			margin: 10% auto;
			padding: 20px;
			border: 1px solid #888888;
			width: 30%;
			font-weight: bolder;
		}
		.popup-content button {
			display: block;
			margin: 0 auto;
		}
		.show {
			display: block;
		}
		h1 {
			color: green;
		}
	</style>
</head>
<body>
<%User user=(User)session.getAttribute("user") ;%>
<%RentOrders f=(RentOrders)session.getAttribute("rentorders"); %>
<h1 style="    color: green;
    margin-left: 709px;
    margin-top: 100px;">Cash On Delivery</h1>
<form class="form-style-9">

<ul>
<li>
    <input type="text" name="field1" class="field-style field-split align-left" placeholder="User Name" value="<%=f.getUsername()%>"/>
    <input type="email" name="field2" class="field-style field-split align-right" placeholder=" User Email"value="<%=f.getUseremail() %>" />

</li>

<li>
    <input type="text" name="field3" class="field-style field-split align-left" placeholder="Product Name" value="<%=f.getName()%>" />
    <input type="text" name="field4" class="field-style field-split align-right" placeholder="Product Price" value="<%=f.getPrice() %>" />
</li>
<li>
 <input type="text" name="field3" class="field-style field-split align-left" placeholder="Phone"value="<%=f.getUsermobile() %>" />
  
</li>
<li>
 <input type="text" name="field3" class="field-style field-split align-left" placeholder="Address" value="<%=f.getUseraddress() %>" />
  
</li>

<li>
<input id="myButton" style="    height: 30px;
    padding: 6px;
    background-color: green;
    color: white;
" value="Confirm Order" />
</li>
</ul>
</form>
<div id="myPopup" class="popup">
  <div class="popup-content">
   <svg style="margin-left: 119px;" id='icon-paid' xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink" version="1.1" x="0px" y="0px" viewBox="0 0 310.277 310.277" style="enable-background:new 0 0 310.277 310.277;" xml:space="preserve" width="180px" height="180px">
  <g>	<path d="M155.139,0C69.598,0,0,69.598,0,155.139c0,85.547,69.598,155.139,155.139,155.139   c85.547,0,155.139-69.592,155.139-155.139C310.277,69.598,240.686,0,155.139,0z M144.177,196.567L90.571,142.96l8.437-8.437   l45.169,45.169l81.34-81.34l8.437,8.437L144.177,196.567z" fill="#3ac569"/>
  </g></svg>
    <h1 style="color:green;margin-left: 24px">
      Hello, <%=user.getUsername()%> Your Order is confirmed !!
    </h1>
    <p style="margin-left: 15px">Please Check your email for details Thank you!</p>
    <button id="closePopup">
      Close
    </button>
  </div>
</div>
<script>
		myButton.addEventListener("click", function () {
			myPopup.classList.add("show");
		});
		closePopup.addEventListener("click", function () {
			myPopup.classList.remove("show");
		});
		window.addEventListener("click", function (event) {
			if (event.target == myPopup) {
				myPopup.classList.remove("show");
			}
		});
	</script>

</body>
</html>