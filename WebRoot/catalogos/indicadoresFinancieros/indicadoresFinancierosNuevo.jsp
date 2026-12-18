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

<html:form method="POST" action="/catalogos/indicadoresFinancierosNuevo">
	<br/>
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
				<table width="650px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="datos" align="left" width="150px">
							Nombre:
						</td>
						<td align="left" width="500px" colspan="3">
							<bean:write name="siafaForm" property="indicadorFinancieroM.nombre" /> 
						</td>
						
						
				</tr>
				<tr>
					<td class="datos" align="left" width="100px">
							Fecha:
						</td>
						<td align="left">
							<html:text name="siafaForm" property="fechaCotizacion" styleId="fechaCotizacion" size="16" readonly="true" styleClass="datosTxtEntrada" />
							<img
								src="<%=request.getContextPath()%>/media/images/calendar.gif"
								id="imgCalendario1" border="0" />
							<script type="text/javascript">
								Calendar.setup( {
									inputField : "fechaCotizacion",
									ifFormat : "%d/%m/%Y",
									button : "imgCalendario1"
								});
							</script>	
						</td>
						<td class="datos" align="left" width="100px">
							Valor:
						</td>
						<td align="left" >
							<nested:text name="siafaForm" property="valor" styleId="valor" size="20" onkeypress="KeyPressNum2(12,2,this);"  styleClass="input-upper" style="text-align: right;"/> 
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
	<nested:hidden name="siafaForm" property="op" />
	<nested:hidden name="siafaForm" property="idIndicador" styleId="idIndicador"/>
	<nested:hidden name="siafaForm" property="indicadorFinancieroM.nombre" styleId="indicadorFinancieroM.nombre"/>
	<nested:hidden name="siafaForm" property="guardarExito" styleId="guardarExito"/>
</html:form>
