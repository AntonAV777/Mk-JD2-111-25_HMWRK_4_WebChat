<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Ошибка!</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            margin: 0;
            padding: 0;
            background-color: #ffe0e0;
            color: #333;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
        }
        .container {
            max-width: 700px;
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
            color: #dc3545;
            margin-bottom: 25px;
            font-size: 2.8em;
            text-shadow: 1px 1px 2px rgba(0,0,0,0.05);
        }
        p {
            margin-bottom: 15px;
            font-size: 1.1em;
            line-height: 1.6;
            color: #555;
        }
        .error-details {
            background-color: #f8d7da;
            border: 1px solid #f5c6cb;
            padding: 20px;
            margin-top: 30px;
            text-align: left;
            border-radius: 8px;
            font-family: 'Consolas', 'Courier New', monospace;
            font-size: 0.95em;
            color: #721c24;
            overflow-x: auto;
        }
        .error-details strong {
            color: #a71d2a;
        }
        .button {
            display: inline-block;
            padding: 14px 28px;
            margin-top: 30px;
            background-color: #007bff;
            color: white;
            text-decoration: none;
            border-radius: 30px;
            font-size: 1.1em;
            font-weight: bold;
            transition: background-color 0.3s ease, transform 0.2s ease;
            box-shadow: 0 4px 8px rgba(0,123,255,0.3);
        }
        .button:hover {
            background-color: #0056b3;
            transform: translateY(-2px);
            box-shadow: 0 6px 12px rgba(0,123,255,0.4);
        }
        @media (max-width: 768px) {
            .container {
                padding: 25px;
            }
            h1 {
                font-size: 2.2em;
            }
        }
    </style>
</head>
<body>
<div class="container">
    <h1>Упс! Что-то пошло не так!</h1>
    <p>Произошла непредвиденная ошибка на сервере. Мы уже работаем над ее устранением.</p>

    <c:if test="${not empty requestScope.errorMessage}">
        <p><strong>Сообщение об ошибке:</strong> <br> <c:out value="${requestScope.errorMessage}"/></p>
    </c:if>

    <c:if test="${not empty pageContext.exception}">
        <div class="error-details">
            <p><strong>Тип исключения:</strong> <c:out value="${pageContext.exception['class'].name}"/></p>
            <p><strong>Сообщение:</strong> <c:out value="${pageContext.exception.message}"/></p>
            <p>Пожалуйста, попробуйте еще раз или свяжитесь с поддержкой, если проблема повторится.</p>
            <p>Для более подробной информации проверьте логи сервера.</p>
        </div>
    </c:if>
    <a href="${pageContext.request.contextPath}/go/index" class="button">Вернуться на главную страницу</a>
</div>
</body>
</html>