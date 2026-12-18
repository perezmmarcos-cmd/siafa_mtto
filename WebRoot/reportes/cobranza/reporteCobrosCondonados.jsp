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

<link href="<%=request.getContextPath()%>/media/css/EstiloReportes.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="scripts/tools.js"></script>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/menus.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>


<script>
function jsGeneraReporte() {

	document.getElementById("op").value = "generarArchivo";
	document.siafaForm.submit();

}

</script>

<html:form method="REQUEST" action="/reporteCobrosCondonacionAction">
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="left">
							Reporte Moratorios Condonados
			</td>
		</tr>
		<tr>
			<td height="50px">
			</td>
		</tr>
		
		<tr>
			<td>
				<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
					
					<tr>
						<td align = "center">
							<html:link href="javaScript:jsGeneraReporte()"
								styleClass="boton" styleId="btnExtraerArchivo">Extraer</html:link>
						</td>
					</tr>
				</table>

			</td>
		</tr>
	</table>
	<nested:hidden name="siafaForm" property="op" styleId="op" />
</html:form>
