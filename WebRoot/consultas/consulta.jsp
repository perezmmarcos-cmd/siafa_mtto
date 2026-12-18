<%@ page import="finanmadrid.comun.dominio.Resources"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<%
	if(session.getAttribute("user") == null) 
		response.sendRedirect("/siafa/logOut.jsp"); 
	session.setAttribute("idScr", Resources.resource.getString("pgMnConsultas"));
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>

<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<title>FINANMADRID. M&Eacute;XICO</title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

</script>
</head>

<body  class="Home" onKeyDown="javascript:jsVerificarF5()">
<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0">
  <tr>
    <td align="center" valign="middle">
      <table width="100" border="0" cellpadding="0" cellspacing="0">
        <tr>
          <td>
            <object classid="clsid:D27CDB6E-AE6D-11cf-96B8-444553540000" 
             codebase="http://download.macromedia.com/pub/shockwave/cabs/flash/swflash.cab#version=7,0,19,0" width="800" height="540">
              <param name="movie" value="<%=request.getContextPath()%>/media/images/dashInter.swf?ctxAct=<%=request.getContextPath()%>" />
              <param name="quality" value="high" />
              <param name="wmode" value="transparent"/>
              <embed src="<%=request.getContextPath()%>/media/images/dashInter.swf" quality="high" 
               pluginspage="http://www.macromedia.com/go/getflashplayer" type="application/x-shockwave-flash" width="800" height="540">
              </embed>
            </object>
          </td>
        </tr>
      </table>
    </td>
  </tr>
</table>
</body>
</html>
