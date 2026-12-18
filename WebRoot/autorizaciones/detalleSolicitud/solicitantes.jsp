<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>

<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css"
	rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all"
	href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css"
	title="Aqua" />
<script language="JavaScript">
	

	function jsIngresosBrutos(){
		
		if(document.getElementById('brutosTxt').value == null || document.getElementById('brutosTxt').value == ""){
			alert("Ingrese un monto para actualizar el Importe Bruto");	
		}else{
			document.getElementById('brutosTxt').value;
			document.getElementById('netoTxt').value;
			document.getElementById('variableTxt').value;
			document.getElementById('otrosIngresosTxt').value;
			document.getElementById('ingresoOtroConceptoTxt').value;
			document.getElementById('ingresoBienRaizOtroConceptoTxt').value;

			autorizacionesHomeForm.op.value = "ActualizarBrutos";
			jsQuitaComas();
			autorizacionesHomeForm.submit();
		}
		jsPonComas();
	}

		function visibleDatosGenerales() {
			muestra(document.getElementById("generales"));
			oculta(document.getElementById("conyugue"));
		}
		function visibleConyugue(){
			muestra(document.getElementById("conyugue"));
			oculta(document.getElementById("generales"));
		}
		function carga(){
			visibleDatosGenerales();			
		}
		
	window.onload = function(){ 	
		jsValidaNegativoFondo(autorizacionesHomeForm.numeroIdentificacionF);
		iniciaMascara();
		jsQuitaComas();
        jsPonComas();
  	}
		
		
  function jsQuitaComas(){
	     autorizacionesHomeForm.brutosTxt.value = strQuitaComas(autorizacionesHomeForm.brutosTxt.value);
	     autorizacionesHomeForm.netoTxt.value = strQuitaComas(autorizacionesHomeForm.netoTxt.value);
	     autorizacionesHomeForm.variableTxt.value = strQuitaComas(autorizacionesHomeForm.variableTxt.value);
	     autorizacionesHomeForm.otrosIngresosTxt.value = strQuitaComas(autorizacionesHomeForm.otrosIngresosTxt.value);
     
     
  }
  
  function jsPonComas(){
     autorizacionesHomeForm.brutosTxt.value = strPonComas(autorizacionesHomeForm.brutosTxt.value);
     autorizacionesHomeForm.netoTxt.value = strPonComas(autorizacionesHomeForm.netoTxt.value);
     autorizacionesHomeForm.variableTxt.value = strPonComas(autorizacionesHomeForm.variableTxt.value);
     autorizacionesHomeForm.otrosIngresosTxt.value = strPonComas(autorizacionesHomeForm.otrosIngresosTxt.value);
     
  }
  
  	function jsValidaNegativo(obj){  
	  var numEmp= strQuitaComas(obj.value);
	  if(numEmp < 0){
	    obj.style.backgroundColor = "#FFFF00";
	  }else{
	    obj.style.backgroundColor = "";
	  }
	  return;
	}
	
  	
  	function jsConsultarDato(){
     	var url = "<%=request.getContextPath()%>/IneSolicitudesAction.do?";
        url += "numeroIdentificacionF=" + document.getElementById('numeroIdentificacionF').value+"&idProsOper="+document.getElementById('solicitud.cliente.idProsOper').value;
        
		window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO,width=800,height=600");
  	}
  	
  	function jsGuardarDato(){
  	  	if(document.getElementById('comboDocumentos').value == null || document.getElementById('numeroIdentificacionF').value == ""){
			alert("Ingrese tipo de Identificación y numero..");	
		}else{
			document.getElementById('comboDocumentos').value;
			document.getElementById('numeroIdentificacionF').value;
			autorizacionesHomeForm.op.value = "guardarIne";
			autorizacionesHomeForm.submit();
		}
  	}

	function jsValidaNegativoFondo(obj){
	  var dato = document.getElementById('banderaColorCoincidenciasIdenti').value;
	  if(dato == "true"){
	      obj.style.backgroundColor = "#FFFF00";
	  }else if(dato == "false"){
		  obj.style.backgroundColor = "";
	  }
	  return;
	}
  	


</script>
<table align="center" width="100%">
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
						<logic:notEmpty name="autorizacionesHomeForm"
							property="personaFisica.conyugeBean">
							<html:link href="JavaScript:visibleConyugue();">
								<bean:message key="label.conyugue" />
							</html:link>
						</logic:notEmpty>
					</li>
				</ul>
			</div>
		</td>
	</tr>
	<tr>
		<td height="1px" bgcolor="#8D0B0B" width="100%"></td>
	</tr>
	<tr>
		<td width="100%">
			<div id="generales">
				<table width="100%" cellpadding="0" cellspacing="0" border="0">
					<tr>
						<td width="49%" valign="top">
							<table width="100%" border="0" cellpadding="0" cellspacing="0">
								<tr>
									<td align="left" class="SubTit">
										Datos Cliente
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
															<td>
																<table cellpadding="0" cellspacing="0" border="0">
																	<tr>
																		<td class="input-upper">
																			<logic:present name="autorizacionesHomeForm"
																				property="personaFisica.fisica">
																				<bean:write name="autorizacionesHomeForm"
																					property="personaFisica.fisica.nombreCompletoN" />
																				&nbsp;-&nbsp;
																				<bean:write name="autorizacionesHomeForm"
																					property="personaFisica.fisica.rfc" />&nbsp;
																			</logic:present>
																		</td>
																	</tr>
																</table>
															</td>
														</tr>
														<tr>
															<td>
																<table cellpadding="0" cellspacing="0" border="0">
																	<tr>
																		<td class="input-upper">
																			<logic:equal value="M" name="autorizacionesHomeForm"
																				property="personaFisica.prospectoFisicoBean.pFisica.sexo">
																				Masculino
																			</logic:equal>
																			<logic:equal value="F" name="autorizacionesHomeForm"
																				property="personaFisica.prospectoFisicoBean.pFisica.sexo">
																				Femenino
																			</logic:equal>
																		</td>
																		<td width="20px"></td>
																		<td class="input-upper">
																			<logic:present name="autorizacionesHomeForm"
																				property="personaFisica.prospectoFisicoBean.pFisica.catEstadosCivil.descripcion">
																				<bean:write name="autorizacionesHomeForm"
																					property="personaFisica.prospectoFisicoBean.pFisica.catEstadosCivil.descripcion" />
																			</logic:present>
																		</td>
																	</tr>
																</table>
															</td>
														</tr>
														<tr>
															<td>
																<table cellpadding="0" cellspacing="0" border="0">
																	<tr>
																		<td class="datos3">
																			<bean:message key="ConsultaD.tels" />
																			:
																		</td>
																		<td class="input-upper">
																			<logic:iterate name="autorizacionesHomeForm"
																				property="personaFisica.telefonos" id="telefono"
																				indexId="indexTelefonos">
																				<logic:greaterThan value="0" name="indexTelefonos">
																					<b>|</b>
																				</logic:greaterThan>
																				(<bean:write name="telefono" property="lada" />)
																				<bean:write name="telefono" property="telefono" />&nbsp;-&nbsp;
																				<bean:write name="telefono"
																					property="catTipoTelefonos.descripcion" />&nbsp;
																			</logic:iterate>
																		</td>
																	</tr>
																</table>
															</td>
														</tr>
														<tr>
															<td>
																<table>
																	<tr>
																		<td class="datos3">
																			Nacimiento:
																		</td>
																		<td class="LabelRed">
																			<logic:present name="autorizacionesHomeForm" property="personaFisica.fisica"> <bean:write name="autorizacionesHomeForm" property="personaFisica.fisica.fechaNacimiento" formatKey="formato.fechas" />
																			</logic:present>
																			&nbsp;( <bean:write name="autorizacionesHomeForm" property="personaFisica.edad" /> )
																		</td>
																		<td class="LabelYellowGrande">
																			&nbsp;<bean:write name="autorizacionesHomeForm" property="alertaEdadFacultada" />
																		</td>
																		<td class="datos">
																			<logic:present name="autorizacionesHomeForm" property="personaFisica.prospectoFisicoBean.pFisica.catEstados.descripcion">
																				&nbsp;(<bean:write name="autorizacionesHomeForm" property="personaFisica.prospectoFisicoBean.pFisica.catEstados.descripcion" />)
																			</logic:present>
																		</td>
																		
																		<td></td>
																		<td class="datos3">
																			<bean:message key="persona.dependietes" />
																			:
																		</td>
																		<td class="input-upper">
																			<bean:write name="autorizacionesHomeForm"
																				property="personaFisica.prospectoFisicoBean.pFisica.dependientes" />
																		</td>
																	</tr>
																</table>
															</td>
														</tr>
														<tr>
															<td>
																<table cellpadding="0" cellspacing="0" border="0">
																	<tr>
																		<td class="datos3">
																			<bean:message key="persona.correo" />
																			:
																		</td>
																		<td class="input-upper">
																			<bean:write name="autorizacionesHomeForm"
																				property="personaFisica.prospectoFisicoBean.pFisica.correo" />
																		</td>
																	</tr>
																</table>
															</td>
														</tr>
													</table>
												</td>
											</tr>
											<tr>
												<td width="10px"></td>
												<td>
													<logic:present name="autorizacionesHomeForm"
														property="personaFisica.domicilios">
														<logic:iterate name="autorizacionesHomeForm"
															property="personaFisica.domicilios"
															id="domicilioPerFisica">
															<fieldset
																style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
																<logic:equal value="S" name="domicilioPerFisica"
																	property="tipoDomicilio">
																	<legend>
																		Domicilio Actual
																	</legend>
																</logic:equal>
																<logic:notEqual value="S" name="domicilioPerFisica"
																	property="tipoDomicilio">
																	<legend style="color: #383838">
																		Domicilio Anterior
																	</legend>
																</logic:notEqual>

																<table width="100%" border="0" cellpadding="0"
																	cellspacing="0">
																	<tr>
																		<td class="input-upper">
																			<logic:notEmpty name="domicilioPerFisica"
																				property="domicilio.catTiposCalle">
																				<bean:write name="domicilioPerFisica"
																					property="domicilio.catTiposCalle.descripcion"
																					ignore="true" />
																			</logic:notEmpty>
																			<bean:write name="domicilioPerFisica"
																				property="domicilio.calle" />
																			&nbsp; No. Ext.
																			<bean:write name="domicilioPerFisica"
																				property="domicilio.numeroExt" />
																			<logic:notEmpty name="domicilioPerFisica"
																				property="domicilio.numeroInt">
																			, No. Int. <bean:write name="domicilioPerFisica"
																					property="domicilio.numeroInt" />
																			</logic:notEmpty>
																			,&nbsp; Col.
																			<logic:notEmpty name="domicilioPerFisica"
																				property="cp">
																				<bean:write name="domicilioPerFisica"
																					property="cp.asenta" ignore="true" />
																			</logic:notEmpty>
																			<logic:equal name="domicilioPerFisica"
																				property="domicilio.catEstados.cveEstado" value="9">
																				, Del.
																			</logic:equal>
																			<logic:notEqual name="domicilioPerFisica"
																				property="domicilio.catEstados.cveEstado" value="9">
																				, Mpio.
																			</logic:notEqual>
																			<bean:write name="domicilioPerFisica"
																				property="domicilio.catCiudades.descripcion" />
																			&cedil;&nbsp;Edo.
																			<bean:write name="domicilioPerFisica"
																				property="domicilio.catEstados.descripcion" />
																			&cedil;&nbsp;CP
																			<bean:write name="domicilioPerFisica"
																				property="domicilio.cp" />
																		</td>
																	</tr>
																</table>
																<logic:equal value="S" name="domicilioPerFisica"
																	property="tipoDomicilio">
																	<table width="100%" border="0" cellpadding="0"
																		cellspacing="0">
																		<tr>
																			<td class="datos3" width="10%">
																				Antiguedad Anios
																				:
																			</td>
																			<td class="input-upper" width="10%">
																				<bean:write name="domicilioPerFisica"
																					property="domicilio.aniosResidencia" />
																			</td>
																			<td class="datos3" width="10%">
																				Antiguedad Meses
																				:
																			</td>
																			<td class="input-upper" width="10%">
																				<bean:write name="domicilioPerFisica"
																					property="domicilio.mesesResidencia" />
																			</td>
																			
																			
																			<td width="5%"></td>
																			<td class="datos3" width="15%">
																				<bean:message key="label.tipo.vivienda" />
																				:
																			</td>
																			<td class="input-upper" width="55%">
																				<bean:write name="autorizacionesHomeForm"
																					property="personaFisica.prospectoFisicoBean.pFisica.catSituacionVivienda.descripcion" />
																			</td>
																		</tr>
																	</table>
																</logic:equal>
															</fieldset>
														</logic:iterate>
													</logic:present>
												</td>
											</tr>


											<tr>
												<td width="10px"></td>
												<td>
													<fieldset
														style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
														<legend style="color: #383838">
															<bean:message key="label.patrimonio" />
														</legend>
														<table border="0" width="100%">
															<tr>
																<td class="input-upper" width="80%">
																	<logic:greaterThan value="0"
																		name="autorizacionesHomeForm"
																		property="personaFisica.infEconomicaFisica.patrimonio">
																		<bean:write name="autorizacionesHomeForm"
																			property="personaFisica.infEconomicaFisica.patrimonio"
																			format="$ #,##0.00" />&nbsp;
																		<bean:write name="autorizacionesHomeForm"
																			property="personaFisica.infEconomicaFisica.patrimonioConcepto" />
																	</logic:greaterThan>
																	<logic:lessEqual value="0"
																		name="autorizacionesHomeForm"
																		property="personaFisica.infEconomicaFisica.patrimonio">
																		No existen datos de patrimonio.
																	</logic:lessEqual>

																</td>
																<td class="datos3" width="60px">
																	<bean:message key="vehiculo.title" />
																	:
																</td>
																<td class="input-upper" width="20%">
																	<logic:present name="autorizacionesHomeForm"
																		property="personaFisica.infEconomicaFisica.vehiculoSn">
																		<logic:equal value="S" name="autorizacionesHomeForm"
																			property="personaFisica.infEconomicaFisica.vehiculoSn">
																			<bean:write name="autorizacionesHomeForm"
																				property="personaFisica.infEconomicaFisica.vehiculoModelo" />
																		</logic:equal>
																		<logic:equal value="N" name="autorizacionesHomeForm"
																			property="personaFisica.infEconomicaFisica.vehiculoSn">
																			N
																		</logic:equal>
																	</logic:present>
																</td>
															</tr>
														</table>
													</fieldset>
												</td>
											</tr>
											
											<tr>
												<td width="10px"></td>
												<logic:present name="autorizacionesHomeForm"
																		property="personaFisica.infEconomicaFisica.idOrigenRecursos">
													<td>
													<fieldset
														style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
														<legend style="color: #383838">
															Origen de los recursos
														</legend>
														<table border="0" width="100%">
															<tr>
																<td class="input-upper" width="35%"> 
																		<bean:write name="autorizacionesHomeForm"
																				property="personaFisica.infEconomicaFisica.descripcionOrigenRecursos" />
																</td>
																<td class="input-upper" width="65%">																		
																	<bean:write name="autorizacionesHomeForm"
																		property="personaFisica.infEconomicaFisica.detalleOrigenOtros" />

																</td>
															</tr>
														</table>
													</fieldset>
												</td>					
												</logic:present>
												<logic:notPresent name="autorizacionesHomeForm"
																		property="personaFisica.infEconomicaFisica.idOrigenRecursos">
													<td>	
														&nbsp;
														<table border="0" width="100%">
															<tr>
																<td class="input-upper" width="35%"> 
																	&nbsp;				
																</td>
																<td class="input-upper" width="65%">																		
																	&nbsp;
																</td>
															</tr>
														</table>
													</td>																		
												</logic:notPresent>

											</tr>
											
										</table>
									</td>
								</tr>
			
			
			<tr>
											<td>
											<table>
											
											
											<tr>
											<td>
											<table>
											
												
											<tr>
												<td>
												- Tipo Identificación:
											      <html:select name="autorizacionesHomeForm" property="comboDocumentos" styleId="comboDocumentos">
										            <html:option value="0">&nbsp;</html:option>
										            <html:optionsCollection name="autorizacionesHomeForm" property="listaDocumentos" label="descripcion" value="clave"/>
										          </html:select>
										        <br>
										        </td>
											
											</tr>									
											<tr>
												<logic:equal name="autorizacionesHomeForm" property="banderaColorCoincidenciasIdenti" value="true">	
													<td>
											         - Numero Identificacion Concidente: 
											         <html:text name="autorizacionesHomeForm" property="numeroIdentificacionF" styleId="numeroIdentificacionF" maxlength="20" size="20" onkeypress="keyPressStr2(1);"/>
											        </td>	
										        </logic:equal>
										        <logic:equal name="autorizacionesHomeForm" property="banderaColorCoincidenciasIdenti" value="false">	
													<td>
											         - Numero Identificacion: 
											         <html:text name="autorizacionesHomeForm" property="numeroIdentificacionF" styleId="numeroIdentificacionF" maxlength="20" size="20" onkeypress="keyPressStr2(1);"/>
											        </td>	
												</logic:equal>
											</tr>
											<tr>
												<td>
										        	<html:button property="consultar" value="Buscar" styleClass="boton"  onclick="jsConsultarDato();"/>
										        </td>
											</tr>											
											<tr>
										        <td>
										        	<html:button property="consultar" value="Guardar" styleClass="boton"  onclick="jsGuardarDato();"/>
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
						<td width="2%"></td>
						<td width="49%" valign="top">
							<table border="0" width="100%" cellpadding="0" cellspacing="0">
								<tr>
									<th class="SubTit">
										<bean:message key="empleos.title" />
									</th>
								</tr>
								<tr>
									<td>
										<table>
											<tr>
												<td>
													&nbsp;&nbsp;&nbsp;&nbsp;
												</td>
												<td class="datos3" width="10%">
													<bean:message key="label.profesion" />
													:::
												</td>
												<td class="input-upper" width="40%">
													<bean:write name="autorizacionesHomeForm"
														property="personaFisica.prospectoFisicoBean.pFisica.catProfesiones.descripcion" />
												</td>
												<td class="datos3" width="11%">
													Inicio Laboral :
												</td>
												<td class="input-upper" width="39%">
													<bean:write name="autorizacionesHomeForm"
														property="personaFisica.prospectoFisicoBean.pFisica.inicioLaboral"
														formatKey="formato.fechas" />
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr>
									<td>
										<logic:iterate name="autorizacionesHomeForm"
											property="personaFisica.empleos" id="empleoMap">
											<nested:equal name="empleoMap"
												property="value.PEmp.statusActivo" value="S">
												<fieldset
													style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
													<legend>
														Empleo Actual
													</legend>
													<table border="0" width="100%">
														<tr>
															<td width="10px"></td>
															<td>
																<table border="0" width="100%">
																	<tr>
																		<td class="datos3" width="10%">
																			Puesto
																			:
																		</td>
																		<td class="input-upper" width="40%">
																			<bean:write name="empleoMap"
																				property="value.empleo.puesto" />
																		</td>
																		<td class="datos3" width="10%">
																			Antiguedad
																			:
																		</td>
																		<td class="input-upper" width="40%">
																			<bean:write name="autorizacionesHomeForm"
																				property="personaFisica.prospectoFisicoBean.pFisica.contratoActual"
																				formatKey="formato.fechas" />
																			(
																			<bean:write name="empleoMap"
																				property="value.empleo.aniosLaborados" />
																			&nbsp;Años
																			<bean:write name="empleoMap"
																				property="value.empleo.mesesLaborados" />
																			&nbsp;Meses
																			)
																		</td>
																	</tr>
																	<tr>
																		<td class="datos3" width="10%">
																			Contrato
																			:
																		</td>
																		<td class="input-upper" width="40%">
																			<logic:present name="empleoMap"
																				property="value.empleo.catTiposContrato">
																				<bean:write name="empleoMap"
																					property="value.empleo.catTiposContrato.descripcion" />
																			</logic:present>
																		</td>
																		<td class="datos3" width="10%">
																			Giro
																			:
																		</td>
																		<td class="input-upper" width="40%">
																			<logic:present name="empleoMap"
																				property="value.empleo.catActividades">
																				<bean:write name="empleoMap"
																					property="value.empleo.catActividades.descripcion" />
																			</logic:present>
																		</td>
																	</tr>
																	<tr>
																		<td class="datos3" width="10%">
																			Empresa
																			:
																		</td>
																		<td class="input-upper" width="40%">
																			<bean:write name="empleoMap"
																				property="value.empleo.nombre" />
																		</td>
																		<td class="datos3" width="10%">
																			Actividad
																			:
																		</td>
																		<td class="input-upper" width="40%">
																			<bean:write name="empleoMap"
																				property="value.empleo.giro" />
																		</td>
																	</tr>
																	<tr>
																		<td class="datos3" width="10%">
																			Correo
																			:
																		</td>
																		<td class="input-upper" width="40%">
																			<bean:write name="empleoMap"
																				property="value.empleo.email" />

																		</td>

																		<td class="datos3" width="10%">
																			Pagina Web
																			:
																		</td>
																		<td class="input-upper" width="40%">
																			<bean:write name="empleoMap"
																				property="value.empleo.paginaWeb" />
																		</td>
																	</tr>
																	<tr>
																		<td class="datos3" width="10%">
																			Telefonos
																			:
																		</td>
																		<td class="input-upper" width="40%" colspan="3">
																			<table>
																				<tr>
																					<td>
																						<logic:iterate name="empleoMap"
																							property="value.tels" id="telefonosOfi">
																						(<bean:write name="telefonosOfi" property="lada" />)
																						<bean:write name="telefonosOfi"
																								property="telefono" />&nbsp;
																						<bean:write name="telefonosOfi"
																								property="extension" />&nbsp;
																						<logic:present name="telefonosOfi"
																								property="catTipoTelefonos">
																						- <bean:write name="telefonosOfi"
																									property="catTipoTelefonos.descripcion" />
																							</logic:present>
																						</logic:iterate>
																					</td>
																				</tr>
																			</table>
																		</td>
																	</tr>
																	<tr>
																		<td class="datos3" width="10%">
																			Domicilios
																			:
																		</td>
																		<td colspan="3" class="input-upper" width="80%">
																			<logic:iterate name="empleoMap" property="value.doms"
																				id="domicilios">
																				<logic:notEmpty name="domicilios"
																					property="domicilio.catTiposCalle">
																					<bean:write name="domicilios"
																						property="domicilio.catTiposCalle.descripcion" />
																				</logic:notEmpty>
																				<bean:write name="domicilios"
																					property="domicilio.calle" />
																			&nbsp;
																			No. Ext. <bean:write name="domicilios"
																					property="domicilio.numeroExt" />
																				<logic:notEmpty name="domicilios"
																					property="domicilio.numeroInt">
																			, No. Int. <bean:write name="domicilios"
																						property="domicilio.numeroInt" />
																				</logic:notEmpty>
																			,&nbsp; Col.
																			<logic:notEmpty name="domicilios"
																				property="cp">
																				<bean:write name="domicilios" property="cp.asenta" ignore="true"/>
																			</logic:notEmpty>
																				<logic:equal name="domicilios"
																					property="domicilio.catEstados.cveEstado" value="9">
																				, Del.
																			</logic:equal>
																				<logic:notEqual name="domicilios"
																					property="domicilio.catEstados.cveEstado" value="9">
																				, Mpio.
																			</logic:notEqual>
																				<bean:write name="domicilios"
																					property="domicilio.catCiudades.descripcion" />
																			,&nbsp; Edo.
																			<bean:write name="domicilios"
																					property="domicilio.catEstados.descripcion" />
																			,&nbsp; CP
																			<bean:write name="domicilios" property="domicilio.cp" />
																			</logic:iterate>
																		</td>
																	</tr>
																</table>
															</td>
														</tr>
													</table>
												</fieldset>
											</nested:equal>
											<nested:equal name="empleoMap"
												property="value.PEmp.statusActivo" value="N">
												<fieldset
													style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
													<legend>
														Empleo Anterior
													</legend>
													<table width="100%" border="0">
														<tr>
															<td width="10px"></td>
															<td>
																<table width="100%" border="0">
																	<tr>
																		<td class="datos3" width="10%">
																			<bean:message key="empleos.place" />
																			:
																		</td>
																		<td class="input-upper" width="40%">
																			<bean:write name="empleoMap"
																				property="value.empleo.puesto" />
																		</td>
																		<td class="datos3" width="15%">
																			Años Laborados:
																		</td>
																		<td class="input-upper" width="35%">
																			<bean:write name="empleoMap"
																				property="value.empleo.aniosLaborados" />
																		</td>
																	</tr>
																	<tr>
																		<td class="datos3" width="10%">
																			<bean:message key="empleos.empresa" />
																			:
																		</td>
																		<td class="input-upper" width="40%">
																			<bean:write name="empleoMap"
																				property="value.empleo.nombre" />
																		</td>
																		<td class="datos3" width="10%">
																			<bean:message key="ConsultaD.tels" />
																			:
																		</td>
																		<td class="input-upper" width="40%">
																			<table>
																				<tr>
																					<td>
																						<logic:iterate name="empleoMap"
																							property="value.tels" id="telefonosOfi">
																							(<bean:write name="telefonosOfi" property="lada" />)
																							<bean:write name="telefonosOfi"
																								property="telefono" />&nbsp;
																							<bean:write name="telefonosOfi"
																								property="extension" />&nbsp;
																							<logic:present name="telefonosOfi"
																								property="catTipoTelefonos">
																							- <bean:write name="telefonosOfi"
																									property="catTipoTelefonos.descripcion" />
																							</logic:present>
																						</logic:iterate>
																					</td>
																				</tr>
																			</table>
																		</td>
																	</tr>
																	<tr>
																		<td class="datos3" width="10%">
																			<bean:message key="Actualiza.domicilio" />
																			:
																		</td>
																		<td colspan="3" class="input-upper" width="80%">
																			<logic:iterate name="empleoMap" property="value.doms"
																				id="domicilios">
																				<logic:notEmpty name="domicilios"
																					property="domicilio.catTiposCalle">
																					<bean:write name="domicilios"
																						property="domicilio.catTiposCalle.descripcion" />
																				</logic:notEmpty>
																				<bean:write name="domicilios"
																					property="domicilio.calle" />
																				&nbsp;
																				No. Ext. <bean:write name="domicilios"
																					property="domicilio.numeroExt" />
																				<logic:notEmpty name="domicilios"
																					property="domicilio.numeroInt">
																				, No. Int. <bean:write name="domicilios"
																						property="domicilio.numeroInt" />
																				</logic:notEmpty>
																				,&nbsp; Col.
																				<logic:notEmpty name="domicilios" property="cp">
																					<bean:write name="domicilios" property="cp.asenta" ignore="true" />
																				</logic:notEmpty>
																				<logic:equal name="domicilios"
																					property="domicilio.catEstados.cveEstado" value="9">
																					, Del.
																				</logic:equal>
																				<logic:notEqual name="domicilios"
																					property="domicilio.catEstados.cveEstado" value="9">
																					, Mpio.
																				</logic:notEqual>
																				<bean:write name="domicilios"
																					property="domicilio.catCiudades.descripcion" />
																				,&nbsp;Edo.
																				<bean:write name="domicilios"
																					property="domicilio.catEstados.descripcion" />
																				,&nbsp; CP
																				<bean:write name="domicilios"
																					property="domicilio.cp" />
																			</logic:iterate>
																		</td>
																	</tr>
																</table>
															</td>
														</tr>
													</table>
												</fieldset>
											</nested:equal>
										</logic:iterate>
									</td>
								</tr>

								<tr>
									<td>
										<table border="0" width="100%">
											<tr>
												<td width="10px"></td>
												<td>
													<table width="100%" border="0">
														
														

														
														<tr>
															<td valign="top" width="49%">
																<fieldset
																	style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
																	<legend>
																		<bean:message
																			key="autorizaciones.solicitudes.ingresos" />
																	</legend>
																	
							<logic:notEqual value="AVAL" name="autorizacionesHomeForm" property="solicitante.id.tipoSolicitante">								
									   Brutos_______<nested:text name="autorizacionesHomeForm" property="brutosTxt" styleId="brutosTxt" styleClass="input-upper" size="10" maxlength="80"  onkeypress="return KeyPressNum2(10,2,this)"
				                            onfocus="this.value=strQuitaComas(this.value)"  onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" />
									   <BR/><BR/>
									   Neto_________<nested:text name="autorizacionesHomeForm" property="netoTxt" styleId="netoTxt" styleClass="input-upper" size="10" maxlength="80" onkeypress="return KeyPressNum2(10,2,this)"
				                            onfocus="this.value=strQuitaComas(this.value)"  onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" />
									   <BR/><BR/>
									   Variable______<nested:text name="autorizacionesHomeForm" property="variableTxt" styleId="variableTxt" styleClass="input-upper" size="10" maxlength="80" onkeypress="return KeyPressNum2(10,2,this)"
				                            onfocus="this.value=strQuitaComas(this.value)"  onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" />
									   <nested:text name="autorizacionesHomeForm" property="ingresoBienRaizOtroConceptoTxt" styleId="ingresoBienRaizOtroConceptoTxt" styleClass="input-upper" size="10" maxlength="80" onkeypress="keyPressStr2(1);" />
									   <BR/><BR/>
									   Otros Ingresos_<nested:text name="autorizacionesHomeForm" property="otrosIngresosTxt" styleId="otrosIngresosTxt" styleClass="input-upper" size="10" maxlength="80" onkeypress="return KeyPressNum2(10,2,this)"
				                            onfocus="this.value=strQuitaComas(this.value)"  onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" />
									   <nested:text name="autorizacionesHomeForm" property="ingresoOtroConceptoTxt" styleId="ingresoOtroConceptoTxt" styleClass="input-upper" size="10" maxlength="80" onkeypress="keyPressStr2(1);" />
									   <BR/><BR/>
						   </logic:notEqual>					
															<html:button property="btnSearch" value="aceptar" styleClass="boton"  onclick="jsIngresosBrutos();"/>
													    
																	
																	
																	<logic:notEqual value="AVAL" name="autorizacionesHomeForm" property="solicitante.id.tipoSolicitante">
																		<logic:greaterThan value="0" name="autorizacionesHomeForm"
																						property="personaFisica.infEconomicaFisica.ingresoBruto">
																			
																			
																			<table border="0" width="100%">

																				<tr>
																					<td width="30%" class="datos3c" > 
																					<bean:message key="label.brutos" />
																				:
																					</td>
																					<td class="input-upperc">
																						<bean:write name="autorizacionesHomeForm"
																							property="personaFisica.infEconomicaFisica.ingresoBruto"
																							format="$ #,##0.00" />
																					</td>
																				</tr>
																			</table>				
																		</logic:greaterThan>
																	</logic:notEqual>
																	
																	<table border="0" width="100%">
																		<tr>
																			<td width="30%" class="datos3c">
																				<bean:message key="label.fijos" />
																				:
																			</td>
																			<td class="input-upperc">
																				<logic:notEmpty name="autorizacionesHomeForm"
																					property="personaFisica.infEconomicaFisica">
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.infEconomicaFisica.ingresoFijo"
																						format="$ #,##0.00" />
																				</logic:notEmpty>
																			</td>
																		</tr>

																		<tr>
																			<td width="30%" class="datos3c">
																				<logic:greaterThan value="0"
																					name="autorizacionesHomeForm"
																					property="personaFisica.infEconomicaFisica.ingresoBienRaiz">
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.infEconomicaFisica.ingresoBienRaizConcepto" />:
																				</logic:greaterThan>
																			</td>
																			<td  class="input-upperc">
																				<bean:write name="autorizacionesHomeForm"
																					property="personaFisica.infEconomicaFisica.ingresoBienRaiz"
																					format="$ #,##0.00" />
																			</td>
																		</tr>
																		<logic:greaterThan value="0"
																			name="autorizacionesHomeForm"
																			property="personaFisica.infEconomicaFisica.otroIngreso">
																			<tr>
																				<td width="30%" class="datos3c">
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.infEconomicaFisica.ingresoOtroConcepto" />
																					&nbsp;
																				</td>
																				<td class="input-upperc">
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.infEconomicaFisica.otroIngreso"
																						format="$ #,##0.00" />
																				</td>
																			</tr>
																		</logic:greaterThan>
																	</table>
																</fieldset>
															</td>
															<td width="1%"></td>
															<td valign="top" width="49%">
																<fieldset
																	style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
																	<legend>
																		<bean:message key="autorizaciones.solicitudes.egresos" />
																	</legend>
																	<table border="0" width="100%">
																		<tr>
																			<td class="datos3c">
																				<bean:message key="label.fijos" />
																				:
																			</td>
																			<td class="input-upperc">
																				<bean:write name="autorizacionesHomeForm"
																					property="personaFisica.infEconomicaFisica.egresoFijo"
																					format="$ #,##0.00" />
																			</td>
																		</tr>
																		<tr>
																			<td class="datos3c">
																				<bean:message
																					key="autorizaciones.solicitudes.renta.hipoteca" />
																				:
																			</td>
																			<td class="input-upperc">
																				<bean:write name="autorizacionesHomeForm"
																					property="personaFisica.infEconomicaFisica.egresoBienRaiz"
																					format="$ #,##0.00" />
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
								</tr>
							</table>
						</td>
					</tr>

					<tr>
						<td height="5px" colspan="3" />
					</tr>

					<logic:notEqual value="AVAL" name="autorizacionesHomeForm" property="solicitante.id.tipoSolicitante">
						<tr>
							<td colspan="3" valign="top" width="100%">
								<table width="100%" border="0" cellspacing="0" cellpadding="0">
									<tr>
										<td class="SubTit">
											<bean:message key="persona.referencias.personales" />
										</td>
									</tr>
									<tr>
										<td>
											<table width="100%" border="0">
												<tr>
													<td width="10px"></td>
													<td align="center">
														<display:table uid="refPersona" id="refPersonales"
															name="autorizacionesHomeForm.personaFisica.referenciasPersonales"
															class="EstiloFM" class="EstiloFM" style="Width: 100%;"
															requestURI="/solicitantes.do">

															<display:column title="Nombre" headerClass="hd11"
																style="Width:20%; text-align: left;">
																<nested:write name="refPersonales"
																	property="refPersonal.nombre" />&nbsp;<nested:write
																	name="refPersonales" property="refPersonal.paterno" />&nbsp;
																		<nested:write name="refPersonales"
																	property="refPersonal.materno" />
															</display:column>

															<display:column title="Parentesco" headerClass="hd11"
																style="Width:10%; text-align: center;">
																<nested:write name="refPersonales"
																	property="refPersonal.catParentescos.descripcion" />
															</display:column>

															<display:column title="Direccion" headerClass="hd11"
																style="Width:30%; text-align: center;">
																<logic:present name="refPersonales"
																	property="domicilio.catEstados">
																	<logic:notEmpty name="refPersonales"
																		property="domicilio.catTiposCalle">
																		<bean:write name="refPersonales"
																			property="domicilio.catTiposCalle.descripcion" />
																	</logic:notEmpty>
																	<bean:write name="refPersonales"
																		property="domicilio.calle" />
																&nbsp;
																No. Ext. <bean:write name="refPersonales"
																		property="domicilio.numeroExt" />
																	<logic:notEmpty name="refPersonales"
																		property="domicilio.numeroInt">
																, No. Int. <bean:write name="refPersonales"
																			property="domicilio.numeroInt" />
																	</logic:notEmpty>
																,&nbsp; Col.
																<logic:notEmpty name="refPersonales" property="cp">
																	<bean:write name="refPersonales" property="cp.asenta" ignore="true"/>
																</logic:notEmpty>
																	<logic:equal name="refPersonales"
																		property="domicilio.catEstados.cveEstado" value="9">
																	, Del.
																</logic:equal>
																	<logic:notEqual name="refPersonales"
																		property="domicilio.catEstados.cveEstado" value="9">
																	, Mpio.
																</logic:notEqual>
																	<bean:write name="refPersonales"
																		property="domicilio.catCiudades.descripcion" />
																,&nbsp; Edo.
																<bean:write name="refPersonales"
																		property="domicilio.catEstados.descripcion" />
																,&nbsp; CP
																<bean:write name="refPersonales" property="domicilio.cp" />
																</logic:present>
															</display:column>

															<display:column title="Telefono" headerClass="hd11"
																style="Width:20%; text-align: right;">
																<nested:write name="refPersonales"
																	property="telefono.catTipoTelefonos.descripcion" />&nbsp;
																	    (<nested:write name="refPersonales"
																	property="telefono.lada" />)&nbsp;
																	    <nested:write name="refPersonales"
																	property="telefono.telefono" />&nbsp;
																	    Ext. <nested:write name="refPersonales"
																	property="telefono.extension" />
															</display:column>

															<display:column title="Tiempo de Conocerlo"
																headerClass="hd11"
																style="Width:20%; text-align: center;">
																<nested:write name="refPersonales"
																	property="refPersonal.aniosConocer" />&nbsp;Años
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
					</logic:notEqual>

					<tr>
						<td height="10px" colspan="3" />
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
									<td align="center">
										<table width="100%" border="0">
											<tr>
												<td width="100%" align="center">
													<table width="100%" border="0">
														<logic:present name="autorizacionesHomeForm"
															property="personaFisica.referenciasBancarias">
															<logic:iterate name="autorizacionesHomeForm"
																property="personaFisica.referenciasBancarias"
																id="refBancaria" indexId="indexRefBancarias">
																<tr>
																	<td width="100%" align="center">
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
																			<table border="0" width="100%">
																				<tr>
																					<td width="20%"></td>
																					<td class="hd11" align="center" width="26%">
																						<bean:message key="label.ultimo.mes" />
																					</td>
																					<td width="2%"></td>
																					<td class="hd11" align="center" width="26%">
																						<bean:message key="label.penultimo.mes" />
																					</td>
																					<td width="2%"></td>
																					<td class="hd11" align="center" width="26%">
																						<bean:message key="label.ante.penultimo" />
																					</td>
																				</tr>
																				<tr>
																					<td class="datos3">
																						<bean:message key="label.depositos" />
																					</td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria"
																							property="depositoUltMes"
																							format="$ #,##0.00" />
																					</td>
																					<td></td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria"
																							property="depositoPenMes"
																							format="$ #,##0.00" />
																					</td>
																					<td></td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria"
																							property="depositoAntMes"
																							format="$ #,##0.00" />
																					</td>
																				</tr>
																				<tr>
																					<td class="datos3">
																						<bean:message key="label.retiros" />
																					</td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria"
																							property="retiroUltMes"
																							format="$ #,##0.00" />
																					</td>
																					<td></td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria"
																							property="retiroPenMes"
																							format="$ #,##0.00" />
																					</td>
																					<td></td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria"
																							property="retiroAntMes"
																							format="$ #,##0.00" />
																					</td>
																				</tr>
																				<tr>
																					<td class="datos3">
																						<bean:message key="label.saldo.promedio" />
																					</td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria"
																							property="promedioUltMes"
																							format="$ #,##0.00" />
																					</td>
																					<td></td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria"
																							property="promedioPenMes"
																							format="$ #,##0.00" />
																					</td>
																					<td></td>
																					<td class="monedas" align="right" width="26%">
																						<bean:write name="refBancaria"
																							property="promedioAntMes"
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
		<td width="100%">
			<div id="conyugue">
				<logic:notEmpty name="autorizacionesHomeForm"
					property="personaFisica.conyugeBean">
					<table width="100%" cellpadding="0" cellspacing="0" border="0">
						<tr>
							<td width="100%" colspan="3">
								<table width="100%" cellpadding="0" cellspacing="0" border="0">
									<tr>
										<td width="100%" class="SubTit">
											<bean:message key="persona.datos.conyugue" />
										</td>
									</tr>
									<tr>
										<td>
											<table width="100%" border="0">
												<tr>
													<td width="10px"></td>
													<td>
														<table border="0" width="100%">
															<tr>
																<td>
																	<table>
																		<tr>
																			<td class="datos3">
																				<bean:message key="criterios.nombre" />
																				:
																			</td>
																			<td class="input-upper">
																				<logic:present name="autorizacionesHomeForm"
																					property="personaFisica.conyugeBean.fisicas">
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.conyugeBean.fisicas.paterno" />&nbsp;
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.conyugeBean.fisicas.materno" />&nbsp;
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.conyugeBean.fisicas.nombre" />
																				</logic:present>
																			</td>
																		</tr>
																		<tr>
																			<td class="datos3">
																				<bean:message key="ConsultaD.rfc" />
																				:
																			</td>
																			<td class="input-upper">
																				<logic:present name="autorizacionesHomeForm"
																					property="personaFisica.conyugeBean.fisicas">
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.conyugeBean.fisicas.rfc" />
																				</logic:present>
																			</td>
																		</tr>
																		<tr>
																			<td class="datos3">
																				<bean:message key="label.edad" />
																				:
																			</td>
																			<td class="input-upper">
																				<logic:present name="autorizacionesHomeForm"
																					property="personaFisica.conyugeBean.edadConyuge">
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.conyugeBean.edadConyuge" />
																				</logic:present>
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
								</table>
							</td>
						</tr>
						<tr>
							<td width="49%" valign="top">
								<table width="100%" cellpadding="0" cellspacing="0" border="0">
									<tr>
										<td width="100%" class="SubTit">
											<bean:message key="persona.infomacion.economica" />
										</td>
									</tr>
									<tr>
										<td>
											<table width="100%" border="0">
												<tr>
													<td width="10px"></td>
													<td>
														<fieldset
															style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
															<legend style="color: #383838">
																<bean:message key="autorizaciones.solicitudes.ingresos" />
															</legend>
															<logic:notEmpty name="autorizacionesHomeForm"
																property="personaFisica.conyugeBean.infEconomicaFisica">
																<table width="100%" border="0">
																	<tr>
																		<td width="30px"></td>
																		<td>
																			<table border="0">
																				<tr>
																					<td class="datos3" width="65px" align="right">
																						<bean:message key="label.fijos" />
																						:
																					</td>
																					<td class="input-upper">
																						<bean:write name="autorizacionesHomeForm"
																							property="personaFisica.conyugeBean.infEconomicaFisica.ingresoFijo"
																							format="$ #,##0.00" />
																					</td>
																				</tr>
																				<logic:greaterThan value="0"
																					name="autorizacionesHomeForm"
																					property="personaFisica.conyugeBean.infEconomicaFisica.ingresoBienRaiz">
																					<tr>
																						<td class="datos3" align="right">
																							<bean:write name="autorizacionesHomeForm"
																								property="personaFisica.conyugeBean.infEconomicaFisica.ingresoBienRaizConcepto" />
																						</td>
																						<td class="input-upper">
																							<bean:write name="autorizacionesHomeForm"
																								property="personaFisica.conyugeBean.infEconomicaFisica.ingresoBienRaiz"
																								format="$ #,##0.00" />
																						</td>
																					</tr>
																				</logic:greaterThan>
																				<logic:greaterThan value="0"
																					name="autorizacionesHomeForm"
																					property="personaFisica.conyugeBean.infEconomicaFisica.otroIngreso">
																					<tr>
																						<td class="datos3" align="right">
																							<bean:write name="autorizacionesHomeForm"
																								property="personaFisica.conyugeBean.infEconomicaFisica.ingresoOtroConcepto" />
																						</td>
																						<td class="input-upper">
																							<bean:write name="autorizacionesHomeForm"
																								property="personaFisica.conyugeBean.infEconomicaFisica.otroIngreso"
																								format="$ #,##0.00" />
																						</td>
																					</tr>
																				</logic:greaterThan>
																			</table>
																		</td>
																	</tr>
																</table>
															</logic:notEmpty>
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
								<table width="100%" cellpadding="0" cellspacing="0" border="0">
									<tr>
										<td class="SubTit">
											<bean:message key="empleos.title" />
										</td>
									</tr>
									<tr>
										<td>
											<table width="100%" border="0">
												<tr>
													<td width="10px"></td>
													<td>
														<table width="100%" cellpadding="0" cellspacing="0">
															<tr valign="top">
																<td width="49%">
																	<table width="100%" border="0">
																		<tr>
																			<td width="60px" class="datos3">
																				<bean:message key="label.profesion" />
																				:
																			</td>
																			<td class="input-upper">
																				<logic:present name="autorizacionesHomeForm"
																					property="personaFisica.conyugeBean.prospectosFisicos.catProfesiones.descripcion">
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.conyugeBean.prospectosFisicos.catProfesiones.descripcion" />
																				</logic:present>
																			</td>
																		</tr>
																		<tr>
																			<td class="datos3">
																				<bean:message key="empleos.empresa" />
																				:
																			</td>
																			<td class="input-upper">
																				<logic:present name="autorizacionesHomeForm"
																					property="personaFisica.conyugeBean.empleos.nombre">
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.conyugeBean.empleos.nombre" />
																				</logic:present>
																			</td>
																		</tr>
																		<tr>
																			<td class="datos3">
																				<bean:message key="empleos.giro" />
																				:
																			</td>
																			<td class="input-upper">
																				<logic:present name="autorizacionesHomeForm"
																					property="personaFisica.conyugeBean.empleos.catActividades.descripcion">
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.conyugeBean.empleos.catActividades.descripcion" />
																				</logic:present>
																			</td>
																		</tr>
																		<tr>
																			<td class="datos3">
																				<bean:message key="empleos.actividad.laboral" />
																				:
																			</td>
																			<td class="input-upper">
																				<logic:present name="autorizacionesHomeForm"
																					property="personaFisica.conyugeBean.empleos.giro">
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.conyugeBean.empleos.giro" />
																				</logic:present>
																			</td>
																		</tr>
																	</table>
																</td>

																<td width="2%"></td>

																<td width="49%">
																	<table width="100%" border="0">
																		<tr>
																			<td width="60px" class="datos3">
																				<bean:message key="empleos.place" />
																				:
																			</td>
																			<td class="input-upper">
																				<logic:present name="autorizacionesHomeForm"
																					property="personaFisica.conyugeBean.empleos.puesto">
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.conyugeBean.empleos.puesto" />
																				</logic:present>
																			</td>
																		</tr>
																		<tr>
																			<td class="datos3">
																				<bean:message key="comision.contrato" />
																			</td>
																			<td class="input-upper">
																				<logic:present name="autorizacionesHomeForm"
																					property="personaFisica.conyugeBean.prospectosFisicos.contratoActual">
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.conyugeBean.prospectosFisicos.contratoActual"
																						formatKey="formato.fechas" />
																				</logic:present>
																			</td>
																		</tr>
																		<tr>
																			<td class="datos3">
																				<bean:message key="empleos.antiguedad.empleos" />
																				:
																			</td>
																			<td class="input-upper">
																				<logic:present name="autorizacionesHomeForm"
																					property="personaFisica.conyugeBean.prospectosFisicos.inicioLaboral">
																					<bean:write name="autorizacionesHomeForm"
																						property="personaFisica.conyugeBean.prospectosFisicos.inicioLaboral"
																						formatKey="formato.fechas" />
																				</logic:present>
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
								</table>
							</td>
						</tr>
					</table>
				</logic:notEmpty>
			</div>
		</td>
	</tr>
</table>
<nested:hidden name="autorizacionesHomeForm" property="solicitante.id.rfc" styleId="solicitante.id.rfc"/>
<nested:hidden name="autorizacionesHomeForm" property="solicitante.id.tipoSolicitante" styleId="solicitante.id.tipoSolicitante"/>
<nested:hidden name="autorizacionesHomeForm" property="solicitante.tipoPersona" styleId="solicitante.tipoPersona"/>
<nested:hidden name="autorizacionesHomeForm" property="solicitante.idPersona" styleId="solicitante.idPersona"/>
<nested:hidden name="autorizacionesHomeForm" property="idProsOper" styleId="idProsOper"/>
<nested:hidden name="autorizacionesHomeForm" property="banderaColorCoincidenciasIdenti" styleId="banderaColorCoincidenciasIdenti"/>


