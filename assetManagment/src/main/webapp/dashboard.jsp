<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Dashboard - EmpAsset</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

    <style>
        body {
            background-color: #f5f9ff;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .section-title {
            color: #003366;
            margin-top: 40px;
        }

        .navbar-brand {
            font-weight: bold;
        }

        .table th {
            background-color: #003366;
            color: white;
        }

        .table td {
            background-color: #ffffff;
        }

        .btn-nav {
            margin-left: 10px;
        }

        .card {
            box-shadow: 0 4px 8px rgba(0,0,0,0.05);
            border: none;
            margin-bottom: 30px;
        }

        .card-header {
            background-color: #e6f0ff;
            font-weight: 600;
        }

        .welcome-msg {
            font-size: 18px;
            color: #333;
        }
    </style>
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container-fluid">
        <a class="navbar-brand" href="#">EmpAsset</a>
        <span class="text-white ms-auto me-3 welcome-msg">
            Welcome, <c:out value="${employee.name}" />
        </span>
        <a href="/employee/logout" class="btn btn-danger btn-sm">Logout</a>
    </div>
</nav>

<div class="container mt-4">

    <!-- Request Buttons -->
    <div class="text-end mb-3">
        <a href="/employee/requestAsset" class="btn btn-outline-primary btn-sm btn-nav">Request New Asset</a>
        <a href="/employee/serviceRequest" class="btn btn-outline-warning btn-sm btn-nav">Raise Service Request</a>
    </div>

    <!-- Assigned Assets -->
    <div class="card">
        <div class="card-header">My Assigned Assets</div>
        <div class="card-body p-0">
            <table class="table table-striped table-hover m-0">
                <thead>
                    <tr>
                        <th>Asset No</th>
                        <th>Asset Name</th>
                        <th>Category</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="asset" items="${assets}">
                        <tr>
                            <td>${asset.assetNo}</td>
                            <td>${asset.assetName}</td>
                            <td>${asset.category}</td>
                            <td>${asset.status}</td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty assets}">
                        <tr>
                            <td colspan="4" class="text-center text-muted">No assets assigned yet.</td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>

    <!-- Asset Requests -->
    <div class="card">
        <div class="card-header">My Asset Requests</div>
        <div class="card-body p-0">
            <table class="table table-striped table-hover m-0">
                <thead>
                    <tr>
                        <th>Request ID</th>
                        <th>Asset Name</th>
                        <th>Category</th>
                        <th>Status</th>
                        <th>Requested On</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="req" items="${assetRequests}">
                        <tr>
                            <td>${req.id}</td>
                            <td>${req.assetName}</td>
                            <td>${req.category}</td>
                            <td>${req.status}</td>
                            <td>${req.requestDate}</td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty assetRequests}">
                        <tr>
                            <td colspan="5" class="text-center text-muted">No asset requests yet.</td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>

    <!-- Service Requests -->
    <div class="card">
        <div class="card-header">My Service Requests</div>
        <div class="card-body p-0">
            <table class="table table-striped table-hover m-0">
                <thead>
                    <tr>
                        <th>Request ID</th>
                        <th>Asset ID</th>
                        <th>Issue Type</th>
                        <th>Description</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="sr" items="${serviceRequests}">
                        <tr>
                            <td>${sr.id}</td>
                            <td>${sr.assetId}</td>
                            <td>${sr.issueType}</td>
                            <td>${sr.description}</td>
                            <td>${sr.status}</td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty serviceRequests}">
                        <tr>
                            <td colspan="5" class="text-center text-muted">No service requests yet.</td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

</body>
</html>
