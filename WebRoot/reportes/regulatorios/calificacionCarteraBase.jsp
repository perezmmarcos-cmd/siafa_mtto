<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script>

	function jsGenerarReporte() {
		
		if (!jsRequeridosTodos("cboPeriodo,comboCartera", document.siafaForm)) {
			alert('Todos los filtros son requeridos para generar el reporte');
			return;
		} 
		document.getElementById("op").value = "generarArchivo";
		document.getElementById("subOp").value = "CalificacionCarteraBase";
		document.siafaForm.submit();
	}
	
	function jsCarga() {
	}

</script>
<html:form method="REQUEST" action="/CalificacionCarteraBase">
	<table width="95%" align="center">
		<tr><td height="30px"></td></tr>
		<tr>
			<td align="center">
				<table width="800px" border="0" align="center">
					<tr>
						<td class="datos" align="left" width="100px">
							Periodo (YYYYMM): 
						</td>
						<td width="200px" align="left">
							<html:select property="cboPeriodo" styleId="cboPeriodo">
								<html:option value="" key="seleccionar" />
								<html:optionsCollection label="periodo" value="idPeriodo" property="periodosContables" />
							</html:select>
						</td>
						<td align="right" class="datos" width="80px">
							Propietario:
						</td>
						<td align="left" class="datos"  width="200px">
							FINANMADRID
						</td>
						<td align="left" class="datos" width="80px">
							Tipo Cartera:
						</td>
						<td align="left" nowrap="nowrap" width="150px">
							<html:select property="comboCartera" styleId="comboCartera" >	
								<html:option value="" key="seleccionar" />							
								<html:optionsCollection property="tipoCarteraList"  label="descripcion" value="idTipoCartera" />
							</html:select>
						</td>
					</tr>
					<tr>
						<td height="60px" colspan="6" />
					</tr>
					<tr>
						<td align="center" colspan="6">							
							<botonTag:boton action="Generar&nbsp;Reporte" id="btnGenerarRpt" call="jsGenerarReporte();" proceso="3" name="siafaForm" />
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
