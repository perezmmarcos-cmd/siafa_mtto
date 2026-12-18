<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<script type="text/javascript">
	
	function jsCancelar() {
		window.parent.jsClose('Regresar');
	}
	
	function jsGuardar(idEmpresa) {
		
		if (jsValidarRequeridos("comentarios",siafaForm)) {
			
			siafaForm.op.value = 'guardar';
			mostrarMascara();
			siafaForm.submit();
		} 	
	}
	
</script>

<html:form method="REQUEST" action="/originacion/regresoOperacion">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="center">
				<table border="0" cellspacing="7px" cellpadding="7px">
					<tr>
						<td width="70px" class="datos">
							Contrato:
						</td>
						<td align="left" width="80px">
							<bean:write name="siafaForm" property="contrato"/>
						</td>
						<td width="15px" class="datos">
						<td width="70px" class="datos">
							Oficina:
						</td>
						<td align="left">
							<bean:write name="siafaForm" property="oficina"/>
						</td>
					</tr>
					<tr>
						<td class="datos">
							Cliente:
						</td>
						<td align="left" colspan="4">
							<bean:write name="siafaForm" property="cliente"/>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr> <td height="10px"/> </tr>
		<tr>
			<td align="center">
				<fieldset
					style="width: 550px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					
				<table  border="0" cellspacing="0" cellpadding="0">
					<tr> <td height="10px"/> </tr>
					<tr>
						<td class="datos" align="left" width="100px">
							Comentarios:
						</td>
					</tr>
					<tr>
						<td align="left">
							<html:textarea name="siafaForm" property="comentarios" styleId="comentarios" rows="5" cols="100" styleClass="datosTxtEntrada" /> 
						</td>
					</tr>
				</table>
				</fieldset>
			</td>
		</tr>
		<tr>
			<td height="15px">
			</td>
		</tr>
		<tr>
			<td height="50" align="right" colspan="5">
				<table border="0" align="right" width="180px">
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
	
	<nested:hidden name="siafaForm" property="op" />
	<nested:hidden name="siafaForm" property="guardarExito" styleId="guardarExito"/>
	
</html:form>
