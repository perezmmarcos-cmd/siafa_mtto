<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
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
<title>:: FINANMADRID :: Riesgos</title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/procesosActivos.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>


<script>
function jsGenerarReporte() {

	document.getElementById("op").value = "generarArchivo";
	document.getElementById("subOp").value = "DiasDeAtraso";
	document.siafaForm.submit();

}

</script>

<html:form method="REQUEST" action="/reportes/riesgos/ReporteDiasDeAtraso">
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="left">
							Reporte Días de Atraso
			</td>
		</tr>
		<tr>
			<td height="50px">
			</td>
		</tr>
		
		<tr>
			<td>
				<table width="800px" border="0" align="center">
					<tr>
						<td class="datos" align="left" width="110px">
							Año y mes (YYYYMM): &nbsp;

						</td>
						<td width="150px" align="left">
							<nested:select property="mes" styleId="mes">
								<option value="">
									--Seleccione--
								</option>
								<nested:optionsCollection label="periodo" value="periodo" property="periodosContables" />
							</nested:select>
						</td>
						<td class="datos" align="left" width="110px">
							Propietario: 
						</td>
						<td align="left" width="110px">
							FINANMADRID

						</td>
						<td class="datos" align="left" width="110px">
							Tipo Cartera
						</td>
						<td align="left" width="110px">
							<nested:select property="tipoCartera" styleId="tipoCartera">
								<option value="">
									--Seleccione--
								</option>
								<nested:optionsCollection label="descripcion" value="idTipoCartera" property="tiposCartera" />
							</nested:select>
						</td>						
					</tr>
					<tr>
						<td height="60px" colspan="6" />
					</tr>
					<tr>
						<td align="center" colspan="6">
							<botonTag:boton action="Generar&nbsp;Reporte" id="btnRptGenerar" call="jsGenerarReporte();" proceso="3" name="siafaForm" />
						</td>
					</tr>
				</table>

			</td>
		</tr>
	</table>
	<nested:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
