<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<script type="text/javascript">
	
	function jsCancelar(){
		window.parent.jsCloseNuevo(); 			
	}
	
	function jsGuardar(idEmpresa) {
		if (jsValidarRequeridos("valor,descripcion",siafaForm)) {
			siafaForm.op.value = 'guardar';
			mostrarMascara();
			siafaForm.submit();
		} 	
	}

	function jsCarga(){
		if (siafaForm.guardarExito.value == 'true') {
			alert('Los datos se han guardado de forma correcta');
			window.parent.jsConsultar();
		}
	}
	</script>

<html:form method="POST" action="/catalogos/parametroEdicion">
	<br/>
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
				<table border="0" align="left" cellspacing="5" cellpadding="5">
					<tr>
						<td align="right" width="100px" class="datosEtiqueta" >
							Descripción
						</td>
						<td align="left">
							<html:text name="siafaForm" property="descripcion" size="85" maxlength="100" 
								styleId="descripcion" styleClass="input-upper"/>
						</td>
					</tr>
					<tr>
						<td align="right" width="80px" class="datosEtiqueta">
							Valor
						</td>
						<td align="left" width="150px">
							<html:textarea name="siafaForm" property="valor" rows="4"  cols="85"
								styleId="valor" styleClass="input-upper" />
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td height="15px">
			</td>
		</tr>
		<tr>
			<td height="50" align="right" colspan="5"> 
				<table align="right" width="180px">
					<tr>
						<td>
						<html:link href="javaScript:jsGuardar()" styleClass="boton"
							styleId="GuardarBtn">
							<bean:message key="boton.guardar" />
						</html:link>
						</td>
						<td>
						<html:link href="javaScript:jsCancelar()" styleClass="boton"
							styleId="CancelarBtn">
							<bean:message key="boton.cancelar" />
						</html:link>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="idParametro" styleId="idParametro" />
	<html:hidden name="siafaForm" property="guardarExito" styleId="guardarExito"/>
</html:form>
