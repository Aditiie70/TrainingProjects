<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard - EmpAsset</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

    <style>
        body {
            background-color: #f5f9ff;
        }

        .navbar-brand {
            font-weight: bold;
        }

        .tab-content {
            padding-top: 20px;
        }

        .nav-link {
            cursor: pointer;
        }

        h3 {
            color: #003366;
        }
    </style>
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container-fluid">
        <a class="navbar-brand" href="#">EmpAsset Admin</a>
        <div class="ms-auto text-white">
            Logged in as: <strong>Admin</strong>
            <a href="/admin/logout" class="btn btn-sm btn-light ms-3">Logout</a>
        </div>
    </div>
</nav>

<div class="container mt-4">

    <!-- Header -->
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3>Admin Dashboard</h3>
        <a href="/admin/addAsset" class="btn btn-success">+ Add New Asset</a>
    </div>

    <!-- Tabs -->
    <ul class="nav nav-tabs" id="adminTabs" role="tablist">
        <li class="nav-item" role="presentation">
            <button class="nav-link active" id="assets-tab" data-bs-toggle="tab" data-bs-target="#assets" type="button" role="tab">All Assets</button>
        </li>
        <li class="nav-item" role="presentation">
            <button class="nav-link" id="requests-tab" data-bs-toggle="tab" data-bs-target="#requests" type="button" role="tab">Asset Requests</button>
        </li>
        <li class="nav-item" role="presentation">
            <button class="nav-link" id="service-tab" data-bs-toggle="tab" data-bs-target="#services" type="button" role="tab">Service Requests</button>
        </li>
    </ul>

    <!-- Tab Contents -->
    <div class="tab-content" id="adminTabsContent">

        <!-- All Assets -->
        <div class="tab-pane fade show active" id="assets" role="tabpanel">
            <table class="table table-bordered table-striped mt-3">
                <thead class="table-dark">
                <tr>
                    <th>Asset ID</th>
                    <th>Name</th>
                    <th>Category</th>
                    <th>Status</th>
                    <th>Assigned To</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="a" items="${assets}">
                    <tr>
                        <td>${a.id}</td>
                        <td>${a.assetName}</td>
                        <td>${a.category}</td>
                        <td>${a.status}</td>
                        <td>${a.assignedTo}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>

        <!-- Asset Requests -->
        <div class="tab-pane fade" id="requests" role="tabpanel">
            <table class="table table-bordered table-striped mt-3">
                <thead class="table-dark">
                <tr>
                    <th>Request ID</th>
                    <th>Employee ID</th>
                    <th>Asset Name</th>
                    <th>Category</th>
                    <th>Status</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="req" items="${assetRequests}">
                    <tr>
                        <td>${req.id}</td>
                        <td>${req.employeeId}</td>
                        <td>${req.assetName}</td>
                        <td>${req.category}</td>
                        <td>${req.status}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>

        <!-- Service Requests -->
        <div class="tab-pane fade" id="services" role="tabpanel">
            <table class="table table-bordered table-striped mt-3">
                <thead class="table-dark">
                <tr>
                    <th>Request ID</th>
                    <th>Asset ID</th>
                    <th>Employee ID</th>
                    <th>Issue Type</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="s" items="${serviceRequests}">
                    <tr>
                        <td>${s.id}</td>
                        <td>${s.assetId}</td>
                        <td>${s.employeeId}</td>
                        <td>${s.issueType}</td>
                        <td>${s.status}</td>
                        <td>
                            <form action="/admin/updateServiceStatus" method="post" class="d-flex">
                                <input type="hidden" name="id" value="${s.id}"/>
                                <select name="status" class="form-select form-select-sm me-2">
                                    <option ${s.status == 'Pending' ? 'selected' : ''}>Pending</option>
                                    <option ${s.status == 'Resolved' ? 'selected' : ''}>Resolved</option>
                                </select>
                                <button class="btn btn-sm btn-primary">Update</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>

    </div>
</div>

</body>
</html>
