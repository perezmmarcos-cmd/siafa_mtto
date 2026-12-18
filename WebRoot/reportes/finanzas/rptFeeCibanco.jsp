<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script>
function jsGenerarReporte() {
	if (!jsRequeridosTodos("cboPeriodo,cboPropietario", document.siafaForm)) {
		alert('El filtro de periodo y propietario es requerido para generar el reporte');
		return;
	} 
	document.getElementById("op").value = "generarArchivo";
	document.getElementById("subOp").value = "Fee";
	document.siafaForm.submit();
	
}



</script>
<html:form method="REQUEST" action="/finanzas/rptFeeCibanco">
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="left">
							Reporte FEE CI Banco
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
					      	<html:select name="siafaForm" property="cboPropietario" styleId="cboPropietario" size="30px" >
								<html:optionsCollection name="siafaForm" property="lstPropietario" label="descripcion" value="clave" />
							</html:select>

						</td>
						<td class="datos" align="left" width="110px">
							&nbsp;

						</td>
						<td width="150px" align="left">&nbsp;

						</td>
						<td class="datos" align="left" width="110px">
							Periodo : &nbsp;

						</td>
						<td width="150px" align="left">
							<nested:select property="cboPeriodo" styleId="cboPeriodo">
								<html:option value="" key="seleccionar" />
								<nested:optionsCollection label="periodo" value="idPeriodo" property="periodosContables" />
							</nested:select>
						</td>
						<td align="left" class="datos" width="70px">&nbsp;
						</td>
						<td align="left" nowrap="nowrap" width="200px">&nbsp;
						</td>						
					</tr>
					<tr>
						<td height="60px" colspan="6" />
					</tr>
					<tr>
						<td align="center" colspan="6">
							<botonTag:boton action="Generar&nbsp;Reporte" id="btnRptGenerar" call="jsGenerarReporte();" proceso="3" name="siafaForm" />
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
