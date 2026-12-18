<%@ page contentType="text/html; charset=iso-8859-1" language="java" errorPage=""%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%
	response.setHeader("Cache-Control", "no-cache");
	response.setHeader("Cache-Control", "no-store");
	response.setHeader("Pragma", "no-cache");
	response.setDateHeader("Expires", 0);
%>

<html:html>
<head>
<title>:: FINANMADRID :: Apertura</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script type="text/javascript" src="<%=request.getContextPath()%>/media/scripts/catalogos/ventanasApertura.js"></script>
<script src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" />
<script type="text/javascript"	src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<link rel="stylesheet" type="text/css"	href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />
<script src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'>
</script><link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/apertura.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>


<logic:notEqual name="frmInfLaboral" property="msg" value="">
		<script>
	alert('<bean:write name="frmInfLaboral" property="msg"/>');</script>
</logic:notEqual>
	     <script>

function jsVerificarF5(){
	var tecla=window.event.keyCode;
		if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
	}
}
	     
	     
var windFact;
function showVentana() {
	if (windFact) {
		windFact.show();
	}
	if (!windFact) {
		document.getElementById('tbEmpAnt').style.display = "block"
		windFact = generateWin('direccionAnte', 'panel', 800, 630);
		windFact.show();
	}
}

function js_Load() {
	Habilitacombo(document.frmInfLaboral.cboEstado, false);
	Habilitacombo(document.frmInfLaboral.cboCiudad, false);
	Habilitacombo(document.frmInfLaboral.cboEstadoEmpAnt, false);
	Habilitacombo(document.frmInfLaboral.cboCiudadEmpAnt, false);
	//Habilitacombo(document.frmInfLaboral.cboEstadoDomiFiscal, false);
	//Habilitacombo(document.frmInfLaboral.cboCiudadDomiFiscal, false);
	
	btnAntEmpleo();
	
}


function jsValidarNombreJefe(){
	var nombreJefeInmediatoDato =  document.getElementById('nombreJefeInmediato').value;
	var aniosAntiguedad =  document.getElementById('txtAntigLaboralAnio').value;
	var mesess =  document.getElementById('txtAntigLaboral').value;
		if(aniosAntiguedad > 1){
			if(nombreJefeInmediatoDato == ""){
			}else{
				document.getElementById('nombreJefeInmediato').value = "";
			}
		}
	
}


function jsGuardar(opt, empleoAnterior) {
	
	var nombreJefeInmediatoDato =  document.getElementById('nombreJefeInmediato').value;
	var aniosAntiguedad =  document.getElementById('txtAntigLaboralAnio').value;
	var mesess =  document.getElementById('txtAntigLaboral').value;
	//
	if(aniosAntiguedad < 1 && mesess < 1){
		if(nombreJefeInmediatoDato == ""){
			alert('Ingresa el nombre del jefe anterior');
				return;
		}
	}

	
	if(aniosAntiguedad > 1){
			if(nombreJefeInmediatoDato == ""){
			}else{
				document.getElementById('nombreJefeInmediato').value = "";
			}
	}
	
	
	
	if (empleoAnterior == false) {
		
		if (jsValidarRequeridos(
				"cboEmpleoInegi,cboActividadCnbv,cboProfesion,txtInicioLaboral,txtContratoActual, cboTipoContrato, txtPuesto, txtEmpresa, "
						+ "cboGiroEmpresa, txtActEmpresa, cboCalle, txtCalle, txtNoExt, txtCP, cboColonia, txtLada1, txtTelefono1,comboRegimenFiscal",
				document.frmInfLaboral)) {
	   
			//verifica Fax
			if (((frmInfLaboral.txtLada2.value.length > 0 && frmInfLaboral.txtTelefono2.value.length > 0) || (frmInfLaboral.txtLada2.value.length == 0 && frmInfLaboral.txtTelefono2.value.length == 0)) == false) {
				alert("Debe Ingresar Todos los Datos del Fax");
				return;
			}
			var anios = frmInfLaboral.txtAntigLaboralAnio.value;
	 	    var mesess = frmInfLaboral.txtAntigLaboral.value;
	 			
			if (parseInt(anios) <= 1 && parseInt(mesess)< 1  || parseInt(anios) < 1 && parseInt(mesess)> 1) {
				
				
				if (jsValidarRequeridosDes(
						"txtEmpresaEmpAnt, txtPuestoEmpAnt",
						"Empresa del empleo anterior, Puesto del empleo anterior",
						frmInfLaboral)) {
					if (!jsValidarRequeridosDes(
							"cboCalleEmpAnt, txtCalleEmpAnt, txtNoExtEmpAnt, txtCPEmpAnt, cboColoniaEmpAnt,"
									+ "txtLadaEmpAnt, txtTelefonoEmpAnt, txtAntigLaboralEmpAnt",
							"Calle empleo anterior,Calle empleo anterior,Domicilio empleo anterior(número),Domicilio empleo anterior(CP),Domicilio empleo anterior(colonia), Telefono empleo anterior(lada),Telefono empleo anterior(telefono),Antigüedad empleo anterior",
							frmInfLaboral)) {
						return;
					}
				} else {
					return
				}
			}
			
			Habilitacombo(document.frmInfLaboral.cboEstado, true);
			Habilitacombo(document.frmInfLaboral.cboCiudad, true);
			Habilitacombo(document.frmInfLaboral.cboEstadoEmpAnt, true);
			Habilitacombo(document.frmInfLaboral.cboCiudadEmpAnt, true);
			//Habilitacombo(document.frmInfLaboral.cboEstadoDomiFiscal, true);
			//Habilitacombo(document.frmInfLaboral.cboCiudadDomiFiscal, true);

			
			frmInfLaboral.op.value = opt;
			
			mostrarMascara();
			frmInfLaboral.submit();
		}
	} else {
		
		if (jsValidarRequeridosDes("txtEmpresaEmpAnt, txtPuestoEmpAnt",
				"Empresa del empleo anterior, Puesto del empleo anterior",
				frmInfLaboral)) {
			
			if (jsValidarRequeridosDes(
					"cboCalleEmpAnt, txtCalleEmpAnt, txtNoExtEmpAnt, txtCPEmpAnt, cboColoniaEmpAnt,"
							+ "txtLadaEmpAnt, txtTelefonoEmpAnt, txtAntigLaboralEmpAnt",
					"Calle empleo anterior,Calle empleo anterior,Domicilio empleo anterior(número),Domicilio empleo anterior(CP),Domicilio empleo anterior(colonia), Telefono empleo anterior(lada),Telefono empleo anterior(telefono),Antigüedad empleo anterior",
					frmInfLaboral)) {
				windFact.hide();
				return;
			}
		}
		
		
	}
	
}

function calculaEdad(txtFecha) {
if (txtFecha.value != ''){
		      var strFechaIni = "<%=(String) session.getAttribute("fNac")%>";
		      if(calcula_antiguedad(txtFecha.value,strFechaIni)<=16) {    
		        alert('verificar inicio laboral');
		        txtFecha.value = '';
		        txtContratoActual.value = '';
		        return false;
		      } else return true;
		    }    
}

function isMin(fContra) {
		  var dContra = fContra.value.split("/");
		  if(frmInfLaboral.txtInicioLaboral.value == "")
		  {
		     alert("Verificar inicio laboral.");
		     frmInfLaboral.txtInicioLaboral.value = "";
		     frmInfLaboral.txtContratoActual.value = "";
		     frmInfLaboral.txtAntigLaboral.value = "";
		     jsValidaAntEmpleo();
		     return false;
		  }
		  var dIniLab = frmInfLaboral.txtInicioLaboral.value.split("/");
		
		  var yContra =dContra[2] + dContra[1] + dContra[0];
		  var yIniLab =dIniLab[2] + dIniLab[1] + dIniLab[0];
		  
		  if(yContra < yIniLab)
		  {
		     alert("Verificar inicio de contrato.");
		     fContra.value="";
		     frmInfLaboral.txtAntigLaboral.value = "";
		     jsValidaAntEmpleo();
		     return false;
		  }
		  calcularAniosMesesDias();
		  //calcula();
		  return true;
}

function calcula(){
		   var fecha1 = new fecha( document.frmInfLaboral.txtContratoActual.value ); 
		   var miFecha1 = new Date();
		   var miFecha2 = new Date(fecha1.anio, fecha1.mes, fecha1.dia);
		   var diferencia = miFecha1.getTime() - miFecha2.getTime();   
		   var dias = Math.ceil(diferencia / (1000 * 60 * 60 * 24 * 30.4375));
		   document.frmInfLaboral.txtAntigLaboral.value = dias;
		   document.frmInfLaboral.txtAntigLaboral.focus();  
		  return true;
}
		
function fecha( cadena ) {   
   var separador = "/"  
   if ( cadena.indexOf( separador ) != -1 ) {   
        var posi1 = 0   
        var posi2 = cadena.indexOf( separador, posi1 + 1 )   
        var posi3 = cadena.indexOf( separador, posi2 + 1 )   
        this.dia = cadena.substring( posi1, posi2 )   
        this.mes = cadena.substring( posi2 + 1, posi3 )   
        this.anio = cadena.substring( posi3 + 1, cadena.length )   
   } else {   
        this.dia = 0   
        this.mes = 0   
        this.anio = 0      
   }   
}

function winDomicilio(){
	
		if(!windFact){
  			document.getElementById('tbEmpAnt').style.display="block";
		windFact=generateWin('direccionAnte','panel',800,630);
	}	
}

function jsValidaAntEmpleo(){
	
	if (frmInfLaboral.txtAntigLaboralAnio.value != ""){
	    var anios = frmInfLaboral.txtAntigLaboralAnio.value;
	    var mesess = frmInfLaboral.txtAntigLaboral.value;
	    if(  (parseInt(anios) <= 1 && parseInt(mesess)< 1)  ||  (parseInt(anios) < 1 && parseInt(mesess)>= 1)   ){
			  winDomicilio();
	          windFact.show();
	          document.getElementById('btnEmpleoAnterior').style.display="block";
		}else{
			document.getElementById('btnEmpleoAnterior').style.display="none";
		}
	
	}
}
		
function btnAntEmpleo(){
	if (frmInfLaboral.txtAntigLaboralAnio.value != ""){
	    var anios = frmInfLaboral.txtAntigLaboralAnio.value;
	    var mesess = frmInfLaboral.txtAntigLaboral.value;

	    if( (parseInt(anios) <= 1 && parseInt(mesess)< 1)  ||  (parseInt(anios) < 1 && parseInt(mesess)>= 1)    ){
	          document.getElementById('btnEmpleoAnterior').style.display="block";
		}
	}
}

function jsValidaLongitudTel(aux) {
	  var digitos = 0;
	  var lada;
	  var telefono;
	
	  if(aux == 1 )
	  {
	     lada =  document.frmInfLaboral.txtLada1.value;
	     telefono =  document.frmInfLaboral.txtTelefono1.value;
	  }
	  if(aux == 2 )
	  {
	     lada =  document.frmInfLaboral.txtLada2.value;
	     telefono =  document.frmInfLaboral.txtTelefono2.value;
	     if(lada + telefono == "")
	     	return;
	  }
	  if(aux == 3 )
	  {
	     lada = frmInfLaboral.txtLadaEmpAnt.value;
	     telefono = frmInfLaboral.txtTelefonoEmpAnt.value;
	  }
	
	  lada = new String (lada);
	  lada = trim(lada);
	
	  telefono = new String (telefono);
	  telefono = trim(telefono);
	
	  digitos = Number(lada.length) + Number(telefono.length);
	
	  if(digitos != 10){
	    alert("Verifique: Lada y Telefono - Longitud Incorrecta")
	      if(aux == 1 ){
	     	document.frmInfLaboral.txtLada1.value = "";
	     	document.frmInfLaboral.txtTelefono1.value = "";
	        document.frmInfLaboral.txtLada1.focus();
	      }
	      if(aux == 2 ){
	        document.frmInfLaboral.txtLada2.value = "";
	        document.frmInfLaboral.txtTelefono2.value = "";
	        document.frmInfLaboral.txtLada2.focus();
	      }
	      if(aux == 3 ){
	        document.frmInfLaboral.txtLadaEmpAnt.value = "";
	        document.frmInfLaboral.txtTelefonoEmpAnt.value = "";
	        document.frmInfLaboral.txtLadaEmpAnt.focus();
	      }
	      return false;
	  }
	return true;
}
		
function jsFMax(fecha) {
	if(fecha.value=="")
		return true;
	var fMax = "<%=(String) session.getAttribute("fNow")%>";
	var arFech = fecha.value.split("/");
	var vFech = arFech[2]*10000 + arFech[1]*100 + arFech[0] * 1;
	if(fMax>vFech) {
		 return true;
	}
	alert("verificar fecha");
	fecha.value="";
	frmInfLaboral.txtContratoActual.value = "";
	frmInfLaboral.txtAntigLaboral.value = "";
	jsValidaAntEmpleo();
	return false;
}
		
function jsInitWeb(pagWeb) {	
	if(pagWeb.value == "")
		return;
	urlData = pagWeb.value;
	pagWeb.value = "http://" + pagWeb.value
	if(pagWeb.value == "" ||!validarURL(pagWeb)) {
		pagWeb.focus();
	}
	pagWeb.value = urlData;
}
		
function calcula_antiguedad(fechaini,fecha){ 
    //calculo la fecha de hoy 
    hoy=new Date() 
    //alert(hoy) 
    //calculo la fecha que recibo 
    //La descompongo en un array 
    var array_fechaini = fechaini.split("/") 
    var array_fecha = fecha.split("/") 
    //si el array no tiene tres partes, la fecha es incorrecta 
    if (array_fecha.length!=3) 
       return false 

    //compruebo que los ano, mes, dia son correctos 
    var ano 
    ano = parseInt(array_fecha[2]); 
    if (isNaN(ano)) 
       return false 
    
    var ano2 
    ano2 = parseInt(array_fechaini[2]); 
    if (isNaN(ano2)) 
       return false 

    var mes 
    mes = parseInt(array_fecha[1]); 
    if (isNaN(mes)) 
       return false 
    
    var mes2 
    mes2 = parseInt(array_fechaini[1]); 
    if (isNaN(mes2)) 
       return false 

    var dia 
    dia = parseInt(array_fecha[0]); 
    if (isNaN(dia)) 
       return false 
    
    var dia2 
    dia2 = parseInt(array_fechaini[0]); 
    if (isNaN(dia2)) 
       return false 


    //si el año de la fecha que recibo solo tiene 2 cifras hay que cambiarlo a 4 
    if (ano<=99) 
       ano +=1900 

    //resto los años de las dos fechas 
    edad=ano2 - ano - 1; //-1 porque no se si ha cumplido años ya este año 

    //si resto los meses y me da menor que 0 entonces no ha cumplido años. Si da mayor si ha cumplido 
    if (mes2 + 1 - mes < 0) //+ 1 porque los meses empiezan en 0 
       return edad 
    if (mes2 + 1 - mes > 0) 
       return edad+1 

    //entonces es que eran iguales. miro los dias 
    //si resto los dias y me da menor que 0 entonces no ha cumplido años. Si da mayor o igual si ha cumplido 
    if (dia2 - dia >= 0) 
       return edad + 1 

    return edad 
}
		
		window.name="infLaboral";

function jsBuscaBanxico() {
  		frmInfLaboral.op.value ="ramo.Fisicas";
  		mostrarMascara();
  		frmInfLaboral.submit();
}

function validarCotizacion(tipoCartera) {
	apertura.validarCambioTipoCarteraEnSolicitudConCotizacion(document.getElementById('idProsOper').value, tipoCartera,
			function(result) {
				if(result) {
					alert("El criterio de aplicación de impuesto IVA es diferente para PF y para PFAE, se deberá cotizar nuevamente.");
				}
			}
		);
}

function calcularAniosMesesDias(){
	fechaGeneral = document.getElementById("txtContratoActual").value;
	anioZ = fechaGeneral.substring(6, 10);
	mesZ  = fechaGeneral.substring(3, 5);
	diaZ  = fechaGeneral.substring(0, 2);
	
	var fecha=anioZ+"-"+mesZ+"-"+diaZ;
	if(validate_fecha(fecha)==true){
	    var values=fecha.split("-");
        var dia = values[2];
        var mes = values[1];
        var ano = values[0];
 
        var fecha_hoy = new Date();
        var ahora_ano = fecha_hoy.getYear();
        var ahora_mes = fecha_hoy.getMonth()+1;
        var ahora_dia = fecha_hoy.getDate();
 
        var edad = (ahora_ano + 1900) - ano;
        if ( ahora_mes < mes )
        {
            edad--;
        }
        if ((mes == ahora_mes) && (ahora_dia < dia))
        {
            edad--;
        }
        if (edad > 1900)
        {
            edad -= 1900;
        }
 
        var meses=0;
        if(ahora_mes>mes)
            meses=ahora_mes-mes;
        if(ahora_mes<mes)
            meses=12-(mes-ahora_mes);
        if(ahora_mes==mes && dia>ahora_dia)
            meses=11;
 
        var dias=0;
        if(ahora_dia>dia)
            dias=ahora_dia-dia;
        if(ahora_dia<dia)
        {
            ultimoDiaMes=new Date(ahora_ano, ahora_mes, 0);
            dias=ultimoDiaMes.getDate()-(dia-ahora_dia);
        }
		if(edad>100){
		   document.frmInfLaboral.txtAntigLaboralAnio.value = 0;
		   document.frmInfLaboral.txtAntigLaboralAnio.focus();  
		   document.frmInfLaboral.txtAntigLaboral.value = meses;
		   document.frmInfLaboral.txtAntigLaboral.focus();  
		}else{
		   document.frmInfLaboral.txtAntigLaboralAnio.value = edad;
		   document.frmInfLaboral.txtAntigLaboralAnio.focus();  
		   document.frmInfLaboral.txtAntigLaboral.value = meses;
		   document.frmInfLaboral.txtAntigLaboral.focus();  
		}
		
		
    }else{
		alert("Fecha Incorrecta");
    }
}

function validate_fecha(fecha){
    var patron=new RegExp("^(19|20)+([0-9]{2})([-])([0-9]{1,2})([-])([0-9]{1,2})$");
 
    if(fecha.search(patron)==0)
    {
        var values=fecha.split("-");
        if(isValidDate(values[2],values[1],values[0]))
        {
            return true;
        }
    }
    return false;
}

function isValidDate(day,month,year){
    var dteDate;
    month=month-1;
    dteDate=new Date(year,month,day);
    return ((day==dteDate.getDate()) && (month==dteDate.getMonth()) && (year==dteDate.getFullYear()));
}


function jsCopiarDomiParticular(){
	cobranza.getParticularFiscalActualDomici(
		document.getElementById('idProsOper').value,'PARTICULAR',function(result){
		var cadenaCompuesta = result;
		var elem = cadenaCompuesta.split('|');
		var cpDATO= elem[0]; 
		var calleDATO=elem[1];
		var cboCalleDATO=elem[2];
		var cboColoniaDATO=elem[3];
		var cboCiudadDATO=elem[4];
		var cboEstadoDATO=elem[5];
		var NoExtDATO=elem[6];
		var NoIntDATO=elem[7];
		document.getElementById('txtCP').value=cpDATO;
		document.getElementById('txtCalle').value=calleDATO;
		document.getElementById('cboCalle').value=cboCalleDATO;
		document.getElementById('cboColonia').value=cboColoniaDATO;
		document.getElementById('cboCiudad').value=cboCiudadDATO;
		document.getElementById('cboEstado').value=cboEstadoDATO;
		if(NoExtDATO == "null"){
			NoExtDATO = "";
		}
		if(NoIntDATO == "null"){
			NoIntDATO = "";
		}
		document.getElementById('txtNoExt').value=NoExtDATO;
		document.getElementById('txtNoInt').value=NoIntDATO;
		
	});
 	
}

function jsCopiarDomiParticularFiscal(){
	
		cobranza.getParticularFiscalActualDomici(document.getElementById('idProsOper').value,'ACTUAL_PARTICULAR',function(result){
		var cadenaCompuesta = result;
		var elem = cadenaCompuesta.split('|');
		var cpDATO= elem[0]; 
		var calleDATO=elem[1];
		var cboCalleDATO=elem[2];
		
		var cboEstadoDATO=elem[5];
		var NoExtDATO=elem[6];
		var NoIntDATO=elem[7];
		var cboColoniaDATO=elem[3];
		var cboCiudadDATO=elem[4];
		
		document.getElementById("cboEstadoDomiFiscal").value = elem[5];
		document.getElementById("cboCiudadDomiFiscal").value = elem[4];
		document.getElementById("cboColoniaDomiFiscal").value = elem[3];
		
		document.getElementById('txtCPDomiFiscal').value=cpDATO;
		document.getElementById('txtCalleDomiFiscal').value=calleDATO;
		document.getElementById('cboCalleDomiFiscal').value=cboCalleDATO;
		
		if(NoExtDATO == "null"){
			NoExtDATO = "";
		}
		if(NoIntDATO == "null"){
			NoIntDATO = "";
		}
		
		document.getElementById('txtNoExtDomiFiscal').value=NoExtDATO;
		document.getElementById('txtNoIntDomiFiscal').value=NoIntDATO;
		document.getElementById('cboEstadoDomiFiscal').value=cboEstadoDATO;
		
	});
	
}

function jsCopiarDomiActualFiscal(){
	
		
		cobranza.getParticularFiscalActualDomici(document.getElementById('idProsOper').value,'ACTUAL_FISCAL',function(result){
		var cadenaCompuesta = result;
		var elem = cadenaCompuesta.split('|');
		var cpDATO= elem[0]; 
		var calleDATO=elem[1];
		var cboCalleDATO=elem[2];
		var cboColoniaDATO=elem[3];
		var cboCiudadDATO=elem[4];
		var cboEstadoDATO=elem[5];
		var NoExtDATO=elem[6];
		var NoIntDATO=elem[7];
		document.getElementById('txtCPDomiFiscal').value=cpDATO;
		document.getElementById('txtCalleDomiFiscal').value=calleDATO;
		document.getElementById('cboCalleDomiFiscal').value=cboCalleDATO;
		document.getElementById('cboColoniaDomiFiscal').value=cboColoniaDATO;
		document.getElementById('cboCiudadDomiFiscal').value=cboCiudadDATO;
		document.getElementById('cboEstadoDomiFiscal').value=cboEstadoDATO;
		
		if(NoExtDATO == "null"){
			NoExtDATO = "";
		}
		if(NoIntDATO == "null"){
			NoIntDATO = "";
		}
		
		document.getElementById('txtNoExtDomiFiscal').value=NoExtDATO;
		document.getElementById('txtNoIntDomiFiscal').value=NoIntDATO;
		
	});
 
}


	function jsValidaMeses(){
		if(document.getElementById('txtAntigLaboral').value>12){
			document.getElementById('txtAntigLaboral').value = 11;
		}
	}

	function jsValidaEdadYantiguedad(){
			      var strFechaIni = "<%=(String) session.getAttribute("fNac")%>";
				  		cobranza.getEdad(strFechaIni,function(result){
				  				if(result < document.getElementById('txtAntigLaboralEmpAnt').value){
										alert("Los años que Laboro no pueden ser mayores a la edad del titular");
										document.getElementById('txtAntigLaboralEmpAnt').value = "";
								}
						});
	}


</script>
</head>
<body leftmargin="0" marginwidth="" class="GridItem"
	onLoad="iniciaMascara();js_Load();actEmpresarialVisible();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv />
	<div id="divBody">
		<html:form method="POST" action="/InfLaboral">
			
			<table style="margin: 0 auto; text-align: center;">
				<tr>
				  <td style="color:red; font-weight:bold; text-align:center; font-size:20px;">
				    <html:errors/>
				  </td>
				</tr>
			</table>	
			
			<table align="center" width="95%">
				
				
				<tr class="pestana" align="center">
					<td width="100%" align="center" class="TitPrinc">
						<bean:message key="apertura.titulo" />
					</td>
				</tr>
				<tr>
					<td>
						<table width="95%" border="0" align="center" cellpadding="0"
							cellspacing="0">
							<tr><%@include file="../menu.jsp"%></tr>
						</table>
					</td>
				</tr>

				<tr>
					<td>
						<table width="95%" border="0" align="center">
							<tr>
								<td>
									<table width="100%" border="0" align="center">

										<tr>
											<td class= "LabelAzul">
												*Informacion.- Para que el cliente sea considerado FISICO con ACTIVIDAD EMPRESARIAL (cartera comercial) se debera mandar constancia de situacion fiscal a su analista de credito
											</td>
										</tr>
										
										<tr>
											<td class= "LabelAzul">
												* En caso de que el analista realice el cambio se borrara la cotizacion.
											</td>
										</tr>
										
										<tr>
											
											<td>
												<BR/>
												<BR/>
											</td>
										</tr>
										
										<tr>
											
											<td>
												Regimen Fiscal:
												<html:select property="comboRegimenFiscal" styleId="comboRegimenFiscal">
												<html:optionsCollection property="listaRegimenFiscal" label="nombre" value="valor" />
												</html:select>
											<span class="Estilo3">*</span>	
											</td>
										</tr>


										<tr>
											<td class="SubTit">
												<bean:message key="empleos.title" />
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%" align="center" border="0"
													cellpadding="0" cellspacing="0">
													</tr>
													<tr height="21">
														<td width="160" class="datos">
															Profesion
															:
														</td>
														<td>
															<html:select property="cboProfesion" styleId="cboProfesion"
																styleClass="input-upper" style="Width:225px;"
																title="Profesión">
																<html:optionsCollection property="listaStudy"
																	label="nombre" value="valor" />
															</html:select>
															<span class="Estilo3">*</span>
														</td>
													</tr>
													<tr height="21">
														<td class="datos">
															Inicio Laboral
															:
														</td>
														<td>
															<html:text property="txtInicioLaboral"
																styleClass="input-upper" maxlength="10"
																title="Inicio Laboral"
																
																readonly="true" />
															&nbsp;
															<a
																href="javascript:MuestraCalendario(document.frmInfLaboral.txtInicioLaboral,'<%=request.getContextPath()%>/general/','false');
                      document.frmInfLaboral.txtInicioLaboral.focus()">
																<IMG border="0"
																	src="<%=request.getContextPath()%>/images/calendar.gif">
															</a>
															<span class="Estilo3">*</span>
														</td>
													</tr>
													
													<tr>
													<td class="datos">
													Empleado CIGrupo :
													</td>
													<td>
															<html:select property="cboClienteEmpleado"
																styleClass="input-upper" style="Width:225px;"
																title="Profesión">
																<html:optionsCollection property="listaClienteEmpleado"
																	label="nombre" value="valor" />
															</html:select>
													</td>
													</tr>
													
													<tr>
													<td class="datos">
													Empleo INEGI :
													</td>
													<td>
															<html:select property="cboEmpleoInegi" styleId="cboEmpleoInegi"
																styleClass="input-upper" style="Width:225px;"
																title="Profesión">
																<html:optionsCollection property="listaEmpleoInegi"
																	label="nombre" value="valor" />
															</html:select>
															<span class="Estilo3">*</span>
													</td>
													</tr>
													
													<tr>
													<td class="datos">
													Actividad Cnbv :
													</td>
													<td>
															<html:select property="cboActividadCnbv" styleId="cboActividadCnbv"
																styleClass="input-upper" style="Width:225px;"
																title="Profesión">
																<html:optionsCollection property="listaActividadCnbv"
																	label="nombre" value="valor" />
															</html:select>
															<span class="Estilo3">*</span>
													</td>
													</tr>
													
													
												</table>
											</td>
										</tr>
										<tr>
											<td width="100%">
												<div id="direccionAnte">
													<div id="panel">
														<table width="95%" height="100%" align="center" border="0"
															cellpadding="0" cellspacing="0" id="tbEmpAnt"
															style="display: none;">

															<tr>
																<td height="10px"></td>
															</tr>
															<tr>
																<td width="100%" class="SubTit">
																	<bean:message key="empleos.anterior" />
																</td>
															</tr>
															<tr>
																<td height="8px"></td>
															</tr>
															<tr>
																<td width="100%">
																	<table cellpadding="0" cellspacing="0" border="0"
																		width="100%">
																		<tr>
																			<td width="2%"></td>
																			<!--Empresa anterior-->
																			<td class="datos">
																				<bean:message key="empleos.empresa" />
																				:&nbsp;
																			</td>
																			<td>
																				<html:text property="txtEmpresaEmpAnt"
																					styleClass="input-upper" maxlength="45"
																					title="Empresa" onkeypress="keyPressStr2(1);" />
																				<span class="Estilo3">*</span>
																			</td>
																			<!--Puesto empleo anterior-->
																			<td class="datos">
																				<bean:message key="empleos.place" />
																				:&nbsp;
																			</td>
																			<td>
																				<span class="etiquetaprinc"> <html:text
																						property="txtPuestoEmpAnt"
																						styleClass="input-upper" maxlength="25"
																						title="Puesto" onkeypress="keyPressStr2(1);" /> </span><span
																					class="Estilo3">*</span>
																			</td>
																			<td height="24" class="datos">
																				A&ntilde;os que laboro:&nbsp;
																			</td>
																			<td>
																				<html:text property="txtAntigLaboralEmpAnt"
																					styleClass="input-upper" size="4" maxlength="2"
																					title="Años que laboro"
																					onkeypress="return KeyPressNum(0,0,this)"
																					onblur="jsValidaAnios(txtAntigLaboralEmpAnt);jsValidaEdadYantiguedad();"/>
																				<span class="Estilo3">*</span>
																			</td>
																		</tr>
																	</table>
																</td>
															</tr>

															<tr>
																<td height="10px"></td>
															</tr>
															<tr>
																<td width="100%" class="SubTit">
																	<bean:message key="empleos.dom_anterior" />
																	<span class="Estilo3">*</span>
																</td>
															</tr>
															<tr>
																<td height="8px"></td>
															</tr>
															<tr>
																<td width="100%">
																	<table cellpadding="0" cellspacing="0" border="0"
																		width="100%">
																		<tr class="etiquetaprinc">
																			<td width="2%"></td>
																			<td class="datos" width="48%">
																				<bean:message key="Actualiza.calle" />
																				:&nbsp;
																				<html:select property="cboCalleEmpAnt"
																					styleClass="input-upper" title="Opción de Calle">
																					<html:optionsCollection property="listaCallesAnt"
																						label="nombre" value="valor" />
																				</html:select>
																				<html:text property="txtCalleEmpAnt"
																					styleClass="input-upper" maxlength="30"
																					title="Calle" onkeypress="keyPressStr2(1);" />
																				<span class="Estilo3">*</span>
																			</td>
																			<td class="datos" width="25%">
																				<bean:message key="domicilio.noExt" />
																				:&nbsp;
																				<html:text property="txtNoExtEmpAnt"
																					styleClass="input-upper" size="5" maxlength="30"
																					title="No. Ext" onkeypress="keyPressStr2(1);" />
																				<span class="Estilo3">*</span>
																			</td>
																			<td class="datos" width="25%">
																				<bean:message key="domicilio.noInt" />
																				:&nbsp;
																				<html:text property="txtNoIntEmpAnt"
																					styleClass="input-upper" maxlength="30"
																					title="No. Int" onkeypress="keyPressStr2(1);"
																					size="5" />
																			</td>
																		</tr>
																	</table>
																</td>
															</tr>
															<tr>
																<td width="100%">
																	<table cellpadding="0" cellspacing="0" border="0"
																		width="100%">
																		<tr>
																			<td width="2%"></td>
																			<td class="datos">
																				CP:
																				:&nbsp;
																				<html:text property="txtCPEmpAnt"
																					styleClass="input-upper" maxlength="5" size="6"
																					title="C.P."
																					onblur="if (jsVerficaCeros(this)){ jsValidarCodigoPostal(this,frmInfLaboral.cboEstadoEmpAnt, frmInfLaboral.cboCiudadEmpAnt, frmInfLaboral.cboColoniaEmpAnt);}"
																					onkeypress="return KeyPressNum(0,0,this)" />
																				<span class="Estilo3">*</span>
																			</td>
																			<td class="datos">
																				<bean:message key="domicilio.estado" />
																				:&nbsp;
																				<html:select property="cboEstadoEmpAnt"
																					styleId="cboEstadoEmpAnt" style="Width:165px;"
																					onchange="">
																					<html:optionsCollection property="listEdoOld"
																						label="nombre" value="valor" />
																				</html:select>
																				<span class="Estilo3">*</span>
																			</td>
																		</tr>
																		<tr>
																			<td width="2%"></td>
																			<td class="datos">
																				<bean:message key="domicilio.ciudad" />
																				:&nbsp;
																				<html:select property="cboCiudadEmpAnt"
																					styleId="cboCiudadEmpAnt" style="Width:200px;"
																					onchange="" title="Ciudad">

																					<html:optionsCollection property="listCdOld"
																						label="nombre" value="valor" />
																				</html:select>
																				<span class="Estilo3">*</span>
																			</td>
																			<td class="datos">
																				<bean:message key="domicilio.colonia" />
																				:&nbsp;
																				<html:select property="cboColoniaEmpAnt"
																					styleId="cboColoniaEmpAnt" onchange=""
																					style="Width:230px;">
																					<html:optionsCollection property="listColOld"
																						label="nombre" value="valor" />
																				</html:select>
																				<span class="Estilo3">*</span>
																			</td>
																		</tr>
																	</table>
																</td>
															</tr>

															<tr>
																<td height="10px"></td>
															</tr>
															<tr>
																<td width="100%" class="SubTit">
																	<bean:message key="telefonos.emp_anterior" />
																	<span class="Estilo3">*</span>
																</td>
															</tr>
															<tr>
																<td height="8px"></td>
															</tr>
															<tr>
																<td width="100%">
																	<table cellpadding="0" cellspacing="0" border="0"
																		width="100%">
																		<tr>
																			<td width="2%"></td>
																			<td class="datos">
																				<bean:message key="telefonos.lada" />
																				&nbsp;
																				<html:text property="txtLadaEmpAnt" maxlength="3"
																					title="Lada" size="5"
																					onkeypress="if (event.keyCode < 45 || event.keyCode > 57) event.returnValue = false;"
																					onblur="jsVerficaCeros(this)"
																					styleClass="input-upper" />
																				<span class="Estilo3">*</span>
																			</td>
																			<td>
																				&nbsp;-&nbsp;
																			</td>
																			<td class="datos">
																				Teléfono:&nbsp;
																				<html:text property="txtTelefonoEmpAnt"
																					styleClass="input-upper" maxlength="10"
																					title="Telefono"
																					onkeypress="if (event.keyCode < 45 || event.keyCode > 57) event.returnValue = false;"
																					size="20"
																					onblur="jsVerficaCeros(this); jsValidaLongitudTel(3);"
																					/>
																				<span class="Estilo3">*</span>
																			</td>
																			<td class="datos">
																				<bean:message key="telefonos.ext" />
																				&nbsp;
																				<html:text property="txtExtensionEmpAnt"
																					styleClass="input-upper" size="10" maxlength="5"
																					title="Ext"
																					onkeypress="if (event.keyCode < 45 || event.keyCode > 57) event.returnValue = false;"
																					onblur="jsVerficaCeros(this)"
																					/>
																			</td>
																			<td>
																				<botonTag:boton action="Guardar Empleo"
																					call="JavaScript:jsGuardar('Alta',true);"
																					id="btnGuardarEmpleo" />
																			</td>
																		</tr>
																	</table>
																</td>
															</tr>
														</table>
														<br />
														<br />
													</div>
												</div>
											</td>
										</tr>
										<br />
										<tr>
											<td class="SubTit">
												<bean:message key="empleos.actual" />
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%" align="center" border="0"
													cellpadding="0" cellspacing="0">
													<tr>
														<td height="24" width="170px" class="datos">
															Fecha del contrato Actual
															:
														</td>
														<td colspan="4">
															<table width="100%" align="left" border="0"
																cellpadding="0" cellspacing="0">
																<tr>
																	<td>
																		<html:text property="txtContratoActual" styleId="txtContratoActual"  maxlength="13"
																			title="Contrato Actual"
																			onfocus="if (jsFMax(this)) {isMin(this)}"
																			readonly="true" styleClass="input-upper" />
																		&nbsp;
																		<a
																			href="javascript:MuestraCalendario(document.frmInfLaboral.txtContratoActual,'<%=request.getContextPath()%>/general/','false');
			                      								document.frmInfLaboral.txtContratoActual.focus()">
																			<IMG border="0"
																				src="<%=request.getContextPath()%>/images/calendar.gif">
																		</a>
																		<span class="Estilo3">*</span>
																	</td>
																	<td height="5%" id="btnEmpleoAnterior"
																		style="display: none;">
																		<botonTag:boton action="Empleo_Anterior"
																			id="btnInformeFacturacion"
																			call="javascript:showVentana();" />
																		<span class="Estilo3">*</span>
																	</td>
																</tr>
															</table>
														</td>
													</tr>
													<tr>
														<td height="24" width="170px" valign="top" class="datos">
															<bean:message key="empleos.tcontra" />
															:
														</td>
														<td colspan="3">
															<span class="etiquetaprinc"> <html:select
																	property="cboTipoContrato" styleClass="input-upper"
																	style="Width:145px;" title="Tipo Contrato">
																	<html:optionsCollection property="listaContra"
																		label="nombre" value="valor" />
																</html:select> </span>
															<span class="Estilo3">*</span>
														</td>
													</tr>
													<tr>
														<td height="24" width="170px" class="datos">
															<bean:message key="empleos.place" />
															:
														</td>
														<td colspan="3">
															<html:text property="txtPuesto" styleClass="input-upper"
																maxlength="35" size="40" title="Puesto"
																onkeypress="keyPressStr2(1);" />
															<span class="Estilo3">*</span>
														</td>
													</tr>
													<tr>
														<td height="24" width="170px" class="datos">
															<bean:message key="empleos.empresa" />
															:
														</td>
														<td colspan="3">
															<html:text property="txtEmpresa" styleClass="input-upper"
																maxlength="45" size="50" title="Empresa"
																onkeypress="keyPressStr2(1);" />
															<span class="Estilo3">*</span>
														</td>
													</tr>
													<tr>
														<td height="24" width="170px" valign="top" class="datos">
															<bean:message key="empleos.gempresa" />
															:
														</td>
														<td colspan="3">
															<span class="etiquetaprinc"> <html:select
																	property="cboGiroEmpresa" title="Giro de la Empresa"
																	styleClass="input-upper"
																	style="Width:260px;">
																	<html:optionsCollection property="listaActs"
																		label="nombre" value="valor" />
																</html:select> </span>
															<span class="Estilo3">*</span>
														</td>
													</tr>
													
													
													<tr>
													<td class="datos">
													Sector de Empresa: 
													</td>
													<td>
															<html:select property="cboSectorEmpresa"
																styleClass="input-upper" style="Width:225px;"
																title="Profesión">
																<html:optionsCollection property="listaSectorEmpresa"
																	label="nombre" value="valor" />
															</html:select>
															<span class="Estilo3">*</span>
													</td>
													</tr>
													
													
													<tr>
														<td height="24" width="170px" class="datos">
															<bean:message key="empleos.mact" />
															:
														</td>
														<td colspan="3">
															<html:text property="txtActEmpresa"
																styleClass="input-upper" maxlength="45" size="50"
																title="Actividad Principal"
																onkeypress="keyPressStr2(1);" />
															<span class="Estilo3">*</span>
														</td>
													</tr>
													<tr>
														<td width="170px" class="datos">
															Email 
															:
														</td>
														<td align="left">
															<html:text property="txtEmail" styleClass="input-upper" styleId="txtEmail"
																maxlength="60" title="Email" size="24"
																onblur="isEmailAddress(txtEmail);" />
														
														</td>
														<td width="170px" class="datos">
															<bean:message key="apertura.inf_laboral.pagina_web" />
															:
														</td>
														<td valign="top" align="left">
															http://
															<html:text property="txtWeb" styleClass="input-upper"
																size="38" maxlength="60" title="Página Web"
																onblur="jsInitWeb(txtWeb);" />
														</td>
													</tr>
													<tr>
	<td height="24" class="datos">
		Antiguedad Empleo
		:
	</td>
	<td >
		<html:text property="txtAntigLaboralAnio" styleId="txtAntigLaboralAnio"
			styleClass="input-upper" maxlength=""
			title="Antigüedad Empleo" size="4"
			onfocus="jsValidaAntEmpleo()" readonly="true" />
		<span class="Estilo3">*</span>
		  Años
	</td>
	
	<td height="24" class="datos">
	</td>
	<td>
		<html:text property="txtAntigLaboral" styleId="txtAntigLaboral"
			styleClass="input-upper" maxlength=""
			title="Antigüedad Empleo" size="4"
			onfocus="jsValidaAntEmpleo();jsValidaMeses();" readonly="true" />
		<span class="Estilo3">*</span>
		Meses
		(en caso de ser menor o igual a 1 año, capturar empleo anterior) 
	</td>




	</tr>
													
													
	<tr>
	  <td class="datos">
		 Nombre del jefe inmediato (si tiene menos de un año en el empleo actual).
	  </td>
	  <td>
			<html:text property="nombreJefeInmediato" styleClass="input-upper"
		maxlength="35" size="40" title="nombreJefeInmediato"
		onblur="jsValidarNombreJefe();" 
		onkeypress="keyPressStr2(1);" />
		
	  </td>
	</tr>												
												</table>
											</td>
										</tr>

										<tr>
											<td class="SubTit">
												Domicilio del Empleo Actual
												<span class="Estilo3">*</span>
											</td>
										</tr>
										<logic:notEqual name="frmInfLaboral" property="pintaSeccionDomicilioFiscal" value="NO_PINTA_SECCION_FISCAL">
										<tr>
											<td align="right">
												<bean:write name="frmInfLaboral" property="mensajeAutoSeteoDomicilios" />
												<html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsCopiarDomiParticular();"/>
												<span class="Estilo3">mismos datos que domicilio particular</span>
											</td>
										</tr>
										</logic:notEqual>
										
										<tr>
											<td>
												<table width="100%" border="0" cellpadding="0"
													cellspacing="0" align="center" id="tbDom">
													<tr>
														<td width="7%">
															&nbsp;
														</td>
														<td class="datos" align="left" width="25%" valign="top">
															<strong>Calle
															</strong>
														</td>
														<td class="datos" align="left" width="7%" valign="top">
															<strong>Nombre</strong>
														</td>
													</tr>
													<tr>
														<td class="datos">
															<bean:message key="Actualiza.calle" />
														</td>
														<td>
															<html:select property="cboCalle" styleId="cboCalle"
																styleClass="input-upper" title="Opci&oacute;n de Calle">
																<html:optionsCollection property="listaCalles"
																	label="nombre" value="valor" />
															</html:select>
															<span class="Estilo3">*</span>
															<br>
														</td>
														<td valign="middle" colspan="2" align="left">
															<html:text property="txtCalle" styleId="txtCalle"
																styleClass="input-upper" size="28" maxlength="60"
																onkeypress="keyPressStr2(1);" />
															<span class="Estilo3">*</span>
														</td>
													</tr>
													<tr>
														<td class="datos">
															<bean:message key="domicilio.noExt" />
														</td>
														<td>
															<html:text property="txtNoExt" size="15"
																styleClass="input-upper" styleId="txtNoExt"
																maxlength="30" onkeypress="keyPressStr2(1);" />
															<span class="Estilo3">*</span>
														</td>
														<td class="datos">
															<bean:message key="domicilio.noInt" />
														</td>
														<td>
															<html:text property="txtNoInt" size="15"
																styleClass="input-upper" styleId="txtNoInt"
																maxlength="30" onkeypress="keyPressStr2(1);" />
														</td>
													</tr>
													<tr>
														<td class="datos">
															CP:
														</td>
														<td>
															<html:text property="txtCP" size="6" maxlength="5"
																styleClass="input-upper"
																onkeypress="return KeyPressNum(0,0,this)"
																onblur="if (jsVerficaCeros(this)){ jsValidarCodigoPostal(this,frmInfLaboral.cboEstado, frmInfLaboral.cboCiudad, frmInfLaboral.cboColonia); }" />
															<span class="Estilo3">*</span>
														</td>
														<td class="datos">
															<bean:message key="domicilio.estado" />
														</td>
														<td>
															<html:select property="cboEstado" styleId="cboEstado"
																onchange="" style="Width:165px;"
																styleClass="input-upper">
																<html:optionsCollection property="listEdo"
																	label="nombre" value="valor" />
															</html:select>
														</td>
													</tr>
													<tr>
														<td class="datos">
															Ciudad:
														</td>
														<td>
															<html:select property="cboCiudad" styleId="cboCiudad"
																onchange="" style="Width:200px;"
																styleClass="input-upper">
																<html:optionsCollection property="listCd" label="nombre"
																	value="valor" />
															</html:select>
														</td>
														<td class="datos">
															Colonia:
														</td>
														<td>
															<html:select property="cboColonia" styleId="cboColonia"
																onchange="" style="Width:220px;"
																styleClass="input-upper">
																<html:optionsCollection property="listCol"
																	label="nombre" value="valor" />
															</html:select>
															<span class="Estilo3">*</span>
														</td>
													</tr>
													
												</table>
											</td>
										</tr>
										
										<tr>
										<logic:notEqual name="frmInfLaboral" property="pintaSeccionDomicilioFiscal" value="NO_PINTA_SECCION_FISCAL">
											<td class="SubTit">
												Domicilio Fiscal.
												
											</td>
										</logic:notEqual>	
										</tr>
										
										<tr>
										 <logic:notEqual name="frmInfLaboral" property="pintaSeccionDomicilioFiscal" value="NO_PINTA_SECCION_FISCAL">
											<td align="right">
												<bean:write name="frmInfLaboral" property="mensajeAutoSeteoDomicilios" />
												<html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsCopiarDomiParticularFiscal();"/>
												<span class="Estilo3">mismos datos que domicilio particular</span>
												<html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsCopiarDomiActualFiscal();"/>
												<span class="Estilo3">mismos datos que domicilio del Empleo Actual</span>
											</td>
										 </logic:notEqual>	
										</tr>

										
										<tr>
											<logic:notEqual name="frmInfLaboral" property="pintaSeccionDomicilioFiscal" value="NO_PINTA_SECCION_FISCAL">
											<td>
												<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center" id="tbDom2">
													<tr>
														<td width="7%">
															&nbsp;
														</td>
														<td class="datos" align="left" width="25%" valign="top">
															<strong>Tipo
															</strong>
														</td>
														<td class="datos" align="left" width="7%" valign="top">
															<strong>Nombre </strong>
														</td>
													</tr>
													<tr>
														<td class="datos">
															Calle:
														</td>
														<td>
															<html:select property="cboCalleDomiFiscal" styleId="cboCalleDomiFiscal"
																styleClass="input-upper" title="Opci&oacute;n de Calle">
																<html:optionsCollection property="listaCallesFiscal"
																	label="nombre" value="valor" />
															</html:select>
															
															<br>
														</td>
														
																											<td valign="middle" colspan="2" align="left">
															<html:text property="txtCalleDomiFiscal" styleId="txtCalleDomiFiscal"
																styleClass="input-upper" size="28" maxlength="60"
																onkeypress="keyPressStr2(1);" />
															
													</td>
													</tr>
													<tr>
														<td class="datos">
															No. Ext:
														</td>
														<td>
															<html:text property="txtNoExtDomiFiscal" styleId="txtNoExtDomiFiscal" size="15"
																styleClass="input-upper"
																maxlength="30" onkeypress="keyPressStr2(1);" />
															
														</td>
														<td class="datos">
															No. Int:
														</td>
														<td>
															<html:text property="txtNoIntDomiFiscal" styleId="txtNoIntDomiFiscal"  size="15"
																styleClass="input-upper"
																maxlength="30" onkeypress="keyPressStr2(1);" />
														</td>
													</tr>
													
													<tr>
														<td class="datos">
															Codigo Postal:
														</td>
														<td>
															<html:text property="txtCPDomiFiscal" styleId="txtCPDomiFiscal" size="6" maxlength="5"
																styleClass="input-upper"
																onkeypress="return KeyPressNum(0,0,this)"
																onblur="if (jsVerficaCeros(this)){ jsValidarCodigoPostal(this,frmInfLaboral.cboEstadoDomiFiscal, frmInfLaboral.cboCiudadDomiFiscal, frmInfLaboral.cboColoniaDomiFiscal); }"
																 />
															
														</td>
														<td class="datos">
															Estado:
														</td>
														<td>
															<html:select property="cboEstadoDomiFiscal" styleId="cboEstadoDomiFiscal"
																onchange="" style="Width:165px;"
																styleClass="input-upper">
																<html:optionsCollection property="listEdoFiscal"
																	label="nombre" value="valor" />
															</html:select>
														</td>
													</tr>
													
													<tr>
														<td class="datos">
															Ciudad:
														</td>
														<td>
															<html:select property="cboCiudadDomiFiscal" styleId="cboCiudadDomiFiscal"
																onchange="" style="Width:200px;"
																styleClass="input-upper">
																<html:optionsCollection property="listCdFiscal" label="nombre"
																	value="valor" />
															</html:select>
														</td>
														<td class="datos">
															Colonia:
														</td>
														<td>
															<html:select property="cboColoniaDomiFiscal" styleId="cboColoniaDomiFiscal"
																onchange="" style="Width:220px;"
																styleClass="input-upper">
																<html:optionsCollection property="listColFiscal"
																	label="nombre" value="valor" />
															</html:select>
															
														</td>
													
													</tr>
													
												</table>
											</td>
											</logic:notEqual>	
										</tr>
										
										
										<tr>
											<td class="SubTit" colspan="6">
												<bean:message key="telefonos.emp_actual" />
												<span class="Estilo3">*</span>
											</td>
										</tr>
										<tr>
											<td colspan="6">
												<table width="500px" align="left">
													<tr>
														<td class="datos">
															<div align="center">
																&nbsp;
															</div>
														</td>
														<td align="center" class="datos">
															<bean:message key="telefonos.lada" />
														</td>
														<td class="etiqueta">
															&nbsp;
														</td>
														<td align="center" class="datos">
															<bean:message key="telefonos.numero" />
														</td>
														<td align="center">
															&nbsp;
														</td>
														<td class="datos">
															<div align="center">
																<bean:message key="telefonos.extencion" />
															</div>
														</td>
													</tr>
													<tr>
														<td valign="middle">
															<div align="left">
																<bean:message key="telefonos.oficina" />
															</div>
														</td>
														<td align="left" valign="top">
															<table>
																<tr>
																	<td>
																		<html:text property="txtLada1" maxlength="3"
																			title="Lada" size="5"
																			onkeypress="KeyPressNum(0,0,this);"
																			onblur="jsVerficaCeros(this)"
																			styleClass="input-upper" />
																	</td>
																	<td>
																		<span class="Estilo3">*</span>
																	</td>
																</tr>
															</table>
														</td>
														<td align="center" valign="top">
															-
														</td>
														<td align="left" valign="top">
															<table>
																<tr>
																	<td>
																		<html:text property="txtTelefono1"
																			maxlength="8" size="20" title="Número  de Telefonico"
																			onkeypress="KeyPressNum(0,0,this);"
																			onblur="jsVerficaCeros(this);jsValidaLongitudTel(1);"
																			styleClass="input-upper" />
																	</td>
																	<td>
																		<span class="Estilo3">*</span>
																	</td>
																</tr>
															</table>
														</td>
														<td align="center" valign="top">
															-
														</td>
														<td class="etiqueta" valign="top">
															<div align="center">
																<html:text property="txtExtension1" maxlength="5"
																	title="Extensión" size="10"
																	onkeypress="KeyPressNum(0,0,this);"
																	onblur="jsVerficaCeros(this)" styleClass="input-upper" />
															</div>
														</td>
													</tr>
													<tr>
														<td>
															<div align="left">
																<bean:message key="telefonos.fax" />
															</div>
														</td>
														<td width="8%">
															<div align="left">
																<html:text property="txtLada2" maxlength="3"
																	title="Lada" size="5"
																	onkeypress="KeyPressNum(0,0,this);"
																	onblur="jsVerficaCeros(this)" styleClass="input-upper" />
															</div>
														</td>
														<td width="4%">
															<div align="center">
																-
															</div>
														</td>
														<td width="14%">
															<div align="left">
																<html:text property="txtTelefono2" maxlength="8"
																	title="Telefono" size="20"
																	onkeypress="KeyPressNum(0,0,this);"
																	onblur="jsVerficaCeros(this); jsValidaLongitudTel(2);"
																	styleClass="input-upper" />
															</div>
														</td>
														<td align="center">
															-
														</td>
														<td class="etiqueta">
															<div align="center">
																<html:text property="txtExtension2" maxlength="5"
																	title="Ext" size="10"
																	onkeypress="KeyPressNum(0,0,this);"
																	onblur="jsVerficaCeros(this)" styleClass="input-upper" />
															</div>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="95%" height="54">
													<tr>
														<td width="80%">
															&nbsp;
														</td>
														<td width="20%">
															<br>
															<div align="center">
																<botonTag:imageLink img="save.png"
																	action="GUARDAR DATOS" id="GUARDAR DATOS"
																	call="JavaScript:jsGuardar('Alta',false);"
																	page="pgDatos_Laboral" key="btnGuardar_DatosLaboral" />
															</div>
															<br>
														</td>
													</tr>
												</table>
											</td>
										</tr>
									</table>
								</td>
							</tr>
						</table>
						<input type="hidden" name="intControlIndice" value="-1" />
						<input type="hidden" name="txtFecha" />
						<html:hidden name="frmInfLaboral" property="op" />
						<html:hidden name="frmInfLaboral" property="action" />
						<html:hidden name="frmInfLaboral" property="particularActual" />
						<html:hidden name="frmInfLaboral" property="idProsOper" styleId="idProsOper" />
						<html:hidden name="frmInfLaboral" property="nombreJefeInmediato" styleId="nombreJefeInmediato" />					
						
						
						
		</html:form>
	</div>
</body>
</html:html>