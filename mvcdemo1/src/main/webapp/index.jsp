<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<!-- Latest compiled and minified CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

<!-- Latest compiled JavaScript -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</head>
<body>
<div class="container">
  <h1>Body index</h1>
   <form action="register">
   <div class="mb-3">  <!-- mb means margin bottom -->
   <input  class="form-control" name="fname" placeholder="Hey! What's your Name">
   </div>
   <div class="mb-3"> 
   <input  class="form-control" name="lname" placeholder="Last Name">
   </div>
   
   <div>
   <button class="btn btn-danger">Submit</button>
   </div>
   </form>

</div>

</body>
</html>