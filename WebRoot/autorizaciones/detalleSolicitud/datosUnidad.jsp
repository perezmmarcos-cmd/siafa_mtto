<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="boton"%>

<script language="javascript">
	
	var windPagos;

	function pagosExtraordinarios(){
		var idSolicitud = document.getElementById("solicitud.cliente.idProsOper").value;
		var uri='detallePagosExtraordinarios.do?idSolicitud=' + idSolicitud;
		linkTree2(uri);
		windPagos.show().focus();
	}
	
	function ventanaPagos(url){
    	return new Ext.Window({
                 applyTo     : 'ventana',
                layout      : 'fit',
                width       : 480,
                autoScroll	: true,
                closable: false,
                closeAction: 'hide',                
                height      : 280,                             	
                 y			: 285,              
                modal		: true,             
                draggable	: true,
                expandOnShow  : true ,              
           		html: '<iFrame src="'+url+'" name="treeWind" id="treeWind"   style="width: 100%; height: 100%;" frameborder="0"></iFrame>' ,  
                buttons: [{
                    text     : 'Cerrar',
                   handler  : function(){
                        windPagos.hide();
                    }
                }]  
            });
    }
	
	function jsAlfaNum()
	{
		if ((event.keyCode > 32 && event.keyCode < 48) || (event.keyCode > 57 && event.keyCode < 65) || 
			(event.keyCode > 90 && event.keyCode < 97))  
		{
			event.keyCode = 0;
			return;
		}
		if(event.keyCode > 96)
		{
			event.keyCode = event.keyCode - 32;
		}
	}
	
	function linkTree2(uri){
		if(!windPagos){
			windPagos=ventanaPagos(uri);
		}
		else if(windPagos){
			var iframe = Ext.get('treeWind');
            iframe.dom.src =uri;
		}
	}
	
	function cargar(){}
	
	function guardarNci(){
		document.getElementById("op").value="guardar";
		document.forms[0].submit();
	}
	
	function jsConsultarAe(){
		window.open("<%=request.getContextPath()%>/ActividadEmpresarialAutorizaAction.do?idProsOper="+document.getElementById("solicitud.cliente.idProsOper").value,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
	}
	
	function jsVistoBuenoSubprime(){
		if(!confirm("Desea otorgar visto bueno por nivel facultado ? ")){
			return;
		}
		document.getElementById("solicitud.cliente.idProsOper").value;
		document.getElementById("op").value="vistoBuenoSubprime";
		mostrarMascara();
		document.forms[0].submit();
	}
	
	function jsPlanSubprime(){
		
		window.open("<%=request.getContextPath()%>/SeleccionPlanesSubprimeAction.do?op=init&idProsOper="+document.getElementById("solicitud.cliente.idProsOper").value,"", "width=700,height=500,scrollbars=YES,modal=yes");
		
	}
	
	function jsIncompleto(){
		
		window.open("<%=request.getContextPath()%>/EstatusIncompletoAction.do?op=init&idProsOper="+document.getElementById("solicitud.cliente.idProsOper").value,"", "width=800,height=400,scrollbars=YES,modal=yes");
		
	}
	
	function jsFirmasFacultadas(){
		if(!confirm("Desea aplicar firma facultada ? ")){
			return;
		}
		document.getElementById("solicitud.cliente.idProsOper").value;
		document.getElementById("op").value="firmaFacultada";
		mostrarMascara();
		document.forms[0].submit();
	}
	
	
</script>
<br/>

<table align="left" width="100%">
	<tr>
		<td width="100%">
			<div id="ventana" style="visibility: false;"></div>
			<table width="100%" cellpadding="0" cellspacing="0" border="0">
				<tr>
					<td width="49%" valign="top">
						<table width="100%" border="0" cellpadding="0" cellspacing="0">
							<tr>
								<td align="left" class="SubTit">
									<bean:message key="autorizaciones.provedor" />(<bean:message key="autorizaciones.agencia" />)
								</td>
							</tr>
							<tr>
								<td>
									<table width="100%" border="0">
										<tr>
											<td width="10px"></td>
											<td align="left">
												<table width="100%" border="0" align="left">
													<tr>
														<td class="input-upper" colspan="2">
															<logic:notEmpty name="autorizacionesHomeForm" property="proveedor.catProveedores">
																<bean:write name="autorizacionesHomeForm" property="proveedor.catProveedores.nombre" />
															</logic:notEmpty>
														</td>
													</tr>
													<tr>
														<td class="datos3" width="50px" align="left">
															<bean:message key="autorizaciones.vendedor" />:
														</td>
														<td width="100%" class="input-upper" align="left">
															<logic:notEmpty name="autorizacionesHomeForm" property="cotizacion">
																<bean:write name="autorizacionesHomeForm" property="cotizacion.vendedor" />
															</logic:notEmpty>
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
									Domiciliación
								</th>
							</tr>
							<tr>
								<td>
									<table border="0" width="100%">
										<tr>
											<td width="10px"></td>
											<td>
												<table width="100%" border="0">
													<logic:notEqual name="autorizacionesHomeForm" property="cotizacion.domiciliado"
														value="N">
														<tr>
															<td class="datos3">
																<bean:message
																	key="autorizaciones.domiciliacion" />
															</td>
															<td class="datos3">
																<bean:message key="catcomisionistas.bancos" />
															</td>
															<td class="datos3">
																<bean:message
																	key="catcomisionistas.tipoCuenta" />
															</td>
															<td class="datos3">
																<bean:message key="ConsultaD.cuenta" />
															</td>
														</tr>
														<tr>
															<td class="input-upper">
																<bean:write name="autorizacionesHomeForm" property="cotizacion.domiciliado" />
															</td>
															<td class="input-upper">
																<logic:notEmpty name="autorizacionesHomeForm" property="cotizacion.catBancos">
																	<bean:write name="autorizacionesHomeForm" property="cotizacion.catBancos.descripcion" />
																</logic:notEmpty>
															</td>
															<td class="input-upper">
																<logic:present name="autorizacionesHomeForm"
																	property="cotizacion.catTiposCuenta">
																	<bean:write name="autorizacionesHomeForm"
																		property="cotizacion.catTiposCuenta.descripcion" />
																</logic:present>
															</td>
															<td class="input-upper">
																<bean:write name="autorizacionesHomeForm"
																	property="cotizacion.numCuenta" />
															</td>
														</tr>
													</logic:notEqual>
													<logic:equal name="autorizacionesHomeForm"
														property="cotizacion.domiciliado"
														value="N">
														<tr>
															<td class="input-upper">
																Referenciado
															</td>
														</tr>
													</logic:equal>													
												</table>
											</td>
										</tr>
									</table>
								</td>
							</tr>
						</table>
					</td>
				</tr>
		
				
				<tr><td colspan="3" height="10px"></td></tr>
			
				<tr>
					<td width="49%" valign="top">
						<table width="100%" border="0" cellpadding="0" cellspacing="0">
							<tr>
								<td align="left" class="SubTit">
									<bean:message key="vehiculo.title" />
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
														<td class="input-upper" colspan=2>
															<logic:notEmpty name="autorizacionesHomeForm"
																	property="vehiculo.catTipoVehiculo">
																<bean:write name="autorizacionesHomeForm"
																	property="vehiculo.catTipoVehiculo.descripcion" />
																&nbsp;-&nbsp;
															</logic:notEmpty>
															<logic:notEmpty name="autorizacionesHomeForm"
																property="vehiculo.catModelos">
																<bean:write name="autorizacionesHomeForm"
																	property="vehiculo.catModelos.id.catMarcas.descripcion" />
															,&nbsp;
															<bean:write name="autorizacionesHomeForm"
																property="vehiculo.catModelos.descripcion" />
															,&nbsp;
															<bean:write name="autorizacionesHomeForm"
																property="vehiculo.catModelos.id.anio" />
															</logic:notEmpty>		
															&nbsp;-&nbsp;
															<logic:equal value="S" name="autorizacionesHomeForm"
																property="vehiculo.usado">
																		   		USADO
																		   </logic:equal>
															<logic:equal value="N" name="autorizacionesHomeForm"
																property="vehiculo.usado">
																		   		NUEVO
																		   </logic:equal>
														</td>
													</tr>
													<tr>
														<td class="datos3" width="100px">
															<bean:message key="simuladorP.importe" />:
														</td>
														<td class="input-upper" width="100%">
															<bean:write name="autorizacionesHomeForm" property="cotizacion.valorVehiculo" format="$ #,##0.00" />
														</td>
					
													</tr>
													<tr>
														<td class="datos3" width="100px">
															<bean:message key="catalog.tarifas.enganche" />:
														</td>
														<td class="input-upper" width="100%">
															<bean:write name="autorizacionesHomeForm" property="cotizacion.enganche" format="$ #,##0.00" />
															(<bean:write name="autorizacionesHomeForm" property="porcentajeEnganche" format="#0.0" />%)
														</td>
					
													</tr>
													<tr>
														<td class="datos3" width="100px">
															<bean:message key="cattarifas.nombre" />:
														</td>
														<td class="input-upper" width="100%">
															<logic:present name="autorizacionesHomeForm"
																property="cotizacion.condicionesTarifa.catTarifas.nombre">
																<bean:write name="autorizacionesHomeForm"
																	property="cotizacion.condicionesTarifa.catTarifas.nombre" />
															</logic:present>
															<logic:present name="autorizacionesHomeForm"
																property="cotizacion.condicionesTarifa.tasaBase">
																		(<bean:write name="autorizacionesHomeForm"
																	property="cotizacion.condicionesTarifa.tasaBase" /> %)
																	</logic:present>
														</td>
													</tr>
													<tr>
														<td class="datos3" width="100px">
															<bean:message key="amortizacion.mensualidad" />:
														</td>
														<td class="input-upper" width="100%">
															<bean:write name="autorizacionesHomeForm"
																property="cotizacion.mensualidad"
																format="$ #,##0.00" />
														</td>
													</tr>
													<tr>
														<td class="datos3" width="80px">
															<bean:message key="autorizaciones.plazos" />:
														</td>
														<td class="input-upper" width="100%">
															<bean:write name="autorizacionesHomeForm"
																property="cotizacion.plazo" />
														</td>
													</tr>
													<logic:notEmpty name="autorizacionesHomeForm"
														property="pagosIrregulares">
														<tr>
															<td class="datos3" width="100px">
																<bean:message
																	key="autorizaciones.datosunidad.pagos.irregulares" />:
															</td>
															<td class="input-upper" width="100%">
																<table width="100%">
																	<tr>
																		<td width="60%">
																			<bean:write name="autorizacionesHomeForm"
																				property="numPagosIrregulares" />
																			(
																			<bean:write name="autorizacionesHomeForm"
																				property="totalPagosIrregulares"
																				format="$ #,##0.00" />
																			)
																		</td>
																		<td width="40%" align="center">
																			<html:link href="javascript:pagosExtraordinarios();" styleClass="boton" styleId="lnkBtnReporte">Ver Detalle</html:link>
																		</td>
																	</tr>
																</table>
															</td>
					
														</tr>
													</logic:notEmpty>
													<tr>
														<td class="datos3" width="80px">
															<bean:message key="vehiculo.serie" />:
														</td>
														<td class="input-upper" width="100%">
															<bean:write name="autorizacionesHomeForm"
																property="vehiculo.serie" />
														</td>
													</tr>
													<tr>
														<td class="datos3" width="80px">
															NCI:
														</td>
														<td class="input-upper" width="100%">
															<html:text name="autorizacionesHomeForm" property="txtNciRepuve" size="15" maxlength="8" onkeypress="jsAlfaNum()"/>														
															
																<!-- <html:button property="guardar" value="Guardar" styleClass="boton"  onclick="guardarNci();"/> -->
																<boton:boton action="Guardar" id="btnGuardaNci" call="JavaScript:guardarNci();" page="pgDatosUnidad" key="btnGuardaNciDatosUnidad" name="autorizacionesHomeForm" />
															
														</td>
														<!-- <logic:notEqual name="autorizacionesHomeForm" property="cveEstatus" value="11">
															<td class="input-upper" width="100%">
																<bean:write name="autorizacionesHomeForm" property="vehiculo.nciRepuve" />
															</td>
														</logic:notEqual> -->
													</tr>
													
													<tr>
													<td>
													<table>
													<tr>
													<td>
													<BR/>
													</td>
													</tr>
													</table>
													</td>
													</tr>
													
													<tr>
														<td class="datos3" width="80px">
															Editar AE:
														</td>
														<td class="input-upper" width="100%">
																<boton:boton action="Pantalla AE" id="btnActividadEmp" call="JavaScript:jsConsultarAe();" page="pgDatosUnidad" key="btnActividadEmp" name="autorizacionesHomeForm" />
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
									Financiamiento
								</th>
							</tr>
							<tr>
								<td>
									<table border="0" width="100%">
										<tr>
											<td width="10px"></td>
											<td>
												<table width="100%" border="0">
													<logic:iterate id="financiados" name="autorizacionesHomeForm" property="financiamientos">
														<logic:equal value="1" name="financiados" property="catFormaLiquidacion.idFormaLiquidacion">
															<tr>
																<td width="30%" class="datos3">
																	<bean:write name="financiados" property="id.catOpcionesAccesorios.catAccesoriosFinanciados.descripcion" />
																</td>
						
																<td width="25%" class="monedas">
																	<bean:write name="financiados" property="monto" format="$ #,##0.00" />
																</td>
																<td width="45%" class="input-upper">
																	<logic:equal value="Localizador" name="financiados" property="id.catOpcionesAccesorios.catAccesoriosFinanciados.descripcion">
																		<bean:write name="autorizacionesHomeForm" property="proveedorLocalizador.catProveedores.nombre" ignore="true" />
																	</logic:equal>
																	<logic:equal value="Seguro Especial" name="financiados" property="id.catOpcionesAccesorios.catAccesoriosFinanciados.descripcion">
																		<bean:write name="autorizacionesHomeForm" property="proveedorSeguroEspecial.catProveedores.nombre" ignore="true" />
																	</logic:equal>
																</td>
															</tr>
														</logic:equal>
														
													</logic:iterate>
													<tr>
														<td colspan=2>
															<hr />
														</td>
													</tr>
													<tr>
														<td class="datos3" style="font-size: 13px;">
															<b><bean:message key="autorizaciones.datosunidad.totalf" />
															</b>
														</td>
														<td class="input-upper"
															style="text-align: right; font-size: 14px;">
															<bean:write name="autorizacionesHomeForm" property="totalFinanciado" format="$ #,##0.00" />
														</td>
													</tr>
													<tr>
												    <td align="right" width="30%">
													<logic:equal name="autorizacionesHomeForm" property="visibleVoBoSubprime" value="ACTIVO" >
													    <a href="#" type="button" class="boton" id="btnModificar" onclick="jsVistoBuenoSubprime()">voboFacultado</a>
											 		</logic:equal>
													</td>
													<td class= "datos" align="left" width="30%">
													<logic:equal name="autorizacionesHomeForm" property="visibleVoBoSubprime" value="ACTIVO" >
														 <nested:write name="autorizacionesHomeForm" property="mensajeVoBoSubPrime" />
													</logic:equal>
													</td>
													</tr>
													
													<tr>
												    <td align="right" width="30%">
													</BR>
													</BR>
													</td>
													</tr>
													
													<tr>
												    <td align="right" width="30%">
													<logic:equal name="autorizacionesHomeForm" property="visibleParametrosCalculadoraSubprime" value="ACTIVO" >
													    <a href="#" type="button" class="boton" id="btnModificar" onclick="jsPlanSubprime()">editarCalculadora</a>
											 		</logic:equal>
													</td>
													</tr>
													
													<tr>
												    <td align="right" width="30%">
													</BR>
													</BR>
													</td>
													</tr>
													
													<tr>
												    <td align="right" width="30%">
													<logic:equal name="autorizacionesHomeForm" property="visibleParametrosCalculadoraSubprime" value="ACTIVO" >
													    <a href="#" type="button" class="boton" id="btnModificar" onclick="jsIncompleto()">Incompleto</a>
											 		</logic:equal>
													</td>
													</tr>
													
													<tr>
												    <td align="right" width="30%">
													</BR>
													</BR>
													</td>
													</tr>
													
													<tr>
												    <td align="right" width="30%">
													<logic:equal name="autorizacionesHomeForm" property="visibleParametrosCalculadoraSubprime" value="ACTIVO" >
													    <a href="#" type="button" class="boton" id="btnModificar" onclick="jsFirmasFacultadas()">Firmas Facultadas</a>
											 		</logic:equal>
											 		</td>
													<td align="right" width="30%" class="LabelRed">
														<nested:write name="autorizacionesHomeForm" property="firmasFacultadasDescripcion" />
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
				<tr><td colspan="3" height="10px"></td></tr>
				<tr>
					<td colspan="3" valign="top" width="100%">
						<table width="100%" border="0" cellspacing="0" cellpadding="0">
							<tr>
								<td class="SubTit">
									<bean:message
										key="autorizaciones.bitacora.cambios.unidad" />
								</td>
							</tr>
							<tr>
								<td>
									<table width="100%" border="0">
										<tr>
											<td width="10px"></td>
											<td align="left">
												<table width="100%" border="0">
													<tr>
														<td>
															<div style="height:200px; width:100%; overflow: auto;">
																	<logic:present name="autorizacionesHomeForm" property="bitacora">
																			<display:table 
																			name="autorizacionesHomeForm.bitacora"
																			id="cotizaciones" pagesize="5"  
																			class="EstiloFM" class="EstiloFM" style="Width: 100%;"
																			requestURI="datosUnidad.do">
																			<display:column title="Auto" headerClass="hd11"
																				style="width:20%; text-align: center;">
																				<logic:present name="cotizaciones" property="id.vehiculos.catModelos">
																					<nested:write name="cotizaciones" property="id.vehiculos.catModelos.id.catMarcas.descripcion" />
																					,&nbsp;
																					<nested:write name="cotizaciones"
																						property="id.vehiculos.catModelos.descripcion" />
																					,&nbsp;
																					<nested:write name="cotizaciones"
																						property="id.vehiculos.catModelos.id.anio" />
																				</logic:present>
																			</display:column>
																			<display:column title="Importe Unidad"
																				headerClass="hd11"
																				style="Width:10%; text-align: right;">
																				<logic:present name="cotizaciones" property="cotizaciones.valorVehiculo">
																					<nested:write name="cotizaciones"
																						property="cotizaciones.valorVehiculo"
																						format="$ #,##0.00" />
																				</logic:present>
																			</display:column>
																			<display:column title="Enganche" headerClass="hd11"
																				style="Width:10%; text-align: right;">
																				<logic:present name="cotizaciones" property="cotizaciones.enganche">
																				<bean:define id="enganche" name="cotizaciones" property="cotizaciones.enganche"
																				type="java.lang.Double"/>
																				<nested:write name="cotizaciones"
																					property="cotizaciones.enganche"
																					format="$ #,##0.00" />
																					<logic:present name="cotizaciones" property="cotizaciones.valorVehiculo">
																						<bean:define id="valorV" name="cotizaciones" property="cotizaciones.valorVehiculo"
																						type="java.lang.Double"/>
																						<% 
																							session.setAttribute("porciento", (enganche * 100)/valorV );
																						%>
																						(<bean:write name="porciento" scope="session" format="#0.0 "/>%)
																					</logic:present>
																				</logic:present>
																			</display:column>
																			<display:column title="Importe Prestamo"
																				headerClass="hd11"
																				style="Width:10%; text-align: right;">
																				<logic:present name="cotizaciones" property="montoFinanciado">
																				<nested:write name="cotizaciones"
																					property="montoFinanciado"
																					format="$ #,##0.00" />
																				</logic:present>
																			</display:column>
																			<display:column title="Tasa" headerClass="hd11"
																				style="Width:20%; text-align: center;">
																				<logic:present name="cotizaciones" property="cotizaciones.condicionesTarifa.catTarifas.nombre">
																				<nested:write name="cotizaciones"
																					property="cotizaciones.condicionesTarifa.catTarifas.nombre"
																					format="$ #,##0.00" />
																				</logic:present>
																				<logic:present name="cotizaciones" property="cotizaciones.condicionesTarifa.tasaBase">
																				(<nested:write name="cotizaciones"
																					property="cotizaciones.condicionesTarifa.tasaBase" /> %)
																				</logic:present>
																			</display:column>
																			<display:column title="Plazo" headerClass="hd11"
																				style="Width:5%; text-align: center;">
																				<logic:present name="cotizaciones" property="cotizaciones.plazo">
																				<nested:write name="cotizaciones"
																					property="cotizaciones.plazo" />
																				</logic:present>
																			</display:column>
																			<display:column title="Mensualidad"
																				headerClass="hd11"
																				style="Width:10%; text-align: right;">
																				<logic:present name="cotizaciones" property="cotizaciones.mensualidad">
																				<nested:write name="cotizaciones"
																					property="cotizaciones.mensualidad"
																					format="$ #,##0.00" />
																				</logic:present>
																			</display:column>
																			<display:column title="Fecha del Cambio"
																				headerClass="hd11"
																				style="Width:10%; text-align: right;">
																				<logic:present name="cotizaciones" property="cotizaciones.fechaInicio">
																				<nested:write name="cotizaciones"
																					property="cotizaciones.fechaInicio"
																					format="dd/MM/yyyy H:mm" />
																				</logic:present>
																			</display:column>
																			<display:column title="Usuario" headerClass="hd11" style="Width:5%; text-align: center;">
																				<logic:present name="cotizaciones" property="id.vehiculos.usuario">
																					<nested:write name="cotizaciones" property="id.vehiculos.usuario" />
																				</logic:present>
																			</display:column>
																		</display:table>
																	</logic:present>
															</div>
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