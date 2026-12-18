<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<script type="text/javascript">
	
	function jsCancelar(){
		window.parent.jsCloseAgregar(); 			
	}
	
	function jsAgregar(idEmpresa) {
		alert('La cartera se guardó de forma correcta');
		jsCancelar();
	}
	
	
	function jsCarga(){}
</script>

<html:form method="POST" action="/cobranza/empresasCobranzaAgregar">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
				<table width="300px%" border="0" cellspacing="0" cellpadding="0">
					<tr>
						
						<td class="datos" align="left" width="35%">
							<bean:message key="cobranza.catEmpresas.lbl.carteras" />:
						</td>
						<td align="left" width="65%">
							<nested:select name="frmEmpresasCobranzaAgregar" property="cartera.idCartera" styleId="cartera.idCartera">
								<nested:optionsCollection name="frmEmpresasCobranzaAgregar" property="carteraList" value="idCartera" label="descripcion" />
							</nested:select>
						</td>
					</tr>
				</table>
			</td>
			<td align="left">
				<table width="300px%" border="0" cellspacing="0" cellpadding="0">
					<tr>
						
						<td class="datos" align="left" width="35%">
							<bean:message key="cobranza.catEmpresas.lbl.zona" />:
						</td>
						<td align="left" width="65%">
							<nested:select name="frmEmpresasCobranzaAgregar" property="zona.cveEstado" styleId="zona.cveEstado">
								<nested:optionsCollection name="frmEmpresasCobranzaAgregar" property="estadosList" value="cveEstado" label="descripcion" />
							</nested:select>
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
				<table width="100%" align="left" border="1" cellspacing="0" cellpadding="0">
					<tr>
						<td align="center">
							<table width="100%" border="1" cellspacing="0" cellpadding="0">
								<tr>
									<td>
										<div align="right">
											<nested:select name="frmEmpresasCobranzaAgregar"
												property="cartera2.idCartera" style="Width:300px; height:80px;"
												styleClass="datosTxtEntrada" multiple="true">
												<nested:optionsCollection name="frmEmpresasCobranzaAgregar"
													property="cartera2List" value="cveCiudad" label="descripcion" />
											</nested:select>
										</div>
									</td>
									<td>
										<div align="center">
											<html:button property="btnConsultar" value="Todos"
												styleClass="boton" onclick="todos()" />
											<br>
											<html:button property="btnConsultar" value="Inserta >>"
												styleClass="boton" onclick="insertar()" />
											<br>
											<html:button property="btnConsultar" value="<<Borrar"
												styleClass="boton" onclick="eliminar()" />
											<br>
											<html:button property="btnConsultar" value="Vaciar"
												styleClass="boton" onclick="vaciar()" />
										</div>
									</td>
									<td>
										<nested:select name="frmEmpresasCobranzaAgregar"
											property="cartera3.idCartera" style="Width:300px; height:80px;"
											styleClass="datosTxtEntrada" multiple="true">
											<nested:optionsCollection name="frmEmpresasCobranzaAgregar"
												property="cartera3List" value="idCartera" label="descripcion" />
										</nested:select>
									</td>
								</tr>
							</table>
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
						<html:link href="javaScript:jsAgregar()" styleClass="boton"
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
	<nested:hidden name="frmEmpresasCobranzaAgregar" property="empresasCartera.idEmpresaCartera" styleId="empresasCartera.idEmpresaCartera"/>
</html:form>
