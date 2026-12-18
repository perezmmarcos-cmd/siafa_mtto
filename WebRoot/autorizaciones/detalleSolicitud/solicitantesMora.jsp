<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<script language="JavaScript">
		function visibleDatosGenerales() {
			muestra(document.getElementById("generales"));
			oculta(document.getElementById("infJuridica"));
		}
		function visibleInfJuridica(){
			muestra(document.getElementById("infJuridica"));
			oculta(document.getElementById("generales"));
		}
		function carga(){
			visibleDatosGenerales();			
		}
		function jsActualizaCapacidad(){
// 			windCalificar.hide();
			document.forms[0].target = '_self';
			document.forms[0].op.value = 'Guardar';
// 			mostrarMascara();			
			document.forms[0].submit();	
		}
</script>
<table align="left" width="100%">
	<tr>
		<td>
			<div id="menuAutorizaciones">
				<ul id="secondary">
					<li>
						<html:link href="JavaScript:visibleDatosGenerales();">
							<bean:message key="label.datos.generales" />
						</html:link>
					</li>
					<li>
						<html:link href="JavaScript:visibleInfJuridica();">
							<bean:message
								key="autorizaciones.solicitudes.informacion.juridica" />
						</html:link>
					</li>
				</ul>
			</div>
		</td>
	</tr>
	<tr><td height="1px" bgcolor="#8D0B0B"></td></tr>
	<tr>
		<td width="100%">
			<div id="generales">
				<table width="100%" cellpadding="0" cellspacing="0" border="0">
					<tr>
						<td width="49%" valign="top">
							<table width="100%" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td class="SubTit">
										<bean:message key="generaDomiciliado.datosCliente" />
									</td>
								</tr>
								<tr>
									<td>
										<table width="100%" border="0">
											<tr>
												<td width="10px"></td>
												<td>
													<table width="100%" border="0">
														<tr>
															<td class="datos3">
																<bean:message key="label.razon.social" />
																:
															</td>
															<td class="input-upper">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.moral.razonSocial" />
															</td>
														</tr>
														<tr>
															<td class="datos3">
																<bean:message key="criterios.rfc" />
																:
															</td>
															<td class="input-upper">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.moral.rfc" />
															</td>
														</tr>
														<tr>
															<td class="datos3">
																<bean:message key="ConsultaD.tels" />
																:
															</td>
															<td class="input-upper">
																<logic:iterate name="autorizacionesHomeForm"
																	property="moralBean.telefonos" id="telefono"
																	indexId="indexTelefonos">
																	<logic:greaterThan value="0" name="indexTelefonos">
																		&nbsp;|&nbsp;
																	</logic:greaterThan>
																	(<bean:write name="telefono" property="lada" />)
																	<bean:write name="telefono" property="telefono" />&nbsp;-&nbsp;
																	<bean:write name="telefono"
																		property="catTipoTelefonos.descripcion" />
																</logic:iterate>
															</td>
														</tr>
													</table>
												</td>
											</tr>

											<tr>
												<td colspan="2" height="5px"></td>
											</tr>

											<tr>
												<td width="10px"></td>
												<td>
													<logic:present name="autorizacionesHomeForm"
														property="moralBean.domicilios">
														<logic:iterate name="autorizacionesHomeForm"
															property="moralBean.domicilios" id="domicilio">
															<logic:equal value="S" name="domicilio"
																property="tipoDomicilio">
																<fieldset
																	style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none;">
																	<legend>
																		<bean:message
																			key="autorizaciones.datosCliente.domicilio" />
																	</legend>
																	<table width="100%" border="0" cellpadding="0"
																		cellspacing="0">
																		<tr>
																			<td class="input-upper" align="left">
																				<bean:write name="domicilio"
																				property="domicilio.catTiposCalle.descripcion" /> 
																				<bean:write name="domicilio"
																					property="domicilio.calle" />
																				&nbsp;
																				No. Ext. <bean:write name="domicilio"
																					property="domicilio.numeroExt" />
																				<logic:notEmpty name="domicilio" property="domicilio.numeroInt">
																				, No. Int. <bean:write name="domicilio" property="domicilio.numeroInt" />
																				</logic:notEmpty>
																				,&nbsp; Col.
																				<bean:write name="domicilio"
																					property="cp.asenta" />
																				<logic:equal name="domicilio" property="domicilio.catEstados.cveEstado" value="9">
																					, Del.
																				</logic:equal>
																				<logic:notEqual name="domicilio" property="domicilio.catEstados.cveEstado" value="9">
																					, Mpio.
																				</logic:notEqual>
																				<bean:write name="domicilio"
																				property="domicilio.catCiudades.descripcion" />
																				,&nbsp; Edo.
																				<bean:write name="domicilio"
																					property="domicilio.catEstados.descripcion" />
																				,&nbsp; CP
																				<bean:write name="domicilio"
																					property="domicilio.cp" />
																			</td>
																		</tr>
																	</table>
																</fieldset>
															</logic:equal>
														</logic:iterate>
													</logic:present>
												</td>
											</tr>

											<tr>
												<td height="5px" colspan="2"></td>
											</tr>

											<tr>
												<td width="10px"></td>
												<td>
													<fieldset
														style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none;">
														<legend>
															<bean:message key="autorizaciones.datosCliente.actividad" />
														</legend>
														<table width="100%" border="0">
															<tr>
																<td class="input-upper">
																	<bean:write name="autorizacionesHomeForm"
																		property="moralBean.infEconMora.infEconimicaMoral.catClavesBanxico.nombreBanxico" />
																</td>
															</tr>
															<tr>
																<td>
																	<table cellpadding="0" cellspacing="0" border="0"
																		width="100%">
																		<tr>
																			<td class="datos3" width="1%">
																				<bean:message key="empleos.giro" />
																				:&nbsp;
																			</td>
																			<td class="input-upper">
																				<bean:write name="autorizacionesHomeForm"
																					property="moralBean.infEconMora.infEconimicaMoral.catClavesBanxico.catTiposBanxico.tipoBanxico" />
																			</td>
																		</tr>
																	</table>
																</td>
															</tr>
															<tr>
																<td>
																	<table cellpadding="0" cellspacing="0" border="0"
																		width="100%">
																		<tr>
																			<td class="datos3">
																				<bean:message
																					key="autorizaciones.fecha.constitucion" />
																				:
																			</td>
																			<td class="input-upper">
																				<bean:write name="autorizacionesHomeForm"
																					property="moralBean.infJuridica.infJuridica.fechaEscrituraPublica" format="dd/MM/yyyy" />
																				
																			</td>
																			<td class="datos3">
																				<bean:message key="autorizaciones.numero.empleados" />
																				:
																			</td>
																			<td class="input-upper">
																				<bean:write name="autorizacionesHomeForm"
																					property="moralBean.infEconMora.infEconimicaMoral.numEmpleados" />
																			</td>
																		</tr>
																	</table>
																</td>
															</tr>
														</table>
													</fieldset>
												</td>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
						<td width="2%"></td>
						<td width="49%" valign="top">
							<table width="100%" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td class="SubTit">
										<bean:message key="persona.infomacion.economica" />
									</td>
								</tr>
								<tr>
									<td>
										<table border="0" width="100%">
											<tr>
												<td width="10px"></td>
												<td>
													<table border="0" width="100%">
														<tr>
															<td class="datos3c" width="25%">
																<bean:message key="autorizaciones.factura.ultimo.mes" />
																:
															</td>
															<td class="input-upperc" width="23%">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.facturacionUltimoMes"
																	format="$ #,##0.00" />
															</td>
															<td class="datos3c" width="30%">
																<bean:message
																	key="autorizaciones.factura.ultimo.ejercicio" />
																:
															</td>
															<td class="input-upperc" width="22%">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.facturacionUltimoEjercicio"
																	format="$ #,##0.00" />
															</td>
														</tr>
														<tr>
															<td class="datos3c">
																<bean:message
																	key="autorizaciones.utilidad.ultimo.ejercicio" />
																:
															</td>
															<logic:greaterEqual value="0" name="autorizacionesHomeForm" property="moralBean.infEconMora.infEconimicaMoral.utilidadUltimoEjercicio">
																<td class="input-upperc">
																	
																		<bean:write name="autorizacionesHomeForm"
																			property="moralBean.infEconMora.infEconimicaMoral.utilidadUltimoEjercicio"
																			format="$ #,##0.00" />
																</td>
															</logic:greaterEqual>
															<logic:lessThan value="0" name="autorizacionesHomeForm" property="moralBean.infEconMora.infEconimicaMoral.utilidadUltimoEjercicio">
																<td align="right" style="color:#990000; font-weight: bold; ">
																		<bean:write name="autorizacionesHomeForm"
																			property="moralBean.infEconMora.infEconimicaMoral.utilidadUltimoEjercicio"
																			format="$ #,##0.00" />
																</td>
															</logic:lessThan>
															<td>
																&nbsp;
															</td>
															<td>
																&nbsp;
															</td>
														</tr>
														<tr>
															<td class="datos3c">
																<bean:message key="autorizaciones.activo" />
																:
															</td>
															<td class="input-upperc">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.activo"
																	format="$ #,##0.00" />
															</td>
															<td class="datos3c">
																<bean:message key="autorizaciones.pasivo" />
																:
															</td>
															<td class="input-upperc">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.pasivo"
																	format="$ #,##0.00" />
															</td>
														</tr>
														<tr>
															<td class="datos3c">
																<bean:message key="autorizaciones.monto.saldo.deudores" />
																:
															</td>
															<td class="input-upperc">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.deudores"
																	format="$ #,##0.00" />
															</td>
															<td class="datos3c">
																<bean:message key="autorizaciones.monto.saldo.acredores" />
																:
															</td>
															<td class="input-upperc">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.acredores"
																	format="$ #,##0.00" />
															</td>
														</tr>
														<tr>
															<td class="datos3c">
																<bean:message key="autorizaciones.capital.social" />
																:
															</td>
															<td class="input-upperc">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.capitalSocial"
																	format="$ #,##0.00" />
															</td>
															<td class="datos3c">
																<bean:message key="autorizaciones.capital.contable" />
																:
															</td>
															<td class="input-upperc">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.capitalContable"
																	format="$ #,##0.00" />
															</td>
															</tr>
															
															
															
															<tr>
															<td class="datos3c">
																Activo Circulante
																:
															</td>
															<td class="input-upperc">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.activoCirculante"
																	format="$ #,##0.00" />
															</td>
															<td class="datos3c">
																Activo Fijo
																:
															</td>
															<td class="input-upperc">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.activoFijo"
																	format="$ #,##0.00" />
															</td>
															</tr>
															<tr>															
															<td class="datos3c">
																Pasivo Largo Plazo
																:
															</td>
															<td class="input-upperc">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.pasivoLargoPlazo"
																	format="$ #,##0.00" />
															</td>	
															
															<td class="datos3c">
																Pasivo Corto Plazo
																:
															</td>
															<td class="input-upperc">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.pasivoCortoPlazo"
																	format="$ #,##0.00" />
															</td>	
															</tr>
															<tr>														
															<td class="datos3c">
																Proveedores
																:
															</td>
															<td class="input-upperc">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.proveedores"
																	format="$ #,##0.00" />
															</td>															
															<td class="datos3c">
																Otros Proveedores
																:
															</td>
															<td class="input-upperc">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.otrosPasivos"
																	format="$ #,##0.00" />
															</td>
															
														   </tr>
															
															
															<tr>														
																<td class="datos3c">
																	Utilidad Operativa año actual:
																</td>
																<td class="input-upperc">
																	<bean:write name="autorizacionesHomeForm"
																		property="moralBean.infEconMora.infEconimicaMoral.utilidadOperativaActual"
																		format="$ #,##0.00" />
																</td>															
																<td class="datos3c">
																	Bancos a corto plazo:
																</td>
																<td class="input-upperc">
																	<bean:write name="autorizacionesHomeForm"
																		property="moralBean.infEconMora.infEconimicaMoral.bancosCortoPlazo"
																		format="$ #,##0.00" />
																</td>
														   </tr>
														   <tr>														
																<td class="datos3c">
																	Utilidad Operativa año anterior:
																</td>
																<td class="input-upperc">
																	<bean:write name="autorizacionesHomeForm"
																		property="moralBean.infEconMora.infEconimicaMoral.utilidadOperativaAnterior"
																		format="$ #,##0.00" />
																</td>															
																<td class="datos3c">
																	Filiales a corto plazo:
																</td>
																<td class="input-upperc">
																	<bean:write name="autorizacionesHomeForm"
																		property="moralBean.infEconMora.infEconimicaMoral.filialesCortoPlazo"
																		format="$ #,##0.00" />
																</td>
														   </tr>
														   <tr>														
																<td class="datos3c">
																	EBITDA:
																</td>
																<td class="input-upperc">
																	<bean:write name="autorizacionesHomeForm"
																		property="moralBean.infEconMora.infEconimicaMoral.ebitda"
																		format="$ #,##0.00" />
																</td>															
																<td class="datos3c">
																	Bancos a largo plazo:
																</td>
																<td class="input-upperc">
																	<bean:write name="autorizacionesHomeForm"
																		property="moralBean.infEconMora.infEconimicaMoral.bancosLargoPlazo"
																		format="$ #,##0.00" />
																</td>
														   </tr>
														    <tr>														
																<td class="datos3c">
																	&nbsp;
																</td>
																<td class="input-upperc">
																	&nbsp;
																</td>															
																<td class="datos3c">
																	Filiales a largo plazo:
																</td>
																<td class="input-upperc">
																	<bean:write name="autorizacionesHomeForm"
																		property="moralBean.infEconMora.infEconimicaMoral.filialesLargoPlazo"
																		format="$ #,##0.00" />
																</td>
														   </tr>
														   <tr>
															<td class="datos3c">
																&nbsp;
															</td>
															
															<td  align ="right" class="input-upperc" >
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.descripcionOrigenRecursos" />
															</td>								
															<td colspan="2" align ="left" class="input-upperc">
																&nbsp;
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infEconMora.infEconimicaMoral.detalleOrigenOtros" />
															</td>						
															</tr>
													</table>
												</td>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>					
					<tr>
						<td colspan="3"><br/></td>
					</tr>					
					<tr>
						<td colspan="3" valign="top" width="100%">
							<table width="100%" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td class="SubTit">
										<bean:message key="persona.referencias.comerciales" />
									</td>
								</tr>
								<tr>
									<td>
										<table width="100%" border="0">
											<tr>
												<td width="10px"></td>
												<td>
													<table width="100%" border="0">
														<tr>
															<td align="center">
																<display:table uid="refComercial" id="refComerciales"
																	name="autorizacionesHomeForm.moralBean.referenciasComerciales"
																	class="EstiloFM"  style="Width: 100%;"
																	requestURI="/solicitantes.do">
																	<display:column title="Razón Social" headerClass="hd11" style="Width:23%; text-align: left;">
																		<logic:present name="refComerciales" property="refComercial.razonSocial">
																			<nested:write name="refComerciales"
																				property="refComercial.razonSocial" />&nbsp;
																		</logic:present>
																	</display:column>									
																	<display:column title="Relación" headerClass="hd11" style="Width:10%; text-align: center;">
																		<logic:present name="refComerciales" property="refComercial.catRelacionesComerciales.descripcion">
																			<nested:write name="refComerciales"
																				property="refComercial.catRelacionesComerciales.descripcion" />
																		</logic:present>
																	</display:column>
									
																	<display:column title="Domicilio" headerClass="hd11" style="Width:45%; text-align: left;">
																		<logic:present name="refComerciales"
																			property="domicilio.catEstados">
																				<bean:write name="refComerciales"
																				property="domicilio.catTiposCalle.descripcion" /> 
																				<bean:write name="refComerciales"
																					property="domicilio.calle" />
																				&nbsp;
																				No. Ext. <bean:write name="refComerciales"
																					property="domicilio.numeroExt" />
																				<logic:notEmpty name="refComerciales" property="domicilio.numeroInt">
																				, No. Int. <bean:write name="refComerciales" property="domicilio.numeroInt" />
																				</logic:notEmpty>
																				,&nbsp; Col.
																				<bean:write name="refComerciales"
																					property="cp.asenta" />
																				<logic:equal name="refComerciales" property="domicilio.catEstados.cveEstado" value="9">
																					, Del.
																				</logic:equal>
																				<logic:notEqual name="refComerciales" property="domicilio.catEstados.cveEstado" value="9">
																					, Mpio.
																				</logic:notEqual>
																				<bean:write name="refComerciales"
																				property="domicilio.catCiudades.descripcion" />
																				,&nbsp; Edo.
																				<bean:write name="refComerciales"
																					property="domicilio.catEstados.descripcion" />
																				,&nbsp; CP
																				<bean:write name="refComerciales"
																					property="domicilio.cp" />&nbsp;
																		</logic:present>
																	</display:column>
									
																	<display:column title="Telefonos" headerClass="hd11" style="Width:12%; text-align: center;">
																		<logic:present name="refComerciales" property="telefono">
																			<nested:write name="refComerciales"
																				property="telefono.catTipoTelefonos.descripcion" />&nbsp;
																					    (<nested:write name="refComerciales"
																				property="telefono.lada" />)&nbsp;
																					    <nested:write name="refComerciales"
																				property="telefono.telefono" />&nbsp;
																				<logic:present name="refComerciales" property="telefono.extension">
																					    Ext. <nested:write name="refComerciales" property="telefono.extension" />
																			   </logic:present>
																		</logic:present>
																	</display:column>
																</display:table>
															</td>
														</tr>
													</table>
												</td>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td colspan="3"><br/></td>
					</tr>					
					<tr>
						<td colspan="3" valign="top" width="100%">
							<table width="100%" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td class="SubTit">
										<bean:message key="persona.referencias.bancarias" />
									</td>
								</tr>
								<tr>
									<td width="100%" align="center">
										<table width="100%" border="0">
											<tr>
												<td width="10px"></td>
												<td align="center">
													<table width="100%" border="0">
														<logic:present name="autorizacionesHomeForm"
															property="moralBean.referenciasBancarias">
															<logic:iterate name="autorizacionesHomeForm"
																property="moralBean.referenciasBancarias" id="refBancaria"
																indexId="indexRefBancarias">
																<tr>
																	<td align="center">
																	<fieldset
																			style="width: 750px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
																			<legend>
																				<logic:present name="refBancaria"
																					property="catBancos">
																					<bean:write name="refBancaria"
																						property="catBancos.descripcion" />
																				</logic:present>
																				<logic:notPresent name="refBancaria"
																					property="catBancos">
																					Entidad bancaria no definida.
																				</logic:notPresent>
																			</legend>
																			<table width="100%" border="0">
																				<tr>
																					<td width="20%"></td>
																					<td class="datos3r" align="right" width="26%">
																						<bean:message key="label.ultimo.mes" />
																					</td>
																					<td class="datos3r" align="right" width="26%">
																						<bean:message key="label.penultimo.mes" />
																					</td>
																					<td class="datos3r" align="right" width="26%">
																						<bean:message key="label.ante.penultimo" />
																					</td>
																				</tr>
																				<tr>
																					<td class="datos3" width="20%">
																						<bean:message key="label.depositos" />
																					</td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria" property="depositoUltMes"
																							format="$ #,##0.00" />
																					</td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria" property="depositoPenMes"
																							format="$ #,##0.00" />
																					</td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria" property="depositoAntMes"
																							format="$ #,##0.00" />
																					</td>
																				</tr>
																				<tr>
																					<td class="datos3" width="20%">
																						<bean:message key="label.retiros" />
																					</td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria" property="retiroUltMes"
																							format="$ #,##0.00" />
																					</td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria" property="retiroPenMes"
																							format="$ #,##0.00" />
																					</td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria" property="retiroAntMes"
																							format="$ #,##0.00" />
																					</td>
																				</tr>
																				<tr>
																					<td class="datos3" width="20%">
																						<bean:message key="label.saldo.promedio" />
																					</td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria" property="promedioUltMes"
																							format="$ #,##0.00" />
																					</td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria" property="promedioPenMes"
																							format="$ #,##0.00" />
																					</td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria" property="promedioAntMes"
																							format="$ #,##0.00" />
																					</td>
																				</tr>
																			</table>
																		</fieldset>
																	</td>
																</tr>
															</logic:iterate>
														</logic:present>
													</table>
													</td>
												
												
													<td align="center">
														<fieldset
															style="width: 250px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
															<legend> Calculo Capacidad de Pago </legend>
															<table width="100%" border="0">
																<tr>
																	<!-- encabezado uno  -->
																	<td colspan="4" width="100%" align="center">
																		PROMEDIO CUENTA 1</td>
																</tr>
																<tr>
																	<td class="datos3" width="5%">&nbsp</td>
																	<!-- encabezado dos  -->
																	<td class="datos3" width="20%">Depositos</td>
																	<td class="monedas" align="right" width="70%"><bean:write
																			name="autorizacionesHomeForm"
																			property="moralBean.capacidaPago.promDepositos"
																			format="$ #,##0.00" /></td>
																	<td class="datos3" width="5%">&nbsp</td>
																</tr>
																<tr>
																	<td class="datos3" width="5%">&nbsp</td>
																	<!-- encabezado dos  -->
																	<td class="datos3" width="20%">Retiros</td>
																	<td class="monedas" align="right" width="70%"><bean:write
																			name="autorizacionesHomeForm"
																			property="moralBean.capacidaPago.promRetiros"
																			format="$ #,##0.00" /></td>
																	<td class="datos3" width="5%">&nbsp</td>
																</tr>
																<tr>
																	<td class="datos3" width="5%">&nbsp</td>
																	<!-- encabezado dos  -->
																	<td class="datos3" width="20%">Saldos</td>
																	<td class="monedas" align="right" width="70%"><bean:write
																			name="autorizacionesHomeForm"
																			property="moralBean.capacidaPago.promSaldoProm"
																			format="$ #,##0.00" /></td>
																	<td class="datos3" width="5%">&nbsp</td>
																</tr>
																<tr>
																	<!-- encabezado uno  -->
																	<td colspan="4" width="100%" align="center">
																		PROMEDIO CUENTA 2</td>
																</tr>
																<tr>
																	<td class="datos3" width="5%">&nbsp</td>
																	<!-- encabezado dos  -->
																	<td class="datos3" width="20%">Depositos</td>
																	<td class="monedas" align="right" width="70%"><bean:write
																			name="autorizacionesHomeForm"
																			property="moralBean.capacidaPago.promDepositos2"
																			format="$ #,##0.00" /></td>
																	<td class="datos3" width="5%">&nbsp</td>
																</tr>
																<tr>
																	<td class="datos3" width="5%">&nbsp</td>
																	<!-- encabezado dos  -->
																	<td class="datos3" width="20%">Retiros</td>
																	<td class="monedas" align="right" width="70%"><bean:write
																			name="autorizacionesHomeForm"
																			property="moralBean.capacidaPago.promRetiros2"
																			format="$ #,##0.00" /></td>
																	<td class="datos3" width="5%">&nbsp</td>
																</tr>
																<tr>
																	<td class="datos3" width="5%">&nbsp</td>
																	<!-- encabezado dos  -->
																	<td class="datos3" width="20%">Saldos</td>
																	<td class="monedas" align="right" width="70%"><bean:write
																			name="autorizacionesHomeForm"
																			property="moralBean.capacidaPago.promSaldoProm2"
																			format="$ #,##0.00" /></td>
																	<td class="datos3" width="5%">&nbsp</td>
																</tr>
																<tr>
																	<td colspan="4" width="100%" align="center">&nbsp</td>
																	</td>
																</tr>
																<tr>
																	<td colspan="4" width="100%" align="center">TOTALES
																	</td>
																	</td>
																</tr>
																<tr>
																	<td class="datos3" width="5%">&nbsp</td>
																	<td class="datos3" width="20%">Vtas Anuales</td>
																	<td class="monedas" align="right" width="70%"><bean:write
																			name="autorizacionesHomeForm"
																			property="moralBean.capacidaPago.ventasAnuales"
																			format="$ #,##0.00" /></td>
																	<td class="datos3" width="5%">&nbsp</td>
																</tr>
																<tr>
																	<td class="datos3" width="5%">&nbsp</td>
																	<td class="datos3" width="20%">Total Saldos</td>
																	<td class="monedas" align="right" width="70%"><bean:write
																			name="autorizacionesHomeForm"
																			property="moralBean.capacidaPago.totalSaldoPromedio"
																			format="$ #,##0.00" /></td>
																	<td class="datos3" width="5%">&nbsp</td>
																</tr>
																<tr>
																	<td class="datos3" width="5%">&nbsp</td>
																	<td class="datos3" width="20%">Mensualidad</td>
																	<td class="monedas" align="right" width="70%"><bean:write
																			name="autorizacionesHomeForm"
																			property="moralBean.capacidaPago.mensualidad"
																			format="$ #,##0.00" /></td>
																	<td class="datos3" width="5%">&nbsp</td>
																</tr>
																<tr>
																	<td class="datos3" width="5%">&nbsp</td>
																	<td class="datos3" width="20%">Cap. Pago</td>
																	<td align="left" class="input-upper"
																		style="text-align:right;
																											<bean:write name="autorizacionesHomeForm" property="attrColorCP"/>">
																		<bean:write name="autorizacionesHomeForm"
																			property="moralBean.capacidaPago.valorCapacidadPago"
																			format="#,##0.00" />
																	</td>
																	<td class="datos3" width="5%">&nbsp</td>
																</tr>
																<tr>
																	<td class="datos3" width="5%">&nbsp</td>
																	<td class="datos3" colspan="2" width="20%"><a
																		href="#" type="button" class="boton" id="btnModificar"
																		onclick="jsActualizaCapacidad()">Actualiza Cap. Pago</a>
																	</td>
																	<td class="datos3" width="5%"><html:hidden
																			property="capacidadPago" /></td>
																</tr>
															</table>
														</fieldset>
													</td>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
			</div>
		</td>
	</tr>
	<tr>
		<td width="100%" align="left">
			<div id="infJuridica">
				<table width="100%" cellpadding="0" cellspacing="0" border="0">
					<tr>
						<td width="100%">
							<table width="100%" cellpadding="0" cellspacing="0" border="0">
								<tr>
									<td width="100%" align="left" class="SubTit">
										<bean:message key="autorizaciones.datos.representante" />
									</td>
								</tr>
								<tr>
									<td>
										<table width="100%" border="0">
											<tr>
												<td width="10px"></td>
												<td>
													<table border="0">
														<tr>
															<td class="input-upper" colspan="2">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infJuridica.infJuridica.representanteLegal" />
															</td>
														</tr>
														<tr>
															<td class="datos3" width="2%">
																<bean:message key="ConsultaD.rfc" />:
															</td>
															<td class="input-upper">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infJuridica.infJuridica.rfcRepresentanteLegal" />
															</td>
														</tr>
													</table>
												</td>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td width="100%">
							<table width="100%" cellpadding="0" cellspacing="0">
								<tr>
									<td width="100%" align="left" class="SubTit">
										<bean:message key="autorizaciones.escritura.publica" />
									</td>
								</tr>
								<tr>
									<td>
										<table width="100%" border="0">
											<tr>
												<td width="10px"></td>
												<td>
													<table border="0">
														<tr>
															<td class="datos3">
																<bean:message key="autorizaciones.folio.mercantil" />:
															</td>
															<td class="input-upper">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infJuridica.infJuridica.folioMercantil" />
															</td>
															<td colspan="3"></td>
														</tr>
														<tr>
															<td class="datos3">
																<bean:message key="autorizaciones.notario" />:
															</td>
															<td class="input-upper">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infJuridica.infJuridica.nombreNotario" />
															</td>
															<td width="20px"></td>
															<td class="datos3">
																<bean:message key="Actualiza.numero" />:
															</td>
															<td class="input-upper">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infJuridica.infJuridica.numNotario" />
															</td>
														</tr>
														<tr>
															<td class="datos3">
																<bean:message key="autorizaciones.escritura.publica" />:
															</td>
															<td class="input-upper">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infJuridica.infJuridica.escrituraPublica" />
															</td>
															<td width="20px"></td>
															<td class="datos3">
																<bean:message key="autorizaciones.fecha.escritura" />:
															</td>
															<td class="input-upper">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infJuridica.infJuridica.fechaEscrituraPublica"
																	formatKey="formato.fechas" />
															</td>
														</tr>
													</table>
												</td>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td width="100%">
							<table width="100%" cellpadding="0" cellspacing="0">
								<tr>
									<td width="100%" align="left" class="SubTit">
										<bean:message key="autorizaciones.escritura.publica.poderes" />
									</td>
								</tr>
								<tr>
									<td>
										<table border="0">
											<tr>
												<td width="10px"></td>
												<td>
													<table width="100%" border="0">
														<tr>
															<td class="datos3">
																<bean:message key="autorizaciones.folio.poderes" />:
															</td>
															<td class="input-upper">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infJuridica.infJuridica.folioPoderes" />
															</td>
															<td colspan="3"></td>
														</tr>
														<tr>
															<td class="datos3">
																<bean:message key="autorizaciones.notario" />
																:
															</td>
															<td class="input-upper">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infJuridica.infJuridica.nombreNotarioPoderes" />
															</td>
															<td width="20px"></td>
															<td class="datos3">
																<bean:message key="Actualiza.numero" />
																:
															</td>
															<td class="input-upper">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infJuridica.infJuridica.numNotarioPoderes" />
															</td>
														</tr>
														<tr>
															<td class="datos3">
																<bean:message key="autorizaciones.escritura.poderes" />:
															</td>
															<td class="input-upper">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infJuridica.infJuridica.escrituraPoderes" />
															</td>
															<td width="20px"></td>
															<td class="datos3">
																<bean:message key="autorizaciones.fecha.escritura.poderes" />:
															</td>
															<td class="input-upper">
																<bean:write name="autorizacionesHomeForm"
																	property="moralBean.infJuridica.infJuridica.fechaEscrituraPoderes"
																	formatKey="formato.fechas" />
															</td>
														</tr>
													</table>
												</td>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td width="100%">
							<table width="100%" cellpadding="0" cellspacing="0">
								<tr>
									<td width="100%" align="left" class="SubTit">
										<bean:message key="autorizaciones.accionistas" />
									</td>
								</tr>
								<tr>
									<td>
										<table border="0">
											<tr>
												<td width="10px"></td>
												<td width="100%" align="left">
													<display:table name="autorizacionesHomeForm.moralBean.accionistasList" id="accionista" pagesize="5"
														class="EstiloFM"  style="Width: 100%;" 																	
														requestURI="solicitantes.do">
														<display:column title="RFC" headerClass="hd11" style="Width:15%; text-align: center;">
															<bean:write name="accionista" property="id.rfc"/>
														</display:column>
														<display:column title="Nombre" headerClass="hd11" style="Width:50%; text-align: left;">
																<bean:write name="accionista" property="nombreCompletoN"/>
														</display:column>
														<display:column title="Participación" headerClass="hd11" style="Width:10%; text-align: center;">
															<bean:write name="accionista" property="participacionPorcentaje"/>
														</display:column>
														<display:column title="Cargo Publico" headerClass="hd11" style="Width:25%; text-align: center;">
															<bean:write name="accionista" property="cargoPublico"/>
														</display:column>
													</display:table>
												</td>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
			</div>
		</td>
	</tr>
</table>


