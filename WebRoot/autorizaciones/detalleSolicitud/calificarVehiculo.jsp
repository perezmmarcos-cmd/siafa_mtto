<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="boton"%>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript"
	src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<link rel="stylesheet" type="text/css"
	href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
<link rel="stylesheet" type="text/css"
	href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />
<script src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'></script>

<script language="javascript">
var windPagos;

	function pagosExtraordinarios(idSolicitud){
		var idSolicitud=document.getElementById("idProsOper").value;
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
                y			: 100,              
                x			: 320,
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
			windPagos=ventanaPagos(uri);
		}
		else if(windPagos){
			var iframe = Ext.get('treeWind');
            iframe.dom.src =uri;
		}
	}
</script>
<div id="generales">
	<table width="100%">
		<tr>
			<td width="64%" valign="top">
				<div id="ventana" style="visibility: false;"></div>
				<fieldset
					style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none;">
					<legend>
						<bean:message key="vehiculo.title" />
					</legend>
					<table width="100%" border="0">
						<tr>
							<td colspan="5">
								<table border="0" width="100%">
									<tr>
										<td class="input-upper" colspan=2>
											<logic:present name="autorizacionesHomeForm" property="datosUnidad.vehiculo">
												<bean:write name="autorizacionesHomeForm" property="datosUnidad.vehiculo.catTipoVehiculo.descripcion" />
												&nbsp;-&nbsp;
												<bean:write name="autorizacionesHomeForm" property="datosUnidad.vehiculo.catModelos.id.catMarcas.descripcion" />
												,&nbsp;
												<bean:write name="autorizacionesHomeForm" property="datosUnidad.vehiculo.catModelos.descripcion" />
												,&nbsp;
												<bean:write name="autorizacionesHomeForm" property="datosUnidad.vehiculo.catModelos.id.anio" />
												&nbsp;-&nbsp;
												<logic:equal value="S" name="autorizacionesHomeForm" property="datosUnidad.vehiculo.usado">
												 		USADO
												</logic:equal>
												<logic:equal value="N" name="autorizacionesHomeForm" property="datosUnidad.vehiculo.usado">
												   		NUEVO
												</logic:equal>
											</logic:present>
										</td>
									</tr>
									<tr>
										<td class="datos3" width="20%">
											Proveedor
										</td>
										<td class="input-upper">
											<logic:present name="autorizacionesHomeForm" property="datosUnidad.proveedor">
												<bean:write name="autorizacionesHomeForm" property="datosUnidad.proveedor.catProveedores.nombre" />
											</logic:present>
										</td>

									</tr>
									<tr>
										<td class="datos3" width="20%">
											<bean:message key="simuladorP.importe" />
										</td>
										<td class="input-upper">
											<logic:present name="autorizacionesHomeForm" property="datosUnidad.cotizacion">
												<bean:write name="autorizacionesHomeForm" property="datosUnidad.cotizacion.valorVehiculo"
													format="$ #,##0.00" />
											</logic:present>
										</td>

									</tr>
									<tr>
										<td class="datos3" width="20%">
											<bean:message key="catalog.tarifas.enganche" />
										</td>
										<td class="input-upper">
											<logic:present name="autorizacionesHomeForm" property="datosUnidad.cotizacion">
												<bean:write name="autorizacionesHomeForm" property="datosUnidad.cotizacion.enganche"
													format="$ #,##0.00" />												
												(<bean:write name="autorizacionesHomeForm" property="porcentajeEnganche" format="#0.0 " />%)
											</logic:present>
										</td>

									</tr>
									<tr>
										<td class="datos3" width="20%">
											<bean:message key="cattarifas.nombre" />
										</td>
										<td class="input-upper">
											<logic:present name="autorizacionesHomeForm" property="datosUnidad.cotizacion.condicionesTarifa.catTarifas.nombre">
												<bean:write name="autorizacionesHomeForm" property="datosUnidad.cotizacion.condicionesTarifa.catTarifas.nombre" />
											</logic:present>
											<logic:present name="autorizacionesHomeForm" property="datosUnidad.cotizacion.condicionesTarifa.tasaBase">
												(<bean:write name="autorizacionesHomeForm" property="datosUnidad.cotizacion.condicionesTarifa.tasaBase" /> %)
											</logic:present>
										</td>
									</tr>
									<tr>
										<td class="datos3" width="20%">
											<bean:message key="amortizacion.mensualidad" />
										</td>
										<td class="input-upper">
											<logic:present name="autorizacionesHomeForm" property="datosUnidad.cotizacion">
												<bean:write name="autorizacionesHomeForm" property="datosUnidad.cotizacion.mensualidad" format="$ #,##0.00" />
											</logic:present>
										</td>
									</tr>
									<tr>
										<td class="datos3" width="20%">
											<bean:message key="autorizaciones.plazos" />
										</td>
										<td class="input-upper">
											<logic:present name="autorizacionesHomeForm" property="datosUnidad.cotizacion">
												<bean:write name="autorizacionesHomeForm" property="datosUnidad.cotizacion.plazo" />
											</logic:present>
										</td>

									</tr>
									<logic:notEmpty name="autorizacionesHomeForm"
										property="datosUnidad.pagosIrregulares">
										<tr>
											<td class="datos3" width="20%">
												<bean:message
													key="autorizaciones.datosunidad.pagos.irregulares" />
											</td>
											<td class="input-upper">
												<table width="100%">
													<tr>
														<td width="60%">
															<bean:write name="autorizacionesHomeForm"
																property="datosUnidad.numPagosIrregulares" />
															(
															<bean:write name="autorizacionesHomeForm"
																property="datosUnidad.totalPagosIrregulares"
																format="$ #,##0.00" />
															)
														</td>
														<td width="40%" align="center">
															<html:link href="javascript:pagosExtraordinarios();"
																styleClass="boton" styleId="lnkBtnReporte">Ver Detalle</html:link>
															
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
				</fieldset>
			</td>
			<td width="2%"></td>
			<td valign="top">
				<fieldset
					style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none;">
					<legend>
						<bean:message key="autorizaciones.financiamiento" />
					</legend>
					<table width="100%">
						<tr>
							<td>
								<table width="100%">
									<logic:iterate id="financiados" name="autorizacionesHomeForm" property="datosUnidad.financiamientos">
										<logic:equal value="1" name="financiados" property="catFormaLiquidacion.idFormaLiquidacion">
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
										</logic:equal>
									</logic:iterate>
									<tr>
										<td colspan=2>
											<hr />
										</td>
									</tr>
									<tr>
										<td class="datos3" style="font-size: 12px;">
											<b><bean:message key="autorizaciones.datosunidad.totalf" />
											</b>
										</td>
										<td class="input-upper"
											style="text-align: right; font-size: 13px;">
											<bean:write name="autorizacionesHomeForm"
												property="datosUnidad.totalFinanciado"
												format="$ #,##0.00" />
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
</div>
