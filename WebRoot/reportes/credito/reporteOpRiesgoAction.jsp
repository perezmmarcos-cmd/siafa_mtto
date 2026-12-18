<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script type="text/javascript">
		function jsTitular() {	
			if (!jsRequeridosTodos("fechaInicioreporteRiesgo,fechaFinreporteRiesgo", document.siafaForm)) {
					alert('Todos los filtros son requeridos para generar el reporte');
					return;
			} 
			document.getElementById("op").value = "generarArchivo";
			document.getElementById("subOp").value = "titular";
			alert(document.getElementById("subOp").value);
			document.siafaForm.submit();	
		}
		
		function jsAval() {	
			if (!jsRequeridosTodos("fechaInicioreporteRiesgo,fechaFinreporteRiesgo", document.siafaForm)) {
					alert('Todos los filtros son requeridos para generar el reporte');
					return;
			} 
			document.getElementById("op").value = "generarArchivo";
			document.getElementById("subOp").value = "aval";
			alert(document.getElementById("subOp").value);
			document.siafaForm.submit();	
		}
	
		function jsOperacion() {	
			if (!jsRequeridosTodos("fechaInicioreporteRiesgo,fechaFinreporteRiesgo", document.siafaForm)) {
					alert('Todos los filtros son requeridos para generar el reporte');
					return;
			} 
			document.getElementById("op").value = "generarArchivo";
			document.getElementById("subOp").value = "operacion";
			alert(document.getElementById("subOp").value);
			document.siafaForm.submit();	
		}

		function jsExcepciones() {	
			if (!jsRequeridosTodos("fechaInicioreporteRiesgo,fechaFinreporteRiesgo", document.siafaForm)) {
					alert('Todos los filtros son requeridos para generar el reporte');
					return;
			} 
			document.getElementById("op").value = "generarArchivo";
			document.getElementById("subOp").value = "excepcion";
			alert(document.getElementById("subOp").value);
			document.siafaForm.submit();	
		}
		
		
		function jsBuro() {	
			if (!jsRequeridosTodos("fechaInicioreporteRiesgo,fechaFinreporteRiesgo", document.siafaForm)) {
					alert('Todos los filtros son requeridos para generar el reporte');
					return;
			} 
			document.getElementById("op").value = "generarArchivo";
			document.getElementById("subOp").value = "buro";
			alert(document.getElementById("subOp").value);
			document.siafaForm.submit();	
		}

		
		function jsScoring() {	
			if (!jsRequeridosTodos("fechaInicioreporteRiesgo,fechaFinreporteRiesgo", document.siafaForm)) {
					alert('Todos los filtros son requeridos para generar el reporte');
					return;
			} 
			document.getElementById("op").value = "generarArchivo";
			document.getElementById("subOp").value = "scoring";
			alert(document.getElementById("subOp").value);
			document.siafaForm.submit();	
		}
				
		function jsMopA() {	
			if (!jsRequeridosTodos("fechaInicioreporteRiesgo,fechaFinreporteRiesgo", document.siafaForm)) {
					alert('Todos los filtros son requeridos para generar el reporte');
					return;
			} 
			document.getElementById("op").value = "generarArchivo";
			document.getElementById("subOp").value = "mopA";
			alert(document.getElementById("subOp").value);
			document.siafaForm.submit();	
		}
				
		
		function jsMopB() {	
			if (!jsRequeridosTodos("fechaInicioreporteRiesgo,fechaFinreporteRiesgo", document.siafaForm)) {
					alert('Todos los filtros son requeridos para generar el reporte');
					return;
			} 
			document.getElementById("op").value = "generarArchivo";
			document.getElementById("subOp").value = "mopB";
			alert(document.getElementById("subOp").value);
			document.siafaForm.submit();	
		}
		
		
</script>
<html:form method="REQUEST" action="/ReporteOpRiesgoAction">
	<table width="95%" align="center">
		<tr>
			<td height="35px">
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
			<td align="center">
				<fieldset
					style="width: 90%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Titular
					</legend>
						
				</fieldset>
			</td>
		</tr>
		<tr>
			<td width="100%" align="center">
				<table width="300px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td>
							<botonTag:boton action="Generar Titulares" id="btnRptGenerar0" call="jsTitular();" proceso="3" name="siafaForm" />	
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td align="center">
				<fieldset
					style="width: 90%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Aval
					</legend>
				</fieldset>
			</td>
		</tr>
		<tr>
			<td width="100%" align="center">
				<table width="300px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td>
							<botonTag:boton action="Generar Avales" id="btnRptGenerar1" call="jsAval();" proceso="3" name="siafaForm" />	
						</td>
					</tr>
				</table>
			</td>
		</tr>
		
		<tr>
			<td align="center">
				<fieldset
					style="width: 90%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Operación
					</legend>
						
				</fieldset>
			</td>
		</tr>
		<tr>
			<td width="100%" align="center">
				<table width="300px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td>
							<botonTag:boton action="Generar Operaciones" id="btnRptGenerar2" call="jsOperacion();" proceso="3" name="siafaForm" />	
						</td>
					</tr>
				</table>
			</td>
		</tr>
		
		
		<tr>
			<td align="center">
				<fieldset
					style="width: 90%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Excepciones
					</legend>
						
				</fieldset>
			</td>
		</tr>
		<tr>
			<td width="100%" align="center">
				<table width="300px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td>
							<botonTag:boton action="Generar Excepciones" id="btnRptGenerar3" call="jsExcepciones();" proceso="3" name="siafaForm" />	
						</td>
					</tr>
				</table>
			</td>
		</tr>
		
		<tr>
			<td align="center">
				<fieldset
					style="width: 90%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Buro
					</legend>
						
				</fieldset>
			</td>
		</tr>
		<tr>
			<td width="100%" align="center">
				<table width="300px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td>
							<botonTag:boton action="Generar Buro" id="btnRptGenerar4" call="jsBuro();" proceso="3" name="siafaForm" />	
						</td>
					</tr>
				</table>
			</td>
		</tr>
		
		
		<tr>
			<td align="center">
				<fieldset
					style="width: 90%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Scoring
					</legend>
						
				</fieldset>
			</td>
		</tr>
		<tr>
			<td width="100%" align="center">
				<table width="300px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td>
							<botonTag:boton action="Generar Scoring" id="btnRptGenerar5" call="jsScoring();" proceso="3" name="siafaForm" />	
						</td>
					</tr>
				</table>
			</td>
		</tr>
		
		
			
		<tr>
			<td align="center">
				<fieldset
					style="width: 90%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Mop A
					</legend>
						
				</fieldset>
			</td>
		</tr>
		<tr>
			<td width="100%" align="center">
				<table width="300px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td>
							<botonTag:boton action="Generar Mop A" id="btnRptGenerar6" call="jsMopA();" proceso="3" name="siafaForm" />	
						</td>
					</tr>
				</table>
			</td>
		</tr>
		
		
		<tr>
			<td align="center">
				<fieldset
					style="width: 90%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Mop B
					</legend>
						
				</fieldset>
			</td>
		</tr>
		<tr>
			<td width="100%" align="center">
				<table width="300px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td>
							<botonTag:boton action="Generar Mop B" id="btnRptGenerar7" call="jsMopB();" proceso="3" name="siafaForm" />	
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