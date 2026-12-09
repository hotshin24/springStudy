<!-- jsp3 2.11 1. 입력하세요. -->
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!-- ch2 10 쿠키 5. 쿠키 읽어오기  -->
<%
Cookie[] cookies = request.getCookies();
String logId = "";
if (cookies != null) {
	for (Cookie cookie : cookies) {
		String name = cookie.getName();
		String value = cookie.getValue();
		/* 쿠키 id랑 똑같냐? */
		if (name.equals("id")) {
	/* 똑같으면 값 저장  */
	logId = value;
		}
	}
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>LOGIN 4</title>
</head>
<body>
	<form action="login" method="post">
		ID<input type="text" name="loginid" value=<%=logId%>><br>
		PW<input type="password" name="loginpw"><br> <input
			type="checkbox" checked="checked" name="checked"> ID 기억<br>
		<!-- jsp3 2.11 2. 입력하세요. -->
		<%
		String msg = (String) request.getAttribute("msg");
		%>
		<c:if test="${not empty msg}">
			<label><b><%=msg%></b></label>
			<br>
		</c:if>
		<input type="submit" value="LOGIN">
	</form>
</body>
</html>