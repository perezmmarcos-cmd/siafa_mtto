<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<script type="text/javascript">
	function jsGuardar() {			
		autorizacionesHomeForm.op.value = 'Guardar';
	  	mostrarMascara();		 
	  	autorizacionesHomeForm.submit();
	}
	function jsCarga() {
		//Agregar codigo aqui para inicializar objetos o metodos al cargar la pagina.
	}
	
	function jsValidaComparacion(passwordActual){
		// Validar que se ingrese un nuevo password
		if((autorizacionesHomeForm.contrasenaActual.value == '')||(autorizacionesHomeForm.contrasenaActualConfirmacion.value=='')){
			alert('Ingrese el nuevo password');
			autorizacionesHomeForm.contrasenaActualConfirmacion.focus();
			return false;
		}
		// Validar que password anterior y nuevo sean diferentes
		if(passwordActual==autorizacionesHomeForm.contrasenaActual.value){
			alert('El nuevo password debe ser diferente al password actual.')
			return false;
		}
		
		// Valida que el Nuevo Password y la Confirmacion sean identicos
		if(autorizacionesHomeForm.contrasenaActual.value != autorizacionesHomeForm.contrasenaActualConfirmacion.value){
			alert('Confirme nuevamente el Password');
			autorizacionesHomeForm.contrasenaActualConfirmacion.value='';
			autorizacionesHomeForm.contrasenaActualConfirmacion.focus();
			return false;
		}		
		return true;
	}
	
</script>
<html:form method="POST" action="/passwordBuroDeCredito">	
	<table align="center" width="100%">
		<tr class="pestana" align="center">
			<td>
				<table width="100%">
					<tr>
						<td align="center" class="SubTit">
							<bean:message key="autorizaciones.password_buro.titulo" />
						</td>
					</tr>
					<tr>
						<td height="8px"></td>
					</tr>
					<tr>
						<td align="left">
							<table width="30%">
								<tr>
									<td class="datos" align="left">
										<bean:message key="autorizaciones.password_buro.instruccion" />
									</td>
								</tr>
								<tr>
									<td height="8px"></td>
								</tr>
								<tr>
									<td height="8px"></td>
								</tr>								
								<tr>									
									<td class="datos" align="left">
										<b><i>
											 <bean:message key="autorizaciones.password_buro.instruccion_2" />
										</i></b>
									</td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td height="8px"></td>
					</tr>
					<tr>
						<td align="left">							
								<table width="40%">
									<tr>
										<td class="datos" align="left">
											<bean:message key="autorizaciones.password_buro.password_actual" />
										</td>
										<td class="datos" align="left">																					
											<nested:write name="autorizacionesHomeForm" property="nuevaContrasenia.valor"/>
										</td>
									</tr>
									<tr>
										<td height="8px" colspan="2"></td>
									</tr>
									<tr>
										<td class="datos" align="left">
											<bean:message key="autorizaciones.password_buro.password_nuevo" />
										</td>
										<td align="left">
											<nested:password name="autorizacionesHomeForm" property="contrasenaActual" styleClass="input-upper" size="20" maxlength="80"/>
											<span class="Estilo3">*</span>
										</td>
									</tr>
									<tr>
										<td height="8px" colspan="2"></td>
									</tr>
									<tr>
										<td class="datos" align="left">
											<bean:message key="autorizaciones.password_buro.password_confirmacion" />
										</td>
										<td align="left">
											<html:password property="contrasenaActualConfirmacion" styleId="contrasenaActualConfirmacion" styleClass="input-upper" size="20" maxlength="80"/>
											<span class="Estilo3">*</span>
										</td>
									</tr>								
								</table>
						</td>
					</tr>
					<tr>
						<td height="8px"></td>
					</tr>					
					<tr>
						<td width="20%" align="left">							
							<html:link href="javascript:jsGuardar();" styleClass="boton" styleId="Cambiar" onclick="return jsValidaComparacion('${autorizacionesHomeForm.nuevaContrasenia.valor}');">Cambiar</html:link>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<html:hidden property="op" styleId="op"/>
	<html:javascript formName="autorizacionesHomeForm"/>
</html:form>

