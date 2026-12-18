
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>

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
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsSubmit(op){
  siafaForm.op.value = op;
  siafaForm.submit();
}

function thisb4Submit(op, frm) {
					var cboTipoPersona	= frmApertura.cboTipoPersona.value;
					var ok = true;
					var msg = "ATENCIÓN verifique los siguentes datos: \n";
					if (cboTipoPersona == "") { msg += "\n\tSeleccione un Tipo de Cliente"; ok = false; }
					if (ok) { 					
					aboutSubmit2(op, frm); }
					else if (!ok) { alert (msg); }
				}

function jsPopup(){
    nuevaVentana = window.open('<%=request.getContextPath()%>/consultas/ActualizarDomicilio.do?idProsOper=<bean:write name="siafaForm" property="idProsOper"/>','_blank','width='+650+', height='+700+', directores=no, toolbar=no, location=no, scrollbars=1, left='+((screen.width/2)-650/2)+'top='+((screen.heigth/2)-(380/2)));
}

function reFresh(){ 
  location.reload(true);
}

function jsRegresar(){
	document.location.href = '/siafa/criteriosConsulta.do?op=init'
}
	
function jsPopupForma(){
    nuevaVentana = window.open('<%=request.getContextPath()%>/actualizaCotizador.do?idProsOper=<bean:write name="siafaForm" property="idProsOper"/>','_blank','width='+650+', height='+400+', directores=no, toolbar=no, location=no, left='+((screen.width/2)-650/2)+'top='+((screen.heigth/2)-(400/2)));
}

function jsPopupFormaObserv(){
	window.open("<%=request.getContextPath()%>/consultas/ConsultaObserv.do?idProsOper="+siafaForm.idProsOper.value,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
}

function jsPopupFormaAval(){
   document.location.href ='<%=request.getContextPath()%>/consultas/ConsultaAval.do?idProsOper=<bean:write name="siafaForm" property="idProsOper"/>';
}

function jsPopupFormaRefer(){
   document.location.href ='<%=request.getContextPath()%>/consultas/ConsultaRefer.do?idProsOper=<bean:write name="siafaForm" property="idProsOper"/>&idOper=idProsOper=<bean:write name="siafaForm" property="idOper"/>';
}

function jsMuestra(op){
	if(op == "edo"){
		window.open("<%=request.getContextPath()%>/EstadoCuenta.do?idProsOper="+siafaForm.idProsOper.value,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
	}
}

function jsPopupFormaExped(){
   document.location.href ='<%=request.getContextPath()%>/consultas/ConsultaDocum.do?idProsOper=<bean:write name="siafaForm" property="idProsOper"/>'+'&muestraBotonRegresar=true';
}

function jsPLD() {
	window.open("<%=request.getContextPath()%>/DictamenPldAction.do?op=init&idProsOper="+siafaForm.idProsOper.value,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
}

function jsOsi() {
	window.open("<%=request.getContextPath()%>/consultas/ActualizacionRfcCurpCartera.do?op=init&idProsOper="+siafaForm.idProsOper.value,"", "width=700,height=500,scrollbars=YES,modal=yes");
}


function jsActualizarPolizaAuto(){
	window.open("<%=request.getContextPath()%>/ConsultaActualizaPolizaAutoAction.do?op=init&idProsOper="+siafaForm.idProsOper.value,"", "width=700,height=500,scrollbars=YES,modal=yes");
}

function jsReferenciaEditar(){
  window.open("<%=request.getContextPath()%>/RefPersonalesEdicion.do?idProsOper="+<bean:write name="siafaForm" property="idProsOper"/>,"", "width=1000,height=500,scrollbars=YES,modal=yes");
}

function jsBeneficiarioEditar(){
  window.open("<%=request.getContextPath()%>/SeguroVidaEdicionAction.do?idProsOper="+<bean:write name="siafaForm" property="idProsOper"/>,"", "width=1000,height=500,scrollbars=YES,modal=yes");
}

function jsPldAperturaEditar(){
  window.open("<%=request.getContextPath()%>/PldCargaSolicitudAction.do?idProsOper="+<bean:write name="siafaForm" property="idProsOper"/>,"", "width=1500,height=600,scrollbars=YES,modal=yes");
}

function jsComprobanteDomicilio(){
  window.open("<%=request.getContextPath()%>/DocumentosEditarAction.do?idProsOper="+<bean:write name="siafaForm" property="idProsOper"/>,"", "width=1500,height=600,scrollbars=YES,modal=yes");
}


function jsLaborales(){
  window.open("<%=request.getContextPath()%>/LaboralesEditarAction.do?idProsOper="+<bean:write name="siafaForm" property="idProsOper"/>,"", "width=1500,height=600,scrollbars=YES,modal=yes");
}

function jsLaboralesAval(){
  window.open("<%=request.getContextPath()%>/LaboralesAvalEditarAction.do?idProsOper="+<bean:write name="siafaForm" property="idProsOper"/>,"", "width=1500,height=600,scrollbars=YES,modal=yes");
}

function jsAccionistasEditar(){
	  window.open("<%=request.getContextPath()%>/AccionistasEditarAction.do?idProsOper="+<bean:write name="siafaForm" property="idProsOper"/>,"", "width=600,height=500,scrollbars=YES,modal=yes");
}

function jsBuroGenericoPDF(){
	if(document.getElementById("tp").value == 1){
		
		  var url = "<%=request.getContextPath()%>/BuroPDF.do?";
			url += "op=" + "init";
			url += "&titularOaval=" + "1";
			url += "&idProsOper=" + <bean:write name="siafaForm" property="idProsOper"/>;
			url += "&isFisico=" + "1";
			//url += "&idPersona=" + idPersona;
			//url += "&idAutenticacion=" + idAutenticacion;
			window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
			
		}else if(document.getElementById("tp").value == 2){
			//var uri='BuroMoralPDF.do?op=init&titularOaval=1&idProsOper='+idSolicitud;
		    var url = "<%=request.getContextPath()%>/BuroMoralPDF.do?";
			url += "op=" + "init";
			url += "&titularOaval=" + "1";
			url += "&idProsOper=" + <bean:write name="siafaForm" property="idProsOper"/>;
			window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
		}
}

function jsBuroGenericoAvalPDF(){
		  
			var url = "<%=request.getContextPath()%>/BuroPDF.do?";
			url += "op=" + "init";
			url += "&titularOaval=" + "2";
			url += "&idProsOper=" + <bean:write name="siafaForm" property="idProsOper"/>;
			url += "&isFisico=" + "1";
			//url += "&idPersona=" + idPersona;
			//url += "&idAutenticacion=" + idAutenticacion;
			window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
		
}


function jsGenericUnico(){
	window.open("<%=request.getContextPath()%>/FormatoUnicoMoralesGenericoPDF.do?op=init&idProsOper="+"1000"+"&idPersona=1000","", "width=1000,height=700,scrollbars=YES,modal=yes");
	window.open("<%=request.getContextPath()%>/FormatoUnicoPepGenericoPDF.do?op=init&idProsOper="+"1000"+"&idPersona=1000","", "width=1000,height=700,scrollbars=YES,modal=yes");
	window.open("<%=request.getContextPath()%>/ProveedorRecursosGenericoPDF.do?op=init&idProsOper="+"1000","", "width=1000,height=700,scrollbars=YES,modal=yes");
}

function jsGenericSolic(){
	window.open("<%=request.getContextPath()%>/SolicitudFisicaGenericoPDF.do?op=init&idProsOper="+"1000"+"&idPersona=1000","", "width=1000,height=700,scrollbars=YES,modal=yes");
	window.open("<%=request.getContextPath()%>/SolicitudMoralGenericoPDF.do?op=init&idProsOper="+"228095"+"&idPersona=1794","", "width=1000,height=700,scrollbars=YES,modal=yes");
}

function jsGenericAnexA(){
	window.open("<%=request.getContextPath()%>/AmortizacionGenericoPDF.do?op=init&idOper="+"1000"+"&idPersona=1794","", "width=1000,height=700,scrollbars=YES,modal=yes");
	window.open("<%=request.getContextPath()%>/AnexoBuroCreditoGenericoPDF.do?op=init&idOper="+siafaForm.idOper.value,"", "width=1000,height=700,scrollbars=YES,modal=yes");
	window.open("<%=request.getContextPath()%>/AnexoComisionesGenericoPDF.do?op=init&idOper="+siafaForm.idOper.value,"", "width=1000,height=700,scrollbars=YES,modal=yes");
	window.open("<%=request.getContextPath()%>/AvisoPrivacidadGenericoPDF.do?op=init&idOper="+siafaForm.idOper.value,"", "width=1000,height=700,scrollbars=YES,modal=yes");
}

function jsGenericAnexB(){
	window.open("<%=request.getContextPath()%>/ConsentimientoGenericoPDF.do?idOper="+<bean:write name="siafaForm" property="idOper"/>,"", "width=1000,height=700,scrollbars=YES,modal=yes");
	window.open("<%=request.getContextPath()%>/FacturaDocumentoGenericoPDF.do?op=init&idOper="+siafaForm.idOper.value,"", "width=1000,height=700,scrollbars=YES,modal=yes");
	window.open("<%=request.getContextPath()%>/WelcomeGenericoPDF.do?op=init&idOper="+siafaForm.idOper.value,"", "width=1000,height=700,scrollbars=YES,modal=yes");
	window.open("<%=request.getContextPath()%>/PagareGenericoPDF.do?idOper="+<bean:write name="siafaForm" property="idOper"/>,"", "width=1000,height=700,scrollbars=YES,modal=yes");
}

function jsGenericContr(){
	window.open("<%=request.getContextPath()%>/ContratoCIBancoFisicasGenericoPDF.do?op=init&idOper="+siafaForm.idOper.value,"", "width=1000,height=700,scrollbars=YES,modal=yes");
	window.open("<%=request.getContextPath()%>/ContratoCIBancoFisicasSubPrimeGenericoPDF.do?op=init&idOper="+siafaForm.idOper.value,"", "width=1000,height=700,scrollbars=YES,modal=yes");
	window.open("<%=request.getContextPath()%>/ContratoCIBancoMoralesGenericoPDF.do?op=init&idOper="+siafaForm.idOper.value,"", "width=1000,height=700,scrollbars=YES,modal=yes");
	window.open("<%=request.getContextPath()%>/ContratoCIBancoMoralesSubPrimeGenericoPDF.do?op=init&idOper="+siafaForm.idOper.value,"", "width=1000,height=700,scrollbars=YES,modal=yes");
}


</script>
</head>

<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/consultas/ConsultaD">
<table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td align="center">
        	<table width="100%" border="0" cellspacing="0" cellpadding="0">
        		<tr>
            		<td class="TitPrinc"><bean:message key="ConsultaD.tituloprincipal"/></td>
          		</tr>
        	</table>
      	</td> 
    </tr>	
    <tr>
	    <td align="right">
			<table width="99%" height="10%" border="0" cellspacing="0" cellpadding="0">
				<tr>
			     	<td>
				        <table width="100%" height="10%" border="0" cellspacing="0" cellpadding="0">
				        	<tr height="8	px"><td> </td></tr>
					          <tr>
					              <td class="datos" width="100px"><bean:message key="ConsultaD.contrato"/></td>
					              <td class="datosDinamicos3" width="150px"><bean:write name="siafaForm" property="txtContrato"/></td>
					              <td class="datos" width="100px"><bean:message key="ConsultaD.referencia"/></td>
					              <td class="datosDinamicos3" width="150px"><bean:write name="siafaForm" property="txtReferencia"/></td>
					              <td class="datos" width="100px"><bean:message key="ConsultaD.fechafirma"/></td>
					              <td class="datosDinamicos3" width="150px"><bean:write name="siafaForm" property="fechaFirma" format="dd/MM/yyyy"/></td>
					              <td class="datos" width="120px"><bean:message key="ConsultaD.fechaAct"/></td>
					              <td class="datosDinamicos3" width="150px"><bean:write name="siafaForm" property="fechaActivacion" format="dd/MM/yyyy"/></td>
					              <td class="datos" width="100px"><bean:message key="ConsultaD.status"/></td>
					              <td class="datosDinamicos3" width="150px"><bean:write name="siafaForm" property="txtStatus"/></td>
					              
					              <td class="datos" width="100px">SubEstatus</td>
					              <td class="datosDinamicos3" width="150px">
					              <bean:write name="siafaForm" property="etapaActual"/> 
					              <bean:write name="siafaForm" property="historicoFallidoManual"/>
					              </td>
					              
					           </tr>
					 			<tr>           	
					 				<td class="datos">Propietario</td>
					              	<td class="datosDinamicos3"><bean:write name="siafaForm" property="propietario"/></td>	
									<td class="datos"> Tipo Cartera: </td>
									<td class="datosDinamicos3"><bean:write name="siafaForm" property="tipoCartera"/><bean:write name="siafaForm" property="fisicoAe"/></td>	
									<td class="datos">Cuenta Pago STP: </td>
									<td class="datosDinamicos3"><bean:write name="siafaForm" property="clabeSTP"/></td>
									<td class="datos">Contrato LD: </td>
									<td class="datosDinamicos3"><bean:write name="siafaForm" property="contratoLD"/></td>
					           </tr>	
					           <tr height="10px"><td> </td></tr>	       		           
				        </table>
			      	</td>
			    </tr>
			    <tr>
			    	<td align="right">
			      		<fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
							<legend>
								<bean:message key="ConsultaD.subtituloprincipal"/>
							</legend>
							<table width="100%" border="0" cellspacing="0" cellpadding="0" >
								<tr>
									<td width="30px">
										&nbsp;
									</td>
									<td align="left">
								        <table width="100%" height="10%" border="0" cellspacing="0" cellpadding="0" align="right">			          			          
								        	<tr height="5px"><td> </td></tr>
								          	<tr>			            	
												<td width="120px" class="datos" ><bean:message key="ConsultaD.nombre"/></td>
												<td width="300px" class="datosDinamicos3"><bean:write name="siafaForm" property="txtNombre"/></td>            	
												<td width="100px" class="datos"><bean:message key="ConsultaD.rfc"/></td>
												<td width="150px" class="datosDinamicos3"><bean:write name="siafaForm" property="txtRFC"/></td>
												<td width="100px" class="datos"><bean:message key="catproveedores.correo"/></td>
								             	<td class="datosDinamicos3"><bean:write name="siafaForm" property="mail"/></td>
								             	<td align="right">
						           					<botonTag:boton action="Modificar" id="btnMod" call="JavaScript:jsPopup();" page="pgDetalleOpera" key="btnModificarDetCons" name="siafaForm" />
						           				</td>	
								           	</tr>			          
								           <tr>
								              	<td class="datos"><bean:message key="ConsultaD.direccion"/></td>
										      	<td class="datosDinamicos3" colspan="3"><bean:write name="siafaForm" property="txtDireccion"/></td>					      
								              	<td class="datos"><bean:message key="ConsultaD.tels"/></td>
												<td class="datosDinamicos3" colspan="4"><bean:write name="siafaForm" property="txtTel1" /></td>					              	
								           </tr>
								            <tr height="10px"><td> </td></tr>
								        </table>
									</td>
								</tr>
							</table>
				        </fieldset>
			      	</td>
			    </tr>			   
				<tr>
					<td> 
					  	<fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
							<legend>
								<bean:message key="ConsultaD.subtitulovehiculo"/>
							</legend>
							<table width="100%" border="0" cellspacing="0" cellpadding="0" >
								<tr>
									<td width="30px">
										&nbsp;
									</td>
									<td align="left">
										 <table width="100%" border="0" cellspacing="0" cellpadding="0" >
										      <tr height="5px"><td> </td></tr>
										      <tr>
										       <td width="120px" class="datos"><bean:message key="ConsultaD.prescriptor"/></td>
										       <td class="datosDinamicos3"><bean:write name="siafaForm" property="txtPrescriptor"/></td>
										       <td width="120px" class="datos" ><bean:message key="ConsultaD.proveedor"/></td>
										       <td class="datosDinamicos3"><bean:write name="siafaForm" property="txtProveedor"/></td>
										       <td width="120px" class="datos"><bean:message key="ConsultaD.pvehiculo"/></td>
										       <td class="datosDinamicos3"><bean:write name="siafaForm" property="txtPvehiculo"/></td>
										     </tr>
										     <tr>
										       <td class="datos"><bean:message key="ConsultaD.marca"/></td>
										       <td class="datosDinamicos3"><bean:write name="siafaForm" property="txtMarca"/></td>
										       <td class="datos"><bean:message key="ConsultaD.modelo"/></td>
										       <td class="datosDinamicos3"><bean:write name="siafaForm" property="txtModelo"/></td>
										       <td class="datos"><bean:message key="catunidades.anio"/></td>
										       <td class="datosDinamicos3"><bean:write name="siafaForm" property="txtYear"/></td>
										    </tr>
										     <tr height="10px"><td> </td></tr>
									   </table>
									</td>
								</tr>
							</table>
						</fieldset>	   
					</td>
				</tr>
					
					<tr> 
						<td width="100%" valign="top" align="center">
							<table border="0" cellspacing="0" cellpadding="0">
			       				<tr>
									<td valign="top">
										<table border="0" cellspacing="0" cellpadding="0">
											<tr>
											   <td align="center" class="datosConFondo" colspan="2">Accesorios Financiados</td>

											</tr>										
											<logic:iterate id="accesoriosFinanciados" name="siafaForm" property="accesoriosFinanciados">
												<tr>
													<td align="center" width="100px" class="datos">
														<bean:write name="accesoriosFinanciados" property="descripcionAccesorio" />
													</td>
													<td align="right" width="100px" class="datosNumero">
														<bean:write name="accesoriosFinanciados" property="monto" format="$ #,##0.00" />
													</td>
												</tr>
											</logic:iterate>
										</table>
									</td>
									<td valign="top">		
										<table border="0" cellspacing="0" cellpadding="0">
								             <tr>
												 <td class="datosConFondo" colspan="3">Seguro Auto</td>
								 			 </tr>								 			 
								 			 <tr>
								 			 	<td width="85px" class="datos"><label>Poliza Auto</label></td>
												<td width="100px" class="datosDinamicos3"><bean:write name="siafaForm" property="poliza"/></td>
											</tr>
											<tr>
												 <td class="datos">Vencimiento</td>
									             <td class="datosDinamicos3"><bean:write name="siafaForm" property="fechaVencimientoPoliza" format="dd/MM/yyyy"/></td>
								 			 </tr>								 			 	
								 			 <!-- 
								             <tr>
									             <td width="100px" class="datos"><label>Aseguradora</label></td>
									             <td width="100px" class="datosDinamicos3"><bean:write name="siafaForm" property="aseguradora"/> </td>        
								    		 </tr>
								    		  -->
								             <tr>
									 			 <td class="datos"><label>Liquidación</label></td>
									             <td class="datosDinamicos3"><bean:write name="siafaForm" property="formaLiquidacion" /></td>        
											 </tr>			
											 <logic:equal name="siafaForm" property="formaLiquidacion" value="CONTADO">
												 <tr>
										 			 <td class="datos"><label>Importe</label></td>
										             <td class="datosDinamicos3"><bean:write name="siafaForm" property="importeSeguro" format="$ ###,##0.00"/></td>        
												 </tr>
											 </logic:equal>
											 
											 
											<tr>
											<td class="datos">Origen</td>
									             <td class="datosDinamicos3"><bean:write name="siafaForm" property="origenExtrerno" /></td>
								 			</tr>								 			 	
											<tr>
												 <td class="datos">Broker</td>
									             <td class="datosDinamicos3"><bean:write name="siafaForm" property="brokerExterno" /></td>
								 			 </tr>								 			 	
											<tr>
												 <td class="datos">Aseguradora</td>
									             <td class="datosDinamicos3"><bean:write name="siafaForm" property="aseguradoraExterno" /></td>
								 			 </tr>								 			 	
											 
											 
											 <tr><td colspan="2"></td></tr>
											 <tr><td align="right" colspan="2"><botonTag:boton action="Actualizar" id="btnPolAuto" call="JavaScript:jsActualizarPolizaAuto();" page="pgDetalleOpera" key="btnModificarPolizaAuto" name="siafaForm" />					</td></tr>
											 
										</table>
									</td>
								    	
									<td width="300px" valign="top">
										<table border="0" cellspacing="0" cellpadding="0">
											<tr>
												<td class="datosConFondo" width="100px">Variable</td>
												<td class="datosConFondo" width="100px">Inicial</td>
												<td class="datosConFondo" width="100px">Actual</td>
											</tr>    	
								             <tr>
												 <td width="80px" class="datos"><bean:message key="ConsultaD.plazo"/></td>
									             <td width="80px" class="datosNumero"><bean:write name="siafaForm" property="plazo"/></td>
									             <td width="80px" class="datosNumero"><bean:write name="siafaForm" property="plazoActual"/></td>
											 </tr>
								             <tr>
									             <td width="80px" class="datos">Mensualidad</td>
									             <td width="80px" class="datosNumero"><bean:write name="siafaForm" property="mensualidadInicial" format="$ ###,##0.00"/></td>
									             <td width="80px" class="datosNumero"><bean:write name="siafaForm" property="mensualidadActual" format="$ ###,##0.00"/></td> 
											 </tr>
								             <tr>
									             <td width="80px" class="datos">Fin Contrato</td>
									             <td width="80px" class="datosNumero"><bean:write name="siafaForm" property="vencimientoContrato" format="dd/MM/yyyy"/></td>
									             <td width="80px" class="datosNumero"><bean:write name="siafaForm" property="vencimientoContratoActual" format="dd/MM/yyyy"/></td>        
								 			 </tr>								 			 
								            <tr>
								            	<td width="100px" class="datosConFondo" colspan="3">Forma de Pago</td>
											</tr>
											 <tr>
												 <td width="100px" class="datos"><bean:message key="ConsultaD.formapago"/></td>
									             <td width="100px" class="datosDinamicos3" colspan="2">
													 <bean:write name="siafaForm" property="txtFormapago"/> &nbsp; <bean:write name="siafaForm" property="factura" /> 
												 </td>    
											 </tr>
											 <tr>
												 <td width="100px" class="datos"><bean:message key="ConsultaD.banco"/></td>
									             <td width="100px" class="datosDinamicos3" colspan="2"><bean:write name="siafaForm" property="txtBanco"/></td>
											 </tr>
											 <tr>
												 <td width="100px" class="datos"><bean:message key="ConsultaD.cuenta"/></td>
									             <td width="100px" class="datosDinamicos3" colspan="2"><bean:write name="siafaForm" property="txtCuenta"/></td>     
											 </tr>		
					
								      	 </table>
									</td>
									<td valign="top">		
										<table border="0" cellspacing="0" cellpadding="0">
								             <tr>
												 <td class="datosConFondo" colspan="3">Condiciones</td>
								 			 </tr>
								 			 <tr>
												 <td width="100px" class="datos"><bean:message key="ConsultaD.tasa"/></td>
									             <td width="150px" class="datosDinamicos3"><bean:write name="siafaForm" property="tasa" format="#0.0# %"/></td>
								 			 </tr>
								 			  <tr>
									             <td class="datos"><bean:message key="ConsultaD.tarifa"/></td>
									             <td class="datosDinamicos3"><bean:write name="siafaForm" property="nombreTarifa"/></td>        
								    		 </tr>
								 			 <tr>
								 			 	<td class="datos"><label>IVA</label></td>
												<td class="datosDinamicos3">
													<logic:equal name="siafaForm" property="tipoCartera" value="COMERCIAL">
														<logic:lessEqual name="siafaForm" property="iva" value="0">
															Excento
														</logic:lessEqual>
														<logic:greaterThan name="siafaForm" property="iva" value="0">
															<bean:write name="siafaForm" property="iva" format="#0.0# %"/>
														</logic:greaterThan>
													</logic:equal>
													<logic:notEqual name="siafaForm" property="tipoCartera" value="COMERCIAL">
														<bean:write name="siafaForm" property="iva" format="#0.0# %"/>
													</logic:notEqual>
												</td>
											</tr>	
 											<!-- 
 											<tr>
									             <td class="datos">CAT </td>
									             <td class="datosDinamicos3"><bean:write name="siafaForm" property="cat" format="#0.0# % "/>sin IVA</td>
								 			 </tr>								 			 
											 -->
											<tr>
									             <td class="datos">CAT Origen</td>
									             <td class="datosDinamicos3"><bean:write name="siafaForm" property="catOrigen" format="#0.0# %"/></td>
								 			 </tr>								            
								             <tr>
									 			 <td class="datos">Plan</td>
									             <td class="datosDinamicos3"><bean:write name="siafaForm" property="plan"/></td>
											 </tr>
											<tr>
											    <td class="datos">Financiado</td>
											    <td class="datosDinamicos3"><bean:write name="siafaForm" property="pfinanciado" format="#0.0## %"/> </td>
								            </tr>
								             <tr>
									             <td class="datos"><bean:message key="ConsultaD.comiCedida"/></td>
									             <td class="datosDinamicos3"><bean:write name="siafaForm" property="comisionCedida" format="$ ###,##0.00"/></td>
											 </tr>
											 <tr>
												 <td width="100px" class="datos">Reestructurado: </td>
									             <td width="100px" class="datosDinamicos3" colspan="2"><bean:write name="siafaForm" property="reestructuraEstatus"/></td>     
											 </tr>	
											 <tr>
												 <td width="100px" class="datos">Contrato Anterior: </td>
									             <td width="100px" class="datosDinamicos3" colspan="2"><bean:write name="siafaForm" property="contratoAntiguoReestructurado"/></td>     
											 </tr>											
											 </table>
									</td>
									<td valign="top">		
										<table border="0" cellspacing="0" cellpadding="0">
											<tr>
								            	<td class="datosConFondo" colspan="2">Financiamiento</td>
											</tr>
											<tr>
											    <td width="100px" class="datos"><bean:message key="ConsultaD.saldoFinan"/></td>
											    <td width="100px" class="datosNumero"><bean:write name="siafaForm" property="totalfinancear" format="$ ###,##0.00"/></td>  
								            </tr>
											<tr>
												<td class="datos"><bean:message key="ConsultaD.amort"/></td >
								             	<td class="datosNumero"><bean:write name="siafaForm" property="pagosrealizados" format="$ ###,##0.00"/></td>   
											</tr>
								            <tr>
												<td class="datos"><bean:message key="ConsultaD.insoluto"/></td>
								            	<td class="datosNumero"><bean:write name="siafaForm" property="noDevengado" format="$ ###,##0.00"/></td>
											</tr>
								            <tr>
												<td class="datos"><bean:message key="ConsultaD.saldovencido"/></td>
								             	<td class="datosNumero"><bean:write name="siafaForm" property="vencido" format="$ ###,##0.00"/></td>
											</tr>
								            <tr>
								            	<td class="datos">Capital</td>
								             	<td class="datosNumero"><bean:write name="siafaForm" property="pendienteCapital" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Interes</td>
								             	<td class="datosNumero"><bean:write name="siafaForm" property="pendienteInteres" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Iva</td>
								             	<td class="datosNumero"><bean:write name="siafaForm" property="pendienteIva" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Mora</td>
								             	<td class="datosNumero"><bean:write name="siafaForm" property="pendienteTotalMora" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Total a liquidar</td>
								             	<td class="datosNumero"><bean:write name="siafaForm" property="pendienteTotal" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Total a liquidar con COVID</td>
								             	<td class="datosNumero"><bean:write name="siafaForm" property="liquidarTotalConCovid" format="$ ###,##0.00"/></td>
											</tr>
											
											<tr>
								            	<td class="datos">Diferido Interes Inicial</td>
								             	<td class="datosNumero"><bean:write name="siafaForm" property="origenComisionInteres" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Diferido Iva Inicial</td>
								             	<td class="datosNumero"><bean:write name="siafaForm" property="origenComisionIva" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Diferido Interes Cobrado</td>
								             	<td class="datosNumero"><bean:write name="siafaForm" property="cobradoComisionInteres" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Diferido Iva Cobrado</td>
								             	<td class="datosNumero"><bean:write name="siafaForm" property="cobradoComisionIva" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Diferido Interes Pendiente</td>
								             	<td class="datosNumero"><bean:write name="siafaForm" property="pendienteComisionInteres" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Diferido Iva Pendiente</td>
								             	<td class="datosNumero"><bean:write name="siafaForm" property="pendienteComisionIva" format="$ ###,##0.00"/></td>
											</tr>
											
											
											
											
										 </table>
									</td>
									<td valign="top" >
										<table border="0" cellspacing="0" cellpadding="0">	
											<tr>
								            	<td class="datosConFondo" colspan="2">Cobranza</td>
											</tr>
								            <tr>
												<td width="100px" class="datos"><bean:message key="ConsultaD.pagosReali"/></td>
								             	<td width="70px" class="datosNumero"><bean:write name="siafaForm" property="numeroCobros"/></td>
											</tr>
								            <tr>
								            	<td class="datos"><bean:message key="ConsultaD.incidencias"/></td>
								             	<td class="datosNumero"><bean:write name="siafaForm" property="incidencias"/></td>
											</tr>
											<tr>
												<td class="datos"><bean:message key="calculaMoratorios.peor"/></td> 
												<td class="datosNumero"> <span><bean:write name="siafaForm" property="peorCartera"/> Imp</span></td>  
											</tr>
											<tr>
												<td class="datos"><bean:message key="ConsultaD.cimpagadas"/></td>
												<td class="datosNumero"><bean:write name="siafaForm" property="numeroImpagos"/></td>
											</tr>	
											<tr>
								            	<td class="datos"><bean:message key="ConsultaD.iimpagado"/></td>
								            	<td class="datosNumero"><bean:write name="siafaForm" property="importeImpagado" format="$ ###,##0.00"/></td>    
											</tr>
											<tr>
												<td class="datos"><bean:message key="ConsultaD.fechaini"/></td>
										        <td class="datosNumero"><bean:write name="siafaForm" property="fechaImpagado" format="dd/MM/yyyy" /> </td>
											</tr>
										</table>   
									</td>
			    				</tr>
			    			</table>
			   			</td>
			    	</tr>
			   </table>
			   <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
			     <tr height="40">
			       <td align="center"><br>
			       	  <botonTag:boton action="Referencias" id="btnReferencias" call="JavaScript:jsPopupFormaRefer();" page="pgDetalleOpera" key="btnReferenciasDetCons" name="siafaForm" />
			       	  <botonTag:boton action="Avales" id="btnAvales" call="JavaScript:jsPopupFormaAval();" page="pgDetalleOpera" key="btnAvalesDetCons" name="siafaForm" />
			          <botonTag:boton action="Edo Cuent" id="btnEdoCuenta" call="JavaScript:jsMuestra('edo');" page="pgDetalleOpera" key="btnEdoCuentaDetCons" name="siafaForm" />		
					  <botonTag:boton action="Observaciones" id="btnBuscar" call="JavaScript:jsPopupFormaObserv();" page="pgDetalleOpera" key="btnObservacionesDetCons" name="siafaForm" />				
					  <botonTag:boton action="Expediente" id="btnExpediente" call="JavaScript:jsPopupFormaExped();" page="pgDetalleOpera" key="btnExpedienteDetCons" name="siafaForm" />		
					  <botonTag:boton action="FormatoPago" id="btnFormaPag" call="JavaScript:jsPopupForma();" page="pgDetalleOpera" key="btnFormaPagoDetCons" name="siafaForm" />
					  <botonTag:boton action="PldCalifica" id="btnPld" call="JavaScript:jsPLD();" page="pgDetalleOpera" key="btnPld" name="siafaForm" />
					  <botonTag:boton action="RfcCurp" id="btnOsi" call="JavaScript:jsOsi();" page="pgDetalleOpera" key="btnModificarOsi" name="siafaForm" />
					  
				   <br></td>
			     </tr>		
			      <tr height="40">
			       <td align="center"><br>
			       	  <botonTag:boton action="Refe" id="btnReferencias" call="JavaScript:jsReferenciaEditar();" page="pgDetalleOpera" key="btnReferencias" name="siafaForm" />
					  <botonTag:boton action="Benef" id="btnBeneficiario" call="JavaScript:jsBeneficiarioEditar();" page="pgDetalleOpera" key="btnBeneficiario" name="siafaForm" />
					  <botonTag:boton action="pldApertura" id="btnPldApertura" call="JavaScript:jsPldAperturaEditar();" page="pgDetalleOpera" key="btnPldApertura" name="siafaForm" />
					  <botonTag:boton action="Comprobante" id="btnComprobanteDomicilio" call="JavaScript:jsComprobanteDomicilio();" page="pgDetalleOpera" key="btnComprobanteDomicilio" name="siafaForm" />
					  <botonTag:boton action="Laborales" id="btnLaborales" call="JavaScript:jsLaborales();" page="pgDetalleOpera" key="btnLaborales" name="siafaForm" />
					  <botonTag:boton action="LaboralesAval" id="btnLaboralesAval" call="JavaScript:jsLaboralesAval();" page="pgDetalleOpera" key="btnLaboralesAval" name="siafaForm" />
					  <botonTag:boton action="Accionistas" id="btnAccionistas" call="JavaScript:jsAccionistasEditar();" page="pgDetalleOpera" key="btnAccionistas" name="siafaForm" />
					  <botonTag:boton action="Hoja_B.C" id="btnHojaBuroTitular" call="JavaScript:jsBuroGenericoPDF();" page="pgDetalleOpera" key="btnHojaBuroTitular" name="siafaForm" />
					  <botonTag:boton action="Hoja_B.C.Aval" id="btnHojaBuroAval" call="JavaScript:jsBuroGenericoAvalPDF();" page="pgDetalleOpera" key="btnHojaBuroAval" name="siafaForm" />
				   <br></td>
			     </tr>	
			      <tr height="40">
			       <td align="center"><br>
					  <bean:message key="ConsultaD.btnRefrescar"/>
					  <bean:message key="ConsultaD.btnRegresar"/>
				   <br></td>
			     </tr>	
			      <tr height="40">
			       <td align="center"><br>
			          <botonTag:boton action="Generic Unico" id="btnGeneUnico" call="JavaScript:jsGenericUnico();" page="pgDetalleOpera" key="btnGeneUnico" name="siafaForm" />
					  <botonTag:boton action="Generic Solic" id="btnGeneSolic" call="JavaScript:jsGenericSolic();" page="pgDetalleOpera" key="btnGeneSolic" name="siafaForm" />
					  <botonTag:boton action="Generic AnexA" id="btnGeneAnexA" call="JavaScript:jsGenericAnexA();" page="pgDetalleOpera" key="btnGeneAnexA" name="siafaForm" />
					  <botonTag:boton action="Generic AnexB" id="btnGeneAnexB" call="JavaScript:jsGenericAnexB();" page="pgDetalleOpera" key="btnGeneAnexB" name="siafaForm" />
					  <botonTag:boton action="Generic Contr" id="btnGeneContr" call="JavaScript:jsGenericContr();" page="pgDetalleOpera" key="btnGeneContr" name="siafaForm" />
				   <br></td>
			     </tr>				     
			
			</table>
	    </td>
    </tr>     
</table>

   <html:hidden property="idProsOper" styleId="idProsOper"/>
   <html:hidden property="idOper" styleId="idOper"/>
   <html:hidden property="txtContrato" styleId="txtContrato"/>
   <html:hidden property="cp" styleId="cp"/>
   <html:hidden property="tp" styleId="tp"/>  
  
</html:form>
</body>
</html>