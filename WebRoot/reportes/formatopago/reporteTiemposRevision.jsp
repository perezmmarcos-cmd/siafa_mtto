<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>


<script>
function jsGenerarReporte() {

	//if (!manipulaObj("cboPeriodo",
	//		document.siafaForm, "V")) {
			
		document.getElementById("op").value = "generaReporteTiemposRevision";
		document.siafaForm.submit();
	//}
}
function jsCarga() {
}
</script>
<html:form method="REQUEST" action="/reportes/formatopago/ReporteTiemposRevision">
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="left">
							Reporte Tiempos de Revisión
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
						<td class="datos" align="left" width="110px">


						</td>
						<td align="left" width="110px">


						</td>
					</tr>
					<tr>
						<td height="60px" colspan="6" />
					</tr>
					<tr>
						<td align="center" colspan="6">
							<html:link href="javaScript:jsGenerarReporte()"
								styleClass="boton" styleId="btnGenerarRpt">Generar Reporte</html:link>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<nested:hidden name="siafaForm" property="op" styleId="op" />
</html:form>
