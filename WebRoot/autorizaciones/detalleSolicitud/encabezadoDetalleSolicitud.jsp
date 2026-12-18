<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/procesosActivos.js"></script>  
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<script language="javascript">
var windExcepcionEncab;

	function jsExcepcionesEncab(){
		var idProsOper =document.getElementById('solicitud.cliente.idProsOper').value;
		var estatus='';
		var origen= 'encabezado';
		
		var uri='excepciones.do?idProsOper='+idProsOper + '&catStatusOperacion.cveStatus=' +estatus + '&origen=' +origen;
		linkTreeEncab(uri);
		windExcepcionEncab.show().focus();
		
	}
	
	function ventanaExcepcionesEncab(url){
    	return new Ext.Window({
                layout      : 'fit',
                width       : 600,
                autoScroll	: true,
                closable: false,
                closeAction: 'hide',                
                height      : 400,                             	
                y			: 200,              
                x			: 400,
                modal		: true,             
                draggable	: true,
                expandOnShow  : true ,              
           		html: '<iFrame src="'+url+'" name="treeWindEncab" id="treeWindEncab"   style="width: 100%; height: 100%;" frameborder="0"></iFrame>' ,  
                buttons: [{
								text     : 'Guardar',
		                   		handler  : function(){treeWindEncab.jsEnviar('Guardar');
		                   		}
                			},
                   			{
				                text     : 'Borrar',
				               	handler  : function(){ treeWindEncab.jsEnviar('Eliminar');}
		            		},
		                   	{
				                text     : 'Cerrar',
				               	handler  : function(){ windExcepcionEncab.hide();}
				            }
		            	]  
            });
    }
	function jsCloseExcepcion(){
		windExcepcionEncab.hide();	
	}
	function linkTreeEncab(uri){
		if(!windExcepcionEncab){
			windExcepcionEncab=ventanaExcepcionesEncab(uri);
		}
		else if(windExcepcionEncab){
			var iframe = Ext.get('treeWindEncab');
            iframe.dom.src =uri;
		}
	}
</script>

<script language="javascript">

	var windCalificar;

	function jsCalificar(){		
		var idProsOper =document.getElementById('solicitud.cliente.idProsOper').value;
		var idPersona =document.getElementById('cliente.idPersona').value;
		var uri='calificacion.do?idProsOper=' + idProsOper + '&idPersona=' + idPersona + '&prescriptor=' + autorizacionesHomeForm.prescriptor.value;
		linkTree1(uri);
		windCalificar.show().focus();
	}
	
	function jsCloseCalificar(){
		windCalificar.hide();	
	}
	
	function consultaPorCriterio(){
		windCalificar.hide();
		document.forms[0].target = '_self';
		document.forms[0].op.value = 'Redireccionar';
		mostrarMascara();			
		document.forms[0].submit();	
	}

	function generateWin1(url){
    	return new Ext.Window({
                layout      : 'fit',
                width       : 1110,
                height      : 600,
                y			: 10,
                closable	: true,
                closeAction: 'hide',
                plain       : true,
                modal		: true,
                draggable	: false,
                expandOnShow  : true,
                html: '<iFrame src="'+url+'" name="windCalificar" id="windCalificar"   style="width: 1100px; height: 600px;" frameborder="0"></iFrame>'
            });
    }
	
	function linkTree1(uri){
		
		if(!windCalificar){
			windCalificar=generateWin1(uri);
		}
		else if(windCalificar){
			var iframe = Ext.get('windCalificar');				  		 	
	            iframe.dom.src =uri;
		}
	}
	
	function jsPldAutorizaciones(){
	window.open('<%=request.getContextPath()%>/DictamenPldAction.do?op=init&idProsOper=<bean:write name="autorizacionesHomeForm" property="solicitud.cliente.idProsOper" />',"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
	}
	
	function jsPldConsulta(){
	document.location.href = '<%=request.getContextPath()%>/ConsultaPldAction.do?op=init&idProsOper=<bean:write name="autorizacionesHomeForm" property="solicitud.cliente.idProsOper" />'
	}
	
	function jsExpediente(){
		var idProsOper = document.getElementById('solicitud.cliente.idProsOper').value;
		var surl = "<%=request.getContextPath()%>";
		surl += "/consultas/ConsultaDocum.do";
		window.open(surl+"?idProsOper="+idProsOper,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=1300,height=700");
		
	}
	
	function jsCalidadDatos(){
			document.getElementById("solicitud.cliente.idProsOper").value;
			document.getElementById("op").value="estatusCalidad";
			mostrarMascara();
			document.forms[0].submit();
	}
	
	function jsDiasObservaciones(){
			document.getElementById("solicitud.cliente.idProsOper").value;
			document.getElementById("op").value="diasObservaciones";
			mostrarMascara();
			document.forms[0].submit();
	}
	
	function jsReestructura(){
		var idProsOper = document.getElementById('solicitud.cliente.idProsOper').value;
		var surl = "<%=request.getContextPath()%>";
		surl += "/ReestructuraCobranzaAction.do";
		window.open(surl+"?solicitudNuevo="+idProsOper,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=800,height=700");
	
	}
	
	function jsAprobacionReestructurasNormal(){
		if(!confirm("Desea mandar Aprobacion de Analsis para Reestructura Normal ? ")){
			return;
		}
		document.getElementById("solicitud.cliente.idProsOper").value;
		document.getElementById("op").value="aprobacionReestructurasNormal";
		mostrarMascara();
		document.forms[0].submit();
	}
	
	function jsAprobacionReestructurasExcepcion(){
		if(!confirm("Desea mandar Aprobacion de Analsis para Reestructura con Excepcion ? ")){
			return;
		}
		document.getElementById("solicitud.cliente.idProsOper").value;
		document.getElementById("op").value="aprobacionReestructurasExcepcion";
		mostrarMascara();
		document.forms[0].submit();
	}
	
	
	
	function jsReporteOperacion(){
		cobranza.getValidaFechaGenerica(document.getElementById("fechaInicioreporteRiesgo").value,document.getElementById("fechaFinreporteRiesgo").value,function(result){
				if(result != '') {
	                	alert(result);
                } else {
						document.getElementById("fechaInicioreporteRiesgo").value;
						document.getElementById("fechaFinreporteRiesgo").value;
						document.getElementById("op").value="reporteOperacion";
						document.forms[0].submit();
                }
		});
	
	}

	function jsAnalisis(){
		var url = "<%=request.getContextPath()%>/AnalisisCredito.do?";
        url += "idProsOper=" + document.getElementById("solicitud.cliente.idProsOper").value;
		window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO,width=1400,height=400");
	}
	
	function jsReferidos(){
			document.getElementById("solicitud.cliente.idProsOper").value;
			document.getElementById("op").value="referidos";
			mostrarMascara();
			document.forms[0].submit();
	}
	
	function jsEstudioSocioeconomico(){
		var url = "<%=request.getContextPath()%>/EstudioSocioeconomicoAction.do?";
        url += "idProsOper=" + document.getElementById("solicitud.cliente.idProsOper").value;
		window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO,width=700,height=200");
	}
	
	function jsCatalogoScoring(){
		var url = "<%=request.getContextPath()%>/CatalogoScoringAdminAction.do?";
        url += "idProsOper=" + document.getElementById("solicitud.cliente.idProsOper").value;
		window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO,width=700,height=200");
	}
	
	function jsListasNegras(){
		window.open("<%=request.getContextPath()%>/ListasNegrasBusquedaAction.do?idProsOper="+document.getElementById("solicitud.cliente.idProsOper").value,"", "width=900,height=600,scrollbars=YES,modal=yes");
	}
	
	function jsCancelaMasivas(){
		window.open("<%=request.getContextPath()%>/solicitud/cancelacionSolicitudes.do?op=init","", "width=800,height=400,scrollbars=YES,modal=yes");
	}
	
</script>
<tr>
	<td align="center" class="SubTit" width="100%">
		<bean:message key="Autorizaciones.DetalleSolicitud.Titulo" />
	</td>
</tr>
<tr>
	<td height="8px"></td>
</tr>
<tr>
	<td width="100%">
		<table width="100%" border="0">
			<tr>
				<td width="10px"></td>
				<td>
					<table width="100%" border="0">
						
						<tr>
							<td class="datos3" valign="top" width="5%">
								<bean:message key="autorizaciones.encabezado.prescriptor" />
								:&nbsp;
							</td>
							<td class="input-upper" valign="top" width="25%">
								<bean:write name="autorizacionesHomeForm" property="prescriptor" />
							</td>
							<td class="datos3" valign="top" width="5%">
								<bean:message key="autorizaciones.encabezado.oficina" />
								:
							</td>
							<td class="input-upper" valign="top" width="10%">
								<bean:write name="autorizacionesHomeForm" property="oficina" />
							</td>
							<td class="datos3" valign="top" width="5%">
								<bean:message key="autorizaciones.encabezado.asesor" />
								:
							</td>
							<td class="input-upper" valign="top" colspan="2">
								<bean:write name="autorizacionesHomeForm" property="asesor" />
							</td>
							<td align="right" width="20%">
								<logic:notEqual value="true" name="autorizacionesHomeForm" property="mostrarCalificar">
									<botonTag:boton action="Excepciones" id="btnExcepcion" call='JavaScript:jsExcepcionesEncab();' page="pgDetalleOpera" key="btnExcepcion" name="autorizacionesHomeForm" />

								</logic:notEqual>
							</td>
							<td align="right">
							<logic:notEqual value="true" name="autorizacionesHomeForm" property="botonListasNegrasVisible">
							<a href="javaScript: jsListasNegras()">
		                        <img src="<%=request.getContextPath()%>/images/buscar.gif" >
		                    </a>
							</logic:notEqual>
							</td>
							
							<td align="center">
							<a href="javaScript: jsCancelaMasivas()">
		                        Cancela: <img src="<%=request.getContextPath()%>/images/imgderecha.gif" >
		                    </a>
							</td>
							
						</tr>
						<tr>
							<td class="datos3" valign="top">
								<bean:message key="autorizaciones.encabezado.cliente" />
								:
							</td>
							<td class="input-upper" valign="top">
								<bean:write name="autorizacionesHomeForm"
									property="solicitud.cliente.nombreCompletoN" />
							</td>
							<td class="datos3" valign="top">
								<bean:message key="autorizaciones.encabezado.solicitud" />
								:
							</td>
							<td class="input-upper" valign="top">
								<bean:write name="autorizacionesHomeForm" property="solicitud.cliente.idProsOper" />
							</td>
							<td class="datos3" valign="top">
								<bean:message key="autorizaciones.encabezado.estatus" />
								:
							</td>
							<td class="input-upper" valign="top">
								<bean:write name="autorizacionesHomeForm"
									property="solicitud.cliente.prospectoOperaciones.catStatusOperacion.descripcion" />
							</td>
							<td valign="top" colspan="2">
								<table cellpadding="0" cellspacing="0" border="0" width="100%">
									<tr>
										<td class="datos3" valign="top" width="35%">
											<bean:message
												key="autorizaciones.encabezado.fechadeSolicitud" />
											:
										</td>
										<td class="input-upper" valign="top">
											<bean:write name="autorizacionesHomeForm"
												property="solicitud.cliente.prospectoOperaciones.fechaEntrada" formatKey="formato.fechas" />
										</td>
									</tr>
								</table>
							</td>
							
							<td>
								  <botonTag:boton action="Scoring" id="btnScoringCat" call='JavaScript:jsCatalogoScoring();' page="pgDetalleOpera" key="btnScoringCat" name="autorizacionesHomeForm" />
					 		</td>
					 	
 							<logic:equal name="autorizacionesHomeForm" property="visibleEstudioSocioeconomico" value="ACTIVO" >
 							<td >
					 			 <botonTag:boton action="Estudio" id="btnEstudioSocio" call='JavaScript:jsEstudioSocioeconomico();' page="pgDetalleOpera" key="btnPld" name="autorizacionesHomeForm" />
							</td>
 							</logic:equal>
						
							<td >
					 			 <botonTag:boton action="CD" id="btnExpediente" call='JavaScript:jsCalidadDatos();' page="pgDetalleOpera" key="btnExpediente" name="autorizacionesHomeForm" />
							</td>
							
							<td class="datos3">
								<nested:write name="autorizacionesHomeForm" property="mensajeEnvioCalidadDatos" />
							</td>
							
							<td>
					 			 <botonTag:boton action="PLD" id="btnPld" call='JavaScript:jsPldAutorizaciones();' page="pgDetalleOpera" key="btnPld" name="autorizacionesHomeForm" />
							</td>
							
							<td >
					 			 <botonTag:boton action="EXP" id="btnExpediente" call='JavaScript:jsExpediente();' page="pgDetalleOpera" key="btnExpediente" name="autorizacionesHomeForm" />
							</td>
							
							<td >
					   			 <nested:text name="autorizacionesHomeForm" property="diasParametro" styleId="diasParametro" styleClass="input-upper" size="5" maxlength="5"  onkeypress="return KeyPressNum2(10,2,this)"
		                         onblur="jsValidaNegativo(this);" />
							</td>
							<td >
					 			 <botonTag:boton action="Dias" id="btnExpediente" call='JavaScript:jsDiasObservaciones();' page="pgDetalleOpera" key="btnExpediente" name="autorizacionesHomeForm" />
							</td>
							
						</tr>
						
						<tr>
							<td width="100%" colspan="8">
								<table width="100%">
									<tr>
										<td width="25%">
											<table width="100%" cellpadding="0" cellspacing="0">
												<tr>
													<td class="datos3" valign="top" width="120px" align="left">
														<bean:message key="autorizaciones.encabezado.saldoInsolutoVigentes" />:
													</td>
													<td class="input-upper" valign="top" align="right">
														<bean:write name="autorizacionesHomeForm" property="importeInsolutoOperacionesVigentes" format="$ ###,##0.00" />
													</td>
												</tr>
											</table>
										</td>	
										<td width="25%">
											<table width="100%" cellpadding="0" cellspacing="0">
												<tr>
													<td class="datos3" valign="top" width="95px" align="left">
														<bean:message key="autorizaciones.encabezado.saldoAprobadas" />:
													</td>
													<td class="input-upper" valign="top" align="right">
														<bean:write name="autorizacionesHomeForm" property="importeSolicitudesAprobadas" format="$ ###,##0.00" />
													</td>
												</tr>
											</table>
										</td>
										<td width="25%">
											<table width="100%" cellpadding="0" cellspacing="0">
												<tr>
													<td class="datos3" valign="top" width="95px" align="left">
														<bean:message key="autorizaciones.encabezado.impagadosTitular" />:
													</td>
													<td class="input-upper" valign="top" align="right">
														<bean:write name="autorizacionesHomeForm" property="importeImpagadosTitular" format="$ ###,##0.00" />
													</td>
												</tr>
											</table>
										</td>
										<td width="25%">
											<table width="100%" cellpadding="0" cellspacing="0">
												<tr>
													<td class="datos3" valign="top" width="95px" align="left">
														<bean:message key="autorizaciones.encabezado.impagadosAvales" />:
													</td>
													<td class="input-upper" valign="top" align="right">
														<bean:write name="autorizacionesHomeForm" property="importeImpagadosAvales" format="$ ###,##0.00" />
													</td>
												</tr>
											</table>
										</td>
									</tr>
								</table>
							</td>
						</tr>	
							
					</table>
					
					<table align="center" >
						 <tr>
							 <logic:notEqual value="true" name="autorizacionesHomeForm" property="botonListasNegrasVisible">
							<td class="LabelVerde">
								<bean:write name="autorizacionesHomeForm" property="mensajeDetermina" />
							</td>
							</logic:notEqual>
						</tr>
						<tr>
							<logic:notEqual value="true" name="autorizacionesHomeForm" property="botonListasNegrasVisible">
							<td class="LabelRed">
								<bean:write name="autorizacionesHomeForm" property="mensajeListasNegras" />
							</td>
							</logic:notEqual>
						</tr>
					</table>
					
					<table align="right" >
							<tr>
							<td></td>
						
							<td>
							<table>
							<tr>
							
							<td align="right" width="30%">
							<logic:equal name="autorizacionesHomeForm" property="visibleReestructura" value="ACTIVO" >
					 			 <botonTag:boton action="AprobReesNormal" id="btnExpediente" call='JavaScript:jsAprobacionReestructurasNormal();' page="pgDetalleOpera" key="btnExpediente" name="autorizacionesHomeForm" />
							</logic:equal>
							</td>
							<td align="right" width="30%">
							<logic:equal name="autorizacionesHomeForm" property="visibleReestructura" value="ACTIVO" >
					 			 <botonTag:boton action="AprobReesExcep" id="btnExpediente" call='JavaScript:jsAprobacionReestructurasExcepcion();' page="pgDetalleOpera" key="btnExpediente" name="autorizacionesHomeForm" />
							</logic:equal>
							</td>
							<td align="right" class="LabelRed" width="30px">
								<nested:write name="autorizacionesHomeForm" property="aprobacionEstatusReestructura" />
							</td>
							<td align="right" width="30%">
							<logic:equal name="autorizacionesHomeForm" property="visibleReestructura" value="ACTIVO" >
								<botonTag:boton action="Reestructura" id="btnExpediente" call='JavaScript:jsReestructura();' page="pgDetalleOpera" key="btnExpediente" name="autorizacionesHomeForm" />
							</logic:equal>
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
	<td height="8px"></td>
</tr>

						  <logic:equal value="OFICINA MULTIOF" name="autorizacionesHomeForm" property="oficina">
						  <tr>
						  <td>
						  <table width="70%" border="0">
						  <tr>
						  
						    <td class="datos3" align="left">
								Ejecutivo Especializado:
							</td>
						    <td align="left" >
					   			 <nested:text name="autorizacionesHomeForm" property="ejecutivoCI" styleId="ejecutivoCI" styleClass="input-upper" 
					   			 size="50" maxlength="50"  
		                         onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
							</td>	
							
							<td class="datos3" align="left">
								Sucursal:
							</td>
							<td align="left" width="10%">
					   			 <nested:text name="autorizacionesHomeForm" property="sucursalCI" styleId="sucursalCI" 
					   			 styleClass="input-upper" size="20" maxlength="20"  
					   			 onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
							</td>
							
							
							<td class="datos3" align="left">
								Regional:
							</td>
							<td align="left" width="10%">
					   			 <nested:text name="autorizacionesHomeForm" property="regionalCI" 
					   			 styleId="regionalCI" styleClass="input-upper" size="20" maxlength="20"  
					   			 onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
							</td>
							<td align="left" width="10%">
					 			 <botonTag:boton action="Referidos" id="btnExpediente" call='JavaScript:jsReferidos();' page="pgDetalleOpera" key="btnExpediente" name="autorizacionesHomeForm" />
							</td>  
							
							
						  </tr>
						  </table>
						  </td>
						
						</tr>
						</logic:equal>
<html:hidden name="autorizacionesHomeForm" property="mostrarReporteOperacion"/>
<html:hidden name="autorizacionesHomeForm" property="prescriptor"/>
<nested:hidden name="autorizacionesHomeForm" property="cliente.id.rfc"/>
<nested:hidden name="autorizacionesHomeForm" property="cliente.id.tipoSolicitante" />
<nested:hidden name="autorizacionesHomeForm" property="cliente.tipoPersona" />
<nested:hidden name="autorizacionesHomeForm" property="cliente.idPersona" />



