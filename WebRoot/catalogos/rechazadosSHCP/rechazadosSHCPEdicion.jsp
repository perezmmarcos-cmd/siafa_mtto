<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<script type="text/javascript">
	
	function jsCancelar() {
		window.parent.jsCloseNuevo();
	}
	
	function jsGuardar(idEmpresa) {
		if (jsValidarRequeridos("rfc,nombre",siafaForm)) {
			
			if (document.getElementById("rfc").value.length != 12 && document.getElementById("rfc").value.length != 13){
				alert("Escriba un RFC válido"); return;
			}
				
			if(document.getElementById("rfc").value.length == 12){
				if (!isRfcMoral( document.getElementById("rfc").value))	{ 
				      alert("Escriba un RFC Persona Moral válido"); return;
				}
			} 
			if(document.getElementById("rfc").value.length == 13){
				if (!isRfcFisico( document.getElementById("rfc").value))	{ 
				      alert("Escriba un RFC Persona Moral válido"); return;
				}
			}
			
			
			siafaForm.op.value = 'guardarRechazado';
			siafaForm.submit();
		}
	}
	
	function jsCarga() {
		if (siafaForm.guardarExito.value == 'true') {
			alert('Los datos se han guardado de forma correcta');
			window.parent.jsAccionBoton('cosultarRechazados');
		}
	}
	
</script>

<html:form method="POST" action="/rechazadosSHCPEdicion">
	<br/>
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
				<table width="650px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="datos" align="left" width="150px">
							RFC:
						</td>
						<td align="left" width="500px">
							<html:text name="siafaForm" property="rfc" styleId="rfc" size="25" maxlength="13"
						               styleClass="datosTxtEntrada" onkeypress="keyPressStr2(1);"/> 
						</td>
					</tr>
					<tr>
						<td class="datos" align="left" width="150px">
							Nombre:
						</td>
						<td align="left" width="500px">
							<html:text name="siafaForm" property="nombre" styleId="nombre" size="65"/> 
						</td>
					</tr>
				</table>
			</td>	
		</tr>
		<tr>
			<td colspan="2">
				<br/>
			</td>
		</tr>
		<tr>
			<td height="50" align="right" colspan="5"> 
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
	<nested:hidden name="siafaForm" property="idRechazado" styleId="idRechazado"/>
	<nested:hidden name="siafaForm" property="guardarExito" styleId="guardarExito"/>
</html:form>
