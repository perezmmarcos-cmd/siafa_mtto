<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
	<script>
		
		
		function jsContratosRestantes() {
			var elem = document.getElementById('divcontratosFaltantes');
			var vacio = document.getElementById('divVacio');
			
			if (elem.style.display == "block") {
				var cajaDeTexto = document.getElementById('contratosFaltantes');
				cajaDeTexto.value = "";
				elem.style.display="none";
				
				vacio.style.display="block";						
			} else {
				elem.style.display="block";
				vacio.style.display="none";
			}
		}
		
		function jsEjecutarActualizacionCAT() {
			
			calculos.validarDiaHistoricoCAT(function(val) {
				if (val) {				
					if (confirm("El CAT ha sido calculado para el dia de hoy, ¿Desea reemplazarlo?.")) {
						jsSubmit('guardar');
					}	
				} else {
					calculos.validarPeriodoHistoricoCAT(function(data) {
						if (data) {
							if (confirm("El CAT ha sido calculado para el periodo contable activo, ¿Desea actualizarlo?.")) {
								jsSubmit('guardar');
							} 
						} else {
							if (confirm("¿ESTÁS SEGURO/A DE ACTUALIZAR VALORES DE CAT?")) {
								jsSubmit('guardar');
							}
						}						
					});
				}
			});
		}
		
		function jsSubmit(op) {
			
			var lst = document.getElementById("comboCartera");
			var subOp = "";
			
			if (op != 'guardar') {
				if (!jsRequeridosTodos("comboCartera", document.siafaForm)) {
					alert('El combo propietario es requerido');
					return;
				}
			} 
						
/*
			if (op != 'generarArchivo') {				
				mostrarMascara();
			} else {
				calculos.validarDiaHistoricoCAT(function(val) {
					if (!val) {	
						if (alert("El CAT no ha sido actualizado")) {
							return;
						}
					}
				});
			}
*/
			
			document.getElementById("op").value = op;
			subOp = lst.options[lst.selectedIndex].innerHTML;
			document.getElementById("subOp").value = subOp;
			siafaForm.submit();
		}
	</script>
<html:form method="REQUEST" action="/mdoProcesos/estadoCuenta/generaEstadoCuenta">
	<table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<td class="SubTit" align="left">
				<bean:message key="estado.cuenta.encabezado" />
			</td>
		</tr>
		<tr height="10px"><td></td></tr>
		<tr>
			<td align="center">
				<table width="100%" border="0" cellspacing="10px" cellpadding="0">
					<tr>
						<td class="datos3a" align="right" width="50%">
							<bean:message key="estado.cuenta.periodo"/>:
						</td>
						<td class="pestana" width="50%" align="left">
							<bean:write name="siafaForm" property="periodoEdoCuenta"/>
						</td>
					</tr>
					<tr>
						<td class="datos3a" align="right" width="50%">
							<bean:message key="estado.cuenta.propietario"/>:
						</td> 						
						<td width="50%" align="left">
							<html:select name="siafaForm" property="comboCartera" styleId="comboCartera">	
								<html:option value="" key="seleccionar" />							
               					<html:optionsCollection name="siafaForm" property="listaCartera" label="descripcion" value="clave" />
               				</html:select>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr height="15px"><td></td></tr>
		<tr>
			<td align="center">
				<table width="80%" align="center" cellpadding="2px">
					<tr>
						<td width="49%" class="SubTit2">
							<fieldset
								style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none; align:center;">
								<legend>
									Generar Archivo 
								</legend>
							</fieldset>
						</td>
						<td width="2%" />
 						<td width="49%" class="SubTit2">
 							<fieldset
								style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none; align:center;">
								<legend>
									Contar Estados de Cuenta del Periodo 
								</legend>
							</fieldset>
 						</td>
					</tr>
				</table>
			</td>
		</tr>		
		<tr>
			<td align="center">
				<table width="80%" align="center" border="0">					
					<tr>
						<td width="50%" align="center">
							<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
								<tr>
									<td class="datos" align="left">
										<a href="javaScript: jsContratosRestantes();">Ingresar Contratos</a> 
									</td>
						        </tr>
						        <tr>
						        	<td align="left"> 
						 				<div id="divcontratosFaltantes" style="display:none;">
						                	<table>
						                    	<tr>
						                    		<td>
						                    			<i><font color="brown">* Ingresar los folios de las operaciones delimitados por coma(,)</font></i>
														<nested:textarea name="siafaForm" property="contratosFaltantes"  styleId="contratosFaltantes"  cols="50" rows="3"/>
													</td>
						                      </tr>
						                	</table>						                	
										</div> 
										<div id="divVacio">
						                	<table>
						                    	<tr height="25px"><td></td></tr>
						                	</table>
										</div> 
						            </td>
						       </tr>
								<tr>
									<td align="center">
										<html:button property="btnArchivo"  value="Generar" styleClass="boton" onclick="javascript:jsSubmit('generarArchivo')"/>
									</td>
								</tr>
							</table>
						</td>
						<td width="50%" align="center">
							<table width="80%" border="0" cellspacing="10px" cellpadding="0">
								<tr height="5px"><td colspan="2"></td></tr>
								<tr>
									<td class="datos3a" align="right" width="50%">
										Total
									</td>
									<td align="left" width="50%">
										<bean:write name="siafaForm" property="conteoEstados" />
									</td>
								</tr>
								<tr height="5px"><td colspan="2"></td></tr>
								<tr>
									<td colspan="2" align="center">
										<html:button property="btnConteo"  value="Contar" styleClass="boton" onclick="javascript:jsSubmit('consultar')"/>
									</td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr height="15px"><td></td></tr>
<!--  		<tr>
			<td align="center" class="SubTit2">
				<fieldset
					style="width: 80%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none; align:center;">
					<legend>
						Actualizar calculo CAT 
					</legend>
					<table width="95%" align="center" border="0" cellspacing="10px" cellpadding="0">
						<tr>
							<td align="center">
								<table width="400px" align="center" border="0" cellspacing="10px" cellpadding="0">
									<tr>
										<td class="datos3a" align="right">
											Ultima Actualización:
										</td>
										<td align="left" class="datos">
											<bean:write name="siafaForm" property="ultimaActualizacion" formatKey="formato.fechas"/>
										</td>
									</tr>
									<tr height="5px"><td></td></tr>
									<tr>
										<td colspan="2" align="center">
											<a href="#" type="button" class="boton" id="btnCat" onclick="jsEjecutarActualizacionCAT()">Actualizar</a>
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
				</fieldset>
			</td>
		</tr> -->	
	</table>
	<html:hidden name="siafaForm" property="op" styleId="op"/>
	<html:hidden name="siafaForm" property="subOp" styleId="subOp"/>
	<html:hidden name="siafaForm" property="conteoEstados" styleId="conteoEstados"/>
</html:form>
