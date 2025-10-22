<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration Page</title>

<style>
    /* Top bar styling */
    .top-bar {
        background-color: #f0f0f0;
        padding: 10px 20px;
        display: flex;
        justify-content: flex-end;  /* right side par lane ke liye */
        gap: 20px; /* links ke beech gap */
        box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        position: fixed;
        top: 0;
        left: 0;
        width: 100%;
    }

    .top-bar a {
        text-decoration: none;
        color: #333;
        font-weight: bold;
    }

    .top-bar a:hover {
        color: #007bff;
    }

    /* Page content ko niche push karne ke liye */
    body {
        margin: 0;
        padding-top: 60px; /* top bar ke neeche content aayega */
        font-family: Arial, sans-serif;
    }
</style>

</head>
<body>

    <div class="top-bar">
        <a href="reg">Create Registration</a>
        <a href="readReg">List Registration</a>
    </div>

    <div>
        <!-- Baaki page ka content yaha aayega -->
        <h1>Welcome to Registration Page</h1>
        <p>This is your main content area.</p>
    </div>

</body>
</html>
