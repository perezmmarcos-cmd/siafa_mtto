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
		if (jsValidarRequeridos("idTipoServicio,idProveedor,idAmbiente,uri",siafaForm)) {
			siafaForm.op.value = 'guardar';
			mostrarMascara();
			siafaForm.submit();
		} 	
	}

	</script>

<html:form method="POST" action="/catalogos/servicioRemotoEdicion">
	<br/>
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
				<table border="0" align="center" cellspacing="5" cellpadding="5">
						<tr>
							<td align="right" width="100px" class="datosEtiqueta">
								Tipo Servicio
							</td>
							<td align="left" width="150px">
								<html:select name="siafaForm" property="idTipoServicio" styleId="idTipoServicio" styleClass="input-upper" >
									<html:option key="seleccionar" value=""></html:option>
									<html:optionsCollection name="siafaForm" property="tipoServicioList" label="descripcion" value="clave"/>
								</html:select>
							</td>
							<td align="right" width="100px" class="datosEtiqueta">
								Proveedor
							</td>
							<td align="left">
								<html:select name="siafaForm" property="idProveedor" styleId="idProveedor" styleClass="input-upper"  >
									<html:option key="seleccionar" value=""></html:option>
									<html:optionsCollection name="siafaForm" property="provedoresList" label="descripcion" value="clave"/>
								</html:select>
							</td>
							<td align="right" width="100px" class="datosEtiqueta">
								Ambiente
							</td>
							<td align="left" width="150px">
								<html:select name="siafaForm" property="idAmbiente" styleId="idAmbiente" styleClass="input-upper"  >
									<html:option key="seleccionar" value=""></html:option>
									<html:optionsCollection name="siafaForm" property="ambienteList" label="descripcion" value="clave"/>
								</html:select>
							</td>
							<td align="right" width="100px">
							</td>
							<td align="left">
							</td>
						</tr>
						<tr>
							<td height="15px" colspan="5">
							</td>
						</tr>
						<tr>
							<td align="right" width="80px" class="datosEtiqueta">
								URI
							</td>
							<td align="left" width="150px" colspan="3">
								<html:text name="siafaForm" property="uri" styleId="uri" styleClass="input-upper" size="62"/>
							</td>

							<td align="right" width="80px" class="datosEtiqueta">
								Puerto
							</td>
							<td align="left">
								<html:text name="siafaForm" property="port" styleId="port" styleClass="input-upper"/>
							</td>
						</tr>
	
						<tr>
							<td align="right" width="80px" class="datosEtiqueta">
								Keystore Path
							</td>
							<td align="left" colspan="3">
								<html:text name="siafaForm" property="keyStorePath" styleId="keyStorePath" styleClass="input-upper" size="62"/>
							</td>
							<td align="right" width="80px" class="datosEtiqueta">
								Alias certificado
							</td>
							<td align="left">
								<html:text name="siafaForm" property="alias" styleId="alias" styleClass="input-upper"/>
							</td>

						</tr>						
						<tr>
							<td align="right" width="80px" class="datosEtiqueta">
								Descripción
							</td>
							<td align="left" width="150px" colspan="3">
								<html:text name="siafaForm" property="descripcion" styleId="descripcion" styleClass="input-upper" size="62"/>
							</td>
							<td align="right" width="80px" class="datosEtiqueta">
								Timeout Conexion
							</td>
							<td align="left">
								<html:text name="siafaForm" property="timeoutConexion" styleId="timeoutConexion" styleClass="input-upper"/>
							</td>
						</tr>
						<tr>
							<td height="10px" colspan="5">
							</td>
						</tr>
						<tr>
							<td align="right" width="80px" class="datosEtiqueta">
								Usuario
							</td>
							<td align="left">
								<html:text name="siafaForm" property="usuario" styleId="usuario" styleClass="input-upper" />
							</td>
							<td align="right" width="80px" class="datosEtiqueta">
								Contraseña
							</td>
							<td align="left" colspan="3">
								<html:password name="siafaForm" property="password" styleId="password" styleClass="input-upper"/>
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
	<nested:hidden name="siafaForm" property="op" styleId="op" />
	<nested:hidden name="siafaForm" property="idServicio" styleId="idServicio" />
	<nested:hidden name="siafaForm" property="guardarExito" styleId="guardarExito"/>
</html:form>
