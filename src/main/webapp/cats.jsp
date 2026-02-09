<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%--
  Created by IntelliJ IDEA.
  User: StartSoft
  Date: 09.02.2026
  Time: 17:45
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
  <c:forEach items="${cats}" var="cat">
    <h2>${cat.name}</h2>
  </c:forEach>
</body>
</html>
