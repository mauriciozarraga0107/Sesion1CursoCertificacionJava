<%@ page import="java.util.Date" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Ejemplo JSP Básico</title>
</head>
<body>
 <h1>¡Hola Mundo desde JSP!</h1>
 <p>La fecha y hora actuales en el servidor son:</p>
 <%-- Expresión JSP para mostrar la fecha --%>
 <p><b><%= new Date() %></b></p>
</body>
</html>