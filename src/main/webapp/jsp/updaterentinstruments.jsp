<%@page import="com.example.demo.bean.Rentinstruments"%>
<%@page import="com.example.demo.dao.RentInstrReposirory"%>
<%@page import="com.example.demo.bean.Farminstruments"%>
<%@page import="com.example.demo.bean.Tonics"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<html>
  <head>
    <meta charset="utf-8">
    <title>Royal Agro Store-Update Product Form</title>
    <link href="form.css" type="text/css" rel="stylesheet">
    <!-- Boxicons -->
	<link href='https://unpkg.com/boxicons@2.0.9/css/boxicons.min.css' rel='stylesheet'>
	<!-- My CSS -->
	<link rel="stylesheet" href="admin.css">
	<link rel="stylesheet" href="addproducts.css">
	
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
  </head>
  <body>
    <!-- SIDEBAR -->
	<section id="sidebar">
		<a href="#" class="brand" style="padding-left:15px">
			
			<span class="text">Royal Agro Store</span>
		</a>
		<ul class="side-menu top">
			<li >
				<a href="#">
					<i class='bx bxs-dashboard' ></i>
					<span class="text">Dashboard</span>
				</a>
			</li>
            <li >
				<a href="adfertilizers">
					<i class='bx bxs-shopping-bag-alt' ></i>
					<span class="text">Fertilizers</span>
				</a>
			</li>
			<li>
				<a href="adpesticides">
					<i class='bx bxs-shopping-bag-alt' ></i>
					<span class="text">Pesticides</span>
				</a>
			</li>
			<li>
				<a href="adtonics">
					<i class='bx bxs-shopping-bag-alt' ></i>
					<span class="text">Tonics</span>
				</a>
			</li>
			<li>
				<a href="adseedproducts">
					<i class='bx bxs-shopping-bag-alt' ></i>
					<span class="text">Seed Products</span>
				</a>
			</li>
			<li >
				<a href="adfarminginstruments">
					<i class='bx bxs-shopping-bag-alt' ></i>
					<span class="text">Farm instruments</span>
				</a>
			</li>
			<li class="active">
				<a href="adrentinstruments">
					<i class='bx bxs-shopping-bag-alt' ></i>
					<span class="text">Rent instruments</span>
				</a>
			</li>
		</ul>
		<ul class="side-menu">
			
			<li>
				<a href="login" class="logout">
					<i class='bx bxs-log-out-circle' ></i>
					<span class="text">Logout</span>
				</a>
			</li>
		</ul>
	</section>
	<!-- SIDEBAR -->



    <!-- CONTENT -->
	<section id="content">
		<!-- NAVBAR -->
		<nav>
			<i class='bx bx-menu' ></i>
			<a href="#" class="nav-link">Categories</a>
			<form action="#">
				<div class="form-input">
					
				</div>
			</form>
			<input type="checkbox" id="switch-mode" hidden>
			<label for="switch-mode" class="switch-mode"></label>
			<a href="#" class="notification">
				<i class='bx bxs-bell' ></i>
				<span class="num">8</span>
			</a>
			<a href="#" class="profile">
				<img src="img/people.png">
			</a>
		</nav>
		<!-- NAVBAR -->

		<!-- MAIN -->
		<main>
			<div class="head-title">
				<div class="left">
					<h1>Dashboard</h1>
					<ul class="breadcrumb">
						<li>
							<a href="#">Dashboard</a>
						</li>
						<li><i class='bx bx-chevron-right' ></i></li>
						<li>
							<a class="active" href="adminhome">Home</a>
						</li>
					</ul>
				</div>
				
			</div>

			<ul class="box-info">
				<li>
					<i class='bx bxs-calendar-check' ></i>
					<span class="text">
						<h3>1020</h3>
						<p>Orders</p>
					</span>
				</li>
				<li>
					<i class='bx bxs-group' ></i>
					<span class="text">
						<h3>2834</h3>
						<p>Users</p>
					</span>
				</li>
				<li>
					<i class='bx bxs-dollar-circle' ></i>
					<span class="text">
						<h3>$2543</h3>
						<p>Total Sales</p>
					</span>
				</li>
			</ul>


		
				
			</div>
		</main>
		<!-- MAIN -->
	</section>
	<!-- CONTENT -->
	
	<!-- SIDEBAR -->
    <!-- Body of Form starts -->
  	<div class="container">
  	<%Rentinstruments r=(Rentinstruments)session.getAttribute("rentinstruments") ;%>
        <h1 style="margin-bottom: 33px;margin-left: 87px;color:black;">Update Products</h1>
      <form action="updaterentinstruments" method="post" autocomplete="on">
        <!--First name-->
    		
    			
    					
              
         

        <!--Second name-->
    		<div class="box">
          <label for="secondName" class="fl fontLabel"> Product Name: </label>
    			<div class="fr">
    			        <input type="hidden"  required name="Rent_ID" value="<%=r.getRent_ID()%>" >
    					<input type="text" required name="product_name" value="<%=r.getProduct_name() %>"
              placeholder="Product Name" class="textBox">
    			</div>
    			<div class="clr"></div>
    		</div>
    		<!--Second name-->
		<div class="box">
          <label for="secondName" class="fl fontLabel"> Product Image: </label>
    			<div class="fr">
    					<input type="file" required name="product_image"  value="<%=r.getProduct_image() %>"
              placeholder="choose file" class="textBox">
    			</div>
    			<div class="clr"></div>
    		</div>

    		<!---Phone No.------>
    		<div class="box">
          <label for="phone" class="fl fontLabel"> Price: </label>
    			<div class="fr">
    					<input type="text" required name="product_price" value="<%=r.getProduct_price() %>"  placeholder="Price" class="textBox">
    			</div>
    			<div class="clr"></div>
    		</div>
    		<!---Phone No.---->


    		


    		



    		<!---Submit Button------>
    		<div class="box" style="background: white;
    width: 237px;
    margin-top: 42px;">
    				<input type="Submit" style="background-color: #3C91E6;" name="Submit" class="submit" value="SUBMIT">
    		</div>
    		<!---Submit Button----->
      </form>
  </div>
  <!--Body of Form ends--->
  </body>
</html>