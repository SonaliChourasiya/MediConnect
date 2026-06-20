<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
String user=(String)session.getAttribute("user");

if(user==null)
{
response.sendRedirect("login.html");
}
%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">
<title>Dashboard</title>

<link
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
rel="stylesheet">

<style>

body
{
margin:0;
padding:0;

background:url('./images/medical.jpg');

background-size:cover;
background-position:center;
background-repeat:no-repeat;

height:100vh;

font-family:Arial;
}

.overlay
{
width:100%;
height:100vh;

background:rgba(0,0,0,0.6);

display:flex;
justify-content:center;
align-items:center;
}

.dashboard-box
{
width:500px;

padding:40px;

border-radius:25px;

background:rgba(255,255,255,0.15);

backdrop-filter:blur(10px);

text-align:center;

color:white;

box-shadow:0 0 20px rgba(0,0,0,0.5);
}

.dashboard-box h1
{
font-size:45px;
margin-bottom:15px;
font-weight:bold;
}

.dashboard-box p
{
font-size:20px;
margin-bottom:35px;
}

.btn-custom
{
width:100%;

padding:14px;

font-size:18px;

border-radius:35px;

margin-top:15px;

font-weight:bold;

transition:0.3s;
}

.btn-custom:hover
{
transform:scale(1.05);
}

.logout-link
{
display:inline-block;

margin-top:25px;

color:white;

text-decoration:none;

font-size:18px;
}

.logout-link:hover
{
text-decoration:underline;
color:#ffc107;
}

</style>

</head>

<body>

<div class="overlay">

<div class="dashboard-box">

<h1>
 Welcome 👋
</h1>

<p>
Manage Your Medicines Easily
</p>

<a href="donate.html"
class="btn btn-success btn-custom">

❤️ Donate Medicine

</a>

<a href="search.html"
class="btn btn-primary btn-custom">

🔍 Search Medicine

</a>

<a href="AdminServlet"
class="btn btn-warning btn-custom">

⚙ Admin Panel

</a>

<a href="LogoutServlet"
class="logout-link">

Logout

</a>

</div>

</div>

</body>

</html>

