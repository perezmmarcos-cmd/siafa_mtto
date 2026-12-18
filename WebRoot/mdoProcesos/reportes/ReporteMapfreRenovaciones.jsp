<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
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
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/procesosActivos.js"></script>
<script type="text/javascript">
	function jsGeneraXLS() {
		//mostrarMascara();
		document.getElementById("Msjs").innerHTML = " ";
		document.getElementById("op").value = "generarArchivo";
		document.getElementById("subOp").value = "MapfreRenovaciones";
		document.forms[0].submit();
	}
	function jsGeneraPre() {
		document.getElementById("Msjs").innerHTML = " ";
		document.getElementById("op").value = "generarArchivo";
		document.getElementById("subOp").value = "CreditosPreautorizados";
		document.forms[0].submit();
	}
</script>

<html:form method="POST" action="/ReporteMapfreRenovacion">
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="left">Mapfre Renovaciones</td>
		</tr>
		<tr>
		</tr>
	</table>
	<table width="95%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td>
				<table width="50%" border="0" align="center">
					<tr>
						<td class="datos" height="20"><DIV id="Msjs">
								<bean:write name="siafaForm" property="msj" />
							</DIV></td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td>
				<table width="50%" border="0" align="center">
					<tr>
						<td width="20%"><html:text name="siafaForm"
								property="fechaInicio" styleId="fechaInicio" readonly="true"
								styleClass="datosTxtEntrada" size="15" /> <img
							src="<%=request.getContextPath()%>/media/images/calendar.gif"
							id="imgCalendario8" border="0" /> <script type="text/javascript">
								Calendar.setup({
									inputField : "fechaInicio",
									ifFormat : "%d/%m/%Y",
									button : "imgCalendario8"
								});
							</script>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td>
				<table width="50%" border="0" cellspacing="0" cellpadding="0"
					align="center">
					<tr class="datos" align="left">
						<td><br> &nbsp; 
								<botonTag:boton action="Generar&nbsp;Reporte" id="btnRptGenerar" call="jsGeneraXLS();" proceso="3" name="siafaForm" />
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td><br></td>
		</tr>
	</table>
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="left">Creditos Pre autorizados</td>
		</tr>
		<tr>
	</table>
	<table width="95%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<td>
			<table width="50%" border="0" cellspacing="0" cellpadding="0"
				align="center">
				<tr class="datos" align="left">
					<td><br> &nbsp; 
					
						<botonTag:boton action="Generar&nbsp;Reporte" id="btnRptPreautori" call="jsGeneraPre();" proceso="3" name="siafaForm" />
					</td>
					
				</tr>
			</table>
		</td>
		</tr>
	</table>
	<nested:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
