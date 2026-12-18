<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
<title>:: FINANMADRID :: PLD</title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/grid.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/RowEditor.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/PagingStore.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/utilerias.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Format.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Date.js"></script>



<script type="text/javascript">

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

		function jsSolicitudesPrime() {	
			if (!jsRequeridosTodos("fechaInicioreporteRiesgo,fechaFinreporteRiesgo", document.siafaForm)) {
					alert('Todos los filtros son requeridos para generar el reporte');
					return;
			} 
			document.getElementById("op").value = "generarArchivo";
			document.getElementById("subOp").value = "solicitudesPrime";
			document.siafaForm.submit();	
		}
		
		
</script>
</head>
<body onLoad="" onKeyDown="javascript:jsVerificarF5()">

<html:form method="REQUEST" action="/RptSolicitudesSubPrime">
	<table width="95%" align="center">
		<tr>
			<td align="center" class="SubTit" >
				Reporte Solicitudes Ingresadas SubPrime
			</td>
		</tr>
		<tr>
			<td height="35px">
			</td>
		</tr>
		
	<tr>
	<td class="Estilo3" align="left">
		<logic:messagesPresent>
			<html:messages id="error">
				<bean:write name="error" />
			</html:messages>
		</logic:messagesPresent>
	</td>
	</tr>
	<tr>
		<td class="mensaje" align="left">
			<logic:messagesPresent message="true">
				<html:messages id="message" message="true">
					<bean:write name="message" />
				</html:messages>
			</logic:messagesPresent>
		</td>
	</tr>		
		
		<tr>
		<td>
		<table align="center">
		<tr>
							<td class="datos" align="center" width="10%">
								Fecha Inicial
							</td>
							<td width="30%">
							  <html:text name="siafaForm" property="fechaInicioreporteRiesgo" styleId="fechaInicioreporteRiesgo" readonly="true" styleClass="datosTxtEntrada" size="9"/>
							  <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario0" border="0"/>             
								<script type="text/javascript">
								  Calendar.setup({
								  inputField     :    "fechaInicioreporteRiesgo",
								  ifFormat       :    "%d/%m/%Y",
								  button         :    "imgCalendario0"
								  });
								</script>
							</td>
							<td class="datos" align="right" width="10%">
								Fecha Final
							</td>
							<td width="30%">
							  <html:text name="siafaForm" property="fechaFinreporteRiesgo" styleId="fechaFinreporteRiesgo" readonly="true" styleClass="datosTxtEntrada"  size="9"/>
							  <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
								<script type="text/javascript">
								  Calendar.setup({
								  inputField     :    "fechaFinreporteRiesgo",
								  ifFormat       :    "%d/%m/%Y",
								  button         :    "imgCalendario1"
								  });
								</script>
							</td>
						
			</tr>
						</table>
						</td>
		</tr>

		<tr>
			<td width="100%" align="center">
				<table width="300px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td>
									<html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsSolicitudesPrime();"/>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	
		
	</table>
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
	<html:hidden name="siafaForm" property="fechaInicioreporteRiesgo" styleId="fechaInicioreporteRiesgo" />
	<html:hidden name="siafaForm" property="fechaFinreporteRiesgo" styleId="fechaFinreporteRiesgo" />
	
</html:form>
</body>
</html>