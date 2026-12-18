<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1"><script>
    function jsVerificarF5(){
		var tecla=window.event.keyCode;
			if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
			}
	}
    
	function jsConsultar(){
			document.getElementById("op").value="consultar";			
			document.forms[0].submit();		
	}
	
	
</script>
</head>
<body onload="" onKeyDown="javascript:jsVerificarF5()">
	<html:form action="/CobranzaMultiva" method="post">
		<table width="100%" align="center">
			<tr>
				<td align="center" class="TitPrinc">
					Reporte Desglose Saldos
				</td>
			</tr>
		</table>
			  
	        <table width="100%">
				<tr>
 			    <td class="datos">
                 	Reporte Desglose Saldos XLS: <html:button property="btnSearch" value="Exportar" styleClass="boton"  onclick="jsConsultar();"/>
			    </td>
			    </tr>
			</table>
			
		<nested:hidden name="frmCobranzaMultiva" property="op" styleId="op" />

		</html:form>
</body>
</html>

