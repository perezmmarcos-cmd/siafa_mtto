<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>

		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
		<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
		<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />		
		<script type='text/javascript' src="<%=request.getContextPath()%>/scripts/util.js"></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/engine.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/util.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/interface/autorizaciones.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/interface/catalogos.js'></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>			
		<script src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'></script>
		
<script type='text/javascript'>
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

<script type='text/javascript'>
var windExcepcionCalif;

	function jsExcepcionesCalif(){
		var idSolicitud=document.getElementById("idProsOper").value;
		var estatus=document.getElementById("catStatusOperacion.cveStatus").value;
		var origen= 'califica';
		
		var uri='excepciones.do?idProsOper='+idSolicitud + '&catStatusOperacion.cveStatus=' +estatus + '&origen=' +origen;
		linkTree(uri);
		windExcepcionCalif.show().focus();
		
	}
	
	function ventanaExcepciones(url){
    	return new Ext.Window({
                 applyTo     : 'ventana',
                layout      : 'fit',
                width       : 600,
                autoScroll	: true,
                closable: false,
                closeAction: 'hide',                
                height      : 300,                             	
                y			: 200,              
                x			: 400,
                modal		: true,             
                draggable	: true,
                expandOnShow  : true ,              
           		html: '<iFrame src="'+url+'" name="treeWind" id="treeWind"   style="width: 100%; height: 100%;" frameborder="0"></iFrame>' ,  
                buttons: [{
	                    text     : 'Guardar',
	                   	handler  : function(){ 
	                   		treeWind.jsEnviar('Guardar');
	                   		
	                   		}
                
                },
                   	{
		                text     : 'Cerrar',
		               	handler  : function(){ windExcepcionCalif.hide();}
		            }]  
            });
    }
	function jsCloseExcepcion(){
		windExcepcionCalif.hide();	
	}
	function linkTree(uri){
		if(!windExcepcionCalif){
			windExcepcionCalif=ventanaExcepciones(uri);
		}
		else if(windExcepcionCalif){
			var iframe = Ext.get('treeWind');
            iframe.dom.src =uri;
		}
	}
</script>
	<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	
	function jsEstudioPDF(){
		var resultado = document.getElementById("activarAprobacionCalidadCalifica").value;
				
		if(resultado == "true"){
			if(document.getElementsByName("modoAprobacion")[0].checked == true && document.getElementsByName("modoAprobacion")[1].checked == false){
				alert("Se generará Estudio de Credito PDF");
				var idProsOper = document.getElementById("idProsOper").value;
				window.open("<%=request.getContextPath()%>/EstudioCreditoPDF.do?op=init&idProsOper="+document.getElementById("idProsOper").value,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");	
			}
			
		}else if(resultado == "false"){
			alert("Se generará Estudio de Credito PDF");
			var idProsOper = document.getElementById("idProsOper").value;
			window.open("<%=request.getContextPath()%>/EstudioCreditoPDF.do?op=init&idProsOper="+document.getElementById("idProsOper").value,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
			
		}else{
			alert("Se generará Estudio de Credito PDF");
			var idProsOper = document.getElementById("idProsOper").value;
			window.open("<%=request.getContextPath()%>/EstudioCreditoPDF.do?op=init&idProsOper="+document.getElementById("idProsOper").value,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
		}
		
	}

	function jsCancelar(){						
 			window.parent.jsCloseCalificar(); 			
		}		
		function jsCalificar(op) {
// 			var sel = document.getElementById("catMotivoExcepcion.idExcepcion");
			if(document.getElementById("catStatusOperacion.cveStatus").value  == 16 || document.getElementById("catStatusOperacion.cveStatus").value == 5){
				if(document.getElementById("causaEstatusCanceladosRechazos").value == null || document.getElementById("causaEstatusCanceladosRechazos").value == ""  ){
					alert("Seleccione alguna causa...");
					return;
				}			
			}			

			setTimeout(jsEstudio,180);
			if (jsValidarRequeridos("catStatusOperacion.cveStatus,catUsuario.usuario,catUsuario.password",autorizacionesHomeForm)){
				autorizacionesHomeForm.subOp.value = op;
				mostrarMascara();
			 	autorizacionesHomeForm.submit();

		 	} 	
		}
		
		function jsEstudio(){
			if(document.getElementById("catStatusOperacion.cveStatus").value == 4 || document.getElementById("catStatusOperacion.cveStatus").value == 30 ){ //|| document.getElementById("catStatusOperacion.cveStatus").value == 5
			 	jsEstudioPDF();
			 }
		}
		
		function jsCatalogoEstatus(cboEstatus,elementCausas) {
			
			var cboCausasCanceladosRechazos   = document.getElementById(elementCausas);
			var divMotivosCanceladosRechazos  = document.getElementById('dvMotivosCanceladosRechazos');
				
			dwr.util.removeAllOptions(cboCausasCanceladosRechazos.id);
			cboCausasCanceladosRechazos.style.visibility = 'hidden';
			divMotivosCanceladosRechazos.style.display="none";
			document.getElementById("linkExcepciones").style.display="none";
			
			if(cboEstatus.value == 16){//Cancelado
				
				cboCausasCanceladosRechazos.style.visibility = 'visible';
				divMotivosCanceladosRechazos.style.display="none";
				catalogos.causasCancelacion(
					function(dwrs){
						fillClaveDescripcionSelect(dwrs, cboCausasCanceladosRechazos.id);
					}
				);
				
			}else if(cboEstatus.value == 4){//aprobado 
				cboCausasCanceladosRechazos.style.visibility = 'hidden';
				document.getElementById("linkExcepciones").style.display="block";  
			} 
			else {
				if(cboEstatus.value == 5){//Rechazado
					cboCausasCanceladosRechazos.style.visibility = 'visible';
					divMotivosCanceladosRechazos.style.display="none";
					catalogos.causasRechazo(
						function(dwrs){
							fillClaveDescripcionSelect(dwrs, cboCausasCanceladosRechazos.id);
						}
					);
				} 
			}
		}
		
		
		function cargar(){
			document.getElementById("causaEstatusCanceladosRechazos").style.visibility = 'hidden';
			var divMotivosCanceladosRechazos = document.getElementById('dvMotivosCanceladosRechazos');
			divMotivosCanceladosRechazos.style.display="none";
			
			document.getElementById("catUsuario.password").value = '';
			document.getElementById("catUsuario.usuario").value = '';
			document.getElementById("catStatusOperacion.cveStatus").value = 0;
			if (autorizacionesHomeForm.mensajeExito.value == 'El estatus ha sido modificado correctamente!'){
				alert(autorizacionesHomeForm.mensajeExito.value);
				window.parent.consultaPorCriterio();
			}
		}
		
		function jsBorrarContenido(){
			var tamanio =document.getElementById("observacion").value;
			if(tamanio.length>300){
				alert("Ingreso "+tamanio.length+" caracteres, favor de reducir el numero de caracteres");
				document.getElementById("observacion").value = "";
			}
		}
		
		function jsColocaModoAprobacion(objeto){
			if(objeto.value == 'ACTIVO' ){
				autorizacionesHomeForm.subOp.value = "";
				autorizacionesHomeForm.op.value = "";
				mostrarMascara();
			 	autorizacionesHomeForm.submit();
			}else if(objeto.value == 'INACTIVO'){
				autorizacionesHomeForm.subOp.value = "";
				autorizacionesHomeForm.op.value = "";
				mostrarMascara();
			 	autorizacionesHomeForm.submit();
			}
		}
				
</script>
	
<!-- 	<body onload="iniciaMascara();cargar();" onKeyDown="javascript:jsVerificarF5()"> -->
<!-- 		<html:form method="POST" action="/calificacion"> -->
<!-- 			<div id="divMascara" style="width:100%; height:100%;position: absolute; top:0; left:0;text-align:center;opacity:0.5;filter:alpha(opacity=50); background-color: #000000;"> -->
<!-- 				<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0"> -->
<!-- 					<tr> -->
<!-- 						<td valign="middle" align="center"> -->
<!-- 							<table border="0" cellpadding="0" cellspacing="0"> -->
<!-- 								<tr><td><img src="<%=request.getContextPath()%>/images/Ventana_procesando.gif"></td></tr> -->
<!-- 								<tr><td align="left"><font class="textSub">Cargando página...</font></td></tr> -->
<!-- 							</table> -->
<!-- 						</td> -->
<!-- 					</tr> -->
<!-- 				</table> -->
<!-- 			</div> -->
			<div id="divBody">
				<table width="1150px%" border="1" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td class="SubTit" align="center">
							Calificacion
						</td>
					</tr>
					<tr>
						<td class="mensaje">
							<logic:messagesPresent message="true">
								<html:messages id="message" message="true">
									"mensaje	"<bean:write name="message" />
								</html:messages>
							</logic:messagesPresent>
						</td>
					</tr>
				
					
					<tr>
						<td align="left">
							<table width="100%" align="left">
								<tr>
									<td>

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
																			<logic:equal value="MORAL" name="autorizacionesHomeForm" property="tipoPersona">
																				<tr>
																					<td class="datos3" style="font-size: 12px;">
																					<logic:present name="autorizacionesHomeForm"
																				property="valorCapacidadPago">
																				<b>CAPACIDAD DE PAGO:</b>
																				</logic:present>
																				
																						
																					</td>
																					<td align="left" class="input-upper" style="text-align:right;
																										<bean:write name="autorizacionesHomeForm" property="attrColorCP"/>">
																							<bean:write name="autorizacionesHomeForm"
																							property="valorCapacidadPago" format="#,##0.00" />
																						</td>
																				</tr>														
																			</logic:equal>
																		</table>
																	</td>
																</tr>
															</table>
														</fieldset>
													</td>
												</tr>
											</table>
										</div>
									</td>
								</tr>
	<tr>
	<td>
		<table  align="center" border="0">
			<tr>
				<td class="LabelRed">
				</td>
			</tr>
			<tr>
				<td class="LabelRed">
					<nested:write name="autorizacionesHomeForm" property="avisoVisitaOcular" />
				</td>																	  	
			</tr>
		</table>		
	</td>
	</tr>		
	
	<tr>
		<td>
			<table width="100%" align="left">
				<tr>
					<td width="46%">
						<fieldset
							style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none;">
							<legend>
								Estadisticas Prescriptor
							</legend>
							<table width="100%" align="left" >
								<tr>
									<td colspan="4" class="input-upper">	
										<bean:write name="autorizacionesHomeForm" property="prescriptor" />															
									</td>
								</tr>
								<tr>
									<td width="60px" align="left">																
									</td>
									<td width="60px" align="center" class="datos3a">
										Solicitudes
									</td>
									<td width="100%" align="center" class="datos3a" colspan="2">
										Importe Total
									</td>
								</tr>
								<tr>
									<td class="datos3">
										Ingresadas:
									</td>
									<td align="center" class="input-upper-a">
										<bean:write name="autorizacionesHomeForm" property="totalIngresadas"/>
									</td>
									<td align="right" class="input-upper-a">
										<bean:write name="autorizacionesHomeForm" property="importeIngresadas" format="$ #,##0.00"/>
									</td>
									<td width="30%"></td>
								</tr>
								<tr>
									<td class="datos3">	
										Rechazadas:
									</td>
									<td align="center" class="input-upper-a">
										<bean:write name="autorizacionesHomeForm" property="totalRechazadas"/>
									</td>
									<td align="right" class="input-upper-a">
										<bean:write name="autorizacionesHomeForm" property="importeRechazadas" format="$ #,##0.00"/>
									</td>
									<td></td>
								</tr>
								<tr>
									<td class="datos3">	
										Activas:
									</td>
									<td align="center" class="input-upper-a">
										<bean:write name="autorizacionesHomeForm" property="totalActivas"/>
									</td>
									<td align="right" class="input-upper-a">
										<bean:write name="autorizacionesHomeForm" property="importeActivas" format="$ #,##0.00"/>
									</td>
									<td></td>
								</tr>
								<tr>
									<td class="datos3">	
										Juridico:
									</td>
									<td align="center" class="input-upper-a">
										<bean:write name="autorizacionesHomeForm" property="totalJuridico"/>
									</td>
									<td align="right" class="input-upper-a">
										<bean:write name="autorizacionesHomeForm" property="importeJuridico" format="$ #,##0.00"/>
									</td>
									<td class="input-upperc">(<bean:write name="autorizacionesHomeForm" property="indiceJuricico" format="#0.0 " />%)</td>
								</tr>
								<tr>
									<td class="datos3">	
										Impagadas:
									</td>
									<td align="center" class="input-upper-a">
										<bean:write name="autorizacionesHomeForm" property="totalImpagadas"/>
									</td>
									<td align="right" class="input-upper-a">
										<bean:write name="autorizacionesHomeForm" property="importeImpagadas" format="$ #,##0.00"/>
									</td>
									<td class="input-upperc">
										(<bean:write name="autorizacionesHomeForm" property="indiceImpagadas" format="#0.0 " />%)
									</td>
								</tr>
								
							</table>
						</fieldset>
					</td>
					<td width="4%"></td>
					<td width="50%" valign="top">
						<table width="100%" 
							style="width: 100%; border-style:ridge ; border-top-width: 3px; border-bottom: 3px; border-right: 3px; border-left: 3px;">
							<tr>
								<td>
									<table width="100%"  border="0">
										<logic:equal name="autorizacionesHomeForm" property="activarAprobacionCalidadCalifica"	value="true">
										<tr>
										<td width="60px" class="datos3">
										Aprob.Recons
									    </td>
										<td class="datos">
										<html:radio 
										property="modoAprobacion"  
										title="cambia tipo de modo" 
										onclick="jsColocaModoAprobacion(this)" 
										value="ACTIVO"/>
										</td>
										<td width="60px" class="datos3">
										Turna.Calidad
									    </td>
										<td class="datos">
										<html:radio 
										property="modoAprobacion"  
										title="cambia tipo de modo" 
										onclick="jsColocaModoAprobacion(this)" 
										value="INACTIVO"/>
										</td>
										</tr>
									    </logic:equal>
										<tr>
											<td width="60px" class="datos3">
												Calificación:
											</td>
											<td width="150px"  class="input-upper-a" align="left">
												<nested:select property="catStatusOperacion.cveStatus" onchange="jsCatalogoEstatus(this,'causaEstatusCanceladosRechazos')" styleId="catStatusOperacion.cveStatus">
													<nested:optionsCollection label="descripcion" value="cveStatus" property="estatusList" />
												</nested:select>
												 
												<logic:equal value="FISICA" name="autorizacionesHomeForm" property="tipoPersona">
													<nested:select property="comboTipoAprobacion" styleId="comboTipoAprobacion" >
													<html:option value="" key="seleccionar" />
														<nested:optionsCollection property="tipoAprobacionList"  label="descripcion" value="clave"/>
													</nested:select>
												</logic:equal>
												 
											</td>
											<td width="5px" align="left">
												<span class="Estilo3">*</span>
											</td>
											<td align="left">
												<html:link href="javaScript:jsExcepcionesCalif()" styleClass="boton" style="display:none"
																styleId="linkExcepciones">Excepciones</html:link>
											</td>
											
											<td  class="input-upper-a" align="left">
												<nested:select property="causaEstatusCanceladosRechazos" style="width:350px" styleId="causaEstatusCanceladosRechazos" multiple="true" >
													<nested:optionsCollection property="causaEstatusList"  label="descripcion" value="clave"/>
												</nested:select>
											</td>
											
											
										</tr>
									</table>
								</td>
							</tr>
							<tr>
								<td colspan="2">
								<div id="dvMotivosCanceladosRechazos" style="display: none;">
									<table width="100%" >
										<tr>
											<td  class="datos3">
												Motivo:
											</td>
											<td>
												<nested:select property="catMotivoExcepcion.idExcepcion"  styleId="catMotivoExcepcion.idExcepcion"
													size="4"  multiple="true" alt="Para seleccion multiple hacer ctrl+click">
														<nested:optionsCollection label="descripcion" value="idExcepcion" property="excepcionList" />
													</nested:select>
											</td>
											<td  class="datos3">
												Perfil:
											</td>
											<td>
												<nested:select property="catPerfilExcepcion.idPerfExcepcion"  styleId="catPerfilExcepcion.idPerfExcepcion">
														<nested:optionsCollection label="perfilExcepcion" value="idPerfExcepcion" property="perfilExcepcionList" />
												</nested:select>
											</td>
										</tr>
									</table>
								</div>
									
								</td>
							</tr>
							<tr>
								<td colspan="2">
									<table width="100%" border="1">
										<tr >
										<td >
										<table >
													<tr>
													<td  class="datos3">
														Observaciones:
													</td>
												</tr>
												<tr>
													<td  class="input-upper-a">
														<nested:textarea property="observacion" styleId="observacion"
														    cols="45" 
															rows="1"
															onblur="jsBorrarContenido();"	
														>
														</nested:textarea>
													</td>
												</tr>

												<tr>
													<td  class="datos3">
														Resultado del Estudio Socioeconimico:
													</td>
												</tr>
												<tr>
													<td  class="input-upper-a">
														<nested:textarea property="referenciasEstudio" cols="45" styleId="referenciasEstudio"
															rows="1"></nested:textarea>
													</td>
												</tr>
												
												<tr>
												<td  class="datos3">
														Referencias Personales:
												</td>
												</tr>
												<tr>
													<td  class="input-upper-a">
														<nested:textarea property="refenciasPersonales" cols="45" styleId="refenciasPersonales"
															rows="1"></nested:textarea>
													</td>
												</tr>
												<tr>
													<td  class="datos3">
														Referencias Laborales:
													</td>
												</tr>
												<tr>
													<td  class="input-upper-a">
														<nested:textarea property="referenciasLaborales" cols="45" styleId="referenciasLaborales"
															rows="1"></nested:textarea>
													</td>
												</tr>
												<tr>
													<td  class="datos3">
														Referencias Laborales del Obligado Solidario:
													</td>
												</tr>
												<tr>
													<td  class="input-upper-a">
														<nested:textarea property="referenciaasLabAval" cols="45" styleId="referenciaasLabAval"
															rows="1"></nested:textarea>
													</td>
												</tr>
												
												<logic:equal value="MORAL" name="autorizacionesHomeForm" property="tipoPersona">
												<tr>
													<td  class="datos3">
														Resultado Buro de Crédito:
													</td>
												</tr>
												<tr>
													<td  class="input-upper-a">
														<nested:textarea property="resultadoBuroMoral" cols="45" styleId="resultadoBuroMoral"
															rows="1"></nested:textarea>
													</td>
												</tr>
												</logic:equal>
												<logic:equal value="MORAL" name="autorizacionesHomeForm" property="tipoPersona">
												<tr>
													<td  class="datos3">
														Resultado verificaciones telefonicas:
													</td>
												</tr>
												<tr>
													<td  class="input-upper-a">
														<nested:textarea property="resultadoTelefonicoMoral" cols="45" styleId="resultadoTelefonicoMoral"
															rows="1"></nested:textarea>
													</td>
												</tr>
												</logic:equal>
										</table>
										</td>
										</tr>
										<tr>
										<td>
										<table>
											<tr>
											<td  class="datos3">
												Usuario:
											</td>
							
											<td class="input-upper">
												<nested:text name="autorizacionesHomeForm" property="catUsuario.usuario" styleId="catUsuario.usuario"/><span class="Estilo3">*</span>
											</td>
											
											<td  class="datos3"> 
												Password:</td>
											<td class="input-upper-a">
												<nested:password name="autorizacionesHomeForm" property="catUsuario.password" styleId="catUsuario.password"/><span class="Estilo3">*</span>
											</td>
										<td>
											<a href="#" type="button" class="boton" id="btnAceptar" onclick="javaScript:jsCalificar('Guardar');">Aceptar</a>
										</td>
										<td>&nbsp;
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
		<td>
		</td>
	</tr>
		</table>
	</td>
</tr>

				</table>
			</div>
			<html:hidden name="autorizacionesHomeForm" property="op"/>
			<html:hidden name="autorizacionesHomeForm" property="idProsOper"/>
			<html:hidden name="autorizacionesHomeForm" property="idPersona"/>
			<html:hidden name="autorizacionesHomeForm" property="prescriptor"/>
			<html:hidden name="autorizacionesHomeForm" property="mensajeExito"/>
			<html:hidden name="autorizacionesHomeForm" property="motivosSeleccionados"/>
			<html:hidden name="autorizacionesHomeForm" property="subOp" />
			<html:hidden name="autorizacionesHomeForm" property="modoAprobacion" styleId="modoAprobacion"/>
			<html:hidden name="autorizacionesHomeForm" property="activarAprobacionCalidadCalifica" styleId="activarAprobacionCalidadCalifica"/>
			
			
<!-- 		</html:form> -->
<!-- 	</body> -->

