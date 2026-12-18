
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>


<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html>
<head>

<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/grid.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/RowEditor.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/PagingStore.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/utilerias.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Format.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Date.js"></script>
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/scoring.js'></script>


<script type="text/javascript">






function jsFechaTripa(){
		document.getElementById("idConsultas").value;
		document.getElementById("fechaEntradaIndividual").value;
		
		document.getElementById("op").value="acualizarTripartitoFecha";
		document.forms[0].submit();
}


function jsNulosTripa(){
		document.getElementById("idConsultas").value;
		document.getElementById("fechaEntradaIndividual").value;
		
		document.getElementById("op").value="acualizarTripartitoNulos";
		document.forms[0].submit();
}


function jsDomi(){
	document.getElementById("idConsultas").value;
		document.getElementById("calle").value;
		document.getElementById("tipocalle").value;
		document.getElementById("colonia").value;
		document.getElementById("cp").value;
		document.getElementById("ciudad").value;
		document.getElementById("estado").value;
		document.getElementById("numeroExt").value;
		document.getElementById("numeroInt").value;
		
		document.getElementById("op").value="guardarDomicilioLaboral";
		document.forms[0].submit();
}


function jsTelef(){
	document.getElementById("idConsultas").value;
		document.getElementById("telefono").value;
		document.getElementById("extension").value;
		document.getElementById("lada").value;
		
		
		document.getElementById("op").value="guardarTelefonoLaboral";
		document.forms[0].submit();
}

function jsImpagosEstatus(){
		document.getElementById("idConsultas").value;
		document.getElementById("reciboForma").value;
		document.getElementById("op").value="consultarImpagosEstatus";
		document.forms[0].submit();
}


function jsCarteraVigenteVencido(){
		document.getElementById("idConsultas").value;
		document.getElementById("reciboForma").value;
		document.getElementById("op").value="guardarCarteraVigenteVencido";
		document.forms[0].submit();
}


function jsPendientesCovid(){
		document.getElementById("idConsultas").value;
		document.getElementById("op").value="consultarPendientesCovid";
		document.forms[0].submit();
}

function jsEliminaReestructura(){
		document.getElementById("idConsultas").value;
		document.getElementById("op").value="eliminarReestructura";
		document.forms[0].submit();
}

function jsConsultarPros(){
		document.getElementById("idConsultas").value;
		document.getElementById("idCalidad").value;
		document.getElementById("op").value="consultarPros";
		document.forms[0].submit();
}

function jsGuardarCalidad(){
		document.getElementById("idConsultas").value;
		document.getElementById("idCalidad").value;
		document.getElementById("op").value="guardarCalidad";
		document.forms[0].submit();
}

function jsConsultarXDiaOpera(){
		document.getElementById("op").value="consultarIdOperXdiaOpera";
		document.getElementById("conjuntoFecha");
		mostrarMascara();
		document.forms[0].submit();
}

function jsConsultarXDiaRefere(){
		document.getElementById("op").value="consultarIdOperXdiaRefere";
		document.getElementById("conjuntoIdOper");
		mostrarMascara();
		document.forms[0].submit();
}


function jsConsultarXDiaCobro(){
		document.getElementById("op").value="consultarIdOperXdiaCobro";
		document.getElementById("conjuntoIdOper");
		mostrarMascara();
		document.forms[0].submit();
}


function jsConsultarAplicados(){
	var conjuntoIdOperAplicados = document.getElementById("conjuntoIdOperAplicados").value
		document.getElementById("op").value="consultarAplicados";
		mostrarMascara();
		document.forms[0].submit();
}

function jsConsultarFinales(){
	var conjuntoIdOperAplicados = document.getElementById("conjuntoIdDetCobroAplicados").value
		document.getElementById("op").value="consultarFinales";
		mostrarMascara();
		document.forms[0].submit();
}
	


	function jsEnvio(){
		
			var conjuntoFechaA = document.getElementById("conjuntoFecha").value
			var conjuntoIdOperA = document.getElementById("conjuntoIdOper").value
			alert(conjuntoFechaA);
			alert(conjuntoIdOperA);
	
			window.open("<%=request.getContextPath()%>/EstadoCuenta.do?conjuntoFecha="+conjuntoFechaA+"&conjuntoIdOper="+conjuntoIdOperA,"",
		"menubar=NO,status=yes,resizable=YES,toolbar=YES,location=NO");
			
			
	
	}



function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

	function jsFechas(){
		if(document.getElementById("fechaInicialAccounts").value != ""){
			var fecha = document.getElementById("fechaInicialAccounts").value;
			document.getElementById("fechaInicialAddresses").value = fecha;
			document.getElementById("fechaFinAddresses").value = fecha;
			document.getElementById("fechaInicialCustomers").value = fecha;
			document.getElementById("fechaFinCustomers").value = fecha;
			document.getElementById("fechaInicialTransactions").value = fecha;
			document.getElementById("fechaFinTransactions").value = fecha;
			document.getElementById("fechaInicialAccounts").value = fecha;
			document.getElementById("fechaFinAccounts").value = fecha;
		}else{
			alert("Proporciona la fecha de Inicio para Accounts");
		}
		
	}
	function jsConsultarAccounts(){
		if(document.getElementById("fechaInicialAccounts").value == "" || document.getElementById("fechaFinAccounts").value == "" ){
			alert("Ingrese Rango de Fechas");		
		}else{
		document.getElementById("fechaInicialAccounts").value;
		document.getElementById("fechaFinAccounts").value;
		document.getElementById("op").value="consultarAccounts";
		mostrarMascara();
		document.forms[0].submit();
		}
	}
	
	function jsConsultarAddresses(){
		if(document.getElementById("fechaInicialAddresses").value == "" || document.getElementById("fechaFinAddresses").value == "" ){
			alert("Ingrese Rango de Fechas");		
		}else{
		document.getElementById("fechaInicialAddresses").value;
		document.getElementById("fechaFinAddresses").value;
		document.getElementById("op").value="consultarAddresses";
		mostrarMascara();
		document.forms[0].submit();
		}
	}

	function jsConsultarCustomers(){
		if(document.getElementById("fechaInicialCustomers").value == "" || document.getElementById("fechaFinCustomers").value == "" ){
			alert("Ingrese Rango de Fechas");		
		}else{
		document.getElementById("fechaInicialCustomers").value;
		document.getElementById("fechaFinCustomers").value;
		document.getElementById("op").value="consultarCustomers";
		mostrarMascara();
		document.forms[0].submit();
		}
	}
	
		
	function jsConsultarTransactions(){
		if(document.getElementById("fechaInicialTransactions").value == "" || document.getElementById("fechaFinTransactions").value == "" ){
			alert("Ingrese Rango de Fechas");		
		}else{
		document.getElementById("fechaInicialTransactions").value;
		document.getElementById("fechaFinTransactions").value;
		document.getElementById("op").value="consultarTransactions";
		mostrarMascara();
		document.forms[0].submit();
		}
	}
	
	
	function jsGenerarAccounts(){
		if(document.getElementById("fechaInicialAccounts").value == "" || document.getElementById("fechaFinAccounts").value == "" ){
			alert("Ingrese Rango de Fechas");		
		}else{
		document.getElementById("fechaInicialAccounts").value;
		document.getElementById("fechaFinAccounts").value;
		document.getElementById("op").value="generarAccounts";
		document.forms[0].submit();
		}
	}
	
	function jsGenerarAddresses(){
		if(document.getElementById("fechaInicialAddresses").value == "" || document.getElementById("fechaFinAddresses").value == "" ){
			alert("Ingrese Rango de Fechas");		
		}else{
		document.getElementById("fechaInicialAddresses").value;
		document.getElementById("fechaFinAddresses").value;
		document.getElementById("op").value="generarAddresses";
		document.forms[0].submit();
		}
	}

	function jsGenerarCustomers(){
		if(document.getElementById("fechaInicialCustomers").value == "" || document.getElementById("fechaFinCustomers").value == "" ){
			alert("Ingrese Rango de Fechas");		
		}else{
		document.getElementById("fechaInicialCustomers").value;
		document.getElementById("fechaFinCustomers").value;
		document.getElementById("op").value="generarCustomers";
		document.forms[0].submit();
		}
	}
	
		
	function jsGenerarTransactions(){
		if(document.getElementById("fechaInicialTransactions").value == "" || document.getElementById("fechaFinTransactions").value == "" ){
			alert("Ingrese Rango de Fechas");		
		}else{
		document.getElementById("fechaInicialTransactions").value;
		document.getElementById("fechaFinTransactions").value;
		document.getElementById("op").value="generarTransactions";
		document.forms[0].submit();
		}
	}
	
	function jsLimpiar(){
		document.getElementById("fechaInicialTransactionsT").value = "";
		document.getElementById("fechaFinTransactionsT").value = "";
		document.getElementById("fechaInicialAddresses").value = "";
		document.getElementById("fechaFinAddresses").value = "";
		document.getElementById("fechaInicialCustomers").value = "";
		document.getElementById("fechaFinCustomers").value = "";
		document.getElementById("fechaInicialTransactions").value = "";
		document.getElementById("fechaFinTransactions").value = "";
		document.getElementById("fechaInicialAccounts").value = "";
		document.getElementById("fechaFinAccounts").value = "";
		document.getElementById("mensajeCargaExito").value = "";
		document.getElementById("op").value="init";
		document.forms[0].submit();
	}
	
		
	function jsEjecutar(){
		document.getElementById("ejecutar").value;
		document.getElementById("op").value="ejecucionPrimaria";
		document.forms[0].submit();
	}
	
	function jsGenerarTransactionsTotal(){
		if(document.getElementById("fechaInicialTransactionsT").value == "" || document.getElementById("fechaFinTransactionsT").value == "" ){
			alert("Ingrese Rango de Fechas");		
		}else{
		document.getElementById("fechaInicialTransactionsT").value;
		document.getElementById("fechaFinTransactionsT").value;
		document.getElementById("op").value="generarTransactionsTotal";
		document.forms[0].submit();
		}
	} 
	
	
	function jsGenerarCustomersTotal(){
		if(document.getElementById("fechaInicialCustomersT").value == "" || document.getElementById("fechaFinCustomersT").value == "" ){
			alert("Ingrese Rango de Fechas");		
		}else{
		document.getElementById("fechaInicialCustomersT").value;
		document.getElementById("fechaFinCustomersT").value;
		document.getElementById("op").value="generarCustomersTotal";
		document.forms[0].submit();
		}
	} 
	
	function jsGenerarAddressesTotal(){
		if(document.getElementById("fechaInicialAddressT").value == "" || document.getElementById("fechaFinAddressT").value == "" ){
			alert("Ingrese Rango de Fechas");		
		}else{
		document.getElementById("fechaInicialAddressT").value;
		document.getElementById("fechaFinAddressT").value;
		document.getElementById("op").value="generarAddressesTotal";
		document.forms[0].submit();
		}
	} 

	function jsGenerarAccountsTotal(){
		if(document.getElementById("fechaInicialAccountT").value == "" || document.getElementById("fechaFinAccountT").value == "" ){
			alert("Ingrese Rango de Fechas");		
		}else{
		document.getElementById("fechaInicialAccountT").value;
		document.getElementById("fechaFinAccountT").value;
		document.getElementById("op").value="generarAccountsTotal";
		document.forms[0].submit();
		}
	} 
	
	
	
	
	function jsConsultarTransactionsTotal(){
		if(document.getElementById("fechaInicialTransactionsT").value == "" || document.getElementById("fechaFinTransactionsT").value == "" ){
			alert("Ingrese Rango de Fechas");		
		}else{
		document.getElementById("fechaInicialTransactionsT").value;
		document.getElementById("fechaFinTransactionsT").value;
		document.getElementById("op").value="consultarTransactionsTotal";
		document.forms[0].submit();
		}
	} 
	
	
	function jsEstatus(){
		document.getElementById("solicitud").value;
		document.getElementById("estatus").value;
		
		document.getElementById("op").value="cambioEstatus";
		document.forms[0].submit();
		
	} 
	
	
	function jsConsultaFisicas(){
		document.getElementById("nombreRfc").value;
		document.getElementById("paternoRfc").value;
		document.getElementById("maternoRfc").value;
		document.getElementById("rfc").value;
		document.getElementById("idPersona").value;
		
		document.getElementById("op").value="consultarFisicas";
		document.forms[0].submit();
	}
	
	function jsGuardarFisicas(){
		document.getElementById("nombreRfc").value;
		document.getElementById("paternoRfc").value;
		document.getElementById("maternoRfc").value;
		document.getElementById("rfc").value;
		document.getElementById("idPersona").value;
		
		document.getElementById("op").value="guardarFisicas";
		document.forms[0].submit();
	}

	
	function jsEliminarDictamen(){

		document.getElementById("idProsOperDictamen").value;
		document.getElementById("op").value="eliminaDictamen";
		document.forms[0].submit();
		
	}
	

	function jsActualizaRfc(){
		
		document.getElementById("rfcProspecto").value;
		document.getElementById("idProsOperDictamen").value;
		document.getElementById("op").value="actualizaProspectoOpera";
		document.forms[0].submit();
		
	}
	
	
	
	
	
	
	
	
	

	function jsConsultaPenalizaciones(){
		document.getElementById("idConsultas").value;
		document.getElementById("op").value="consultarPenalizaciones";
		document.forms[0].submit();
	}
	
	function jsConsultaCobrosPenalizaciones(){
		document.getElementById("idConsultas").value;
		document.getElementById("op").value="consultarCobrosPenalizaciones";
		document.forms[0].submit();
		
	}
	
	function jsConsultaAmortizacion(){
		document.getElementById("idConsultas").value;
		document.getElementById("op").value="consultarAmortizaciones";
		document.forms[0].submit();
		
	}
	
	function jsConsultaCobrosAmortizacion(){
		document.getElementById("idConsultas").value;
		document.getElementById("op").value="consultarCobrosAmortizaciones";
		document.forms[0].submit();
	}
	
	function jsDetCobros(){
		document.getElementById("idConsultas").value;
		document.getElementById("op").value="consultarDetCobros";
		document.forms[0].submit();
		
	}
	
	function jsCobros(){
		document.getElementById("idConsultas").value;
		document.getElementById("op").value="consultarCobros";
		document.forms[0].submit();
	}
	
	function jsAsientosContables(){
		document.getElementById("idConsultas").value;
		document.getElementById("op").value="consultarAsientosContables";
		document.forms[0].submit();
	}
	
	
	function jsAsientosGenerar(){
		document.getElementById("idConsultas").value;
		document.getElementById("op").value="generarAsientosContables";
		document.forms[0].submit();
	}
	
	
	function jsEliminarPenalizacion(){
		document.getElementById("idConsultas").value;
		document.getElementById("op").value="eliminarPenalizaciones";
		document.forms[0].submit();

	}
	
	function jsCobrosPenalizacion(){
		document.getElementById("idConsultas").value;
		document.getElementById("op").value="eliminarCobrosPenalizaciones";
		document.forms[0].submit();

	}
	
	function jsActualizarAmortizacion(){
		document.getElementById("idConsultas").value;
		document.getElementById("recibo").value;
		document.getElementById("op").value="actualizarAmortizaciones";
		document.forms[0].submit();

	}
	
	function jsActualizarCobrosAmortiza(){
		document.getElementById("idConsultas").value;
		document.getElementById("recibo").value;
		document.getElementById("op").value="actualizarCobrosAmortizaciones";
		document.forms[0].submit();

	}
	
	function jsActualizarDetCobros(){
		document.getElementById("idConsultas").value;
		document.getElementById("fechaCobro").value;
		document.getElementById("op").value="actualizarDetCobros";
		document.forms[0].submit();

	}
	
	function jsActualizaContables(){
		document.getElementById("idConsultas").value;
		document.getElementById("importeContable").value;
		document.getElementById("op").value="actualizarAsientosContables";
		document.forms[0].submit();

	}
	
	function jsActualizaBandera(){
		document.getElementById("bandera").value;
		document.getElementById("op").value="actualizarBandera";
		document.forms[0].submit();

	}
	
	
	function jsFormatoPago(){
		document.getElementById("idConsultas").value;
		document.getElementById("formatoPago").value;
		document.getElementById("op").value="actualizarFormato";
		document.forms[0].submit();
	}
	
	function jsConsultarVida(){
		document.getElementById("idProsOperPolizaVida").value;
		document.getElementById("op").value="consultarVida";
		document.forms[0].submit();
	}
	
	
	function jsInsertarVida(){
		document.getElementById("idProsOperPolizaVida").value;
		document.getElementById("op").value="guardarVida";
		document.forms[0].submit();
	}
	
	
	function jsExpedientes(){
		document.getElementById("idConsultas").value;
		document.getElementById("op").value="consultarExpediente";
		document.forms[0].submit();
	}
	

	function jsConsultaMorales(){
		document.getElementById("razonSocial").value;
		document.getElementById("rfcM").value;
		document.getElementById("idPersonaM").value;
		
		document.getElementById("op").value="consultarMorales";
		document.forms[0].submit();
	}
	
	function jsGuardarMorales(){
		document.getElementById("razonSocial").value;
		document.getElementById("rfcM").value;
		document.getElementById("idPersonaM").value;
		
		document.getElementById("op").value="guardarMorales";
		document.forms[0].submit();
	}
	
	function jsCargarPena(){
		document.getElementById("cargoMora").value;
		document.getElementById("moraIva").value;
		document.getElementById("reciboMora").value;
		
		document.getElementById("op").value="guardarNuevaPenalizacion";
		document.forms[0].submit();

	}
	
	
	function jsCargarCobrosPena(){
		document.getElementById("cargoMora").value;
		document.getElementById("moraIva").value;
		document.getElementById("reciboMora").value;
		
		document.getElementById("idPenalizacion").value;
		document.getElementById("idDetCobro").value;

		document.getElementById("op").value="guardarNuevaCobrosPenalizacion";
		document.forms[0].submit();

	}
	
	function jsMensualidad(){
		document.getElementById("idConsultas").value;
		document.getElementById("mensualidad").value;
		document.getElementById("op").value="actualizaMensualidad";
		document.forms[0].submit();
		
	}
	
	function jsConsultarObservaciones(){
		document.getElementById("idConsultas").value;
		document.getElementById("observacion").value;
		document.getElementById("op").value="consultarObservaciones";
		document.forms[0].submit();
		
	}
	
	function jsConsultarObs(){
		document.getElementById("observacionIdOper").value;
		document.getElementById("observacionOcular").value;
		document.getElementById("op").value="observacionesConsulta";
		document.forms[0].submit();
	}

	function jsActualizaObs(){
		document.getElementById("observacionIdOper").value;
		document.getElementById("observacionOcular").value;
		document.getElementById("op").value="observacionesActualiza";
		document.forms[0].submit();
	}
	
	function jsActualizarEstatus(){
		document.getElementById("idEstatus").value;
		document.getElementById("idPeriodo").value;
		document.getElementById("idPropietario").value;
		document.getElementById("op").value="actualizarEstatus";
		document.forms[0].submit();
		
	}
	
	function jsActualizarFacturas(){
		document.getElementById("idPeriodoFactura").value;
		document.getElementById("idPropietarioFactura").value;
		document.getElementById("op").value="actualizarFacturas";
		document.forms[0].submit();
		
	}
	
	function jsCalcularCat(){
		document.getElementById("idProsOperCat").value;
		document.getElementById("op").value="calcularCat";
		document.forms[0].submit();
	}
	
	function jsSaldo(){
		document.getElementById("idConsultas").value;
		document.getElementById("op").value="eliminarSaldo";
		document.forms[0].submit();
	}
	
	function jsInsertarAsiento(){
		document.getElementById("idConsultas").value;
		
		document.getElementById("idCuenta").value;
		document.getElementById("tipoReferencia").value;
		document.getElementById("idTransaccion").value;
		document.getElementById("idContabilidad").value;
		document.getElementById("subIdentificador").value;
		document.getElementById("importeDinero").value;
		document.getElementById("naturaleza").value;
		document.getElementById("reciboConta").value;
		document.getElementById("referencia").value;
		document.getElementById("reverso").value;
		document.getElementById("op").value="insertarAsiento";
		document.forms[0].submit();
		
	}
	
	function jsEliminarProspecto(){
		document.getElementById("estatusPros").value;
		document.getElementById("rolPros").value;
		document.getElementById("accesorioPros").value;
		
		document.getElementById("op").value="eliminarProspecto";
		document.forms[0].submit();
	}	
	
	function jsEliminarProspectoReal(){
		document.getElementById("estatusPros").value;
		document.getElementById("rolPros").value;
		document.getElementById("accesorioPros").value;
		
		document.getElementById("op").value="eliminarProspectoReal";
		document.forms[0].submit();
	}
	
	
	function jsReportesPld(){
		 var elemBotonReportesPld = document.getElementById('hideBotonReportesPld');
		 elemBotonReportesPld.style.display="none";
		 
		 cobranza.getConsultarUsuario("dato",function(result){
			    if(result == 3443 || result == 3445 || result == 3446 || result == 3447 || result == 3448 || result == 2686){  
			    	elemBotonReportesPld.style.display="block";
	    		}
		 });		 

	}


	function jsMostrarObservaTotal(){
		document.getElementById("idConsultas").value;
		document.getElementById("idObservacion").value;
		document.getElementById("observacion").value;
		document.getElementById("op").value="mostrarObservaTotal";
		document.forms[0].submit();
		
	}
	
	
	function jsGuardarObservaTotal(){
		document.getElementById("idConsultas").value;
		document.getElementById("idObservacion").value;
		document.getElementById("observacion").value;
		document.getElementById("op").value="actualizaComentario";
		document.forms[0].submit();
		
	}
		
	function jsValorBuro(){
		document.getElementById("idConsultas").value;
		document.getElementById("fechaUno").value;
		document.getElementById("fechaDos").value;
		document.getElementById("op").value="guardarValorBuro";
		document.forms[0].submit();
	}
	
	function jsCovidMarzo(){
		document.getElementById("op").value="guardarComisionTotalCovidMarzo";
		document.forms[0].submit();
	}
	function jsCovidMarzoFase2(){
		document.getElementById("op").value="guardarComisionTotalCovidMarzoFaseDos";
		document.forms[0].submit();
	}

	function jsCovidAbril(){
		document.getElementById("op").value="guardarComisionTotalCovidAbril";
		document.forms[0].submit();
	}
	function jsCovidMayo(){
		document.getElementById("op").value="guardarComisionTotalCovidMayo";
		document.forms[0].submit();
	}

	function jsCovidMayoSeis(){
		document.getElementById("op").value="guardarComisionTotalCovidMayoSeis";
		document.forms[0].submit();
	}
	
	function jsCovidParcialMarzo(){
		alert("guardarComisionParcialCovidMarzo");
		document.getElementById("op").value="guardarComisionParcialCovidMarzo";
		document.forms[0].submit();
	}
	function jsCovidParcialMarzoFase2(){
		alert("guardarComisionParcialCovidMarzoFaseDos");
		document.getElementById("op").value="guardarComisionParcialCovidMarzoFaseDos";
		document.forms[0].submit();
	}
	function jsCovidParcialAbril(){
		alert("guardarComisionParcialCovidAbril");
		document.getElementById("op").value="guardarComisionParcialCovidAbril";
		document.forms[0].submit();
	}
	function jsCovidParcialMayo(){
		alert("guardarComisionParcialCovidMayo");
		document.getElementById("op").value="guardarComisionParcialCovidMayo";
		document.forms[0].submit();
	}
	
	function jsCovidParcialMayoSeis(){
		alert("guardarComisionParcialCovidMayoSeis");
		document.getElementById("op").value="guardarComisionParcialCovidMayoSeis";
		document.forms[0].submit();
	}
	
	function jsOtis(){
		alert("guardarComisionParcialOtisSeis");
		document.getElementById("op").value="guardarComisionParcialOtisSeis";
		document.forms[0].submit();
	}
	
	function jsSaldos(){
		document.getElementById("op").value="consultarSaldosComision";
		document.forms[0].submit();
	}

	function jsSaldosEliminar(){
		document.getElementById("op").value="eliminarSaldosComision";
		document.forms[0].submit();
	}

	function jsSaldosInsert(){
		document.getElementById("op").value="insertarSaldosComision";
		document.forms[0].submit();
	}
	
	function jsComiIndiviEliminar(){
		document.getElementById("op").value="eliminarComisionIndividual";
		document.forms[0].submit();
	}	
	
	function jsComiIndiviGenerar(){
		document.getElementById("op").value="insertarComisionIndividual";
		document.forms[0].submit();
	}	
	
	function jsEliminarAsiento(){
		document.getElementById("op").value="eliminarAsiento";
		document.forms[0].submit();
	}	
	
	function jsPropietario(){
		document.getElementById("op").value="actualizarPropietario";
		document.getElementById("reciboForma").value;
		document.forms[0].submit();
	}	

	function jsReversoMasivo(){
		document.getElementById("op").value="aplicarReversosMasivos";
		document.forms[0].submit();
	}
	
	function jsAgrupador(){
		document.getElementById("op").value="consultarComisionDetCobro";
		document.forms[0].submit();
	}
	
	function jsActualizarDet(){
		document.getElementById("op").value="actualizarDetCobro";
		document.forms[0].submit();
	}
	
	function jsReversoComisionado(){
		document.getElementById("op").value="consultarReversoComision";
		document.forms[0].submit();
	}
	function jsReversoLogico(){
		document.getElementById("op").value="insertarReversoLogico";
		document.forms[0].submit();
	}
	
	function jsEliminarSci(){
		document.getElementById("op").value="eliminarRelAsientos";
		document.forms[0].submit();
	}
	
	function jsTablaDetalle(){
		document.getElementById("op").value="generarTablaDetalle";
		document.forms[0].submit();
	}
	
	function jsTablaDetalleLdAuto(){
		document.getElementById("op").value="generarTablaDetalleAuto";
		document.forms[0].submit();
	}
	
	function jsTablaDetalleLdPersonal(){
		document.getElementById("op").value="generarTablaDetallePersonal";
		document.forms[0].submit();
	}
	
	function jsEditarComi(){
		document.getElementById("op").value="actalizarComisionRecibo";
		document.forms[0].submit();
	}
	
	function jsInserComi(){
		document.getElementById("op").value="insertarComisionRecibo";
		document.forms[0].submit();
	}
	
	function jsEliminarComi(){
		document.getElementById("op").value="eliminarComisionRecibo";
		document.forms[0].submit();
	}
	
	function jsConsultarComi(){
		document.getElementById("op").value="consultarComision";
		document.forms[0].submit();
	}	
	
	function jsPlantilla(){
		document.getElementById("op").value="editarEncabezados";
		document.getElementById("reciboForma").value;
		document.forms[0].submit();
	}	
	
	function jsEliminarReconstruir(){
	
		if(!confirm("Desea Generar eliminacion ? ")){
			return;
		}
	    document.getElementById("conjuntoIdOperAplicados").value;
		document.getElementById("op").value="eliminarComisionReConstruida";
		document.forms[0].submit();
	}	

	function jsReConstruir(){
	
		if(!confirm("Desea Generar construccion ? ")){
			return;
		}
	    document.getElementById("conjuntoIdOperAplicados").value;
		document.getElementById("op").value="ejecutarComisionRe";
		document.forms[0].submit();
	}	
	
	function jsDuplicados(){
		document.getElementById("op").value="consultarDuplicados";
		document.forms[0].submit();
	
	}

	function jsPagoNominal(){
		document.getElementById("op").value="consultarPagoNominalDeudaCovid";
		document.forms[0].submit();
	
	}
	
	function jsVigentesConta(){
		document.getElementById("op").value="consultarVigentesContables";
		document.forms[0].submit();
	
	}
	
	function jsValorVida(){
		document.getElementById("op").value="guardarSeguroVidaCotizacion";
		document.forms[0].submit();
	}
	
	function jsRiesgo(){
		document.getElementById("op").value="consultarDictamen";
		document.forms[0].submit();
	}
	
	function jsPldMasivo(){
		document.getElementById("op").value="guardarHistoricoPld";
		document.forms[0].submit();
	}
	
	function jsEfra(){
		document.getElementById("op").value="generarEfra";
		document.forms[0].submit();
	}
	
	function jsEfraRepeti(){
		document.getElementById("op").value="generarEfraRepetitivo";
		document.forms[0].submit();
	}
	
	function jsEfraUdi(){
		document.getElementById("op").value="generarEfraUdi";
		document.forms[0].submit();
	}

	function jsSciCuenta(){
		document.getElementById("op").value="guardarCuentaSci";
		document.forms[0].submit();
	}
	
	
	function jsActualizarTipoPago(){
		document.getElementById("op").value="guardarTipoPago";
		document.getElementById("recibo").value;
		document.forms[0].submit();
	}
		
	function jsConsultarMalasAplicaciones(){
		document.getElementById("op").value="consultarMalasAplicaciones";
		document.getElementById("recibo").value;
		document.forms[0].submit();
	}

	function jsActualizarTipoAplicacion(){
		document.getElementById("op").value="guardarTipoAplicacionCobro";
		document.getElementById("recibo").value;
		document.forms[0].submit();
	}
	
	function jsGuardarCalculoMora(){
		document.getElementById("op").value="guardarCalculadoMoratorio";
		document.getElementById("calculoMoratorio").value;
		document.getElementById("reciboMoratorioCalculado").value;
		document.getElementById("idOperMoratorioCalculado").value;
		document.forms[0].submit();
	}

	function jsActualizarCalculoMora(){
		document.getElementById("op").value="actualizarCalculadoMoratorio";
		document.getElementById("calculoMoratorio").value;
		document.getElementById("idCalculado").value;
		document.forms[0].submit();
	}

	function jsConsultarCalculoMora(){
		document.getElementById("op").value="consultarCalculadoMoratorio";
		document.getElementById("idOperMoratorioCalculado").value;
		document.forms[0].submit();
	}

	function jsConsultaContra(){
		document.getElementById("op").value="consultarCalculadoContraAsignado";
		document.forms[0].submit();
	}

	function jsConstruirIndividual(){
	    document.getElementById("conjuntoIdOperAplicados").value;
		document.getElementById("fechaEntradaIndividual").value;
		document.getElementById("op").value="ejecutarComisionReIndividual";
		document.forms[0].submit();
	}

	function jsEliminarIndividual(){
	    document.getElementById("conjuntoIdOperAplicados").value;
		document.getElementById("fechaEntradaIndividual").value;
		document.getElementById("op").value="eliminarComisionReConstruidaIndividual";
		document.forms[0].submit();
	}


	function jsHistoricoIva(){
	    document.getElementById("idBusquedaIva").value;
		document.getElementById("claveIva").value;
		document.getElementById("fechaInicioIva").value;
		document.getElementById("fechaFinIva").value;
		document.getElementById("tipoCarteraIva").value;
		
		document.getElementById("op").value="actualizarIvaHistorico";
		document.forms[0].submit();
	}

	function jsEliminarAsientos(){
		
		if(!confirm("Desea Eliminar contables ? ")){
			return;
		}
	    document.getElementById("idContabilidadElimina").value;
		document.getElementById("idTransaccionElimina").value;
		document.getElementById("idOperElimina").value;
		document.getElementById("op").value="eliminarAsientosContables";
		document.forms[0].submit();
	}
	
	function jsConsultaIdContabilidad(){
		
		document.getElementById("idContabilidadConsulta").value;
		document.getElementById("op").value="consultarIdContabilidad";
		document.forms[0].submit();
	}
	
	
	function jsPass(){
		
		document.getElementById("idServicio").value;
		document.getElementById("tipoServicio").value;
		document.getElementById("idAmbiente").value;
		document.getElementById("idProveedor").value;
		document.getElementById("passwordRemoto").value;

		document.getElementById("op").value="acualizarServiciosRemotosPass";
		document.forms[0].submit();
	}
	
	function jsTimeOut(){
		
		document.getElementById("idServicio").value;
		document.getElementById("tipoServicio").value;
		document.getElementById("idAmbiente").value;
		document.getElementById("idProveedor").value;
		document.getElementById("timeout").value;

		document.getElementById("op").value="acualizarServiciosRemotosTimeOut";
		document.forms[0].submit();
	}
	
	function jsInsertarGuia(){
		document.getElementById("idGuia").value;
		document.getElementById("tablaGuia").value;
		document.getElementById("campoGuia").value;
		document.getElementById("idTransaccionGuia").value;
		document.getElementById("naturalezaGuia").value;
		document.getElementById("idCuentaGuia").value;
		document.getElementById("condicionGuia").value;
		document.getElementById("idSubIdntificadorGuia").value;
		document.getElementById("op").value="guardarGuia";
		document.forms[0].submit();
	}
	
	function jsEliminarGuia(){
		document.getElementById("idGuia").value;
		document.getElementById("op").value="eliminarGuia";
		document.forms[0].submit();
	}
	
	function jsEliminaExtras(){
		document.getElementById("idConsultas").value;
		document.getElementById("conjuntoIdOperAplicados").value;
		document.getElementById("op").value="eliminarVariantesExtra";
		document.forms[0].submit();
	}
	
	function jsMuestraError(idCargaArchivo, nombreArchivo){
		var url = "<%=request.getContextPath()%>/consultaErroresCargaArchivos.do?";
			url += "op=Listar";
	        url += "&idCargaArchivo=" + idCargaArchivo;
	        url +="&nombreArchivoEntrada=" + nombreArchivo;
	  	window.open(url,"", "directories=no, location=no, menubar=no, scrollbars=yes, statusbar=no, tittlebar=no, width=1000, height=900");
		
	}
	
	function jsConsultaXls(idCargaArchivo, nombreArchivo){
		document.getElementById("idCargaArchivo").value=idCargaArchivo;
		document.getElementById("nombreArchivo").value=nombreArchivo;
		document.getElementById("op").value="exportar";
		document.forms[0].submit();

	}
	
	function jsGuardar(){

		if(document.getElementById("archivoPanelSolar").value == ""){
			alert("No se ha seleccionado el archivo de carga");
			return;
		}
		
		if(!confirm("Desea guardar Carga de Panel solar de forma definitiva ")){
			return;
		}
		
		document.getElementById("op").value="guardarPanelSolar";
		document.forms[0].submit();
	}
	
	function jsGuardarMorales(){

		if(document.getElementById("archivoPanelSolar").value == ""){
			alert("No se ha seleccionado el archivo de carga");
			return;
		}
		
		if(!confirm("Desea guardar Carga de Panel solar de forma definitiva ")){
			return;
		}
		
		document.getElementById("op").value="guardarPanelSolarMorales";
		document.forms[0].submit();
	}
	
	
	function jsGuardarLdMorales(){

		if(document.getElementById("archivoPanelSolar").value == ""){
			alert("No se ha seleccionado el archivo de carga");
			return;
		}
		
		if(!confirm("Desea guardar Carga de auto morales forma definitiva ")){
			return;
		}
		
		document.getElementById("op").value="guardarAutoMorales";
		document.forms[0].submit();
	}
	
	function jsGuardarLdFisicas(){
		
		if(document.getElementById("archivoPanelSolar").value == ""){
			alert("No se ha seleccionado el archivo de carga");
			return;
		}
		
		if(!confirm("Desea guardar Carga de auto fisicas forma definitiva ")){
			return;
		}
		
		document.getElementById("op").value="guardarAutoFisicas";
		document.forms[0].submit();
	}
	
	function jsGuardarLdPersonales(){
		
		if(document.getElementById("archivoPanelSolar").value == ""){
			alert("No se ha seleccionado el archivo de carga");
			return;
		}
		
		if(!confirm("Desea guardar Carga de Creditos personales de forma definitiva ")){
			return;
		}
		
		document.getElementById("op").value="guardarCredPersonales";
		document.forms[0].submit();
	}
	
	function jsConsultaPanel(){
		document.getElementById("op").value="consultarPaneles";
		document.forms[0].submit();
	}
	
	function jsConsultaLd(){
		document.getElementById("op").value="consultarLdAuto";
		document.forms[0].submit();
	}
	
	function jsGuardarCovidMigrado(){
		document.getElementById("op").value="guardarCovidMigracion";
		document.forms[0].submit();
	}
	
	function jsConsultaBitacora(){
		document.getElementById("op").value="consultarBitacora";
		document.forms[0].submit();
	}
	
	function jsEliminaBitacora(){
		document.getElementById("op").value="guardarEliminacionBitacora";
		document.forms[0].submit();
	}
	
	
	
</script>
</head>
<body onLoad="iniciaMascara();jsReportesPld();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">

<html:form method="POST" action="/ReportePld" enctype="multipart/form-data">
	<table align="center" width="100%" cellspacing="0" cellpadding="0" border="0">
		<tr>
			<td align="center" class="SubTit" colspan="2">
				PLD Reportes 
			</td>
		</tr>
		<tr>
			<td align="left" class="SubTit" colspan="2">
				Archivos OMNI[<nested:write name="frmReportePld" property="mensajeCargaExito"  />]
			</td>
		</tr>
		<tr>
		<td>
			<table width="100%">
			<tr>
				<td align="left">
					<table width="100%" >
						<tr>
							<td align="left" class="SubTit" width="100%">
								Accounts
							</td>
						</tr>
							
					</table>
				</td>
			</tr>
			</table>
		</td>				
		</tr>				
		
		<tr class="pestana" align="center">
			<td>
				<table width="100%">
					<tr>
				            <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.fecIni"/></td>
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaInicialAccounts" styleId="fechaInicialAccounts" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaInicialAccounts",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario1"});
				                </script>
				            </td>
				            <td width="10%" class="datos">
				            	<bean:message key="menuCriteriosConsulta.fecFin"/>
				            </td>
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaFinAccounts"  styleId="fechaFinAccounts" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaFinAccounts",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario2"});
				                </script>
				            </td>
				            <td>
				            <html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsConsultarAccounts();"/>
				            </td>
				            <td>
				            <html:button property="generar" value="Generar" styleClass="boton"  onclick="jsGenerarAccounts();"/>
				            </td>
          			</tr>
					
				</table>
			</td>
		</tr>
		

		<tr>
		<td>
			<table width="100%">
			<tr>
				<td align="left">
					<table width="100%">
						<tr>
							<td align="left" class="SubTit" width="100%">
								Addresses
							</td>
						</tr>
							
					</table>
				</td>
			</tr>
			</table>
		</td>				
		</tr>	

		
		<tr class="pestana" align="center">
			<td>
				<table width="100%">
					
					<tr>
				            <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.fecIni"/></td>
				            
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaInicialAddresses" styleId="fechaInicialAddresses" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario3" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaInicialAddresses",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario3"});
				                </script>
				            </td>
				            
				            
				            <td width="10%" class="datos">
				            	<bean:message key="menuCriteriosConsulta.fecFin"/>
				            </td>
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaFinAddresses"  styleId="fechaFinAddresses" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario4" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaFinAddresses",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario4"});
				                </script>
				            </td>
				            <td>
				            <html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsConsultarAddresses();"/>
				            </td>
				            <td>
				            <html:button property="generar" value="Generar" styleClass="boton"  onclick="jsGenerarAddresses();"/>
				            </td>
				            
				            
				            
          			</tr>
					
					
					
				</table>
			</td>
		</tr>
		
		<tr>
		<td>
			<table width="100%">
			<tr>
				<td align="left">
					<table width="100%">
						<tr>
							<td align="left" class="SubTit" width="100%">
								Customers
							</td>
						</tr>
							
					</table>
				</td>
			</tr>
			</table>
		</td>				
		</tr>	
		
		<tr class="pestana" align="center">
			<td>
				<table width="100%">
					<tr>
				            <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.fecIni"/></td>
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaInicialCustomers" styleId="fechaInicialCustomers" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario5" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaInicialCustomers",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario5"});
				                </script>
				            </td>
				            <td width="10%" class="datos">
				            	<bean:message key="menuCriteriosConsulta.fecFin"/>
				            </td>
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaFinCustomers"  styleId="fechaFinCustomers" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario6" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaFinCustomers",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario6"});
				                </script>
				            </td>
				            <td>
				            <html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsConsultarCustomers();"/>
				            </td>
				            <td>
				            <html:button property="generar" value="Generar" styleClass="boton"  onclick="jsGenerarCustomers();"/>
				            </td>
				            
          			</tr>
					
					
					
				</table>
			</td>
		</tr>
		
		
		
		<tr>
		<td>
			<table width="100%">
			<tr>
				<td align="left">
					<table width="100%">
						<tr>
							<td align="left" class="SubTit" width="100%">
								Transactions
							</td>
						</tr>
							
					</table>
				</td>
			</tr>
			</table>
		</td>				
		</tr>	
		
		<tr class="pestana" align="center">
			<td>
				<table width="100%">
					<tr>
				            <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.fecIni"/></td>
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaInicialTransactions" styleId="fechaInicialTransactions" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario7" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaInicialTransactions",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario7"});
				                </script>
				            </td>
				            <td width="10%" class="datos">
				            	<bean:message key="menuCriteriosConsulta.fecFin"/>
				            </td>
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaFinTransactions"  styleId="fechaFinTransactions" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario8" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaFinTransactions",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario8"});
				                </script>
				            </td>
				            <td>
				            <html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsConsultarTransactions();"/>
				            </td>
				            <td>
				            <html:button property="generar" value="Generar" styleClass="boton"  onclick="jsGenerarTransactions();"/>
				            </td>
				            
          			</tr>
					
					
				</table>
			</td>
		</tr>
		
		
		<tr>
		<td>
			<table width="100%">
			<tr>
				<td align="left">
					<table width="100%">
						<tr>
							<td align="left" class="SubTit" width="100%">
								Transactions Consulta y Generacion Masiva [sin matriz de dias]
							</td>
							
						</tr>
					</table>
				</td>
			</tr>
			</table>
		</td>				
		</tr>	
		
		<tr class="pestana" align="center">
			<td>
				<table width="100%">
					<tr>
				            <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.fecIni"/></td>
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaInicialTransactionsT" styleId="fechaInicialTransactionsT" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario9" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaInicialTransactionsT",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario9"});
				                </script>
				            </td>
				            <td width="10%" class="datos">
				            	<bean:message key="menuCriteriosConsulta.fecFin"/>
				            </td>
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaFinTransactionsT"  styleId="fechaFinTransactionsT" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario10" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaFinTransactionsT",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario10"});
				                </script>
				            </td>
				            <td>
				            <html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsConsultarTransactionsTotal();"/>
				            </td>
				            <td>
				            <html:button property="generar" value="Generar" styleClass="boton"  onclick="jsGenerarTransactionsTotal();"/>
				            </td>
				            
          			</tr>
				</table>
			</td>
		</tr>
		
		
		
		
		<tr>
		<td>
			<table width="100%">
			<tr>
				<td align="left">
					<table width="100%">
						<tr>
							<td align="left" class="SubTit" width="100%">
								Accounts Consulta y Generacion Masiva [sin matriz de dias]
							</td>
							
						</tr>
					</table>
				</td>
			</tr>
			</table>
		</td>				
		</tr>	
		
		<tr class="pestana" align="center">
			<td>
				<table width="100%">
					<tr>
				            <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.fecIni"/></td>
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaInicialAccountT" styleId="fechaInicialAccountT" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario44" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaInicialAccountT",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario44"});
				                </script>
				            </td>
				            <td width="10%" class="datos">
				            	<bean:message key="menuCriteriosConsulta.fecFin"/>
				            </td>
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaFinAccountT"  styleId="fechaFinAccountT" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario55" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaFinAccountT",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario55"});
				                </script>
				            </td>
				            <td>
				            <html:button property="generar" value="Generar" styleClass="boton"  onclick="jsGenerarAccountsTotal();"/>
				            </td>
				            
          			</tr>
				</table>
			</td>
		</tr>
		
		
		
				
		<tr>
		<td>
			<table width="100%">
			<tr>
				<td align="left">
					<table width="100%">
						<tr>
							<td align="left" class="SubTit" width="100%">
								Address Consulta y Generacion Masiva [sin matriz de dias]
							</td>
							
						</tr>
					</table>
				</td>
			</tr>
			</table>
		</td>				
		</tr>	
		
		<tr class="pestana" align="center">
			<td>
				<table width="100%">
					<tr>
				            <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.fecIni"/></td>
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaInicialAddressT" styleId="fechaInicialAddressT" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario66" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaInicialAddressT",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario66"});
				                </script>
				            </td>
				            <td width="10%" class="datos">
				            	<bean:message key="menuCriteriosConsulta.fecFin"/>
				            </td>
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaFinAddressT"  styleId="fechaFinAddressT" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario77" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaFinAddressT",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario77"});
				                </script>
				            </td>
				            <td>
				            <html:button property="generar" value="Generar" styleClass="boton"  onclick="jsGenerarAddressesTotal();"/>
				            </td>
				            
          			</tr>
				</table>
			</td>
		</tr>
		
		
		
		<tr>
		<td>
			<table width="100%">
			<tr>
				<td align="left">
					<table width="100%">
						<tr>
							<td align="left" class="SubTit" width="100%">
								Customers Consulta y Generacion Masiva [sin matriz de dias]
							</td>
							
						</tr>
					</table>
				</td>
			</tr>
			</table>
		</td>				
		</tr>	
		
		<tr class="pestana" align="center">
			<td>
				<table width="100%">
					<tr>
				            <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.fecIni"/></td>
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaInicialCustomersT" styleId="fechaInicialCustomersT" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario88" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaInicialCustomersT",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario88"});
				                </script>
				            </td>
				            <td width="10%" class="datos">
				            	<bean:message key="menuCriteriosConsulta.fecFin"/>
				            </td>
				            <td width="30%">
				              <html:text name="frmReportePld" property="fechaFinCustomersT"  styleId="fechaFinCustomersT" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario99" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaFinCustomersT",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario99"});
				                </script>
				            </td>
				            <td>
				            <html:button property="generar" value="Generar" styleClass="boton"  onclick="jsGenerarCustomersTotal();"/>
				            </td>
				            
          			</tr>
				</table>
			</td>
		</tr>
		
		
		
		<tr class="pestana" align="center">
			<td>
				<table width="100%">
					<tr>
				            <td>
				            <html:button property="limpiar" value="Limpiar" styleClass="boton"  onclick="jsLimpiar();"/>
				            </td>
          			</tr>
          			<tr>
				            <td>
				            <html:button property="fechas" value="Fechas" styleClass="boton"  onclick="jsFechas();"/>
				            </td>
          			</tr>
				</table>
			</td>
		</tr>
		
		
		<!-- listas ---------------------------------------------------------------------------------------------------->
		<tr>
			<td>
			
            <display:table name="listaAccounts" pagesize="10" id="row" class="EstiloFM"  
            			   requestURI="/ReportePld.do?op=init" >
		    <display:column title="deptno" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="deptno" />
		    </display:column>
		    <display:column title="BranchCode" headerClass="hd11" style="text-align: center; Width:10%">
				   	<nested:write name="row" property="branchCode" />
		    </display:column>
		    <display:column title="Acctno" headerClass="hd11" style="text-align: center; Width:10%">
				   	<nested:write name="row" property="acctno" />
		    </display:column>
		    <display:column title="Custcd" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="custcd" />
		    </display:column>
		    <display:column title="Opendate" headerClass="hd11" style="text-align: center; Width:10%">
				   	<nested:write name="row" property="opendate" />
		    </display:column>
		    <display:column title="Status" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="status" />
		    </display:column>
		    <display:column title="Closedate" headerClass="hd11" style="text-align: center; Width:10%">
				   	<nested:write name="row" property="closedate" />
		    </display:column>
		    <display:column title="Createdby" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="createdby" />
		    </display:column>
		    <display:column title="Sellmgr" headerClass="hd11" style="text-align: center; Width:10%">
				   	<nested:write name="row" property="sellmgr" />
		    </display:column>
		    <display:column title="Prdcd" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="prdcd" />
		    </display:column>
		    <display:column title="UniqueRefNoCr" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="uniqueRefNoCr" />
		    </display:column>
		    <display:column title="DateOfContract" headerClass="hd11" style="text-align: center; Width:10%">
				   	<nested:write name="row" property="dateOfContract" />
		    </display:column>
		    <display:column title="ActivationDate" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="activationDate" />
		    </display:column>
		    <display:column title="NoofmonthsCr" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="noofmonthsCr" />
		    </display:column>
		    <display:column title="VehiclePrice" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="vehiclePrice" />
		    </display:column>
		    <display:column title="VehicleDesc" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="vehicleDesc" />
		    </display:column>
		    <display:column title="VehicleMod" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="vehicleMod" />
		    </display:column>
			<display:column title="VehicleIdentNum" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="vehicleIdentNum" />
		    </display:column>
		    <display:column title="VehicleEnginNumber" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="vehicleEnginNumber" />
		    </display:column>
		    <display:column title="VehicleRegNo" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="vehicleRegNo" />
		    </display:column>
		    <display:column title="VehicleClassification" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="vehicleClassification" />
		    </display:column>
							    
			</display:table>
            </td>
        </tr>
		<tr>
			<td>
            <display:table name="listaAddresses" pagesize="10" id="row" class="EstiloFM"
            			   requestURI="/ReportePld.do?op=init" >
 							    <display:column title="Deptno" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="deptno" />
							    </display:column>
							    <display:column title="Serialno" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="serialno" />
							    </display:column>
							    <display:column title="Addressrectype" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="addressrectype" />
							    </display:column>
							    <display:column title="Custrectype" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="custrectype" />
							    </display:column>
							    <display:column title="Custno" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="custno" />
							    </display:column>
							    <display:column title="Custname" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="custname" />
							    </display:column>
							    <display:column title="Updatedate" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="updatedate" />
							    </display:column>
							    <display:column title="Dob" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="dob" />
							    </display:column>
							    <display:column title="Nationality" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="nationality" />
							    </display:column>
							    <display:column title="Addr2" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="addr2" />
							    </display:column>
							    <display:column title="Addr3" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="addr3" />
							    </display:column>
							    <display:column title="NoInt" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="noInt" />
							    </display:column>
							    <display:column title="Addr1" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="addr1" />
							    </display:column>
							    <display:column title="Delegacion" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="delegacion" />
							    </display:column>
							    <display:column title="City" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="city" />
							    </display:column>
							    <display:column title="PobFederalEntity" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="pobFederalEntity" />
							    </display:column>
							    <display:column title="PinCode" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="pinCode" />
							    </display:column>
							    <display:column title="State" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="state" />
							    </display:column>
							    <display:column title="Country" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="country" />
							    </display:column>
							    <display:column title="Itentificationtype1" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="itentificationtype1" />
							    </display:column>
							    <display:column title="Identificationval1" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="identificationval1" />
							    </display:column>
							    <display:column title="Identificationexpiry" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="identificationexpiry" />
							    </display:column>
							    <display:column title="Phoneno" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="phoneno" />
							    </display:column>
							    <display:column title="Officephoneno" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="officephoneno" />
							    </display:column>
							    
			</display:table>
            </td>
        </tr>
		<tr>
			<td>
            <display:table name="listaCustomers" pagesize="10" id="row" class="EstiloFM" 
            			   requestURI="/ReportePld.do?op=init" >
 							    <display:column title="Deptno" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="deptno" />
							    </display:column>
							    <display:column title="Updatedate" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="updatedate" />
							    </display:column>
							    <display:column title="Custno" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="custno" />
							    </display:column>
							    <display:column title="Custname" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="custname" />
							    </display:column>
							    <display:column title="Custtype" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="custtype" />
							    </display:column>
							    <display:column title="CustStatus" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="custStatus" />
							    </display:column>
							    <display:column title="Brcd" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="brcd" />
							    </display:column>
							    <display:column title="Introductorymgr" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="introductorymgr" />
							    </display:column>
							    <display:column title="Currentmgr" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="currentmgr" />
							    </display:column>
							    <display:column title="CustOpendt" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="custOpendt" />
							    </display:column>
							    <display:column title="Typeofnusiness" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="typeofnusiness" />
							    </display:column>
							    <display:column title="Typeofnusiness2" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="typeofnusiness2" />
							    </display:column>
							    <display:column title="Gender" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="gender" />
							    </display:column>
							    <display:column title="PobFederalEntity" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="pobFederalEntity" />
							    </display:column>
							    <display:column title="Dob" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="dob" />
							    </display:column>
							    <display:column title="PobFederalEntity" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="pobFederalEntity" />
							    </display:column>
							    <display:column title="Residencia" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="residencia" />
							    </display:column>
							    <display:column title="Pob" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="pob" />
							    </display:column>
							    <display:column title="Nationalitytype" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="nationalitytype" />
							    </display:column>
							    <display:column title="RfcNif" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="rfcNif" />
							    </display:column>
							    <display:column title="Curp" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="curp" />
							    </display:column>
							    <display:column title="Companycat" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="companycat" />
							    </display:column>
							    <display:column title="Occupation" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="occupation" />
							    </display:column>
							    <display:column title="MonthlyIncome" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="monthlyIncome" />
							    </display:column>
							    <display:column title="Emplyersname1" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="emplyersname1" />
							    </display:column>
							    <display:column title="Emailid" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="emailid" />
							    </display:column>
							    <display:column title="Incomesource" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="incomesource" />
							    </display:column>
 							   <display:column title="Mannualrisk" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="mannualrisk" />
							    </display:column>
							   <display:column title="Pep" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="pep" />
							    </display:column>
							   <display:column title="Pepaffinity" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="pepaffinity" />
							    </display:column>
							   <display:column title="Linkto" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="linkto" />
							    </display:column>
							   <display:column title="Referedby" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="referedby" />
							    </display:column>
							   <display:column title="Referedby2" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="referedby2" />
							    </display:column>
							   <display:column title="Comments1" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="comments1" />
							    </display:column>
							   <display:column title="Comments2" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="comments2" />
							    </display:column>
							   <display:column title="OrganisationType" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="organisationType" />
							    </display:column>
							   <display:column title="Noofemployees" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="noofemployees" />
							    </display:column>
							   <display:column title="Totalasset" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="totalasset" />
							    </display:column>
							   <display:column title="CompCapital" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="compCapital" />
							    </display:column>
							   <display:column title="TotalSales" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="totalSales" />
							    </display:column>
							   <display:column title="Corpregno" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="corpregno" />
							    </display:column>
							    <display:column title="DateOfreg" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="dateOfreg" />
							    </display:column>
							    <display:column title="FolioRfc" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="folioRfc" />
							    </display:column>
							    <display:column title="PlaceRegistration" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="placeRegistration" />
							    </display:column>
							    <display:column title="ShareholderName1" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="shareholderName1" />
							    </display:column>
							    <display:column title="Name" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="name" />
							    </display:column>
							    <display:column title="LastName" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="lastName" />
							    </display:column>
							    <display:column title="SecondLastName" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="secondLastName" />
							    </display:column>
							    <display:column title="SecondName" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="secondName" />
							    </display:column>
							    
			</display:table>
            </td>
        </tr>
		<tr>
			<td>
            <display:table name="listaTransactions" pagesize="10" id="row" class="EstiloFM" 
            			   requestURI="/ReportePld.do?op=init" >

 							    <display:column title="P0" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="s0" />
							    </display:column>
							    <display:column title="Txnno" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="txnno" />
							    </display:column>
							    <display:column title="Txnamnt" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="txnamnt" />
							    </display:column>
							    <display:column title="Txdate" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="txdate" />
							    </display:column>
							    <display:column title="Txtype" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="txtype" />
							    </display:column>
							    <display:column title="Cashflowtype" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="cashflowtype" />
							    </display:column>
							    <display:column title="Currcd" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="currcd" />
							    </display:column>
							    <display:column title="Typeopstr" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="typeopstr" />
							    </display:column>
							    <display:column title="Opinstrstr" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="opinstrstr" />
							    </display:column>
							    <display:column title="Region" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="region" />
							    </display:column>
							    <display:column title="Customerno" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="customerno" />
							    </display:column>
							    <display:column title="MontlyAmount" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="montlyAmount" />
							    </display:column>
							    <display:column title="DebitToCustomer" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="debitToCustomer" />
							    </display:column>
							    <display:column title="UniqueIdentificationNo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="uniqueIdentificationNo" />
							    </display:column>
							    <display:column title="Bankname" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="bankname" />
							    </display:column>
							    <display:column title="Acctno" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="acctno" />
							    </display:column>
							    <display:column title="NoOfPayments" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="noOfPayments" />
							    </display:column>
							    <display:column title="Balance" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="balance" />
							    </display:column>
							    <display:column title="AmortizacionCap" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="amortizacionCap" />
							    </display:column>
							    <display:column title="AmortizacionInt" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="amortizacionInt" />
							    </display:column>
							    <display:column title="AmortizacionTax" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="amortizacionTax" />
							    </display:column>
							    <display:column title="ContractDate" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="contractDate" />
							    </display:column>
							    <display:column title="LastpaymnetDate" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="lastpaymnetDate" />
							    </display:column>
							    <display:column title="ComisionOpening" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="comisionOpening" />
							    </display:column>
							    <display:column title="ComisionAgent" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="comisionAgent" />
							    </display:column>
							    <display:column title="PaymentId" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="paymentId" />
							    </display:column>
							    <display:column title="PenaltyAmount" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="penaltyAmount" />
							    </display:column>
							    <display:column title="PenaltyAmountTax" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="penaltyAmountTax" />
							    </display:column>
							    <display:column title="PenaltyDate" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="penaltyDate" />
							    </display:column>
							    <display:column title="PenaltyType" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="penaltyType" />
							    </display:column>
							    <display:column title="IdentificationCharge" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="identificationCharge" />
							    </display:column>
							    <display:column title="ChargePenalty" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="chargePenalty" />
							    </display:column>
							    <display:column title="ChargePenaltyInt" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="chargePenaltyInt" />
							    </display:column>
							    <display:column title="ChargePenaltyTax" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="chargePenaltyTax" />
							    </display:column>
							    <display:column title="ChargePenaltuNo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="chargePenaltuNo" />
							    </display:column>
							    <display:column title="IdCharge" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idCharge" />
							    </display:column>
							    <display:column title="IdBankCharge" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idBankCharge" />
							    </display:column>
							    <display:column title="ChargeCntrlDate" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="chargeCntrlDate" />
							    </display:column>
							    <display:column title="ChargeCollctnType" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="chargeCollctnType" />
							    </display:column>
							    <display:column title="BankRefNo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="bankRefNo" />
							    </display:column>
							    <display:column title="Sortcd" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="sortcd" />
							    </display:column>
							    <display:column title="Customeryn" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="customeryn" />
							    </display:column>
							    <display:column title="ExchangeRate" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="exchangeRate" />
							    </display:column>
							    <display:column title="Fcyamt" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="fcyamt" />
							    </display:column>
							    <display:column title="Country" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="country" />
							    </display:column>
							    <display:column title="Avales" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="avales" />
							    </display:column>
							    
			</display:table>
            </td>
        </tr>
		
	</table>
	
	
	<div id="hideBotonReportesPld" style="display:none;" >
	<table>
		<tr>
			<td>
            <display:table name="listaCobros" pagesize="10" id="row" class="EstiloFM" 
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="idDetCobro" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idDetCobro" />
							    </display:column>
							    <display:column title="referencia" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="referencia" />
							    </display:column>
							    <display:column title="impCobro" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="impCobro" />
							    </display:column>
							    <display:column title="fechaAplicacion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="fechaAplicacion" />
							    </display:column>
							    
			</display:table>
            </td>
        </tr>
		
		<tr>
			<td>
			
            <display:table name="listaFisicas" pagesize="50" id="row" class="EstiloFM" 
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="idPersona" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idPersona" />
							    </display:column>
							    <display:column title="paterno" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="paterno" />
							    </display:column>
							    <display:column title="materno" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="materno" />
							    </display:column>
							    <display:column title="nombre" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="nombre" />
							    </display:column>
							    <display:column title="rfc" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="rfc" />
							    </display:column>
			</display:table>
				<table>
			<tr>
				<td>
						fechaNacimiento;
						nombreRfc;
						paternoRfc;
						maternoRfc;
						rfc;
						idPersona;
				</td>
				<td>
					<nested:textarea name="frmReportePld" property="fechaNacimiento"  cols="15" rows="1"/>
					<nested:textarea name="frmReportePld" property="nombreRfc"  cols="15" rows="1"/>
					<nested:textarea name="frmReportePld" property="paternoRfc" cols="15" rows="1"/>
					<nested:textarea name="frmReportePld" property="maternoRfc" cols="15" rows="1"/>
					<nested:textarea name="frmReportePld" property="rfc"  		cols="15" rows="1"/>
					<nested:textarea name="frmReportePld" property="idPersona"  cols="15" rows="1"/>
				</td>			
				<td>
				<html:button property="generar" value="consultar" styleClass="boton"  onclick="jsConsultaFisicas();"/>
				<html:button property="generar" value="Generar" styleClass="boton"  onclick="jsGuardarFisicas();"/>

				</td>
			 </tr>
			</table>
			
			
            </td>
        </tr>
		
		
	</table>

	
	<table>
			<tr>
		<td>
			Ejecutar:(= '' or model.referencia = '')
		</td>
		<td>
			<nested:textarea name="frmReportePld" property="ejecutar"  styleId="ejecutar"  cols="100" rows="3"/>
		</td>			
		<td>
		<html:button property="generar" value="Generar" styleClass="boton"  onclick="jsEjecutar();"/>
		</td>
		</tr>
	</table>
	


	<table>
			<tr>
		<td>
			solicitus  -  Estatus
		</td>
		<td>
			<nested:textarea name="frmReportePld" property="solicitud" cols="10" rows="1"/>
			<nested:textarea name="frmReportePld" property="estatus"  cols="10" rows="1"/>
			
		</td>			
		<td>
		<html:button property="generar" value="Generar" styleClass="boton"  onclick="jsEstatus();"/>
		</td>
		</tr>
	</table>
	
	<table> 
	<tr>
	<td>
		
		
		<a href="#" type="button" class="boton"
							id="btnModificar" onclick="jsEnvio()">Enviar</a>
		
		

		<a href="#" type="button" class="boton"
							id="btnModificar" onclick="jsConsultarXDiaOpera()">operaciones</a>		


		<a href="#" type="button" class="boton"
							id="btnModificar" onclick="jsConsultarXDiaRefere()">referencia</a>

		
		<a href="#" type="button" class="boton"
							id="btnModificar" onclick="jsConsultarXDiaCobro()">idCobro</a>
		
		
		
		
	</td>
	<td>
			<display:table name="listaIdCobro" pagesize="10000" id="row" class="EstiloFM"
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="idCobro" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idCobro" />,
							    </display:column>
			</display:table>
	</td>
	<td>
			<display:table name="listaDetCobros" pagesize="10000" id="row" class="EstiloFM" 
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="referencia" headerClass="hd11" style="text-align: center; Width:10%">
										'<nested:write name="row" property="referencia" />',
							    </display:column>
							
							     
			</display:table>
	</td>
	<td>
			<display:table name="listaOperaciones" pagesize="10000" id="row" class="EstiloFM" 
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="idOper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idOper" />,
							    </display:column>

			</display:table>
	</td>
	
	<td>
	fecha
		<nested:textarea name="frmReportePld" property="conjuntoFecha"  cols="15" rows="1"/>
	</td>
	<td>
	id_oper
	<nested:textarea name="frmReportePld" property="conjuntoIdOper"  styleId="conjuntoIdOper"  cols="100" rows="10"/>
	
	</td>
	</tr>
	<tr>
	<td>
		<display:table name="listaAplicados" pagesize="50" id="row" class="EstiloFM" 
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="idOper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="operaciones.idOper" />
							    </display:column>
							    <display:column title="idRelDetalleCartera" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idRelDetalleCartera" />
							    </display:column>
							     
			</display:table>
	</td>
	</tr>
	
	
		<tr>
	<td>
		<display:table name="listaFinales" pagesize="50" id="row" class="EstiloFM"
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="idOper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="operaciones.idOper" />
							    </display:column>
							    <display:column title="idRelDetalleCartera" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idRelDetalleCartera" />
							    </display:column>
							    <display:column title="importe" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="importe" />
							    </display:column>
							    
			</display:table>
	</td>
	</tr>
	
	</table>
	
	
	
	
	
	<table> 
	<tr>
	<td>
		
		
		<a href="#" type="button" class="boton"
	
							id="btnModificar" onclick="jsConsultarAplicados()">ConsultarAplic</a>
		
		
	</td>
		<td>
		
		
		<a href="#" type="button" class="boton"
	
							id="btnModificar" onclick="jsConsultarFinales()">ConsultarFinal</a>
		
		
	</td>
	
	<td>
	id_oper aplicados
	<nested:textarea name="frmReportePld" property="conjuntoIdOperAplicados" cols="100" rows="10"/>
	</td>
	<td>
	id_det_cobro aplicados
	<nested:textarea name="frmReportePld" property="conjuntoIdDetCobroAplicados" cols="100" rows="10"/>
	</td>
	</tr>
	</table>
	
	
	
	
	
	
	
	
	
	<table> 
		<tr>
		<td>
			id_pros_oper para dictamen
		</td>
		<td>
			<nested:textarea name="frmReportePld" property="idProsOperDictamen"  styleId="idProsOperDictamen"  cols="20" rows="1"/>
		</td>
	
		<td>
			<a href="#" type="button" class="boton"
								id="btnModificar" onclick="jsEliminarDictamen()">ejecuta dicta</a>
		</td>
		
		</tr>
	</table>
	
	
	<table> 
		<tr>
		<td>
			rfc de prospecto Opera
		</td>
		<td>
			<nested:textarea name="frmReportePld" property="rfcProspecto"  styleId="rfcProspecto"  cols="20" rows="1"/>
		</td>
	
		<td>
			<a href="#" type="button" class="boton"
								id="btnModificar" onclick="jsActualizaRfc()">rfc</a>
		</td>
		
		</tr>
	</table>

	
	
	
	
		<table> 
		<tr>
		<td>
			rfc de prospecto Opera
		</td>
		<td>
			<nested:textarea name="frmReportePld" property="rfcProspecto"  styleId="rfcProspecto"  cols="20" rows="1"/>
		</td>
	
		<td>
			<a href="#" type="button" class="boton"
								id="btnModificar" onclick="jsActualizaRfc()">rfc</a>
		</td>
		
		</tr>
	</table>
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	<table> 
		<tr>
		<td>
		---------------------------------------------------------------------
			consulta penalizaciones
		</td>
		<td>
			<nested:textarea name="frmReportePld" property="idConsultas"  styleId="idConsultas"  cols="20" rows="1"/>
		</td>
	
		<td>
			<a href="#" type="button" class="boton"
								id="btnModificar" onclick="jsConsultaPenalizaciones()">penalizaciones</a>
		</td>
		<td>
		<display:table name="listaPenalizacion" pagesize="50" id="row" class="EstiloFM"
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="idPenalizacion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idPenalizacion" />
							    </display:column>
							    <display:column title="aux1" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="aux1" />
							    </display:column>
							    <display:column title="importe" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="importe" />
							    </display:column>
							    <display:column title="iva" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="iva" />
							    </display:column>
							    <display:column title="catTiposPenalizacion.idTipoPenalizacion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="catTiposPenalizacion.idTipoPenalizacion" />
							    </display:column>
		</display:table>
	    </td>
		</tr>
	</table>



	
	
	<table> 
		<tr>
		<td>
			consulta cobros penalizaciones
		</td>
		<!-- 
		<td>
			<nested:textarea name="frmReportePld" property="idConsultas"  styleId="idConsultas"  cols="20" rows="1"/>
		</td>
	    -->
		<td>
			<a href="#" type="button" class="boton"
								id="btnModificar" onclick="jsConsultaCobrosPenalizaciones()">cobros penalizaciones</a>
		</td>
		
		
		<td>
		<display:table name="listaCobrosPenalizacion" pagesize="50" id="row" class="EstiloFM"
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="id.penalizaciones.idPenalizacion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="id.penalizaciones.idPenalizacion" />
							    </display:column>
							    <display:column title="importe" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="importe" />
							    </display:column>
							    <display:column title="iva" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="iva" />
							    </display:column>
							    <display:column title="id.detCobros.idDetCobro" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="id.detCobros.idDetCobro" />
							    </display:column>
		</display:table>
	    </td>
		
		
		
		
		</tr>
	</table>
	
	
	<table> 
		<tr>
		
		<td>
			<a href="#" type="button" class="boton"
								id="btnModificar" onclick="jsConsultaAmortizacion()">amortizaciones</a>
		</td>
		
		<td>
		<display:table name="listaAmortizaciones" pagesize="50" id="row" class="EstiloFM"
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="id.numeroRecibo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="id.numeroRecibo" />
							    </display:column>

							    <display:column title="insoluto" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="insoluto" />
							    </display:column>
							    <display:column title="amortizacion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="amortizacion" />
							    </display:column>
							    <display:column title="interes" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="interes" />
							    </display:column>
							    <display:column title="iva" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="iva" />
							    </display:column>
							    <display:column title="extra" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="extra" />
							    </display:column>
		</display:table>
	    </td>
		
		
		</tr>
	</table>
	
	
	<table> 
		<tr>
		<td>
			consulta cobros amortizaciones
		</td>
		<!-- 
				<td>
			<nested:textarea name="frmReportePld" property="idConsultas"  styleId="idConsultas"  cols="20" rows="1"/>
		</td>
	 	-->
		<td>
			<a href="#" type="button" class="boton"
								id="btnModificar" onclick="jsConsultaCobrosAmortizacion()">cobros amortizaciones</a>
		</td>
		
		
		
		<td>
		<display:table name="listaCobrosAmortizacion" pagesize="50" id="row" class="EstiloFM"
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="id.detCobros.idDetCobro" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="id.detCobros.idDetCobro" />
							    </display:column>
							    <display:column title="amortizacion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="amortizacion" />
							    </display:column>
							    <display:column title="interes" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="interes" />
							    </display:column>
							    <display:column title="iva" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="iva" />
							    </display:column>
							    <display:column title="id.amortizaciones.id.numeroRecibo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="id.amortizaciones.id.numeroRecibo" />
							    </display:column>
		</display:table>
	    </td>
		
		
		
		</tr>
	</table>
	
	
	<table> 
		<tr>
		<td>
			consulta detCobros
		</td>
		<!--
		<td>
			<nested:textarea name="frmReportePld" property="idConsultas"  styleId="idConsultas"  cols="20" rows="1"/>
		</td>
		-->
		<td>
			<a href="#" type="button" class="boton"
								id="btnModificar" onclick="jsDetCobros()">detCobros</a>
		</td>
		
		
		<td>
		<display:table name="listaDetCobros" pagesize="50" id="row" class="EstiloFM" 
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="idDetCobro" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idDetCobro" />
							    </display:column>

							    <display:column title="impCobro" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="impCobro" />
							    </display:column>
							    <display:column title="fechaAplicacion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="fechaAplicacion" />
							    </display:column>
							    <display:column title="catTipoAplicacionCobro.idTipoAplicacionCobro" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="catTipoAplicacionCobro.idTipoAplicacionCobro" />
							    </display:column>
							    <display:column title="cobros.idCobro" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="cobros.idCobro" />
							    </display:column>

		</display:table>
	    </td>
		
		
		
		
		
		</tr>
	</table>
	
	
	<table> 
		<tr>
		<td>
			consulta cobros
		</td>
		<!--
		<td>
			<nested:textarea name="frmReportePld" property="idConsultas"  styleId="idConsultas"  cols="20" rows="1"/>
		</td>
	    -->
		<td>
			<a href="#" type="button" class="boton"
								id="btnModificar" onclick="jsCobros()">Cobros</a>
		</td>
		
		
		
		<td>
		<display:table name="listaCobr" pagesize="50" id="row" class="EstiloFM"
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="idCobro" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idCobro" />
							    </display:column>

							    <display:column title="catBancos.descripcion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="catBancos.descripcion" />
							    </display:column>
							    <display:column title="catTiposCobro.descripcion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="catTiposCobro.descripcion" />
							    </display:column>
							    <display:column title="archivo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="archivo" />
							    </display:column>
							    <display:column title="fechaCobro" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="fechaCobro" />
							    </display:column>
							    <display:column title="fechaCarga" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="fechaCarga" />
							    </display:column>
							    <display:column title="audUsuario" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="audUsuario" />
							    </display:column>
							    
							    
		</display:table>
	    </td>
		
		
		
		
		</tr>
	</table>
	
	<table> 
		<tr>
		<td>
			consultar Asientos Contables
		</td>
		<!--
		<td>
			<nested:textarea name="frmReportePld" property="idConsultas"  styleId="idConsultas"  cols="20" rows="1"/>
		</td>
		-->
		<td>
			<a href="#" type="button" class="boton"
								id="btnModificar" onclick="jsAsientosContables()">Asientos contables</a>
		</td>
		<td>
			<a href="#" type="button" class="boton"
								id="btnModificar" onclick="jsAsientosGenerar()">Generar contables</a>
		</td>
		
		<td>
		<display:table name="listaAsientosContables" pagesize="500" id="row" class="EstiloFM" 
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="idContable" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idContable" />
							    </display:column>

							    <display:column title="catTransacciones.idTransaccion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="catTransacciones.idTransaccion" />
							    </display:column>

							    <display:column title="contabilidad.idContabilidad" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="contabilidad.idContabilidad" />
							    </display:column>
							    <display:column title="catCuentasContables.idCuenta" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="catCuentasContables.idCuenta" />
							    </display:column>
							    <display:column title="importe" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="importe" />
							    </display:column>
							    <display:column title="naturaleza" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="naturaleza" />
							    </display:column>
							    <display:column title="referencia" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="referencia" />
							    </display:column>
							    <display:column title="numeroRecibo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="numeroRecibo" />
							    </display:column>
							    <display:column title="reverso" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="reverso" />
							    </display:column>
		</display:table>
	    </td>
		
		
		
		</tr>
	</table>
	
	
	
	
	
	
	<table> 
		<tr>
			<td>
			+++++++++++++++++++++++++++++++++++++++++++++++
				eliminar penalizaciones
			</td>
			
			<td>
				<a href="#" type="button" class="boton"
									id="btnModificar" onclick="jsEliminarPenalizacion()">Eliminar Penalizacion</a>
			</td>
		</tr>
	</table>
	
	<table> 
		<tr>
			<td>
				eliminar cobros_penalizacion
			</td>
			<td>
				<a href="#" type="button" class="boton"
									id="btnModificar" onclick="jsCobrosPenalizacion()">Eliminar CobrosPenalizacion</a>
			</td>
		</tr>
	</table>
	
	<table> 
		<tr>
		
			<td>
			recibo(tipo_pago): <nested:textarea name="frmReportePld" property="recibo"  styleId="recibo"  cols="20" rows="1"/>
			</td>

			<td>
			amortizacion: <nested:textarea name="frmReportePld" property="amortizacion"  styleId="amortizacion"  cols="20" rows="1"/>
			</td>

			<td>
			interes: <nested:textarea name="frmReportePld" property="interes"  styleId="interes"  cols="20" rows="1"/>
			</td>

			<td>
			iva: <nested:textarea name="frmReportePld" property="iva"  styleId="iva"  cols="20" rows="1"/>
			</td>

		
			<td>
				actualizar amortizaciones
			</td>
			<td>
				<a href="#" type="button" class="boton"
									id="btnModificar" onclick="jsActualizarAmortizacion()">actualizar amortizaciones</a>
			</td>
		</tr>
	</table>
	
	<table> 
		<tr>
			<td>
				actualizar cobros_amortizacion
			</td>
			<td>
				<a href="#" type="button" class="boton"
									id="btnModificar" onclick="jsActualizarCobrosAmortiza()">actualizar Cobros Amortizacion</a>
			</td>
		</tr>
	</table>
	
	
	
	<table> 
		<tr>
			<td>
			actualizar det_cobros fecha cobro: 
			</td>
			<td>
				<a href="#" type="button" class="boton"
									id="btnModificar" onclick="jsActualizarDetCobros()">actualizar det_cobros</a>
			</td>
			<td>
				<nested:textarea name="frmReportePld" property="fechaCobro"  styleId="fechaCobro"  cols="20" rows="1"/>
			</td>
		</tr>
	</table>
	
	<table> 
		<tr>
			<td>
				actualizar det_cobros tipo pago:
			</td>
			<td>
				<a href="#" type="button" class="boton"
									id="btnModificar" onclick="jsActualizarTipoPago()">actualizar tipo pago</a>
			</td>
		</tr>
	</table>
	<table> 
	        <tr>
	        <td>
				actualizar det_cobros tipo aplicacion:
			</td>
	        <td>
				<a href="#" type="button" class="boton"
									id="btnModificar" onclick="jsActualizarTipoAplicacion()">actualizar tipo Aplicacion</a>
			</td>
            </tr>
	</table>
	<table> 
		<tr>
			<td>
				actualizar asientos_contables
			</td>
			<td>
			importe asiento: <nested:textarea name="frmReportePld" property="importeContable"  styleId="importeContable"  cols="20" rows="1"/>
			</td>
			
			<td>
				<a href="#" type="button" class="boton"
									id="btnModificar" onclick="jsActualizaContables()">actualizar Asientos contables</a>
			</td>
		</tr>
	</table>
	
	
	<table> 
		<tr>
			<td>
			bandera: <nested:textarea name="frmReportePld" property="bandera"  styleId="bandera"  cols="20" rows="1"/>
			</td>
			
			<td>
				<a href="#" type="button" class="boton"
									id="btnModificar" onclick="jsActualizaBandera()">bandera</a>
			</td>
		</tr>
	</table>
	
	
	
	<table> 
		<tr>

			<td>
				cambiar estatus formalizacion :
			</td>	
			<td>
				<a href="#" type="button" class="boton"
									id="btnModificar" onclick="jsFormatoPago()">formatoPago</a>
			</td>
			
			<td>
				ingresar ID estatus formalizacion : 
			</td>	
			<td>
			<nested:textarea name="frmReportePld" property="formatoPago"  styleId="formatoPago"  cols="20" rows="1"/>
			</td>
		</tr>
		
	
			<tr>
			<td>
				consultar poliza vida :
			</td>	
			
			<td>
			<nested:textarea name="frmReportePld" property="idProsOperPolizaVida"  styleId="idProsOperPolizaVida"  cols="20" rows="1"/>
			</td>
			
			<td>
				<a href="#" type="button" class="boton"
									id="btnModificar" onclick="jsConsultarVida()">consultar vida</a>
			</td>
			
			<td>
			
				<display:table name="listaVida" pagesize="50" id="row" class="EstiloFM" 
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="refPoliza" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="refPoliza" />
							    </display:column>

							    <display:column title="id.cotizaciones.idCotizacion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="id.cotizaciones.idCotizacion" />
							    </display:column>

							    <display:column title="id.catAccesoriosFinanciados.idAccesorioFinanciado" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="id.catAccesoriosFinanciados.idAccesorioFinanciado" />
							    </display:column>
							    
			</display:table>
			
			</td>
			
			
			<td>
				guardar poliza vida :
			</td>			
			<td>
				<a href="#" type="button" class="boton"
									id="btnModificar" onclick="jsInsertarVida()">insertar vida</a>
			</td>
	
		</tr>	
		
		<tr>
		
		<td>
			reporte expedientes: 
		</td>
			
			
			<td>
				<a href="#" type="button" class="boton"
									id="btnModificar" onclick="jsExpedientes()">exp elim</a>
			</td>
			
			<td>
			
				<display:table name="listaExpediente" pagesize="50" id="row" class="EstiloFM"
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="idBitacoraExpedienteEliminado" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idBitacoraExpedienteEliminado" />
							    </display:column>

							    <display:column title="idDoc" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idDoc" />
							    </display:column>

							    <display:column title="nombre" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="nombre" />
							    </display:column>
							   
							    <display:column title="categoria" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="categoria" />
							    </display:column>
							    
							    <display:column title="usuario" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="usuario" />
							    </display:column>
							    
							    <display:column title="fecha" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="fecha" />
							    </display:column>
							    
			</display:table>
			
			</td>
		
		
		
		
		
		
		
		
		</tr>
		
	</table>
	
	<table>
				<tr>
				<td>
						<BR/>
				</td>
				</tr>
				
				<tr>
				<td>
						Editar morales
				</td>
				</tr>
	
				<tr>
				<td>
						razonSocial;
						rfcM;
						idPersonaM;
				</td>
				<td>
					<nested:textarea name="frmReportePld" property="razonSocial" cols="15" rows="1"/>
					<nested:textarea name="frmReportePld" property="rfcM"  		cols="15" rows="1"/>
					<nested:textarea name="frmReportePld" property="idPersonaM"  cols="15" rows="1"/>
				</td>			
				<td>
				<html:button property="generar" value="consultar" styleClass="boton"  onclick="jsConsultaMorales();"/>
				<html:button property="generar" value="Generar" styleClass="boton"  onclick="jsGuardarMorales();"/>

				</td>
				
				
				<td>
				<display:table name="listaMorales" pagesize="50" id="row" class="EstiloFM" 
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="idPersona" headerClass="hd11">
										<nested:write name="row" property="idPersona" />
							    </display:column>
							    <display:column title="razonSocial" headerClass="hd11">
										<nested:write name="row" property="razonSocial" />
							    </display:column>
							    <display:column title="rfc" headerClass="hd11">
										<nested:write name="row" property="rfc" />
							    </display:column>
			   </display:table>
			</td>	
			</tr>
			
			
				<tr>
				<td>
						<BR/>
						<BR/>
				</td>
				</tr>
	
	
	</table>
	
	
	
	
	<table>
	<tr>
				<td>
						cargo mora;
						mora iva;
						recibo mora;
				</td>
				<td>
					<nested:textarea name="frmReportePld" property="cargoMora"  cols="15" rows="1"/>
					<nested:textarea name="frmReportePld" property="moraIva"  	cols="15" rows="1"/>
					<nested:textarea name="frmReportePld" property="reciboMora" cols="15" rows="1"/>
				</td>			
				<td>
				<html:button property="generar" value="CargarPena" styleClass="boton"  onclick="jsCargarPena();"/>

				</td>
				
			 </tr>
	
	
		<tr>
				<td>
						idPenalizacion;
						idDetCobro;
				</td>
				<td>
					<nested:textarea name="frmReportePld" property="idPenalizacion"  cols="15" rows="1"/>
					<nested:textarea name="frmReportePld" property="idDetCobro"  	cols="15" rows="1"/>
				
					<nested:textarea name="frmReportePld" property="refernciaDet"  	cols="15" rows="1"/>
				
				
				</td>			
				<td>
				<html:button property="generar" value="CargarCobrosPena" styleClass="boton"  onclick="jsCargarCobrosPena();"/>

				</td>
				
			 </tr>
			 
			 
	</table>


	<table>
	
				 <tr>
			 <td>
			mensualidad coti: 
			 </td>
			<td>
				<nested:textarea name="frmReportePld" property="mensualidad"	cols="15" rows="1"/>
			</td>
			<td>
				<html:button property="generar" value="mensu" styleClass="boton"  onclick="jsMensualidad();"/>
			</td>	
				
			 </tr>
	
	</table>

	
	<table>
	
			<tr>
			 <td>
			observacion: 
			 </td>
			<td>
				<nested:textarea name="frmReportePld" property="observacion"	styleId="observacion" cols="15" rows="1"/>
			</td>
			<td>
				<nested:textarea name="frmReportePld" property="idObservacion"	styleId="idObservacion" cols="15" rows="1"/>
			</td>
			<td>
				<html:button property="observaciones" value="observaciones" styleClass="boton"  onclick="jsConsultarObservaciones();"/>
			</td>	
				
			 </tr>
	
			<tr>
			
				<td>
				final: 
				 </td>
				<td>
					<nested:textarea name="frmReportePld" property="observacionIdOper"	styleId="observacionIdOper" cols="15" rows="1"/>
				</td>
				<td>
					<nested:textarea name="frmReportePld" property="observacionOcular"	styleId="observacionOcular" cols="15" rows="1"/>
				</td>
				<td>
					<html:button property="obser" value="obser" styleClass="boton"  onclick="jsConsultarObs();"/>
				</td>	
				<td>
					<html:button property="obser" value="obser" styleClass="boton"  onclick="jsActualizaObs();"/>
				</td>	
				
				<td>
					<nested:textarea name="frmReportePld" property="observacionIdOperTxt"	styleId="observacionIdOperTxt" cols="15" rows="1"/>
				</td>
			
			
						<td>
			            <display:table name="prospectoLista" pagesize="10" id="row" class="EstiloFM"
			            			   requestURI="/ReportePld.do?op=init" >
			
										    <display:column title="idProsOper" headerClass="hd11" style="text-align: center; Width:10%">
													<nested:write name="row" property="id.prospectoOperaciones.idProsOper" />
										    </display:column>
										    <display:column title="idAccesorio" headerClass="hd11" style="text-align: center; Width:10%">
													<nested:write name="row" property="id.idAccesorio" />
										    </display:column>
										    
						</display:table>
			            </td>
        </tr>
		

	</table>	

	<table>
	
			<tr>
			 <td>
			Estatus Periodo Factura: 
			 </td>
			<td>
				<nested:textarea name="frmReportePld" property="idEstatus"	styleId="idEstatus" cols="15" rows="1"/>
			</td>
			<td>
				<nested:textarea name="frmReportePld" property="idPeriodo"	styleId="idPeriodo" cols="15" rows="1"/>
			</td>
			<td>
				<nested:textarea name="frmReportePld" property="idPropietario"	styleId="idPropietario" cols="15" rows="1"/>
			</td>
			<td>
				<html:button property="update" value="update" styleClass="boton"  onclick="jsActualizarEstatus();"/>
			</td>	
				
			 </tr>
			 <tr>
				 <td>
				 	Calculo CAT Origen
				 </td>
			<td>
				<nested:textarea name="frmReportePld" property="idProsOperCat"	styleId="idProsOperCat" cols="15" rows="1"/>
			</td>
			<td>
				<html:button property="update" value="update" styleClass="boton"  onclick="jsCalcularCat();"/>
			</td>
			 </tr>
	</table>
	
	<table>
			<tr>
			 <td>
			Saldos a : 
			 </td>
			<td>
				<html:button property="update" value="update" styleClass="boton"  onclick="jsSaldo();"/>
			</td>	
			<td>
				<br></br>
			</td>	
			</tr>
	</table>
	
	
	<table>
	
			<tr>
			 <td>
				idCuenta<nested:textarea name="frmReportePld" property="idCuenta"	styleId="idCuenta" cols="15" rows="1"/>
			</td>
			<td>
				tipoReferencia<nested:textarea name="frmReportePld" property="tipoReferencia"	styleId="tipoReferencia" cols="15" rows="1"/>
			</td>
			<td>
				idTransaccion<nested:textarea name="frmReportePld" property="idTransaccion"	styleId="idTransaccion" cols="15" rows="1"/>
			</td>
			<td>
				idContabilidad<nested:textarea name="frmReportePld" property="idContabilidad"	styleId="idContabilidad" cols="15" rows="1"/>
			</td>
			<td>
				subIdentificador<nested:textarea name="frmReportePld" property="subIdentificador"	styleId="subIdentificador" cols="15" rows="1"/>
			</td>
			
			 </tr>


			<tr>
			<td>
				importeDinero<nested:textarea name="frmReportePld" property="importeDinero"	styleId="importeDinero" cols="15" rows="1"/>
			</td>
			<td>
				naturaleza<nested:textarea name="frmReportePld" property="naturaleza"	styleId="naturaleza" cols="15" rows="1"/>
			</td>
			<td>
				recibo<nested:textarea name="frmReportePld" property="reciboConta"	styleId="reciboConta" cols="15" rows="1"/>
			</td>
			<td>
				referencia<nested:textarea name="frmReportePld" property="referencia"	styleId="referencia" cols="15" rows="1"/>
			</td>
			<td>
				reverso<nested:textarea name="frmReportePld" property="reverso"	styleId="reverso" cols="15" rows="1"/>
			</td>
			
			 
			<td>
				<html:button property="insertar" value="insertar" styleClass="boton"  onclick="jsInsertarAsiento();"/>
			</td>	
			</tr>



			 <tr>
					 <td>
					 		consulta pros:<html:button property="consultar" value="consultarPros" styleClass="boton"  onclick="jsConsultarPros();"/>
					 </td>
								
		
			 </tr>
			 
			 <tr>
			 
			 		<td>
					<display:table name="frmReportePld.listaProspectoUnico" pagesize="50" id="row" class="EstiloFM" 
            			   requestURI="/ReportePld.do?op=init" >

							    <display:column title="id.idAccesorio" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="id.idAccesorio" />
							    </display:column>
							    <display:column title="id.catRoles.idRol" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="id.catRoles.idRol" />
							    </display:column>
							    <display:column title="id.catAccesorios.tipoAccesorio" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="id.catAccesorios.tipoAccesorio" />
							    </display:column>
							    <display:column title="id.catPersonas.tipoPersona" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="id.catPersonas.tipoPersona" />
							    </display:column>
							    <display:column title="statusActivo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="statusActivo" />
							    </display:column>
					</display:table>
	    			</td>
			 
			 </tr>

			 
			 
			 <tr>
					 <td>
					 		estatusPros<nested:textarea name="frmReportePld" property="estatusPros"	styleId="estatusPros" cols="15" rows="1"/>
					 </td>
				
					 <td>
							rolPros<nested:textarea name="frmReportePld" property="rolPros"	styleId="rolPros" cols="15" rows="1"/>
					 
					 </td>
					 
					 <td>
							tipoAccesorio<nested:textarea name="frmReportePld" property="accesorioPros"	styleId="accesorioPros" cols="15" rows="1"/>
					 </td>
					<td>
							IdAcces<nested:textarea name="frmReportePld" property="idAccesorio"	styleId="idAccesorio" cols="15" rows="1"/>
					 </td>
					 
					 
					 <td>
					 		elimina <html:button property="update" value="pros" styleClass="boton"  onclick="jsEliminarProspecto();"/>
					 </td>
					 <td>
					 		elimina real <html:button property="update" value="pros" styleClass="boton"  onclick="jsEliminarProspectoReal();"/>
					 </td>
								
		
			 </tr>
			
			
			
				<tr>
					 <td>
					 		calidad<nested:textarea name="frmReportePld" property="idCalidad"	styleId="idCalidad" cols="15" rows="1"/>
					 </td>
					 
					 <td>
					 		<html:button property="calidad" value="calidad" styleClass="boton"  onclick="jsGuardarCalidad();"/>
					 </td>
								
		
			 </tr>
	
			<tr>
					 <td>
					 		consul
					 </td>
					 
					 <td>
					 		<html:button property="observa" value="observa" styleClass="boton"  onclick="jsMostrarObservaTotal();"/>
					 </td>
			 </tr>
			 
			 <tr>
			 <td>
			             <display:table name="listaObserva" pagesize="50" id="row" class="EstiloFM"
            			   requestURI="/ReportePld.do?op=init" >
							    <display:column title="idObservacionOperacion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idObservacionOperacion" />
							    </display:column>
							    <display:column title="observacion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="observacion" />
							    </display:column>
							      <display:column title="usuario" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="usuario" />
							    </display:column>
							    
						</display:table>
		     </td>
			 </tr>
			 
			 
			<tr>
					 <td>
					 		observa
					 </td>
					 
					 <td>
					 		<html:button property="observa" value="observa" styleClass="boton"  onclick="jsGuardarObservaTotal();"/>
					 </td>
								
		
			 </tr>
			 
			<tr>
					 <td>
					 		valor buro
					 </td>
					 
					 <td>
					 		<html:button property="valor" value="valor" styleClass="boton"  onclick="jsValorBuro();"/>
					 </td>
					 <td>
					 		uno<nested:textarea name="frmReportePld" property="fechaUno"	styleId="fechaUno" cols="15" rows="1"/>
					 	
					 </td>
					<td>
							dos<nested:textarea name="frmReportePld" property="fechaDos"	styleId="fechaDos" cols="15" rows="1"/>
					</td>
					  
							
					 			
		
			 </tr>
			 <!-- 
			<tr>
					 <td>
					 		covid
					 </td>
					 
					 <td>
					   	<html:button property="MARZO6meses" value="MARZO6meses" styleClass="boton"  onclick="jsCovidMarzo();"/>
					 		<html:button property="NormarzoFase2" value="NormarzoFase2" styleClass="boton"  onclick="jsCovidMarzoFase2();"/>
					 		<html:button property="ABRIL6meses" value="ABRIL6meses" styleClass="boton"  onclick="jsCovidAbril();"/>
					 		<html:button property="MAYO4meses" value="MAYO4meses" styleClass="boton"  onclick="jsCovidMayo();"/>
					 
				 		
					 		<html:button property="MAYO6meses" value="MAYO6meses" styleClass="boton"  onclick="jsCovidMayoSeis();"/>
			
					 </td>
			 </tr>
	
			<tr>
					 <td>
					 		covid
					 </td>
					
					 <td>
					 
					 		<html:button property="parcial6MARZO" value="parcial6MARZO" styleClass="boton"  onclick="jsCovidParcialMarzo();"/>
					 		<html:button property="ParmarzoFase2" value="ParmarzoFase2" styleClass="boton"  onclick="jsCovidParcialMarzoFase2();"/>
					 		<html:button property="parcial6abril" value="parcial6abril" styleClass="boton"  onclick="jsCovidParcialAbril();"/>
					 		<html:button property="parcial4MAYO" value="parcial4MAYO" styleClass="boton"  onclick="jsCovidParcialMayo();"/>
					 		
					 		
					 		<html:button property="parcial6MAYO" value="parcial6MAYO" styleClass="boton"  onclick="jsCovidParcialMayoSeis();"/>
					 </td>
			 </tr>
	 -->
	 
	 
	 
	 
	 		  <tr>
					 <td>
					 		otis
					 </td>
					
					 <td>
					 		<html:button property="otis" value="otis" styleClass="boton"  onclick="jsOtis();"/>
					 </td>
			 </tr>
	
			 <tr>
					 <td>
					 		saldos
					 </td>
					 <td>
					 		<html:button property="saldos" value="saldos" styleClass="boton"  onclick="jsSaldos();"/>
					 </td>			
			 </tr>
			 <tr>
			 <td>
			             <display:table name="listaSaldosComision" pagesize="1000" id="row" class="EstiloFM" 
            			   requestURI="/ReportePld.do?op=init" >
							    <display:column title="idSaldoComisionInteres" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idSaldoComisionInteres" />
							    </display:column>
							    <display:column title="comision" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="comision" />
							    </display:column>
							      <display:column title="iva_comision" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="iva_comision" />
							    </display:column>
							    <display:column title="id_oper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="operaciones.idOper" />
							    </display:column>	
							    <display:column title="recibo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="recibo" />
							    </display:column>		
							   	
							    
							    						    						    
						</display:table>
		     </td>
			 </tr>
			 <tr>
					 <td>
					 		saldos delete
					 </td>
					 <td>
					 		<html:button property="saldosDelete" value="saldosDelete" styleClass="boton"  onclick="jsSaldosEliminar();"/>
					 </td>			
			 </tr>
			 <tr>
					 <td>
					 		saldos insert
					 </td>
					 <td>
					 		<html:button property="saldosInsert" value="saldosInsert" styleClass="boton"  onclick="jsSaldosInsert();"/>
					 </td>
					 <td>
							recibo<nested:textarea name="frmReportePld" property="reciboForma"	styleId="reciboForma" cols="15" rows="1"/>
					 </td>
					 <td>
							int<nested:textarea name="frmReportePld" property="comisionForma"	styleId="comisionForma" cols="15" rows="1"/>
					 </td>
					 <td>
							iva<nested:textarea name="frmReportePld" property="ivaForma"	styleId="ivaForma" cols="15" rows="1"/>
					 </td>
					 
					 			
			 </tr>
			 <tr>
					 <td>
					 		comi indi Eliminar(con idProsOper)
					 </td>
					 <td>
					 		<html:button property="comiIndiEliminar" value="comiIndiEliminar" styleClass="boton"  onclick="jsComiIndiviEliminar();"/>
					 </td>
			 </tr>
			 <tr>
					 <td>
					 		comi indi Generar(con idProsOper)
					 </td>
					 <td>
							fecha:<nested:textarea name="frmReportePld" property="fechaArranqueComision"	styleId="fechaArranqueComision" cols="15" rows="1"/>
					 </td>
					 <td>
					 		<html:button property="comiIndiGenerar" value="comiIndiGenerar" styleClass="boton"  onclick="jsComiIndiviGenerar();"/>
					 </td>
			 </tr>
			 <tr>
					 <td>
					 		eliminar asiento
					 </td>
					 <td>
					 		<html:button property="elimiAsiento" value="elimiAsiento" styleClass="boton"  onclick="jsEliminarAsiento();"/>
					 </td>
			 </tr>
			 <tr>
					 <td>
					 		propietarioOperaciones
					 </td>
					  
					 <td>
					 		<html:button property="propietario" value="propietario" styleClass="boton"  onclick="jsPropietario();"/>
					 </td>
			 </tr>
			<tr>
					 <td>
					 		Reverso masivo
					 </td>
					  
					 <td>
					 		<html:button property="reverso" value="reverso" styleClass="boton"  onclick="jsReversoMasivo();"/>
					 </td>
			 </tr>
			 
			 <tr>
					 <td>
					 		Consulta Agrupar id_det_cobro
					 </td>
					  
					 <td>
					 		<html:button property="agrupador" value="agrupador" styleClass="boton"  onclick="jsAgrupador();"/>
					 </td>
			 </tr>
			 
			 <tr>
			 <td>
				<display:table name="listaAgrupador" 
    			pagesize="1000" id="row" 
    			class="EstiloFM"
    			 
    			  requestURI="/ReportePld.do?op=init" 
    			 >
			    <display:column title="comisionDeuda" headerClass="hd11" style="text-align: center; Width:10%">
						${row.comisionDeuda}
			    </display:column>
			    <display:column title="comisionIvaDeuda" headerClass="hd11" style="text-align: center; Width:10%">
						${row.comisionIvaDeuda}
			    </display:column>
			    <display:column title="id.idOper" headerClass="hd11" style="text-align: center; Width:10%">
						${row.id.idOper}
			    </display:column>
			    <display:column title="recibo" headerClass="hd11" style="text-align: center; Width:10%">
						${row.id.recibo}
			    </display:column>			    
			     <display:column title="idDetCobro" headerClass="hd11" style="text-align: center; Width:10%">
						${row.idDetCobro}
			    </display:column>
			    </display:table>
			 </td>
			 </tr>
			 
	
			 <tr>
					  
					 <td>
					 		<html:button property="actualizarDet" value="actualizarDet" styleClass="boton"  onclick="jsActualizarDet();"/>
					 </td>
			 </tr>
			 
			 
			 
			 
			 
			 <tr>
			 <td>
				<display:table name="listaReversoComisionado" 
    			pagesize="1000" id="row" 
    			class="EstiloFM"
    			 
    			  requestURI="/ReportePld.do?op=init" 
    			 >
			    <display:column title="idContable" headerClass="hd11" style="text-align: center; Width:10%">
						${row.idContable}
			    </display:column>
			    <display:column title="idTransaccion" headerClass="hd11" style="text-align: center; Width:10%">
						${row.catTransacciones.idTransaccion}
			    </display:column>
			    <display:column title="referencia" headerClass="hd11" style="text-align: center; Width:10%">
						${row.referencia}
			    </display:column>
			    <display:column title="numeroRecibo" headerClass="hd11" style="text-align: center; Width:10%">
						${row.numeroRecibo}
			    </display:column>
			    <display:column title="reverso" headerClass="hd11" style="text-align: center; Width:10%">
						${row.reverso}
			    </display:column>			    
			    <display:column title="importe" headerClass="hd11" style="text-align: center; Width:10%">
						${row.importe}
			    </display:column>				    
			    <display:column title="naturaleza" headerClass="hd11" style="text-align: center; Width:10%">
						${row.naturaleza}
			    </display:column>	
			     <display:column title="idContabilidad" headerClass="hd11" style="text-align: center; Width:10%">
						${row.contabilidad.idContabilidad}
			    </display:column>	
			     <display:column title="catTiposReferencia" headerClass="hd11" style="text-align: center; Width:10%">
						${row.catTiposReferencia.idTipoReferencia}
			    </display:column>	
			    <display:column title="idCuenta" headerClass="hd11" style="text-align: center; Width:10%">
						${row.catCuentasContables.idCuenta}
			    </display:column>	
			    </display:table>
			 </td>
			 </tr>
			 
	
			 <tr>
					 <td>
					 		<html:button property="consultaReverso" value="consultaReverso" styleClass="boton"  onclick="jsReversoComisionado();"/>
					 </td>
					 
				     <td>
							idDetCobroReverso<nested:textarea name="frmReportePld" property="idDetCobroReverso"	styleId="idDetCobroReverso" cols="15" rows="1"/>
					 </td>
					 <td>
							numeroReciboReverso<nested:textarea name="frmReportePld" property="numeroReciboReverso"	styleId="numeroReciboReverso" cols="15" rows="1"/>
					 </td>
					 <td>
							idOperReverso<nested:textarea name="frmReportePld" property="idOperReverso"	styleId="idOperReverso" cols="15" rows="1"/>
					 </td>
			 </tr>
			 
			 <tr>
					 <td>
					 		<html:button property="ReversoLogico" value="ReversoLogico" styleClass="boton"  onclick="jsReversoLogico();"/>
					 </td>
					 
			 </tr>
			 
			 
			 <tr>
					 <td>
					 		<html:button property="EliminarRelSci" value="EliminarRelSci" styleClass="boton"  onclick="jsEliminarSci();"/>
					 </td>
					 
			 </tr>

			 <tr>
					 <td>
					 		Editar covid con id_pros_oper:<html:button property="editarComi" value="editarComi" styleClass="boton"  onclick="jsEditarComi();"/>
					 </td>
					 
			 </tr>
			 <tr>
					 <td>
					 		id_pros_oper:<html:button property="inserComi" value="inserComi" styleClass="boton"  onclick="jsInserComi();"/>
					 </td>
					 <td>
					 capitalCampo:<nested:textarea name="frmReportePld" property="campoPagoCapital"	styleId="campoPagoCapital" cols="30" rows="1"/>
					 </td>
					 
					 
					 
			 </tr>
			 <tr>
					 <td>
					 		idComisionInteres:<html:button property="eliminarComi" value="eliminarComi" styleClass="boton"  onclick="jsEliminarComi();"/>
					 </td>
					 
			 </tr>			
			 <tr>
					 <td>
					 		id_pros_oper:<html:button property="consultarComi" value="consultarComi" styleClass="boton"  onclick="jsConsultarComi();"/>
					 </td>
					 
			 </tr>	
			 <tr>
			 <td>
			             <display:table name="listaCovid" pagesize="1000" id="row" class="EstiloFM"
            			   requestURI="/ReportePld.do?op=init" >
							    <display:column title="idComisionInteres" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idComisionInteres" />
							    </display:column>
							    <display:column title="comision" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="comision" />
							    </display:column>
							      <display:column title="iva_comision" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="iva_comision" />
							    </display:column>
							    <display:column title="id_oper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="operaciones.idOper" />
							    </display:column>	
							    <display:column title="recibo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="recibo" />
							    </display:column>		
							     <display:column title="pagoCapitalActivo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="pagoCapitalActivo" />
							    </display:column>								    
							    						    						    
						</display:table>
		     </td>
			 </tr>

			 <tr>
					 <td>
					 		plantillaXLS:<html:button property="plantilla" value="plantilla" styleClass="boton"  onclick="jsPlantilla();"/>
					 </td>
					 
			 </tr>	
			<tr>
			<td>
				panel:<html:button property="tablaPanel" value="tablaPanel" styleClass="boton"  onclick="jsTablaDetalle();"/><br/>
				ld_auto:<html:button property="tablaLd" value="tablaLd" styleClass="boton"  onclick="jsTablaDetalleLdAuto();"/><br/>
				cred_personal:<html:button property="tablaLd" value="tablaLd" styleClass="boton"  onclick="jsTablaDetalleLdPersonal();"/><br/>
				
				id_Oper_Tabla_Detalle: <nested:textarea name="frmReportePld" property="idOperTablaDetalle" styleId="idOperTablaDetalle" cols="15" rows="1"/><br/>
				Fecha_Firma: <nested:textarea name="frmReportePld" property="fechaFirmaTablaDetalle" styleId="fechaFirmaTablaDetalle" cols="15" rows="1"/>
			</td>
			</tr>
			 
			
			 <tr>
			<td>
				<html:button property="duplicados" value="duplicados" styleClass="boton"  onclick="jsDuplicados();"/><br/>
			</td>
			</tr>
			 
			 <tr>
			 <td>
			             <display:table name="listaDuplicados" pagesize="1000" id="row" class="EstiloFM"
            			   requestURI="/ReportePld.do?op=init" >
							    <display:column title="idOper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idOper" />
							    </display:column>
							    <display:column title="idProsOper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idProsOper" />
							    </display:column>
							      <display:column title="recibo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="recibo" />
							    </display:column>
							    <display:column title="indice" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="indice" />
							    </display:column>	
							    							    
							    						    						    
						</display:table>
		     </td>
			 </tr>
		    <tr>
			<td>
				<html:button property="reestructura" value="reestructura" styleClass="boton"  onclick="jsEliminaReestructura();"/><br/>
			</td>
			</tr>
			<tr>
			<td>
            <display:table name="FmatFtRelReestructuradosListaT" pagesize="10000" id="row" class="EstiloFM" requestURI="/ReportePld.do?op=init" >

							    <display:column title="idReestructura" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idReestructura" />
							    </display:column>
							    <display:column title="operaciones.idOper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="operaciones.idOper" />
							    </display:column>
							    <display:column title="prospectoOperaciones.idProsOper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="prospectoOperaciones.idProsOper" />
							    </display:column>
							    
			</display:table>
            </td>
            </tr>
			 
			 
			<tr>
			<td>
				<html:button property="pendientesCovid" value="pendientesCovid" styleClass="boton"  onclick="jsPendientesCovid();"/><br/>
			</td>
			</tr>
			<tr>
			<td>
            <display:table name="listaPendientesCovid" pagesize="1000" id="row" class="EstiloFM" requestURI="/ReportePld.do?op=init" >

							    <display:column title="idOper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idOper" />
							    </display:column>
							    <display:column title="numeroRecibo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="numeroRecibo" />
							    </display:column>
							    <display:column title="fechaInicio" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="fechaInicio" />
							    </display:column>
							    <display:column title="total_pagado" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="totalCobro" />
							    </display:column>
							    <display:column title="tota_deber" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="totalAmortiza" />
							    </display:column>
							    <display:column title="cobrado_normal" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="amortizacionCobrado" />
							    </display:column>
							    <display:column title="deber_ser_normal" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="amortizacion" />
							    </display:column>
							    <display:column title="comsion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="interes" />
							    </display:column>
							    <display:column title="iva_comision" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="iva" />
							    </display:column>
							    <display:column title="pago_comision" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="interesCobrado" />
							    </display:column>
							    <display:column title="iva_comision" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="ivaCobrado" />
							    </display:column>
							    
							    
							    
			</display:table>
            </td>
            </tr>
			 
			<tr>
			<td>
				<html:button property="cartera" value="cartera" styleClass="boton"  onclick="jsCarteraVigenteVencido();"/><br/>
			</td>
			</tr>
			 
			 
			<tr>
			<td>
				<html:button property="impagosEstatus" value="impagosEstatus" styleClass="boton"  onclick="jsImpagosEstatus();"/><br/>
			</td>
			</tr>
			<tr>
			<td>
            <display:table name="listaImpagosEstatus" pagesize="1000" id="row" class="EstiloFM" requestURI="/ReportePld.do?op=init" >

							    <display:column title="idOper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idOper" />
							    </display:column>
							    <display:column title="numeroRecibo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="numeroRecibo" />
							    </display:column>
							    <display:column title="impagos" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="amortizacion" />
							    </display:column>
							    
							    
			</display:table>
            </td>
            </tr>
			 
			 
			<tr>
			<td>
				<html:button property="elimi" value="elimi" styleClass="boton"  onclick="jsEliminarReconstruir();"/><br/>
			</td>
			</tr>
			<tr>
			<td>
				<html:button property="gene" value="gene" styleClass="boton"  onclick="jsReConstruir();"/><br/>
			</td>
			</tr>
			 
			 
			 
			<tr>
			<td>
				<html:button property="nominalPagado" value="nominalPagado" styleClass="boton"  onclick="jsPagoNominal();"/><br/>
			</td>
			</tr>
			<tr>
			<td>
            <display:table name="listaNominalPagado" pagesize="1000" id="row" class="EstiloFM" requestURI="/ReportePld.do?op=init" >

							    <display:column title="idOper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idOper" />
							    </display:column>
							    <display:column title="nominal" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="comision" />
							    </display:column>
							    <display:column title="covid" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="iva" />
							    </display:column>
							    
							    
			</display:table>
            </td>
            </tr>
			 
			 
			 
			<tr>
			<td>
				<html:button property="vigentesConta" value="vigentesConta" styleClass="boton"  onclick="jsVigentesConta();"/><br/>
			</td>
			</tr>
			<tr>
			<td>
            <display:table name="listaVigentesConta" pagesize="1000" id="row" class="EstiloFM"  requestURI="/ReportePld.do?op=init" >

							    <display:column title="idOper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idOper" />
							    </display:column>
							   
							    
							    
			</display:table>
            </td>
            </tr>
			 
			 
			 
			 <tr>

	 <td>
	 calle:<nested:textarea name="frmReportePld" property="calle" styleId="calle" cols="15" rows="1"/>
	 </td>
	 <td>
	 tipocalle:<nested:textarea name="frmReportePld" property="tipocalle" styleId="tipocalle" cols="15" rows="1"/>
	 </td>
	 <td>
	 colonia:<nested:textarea name="frmReportePld" property="colonia" styleId="colonia" cols="15" rows="1"/>
	 </td>
	 <td>
	 cp:<nested:textarea name="frmReportePld" property="cp" styleId="cp" cols="15" rows="1"/>
	 </td>
	 <td>
	 ciudad:<nested:textarea name="frmReportePld" property="ciudad" styleId="ciudad" cols="15" rows="1"/>
	 </td>
	 <td>
	 estado:<nested:textarea name="frmReportePld" property="estado" styleId="estado" cols="15" rows="1"/>
	 </td>
	 <td>
	 numeroExt:<nested:textarea name="frmReportePld" property="numeroExt" styleId="numeroExt" cols="15" rows="1"/>
	 </td>
	 <td>
	 numeroInt:<nested:textarea name="frmReportePld" property="numeroInt" styleId="numeroInt" cols="15" rows="1"/>
	 </td>

			<td>
				<html:button property="domi" value="domi" styleClass="boton"  onclick="jsDomi();"/><br/>
			</td>

            </tr>
            
            
            
             <tr>

	 <td>
	 lada:<nested:textarea name="frmReportePld" property="lada" styleId="lada" cols="15" rows="1"/>
	 </td>
	 <td>
	 telefono:<nested:textarea name="frmReportePld" property="telefono" styleId="telefono" cols="15" rows="1"/>
	 </td>
	 <td>
	 extension:<nested:textarea name="frmReportePld" property="extension" styleId="extension" cols="15" rows="1"/>
	 </td>
	

			<td>
				<html:button property="tele" value="tele" styleClass="boton"  onclick="jsTelef();"/><br/>
			</td>

            </tr>
            
            
            
            <tr>
            <td>
				<html:button property="valorVida" value="valorVida" styleClass="boton"  onclick="jsValorVida();"/><br/>
			</td>

            </tr>
			
			<tr>
            <td>
				<html:button property="riesgo" value="riesgo" styleClass="boton"  onclick="jsRiesgo();"/><br/>
			</td>

            </tr>
			<tr>
			<td>
            <display:table name="pldValidacionLista" pagesize="1000" id="row" class="EstiloFM" requestURI="/ReportePld.do?op=init" >

							    <display:column title="prospectoOperaciones.idProsOper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="prospectoOperaciones.idProsOper" />
							    </display:column>
							    <display:column title="usuario" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="usuario" />
							    </display:column>
							    <display:column title="idPld" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idPld" />
							    </display:column>
							    <display:column title="fecha" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="fecha" />
							    </display:column>							    
							    <display:column title="dictamen" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="dictamen" />
							    </display:column>							    
							    
			</display:table>
            </td>
            </tr>
            <!-- 
            <tr>
            <td>
				<html:button property="masivo_pld" value="masivo_pld" styleClass="boton"  onclick="jsPldMasivo();"/><br/>
			</td>

            </tr>
 			-->
			 <!-- 
           <tr>
            <td>
				<html:button property="efra" value="efra" styleClass="boton"  onclick="jsEfra();"/><br/>
			</td>

            </tr>
           <tr>
            <td>
				<html:button property="efraRepe" value="efraRepe" styleClass="boton"  onclick="jsEfraRepeti();"/><br/>
			</td>

            </tr>
           <tr>
            <td>
				<html:button property="efraUdi" value="efraUdi" styleClass="boton"  onclick="jsEfraUdi();"/><br/>
			</td>
            </tr>
-->

			<tr>
            <td>
				<html:button property="sci_cuenta" value="sci_cuenta" styleClass="boton"  onclick="jsSciCuenta();"/><br/>
			</td>

            </tr>
            
            
            
            <tr>
              <td><BR></BR></td>
              <td>consulta de incorrectas aplicaciones cobros</td>
            
            <td>
				<html:button property="malas_aplicaciones" value="malas_aplicaciones" styleClass="boton"  onclick="jsConsultarMalasAplicaciones();"/><br/>
			</td>

            </tr>
            <tr>
			<td>
            <display:table name="frmReportePld.malasAplicacionesList" pagesize="1000" id="row" class="EstiloFM"
            requestURI="/ReportePld.do?op=init" >

							   <display:column title="id_oper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idOper" />
							    </display:column>
							    <display:column title="numero_recibo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="numeroRecibo" />
							    </display:column>
							    <display:column title="id_det_cobro" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idDetCobro" />
							    </display:column>							    
							    <display:column title="idTipoAplicacionCobro" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idTipoAplicacionCobro" />
							    </display:column>							    
							    
			</display:table>
            </td>
            </tr>

            <tr>
              <td><BR></BR></td>
              <td>moras insertar</td>
            
            <td>
				<html:button property="guarda_calculo_mora" value="guarda_calculo_mora" styleClass="boton"  onclick="jsGuardarCalculoMora();"/><br/>
			</td>
            <td>
				calculo: <html:text property="calculoMoratorio" styleId="calculoMoratorio"/><br/>
			</td>
            <td>
				recibo:  <html:text property="reciboMoratorioCalculado" styleId="reciboMoratorioCalculado"/><br/>
			</td>
            <td>
				idOper:  <html:text property="idOperMoratorioCalculado" styleId="idOperMoratorioCalculado"/><br/>
			</td>
            </tr>
            

            <tr>
              <td><BR></BR></td>
              <td>moras actualizar</td>
            
            <td>
				<html:button property="actualiza_calculo_mora" value="actualiza_calculo_mora" styleClass="boton"  onclick="jsActualizarCalculoMora();"/><br/>
			</td>
             <td>
				idCalculado:  <html:text property="idCalculado" styleId="idCalculado"/><br/>
			</td>
            </tr>
            
            <tr>
                <td><BR></BR></td>
              <td>moras consulta</td>
            
            <td>
				<html:button property="calculoMoratorio" value="calculoMoratorio" styleClass="boton"  onclick="jsConsultarCalculoMora();"/><br/>
			</td>
            </tr>
            
            <tr>
			<td>
            <display:table name="frmReportePld.calculoMoratorioList" pagesize="1000" id="row" class="EstiloFM"
            requestURI="/ReportePld.do?op=init" >

							   <display:column title="idImpagoMoraCalculado" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idImpagoMoraCalculado" />
							    </display:column>
							    <display:column title="operaciones.idOper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="operaciones.idOper" />
							    </display:column>
							    <display:column title="catUsuarios.idUsuario" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="catUsuarios.idUsuario" />
							    </display:column>							    
							    <display:column title="montoCalculado" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="montoCalculado" />
							    </display:column>							    
							    <display:column title="importe" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="importe" />
							    </display:column>							    
							    <display:column title="iva" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="iva" />
							    </display:column>							    
							    <display:column title="numeroRecibo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="numeroRecibo" />
							    </display:column>							    
							    <display:column title="fecha" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="fecha" />
							    </display:column>							    
							    <display:column title="pendiente" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="pendiente" />
							    </display:column>							    
							    <display:column title="fechaInicioCalculo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="fechaInicioCalculo" />
							    </display:column>							    
							    <display:column title="fechaFinCalculo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="fechaFinCalculo" />
							    </display:column>							    
							    
			</display:table>
            </td>
            </tr>
       
       
       
            <tr>
             <td><BR></BR></td>
              <td>moras asignado contra calculado</td>
            <td>
				<html:button property="asignaVsCalculado" value="asignaVsCalculado" styleClass="boton"  onclick="jsConsultaContra();"/><br/>
			</td>
            </tr>
       
       
            <tr>
			<td>
            <display:table name="frmReportePld.calculadoContraAsignadoList" pagesize="1000" id="row" class="EstiloFM" 
            requestURI="/ReportePld.do?op=init" >

							   <display:column title="idOper" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idOper" />
							    </display:column>
							    <display:column title="montoAsignado" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="montoAsignado" />
							    </display:column>
							    <display:column title="montoCalculado" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="montoCalculado" />
							    </display:column>							    
							    <display:column title="audUsuario" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="audUsuario" />
							    </display:column>							    
							    <display:column title="idPenalizacion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idPenalizacion" />
							    </display:column>							    
							       
			</display:table>
            </td>
            </tr>
       
       
            <tr>
             <td><BR></BR></td>
            <td>
            	<html:button property="elimiIndivi" value="elimiIndivi" styleClass="boton"  onclick="jsEliminarIndividual();"/><br/>
	        </td>
            <td>
				<html:button property="constrIndivi" value="constrIndivi" styleClass="boton"  onclick="jsConstruirIndividual();"/><br/>
			</td>
            <td>Fecha Entrada:<html:text property="fechaEntradaIndividual" styleId="fechaEntradaIndividual"/></td>
            </tr>
            
            
            
            
            <tr>
             <td><BR></BR></td>
            <td>
            	<html:button property="ivaHistorico" value="ivaHistorico " styleClass="boton"  onclick="jsHistoricoIva();"/><br/>
	        </td>
            <td>
				id busqueda iva:<html:text property="idBusquedaIva" styleId="idBusquedaIva"/><br/>
			</td>
            <td>clave iva:<html:text property="claveIva" styleId="claveIva"/><br/></td>
            <td>Fecha Inicio:<html:text property="fechaInicioIva" styleId="fechaInicioIva"/></td>
            <td>Fecha Fin:<html:text property="fechaFinIva" styleId="fechaFinIva"/></td>
            <td>tipo cartera:<html:text property="tipoCarteraIva" styleId="tipoCarteraIva"/><br/></td>
            </tr>
            
            
            <tr>
             <td><BR></BR></td>
            <td>
            	Elimina Conta:<html:button property="elmiContable" value="elmiContable " styleClass="boton"  onclick="jsEliminarAsientos();"/><br/>
	        </td>
            <td>id_contabilidad_elimina :<html:text property="idContabilidadElimina" styleId="idContabilidadElimina"/><br/></td>
            <td>id_transaccion_elimina :<html:text property="idTransaccionElimina" styleId="idTransaccionElimina"/><br/></td>
            </tr>
			<tr>
           	<td>
				id_oper_elimina :
			<nested:textarea name="frmReportePld" property="idOperElimina"  styleId="idOperElimina"  cols="50" rows="5"/>
			</td>       
     	    </tr>
            
            
            
            <tr>
             <td><BR></BR></td>
            <td>
            	Consulta Conta x id_contabilidad :<html:button property="idContabilidad" value="idContabilidad " styleClass="boton"  onclick="jsConsultaIdContabilidad();"/><br/>
	        </td>
            <td>id_contabilidad_consulta :<html:text property="idContabilidadConsulta" styleId="idContabilidadConsulta"/><br/></td>
            </tr>
            
            <tr>
             <td><BR></BR></td>
            <td>
            	fecha tripartito :<html:button property="fechaTripa" value="fechaTripa " styleClass="boton"  onclick="jsFechaTripa();"/><br/>
	        </td>
	        <td>
            	nulos tripartito :<html:button property="nuloTripa" value="nuloTripa " styleClass="boton"  onclick="jsNulosTripa();"/><br/>
	        </td>
	        
            </tr>
            
            
            
            <tr>
            <td>id_servicio :<html:text property="idServicio" styleId="idServicio"/><br/></td>
            <td>tipo_servicio :<html:text property="tipoServicio" styleId="tipoServicio"/><br/></td>
            <td>id_proveedor :<html:text property="idAmbiente" styleId="idAmbiente"/><br/></td>
            <td>id_ambiente :<html:text property="idProveedor" styleId="idProveedor"/><br/></td>
            
             <td><BR></BR></td>
            </tr>
            
            <tr>
             
            <td>pass_remoto :<html:text property="passwordRemoto" styleId="passwordRemoto"/><br/></td>
            <td>time_out_remo :<html:text property="timeout" styleId="timeout"/><br/></td>
             
             <td><BR></BR></td>
            <td>
            	actualiza pass :<html:button property="pass" value="pass " styleClass="boton"  onclick="jsPass();"/><br/>
	        </td>
	        <td>
            	actualiza timeout :<html:button property="timeout" value="timeout " styleClass="boton"  onclick="jsTimeOut();"/><br/>
	        </td>
	        
            </tr>
            
            <tr>
            <td>idGuia :<html:text property="idGuia" styleId="idGuia"/><br/></td>
            <td>tablaGuia :<html:text property="tablaGuia" styleId="tablaGuia"/><br/></td>
            <td>campoGuia :<html:text property="campoGuia" styleId="campoGuia"/><br/></td>
            <td>idTransaccionGuia :<html:text property="idTransaccionGuia" styleId="idTransaccionGuia"/><br/></td>
            </tr>
            
            <tr>
            <td>naturalezaGuia :<html:text property="naturalezaGuia" styleId="naturalezaGuia"/><br/></td>
            <td>idCuentaGuia :<html:text property="idCuentaGuia" styleId="idCuentaGuia"/><br/></td>
            <td>condicionGuia :<html:text property="condicionGuia" styleId="condicionGuia"/><br/></td>
            <td>idSubIdntificadorGuia :<html:text property="idSubIdntificadorGuia" styleId="idSubIdntificadorGuia"/><br/></td>
            </tr>
            
            <tr>
            <td>
            	insertar guia :<html:button property="insertar" value="insertar " styleClass="boton"  onclick="jsInsertarGuia();"/><br/>
	        </td>
	        <td>
            	eliminar guia :<html:button property="eliminar" value="eliminar " styleClass="boton"  onclick="jsEliminarGuia();"/><br/>
	        </td>
	        </tr>
	        
	        <tr>
            <td>
            	eliminar variantes  :<html:button property="variantes" value="variantes " styleClass="boton"  onclick="jsEliminaExtras();"/><br/>
	        </td>

	        </tr>
	        
     </table>
     
     
     
     
     	 <table>
     	 	<tr>
			<td align="left">
				<table width="800px" border="0">
					<tr>
						<td class="datos" align="left" width="150px">
							Archivo
						</td>
						<td align="left" width="500px" colspan="3">
							<html:file property="archivoPanelSolar" styleId="archivoPanelSolar" size="83" styleClass="datosTxtEntrada" /> 
						</td>
						<td>
						<html:link href="javaScript:jsLimpiar()" styleClass="boton"
							styleId="Agregar">
							Limpiar
						</html:link>						
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				<br/>
			</td>
		</tr>
     	 
     	 
	 	   <tr>
			<td height="20" align="left"> 
				<table align="left" width="800px">
					<tr>
						<td>
						<html:link href="javaScript:jsGuardar()" styleClass="boton"
							styleId="Agregar">
							1.- Guardar Panel Solar inicializar
						</html:link>
						</td>

						
					</tr>
				</table>
			</td>
	  		</tr>
	  		
	  		
	  		<tr>
			<td height="20" align="left"> 
				<table align="left" width="800px">
					<tr>
						<td>
						<html:link href="javaScript:jsGuardarMorales()" styleClass="boton"
							styleId="Agregar">
							2.- Guardar Panel Solar Morales
						</html:link>
						</td>

						
					</tr>
				</table>
			</td>
	  		</tr>
	  		
	  			  		<tr>
			<td height="20" align="left"> 
				<table align="left" width="800px">
					<tr>
						<td>
						<html:link href="javaScript:jsGuardarLdMorales()" styleClass="boton"
							styleId="Agregar">
							3.- Guardar LD moral
						</html:link>
						</td>

						
					</tr>
				</table>
			</td>
	  		</tr>
	  		
	  			  		<tr>
			<td height="20" align="left"> 
				<table align="left" width="800px">
					<tr>
						<td>
						<html:link href="javaScript:jsGuardarLdFisicas()" styleClass="boton"
							styleId="Agregar">
							4.- Guardar LD fisico
						</html:link>
						</td>

						
					</tr>
				</table>
			</td>
			<td height="20" align="left"> 
				<table align="left" width="800px">
					<tr>
						<td>
						<html:link href="javaScript:jsGuardarLdPersonales()" styleClass="boton"
							styleId="Agregar">
							5.- Guardar LD P. Personales
						</html:link>
						</td>

						
					</tr>
				</table>
			</td>
	  		</tr>
	  		
	  		
	  		
	 </table>
	 
	 <table width="980" align="center" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td width="50" align="center"></td>
            <td width="1200" class="datos" align="center">
            
                  <display:table
							    name="panelSolarList"
							    pagesize="5" 
							    id="identificador"
							    class="EstiloFM"
							    style="Width: 100%;"
							    requestURI="/ReportePld.do"
							  	>	
							    <display:column title="NOMBRE DE ARCHIVO GUARDADO" headerClass="hd11" style="text-align: center; Width:20%">
								       		<nested:write name="identificador" property="nombreArchivo" />
							    </display:column>

								<display:column title="Registros Correctos" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="registrosCorrectos" />
							    </display:column>
							    <display:column title="Registros Incorrectos" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="registrosIncorrectos" />
							    </display:column>
							    <display:column title="Fecha Creacion" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="fechaCreacion" />
							    </display:column>
							    <display:column title="Id" headerClass="hd11" style="text-align: center; Width:5%">							    	
							    	<a href="javaScript:jsMuestraError('${identificador.idCargaArchivo}','${identificador.nombreArchivo}')" >
									   		<nested:write name="identificador" property="idCargaArchivo"/>
								    </a>
							    </display:column>
 
							    <display:column title="CSV" headerClass="hd11" style="text-align: center; Width:5%">
								    <html:link
										href="javaScript:jsConsultaXls('${identificador.idCargaArchivo}','${identificador.nombreArchivo}')">
										CSV
									</html:link>
								</display:column>

 					</display:table>

                </td>
              </tr>
              
              <tr>
                          <td>
            	consultar_paneles  :<html:button property="paneles" value="paneles " styleClass="boton"  onclick="jsConsultaPanel();"/><br/>
	        			 </td>
              </tr>
                            <tr>
                          <td>
            	consultar_ld  :<html:button property="ld" value="ld " styleClass="boton"  onclick="jsConsultaLd();"/><br/>
	        			 </td>
              </tr>
              
              
              
              
               
               <tr>
               <td>idProsOperCovid :<html:text property="idProsOperCovid" styleId="idProsOperCovid"/><br/></td>
               <td>comisionInteresTotalCovid :<html:text property="comisionInteresTotalCovid" styleId="comisionInteresTotalCovid"/><br/></td>
               <td>comisionIvaTotalCovid :<html:text property="comisionIvaTotalCovid" styleId="comisionIvaTotalCovid"/><br/></td>
               <td>plazoTablaCovid :<html:text property="plazoTablaCovid" styleId="plazoTablaCovid"/><br/></td>
               <td>fechaInicioCovidDos :<html:text property="fechaInicioCovidDos" styleId="fechaInicioCovidDos"/><br/></td>
               <td>numeroReciboArranqueCovid :<html:text property="numeroReciboArranqueCovid" styleId="numeroReciboArranqueCovid"/><br/></td>
                          <td>
            	<html:button property="covidM" value="covidM" styleClass="boton"  onclick="jsGuardarCovidMigrado();"/><br/>
	        			 </td>
              </tr>
              
              
              
              
              
              
               <tr>
                          <td>
                           id_oper bitacora:<html:button property="consulta" value="consulta " styleClass="boton"  onclick="jsConsultaBitacora();"/><br/>
	        			  <html:text property="idOperBitac" styleId="idOperBitac"/>
	        			  </td>
              </tr>
                            <tr>
                          <td>
                          id_bitacora:<html:button property="elimina" value="elimina" styleClass="boton"  onclick="jsEliminaBitacora();"/><br/>
	        			  <html:text property="idBitac" styleId="idBitac"/>
	        			  </td>
              </tr>
              
              
                                          <tr>
                          <td>
            	
            	                             <display:table
							    name="frmReportePld.listaBitac"
							    pagesize="5" 
							    id="identificador"
							    class="EstiloFM"
							    style="Width: 100%;"
							    requestURI="/ReportePld.do"
							  	>	
							    <display:column title="idBitacora" headerClass="hd11" style="text-align: center; Width:20%">
								       		<nested:write name="identificador" property="idBitacora" />
							    </display:column>

								<display:column title="mensualidadAnt" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="mensualidadAnt" />
							    </display:column>
							    <display:column title="plazoAnt" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="plazoAnt" />
							    </display:column>
							    <display:column title="mensualidad" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="mensualidad" />
							    </display:column>
							    
							    <display:column title="plazo" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="plazo" />
							    </display:column>
							     <display:column title="fechaCreacion" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="fechaCreacion" />
							    </display:column>
							     <display:column title="comisionCarAnterior" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="comisionCarAnterior" />
							    </display:column>
							    <display:column title="comisionCarActual" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="comisionCarActual" />
							    </display:column>

							    <display:column title="amortizaciones.id.numeroRecibo" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="amortizaciones.id.numeroRecibo" />
							    </display:column>
							    <display:column title="amortizaciones.id.operaciones.idOper" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="amortizaciones.id.operaciones.idOper" />
							    </display:column>							   



 					</display:table>
            	
            	
            	
	        			 </td>
              </tr>
              
  
              
              
              
      </table>
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
	
		
	<br/><br/>

		
	 </div> 
	
	<nested:hidden name="frmReportePld" property="mensajeCargaExito" styleId="mensajeCargaExito" />
	<nested:hidden name="frmReportePld" property="op" styleId="op" />

	<nested:hidden name="frmReportePld" property="estatus" styleId="estatus" />
	<nested:hidden name="frmReportePld" property="solicitud" styleId="solicitud" />
	
	<nested:hidden name="frmReportePld" property="conjuntoFecha" styleId="conjuntoFecha" />
	<nested:hidden name="frmReportePld" property="conjuntoIdOper" styleId="conjuntoIdOper" />
	
	<nested:hidden name="frmReportePld" property="conjuntoIdOperAplicados" styleId="conjuntoIdOperAplicados" />
	<nested:hidden name="frmReportePld" property="conjuntoIdDetCobroAplicados" styleId="conjuntoIdDetCobroAplicados" />
	
	<nested:hidden name="frmReportePld" property="campoPagoCapital" styleId="campoPagoCapital" />
	
	
	
	
</html:form>
</div>
</body>
</html>	

