<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>	
<script>
function jsEnviarReporte() {
	
	/*if (!jsRequeridosTodos("cboPeriodo,cboProceso", document.siafaForm)) {
		alert('Periodo y Proceso son requeridos para enviar el archivo');
		return;
	} */
	
	document.getElementById("op").value = "generarArchivo";
	document.getElementById("subOp").value = "FAHEnviarTxt";
	mostrarMascara();
	document.siafaForm.submit();
}

function jsGenerarReporte() {
	
	if (!jsRequeridosTodos("cboPeriodo,cboProceso", document.siafaForm)) {
		alert('Todos los filtros son requeridos para generar el reporte');
		return;
	} 
	
	document.getElementById("op").value = "generarArchivo";
	document.getElementById("subOp").value = "FAHGenerarExcel";
	document.siafaForm.submit();
}

function jsValidaProceso(cboProcesos){
	var cboTrans = document.getElementById("cboTransaccion");
	dwr.util.removeAllOptions(cboTrans.id);
	catalogos.getTransacciones(cboProcesos.value,
		function(dwrs){
			fillClaveDescripcionSelect(dwrs, cboTrans.id);
		}
	);
}

function jsCarga() {}

</script>
<html:form method="REQUEST" action="/finanzas/fah">
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="left">
				Layout FAH Interface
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
							Periodo: &nbsp;

						</td>
						<td width="150px" align="left" colspan="5">
							<nested:select property="cboPeriodo" styleId="cboPeriodo" styleClass="datos">
								<html:option value="" key="seleccionar" />
								<nested:optionsCollection label="periodo" value="idPeriodo" property="periodosContables" />
							</nested:select>
						</td>
					</tr>
					<tr>
						<td class="datos" align="left" width="110px">
							Proceso: &nbsp;

						</td>
						<td width="150px" align="left">
							<nested:select property="cboProceso" styleId="cboProceso" styleClass="datos" onchange="javaScript:jsValidaProceso(this);">
								<html:option value="" key="seleccionar" />
								<nested:optionsCollection label="descripcion" value="idProceso" property="procesosList" />
							</nested:select>
						</td>
						<td>
							&nbsp;
						</td>
						<td class="datos">
							<bean:message key="ProcesosContables.transaccion" />
						</td>
						<td>
							&nbsp;
						</td>
						<td>
							<html:select property="cboTransaccion" styleId="cboTransaccion" style="Width:300px;" styleClass="datos" >
								<html:option key="seleccionar" value=""></html:option>
								<html:optionsCollection property="lstTransaccion" label="descripcion" value="clave" />
							</html:select>
						</td>
					</tr>
					<tr>
						<td class="datos" align="left" width="110px">
								<bean:message key="ProcesosContables.contrato" />
							</td>
							<td>
								<html:text property="contrato" styleId="contrato" size="17" styleClass="datosTxtEntrada" />
							</td>
						<td>
							&nbsp;
						</td>
						<td class="datos">
						</td>
						<td>
							&nbsp;
						</td>
						<td>
					</tr>
					
					<tr>
						<td height="60px" colspan="6" />
					</tr>
					<tr>
						<td align="center">
							<botonTag:boton action="Generar&nbsp;Reporte" id="btnFahXls" call="jsGenerarReporte();" proceso="3" name="siafaForm" />
						</td>
						<td align="center" colspan="5">
							<botonTag:boton action="Enviar&nbsp;Reporte" id="btnFahEnviar" call="jsEnviarReporte();" proceso="3" name="siafaForm" />
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<nested:hidden name="siafaForm" property="op" styleId="op" />
	<nested:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
