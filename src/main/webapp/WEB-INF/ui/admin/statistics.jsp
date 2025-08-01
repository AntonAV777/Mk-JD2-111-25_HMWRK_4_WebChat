<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<html>
<head>
    <title>Панель администратора - WebChat</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            margin: 0;
            padding: 0;
            background-color: #f0f2f5;
            color: #333;
        }
        .header {
            background-color: #2c3e50;
            color: white;
            padding: 15px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            box-shadow: 0 2px 5px rgba(0,0,0,0.2);
            flex-wrap: wrap;
        }
        .header div {
            margin: 5px 0;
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
        }
        .container {
            max-width: 900px;
            margin: 30px auto;
            background: #ffffff;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 8px 16px rgba(0,0,0,0.1);
        }
        h1 {
            color: #007bff;
            margin-bottom: 30px;
            text-align: center;
            font-size: 2.5em;
        }
        .stats-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 25px;
            margin-bottom: 40px;
        }
        .stat-card {
            background-color: #e9f5f9;
            padding: 25px;
            border-radius: 10px;
            text-align: center;
            box-shadow: 0 4px 8px rgba(0,0,0,0.08);
            transition: transform 0.2s ease, box-shadow 0.2s ease;
        }
        .stat-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 6px 12px rgba(0,0,0,0.12);
        }
        .stat-card h2 {
            margin-top: 0;
            color: #34495e;
            font-size: 1.3em;
            margin-bottom: 15px;
        }
        .stat-card p {
            font-size: 3em;
            font-weight: bold;
            color: #007bff;
            margin: 0;
        }
        .active-users-section {
            margin-top: 30px;
            border-top: 1px solid #eee;
            padding-top: 30px;
        }
        .active-users-section h2 {
            text-align: center;
            color: #007bff;
            margin-bottom: 25px;
            font-size: 2em;
        }
        .active-users-list ul {
            list-style: none;
            padding: 0;
            display: flex;
            flex-wrap: wrap;
            gap: 12px;
            justify-content: center;
        }
        .active-users-list li {
            background-color: #d4edda;
            color: #155724;
            padding: 10px 18px;
            border-radius: 25px;
            font-size: 1em;
            font-weight: 600;
            box-shadow: 0 2px 4px rgba(0,0,0,0.08);
        }
        .no-active-users {
            text-align: center;
            color: #666;
            font-style: italic;
            padding: 20px;
            background-color: #f8f9fa;
            border-radius: 8px;
        }
        .error-message {
            color: #dc3545;
            text-align: center;
            margin-bottom: 20px;
            padding: 12px;
            background-color: #f8d7da;
            border: 1px solid #f5c6cb;
            border-radius: 8px;
            font-weight: bold;
        }
        @media (max-width: 768px) {
            .header {
                flex-direction: column;
                align-items: flex-start;
                padding: 15px;
            }
            .header a {
                margin-left: 0;
                margin-top: 10px;
            }
            .container {
                padding: 25px;
                margin: 20px auto;
            }
            h1 {
                font-size: 2em;
            }
            .stats-grid {
                grid-template-columns: 1fr;
            }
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
        <a href="${pageContext.request.contextPath}/go/admin/statistics">Статистика</a>
        <a href="${pageContext.request.contextPath}/api/logout">Выйти</a>
    </div>
</div>

<div class="container">
    <h1>Панель администратора: Общая статистика</h1>

    <c:if test="${not empty requestScope.error}">
        <p class="error-message">${requestScope.error}</p>
    </c:if>

    <div class="stats-grid">
        <div class="stat-card">
            <h2>Всего зарегистрированных пользователей</h2>
            <p><c:out value="${requestScope.totalUsers}"/></p>
        </div>
        <div class="stat-card">
            <h2>Всего отправленных сообщений</h2>
            <p><c:out value="${requestScope.totalMessages}"/></p>
        </div>
    </div>

    <div class="active-users-section">
        <c:choose>
            <c:when test="${not empty requestScope.activeUsers and fn:length(requestScope.activeUsers) > 0}">
                <h2>Активные пользователи онлайн (${fn:length(requestScope.activeUsers)})</h2>
                <div class="active-users-list">
                    <ul>
                        <c:forEach var="userLogin" items="${requestScope.activeUsers}">
                            <li><c:out value="${userLogin}"/></li>
                        </c:forEach>
                    </ul>
                </div>
            </c:when>
            <c:when test="${sessionScope.currentUser.role.roleName == 'ADMIN'}">
                <h2>Активные пользователи онлайн (1)</h2>
                <div class="active-users-list">
                    <ul>
                        <li><c:out value="${sessionScope.currentUser.login}"/> (Администратор)</li>
                    </ul>
                </div>
            </c:when>
            <c:otherwise>
                <h2>Активные пользователи онлайн (0)</h2>
                <p class="no-active-users">В данный момент нет активных пользователей в системе.</p>
            </c:otherwise>
        </c:choose>
    </div>
</div>
</body>
</html>
