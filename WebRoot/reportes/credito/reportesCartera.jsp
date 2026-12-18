<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script type="text/javascript">
		function jsGenerarReporte() {
			if (!manipulaObj("cboCartera,cboClasfCarteraViva,cboPeriodo,cboFuenteDatos",document.siafaForm, "V")) {
				
				document.getElementById("op").value = "generarArchivo";
				
				
				if (document.getElementById("cboFuenteDatos").value == 1) {
					document.getElementById("subOp").value = "ReporteCarteraAmortizaciones";
					
				} else if (document.getElementById("cboFuenteDatos").value == 2) {
					document.getElementById("subOp").value = "ReporteCarteraContaConsolidada";
					
				} else if (document.getElementById("cboFuenteDatos").value == 3) {
					document.getElementById("subOp").value = "ReporteCarteraContaDiario";
				}
				
				document.siafaForm.submit();
			}
		}
		function jsCarga() {}
</script>
<html:form method="REQUEST" action="/rptSiafa/credito/reportesCartera">
	<tr><td height="50px">&nbsp;</td></tr>
	<tr>
		<td align="center">
			<table width="75%" align="center">
				<tr>
					<td>
						<fieldset
							style="width: 90%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
							<legend>
								Cartera
							</legend>
							<table width="60%" align="center">
								<tr>
									<td class="datos" width="100px" align="left">
										<bean:message key="ProcesosContables.cartera" />
									</td>
									<td align="left" width="200px">
										<html:select name="siafaForm" property="cboPropietario" styleId="cboPropietario">
											<html:option value="" key="seleccionar"> </html:option>
											<html:optionsCollection property="propietariosList" label="descripcion" value="clave" />
										</html:select>
									</td>
									<td class="datos" width="100px" align="left">
										Estatus:
									</td>
									<td align="left">
										<html:select property="cboEstatusGrupo" styleId="cboEstatusGrupo">
											<html:option value="" key="seleccionar"> </html:option>
											<html:optionsCollection property="estatusGruposList" label="descripcion" value="clave" />
										</html:select>
									</td>
								</tr>
							</table>
						</fieldset>
					</td>
				</tr>
				<tr>
					<td height="35px">
					</td>
				</tr>
				<tr>
					<td>
						<fieldset
							style="width: 90%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
							<legend>
								Contabilidad
							</legend>
							<table width="60%" align="center">
								<tr>
									<td class="datos" width="100px" align="left">
										Periodo (YYYYMM):
									</td>
									<td align="left" width="200px">
										<nested:select property="cboPeriodo" styleId="cboPeriodo">
											<html:option value="" key="seleccionar"> </html:option>
											<nested:optionsCollection label="periodo" value="idPeriodo" property="periodosContables" />
										</nested:select>
									</td>
									<td class="datos" width="100px" align="left">
										Base de Información:
									</td>
									<td align="left">
										<html:select property="cboFuenteDatos" styleId="cboFuenteDatos">
											<html:option value="" key="seleccionar"> </html:option>
											<html:optionsCollection property="fuenteDatosList"
												label="descripcion" value="clave" />
										</html:select>
									</td>
								</tr>
							</table>
						</fieldset>
					</td>
				</tr>
				<tr>
					<td height="35px">
					</td>
				</tr>
				<tr>
					<td width="100%" align="center">
						<table width="300px" border="0" cellspacing="0" cellpadding="0">
							<tr>
								<td>
									<botonTag:boton action="Generar Reporte" id="btnGenerarReporte" call="jsGenerarReporte();" proceso="3" name="siafaForm" />	
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
			<html:hidden name="siafaForm" property="op" styleId="op" />
			<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
		</td>
	</tr>
</html:form>
