<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Asset</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <h2>Add New Asset</h2>
    <form action="/admin/addAsset" method="post">
        <div class="mb-3">
            <label>Asset No</label>
            <input type="text" name="assetNo" class="form-control" required />
        </div>
        <div class="mb-3">
            <label>Asset Name</label>
            <input type="text" name="assetName" class="form-control" required />
        </div>
        <div class="mb-3">
            <label>Category</label>
            <input type="text" name="category" class="form-control" required />
        </div>
        <button class="btn btn-success">Add Asset</button>
    </form>
</div>
</body>
</html>
