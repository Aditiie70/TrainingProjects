<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hexaware EmpAsset Portal</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

    <link href="https://fonts.googleapis.com/css2?family=Poppins&display=swap" rel="stylesheet">

    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background: linear-gradient(to bottom right, #e6f0ff, #ffffff);
            min-height: 100vh;
        }

        .hero {
            background-image: url('https://download.logo.wine/logo/Hexaware_Technologies/Hexaware_Technologies-Logo.wine.png');
            background-position: center;
            background-repeat: no-repeat;
            background-size: 400px; 
            height: 250px;
        }

        .btn-custom {
            width: 200px;
            font-size: 18px;
        }

        footer {
            background-color: #003366;
            color: white;
            padding: 15px 0;
        }
    </style>
</head>
<body>


<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container-fluid">
        <a class="navbar-brand" href="#">
            <img src="https://learn.moneysukh.com/wp-content/uploads/2024/09/Hexaware-Technologies-IPO-Details-Launch-Date-Share-Price-Size-Review.png" 
            alt="Hexaware Logo" 
            style="height: 60px; width: auto;">

        </a>
        <span class="navbar-text text-white fw-bold">
            Asset Management System - EmpAsset
        </span>
    </div>
</nav>


<div class="hero d-flex justify-content-center align-items-center text-center">
</div>


<div class="container text-center mt-5">
    <h2 class="mb-4">Welcome to Hexaware's EmpAsset Portal</h2>
    <p class="lead">Manage, Track & Support Your Company Assets Seamlessly</p>

    <div class="d-flex justify-content-center gap-4 mt-4 flex-wrap">
        <a href="/employee/login" class="btn btn-success btn-lg btn-custom">Employee Login</a>
        <a href="/admin/login" class="btn btn-primary btn-lg btn-custom">Admin Login</a>
        <a href="/employee/register" class="btn btn-outline-dark btn-lg btn-custom">Register</a>
    </div>
</div>


<footer class="text-center mt-5">
    <div class="container">
        <p class="mb-0">&copy; 2025 Hexaware Technologies. All rights reserved.</p>
    </div>
</footer>

</body>
</html>
