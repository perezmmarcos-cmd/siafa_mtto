
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>

<script type="text/javascript">
	
	function jsCancelar() {
		window.parent.jsCloseCondicion(); 			
	}
	
	function jsGuardar() {
		
		if (jsValidarRequeridos("plazoInicial,plazoFinal,tasaBase,enganche,comisionPrescriptor,comisionApertura",siafaForm)) {
			siafaForm.op.value = 'guardar';
			mostrarMascara();
			siafaForm.submit();
		} 	
	}
	
</script>

<html:form method="POST" action="/catalogos/tarifaCondicionEdicion">
  <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
  	<tr >
 		<td align="center">
			<fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
				<legend>
					<bean:message key="cattarifas.titulocondicion" />
				</legend>
				<table cellpadding="0" cellspacing="6" align="center">
					<tr>
						<td height="15px" colspan="4"></td>
					</tr>
					<tr class="datos">
						<td width="115px">
							<bean:message key="cattarifas.plazoInicial" />
						</td>
						<td width="120px">
							<html:text property="plazoInicial" styleId="plazoInicial" 
								size="6" maxlength="6" onkeypress="return jsSoloNumeros(5,this);">
							</html:text>
						</td>
						<td width="115px">
							<bean:message key="cattarifas.plazoFinal" />
						</td>
						<td width="120px">
							<html:text property="plazoFinal" styleId="plazoFinal"
								size="6" maxlength="6" onkeypress="return jsSoloNumeros(5,this);" onchange="validaAnios()">
							</html:text>
						</td>
						<td width="90px">
							<bean:message key="cattarifas.tasaBase" />
						</td>
						<td width="120px">
							<html:text property="tasaBase" styleId="tasaBase"
								 size="6" maxlength="6" 
								 onkeypress="return KeyPressNum2(10,2,this)" onblur="verificaImportes(this,2); jsValidaNegativo(this); this.value=strPonComas(this.value);">
							</html:text>
						</td>
						<td width="70px">
							<bean:message key="cattarifas.enganche" />
						</td>
						<td width="80px">
							<html:text property="enganche" styleId="enganche"
								 size="6" maxlength="6" 
								 onkeypress="return KeyPressNum2(10,2,this)" onblur="verificaImportes(this,2); jsValidaNegativo(this); this.value=strPonComas(this.value);">
							</html:text>
						</td>
					</tr>
					<tr class="datos">
						<td>
							<bean:message key="cattarifas.comisionPrescriptor" />
						</td>
						<td>
							<html:text property="comisionPrescriptor" styleId="comisionPrescriptor" 
								size="6" maxlength="6" 
								onkeypress="return KeyPressNum2(10,2,this)" onblur="verificaImportes(this,2); jsValidaNegativo(this); this.value=strPonComas(this.value);">
								</html:text>
						</td>
						<td>
							<bean:message key="cattarifas.comisionApertura" />
						</td>
						<td>
							<html:text property="comisionApertura" styleId="comisionApertura" 
								size="6" maxlength="6" 
								onkeypress="return KeyPressNum2(10,2,this)" onblur="verificaImportes(this,2); jsValidaNegativo(this); this.value=strPonComas(this.value);">
							</html:text>
						</td>
						<td>
							<bean:message key="cattarifas.comisionUDI" />
						</td>
						<td>
							<html:text property="comisionUDI" styleId="comisionUDI"
								 size="6" maxlength="6" 
								 onkeypress="return KeyPressNum2(10,2,this)" onblur="verificaImportes(this,2); jsValidaNegativo(this); this.value=strPonComas(this.value);">
							</html:text>
						</td>
					</tr>
				</table>
			</fieldset>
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
	<html:hidden name="siafaForm" property="idEntidad" styleId="idEntidad" />
	<html:hidden name="siafaForm" property="idCondicion" styleId="idCondicion" />
</html:form>
