<%@ page errorPage="Frames_error.jsp" %>
<html>
<head>
<title>:: FINANMADRID :: Sistema FinanMadrid</title>
<link rel="SHORTCUT ICON" href="<%=request.getContextPath()%>/media/images/logo.ico"/>
</head>
<frameset rows="120,*" frameborder="NO" border="0" framespacing="0">
  <frame src="Top.do?" name="indexFrame" scrolling="NO" noresize >
  <frame src="<%=request.getContextPath()%>/home.jsp" name="mainFrame" >
</frameset>
<noframes></noframes>
</html>
