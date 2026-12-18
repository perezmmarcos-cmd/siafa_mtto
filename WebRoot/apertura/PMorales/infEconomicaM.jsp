<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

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
//   jsActualizaDetalle();
  jsPonComas();
}

		function jsGuardar(){  
			
			if (!jsValidarImporteMayorACero("txtFacUltMes,txtFacUltEje,txtUtiUltEje,txtActivo,txtPasivo,txtDeudores,txtAcreedores,txtCapSocial,txtCapContable", frmInfEconomicaM)){
				return;
			}
		    if (jsValidarRequeridos("txtNumEmp, cboRamoBanxico, cboDescBanxico,utilidadOperativaActualTxt,utilidadOperativaAnteriorTxt,ebitdaTxt,bancosCortoPlazoTxt,filialesCortoPlazoTxt,bancosLargoPlazoTxt,filialesLargoPlazoTxt",frmInfEconomicaM)){
		      var numEmp= strQuitaComas(frmInfEconomicaM.txtNumEmp.value)
		        if(numEmp <= 0){
		          frmInfEconomicaM.txtNumEmp.value= '';
		          frmInfEconomicaM.txtNumEmp.focus();
		          alert("Debe Incluir Una Cantidad Mayor a 0");
		          return;
		      }

	        	
		      jsQuitaComas();
		      frmInfEconomicaM.op.value="Alta";
		      mostrarMascara();         
		      frmInfEconomicaM.submit();      
		    }
		    else{return;}  
		}

function jsQuitaComas(){
	
	frmInfEconomicaM.utilidadOperativaActualTxt.value 	  =	strQuitaComas(frmInfEconomicaM.utilidadOperativaActualTxt.value);
	frmInfEconomicaM.utilidadOperativaAnteriorTxt.value   =	strQuitaComas(frmInfEconomicaM.utilidadOperativaAnteriorTxt.value);
	frmInfEconomicaM.ebitdaTxt.value 	    =	strQuitaComas(frmInfEconomicaM.ebitdaTxt.value);
	frmInfEconomicaM.bancosCortoPlazoTxt.value 	    =	strQuitaComas(frmInfEconomicaM.bancosCortoPlazoTxt.value);
	frmInfEconomicaM.filialesCortoPlazoTxt.value 	    =	strQuitaComas(frmInfEconomicaM.filialesCortoPlazoTxt.value);
	frmInfEconomicaM.bancosLargoPlazoTxt.value 	    =	strQuitaComas(frmInfEconomicaM.bancosLargoPlazoTxt.value);
	frmInfEconomicaM.filialesLargoPlazoTxt.value 	    =	strQuitaComas(frmInfEconomicaM.filialesLargoPlazoTxt.value);
		
		
  frmInfEconomicaM.txtActivoCirculante.value 	=	strQuitaComas(frmInfEconomicaM.txtActivoCirculante.value);
  frmInfEconomicaM.txtActivoFijo.value 	        =	strQuitaComas(frmInfEconomicaM.txtActivoFijo.value);
  frmInfEconomicaM.txtPasivoLargoPlazo.value 	=	strQuitaComas(frmInfEconomicaM.txtPasivoLargoPlazo.value);
  frmInfEconomicaM.txtPasivoCortoPlazo.value 	=	strQuitaComas(frmInfEconomicaM.txtPasivoCortoPlazo.value);
  frmInfEconomicaM.txtProveedores.value 	    =	strQuitaComas(frmInfEconomicaM.txtProveedores.value);
  frmInfEconomicaM.txtOtrosPasivos.value 	    =	strQuitaComas(frmInfEconomicaM.txtOtrosPasivos.value);
	
  frmInfEconomicaM.txtFacUltMes.value 	=	strQuitaComas(frmInfEconomicaM.txtFacUltMes.value);
  frmInfEconomicaM.txtFacUltEje.value 	=	strQuitaComas(frmInfEconomicaM.txtFacUltEje.value);
  frmInfEconomicaM.txtUtiUltEje.value 	=	strQuitaComas(frmInfEconomicaM.txtUtiUltEje.value);
  frmInfEconomicaM.txtActivo.value 	=	strQuitaComas(frmInfEconomicaM.txtActivo.value);
  frmInfEconomicaM.txtPasivo.value 	=	strQuitaComas(frmInfEconomicaM.txtPasivo.value);
  frmInfEconomicaM.txtDeudores.value 	=	strQuitaComas(frmInfEconomicaM.txtDeudores.value);
  frmInfEconomicaM.txtAcreedores.value 	=	strQuitaComas(frmInfEconomicaM.txtAcreedores.value);
  frmInfEconomicaM.txtCapSocial.value 	=	strQuitaComas(frmInfEconomicaM.txtCapSocial.value);
  frmInfEconomicaM.txtCapContable.value 	=	strQuitaComas(frmInfEconomicaM.txtCapContable.value);
  frmInfEconomicaM.txtIngresosUlt1.value 	=	strQuitaComas(frmInfEconomicaM.txtIngresosUlt1.value);
  frmInfEconomicaM.txtIngresosPen1.value 	=	strQuitaComas(frmInfEconomicaM.txtIngresosPen1.value);
  frmInfEconomicaM.txtIngresosAnt1.value 	=	strQuitaComas(frmInfEconomicaM.txtIngresosAnt1.value);
  frmInfEconomicaM.txtEgresosUlt1.value 	=	strQuitaComas(frmInfEconomicaM.txtEgresosUlt1.value);
  frmInfEconomicaM.txtEgresosPen1.value 	=	strQuitaComas(frmInfEconomicaM.txtEgresosPen1.value);
  frmInfEconomicaM.txtEgresosAnt1.value 	=	strQuitaComas(frmInfEconomicaM.txtEgresosAnt1.value);
  frmInfEconomicaM.txtPromedioUlt1.value    =   strQuitaComas(frmInfEconomicaM.txtPromedioUlt1.value);
  frmInfEconomicaM.txtPromedioPen1.value    =   strQuitaComas(frmInfEconomicaM.txtPromedioPen1.value);
  frmInfEconomicaM.txtPromedioAnt1.value    =   strQuitaComas(frmInfEconomicaM.txtPromedioAnt1.value);
  frmInfEconomicaM.txtIngresosUlt2.value 	=	strQuitaComas(frmInfEconomicaM.txtIngresosUlt2.value);
  frmInfEconomicaM.txtIngresosPen2.value 	=	strQuitaComas(frmInfEconomicaM.txtIngresosPen2.value);
  frmInfEconomicaM.txtIngresosAnt2.value 	=	strQuitaComas(frmInfEconomicaM.txtIngresosAnt2.value);
  frmInfEconomicaM.txtEgresosUlt2.value 	=	strQuitaComas(frmInfEconomicaM.txtEgresosUlt2.value);
  frmInfEconomicaM.txtEgresosPen2.value 	=	strQuitaComas(frmInfEconomicaM.txtEgresosPen2.value);
  frmInfEconomicaM.txtEgresosAnt2.value 	=	strQuitaComas(frmInfEconomicaM.txtEgresosAnt2.value);
  frmInfEconomicaM.txtPromedioUlt2.value    =   strQuitaComas(frmInfEconomicaM.txtPromedioUlt2.value);
  frmInfEconomicaM.txtPromedioPen2.value    =   strQuitaComas(frmInfEconomicaM.txtPromedioPen2.value);
  frmInfEconomicaM.txtPromedioAnt2.value    =   strQuitaComas(frmInfEconomicaM.txtPromedioAnt2.value);  
  
}

function jsVerificaNeg(){
	
jsValidaNegativoFondo(frmInfEconomicaM.utilidadOperativaActualTxt);	
jsValidaNegativoFondo(frmInfEconomicaM.utilidadOperativaAnteriorTxt);	
jsValidaNegativoFondo(frmInfEconomicaM.ebitdaTxt);	
jsValidaNegativoFondo(frmInfEconomicaM.bancosCortoPlazoTxt);	
jsValidaNegativoFondo(frmInfEconomicaM.filialesCortoPlazoTxt);	
jsValidaNegativoFondo(frmInfEconomicaM.bancosLargoPlazoTxt);	
jsValidaNegativoFondo(frmInfEconomicaM.filialesLargoPlazoTxt);	

  jsValidaNegativo(frmInfEconomicaM.txtFacUltMes);
  jsValidaNegativo(frmInfEconomicaM.txtFacUltEje);
  jsValidaNegativo(frmInfEconomicaM.txtUtiUltEje);
  jsValidaNegativo(frmInfEconomicaM.txtActivo);
  jsValidaNegativo(frmInfEconomicaM.txtPasivo);
  jsValidaNegativo(frmInfEconomicaM.txtDeudores);
  jsValidaNegativo(frmInfEconomicaM.txtAcreedores);
  jsValidaNegativo(frmInfEconomicaM.txtCapSocial);
  jsValidaNegativo(frmInfEconomicaM.txtCapContable);
  
  jsValidaNegativo(frmInfEconomicaM.txtActivoCirculante);
  jsValidaNegativo(frmInfEconomicaM.txtActivoFijo);
  jsValidaNegativo(frmInfEconomicaM.txtPasivoLargoPlazo);
  jsValidaNegativo(frmInfEconomicaM.txtPasivoCortoPlazo);
  jsValidaNegativo(frmInfEconomicaM.txtProveedores);
  jsValidaNegativo(frmInfEconomicaM.txtOtrosPasivos);
}

function jsPonComas(){
  frmInfEconomicaM.txtFacUltMes.value 	=	strPonComas(frmInfEconomicaM.txtFacUltMes.value);
  frmInfEconomicaM.txtFacUltEje.value 	=	strPonComas(frmInfEconomicaM.txtFacUltEje.value);
  frmInfEconomicaM.txtUtiUltEje.value 	=	strPonComas(frmInfEconomicaM.txtUtiUltEje.value);
  frmInfEconomicaM.txtActivo.value 	=	strPonComas(frmInfEconomicaM.txtActivo.value);
  frmInfEconomicaM.txtPasivo.value 	=	strPonComas(frmInfEconomicaM.txtPasivo.value);
  frmInfEconomicaM.txtDeudores.value 	=	strPonComas(frmInfEconomicaM.txtDeudores.value);
  frmInfEconomicaM.txtAcreedores.value 	=	strPonComas(frmInfEconomicaM.txtAcreedores.value);
  frmInfEconomicaM.txtCapSocial.value 	=	strPonComas(frmInfEconomicaM.txtCapSocial.value);
  frmInfEconomicaM.txtCapContable.value 	=	strPonComas(frmInfEconomicaM.txtCapContable.value);
  frmInfEconomicaM.txtIngresosUlt1.value 	=	strPonComas(frmInfEconomicaM.txtIngresosUlt1.value);
  frmInfEconomicaM.txtIngresosPen1.value 	=	strPonComas(frmInfEconomicaM.txtIngresosPen1.value);
  frmInfEconomicaM.txtIngresosAnt1.value 	=	strPonComas(frmInfEconomicaM.txtIngresosAnt1.value);
  frmInfEconomicaM.txtEgresosUlt1.value 	=	strPonComas(frmInfEconomicaM.txtEgresosUlt1.value);
  frmInfEconomicaM.txtEgresosPen1.value 	=	strPonComas(frmInfEconomicaM.txtEgresosPen1.value);
  frmInfEconomicaM.txtEgresosAnt1.value 	=	strPonComas(frmInfEconomicaM.txtEgresosAnt1.value);
  frmInfEconomicaM.txtPromedioUlt1.value    =   strPonComas(frmInfEconomicaM.txtPromedioUlt1.value);
  frmInfEconomicaM.txtPromedioPen1.value    =   strPonComas(frmInfEconomicaM.txtPromedioPen1.value);
  frmInfEconomicaM.txtPromedioAnt1.value    =   strPonComas(frmInfEconomicaM.txtPromedioAnt1.value);
  frmInfEconomicaM.txtIngresosUlt2.value 	=	strPonComas(frmInfEconomicaM.txtIngresosUlt2.value);
  frmInfEconomicaM.txtIngresosPen2.value 	=	strPonComas(frmInfEconomicaM.txtIngresosPen2.value);
  frmInfEconomicaM.txtIngresosAnt2.value 	=	strPonComas(frmInfEconomicaM.txtIngresosAnt2.value);
  frmInfEconomicaM.txtEgresosUlt2.value 	=	strPonComas(frmInfEconomicaM.txtEgresosUlt2.value);
  frmInfEconomicaM.txtEgresosPen2.value 	=	strPonComas(frmInfEconomicaM.txtEgresosPen2.value);
  frmInfEconomicaM.txtEgresosAnt2.value 	=	strPonComas(frmInfEconomicaM.txtEgresosAnt2.value);
  frmInfEconomicaM.txtPromedioUlt2.value    =   strPonComas(frmInfEconomicaM.txtPromedioUlt2.value);
  frmInfEconomicaM.txtPromedioPen2.value    =   strPonComas(frmInfEconomicaM.txtPromedioPen2.value);
  frmInfEconomicaM.txtPromedioAnt2.value    =   strPonComas(frmInfEconomicaM.txtPromedioAnt2.value);  
  
  
  frmInfEconomicaM.txtActivoCirculante.value 	=	strPonComas(frmInfEconomicaM.txtActivoCirculante.value);
  frmInfEconomicaM.txtActivoFijo.value  	    =	strPonComas(frmInfEconomicaM.txtActivoFijo.value);
  frmInfEconomicaM.txtPasivoLargoPlazo.value 	=	strPonComas(frmInfEconomicaM.txtPasivoLargoPlazo.value);
  frmInfEconomicaM.txtPasivoCortoPlazo.value 	=	strPonComas(frmInfEconomicaM.txtPasivoCortoPlazo.value);
  frmInfEconomicaM.txtProveedores.value 	    =	strPonComas(frmInfEconomicaM.txtProveedores.value);
  frmInfEconomicaM.txtOtrosPasivos.value    	=	strPonComas(frmInfEconomicaM.txtOtrosPasivos.value);
  
	frmInfEconomicaM.utilidadOperativaActualTxt.value 	  =	strPonComasSinPesos(frmInfEconomicaM.utilidadOperativaActualTxt.value);
	frmInfEconomicaM.utilidadOperativaAnteriorTxt.value   =	strPonComasSinPesos(frmInfEconomicaM.utilidadOperativaAnteriorTxt.value);
	frmInfEconomicaM.ebitdaTxt.value 	    =	strPonComasSinPesos(frmInfEconomicaM.ebitdaTxt.value);
	frmInfEconomicaM.bancosCortoPlazoTxt.value 	    =	strPonComasSinPesos(frmInfEconomicaM.bancosCortoPlazoTxt.value);
	frmInfEconomicaM.filialesCortoPlazoTxt.value 	    =	strPonComasSinPesos(frmInfEconomicaM.filialesCortoPlazoTxt.value);
	frmInfEconomicaM.bancosLargoPlazoTxt.value 	    =	strPonComasSinPesos(frmInfEconomicaM.bancosLargoPlazoTxt.value);
	frmInfEconomicaM.filialesLargoPlazoTxt.value 	    =	strPonComasSinPesos(frmInfEconomicaM.filialesLargoPlazoTxt.value);
  
  
  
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
  frmInfEconomicaM.op.value ="";
  mostrarMascara();
  frmInfEconomicaM.submit();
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
<html:form method="POST" action="/InfEconomicaM">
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
        <%@include file="../menu.jsp"%>        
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
                        <td height="35" width="12%"><html:text property="txtFacUltMes" size="15" maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                        <td height="35" width="22%" height="24" class="datos">Facturaci&oacute;n Ultimo Ejercicio:</td>
                        <td height="35" width="12%" height="24"><html:text property="txtFacUltEje" size="15" maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur=" jsValidaNegativo(this);this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                        <td height="35" width="21%" height="21" class="datos">Utilidad Ultimo Ejercicio:</td>
                        <td height="35" width="11%"><html:text property="txtUtiUltEje" size="15" maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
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
                      <tr class="etiquetaprinc" >
                        <td colspan="2">
                          <table width="100%" border="0" cellpadding="0" cellspacing="0" align="center">
                            <tr>
                              <td height="30" width="50%" align="center"><html:text property="txtActivo" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                              <td height="30" width="50%" align="center"><html:text property="txtPasivo" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                            </tr>
                          </table>
                        </td>
                        <td colspan="2">
                          <table width="100%" border="0" cellpadding="0" cellspacing="0" align="center">
                            <tr>
                              <td width="50%" align="center"><html:text property="txtDeudores" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                              <td width="50%" align="center"><html:text property="txtAcreedores" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                            </tr>
                          </table>
                        </td>
                        <td colspan="2">
                          <table width="100%" border="0" cellpadding="0" cellspacing="0" align="center">
                            <tr>
                              <td width="50%" align="center"><html:text property="txtCapSocial" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
                              <td width="50%" align="center"><html:text property="txtCapContable" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);"/><span class="Estilo3">*</span></td>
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
					        <td height="35" width="12%"><html:text property="utilidadOperativaActualTxt" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComasSinPesos(this.value);"/><span class="Estilo3">*</span></td>
                              
                            <td width="6%" height="28" class="datos">Utilidad operativa año Anterior:</td>
						    <td height="35" width="12%"><html:text property="utilidadOperativaAnteriorTxt" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComasSinPesos(this.value);"/><span class="Estilo3">*</span></td>
                             
                            <td width="6%" height="28" class="datos">EBITDA:</td>
						    <td height="35" width="12%"><html:text property="ebitdaTxt" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComasSinPesos(this.value);"/><span class="Estilo3">*</span></td>
                            
                            </tr>
                            <tr>
                              
                            <td width="6%" height="28" class="datos">Bancos a corto plazo:</td>
						    <td height="35" width="12%"><html:text property="bancosCortoPlazoTxt" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComasSinPesos(this.value);"/><span class="Estilo3">*</span></td>
                            
                            <td width="6%" height="28" class="datos" >Filiales a corto plazo:</td>
						    <td height="35" width="12%"><html:text property="filialesCortoPlazoTxt" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComasSinPesos(this.value);"/><span class="Estilo3">*</span></td>
                             
                            <td width="6%" height="28" class="datos" >Bancos a largo plazo:</td>
						    <td height="35" width="12%"><html:text property="bancosLargoPlazoTxt" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComasSinPesos(this.value);"/><span class="Estilo3">*</span></td>
                              
                            <td width="6%" height="28" class="datos" >Filiales a largo plazo:</td>
						    <td height="35" width="12%"><html:text property="filialesLargoPlazoTxt" size="15"   maxlength="20" onkeypress="return KeyPressNum2Neg(14,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComasSinPesos(this.value);"/><span class="Estilo3">*</span></td>
                            
                            </tr>
                          </table>
                        </td>
                      </tr>
                      
                      
                      
                      
                      <tr>
                        <td colspan="6">
                          <table width="100%" border="0" cellpadding="0" cellspacing="0">
                            <tr>
                            
                            
                              <td width="6%" height="28" class="datos">No Emp: </td>
                              <td width="8%"><html:text property="txtNumEmp" size="6"   maxlength="6" onkeypress="KeyPressNum(0,0,this)" onblur="jsValidaEmpleados(this);"/><span class="Estilo3">*</span></td>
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
                          </table>
                        </td>
                      </tr>
					  
                      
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
                    <html:text property="txtIngresosUlt1" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtIngresosPen1" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtIngresosAnt1" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                </tr>
                <tr>
                  <td class="datos" align="center" height="20">Egresos</td>
                  <td align="center">
                    <html:text property="txtEgresosUlt1" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtEgresosPen1" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtEgresosAnt1" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                </tr>
                <tr>
                  <td class="datos" align="center" height="20">Saldo Promedio</td>
                  <td align="center">
                    <html:text property="txtPromedioUlt1" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtPromedioPen1" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtPromedioAnt1" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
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
                    <html:text property="txtIngresosUlt2" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtIngresosPen2" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtIngresosAnt2" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                </tr>
                <tr>
                  <td class="datos" align="center" height="20">Egresos</td>
                  <td align="center">
                    <html:text property="txtEgresosUlt2" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtEgresosPen2" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtEgresosAnt2" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                </tr>
                <tr>
                  <td class="datos" align="center" height="20">Saldo Promedio</td>
                  <td align="center">
                    <html:text property="txtPromedioUlt2" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtPromedioPen2" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);"/>
                  </td>
                  <td align="center">
                    <html:text property="txtPromedioAnt2" size="15" maxlength="20"
                      onkeypress="return KeyPressNum2(14,2,this)" onfocus="this.value=strQuitaComas(this.value)"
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
                  <a href="javaScript: jsGuardar()">
                  	<div align="center">
                  		<img src="<%=request.getContextPath()%>/images/save.png" width="24" height="24"  border="0">
                  	</div>
                  	<div align="center">GUARDAR DATOS</div>
                  </a>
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