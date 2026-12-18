<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script>
function jsGenerarReporte() {
	if (!jsRequeridosTodos("cboPeriodoIni,cboPeriodo,cboPropietario", document.siafaForm)) {
		alert('Todos los filtros son requeridos para generar el reporte');
		return;
	} 
	
	cobranza.getValidaFecha(document.getElementById("cboPeriodoIni").value,document.getElementById("cboPeriodo").value,function(result){
		if(result != '') {
            alert(result);
        } else {
        	document.getElementById("op").value = "generarArchivo";
        	document.getElementById("subOp").value = "GravadosExcentos";
			document.siafaForm.submit();
        }
	});
	
}


function jsCarga() {}

</script>
<html:form method="REQUEST" action="/finanzas/rptGravadosExentos">
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="left">
							Reporte de IVA Gravado y Excento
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
							Periodo Incio: &nbsp;

						</td>
						<td width="150px" align="left">
							<nested:select property="cboPeriodoIni" styleId="cboPeriodoIni">
								<html:option value="" key="seleccionar" />
								<nested:optionsCollection label="periodo" value="idPeriodo" property="periodosContables" />
							</nested:select>
						</td>
						<td class="datos" align="left" width="110px">
							Periodo Fin: &nbsp;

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
							<html:select property="cboPropietario" styleId="cboPropietario" multiple="true" size="6" >
								<html:optionsCollection property="lstPropietario" label="descripcion" value="clave" />
							</html:select>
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
