<!DOCTYPE html>  
<html lang="en">  
<head>  
    <meta charset="UTF-8">  
    <title>City Distance</title>  
    
    <!-- CSS Styles -->
    <style>         
        body {  
            font-family: Arial, sans-serif;  
            background: linear-gradient(135deg, #4c6ef5, #15aabf);  
            display: flex;  
            justify-content: center;  
            align-items: center;  
            height: 100vh;  
            margin: 0;  
        }  

        .container {  
            background: #fff;  
            padding: 30px;  
            width: 400px;  
            text-align: center;  
            border-radius: 12px;  
            box-shadow: 0 8px 20px rgba(0,0,0,0.2);  
        }  

        h2 {  
            color: #0b7285;  
            margin-bottom: 20px;  
        }  

        input {  
            width: 90%;  
            padding: 10px;  
            margin: 8px 0;  
            border: 2px solid #ced4da;  
            border-radius: 6px;  
        }  

        button {  
            width: 95%;  
            padding: 12px;  
            background: #0b7285;  
            border: none;  
            color: #fff;  
            font-size: 16px;  
            border-radius: 6px;  
            cursor: pointer;  
            margin-top: 10px;  
            transition: 0.3s;  
        }  

        button:hover {  
            background: #0994a9;  
        }  

        /* Modified result box to black & white */
        .result-box {  
            margin-top: 20px;  
            background: #ffffff;     /* white background */  
            padding: 15px;  
            border-left: 4px solid #000000;  /* black border */  
            border-radius: 6px;  
            font-weight: bold;  
            color: #000000;          /* black text */  
        }  
    </style>  
</head>  

<body>  
    <div class="container">  
        <h2>City Distance</h2>  

        <!-- Form to input cities -->
        <form action="DistanceServlet" method="post">  
            <input type="text" name="city1" placeholder="Enter City 1" required><br>  
            <input type="text" name="city2" placeholder="Enter City 2" required><br>  
            <button type="submit">Get Distance</button>  
        </form>  

        <!-- JSP code to display result returned from servlet -->
        <%   
            String result = (String) request.getAttribute("result");  
            if (result != null) {  
        %>  
            <div class="result-box">  
                <%= result %>  
            </div>  
        <% } %>  
    </div>  
</body>  
</html>
