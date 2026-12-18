<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>

<script type="text/javascript">
	
	function jsCancelar() {
		window.parent.jsClosePlazos(); 			
	}
	
	function jsGuardar() {
		
		if (jsValidarRequeridos("modelo,plazoMinimo,plazoMaximo",siafaForm)) {
			siafaForm.op.value = 'guardar';
			mostrarMascara();
			siafaForm.submit();
		} 	
	}
	
</script>

<html:form method="POST" action="/catalogos/tarifaPlazosEdicion">
  <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
  	<tr >
 		<td align="center">
			<table border="0" cellpadding="0" cellspacing="8" align="center">	
			  	<tr class="datos">
			  		<td width="100px">
			  			Modelo
			  		</td>
			  		<td align="left" colspan="3">
			  			<html:select name="siafaForm" property="modelo" styleId="modelo" styleClass="datosTxtEntrada">
							<html:option key="seleccionar" value=""></html:option>
							<html:optionsCollection property="modelosList" label="descripcion" value="clave" />
						</html:select>
			  		</td>
			  	</tr>
			  	<tr>
					<td height="5px"></td>
				</tr>
			  	<tr class="datos">
			  		<td width="100px" align="right">
			  			Plazo Minimo
			  		</td>
			  		<td align="left">
			  			<html:text name="siafaForm" property="plazoMinimo" styleId="plazoMinimo" styleClass="datosTxtEntrada" size="5" maxlength="2" onkeypress="return jsSoloNumeros(2,this);" />  
			  		</td>
			  		<td>
			  			Plazo Máximo
			  		</td>
			  		<td align="left">
			  			<html:text name="siafaForm" property="plazoMaximo" styleId="plazoMaximo" styleClass="datosTxtEntrada" size="5" maxlength="2" onkeypress="return jsSoloNumeros(5,this);" />  
			  		</td>
			  	</tr>
			</table>
		</td>
	</tr>		 
	<tr>
		<td height="10px"></td>
	</tr>
  </table>
  <br>
  <table width="95%">
        <tr>
			<td align="right"> 
				<table align="right" width="180px">
					<tr>
						<td>
						<html:link href="javaScript:jsGuardar()" styleClass="boton" styleId="GuardarBtn">
							<bean:message key="boton.guardar" />
						</html:link>
						</td>
						<td>
						<html:link href="javaScript:jsCancelar()" styleClass="boton" styleId="CancelarBtn">
							<bean:message key="boton.cancelar" />
						</html:link>
						</td>
					</tr>
				</table>
			</td>
		</tr>
  </table>        
           
    <html:hidden name="siafaForm" property="op" styleId="op"/>
	<html:hidden name="siafaForm" property="guardarExito" styleId="guardarExito"/>
	<html:hidden name="siafaForm" property="idEntidad" styleId="idEntidad" />
	<html:hidden name="siafaForm" property="antiguedad" styleId="antiguedad" />
</html:form>

