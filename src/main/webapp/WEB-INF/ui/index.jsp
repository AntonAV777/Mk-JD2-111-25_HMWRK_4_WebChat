<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Добро пожаловать в WebChat</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            margin: 0;
            padding: 0;
            background-color: #e0f2f7;
            color: #333;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
        }
        .container {
            max-width: 600px;
            width: 90%;
            margin: 20px auto;
            background: #ffffff;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 8px 16px rgba(0,0,0,0.15);
            text-align: center;
            box-sizing: border-box;
        }
        h1 {
            color: #007bff;
            margin-bottom: 25px;
            font-size: 2.5em;
            text-shadow: 1px 1px 2px rgba(0,0,0,0.05);
        }
        p {
            margin-bottom: 25px;
            font-size: 1.1em;
            line-height: 1.6;
            color: #555;
        }
        .button-group {
            margin-top: 30px;
        }
        .button-group a {
            display: inline-block;
            padding: 14px 28px;
            margin: 10px;
            background-color: #007bff;
            color: white;
            text-decoration: none;
            border-radius: 30px;
            font-size: 1.1em;
            font-weight: bold;
            transition: background-color 0.3s ease, transform 0.2s ease;
            box-shadow: 0 4px 8px rgba(0,123,255,0.3);
        }
        .button-group a:hover {
            background-color: #0056b3;
            transform: translateY(-2px);
            box-shadow: 0 6px 12px rgba(0,123,255,0.4);
        }
        @media (max-width: 768px) {
            .container {
                padding: 25px;
            }
            h1 {
                font-size: 2em;
            }
            .button-group a {
                display: block;
                width: calc(100% - 20px);
                margin: 10px auto;
            }
        }
    </style>
</head>
<body>
<div class="container">
    <h1>Добро пожаловать в WebChat!</h1>
    <p>Это простое и удобное веб-приложение для обмена сообщениями в реальном времени.</p>
    <p>Присоединяйтесь к нашему сообществу, чтобы общаться с друзьями и коллегами.</p>
    <div class="button-group">
        <a href="${pageContext.request.contextPath}/go/signIn">Войти в аккаунт</a>
        <a href="${pageContext.request.contextPath}/go/signUp">Создать новый аккаунт</a>
    </div>
    <p style="margin-top: 40px; font-size: 0.9em; color: #777;">
        Начните свое общение прямо сейчас!
    </p>
</div>
</body>
</html>