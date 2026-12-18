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
		window.parent.jsCloseAgregar(); 			
	}
	
	function jsGuardar() {
		if (jsValidarRequeridos('idCartera',frmEmpresasCobranzaAgregar)){
			jsDatosArreglo(document.getElementById('asignadasSelList'));
			frmEmpresasCobranzaAgregar.op.value = 'guardar';
			frmEmpresasCobranzaAgregar.submit();
		} 
	}
	
	function jsValidarZona(cartera) {
		var selOrigen = document.getElementById('disponiblesSelList');
		var selDestino = document.getElementById('asignadasSelList');
		eliminarTodosElementos(selOrigen);
		eliminarTodosElementos(selDestino);
		cobranza.getTipoCartera(cartera.value,
			function (data){
				document.getElementById('tipoCartera').value = data;
				if (data != 'Zona' && data != ''){
					cobranza.getZonasAsignadas(document.getElementById('idEmpresaCartera').value,cartera.value,
						function(data){
							fillClaveDescripcionSelectAll(data, selDestino);
							cobranza.getZonasDisponibles( obtenerArregloDeValores(selDestino),
								function(data){
									fillClaveDescripcionSelectAll(data, selOrigen);
									jsValidarBotonesMultiSelector(selOrigen, selDestino,document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'));
								}
							);
						}
					);
				} else {
					jsValidarBotonesMultiSelector(selOrigen, selDestino,document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'));
				}
			}
		);
	}
	
	function jsCarga(){
		if (frmEmpresasCobranzaAgregar.guardarExito.value == 'true'){
			//alert('Los datos se han guardado de forma correcta');
			window.parent.jsInit();
		}
		jsValidarZona(document.getElementById("idCartera"));
	}
</script>
<html:form method="POST" action="/cobranza/empresasCobranzaAgregar">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
				<table width="600px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="datos" align="left" width="15%">
							<bean:message key="cobranza.catEmpresas.lbl.carteras" />:
						</td>
						<td align="left" width="30%">
							<logic:equal name="frmEmpresasCobranzaAgregar" property="pantallaEdicion" value="false">
								<nested:select name="frmEmpresasCobranzaAgregar" property="idCartera" styleId="idCartera" onchange="jsValidarZona(this)" >
									<html:option key="seleccionar" value="0"></html:option>
									<nested:optionsCollection name="frmEmpresasCobranzaAgregar" property="carteraList" value="idCartera" label="descripcion" />
								</nested:select>
								<span class="Estilo3">*</span>
							</logic:equal>
							<logic:equal name="frmEmpresasCobranzaAgregar" property="pantallaEdicion" value="true">
								<nested:select name="frmEmpresasCobranzaAgregar" property="idCartera" styleId="idCartera" onchange="jsValidarZona(this)" >
									<nested:optionsCollection name="frmEmpresasCobranzaAgregar" property="carteraList" value="idCartera" label="descripcion" />
								</nested:select>
							</logic:equal>
						</td>
						<td width="10%">
						</td>
						<td class="datos" align="left" width="20%">
							<bean:message key="cobranza.catEmpresas.lbl.tipoCartera" />
						</td>
						<td align="left" width="25%" class="input-upper">
							<html:text name="frmEmpresasCobranzaAgregar" property="tipoCartera" disabled="true" />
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
			<td colspan="2">
				<table width="100%" border="0" cellspacing="0" cellpadding="0">	
					<tr>
						<td class="datos" style="text-align: center;">
							<bean:message key="cobranza.catEmpresas.lbl.zonasDisp"/>
						</td>
						<td>
						</td>
						<td class="datos" style="text-align: center;">
							<bean:message key="cobranza.catEmpresas.lbl.zonasAsg"/>
						</td>
					</tr>
					<tr>
						<td>
							<div align="right">
								<nested:select name="frmEmpresasCobranzaAgregar" size="7"
									property="zonasSelList" styleId="disponiblesSelList" style="Width:300px;"
									styleClass="datosTxtEntrada" multiple="true" >
									<nested:optionsCollection name="frmEmpresasCobranzaAgregar"
										property="zonasList" value="cveEstado" label="descripcion" />
								</nested:select>
							</div>
						</td>
						<td>
							<div align="center">
								<html:button property="btnConsultar" value=">>" styleId="btnInsertarTodos"
									styleClass="boton" onclick="javaScript:jsInsertarTodos(document.getElementById('disponiblesSelList'),document.getElementById('asignadasSelList'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" />
								<br>
								<html:button property="btnConsultar" value=">" styleId="btnInsertarSel"
									styleClass="boton" onclick="jsInsertar(document.getElementById('disponiblesSelList'),document.getElementById('asignadasSelList'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" />
								<br>
								<html:button property="btnConsultar" value="<"  styleId="btnEliminarSel" 
									styleClass="boton" onclick="jsEliminar(document.getElementById('disponiblesSelList'),document.getElementById('asignadasSelList'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" />
								<br>
								<html:button property="btnConsultar" value="<<" styleId="btnEliminarTodos"
									styleClass="boton" onclick="jsVaciar(document.getElementById('disponiblesSelList'),document.getElementById('asignadasSelList'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" />							
							</div>
						</td>
						<td>
							<html:select 
								property="zonasAsgList" styleId="asignadasSelList" style="Width:300px;" size="7" 
								styleClass="datosTxtEntrada" multiple="true" >
								<nested:optionsCollection name="frmEmpresasCobranzaAgregar" property="zonasAsignadasList" value="cveEstado" label="descripcion" />
							</html:select>
						</td>
					</tr>
				</table>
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
	<nested:hidden name="frmEmpresasCobranzaAgregar" property="op" />
	<nested:hidden name="frmEmpresasCobranzaAgregar" property="idEmpresaCartera" styleId="idEmpresaCartera"/>
	<nested:hidden name="frmEmpresasCobranzaAgregar" property="tipoCartera" styleId="tipoCartera"/>
	<nested:hidden name="frmEmpresasCobranzaAgregar" property="guardarExito" styleId="guardarExito"/>
</html:form>
