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
<title>:: FINANMADRID :: Pago Comisión</title>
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
	document.getElementById("subOp").value = "CierreOperaciones";
	document.siafaForm.submit();

}
function jsGeneraReporte() {

	cobranza.getValidaFechaGenerica(document.getElementById("txtFechaInicio").value,document.getElementById("txtFechaFin").value,function(result){
		if(result != '') {
            alert(result);
            return false;
        }
	});	
	
	jsGenerarReporte();
	
}
</script>

<html:form method="REQUEST" action="/reportes/formatopago/ReporteCierreOperaciones">
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="left">
							Reporte Cierre de Operaciones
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
			  			
  				<td width="10%" class="datos">Fecha Inicio</td>
  				<td width="20%">
					<html:text name="siafaForm" property="txtFechaInicio" styleId="txtFechaInicio" readonly="true" styleClass="datosTxtEntrada" size="15"/>
				<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario8" border="0"/>             
					<script type="text/javascript">
					  Calendar.setup({
					  inputField     :    "txtFechaInicio",
					  ifFormat       :    "%d/%m/%Y",
					  button         :    "imgCalendario8"});
					</script>
				</td>			        	
			        	
			        	
			        	
			        	
			        	<td class="datos"><bean:message key="PagoProv.hora_inicio"/></td>
			        	<td>
			          		<html:select property="cboHoraIni" style="Width:40px;" styleClass="datos">
			            		<html:optionsCollection property="lstHoraIni" label="nombre" value="valor"/>
			          		</html:select>
			          		&nbsp;:&nbsp;
			          		<html:select property="cboMinIni" style="Width:40px;" styleClass="datos">
			            		<html:optionsCollection property="lstMinIni" label="nombre" value="valor"/>
			          		</html:select>
			        	</td>

		            	<td width="10%" class="datos">Fecha Final</td>
		            	<td width="20%">
							<html:text name="siafaForm" property="txtFechaFin" styleId="txtFechaFin" readonly="true" styleClass="datosTxtEntrada" size="15"/>
						<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario9" border="0"/>             
							<script type="text/javascript">
							  Calendar.setup({
							  inputField     :    "txtFechaFin",
							  ifFormat       :    "%d/%m/%Y",
							  button         :    "imgCalendario9"});
							</script>
						</td>




			        	<td class="datos"><bean:message key="PagoProv.hora_fin"/></td>
			        	<td>
			          		<html:select property="cboHoraFin" style="Width:40px;" styleClass="datos">
			            		<html:optionsCollection property="lstHoraFin" label="nombre" value="valor"/>
			          		</html:select>
			          		&nbsp;:&nbsp;
			          		<html:select property="cboMinFin" style="Width:40px;" styleClass="datos">
			            		<html:optionsCollection property="lstMinFin" label="nombre" value="valor"/>
			          		</html:select>
			        	</td>
			  	  	</tr>
					
					<tr>
						<td align = "center">							
							<botonTag:boton action="Generar&nbsp;Reporte" id="btnRptGenerar" call="jsGeneraReporte();" proceso="3" name="siafaForm" />
						</td>
					</tr>
				</table>

			</td>
		</tr>
	</table>
	<nested:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
