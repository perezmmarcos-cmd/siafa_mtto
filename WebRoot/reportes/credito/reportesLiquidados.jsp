<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script type="text/javascript">
	
	function jsExportaXLS() {
		
		if (!jsRequeridosTodos("cboPropietario, tipoReporte, periodoSelected", document.siafaForm)) {
			alert('Propietario, Tipo Reporte y Periodo son requeridos');
			return;
		} 
		
		document.getElementById("op").value = "generarArchivo";
		document.getElementById("subOp").value = "Liquidados";
		document.siafaForm.submit();
		
	}

	function jsLimpiar() {
		document.getElementById("cboPropietario").value= "";
		document.getElementById("cboCartera").value= "";
		document.getElementById("tipoReporte").value= "";
		document.getElementById("periodoSelected").value= "";
		
		jsShowCartera();
	}

	function jsCarga() {
		jsShowCartera();
		
	}

	function jsShowCartera() {
		var cboPropietario = document.getElementById("cboPropietario");
		var cboCIBanco = document.getElementById("cboCartera");
		
		if(cboPropietario.value == 2) { //CIBANCO
			cboCIBanco.style.visibility = 'visible';
		} else {
			cboCIBanco.style.visibility = 'hidden';
			cboCIBanco.value = '';
		} 
	}
</script>
<html:form method="POST" action="/rptSiafa/credito/reporteLiquidados">
	<table align="center" width="100%">
		<tr><td height="30px">&nbsp;</td></tr>
		<tr>
			<td align="center">
				<fieldset style="width: 700px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Propietario
					</legend>
					<table border="0" align="center">	
						<tr><td height="10px" /></tr>
						<tr>
							<td align="left" class="datos" width="70px">
							</td>
							<td align="left" nowrap="nowrap" width="200px">
								<html:select name="siafaForm" property="cboPropietario" styleId="cboPropietario" size="3"  onchange="jsShowCartera()">
									<html:optionsCollection property="propietariosList" label="descripcion" value="clave" />
								</html:select>
							</td>
							<td align="left" class="datos" width="90px">Venta:</td>
							<td align="left" nowrap="nowrap">
								<html:select property="cboCartera" styleId="cboCartera" multiple="true">
		         					<html:optionsCollection property="lstCartera" label="descripcion" value="clave"/>
		         				</html:select>
							</td>
						</tr>
					</table>
				</fieldset>
			</td>
		</tr>
		<tr><td height="15px" /></tr>
		<tr>
			<td align="center">
				<fieldset style="width: 700px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
					</legend>
					<table width="600px">
						<tr><td height="10px" /></tr>
						<tr>
							<td width="100px" class="datos" align="left" valign="middle">
								Tipo Reporte:
							</td>
							<td align="left" valign="middle">
								<html:select name="siafaForm"	property="tipoReporte" styleId="tipoReporte">
									<html:option value="" key="seleccionar"> </html:option>
									<option value="1">Liquidaciones</option>
									<option value="2">Proximos a liquidar</option>   											
								</html:select>
							</td>
							<td width="100px">&nbsp;</td> 
			            	<td width="150px" class="datos" align="left" valign="middle">
			            		Periodo (YYYYMM):
			            	</td>
							<td align="left" valign="middle">	
								<html:select	property="periodoSelected" styleId="periodoSelected">
									<html:option value="" key="seleccionar"> </html:option>
									<nested:optionsCollection label="periodo" value="idPeriodo" property="periodosContables" />
								</html:select>								
							</td>
						</tr>
					</table>
				</fieldset>
			</td>
		</tr>   
		<tr>
			<td height="30px">
				&nbsp;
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
									<botonTag:boton action="Generar&nbsp;Reporte" id="btnRptGenerar" call="jsExportaXLS();" proceso="3" name="siafaForm" />  
								</td>
								<td>
								</td>
							</tr>
						</table>
					</td>
					<td width="70px"></td>
	           		<td width="80px" align="right">
  	    				<html:button property="btnLimpiar" value="Limpiar" styleClass="boton" onclick="jsLimpiar()"/>
					</td>
       			</tr>
			</table>
		</td>
	</tr>  
	</table>
	 <html:hidden name="siafaForm" property="op" styleId="op" />
	 <html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
