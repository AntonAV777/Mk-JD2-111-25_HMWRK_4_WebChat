<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<html>
<head>
    <title>Мои сообщения - WebChat</title>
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
            max-width: 800px;
            margin: 50px auto;
        }
        h1 {
            color: #007bff;
            margin-bottom: 30px;
            text-align: center;
        }
        .message-list {
            list-style: none;
            padding: 0;
        }
        .message-item {
            background-color: #e9f5f9;
            border: 1px solid #d1ecf1;
            padding: 15px;
            margin-bottom: 15px;
            border-radius: 8px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.05);
        }
        .message-item strong {
            color: #2c3e50;
        }
        .message-item .meta-info {
            font-size: 0.85em;
            color: #666;
            margin-bottom: 8px;
        }
        .message-item .meta-info span {
            margin-right: 15px;
        }
        .message-item p {
            margin: 0;
            color: #333;
            line-height: 1.5;
        }
        .no-messages {
            text-align: center;
            color: #666;
            font-style: italic;
            padding: 20px;
            background-color: #f8f9fa;
            border-radius: 8px;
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
    <h1>Мои сообщения</h1>

    <c:if test="${not empty requestScope.error}">
        <p style="color: red;">${requestScope.error}</p>
    </c:if>

    <c:choose>
        <c:when test="${not empty requestScope.receivedMessages && fn:length(requestScope.receivedMessages) > 0}">
            <ul class="message-list">
                <c:forEach var="message" items="${requestScope.receivedMessages}">
                    <li class="message-item">
                        <div class="meta-info">
                            <span>От: <strong><c:out value="${message.senderName}"/></strong></span>
                            <fmt:formatDate value="${message.sentAt}" pattern="dd.MM.yyyy HH:mm"/>
                        </div>
                        <p><c:out value="${message.text}"/></p>
                    </li>
                </c:forEach>
            </ul>
        </c:when>
        <c:otherwise>
            <p class="no-messages">У вас пока нет входящих сообщений.</p>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
