<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Отправить сообщение - WebChat</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 0;
        }
        .header {
            background-color: #2c3e50;
            color: white;
            padding: 15px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            box-shadow: 0 2px 5px rgba(0,0,0,0.2);
        }
        .header a {
            color: white;
            text-decoration: none;
            margin-left: 20px;
            padding: 8px 12px;
            border-radius: 5px;
            transition: background-color 0.3s ease;
        }
        .header a:hover {
            background-color: #34495e;
            text-decoration: none;
        }
        .container {
            background-color: #fff;
            padding: 40px;
            border-radius: 8px;
            box-shadow: 0 0 15px rgba(0, 0, 0, 0.1);
            width: 100%;
            max-width: 600px;
            margin: 50px auto;
            text-align: center;
        }
        h1 {
            color: #007bff;
            margin-bottom: 30px;
        }
        .form-group {
            margin-bottom: 20px;
            text-align: left;
        }
        label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
            color: #555;
        }
        select, textarea {
            width: calc(100% - 20px);
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
            font-size: 16px;
        }
        textarea {
            resize: vertical;
            min-height: 100px;
        }
        button {
            background-color: #28a745;
            color: white;
            padding: 12px 20px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 18px;
            width: 100%;
            transition: background-color 0.3s ease;
        }
        button:hover {
            background-color: #218838;
        }
        .message {
            margin-top: 20px;
            padding: 10px;
            border-radius: 5px;
            font-weight: bold;
        }
        .success {
            background-color: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }
        .error {
            background-color: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
    </style>
</head>
<body>
<div class="header">
    <div>
        Добро пожаловать, <strong><c:out value="${sessionScope.currentUser.fullName}"/></strong> (<c:out value="${sessionScope.currentUser.role.roleName}"/>)
    </div>
    <div>
        <a href="${pageContext.request.contextPath}/go/user/message">Отправить сообщение</a>
        <a href="${pageContext.request.contextPath}/go/user/chats">Мои сообщения</a>
        <c:if test="${sessionScope.currentUser.role == 'ADMIN'}">
            <a href="${pageContext.request.contextPath}/go/admin/statistics">Статистика</a>
        </c:if>
        <a href="${pageContext.request.contextPath}/api/logout">Выйти</a>
    </div>
</div>

<div class="container">
    <h1>Отправить новое сообщение</h1>

    <c:if test="${not empty requestScope.error}">
        <div class="message error">
                ${requestScope.error}
        </div>
    </c:if>

    <c:if test="${not empty requestScope.message}">
        <div class="message success">
                ${requestScope.message}
        </div>
    </c:if>

    <form action="${pageContext.request.contextPath}/api/message" method="post">
        <div class="form-group">
            <label for="recipient">Получатель:</label>
            <select id="recipient" name="recipient" required>
                <option value="">Выберите пользователя из списка</option>
                <c:forEach var="user" items="${requestScope.allUsers}">
                    <c:if test="${user.id != sessionScope.currentUser.id}">
                        <option value="${user.id}"><c:out value="${user.fullName}"/> (<c:out value="${user.login}"/>)</option>
                    </c:if>
                </c:forEach>
            </select>
        </div>
        <div class="form-group">
            <label for="text">Текст сообщения:</label>
            <textarea id="text" name="text" rows="5" placeholder="Введите ваше сообщение здесь..." required></textarea>
        </div>
        <button type="submit">Отправить сообщение</button>
    </form>
</div>
</body>
</html>
