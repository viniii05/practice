<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Registration</title>

    <%!
        // Declaration: available as a method in the JSP's servlet class
        public int square(int n) {
            return n * n;
        }
    %>
</head>
<body>

    <!-- JSTL: Print "Hello" 10 times -->
    <c:forEach begin="1" end="10" varStatus="loop">
        <c:out value="Hello" /><br />
    </c:forEach>

    <!-- Scriptlet: Print an H1 five times -->
    <%  
        for (int i = 0; i <= 5; i++) {
            out.println("<h1>hello from jsp view</h1>");
        }
    %>
	
	
		<c:forEach items="${pay}" var="sal">
			${sal}
	</c:forEach>
	

    <!-- EL/JSP Expression: Current Date -->
    <h2>Current Date: <%= java.time.LocalDate.now() %></h2>

    <!-- JSP Expression using declared method -->
    <h2>Square: <%= square(5) %></h2>

</body>
</html>
