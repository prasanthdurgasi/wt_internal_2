<!DOCTYPE html>
<html>
<head>
  <title>Library Login</title>
  <style>
    body {
      font-family: Arial;
      background: #f0f4f8;
      text-align: center;
      margin-top: 100px;
    }
    form {
      background: #fff;
      padding: 30px;
      border-radius: 10px;
      display: inline-block;
      box-shadow: 0 0 10px #ccc;
    }
    input {
      margin: 10px;
      padding: 8px;
      width: 200px;
    }
    input[type=submit] {
      background: #007bff;
      color: white;
      border: none;
      cursor: pointer;
    }
  </style>
</head>
<body>
  <h2>Library Login</h2>
  <form action="validate.jsp" method="post">
    <input type="text" name="htno" placeholder="Enter HTNo" required><br>
    <input type="password" name="password" placeholder="Enter Password" required><br>
    <input type="submit" value="Login">
  </form>
</body>
</html>
