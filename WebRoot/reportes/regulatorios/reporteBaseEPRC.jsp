<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script>

	function jsGenerarReporte() {
		
		
		if (!jsRequeridosTodos("cboPeriodo,cboPropietario,cboTipoCartera,cboEstatusGrupo", document.siafaForm)) {
			alert('Todos los filtros son requeridos para generar el reporte');
			return;
		} 
		
		document.getElementById("subOp").value = "BaseEPRCConsumo";
		document.getElementById("op").value = "generarArchivo";
		document.siafaForm.submit();
		
	}
	
	function jsGenerarRepComercial() {
		if (!jsRequeridosTodos("cboPeriodo2", document.siafaForm)) {
			alert('El periodo es requerido para generar el reporte');
			return;
		} 
		document.getElementById("subOp").value = "BaseEPRCComercial";
		document.getElementById("op").value = "generarArchivo";
		document.siafaForm.submit();
		
	}
	
	function jsCarga() {
	}
	
</script>
<html:form method="REQUEST" action="/ReporteCIBanco">
	<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td height="30px">
			</td>
		</tr>
		<tr>
			<td align="center">
				<table width="800px" border="0" align="center">
					<tr>
						<td class="datos" align="left" width="110px">
							Periodo (YYYYMM): &nbsp;
						</td>
						<td width="150px" align="left">
							<nested:select name="siafaForm" property="cboPeriodo" styleId="cboPeriodo" >
								<html:option value="" key="seleccionar" />
								<nested:optionsCollection label="periodo" value="idPeriodo" property="periodosContables" />
							</nested:select>
						</td>
						<td align="left" class="datos" width="70px">
							Propietario:
						</td>
						<td align="left" nowrap="nowrap" width="200px">
							<html:select name="siafaForm" property="cboPropietario" styleId="cboPropietario" size="3">
								<html:optionsCollection property="propietariosList" label="descripcion" value="clave" />
							</html:select>
						</td>
						<td align="left" class="datos" width="80px">
							Tipo Cartera:
						</td>
						<td align="left" nowrap="nowrap" width="150px">
							<html:select name="siafaForm" property="cboTipoCartera" styleId="cboTipoCartera">
								<html:option value="" key="seleccionar"> </html:option>								
								<html:optionsCollection property="tipoPersonaList"  label="descripcion" value="clave" />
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
					<tr>
						<td height="60px" colspan="6" />
					</tr>
					<tr>
						<td align="center" colspan="6">
							<botonTag:boton action="Generar&nbsp;Reporte" id="btnGenerarRptConsumo" call="jsGenerarReporte();" proceso="3" name="siafaForm" />
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td height="50px">
			</td>
		</tr>
		<tr>
			<td class="SubTit" align="left">
							Información Comercial [Metodologia 2014]
			</td>
		</tr>
		<tr>
			<td height="50px">
			</td>
		</tr>
		<tr>
			<td align="center">
				<table width="800px" border="0" align="center">
				<tr>
					<td class="datos" align="left" width="110px">
						Periodo (YYYYMM): &nbsp;
		
					</td>
					<td width="150px" align="left">
						<nested:select property="cboPeriodo2" styleId="cboPeriodo2">
							<html:option value="" key="seleccionar" />
							<nested:optionsCollection label="periodo" value="idPeriodo" property="periodosContables" />
						</nested:select>
					</td>
					<td align="right" class="datos" width="70px">
						Propietario:
					</td>
					<td align="left" nowrap="nowrap" width="200px">
						FINANMADRID
					</td>
					<td align="right" class="datos" width="80px">
						Tipo Cartera:
					</td>
					<td align="left" nowrap="nowrap" width="150px">
						COMERCIAL
					</td>
				</tr>
				<tr>
					<td height="60px" colspan="6" />
				</tr>		
				<tr>
					<td align="center" colspan="6">
						<botonTag:boton action="Generar&nbsp;Reporte" id="btnRptComercial" call="jsGenerarRepComercial();" proceso="3" name="siafaForm" />	
					</td>
				</tr>
				
				</table>
		</td>
		</tr>
	</table>
	<nested:hidden name="siafaForm" property="subOp" styleId="subOp" />
	<nested:hidden name="siafaForm" property="op" styleId="op" />
</html:form>
