<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script type="text/javascript">

			
			
</script>

<table width="100%">
	<tr>
		<td colspan="6">
			<table width="100%" border="0" cellpadding="0" cellspacing="0"
				align="center" id="tbDom">
				<tr>
					<td class="SubTit" colspan="6">
						<bean:message key="domicilio.titulo.actual" />
					</td>
				</tr>
				<tr>
					<td width="10%">
						&nbsp;
					</td>
					<td class="datos" align="left" width="25%" valign="bottom">
						<strong><bean:message key="domicilio.calle.tipo" />
						</strong>
					</td>
					<td class="datos" align="left" width="7%" valign="bottom">
						<strong><bean:message key="domicilio.calle.nombre" />
						</strong>
					</td>
					<td width="35%" align="center">
						<table>
							<tr>
								<td width="20%" height="5%" id="btnDireccionAnterior"
									style="display: none;">
									<botonTag:boton action="Dirección Anterior"
										id="btnInformeFacturacion" call="javascript:showVentana();" />
								</td>
							</tr>
						</table>
					</td>
					<td width="30%" align="center">
						<table>
							<tr>
								<td width="20%" height="5%" id="btnDomicilioAnterior"
									style="display: none;">
									<botonTag:boton action="Dirección Anterior"
										id="btnInformeFacturacion" call="javascript:showVentana();" />
								</td>
							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<td class="datos">
						<bean:message key="Actualiza.calle" />
					</td>
					<td>
						<nested:select name="siafaForm" property="domicilio.cveTipoCalle"
							styleId="domicilio.cveTipoCalle" title="Opci&oacute;n de Calle">
							<html:option value="" key="seleccionar" />
							<html:optionsCollection name="siafaForm" property="listaCalles"
								label="descripcion" value="clave" />
						</nested:select>
						<span class="Estilo3">*</span>
						<br>
					</td>
					<td valign="middle" colspan="2" align="left">
						<nested:text name="siafaForm" property="domicilio.calle"
							styleId="domicilio.calle" size="28" maxlength="60"
							onkeypress="keyPressStr2(1);" />
						<span class="Estilo3">*</span>
					</td>
				</tr>
				<tr>
					<td class="datos">
						<bean:message key="domicilio.noExt" />
					</td>
					<td>
						<nested:text name="siafaForm" property="domicilio.numeroExt"
							styleId="domicilio.numeroExt" maxlength="30" size="15"
							onkeypress="keyPressStr2(1);" />
						<span class="Estilo3">*</span>
					</td>
					<td class="datos">
						<bean:message key="domicilio.noInt" />
					</td>
					<td>
						<nested:text name="siafaForm" property="domicilio.numeroInt"
							styleId="domicilio.numeroInt" size="15" maxlength="30"
							onkeypress="keyPressStr2(1);" />
					</td>
				</tr>
				<tr>
					<td class="datos">
						CP:
					</td>
					<td>
						<nested:text name="siafaForm" property="domicilio.cp"
							styleId="domicilio.cp" size="6" maxlength="5"
							onkeypress="return KeyPressNum(0,0,this)"
							onblur="if (jsVerficaCeros(this)){ jsValidarCodigoPostal(this,siafaForm.domicilio.cveEstado, siafaForm.domicilio.cveCiudad, siafaForm.domicilio.cveColonia); }" />
						<span class="Estilo3">*</span>
					</td>
					<td class="datos">
						<bean:message key="domicilio.estado" />
					</td>
					<td>
						<nested:select name="siafaForm" property="domicilio.cveEstado"
							styleId="domicilio.cveEstado" style="Width:165px;">
							<html:optionsCollection property="listEdo" label="nombre"
								value="valor" />
						</nested:select>
					</td>
				</tr>
				<tr>
					<td class="datos">
						<bean:message key="domicilio.ciudad" />
					</td>
					<td>
						<html:select name="siafaForm" property="domicilio.cveCiudad" styleId="domicilio.cveCiudad" 
							style="Width:200px;">
							<html:optionsCollection property="listCd" label="nombre"
								value="valor" />
						</html:select>
					</td>
					<td class="datos">
						<bean:message key="domicilio.colonia" />
					</td>
					<td>
						<html:select name="siafaForm" property="domicilio.cveColonia" styleId="domicilio.cveColonia" 
							style="Width:220px;">
							<html:optionsCollection property="listCol" label="nombre" value="valor" />
						</html:select>
						<span class="Estilo3">*</span>
					</td>
				</tr>
				<tr>
					<td class="datos">
						A&ntilde;os de residencia
					</td>
					<td colspan="3">
						<nested:text name="siafaForm" property="domicilio.aniosResidencia" styleId="domicilio.aniosResidencia" 
							maxlength="2" size="5"
							onkeypress="KeyPressNum(0,0,this);" onblur="jsValidaAnioResidencia(this,true)" />
						<span class="Estilo3">*</span>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>

