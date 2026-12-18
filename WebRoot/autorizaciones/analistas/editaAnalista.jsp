<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<script type="text/javascript">
	function jsGuardar(){
		
			jsQuitaComas();
			var montoFisicas = document.getElementById("limiteFisicas");
		    var montoMorales = document.getElementById("limiteMorales");		
			
		    
		    if (montoFisicas.value == '' && montoMorales.value == '') {
				alert('Debe asignar atribuciones al operador');						
			} else {
				autorizacionesHomeForm.op.value = 'Guardar';
				mostrarMascara(); 
				autorizacionesHomeForm.submit();
			}
	}

	function jsSoloNumeros(cantidadNumeros,element){			
		if (window.event.keyCode == 46 || window.event.keyCode == 45){
			window.event.keyCode = 0;
		} 
		return KeyPressNum2Neg(cantidadNumeros,0,element);
	} 
	
	function formatoNumerico(element) {
		var cantidad;
		cantidad = redondear(element.value, 2);
		element.value = cantidad;
		element.value = strPonComas(element.value);
	}
	
	function quitaFormatoNumerico(cantidadFormateada) {
		var cantidad;
		cantidad = strQuitaComas(cantidadFormateada);
		return cantidad.substring(0,cantidad.indexOf("."));		
	}
	function jsCarga(){	
        jsPonComas();     
	}
	function jsQuitaValores(){
		var cajaTexto;
		
		cajaTexto = document.getElementById("limiteFisicas");
	    cajaTexto.value = "";
	    
	    cajaTexto = document.getElementById("limiteMorales");
	    cajaTexto.value = "";
	}	
	function jsQuitaComas(){
		var cajaTexto;
		
		cajaTexto = document.getElementById("limiteFisicas");
	    cajaTexto.value = quitaFormatoNumerico(cajaTexto.value);
	    
	    cajaTexto = document.getElementById("limiteMorales");
	    cajaTexto.value = quitaFormatoNumerico(cajaTexto.value);	    
	}
	function jsPonComas(){
		var cajaTexto;
		
		cajaTexto = document.getElementById("limiteFisicas");
		if(cajaTexto.value != '')
	    	cajaTexto.value = strPonComas(cajaTexto.value);
	    
	    cajaTexto = document.getElementById("limiteMorales");
	    if(cajaTexto.value != '')
	    	cajaTexto.value = strPonComas(cajaTexto.value);	         
	}
</script>
<html:form method="POST" action="/edicionOperador">
	<table align="left" width="100%" cellspacing="0" cellpadding="0" border="0">
		<tr class="pestana" align="left">
			<td align="center">
				<table width="100%" >					
					<tr>
						<td align="center" class="SubTit">
							<bean:message key="Autorizaciones.edicion_operadores" />
						</td>
					</tr>
					<tr><td height="15px"/></tr>
					<tr>
						<td align="center">
							<table width="90%">
								<tr>
									<td class="datos" align="left" width="260px">
										<bean:message key="Autorizaciones.edicion_operadores.operador" />:
									</td>
									<td align="left">
										<logic:empty name="autorizacionesHomeForm" property="idAnalista">
											<nested:select name="autorizacionesHomeForm" property="idAnalista" styleId="idAnalista" styleClass="input-upper">
												<nested:optionsCollection property="posiblesAnalistasList" label="nombreCompletop" value="idDatosPerNivel" />
											</nested:select>
										</logic:empty>
										<logic:notEmpty name="autorizacionesHomeForm" property="idAnalista">
											<table>
												<tr>
													<td> <bean:write name="autorizacionesHomeForm" property="nombreAnalista"/> </td>
													<td><nested:hidden name="autorizacionesHomeForm" property="idAnalista" styleId="idAnalista"/></td>
													<td></td>
												</tr>
											</table>
										</logic:notEmpty>
									</td>
								</tr>
								<tr>
									<td class="datos" align="left">
										<bean:message key="Autorizaciones.edicion_operadores.limite_perfil" />:
									</td>
									<td class="input-upper" align="left" >
									
										 <!-- Valida si tiene facultad para ver la info como combo o como etiqueta, antes solo administrador -->	
										<logic:equal name="autorizacionesHomeForm" property="facultadHabilitada" value="true">
											<bean:write name="autorizacionesHomeForm" property="perfilDescripcion"/>
											<nested:hidden name="autorizacionesHomeForm" property="idPerfil" styleId="idPerfil"></nested:hidden>
										</logic:equal>												
											<nested:notEqual name="autorizacionesHomeForm" property="facultadHabilitada" value="true">
												<nested:select name="autorizacionesHomeForm" property="idPerfil" styleClass="input-upper" styleId="idPerfil" >
													<nested:optionsCollection property="perfilesList" label="descripcion" value="clave"/>
												</nested:select>												
											</nested:notEqual>																				
									</td>
								</tr>
								<tr><td colspan="2" style="height:15px"/></tr>
								<tr>
									<td class="datos" align="left" width="260px">
										<bean:message key="Autorizaciones.edicion_operadores.oficina" />:
									</td>
									<td align="left">
										<nested:select name="autorizacionesHomeForm" property="idOficina" styleClass="input-upper">
											<nested:optionsCollection property="oficinasList" label="descripcion" value="clave" />
										</nested:select>										
									</td>
								</tr>
								<tr>
									<td class="datos" align="left">
									<bean:message key="Autorizaciones.edicion_operadores.limite_fisicas" />:
									</td>
									<td align="left">
										<nested:text name="autorizacionesHomeForm" property="limiteFisicas" styleId="limiteFisicas" onkeypress="return jsSoloNumeros(20,this);" 										
                            				onfocus="this.value=quitaFormatoNumerico(this.value); if(this.value == 0) this.value='';"  onblur="if(this.value != '') formatoNumerico(this);" 
                            				styleClass="input-upper" style="text-align: right;" size="20" maxlength="20" />
                            			<span class="Estilo3">*</span>										
									</td>
								</tr>
								<tr>
									<td class="datos" align="left">
										<bean:message key="Autorizaciones.edicion_operadores.limite_morales" />:
									</td>
									<td align="left">
										<nested:text name="autorizacionesHomeForm" property="limiteMorales" styleId="limiteMorales" onkeypress="return jsSoloNumeros(20,this);"
                            				onfocus="this.value=quitaFormatoNumerico(this.value); if(this.value == 0) this.value='';"  onblur="if(this.value != '') formatoNumerico(this);" 
                            				styleClass="input-upper" style="text-align: right;" size="20" maxlength="20" />
										<span class="Estilo3">*</span>
									</td>
								</tr>
								<tr><td colspan="2" style="height:20px"/></tr>
								<tr>
									<td align="left" colspan="2">
										<table width="20%">
											<tr><td height="16px"></td></tr>
											<tr>
												<td align="left">
													<html:link href="javaScript:jsGuardar()" onclick="" 
														styleClass="boton" styleId="Guardar">
														<bean:message key="boton.guardar" />
													</html:link>
												</td>
												<td align="left">
													<html:link action="catalogoOperadores" styleClass="boton">
														<bean:message key="boton.cancelar" />
													</html:link>
												</td>
											</tr>
										</table>
									</td>
								</tr>								
							</table>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<html:hidden name="autorizacionesHomeForm" property="op" styleId="op"/>
	<html:javascript formName="autorizacionesHomeForm" />		
</html:form>