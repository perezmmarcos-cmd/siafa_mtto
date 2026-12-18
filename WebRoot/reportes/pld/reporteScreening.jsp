<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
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
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">

<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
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
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<script>
function jsGenerarReporte() {

	if(compararFechas(document.getElementById("txtFechaIni").value, document.getElementById("txtFechaEnd").value)){
		alert("La fecha final debe ser mayor a la fecha inicial");
		return;
	}else{
		document.getElementById("op").value = "generarArchivo";
		document.siafaForm.submit();
	}


}
function jsGeneraReporte() {

	if(document.getElementById("txtFechaIni").value != '' && document.getElementById("txtFechaEnd").value != ''){
		jsGenerarReporte();
	}
	else{
		alert('Ambas fechas son necesarias');
		return;	
	}
	
}

function compararFechas(fechaIni, fechaFin){
	var formatDateIni = stringToDate(fechaIni,"dd/MM/yyyy","/");
	var formatDateFin = stringToDate(fechaFin,"dd/MM/yyyy","/");
	
	if(formatDateFin <= formatDateIni){
		return true;
	}
	else{
		return false;
	}
}


function stringToDate(_date,_format,_delimiter)
{
            var formatLowerCase=_format.toLowerCase();
            var formatItems=formatLowerCase.split(_delimiter);
            var dateItems=_date.split(_delimiter);
            var monthIndex=formatItems.indexOf("mm");
            var dayIndex=formatItems.indexOf("dd");
            var yearIndex=formatItems.indexOf("yyyy");
            var month=parseInt(dateItems[monthIndex]);
            month-=1;
            var formatedDate = new Date(dateItems[yearIndex],month,dateItems[dayIndex]);
            return formatedDate;
}

function jsVerify(vo, path, boo){
	MuestraCalendario(vo, path, boo);
}


</script>

<html:form method="REQUEST" action="/reportes/pld/ReporteScreening">
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="TitPrinc" align="center">
							Reporte Screening
			</td>
		</tr>
		<tr>
			<td height="50px">
			</td>
		</tr>
		
		<tr>
			<td align="center" class="SubTit2" colspan="2">
				<nested:write name="siafaForm" property="mensajeError"  /><br/><br/>
			</td>
		</tr>
		
		<tr>
			<td>
				<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
			  		<tr>
			  			<td class="datos" width="10%"><bean:message key="PagoProv.fecha_inicio"/></td>
		        	
						<td width="20%">
							<html:text property="txtFechaIni" size="13" title="Fecha inicial" maxlength="10" styleId="txtFechaIni" readonly="true" />
							&nbsp;
							<a href="javascript:jsVerify(document.siafaForm.txtFechaIni,'<%=request.getContextPath()%>/general/','false');">
								<IMG vaalt="Indicar la fecha" align="absmiddle" border="0" src="<%=request.getContextPath()%>/images/calendar.gif">
							</a>
							<span class="Estilo3">*</span>
						</td>
		        		
			        	<td class="datos" width="10%"><bean:message key="PagoProv.fecha_fin"/></td>
			        	
						<td width="20%">
							<html:text property="txtFechaEnd" size="13" title="Fecha final" maxlength="10" styleId="txtFechaEnd" readonly="true" />
							&nbsp;
							<a href="javascript:jsVerify(document.siafaForm.txtFechaEnd,'<%=request.getContextPath()%>/general/','false');">
								<IMG vaalt="Indicar la fecha" align="absmiddle" border="0" src="<%=request.getContextPath()%>/images/calendar.gif">
							</a>
							<span class="Estilo3">*</span>
						</td>
						
						<td class="datos" width="20%" align="center"><bean:message key="screening.status"/></td>
						
						<td width="20%" align="center">
							<nested:select property="idEstatus" styleId="idEstatus">
								<option value="0">
									--TODOS--
								</option>
								<nested:optionsCollection label="descripcion" value="cveStatus" property="lstEstatus" />
							</nested:select>
						</td>
						<td class="datos" width="20%" align="center"><bean:message key="screening.tipoRelacion"/></td>
						
						<td width="20%" align="center">
							<nested:select property="tipoRelacion" styleId="tipoRelacion">
								<option value="0">
									--TODOS--
								</option>
								<nested:optionsCollection label="descripcion" value="cveRelacionComercial" property="lstRelacion" />
							</nested:select>
						</td>
			        	
			  	  	</tr>
			  	  	
					<tr>
						<td align = "center">
							<html:link href="javaScript:jsGeneraReporte()" styleClass="boton" styleId="btnExtraerArchivo">Extraer</html:link>
						</td>
					</tr>
					
				</table>

			</td>
		</tr>
	</table>
	<nested:hidden name="siafaForm" property="op" styleId="op" />
	<nested:hidden name="siafaForm" property="mensajeError" styleId="mensajeError" />
	<nested:hidden name="siafaForm" property="idEstatus" styleId="idEstatus" />
	<nested:hidden name="siafaForm" property="tipoRelacion" styleId="tipoRelacion" />
</html:form>

