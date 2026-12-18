<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script type="text/javascript">
function jsValidaLongitudTel(aux){
			  var digitos = 0;
			  var lada;
			  var telefono;
			
			  if(aux == 1 ) {
			     lada =  document.getElementById('telefonoCasa.lada').value;
			     telefono =  document.getElementById('telefonoCasa.telefono').value;
			  }
			  if(aux == 2 ) {
			     lada =  document.getElementById('telefonoOtro.lada').value;
			     telefono =  document.getElementById('telefonoOtro.telefono').value;
			  }
			  if(aux == 3 ) {
			     lada =  document.getElementById('telefonoFax.lada').value;
			     telefono =  document.getElementById('telefonoFax.telefono').value;
			  }
			
			  lada = new String (lada);
			  lada = trim(lada);
			
			  telefono = new String (telefono);
			  telefono = trim(telefono);
			  if (lada.length>0 || telefono.length>0){
			    digitos = Number(lada.length) + Number(telefono.length);
			    if(digitos < 10 || digitos > 10){
			      alert("Verifique: Lada y Telefono - Longitud Incorrecta");
			        if(aux == 1 ){
			     	  document.getElementById('telefonoCasa.lada').value = "";
			     	  document.getElementById('telefonoCasa.telefono').value = "";
			          document.getElementById('telefonoCasa.lada').focus();
			        }
			        if(aux == 2 ){
			         document.getElementById('telefonoOtro.lada').value = "";
			         document.getElementById('telefonoOtro.telefono').value = "";
			         document.getElementById('telefonoOtro.lada').focus();
			        }
			        if(aux == 3 ){
			         document.getElementById('telefonoFax.lada').value = "";
			         document.getElementById('telefonoFax.telefono').value = "";
			         document.getElementById('telefonoFax.lada').focus();
			        }
			        return false;
			    }
			    return true;
			  }
			  return false;
			}
</script>

<table width="100%">
	<tr>
		<td class="SubTit" colspan="6">
			<bean:message key="telefonos.titulo" />
		</td>
	</tr>
	<tr>
		<td colspan="6" height="4"></td>
	</tr>
	<tr>
		<td colspan="6">
			<table width="50%" align="left">
				<tr>
					<td width="40%" class="datos">
						<strong><bean:message key="telefonos.tipo" />
						</strong>
					</td>
					<td width="20%" align="left" class="datos">
						<strong><bean:message key="telefonos.lada" />
						</strong>
					</td>
					<td width="5%" class="etiqueta">
						&nbsp;
					</td>
					<td width="35%" align="left" class="datos">
						<strong><bean:message key="telefonos.numero" />
						</strong>
					</td>
				</tr>
				<tr>

					<td class="datos">
						<div align="left">
							Celular
						</div>
					</td>
					<td align="left">
						<nested:text name="siafaForm" property="telefonoCasa.lada" styleId="telefonoCasa.lada" size="5" title="Lada" maxlength="3" onkeypress="KeyPressNum(0,0,this);"
							onblur="trimEspacios(this);jsVerficaCeros(this);" />
						<span class="Estilo3">*</span>
					</td>
					<td align="left"> - </td>
					<td align="left">
						<nested:text name="siafaForm" property="telefonoCasa.telefono" styleId="telefonoCasa.telefono" size="20" title="Telefono"
							maxlength="8" onkeypress="KeyPressNum(0,0,this);"
							onblur="trimEspacios(this);if (jsVerficaCeros(this)){ jsValidaLongitudTel(1);}" />
						<span class="Estilo3">*</span>
					</td>
				</tr>
				<tr>
					<td>
						<div align="left">
							<nested:select name="siafaForm" property="telefonoOtro.cveTipoTelefono" styleId="telefonoOtro.cveTipoTelefono"
								style="Width:150px;">
								<html:option value="" key="seleccionar" />
								<html:optionsCollection property="listaTeles" label="descripcion" value="clave" />
							</nested:select>
						</div>
					</td>
					<td align="left">
						<nested:text name="siafaForm" property="telefonoOtro.lada" styleId="telefonoOtro.lada" size="5" title="Lada" maxlength="3"
							onkeypress="KeyPressNum(0,0,this);"
							onblur="trimEspacios(this);jsVerficaCeros(this);" />
					</td>
					<td>
						<div align="left"> - </div>
					</td>
					<td>
						<div align="left">
							<nested:text name="siafaForm" property="telefonoOtro.telefono" styleId="telefonoOtro.telefono" size="20" title="Telefono"
								maxlength="8" onkeypress="KeyPressNum(0,0,this);"
								onblur="trimEspacios(this);if (jsVerficaCeros(this)) jsValidaLongitudTel(2);" />
						</div>
					</td>
				</tr>
				<tr>
					<td class="datos">
						<div align="left">
							<bean:message key="telefonos.fax" />
						</div>
					</td>
					<td>
						<div align="left">
							<nested:text name="siafaForm" property="telefonoFax.lada" styleId="telefonoFax.lada" size="5" title="Lada"
								maxlength="3" onkeypress="KeyPressNum(0,0,this);"
								onblur="trimEspacios(this);jsVerficaCeros(this);" />
						</div>
					</td>
					<td>
						<div align="left"> - </div>
					</td>
					<td>
						<div align="left">
							<nested:text name="siafaForm" property="telefonoFax.telefono" styleId="telefonoFax.telefono" size="20" title="Telefono"
								maxlength="8" onkeypress="KeyPressNum(0,0,this);"
								onblur="trimEspacios(this);if (jsVerficaCeros(this)){ jsValidaLongitudTel(3);}" />
						</div>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
<nested:hidden name="siafaForm" property="telefonoFax.idTelefono" styleId="telefonoFax.idTelefono"></nested:hidden>
<nested:hidden name="siafaForm" property="telefonoCasa.idTelefono" styleId="telefonoCasa.idTelefono"></nested:hidden>
<nested:hidden name="siafaForm" property="telefonoOtro.idTelefono" styleId="telefonoOtro.idTelefono"></nested:hidden>
