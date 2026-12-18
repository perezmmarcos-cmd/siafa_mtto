<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
	<title>:: FINANMADRID :: Reportes SIAFA</title>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

	<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
	<link href="<%=request.getContextPath()%>/media/css/EstiloReportes.css" rel="stylesheet" type="text/css">		

	<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
	<script type="text/javascript" src="scripts/tools.js"></script>


	<html:base/>
</head>
<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	function jsCarga() {
		mostrarMascara();
		document.forms[0].action = window.location.href.slice(window.location.href.indexOf('path') + 5);
		document.forms[0].submit();		
	}
	function jsPath(){
		
		return window.location.href.slice(window.location.href.indexOf('path') + 5);
	}
</script>
<body onload="jsCarga();" onKeyDown="javascript:jsVerificarF5()">

		<div id="divMascara" style="width:100%; height:100%;position: absolute; top:0; left:0;text-align:center;opacity:0.5;filter:alpha(opacity=50); background-color: #000000;">
			<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<td valign="middle" align="center">
						<table border="0" cellpadding="0" cellspacing="0">
							<tr><td><img src="<%=request.getContextPath()%>/images/Ventana_procesando.gif"></td></tr>
							<tr><td align="left"><font class="textSub">Generando reporte...</font></td></tr>
						</table>
					</td>
				</tr>
			</table>
		</div>		
		<form action="RptVentaXLS"></form>
</body>
</html:html>