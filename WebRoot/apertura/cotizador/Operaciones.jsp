<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
	response.setHeader("Cache-Control", "no-cache");
	response.setHeader("Cache-Control", "no-store");
	response.setHeader("Pragma", "no-cache");
	response.setDateHeader("Expires", 0);
%>
<%
	int i = 1;
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<html>
	<head>
		<title>:: FINANMADRID :: Apertura</title>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
		<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"/></script>
		<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" />
		<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js"></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/calculos.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cotiza.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/bancos.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/apertura.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
		<script language="javascript"  src="<%=request.getContextPath()%>/scripts/util.js"></script>
		<script language="javascript"  src="<%=request.getContextPath()%>/scripts/simula.js"></script>

<script>

function jsObtenerMontoIntegrado(seguroCotizacion ){
	var sMontoVida = document.getElementById("montoSeguroVida").value*1;
	var asistFuneraria= document.getElementById("txtMontoAsistFuneraria").value*1;
	
	var sSegVidaWs= seguroCotizacion*1;
	var anios =0;
	if(sMontoVida!=0){
		anios=Math.floor(sSegVidaWs/sMontoVida);
	}
	
	return  (asistFuneraria*anios);
}

function jsPrint(){
	
	alert("El PDF se basa en la ultima cotizacion guardada");
	
	jsQuitaComas();
	
	var banderaSegVidaIntegrado = document.getElementById("banSeguroVidaIntegrado").value+ "";
	var montoIntegrado =0;
	
	var isTipoSeguroParametro = "";
	if(document.getElementsByName("isTipoSeguro")[0].checked == true){
		isTipoSeguroParametro = "MULTIANUAL";
	}if(document.getElementsByName("isTipoSeguro")[1].checked == true){
		isTipoSeguroParametro = "ANUAL";
	}
	
	if(document.getElementById('apagarAnualNivelado').value == "ACTIVO"){
		if(document.getElementsByName("isTipoSeguro")[2].checked == true){
			isTipoSeguroParametro = "ANUAL_NIVELADO";
		}
	}
	if(banderaSegVidaIntegrado== 'true'){
		montoIntegrado = jsObtenerMontoIntegrado(jsGAMonto(2))*1;
		montoIntegrado = montoIntegrado + (jsGAMonto(2)*1);
	 }
	
	var surl = "<%=request.getContextPath()%>/CotizacionPDF.do?comisioInterIva=" + 0.0;
	
	surl += "&importeSeguroVida="+document.getElementsByName("monto")[1].value;
	
	surl += "&importeSeguroAuto="+document.getElementsByName("monto")[2].value;
	
	surl += "&isTipoSeguroParametro="+isTipoSeguroParametro;
	
	surl += "&importeSeguroExterno="+document.getElementsByName("monto")[7].value;
	
	surl += "&seguroGratis="+document.getElementById("seguroGratis").checked;
	
	surl += "&seguroContado="+document.getElementById("finan").checked;
	
	if(document.getElementById("montoSubsecuentes").value == ""){
		surl += "&montoSubsecuentes="+0.0;
	}else if(document.getElementById("montoSubsecuentes").value == null){
		surl += "&montoSubsecuentes="+0.0;
	}else{
		surl += "&montoSubsecuentes="+document.getElementById("montoSubsecuentes").value;
	}
	
	surl += "&idProsOper="+document.getElementById("idProsOper").value;
	
	surl += "&banderaFusionSVidaFunera=" + banderaSegVidaIntegrado;
	surl += "&montoIntegrado=" + montoIntegrado;
	surl += "&comboRenovacionAnticipada=" + document.getElementById("comboRenovacionAnticipada").value;
	
	window.open(surl,"","menubar=NO,resizable=YES,toolbar=YES,location=NO");
	
	jsPonComasForm();		
}


var radTipoPolizaValor;
function validaCambioRadio (object){
	var radio = document.getElementsByName('isTipoSeguro');
//	radTipoPolizaValor= 'SINVALOR';
	for(var i = 0; i < radio.length; i++) {
		if(radio[i].checked){
//			rad[i].value;
			if(radio[i].value != radTipoPolizaValor)
			{
				jsResetInsura();
				radTipoPolizaValor =radio[i].value;
			}
		}	
	}
}

function removerAnualidadesAdelantadas(radioSeleccionado){
    var valor = radioSeleccionado.value;
    if (valor === "ANUAL_NIVELADO" || valor === "MULTIANUAL") {
    	document.getElementById("comboRenovacionAnticipada").value = "";
    }
}


function jsVerificarF5(){
	var tecla=window.event.keyCode;
		if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
	}
}
		
var ventana;

function jsCorreo() {
	var idProsOper = document.getElementById('idProsOper').value;
	var idPersona = document.getElementById('idPersona').value;
	var tipoPersona = document.getElementById('tipoPersona').value;

	var uri = 'correoCotizador.do?idProsOper=' + idProsOper + '&idPersona='
			+ idPersona + '&tipoPersona=' + tipoPersona + '&op=init';
	linkTree1(uri);
	ventana.show().focus();
}

function jsLimpiarCorreoRadio() {
	document.getElementsByName("facturado")[0].checked = false;
	document.getElementsByName("facturado")[1].checked = false;
	document.getElementsByName("facturado")[2].checked = true;
}

function jsCloseCorreo() {
	ventana.hide();
}

function jsAsignaCheckedFacturado(i) {
	document.getElementsByName("facturado")[i].checked = true;
}

function generateWin1(url) {
	return new Ext.Window(
			{
				applyTo : 'panel',
				layout : 'fit',
				width : 600,
				height : 150,
				y : 25,
				closable : false,
				closeAction : 'hide',
				plain : true,
				modal : true,
				draggable : false,
				expandOnShow : true,
				html : '<iFrame src="' + url + '" name="windCorreo" id="windCorreo"   style="width: 600px; height: 150px;" frameborder="0"></iFrame>'
			});
}

function linkTree1(uri) {

	if (!ventana) {
		ventana = generateWin1(uri);
	} else if (ventana) {
		var iframe = Ext.get('windCorreo');
		iframe.dom.src = uri;
	}
}
/*mpm reordenamiento funciones */
function jsTarifas(){
	jsSAMontox(9,"0", document.getElementById('acsFinan'));
	frmOperaciones.montoBeneficiaMensual.value = "$0.00";
	
	jsFindRange();//Asigna rango de meses permitidos para el plazo
	jsResetInsura();//Limpia campos de seguros
// 	jsEnga(1); //Asigna valor de enganche en base al pct
	jsPlanes();
	if(jsComAper()==0)	//actualiza totales si asigno comision por apertura
		jsCalMontos();
	frmOperaciones.meses.value = "";
	
}
function jsValidarPLazoVida(obj){
	var plazoVidaMax= document.getElementById('plazoSegMaxVida').value*1;
	var plazoCapturado =""; 
	var tipoPersona	= document.getElementById('tipoPersona').value*1;
	var excepcionEdadVida= (document.getElementById('excepcionEdadVida').value=="true"?true:false);
	
	if(obj.value == "")
		return;
	else{
		plazoCapturado =obj.value*1;
	}
	
	if(tipoPersona ==1 && plazoVidaMax!=0 &&excepcionEdadVida)//fisica
	{//alert("persona fisica")
		if(plazoVidaMax< plazoCapturado){
			obj.value = "";
			obj.focus();
			alert('Plazo no permitdo por edad, plazo maximo:'+plazoVidaMax + ' meses');
		}
	}
}
function jsPlazo(obj){
	jsIsRange(obj);
	jsResetInsura();//Limpia campos de seguros
	jsPlanes();
	jsConsultaBeneficia(obj.value);
	jsSAMontox(12,"0", document.getElementById('acsFinan'));
	var dato = document.getElementById('habilita').value;
	if(dato=="SI")
		jsLlenarCboLocaliza(obj);
	jsValidarPLazoVida(obj);
}
function jsLlenarCboLocaliza(option) {
	jsQuitaComas();
	jsSAMonto(5,0);
		jsCalMontos(1);
		jsPonComasForm();
		document.getElementById('proveedor').value= -1;
	if (option.value == "" || option.value == "-1")
		return;
	cotiza.consultarLocalizador(option.value, function(dwrs) {
		fillClaveDescripcionSelect(dwrs, 'proveedor');
	});
}
function jsConsultaBeneficia(plazo)
{
	if(plazo == "")
		return; 
	jsQuitaComas();
	montoAI = jsGAMonto(9) *1;
	jsPonComasForm();	
	if(montoAI==0)
		return;
	
	
	cotiza.consultaMontosBeneficia(plazo,
			function(data)
	{
		if (data == null)
			return;
		jsQuitaComas();
		if(isNaN(data[0])){
			
			frmOperaciones.montoBeneficiaMensual.value = "$0.0";		
	 		jsSAMontox(9,"0", document.getElementById('acsFinan'));
			alert(data[0]);
			jsCalMontos();
			jsPonComasForm();
			return;
		}
		frmOperaciones.montoBeneficiaMensual.value = "$"+data[0];		
 		jsSAMontox(9,data[1], document.getElementById('acsFinan'));
 		jsCalMontos();
 		jsPonComasForm();	
	});  	
	
}
function jsExcluyeBenef(){
	
	var plazo = jsGetPlazo();
	jsQuitaComas();
	
	if(plazo == 0){
		jsSAMontox(9,"0", document.getElementById('acsFinan'));
		frmOperaciones.montoBeneficiaMensual.value = "$0.0";
		jsCalMontos();	
	}else{
		var montoBeneficia = jsGAMonto(9) *1;
		
		if(montoBeneficia == 0){
			cotiza.consultaMontosBeneficia(plazo,
				function(data)
				{
					if (data == null)
						return;
					if(isNaN(data[0])){
						
						frmOperaciones.montoBeneficiaMensual.value = "$0.0";		
				 		jsSAMontox(9,"0", document.getElementById('acsFinan'));
						alert(data[0]);
						jsCalMontos();
						jsPonComasForm();
						return;
					}
					frmOperaciones.montoBeneficiaMensual.value = "$"+data[0];		
			 		jsSAMontox(9,data[1], document.getElementById('acsFinan'));
			 		jsCalMontos();	 		
				});  	
			}else{
			jsSAMontox(9,"0", document.getElementById('acsFinan'));
			frmOperaciones.montoBeneficiaMensual.value = "$0.0";
			jsCalMontos();	
		}
	}
	jsPonComasForm();
}
function jsConsultaGarantiaEstetica()
{
	if(frmOperaciones.txtUsado.value == 'S'){
		jsQuitaComas();
		jsSAMontox(10,0, document.getElementById('acsFinan'));
		jsCalMontos(1);
		jsPonComasForm();
		return;
	}
		
	cotiza.consultaMontosGarantiaEst(
			function(data)
	{
		if (data == null)
			return;
		jsQuitaComas();
		if(isNaN(data[0])){
			
			frmOperaciones.montoBeneficiaMensual.value = "$0.0";		
	 		jsSAMontox(10,"0", document.getElementById('acsFinan'));
			alert(data[0]);
			jsCalMontos(1);
			jsPonComasForm();
			return;
		}
 		jsSAMontox(10,data[1], document.getElementById('acsFinan'));
 		jsCalMontos(1);
		jsPonComasForm();	
	});  	
}
function jsExcluyeGarantiaEstetica()
{
	jsQuitaComas();
	
	var montoGarantiaEstetica = jsGAMontox(10, document.getElementById('acsFinan')) *1;
	
	if(montoGarantiaEstetica > 0){
		jsSAMontox(10,0, document.getElementById('acsFinan'));
		jsCalMontos(1);
		jsPonComasForm();
	}else{
		cotiza.consultaMontosGarantiaEst(
				function(data)
		{
			if (data == null){
				jsPonComasForm();
				return;
			}
				
			if(isNaN(data[0])){
				
				frmOperaciones.montoBeneficiaMensual.value = "$0.0";		
		 		jsSAMontox(10,"0", document.getElementById('acsFinan'));
				alert(data[0]);
				jsCalMontos(1);
				
				return;
			}
	 		jsSAMontox(10,data[1], document.getElementById('acsFinan'));
	 		jsCalMontos(1);
			jsPonComasForm();	
		});  		
	}
	
}
function jsAgregarCeroDeducible(){
	jsQuitaComas();
	var plazo=jsGetPlazo();
	
	if(plazo == 0){
		jsSAMontox(12,"0", document.getElementById('acsFinan'));
		jsCalMontos();
		alert("Debe seleccionar un plazo");	
		jsPonComasForm();
	}else{
		var montoCeroDeducible = jsGAMonto(12) *1;
		
		if(montoCeroDeducible == 0){
			jsConsultaCeroDeducible(plazo); 	
		}else{
			jsSAMontox(12,"0", document.getElementById('acsFinan'));
			jsCalMontos();	
			jsPonComasForm();
		}
	}
}

function jsConsultaCeroDeducible(plazo)
{
	if(plazo == "")
		return; 
	var tipoAuto=1;
	if(frmOperaciones.txtUsado.value == 'N')
		tipoAuto=1;
	if(frmOperaciones.txtUsado.value == 'S')
		tipoAuto=2;
	
	cotiza.consultaMontosCeroDeducible(plazo,tipoAuto,
			function(data)
	{
		if (data == null)
			return;
		jsQuitaComas();
		if(isNaN(data[0])){
			
			frmSimulaCotiza.montoBeneficiaMensual.value = "$0.0";		
	 		jsSAMontox(12,"0", document.getElementById('acsFinan'));
			alert(data[0]);
			jsCalMontos(1);
			jsPonComasForm();
			return;
		}
//			frmSimulaCotiza.montoBeneficiaMensual.value = "$"+data[0];		
 		jsSAMontox(12,data[1], document.getElementById('acsFinan'));
 		jsCalMontos(1);
		jsPonComasForm();	
	});  	
	
}
function jsAgregarPlusKey()
{
	jsQuitaComas();
// 	if(frmOperaciones.txtUsado.value == 'S'){
// 		jsQuitaComas();
// 		jsSAMontox(11,0, document.getElementById('acsFinan'));
// 		jsCalMontos(1);
// 		jsPonComasForm();alert("Plus Key solo aplica para autos nuevos");
// 		return;
// 	}
	var montoPlusKey = jsGAMontox(11, document.getElementById('acsFinan')) *1;
	
	if(montoPlusKey > 0){
		jsSAMontox(11,0, document.getElementById('acsFinan'));
		jsCalMontos(1);
		jsPonComasForm();
	}else{
		cotiza.consultamontoPlusKey(
				function(data)
		{
			if (data == null){
				jsPonComasForm();
				return;
			}
				
			if(isNaN(data[0])){
				
				frmOperaciones.montoPlusKey.value = "$0.0";		
		 		jsSAMontox(11,"0", document.getElementById('acsFinan'));
				alert(data[0]);
				jsCalMontos(1);
				
				return;
			}
	 		jsSAMontox(11,data[1], document.getElementById('acsFinan'));
	 		jsCalMontos(1);
			jsPonComasForm();	
		});  		
	}
	
}
function jsImporte(){	
	jsQuitaComas();	
	
	var perEng = frmOperaciones.perEnganche.value * 1;
	if (perEng>0){
		jsEnga(1);//invoca en serie a: jsAuto, jsComAper,jsCalMontos()
	}else{
		var impEng = frmOperaciones.impEnganche.value *1; 	
		if(impEng  > 0 )
		{
			jsEnga(2);//invoca en serie a: jsAuto, jsComAper,jsCalMontos()
		}	
	} 
	jsPonComasForm(); 
	jsResetInsura();//Limpia campos de seguros
}
function jsEnganche(origen){
	jsQuitaComas();
	jsEnga(origen);//Asigna valor de enganche, en serie asigna valor del auto, comision por apertura y pago inicial y total a financiar 	
	jsPonComasForm();
	jsResetInsura();//Limpia campos de seguros	
}

function jsGetPlazo() {
	var plazo = 0;
	if (frmOperaciones.meses.value != "") {
		plazo = frmOperaciones.meses.value * 1;
	}
	return plazo;
}

function jsResetInsura() {
	jsQuitaComas();
//	jsSAMontox(2, 0, document.getElementById('acsFinan')); //seguro vida
	jsSAMontox(3, 0, document.getElementById('acsFinan')); //seguro auto
	jsSAMontox(8, 0, document.getElementById('acsFinan')); //seguro auto
	jsPonComasForm();
}

function jsHasInsura() {//valida que tenga al menos el seguro de auto o seguro especial
	jsQuitaComas();
	var svida = jsGAMonto(2) *1;

	var wssauto = jsGAMonto(3) *1; 
//	jsGAMontox(3, document.getElementById('KKKKK'))*1;
	var sauto = jsGAMonto(8) *1;

	jsPonComasForm();
//	if (wssauto > 0 || sauto > 0) {
	if (wssauto != 0 || sauto !=0) {
		return true; 
	}else{
		return false;
	}
	
}

function jsCVInsura()
	{
		jsQuitaComas();
		if( frmOperaciones.tipoPersona.value == 2 || jsGetPlazo() == 0 || frmOperaciones.totalFinanciar.value * 1 ==0 )
		{
			jsPonComasForm();
			return;
		}		
		mfinan = frmOperaciones.totalFinanciar.value * 1 - jsGAMontox(2, document.getElementById('acsFinan'));
		jsSAMontox(2,0, document.getElementById('acsFinan'));
		cotiza.mkVSCotiza( mfinan, jsGetPlazo(), function(data)
		{
			if (data == null)
				return;
			jsQuitaComas();
			jsSAMontox(2,data, document.getElementById('acsFinan'));
			
			jsCalMontos();
			jsPonComasForm();
		});  
	}
	function jsGAMonto(acc)
	{
		return jsGAMontox(acc, document.getElementById('acsFinan'));
	}
	function jsIsntInsura(acc){
		var monto = jsGAMontox(acc, document.getElementById('acsFinan'));
		if(monto > 0)
			return false;
		return true;
	}
	function jsSAMonto(acc, monto)
	{
		jsSAMontox(acc, monto, document.getElementById('acsFinan'));
	}
	function selecSeguro(valorSeguroAuto,valorSeguroVida, idCotiza, nombreAseg,nombrePaquete,aseguradoraID,primaNeta,ivaPrimaNeta, derechos, subsecuentes, derechoPolizaSubsecuentes, ivaPolizaSubsecuentes, primaNetaPolizaSubsecuentes,montoSegVidaFunerario  ){
		var banderaSegVidaIntegrado = document.getElementById("banSeguroVidaIntegrado").value+ "";
		
		document.getElementById("montoSubsecuentes").value = subsecuentes;
		document.getElementById("derechoPolizaSubsecuentes").value = derechoPolizaSubsecuentes;
		document.getElementById("ivaPolizaSubsecuentes").value = ivaPolizaSubsecuentes;
		document.getElementById("primaNetaPolizaSubsecuentes").value = primaNetaPolizaSubsecuentes;
		jsExtraQuitaComas();
		jsSAMonto(3,0);
		jsSAMonto(2,0);
		jsSAMonto(3, valorSeguroAuto);
		jsSAMonto(2, valorSeguroVida);
		
		var montoFusionado= valorSeguroVida*1;
		montoFusionado = montoFusionado + (montoSegVidaFunerario*1);
		document.getElementById("txtMontoSeguroVidaIntegrado").value =montoFusionado+'';
		
		if(banderaSegVidaIntegrado== 'true'){
			jsSAMonto(14, montoSegVidaFunerario+'');
// 			jsSAMontox(14,"0", document.getElementById('acsFinan'));
		 }
		
		jsCalMontos();
		jsExtraPonComas();
		if(valorSeguroAuto+0 <=0){
			alert("No se puede seleccionar un seguro con prima cero ");
			return;
		}
		
		document.getElementById("nombreAseguradora").value = nombreAseg;
		document.getElementById("nombrePaquete").value = nombrePaquete;
		document.getElementById("idCotizacionMultiple").value = idCotiza;
		document.getElementById("aseguradoraID").value = aseguradoraID;
		document.getElementById("derechoPoliza").value = derechos;
		document.getElementById("primaNeta").value = primaNeta;
		document.getElementById("ivaPrimaNeta").value = ivaPrimaNeta;
				
	}	
	
	function llenaTablaSeg(data){
		
		var banderaSegVidaIntegrado = document.getElementById("banSeguroVidaIntegrado").value+ "";
		
		
		Object.size = function(obj) {
		    var size = 0, key;
		    for (key in obj) {
		        if (obj.hasOwnProperty(key)) size++;
		    }
		    return size;
		};
		var size = Object.size(data.aseguradoras);
		
		var datos = data.aseguradoras+"";
		var arrAseg = datos.split(",");//alert(arrAseg.toString());
		datos = data.paquetes+"";
		var arrPaquetes = datos.split(",");
		datos = data.seguroAuto+"";
		var arrSegAuto = datos.split(",");  
		datos = data.seguroVida+"";
		var arrSegVida = datos.split(",");
		datos = data.idCotizacion+"";
		var arrIdCot = datos.split(",");
		
		datos = data.aseguradoraID+"";
		var arrAsegId = datos.split(",");
		
		datos = data.derechos+"";
		var arrDerechos = datos.split(",");
		
		datos = data.seguroAutoPNeta+"";
		var arrSegAutoPNeta = datos.split(",");
		
		datos = data.seguroAutoIva+"";
		var arrSegAutoIva = datos.split(",");
		
		datos = data.seguroAutoSubsecuentes+"";
		var arrSeguroAutoSubsecuentes = datos.split(",");

		datos = data.derechoAutoSubsecuentes+"";
		var arrDerechoSubsecuentes = datos.split(",");

		datos = data.ivaAutoSubsecuentes+"";
		var arrIvaSubsecuentes = datos.split(",");

		datos = data.primaNetaAutoSubsecuentes+"";
		var arrPrimaNetaSubsecuentes = datos.split(",");

		
		
		//alert(arrAsegId.toString());
		
		datos = data.error+"";
		var arrErr = datos.split(",");
		//alert(arrErr.toString());
		
		dwr.util.removeAllRows('idAseguradoras');		
		var tabla = document.getElementById("idAseguradoras");
		var cuerpo = document.createElement("tbody");
		var broker = frmOperaciones.idTipoBroker.value; 
		
		for (var idxFila=0; idxFila<6; idxFila++){
			var fila = document.createElement("tr");
			for(var idxCols = 0; idxCols < size; idxCols++){
				var celda= document.createElement("td");
				if(idxCols == 0 ){
					celda.style.fontWeight = "bold";
				}else{
					if(idxFila==2){
						
						celda.style.fontWeight = "bold";
					}else
						celda.style.fontWeight = "normal";
				}				
				var fun = "";
				var texto = "";
				if(idxFila==0){
					texto = document.createTextNode(arrAseg[idxCols]);
					celda.appendChild(texto);
				}else if(idxFila==1){
					texto = document.createTextNode(arrPaquetes[idxCols]);
					celda.appendChild(texto);
				}else if(idxFila==2){
					if(idxCols==0){
							texto = document.createTextNode(arrSegAuto[idxCols]);
							celda.appendChild(texto);
					}else{
						fun = "<a href='javaScript:selecSeguro(\""+
						arrSegAuto[idxCols]+
						"\",\""+
						arrSegVida[idxCols]+
						"\",\""+
						arrIdCot[idxCols]+
						"\",\""+
						arrAseg[idxCols]+
						"\",\""+
						arrPaquetes[idxCols]+
						"\",\""+
						arrAsegId[idxCols]+
						"\",\""+
						arrSegAutoPNeta[idxCols]+
						"\",\""+
						arrSegAutoIva[idxCols]+
						"\",\""+
						arrDerechos[idxCols]+
						"\",\""+
						arrSeguroAutoSubsecuentes[idxCols]+
						"\",\""+
						arrDerechoSubsecuentes[idxCols]+
						"\",\""+
						arrIvaSubsecuentes[idxCols]+
						"\",\""+
						arrPrimaNetaSubsecuentes[idxCols]+
						"\",\""+
						jsObtenerMontoIntegrado(arrSegVida[idxCols])+
						"\")' >"+strPonComas(arrSegAuto[idxCols])+
						"</a>";
						texto = document.createTextNode("");
						celda.appendChild(texto);
						celda.innerHTML=fun;
					}
				}else if(idxFila==3){
					if(idxCols==0){
						texto = document.createTextNode(arrSegVida[idxCols]);
					}else{
						
						 if(banderaSegVidaIntegrado== 'true'){
							monto = jsObtenerMontoIntegrado(arrSegVida[idxCols] )*1;
							monto= monto + (arrSegVida[idxCols]*1);
							 texto = document.createTextNode(strPonComas(monto +''));
						 }else{
							 texto = document.createTextNode(strPonComas(arrSegVida[idxCols]));
						 }
						
					}
					celda.appendChild(texto);
				}else if(idxFila == 4 && broker==2){
					if(idxCols==0){
						texto = document.createTextNode(arrIdCot[idxCols]);
						celda.appendChild(texto);
					}else{
						fun = "<a href='javaScript:imprimeCotizaSeg(\""+
							arrIdCot[idxCols]+
							"\")' >"+
							"<img src='<%=request.getContextPath()%>/images/acrobat.png' "+
							"width='20' height='20' ></a>";
							texto = document.createTextNode("Impresion");
							celda.appendChild(texto);
							celda.innerHTML=fun;
					}
				}
// 				else if(idxFila == 5 ){
// 					if(idxCols!=0){
// 						if(arrErr[idxCols]!=' '){
// 							alert(arrErr[idxCols]);
// 						}	
// 					}
					
						/*texto = document.createTextNode(arrErr.toString());
						celda.appendChild(texto);*/
					
// 				}
				fila.appendChild(celda);
			}
			cuerpo.appendChild(fila);
		}

		
		//tabla funcional, activar cuando se desee mostrar errores desde la aseguradora
// 		size = Object.size(data.error);
// 		for(var idxColumns = 0; idxColumns < size; idxColumns++){
// 			var filaFin = document.createElement("tr");
// 			var celdaFin= document.createElement("td");
// 			if(arrErr[idxColumns]!=''){
// 				alert(arrErr[idxColumns]);
				
// 				if(idxColumns!=0){
// 					texto = document.createTextNode('Error:');
// 					celdaFin.appendChild(texto);
// 					filaFin.appendChild(celdaFin);
					
// 					celdaFin= document.createElement("td");
// 					texto = document.createTextNode(arrErr[idxColumns]);
// 					celdaFin.colSpan=size-1;
// 					celdaFin.appendChild(texto);
// 					filaFin.appendChild(celdaFin);
					
// 					cuerpo.appendChild(filaFin);
// 				}
// 			}
// 		}
		
		tabla.appendChild(cuerpo);	
	}	
	function jsInsuras(){
		
		if(document.getElementsByName("isTipoSeguro")[0].checked == true){
			document.getElementById("comboRenovacionAnticipada").value = "";
		}
		if(document.getElementById('apagarAnualNivelado').value == "ACTIVO"){
			if(document.getElementsByName("isTipoSeguro")[2].checked == true){
				document.getElementById("comboRenovacionAnticipada").value = "";
			}
		}
		
		if(document.getElementById('meses').value != null){
			if(document.getElementById('meses').value != ""){
				var aniosPlazo =  document.getElementById('meses').value/12;
				
				if(document.getElementsByName("isTipoSeguro")[1].checked){
					if( (aniosPlazo - document.getElementById('comboRenovacionAnticipada').value) <= 1 ){
						alert("las anualidades adelantadas deben ser menores al plazo");
					  	//return;	
					}
				}
			}
		}

		var tipoSeguro = "";
		  
		  if(document.getElementsByName("isTipoSeguro")[0].checked){
		  	tipoSeguro = document.getElementsByName("isTipoSeguro")[0].value;
		  }
		  if(document.getElementsByName("isTipoSeguro")[1].checked){
		  	tipoSeguro = document.getElementsByName("isTipoSeguro")[1].value;
		  }
		  if(document.getElementById('apagarAnualNivelado').value == "ACTIVO"){
			  if(document.getElementsByName("isTipoSeguro")[2].checked){
			  		tipoSeguro = document.getElementsByName("isTipoSeguro")[2].value;
			  }
		  }
	  if(tipoSeguro == ""){
		  alert("Ingrese Tipo de Poliza");
		  iniciaMascara();
		  return;
	  }
	
		
	  if(document.getElementsByName("monto")[7].value != '$0.00' && document.getElementsByName("proveedor")[1].value == ""){
		alert("Selecciona el Seguro Externo");
	  	return;	
	  }
		
	    mostrarMascara();
	    jsQuitaComas();
    
		var plazo = jsGetPlazo();
		var importe = frmOperaciones.importe.value * 1 ;
		if(plazo == 0 || importe == 0)
		{
		    iniciaMascara();
			alert("verificar datos de seguro");
			return;
		}
		
		if( frmOperaciones.idTipoBroker.value == 1) {
			
			if(!jsIsntInsura(8)){
	            iniciaMascara();
			
	        	jsCVInsura();
	        	return;
	        }
				
			cotiza.mkCotiza( plazo, importe, tipoSeguro, function(data){
				
					var elem = document.getElementById('dvAseguradoras');
					elem.style.display="none";		
	            iniciaMascara();
	        	if (data == null)
	                return;
	            if(data[1] != "")
	            {
	            	alert(data[1]);
	                return;
	            }
	            jsQuitaComas();
	            jsSAMontox(3,data[0], document.getElementById('acsFinan'));
	            
	            jsCalMontos();
	            jsMensual();
	            jsCVInsura();
	            
	       	});                           		
		}else{
			var elem = document.getElementById('dvAseguradoras');	
			elem.style.display="block";
			var idProsOper = document.getElementById('idProsOper').value;
			var iva = document.getElementById('iva').value;
			var segEspecial= 0,	accesorios = 0,	garantiaExt= 0,	localizador= 0,	comisionAp = 0,
				segAuto    = 0,	segVida    = 0,	valorAuto  = 0;
				segEspecial= jsGAMonto(8)*1;	accesorios = jsGAMonto(7)*1;
				garantiaExt= jsGAMonto(6)*1;	localizador= jsGAMonto(5)*1;
				comisionAp = jsGAMonto(4)*1;	segAuto    = jsGAMonto(3)*1;
				segVida    = jsGAMonto(2)*1;	valorAuto  = jsGAMonto(1)*1;
			
			var asistenciaIntegral = jsGAMonto(9)*1;
			var garantiaEstetica = jsGAMonto(10)*1;
			var plusKey= jsGAMonto(11)*1;
			var ceroDeducible= jsGAMonto(12)*1;
			var saldoInsoluto = 0.0;
				saldoInsoluto = 		jsCalcSaldoInsSeguros();
				
			var montoSeguroVidaExcepcion = document.getElementById('montoSeguroVida').value;
			var excepcionEdadVida= (document.getElementById('excepcionEdadVida').value=="true"?true:false);
				//reasigna el saldo insoluto al cargar la pag
				document.getElementById('tconf').value =saldoInsoluto;
				
				var broker = frmOperaciones.idTipoBroker.value;
				//cobranza.getIdBroker(idProsOper, function(data){
					//broker = data;
					////////////////////
					if(broker == 2){
					    cotiza.mkCotizaLorant(idProsOper, plazo, importe, iva, saldoInsoluto,tipoSeguro, document.getElementById("seguroGratis").checked, function(data){
					    	//document.getElementById("seguroGratis").checked,
							/*var error = "";
				        		error = data.error;
							if(error != "Errores, "){
								alert(error);
				        		iniciaMascara(); 
								return;
							}*/
							if (data == null){
				        		return;
				        	}
							//si realizo cotizacion se limpian los campos de seguros para mantener consistencia de datos
							jsSAMonto(3,0);
		// 					jsSAMonto(2,0);
							
				            llenaTablaSeg(data);
				            
				            jsCalMontos();
				            jsMensual();
							iniciaMascara();        
				       	});
					
				//WS de Murguia	
				}else if(broker == 4){
					
					cotiza.mkCotizaMurguia(idProsOper, plazo, importe, iva, tipoSeguro, document.getElementById("seguroGratis").checked, 
							montoSeguroVidaExcepcion, excepcionEdadVida,document.getElementById("comboRenovacionAnticipada").value,function(data){
						//document.getElementById("seguroGratis").checked
					/*var error = "";
		        		error = data.error;
					if(error != ""){
						alert(error);
		        		iniciaMascara(); 
						return;
					}*/
					if (data == null){
		        		return;
		        	}
					//si realizo cotizacion se limpian los campos de seguros para mantener consistencia de datos
					jsSAMonto(3,0);
// 					jsSAMonto(2,0);
					
		            llenaTablaSeg(data);
		            
		            jsCalMontos();
		            jsMensual();
					iniciaMascara();        
		       	});
					
				}
				///////////////////
			//	});
				

			
		}         		
	}

	function jsChInsura(){
		jsResetInsura();
		jsQuitaComas();
		if(frmOperaciones.tarifas.value == "" || jsGetPlazo() == 0 || frmOperaciones.importe.value * 1 == 0)
		{
			jsPonComasForm();
			return;
		}
		jsPonComasForm();
	}

	function jsInsuMan(check)
	{
		
		jsQuitaComas();
		var insuMan = document.getElementById('pagoInicialSeguro');
		if(!check)//si se desmarca
		{//asigna al campo pagoInicialSeguro el contenido del seguro especial
			insuMan.value = jsGAMontox(8, document.getElementById('acsFinan'));
		}else{
			insuMan.value = 0;
		}
		jsPonComasForm();
		
	}
	
	function jsPgLocProv(prov,acc, cal)
	{
	
		if(cal == 0)
			return;
		jsQuitaComas();
		if(prov.value == "" || jsGetPlazo() == 0)
		{
			jsSAMontox(acc,0, document.getElementById('acsFinan'));
			
			jsCalMontos();
			jsPonComasForm();
			return;
		}
		cotiza.mkPgProv(prov.value, jsGetPlazo(),function(data)
		{
			jsQuitaComas();
			jsSAMontox(acc,data, document.getElementById('acsFinan'));
			
			jsCalMontos();
			jsPonComasForm();
		})
		jsPonComasForm();
	}

	function jsIsRange(op)
	{
		if(op.value == "")
			return;
		var pini = 0;
		if(document.getElementById("plIni") != undefined)
			pini = document.getElementById("plIni").firstChild.nodeValue * 1
		var pfin = pini;
		if(document.getElementById("plFin") != undefined)
			pfin = document.getElementById("plFin").firstChild.nodeValue * 1
			
		if(op.value < pini || pfin < op.value)
		{
			alert("Plazo invalido")
			op.value = "";
		}
	}
	
	function jsAPlanes(surl)
	{
	  	var xmlHttp;
	  	try
	  	{/* newer IE */
    		xmlHttp=new ActiveXObject("Msxml2.XMLHTTP");
    	} catch (e) {
      		try
      		{/* older IE */
        		xmlHttp=new ActiveXObject("Microsoft.XMLHTTP");
	      	} catch (e) {
		    	try
		    	{ /* Firefox, Opera 8.0+, Safari */
		    		xmlHttp=new XMLHttpRequest();
	      		} catch (e) {
	        		alert("Your browser is old and does not have AJAX support!");
	        		return false;
	      		}
	    	}
	  	}
    	
    	
    	if(document.getElementById('apagarAnualNivelado').value == "ACTIVO"){
        	if(document.getElementsByName("isTipoSeguro")[0].checked == true){
        		
        	  	xmlHttp.onreadystatechange=function()
        	  	{
        	    	if(xmlHttp.readyState==4)
        	    	{ 
        	    		var varian = document.getElementById("variante");
        	    		varian.innerHTML = xmlHttp.responseText.substring(xmlHttp.responseText.indexOf("<table id=\"planes\">"), xmlHttp.responseText.lastIndexOf("</table>")+8);
        	    		jsExtraTable();
        	    	}
        	  	}
        	  	
        	  	document.getElementById("variante").innerHTML = "";
        	  	xmlHttp.open("GET",surl,true);
        	  	xmlHttp.send(null);
        		
        	}else if(document.getElementsByName("isTipoSeguro")[1].checked == true){
        		
        	  	xmlHttp.onreadystatechange=function()
        	  	{
        	    	if(xmlHttp.readyState==4)
        	    	{ 
        	    		var varian = document.getElementById("variante");
        	    		varian.innerHTML = xmlHttp.responseText.substring(xmlHttp.responseText.indexOf("<table id=\"planes\">"), xmlHttp.responseText.lastIndexOf("</table>")+8);
        	    		jsExtraTable();
        	    	}
        	  	}
        	  	
        	  	document.getElementById("variante").innerHTML = "";
        	  	xmlHttp.open("GET",surl,true);
        	  	xmlHttp.send(null);
        		
        		
        	}else if(document.getElementsByName("isTipoSeguro")[2].checked == true){
        	  	
        		
        		document.getElementById("variante").innerHTML = "";
        	  	xmlHttp.open("GET",surl,true);
        	  	xmlHttp.send(null);
        	  	
        	}
    	
    	}else{
    	  	
    	  	xmlHttp.onreadystatechange=function()
    	  	{
    	    	if(xmlHttp.readyState==4)
    	    	{ 
    	    		var varian = document.getElementById("variante");
    	    		varian.innerHTML = xmlHttp.responseText.substring(xmlHttp.responseText.indexOf("<table id=\"planes\">"), xmlHttp.responseText.lastIndexOf("</table>")+8);
    	    		jsExtraTable();
    	    	}
    	  	}
    	  	
    	  	document.getElementById("variante").innerHTML = "";
    	  	xmlHttp.open("GET",surl,true);
    	  	xmlHttp.send(null);
    	  	
    	}
    	

	  	
	  	
	}

	function jsExtraTable()
  	{
  		if(document.getElementById('extab') == undefined)
  			return;
  		if(document.getElementById('extab').style.display=='none')
  	 	{
  	 		document.getElementById('extab').style.display='block';
  	 		frmOperaciones.textra.value="vis";
  	 		return;
  	 	}
  	 	frmOperaciones.textra.value="hid";
  	 	document.getElementById('extab').style.display='none';
	}

	function jsPlanes()
	{
		if(frmOperaciones.tarifas.value == "" )
			return;
	  	var surl = "<%=request.getContextPath()%>/Variante.do?tarifa="+ frmOperaciones.tarifas.value;
	  	var plazo = jsGetPlazo();
	  	if(plazo > 0) 
	  		surl += "&plazo=" + plazo;
	  	jsAPlanes(surl);
	}

	function jsComAper()
	{
		var iva = document.getElementById('iva').value;
		jsQuitaComas();
		var auto = jsGAMontox(1, document.getElementById('acsFinan'));
		if( frmOperaciones.tarifas.value == "" || jsGetPlazo() == 0 || auto * 1 ==0)
		{
			jsPonComasForm();
			return -1;
		}
		jsSAMontox(4,0, document.getElementById('acsFinan'));
		cotiza.mkComAper(jsGetPlazo(), frmOperaciones.tarifas.value, auto, null, iva, function(data)
		{
			if (data == null){
				jsPonComasForm();
				return -1;
			}
				
			jsQuitaComas();

			jsSAMontox(4,data, document.getElementById('acsFinan'));
			
			jsCalMontos();
			jsPonComasForm();
		});
		jsPonComasForm();
		return 0;
	}

	function jsAuto()
	{
		if(frmOperaciones.importe.value == "")
		{
		//si no hay importe del auto no calcula el valor inicial del auto 
			return;
		}
		if(frmOperaciones.impEnganche.value == "" )
		{
			//si no hay importe del engancheno  no calcula el valor inicial del auto
			frmOperaciones.impEnganche.value = 0;
			return;
		}

		jsQuitaComas();
		var vcar = frmOperaciones.importe.value * 1;
		var veng = frmOperaciones.impEnganche.value * 1;
		if(vcar == 0)
		{
			jsPonComasForm();
			return;	
		}
		jsSAMontox(1, vcar - veng, document.getElementById('acsFinan'));
		jsComAper();
		jsPonComasForm();
	}

	function jsEnga(op)
	{
		if(frmOperaciones.perEnganche.value == "" )
		{
			frmOperaciones.perEnganche.value = 0;
		}
		if(frmOperaciones.impEnganche.value == "" )
		{
			frmOperaciones.impEnganche.value = 0;
		}
		jsQuitaComas();
		var tar = frmOperaciones.tarifas.value * 1;
		var plazo = jsGetPlazo();
		var vcar = frmOperaciones.importe.value * 1;
		
		if(op == 1)
		{
			var per = frmOperaciones.perEnganche.value * 1;
			if(per == null || per == undefined || per < 0 || per > 100)
			{
				alert("Validar enganche")
				return;
			}
		} else if(op == 2) {
			var veng = frmOperaciones.impEnganche.value * 1;
		}
		if(tar>0 && plazo > 0 && vcar > 0)
		{
			if(op == 1)
			{
				cotiza.vperEnga(tar, per, plazo, vcar, function(data){jsRspEnga(data);});
			} else if(op == 2) {
				cotiza.vcashEnga(tar, veng, plazo, vcar, function(data){jsRspEnga(data);});
			}
		}
		jsPonComasForm();
	}

	function jsIdeBco(banco)
	{
		if(banco.options[banco.selectedIndex].value == "")
			return;
		bancos.prexBank(banco.options[banco.selectedIndex].value, function(data){
			if(data == null)
				return;
			frmOperaciones.txtCuenta1.value = data.substring(0,1);
			frmOperaciones.txtCuenta2.value = data.substring(1,2);
			frmOperaciones.txtCuenta3.value = data.substring(2,3);
		});
	}

	function jsRspEnga(data)
	{
		if (data != null && typeof data == 'object')
		{
			jsQuitaComas();
			if(data.length >1 && data[2] != "")
			{
				frmOperaciones.perEnganche.value = "";
				frmOperaciones.impEnganche.value = "";
				alert(data[2]);
				return;
			}
			frmOperaciones.perEnganche.value = data[0];
			frmOperaciones.impEnganche.value = redondear(data[1],2);
			jsAuto();
			jsPonComasForm();
		}
	}
	
	function jsFindRange()
	{
		if(frmOperaciones.tarifas.value == "")
			return; 
		cotiza.mkRangeS(frmOperaciones.tarifas.value, frmOperaciones.txtUsado.value,frmOperaciones.modelo.value,
				function(data)
		{
			if (data == null)
				return;
			if(isNaN(data[0])){
				alert(data[0]);
				document.getElementById("plIni").innerHTML="0";
				document.getElementById("plFin").innerHTML="0";
				frmOperaciones.meses.value ="";
				return;
			}
			document.getElementById("plIni").innerHTML=data[0];
			document.getElementById("plFin").innerHTML=data[1];
		});  	
	}
	
	function jsMkCotiza()
	{	
        if(frmOperaciones.importe.value == "0" || jsGetPlazo() == 0){
			return;
        }
        jsResetInsura();
        if(!jsIsntInsura(8))//si el seguro especial es mayor a cero
        {
        	 
             jsCalMontos()
             jsPonComasForm();
             return;
        }
     }
	
	function jsCalMontos(){
		
		//SI SEGURO GRATIS ESTA ACTIVO.- DESACTIVAR SEGUROS DE AUTO Y EXTERNO
		
		if(document.getElementById("seguroGratis").checked == true){
			jsSAMontox(3, 0, document.getElementById('acsFinan'));
			jsSAMontox(8, 0, document.getElementById('acsFinan'));
		}
		
		//validacion para seguro especial
		if (validaCheckSegEspecial(document.getElementById('acsFinan'))!=true){ //si el seguro no esta financiado 
			jsInsuMan(false);
		}
		jsQuitaComas();
		//SI ESTA CAPTURADO EL SEGURO ESPECIAL SE PONE A CERO EL SEGURO DE LA COTIZACION 
		if(!jsIsntInsura(8))
		{
			jsSAMontox(3, 0, document.getElementById('acsFinan'));
		}
		var pagoIniTemp = (frmOperaciones.impEnganche.value * 1)  + 
								loc_jsSumMontosx(1, document.getElementById('acsFinan'));
		
		var pagoTotalFinanTemp = loc_jsSumMontosx(0, document.getElementById('acsFinan'));
		frmOperaciones.pagoInicial.value = redondear(pagoIniTemp ,2); //cash;
		frmOperaciones.totalFinanciar.value = redondear(pagoTotalFinanTemp ,2); //financiado;
		jsMensual();
	} 
	function loc_jsSumMontosx(tp, x) //0 financiado, 1 cash, tabla de accesorios
	{
		var precioActualLlanta=document.getElementById("montoLlantaRin").value
		var monto=0;
		var tipoPago =-1; 		
		var idAccFinan =-1;
		var descripcion ="";
		var llantaRin= jsGAMonto(13)*1;
		var key= jsGAMonto(11)*1;
		for(ir=0; ir<x.rows.length; ir++)//FILAS DE LA TABLA
		{
			tipoPago =-1; 		
			idAccFinan =-1;		
			descripcion ="-1";
			for(ie=0;ie<x.rows[ir].cells[0].childNodes.length;ie++)//ocultos de la columna 1, 4 campos 
			{
				if(x.rows[ir].cells[0].childNodes[ie].name != undefined){
					if(tipoPago ==-1)	
						tipoPago = 	jsDevuelveValorParam(x.rows[ir].cells[0].childNodes[ie],'idTipoPago');
					if(idAccFinan ==-1)
						idAccFinan =jsDevuelveValorParam(x.rows[ir].cells[0].childNodes[ie],'idAccesorioFinanciado');
					if(descripcion =="-1")
						descripcion = jsDevuelveValorParam(x.rows[ir].cells[0].childNodes[ie],'descripcion');
				}				
			}//sale del ciclo de parametros
			if(tp ==0){//considera la suma de accesorios financiados		
				if(tipoPago==3 || (tipoPago==1 && jsIsSFinan(x.rows[ir].cells[2].childNodes) == 0) ||tipoPago==4
				){//son financiados
					if(idAccFinan ==11)//es plus key
					{
						if(llantaRin!=0 && llantaRin < precioActualLlanta){//si es precio anterior
							monto += jsGetMontoAcc(x.rows[ir].cells[1]);//si el monto es de plus key y llanta y rin es viejo precio agrega plus key,sino agrega llanta nuevo con plus
 							
						}//else{ sino es monto nuevo no asigna monto
					}else
						monto += jsGetMontoAcc(x.rows[ir].cells[1]);
					}	
					if(tipoPago ==5 ){//es combo 
						if(idAccFinan ==8){//es seguro especial 
							if(jsIsSFinan(x.rows[ir].cells[2].childNodes)==0 ){//es finaciado
								monto += jsGetMontoAcc(x.rows[ir].cells[1]);
							}
						}else{
							monto += jsGetMontoAcc(x.rows[ir].cells[1]);
						}
					}
				
			}
			if (tp==1){//considera la suma de accesorios no financiados
				if(idAccFinan ==11)//es plus key
					continue;
				if(tipoPago ==2 || tipoPago ==4 || (tipoPago ==1 && jsIsSFinan(x.rows[ir].cells[2].childNodes) == 1)){
					//son financiados
					monto += jsGetMontoAcc(x.rows[ir].cells[1]);	
				}	
				if(tipoPago ==5 ){//es combo 
					if(idAccFinan ==8){//es seguro especial
						if(jsIsSFinan(x.rows[ir].cells[3].childNodes)==1 ){//es no financiado
							monto += jsGetMontoAcc(x.rows[ir].cells[1]);
						}
					}
				}				
			}
		}
		return monto;
	}
	function validaCheckSegEspecial( x)//tabla de accesorios
	{
	
		var monto=0;
		var tipoPago =-1; 		
		var idAccFinan =-1;
		var descripcion ="";
		for(ir=0; ir<x.rows.length; ir++)//FILAS DE LA TABLA
		{
			tipoPago =-1; 		
			idAccFinan =-1;		
			for(ie=0;ie<x.rows[ir].cells[0].childNodes.length;ie++)//ocultos de la columna 1, 4 campos 
			{
				if(x.rows[ir].cells[0].childNodes[ie].name != undefined){
					if(tipoPago ==-1)	
						tipoPago = 	jsDevuelveValorParam(x.rows[ir].cells[0].childNodes[ie],'idTipoPago');
					if(idAccFinan ==-1)
						idAccFinan =jsDevuelveValorParam(x.rows[ir].cells[0].childNodes[ie],'idAccesorioFinanciado');
				}
			}//sale del ciclo de parametros
			
			if(tipoPago ==5 ){//es combo 
				if(idAccFinan ==8){//es seguro especial
					if(jsIsSFinan(x.rows[ir].cells[2].childNodes)==0 ){//es no financiado
						return true;
					}
				}
			}
		}
		return false;
	}
	function loc_jsIsFMonto(tfinan,ops)//recibe
	{
		//0 financiado, 1 cash
		var an = tfinan.name.split(".");
		if(an.length > 1 && an[2] == "idTipoPago")//valida que el nombre del campo sea 'idTipoPago' 
		{												//si es un check y esta marcado
			if(tfinan.value ==5 || tfinan.value ==3 || (tfinan.value ==1 && jsIsSFinan(ops) == 0))
				return 0;
			else if(tfinan.value ==2 || tfinan.value ==4 || (tfinan.value ==1 && jsIsSFinan(ops) == 1))
				return 1;
		}
		return 2;
	}
	function jsDevuelveValorParam(tfinan,nombre){
		//0 financiado, 1 cash
		var an = tfinan.name.split(".");
		if(an.length > 1 && an[2] == nombre)//valida que el nombre del campo sea nombre 
		{								
			return tfinan.value
		}else{
		return -1;
		}	
	}
      function jsMensual(){
	
    	    var isTipoSeguroParametro = "";
			if(document.getElementsByName("isTipoSeguro")[0].checked == true){
				isTipoSeguroParametro = "MULTIANUAL";
			}if(document.getElementsByName("isTipoSeguro")[1].checked == true){
				isTipoSeguroParametro = "ANUAL";
			}
			if(document.getElementById('apagarAnualNivelado').value == "ACTIVO"){
				if(document.getElementsByName("isTipoSeguro")[2].checked == true){
					isTipoSeguroParametro = "ANUAL_NIVELADO";
				}
			}
			
			document.getElementById("importeSeguroExterno").value = document.getElementsByName("monto")[7].value;
			document.getElementById("seguroExternoContado").value = document.getElementById("finan2").checked
			document.getElementById("seguroContado").value = document.getElementById("finan").checked;
			document.getElementById("importeSeguroVida").value = document.getElementsByName("monto")[1].value;
			document.getElementById("importeSeguroAuto").value = document.getElementsByName("monto")[2].value;
			
            jsQuitaComas();
            if(jsGetPlazo() == 0 || frmOperaciones.totalFinanciar.value * 1 == 0 || frmOperaciones.tarifas.value == "" || frmOperaciones.iva.value == "" )
            {
                  jsPonComasForm();
                  return;
            }
            
            
            cotiza.mkMensual(document.getElementById('idProsOper').value,frmOperaciones.tarifas.value, jsGetPlazo(), frmOperaciones.totalFinanciar.value,  frmOperaciones.iva.value,
            						document.getElementsByName("monto")[1].value,document.getElementsByName("monto")[2].value,isTipoSeguroParametro,
            						document.getElementsByName("monto")[7].value, document.getElementById("seguroGratis").checked, document.getElementById("finan").checked,
            						document.getElementById("montoSubsecuentes").value,document.getElementById("finan2").checked,document.getElementById("derechoPolizaSubsecuentes").value,document.getElementById("ivaPolizaSubsecuentes").value,document.getElementById("primaNetaPolizaSubsecuentes").value,
                  function(data)
                  {
                        jsQuitaComas();
                        var msp = document.getElementById("sinPagos");
                        if(msp != undefined )
                        {
                             msp.value = 0;
                        }     
                        var elem = document.getElementById('div_extra');
                        if(data[0]=="")
                        {
                             frmOperaciones.mensualidad.value = redondear(data[1],2);
                             elem.style.display="none";
                             if(msp != undefined )
                             {
                                   msp.value = redondear(data[1],2);
                                   jsVarianza();
                             }
                        } else{
                        	elem.style.display="block";
							document.getElementById("lblExtraordinarios").innerHTML = data[0];
                        }
                        jsPonComasForm();
                  });
            jsPonComasForm();
      }



	function jsVarianza(){
		jsQuitaComas();
		if(jsGetPlazo() == 0 || frmOperaciones.totalFinanciar.value * 1 == 0 || frmOperaciones.tarifas.value == "" || frmOperaciones.iva.value == "" ){
			jsPonComasForm();
			return;
		}
		var vz = jsPagosx(document.getElementById("tpagos"));
		if(vz.length == 0)
			return;	
		
		
		var isTipoSeguroParametro = "";
		if(document.getElementsByName("isTipoSeguro")[0].checked == true){
			isTipoSeguroParametro = "MULTIANUAL";
		}if(document.getElementsByName("isTipoSeguro")[1].checked == true){
			isTipoSeguroParametro = "ANUAL";
		}
		if(document.getElementById('apagarAnualNivelado').value == "ACTIVO"){
			if(document.getElementsByName("isTipoSeguro")[2].checked == true){
				isTipoSeguroParametro = "ANUAL_NIVELADO";
			}
		}
		
		cotiza.mkMensualExt(document.getElementById('idProsOper').value,frmOperaciones.tarifas.value, jsGetPlazo(), frmOperaciones.totalFinanciar.value, frmOperaciones.iva.value, vz, 
								document.getElementsByName("monto")[1].value,document.getElementsByName("monto")[2].value,isTipoSeguroParametro,
								document.getElementsByName("monto")[7].value, document.getElementById("seguroGratis").checked,document.getElementById("finan").checked,
								document.getElementById("montoSubsecuentes").value,document.getElementById("finan2").checked,document.getElementById("derechoPolizaSubsecuentes").value,document.getElementById("ivaPolizaSubsecuentes").value,document.getElementById("primaNetaPolizaSubsecuentes").value,
			function(data){
				jsQuitaComas();
				var msp = document.getElementById("conPagos");
				if(msp != undefined ){
					msp.value = 0; 
					var elem = document.getElementById('div_extra');
					if(data[0]=="")
					{
						msp.value = redondear(data[1],2);
						jsTEMensualx(msp.value, document.getElementById("tpagos"));
						frmOperaciones.mensualidad.value = msp.value;
						
						elem.style.display="none";
					} else {
						elem.style.display="block";
						document.getElementById("lblExtraordinarios").innerHTML = data[0];
						var cadena = data[0] +"";
						if(cadena.indexOf("Pago:") > -1 ){
							cadena = cadena.substr(cadena.indexOf("Pago:")+5);
							var arr= cadena.split(" ");
							var pago = arr[1] *1;
	 						jsBorraPago(document.getElementById("tpagos"),pago);	
						}
 						
					}
				}
				jsPonComasForm();
			});
		jsPonComasForm();
	}
	
	function jsHabilita(op)
	{
		Habilitacombo(document.frmOperaciones.bancos,op);
		Habilitacombo(document.frmOperaciones.tipoCuenta,op);
		for(var i=1 ; i<19 ;i++)
		{
			Habilitatexto(eval("document.frmOperaciones.txtCuenta"+i),op);
		}
	}

  function jsPonComasForm()
  {
  	 jsQuitaComas();
     frmOperaciones.importe.value = strPonComas(frmOperaciones.importe.value);
     frmOperaciones.impEnganche.value = strPonComas(frmOperaciones.impEnganche.value);
     frmOperaciones.pagoInicialSeguro.value = strPonComas(frmOperaciones.pagoInicialSeguro.value);
     frmOperaciones.pagoInicial.value = strPonComas(frmOperaciones.pagoInicial.value);
     frmOperaciones.totalFinanciar.value = strPonComas(frmOperaciones.totalFinanciar.value);
     frmOperaciones.mensualidad.value = strPonComas(frmOperaciones.mensualidad.value);
     jsExtraPonComas();
  }

  function jsExtraPonComas()
  {
  	var x = document.forms[0].elements;
  	for (var i=0; i<x.length; i++)
  	{
  	  	idInx = x[i].name.split(".");  		
  		if( idInx[1]=="extra" || idInx[1]=="monto" )
    	{
    		x[i].value = strPonComas(x[i].value);
    	}
  	}
  	

  	document.getElementById("txtMontoSeguroVidaIntegrado").value =strPonComas(document.getElementById("txtMontoSeguroVidaIntegrado").value)  ;
  	
  	if(frmOperaciones.confia != undefined )
  		frmOperaciones.confia.value = strPonComas(frmOperaciones.confia.value)
  	if(frmOperaciones.sinPagos == null || frmOperaciones.sinPagos == undefined )
  		return;
  	frmOperaciones.sinPagos.value = strPonComas(frmOperaciones.sinPagos.value);
  	frmOperaciones.conPagos.value = strPonComas(frmOperaciones.conPagos.value);
  }

  function jsExtraQuitaComas()
  {
  	var x = document.forms[0].elements;
  	for (var i=0; i<x.length; i++)
  	{
  	  	idInx = x[i].name.split(".");  		
  		if( idInx[1]=="extra" || idInx[1]=="monto")
    	{
    		x[i].value = strQuitaComas(x[i].value)
    	}
  	}
  	
  	document.getElementById("txtMontoSeguroVidaIntegrado").value =strQuitaComas(document.getElementById("txtMontoSeguroVidaIntegrado").value)  ;
  	
  	if(frmOperaciones.confia != undefined )
  		frmOperaciones.confia.value = strQuitaComas(frmOperaciones.confia.value)
  	
    if(frmOperaciones.sinPagos == null || frmOperaciones.sinPagos == undefined )
  		return;
  	frmOperaciones.sinPagos.value = strQuitaComas(frmOperaciones.sinPagos.value);
  	frmOperaciones.conPagos.value = strQuitaComas(frmOperaciones.conPagos.value);
  }

  function jsQuitaComas(){
     frmOperaciones.importe.value = strQuitaComas(frmOperaciones.importe.value);
     frmOperaciones.impEnganche.value = strQuitaComas(frmOperaciones.impEnganche.value);
     frmOperaciones.pagoInicialSeguro.value = strQuitaComas(frmOperaciones.pagoInicialSeguro.value);
     frmOperaciones.pagoInicial.value = strQuitaComas(frmOperaciones.pagoInicial.value);
     frmOperaciones.totalFinanciar.value = strQuitaComas(frmOperaciones.totalFinanciar.value);
     frmOperaciones.mensualidad.value = strQuitaComas(frmOperaciones.mensualidad.value);
     jsExtraQuitaComas();
  }

  function jsValidaProv(element)
  {
    posicionaCombo(document.frmOperaciones.provRfc,element.value);
    posicionaCombo(document.frmOperaciones.nomProv,element.value);
  }
  
	function jsLoad()
	{
		
		jsRemoverMontosSeguros();
		
		
		var rad = document.getElementsByName('isTipoSeguro');
		radTipoPolizaValor= 'SINVALOR';
		for(var i = 0; i < rad.length; i++) {
			if(rad[i].checked){
				radTipoPolizaValor = rad[i].value;
			}
				
		}
	
		if ( frmOperaciones.domiciliado != undefined && !frmOperaciones.domiciliado[0].checked) 
		{
			Habilitacombo(document.frmOperaciones.bancos,false);
			Habilitacombo(document.frmOperaciones.tipoCuenta,false);
			Habilitacombo(document.frmOperaciones.txtNombreCuenta,false);
		}else {
			if (document.frmOperaciones.tipoCuenta.value == '3')
			{
				Habilitatexto(document.frmOperaciones.txtCuenta1,false);
				Habilitatexto(document.frmOperaciones.txtCuenta2,false);
				Habilitatexto(document.frmOperaciones.txtCuenta3,false);
			} else if (document.frmOperaciones.tipoCuenta.value == '2'){
				Habilitacombo(document.frmOperaciones.bancos,false);
				Habilitatexto(document.frmOperaciones.txtCuenta17,false);
				Habilitatexto(document.frmOperaciones.txtCuenta18,false);      
			}
		} 
		 asignaSeguroVida();

// 		 jsAgregarPlusKey();
		var icar = strQuitaComas(frmOperaciones.importe.value);
		if(icar == "" || icar == 0)
			return;
		jsPlanes();
		
		jsCalMontos();
		//asigna el saldo insoluto al cargar la pag
		jsQuitaComas();
		document.getElementById('tconf').value = jsCalcSaldoInsSeguros();
		jsPonComasForm();
		
		cotiza.mkExtras(function(data)
		{
			var tpagos = document.getElementById("tpagos");
			if (data == null || tpagos == undefined)
				return;
			jsQuitaComas();
			for(i = 0; i<data.length && i<tpagos.rows.length; i++)
			{
				if(data[i].extra == 0)
					continue;
				for(ie=0;ie<tpagos.rows[i].cells[2].childNodes.length;ie++)
				{
					if(tpagos.rows[i].cells[2].childNodes[ie].name != undefined )
					{
						tpagos.rows[i].cells[2].childNodes[ie].value = data[i].extra;
					}
				}
			}
			jsVarianza();
		});
		
		jsPonComasForm();
	}
	function asignaSeguroVida(){
		var seguroVida = document.getElementById('montoSeguroVida').value;
		var tipoPersona	= document.getElementById('tipoPersona').value*1;
		
		var segVidaAccc    = jsGAMonto(2)*1;
		if(segVidaAccc == 0)
			if(tipoPersona ==1)//fisica
			{//alert("persona fisica")
				jsSAMonto(2, seguroVida);
			}
			else{
				jsSAMonto(2, "0.00");
			}
	}
	
  function jsDomiciliacion()
  {
    document.frmOperaciones.bancos.value = "";
    document.frmOperaciones.tipoCuenta.value = "";
    //document.frmOperaciones.txtNombreCuenta.value = "";
  	Habilitacombo(document.frmOperaciones.bancos,true);
  	Habilitacombo(document.frmOperaciones.tipoCuenta,true);
  	Habilitacombo(document.frmOperaciones.txtNombreCuenta,true);
	if(document.frmOperaciones.facturado != undefined)
		Habilitacombo(document.frmOperaciones.facturado[0],true);
  	jsCuenta(true);
  }
  
	function jsVerificaTipo()
	{
		jsHabilita(true);
		if (document.frmOperaciones.tipoCuenta.value == '2')
		{
			posicionaCombo(document.frmOperaciones.bancos,2);
			Habilitacombo(document.frmOperaciones.bancos,false);
			jsCuenta(true);
			Habilitatexto(document.frmOperaciones.txtCuenta17,false);
			Habilitatexto(document.frmOperaciones.txtCuenta18,false);
		} else {
			jsCuenta(true);
			document.frmOperaciones.bancos.value = "";
			Habilitacombo(document.frmOperaciones.bancos,true);
			Habilitatexto(document.frmOperaciones.txtCuenta1,false);
			Habilitatexto(document.frmOperaciones.txtCuenta2,false);
			Habilitatexto(document.frmOperaciones.txtCuenta3,false);
		}
	}

  function jsVerificaDom(){
     if (frmOperaciones.domiciliado[0].checked) {
       manipulaObj("bancos,tipoCuenta,txtCuenta1,txtCuenta2,txtCuenta3,txtCuenta4,txtCuenta5,txtCuenta6,txtCuenta7,txtCuenta8,txtCuenta9,txtCuenta10,txtCuenta11,txtCuenta12," +
         "txtCuenta13,txtCuenta14,txtCuenta15,txtCuenta16,txtCuenta17,txtCuenta18,txtNombreCuenta", document.frmOperaciones, "H");
      return true;
     }else{
       jsBorraDom();
       manipulaObj("bancos,tipoCuenta,txtCuenta1,txtCuenta2,txtCuenta3,txtCuenta4,txtCuenta5,txtCuenta6,txtCuenta7,txtCuenta8,txtCuenta9,txtCuenta10,txtCuenta11,txtCuenta12," +
         "txtCuenta13,txtCuenta14,txtCuenta15,txtCuenta16,txtCuenta17,txtCuenta18,txtNombreCuenta",document.frmOperaciones, "I");
	   return true;
     }
  }

	function jsBorraDom()
	{
		document.frmOperaciones.bancos.value = "";
		document.frmOperaciones.tipoCuenta.value = "";
		//document.frmOperaciones.txtNombreCuenta.value = "";
		Habilitacombo(document.frmOperaciones.bancos,false);
		Habilitacombo(document.frmOperaciones.tipoCuenta,false);
		Habilitacombo(document.frmOperaciones.txtNombreCuenta,false);

		jsCuenta(false);
	}
  
  function jsCuenta(op){
    for(var i=1 ; i<19 ;i++){
        eval("document.frmOperaciones.txtCuenta"+i+".value =''");
        eval("document.frmOperaciones.txtCuenta"+i+".readonly =true");
     }
  }

  function jsVerificaTecla(num,obj)
  {
     var indice=parseInt(num);
     if((window.event.keyCode > 47 && window.event.keyCode < 58)||(window.event.keyCode > 95 && 
       window.event.keyCode < 106))
     {
	   if(indice!=18)
	  	 indice=indice+1;
	   eval('frmOperaciones.txtCuenta'+indice+'.focus()');
	   return true;
     }
     if(window.event.keyCode == 8)
     {
        if(obj=="")
        {
           if(indice>4)
           {
              indice=indice-1;
              eval('frmOperaciones.txtCuenta'+indice+'.value=""');
              eval('frmOperaciones.txtCuenta'+indice+'.focus()');
              return true;
           }
        }
     }
  }
  
	function jsGetCondTar(obj,opt)
  	{
  		frmOperaciones.focus.value = obj.name;
  		frmOperaciones.op.value=opt;
  		if(frmOperaciones.tarifas.value == "")
  			return;
  	 	jsSubmit();
  	}
  
  	function jsValidaEng(opt)
  	{
  
  		if((opt == "mon"&& (frmOperaciones.impEnganche.value == "" || frmOperaciones.impEnganche.value * 1 <= 0)) ||
  	    	(opt == "per" && (frmOperaciones.perEnganche.value == "" || frmOperaciones.perEnganche.value * 1 <= 0)))
  	 	{
  	 		return;
  	 	}
     	if(frmOperaciones.importe.value == "" || frmOperaciones.importe.value * 1 <= 0)
     	{
	     	alert("Ingrese valor del auto");
    	 	frmOperaciones.importe.focus();
     		return;
     	}
     	frmOperaciones.op.value="Eng" + opt;
     	jsSubmit();
  	}
  function jsSubmit()
  {
  	jsQuitaComas();
  	jsHabilita(true);
  	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
  	frmOperaciones.submit();
  }
  
  function jsCalcSaldoInsSeguros(){
	  var segEspecial= 0,	accesorios = 0,	garantiaExt= 0,	localizador= 0,	comisionAp = 0,
		segAuto    = 0,	segVida    = 0,	valorAuto  = 0;
		segEspecial= jsGAMonto(8)*1;	
		
			segAuto    = jsGAMonto(3)*1;
		segVida    = jsGAMonto(2)*1;	
		
		valorAuto  = jsGAMonto(1)*1;
		comisionAp = jsGAMonto(4)*1;
		localizador= jsGAMonto(5)*1;
		garantiaExt= jsGAMonto(6)*1;	
		accesorios = jsGAMonto(7)*1;
		var asistenciaIntegral= jsGAMonto(9)*1;
		var garantiaEstetica = jsGAMonto(10)*1;
		var plusKey= jsGAMonto(11)*1;
		var ceroDeducible= jsGAMonto(12)*1;
		var llantaRin= jsGAMonto(13)*1;
		var asistFuneraria= jsGAMonto(14)*1;
		var carCover= jsGAMonto(15)*1;
		
		var saldoInsoluto = 0.0;
			saldoInsoluto = valorAuto  + comisionAp + localizador+ garantiaExt+ accesorios + 
				asistenciaIntegral+garantiaEstetica +plusKey+ ceroDeducible+
				llantaRin+asistFuneraria+carCover;
		return saldoInsoluto;
  }
  
  function jsGuardar(band){
	   	  
	  	  var tipoSeguroMensaje = "";
		  var mensajeConfirmacion = "";
		  
		  if(document.getElementsByName("isTipoSeguro")[0].checked){
		  	tipoSeguroMensaje = document.getElementsByName("isTipoSeguro")[0].value;
		  }
		  if(document.getElementsByName("isTipoSeguro")[1].checked){
		  	tipoSeguroMensaje = document.getElementsByName("isTipoSeguro")[1].value;
		  }
		  if(document.getElementById('apagarAnualNivelado').value == "ACTIVO"){
			  /*
			  validaTarifaNiveladaPoliza();
			  */
			  if(document.getElementsByName("isTipoSeguro")[2].checked){
			  	tipoSeguroMensaje = document.getElementsByName("isTipoSeguro")[2].value;
			 }
		  }
		  mensajeConfirmacion  = "Esta seguro de guardar cotizacion con el tipo de seguro: ";
		  
		  if(!confirm(mensajeConfirmacion+tipoSeguroMensaje+" ? ")){
			return;
 		  }
		  
		  
		  if(document.getElementById("vendedor").value == ""){
			   		alert("favor de capturar vendedor");
					return;
		  } 

		  if(document.getElementById('apagarAnualNivelado').value == "ACTIVO"){
			   	 if(document.getElementsByName("isTipoSeguro")[2].checked){
			   		if(document.getElementById('empleadoCibancoActivo').value == true){
			   			alert("No se otorga Anual Nivelado a empleado CiBanco...");
						return;
					 }
				 }
			   	 
			   	 if(document.getElementsByName("isTipoSeguro")[2].checked){
			   		if(document.getElementsByName("monto")[7].value != '$0.00' ){
			   			alert("No se otorga Anual Nivelado a seguro externo...");
						return;
					 }
			     }
			   	 
			   	 if(document.getElementsByName("isTipoSeguro")[2].checked){
				   		if(document.getElementById("seguroGratis").checked == true ){
				   			alert("No se otorga Anual Nivelado a seguro gratis...");
							return;
						 }
				 }
			   	 
			   	 if(document.getElementsByName("isTipoSeguro")[2].checked){
				   		if(document.getElementById("montoSubsecuentes").value == "" || 
				   				document.getElementById("montoSubsecuentes").value == "0.0" || 
				   					document.getElementById("montoSubsecuentes").value == 0.0 ){
				   			alert("Debes cotizar y guardar el monto del seguro interno...");
							return;
						 }
				 }
			   	 
		  }
		   
	  
	var montoSeguroVehiculo = new String;
	var montoSeguroExterno  = new String;
	
	montoSeguroVehiculo = document.getElementsByName("monto")[2].value;
	montoSeguroExterno =  document.getElementsByName("monto")[7].value;
	
	if(document.getElementById("seguroGratis").checked == true ){
		if(montoSeguroVehiculo.substring(0,1) == '$'){
			montoSeguroVehiculo = montoSeguroVehiculo.substring(1);
			if(parseFloat(montoSeguroVehiculo) > 0){
				alert("No se puede tener seleccionado seguro gratis y tener monto en seguro de auto. ");
				return;	
			}
		}
	}
	
	if(document.getElementById("seguroGratis").checked == true ){
		if(montoSeguroExterno.substring(0,1) == '$'){
			montoSeguroExterno = montoSeguroExterno.substring(1);
			if(parseFloat(montoSeguroExterno) > 0){
				alert("No se puede tener seleccionado seguro gratis y tener monto en seguro externo. ");
				return;	
			}
		}
	}
	
	  var segEspecial= 0;
	  if(document.getElementsByName("monto")[7].value != '$0.00' && document.getElementsByName("proveedor")[1].value == ""){
		alert("Selecciona el Seguro Externo");
	  	return;	
	  }
	  
	  jsQuitaComas();
	  
		//Validaciones para seguro de vida en pfisicas
		var tipoPersona = document.getElementById("tipoPersona").value *1;	
		if(tipoPersona ==1){
			var montoSV = 0;
			if(jsGAMonto(2)!='')
				montoSV = jsGAMonto(2) *1;
			
// 			if(montoSV==0){
// 				alert('En personas fisicas debe seleccionar seguro de vida');
// 				return;
// 			}
				
		}
	  segEspecial= jsGAMonto(8)*1;
	  // && segEspecial == 0
	  
	  //SE OMITE LA VALIDACION PORQUE APLICABA PARA LORANT, MURGUIA NO LO UTILIZA
// 	  if(document.getElementById('tconf').value != ""){
// 		var SaldoInsInicial = document.getElementById('tconf').value *1;
// 		var saldoIns = jsCalcSaldoInsSeguros();
		
//   	 if(saldoIns != SaldoInsInicial ){
// //			alert("Cambiaron datos,"+SaldoInsInicial+" debe cotizar seguros" + saldoIns);
// 			alert("Cambiaron datos,"+SaldoInsInicial+" debe cotizar seguros");
// 			jsPonComasForm();
// 		  	return;			  
// 		}
// 	  }
	  jsPonComasForm();
      
	if(document.getElementsByName("facturado")[2].checked){
		alert("Elegir si desea o no recibir la facturacion");
	}else{
			var iva = document.getElementById('iva').value;
			var idProsOper = document.getElementById('idProsOper').value;
			
			apertura.comparaIva(iva,idProsOper,
			function(dwrs){
				if(dwrs){
			
					if(document.getElementsByName("facturado")[0].checked){
						apertura.tieneCorreo(document.getElementById("idProsOper").value,document.getElementById("idPersona").value, document.getElementById("tipoPersona").value,
						function(dwrs){
							if(dwrs){ 
								//VALIDACION DE SEGURO GRATIS respecto a validaion de monto cero en seguro y vida
								
								if(document.getElementById("seguroGratis").checked == false){
									if(jsHasInsura() == false)
									{
										alert("Cotizar seguros");
										return;
									}
								}	
									var vMonto = new String;
									vMonto = document.getElementsByName("monto")[7].value;
									if(vMonto.substring(0,1) == '$')
										vMonto=vMonto.substring(1);
																		
									if(document.getElementById("seguroGratis").checked == false){
										if(document.getElementsByName("proveedor")[1].value !="" && parseFloat(vMonto) <= 0)
										{
											alert('El monto del seguro no puede ser 0.00');
											return;
									    }
								    }
								    if ((frmOperaciones.domiciliado != undefined  && frmOperaciones.domiciliado[0].checked )) 
									{
										if (frmOperaciones.tipoCuenta.value == '3' &&
											!jsValidarRequeridos("bancos,tipoCuenta,txtCuenta1,txtCuenta2,txtCuenta3,txtCuenta4,txtCuenta5,txtCuenta6,txtCuenta7,txtCuenta8,txtCuenta9,txtCuenta10,txtCuenta11," +
											"txtCuenta12,txtCuenta13,txtCuenta14,txtCuenta15,txtCuenta16,txtCuenta17,txtCuenta18,txtNombreCuenta", frmOperaciones)) 
										{
											return;
										} else if (frmOperaciones.tipoCuenta.value == '2' && 
											!jsValidarRequeridos("bancos,tipoCuenta,txtCuenta1,txtCuenta2,txtCuenta3,txtCuenta4,txtCuenta5,txtCuenta6,txtCuenta7,txtCuenta8,txtCuenta9,txtCuenta10,txtCuenta11," +
								         	"txtCuenta12,txtCuenta13,txtCuenta14,txtCuenta15,txtCuenta16,txtNombreCuenta", document.frmOperaciones)) 
										{
								         	return;
										} else if (!jsValidarRequeridos("bancos,tipoCuenta", frmOperaciones)) {
											return;
										}
									}
								    
								    jsQuitaComas();
								    
								    if(frmOperaciones.totalFinanciar.value == "" || frmOperaciones.totalFinanciar.value * 1 <= 0)
								    {
										jsPonComasForm();
								     	alert("verificar los datos para financiar");
								     	return;
									}
									frmOperaciones.op.value=band;
									jsSubmit();
									
							}else{
								alert("Ingrese un correo electronico si se desea recibir facturacion...");
							}
						}
						);
					}else{
						
						if(document.getElementById("seguroGratis").checked == false){
							if(jsHasInsura() == false)
							{
								alert("Cotizar seguros");
								return;
							}
						}
						var vMonto = new String;
						vMonto = document.getElementsByName("monto")[7].value;
						if(vMonto.substring(0,1) == '$')
							vMonto=vMonto.substring(1);
						if(document.getElementById("seguroGratis").checked == false){
							if(document.getElementsByName("proveedor")[1].value !="" && parseFloat(vMonto) <= 0)
							{
								alert('El monto del seguro no puede ser 0.00');
								return;
						    }
					    }
					    if ((frmOperaciones.domiciliado != undefined  && frmOperaciones.domiciliado[0].checked )) 
						{
							if (frmOperaciones.tipoCuenta.value == '3' &&
								!jsValidarRequeridos("bancos,tipoCuenta,txtCuenta1,txtCuenta2,txtCuenta3,txtCuenta4,txtCuenta5,txtCuenta6,txtCuenta7,txtCuenta8,txtCuenta9,txtCuenta10,txtCuenta11," +
								"txtCuenta12,txtCuenta13,txtCuenta14,txtCuenta15,txtCuenta16,txtCuenta17,txtCuenta18,txtNombreCuenta", frmOperaciones)) 
							{
								return;
							} else if (frmOperaciones.tipoCuenta.value == '2' && 
								!jsValidarRequeridos("bancos,tipoCuenta,txtCuenta1,txtCuenta2,txtCuenta3,txtCuenta4,txtCuenta5,txtCuenta6,txtCuenta7,txtCuenta8,txtCuenta9,txtCuenta10,txtCuenta11," +
					         	"txtCuenta12,txtCuenta13,txtCuenta14,txtCuenta15,txtCuenta16,txtNombreCuenta", document.frmOperaciones)) 
							{
					         	return;
							} else if (!jsValidarRequeridos("bancos,tipoCuenta", frmOperaciones)) {
								return;
							}
						}
					    
					    jsQuitaComas();
					    
					    
					    if(frmOperaciones.totalFinanciar.value == "" || frmOperaciones.totalFinanciar.value * 1 <= 0)
					    {
							jsPonComasForm();
					     	alert("Verificar los datos para financiar");
					     	return;
						}
						
						frmOperaciones.op.value=band;
						
						jsSubmit();
						
					}
				}else{
					alert("Guardar nuevamente el vehiculo y la cotizacion para homologar IVA ");
					frmOperaciones.tarifas.value = "";
					frmOperaciones.importe.value = "";
				}
			  }
			);
			
			
			
			
			
	}
	
}

function jsValidacion(){
	apertura.tieneCorreo(document.getElementById("idProsOper").value,document.getElementById("idPersona").value, document.getElementById("tipoPersona").value,
		function(dwrs){
			if(dwrs){ 
				jsCorreo();
				
			}else{
				jsCorreo();
				
			}
		}
	);
	
	
}

function jsExentoIVA(){

 	var listaIVA = document.getElementById("iva");
 	var sinIvaE=new Option('EXENTO',5);
 	var sinIvaC=new Option('0.16',3);
 	var sinIvaN=new Option('0.11',4);
 	
	if (document.getElementById("exento").value == '1'){
	
		emptySelect("iva");
		listaIVA.options.add(sinIvaE);
		listaIVA.selectedIndex=0;
	}

}

function jsExentoIVAMoral(opcionIVA){
 	var listaIVA = document.getElementById("iva");
 	var sinIvaE=new Option('EXENTO',5);
 	var sinIvaC=new Option('0.16',3);
 	var sinIvaN=new Option('0.11',4);
	if (opcionIVA == 'S'){
		emptySelect("iva");
		listaIVA.options.add(sinIvaE);
		listaIVA.selectedIndex=0;
	}else{
		emptySelect("iva");
		listaIVA.options.add(sinIvaC);
		listaIVA.options.add(sinIvaN);
	}
}
/**********************
* Vaciar desplegable: recibe el ID del elemento
********/
function emptySelect(objID){
	while($(objID).childNodes[0]){
		$(objID).removeChild($(objID).childNodes[0]);
	}
}
window.name="Operaciones";

function imprimeCotizaSeg(idCotiza){
		surl2 =frmOperaciones.urlCotiza.value;
		surl2 =surl2 + idCotiza+".pdf";
		window.open(surl2,"","menubar=NO,resizable=YES,toolbar=NO,location=NO");
	}

function jsRemoverMontosSeguros(){
 	 if(document.getElementById("seguroGratis").checked == true){
 		document.getElementsByName("monto")[7].value = '$0.00';
 		document.getElementsByName("monto")[2].value = '$0.00';
 	}
	
}


function jsMenuCotizador(){
		var el = document.getElementById('hideEncabezado');
		if(document.getElementById("determinaMenuCotizador").value == "activo"){
			el.style.display="none";
		}else if(document.getElementById("determinaMenuCotizador").value == ""){
			el.style.display="block";
		}

		var el2 = document.getElementById('hideEncabezado2');
		if(document.getElementById("determinaMenuCotizador").value == "activo"){
			el2.style.display="none";
		}else if(document.getElementById("determinaMenuCotizador").value == ""){
			el2.style.display="block";
		}
		
		var el3 = document.getElementById('hideEncabezado3');
		if(document.getElementById("determinaMenuCotizador").value == "activo"){
			el3.style.display="none";
		}else if(document.getElementById("determinaMenuCotizador").value == ""){
			el3.style.display="block";
		}
		
		var el4 = document.getElementById('hideEncabezado4');
		if(document.getElementById("determinaMenuCotizador").value == "activo"){
			el4.style.display="none";
		}else if(document.getElementById("determinaMenuCotizador").value == ""){
			el4.style.display="block";
		}
		
// 		var el5 = document.getElementById('hideEncabezado5');
// 		if(document.getElementById("determinaMenuCotizador").value == "activo"){
// 			el5.style.display="none";
// 		}else if(document.getElementById("determinaMenuCotizador").value == ""){
// 			el5.style.display="block";
// 		}
		
		
}

function jsLeyendaEngancheSubprime(){
	cotiza.obtenerLeyendaSubprime(document.getElementById('idProsOper').value,document.getElementById('tarifas').value,document.getElementById('perEnganche').value, function(data){
	if (data == null){
		return;
	}
	if (data == 'NO_MUESTRA_ALERTA'){
		return;
	}
	if('MUESTRA_ALERTA'){
		alert("Para Plan Subprime el enganche minimo debe ser el 30% por lo que debe tener en cuenta que se presentara como excepcion para su autorizacion por nivel facultado  ");
	}
	
	
   });  

	
}


function validaPlazoAnualidadNivelada(obj){
	
	if(document.getElementsByName("isTipoSeguro")[2].checked == true){
		if(obj.value == 12 || obj.value == 24 || obj.value == 36 || obj.value == 48 || obj.value == 60 || obj.value == 72 ){
		
		}else{
			alert("plazos validos para nivelada 12, 24, 36, 48, 60, 72");
			document.getElementById("meses").value = "";
		}
				
	}
}


function validaPlazoAnualidadSeguroAdelantada(obj){
	if(obj.value == 12 || obj.value == 24 || obj.value == 36 || obj.value == 48 || obj.value == 60 || obj.value == 72 ){
		
	}else{
		if(document.getElementsByName("isTipoSeguro")[1].checked == true){
			if(document.getElementById("comboRenovacionAnticipada").value != ""){
				alert("plazos validos para adelantar anualidades solo multiplos de 12");
				document.getElementById("meses").value = "";
			}
		}
		
	}
}

function validaTarifaNivelada(obj){
	var tarifaAnual;
	var tarifaMultianual;
	var tarifaNivelada;
	
	var elemMultianual = document.getElementById('hideMultianual');
	var elemAnual = document.getElementById('hideAnual');
	var elemNivelado = document.getElementById('hideNivelado');
	
	elemMultianual.style.display="none";
	elemAnual.style.display="none";
	elemNivelado.style.display="none";
	
	apertura.getValidaTaarifaNivelada(obj.value,
		function(data){

		tarifaAnual = data[0];
		tarifaMultianual = data[1];
		tarifaNivelada = data[2];
		
		if(tarifaAnual == 'N' && tarifaMultianual == 'N' && tarifaNivelada == 'N' ){
			elemAnual.style.display="block";
			elemMultianual.style.display="block";
			elemNivelado.style.display="block";
		}
		
		if(tarifaAnual == 'S'){
			elemAnual.style.display="block";
		}
		if(tarifaMultianual == 'S'){
			elemMultianual.style.display="block";
		}
		if(tarifaNivelada == 'S'){
			elemNivelado.style.display="block";
		}
		
	});
}

function validaTarifaNiveladaArranqueCarga(){
	
	var tarifaAnual;
	var tarifaMultianual;
	var tarifaNivelada;
	
	var elemMultianual = document.getElementById('hideMultianual');
	var elemAnual = document.getElementById('hideAnual');
	var elemNivelado = document.getElementById('hideNivelado');
	
	elemMultianual.style.display="none";
	elemAnual.style.display="none";
	elemNivelado.style.display="none";
	
	if(document.getElementById("idProsOper").value == null){
		elemAnual.style.display="block";
		elemMultianual.style.display="block";
		elemNivelado.style.display="block";
		return;
	}
	if(document.getElementById("idProsOper").value == ""){
		elemAnual.style.display="block";
		elemMultianual.style.display="block";
		elemNivelado.style.display="block";
		return;
	}
	apertura.getValidaTaarifaNiveladaSolicitud(document.getElementById("idProsOper").value,
		function(data){

		tarifaAnual = data[0];
		tarifaMultianual = data[1];
		tarifaNivelada = data[2];
		
		if(tarifaAnual == 'N' && tarifaMultianual == 'N' && tarifaNivelada == 'N' ){
			elemAnual.style.display="block";
			elemMultianual.style.display="block";
			elemNivelado.style.display="block";
		}
		
		if(tarifaAnual == 'S'){
			elemAnual.style.display="block";
		}
		if(tarifaMultianual == 'S'){
			elemMultianual.style.display="block";
		}
		if(tarifaNivelada == 'S'){
			elemNivelado.style.display="block";
		}
		
	});
}

function mandarCerosSeguros(){
	
	var elem = document.getElementById('dvAseguradoras');	
	elem.style.display="none";
	
	document.getElementsByName("monto")[2].value = '$0.00';
	document.getElementsByName("monto")[7].value = '$0.00';	
}

</script>
	</head>
	<body onload="jsLoad();iniciaMascara();jsMenuCotizador();validaTarifaNiveladaArranqueCarga();" onKeyDown="javascript:jsVerificarF5()">
		<botonTag:maskCobran />
		<div id="divBody">
		<html:form method="POST" action="/Cotizador">
			
		<table align="center" width="95%">
				
					<tr class="pestana" align="center">
						<td width="100%">
							<table width="100%">
								<tr>
									<td colspan="4" align="center" class="TitPrinc">
										Apertura
									</td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
					<td>
					<div id="hideEncabezado" style="display:block;">
					<table>
					<tr>
						<td><%@include file="../menu.jsp"%></td>
					</tr>
					</table>
					</div>
					</td>
					</tr>
	
					<!--------- TODA EL ARMADO DEL JSP ESTA EN UN TR --------------------------------------------------------->
					<tr>
						<td width="100%">
						
							<table width="95%" border="0" align="center" cellpadding="0" cellspacing="0">
								
								
								<tr>
									<td>
										<table width="90%" border="0" cellpadding="0" cellspacing="0">
											<logic:messagesPresent>
												<html:messages id="error">
													<tr>
														<td style="font-size:20px; color:red; font-weight:bold; text-align:center;">
															<bean:write name="error" />
														</td>
													</tr>
												</html:messages>
											</logic:messagesPresent>
											<html:messages id="msg" message="true">
													<tr class="Estilo3">
													<td>
														<bean:write name="msg" />
													</td>
												</tr>
											</html:messages>
										</table>
									</td>
								</tr>
								
								
								<tr>
									<td>
										<table width="95%" border="0" cellpadding="0" cellspacing="0" align="center">
											<tr>
												<td colspan="3">
												<div id="hideEncabezado2" style="display:block;">
													<table width="100%" border="0" cellpadding="0"
														cellspacing="0">
														<tr>
															<td width="9%" valign="middle" class="datos">
																<logic:equal name="frmOperaciones" property="tipoPersona" value="1">
																	<table width="100%" border="0">
																		<tr>
																			<td width="9%" valign="middle" class="datos">
																				Domiciliar
																			</td>
																			<td width="10%" valign="middle" onclick="">

																				<table width="100%" border="0">
																					<tr>
																						<td width="30%">
																							SI
																						</td>
																						<td>
																							<html:radio property="domiciliado" title="SI"
																								style="vertical-align:bottom" value="S"
																								onclick="jsDomiciliacion();" />
																						</td>
																					</tr>
																					<tr>
																						<td width="30%">
																							NO
																						</td>
																						<td>
																							<html:radio property="domiciliado" title="NO"
																								style="vertical-align:bottom" value="N"
																								onclick="jsBorraDom();" />
																						</td>
																					</tr>
																				</table>
																			</td>
																		</tr>
																	</table>
																</logic:equal>
															</td>
															<td width="21%" class="datos" colspan="2">
															Tipo de Cta
																<html:select property="tipoCuenta" styleId="tipoCuenta"
																	style="Width:110px;" onchange="jsVerificaTipo();">
																	<html:option key="seleccionar" value=""></html:option>
																	<html:optionsCollection property="listaTipoCta"
																		label="descripcion" value="clave" />
																</html:select>
															</td>
															<td width="5%" class="datos">
																Banco
															</td>
															<td colspan="2">
																<html:select property="bancos" styleId="bancos"
																	style="Width:145px;" onchange="jsIdeBco(this)">
																	<html:option key="seleccionar" value=""></html:option>
																	<html:optionsCollection property="listaBanco"
																		label="descripcion" value="clave" />
																</html:select>
															</td>

															<td width="5%" class="datos">
																Cuenta
															</td>
															<td width="30%">
																<table>
																	<tr>
																		<td bgcolor="#CCCCCC" align="center" height="25"
																			nowrap="nowrap">
																			<html:text property="txtCuenta1"
																				onkeypress="return KeyPressNum(0,0,this)"
																				onkeyup="jsVerificaTecla(1,this.value)"
																				style="Width:7px;" maxlength="1" />
																			<html:text property="txtCuenta2"
																				onkeypress="return KeyPressNum(0,0,this)"
																				onkeyup="jsVerificaTecla(2,this.value)"
																				style="Width:7px;" maxlength="1" />
																			<html:text property="txtCuenta3"
																				onkeypress="return KeyPressNum(0,0,this)"
																				onkeyup="jsVerificaTecla(3,this.value)"
																				style="Width:7px;" maxlength="1" />
																			<html:text property="txtCuenta4"
																				onkeypress="return KeyPressNum(0,0,this)"
																				onkeyup="jsVerificaTecla(4,this.value)"
																				style="Width:7px;" maxlength="1"
																				styleId="txtCuenta4" />
																			<html:text property="txtCuenta5"
																				onkeypress="return KeyPressNum(0,0,this)"
																				onkeyup="jsVerificaTecla(5,this.value)"
																				style="Width:7px;" maxlength="1"
																				styleId="txtCuenta5" />
																			<html:text property="txtCuenta6"
																				onkeypress="return KeyPressNum(0,0,this)"
																				onkeyup="jsVerificaTecla(6,this.value)"
																				style="Width:7px;" maxlength="1"
																				styleId="txtCuenta6" />
																			<html:text property="txtCuenta7"
																				onkeypress="return KeyPressNum(0,0,this)"
																				onkeyup="jsVerificaTecla(7,this.value)"
																				style="Width:7px;" maxlength="1"
																				styleId="txtCuenta7" />
																			<html:text property="txtCuenta8"
																				onkeypress="return KeyPressNum(0,0,this)"
																				onkeyup="jsVerificaTecla(8,this.value)"
																				style="Width:7px;" maxlength="1"
																				styleId="txtCuenta8" />
																			<html:text property="txtCuenta9"
																				onkeypress="return KeyPressNum(0,0,this)"
																				onkeyup="jsVerificaTecla(9,this.value)"
																				style="Width:7px;" maxlength="1"
																				styleId="txtCuenta9" />
																			<html:text property="txtCuenta10"
																				onkeypress="return KeyPressNum(0,0,this)"
																				onkeyup="jsVerificaTecla(10,this.value)"
																				style="Width:7px;" maxlength="1"
																				styleId="txtCuenta10" />
																			<html:text property="txtCuenta11"
																				onkeypress="return KeyPressNum(0,0,this)"
																				onkeyup="jsVerificaTecla(11,this.value)"
																				style="Width:7px;" maxlength="1"
																				styleId="txtCuenta11" />
																			<html:text property="txtCuenta12"
																				onkeypress="return KeyPressNum(0,0,this)"
																				onkeyup="jsVerificaTecla(12,this.value)"
																				style="Width:7px;" maxlength="1"
																				styleId="txtCuenta12" />
																			<html:text property="txtCuenta13"
																				onkeypress="return KeyPressNum(0,0,this)"
																				onkeyup="jsVerificaTecla(13,this.value)"
																				style="Width:7px;" maxlength="1"
																				styleId="txtCuenta13" />
																			<html:text property="txtCuenta14"
																				onkeypress="return KeyPressNum(0,0,this)"
																				onkeyup="jsVerificaTecla(14,this.value)"
																				style="Width:7px;" maxlength="1"
																				styleId="txtCuenta14" />
																			
																				<html:text property="txtCuenta15"
																					onkeypress="return KeyPressNum(0,0,this)"
																					onkeyup="jsVerificaTecla(15,this.value)"
																					style="Width:7px;" maxlength="1"
																					styleId="txtCuenta15" />
																				<html:text property="txtCuenta16"
																					onkeypress="return KeyPressNum(0,0,this)"
																					onkeyup="jsVerificaTecla(16,this.value)"
																					style="Width:7px;" maxlength="1"
																					styleId="txtCuenta16" />
																				<html:text property="txtCuenta17"
																					onkeypress="return KeyPressNum(0,0,this)"
																					onkeyup="jsVerificaTecla(17,this.value)"
																					style="Width:7px;" maxlength="1"
																					styleId="txtCuenta17" />
																				<html:text property="txtCuenta18"
																					onkeypress="return KeyPressNum(0,0,this)"
																					onkeyup="jsVerificaTecla(18,this.value)"
																					style="Width:7px;" maxlength="1"
																					styleId="txtCuenta18" />
																			
																			
																			
																			
																			
																		
																		</td>
																	</tr>
																</table>

															</td>
															
									                        <td width="15%" class="datos"><bean:message key="ConsultaD.nombreCuenta"/></td>
									                        <td width="30%">
									                        	<html:text property="txtNombreCuenta" style="Width:200px;" maxlength="100" styleId="txtNombreCuenta" onkeypress="keyPressStr2(1);" />
									                        </td>
									                        
														</tr>
														
														
														<tr>
															<td class="SubTit" colspan="10">
																Condiciones de Facturación
																<span class="Estilo3"> *</span>
															</td>
														</tr>
														
														
														<tr>
															<td width="9%" valign="middle" class="datos">
																Facturar
															</td>
															<td width="10%" valign="middle" onclick="">
																<table width="100%" border="0">
																	<html:hidden name="frmOperaciones" property="mail"
																		styleId="mail" />
																	<tr>
																		<td width="30%">
																			SI
																		</td>
																		<td>
																			<html:radio property="facturado" styleId="facturado"
																				title="SI" style="vertical-align:bottom" value="S"
																				onclick="jsValidacion()" />
																		</td>
																	</tr>
																	<tr>
																		<td width="30%">
																			NO
																		</td>
																		<td>
																			<html:radio property="facturado" styleId="facturado"
																				title="NO" style="vertical-align:bottom" value="N" />
																		</td>
																		<td>
																			<html:radio property="facturado" styleId="facturado"
																				title="Default"
																				style="vertical-align:bottom;visibility:hidden"
																				value="Nose" />
																		</td>
																	</tr>
																</table>
															</td>
														</tr>
													</table>
													</div>
													<div id="hideEncabezado3" style="display:block;">
													<table width="100%">
														<tr>
															<td class="SubTit">
																Proveedor
																<span class="Estilo3"> *</span>
															</td>
														</tr>
													</table>
													</div>
													<div id="hideEncabezado4" style="display:block;">
													<table width="100%">
														<tr>
															<td class="datos" width="14%">
															RFC
																<html:select property="provRfc" styleId="provRfc"
																	style="Width:120px;" onchange="jsValidaProv(this)">
																	<html:option key="seleccionar" value=""></html:option>
																	<html:optionsCollection property="listaProveedor" label="descripcion" value="clave" />
																</html:select>
															</td>
															<td class="LabelRed">
																   <nested:write name="frmOperaciones" property="numeroCuentaAgencia" />
															</td>
														
															<td class="datos" width="33%">
															Nombre
																<html:select property="nomProv" styleId="nomProv"
																	style="Width:300px;" onchange="jsValidaProv(this)">
																	<html:option key="seleccionar" value=""></html:option>
																	<html:optionsCollection property="listaDesProveedor" label="descripcion" value="clave" />
																</html:select>
															</td>
								
															<td width="8%" class="datos">
																Vendedor
															</td>
															<td width="33%">
																<html:text property="vendedor" styleId="vendedor"
																	maxlength="200" size="50" onkeypress="keyPressStr2(1);" />
															</td>
														</tr>
													</table>
													</div>
													
													
																										
													<table width="100%">
														<tr>
															<td class="SubTit">
																Eleccion de Tipo Poliza
																<span class="Estilo3"> *</span>
															</td>
														</tr>
													</table>
													
													
													<table width="100%">
													<tr>
													<td>
														<table width="100%" border="0" cellpadding="0"
															cellspacing="0">
															<tr>
																<td>
																	<table width="%100" border="0">
																		<tr>
																			<td width="10%">
																				<table width="100%" border="0">
																				
																				<tr>
																				<td>
																				<div id="hideMultianual" style="display:block;" >								
																				<table>
																				<tr>
																				<td class="datos">
																				Poliza Multianual
																				<html:radio property="isTipoSeguro"  title="Poliza por todo el credito" 
																				onclick="validaCambioRadio(this);removerAnualidadesAdelantadas(this);" style="vertical-align:bottom" 
																				value="MULTIANUAL"/>
																				</td>
																				</tr>
																				</table>
																				</div>
																				</td>
																				</tr>
																				
																				<tr>
																				<td>
																				<div id="hideAnual" style="display:block;" >
																				<table>
																				<tr>
																				<td class="datos">
																				Poliza Anual
																				<html:radio property="isTipoSeguro" title="Poliza por un anio" 
																				onclick="validaCambioRadio(this);" style="vertical-align:bottom" 
																				value="ANUAL"/>
																				</td>
																				<td>
																					<html:select property="comboRenovacionAnticipada" styleId="comboRenovacionAnticipada"
																						style="Width:140px;"  onchange="mandarCerosSeguros();"  >
																						<!--
																						<html:option value="">Seleccione</html:option>
																						<html:option value="1">2 Años financiados</html:option>
																						<html:option value="2">3 Años financiados</html:option>
																						<html:option value="3">4 Años financiados</html:option>
																						<html:option value="4">5 Años financiados</html:option>
																						<html:option value="5">6 Años financiados</html:option>
																						 -->
																					</html:select>
																					<span class="Estilo3">*</span>
																				</td>
																				</tr>
																				</table>					
																				</div> 
																				</td>
																				</tr>
																				
																				<tr>
																				<td>
																				<div id="hideNivelado" style="display:block;" >
																				<table>
																				<logic:equal name="frmOperaciones" property="apagarAnualNivelado" value="ACTIVO">								
																				<tr>
																				<td class="datos">
																				Anual Nivelado
																				<html:radio property="isTipoSeguro" title="Poliza fraccionado anuales" 
																				onclick="validaCambioRadio(this);removerAnualidadesAdelantadas(this);" style="vertical-align:bottom" 
																				value="ANUAL_NIVELADO"/>
																				</td>
																				</tr>
																				</logic:equal>
																			    </table>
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
													
													
													
													
													
													<table width="100%">
														<tr>
															<td class="SubTit">
																Condiciones de operación
																<span class="Estilo3"> *</span>
															</td>
														</tr>
													</table>
													
													
													<table width="100%">
														<tr>
															<td width="10%" class="datos">
																Tarifa
															</td>
<!--								del select de tarifa	onchange="jsFindRange();jsChInsura();jsEnga(1);jsPlanes();jsComAper();">-->
															<td width="Width:300px;">
																<html:select property="tarifas" styleId="tarifas"
																	style="Width:300px;"
																	onchange="jsTarifas();validaTarifaNivelada(this);">
																	<html:option key="seleccionar" value=""></html:option>
																	<html:optionsCollection property="listaTarifas"
																		label="descripcion" value="clave" />
																</html:select>
															</td>
															<td width="9%" class="datos">
																Plazo
															</td>
															<td colspan="2" width="15%" nowrap="nowrap">
																<div id="plIni">
																	<bean:write name="frmOperaciones" property="iniPlazo" />
																</div>
																-
<!--								del campo meses			onchange="jsIsRange(this);jsChInsura();jsPlanes();jsComAper();"-->
																<html:text property="meses" styleId="meses"
																	maxlength="2" size="3"
																	onkeypress="return KeyPressNum(0,0,this)"
																	onchange="jsPlazo(this)"
																	onblur="jsComAper();validaPlazoAnualidadNivelada(this);validaPlazoAnualidadSeguroAdelantada(this)"
																	title="Plazo de la Operación" />
																-
																<div id="plFin">
																	<bean:write name="frmOperaciones" property="finPlazo" />
																</div>
															</td>
															<td width="150px" class="datos">
																IVA
															</td>
															<td width="10%">
																<html:select property="iva" styleId="iva" style="Width:60px;">
																	<html:optionsCollection property="listaIva" label="descripcion" value="clave" />
																</html:select>
															</td>
														</tr>
														<tr>
															<td width="10%" class="datos">
																Importe Unidad sin decimales
															</td>
															<td width="17%">
																<html:text property="importe" styleId="importe"
																	size="12" maxlength="11"
																	onchange="jsImporte()"
																	onkeypress="KeyPressNum2(12,2,this);"
																	onfocus="this.value=strQuitaComas(this.value)" />
															</td>
															<td width="10%" class="datos">
																Enganche:
															</td>
															<td width="19%" colspan="2" nowrap="nowrap">
																<html:text property="perEnganche" styleId="perEnganche"
																	maxlength="7" onkeypress="KeyPressNum2(4,2,this);"
																	size="8" onchange="jsEnganche(1)" onblur="jsLeyendaEngancheSubprime();"/>
																% &oacute; $
																<html:text property="impEnganche" size="12"
																	styleId="impEnganche"
																	onkeypress="KeyPressNum2(12,2,this);"
																	onfocus="this.value=strQuitaComas(this.value);"
																	onchange="jsEnganche(2)" />
															</td>

																<td>
																	<a href="#" type="button" class="boton"
																		id="btnModificar" onclick="jsInsuras()">Cotizar </a>
																</td>
																<td></td>
														</tr>
													</table>
													
													
							<div id="hideMulticotizador" style="display:block;">
								<table width="100%">
								
								<tr>
									<td colspan="13"  class="SubTit" >
										Cotización Multiple 
										<span class="Estilo3"> *</span>
									</td>
								</tr>
								
								 <tr>
									<td colspan="6">
										<div id="dvAseguradoras" style="display: none;">
											<table border="0" width="100%">
												<tbody id="idAseguradoras">
												</tbody>
											</table>
								

										</div>								
								</td>
								</tr>
								
								<tr>
								<td class="LabelRed">
								   <nested:write name="frmOperaciones" property="nombreAseguradoraTxt" />
								</td>
								
								</tr>		
								</table>

							</div>
													
	<table width="100%">
				<tr>
					<td colspan="8" class="SubTit">
						Total a Financiar
					</td>
				</tr>
				<tr>
	<td width="60%">
		
		<table id="acsFinan" border="0">
			<tr>
				<td width="28%" class="datos">Concepto</td>
				<td width="17%" class="datos">Monto</td>
				<td width="25%" class="datos">Financiar</td>
				<td width="30%" class="datos">Excluir monto</td>
			</tr>
				   
		<logic:iterate id="accFinan" name="frmOperaciones" property="listAccFinan" type="finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean"
					   indexId="inx">
			
			<logic:equal name="accFinan" property="catTiposPago.idTipoPago" value="4">
				<tr>
					<!-- COLUMNA 1 -->
					<td>
						<html:hidden name="accFinan" property="catAccesoriosFinanciados.descripcion" indexed="true" />
						<html:hidden name="accFinan" property="catAccesoriosFinanciados.calculado" indexed="true" />
						<html:hidden name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" indexed="true" />
						<html:hidden name="accFinan" property="catTiposPago.idTipoPago" indexed="true" />
					</td>
					<!-- COLUMNA 2 -->
					<td>
						<html:hidden name="accFinan" property="monto"  styleId="monto" indexed="true"  />		
					</td>
					
					<!-- COLUMNA 3 -->				
					<td align="center"></td>
					
					<!-- COLUMNA 4 -->
					<td valign="center"></td>
				</tr>
			</logic:equal>
			<logic:notEqual name="accFinan" property="catTiposPago.idTipoPago" value="4">
				<tr>
					<!-- COLUMNA 1 -->
					<td>
						<c:if test="${frmOperaciones.banSeguroVidaIntegrado == false }">
							<bean:write  name="accFinan"  property="catAccesoriosFinanciados.descripcion" />
						</c:if>
						
						<c:if test="${frmOperaciones.banSeguroVidaIntegrado == true && accFinan.catAccesoriosFinanciados.fusionado == null}">
							<bean:write  name="accFinan"  property="catAccesoriosFinanciados.descripcion" />	
						</c:if>
						<c:if test="${frmOperaciones.banSeguroVidaIntegrado == true && accFinan.catAccesoriosFinanciados.fusionado != null}">
							<div id="hideLeyenda" style="display:none;">
	<!-- 							AQUI DESPLEGAR ELEMENTOS DE COLUMNA 3 PARA OTROS ACCESORIOS -->
								&nbsp;PRESENTE
							</div>
						</c:if>
						<html:hidden name="accFinan" property="catTiposPago.idTipoPago" indexed="true" />
						<html:hidden name="accFinan" property="catAccesoriosFinanciados.descripcion" indexed="true" />
						<html:hidden name="accFinan" property="catAccesoriosFinanciados.calculado" indexed="true" />
						<html:hidden name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" indexed="true" />
						<html:hidden name="accFinan" property="catAccesoriosFinanciados.fusionado" indexed="true" />
						
					</td>
					
					<!-- COLUMNA 2 -->
					<td>
						<c:if test="${accFinan.catAccesoriosFinanciados.idAccesorioFinanciado  == 2}">
							<c:if test="${frmOperaciones.banSeguroVidaIntegrado  eq true}">
								<html:hidden name="accFinan" property="monto" styleId="monto" indexed="true" onblur="jsCalMontos();"  />						
								<html:text name="frmOperaciones" property="txtMontoSeguroVidaIntegrado" styleId="txtMontoSeguroVidaIntegrado" indexed="true" size="12"/>
							</c:if>
							
							<c:if test="${frmOperaciones.banSeguroVidaIntegrado == false }">
								<html:hidden name="frmOperaciones" property="txtMontoSeguroVidaIntegrado" styleId="txtMontoSeguroVidaIntegrado" indexed="true"  />
								<c:if test="${accFinan.catAccesoriosFinanciados.calculado == 0 }">	
									<html:text  name="accFinan" property="monto"
												styleId="monto" indexed="true" size="12"
												readonly="false" maxlength="11"
												onkeypress="KeyPressNum2(12,2,this);"
												onfocus="this.value=strQuitaComas(this.value)"
												onchange="jsCalMontos();" />
								</c:if>
								
								<c:if test="${accFinan.catAccesoriosFinanciados.calculado == 1 }">
									<html:text name="accFinan" property="monto" 
												styleId="monto" indexed="true" size="12"
												readonly="true" 
												onblur="jsCalMontos();"  />						
								</c:if>	
							</c:if>							
						</c:if>
						
						<c:if test="${accFinan.catAccesoriosFinanciados.idAccesorioFinanciado  != 2}">
							<c:if test="${frmOperaciones.banSeguroVidaIntegrado == false }">
								<c:if test="${accFinan.catAccesoriosFinanciados.calculado == 0 }">
									<html:text  name="accFinan" property="monto"
												styleId="monto" indexed="true" size="12"
												readonly="false" maxlength="11"
												onkeypress="KeyPressNum2(12,2,this);"
												onfocus="this.value=strQuitaComas(this.value)"
												onchange="jsCalMontos();" />
								</c:if>
								
								<c:if test="${accFinan.catAccesoriosFinanciados.calculado == 1 }">
									<html:text name="accFinan" property="monto" 
												styleId="monto" indexed="true" size="12"
												readonly="true" 
												onblur="jsCalMontos();"  />						
								</c:if>		
							</c:if>
							
							<logic:equal name="frmOperaciones" property="banSeguroVidaIntegrado" value="true" >
								<logic:present name="accFinan" property="catAccesoriosFinanciados.fusionado" >
									<html:hidden  name="accFinan" property="monto" styleId="monto" indexed="true" />		
								</logic:present>
								
								<logic:notPresent name="accFinan" property="catAccesoriosFinanciados.fusionado">
									<logic:equal name="accFinan" property="catAccesoriosFinanciados.calculado" value="0">
										<html:text  name="accFinan" property="monto"
													styleId="monto" indexed="true" size="12"
													readonly="false" maxlength="11"
													onkeypress="KeyPressNum2(12,2,this);"
													onfocus="this.value=strQuitaComas(this.value)"
													onchange="jsCalMontos();" />
									</logic:equal>
									
									<logic:equal name="accFinan" property="catAccesoriosFinanciados.calculado" value="1">
										<html:text name="accFinan" property="monto" 
													styleId="monto" indexed="true" size="12"
													readonly="true" 
													onblur="jsCalMontos();"  />						
									</logic:equal>								
								</logic:notPresent>	
							</logic:equal>
						</c:if>
					</td>
					
					<!-- COLUMNA 3 -->				
					<td align="center">
						<c:if test="${frmOperaciones.banSeguroVidaIntegrado == false }">
							<c:if test="${accFinan.catTiposPago.idTipoPago == 1 }" >
								<!-- TipoPago: FINANCIABLE -->
								<!-- CHECKS PARA SEGURO VIDA Y AUTO --> 
								<html:checkbox name="accFinan" property="finan" styleId="finan" value="S" indexed="true" onclick="jsCalMontos();" />
								<html:hidden name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" indexed="true" />
									SI
							</c:if>
							
							<c:if test="${accFinan.catTiposPago.idTipoPago == 2 }" > <!-- TipoPago: NO FINANCIDO--> 	NO					</c:if>
							<c:if test="${accFinan.catTiposPago.idTipoPago == 3 }" > <!-- TipoPago: SI FINANCIADO-->	SI					</c:if>
							<c:if test="${accFinan.catTiposPago.idTipoPago == 2 ||accFinan.catTiposPago.idTipoPago == 3 ||accFinan.catTiposPago.idTipoPago == 4}" >
								<!-- TipoPago: SUBPLAZO 4, NO SE USA-->
								<html:hidden name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" indexed="true" />
							</c:if>
							<c:if test="${accFinan.catTiposPago.idTipoPago == 5 }" >
								<!-- TipoPago:OPCIONES PROVEEDOR -->
								<html:select name="accFinan" property="proveedor" styleId="proveedor" indexed="true" 
									onchange="jsPgLocProv(this, '${accFinan.catAccesoriosFinanciados.idAccesorioFinanciado}','${accFinan.catAccesoriosFinanciados.calculado}');">
									<html:option key="seleccionar" value=""></html:option>
									<html:optionsCollection name="accFinan" property="proveedores" label="descripcion" value="clave" />
								</html:select>
								<div style="visibility: hidden">
										<html:checkbox name="accFinan" property="finan"	value="S" indexed="true" onchange="jsCalMontos()" />
								</div>	
								<!-- TipoPago:OPCIONES PROVEEDOR -->	
								<!-- Si es seguro especial [PARA QUE EL SEGURO ESPECIAL NUNCA SEA FINANCIADO] -->
								
								<!-- En caso de tener la bandera en cat_parametros de VALIDADOR_COTIZACION_FINANCIADO [S] -->
								<c:if test="${frmOperaciones.validadorFinanciado == 'S' }" >
									<c:if test="${accFinan.catAccesoriosFinanciados.idAccesorioFinanciado == 8 }" >
										<html:checkbox name="accFinan" property="finan" styleId="finan2" value="S" indexed="true" onclick="jsInsuMan(this.checked);jsCalMontos();" />
									</c:if>
								</c:if>
								<!-- En caso de tener la bandera en cat_parametros de VALIDADOR_COTIZACION_FINANCIADO [N] -->
								<c:if test="${frmOperaciones.validadorFinanciado == 'N' }" >
									<div id="hideExterno" style="display:none;">
										<c:if test="${accFinan.catAccesoriosFinanciados.idAccesorioFinanciado == 8 }" >
											<html:checkbox name="accFinan" property="finan" styleId="finan2" value="N" indexed="true" onclick="jsInsuMan(this.checked);jsCalMontos();" />
										</c:if>
									</div>
								</c:if>
								<html:hidden name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" indexed="true" />
							</c:if>
						</c:if>
						<c:if test="${frmOperaciones.banSeguroVidaIntegrado == true && accFinan.catAccesoriosFinanciados.fusionado == null}">
							<c:if test="${accFinan.catTiposPago.idTipoPago == 1 }" >
								<!-- TipoPago: FINANCIABLE -->
								<!-- CHECKS PARA SEGURO VIDA Y AUTO --> 
								<html:checkbox name="accFinan" property="finan" styleId="finan" value="S" indexed="true" onclick="jsCalMontos();" />
								<html:hidden name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" indexed="true" />
									SI
							</c:if>
							<c:if test="${accFinan.catTiposPago.idTipoPago == 2 }" >NO<!-- TipoPago: NO FINANCIDO--></c:if>
							<c:if test="${accFinan.catTiposPago.idTipoPago == 3 }" >SI<!-- TipoPago: SI FINANCIADO--></c:if>
							<c:if test="${accFinan.catTiposPago.idTipoPago == 2 ||accFinan.catTiposPago.idTipoPago == 3 ||accFinan.catTiposPago.idTipoPago == 4}" >
								<!-- TipoPago: SUBPLAZO 4, NO SE USA-->
								<html:hidden name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" indexed="true" />
							</c:if>
							<c:if test="${accFinan.catTiposPago.idTipoPago == 5 }" >
								<!-- TipoPago:OPCIONES PROVEEDOR -->
								<html:select name="accFinan" property="proveedor" styleId="proveedor" indexed="true" 
									onchange="jsPgLocProv(this, '${accFinan.catAccesoriosFinanciados.idAccesorioFinanciado}','${accFinan.catAccesoriosFinanciados.calculado}');">
									<html:option key="seleccionar" value=""></html:option>
									<html:optionsCollection name="accFinan" property="proveedores" label="descripcion" value="clave" />
								</html:select>
								<div style="visibility: hidden">
										<html:checkbox name="accFinan" property="finan"	value="S" indexed="true" onchange="jsCalMontos()" />
								</div>	
								<!-- TipoPago:OPCIONES PROVEEDOR -->	
								<!-- Si es seguro especial [PARA QUE EL SEGURO ESPECIAL NUNCA SEA FINANCIADO] -->
								<!-- En caso de tener la bandera en cat_parametros de VALIDADOR_COTIZACION_FINANCIADO [S] -->
								<c:if test="${frmOperaciones.validadorFinanciado == 'S' }" >
									<c:if test="${accFinan.catAccesoriosFinanciados.idAccesorioFinanciado == 8 }" >
										<html:checkbox name="accFinan" property="finan" styleId="finan2" value="S" indexed="true" onclick="jsInsuMan(this.checked);jsCalMontos();" />
									</c:if>
								</c:if>
								<!-- En caso de tener la bandera en cat_parametros de VALIDADOR_COTIZACION_FINANCIADO [N] -->
								<c:if test="${frmOperaciones.validadorFinanciado == 'N' }" >
									<div id="hideExterno" style="display:none;">
										<c:if test="${accFinan.catAccesoriosFinanciados.idAccesorioFinanciado == 8 }" >
											<html:checkbox name="accFinan" property="finan" styleId="finan2" value="N" indexed="true" onclick="jsInsuMan(this.checked);jsCalMontos();" />
										</c:if>
									</div>
								</c:if>
								<html:hidden name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" indexed="true" />
							</c:if>
<%-- 					</logic:equal> --%>
					</c:if>
					<c:if test="${frmOperaciones.banSeguroVidaIntegrado == true && accFinan.catAccesoriosFinanciados.fusionado != null}">
						<div id="hideLeyenda" style="display:none;">
<!-- 							AQUI DESPLEGAR ELEMENTOS DE COLUMNA 3 PARA OTROS ACCESORIOS -->
							&nbsp;PRESENTE
						</div>
					</c:if>
				</td>
					
					<!-- COLUMNA 4 -->
					<td >
						<c:if test="${frmOperaciones.banSeguroVidaIntegrado == false }">
							<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
											value="9" >
						 		&nbsp;<botonTag:imageLink img="trash.gif" action="ASISTENCIA INTEGRAL" id="EXCLUIR BENEFICIA" call="JavaScript:jsExcluyeBenef();" 
										key="btnExcluyeBenefCE"  />	
							</logic:equal>
							<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
											value="10" >
						 		<a href="JavaScript:jsExcluyeGarantiaEstetica();"> 
						 			&nbsp;<IMG alt="Asigna / desasigna monto" width="23px" align="middle" border="0"
									src="<%=request.getContextPath()%>/images/trash.gif">
								</a>GARANTIA ESTETICA
							</logic:equal>
							<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
											value="11" >
						 		<botonTag:imageLink img="trash.gif" action="PLUS KEY" id="PLUS KEY" call="JavaScript:jsAgregarPlusKey();" 
																								key="btnExcluyeKey"  />	
							</logic:equal>
							<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
														value="12" >
									 		<a href="JavaScript:jsAgregarCeroDeducible();"> 
									 			&nbsp;<IMG alt="Asigna / desasigna monto" width="23px" align="middle" border="0"
												src="<%=request.getContextPath()%>/images/trash.gif">
											</a>CERO DEDUCIBLE
										</logic:equal>
							<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
									value="13" >
								<botonTag:imageLink img="trash.gif" action="LLANTA Y RIN" id="LLANTAYRIN" call="JavaScript:jsAgregarMontoLlanta(true);" 
									key="btnExluyeLlanta"  />	
							</logic:equal>	
							<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" value="14" >
								<botonTag:imageLink img="trash.gif" action="ASIST FUNERARIA" id="ASISTFUNERARIA" call="JavaScript:jsAgregarMontoFunerario(true);" 
									key="btnExluyeFunerario"  />	
							</logic:equal>	
							<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" value="15" >
						 		<a href="JavaScript:jsAgregarCarCover();"> 
						 			&nbsp;<IMG alt="Asigna / desasigna monto" width="23px" align="middle" border="0"
									src="<%=request.getContextPath()%>/images/trash.gif">
								</a>CAR COVER
							</logic:equal>	
					</c:if>
					<c:if test="${frmOperaciones.banSeguroVidaIntegrado == true && accFinan.catAccesoriosFinanciados.fusionado == null}">
						<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
											value="9" >
						 		&nbsp;<botonTag:imageLink img="trash.gif" action="ASISTENCIA INTEGRAL" id="EXCLUIR BENEFICIA" call="JavaScript:jsExcluyeBenef();" 
										key="btnExcluyeBenefCE"  />	
							</logic:equal>
							<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
											value="10" >
						 		<a href="JavaScript:jsExcluyeGarantiaEstetica();"> 
						 			&nbsp;<IMG alt="Asigna / desasigna monto" width="23px" align="middle" border="0"
									src="<%=request.getContextPath()%>/images/trash.gif">
								</a>GARANTIA ESTETICA
							</logic:equal>
							<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
											value="11" >
						 		<botonTag:imageLink img="trash.gif" action="PLUS KEY" id="PLUS KEY" call="JavaScript:jsAgregarPlusKey();" 
																								key="btnExcluyeKey"  />	
							</logic:equal>
							<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
														value="12" >
									 		<a href="JavaScript:jsAgregarCeroDeducible();"> 
									 			&nbsp;<IMG alt="Asigna / desasigna monto" width="23px" align="middle" border="0"
												src="<%=request.getContextPath()%>/images/trash.gif">
											</a>CERO DEDUCIBLE
										</logic:equal>
							<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
									value="13" >
								<botonTag:imageLink img="trash.gif" action="LLANTA Y RIN" id="LLANTAYRIN" call="JavaScript:jsAgregarMontoLlanta(true);" 
									key="btnExluyeLlanta"  />	
							</logic:equal>	
							<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" value="14" >
								<botonTag:imageLink img="trash.gif" action="ASIST FUNERARIA" id="ASISTFUNERARIA" call="JavaScript:jsAgregarMontoFunerario(true);" 
									key="btnExluyeFunerario"  />	
							</logic:equal>	
							<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" value="15" >
						 		<a href="JavaScript:jsAgregarCarCover();"> 
						 			&nbsp;<IMG alt="Asigna / desasigna monto" width="23px" align="middle" border="0"
									src="<%=request.getContextPath()%>/images/trash.gif">
								</a>CAR COVER
							</logic:equal>	
					</c:if>
					<c:if test="${frmOperaciones.banSeguroVidaIntegrado == true && accFinan.catAccesoriosFinanciados.fusionado != null}">
						<div id="hideLeyenda" style="display:none;">
<!-- 							AQUI DESPLEGAR ELEMENTOS DE COLUMNA 3 PARA OTROS ACCESORIOS -->
							&nbsp;PRESENTE
						</div>
					</c:if>
					</td>
				</tr>
			</logic:notEqual>
		</logic:iterate>
				<tr>
					<td colspan="4">
		<logic:iterate id="accFinan2" name="frmOperaciones" property="listAccFinan" type="finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean"
					   indexId="inx">
			<logic:equal name="accFinan2" property="catAccesoriosFinanciados.idAccesorioFinanciado" value="9" >
				<logic:notEqual name="accFinan2" property="catTiposPago.idTipoPago" value="4">
					<div id="dvAsistencia" style="display: block;">
						<table  border ="0" width="100%">
							<tr>
								<td width="28%" class="datos">&nbsp;</td>
								<td width="17%" class="datos">&nbsp;</td>
								<td width="25%" class="datos">&nbsp;</td>
								<td width="30%" class="datos"> &nbsp;</td>
							</tr>
							<tr>
							<td>
						    	Asistencia Integral (Mensual)
						    </td>			
							<td>
								<html:text size="12" property="montoBeneficiaMensual"
										styleId="montoBeneficiaMensual" readonly="true" />
							</td>
							<td> &nbsp;</td>
							<td></td>
							</tr>
						</table>	
					</div>
				</logic:notEqual>
				<logic:equal name="accFinan2" property="catTiposPago.idTipoPago" value="4">
					<div id="dvAsistencia" style="display: none;">
						<table border ="0">
							<tr>
								<td width="28%" class="datos">&nbsp;</td>
								<td width="17%" class="datos">&nbsp;</td>
								<td width="25%" class="datos">&nbsp;</td>
								<td width="30%" class="datos"> &nbsp;</td>
							</tr>
							<tr>
							<td>
						    	Asistencia Integral (Mensual)
						    </td>			
							<td>
								<html:text size="12" property="montoBeneficiaMensual"
										styleId="montoBeneficiaMensual" readonly="true" />
							</td>
							<td> &nbsp;</td>
							<td></td>
							</tr>
						</table>	
					</div> 
				</logic:equal>
			</logic:equal>
		</logic:iterate>
					</td>
				</tr>	
				<tr>
					<td>
				    	Seguro Gratis:
				    </td>			
					<td>
						<html:checkbox name="frmOperaciones" property="seguroGratis" styleId="seguroGratis" onclick="jsRemoverMontosSeguros();jsInsuMan(this.checked);jsCalMontos();" />
					</td>
					</tr>
		</table>
	</td>

	<td width="40%">
		<table>
			<tr>
				<td align="center"></td>
				<td class="datos">
					Pago en Efectivo de Seguro:
				</td>
				<td>
					<html:text size="12" property="pagoInicialSeguro"
					styleId="pagoInicialSeguro" readonly="true"/>
			</td>
		</tr>
		<tr>
			<td align="center"></td>
			<td class="datos">
				Pago Inicial
			</td>
			<td>
				<html:text size="12" property="pagoInicial"
					styleId="pagoInicial" readonly="true" />
			</td>
		</tr>
		<tr>
			<td></td>
			<td class="datos">
				Total a Financiar
			</td>
			<td>
				<html:text size="12" property="totalFinanciar"
					styleId="totalFinanciar" readonly="true" />
			</td>
		</tr>
		<tr>
			<td></td>
			<td class="datos">
				Mensualidad
			</td>
			<td>
				<html:text size="12" property="mensualidad"
					styleId="mensualidad" readonly="true" />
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
													<div id="variante" >
													</div>
												</td>
										</table>
									</td>
								</tr>
								
								<tr>
									<td>
										<table width="95%" height="54">
											<tr>
												<td width="84%" class="Estilo3" align="center">
												 <div align="center" id="div_extra" style="display:none;">
												 <label id="lblExtraordinarios"></label>
												 </div> 
												</td>
											</tr>
											<tr>
											
												<td width="8%" align="right">
														    <a href="javaScript:jsPrint()">
		     													 <img src="<%=request.getContextPath()%>/media/images/acrobat.png" width="28" height="28" border="0">
		     													 PDF
           													</a>
												</td>
										
												<td width="8%" align="center">
													<a href="javaScript:jsGuardar('AltaSal')">
															<img src="<%=request.getContextPath()%>/images/move.png" width="24" height="24" border="0">
															GUARDAR Y SALIR
													</a>
														
												</td>
												
												<td width="8%" align="center">
													<a href="javaScript:jsGuardar('Alta')">
															<img src="<%=request.getContextPath()%>/images/save.png" width="24" height="24" border="0">
															GUARDAR DATOS
														 </a>
												</td>
												
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
					
				</table>

				<div id="panel" style="visibility: hidden">
				</div>
				

			<html:hidden name="frmOperaciones" property="op" 		  styleId="op" />
			<html:hidden name="frmOperaciones" property="focus" 	  styleId="focus"/>
			<html:hidden name="frmOperaciones" property="textra" 	  styleId="textra"/>
			<html:hidden name="frmOperaciones" property="tconf" 	  styleId="tconf"/>
			<html:hidden name="frmOperaciones" property="idProsOper"  styleId="idProsOper" />
			<html:hidden name="frmOperaciones" property="idPersona"   styleId="idPersona" />
			<html:hidden name="frmOperaciones" property="tipoPersona" styleId="tipoPersona" />
			<html:hidden name="frmOperaciones" property="mail"        styleId="mail" />
			<html:hidden name="frmOperaciones" property="txtUsado"    styleId="txtUsado" />
			<html:hidden name="frmOperaciones" property="modelo"      styleId="modelo" />
			<html:hidden name="frmOperaciones" property="idCotizacionMultiple" styleId="idCotizacionMultiple" />
			<html:hidden name="frmOperaciones" property="nombreAseguradora" styleId="nombreAseguradora" />
			<html:hidden name="frmOperaciones" property="aseguradoraID" styleId="aseguradoraID" />
			<html:hidden name="frmOperaciones" property="nombrePaquete" styleId="nombrePaquete" />
			<html:hidden name="frmOperaciones" property="urlCotiza"   styleId="urlCotiza"/>
			<html:hidden name="frmOperaciones" property="idTipoBroker"   styleId="idTipoBroker"/>
			<html:hidden name="frmOperaciones" property="idCotizacionReserva"   styleId="idCotizacionReserva"/>
			<html:hidden name="frmOperaciones" property="codigoCuentaValidador"   styleId="codigoCuentaValidador"/>
			<html:hidden name="frmOperaciones" property="derechoPoliza"   styleId="derechoPoliza"/>
			<html:hidden name="frmOperaciones" property="primaNeta"   styleId="primaNeta"/>
			<html:hidden name="frmOperaciones" property="ivaPrimaNeta"   styleId="ivaPrimaNeta"/>
			<html:hidden name="frmOperaciones" property="montoSeguroVida"   styleId="montoSeguroVida"/>
			<html:hidden name="frmOperaciones" property="determinaMenuCotizador"   styleId="determinaMenuCotizador"/>
			<html:hidden name="frmOperaciones" property="habilita" styleId="habilita"/>
			<html:hidden name="frmOperaciones" property="apagarAnualNivelado" styleId="apagarAnualNivelado"/>
			<html:hidden name="frmOperaciones" property="isTipoSeguro" styleId="isTipoSeguro"/>
			<html:hidden name="frmOperaciones" property="detenerPorDigitoVerificador" styleId="detenerPorDigitoVerificador" />
			<html:hidden name="frmOperaciones" property="montoSubsecuentes" styleId="montoSubsecuentes" />
			<html:hidden name="frmOperaciones" property="montoLlantaRin" styleId="montoLlantaRin" />
			<html:hidden name="frmOperaciones" property="derechoPolizaSubsecuentes" styleId="derechoPolizaSubsecuentes" />
			<html:hidden name="frmOperaciones" property="ivaPolizaSubsecuentes" styleId="ivaPolizaSubsecuentes" />
			<html:hidden name="frmOperaciones" property="primaNetaPolizaSubsecuentes" styleId="primaNetaPolizaSubsecuentes" />
			<html:hidden name="frmOperaciones" property="importeSeguroExterno" styleId="importeSeguroExterno" />
			<html:hidden name="frmOperaciones" property="seguroExternoContado" styleId="seguroExternoContado" />
			<html:hidden name="frmOperaciones" property="seguroContado" styleId="seguroContado" />
			<html:hidden name="frmOperaciones" property="importeSeguroVida" styleId="importeSeguroVida" />
			<html:hidden name="frmOperaciones" property="importeSeguroAuto" styleId="importeSeguroAuto" />
			<html:hidden name="frmOperaciones" property="empleadoCibancoActivo" styleId="empleadoCibancoActivo" />
			<html:hidden name="frmOperaciones" property="banSeguroVidaIntegrado" styleId="banSeguroVidaIntegrado" />
			<html:hidden name="frmOperaciones" property="txtMontoAsistFuneraria" styleId="txtMontoAsistFuneraria" />
			<html:hidden name="frmOperaciones" property="plazoSegMaxVida" styleId="plazoSegMaxVida" />
			<html:hidden name="frmOperaciones" property="excepcionEdadVida" styleId="excepcionEdadVida" />
			
			</html:form>
		</div>
	</body>
</html>