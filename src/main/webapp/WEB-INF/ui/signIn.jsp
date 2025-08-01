<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Вход в WebChat</title>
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
            max-width: 450px;
            width: 90%;
            margin: 20px auto;
            background: #ffffff;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 8px 16px rgba(0,0,0,0.15);
            box-sizing: border-box;
        }
        h1 {
            color: #007bff;
            text-align: center;
            margin-bottom: 30px;
            font-size: 2.2em;
        }
        form div {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
            color: #555;
            font-size: 1.05em;
        }
        input[type="text"], input[type="password"] {
            width: calc(100% - 20px);
            padding: 12px;
            border: 1px solid #c0e0f0;
            border-radius: 8px;
            box-sizing: border-box;
            font-size: 1em;
            transition: border-color 0.3s ease, box-shadow 0.3s ease;
        }
        input[type="text"]:focus, input[type="password"]:focus {
            border-color: #007bff;
            box-shadow: 0 0 0 3px rgba(0,123,255,0.2);
            outline: none;
        }
        button {
            width: 100%;
            padding: 14px 15px;
            background-color: #28a745;
            color: white;
            border: none;
            border-radius: 30px;
            font-size: 1.1em;
            font-weight: bold;
            cursor: pointer;
            transition: background-color 0.3s ease, transform 0.2s ease;
            box-shadow: 0 4px 8px rgba(40,167,69,0.3);
        }
        button:hover {
            background-color: #218838;
            transform: translateY(-2px);
            box-shadow: 0 6px 12px rgba(40,167,69,0.4);
        }
        .message {
            text-align: center;
            margin-bottom: 15px;
            padding: 10px;
            border-radius: 5px;
            font-size: 0.95em;
        }
        .error-message {
            color: #dc3545;
            background-color: #f8d7da;
            border: 1px solid #f5c6cb;
        }
        .success-message {
            color: #28a745;
            background-color: #d4edda;
            border: 1px solid #c3e6cb;
        }
        .link {
            text-align: center;
            margin-top: 25px;
            font-size: 1em;
        }
        .link a {
            color: #007bff;
            text-decoration: none;
            font-weight: bold;
        }
        .link a:hover {
            text-decoration: underline;
        }
        @media (max-width: 768px) {
            .container {
                padding: 25px;
            }
            h1 {
                font-size: 2em;
            }
        }
    </style>
</head>
<body>
<div class="container">
    <h1>Вход в WebChat</h1>
    <c:if test="${not empty requestScope.error}">
        <p class="message error-message">${requestScope.error}</p>
    </c:if>
    <c:if test="${param.registration == 'success'}">
        <p class="message success-message">Регистрация прошла успешно! Теперь вы можете войти.</p>
    </c:if>
    <c:if test="${param.logout == 'success'}">
        <p class="message success-message">Вы успешно вышли из системы.</p>
    </c:if>
    <c:if test="${param.error == 'accessDenied' || param.error == 'notLoggedIn' || param.error == 'adminAccessRequired'}">
        <p class="message error-message">Для доступа к этой странице необходимо войти в систему или иметь соответствующие права.</p>
    </c:if>


    <form action="${pageContext.request.contextPath}/api/login" method="post">
        <div>
            <label for="login">Логин:</label>
            <input type="text" id="login" name="login" required autocomplete="username">
        </div>
        <div>
            <label for="password">Пароль:</label>
            <input type="password" id="password" name="password" required autocomplete="current-password">
        </div>
        <div>
            <button type="submit">Войти</button>
        </div>
    </form>
    <div class="link">
        <p>Еще нет аккаунта? <a href="${pageContext.request.contextPath}/go/signUp">Зарегистрироваться</a></p>
    </div>
</div>
</body>
</html>