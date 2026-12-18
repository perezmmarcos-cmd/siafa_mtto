<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
	<title>:: FINANMADRID :: Autorizaciones</title>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
	<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
	<link href="<%=request.getContextPath()%>/media/css/EstiloAutorizaciones.css" rel="stylesheet" type="text/css">
	
	<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
	<script type="text/javascript" src="scripts/tools.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>	
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />
	<script src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'></script>
	
	<script language="javascript">
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	window.name = "Detalle Solicitudes Anteriores";
		// Valida la tecla oprimida y si es Enter, lanza el evento click del boton indicado
		function jsValidaEnter(boton) {
			if (window.event.keyCode == 13)
				document.getElementById(boton).click();
		}
		
		var windPagos;
		function detalleIrregulares() {
			window.open('autorizaciones/detalleSolicitud/detallePagosIrregulares.jsp','window', 'width=500, height=300, toolbar=no, scrollbars=yes');
		}
		
		
		function pagosExtraordinarios(){
			var idSolicitud = document.getElementById("idProsOper").value;
			var uri='../../detallePagosExtraordinarios.do?idSolicitud=' + idSolicitud;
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
		
		function linkTree2(uri){
			if(!windPagos){
				windPagos = ventanaPagos(uri);
			}
			else if(windPagos){
				var iframe = Ext.get('treeWind');
	            iframe.dom.src =uri;
			}
		}
	</script>
<html:base />
</head>
<body onKeyDown="javascript:jsVerificarF5()">
	<table align="center" width="950px">
		<tr>
			<td width="100%">
				<div id="ventana" style="visibility: false;"></div>
				<html:form method="POST" action="detalleSolAnteriores">
					<table width="100%">
						<tr>
							<td colspan=4 valign="top">
								<table width="100%">
									<tr>
										<td width="100%" align="left" class="SubTit" colspan=3>
											<bean:message key="autorizaciones.encabezado.prescriptor" />											
										</td>
									</tr>
									<tr>
										<td class="input-upper">
											<bean:write name="autorizacionesHomeForm" property="prescriptor" />
										</td>
									</tr>
									<tr>
										<td>
											<table width="100%">
												<tr>
													<td class="datos3" width=50px>
														<bean:message key="autorizaciones.provedor" />:
													</td>
													<td class="input-upper" width="50%">
														<logic:notEmpty name="autorizacionesHomeForm" property="proveedor">
															<bean:write name="autorizacionesHomeForm" property="proveedor.nombre" />
														</logic:notEmpty>
													</td>
													<td class="datos3" width=50px>
														<bean:message key="autorizaciones.vendedor" />:
													</td>
													<td class="input-upper"width="50%">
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
						<tr>
							<td height="5px"></td>
						</tr>
						<tr>
							<td width="50%" valign="top">
								<table width="100%">
									<tr>
										<td align="left" class="SubTit" width="100%">
											<bean:message key="vehiculo.title" />
										</td>
									</tr>
									<tr>
										<td valign="top">
											<table border="0" width="100%">
												<tr>
													<td class="input-upper" colspan="2">
														<logic:notEmpty name="autorizacionesHomeForm" property="vehiculo.catTipoVehiculo">
															<bean:write name="autorizacionesHomeForm" property="vehiculo.catTipoVehiculo.descripcion" />
														</logic:notEmpty>
														<logic:notEmpty name="autorizacionesHomeForm" property="vehiculo.catModelos">
															&nbsp;-&nbsp;
															<bean:write name="autorizacionesHomeForm" property="vehiculo.catModelos.id.catMarcas.descripcion" />
															,&nbsp;
															<bean:write name="autorizacionesHomeForm" property="vehiculo.catModelos.descripcion" />
															,&nbsp;
															<bean:write name="autorizacionesHomeForm" property="vehiculo.catModelos.id.anio" />														
															&nbsp;-&nbsp;
														</logic:notEmpty>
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
													<td class="datos3" width="20%">
														<bean:message key="simuladorP.importe" />
													</td>
													<td class="input-upper" width="80%">
														<bean:write name="autorizacionesHomeForm" property="cotizacion.valorVehiculo" format="$ #,##0.00" />
													</td>
												</tr>
												<tr>
													<td class="datos3" width="20%">
														<bean:message key="catalog.tarifas.enganche" />
													</td>
													<td class="input-upper">
														<bean:write name="autorizacionesHomeForm" property="cotizacion.enganche" format="$ #,##0.00" />
														(<bean:write name="autorizacionesHomeForm" property="porcentajeEnganche" format="#0.0 " />%)
													</td>
												</tr>
												<tr>
													<td class="datos3" width="20%">
														<bean:message key="cattarifas.nombre" />
													</td>
													<td class="input-upper">
														<logic:notEmpty name="autorizacionesHomeForm" property="cotizacion">
															<logic:present name="autorizacionesHomeForm" property="cotizacion.condicionesTarifa">
																<logic:present name="autorizacionesHomeForm" property="cotizacion.condicionesTarifa.catTarifas">
																
																	<bean:write name="autorizacionesHomeForm" property="cotizacion.condicionesTarifa.catTarifas.nombre" />
																</logic:present>
																(<bean:write name="autorizacionesHomeForm" property="cotizacion.condicionesTarifa.tasaBase" /> %)
															</logic:present>
														</logic:notEmpty>
													</td>
												</tr>
												<tr>
													<td class="datos3" width="20%">
														<bean:message key="amortizacion.mensualidad" />
													</td>
													<td class="input-upper">
														<bean:write name="autorizacionesHomeForm" property="cotizacion.mensualidad" format="$ #,##0.00" />
													</td>
												</tr>
												<tr>
													<td class="datos3" width="20%">
														<bean:message key="autorizaciones.plazos" />
													</td>
													<td class="input-upper">
														<bean:write name="autorizacionesHomeForm" property="cotizacion.plazo" />
													</td>
												</tr>
												<logic:notEmpty name="autorizacionesHomeForm" property="pagosIrregulares">
													<tr>
														<td class="datos3" width="20%">
															<bean:message key="autorizaciones.datosunidad.pagos.irregulares" />
														</td>
														<td class="input-upper">
															<table width="100%">
																<tr>
																	<td width="60%">
																		<bean:write name="autorizacionesHomeForm" property="numPagosIrregulares" /> (<bean:write name="autorizacionesHomeForm" property="totalPagosIrregulares" format="$ #,##0.00" />)
																	</td>
																	<td width="40%" align="center">
																		<html:link href="javaScript: pagosExtraordinarios();" styleClass="boton" styleId="lnkBtnReporte">Ver Detalle</html:link>
																	</td>
																</tr>
															</table>
														</td>
													</tr>
												</logic:notEmpty>
											</table>
										</td>
									</tr>
								</table>
							</td>
							<td valign="top" width="50%">
								<table width="100%">
									<tr>
										<td width="100%" align="left" class="SubTit" colspan="2">
											<bean:message key="autorizaciones.financiamiento" />
										</td>
									</tr>
									<tr>
										<td>
											<table width="65%">
												<logic:notEmpty name="autorizacionesHomeForm"
													property="financiamientos">
													<logic:iterate id="financiados"
														name="autorizacionesHomeForm" property="financiamientos">
														<tr>
															<td width="45%" class="datos3">
																<bean:write name="financiados"
																	property="id.catOpcionesAccesorios.catAccesoriosFinanciados.descripcion" />
															</td>

															<td width="45%" class="monedas">
																<bean:write name="financiados" property="monto"
																	format="$ #,##0.00" />
															</td>
															<td width="10%">
																&nbsp;
															</td>
														</tr>
													</logic:iterate>
												</logic:notEmpty>
												<tr>
													<td colspan=2>
														<hr />
													</td>
												</tr>
												<tr>
													<td class="datos3" style="font-size: 13px;">
														<b><bean:message
																key="autorizaciones.datosunidad.totalf" /> </b>
													</td>
													<td class="input-upper"
														style="text-align: right; font-size: 14px;">
														<logic:notEmpty name="autorizacionesHomeForm" property="totalFinanciado">
															<bean:write name="autorizacionesHomeForm" property="totalFinanciado" format="$ #,##0.00" />
														</logic:notEmpty>
													</td>
												</tr>
											</table>
										</td>
									</tr>
								</table>
							</td>
						</tr>
						
						<tr>
							<td colspan=4>
								<table width=100% border="0">
									<tr>
										<td align="left" class="SubTit">
											<bean:message
												key="autorizaciones.observaciones.listado.observaciones" />
										</td>
									</tr>
									<tr>
										<td align="left" width="100%">
											<div id="gridObservaciones"
												style="width: 950; overflow: auto;">
												<display:table name="autorizacionesHomeForm.observaciones"
													class="EstiloFM" style="datosConFondo"
													style="Width:940px; text-align: center;" id="observ">
													<display:column title="Fecha" headerClass="hd11" style="Width:90px; text-align: left;">
														<nested:write property="fechaObservacion" name="observ" format="dd/MM/yyyy H:mm" />
													</display:column>
													<display:column property="observacion" title="Observaciones" headerClass="hd11" style="Width:760px; text-align: left;" />
													<display:column property="usuario" title="Usuario" headerClass="hd11" style="Width:80px; text-align: center;" />
												</display:table>
											</div>
										</td>
									</tr>
								</table>
							</td>
						</tr>
						<tr>
							<td colspan=3>
								<table width="100%">
									<tr>
										<td width="100%" align="left" class="SubTit" colspan=3>
											<bean:message key="autorizaciones.solicitudes.anteriores.amortizacion" />
										</td>
									</tr>
									<tr>
										<td>
											<logic:notEmpty name="autorizacionesHomeForm"
												property="amortizaciones">
												<div id="gridAmortizaciones" style="width: 570; overflow: auto;">
													<display:table
														name="autorizacionesHomeForm.amortizaciones"
														class="EstiloFM" style="datosConFondo"
														style="Width:550px; text-align: center;" id="amort">
														<display:column title="Num." headerClass="hd8" style="Width:50px; text-align: center;">
															<nested:write name="amort" property="numeroRecibo" />
														</display:column>
														<display:column title="Fecha <br>Vencimiento" headerClass="hd8" style="Width:100px; text-align: center;">
															<nested:write name="amort" property="fechaExigibilidad" formatKey="formato.fechas" />
														</display:column>
														<display:column title="Importe Mensualidad" headerClass="hd8" style="Width:100px; text-align: right;">
															<bean:define id="cobroam" name="amort" property="cobroAmortizacion" type="java.lang.Double" />
															<bean:define id="cobroiv" name="amort" property="cobroIva" type="java.lang.Double" />
															<bean:define id="cobroin" name="amort" property="cobroInteres" type="java.lang.Double" />
															<bean:define id="pagoam" name="amort" property="pagoAmortizacion" type="java.lang.Double" />
															<bean:define id="pagoiv" name="amort" property="pagoIva" type="java.lang.Double" />
															<bean:define id="pagoin" name="amort" property="pagoInteres" type="java.lang.Double" />
															<%
																session.setAttribute("importeMensualidad", (cobroam + cobroiv + cobroin));
																session.setAttribute("importePagado", (pagoam + pagoiv + pagoin));
															%>
															<bean:write name="importeMensualidad" scope="session" format="$ #,##0.00" />
														</display:column>
														<display:column title="Importe Pagado" headerClass="hd8" style="Width:100px; text-align: right;">
															<bean:write name="importePagado" scope="session" format="$ #,##0.00" />
														</display:column>
														<display:column title="Fecha Pago" headerClass="hd8" style="Width:100px; text-align: center;">
															<nested:write name="amort" property="cobros.fechaCobro" formatKey="formato.fechas" />
														</display:column>
														<display:column title="Tipo Cobro" headerClass="hd8" style="Width:100px; text-align: center;">
															<nested:write name="amort" property="catTiposCobro.descripcion" />
														</display:column>
													</display:table>
												</div>
											</logic:notEmpty>
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
				</html:form>
			</td>
		</tr>
	</table>
</body>
<html:hidden name="autorizacionesHomeForm" property="idProsOper"/>
</html:html>