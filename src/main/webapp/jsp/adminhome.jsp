<%@page import="java.sql.Date"%>
<%@page import="com.example.demo.bean.User"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html lang="en">
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0">

	<!-- Boxicons -->
	<link href='https://unpkg.com/boxicons@2.0.9/css/boxicons.min.css' rel='stylesheet'>
	<!-- My CSS -->
	<link rel="stylesheet" href="style1.css">

	<title>AdminHub</title>
</head>
<body>


	<!-- SIDEBAR -->
	<section id="sidebar">
		<a href="#" class="brand">
			<i class='bx bxs-smile'></i>
			<span class="text">AdminHub</span>
		</a>
		<ul class="side-menu top">
			<li class="active">
				<a href="#">
					<i class='bx bxs-dashboard' ></i>
					<span class="text">Dashboard</span>
				</a>
			</li>
			<li>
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
			<li>
				<a href="adfarminstruments">
					<i class='bx bxs-shopping-bag-alt' ></i>
					<span class="text">Farm instruments</span>
				</a>
			</li>
			<li>
				<a href="adrentinstruments">
					<i class='bx bxs-shopping-bag-alt' ></i>
					<span class="text">Rent instruments</span>
				</a>
			</li>
			<li>
				<a href="feedbacks">
					<i class='bx bxs-shopping-bag-alt' ></i>
					<span class="text">All Feedbacks</span>
				</a>
			</li>
		</ul>
		<ul class="side-menu">
			
			<li>
			 
                    <a href="index" class="logout">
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
					<input type="search" placeholder="Search...">
					<button type="submit" class="search-btn"><i class='bx bx-search' ></i></button>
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
					<a href=""><i class='bx bxs-calendar-check' ></i>
					<span class="text">					
						<p>Rent Orders</p>
						
					</span></a>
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
			
			<a href="finalorders"><button style="height: 41px;width: 153px;background-color:#3c91e6;margin-left:100px;margin-top:75px;border-radius: 32px;    border: none;
color: white;
    font-size: 17px;">Orders</button></a>

			<a href="rentorders"><button style="    height: 41px;
    width: 153px;
    background-color: #3c91e6;
    margin-left: 80px;
    border-radius: 32px;    border: none;

color: white;
    font-size: 17px;">Rent Orders</button></a>

		
				
			</div>
		</main>
		<!-- MAIN -->
	</section>
	<!-- CONTENT -->
	

	<script src="script.js"></script>
</body>
</html>