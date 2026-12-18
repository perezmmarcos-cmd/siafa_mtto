<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>

function jsGuardarSimulador(){
	if(document.getElementById("cboPlazoExtendido").value == "---- Seleccionar ----" /*|| document.getElementById("tarifas").value == "---- Seleccionar ----"*/){
		alert("Selecciona los combos de nueva tarifa y nuevo plazo");
	} else{
		document.getElementById("op").value="generarSimulacion";
		mostrarMascara();
		document.forms[0].submit();	
	}
}

function jsGuardarSolicitud(){
	if(!confirm("Desea Generar Reestrucura de solicitud ? ")){
		return;
	}
	if(document.getElementById("cboPlazoExtendido").value == "---- Seleccionar ----"/* || document.getElementById("tarifas").value == "---- Seleccionar ----"*/){
		alert("Selecciona los combos de nueva tarifa y nuevo plazo");
	} else{
		document.getElementById("op").value="generarSolicitud";
		document.getElementById("cboPlazoExtendido").value;
		document.getElementById("tarifas").value;
		document.getElementById("fechaFinNuevoContrato").value;
		document.getElementById("mensualidadNormal").value;
		document.getElementById("mensualidadCovid").value;
		
		
		mostrarMascara();
		document.forms[0].submit();		
	}
}

function jsAutorizacion(){
	    window.open('<%=request.getContextPath()%>/CobranzaAutorizacionAction.do?idProsOper=<bean:write name="siafaForm" property="solicitudNuevo"/>','_blank','width='+650+', height='+400+', directores=no, toolbar=no, location=no, left='+((screen.width/2)-650/2)+'top='+((screen.heigth/2)-(400/2)));
}
function jsGuardarContrato(){
	if(!confirm("Desea Generar Reestrucura de contrato ? ")){
		return;
	}
	document.getElementById("op").value="generarContrato";
	mostrarMascara();
	document.forms[0].submit();
		
}

function jsGuardarFormalizacion(){
	document.getElementById("op").value="generarFormalizacion";
	mostrarMascara();
	document.forms[0].submit();	
}

function jsGenerarConvenio(){
		
		var idProsOper = document.getElementById('solicitudNuevo').value;
		
		window.open( "<%=request.getContextPath()%>/SolOperaFisicaPDF.do?op=init&idProsOper="+ idProsOper, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
	
	
		var surl = "<%=request.getContextPath()%>";
		surl += "/PagareReestructuraPDF.do";
		window.open(surl+"?op=init&idProsOper="+idProsOper,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=500,height=700");


		var sur2 = "<%=request.getContextPath()%>";
		sur2 += "/ConvenioReestructuraPDF.do";
		window.open(sur2+"?op=init&idProsOper="+idProsOper,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=500,height=700");


}

function jsGuardarActivacion(){
	if(!confirm("Desea Activar el contrato ? ")){
		return;
	}
	document.getElementById("op").value="generarActivacion";
	mostrarMascara();
	document.forms[0].submit();
}


function jsVerificarF5(){
	var tecla=window.event.keyCode;
	if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
	}
}



function jsDatosLaborales(){
var idProsOper = document.getElementById('solicitudNuevo').value;
var solicitud = document.getElementById('idProsOper').value;
	   cobranza.getLaboralReestructura(solicitud,function(result){
			   if(result == true){
			   				alert("Todavia no hay solicitud nueva");
			   }else if(result == false){
			   			var surl = "<%=request.getContextPath()%>";
						surl += "/LaboralesCobranzaReestructuraAction.do";
						window.open(surl+"?idProsOper="+<bean:write name="siafaForm" property="idProsOper"/>,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=500,height=700");
			   }
		});
}



function jsDomicilio(){
var idProsOper = document.getElementById('solicitudNuevo').value;
var solicitud = document.getElementById('idProsOper').value;

	   cobranza.getValidaDomicilioReestructura(solicitud,function(result){
			   if(result == true){
			   				alert("Todavia no hay solicitud nueva");
			   }else if(result == false){
							window.open('<%=request.getContextPath()%>/consultas/ActualizarDomicilio.do?idProsOper=<bean:write name="siafaForm" property="idProsOper"/>','_blank','width='+650+', height='+480+', directores=no, toolbar=no, location=no, scrollbars=1, left='+((screen.width/2)-650/2)+'top='+((screen.heigth/2)-(380/2)));
			   }
		});
}



function jsFormaPago(){

var idProsOper = document.getElementById('solicitudNuevo').value;
var solicitud = document.getElementById('idProsOper').value;
	   cobranza.getValidaDomicilioReestructura(solicitud,function(result){
			   if(result == true){
			   				alert("Todavia no hay contrato nuevo");
			   				
			   }else if(result == false){
    window.open('<%=request.getContextPath()%>/actualizaCotizador.do?idProsOper=<bean:write name="siafaForm" property="idProsOper"/>','_blank','width='+650+', height='+400+', directores=no, toolbar=no, location=no, left='+((screen.width/2)-650/2)+'top='+((screen.heigth/2)-(400/2)));
			   }
		});

}

function jsExpediente(){
		var idProsOper = document.getElementById('solicitudNuevo').value;
		var surl = "<%=request.getContextPath()%>";
		surl += "/consultas/ConsultaDocum.do";
		window.open(surl+"?idProsOper="+idProsOper,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=500,height=700");
}


function jsGuardarEnvioCobranza(){
	if(!confirm("Desea enviar correo ? ")){
		return;
	}
	document.getElementById("op").value="enviarCobranza";
	mostrarMascara();
	document.forms[0].submit();
}


function jsGuardarEnvioAnalisis(){
	if(!confirm("Desea enviar correo ? ")){
		return;
	}
	document.getElementById("op").value="enviarAnalisis";
	document.getElementById("comentarioAnalisis").value;
	mostrarMascara();
	document.forms[0].submit();
}

function jsLiberarFolio(){
	if(!confirm("Desea liberar folio ? ")){
		return;
	}
	document.getElementById("op").value="liberarFolio";
	document.getElementById("comentarioAnalisis").value;
	mostrarMascara();
	document.forms[0].submit();
}
 
function jsConsultarObservaciones(){
	var url = "<%=request.getContextPath()%>/ObservacionesCobranzaAction.do?";
	url += "idProsOper=" + document.getElementById('solicitudNuevo').value;
	window.open(url,"", "menubar=YES,resizable=YES,toolbar=YES,location=NO,width=500,height=500");
	
}




</script>
</head>
<body onLoad="iniciaMascara();"  onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">

<html:form method="POST" action="/ReestructuraCobranzaAction" enctype="multipart/form-data">
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
  	<tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center">Gestión de Reestructuras</td>
          </tr>
          <tr>
				<td class="Estilo3" align="left">
					<logic:messagesPresent>
						<html:messages id="error">
							<bean:write name="error" />
						</html:messages>
					</logic:messagesPresent>
				</td>
			</tr>
			<tr>
				<td class="mensaje" align="left">
					<logic:messagesPresent message="true">
						<html:messages id="message" message="true">
							<bean:write name="message" />
						</html:messages>
					</logic:messagesPresent>
				</td>
			</tr>
			<tr>
				<td class="mensaje" align="left">
							<bean:write name="siafaForm" property="mensajeReestructuras" />
				</td>
			</tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <br>
  
  
   <table width="100%" border="0">
				<tr>
				<td align="left">
				  <table border="0">
				  
				  <tr>
				  <td>
				   <table border="0">
							<tr>
							<td>
							<table border="2" cellspacing="0" cellpadding="0">
							<tr>
							<td align="center" width="100px" class="datos">
							Contrato Nuevo:
							</td>
							<td align="right" width="100px" class="datosNumero">
							<bean:write name="siafaForm" property="numeroContratoNuevo" format="$ ###,##0.00"/>
							</td>
							</tr>
							<tr>
							<td align="center" width="100px" class="datos">
							Solicitud Nuevo:
							</td>
							<td align="right" width="100px" class="datosNumero">
							<bean:write name="siafaForm" property="solicitudNuevo" format="$ ###,##0.00"/>
							</td>
							</tr>
							</table>
							</td>
							</tr>
					
					
							<tr>
							<td>
							<table border="0" cellspacing="0" cellpadding="0">
							<tr>
							<td align="center" width="100px" class="datos">
							Propietario:
							</td>
							<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="propietario" format="$ ###,##0.00"/></td>
							</tr>
							<tr>
							<td align="center" width="100px" class="datos">
							Estatus:
							</td>
							<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="estatus" format="$ ###,##0.00"/></td>
							</tr>
							</table>
							</td>
							</tr>
					
					</table>
					</td>
					<td>
					<table>
					<logic:equal name="siafaForm" property="botonFormalizacion" value="VISUALIZAR_OK">
								<tr>
								
								<td>
		   							<html:button styleId="Activar" value="Activar" property="save" styleClass="boton" onclick="jsGuardarActivacion()" />
		   						</td>	
								
								</tr>
					</logic:equal>			
					</table>
					
					</td>
					</tr>
					
					
							<tr>
							<td valign="top">
							
							<table border="0" cellspacing="0" cellpadding="0">
								<tr>
								   <td align="center" class="datosConFondo" colspan="2">Financiamiento</td>
		
								</tr>
								<logic:notEqual name="siafaForm" property="auto" value="0">
									<tr>
										<td align="center" width="100px" class="datos">Auto</td>
						            	<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="auto" format="$ ###,##0.00"/></td>
									</tr>
								</logic:notEqual>
								<logic:notEqual name="siafaForm" property="comisionApertura" value="0">
									<tr>
										<td align="center" width="100px" class="datos">Comisión Apertura</td>
						            	<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="comisionApertura" format="$ ###,##0.00"/></td>
									</tr>
								</logic:notEqual>
								<logic:notEqual name="siafaForm" property="accesorios" value="0">
									<tr>
										<td align="center" width="100px" class="datos">Accesorios</td>
						            	<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="accesorios" format="$ ###,##0.00"/></td>
									</tr>
								</logic:notEqual>
								<logic:notEqual name="siafaForm" property="localizador" value="0">
									<tr>
										<td align="center" width="100px" class="datos">Localizador</td>
						            	<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="localizador" format="$ ###,##0.00"/></td>
									</tr>
								</logic:notEqual>	
								<logic:notEqual name="siafaForm" property="garantiaExtendida" value="0">
									<tr>
										<td align="center" width="100px" class="datos">Garantia Extendida</td>
						            	<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="garantiaExtendida" format="$ ###,##0.00"/></td>
									</tr>
								</logic:notEqual>											
								<logic:notEqual name="siafaForm" property="seguroVidaFinan" value="0">
									<tr>
										<td align="center" width="100px" class="datos">Seguro Vida</td>
						            	<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="seguroVidaFinan" format="$ ###,##0.00"/></td>
									</tr>
								</logic:notEqual>
								<logic:notEqual name="siafaForm" property="seguroAutoFinan" value="0">
									<tr>
										<td align="center" width="100px" class="datos">Seguro Auto</td>
						            	<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="seguroAutoFinan" format="$ ###,##0.00"/></td>
									</tr>
								</logic:notEqual>																																
								<logic:notEqual name="siafaForm" property="otrosGastos" value="0">
									<tr>
										<td align="center" width="100px" class="datos">Seguro Externo</td>
						            	<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="otrosGastos" format="$ ###,##0.00" /></td>
									</tr>
								</logic:notEqual>
								<logic:notEqual name="siafaForm" property="asistenciaIntegral" value="0">
									<tr>
										<td align="center" width="100px" class="datos">Asistencia Integral</td>
						            	<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="asistenciaIntegral" format="$ ###,##0.00"/></td>
									</tr>
								</logic:notEqual>
								<logic:notEqual name="siafaForm" property="garantiaEstetica" value="0">
									<tr>
										<td align="center" width="100px" class="datos">Garantia Estetica</td>
						            	<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="garantiaEstetica" format="$ ###,##0.00"/></td>
									</tr>
								</logic:notEqual>
								<tr>
										<td align="center" width="100px" class="datos">Total</td>
						            	<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="totalFinanciado" format="$ ###,##0.00"/></td>
								</tr>
							</table>
					
						</td>
						
						
						
						
						
							
						<td>
						<table align="left" width="100px" class="datos"> 
						<tr>
						<td align="left" class="datosConFondo" colspan="3">_______________________________Nombre_Del_Cliente_Domicilio_Y_Telefono_______________________________</td>
						</tr>
						
						<tr>
						<td align="left" class="input-upper">
						<bean:write name="siafaForm" property="nombreCompleto" />
						</td>
						</tr>
						
						<tr>
						<td align="center">
						<logic:iterate name="siafaForm" property="domicilios" id="domicilioPerFisica">
								<logic:equal value="S" name="domicilioPerFisica" property="tipoDomicilio">
									<legend>
										Domicilio Actual
									</legend>
								</logic:equal>
								<logic:notEqual value="S" name="domicilioPerFisica" property="tipoDomicilio">
									<legend style="color: #383838">
										Domicilio Anterior
									</legend>
								</logic:notEqual>

								<table align="left" class="datos">
									<tr>
										<td class="input-upper">
											<logic:notEmpty name="domicilioPerFisica" property="domicilio.catTiposCalle">
												<bean:write name="domicilioPerFisica" property="domicilio.catTiposCalle.descripcion" ignore="true" />
											</logic:notEmpty>
											<bean:write name="domicilioPerFisica" property="domicilio.calle" />
											  No. Ext.
											<bean:write name="domicilioPerFisica" property="domicilio.numeroExt" />
											<logic:notEmpty name="domicilioPerFisica" property="domicilio.numeroInt">
											, No. Int. <bean:write name="domicilioPerFisica" property="domicilio.numeroInt" />
											</logic:notEmpty>
											,  Col.
											<logic:notEmpty name="domicilioPerFisica" property="cp">
												<bean:write name="domicilioPerFisica" property="cp.asenta" ignore="true" />
											</logic:notEmpty>
											<logic:equal name="domicilioPerFisica" property="domicilio.catEstados.cveEstado" value="9">
												, Del.
											</logic:equal>
											<logic:notEqual name="domicilioPerFisica" property="domicilio.catEstados.cveEstado" value="9">
												, Mpio.
											</logic:notEqual>
											<bean:write name="domicilioPerFisica" property="domicilio.catCiudades.descripcion" />
											¸ Edo.
											<bean:write name="domicilioPerFisica" property="domicilio.catEstados.descripcion" />
											¸ CP
											<bean:write name="domicilioPerFisica" property="domicilio.cp" />
										</td>
									</tr>
									<tr>
									
									<td>
			   							<html:button styleId="Domicilio" value="Domicilio" property="save" styleClass="boton" onclick="jsDomicilio()" />
			   						</td>	
									
									</tr>
								</table>
						</logic:iterate>
						</td>
						</tr>
						<tr>
						<td>
						<table>
									<legend align="center">
										Telefono
									</legend>								
									<tr>
									<td class="input-upper">
										<logic:iterate name="siafaForm"
											property="telefonos" id="telefonosOfi">
										(<bean:write name="telefonosOfi" property="lada" />)
										<bean:write name="telefonosOfi"
												property="telefono" /> 
										<bean:write name="telefonosOfi"
												property="extension" /> 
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
						</table>
						</td>
						
						
						
						
						
						
						
						
						
					   </tr>
					
					
						<tr>
						<td>
						<table border="0" cellspacing="0" cellpadding="0"> 
						<tr>
						<td align="center" class="datosConFondo" colspan="2">Estatus del Credito</td>
						</tr>
						<tr>
							<td align="center" width="100px" class="datos">Capital pendiente</td>
							<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="pendienteCapital" format="$ ###,##0.00"/></td>
						</tr>
						<!-- 
						<tr>
							<td align="center" width="100px" class="datos">Capital Vencido</td>
							<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="cobradoComisionInteres" format="$ ###,##0.00"/></td>
						</tr>
						<tr>
							<td align="center" width="100px" class="datos">Intereses Vencidos</td>
							<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="pendienteComisionInteres" format="$ ###,##0.00"/></td>
						</tr>
						 -->
						</table>
						</td>
						<td>
					<table>
					<tr>
					<td align="left" class="datosConFondo" colspan="3">Vehiculo</td>
					</tr>
					<tr>
					<td class="input-upper" colspan=2>
						<logic:notEmpty name="siafaForm"
								property="vehiculo.catTipoVehiculo">
							<bean:write name="siafaForm"
								property="vehiculo.catTipoVehiculo.descripcion" />
							 - 
						</logic:notEmpty>
						<logic:notEmpty name="siafaForm"
							property="vehiculo.catModelos">
							<bean:write name="siafaForm"
								property="vehiculo.catModelos.id.catMarcas.descripcion" />
						, 
						<bean:write name="siafaForm"
							property="vehiculo.catModelos.descripcion" />
						, 
						<bean:write name="siafaForm"
							property="vehiculo.catModelos.id.anio" />
						</logic:notEmpty>		
						 - 
						<logic:equal value="S" name="siafaForm"
							property="vehiculo.usado">
									   		USADO
									   </logic:equal>
						<logic:equal value="N" name="siafaForm"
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
						<bean:write name="siafaForm" property="cotizacion.valorVehiculo" format="$ #,##0.00" />
					</td>

				</tr>
				<tr>
					<td class="datos3" width="100px">
						<bean:message key="catalog.tarifas.enganche" />:
					</td>
					<td class="input-upper" width="100%">
						<bean:write name="siafaForm" property="cotizacion.enganche" format="$ #,##0.00" />
						(<bean:write name="siafaForm" property="porcentajeEnganche" format="#0.0" />%)
					</td>

				</tr>
				<tr>
					<td class="datos3" width="100px">
						<bean:message key="cattarifas.nombre" />:
					</td>
					<td class="input-upper" width="100%">
						<logic:present name="siafaForm"
							property="cotizacion.condicionesTarifa.catTarifas.nombre">
							<bean:write name="siafaForm"
								property="cotizacion.condicionesTarifa.catTarifas.nombre" />
						</logic:present>
						<logic:present name="siafaForm"
							property="cotizacion.condicionesTarifa.tasaBase">
									(<bean:write name="siafaForm"
								property="cotizacion.condicionesTarifa.tasaBase" /> %)
								</logic:present>
					</td>
				</tr>
				<tr>
					<td class="datos3" width="100px">
						<bean:message key="amortizacion.mensualidad" />:
					</td>
					<td class="input-upper" width="100%">
						<bean:write name="siafaForm"
							property="cotizacion.mensualidad"
							format="$ #,##0.00" />
					</td>
				</tr>
				<tr>
					<td class="datos3" width="80px">
						<bean:message key="autorizaciones.plazos" />:
					</td>
					<td class="input-upper" width="100%">
						<bean:write name="siafaForm"
							property="cotizacion.plazo" />
					</td>
				</tr>
					</table>
						</td>
						</tr>
					
					
					
						<tr>
						<td>
						<table border="0" cellspacing="0" cellpadding="0"> 
						<tr>
						<td align="center" class="datosConFondo" colspan="2">Diferimiento</td>
						</tr>
						<tr>
						<td align="center" width="100px" class="datos">Diferido Inicial</td>
						<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="origenComisionInteres" format="$ ###,##0.00"/></td>
						</tr>
						<tr>
							<td align="center" width="100px" class="datos">Diferido Cobrado</td>
							<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="cobradoComisionInteres" format="$ ###,##0.00"/></td>
						</tr>
						<tr>
							<td align="center" width="100px" class="datos">Diferido Pendiente</td>
							<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="pendienteComisionInteres" format="$ ###,##0.00"/></td>
						</tr>
						<!-- 
						<tr>
							<td align="center" width="100px" class="datos">Deuda</td>
							<td align="right" width="100px" class="datosNumero"><bean:write name="siafaForm" property="totalDeuda" format="$ ###,##0.00"/></td>
						</tr>
						 -->
						</table>
						</td>
						
						<td>
					<table>
					<tr>
					<td align="left" class="datosConFondo" colspan="2">Datos Laborales</td>
					</tr>
					
					<tr>
					<td class="input-upper" colspan="4">
						<bean:write name="siafaForm" property="laboralesAnterioresViejosInactivo"/>
			   		</td>		
					</tr>
					<tr>
					<td class="input-upper"  colspan="4">
						<bean:write name="siafaForm" property="laboralesAnterioresViejosInactivoDirecion"/>
			   		</td>		
					</tr>
					
					<tr>
					
					<td>
			   				<html:button styleId="Laborales" value="Laborales" property="save" styleClass="boton" onclick="jsDatosLaborales()" />
			   		</td>
			   	
			   		</tr>
					
					
					
					
					<logic:iterate name="siafaForm" property="empleos" id="empleoMap">
				   <tr>
					<td class="datos3" width="10%">
						<bean:message key="empleos.place" />
						:
					</td>
					<td class="input-upper" width="40%">
						<bean:write name="empleoMap"
							property="value.empleo.puesto" />
					</td>
					<td class="datos3" width="10%">
						<bean:message key="cattarifas.antiguedad" />
						:
					</td>
					<td class="input-upper" width="40%">
						
						(
						<bean:write name="empleoMap"
							property="value.empleo.aniosLaborados" />
						 Años
						<bean:write name="empleoMap"
							property="value.empleo.mesesLaborados" />
						 Meses
						)
					</td>
				</tr>
				
				<tr>
					<td class="datos3" width="10%">
						<bean:message key="comision.contrato" />
					</td>
					<td class="input-upper" width="40%">
						<logic:present name="empleoMap"
							property="value.empleo.catTiposContrato">
							<bean:write name="empleoMap"
								property="value.empleo.catTiposContrato.descripcion" />
						</logic:present>
					</td>
					<td class="datos3" width="10%">
						<bean:message key="empleos.giro" />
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
						<bean:message key="empleos.empresa" />
						:
					</td>
					<td class="input-upper" width="40%">
						<bean:write name="empleoMap"
							property="value.empleo.nombre" />
					</td>
					<td class="datos3" width="10%">
						<bean:message key="empleos.actividad" />
						:
					</td>
					<td class="input-upper" width="40%">
						<bean:write name="empleoMap"
							property="value.empleo.giro" />
					</td>
				</tr>
				</logic:iterate>
				</table>
				</td>
						</tr>
			
					
					
						<tr>
						<td>
						<table border="0" cellspacing="0" cellpadding="0"> 
						<tr>
						<td align="center" class="datosConFondo" colspan="2">Simulador y Condiciones Reestructura</td>
						</tr>
						<tr>
							<td align="center" width="100px" class="datos">Incremento Plazo</td>
							<td align="right" width="100px" class="datosNumero">
														<html:select property="cboPlazoExtendido" styleId="cboPlazoExtendido">
														<html:option value="---- Seleccionar ----"></html:option>
														<html:optionsCollection property="plazoExtendidoLista" label="descripcion" value="clave"  />
														</html:select>
							</td>
						</tr>
						<tr>
							<td align="center" width="100px" class="datos">Nueva Tasa</td>
							<td align="right" width="100px" class="datosNumero">
																<html:select property="tarifas" styleId="tarifas" style="Width:300px;" onchange="jsTarifas()">
																	<html:option value="DEFAULT_TARIFA_ORIGEN"></html:option>
																	<html:optionsCollection property="listaTarifas" label="descripcion" value="clave" />
																</html:select>
							</td>
						</tr>
						<tr>
							<td align="center" width="100px" class="datos">
							Fecha Vto:
							</td>
							<td align="right" width="100px" class="datosNumero">
							<bean:write name="siafaForm" property="fechaFinNuevoContrato"/>
							</td>
						</tr>
						<tr>
							<td align="center" width="100px" class="datos">
							Mensualidad Normal Simulada:
							</td>
							<td align="right" width="100px" class="datosNumero">
							<bean:write name="siafaForm" property="mensualidadNormal" format="$ ###,##0.00"/>
							</td>
						</tr>
						<tr>
							<td align="center" width="100px" class="datos">
							Mensualidad Covid Simulada:
							</td>
							<td align="right" width="100px" class="datosNumero">
							<bean:write name="siafaForm" property="mensualidadCovid" format="$ ###,##0.00"/>
							</td>
						</tr>
						<!-- 
						<tr>
						<td align="center" class="datosConFondo" colspan="2">Simulador y Condiciones Reestructura</td>
						</tr>
						 -->
						<tr>
						
							<td align="center" width="100px" class="datos">
							Nuevo Plazo Simulada:
							</td>
							<td align="right" width="100px" class="datosNumero">
							<bean:write name="siafaForm" property="plazoReestrucuturaTxt"/>
							</td>
				
						</tr>
						<tr>
							<td align="center" width="100px" class="datos">
							Nueva Tasa Simulada:
							</td>
							<td align="right" width="100px" class="datosNumero">
							<bean:write name="siafaForm" property="tarifaReestructuraTxt"/>
							</td>
						</tr>
						
						
						</table>
						<table border="0" cellspacing="0" cellpadding="0"> 
						<logic:equal name="siafaForm" property="botonCobranza" value="VISUALIZAR_OK">
							<tr>
							
							<td>
	   							<html:button styleId="Simulador" value="Simulador" property="save" styleClass="boton" onclick="jsGuardarSimulador()" />
	   						</td>
	   						
	   						<td>
	   							<html:button styleId="Expediente" value="Expediente" property="save" styleClass="boton" onclick="jsExpediente()" />
	   						</td>
							
							</tr>
						</logic:equal>
					    </table>
						</td>
						<td>
						<table>
								<tr>
								<td align="left" class="datosConFondo" colspan="2">Ingresos</td>
								</tr>
				
								<tr>
								  
							   	   <td align="center" width="100px" class="datos">
								   Brutos:
								   </td>
								   <td>
								   		<nested:text name="siafaForm" property="brutosTxt" styleId="brutosTxt" styleClass="input-upper" size="10" maxlength="80"  onkeypress="return KeyPressNum2(10,2,this)"
			                            onfocus="this.value=strQuitaComas(this.value)"  onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" />
								   </td>
								   </tr>
								   
								   <tr>
							   	   <td align="center" width="100px" class="datos">
								   Neto:
								   </td>
								   <td>
								   		<nested:text name="siafaForm" property="netoTxt" styleId="netoTxt" styleClass="input-upper" size="10" maxlength="80" onkeypress="return KeyPressNum2(10,2,this)"
			                            onfocus="this.value=strQuitaComas(this.value)"  onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" />
								   </td>
								   </tr>
								   
								   <tr>
								   <td align="center" width="100px" class="datos">
								   Variable:
								   </td>
								   <td>
								   <nested:text name="siafaForm" property="variableTxt" styleId="variableTxt" styleClass="input-upper" size="10" maxlength="80" onkeypress="return KeyPressNum2(10,2,this)"
			                            onfocus="this.value=strQuitaComas(this.value)"  onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" />
								   <nested:text name="siafaForm" property="ingresoBienRaizOtroConceptoTxt" styleId="ingresoBienRaizOtroConceptoTxt" styleClass="input-upper" size="10" maxlength="80" onkeypress="keyPressStr2(1);" />
								   </td>
								   </tr>
								   
								   <tr>
								   <td align="center" width="100px" class="datos">
								   Otros Ingresos:
								   </td>
								   <td>
								   	<nested:text name="siafaForm" property="otrosIngresosTxt" styleId="otrosIngresosTxt" styleClass="input-upper" size="10" maxlength="80" onkeypress="return KeyPressNum2(10,2,this)"
			                            onfocus="this.value=strQuitaComas(this.value)"  onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" />
								   <nested:text name="siafaForm" property="ingresoOtroConceptoTxt" styleId="ingresoOtroConceptoTxt" styleClass="input-upper" size="10" maxlength="80" onkeypress="keyPressStr2(1);" />
								   </td>
								   </tr>
								   
						   			<tr>
						   			<td>
						   			<html:button styleId="Pago" value="Pago" property="save" styleClass="boton" onclick="jsFormaPago()" />
						   			</td>				
									</tr>
				</table>
				<table>
											<tr>
												 <td width="100px" class="datos"><bean:message key="ConsultaD.banco"/></td>
									             <td width="100px" class="datosDinamicos3" colspan="2"><bean:write name="siafaForm" property="txtBanco"/></td>
											 </tr>
											 <tr>
												 <td width="100px" class="datos"><bean:message key="ConsultaD.cuenta"/></td>
									             <td width="100px" class="datosDinamicos3" colspan="2"><bean:write name="siafaForm" property="txtCuenta"/></td>     
											 </tr>	

											<logic:equal name="siafaForm" property="botonCobranza" value="VISUALIZAR_OK">
												<tr>
												
													<td>
							   							<html:button styleId="1_Solicitud" value="1_Solicitud" property="save" styleClass="boton" onclick="jsGuardarSolicitud()" />
							   						</td>		
							   						
							   						<td>
							   							<html:button styleId="2_Autoriza" value="2_Autoriza" property="save" styleClass="boton" onclick="jsAutorizacion()" />
							   						</td>	
													
													<td>
							   							<html:button styleId="3_Contrato" value="3_Contrato" property="save" styleClass="boton" onclick="jsGuardarContrato()" />
							   						</td>	
							   						

												</tr>
												<tr>
												
													<td>
							   							<html:button styleId="4_Convenio" value="4_Convenio" property="save" styleClass="boton" onclick="jsGenerarConvenio()" />
							   						</td>	
													
													<td>
							   							<html:button styleId="5_Enviar" value="5_Enviar" property="save" styleClass="boton" onclick="jsGuardarFormalizacion()" />
							   						</td>	
													<td>
							   							<html:button styleId="6_Obs" value="6_Obs" property="save" styleClass="boton" onclick="jsConsultarObservaciones()" />
							   						</td>	
													
												</tr>
											</logic:equal>
											</table>
											</td>
											</tr>
				<tr>

				</tr>
					
					<tr>
					<td>				

					</td>
					</tr>
					
					
					
					
					
					
					
				</table>
			</td>
		</tr>
		
		<logic:equal name="siafaForm" property="botonAnalisis" value="">
		<tr>
		<td>
		<table>
		<tr>
		<td>
		Enviar comentario por correo a Cobranza:
		</td>
		<td>
			<html:button styleId="correo" value="correo" property="save" styleClass="boton" onclick="jsGuardarEnvioAnalisis()" />
		</td>
		</tr>
		<tr>
		<td>
			<nested:textarea name="siafaForm" property="comentarioAnalisis"  styleId="comentarioAnalisis"  cols="100" rows="5"/>
		</td>
		</tr>
		<tr>
		<td>
			<html:button styleId="liberarFolio" value="liberarFolio" property="save" styleClass="boton" onclick="jsLiberarFolio()" />
		</td>
		</tr>
		</table>
		</td>
		</tr>
		</logic:equal>


		<logic:equal name="siafaForm" property="botonCobranza" value="VISUALIZAR_OK">
		<tr>
		<td>
		<table>
		<tr>
		<td>
		Enviar comentario por correo a Analisis :
		</td>
		<td>
			<html:button styleId="correo" value="correo" property="save" styleClass="boton" onclick="jsGuardarEnvioCobranza()" />
		</td>
		</tr>
		<tr>
		<td>
			<nested:textarea name="siafaForm" property="comentarioCobranza"  styleId="comentarioCobranza"  cols="100" rows="5"/>
		</td>
		</tr>
		</table>
		</td>
		</tr>
		</logic:equal>

	</table> 
	
	 
	 

  <html:hidden name="siafaForm" property="op" styleId="op"/>
  <html:hidden name="siafaForm" property="idProsOper" styleId="idProsOper"/>
  <html:hidden name="siafaForm" property="solicitudNuevo" styleId="solicitudNuevo"/>
  <html:hidden name="siafaForm" property="mensualidadCovid" styleId="mensualidadCovid"/>
  <html:hidden name="siafaForm" property="mensualidadNormal" styleId="mensualidadNormal"/>
  <html:hidden name="siafaForm" property="fechaFinNuevoContrato" styleId="fechaFinNuevoContrato"/>
  <html:hidden name="siafaForm" property="botonCobranza" styleId="botonCobranza"/>
  <html:hidden name="siafaForm" property="comentarioAnalisis" styleId="comentarioAnalisis"/>
  
  
</html:form>
</div>

</body>
</html>
