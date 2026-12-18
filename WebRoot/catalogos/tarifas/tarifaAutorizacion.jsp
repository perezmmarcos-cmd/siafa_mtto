<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>

<script type="text/javascript">
	
	function jsAutorizar() {
		if (jsValidarRequeridos("usuario,contrasenia",siafaForm)) {
			siafaForm.op.value = 'guardar';
			siafaForm.subOp.value = 'autorizar';
			mostrarMascara();
			siafaForm.submit();
		}
	}
	
	function jsSuspender() {
		if (jsValidarRequeridos("usuario,contrasenia",siafaForm)) {
			siafaForm.op.value = 'guardar';
			siafaForm.subOp.value = 'suspender';
			mostrarMascara();
			siafaForm.submit();
		}
	}
	
	function jsCancelar(){
		siafaForm.op.value = 'cancelar';
		siafaForm.submit(); 	
	}
	
</script>

<html:form method="REQUEST" action="/catalogos/tarifaAutorizacion">
  <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td height="40px"></td>
	</tr>
		<tr>
			<td align="center" border="0" cellpadding="0" cellspacing="5" >
				<table>
					<tr>
						<td width="100px" class="datos3c">
							Usuario
						</td>
						<td class="input-upper">
							<html:text name="siafaForm" property="usuario" styleId="usuario"/><span class="Estilo3">*</span>
						</td>
						<td width="110px" class="datos3c"> 
							Password
						</td>
						<td class="input-upper-a">
							<html:password name="siafaForm" property="contrasenia" styleId="contrasenia"/><span class="Estilo3">*</span>
						</td>
					</tr>
					 <tr>
						<td height="30px" colspan="4"/>
					</tr> 
					<tr>
						<td colspan="4" align="center">
							<logic:equal  name="siafaForm" property="idEstatusBoton" value="1">
								<html:link href="javaScript:jsAutorizar()" styleId="autorizarBtn">
									<div class="botonGrande">
										<bean:message key="boton.autorizar" />
									</div>
								</html:link>
							</logic:equal>
							<logic:equal  name="siafaForm" property="idEstatusBoton" value="2">
								<html:link href="javaScript:jsSuspender()" styleId="suspenderBtn">
									<div class="botonGrande">
										<bean:message key="boton.suspender" />
									</div>
								</html:link>
							</logic:equal>
						</td>
					</tr>
				</table>
			</td>
	    </tr>   
	    <tr>
			<td height="20px" />
		</tr> 
        <tr>
			<td height="50" align="right" colspan="5"> 
				<table align="right" width="180px">
					<tr>
						<td>
							
						</td>
						<td>
							<html:link href="javaScript:jsCancelar()" styleClass="boton" styleId="CancelarBtn">
								<bean:message key="boton.back" />
							</html:link>
						</td>
					</tr>
				</table>
			</td>
		</tr>
  </table>        

	<html:hidden name="siafaForm" property="op" styleId="op"/>
	<html:hidden name="siafaForm" property="subOp" styleId="subOp"/>        
    <html:hidden name="siafaForm" property="idEntidad" styleId="idEntidad"/>
    
</html:form>
