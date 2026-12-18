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
		if (jsValidarRequeridos("codigoPostal,idEstado,idCiudad,municipio,tipoAsentamiento,asentamiento,municipioCnvb",siafaForm)) {
			siafaForm.op.value = 'guardar';
			mostrarMascara();
			siafaForm.submit();
		} 	
	}
	function jsCdByEdo(option){
		if(option.value == "" || option.value == "-1") {
				return;
		}
		catalogos.mkCiudad(option.value, function(dwrs){fillClaveDescripcionSelect(dwrs,'idCiudad');});
	}
</script>

<html:form method="POST" action="/catalogos/codigoPostalEdicion">
	<br/>
	<table >
		<tr>
			<td >
				<table>
					<tr>
						<td align="right" width="100px">
							Código Postal
						</td>
						<td align="left" width="150px">
							<html:text name="siafaForm" property="codigoPostal" styleId="codigoPostal" styleClass="input-upper" onkeypress="return jsSoloNumeros(5,this);"/>
						</td>
						<td align="right" width="100px">
							Estados
						</td>
						<td align="left" width="150px">
							<html:select name="siafaForm" property="idEstado" styleId="idEstado" styleClass="input-upper" onchange="jsCdByEdo(this)" >
								<html:option key="seleccionar" value=""></html:option>
								<html:optionsCollection name="siafaForm" property="estadosList" label="descripcion" value="clave"/>
							</html:select>
						</td>
						<td align="right" width="100px">
							Ciudades
						</td>
						<td align="left">
							<html:select name="siafaForm" property="idCiudad" styleId="idCiudad" styleClass="input-upper">
								<html:option key="seleccionar" value=""></html:option>
								<html:optionsCollection name="siafaForm" property="ciudadesList" label="descripcion" value="clave" />
							</html:select>
						</td>
					</tr>
					<tr><td height="10px" colspan="6"></td></tr>
					<tr>
						<td align="right" width="100px">
							Municipio
						</td>
						<td align="left">
							<html:text name="siafaForm" property="municipio" styleId="municipio" styleClass="input-upper" onkeypress="keyPressStr3(1)"/>
						</td>
						<td align="right" width="100px">
							Tipo Asentamiento
						</td>
						<td align="left">
							<html:text name="siafaForm" property="tipoAsentamiento" styleId="tipoAsentamiento" styleClass="input-upper" onkeypress="keyPressStr3(0)"/>
						</td>
						<td align="right" width="100px">
							Asentamiento
						</td>
						<td align="left">
							<html:text name="siafaForm" property="asentamiento" styleId="asentamiento" styleClass="input-upper" onkeypress="keyPressStr3(1)"/>
						</td>
						
					</tr>
					<tr>
					<td align="left" width="100px">
							ID Colonia
						</td>
						<td align="left">
							<html:text name="siafaForm" property="idAsentaCpcons" styleId="idAsentaCpcons" styleClass="input-upper" onkeypress="keyPressStr3(1)"/>
						</td>
					</tr>
					
					
					<tr>
					<td align="left" width="100px">
							municipio cnbv
						</td>
						<td align="left">
							<html:text name="siafaForm" property="municipioCnvb" styleId="municipioCnvb" styleClass="input-upper" onkeypress="keyPressStr3(1)"/>
						</td>
					</tr>
					
				</table>
			</td>
		</tr>
		<tr>
			<td height="20px">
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
	<nested:hidden name="siafaForm" property="idCp" styleId="idCp" />
	<nested:hidden name="siafaForm" property="guardarExito" styleId="guardarExito"/>
</html:form>
