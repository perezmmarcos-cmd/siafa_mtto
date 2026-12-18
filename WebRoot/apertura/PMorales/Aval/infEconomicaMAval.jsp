<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
response.setHeader("Cache-Control","no-cache");
response.setHeader("Cache-Control","no-store");
response.setHeader("Pragma","no-cache"); 
response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
<title>:: FINANMADRID :: Apertura</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
	<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css"
		rel="stylesheet" type="text/css">
		
		
	<script language="javascript"
		src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsCarga(){  
			jsQuitaComas(); 
			jsVerificaNeg();
// 			jsActualizaDetalle();
			jsPonComas();
		}

		function jsGuardar(){  
		
			if (!jsValidarImporteMayorACero("txtFacUltMes,txtFacUltEje,txtUtiUltEje,txtActivo,txtPasivo,txtDeudores,txtAcreedores,txtCapSocial,txtCapContable", frmInfEconomicaMAval)){
				return;
			}
		    if (jsValidarRequeridos("txtNumEmp, cboRamoBanxico, cboDescBanxico, txtActivo,utilidadOperativaActualTxt,utilidadOperativaAnteriorTxt,ebitdaTxt,bancosCortoPlazoTxt,filialesCortoPlazoTxt,bancosLargoPlazoTxt,filialesLargoPlazoTxt", frmInfEconomicaMAval)){
		      	var numEmp= strQuitaComas(frmInfEconomicaMAval.txtNumEmp.value)
		        if(numEmp <= 0){
		          frmInfEconomicaMAval.txtNumEmp.value= '';
		          frmInfEconomicaMAval.txtNumEmp.focus();
		          alert("Debe Incluir Una Cantidad Mayor a 0");
		          return;
		      }
		      jsQuitaComas();      
		      frmInfEconomicaMAval.op.value="Alta";     
		      mostrarMascara();     
		      frmInfEconomicaMAval.submit();      
		    }
		    else{return;}
		}

function jsQuitaComas(){
	
	
	frmInfEconomicaMAval.utilidadOperativaActualTxt.value 	  =	strQuitaComas(frmInfEconomicaMAval.utilidadOperativaActualTxt.value);
	frmInfEconomicaMAval.utilidadOperativaAnteriorTxt.value   =	strQuitaComas(frmInfEconomicaMAval.utilidadOperativaAnteriorTxt.value);
	frmInfEconomicaMAval.ebitdaTxt.value 	    =	strQuitaComas(frmInfEconomicaMAval.ebitdaTxt.value);
	frmInfEconomicaMAval.bancosCortoPlazoTxt.value 	    =	strQuitaComas(frmInfEconomicaMAval.bancosCortoPlazoTxt.value);
	frmInfEconomicaMAval.filialesCortoPlazoTxt.value 	    =	strQuitaComas(frmInfEconomicaMAval.filialesCortoPlazoTxt.value);
	frmInfEconomicaMAval.bancosLargoPlazoTxt.value 	    =	strQuitaComas(frmInfEconomicaMAval.bancosLargoPlazoTxt.value);
	frmInfEconomicaMAval.filialesLargoPlazoTxt.value 	    =	strQuitaComas(frmInfEconomicaMAval.filialesLargoPlazoTxt.value);

	
  frmInfEconomicaMAval.txtActivoCirculante.value 	=	strQuitaComas(frmInfEconomicaMAval.txtActivoCirculante.value);
  frmInfEconomicaMAval.txtActivoFijo.value 	        =	strQuitaComas(frmInfEconomicaMAval.txtActivoFijo.value);
  frmInfEconomicaMAval.txtPasivoLargoPlazo.value 	=	strQuitaComas(frmInfEconomicaMAval.txtPasivoLargoPlazo.value);
  frmInfEconomicaMAval.txtPasivoCortoPlazo.value 	=	strQuitaComas(frmInfEconomicaMAval.txtPasivoCortoPlazo.value);
  frmInfEconomicaMAval.txtProveedores.value 	    =	strQuitaComas(frmInfEconomicaMAval.txtProveedores.value);
  frmInfEconomicaMAval.txtOtrosPasivos.value 	    =	strQuitaComas(frmInfEconomicaMAval.txtOtrosPasivos.value);
	
	
  frmInfEconomicaMAval.txtFacUltMes.value 	=	strQuitaComas(frmInfEconomicaMAval.txtFacUltMes.value);
  frmInfEconomicaMAval.txtFacUltEje.value 	=	strQuitaComas(frmInfEconomicaMAval.txtFacUltEje.value);
  frmInfEconomicaMAval.txtUtiUltEje.value 	=	strQuitaComas(frmInfEconomicaMAval.txtUtiUltEje.value);
  frmInfEconomicaMAval.txtActivo.value 		=	strQuitaComas(frmInfEconomicaMAval.txtActivo.value);
  frmInfEconomicaMAval.txtPasivo.value 		=	strQuitaComas(frmInfEconomicaMAval.txtPasivo.value);
  frmInfEconomicaMAval.txtDeudores.value 	=	strQuitaComas(frmInfEconomicaMAval.txtDeudores.value);
  frmInfEconomicaMAval.txtAcreedores.value 	=	strQuitaComas(frmInfEconomicaMAval.txtAcreedores.value);
  frmInfEconomicaMAval.txtCapSocial.value 	=	strQuitaComas(frmInfEconomicaMAval.txtCapSocial.value);
  frmInfEconomicaMAval.txtCapContable.value 	=	strQuitaComas(frmInfEconomicaMAval.txtCapContable.value);
  frmInfEconomicaMAval.txtIngresosUlt1.value 	=	strQuitaComas(frmInfEconomicaMAval.txtIngresosUlt1.value);
  frmInfEconomicaMAval.txtIngresosPen1.value 	=	strQuitaComas(frmInfEconomicaMAval.txtIngresosPen1.value);
  frmInfEconomicaMAval.txtIngresosAnt1.value 	=	strQuitaComas(frmInfEconomicaMAval.txtIngresosAnt1.value);
  frmInfEconomicaMAval.txtEgresosUlt1.value 	=	strQuitaComas(frmInfEconomicaMAval.txtEgresosUlt1.value);
  frmInfEconomicaMAval.txtEgresosPen1.value 	=	strQuitaComas(frmInfEconomicaMAval.txtEgresosPen1.value);
  frmInfEconomicaMAval.txtEgresosAnt1.value 	=	strQuitaComas(frmInfEconomicaMAval.txtEgresosAnt1.value);
  frmInfEconomicaMAval.txtPromedioUlt1.value    =   strQuitaComas(frmInfEconomicaMAval.txtPromedioUlt1.value);
  frmInfEconomicaMAval.txtPromedioPen1.value    =   strQuitaComas(frmInfEconomicaMAval.txtPromedioPen1.value);
  frmInfEconomicaMAval.txtPromedioAnt1.value    =   strQuitaComas(frmInfEconomicaMAval.txtPromedioAnt1.value);
  frmInfEconomicaMAval.txtIngresosUlt2.value 	=	strQuitaComas(frmInfEconomicaMAval.txtIngresosUlt2.value);
  frmInfEconomicaMAval.txtIngresosPen2.value 	=	strQuitaComas(frmInfEconomicaMAval.txtIngresosPen2.value);
  frmInfEconomicaMAval.txtIngresosAnt2.value 	=	strQuitaComas(frmInfEconomicaMAval.txtIngresosAnt2.value);
  frmInfEconomicaMAval.txtEgresosUlt2.value 	=	strQuitaComas(frmInfEconomicaMAval.txtEgresosUlt2.value);
  frmInfEconomicaMAval.txtEgresosPen2.value 	=	strQuitaComas(frmInfEconomicaMAval.txtEgresosPen2.value);
  frmInfEconomicaMAval.txtEgresosAnt2.value 	=	strQuitaComas(frmInfEconomicaMAval.txtEgresosAnt2.value);
  frmInfEconomicaMAval.txtPromedioUlt2.value    =   strQuitaComas(frmInfEconomicaMAval.txtPromedioUlt2.value);
  frmInfEconomicaMAval.txtPromedioPen2.value    =   strQuitaComas(frmInfEconomicaMAval.txtPromedioPen2.value);
  frmInfEconomicaMAval.txtPromedioAnt2.value    =   strQuitaComas(frmInfEconomicaMAval.txtPromedioAnt2.value);  
}

function jsVerificaNeg(){
	
	jsValidaNegativoFondo(frmInfEconomicaMAval.utilidadOperativaActualTxt);	
	jsValidaNegativoFondo(frmInfEconomicaMAval.utilidadOperativaAnteriorTxt);	
	jsValidaNegativoFondo(frmInfEconomicaMAval.ebitdaTxt);	
	jsValidaNegativoFondo(frmInfEconomicaMAval.bancosCortoPlazoTxt);	
	jsValidaNegativoFondo(frmInfEconomicaMAval.filialesCortoPlazoTxt);	
	jsValidaNegativoFondo(frmInfEconomicaMAval.bancosLargoPlazoTxt);	
	jsValidaNegativoFondo(frmInfEconomicaMAval.filialesLargoPlazoTxt);	
	
	
  jsValidaNegativo(frmInfEconomicaMAval.txtFacUltMes);
  jsValidaNegativo(frmInfEconomicaMAval.txtFacUltEje);
  jsValidaNegativo(frmInfEconomicaMAval.txtUtiUltEje);
  jsValidaNegativo(frmInfEconomicaMAval.txtActivo);
  jsValidaNegativo(frmInfEconomicaMAval.txtPasivo);
  jsValidaNegativo(frmInfEconomicaMAval.txtDeudores);
  jsValidaNegativo(frmInfEconomicaMAval.txtAcreedores);
  jsValidaNegativo(frmInfEconomicaMAval.txtCapSocial);
  jsValidaNegativo(frmInfEconomicaMAval.txtCapContable);
  
  jsValidaNegativo(frmInfEconomicaMAval.txtActivoCirculante);
  jsValidaNegativo(frmInfEconomicaMAval.txtActivoFijo);
  jsValidaNegativo(frmInfEconomicaMAval.txtPasivoLargoPlazo);
  jsValidaNegativo(frmInfEconomicaMAval.txtPasivoCortoPlazo);
  jsValidaNegativo(frmInfEconomicaMAval.txtProveedores);
  jsValidaNegativo(frmInfEconomicaMAval.txtOtrosPasivos);
}

function jsPonComas(){
  frmInfEconomicaMAval.txtFacUltMes.value 	=	strPonComas(frmInfEconomicaMAval.txtFacUltMes.value);
  frmInfEconomicaMAval.txtFacUltEje.value 	=	strPonComas(frmInfEconomicaMAval.txtFacUltEje.value);
  frmInfEconomicaMAval.txtUtiUltEje.value 	=	strPonComas(frmInfEconomicaMAval.txtUtiUltEje.value);
  frmInfEconomicaMAval.txtActivo.value 	=	strPonComas(frmInfEconomicaMAval.txtActivo.value);
  frmInfEconomicaMAval.txtPasivo.value 	=	strPonComas(frmInfEconomicaMAval.txtPasivo.value);
  frmInfEconomicaMAval.txtDeudores.value 	=	strPonComas(frmInfEconomicaMAval.txtDeudores.value);
  frmInfEconomicaMAval.txtAcreedores.value 	=	strPonComas(frmInfEconomicaMAval.txtAcreedores.value);
  frmInfEconomicaMAval.txtCapSocial.value 	=	strPonComas(frmInfEconomicaMAval.txtCapSocial.value);
  frmInfEconomicaMAval.txtCapContable.value 	=	strPonComas(frmInfEconomicaMAval.txtCapContable.value);
  frmInfEconomicaMAval.txtIngresosUlt1.value 	=	strPonComas(frmInfEconomicaMAval.txtIngresosUlt1.value);
  frmInfEconomicaMAval.txtIngresosPen1.value 	=	strPonComas(frmInfEconomicaMAval.txtIngresosPen1.value);
  frmInfEconomicaMAval.txtIngresosAnt1.value 	=	strPonComas(frmInfEconomicaMAval.txtIngresosAnt1.value);
  frmInfEconomicaMAval.txtEgresosUlt1.value 	=	strPonComas(frmInfEconomicaMAval.txtEgresosUlt1.value);
  frmInfEconomicaMAval.txtEgresosPen1.value 	=	strPonComas(frmInfEconomicaMAval.txtEgresosPen1.value);
  frmInfEconomicaMAval.txtEgresosAnt1.value 	=	strPonComas(frmInfEconomicaMAval.txtEgresosAnt1.value);
  frmInfEconomicaMAval.txtPromedioUlt1.value    =   strPonComas(frmInfEconomicaMAval.txtPromedioUlt1.value);
  frmInfEconomicaMAval.txtPromedioPen1.value    =   strPonComas(frmInfEconomicaMAval.txtPromedioPen1.value);
  frmInfEconomicaMAval.txtPromedioAnt1.value    =   strPonComas(frmInfEconomicaMAval.txtPromedioAnt1.value);
  frmInfEconomicaMAval.txtIngresosUlt2.value 	=	strPonComas(frmInfEconomicaMAval.txtIngresosUlt2.value);
  frmInfEconomicaMAval.txtIngresosPen2.value 	=	strPonComas(frmInfEconomicaMAval.txtIngresosPen2.value);
  frmInfEconomicaMAval.txtIngresosAnt2.value 	=	strPonComas(frmInfEconomicaMAval.txtIngresosAnt2.value);
  frmInfEconomicaMAval.txtEgresosUlt2.value 	=	strPonComas(frmInfEconomicaMAval.txtEgresosUlt2.value);
  frmInfEconomicaMAval.txtEgresosPen2.value 	=	strPonComas(frmInfEconomicaMAval.txtEgresosPen2.value);
  frmInfEconomicaMAval.txtEgresosAnt2.value 	=	strPonComas(frmInfEconomicaMAval.txtEgresosAnt2.value);
  frmInfEconomicaMAval.txtPromedioUlt2.value    =   strPonComas(frmInfEconomicaMAval.txtPromedioUlt2.value);
  frmInfEconomicaMAval.txtPromedioPen2.value    =   strPonComas(frmInfEconomicaMAval.txtPromedioPen2.value);
  frmInfEconomicaMAval.txtPromedioAnt2.value    =   strPonComas(frmInfEconomicaMAval.txtPromedioAnt2.value);  
  
  frmInfEconomicaMAval.txtActivoCirculante.value 	=	strPonComas(frmInfEconomicaMAval.txtActivoCirculante.value);
  frmInfEconomicaMAval.txtActivoFijo.value  	    =	strPonComas(frmInfEconomicaMAval.txtActivoFijo.value);
  frmInfEconomicaMAval.txtPasivoLargoPlazo.value 	=	strPonComas(frmInfEconomicaMAval.txtPasivoLargoPlazo.value);
  frmInfEconomicaMAval.txtPasivoCortoPlazo.value 	=	strPonComas(frmInfEconomicaMAval.txtPasivoCortoPlazo.value);
  frmInfEconomicaMAval.txtProveedores.value 	    =	strPonComas(frmInfEconomicaMAval.txtProveedores.value);
  frmInfEconomicaMAval.txtOtrosPasivos.value    	=	strPonComas(frmInfEconomicaMAval.txtOtrosPasivos.value);
  
  
  	frmInfEconomicaMAval.utilidadOperativaActualTxt.value 	  =	strPonComasSinPesos(frmInfEconomicaMAval.utilidadOperativaActualTxt.value);
	frmInfEconomicaMAval.utilidadOperativaAnteriorTxt.value   =	strPonComasSinPesos(frmInfEconomicaMAval.utilidadOperativaAnteriorTxt.value);
	frmInfEconomicaMAval.ebitdaTxt.value 	    =	strPonComasSinPesos(frmInfEconomicaMAval.ebitdaTxt.value);
	frmInfEconomicaMAval.bancosCortoPlazoTxt.value 	    =	strPonComasSinPesos(frmInfEconomicaMAval.bancosCortoPlazoTxt.value);
	frmInfEconomicaMAval.filialesCortoPlazoTxt.value 	    =	strPonComasSinPesos(frmInfEconomicaMAval.filialesCortoPlazoTxt.value);
	frmInfEconomicaMAval.bancosLargoPlazoTxt.value 	    =	strPonComasSinPesos(frmInfEconomicaMAval.bancosLargoPlazoTxt.value);
	frmInfEconomicaMAval.filialesLargoPlazoTxt.value 	    =	strPonComasSinPesos(frmInfEconomicaMAval.filialesLargoPlazoTxt.value);
  
  
  
}

function jsVerificaImporte(pstrCampos,pfrmForma){
  var intCampos = pfrmForma.elements.length;
  var elementos = pfrmForma.elements;
  var strSeparada = pstrCampos.split(',');
  for(j = 0; j < strSeparada.length; j++) {
    for (var i = 0; i < intCampos; i++) {
      var nombreElemento = elementos[i].name;
      if (strTrim(strSeparada[j]) == nombreElemento) {
        if (strQuitaComas(strTrim(elementos[i].value))=="0.00") {
          alert('El Importe Debe Ser Mayor a 0')
          elementos[i].focus();
          return false;
        }
      }
    }
  }
  return true;
}

function jsCalculaProm(campo,num){
  var Prom = (parseFloat(strQuitaComas(document.getElementById('txt'+campo+'Ult'+num).value)) +
              parseFloat(strQuitaComas(document.getElementById('txt'+campo+'Pen'+num).value)) +
              parseFloat(strQuitaComas(document.getElementById('txt'+campo+'Ant'+num).value)))/3;
  document.getElementById('txtProm'+campo+''+num).value = strPonComas(String(redondear(Prom, 2)));
}

function formatoNumerico(element) {
  var cantidad;
  cantidad=redondear(element.value, 2);
  element.value=cantidad;
  element.value=strPonComas(element.value);
}

function jsValidaCuenta(campo){  
  var cuenta = campo.value;  
  cuenta =  new String (cuenta);
  if (cuenta!=""){
    if(cuenta.length < 18){
      alert("Verifique: Longitud de Numero de Cuenta - Incorrecto")
      campo.value= "";
      campo.focus();
    }
    return;
  }
}
function jsValidaNegativo(obj){  
  var numEmp= strQuitaComas(obj.value);
  if(numEmp < 0){
    obj.style.backgroundColor = "#FE9B96";
  }else{
    obj.style.backgroundColor = "";
  }
  return;
}
function jsValidaEmpleados(campo){ 
  var numEmp= strQuitaComas(campo.value)
  if(numEmp <= 0){
    campo.value= '';
    campo.focus();
    alert("Debe Incluir Una Cantidad Mayor a 0");
    return;
  }
}

function jsBuscaBanxico() {  
  frmInfEconomicaMAval.op.value ="";
  mostrarMascara();
  frmInfEconomicaMAval.submit();
}


function jsValidaNegativoFondo(obj){  
  var numEmp= strQuitaComas(obj.value);
  if(numEmp < 0){
	  
    obj.style.backgroundColor = "#ee5750";
  }else{
    obj.style.backgroundColor = "50ee9c";
  }
  return;
}



function strPonComasSinPesos( pstrEnteros ){
   var bytBandera = 0;
   var strDato="", strDecimales="000";
   var intl=0,int2=0;
   if(Number(pstrEnteros)==0||pstrEnteros==".")
         return "$0.00"
     if (pstrEnteros.indexOf(".")>0)
     {
       intl = pstrEnteros.indexOf(".");
       int2 = pstrEnteros.indexOf(".");;
     }
     else
     {
       intl = pstrEnteros.length;
       int2 = pstrEnteros.length;
     }
     for( ; intl > 0; intl-- ){
        strDato = pstrEnteros.substring( intl - 1, intl ) + strDato;
        bytBandera++;
        if(( bytBandera % 3) == 0 )
           if( bytBandera < int2 )
              if( "0123456789".indexOf( pstrEnteros.substring( intl - 1, intl )) > -1 )
                {
                  if(( bytBandera % 6) == 0 )
                   strDato = "'" + strDato;
                  else
                   strDato = "," + strDato;
                }
              }
      if (pstrEnteros.length!=int2)
      {
        if (pstrEnteros.length-int2<3)
        {
          pstrEnteros= pstrEnteros + strDecimales;
          strDato = strDato + pstrEnteros.substring(int2,int2+3);
        }
        else
          strDato = strDato + pstrEnteros.substring(int2);
      }
      else if (pstrEnteros.indexOf(".")<0)
        strDato = strDato + ".00";
      strDato = "$" + strDato;

     return strDato;
  }


</script>

<STYLE type="text/css">
  A:link {COLOR: red; TEXT-DECORATION: none}
  A:visited {COLOR: red; TEXT-DECORATION: none}
  A:active {TEXT-DECORATION: none}
  A:hover {COLOR: blue; TEXT-DECORATION: underline}
.Estilo3 {color: #FF0000}
</STYLE>

</head>
<body leftmargin="0" marginwidth="" class="GridItem" onLoad="jsCarga();iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/InfEconomicaMAval">
  <table align="center" width="95%">
    <tr class="pestana" align="center">
      <td width="100%">
        <table width="100%">
          <tr>
            <td colspan="4" align="center" class="TitPrinc">Apertura de Cr&eacute;ditos</td>
          </tr>
        </table>
      </td>
    </tr>
    <tr>
      <td>
        <%@include file="../../menu.jsp"%>        
      </td>
    </tr>
    <tr>
      <td width="100%">
        <table width="95%" border="0" align="center">
          <tr>
            <td>
              <table width="95%" border="0" cellpadding="0" cellspacing="0" align="center">
                <tr>
                  <td colspan="3" valign="top">
                    <table width="100%" border="0" cellpadding="0" cellspacing="0" align="center">
                      <tr>
                        <td colspan="6" class="SubTit">Informaci&oacute;n Economica</td>
                      </tr>
                      <tr>
                        <td height="35" width="22%" height="1" class="datos">Facturaci&oacute;n Ultimo Mes: </td>
                        <td height="35" width="12%"><html:text property="txtFacUltMes" size="15" maxlength="13" onkeypress="return KeyPressNum2Neg(10,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                        <td height="35" width="22%" height="24" class="datos">Facturaci&oacute;n Ultimo Ejercicio:</td>
                        <td height="35" width="12%" height="24"><html:text property="txtFacUltEje" size="15" maxlength="13" onkeypress="return KeyPressNum2Neg(10,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur=" jsValidaNegativo(this);this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                        <td height="35" width="21%" height="21" class="datos">Utilidad Ultimo Ejercicio:</td>
                        <td height="35" width="11%"><html:text property="txtUtiUltEje" size="15" maxlength="13" onkeypress="return KeyPressNum2Neg(10,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                      </tr>
                      
                      
                      
                      <tr>
                        <td colspan="2">
                          <table width="100%" align="center">
                            <tr>
                              <td width="50%" class="datos" align="center">Activo</td>
                              <td width="50%" class="datos" align="center">Pasivo</td>
                            </tr>
                          </table>
                        </td>
                        <td colspan="2">
                          <table width="100%" align="center">
                            <tr>
                              <td width="50%" class="datos" align="center">Deudores</td>
                              <td width="50%" class="datos" align="center">Acreedores</td>
                            </tr>
                          </table>
                        </td>
                        <td colspan="2">
                          <table width="100%">
                            <tr>
                              <td width="50%" class="datos" align="center">Capital Social </td>
                              <td width="50%" class="datos" align="center">Capital Contable </td>
                            </tr>
                          </table>
                        </td>
                      </tr>
                      
                      
                      <tr class="etiquetaprinc">
                        <td colspan="2">
                          <table width="100%" border="0" cellpadding="0" cellspacing="0" align="center">
                            <tr>
                              <td height="30" width="50%" align="center"><html:text property="txtActivo" size="15"   maxlength="13" onkeypress="return KeyPressNum2Neg(10,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                              <td height="30" width="50%" align="center"><html:text property="txtPasivo" size="15"   maxlength="13" onkeypress="return KeyPressNum2Neg(10,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                            </tr>
                          </table>
                        </td>
                        <td colspan="2">
                          <table width="100%" border="0" cellpadding="0" cellspacing="0" align="center">
                            <tr>
                              <td width="50%" align="center"><html:text property="txtDeudores" size="15"   maxlength="13" onkeypress="return KeyPressNum2Neg(10,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                              <td width="50%" align="center"><html:text property="txtAcreedores" size="15"   maxlength="13" onkeypress="return KeyPressNum2Neg(10,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                            </tr>
                          </table>
                        </td>
                        <td colspan="2">
                          <table width="100%" border="0" cellpadding="0" cellspacing="0" align="center">
                            <tr>
                              <td width="50%" align="center"><html:text property="txtCapSocial" size="15"   maxlength="13" onkeypress="return KeyPressNum2Neg(10,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                              <td width="50%" align="center"><html:text property="txtCapContable" size="15"   maxlength="13" onkeypress="return KeyPressNum2Neg(10,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                            </tr>
                          </table>
                        </td>
                      </tr>
                      
                                                                
                      <tr>
                        <td colspan="2">
                          <table width="100%" align="center">
                            <tr>
                              <td width="50%" class="datos" align="center">Activo Circulante</td>
                              <td width="50%" class="datos" align="center">Activo Fijo</td>
                            </tr>
                          </table>
                        </td>
                        <td colspan="2">
                          <table width="100%" align="center">
                            <tr>
                              <td width="50%" class="datos" align="center">Pasivo Largo Plazo</td>
                              <td width="50%" class="datos" align="center">Pasivo Corto Plazo</td>
                            </tr>
                          </table>
                        </td>
                        <td colspan="2">
                          <table width="100%">
                            <tr>
                              <td width="50%" class="datos" align="center">Proveedores</td>
                              <td width="50%" class="datos" align="center">Otros Pasivos</td>
                            </tr>
                          </table>
                        </td>
                      </tr>
					  
					   <tr class="etiquetaprinc" >
                        <td colspan="2">
                          <table width="100%" border="0" cellpadding="0" cellspacing="0" align="center">
                            <tr>
                              <td height="30" width="50%" align="center"><html:text property="txtActivoCirculante" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                              <td height="30" width="50%" align="center"><html:text property="txtActivoFijo" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                            </tr>
                          </table>
                        </td>
                        <td colspan="2">
                          <table width="100%" border="0" cellpadding="0" cellspacing="0" align="center">
                            <tr>
                              <td width="50%" align="center"><html:text property="txtPasivoLargoPlazo" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                              <td width="50%" align="center"><html:text property="txtPasivoCortoPlazo" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                            </tr>
                          </table>
                        </td>
                        <td colspan="2">
                          <table width="100%" border="0" cellpadding="0" cellspacing="0" align="center">
                            <tr>
                              <td width="50%" align="center"><html:text property="txtProveedores" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                              <td width="50%" align="center"><html:text property="txtOtrosPasivos" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                            </tr>
                          </table>
                        </td>
                      </tr>
                      
                      
                      
                          
                        <tr>
                        <td colspan="6">
                          <table width="100%" border="0" cellpadding="0" cellspacing="0">
                            <tr>
                              
           	    			<td width="6%" height="28" class="datos">Utilidad operativa año actual:</td>
					        <td height="35" width="12%"><html:text property="utilidadOperativaActualTxt" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                              
                            <td width="6%" height="28" class="datos">Utilidad operativa año Anterior:</td>
						    <td height="35" width="12%"><html:text property="utilidadOperativaAnteriorTxt" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                             
                            <td width="6%" height="28" class="datos">EBITDA:</td>
						    <td height="35" width="12%"><html:text property="ebitdaTxt" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
        
                            </tr>
                            <tr>
                              
                            <td width="6%" height="28" class="datos">Bancos a corto plazo:</td>
						    <td height="35" width="12%"><html:text property="bancosCortoPlazoTxt" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                            
                            <td width="6%" height="28" class="datos" >Filiales a corto plazo:</td>
						    <td height="35" width="12%"><html:text property="filialesCortoPlazoTxt" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                             
                            <td width="6%" height="28" class="datos" >Bancos a largo plazo:</td>
						    <td height="35" width="12%"><html:text property="bancosLargoPlazoTxt" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                              
                            <td width="6%" height="28" class="datos" >Filiales a largo plazo:</td>
						    <td height="35" width="12%"><html:text property="filialesLargoPlazoTxt" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                           

                            </tr>
                          </table>
                        </td>
                      </tr>
                      
                      
                      
                      
                      
                      <tr>
                        <td colspan="6">
                          <table width="100%" border="0" cellpadding="0" cellspacing="0">
                            <tr>
                              <td width="6%" height="28" class="datos">No Emp: </td>
                              <td width="8%"><html:text property="txtNumEmp" size="6"   maxlength="6" onkeypress="return KeyPressNum(0,0,this)" onblur="jsValidaEmpleados(this);"/><span class="Estilo3">*</span></td>
                              <td width="5%" height="28" class="datos">Ramo:</td>
                              <td width="35%" height="28">
                                <span class="etiquetaprinc">
                                  <html:select property="cboRamoBanxico" onchange="jsBuscaBanxico()" style="Width:295px;">
                                    <html:optionsCollection property="listRamoBanxico" label="nombre" value="valor"/>
                                  </html:select>
                                  <span class="Estilo3">*</span>
                              	</span>                              
                              </td>
                              <td width="8%" height="28" class="datos">Actividad:</td>
                              <td width="35%">
                                <span class="etiquetaprinc">
                                  <html:select property="cboDescBanxico" onchange="" style="Width:295px;">
                                    <html:optionsCollection property="listDescBanxico" label="nombre" value="valor"/>
                                  </html:select>
                                  <span class="Estilo3">*</span>
                              	</span>
                              </td>
                            </tr>
                          </table>
                        </td>
                      </tr>
                      
                            <tr>
                             <td width="15%" height="28" class="datos">
                              Rango Empleados
                              </td>
                   		     <td> 
			            	<html:select property="cboRangoEmpleados" style="Width:295px;">
			            		<html:optionsCollection property="listaRangoEmpleados" label="nombre" value="valor"/>
			            	</html:select>
			            	<span class="Estilo3">*</span>
			                </td>
			                			                
			                <td width="15%" height="28" class="datos">
                              Tipo Organizacion
                              </td>
                   		    <td> 
			            	<html:select property="cboTipoOrganizacion" style="Width:295px;">
			            		<html:optionsCollection property="listaTipoOrganizacion" label="nombre" value="valor"/>
			            	</html:select>
			            	<span class="Estilo3">*</span>
			                </td>
			                
                            </tr>
                            
<!--                             <tr> -->
<!--                              <td width="15%" height="28" class="datos"> -->
<!--                             Origen de los recursos -->
<!--                               </td> -->
<!--                    		     <td>  -->
<!-- 	                              <html:select property="cboOrigenRecursos" onchange="jsActualizaDetalle()" style="Width:295px;"> -->
<!-- 			                      <html:optionsCollection property="listaOrigenRecursos" label="nombre" value="valor"/> -->
<!-- 			                      </html:select> -->
<!-- 			            	<span class="Estilo3">*</span> -->
<!-- 			                </td> -->
			                			                
<!-- 			                <td width="15%" height="28" class="datos"> -->
<!--                               &nbsp; -->
<!--                               </td> -->
<!--                    		    <td>  -->
<!--                         	<div id="muestraDetalle" style="display:none;"> -->
<!-- 								<html:text property="detalleOrigenOtros" title="Detalle" maxlength="40" size="54" styleClass="input-upper"/> -->
<!-- 							</div> -->
<!-- 			                </td>			                 -->
<!--                             </tr> -->
                    </table>
                  </td>
                </tr>
                
                
                
                
                
                
              </table>
              <table width="95%" border="0" cellpadding="0" cellspacing="0" align="center">
                <tr>
                  <td colspan="6" class="SubTit">Referencias Bancarias (1)</td>
                </tr>
                <tr>
                  <td width="10%" class="datos">Banco</td>
                  <td width="27%">
                    <html:select property="cboBanco1" styleClass="etiquetaprinc" style="Width:63%;" >
                      <html:option key="seleccionar" value=""></html:option>
                      <html:optionsCollection property="listaBanco" label="nombre" value="valor"/>
                    </html:select>                    
                  </td>
                  <td width="11%" class="datos"><span>Tipo de Cuenta</span></td>
                  <td width="21%">
                    <html:select property="cboTipoCta1" styleClass="etiquetaprinc" style="Width:70%;">
                      <html:optionsCollection property="listaTipoCuenta" label="nombre" value="valor"/>
                    </html:select>
                  </td>
                  <td width="10%" class="datos">No de Cuenta</td>
                  <td width="21%"><html:text property="txtNumCuenta1" size="25" maxlength="18" onkeypress="return KeyPressNum(0,0,this)" onblur=""/></td>
                </tr>
              </table>
              <table width="65%" border="0" cellpadding="0" cellspacing="1" align="center">
                <tr>
                  <td width="12%" class="trHeader"></td>
                  <td width="22%" align="center" class="datos">Ultimo Mes</td>
                  <td width="22%" align="center" class="datos">Penultimo Mes </td>
                  <td width="22%" align="center" class="datos">Antepenultimo Mes </td>
                </tr>
                <tr>
                  <td class="datos" align="center" height="20">Ingresos</td>
                  <td align="center">
                    <html:text property="txtIngresosUlt1" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtIngresosPen1" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtIngresosAnt1" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                </tr>
                <tr>
                  <td class="datos" align="center" height="20">Egresos</td>
                  <td align="center">
                    <html:text property="txtEgresosUlt1" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtEgresosPen1" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtEgresosAnt1" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                </tr>
                <tr>
                  <td class="datos" align="center" height="20">Saldo Promedio</td>
                  <td align="center">
                    <html:text property="txtPromedioUlt1" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtPromedioPen1" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtPromedioAnt1" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                </tr>
              </table>
              <table width="95%" border="0" cellpadding="0" cellspacing="0" align="center">
                <tr>
                  <td colspan="6" class="SubTit">Referencias Bancarias (2)</td>
                </tr>
                <tr>
                  <td width="10%" class="datos">Banco</td>
                  <td width="27%">
                    <html:select property="cboBanco2" styleClass="etiquetaprinc" style="Width:63%;" >
                      <html:option key="seleccionar" value=""></html:option>
                      <html:optionsCollection property="listaBanco" label="nombre" value="valor"/>
                    </html:select>   
                  </td>
                  <td width="11%" class="datos"><span>Tipo de Cuenta</span></td>
                  <td width="21%">
                    <html:select property="cboTipoCta2" styleClass="etiquetaprinc" style="Width:70%;">
                      <html:optionsCollection property="listaTipoCuenta" label="nombre" value="valor"/>
                    </html:select>
                  </td>
                  <td width="10%" class="datos">No de Cuenta</td>
                  <td width="21%"><html:text property="txtNumCuenta2" size="25" maxlength="18" onkeypress="return KeyPressNum(0,0,this)" onblur=""/></td>
                </tr>
              </table>
              <table width="65%" border="0" cellpadding="0" cellspacing="1" align="center">
                <tr>
                  <td width="12%" class="trHeader"></td>
                  <td width="22%" align="center" class="datos">Ultimo Mes</td>
                  <td width="22%" align="center" class="datos">Penultimo Mes </td>
                  <td width="22%" align="center" class="datos">Antepenultimo Mes </td>
                </tr>
                <tr>
                  <td class="datos" align="center" height="20">Ingresos</td>
                  <td align="center">
                    <html:text property="txtIngresosUlt2" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtIngresosPen2" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtIngresosAnt2" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                </tr>
                <tr>
                  <td class="datos" align="center" height="20">Egresos</td>
                  <td align="center">
                    <html:text property="txtEgresosUlt2" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtEgresosPen2" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtEgresosAnt2" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                </tr>
                <tr>
                  <td class="datos" align="center" height="20">Saldo Promedio</td>
                  <td align="center">
                    <html:text property="txtPromedioUlt2" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtPromedioPen2" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtPromedioAnt2" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                </tr>
              </table>              
            </td>
          </tr>
          <tr>
            <table width="95%" height="54">
              <tr>
                <td width="95%">&nbsp;</td>
                <td width="5%">
                  <a href="javaScript: jsGuardar()"><div align="center"><img src="<%=request.getContextPath()%>/images/save.png" width="24" height="24"  border=0></div><div align="center">GUARDAR DATOS</div></a>
                </td>
              </tr>               
            </table>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  <html:hidden property="op"/>
</html:form>
</div>
</body>
</html:html>
