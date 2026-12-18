<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="boton"%>
<script language="javascript">
	var windSolAnt;
	var mask= new Ext.LoadMask(Ext.getBody(), {msg:'Espera...', removeMask:false});
	
	function generateWinSolAnt(url){
			
    	return new Ext.Window(
    		{
                applyTo     : 'ventana',
                layout      : 'fit',
                width       : 1030,
                autoScroll	: true,
                closable: false,
                closeAction: 'hide',                
                height      : 600,                             	
                 y			: 10,              
                modal		: true,             
                draggable	: false,
                expandOnShow  : true ,              
           		html: '<iFrame src="'+url+'" name="treeWind" id="treeWind"   style="width: 1000px; height: 600px;" frameborder="0"></iFrame>' ,              
                buttons: [{
                    text     : 'cerrar',
                   handler  : function(){
                        windSolAnt.hide();
                    }
                }]                                                                                                  
            }
        );
    }
	
	function detalleSolAnterior(idProsOper) {
			windExiste(idProsOper)			
	}
	
	function windExiste(idProsOper){
		var url="detalleSolAnteriores.do?idProsOper="+idProsOper;
		if(!windSolAnt){
			windSolAnt=generateWinSolAnt(url);
		}
		else if(windSolAnt){
				var iframe = Ext.get('treeWind');
	            iframe.dom.src =url;
		}
		windSolAnt.show();
	}
	
	function cerrar(){
	 	windSolAnt.hide();
	}
	function detalleIrregulares() {
		window.open('autorizaciones/detalleSolicitud/detallePagosIrregulares.jsp','window','width=500, height=300, toolbar=no, scrollbars=yes');
	}
	function carga(){
	}
</script>
<div id="divBody">
		<table align="center" width="100%">
			<tr>
				<td width="100%">
					<html:form method="POST" action="solicitudesAnteriores">
						<table align="left" width="100%">
							<tr align="left">
								<td>
									<table width="100%">
										<tr>
											<td>
												<div id="ventana" style="visibility: false;">
												</div>
											</td>
										</tr>
										<tr>
											<td>
												<table align="left" width="100%" cellspacing="0"
													cellpadding="0" border="0">
													<tr>
														<td width="100%">
															<table width="100%">
																<tr>
																	<td colspan="2">
																		<table width="100%" border="0">
																			<tr>
																				<td colspan="5" align="left" class="SubTit">
																					<bean:message key="autorizaciones.solicitudes.anteriores" />
																				</td>
																			</tr>
																			<tr>
																				<td>
																					&nbsp;
																				</td>
																			</tr>
	
																			<tr>
																				<td>
																					<display:table
																						name="autorizacionesHomeForm.solicitudesAnterioresList"
																						id="anteriores" pagesize="10" class="EstiloFM"
																						style="datosConFondo"
																						requestURI="solicitudesAnteriores.do"
																						class="EstiloFM"  style="Width: 100%;">
																						<display:column title="Solicitud" headerClass="hd11"
																							style="Width:5%; text-align: center;">
																							<html:link
																								href="javascript:detalleSolAnterior('${anteriores.id}');">
																								${anteriores.id}
																							</html:link>
																						</display:column>
																						<display:column title="Estatus Solicitud"
																							headerClass="hd11"
																							style="Width:8%; text-align: center;">
																							<html:link
																								href="javascript:detalleSolAnterior('${anteriores.id}');">
																								${anteriores.estatusSolicitud}
																							</html:link>
																						</display:column>
																						<display:column title="Cliente" headerClass="hd11"
																							style="Width:25%; text-align: left;">
																							<html:link
																								href="javascript:detalleSolAnterior('${anteriores.id}');">
																								${anteriores.cliente}
																							</html:link>
																						</display:column>
																						<display:column title="Tipo" headerClass="hd11"
																							style="Width:7%; text-align: center;">
																							<html:link
																								href="javascript:detalleSolAnterior('${anteriores.id}');">
																								${anteriores.tipoCliente}
																							</html:link>
																						</display:column>
																						<display:column title="Fecha" headerClass="hd11"
																							style="Width:5%; text-align: center;">
																							<html:link
																								href="javascript:detalleSolAnterior('${anteriores.id}');">
																								<nested:write property="fecha"
																									name="anteriores" format="dd/MM/yyyy" />
																							</html:link>
																						</display:column>
																						<display:column title="Importe Operacion"
																							headerClass="hd11"
																							style="Width:10%; text-align: right;">
																							<html:link
																								href="javascript:detalleSolAnterior('${anteriores.id}');">
																								<nested:write property="importeOperacion"
																									name="anteriores" format="$ #,##0.00" />
																							</html:link>
																						</display:column>
																						<display:column title="Importe Impagados"
																							headerClass="hd11"
																							style="Width:10%; text-align: right;">
																							<html:link
																								href="javascript:detalleSolAnterior('${anteriores.id}');">
																								<nested:write property="importeImpagados"
																									name="anteriores" format="$ #,##0.00" />
																							</html:link>
																						</display:column>
																						<display:column title="Numero Impagados"
																							headerClass="hd11"
																							style="Width:10%; text-align: center;">
																							<html:link
																								href="javascript:detalleSolAnterior('${anteriores.id}');">
																								${anteriores.numeroImpagados}
																							</html:link>
																						</display:column>
																						<display:column title="Saldo Insoluto"
																							headerClass="hd11"
																							style="Width:12%; text-align: right;">
																							<html:link
																								href="javascript:detalleSolAnterior('${anteriores.id}');">
																								<nested:write property="saldoInsoluto"
																									name="anteriores" format="$ #,##0.00" />
																							</html:link>
																						</display:column>
																						<display:column title="Incidencias"
																							headerClass="hd11"
																							style="Width:10%; text-align: center;">
																							<html:link href="javascript:detalleSolAnterior('${anteriores.id}');">
																								<logic:notPresent name="anteriores" property="numeroIncidencias">
																									0 
																								</logic:notPresent>
																								<logic:present name="anteriores" property="numeroIncidencias">
																									<bean:write name="anteriores" property="numeroIncidencias"/>
																								</logic:present>
																							</html:link>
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
									</table>
								</td>
							</tr>
						</table>					
						<html:hidden property="fnacim" styleId="fnacim" />
						<nested:hidden name="autorizacionesHomeForm" property="op" styleId="op" />
						<nested:hidden name="autorizacionesHomeForm" property="forward"/>
						<nested:hidden name="autorizacionesHomeForm" property="solicitud.cliente.idProsOper" />
					</html:form>
				</td>
			</tr>
		</table>
</div>