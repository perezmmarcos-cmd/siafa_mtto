<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script>
	function jsGenerarReporte() {
			document.getElementById("op").value = "generarArchivo";
			document.getElementById("subOp").value = "CarteraSeguros";
			document.siafaForm.submit();
			
	}
	
	function jsCarga() {
	}
</script>
<html:form method="REQUEST" action="/reportes/seguros/ReporteCarteraSeguros">
	<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td height="50px">
			</td>
		</tr>
		<tr>
			<td align="center">
				<table border="0" align="center">
					<tr>
						<td height="60px" >&nbsp; </td>
						<td height="60px" >&nbsp; </td>
						<td class="datos" align="right" width="150px">
							Año&nbsp;y&nbsp;mes&nbsp;(YYYYMM):</td>
						<td align="left">
							<html:select name="siafaForm" property="mes" styleId="mes">
								<html:option value="" key="seleccionar"> </html:option>
								<html:optionsCollection label="periodo" value="periodo" property="periodosContables" />
							</html:select></td>
						<td height="60px" >&nbsp; </td>
						<td height="60px" >&nbsp; </td>
					</tr>
					<tr>
						<td >&nbsp; </td>
						<td >&nbsp; </td>
						<td class="datos">Formato Excel 
							<html:radio property="excel" styleId="excel" value="1" /></td>
							
						<td align="right" class="datos">Formato Csv 
							<html:radio property="excel" styleId="excel" value="2" /></td>
						<td >&nbsp; </td>
						<td >&nbsp; </td>
					</tr>	
					<tr>
						<td >&nbsp; </td>
						<td >&nbsp; </td>
						<td align="right" class="datos">Ver. Nueva
							<html:radio property="version" styleId="version" value="2"  /></td>
						<td align="right" class="datos">Ver. Ant
							<html:radio property="version" styleId="version" value="1" /></td>
						<td >&nbsp; </td>
						<td >&nbsp; </td>
					</tr>	
					
					<tr>
						<td align="center" colspan="6">
							<botonTag:boton action="Generar Reporte" id="btnGenerarRpt" call="jsGenerarReporte();" proceso="3" name="siafaForm" />
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
