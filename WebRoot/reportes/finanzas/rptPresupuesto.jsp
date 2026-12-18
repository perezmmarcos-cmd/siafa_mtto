<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>


<script>
function jsGenerarReporte() {
	if (!jsRequeridosTodos("cboPeriodo,cboCartera,cveTipoPersnoa", document.reportesSiafaForm)) {
		alert('Todos los filtros son requeridos para generar el reporte');
		return;
	} 
	document.getElementById("op").value = "generador";
	document.reportesSiafaForm.submit();
	
}
function jsCarga() {
}
</script>
<html:form method="REQUEST" action="/finanzas/rptPresupuesto">
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="left">
							Presupuesto
			</td>
		</tr>
		<tr>
			<td height="50px">
			</td>
		</tr>
	</table>
	<table width="95%" align="center">
		<tr>
			<td align="center">
				<table width="800px" border="0" align="center">
					<tr>
						<td class="datos" align="left" width="110px">
							Periodo (YYYYMM): &nbsp;

						</td>
						<td width="150px" align="left">
							<nested:select property="cboPeriodo" styleId="cboPeriodo">
								<html:option value="" key="seleccionar" />
								<nested:optionsCollection label="periodo" value="idPeriodo" property="periodosContables" />
							</nested:select>
						</td>
						<td align="left" class="datos" width="70px">
							<bean:message key="ProcesosContables.cartera" />
						</td>
						<td align="left" nowrap="nowrap" width="200px">
							<html:select property="cboCartera" styleId="cboCartera" multiple="true">
								<html:optionsCollection property="lstCartera" label="descripcion" value="clave" />
							</html:select>
						</td>
						<td align="left" class="datos" width="80px">
							Tipo Persona:
						</td>
						<td align="left" nowrap="nowrap" width="150px">
							<html:select property="cveTipoPersnoa" styleId="cveTipoPersnoa">
								<html:option value="" key="seleccionar" />
								<html:optionsCollection property="tipoPersonaList"  label="descripcion" value="clave" />
							</html:select>
						</td>
					</tr>
					<tr>
						<td height="60px" colspan="6" />
					</tr>
					<tr>
						<td align="center" colspan="6">
							<html:link href="javaScript:jsGenerarReporte()" styleClass="boton" styleId="btnGenerarRpt">Generar Reporte</html:link>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<nested:hidden name="reportesSiafaForm" property="op" styleId="op" />
</html:form>
