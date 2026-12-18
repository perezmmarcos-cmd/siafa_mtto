<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script type="text/javascript">
	
	function jsExportaXLS() {
		
		if (!jsRequeridosTodos("fechaInicio, fechaFin", document.siafaForm)) {
			alert('Ingresar Fecha Inicio y Fecha Fin');
			return;
		} 
		document.getElementById("fechaInicio").value;
		document.getElementById("fechaFin").value;
		document.getElementById("op").value = "generarArchivo";
		document.getElementById("subOp").value = "serieVehiculoCredito";
		document.siafaForm.submit();
		
	}

	function jsCarga() {
		jsShowCartera();
		
	}

</script>
<html:form method="POST" action="/rptSiafa/credito/ReporteSerieVehiculoCredito">
	<table align="center" width="100%">
		<tr><td height="30px"> </td></tr>
		<tr>
			<td align="center">
				<fieldset style="width: 700px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Reporte de Serie
					</legend>
				</fieldset>
			</td>
		</tr>
		<tr><td height="15px" /></tr>
		<tr>
			<td align="center">
					<legend>
					</legend>
					<table width="600px">
						<tr><td height="10px" /></tr>
						<tr>
							
							<td width="10%" class="datos">Fecha Inicio</td>
				            <td width="30%">
				              <html:text name="siafaForm" property="fechaInicio" styleId="fechaInicio" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaInicio",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario1"});
				                </script>
				            </td>
				            <td width="10%" class="datos">
				            	Fecha Fin
				            </td>
				            <td width="30%">
				              <html:text name="siafaForm" property="fechaFin"  styleId="fechaFin" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaFin",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario2"});
				                </script>
				            </td>
							
						
						</tr>
					</table>
			</td>
		</tr>   
		<tr>
			<td height="30px">
				 
			</td>
		</tr>
		<tr>
		<td width="100%" align="center">
			<table>
	             <tr>	
	           		<td align="left">
  	    				<table width="340px" border="0" cellspacing="0" cellpadding="0">
							<tr>
								<td>
									<botonTag:boton action="Generar Reporte" id="btnRptGenerar" call="jsExportaXLS();" proceso="3" name="siafaForm" />  
								</td>
								<td>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</td>
	</tr>  
	</table>
	 <html:hidden name="siafaForm" property="op" styleId="op" />
	 <html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
