<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script type="text/javascript">
	function jsGenerarReporte() {
		
		if (!jsRequeridosTodos("cboPropietario,cboEstatusGrupo,cboPeriodo", document.siafaForm)) {
			alert('Todos los filtros son requeridos para generar el reporte');
			return;
		} 
		
	    document.getElementById("op").value = "generarArchivo";	
	    document.getElementById("subOp").value = "SaldosCartera";
		document.siafaForm.submit();	
	}

	function jsLimpiar() {
		document.getElementById("cboPropietario").value= "";
		document.getElementById("cboCartera").value= "";
		document.getElementById("cboPeriodo").value= "";
		document.getElementById("cboEstatusGrupo").value= "";
		
		
		jsShowCartera();
	}
	
	function jsCarga() {
		jsShowCartera();
		
	}
	
	function jsShowCartera() {
		var cboPropietario = document.getElementById("cboPropietario");
		var cboCIBanco = document.getElementById("cboCartera");
		
		if(cboPropietario.value == 2) { //CIBANCO
			cboCIBanco.style.visibility = 'visible';
		} else {
			cboCIBanco.style.visibility = 'hidden';
			cboCIBanco.value = '';
		} 
	}
</script>
<html:form method="REQUEST" action="/rptSaldosCartera">
	<table width="75%" align="center">
		<tr>
		<td height="30px">
		</td>
	</tr>
	<tr>
		<td align="center">
			<fieldset style="width: 700px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
				<legend>
					Propietario
				</legend>
				<table border="0" align="center">	
					<tr>
						<td align="left" class="datos" width="70px">
							Propietario:
						</td>
						<td align="left" nowrap="nowrap" width="200px">
							<html:select name="siafaForm" property="cboPropietario" styleId="cboPropietario" size="3"  onchange="jsShowCartera()">
								<html:optionsCollection property="propietariosList" label="descripcion" value="clave" />
							</html:select>
						</td>
						<td align="left" class="datos" width="90px"><bean:message key="ProcesosContables.cartera"/></td>
						<td align="left" nowrap="nowrap">
							<html:select property="cboCartera" styleId="cboCartera" multiple="true">
	         					<html:optionsCollection property="lstCartera" label="descripcion" value="clave"/>
	         				</html:select>
						</td>
					</tr>
					
			    </table>
			</fieldset>
	    </td>
	</tr>
		<tr>
			<td height="10px">
			</td>
		</tr>
		<tr>
			<td align="center">
				<fieldset style="width: 700px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Cartera
					</legend>
					<table border="0" align="center">	
						<tr>
						  	<td class="datos" width="100px" align="left">
								Estatus:
							</td>
							<td align="left">
								<html:select property="cboEstatusGrupo" styleId="cboEstatusGrupo">
									<html:option value="" key="seleccionar"> </html:option>
									<html:optionsCollection property="estatusGruposList" label="descripcion" value="clave" />
								</html:select>
							</td>
	          				<td class="datos" width="100px" align="left">
								Periodo (YYYYMM):
							</td>
							<td align="left" width="200px">
								<html:select property="cboPeriodo" styleId="cboPeriodo">
									<html:option value="" key="seleccionar"> </html:option>
									<html:optionsCollection label="periodo" value="idPeriodo" property="periodosContables" />
								</html:select>
							</td>	
						</tr>
				    </table>
				</fieldset>
		    </td>
		</tr>
		<tr>
			<td height="35px">
			</td>
		</tr>
		<tr>
			<td width="100%" align="center">
				<table>
		             <tr>	
		           		<td align="left">
	  	    				<table width="340px" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td>
										<botonTag:boton action="Generar&nbsp;Reporte" id="btnRptGenerar" call="jsGenerarReporte();" proceso="3" name="siafaForm" />  
									</td>
									<td>
									</td>
								</tr>
							</table>
						</td>
						<td width="70px"></td>
		           		<td width="80px" align="right">
	  	    				<html:button property="btnLimpiar" value="Limpiar" styleClass="boton" onclick="jsLimpiar()"/>
						</td>
	       			</tr>
				</table>
			</td>
		</tr>
	</table>
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
