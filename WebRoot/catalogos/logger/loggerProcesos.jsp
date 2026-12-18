<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<script type="text/javascript">
	
	function jsCancelar(){
		window.parent.jsCloseNuevo(); 			
	}
	
	function jsGuardar(idEmpresa) {
		if (jsValidarRequeridos("valor",siafaForm)) {
			siafaForm.op.value = 'guardar';
			siafaForm.submit();
		} 	
	}
	
	function jsCarga(){
		if (siafaForm.guardarExito.value == 'true'){
			alert('Los datos se han guardado de forma correcta');
			window.parent.jsConsultar();
		}
	}
</script>

<html:form method="POST" action="/catalogos/logger/procesos">
	<br/>
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
				<table width="600px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="datos" align="left">
							Proceso:
						</td>
						<td align="left">
							<nested:text name="siafaForm" property="proceso.proceso" styleId="proceso.proceso" size="60"/>
						</td>
						<td class="datos" align="left" >
							Prefijo:
						</td>
						<td align="left">
							<nested:text name="siafaForm" property="proceso.prefijo" styleId="proceso.prefijo"/> 							
						</td>
						<td class="datos" align="left">
							Nivel:
						</td>
						<td align="left">
							<html:select name="siafaForm" property="proceso.idNivel" styleId="proceso.idNivel" style="width:60px"  >
								<nested:optionsCollection label="idNivel" value="idNivel" property="nivelesList" />
							</html:select>
						</td>
					</tr>
					<tr height="40px">
						<td class="datos" align="left" width="100px">
							Descripción:
						</td>
						<td align="left" colspan="5">
							<nested:text name="siafaForm" property="proceso.descripcion" styleId="proceso.descripcion" size="110"/>	
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td height="40px" align="right" colspan="5"> 
				<table align="right" width="180px">
					<tr>
						<td>
						<html:link href="javaScript:jsGuardar()" styleClass="boton"
							styleId="Agregar">
							<bean:message key="boton.guardar" />
						</html:link>
						</td>
						<td>
						<html:link href="javaScript:jsCancelar()" styleClass="boton"
							styleId="Agregar">
							<bean:message key="boton.cancelar" />
						</html:link>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<nested:hidden name="siafaForm" property="op" />
	<nested:hidden name="siafaForm" property="idProceso" styleId="idProceso"/>
	<nested:hidden name="siafaForm" property="guardarExito" styleId="guardarExito"/>
</html:form>
