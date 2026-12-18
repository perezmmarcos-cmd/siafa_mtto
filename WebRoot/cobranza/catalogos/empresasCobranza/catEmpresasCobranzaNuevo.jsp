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
		if (jsValidarRequeridos("empresasCartera.nombre",frmEmpresasCobranza)) {
			frmEmpresasCobranza.op.value = 'guardar';
			frmEmpresasCobranza.submit();
		} 	
	}
	
	function jsCarga(){
		document.getElementById("empresasCartera.nombre").value = '';
		if (frmEmpresasCobranza.guardarExito.value == 'true'){
			alert('Los datos se han guardado de forma correcta');
			window.parent.jsConsultar();
		}
	}
</script>

<html:form method="POST" action="/cobranza/empresasCobranza">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
				<table width="650px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="datos" align="left" width="150px">
							<bean:message key="cobranza.catEmpresas.lbl.nombre" />
						</td>
						<td align="left" width="500px">
							<nested:text name="frmEmpresasCobranza" property="empresasCartera.nombre" styleId="empresasCartera.nombre" size="70"/> 
							<span class="Estilo3">*</span>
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
	<nested:hidden name="frmEmpresasCobranza" property="op" />
	<nested:hidden name="frmEmpresasCobranza" property="empresasCartera.idEmpresaCartera" styleId="empresasCartera.idEmpresaCartera"/>
	<nested:hidden name="frmEmpresasCobranza" property="guardarExito" styleId="guardarExito"/>
</html:form>
