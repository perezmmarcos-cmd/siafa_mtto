<%@ page language="java" import="finanmadrid.comun.dominio.Mensajes"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
	response.setHeader("Cache-Control", "no-cache");
	response.setHeader("Cache-Control", "no-store");
	response.setHeader("Pragma", "no-cache");
	response.setDateHeader("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<meta http-equiv="Content-Type"
			content="text/html; charset=iso-8859-1">
		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css"
			rel="stylesheet" type="text/css">
		<script language="javascript"
			src="<%=request.getContextPath()%>/scripts/util.js">
</script>
		<script language="javascript"
			src="<%=request.getContextPath()%>/scripts/simula.js">
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'>
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/interface/vehiculos.js'>
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/interface/calculos.js'>
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/interface/cotiza.js'>
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'>
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/engine.js'>
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/util.js'>
</script>
		<link rel="stylesheet" href="https://code.jquery.com/ui/1.14.1/themes/base/jquery-ui.css">
<!-- 	<link rel="stylesheet" href="/resources/demos/style.css"> -->
<!-- 	<script src="https://code.jquery.com/jquery-3.7.1.js"></script> -->
<!-- 	<script src="https://code.jquery.com/ui/1.14.1/jquery-ui.js"></script> -->
 	<script src="<%=request.getContextPath()%>/scripts/jquery-3.7.1.js"></script>
	<script src="<%=request.getContextPath()%>/scripts/jquery-ui.js"></script>
		  
 	 <script>
		  $(function () {
				$.datepicker.setDefaults($.datepicker.regional["es"]);
				$("#datepicker").datepicker({
				firstDay: 1,
				//yearRange: "1900:2025",
				yearRange: "c-100:c+10",
				dateFormat: 'dd/mm/yy',
				changeYear: true,
				onSelect: function (date) {
					jsRevisarEdad(date)
					}
				});
				});
		  </script>
		  
<script>

	function jsRevisarEdad(date){//dd/MM/yyyy
// 		alert(date);
	
		cobranza.getEdad(date,function(result){
			var edad = result*1;
			if(edad < 18){	
					alert(" El Solicitante debe ser mayor de edad");
					$(datepicker).val('');
				}else {
					cotiza.consultarMontoSeguroVida(result, function(respuesta){
						document.getElementById('plazoSegMaxVida').value=respuesta[0];
						document.getElementById('montoSeguroVida').value=respuesta[1];
						jsResetInsura();
						
						if("0"==respuesta[0]) {
							document.getElementById('excepcionEdadVida').value=false;
						}else if("99"==respuesta[0]) {
							document.getElementById('excepcionEdadVida').value=false;
						}else {
							document.getElementById('excepcionEdadVida').value=true;
						}
					});
					$(meses).val('');
				}	
		});
	}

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
function jsResetTablaSegs(){
	dwr.util.removeAllRows('idAseguradoras');

	var elem = document.getElementById('dvAseguradoras');
					
	elem.style.display="none";
}
function jsVerificarF5() {
	var tecla = window.event.keyCode;
	if (tecla == 116) {
		event.keyCode = 0;
		event.returnValue = false;
	}
}

function obtenerFNAcimiento(){
	var nav= validarNavegador();
	if ( nav=='IE') {
		return 	frmSimulaCotiza.txtFechaNacimiento.value;
	}else {
		return $(datepicker).val();
	}
}

function setFNAcimiento(fecha){
	var nav= validarNavegador();
	if ( nav=='IE') {
		frmSimulaCotiza.txtFechaNacimiento.value=fecha;
	}else {
		$(datepicker).val(fecha);
	}
}
function jsDeshabilita() {
	
	var fNacimiento= obtenerFNAcimiento();
	
	var tpPersona = jsTPerson();
	if(tpPersona==2 && fNacimiento != ''  ) {
		alert("Persona moral no necesita fecha de nacimiento")
		fNacimiento ='';
		return;
	} else {
		jsResetInsura();
		return false;
	}
}
function borraValorEnganche() {
	frmSimulaCotiza.perEnganche.value = 0.00;
	frmSimulaCotiza.impEnganche.value = 0.00;
	frmSimulaCotiza.meses.value = "";
}

function jsResetInsura() {
	jsQuitaComas();
	jsSAMontox(3, 0, document.getElementById('acsFinan')); //seguro auto
	jsPonComasForm();
	
	jsResetTablaSegs();
}

function jsHasInsura() {
	jsQuitaComas();
	var wssauto = jsGAMontox(3, document.getElementById('acsFinan'));
	var sauto = jsGAMontox(8, document.getElementById('acsFinan'));
	jsPonComasForm();
	if (wssauto > 0 || sauto > 0) {
		return true;
	}
	return false;
}

function jsPrint(){
	
	var banderaSegVidaIntegrado = document.getElementById("banSeguroVidaIntegrado").value+ "";
	var montoIntegrado =0;
	
	  if(document.getElementById('apagarAnualNivelado').value == "ACTIVO"){
		   	 
		   	 if(document.getElementsByName("isTipoSeguro")[2].checked){
		   		if(document.getElementsByName("monto")[7].value != '$0.00' ){
		   			alert("No se otorga Anual Nivelado a seguro externo...");
					return;
				 }
		     }
	  }
	
	if(jsHasInsura() == false){
		alert("Cotizar seguros");
		return;
	}
  		jsQuitaComas();
  		var ppays = jsSPays();
     	var afinan = jsSAcces(0);
    	if(frmSimulaCotiza.cboRamo.value == "" || frmSimulaCotiza.cboAnio.value == "" || frmSimulaCotiza.cboMarca.value == "" || 
    		frmSimulaCotiza.cboModelo.value == "" || ppays == "" || afinan == "" || frmSimulaCotiza.importe.value == "" || 
    		frmSimulaCotiza.tarifas.value == "" || frmSimulaCotiza.totalFinanciar.value == "" || 
    		frmSimulaCotiza.totalFinanciar.value * 1 <= 0)
     	{
     		jsPonComasForm();
     		alert("verificar los datos para financiar");
     		return;
     	}
     	var cash = jsSAcces(1);
     	var use = 'NO';
		if(frmSimulaCotiza.radUsado[0].checked == false)
			use = 'SI';
		
		if(jsTPerson()==1){
			var montoSV = 0;
			if(jsGAMonto(2)!='')
				montoSV = jsGAMonto(2) *1;
			
// 			if(montoSV==0){
// 				alert('En personas fisicas debe seleccionar seguro de vida');
// 				return;
// 			}
				
		}
		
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
		
		
     	var surl = "<%=request.getContextPath()%>/CotizacionPDF.do?tar=" + frmSimulaCotiza.tarifas.value + "&" + ppays + "&" + afinan +
     		"&vcar=" + frmSimulaCotiza.importe.value + "&dcar=" + frmSimulaCotiza.cboAnio.value + "," + frmSimulaCotiza.cboMarca.value + 
     		"," + frmSimulaCotiza.cboModelo.value + "," + frmSimulaCotiza.cboRamo.value+"&use="+ use;      		
     	if(frmSimulaCotiza.impEnganche.value != "")
     	 	surl += "&eng=" + frmSimulaCotiza.perEnganche.value;
     	if(cash != "")
     		surl += "&" + cash;
		if(frmSimulaCotiza.iva.value != "")
     		surl += "&iva=" + frmSimulaCotiza.iva.value;
		if(document.getElementById("radUsado").value != "")
			surl += "&radUsado=" + document.getElementById("radUsado").value;
		surl += "&comisioInterIva=" + document.getElementById("comisioInterIva").value;
		
		surl += "&importeSeguroVida="+jsGAMontox(2, document.getElementById('acsFinan'));
		
		surl += "&importeSeguroAuto="+jsGAMontox(3, document.getElementById('acsFinan'));
		
		surl += "&isTipoSeguroParametro="+isTipoSeguroParametro;
		
		surl += "&importeSeguroExterno="+jsGAMontox(8, document.getElementById('acsFinan'));
		
		surl += "&seguroGratis="+false;
		
		surl += "&seguroContado="+document.getElementById("finan").checked;
		if(document.getElementById("montoSubsecuentes").value == ""){
			surl += "&montoSubsecuentes="+0.0;
		}else if(document.getElementById("montoSubsecuentes").value == null){
			surl += "&montoSubsecuentes="+0.0;
		}else{
			surl += "&montoSubsecuentes="+document.getElementById("montoSubsecuentes").value;
		}
		
		surl += "&banderaFusionSVidaFunera=" + banderaSegVidaIntegrado;
		surl += "&montoIntegrado=" + montoIntegrado;
		
		
		surl += "&idProsOper="+0;
		surl += "&comboRenovacionAnticipada=" + document.getElementById("comboRenovacionAnticipada").value;
		surl += "&txtFechaNacimiento=" + document.getElementById("txtFechaNacimiento").value;
		
     	window.open(surl,"","menubar=NO,resizable=YES,toolbar=YES,location=NO");
     	jsPonComasForm();		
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
	  
	function js_Load()
  	{
  		jsPlanes();
  		jsPonComasForm();
  		if(frmSimulaCotiza.paysTp.value != "")
	  	{
	  		jsAPlanes("<%=request.getContextPath()%>/VariantePagado.do?" + frmSimulaCotiza.paysTp.value)
	  	}
	  	
	  	var nav= validarNavegador();
  		if ( nav=='IE') {
  			document.getElementById('divFnac').style.display="block";	
  			document.getElementById('divDateP').style.display="none";	
  		}else{
  			document.getElementById('divFnac').style.display="none";	
  			document.getElementById('divDateP').style.display="block";	
  		}
  	}  
    function validarNavegador(){
    	var nAgt = navigator.userAgent;
  		if ((verOffset=nAgt.indexOf("MSIE"))!=-1) {
  			return 'IE';
  		}else{
  			return 'NO_IE';
  		}
    }
	function jsPlanes()
	{
		var tpPerson = jsTPerson();
		
		if(frmSimulaCotiza.tarifas.value == "" || tpPerson == 0){
			return;
		}
	  	var surl = "<%=request.getContextPath()%>/Variante.do?tarifa="+ frmSimulaCotiza.tarifas.value + "&tpPerson=" + tpPerson;
	  	if(frmSimulaCotiza.meses.value != "") 
	  		surl += "&plazo=" + frmSimulaCotiza.meses.value;
	  	jsAPlanes(surl);
	}
	
	function jsExtraTable()
  	{
  		if(document.getElementById('extab') == undefined)
  			return;
  		if(document.getElementById('extab').style.display=='none')
  	 	{
  	 		document.getElementById('extab').style.display='block';
  	 		frmSimulaCotiza.textra.value="vis";
  	 		return;
  	 	}
  	 	frmSimulaCotiza.textra.value="hid";
  	 	document.getElementById('extab').style.display='none';
	}

	function jsSAMonto(acc, monto)
	{
		jsSAMontox(acc, monto, document.getElementById('acsFinan'));
	}

	function jsGAMonto(acc)
	{
		return jsGAMontox(acc, document.getElementById('acsFinan'));
	}

	function jsSAcces(tp) //0 financiado, 1 cash
	{
		return jsSAccesx2(tp,document.getElementById('acsFinan'));
	}
	
	function jsSumMontos(tp) //0 financiado, 1 cash
	{
		return jsSumMontosx2(tp, document.getElementById('acsFinan'));
// 		return loc_jsSumMontosx(tp, document.getElementById('acsFinan'));
	}
	
	
	//ACCESORIOS FINANCIADOS[NO CONSIDERANDO EL ULTIMO ID 8 PARA NO FINANCIAR]
	function jsSAccesx2(tp,x) //0 financiado, 1 cash
	{
		var access = "";
		var ltp = 2;
		for(ir=0; ir<x.rows.length; ir++)
		{
			ltp = jsGTpPago2(x.rows[ir].cells[0].childNodes, x.rows[ir].cells[2].childNodes);
			for(ie=0;ie<x.rows[ir].cells[0].childNodes.length-1;ie++)
			{
				if(x.rows[ir].cells[0].childNodes[ie].name != undefined && 
					x.rows[ir].cells[0].childNodes[ie].name.indexOf("idAccesorioFinanciado") > -1  && ltp == tp)
				{	
					for(im=0;im<x.rows[ir].cells[1].childNodes.length;im++)
					{	
						if(x.rows[ir].cells[1].childNodes[im].name != undefined && 
							x.rows[ir].cells[1].childNodes[im].name.indexOf("monto") > -1 && x.rows[ir].cells[1].childNodes[im].value * 1 > 0)
						{
							access += "|" + x.rows[ir].cells[0].childNodes[ie].value + "-" + x.rows[ir].cells[1].childNodes[im].value;
						}
					}
				}
			}
		}
		if(access != ""){
			if(tp == 0){
				return "access" + tp + "=" + access.substring(1)
				/*+ "|" + "11-" + jsGAMontox(11, document.getElementById('acsFinan'))
				+ "|" + "12-" + jsGAMontox(12, document.getElementById('acsFinan'))
				+ "|" + "13-" + jsGAMontox(13, document.getElementById('acsFinan'))*/
				;
			}else{
				return "access" + tp + "=" + access.substring(1);
			}
			
		}
			
		return access;
	}
	
// 	function jsConsultaMontoSeguroVida(radio)
// 	{
// 		if(radio.value == 2){//si es moral
// 			jsQuitaComas();
// 			jsSAMontox(2,"0", document.getElementById('acsFinan'));
// 			document.getElementById("txtMontoSeguroVidaIntegrado").value ='0.0';
// 			jsCalMontos(1);
// 			jsPonComasForm();
// 			return;
// 		}else{
// 			cotiza.consultarMontoSeguroVida(
// 					function(data)
// 			{
// 				if (data == null)
// 					return;
// 				jsQuitaComas();
// 				if(isNaN(data[0])){
					
// // 					frmSimulaCotiza.montoBeneficiaMensual.value = "$0.0";		
// 			 		jsSAMontox(2,"0", document.getElementById('acsFinan'));
// 					alert(data[0]);
// 					jsCalMontos(1);
// 					jsPonComasForm();
// 					return;
// 				}
// 		 		jsSAMontox(2,data[1], document.getElementById('acsFinan'));
// 		 		jsCalMontos(1);
// 				jsPonComasForm();	
// 			});			
// 		}
// 	}
	
	
	function jsGTpPago2(ops, asn)
	{
		for(ie=0;ie<ops.length;ie++)
		{
			if(ops[ie].name != undefined && ops[ie].name.indexOf("idTipoPago")>-1) 
			{
				if(ops[ie].value ==5 || ops[ie].value ==3 || (ops[ie].value ==1 && jsIsSFinan2(asn) == 0))
					return 0;
				else if(ops[ie].value ==2 || ops[ie].value ==4 || (ops[ie].value ==1 && jsIsSFinan2(asn) == 1))
					return 1;
			}
		}
		return 2;
	}
	
	
	function jsIsSFinan2(ops)
	{
		for(is=0;is<ops.length;is++)
		{
			if(ops[is].name != undefined )
			{
				var es = ops[is].name.split(".");
				if(es.length > 0 && es[1] == "finan")
				{
					if(ops[is].checked)
						return 0;
					return 1;
				}
			}
		}
		return 2;
	}
	
	////////////////////////////////////////////////////////////////////////////////////
	function jsSumMontosx2(tp, x) //0 financiado, 1 cash
	{
		var monto = 0;
		for(ir=0; ir<x.rows.length; ir++)
		{
			for(ie=0;ie<x.rows[ir].cells[0].childNodes.length-1;ie++)
			{
				if(x.rows[ir].cells[0].childNodes[ie].name != undefined && 
					(jsIsFMonto2(x.rows[ir].cells[0].childNodes[ie],x.rows[ir].cells[2].childNodes) == tp))
				{
					monto += jsGetMontoAcc2(x.rows[ir].cells[1]);
				}
			}
		}
		return monto;
	}
	function loc_jsSumMontosx(tp, x) //0 financiado, 1 cash, tabla de accesorios
	{

		var monto=0;
		var tipoPago =-1; 		
		var idAccFinan =-1;
		var descripcion ="";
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
					if(descripcion !="-1")
						descripcion = jsDevuelveValorParam(x.rows[ir].cells[0].childNodes[ie],'descripcion');
				}
				
			}//sale del ciclo de parametros
			if(tp ==0){//considera la suma de accesorios financiados		
				if(tipoPago==3 || (tipoPago==1 && jsIsSFinan(x.rows[ir].cells[2].childNodes) == 0)
				){//son financiados
					monto += jsGetMontoAcc(x.rows[ir].cells[1]);
				}	
			/*
				if(tipoPago ==5 ){//es combo 
					if(idAccFinan ==8){//es seguro especial 
						if(jsIsSFinan(x.rows[ir].cells[3].childNodes)==0 ){//es finaciado
							monto += jsGetMontoAcc(x.rows[ir].cells[1]);
						}
					}else{
						monto += jsGetMontoAcc(x.rows[ir].cells[1]);
					}
				}
			*/
			}
			if (tp==1){//considera la suma de accesorios no financiados
				
				if(tipoPago ==2 || tipoPago ==4 || (tipoPago ==1 && jsIsSFinan(x.rows[ir].cells[2].childNodes) == 1)){
					//son financiados
					monto += jsGetMontoAcc(x.rows[ir].cells[1]);	
				}/*	
				if(tipoPago ==5 ){//es combo 
					if(idAccFinan ==8){//es seguro especial
						//siempre se considera financiado porque no tiene el check
						if(jsIsSFinan(x.rows[ir].cells[3].childNodes)==1 ){//es no financiado
						alert("seg ext." + x.rows[ir].cells[1].childNodes.leng);
							monto += jsGetMontoAcc(x.rows[ir].cells[1]);
							//segEspecial= jsGAMonto(8)*1;
						}
					}
				}
				*/
			}
			
		}
		return monto;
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
	
	function jsGetMontoAcc2(lstMonto)
	{
		for(im=0;im<lstMonto.childNodes.length;im++)
		{	
			if(lstMonto.childNodes[im].name != undefined )
			{
				var em = lstMonto.childNodes[im].name.split(".");
				if(em.length > 0 && em[1] == "monto" )
				{
					return lstMonto.childNodes[im].value * 1;
				}
			}
		}
	}
	
	function jsIsFMonto2(tfinan,ops)
	{
		var an = tfinan.name.split(".");
		if(an.length > 1 && an[2] == "idTipoPago")
		{
			if(tfinan.value ==5 || tfinan.value ==3 || (tfinan.value ==1 && jsIsSFinan2(ops) == 0))
				return 0;
			else if(tfinan.value ==2 || tfinan.value ==4 || (tfinan.value ==1 && jsIsSFinan2(ops) == 1))
				return 1;
		}
		return 2;
	}
	
	function jsIsSFinan2(ops)
	{
		for(is=0;is<ops.length;is++)
		{
			if(ops[is].name != undefined )
			{
				var es = ops[is].name.split(".");
				if(es.length > 0 && es[1] == "finan")
				{
					if(ops[is].checked)
						return 0;
					return 1;
				}
			}
		}
		return 2;
	}
	//////////////////////////////////////////////////////////////////////////////////////////////7
	
	
	function jsCalMontos(sv)
	{
		jsQuitaComas();
		
		var monto = jsGAMontox(8, document.getElementById('acsFinan'));//seguro externo
		if(monto > 0)
			jsSAMontox(3, 0, document.getElementById('acsFinan'));
		
		frmSimulaCotiza.pagoInicial.value = redondear((frmSimulaCotiza.impEnganche.value * 1)  + jsSumMontos(1),2); //cash;
		frmSimulaCotiza.totalFinanciar.value = redondear(jsSumMontos(0),2); //financiado;
		if(sv > 0 && frmSimulaCotiza.totalFinanciar.value * 1 > 0)
			jsCVInsura();
		jsMensual();
	} 

	function jsVerifyAge(vo, path, boo){
		MuestraCalendario(vo, path, boo);
		cobranza.getEdad(vo.value,function(result){
			cotiza.consultarMontoSeguroVida(result, function(respuesta){
				document.getElementById('plazoSegMaxVida').value=respuesta[0];
				document.getElementById('montoSeguroVida').value=respuesta[1];
				jsResetInsura();
				
				if("0"==respuesta[0]) {
					document.getElementById('excepcionEdadVida').value=false;
				}else if("99"==respuesta[0]) {
					document.getElementById('excepcionEdadVida').value=false;
				}else {
					document.getElementById('excepcionEdadVida').value=true;
				}
				document.getElementById('meses').value='';
			});
 		  if(result < 100){
 				calculos.calcAge(vo.value, function(age){
 					if(age < 18){	
 						alert(" El Solicitante debe ser mayor de edad");
						vo.value = " ";
 					}else {
 						jsCVInsura();
 					}
 				})
 				vo.focus();	
 			}
//  		  else{
//      			alert(" El Solicitante debe ser menor de 100 años.");
//      			vo.value = "";
//      			vo.focus();
//      		}
		});
	}
	
	function jsMensual()
	{
		jsQuitaComas();
		if(frmSimulaCotiza.meses.value == "" || frmSimulaCotiza.totalFinanciar.value * 1 == 0 || frmSimulaCotiza.tarifas.value == "" || 
			frmSimulaCotiza.iva.value == "" )
		{
			jsPonComasForm();
			return;
		}
		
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
		
		
		
		cotiza.mkMensual(null,frmSimulaCotiza.tarifas.value, frmSimulaCotiza.meses.value, 
			frmSimulaCotiza.totalFinanciar.value, 
			frmSimulaCotiza.iva.value,
			jsGAMonto(2),//document.getElementsByName("monto")[1].value,
			jsGAMonto(3),//document.getElementsByName("monto")[2].value,
			isTipoSeguroParametro,
			jsGAMonto(8),//document.getElementsByName("monto")[7].value, 
			false, 
			document.getElementById("finan").checked,
			document.getElementById("montoSubsecuentes").value,true,
			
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
					frmSimulaCotiza.mensualidad.value = redondear(data[1],2);
					frmSimulaCotiza.comisioInterIva.value = redondear(data[2],2);
					elem.style.display="none";
					if(msp != undefined )
					{
						msp.value = redondear(data[1],2);
						jsVarianza();
					}
				} else{
					elem.style.display="block";
					document.getElementById("lblExtraordinarios").innerHTML = data[0];
					//alert(data[1])
				}
					
				jsPonComasForm();
			});
		jsPonComasForm();
	}
	//SE OBTIENEN LOS PAGOS PARA PASARLOS COMO CADENA AL PDF
	function jsSPays()
	{
		jsQuitaComas();
		if(frmSimulaCotiza.meses.value == "")
		{
			jsPonComasForm();
			return "";
		}
		var vz = jsPagos();
		var solve = "paysTp=" + frmSimulaCotiza.meses.value;
		for(i=0;i<vz.length;i++)
		{
			if(vz[i] * 1 > 0){
				solve += "|" + i + "-" + vz[i];
			}
		}
		return solve;
	}

	function jsTEMensual(mensual) //table extra month
	{
		jsTEMensualx(mensual, document.getElementById("tpagos"));
	}
	
	function jsPagos()
	{
		 return jsPagosx2(document.getElementById("tpagos"));
	}
	
	function jsPagosx2(tpagos)
	{
		var vz = new Array();
		if(tpagos == undefined)
			return vz;
		var ipg = 0;
		for(ir=0; ir<tpagos.rows.length; ir++)
		{
			for(ie=0;ie<tpagos.rows[ir].cells[2].childNodes.length-1;ie++)
			{
				if(tpagos.rows[ir].cells[2].childNodes[ie].name != undefined )
				{
					vz[ipg++] = strQuitaComas(tpagos.rows[ir].cells[2].childNodes[ie].value);
				}
			}
		}
		return vz;
	}
	
	
	function jsVarianza()
	{
		jsQuitaComas();
		if(frmSimulaCotiza.meses.value == "" || frmSimulaCotiza.totalFinanciar.value * 1 == 0 || frmSimulaCotiza.tarifas.value == "" || 
			frmSimulaCotiza.iva.value == "" )
		{
			jsPonComasForm();
			return;
		}
		var vz = jsPagos();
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
		
		var importeAuto = 0.0;
		var importeVida = 0.0;
		var importeExterno = 0.0;
		importeAuto = jsGAMontox(3, document.getElementById('acsFinan'));
		importeVida = jsGAMontox(2, document.getElementById('acsFinan'));
		importeExterno = jsGAMontox(8, document.getElementById('acsFinan'));
		
		cotiza.mkMensualExt(null,frmSimulaCotiza.tarifas.value, frmSimulaCotiza.meses.value, frmSimulaCotiza.totalFinanciar.value, frmSimulaCotiza.iva.value, vz, 
			importeVida,importeAuto,isTipoSeguroParametro,
			importeExterno, false, document.getElementById("finan").checked,
			document.getElementById("montoSubsecuentes").value,true,
			
			function(data)
			{
				jsQuitaComas();
				var msp = document.getElementById("conPagos");
				var elem = document.getElementById('div_extra');
				if(msp != undefined )
				{
					msp.value = 0; 
					if(data[0]=="")
					{
						msp.value = redondear(data[1],2);
						jsTEMensual(msp.value);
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
	
	function jsTPerson()
	{
		for(i=0;i<frmSimulaCotiza.tipoPersona.length;i++)
		{
			
			if(frmSimulaCotiza.tipoPersona[i].checked == true){
				return i+1;
			}
		}
		return 0;
	}
	
	function jsTars()
	{
		var tpPerson = jsTPerson();
		
		
		if(frmSimulaCotiza.radUsado[0].checked == false && frmSimulaCotiza.radUsado[1].checked == false) {
			return;
		}
		if(frmSimulaCotiza.cboAnio.value == "" || tpPerson == 0) {
			return;
		}
		
		var use = 'S';
		if(frmSimulaCotiza.radUsado[0].checked == false) {
			use = 'N';
		}	
		
		//cotiza.mkTarifas(use, frmSimulaCotiza.cboAnio.value, tpPerson, function(data)
		cotiza.mkTarifasUso(use, frmSimulaCotiza.cboAnio.value, tpPerson, frmSimulaCotiza.cboRamo.value, frmSimulaCotiza.cboUso.value, function(data)
		{
			dwr.util.removeAllOptions('tarifas');
		  	fillClaveDescripcionSelect(data,'tarifas');		
		});
	}
	function jsMuestraUSo(check){
				
		var elem = document.getElementById('dvUso');
		
		if(check.value=='2'||check.value=='4'){
			elem.style.display="block";
		}else{
			elem.style.display="none";
		}
		var elem = document.getElementById('dvAseguradoras');
			
//		if(check.value=='1')
//			elem.style.display="none";
		
		frmSimulaCotiza.cboRamo.value = 0;
		dwr.util.removeAllOptions('cboAnio');
		dwr.util.removeAllOptions('cboTipoVehiculo');
		dwr.util.removeAllOptions('cboMarca');  	
		dwr.util.removeAllOptions('cboModelo');
		dwr.util.removeAllOptions('cboUso');
		
	}
	function jsPgLocProv(prov,acc, cal)
	{
		if(cal == 0)
			return;
		jsQuitaComas();
		if(prov.value == "" || frmSimulaCotiza.meses.value == "")
		{
			jsSAMonto(acc,0);
			jsCalMontos(1);
			jsPonComasForm();
			return;
		}
		cotiza.mkPgProv(prov.value,frmSimulaCotiza.meses.value,function(data)
		{
			jsQuitaComas();
			jsSAMonto(acc,data);
			jsCalMontos(1);
			jsPonComasForm();
		})
		jsPonComasForm();
	}
	
	function jsComAper()
	{
		var iva =document.getElementById("iva").value;
		jsQuitaComas();
		var auto = jsGAMonto(1);
		if( frmSimulaCotiza.tarifas.value == "" || frmSimulaCotiza.meses.value == "" || auto * 1 ==0)
		{
			jsPonComasForm();
			return;
		}
		jsSAMonto(4,0);
		cotiza.mkComAper(frmSimulaCotiza.meses.value, frmSimulaCotiza.tarifas.value, auto, null, iva, function(data)
		{
			jsQuitaComas();
			jsSAMonto(4,data);
			jsCalMontos(1);
			jsPonComasForm();
		});
		jsPonComasForm();
	}

	function jsCVInsura()
	{
		jsQuitaComas();
		var tpPersona = jsTPerson();
		
		var fNacimiento= obtenerFNAcimiento();
		
		if(fNacimiento==''
				|| frmSimulaCotiza.meses.value == "" ||  frmSimulaCotiza.totalFinanciar.value * 1 ==0)
		{
			jsPonComasForm();
			return;
		}
		mfinan = frmSimulaCotiza.totalFinanciar.value * 1 - jsGAMonto(2);
//		if (frmSimulaCotiza.radBroker[1].checked== true){
//			jsSAMonto(2,0);
//			cotiza.mkVCotiza( frmSimulaCotiza.txtFechaNacimiento.value, mfinan, frmSimulaCotiza.meses.value, function(data)
//			{
//				jsQuitaComas();
//				jsSAMonto(2,data);
//				jsCalMontos(0);
//				jsPonComasForm();
//			});
//		}
		
		jsPonComasForm();
	}
	
	function jsFindRange()
	{
		var use = 'NO';
		if(frmSimulaCotiza.radUsado[0].checked == false)
			use = 'SI';
		if(frmSimulaCotiza.radUsado[0].checked == false &&frmSimulaCotiza.radUsado[1].checked == false){
			alert("Ingrese antiguedad");
		}
		
		if(frmSimulaCotiza.cboAnio.value == ""){
			alert("Ingrese año" );
			borraValorEnganche();
			return;
		}
		if ( frmSimulaCotiza.tarifas.value == "" ){
			borraValorEnganche();
			return;
		}
			
		vehiculos.mkRangeS(frmSimulaCotiza.cboAnio.value, frmSimulaCotiza.tarifas.value, use, function(data)
		{	
			if(isNaN(data[0])){
				alert(data[0]);
				document.getElementById("plIni").innerHTML="";
				document.getElementById("plFin").innerHTML="";
				frmSimulaCotiza.meses.value ="";
				return;
			}
			borraValorEnganche();
			document.getElementById("plIni").innerHTML=data[0];
			document.getElementById("plFin").innerHTML=data[1];
		});  	
	}
	
	function jsEnga(op)
	{
		jsQuitaComas();
		var tar = frmSimulaCotiza.tarifas.value * 1;
		var plazo = frmSimulaCotiza.meses.value * 1;
		var vcar = frmSimulaCotiza.importe.value * 1;
		
		if(op == 1)
			var per = frmSimulaCotiza.perEnganche.value * 1;
		if(op == 2)
			var veng = frmSimulaCotiza.impEnganche.value * 1;
		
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

	function jsRspEnga(data)
	{
		if (data != null && typeof data == 'object')
		{
			jsQuitaComas();
			if(data.length >1 && data[2] != "")
			{
				frmSimulaCotiza.perEnganche.value = "";
				frmSimulaCotiza.impEnganche.value = "";
				
				return;
			}
			frmSimulaCotiza.perEnganche.value = data[0];
			frmSimulaCotiza.impEnganche.value = redondear(data[1],2);
			jsAuto();
			jsCalMontos(1);
			jsPonComasForm();
		}
	}
	
	function jsAuto()
	{
		jsQuitaComas();
		var vcar = frmSimulaCotiza.importe.value * 1;
		var veng = frmSimulaCotiza.impEnganche.value * 1;
		if(vcar == 0)
		{
			jsPonComasForm();
			return;	
		}
		jsSAMonto(1, vcar - veng);
		jsComAper();
		jsPonComasForm();
	}
	function selecSeguro(valorSeguroAuto,valorSeguroVida,subsecuentes,montoSegVidaFunerario){
		
		var banderaSegVidaIntegrado = document.getElementById("banSeguroVidaIntegrado").value+ "";
		
		document.getElementById("montoSubsecuentes").value = subsecuentes;
		
		jsExtraQuitaComas();
		jsSAMonto(3,0);
// 		jsSAMonto(2,0);
		jsSAMonto(3, valorSeguroAuto);
 		jsSAMonto(2, valorSeguroVida);
 		
 		var montoFusionado= valorSeguroVida*1;
		montoFusionado = montoFusionado + (montoSegVidaFunerario*1);
		document.getElementById("txtMontoSeguroVidaIntegrado").value =montoFusionado+'';
		
		if(banderaSegVidaIntegrado== 'true'){
			jsSAMonto(14, montoSegVidaFunerario+'');
		 }
		
		jsCalMontos(1);
		jsExtraPonComas();
		
	}
	
	function imprimeCotizaSeg(idCotiza){

		frmSimulaCotiza.idCotizacion.value  =idCotiza;
		surl2 =frmSimulaCotiza.urlCotiza.value;
		surl2 =surl2 + frmSimulaCotiza.idCotizacion.value+".pdf";
		window.open(surl2,"","menubar=NO,resizable=YES,toolbar=NO,location=NO");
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
		var arrAseg = datos.split(",");
		datos = data.paquetes+"";
		var arrPaquetes = datos.split(",");
		datos = data.seguroAuto+"";
		var arrSegAuto = datos.split(",");  
		datos = data.seguroVida+"";
		var arrSegVida = datos.split(",");
		datos = data.idCotizacion+"";
		var arrIdCot = datos.split(",");
		
		datos = data.seguroAutoSubsecuentes+"";
		var arrSeguroAutoSubsecuentes = datos.split(",");
		
		datos = data.error+"";
		var arrErr = datos.split(",");
				
		dwr.util.removeAllRows('idAseguradoras');		
		var tabla = document.getElementById("idAseguradoras");
		var cuerpo = document.createElement("tbody");
		
		
		for (var idxFila=0; idxFila<6; idxFila++){
			var fila = document.createElement("tr");
			for(var idxCols = 0; idxCols < size; idxCols++){
				var celda= document.createElement("td");
				if(idxCols == 0 ){
					celda.style.fontWeight = "bold";
//					celda.style.width = "25px";
				}else{
					if(idxFila==2){						
						celda.style.fontWeight = "bold";
					}else
					celda.style.fontWeight = "normal";
//					if(idxCols%2 ==1){
//						celda.style.backgroundColor= "white" 
//					}
				}
				var fun = "";
				var texto = "";
				if(idxFila==0){//alert(arrAseg[idxCols]);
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
						arrSeguroAutoSubsecuentes[idxCols]+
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
						
// 						texto = document.createTextNode(strPonComas(arrSegVida[idxCols]));
					}
//					celda.style.fontWeight = "bold";
					celda.appendChild(texto);
				}else if(idxFila == 4&& devuelveBroker()==2){
					if(idxCols==0){
						texto = document.createTextNode(arrIdCot[idxCols]);
						celda.appendChild(texto);
					}else{//alert ("Entro");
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
				else if(idxFila == 5 ){
					if(idxCols!=0){
						if(arrErr[idxCols]!=' '){
							alert(arrErr[idxCols]);
						}	
					}	
				}
				fila.appendChild(celda);
			}
			cuerpo.appendChild(fila);
		}
		tabla.appendChild(cuerpo);	
	}
		
	function jsInsura() {
		
		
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
		
		var tpPersona = jsTPerson();
		var fNacimiento= obtenerFNAcimiento();
		
		if (frmSimulaCotiza.meses.value == ""
				|| frmSimulaCotiza.importe.value == 0.00) {
			alert("se omitieron datos")
		} else if(tpPersona==1 && fNacimiento==""){
			alert("Debe capturar fecha de nacimiento")
		}else {
			mostrarMascara();
			var use = 'N';
			if (frmSimulaCotiza.radUsado[0].checked == false)
				use = 'S';
			jsQuitaComas();

			var tipoSeguro = "";

			if (document.getElementsByName("isTipoSeguro")[0].checked) {
				tipoSeguro = document.getElementsByName("isTipoSeguro")[0].value;
			} else if (document.getElementsByName("isTipoSeguro")[1].checked) {
				tipoSeguro = document.getElementsByName("isTipoSeguro")[1].value;
			}
			if(document.getElementById('apagarAnualNivelado').value == "ACTIVO"){
					if(document.getElementsByName("isTipoSeguro")[2].checked){
				  		tipoSeguro = document.getElementsByName("isTipoSeguro")[2].value;
				  }
			}
			
			
			if (tipoSeguro == "") {
				alert("Ingrese Tipo de Poliza");
				iniciaMascara();
				return;
			}
			
			var broker =devuelveBroker();
			if (devuelveBroker() ==1){//MAPFRE

				var elem = document.getElementById('dvAseguradoras');
				
				elem.style.display="none";			
				cotiza.mkSCotiza(
								frmSimulaCotiza.cboRamo.value,
								frmSimulaCotiza.meses.value,
								frmSimulaCotiza.cboEstado.value,
								frmSimulaCotiza.cboCiudad.value,
								frmSimulaCotiza.cboAnio.value,
								frmSimulaCotiza.cboMarca.value,
								frmSimulaCotiza.cboModelo.value,
								frmSimulaCotiza.cboTipoVehiculo.value,
								frmSimulaCotiza.txtFechFactura.value,
								frmSimulaCotiza.importe.value,
								use,
								tipoSeguro,
								function(data) {
									jsQuitaComas();
									validador = data + ""
									if (validador.substring(0, 19) == "ERROR:INGRESO_DATOS") {
										iniciaMascara();
										
										return;
									}
									jsSAMonto(3, data);
									jsCalMontos(1);
									jsMensual();
									jsPonComasForm();
									iniciaMascara();
								});
			}else{
			//PARA LORANT y MURGUIA	
//				if (true){
				if(frmSimulaCotiza.codPost.value ==""){
					alert('Debe informar el Codigo Postal');
					iniciaMascara();
					return;
				}
				var elem = document.getElementById('dvAseguradoras');
					
				elem.style.display="block";
// 				var segEspecial= 0,	accesorios = 0,	garantiaExt= 0,	localizador= 0,	comisionAp = 0,
// 					segAuto    = 0,	segVida    = 0,	valorAuto  = 0;
					
// 					segEspecial= jsGAMonto(8)*1;	accesorios = jsGAMonto(7)*1;
// 					garantiaExt= jsGAMonto(6)*1;	localizador= jsGAMonto(5)*1;
// 					comisionAp = jsGAMonto(4)*1;	segAuto    = jsGAMonto(3)*1;
// 					segVida    = jsGAMonto(2)*1;	valorAuto  = jsGAMonto(1)*1;
						
// 				var asistenciaIntegral = jsGAMonto(9)*1;
// 				var garantiaEstetica = jsGAMonto(10)*1;
// 				var plusKey= jsGAMonto(11)*1;
// 				var ceroDeducible= jsGAMonto(12)*1;
				var saldoInsoluto = 0.0;
// 					saldoInsoluto = valorAuto  + comisionAp + localizador+ garantiaExt+ 
// 									accesorios + asistenciaIntegral + garantiaEstetica + plusKey+ceroDeducible;	
				var tpPersona = jsTPerson();
				
				var montoSeguroVidaExcepcion = document.getElementById('montoSeguroVida').value;
				var excepcionEdadVida= (document.getElementById('excepcionEdadVida').value=="true"?true:false);
				
				if (devuelveBroker() ==2){
					cotiza.mkCotizaLorantExterno(
						frmSimulaCotiza.cboRamo.value,
						frmSimulaCotiza.meses.value,//
						frmSimulaCotiza.cboEstado.value,
						frmSimulaCotiza.cboCiudad.value,
						frmSimulaCotiza.cboAnio.value,
						frmSimulaCotiza.cboMarca.value,
						frmSimulaCotiza.cboModelo.value,
						frmSimulaCotiza.cboTipoVehiculo.value,
						frmSimulaCotiza.txtFechFactura.value,
						frmSimulaCotiza.importe.value,//
						use,
						frmSimulaCotiza.cboUso.value,
						frmSimulaCotiza.iva.value,//
						saldoInsoluto, 					//
						frmSimulaCotiza.codPost.value,
						tipoSeguro,						//
						document.getElementById("radUsado").value,
						tpPersona,
						function(data) {
							validador = data + "";
//							var error = "";
//			        		error = data.error;
//							if(error != ""){
//								alert(error);
//				        		iniciaMascara(); 
//								return;
//							}
							
							if (validador.substring(0, 19) == "ERROR:INGRESO_DATOS") {
								iniciaMascara();
								return;
							}
							    
							llenaTablaSeg(data);
							
							jsCalMontos(1);//recalcula el monto de pago inicial, total a financiar y mensualidad 						
							jsMensual();
							jsPonComasForm();
							iniciaMascara();
						});
				}else{//murguia
//					alert("Entro Murguia");
						
					cotiza.mkSCotizaMurguia(
						frmSimulaCotiza.cboRamo.value,
						frmSimulaCotiza.meses.value,//
						frmSimulaCotiza.cboEstado.value,
						frmSimulaCotiza.cboCiudad.value,
						frmSimulaCotiza.cboAnio.value,
						frmSimulaCotiza.cboMarca.value,
						frmSimulaCotiza.cboModelo.value,
						frmSimulaCotiza.cboTipoVehiculo.value,
						frmSimulaCotiza.txtFechFactura.value,
						frmSimulaCotiza.importe.value,//
						use,
						frmSimulaCotiza.cboUso.value,
						frmSimulaCotiza.iva.value,//
								//
						frmSimulaCotiza.codPost.value,
						tipoSeguro,						//
						document.getElementById("radUsado").value,
						tpPersona,
						montoSeguroVidaExcepcion, 
						excepcionEdadVida,
						document.getElementById("comboRenovacionAnticipada").value,
						function(data) {
							validador = data + "";
							/*var error = "";
			        		error = data.error;
							if(error != ""){
								alert(error);
				        		iniciaMascara(); 
								return;
							}*/
							
							if (validador.substring(0, 19) == "ERROR:INGRESO_DATOS") {
								iniciaMascara();
								return;
							}
							    
							llenaTablaSeg(data);
							
							jsCalMontos(1);//recalcula el monto de pago inicial, total a financiar y mensualidad 						
							jsMensual();
							jsPonComasForm();
							iniciaMascara();
						});
				}
			}
		}//fin else
	}

	function jsChInsura() {
		jsQuitaComas();
		if (frmSimulaCotiza.cboModelo.value == ""
				|| frmSimulaCotiza.tarifas.value == ""
				|| frmSimulaCotiza.meses.value == ""
				|| frmSimulaCotiza.importe.value * 1 == 0) {
			return;
		}
		jsResetInsura();
		jsPonComasForm();
	}

	function jsIsRange(op) {
		if (op.value == "")
			return;
		var pini = 0;
		if (document.getElementById("plIni") != undefined)
			pini = document.getElementById("plIni").firstChild.nodeValue * 1
		var pfin = pini;
		if (document.getElementById("plFin") != undefined)
			pfin = document.getElementById("plFin").firstChild.nodeValue * 1

		if (op.value < pini || pfin < op.value) {
			alert("Plazo invalido")
			op.value = "";
		}
	}

	function jsCdByEdo(option) {
		if (option.value == "" || option.value == "-1")
			return;
		catalogos.mkCiudad(option.value, function(dwrs) {
			fillClaveDescripcionSelect(dwrs, 'cboCiudad');
		});
	}
	function jsCargaUso(tipoVehiculo) {

		var tipo = tipoVehiculo.value;
		
		var broker =1;
		
		for(i=0; i< frmSimulaCotiza.radBroker.length ; i++){
			if(frmSimulaCotiza.radBroker[i].checked)
				broker=frmSimulaCotiza.radBroker[i].value;
		}
		
		vehiculos.mkUso(tipo,broker, function(dwrs) {
			fillClaveDescripcionSelect(dwrs, 'cboUso');
		});

	}
	function jsMarcaByYear(option) {
		if (option.value == "" || option.value == "-1")
			return;
		if (frmSimulaCotiza.cboRamo.value == ""
				|| frmSimulaCotiza.cboRamo.value == "-1")
			return;
		vehiculos.mkMarcas(frmSimulaCotiza.cboRamo.value, option.value,
				function(dwrs) {
					fillClaveDescripcionSelect(dwrs, 'cboMarca');
					dwr.util.removeAllOptions('cboModelo');
				});
	}
	function devuelveBroker(){
		var broker =1;
		for(i=0; i< frmSimulaCotiza.radBroker.length ; i++){
			if(frmSimulaCotiza.radBroker[i].checked)
				broker=frmSimulaCotiza.radBroker[i].value;
		}
		return broker;
	}
	function jsModelsByMarca(option) {
		if (option.value == ""
				|| frmSimulaCotiza.cboRamo.value == ""
				|| frmSimulaCotiza.cboRamo.value == "-1"
				|| frmSimulaCotiza.cboAnio.value == ""
				|| frmSimulaCotiza.cboAnio.value == "-1")
			return;
		
		
		var broker =devuelveBroker();
		
		vehiculos.mkModels(frmSimulaCotiza.cboAnio.value,
				frmSimulaCotiza.cboRamo.value, option.value, broker, function(
						dwrs) {
					fillClaveDescripcionSelect(dwrs, 'cboModelo');
				});
	}

	function jsYearByRamo(option) {
		if (option.value == "" || option.value == "-1")
			return;
		vehiculos.mkCboTpVehiculo(option.value, function(dwrs) {
			fillClaveDescripcionSelect(dwrs, 'cboTipoVehiculo');
		});
		var tp = 0;
		var usado = 0;
		for (i = 0; i < frmSimulaCotiza.radUsado.length; i++) {
			if (frmSimulaCotiza.radUsado[i].checked) {
				usado = frmSimulaCotiza.radUsado[i].value;
			}
		}
		if (usado == 0)
			return;
		for (i = 0; i < frmSimulaCotiza.tipoPersona.length; i++) {
			if (frmSimulaCotiza.tipoPersona[i].checked) {
				tp = frmSimulaCotiza.tipoPersona[i].value;
			}
		}
		if (tp == 0)
			return;
		vehiculos.mkYears(tp, option.value, usado, function(dwrs) {
			fillClaveDescripcionSelect(dwrs, 'cboAnio');
			dwr.util.removeAllOptions('cboMarca');
			dwr.util.removeAllOptions('cboModelo');
		});
	}

	function jsMoral() {

		setFNAcimiento('');
  		
		frmSimulaCotiza.radUsado[0].checked = true;
		frmSimulaCotiza.radUsado[1].checked = false;
		jsSAMonto(14, "0.0");
	}

	function jsPonComasForm() {
		jsQuitaComas();
		frmSimulaCotiza.importe.value = strPonComas(frmSimulaCotiza.importe.value);
		frmSimulaCotiza.impEnganche.value = strPonComas(frmSimulaCotiza.impEnganche.value);
		frmSimulaCotiza.pagoInicial.value = strPonComas(frmSimulaCotiza.pagoInicial.value);
		frmSimulaCotiza.totalFinanciar.value = strPonComas(frmSimulaCotiza.totalFinanciar.value);
		frmSimulaCotiza.mensualidad.value = strPonComas(frmSimulaCotiza.mensualidad.value);
		jsExtraPonComas();
	}

	function jsExtraPonComas() {
		var x = document.forms[0].elements;
		for (var i = 0; i < x.length; i++) {
			idInx = x[i].name.split(".");
			if (idInx[1] == "extra" || idInx[1] == "monto") {
				x[i].value = strPonComas(x[i].value)
			}
		}
		
		document.getElementById("txtMontoSeguroVidaIntegrado").value =strPonComas(document.getElementById("txtMontoSeguroVidaIntegrado").value)  ;
	  	
		if (frmSimulaCotiza.confia != undefined)
			frmSimulaCotiza.confia.value = strPonComas(frmSimulaCotiza.confia.value)
		if (frmSimulaCotiza.sinPagos == null
				|| frmSimulaCotiza.sinPagos == undefined)
			return;
		frmSimulaCotiza.sinPagos.value = strPonComas(frmSimulaCotiza.sinPagos.value);
		frmSimulaCotiza.conPagos.value = strPonComas(frmSimulaCotiza.conPagos.value);
	}

	function jsExtraQuitaComas() {
		var x = document.forms[0].elements;
		for (var i = 0; i < x.length; i++) {
			idInx = x[i].name.split(".");
			if (idInx[1] == "extra" || idInx[1] == "monto") {
				x[i].value = strQuitaComas(x[i].value)
			}
		}

		document.getElementById("txtMontoSeguroVidaIntegrado").value =strQuitaComas(document.getElementById("txtMontoSeguroVidaIntegrado").value);
	  	
		if (frmSimulaCotiza.confia != undefined)
			frmSimulaCotiza.confia.value = strQuitaComas(frmSimulaCotiza.confia.value)

		if (frmSimulaCotiza.sinPagos == null
				|| frmSimulaCotiza.sinPagos == undefined)
			return;
		frmSimulaCotiza.sinPagos.value = strQuitaComas(frmSimulaCotiza.sinPagos.value);
		frmSimulaCotiza.conPagos.value = strQuitaComas(frmSimulaCotiza.conPagos.value);
	}

	function jsQuitaComas() {
		frmSimulaCotiza.importe.value = strQuitaComas(frmSimulaCotiza.importe.value);
		frmSimulaCotiza.impEnganche.value = strQuitaComas(frmSimulaCotiza.impEnganche.value);
		frmSimulaCotiza.pagoInicial.value = strQuitaComas(frmSimulaCotiza.pagoInicial.value);
		frmSimulaCotiza.totalFinanciar.value = strQuitaComas(frmSimulaCotiza.totalFinanciar.value);
		frmSimulaCotiza.mensualidad.value = strQuitaComas(frmSimulaCotiza.mensualidad.value);
		jsExtraQuitaComas();
	}

	window.name = "Cotizador Simulador";
	
	function jsLimpiarSeguroAuto(){
		var vMonto = new String;
		vMonto = strQuitaComas( jsGAMonto(8))+ "";//seguro externo
		if(vMonto != '0.00' && vMonto != '0.0' && vMonto != '0'){
			jsSAMonto(3, "0.0");
		}
	}

	function jsTarifas(){//
		jsSAMontox(9,"0", document.getElementById('acsFinan'));
		frmSimulaCotiza.montoBeneficiaMensual.value = "$0.00";
		
		jsSAMontox(12,"0", document.getElementById('acsFinan'));
		
		frmSimulaCotiza.meses.value = "";
		
		borraValorEnganche();
		jsFindRange();//Asigna rango de meses permitidos para el plazo
		jsChInsura();
		jsEnga(1);
		jsPlanes();
// 		if(jsComAper()==0)	//actualiza totales si asigno comision por apertura
// 			jsCalMontos();
		jsComAper();
		
	}

	function jsValidarPLazoVida(obj){
		var plazoVidaMax= document.getElementById('plazoSegMaxVida').value*1;
		var plazoCapturado =""; 
// 		var tipoPersona	= document.getElementById('tipoPersona').value*1;
		var tipoPersona = jsTPerson();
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
		jsComAper();
 		jsConsultaBeneficia(obj.value);
		jsConsultaCeroDeducible(obj.value);
		var dato = document.getElementById('habilita').value;
		if(dato=="SI")
			jsLlenarCboLocaliza(obj);
		
		var tpPersona = jsTPerson();
		var fNacimiento= obtenerFNAcimiento();
  		
		if(tpPersona==1 && fNacimiento==""){
			alert("debe capturar fecha de nacimiento")
			obj.value= "";
			return;
		}
		jsValidarPLazoVida(obj);
	}
	function jsLlenarCboLocaliza(option) {
		jsQuitaComas();
		jsSAMonto(5,0);
 		jsCalMontos(1);
 		jsPonComasForm();
 		document.getElementById('provLocaliza').value= -1;
		if (option.value == "" || option.value == "-1")
			return;
		cotiza.consultarLocalizador(option.value, function(dwrs) {
			fillClaveDescripcionSelect(dwrs, 'provLocaliza');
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
				
				frmSimulaCotiza.montoBeneficiaMensual.value = "$0.0";		
		 		jsSAMontox(9,"0", document.getElementById('acsFinan'));
				alert(data[0]);
				jsCalMontos(1);
				jsPonComasForm();
				return;
			}
			frmSimulaCotiza.montoBeneficiaMensual.value = "$"+data[0];		
	 		jsSAMontox(9,data[1], document.getElementById('acsFinan'));
	 		jsCalMontos(1);
			jsPonComasForm();	
		});  	
		
	}
	
	function jsExcluyeBenef(){
		
		var plazo = jsGetPlazo();
		jsQuitaComas();
		
		if(plazo == 0){
			jsSAMontox(9,"0", document.getElementById('acsFinan'));
			frmSimulaCotiza.montoBeneficiaMensual.value = "$0.0";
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
							
							frmSimulaCotiza.montoBeneficiaMensual.value = "$0.0";		
					 		jsSAMontox(9,"0", document.getElementById('acsFinan'));
							alert(data[0]);
							jsCalMontos();
							jsPonComasForm();
							return;
						}
						frmSimulaCotiza.montoBeneficiaMensual.value = "$"+data[0];		
				 		jsSAMontox(9,data[1], document.getElementById('acsFinan'));
				 		jsCalMontos();	 		
					});  	
				}else{
				jsSAMontox(9,"0", document.getElementById('acsFinan'));
				frmSimulaCotiza.montoBeneficiaMensual.value = "$0.0";
				jsCalMontos();	
			}
		}
		jsPonComasForm();
	}
	function jsGetPlazo() {
		var plazo = 0;
		if (frmSimulaCotiza.meses.value != "") {
			plazo = frmSimulaCotiza.meses.value * 1;
		}
		return plazo;
	}
	function jsConsultaGarantiaEstetica(){

			
		cotiza.consultaMontosGarantiaEst(
				function(data)
		{
			if (data == null)
				return;
			jsQuitaComas();
			if(isNaN(data[0])){
				
				frmSimulaCotiza.montoBeneficiaMensual.value = "$0.0";		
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
					
					frmSimulaCotiza.montoBeneficiaMensual.value = "$0.0";		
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
	function jsValidaPlusKey()
	{
		jsQuitaComas();
		if(jsTPerson()==2){
			jsSAMontox(11,0, document.getElementById('acsFinan'));
			jsCalMontos(1);
			jsPonComasForm();
			return;
		}
		
	}
	function jsInicializaCeroDeducible(){
		jsSAMontox(12,"0", document.getElementById('acsFinan'));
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
		
		if(frmSimulaCotiza.radUsado[0].checked == false)
			tipoAuto=2;
		if(frmSimulaCotiza.radUsado[1].checked == false)
			tipoAuto=1;
		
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
// 			frmSimulaCotiza.montoBeneficiaMensual.value = "$"+data[0];		
	 		jsSAMontox(12,data[1], document.getElementById('acsFinan'));
	 		jsCalMontos(1);
			jsPonComasForm();	
		});  	
		
	}

	function jsAgregarCarCover() {
		jsQuitaComas();
		var montoCarCover = jsGAMonto(15) * 1;

		if (montoCarCover == 0) {
			cotiza.buscarCostoCarCover(function(data) {
				if (data == null)
					return;
				jsQuitaComas();
				if (isNaN(data[0])) {
					jsSAMontox(15, "0", document
							.getElementById('acsFinan'));
					alert(data[0]);
					jsCalMontos(1);
					jsPonComasForm();
					return;
				}
				jsSAMontox(15, data[1], document
						.getElementById('acsFinan'));
				jsCalMontos(1);
				jsPonComasForm();
			});
		} else {
			jsSAMontox(15, "0", document.getElementById('acsFinan'));
			jsCalMontos();
			jsPonComasForm();
		}
	}

			function jsAgregarPlusKey(excluye) {
				jsQuitaComas();

				var montoPlusKey = jsGAMontox(11, document
						.getElementById('acsFinan')) * 1;

				if (montoPlusKey > 0) {
					if (excluye == true) {
						jsSAMontox(11, 0, document.getElementById('acsFinan'));
						jsCalMontos(1);
					}
					jsPonComasForm();
				} else {
					cotiza.consultamontoPlusKey(function(data) {
						if (data == null) {
							jsPonComasForm();
							return;
						}

						if (isNaN(data[0])) {

							frmOperaciones.montoPlusKey.value = "$0.0";
							jsSAMontox(11, "0", document
									.getElementById('acsFinan'));
							alert(data[0]);
							jsCalMontos(1);

							return;
						}
						jsSAMontox(11, data[1], document
								.getElementById('acsFinan'));
						jsCalMontos(1);
						jsPonComasForm();
					});
				}

			}

			function validaPlazoAnualidadNivelada(obj) {
				if (document.getElementsByName("isTipoSeguro")[2].checked == true) {
					if (obj.value == 12 || obj.value == 24 || obj.value == 36
							|| obj.value == 48 || obj.value == 60
							|| obj.value == 72) {

					} else {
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

			
			function removerAnualidadesAdelantadas(radioSeleccionado){
			    var valor = radioSeleccionado.value;
			    if (valor === "ANUAL_NIVELADO" || valor === "MULTIANUAL") {
			    	document.getElementById("comboRenovacionAnticipada").value = "";
			    }
			}
			
			
			function mandarCerosSeguros(){
				
				var elem = document.getElementById('dvAseguradoras');	
				elem.style.display="none";
				
				document.getElementsByName("monto")[2].value = '$0.00';
				document.getElementsByName("monto")[7].value = '$0.00';	
			}
			
		</script>
	</head>
	<body marginwidth="" class="GridItem"
		onload="js_Load();iniciaMascara();"
		onKeyDown="javascript:jsVerificarF5()">
		<botonTag:maskCobran />
		<div id="divBody">
			<html:form method="POST" action="Simulador">
				<table align="center" width="95%">
					<tr>
						<td>
							<table width="90%" border="0" cellpadding="0" cellspacing="0">
								<logic:messagesPresent>
									<html:messages id="error">
										<tr>
											<td class="Estilo3">
												<bean:write name="error" />
											</td>
										</tr>
									</html:messages>
								</logic:messagesPresent>
								<html:messages id="msg" message="true">
									<tr class="datos">
										<td>
											<bean:write name="msg" />
										</td>
									</tr>
								</html:messages>
							</table>
						</td>
					</tr>
					<tr class="pestana" align="center">
						<td>
							<table width="100%">
								<tr>
									<td colspan="4" align="center" class="TitPrinc">
										<bean:message key="simulador.title" />
									</td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td>
							<table border="0" align="center" cellpadding="0" cellspacing="0">
								<tr>
									<td>
										<table border="0" cellpadding="0" cellspacing="0"
											align="center">
											<tr>
												<td >
													<table width="100%">
														<tr>
															<td class="SubTit">
																<bean:message key="persona.tperson" />
																<span class="Estilo3"> *</span>
															</td>
														</tr>
													</table>
													<table border ="0">
														<tr>
															<td height="30" class="datos">
																<bean:message key="domicilio.estado" />
																<br>
															</td>
															<td>
																<html:select property="cboEstado" styleId="cboEstado"
																	onchange="jsCdByEdo(this)" styleClass="etiquetaprinc"
																	style="Width:180px;;">
																	<html:option key="seleccionar" value="0"></html:option>
																	<html:optionsCollection property="listaEstado"
																		label="descripcion" value="clave" />
																</html:select>
															</td>
															<td class="datos">
																<bean:message key="domicilio.ciudad" />
															</td>
															<td>
																<html:select property="cboCiudad" styleId="cboCiudad"
																	onchange="" styleClass="etiquetaprinc"
																	style="Width:220px;;">
																	<html:optionsCollection property="listaCiudad"
																		label="descripcion" value="clave" />
																</html:select>
															</td>
															<td align="right" class="datos"> <bean:message key="domicilio.cp"/> </td>
															<td>
															<html:text property="codPost" size="5"
																	title="Codigo Postal" maxlength="5"
																	styleId="codPost"  />
															</td>
															<td align="right" class="datos"><bean:message key="persona.pfisica" />
															</td>
															<td>
																<html:radio property="tipoPersona" styleId="tpPerson"
																	value="1" onclick="jsTars();jsPlanes();jsAgregarPlusKey(false);" />
															</td>
															<td align="right" class="datos"><bean:message key="persona.pmoral" />
															</td>
															<td>
																
																<html:radio property="tipoPersona" styleId="tpPerson"
																	value="2" onclick="jsMoral();jsTars();jsPlanes();jsAgregarPlusKey(false);" />
															</td>
															<td width="10%" class="datos">
																<bean:message key="persona.fnac" />
															</td>
															<td width="19%">
															<div id="divFnac" style="display: none;" >
																<html:text property="txtFechaNacimiento" size="13"
																	title="Fecha Nacimiento" maxlength="10"
																	styleId="txtFechaNacimiento" readonly="true"
																	onblur="jsDeshabilita();" />
																&nbsp;
																<a
																	href="javascript:jsVerifyAge(document.frmSimulaCotiza.txtFechaNacimiento,'<%=request.getContextPath()%>/general/','false');">
																	<IMG vaalt="Indicar la fecha" align="absmiddle"
																		border="0" id="imgCalendario1"
																		src="<%=request.getContextPath()%>/images/calendar.gif">
																</a>
																<span class="Estilo3">*</span>
																
															</div>
															<div id="divDateP" style="display: block;" >
																	<p><input type="text" id="datepicker" readonly="readonly"></p>
															</div>	

															</td>
														</tr>
													</table>
													<table width="100%">
														<tr>
															<td class="SubTit">
																<bean:message key="vehiculo.title" />
																<span class="Estilo3"> *</span>
															</td>
														</tr>
													</table>
													<table width="30%" >
														<tr>
															</td>
															<td class="datos">
																Murguia 
																<html:radio property="radBroker" styleId="radBroker"
																	value="4" onclick="jsMuestraUSo(this)" />
															</td>
															<td class="datos" >
																Lorant
																<html:radio  property="radBroker" styleId="radBroker" 
																	value="2" onclick="jsMuestraUSo(this)" /></td> 
															<!--  
															<td class="datos">
																Mapfre
																<html:radio property="radBroker" styleId="radBroker"
																	value="1" onclick="jsMuestraUSo(this)" />
															</td>
															-->
														</tr>
													</table>
													<table border="0">
														<tr>
															<td>
																Nuevo
																<html:radio property="radUsado" styleId="radUsado"
																	value="N" onclick="jsTars();jsConsultaGarantiaEstetica();jsAgregarPlusKey(false);jsInicializaCeroDeducible();" />
															</td>
															<td>
																Usado
																<html:radio property="radUsado" styleId="radUsado"
																	value="S" onclick="jsTars();jsConsultaGarantiaEstetica();jsAgregarPlusKey(false);jsInicializaCeroDeducible();" />
															</td>

															<td class="datos">
																<bean:message key="vehiculo.ffact" />
															</td>
															<td colspan="" nowrap="nowrap">
																<html:text property="txtFechFactura" size="13"
																	title="Fecha Factura" maxlength="10"
																	styleId="txtFechFactura" readonly="true" />
																&nbsp;
																<a
																	href="javascript:MuestraCalendario(document.frmSimulaCotiza.txtFechFactura,'<%=request.getContextPath()%>/general/','false');document.frmSimulaCotiza.txtFechFactura.focus();">
																	<IMG vaalt="Indicar la fecha" align="absmiddle"
																		border="0"
																		src="<%=request.getContextPath()%>/images/calendar.gif">
																</a>
															</td>
														</tr>
														<tr>
															<td height="20" class="datos">
																<bean:message key="vehiculo.ramo" />
																<br>
															</td>
															<td>
																<html:select property="cboRamo" styleId="cboRamo"
																	onchange="jsYearByRamo(this)"
																	styleClass="etiquetaprinc" style="Width:250px;;">
																	<html:option key="seleccionar" value="0"></html:option>
																	<html:optionsCollection property="listaRamo"
																		label="descripcion" value="clave" />
																</html:select>
															</td>
															<td height="20" class="datos">
																<bean:message key="vehiculo.tvehi" />
																<br>
															</td>
															<td>
																<html:select property="cboTipoVehiculo"
																	styleId="cboTipoVehiculo" onchange="jsCargaUso(this)"
																	styleClass="etiquetaprinc" style="Width:250px;;">
																	<html:optionsCollection property="listaTipoVehiculo"
																		label="descripcion" value="clave" />
																</html:select>
															</td>
															<td class="datos">
																<bean:message key="catunidades.anio" />
																&nbsp; &nbsp;
															</td>
															<td>
																<html:select property="cboAnio" styleId="cboAnio"
																	onchange="jsMarcaByYear(this);jsTars();"
																	styleClass="etiquetaprinc" style="Width:100px;;">
																	<html:optionsCollection property="listaAnio"
																		label="descripcion" value="clave" />
																</html:select>
															</td>
														</tr>
														<tr>

															<td height="20" class="datos">
																<bean:message key="ConsultaD.marca" />
																<br>
															</td>
															<td>
																<html:select property="cboMarca" styleId="cboMarca"
																	onchange="jsModelsByMarca(this)"
																	styleClass="etiquetaprinc" style="Width:250px;;">
																	<html:optionsCollection property="listaMarca"
																		label="descripcion" value="clave" />
																</html:select>
															</td>
															<td class="datos">
																<bean:message key="ConsultaD.modelo" />
															</td>
															<td>
																<html:select property="cboModelo" styleId="cboModelo"
																	styleClass="etiquetaprinc" style="Width:250px;;">
																	<html:optionsCollection property="listaModelo"
																		label="descripcion" value="clave" />
																</html:select>
															</td>

															<td class="datos" colspan="2">
																<div id="dvUso" style="display: block;">
																	Uso &nbsp; &nbsp;&nbsp;
																	<html:select property="cboUso" styleId="cboUso"
																		onchange="jsTars()" styleClass="etiquetaprinc"
																		style="Width:150px;;">
																	</html:select>
																</div>
															</td>
														</tr>
													</table>
													
													
													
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
																								<td class="datos" border="0" width="30%">
																									 Poliza Multianual
																								</td>
																								<td border="0">
																									<html:radio property="isTipoSeguro"
																										title="Poliza por todo el credito"
																										style="vertical-align:bottom"
																										onclick="removerAnualidadesAdelantadas(this);"
																										value="MULTIANUAL" />
																								</td>
																							</tr>

																							<tr>
																								<td class="datos" width="30%">
																									Poliza Anual
																								</td>
																								<td>
																									<html:radio property="isTipoSeguro"
																										title="Poliza por un anio"
																										style="vertical-align:bottom" value="ANUAL" />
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
																							
																							<logic:equal name="frmSimulaCotiza" property="apagarAnualNivelado" value="ACTIVO">								
																							<tr>
																								<td class="datos" width="30%">
																									Anual Nivelado
																								</td>
																								<td>
																									<html:radio property="isTipoSeguro"
																										title="Poliza virtuales anuales"
																										style="vertical-align:bottom" 
																										onclick="validaCambioRadio(this);removerAnualidadesAdelantadas(this);" 
																										value="ANUAL_NIVELADO"/>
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
														</table>
													
													
													
													<table width="100%">
														<tr>
															<td class="SubTit">
																<bean:message key="cotizacion.tcondicion" />
																<span class="Estilo3"> *</span>
															</td>
														</tr>
													</table>
													<table width="100%" border="0">
														<tr>
															<td width="10%" class="datos">
																<bean:message key="cattarifas.nombre" />
															</td>
															<td width="20%">
																<html:select property="tarifas" styleId="tarifas"
																	style="Width:300px;"
																	onchange="jsTarifas();">

																	<html:option key="seleccionar" value="0"></html:option>
																	<html:optionsCollection property="listaTarifas"
																		label="descripcion" value="clave" />
																</html:select>
															</td>
															<td width="9%" class="datos">
																<bean:message key="calculaMoratorios.plazoLabel" />
															</td>
															<td colspan="2" width="15%">
																<div id="plIni">
																	<bean:write name="frmSimulaCotiza" property="iniPlazo" />
																</div>
																-
																<html:text property="meses" styleId="meses"
																	maxlength="2" size="3"
																	onchange="jsPlazo(this);"
																	onblur="validaPlazoAnualidadNivelada(this)"
																	title="Plazo de la Operación" />
																-
																<div id="plFin">
																	<bean:write name="frmSimulaCotiza" property="finPlazo" />
																</div>
															</td>
															<td width="10%" class="datos">
																<bean:message key="simuladorP.iva" />
															</td>
															<td width="10%">
																<html:select property="iva" styleId="iva"
																	style="Width:60px;">

																	<html:optionsCollection property="listaIva"
																		label="descripcion" value="clave" />
																</html:select>
															</td>
														</tr>
														<tr>
															<td width="11%" class="datos">
																Importe Unidad
															</td>
															<td width="17%">
																<html:text property="importe" styleId="importe"
																	size="12" maxlength="11"
																	onchange="jsChInsura();jsAuto();"
																	onfocus="this.value=strQuitaComas(this.value)" />
															</td>
															<td width="11%" class="datos">
																Enganche:
															</td>
															<td width="19%" colspan="2" nowrap="nowrap">
																<html:text property="perEnganche" styleId="perEnganche"
																	maxlength="7" 
																	size="8" onchange="jsEnga(1);" />
																% &oacute; $
																<html:text property="impEnganche" size="12"
																	styleId="impEnganche"
																	onfocus="this.value=strQuitaComas(this.value);"
																	onchange="jsEnga(2);jsAuto();" />
															</td>
															<td width="19%">
																<a href="#" type="button" class="boton"
																	id="btnModificar" onclick="jsInsura()">Cotizar
																	seguros</a>
															</td>
															<td>
																<html:hidden property="idCotizacion" />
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
													</table>
													<table width="100%" border="0">
														<tr>
															<td colspan="8" class="SubTit">
																<bean:message key="ConsultaD.totalfinancear" />
															</td>
														</tr>
														<tr>
															<td width="60%">
																<table id="acsFinan" border ="0">
																	<tr>
																		<td width="25%" align="center"  class="datos">
																			Concepto
																		</td>
																		<td width="20%" align="center" class="datos">
																			Monto
																		</td>
																		<td width="25%" align="center" class="datos">
																			Financiar
																		</td>
																		<td width="30%" align="center" class="datos">
																			Excluir monto
																		</td>
																	</tr>
																	<logic:iterate id="accFinan" name="frmSimulaCotiza"
																		property="listAccFinan"
																		type="finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean"
																		indexId="inx">
																		<!-- se valida temporalmente para no agragar por el momento cero deducible-->
																		<logic:notEqual name="accFinan" property="catTiposPago.idTipoPago" value="4">
																		
																			<tr>
																				<!-- COLUMNA 1 -->
																				<td>
																					<c:if test="${frmSimulaCotiza.banSeguroVidaIntegrado == false }">
																						<bean:write  name="accFinan"  property="catAccesoriosFinanciados.descripcion" />
																					</c:if>
																					<c:if test="${frmSimulaCotiza.banSeguroVidaIntegrado == true && accFinan.catAccesoriosFinanciados.fusionado == null}">
																						<bean:write  name="accFinan"  property="catAccesoriosFinanciados.descripcion" />	
																					</c:if>
																					<c:if test="${frmSimulaCotiza.banSeguroVidaIntegrado == true && accFinan.catAccesoriosFinanciados.fusionado != null}">
																						<div id="hideLeyenda" style="display:none;">
																<!-- 							AQUI DESPLEGAR ELEMENTOS DE COLUMNA 3 PARA OTROS ACCESORIOS -->
																							&nbsp;PRESENTE
																						</div>
																					</c:if>
<%-- 																					<bean:write name="accFinan" property="catAccesoriosFinanciados.descripcion" /> --%>
																					<html:hidden name="accFinan" property="catTiposPago.idTipoPago" indexed="true" />
																					<html:hidden name="accFinan" property="catAccesoriosFinanciados.descripcion" indexed="true" />
																					<html:hidden name="accFinan" property="catAccesoriosFinanciados.calculado" indexed="true" />
																					<html:hidden name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" indexed="true" />
																					<html:hidden name="accFinan" property="catAccesoriosFinanciados.fusionado" indexed="true" />
																				</td>
																				<!-- monto calculado para externo 8  -->
																				<!-- COLUMNA 2 -->
																				<td>
																					<c:if test="${accFinan.catAccesoriosFinanciados.idAccesorioFinanciado  == 2}">
																						<c:if test="${frmSimulaCotiza.banSeguroVidaIntegrado  eq true}">
																							<html:hidden name="accFinan" property="monto" styleId="monto" indexed="true" onblur="jsCalMontos();"  />						
																							<html:text name="frmSimulaCotiza" property="txtMontoSeguroVidaIntegrado" styleId="txtMontoSeguroVidaIntegrado" indexed="true" size="12"/>
																						</c:if>
																						<c:if test="${frmSimulaCotiza.banSeguroVidaIntegrado == false }">
																							<html:hidden name="frmSimulaCotiza" property="txtMontoSeguroVidaIntegrado" styleId="txtMontoSeguroVidaIntegrado" indexed="true"  />
																							<logic:equal name="accFinan" property="catAccesoriosFinanciados.calculado" value="0">
		<!-- 																					accesorios 6,7 y 8 -->
																								<logic:notEqual name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" value="4" >
																									<html:text name="accFinan" property="monto" styleId="monto"
																										indexed="true" size="12" maxlength="11"
																										onkeypress="" readonly="false"
																										onfocus="this.value=strQuitaComas(this.value)"
																										onchange="jsLimpiarSeguroAuto();jsCalMontos(1);" />
																								</logic:notEqual>
																							
																							</logic:equal>
																						 	<!-- monto calculado para auto y vida 3 y 2  -->
																							<logic:equal name="accFinan"	property="catAccesoriosFinanciados.calculado" value="1">
			<!-- 																					accesorios 1,2,3,4,5 y 9  -->
																									<html:text name="accFinan" property="monto" styleId="monto"
																										indexed="true" 
																										readonly="true" 
																										size="12" 
																										onfocus="this.value=strQuitaComas(this.value)"
																										onchange="jsCalMontos(1);" />		
																								
																							</logic:equal>
																						</c:if>	
																					</c:if>
																					<c:if test="${accFinan.catAccesoriosFinanciados.idAccesorioFinanciado  != 2}">
																						<c:if test="${frmSimulaCotiza.banSeguroVidaIntegrado == false }">
																							<logic:equal name="accFinan" property="catAccesoriosFinanciados.calculado" value="0">
	<!-- 																						accesorios 6,7 y 8 -->
																								<logic:notEqual name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" value="4" >
																										<html:text name="accFinan" property="monto" styleId="monto"
																											indexed="true" size="12" maxlength="11"
																											onkeypress="" readonly="false"
																											onfocus="this.value=strQuitaComas(this.value)"
																											onchange="jsLimpiarSeguroAuto();jsCalMontos(1);" />
																								</logic:notEqual>
																									
																							</logic:equal>
																						 	<!-- monto calculado para auto y vida 3 y 2  -->
																							<logic:equal name="accFinan"	property="catAccesoriosFinanciados.calculado" value="1">
			<!-- 																					accesorios 1,2,3,4,5 y 9  -->
																									<html:text name="accFinan" property="monto" styleId="monto"
																										indexed="true" 
																										readonly="true" 
																										size="12" 
																										onfocus="this.value=strQuitaComas(this.value)"
																										onchange="jsCalMontos(1);" />		
																								
																							</logic:equal>	
																						</c:if>
																						<logic:equal name="frmSimulaCotiza" property="banSeguroVidaIntegrado" value="true" >
																							<logic:present name="accFinan" property="catAccesoriosFinanciados.fusionado" >
																								<html:hidden  name="accFinan" property="monto" styleId="monto" indexed="true" />		
																							</logic:present>
																							<logic:notPresent name="accFinan" property="catAccesoriosFinanciados.fusionado">
																								<logic:equal name="accFinan" property="catAccesoriosFinanciados.calculado" value="0">
				<!-- 																					accesorios 6,7 y 8 -->
																									<logic:notEqual name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado" value="4" >
																										<html:text name="accFinan" property="monto" styleId="monto"
																											indexed="true" size="12" maxlength="11"
																											onkeypress="" readonly="false"
																											onfocus="this.value=strQuitaComas(this.value)"
																											onchange="jsLimpiarSeguroAuto();jsCalMontos(1);" />
																									</logic:notEqual>
																									
																								</logic:equal>
																							 	<!-- monto calculado para auto y vida 3 y 2  -->
																								<logic:equal name="accFinan"	property="catAccesoriosFinanciados.calculado" value="1">
				<!-- 																					accesorios 1,2,3,4,5 y 9  -->
																										<html:text name="accFinan" property="monto" styleId="monto"
																											indexed="true" 
																											readonly="true" 
																											size="12" 
																											onfocus="this.value=strQuitaComas(this.value)"
																											onchange="jsCalMontos(1);" />		
																									
																								</logic:equal>	
																							</logic:notPresent>
																						</logic:equal>
																					</c:if>
																				</td>
																				<!-- COLUMNA 3 -->
																				<td align="center">
																					<c:if test="${frmSimulaCotiza.banSeguroVidaIntegrado == false }">
																						<logic:equal name="accFinan" property="catTiposPago.idTipoPago" value="1">
																							<html:checkbox name="accFinan" property="finan" styleId="finan" value="S" indexed="true" onclick="jsCalMontos(1);" />
																							<html:hidden name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"indexed="true" />
																							<bean:write name="accFinan" property="labelFinan" />
																						</logic:equal>
																						<logic:equal name="accFinan" property="catTiposPago.idTipoPago" value="2">
									      														NO<html:hidden name="accFinan"
																								property="catAccesoriosFinanciados.idAccesorioFinanciado"
																								indexed="true" />
																						</logic:equal>
																						<logic:equal name="accFinan" property="catTiposPago.idTipoPago" value="3">
									      														SI<html:hidden name="accFinan"
																								property="catAccesoriosFinanciados.idAccesorioFinanciado"
																								indexed="true" />
																						</logic:equal>
																						<logic:equal name="accFinan" property="catTiposPago.idTipoPago" value="4">
																							<html:select name="accFinan"
																								property="catAccesoriosFinanciados.idAccesorioFinanciado">
																							</html:select>
																						</logic:equal>
																						<logic:equal name="accFinan" property="catTiposPago.idTipoPago" value="5">
																							<html:select name="accFinan" property="proveedor" styleId="provLocaliza"
																								indexed="true"
																								onchange="jsPgLocProv(this, '${accFinan.catAccesoriosFinanciados.idAccesorioFinanciado}','${accFinan.catAccesoriosFinanciados.calculado}');">
																								<html:option key="seleccionar" value="0"></html:option>
																								<html:optionsCollection name="accFinan"
																									property="proveedores" label="descripcion"
																									value="clave" />
																							</html:select>
																						</logic:equal>
																					</c:if>
																					<c:if test="${frmSimulaCotiza.banSeguroVidaIntegrado == true && accFinan.catAccesoriosFinanciados.fusionado == null}">
																						<logic:equal name="accFinan" property="catTiposPago.idTipoPago" value="1">
																							<html:checkbox name="accFinan" property="finan" styleId="finan" value="S" indexed="true" onclick="jsCalMontos(1);" />
																							<html:hidden name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"indexed="true" />
																							<bean:write name="accFinan" property="labelFinan" />
																						</logic:equal>
																						<logic:equal name="accFinan" property="catTiposPago.idTipoPago" value="2">
									      														NO<html:hidden name="accFinan"
																								property="catAccesoriosFinanciados.idAccesorioFinanciado"
																								indexed="true" />
																						</logic:equal>
																						<logic:equal name="accFinan" property="catTiposPago.idTipoPago" value="3">
									      														SI<html:hidden name="accFinan"
																								property="catAccesoriosFinanciados.idAccesorioFinanciado"
																								indexed="true" />
																						</logic:equal>
																						<logic:equal name="accFinan" property="catTiposPago.idTipoPago" value="4">
																							<html:select name="accFinan"
																								property="catAccesoriosFinanciados.idAccesorioFinanciado">
																							</html:select>
																						</logic:equal>
																						<logic:equal name="accFinan" property="catTiposPago.idTipoPago" value="5">
																							<html:select name="accFinan" property="proveedor" styleId="provLocaliza"
																								indexed="true"
																								onchange="jsPgLocProv(this, '${accFinan.catAccesoriosFinanciados.idAccesorioFinanciado}','${accFinan.catAccesoriosFinanciados.calculado}');">
																								<html:option key="seleccionar" value="0"></html:option>
																								<html:optionsCollection name="accFinan"
																									property="proveedores" label="descripcion"
																									value="clave" />
																							</html:select>
																						</logic:equal>
																					</c:if>
																					<c:if test="${frmSimulaCotiza.banSeguroVidaIntegrado == true && accFinan.catAccesoriosFinanciados.fusionado != null}">
																						<div id="hideLeyenda" style="display:none;">
																<!-- 							AQUI DESPLEGAR ELEMENTOS DE COLUMNA 3 PARA OTROS ACCESORIOS -->
																							&nbsp;PRESENTE
																						</div>
																					</c:if>
																				</td>
																				<!-- COLUMNA 4 -->
																				<td align="left">
																					<c:if test="${frmSimulaCotiza.banSeguroVidaIntegrado == false }">
																						<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
																										value="9" >
																					 		&nbsp;
																							<botonTag:imageLink img="trash.gif" action="ASISTENCIA INTEGRAL" id="EXCLUIR BENEFICIA" call="JavaScript:jsExcluyeBenef();" 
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
																					 		
																							<botonTag:imageLink img="trash.gif" action="PLUS KEY" id="PLUS KEY" call="JavaScript:jsAgregarPlusKey(true);" 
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
																						<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
																										value="14" >
																							<botonTag:imageLink img="trash.gif" action="ASIST FUNERARIA" id="ASISTFUNERARIA" call="JavaScript:jsAgregarMontoFunerario(true);" 
																								key="btnExluyeFunerario"  />	
																						</logic:equal>
																						<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
																										value="15" >
																					 		<a href="JavaScript:jsAgregarCarCover();"> 
																					 			&nbsp;<IMG alt="Asigna / desasigna monto" width="23px" align="middle" border="0"
																								src="<%=request.getContextPath()%>/images/trash.gif">
																							</a>CAR COVER
																						</logic:equal>	
																					</c:if>
																					<c:if test="${frmSimulaCotiza.banSeguroVidaIntegrado == true && accFinan.catAccesoriosFinanciados.fusionado == null}">
																						<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
																										value="9" >
																					 		&nbsp;
																							<botonTag:imageLink img="trash.gif" action="ASISTENCIA INTEGRAL" id="EXCLUIR BENEFICIA" call="JavaScript:jsExcluyeBenef();" 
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
																					 		
																							<botonTag:imageLink img="trash.gif" action="PLUS KEY" id="PLUS KEY" call="JavaScript:jsAgregarPlusKey(true);" 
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
																						<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
																										value="14" >
																							<botonTag:imageLink img="trash.gif" action="ASIST FUNERARIA" id="ASISTFUNERARIA" call="JavaScript:jsAgregarMontoFunerario(true);" 
																								key="btnExluyeFunerario"  />	
																						</logic:equal>
																						<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
																										value="15" >
																					 		<a href="JavaScript:jsAgregarCarCover();"> 
																					 			&nbsp;<IMG alt="Asigna / desasigna monto" width="23px" align="middle" border="0"
																								src="<%=request.getContextPath()%>/images/trash.gif">
																							</a>CAR COVER
																						</logic:equal>	
																					</c:if>
																					<c:if test="${frmSimulaCotiza.banSeguroVidaIntegrado == true && accFinan.catAccesoriosFinanciados.fusionado != null}">
																						<div id="hideLeyenda" style="display:none;">
																<!-- 							AQUI DESPLEGAR ELEMENTOS DE COLUMNA 3 PARA OTROS ACCESORIOS -->
																							&nbsp;PRESENTE
																						</div>
																					</c:if>
																				</td>
																			</tr>
																		</logic:notEqual>
																	</logic:iterate>
															
																</table>
																
																	<logic:iterate id="accFinan" name="frmSimulaCotiza" property="listAccFinan"
																		type="finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean"
																		indexId="inx">
																		<logic:equal name="accFinan" property="catAccesoriosFinanciados.idAccesorioFinanciado"
																									value="9" >
																				<logic:notEqual name="accFinan" property="catTiposPago.idTipoPago" value="4">
																					<div id="dvAsistencia" style="display: block;"> 
																						<table border ="0">
																							<tr>		
																								<td colspan="4" >&nbsp;</td>
																							</tr>
																							<tr>
																								<td width="42%">
																									    	Asistencia Integral (Mensual)																	    </td>			
																								<td colspan="2" width="30%">
																											<html:text size="12" property="montoBeneficiaMensual"
																													styleId="montoBeneficiaMensual" readonly="true" />
																										</td>
																										<td> &nbsp;
																								</td>
																								<td></td>
																							</tr>	
																						</table>	
																					</div>
																					</logic:notEqual>
																					<logic:equal name="accFinan" property="catTiposPago.idTipoPago" value="4">
																					<div id="dvAsistencia" style="display: none;"> 
																						<table border ="0">
																							<tr>		
																								<td colspan="4" >&nbsp;</td>
																							</tr>
																							<tr>
																								<td width="42%">
																									    	Asistencia Integral (Mensual)																	    </td>			
																								<td colspan="2" width="30%">
																											<html:text size="12" property="montoBeneficiaMensual"
																													styleId="montoBeneficiaMensual" readonly="true" />
																										</td>
																										<td> &nbsp;
																								</td>
																								<td></td>
																							</tr>	
																						</table>	
																					</div>
																					</logic:equal>
																			</logic:equal>
																	</logic:iterate>
															</td>
															<td width="40%">
																<table>
																	<tr>
																		<td align="center"></td>
																		<td class="datos">
																			Pago Inicial
																		</td>
																		<td>
																			<html:text size="12" property="pagoInicial"
																				styleId="pagoInicial" readonly="true" />
																		</td>
																		<td align="center"></td>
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
																		<td align="center"></td>
																	</tr>
																	<tr>
																		<td> <html:hidden property="comisioInterIva"/></td>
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
													<div id="variante" />
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr>
									<td>
										<table width="95%" height="54">
											<tr>
												<td width="84%" class="Estilo3" align="center">
													<div align="center" id="div_extra" style="display: none;">
														<label id="lblExtraordinarios"></label>
													</div>
												</td>
											</tr>

											<tr>
												<td width="80%">
													&nbsp;
												</td>
												<td width="18%">
													<a href="#" type="button" class="boton" id="btnModificar"
														onclick="jsPrint()">Imprimir PDF</a>
												</td>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
				<html:hidden property="op" />
				<html:hidden property="paysTp" />
				<html:hidden property="textra" />
				<html:hidden property="tconf" />
				<html:hidden property="urlCotiza" />
				<html:hidden property="habilita" styleId="habilita"/>
				<html:hidden name="frmSimulaCotiza" property="montoSubsecuentes" styleId="montoSubsecuentes" />
				<html:hidden name="frmSimulaCotiza" property="apagarAnualNivelado" styleId="apagarAnualNivelado"/>
				<html:hidden name="frmSimulaCotiza" property="isTipoSeguro" styleId="isTipoSeguro"/>
				<html:hidden name="frmSimulaCotiza" property="banSeguroVidaIntegrado" styleId="banSeguroVidaIntegrado" />
				<html:hidden name="frmSimulaCotiza" property="txtMontoAsistFuneraria" styleId="txtMontoAsistFuneraria" />
				<html:hidden name="frmSimulaCotiza" property="montoSeguroVida"   styleId="montoSeguroVida"/>
				<html:hidden name="frmSimulaCotiza" property="plazoSegMaxVida" styleId="plazoSegMaxVida" />
				<html:hidden name="frmSimulaCotiza" property="excepcionEdadVida" styleId="excepcionEdadVida" />
			</html:form>
		</div>
	</body>
</html>