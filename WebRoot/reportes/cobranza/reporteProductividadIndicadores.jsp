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
function jsGenerarReporte() {

	document.getElementById("op").value = "generarArchivo";
	document.getElementById("subOp").value = "generarArchivo";
	document.siafaForm.submit();

}

function jsGeneraReporteMomento(){

	document.getElementById("op").value = "generarArchivo";
	document.getElementById("subOp").value = "generarActual";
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

<html:form method="REQUEST" action="/reportes/cobranza/ReporteProductividadIndicadores">
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="left">
							Reporte Indicadores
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
			  			<td class="datos"><bean:message key="PagoProv.fecha_inicio"/></td>
		        	
		        		<td width="20%">
						<html:text name="siafaForm" property="txtFechaInicio" styleId="txtFechaInicio" readonly="true" styleClass="datosTxtEntrada" size="15"/>
						<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario4" border="0"/>             
							<script type="text/javascript">
							  Calendar.setup({
							  inputField     :    "txtFechaInicio",
							  ifFormat       :    "%d/%m/%Y",
							  button         :    "imgCalendario4"});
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
			        	<td class="datos"><bean:message key="PagoProv.fecha_fin"/></td>
			        	
			        	
			        	<td width="20%">
						<html:text name="siafaForm" property="txtFechaFin" styleId="txtFechaFin" readonly="true" styleClass="datosTxtEntrada" size="15"/>
						<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario3" border="0"/>             
							<script type="text/javascript">
							  Calendar.setup({
							  inputField     :    "txtFechaFin",
							  ifFormat       :    "%d/%m/%Y",
							  button         :    "imgCalendario3"});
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
					</tr>
					
					<tr>
						<td align = "center">
							<html:link href="javaScript:jsGeneraReporte()"
								styleClass="boton" styleId="btnExtraerArchivo">Extraer</html:link>
						</td>
						<td align = "center">
							<html:link href="jsGeneraReporteMomento()"
								styleClass="boton" styleId="btnExtraerArchivoMomento">Actual</html:link>
						</td>
					</tr>
				</table>

			</td>
		</tr>
	</table>
	<nested:hidden name="siafaForm" property="op" styleId="op" />
	<nested:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
