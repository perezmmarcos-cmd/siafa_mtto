<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script>
function jsGenerarReporte() {
        	document.getElementById("op").value = "generarArchivo";	
        	document.getElementById("subOp").value = "CatFinanciero";
			document.siafaForm.submit();
}


function jsCarga() {}

</script>
<html:form method="REQUEST" action="/RptCatFinancieroAction">
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="left">
							Reporte Cat Financiero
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
						<td class="datosEtiqueta" width="70px">
							Propietario:
						</td>
						<td align="left" nowrap="nowrap" width="200px">
							<html:select property="cboPropietario" styleId="cboPropietario" styleClass="datos" multiple="true">
								<html:optionsCollection property="lstPropietario" label="descripcion" value="clave" />
							</html:select>
						</td>
					</tr>
				</table>
				<br/><br/>
				<table width="800px" border="0" align="center">
					<tr>
						<td align="center" colspan="6">
							<html:link href="javaScript:jsGenerarReporte()" styleClass="boton" styleId="btnGenerarRpt">Generar Reporte</html:link>
								
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
