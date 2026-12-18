<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script>
	function jsGeneraAltasXLS(){
		if (!jsRequeridosTodos("cboReporte,propietario,cboUniverso", document.siafaForm)) {
			alert('Propietario y Universo son requeridos para generar el reporte');
			return;
		}
		var universo = document.getElementById("cboUniverso");
		if (universo.value == 1) {
			if (!jsRequeridosTodos("periodo", document.siafaForm)) {
				alert('Periodo es requerido');
				return;
			}
		}
		document.getElementById("op").value = "generarArchivo";
		document.getElementById("subOp").value = "BajawareAltas";
		document.forms[0].submit();	
	}
	
	
	function jsGeneraTransacXLS() {
		if (!jsRequeridosTodos("propietario2,periodo2", document.siafaForm)) {
			alert('Propietario y Periodo son requeridos para generar el reporte');
			return;
		}
		document.getElementById("op").value = "generarArchivo";
		document.getElementById("subOp").value = "BajawareTransac";
		document.forms[0].submit();	
	}
	
	
	
	
	function jsValidaUniverso(cboUniverso) {
		var periodo = document.getElementById("periodo");
		if (cboUniverso.value == 1){			
			periodo.disabled = false;
		} else {
			periodo.value = '';
			periodo.disabled = true;
		}
	}
	
	
	function jsCarga() {
		var cboUniverso = document.getElementById("cboUniverso");
		jsValidaUniverso(document.getElementById("cboUniverso"));
	}
</script>

<html:form method="POST" action="/rptSiafa/credito/bajaware" >
	<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
		<tr height="30px"><td ></td></tr>
		<tr>
			<td>
				<fieldset
					style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Altas
					</legend>
					<table width="50%" border="0" align="center">
						<tr height="20px">
							<td colspan="8"></td>
						</tr>
						<tr>
						
							<td class="datos" align="left" valign="center">Reporte:</td>
							<td><html:select name="siafaForm" property="cboReporte" styleId="cboReporte" size="8" multiple="true">
									<html:optionsCollection property="reportesList"
										label="nombre" value="valor" />
								</html:select>
							</td>						
							<td class="datos" align="left" valign="center">
								Propietario:							
							</td>
							<td>
								<html:select name="siafaForm" property="propietario"
									styleId="propietario" size="30px">
									<html:option value="" key="seleccionar" />
									<html:optionsCollection property="cmbPropietario"
										label="descripcion" value="clave" />
								</html:select>
							</td>
	
	
							<td class="datos" align="left" valign="center">Universo:</td>
							<td><html:select name="siafaForm" property="cboUniverso" onchange="javaScript:jsValidaUniverso(this)" 
									styleId="cboUniverso" size="30px">
									<html:option value="" key="seleccionar" />
									<html:optionsCollection property="universoList"
										label="descripcion" value="clave" />
								</html:select>
							</td>
							<td class="datos" align="left" valign="center" >Periodo:</td>
							<td><html:select name="siafaForm" property="periodo" disabled="true" styleId="periodo" size="30px">
									<html:option value="" key="seleccionar" />
									<html:optionsCollection property="cmbPeriodo" label="descripcion" value="clave" />
								</html:select>
							</td>						
	
						</tr>
						<tr>
							<td colspan="8" align="center">
								<botonTag:boton action="Generar Reporte" id="btnRptAltas" call="jsGeneraAltasXLS();" proceso="3" name="siafaForm" />	
							</td>
						</tr>						
					</table>
				</fieldset>
			</td>
		</tr>
		<tr height="20px">
			<td ></td>
		</tr>
		<tr>
			<td>
				<fieldset
					style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Transac
					</legend>
					<table width="50%" border="0" align="center">
						<tr height="30px">
							<td colspan="4"></td>
						</tr>
						<tr>
							<td class="datos" align="left" valign="center">Propietario:</td>
							<td>
								<html:select name="siafaForm" property="propietario2"
									styleId="propietario2" size="30px">
									<html:option value="" key="seleccionar" />
									<html:optionsCollection property="cmbPropietario"
										label="descripcion" value="clave" />
								</html:select>
							</td>
	
	
							<td class="datos" align="left" valign="center">Periodo:</td>
							<td><html:select name="siafaForm" property="periodo2"
									styleId="periodo2" size="30px">
									<html:option value="" key="seleccionar" />
									<html:optionsCollection property="cmbPeriodo"
										label="descripcion" value="clave" />
								</html:select>
							</td>
							
						</tr>
						<tr height="10px">
							<td ></td>
						</tr>
						<tr>
							<td colspan="4" align="center">
								<botonTag:boton action="Generar Reporte" id="btnRptTransac" call="jsGeneraTransacXLS();" proceso="3" name="siafaForm" />								
							</td>
						</tr>
					</table>
				</fieldset>
			</td>
		</tr>

	</table>
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
	<html:hidden name="siafaForm" property="op" styleId="op" />
</html:form>
