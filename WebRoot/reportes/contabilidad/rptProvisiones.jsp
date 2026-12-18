<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

	<script type="text/javascript">
		
		function jsGenerarReporte() {
			
			if (!jsRequeridosTodos("estatusSelect,cboPropietario,tipoReporte", document.siafaForm)) {
				alert('Todos los filtros son requeridos para generar el reporte');
				return;
			}
			
			document.getElementById("op").value="generarArchivo";
			
			if (document.getElementById("tipoReporte").value == 1) {
				document.getElementById("subOp").value="ProvisionComisionApertura";
			
			} else if (document.getElementById("tipoReporte").value == 2) {
				document.getElementById("subOp").value="ProvisionComisionCedida";
				
			} else if (document.getElementById("tipoReporte").value == 3) {
				document.getElementById("subOp").value="ProvisionIntereses";
			}
			document.forms[0].submit();
		}
		
		function jsLimpiar() {
			document.getElementById("estatusSelect").value= "";
			document.getElementById("cboCartera").value= "";
			document.getElementById("tipoReporte").value= "";
			document.getElementById("cboPropietario").value= "";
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

	<html:form method="POST" action="/procesos/RptProvisiones">
		<table align="center" width="100%">
			<tr><td height="30px"></td></tr>
			<tr class="pestana" align="center">
				<td>
					<table width="100%">
						<tr>
							<td align="center">
								<table width="700px">
									<tr>
										<td align="left" class="datos" width="90px">Tipo Reporte:</td>
										<td align="left"  nowrap="nowrap">
											<html:select	name="siafaForm" property="tipoReporte" styleId="tipoReporte">
												<html:option value="" key="seleccionar" />
	   											<option value="1">Comision Apertura</option>
	   											<option value="2">Comision Cedida</option>
	   											<option value="3">Provision Interes</option>
	   										</html:select>
										</td>
										<td align="left" class="datos" width="110px">Periodo (YYYYMM):</td>
										<td align="left" nowrap="nowrap">
											<html:select property="periodoSelected" styleId="estatusSelect">
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection label="periodo" value="idPeriodo" property="periodosContables" />
											</html:select>
										</td>
									</tr>
									<tr>
										<td height="10px"></td>
									</tr>
									<tr>
										<td align="left" class="datos" width="70px">
											Propietario:
										</td>
										<td align="left" nowrap="nowrap" width="200px">
											<html:select name="siafaForm" property="cboPropietario" styleId="cboPropietario" size="3"  onchange="jsShowCartera()">
												<html:optionsCollection property="propietariosList" label="descripcion" value="clave" />
											</html:select>
										</td>
										<td align="left" class="datos" width="90px"><bean:message key="ProcesosContables.cartera"/></td>
										<td align="left" nowrap="nowrap">
											<html:select property="cboCartera" styleId="cboCartera" multiple="true">
		                						<html:optionsCollection property="lstCartera" label="descripcion" value="clave"/>
		                					</html:select>
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		<tr height="40px"><td>&nbsp;</td>
		</tr> 
		<tr>
			<td width="100%" align="center">
				<table>
		             <tr>	
		           		<td align="left">
	  	    				<table width="340px" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td>
										<botonTag:boton action="Generar Reporte" id="btnComisiones" call="jsGenerarReporte();" proceso="3" name="siafaForm" />	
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
