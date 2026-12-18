<%@ page isErrorPage="true" %>
<html>
<body bgcolor="#ffffff">

<h1>Página de error Frames</h1>

<br>Se produjo un error en el Bean. Mensaje de error: <%= exception.getMessage() %><br>
Seguimiento de la pila: <pre><font color="red"><% 
 java.io.CharArrayWriter cw = new java.io.CharArrayWriter(); 
 java.io.PrintWriter pw = new java.io.PrintWriter(cw,true); 
 exception.printStackTrace(pw); 
 out.println(cw.toString()); 
 %></font></pre>
<br></body>
</html>
