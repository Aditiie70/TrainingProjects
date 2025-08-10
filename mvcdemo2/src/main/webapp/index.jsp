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
<link href="images/logo.png" rel="icon">
</head>
    <div class="container-fluid">
      
      <div class="row">
          <div class="col-sm-6">
            <img alt="sorry..." class="img img-thumbnail" src="images/Homie.jpg">
          </div>
          <div class="col-sm-6">
            <h3>Register Page</h3>
            <form action="register">
              <div class="mb-3">
                <input type="email" class="form-control" name="email" placeholder="Email:" required >
              </div>
              <div class="mb-3">
                <input type="password" class="form-control" name="password" placeholder="Password:" >
              </div>
              <div class="mb-3">
                <input type="text" class="form-control" name="fullname" placeholder="FullName:" >
              </div>
              <div class="mb-3">
                <input type="tel" class="form-control" name="phone" placeholder="Phone:" >
              </div>
              <div class="mb-3">
                <textarea class="form-control" rows="" cols="" name="address" placeholder="Address:"></textarea>
              </div>
              <div class="mb-3">
                <input type="radio" name="gender" value="male">Male
                <input type="radio" name="gender" value="female">FeMale
              </div>
              <div class="mb-3">
                <button type="submit" class="btn btn-primary">SignUp</button>
                <button type="reset" class="btn btn-danger" >Reset</button>
              </div>
              
            </form>
          </div>
      </div>
      
    </div>
</body>

</html>