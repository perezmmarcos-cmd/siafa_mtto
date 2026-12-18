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
		if (jsValidarRequeridos("cveZona",frmEmpresasCobranzaAgregarSubzona)){
			jsDatosArreglo(document.getElementById('asignadasList'));
			document.getElementById('op').value = 'guardar';			
			frmEmpresasCobranzaAgregarSubzona.submit();
		} 
	}
	
	function jsValidarZona(zona) {
		var selOrigen = document.getElementById('disponiblesSelList');
		var selDestino = document.getElementById('asignadasList');
		eliminarTodosElementos(selOrigen);
		eliminarTodosElementos(selDestino);
		cobranza.getSubzonasAsignadas(document.getElementById('idEmpresaCartera').value,document.getElementById('idCartera').value,zona.value,
			function(data){
				fillClaveDescripcionSelectAll(data, selDestino);
				cobranza.getSubzonasDisponibles(zona.value, obtenerArregloDeValores(selDestino),
					function(data){
						fillClaveDescripcionSelectAll(data, selOrigen);
						jsValidarBotonesMultiSelector(selOrigen, selDestino,document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'));
					}
				);
			}
		);
	}
	
	function jsCarga(){
		jsValidarZona(document.getElementById("cveZona"));
	}
</script>
<html:form method="POST" action="/cobranza/empresasCobranzaAgregarSubzona">
<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
				<table width="600px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="datos" align="left" width="15%">
							<bean:message key="cobranza.catEmpresas.lbl.carteras" />:
						</td>
						<td align="left" width="30%" class="input-upper">
							<bean:write name="frmEmpresasCobranzaAgregarSubzona" property="cartera.descripcion"/>
						</td>
						<td width="10%">
						</td>
						<td class="datos" align="left" width="20%">
							<bean:message key="cobranza.catEmpresas.lbl.tipoCartera" />
						</td>
						<td align="left" width="25%" class="input-upper">
							<bean:write name="frmEmpresasCobranzaAgregarSubzona" property="cartera.catCartera.descripcion"/>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td align="left">
				<table width="300px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="datos" align="left" width="15%">
							<bean:message key="cobranza.catEmpresas.lbl.zona" />:
						</td>
						<td align="left" width="30%">
							<nested:select name="frmEmpresasCobranzaAgregarSubzona" property="cveZona" styleId="cveZona" onchange="jsValidarZona(this)" >
								<nested:notEqual name="frmEmpresasCobranzaAgregarSubzona" property="cartera.catCartera.idTipoCartera" value="2">
									<html:option key="seleccionar" value="0"></html:option>
								</nested:notEqual>
								<nested:optionsCollection name="frmEmpresasCobranzaAgregarSubzona" property="zonasList" value="cveEstado" label="descripcion" />
							</nested:select>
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
			<td colspan="2">
				<table width="100%" border="0" cellspacing="0" cellpadding="0">	
					<tr>
						<td align="center" class="datos" style="text-align: center;">
							<bean:message key="cobranza.catEmpresas.lbl.subZonasDisp"/>
						</td>
						<td>
						</td>
						<td align="center" class="datos" style="text-align: center;">
							<bean:message key="cobranza.catEmpresas.lbl.subZonasAsg"/>
						</td>
					</tr>
					<tr>
						<td>
							<div align="right">
								<nested:select name="frmEmpresasCobranzaAgregarSubzona" size="7"
									property="subzonasSelList" styleId="disponiblesSelList" style="Width:300px;"
									styleClass="datosTxtEntrada" multiple="true" >
									<nested:optionsCollection name="frmEmpresasCobranzaAgregarSubzona"
										property="subzonasList" value="cveCiudad" label="descripcion" />
								</nested:select>
							</div>
						</td>
						<td>
							<div align="center">
								<html:button property="btnConsultar" value=">>" styleId="btnInsertarTodos"
									styleClass="boton" onclick="javaScript:jsInsertarTodos(document.getElementById('disponiblesSelList'),document.getElementById('asignadasList'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" />
								<br>
								<html:button property="btnConsultar" value=">" styleId="btnInsertarSel"
									styleClass="boton" onclick="jsInsertar(document.getElementById('disponiblesSelList'),document.getElementById('asignadasList'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" />
								<br>
								<html:button property="btnConsultar" value="<"  styleId="btnEliminarSel" 
									styleClass="boton" onclick="jsEliminar(document.getElementById('disponiblesSelList'),document.getElementById('asignadasList'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" />
								<br>
								<html:button property="btnConsultar" value="<<" styleId="btnEliminarTodos"
									styleClass="boton" onclick="jsVaciar(document.getElementById('disponiblesSelList'),document.getElementById('asignadasList'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" />							
							</div>
						</td>
						<td>
							<html:select 
								property="subzonasAsgList" styleId="asignadasList" style="Width:300px;" size="7" 
								styleClass="datosTxtEntrada" multiple="true" >
								<nested:optionsCollection name="frmEmpresasCobranzaAgregarSubzona" property="subzonasAsignadasList" value="cveCiudad" label="descripcion" />
							</html:select>
							
						</td valign="top">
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
	<nested:hidden name="frmEmpresasCobranzaAgregarSubzona" property="op" styleId="op" />
	<nested:hidden name="frmEmpresasCobranzaAgregarSubzona" property="idEmpresaCartera" styleId="idEmpresaCartera"/>
	<nested:hidden name="frmEmpresasCobranzaAgregarSubzona" property="idCartera" styleId="idCartera"/>
	<nested:hidden name="frmEmpresasCobranzaAgregarSubzona" property="tipoCartera" styleId="tipoCartera"/>
	<nested:hidden name="frmEmpresasCobranzaAgregarSubzona" property="guardarExito" styleId="guardarExito"/>
</html:form>	