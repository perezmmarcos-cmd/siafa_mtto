<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>


<script>
	function jsGenerarReporte() {
	
		
		if (!jsRequeridosTodos("propietario,cboUniverso", document.siafaForm)) {
			alert('Combo Propietario y Periodo son requeridos');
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
	 	document.siafaForm.submit();
	}
	
	
	function jsValidaUniverso(cboUniverso) {
		var periodo = document.getElementById("cboPeriodo");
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
<html:form method="REQUEST" action="/rptSiafa/credito/NuevosSeminuevos">
	<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td class="SubTit" align="left">
				Reporte Nuevos y Seminuevos
			</td>
		</tr>
		<tr><td height="50px"/></tr>
	</table>
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td>
				<table align="center" width="85%">
					<tr>
						<td>
							<fieldset
								style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
								<legend>
									Datos Contrato
								</legend>
								<table>
									<tr>
										<td width="100px">
											&nbsp;
										</td>

										<td class="datos">
											Propietario:
										</td>
										<td>
											&nbsp;
										</td>
										<td colspan="5">
											<html:select property="propietario" styleId="propietario" multiple="true" style="Width:160px;" styleClass="datos" size="3">
												<html:optionsCollection property="lstPropietarios" label="descripcion" value="clave" />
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
										<td><html:select name="siafaForm" property="cboPeriodo" disabled="true" styleId="cboPeriodo" size="30px">
												<html:option value="" key="seleccionar" />
												<html:optionsCollection property="lstPeriodos"
													label="descripcion" value="clave" />
											</html:select>
										</td>	
									</tr>
								</table>
							</fieldset>
						</td>
					</tr>
					<tr>
						<td>
							&nbsp;
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr height="30px"><td>&nbsp;</td>
		</tr>
		<tr>
			<td width="100%" align="center">
				<table width="800px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td>
							<html:link href="javaScript:jsGenerarReporte()"
								styleClass="boton" styleId="btnExtraerArchivo">Extraer Reporte</html:link>
						</td>
						
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<nested:hidden name="siafaForm" property="op" styleId="op" />
	<nested:hidden name="siafaForm" property="subOp" styleId="subOp" />
		

</html:form>