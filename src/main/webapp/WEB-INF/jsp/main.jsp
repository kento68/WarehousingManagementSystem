<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>入出庫管理システム</title>
</head>
<body>
<h1>入出庫管理システム</h1>

<p><c:out value="${loginUser.name}"/>:ログイン中</p>
<p><a href="/WarehousingManagementSystem/Logout">ログアウト</a></p>

<form action="/WarehousingManagementSystem/Main" method="post">
</form>
</body>
</html>