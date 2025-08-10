<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Asset Service Request</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <h2>Service Request</h2>
    <form action="/employee/serviceRequest" method="post">
        <div class="mb-3">
            <label>Asset ID</label>
            <input type="number" name="assetId" class="form-control" required />
        </div>
        <div class="mb-3">
            <label>Issue Type</label>
            <input type="text" name="issueType" class="form-control" required />
        </div>
        <div class="mb-3">
            <label>Description</label>
            <textarea name="description" class="form-control" required></textarea>
        </div>
        <button class="btn btn-warning">Submit Request</button>
    </form>
</div>
</body>
</html>
