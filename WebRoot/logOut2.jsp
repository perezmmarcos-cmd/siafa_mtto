<%@ page import="hildebrando.framework.logging.*"%>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
	Logger.log(Logger.INFO , "Sesion Cerrada para el Usuario - " + session.getAttribute("user"));
	session.invalidate();
%>
<html>
<head>
<title>Terminando Session</title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">

<script type="text/javascript">
function redirectUser(){
  window.parent.location="<%=request.getContextPath()%>/Index.do";
}
</script>

</head>
<body onload="setTimeout('redirectUser()', 3000)" class="Home">
	<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0" >
		<tr>
			<td align="center" valign="middle" style="color:#FFFFFF;">
				<h3>La sesión del usuario ha caducado, redireccionando a la pantalla de autenticación...</h3>			
			</td>
		</tr>
	</table>
</body>
</html>

