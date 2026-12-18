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
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title>:: FINANMADRID :: Apertura</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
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
        posicionaCombo(document.frmInfEconomica.cboVehiculoPropio,'<bean:write name="formaEconomica"  property="cboVehiculoPropio" />');        
        posicionaCombo(document.frmInfEconomica.cboBanco,'<bean:write name="formaEconomica"  property="cboBanco" />');
        posicionaCombo(document.frmInfEconomica.cboTipoCta,'<bean:write name="formaEconomica"  property="cboTipoCta" />');
           	
        jsActualizaDetalle();        	
        jsQuitaComas();
        jsPonComas();
        
        var elemento= document.getElementById('ingresoBruto');
        elemento.style.display="none";
        
        if("${frmInfEconomica.action}"=="/InfEconomicaAval.do"){
        	elemento.style.display= "none";
//         	alert('Es aval');
        	
        }else{
        	elemento.style.display="block";
//         	alert('No Es aval');
        	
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
	
  function jsGuardar(){
    var bandera = 1;

        	var importeNeto =      document.getElementById('txtNeto').value;
        	var importeVariable =  document.getElementById('txtVariable').value;
    	    var importeOtros =     document.getElementById('txtOtrosIngresos').value;
			if(importeNeto == "" || importeNeto == "$0.00"){
				if(importeVariable == "" || importeVariable == "$0.00"){
					if(importeOtros == "" || importeOtros == "$0.00"){
						alert('falta ingresar importe Neto, Variable u Otros  ');
						return;
					}
				}
			}
    
			
     
    
        var impVariable = strQuitaComas(document.frmInfEconomica.txtVariable.value)
        if(impVariable > 0){
           if(!jsValidarRequeridos("txtConceptoVariable", frmInfEconomica)){             
           	bandera = 0; return;}
        }else{
          document.frmInfEconomica.txtConceptoVariable.value = "";
        }
	var impOtros = strQuitaComas(document.frmInfEconomica.txtOtrosIngresos.value)
        if(impOtros > 0){
           if(!jsValidarRequeridos("txtConceptoOtrosIngresos", document.frmInfEconomica)){             
           	bandera = 0; return;}
        }else{
          document.frmInfEconomica.txtConceptoOtrosIngresos.value = "";
        }
        
        <%if(((String) session.getAttribute("cve_vivienda")).equals("2")||
             ((String) session.getAttribute("cve_vivienda")).equals("3")){%>
        var impAlquiler= strQuitaComas(document.frmInfEconomica.txtAlquiler.value)
        if(impAlquiler <= 0){
          bandera = 0;
          document.frmInfEconomica.txtAlquiler.focus();
          alert("Debe Incluir Una Cantidad Mayor a 0");
          return;
        }
        <%}%>  
        
        if(document.frmInfEconomica.cboVehiculoPropio.value == 'S'){
	      if(!jsValidarRequeridos("txtModeloAnio", frmInfEconomica)){	        
          	bandera = 0; return;}
        }else{
          document.frmInfEconomica.txtModeloAnio.value = "";
        }

        var impPatrimonio = strQuitaComas(document.frmInfEconomica.txtPatrimonio.value)
        if(impPatrimonio > 0){
           if(!jsValidarRequeridos("txtConceptoPatrimonio", document.frmInfEconomica)){
           	bandera = 0; return;}
        }else{
          document.frmInfEconomica.txtConceptoPatrimonio.value = "";
        }
        if(document.frmInfEconomica.cboOrigenRecursos.value == ''){
        	alert("Debe capturar el origen de los recursos");
        	return; 
        }else{
        	if(document.frmInfEconomica.cboOrigenRecursos.value*1 == 10)
    		{
    			if(document.frmInfEconomica.detalleOrigenOtros.value ==""){
    				alert("Debe capturar el detalle del origen de recursos");
        			return;
    			}
    				
    		}
        	
        }
      if(bandera == 1){
         jsQuitaComas();
         frmInfEconomica.op.value="Alta";
         
         mostrarMascara();
         frmInfEconomica.submit();
        }
  }

  function jsQuitaComas(){
     frmInfEconomica.txtNeto.value = strQuitaComas(frmInfEconomica.txtNeto.value);
     frmInfEconomica.txtFijo.value = strQuitaComas(frmInfEconomica.txtFijo.value);
     frmInfEconomica.txtVariable.value = strQuitaComas(frmInfEconomica.txtVariable.value);
     frmInfEconomica.txtAlquiler.value = strQuitaComas(frmInfEconomica.txtAlquiler.value);
     frmInfEconomica.txtOtrosIngresos.value = strQuitaComas(frmInfEconomica.txtOtrosIngresos.value);
     frmInfEconomica.txtPatrimonio.value = strQuitaComas(frmInfEconomica.txtPatrimonio.value);
     frmInfEconomica.txtIngresosUlt.value = strQuitaComas(frmInfEconomica.txtIngresosUlt.value);
     frmInfEconomica.txtIngresosPen.value = strQuitaComas(frmInfEconomica.txtIngresosPen.value);
     frmInfEconomica.txtIngresosAnt.value = strQuitaComas(frmInfEconomica.txtIngresosAnt.value);
     frmInfEconomica.txtEgresosUlt.value = strQuitaComas(frmInfEconomica.txtEgresosUlt.value);
     frmInfEconomica.txtEgresosPen.value = strQuitaComas(frmInfEconomica.txtEgresosPen.value);
     frmInfEconomica.txtEgresosAnt.value = strQuitaComas(frmInfEconomica.txtEgresosAnt.value);
     frmInfEconomica.txtPromedioUlt.value = strQuitaComas(frmInfEconomica.txtPromedioUlt.value);
     frmInfEconomica.txtPromedioPen.value = strQuitaComas(frmInfEconomica.txtPromedioPen.value);
     frmInfEconomica.txtPromedioAnt.value = strQuitaComas(frmInfEconomica.txtPromedioAnt.value);
     frmInfEconomica.txtBruto.value = strQuitaComas(frmInfEconomica.txtBruto.value);
     
  }
  
  function jsPonComas(){
     frmInfEconomica.txtNeto.value = strPonComas(frmInfEconomica.txtNeto.value);
     frmInfEconomica.txtFijo.value = strPonComas(frmInfEconomica.txtFijo.value);
     frmInfEconomica.txtVariable.value = strPonComas(frmInfEconomica.txtVariable.value);
     frmInfEconomica.txtAlquiler.value = strPonComas(frmInfEconomica.txtAlquiler.value);
     frmInfEconomica.txtOtrosIngresos.value = strPonComas(frmInfEconomica.txtOtrosIngresos.value);
     frmInfEconomica.txtPatrimonio.value = strPonComas(frmInfEconomica.txtPatrimonio.value);
     frmInfEconomica.txtIngresosUlt.value = strPonComas(frmInfEconomica.txtIngresosUlt.value);
     frmInfEconomica.txtIngresosPen.value = strPonComas(frmInfEconomica.txtIngresosPen.value);
     frmInfEconomica.txtIngresosAnt.value = strPonComas(frmInfEconomica.txtIngresosAnt.value);
     frmInfEconomica.txtEgresosUlt.value = strPonComas(frmInfEconomica.txtEgresosUlt.value);
     frmInfEconomica.txtEgresosPen.value = strPonComas(frmInfEconomica.txtEgresosPen.value);
     frmInfEconomica.txtEgresosAnt.value = strPonComas(frmInfEconomica.txtEgresosAnt.value);
     frmInfEconomica.txtPromedioUlt.value = strPonComas(frmInfEconomica.txtPromedioUlt.value);
     frmInfEconomica.txtPromedioPen.value = strPonComas(frmInfEconomica.txtPromedioPen.value);
     frmInfEconomica.txtPromedioAnt.value = strPonComas(frmInfEconomica.txtPromedioAnt.value);
     frmInfEconomica.txtBruto.value = strPonComas(frmInfEconomica.txtBruto.value);
  }

  function trim(s) {
    return s.replace( /^\s*/, "" ).replace( /\s*$/, "" );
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

function jsValidaCuenta(){
  var cuenta =  document.frmInfEconomica.txtNumCuenta.value;
  cuenta =  new String (cuenta);
  cuenta = trim(cuenta);
  if (cuenta!=""){
    if(cuenta.length < 18){
      alert("Verifique: Longitud de Numero de Cuenta - Incorrecto")
      document.frmInfEconomica.txtNumCuenta.value= "";
      document.frmInfEconomica.txtNumCuenta.focus();
    }
    return;
  }
}

  function autoSN() {
    if(document.frmInfEconomica.cboVehiculoPropio.value == 'N')
       document.frmInfEconomica.txtModeloAnio.value = "";
       document.frmInfEconomica.txtModeloAnio.focus();
  }

  window.name="infEconomica";
  
function verificaImportes(campo,id) { 
  var texto = campo.value;
  if (texto.length > 0){
    if(texto * 1 == 0){
      if(id==1){frmInfEconomica.txtConceptoVariable.value = "";}
      else if(id==2) {frmInfEconomica.txtConceptoOtrosIngresos.value = "";}
      else if(id==3) {frmInfEconomica.txtConceptoPatrimonio.value = "";}
      return false;
    }else {return true;}
  }else{
    return true;  
  } 
}

function formatoNumerico(element) {
  var cantidad;
  cantidad = redondear(element.value, 2);  	
  element.value=cantidad;
  element.value=strPonComas(element.value);
}
function jsActualizaDetalle(){
    var elemento= document.getElementById('muestraDetalle');
    elemento.style.display="none";
	
    if(document.frmInfEconomica.cboOrigenRecursos.value*1 == 10){
    	elemento.style.display= "block";
    }else{
    	elemento.style.display="none";
    }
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
<body leftmargin="0" marginwidth="" class="GridItem" onLoad="iniciaMascara();jsCarga();" onKeyDown="javascript:jsVerificarF5()">
<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/InfEconomica">
			
  <table align="center" width="95%" >
   
    <tr>
    <td>
	<table style="margin: 0 auto; text-align: center;">
		<tr>
		  <td style="color:red; font-weight:bold; text-align:center; font-size:20px;">
		    <html:errors/>
		  </td>
		</tr>
	</table>
	</td>
    </tr>
   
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
        <table width="100%" border="0" align="left" cellpadding="0" cellspacing="0">
          <tr>
            <td>
              <table width="100%" border="0" cellpadding="0" cellspacing="0" align="left">
              	<tr>
                  <td class="SubTit">Información Economica</td>
                </tr>
                <tr>
                	<td height="8px"></td>
                </tr>
                <tr>
                  <td>
                    <table width="100%" border="0" cellpadding="0" cellspacing="0">
                      <tr class="etiquetaprinc">
                        <td width="15%"  >&nbsp;</td>
                        <td width="13%" class="trHeader" colspan="2" align="left">Ingresos mensuales</td>
                        <td width="1%"  >&nbsp;</td>
                        <td width="19%" class="trHeader" align="left" >Concepto</td>
                        <td width="2%"></td>
                      	<td width="17%" >&nbsp;</td>
            			<td width="27%" class="trHeader" align="left">Egresos mensuales</td>
                      </tr>
                    </table>  
                    <table width="100%" border="0" cellpadding="0" cellspacing="0">
                      <tr class="etiquetaprinc">
                          <td colspan="8" width="100%">
                          <div id="ingresoBruto" style="display:none;">
			                   <table border="0" width="100%">
									<tr class="etiquetaprinc">
										<td width="16%" height="26" class="datos">Bruto</td>
				                        <td width="14%" colspan="2" >
				                          <html:text property="txtBruto" size="15" title="Ingresos Brutos" styleId="txtBruto"
				                            maxlength="13" onkeypress="return KeyPressNum2(10,2,this)"
				                            onfocus="this.value=strQuitaComas(this.value)"  onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" styleClass="input-upper"/>
				                        </td>
				                        <td width="70%" height="23" colspan="5">&nbsp;</td>
									</tr>
								</table>
	                      </div>
                          </td>
                      </tr>
                    </table>
                    <table width="100%" border="0" cellpadding="0" cellspacing="0">    
                      <tr class="etiquetaprinc">
                        <td height="26" class="datos">Neto</td>
                        <td colspan="2" >
                          <html:text property="txtNeto" size="15" title="Ingresos Netos" styleId="txtNeto"
                            maxlength="13" onkeypress="return KeyPressNum2(10,2,this)"
                            onfocus="this.value=strQuitaComas(this.value)"  onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" styleClass="input-upper"/>
                        </td>                        
                        <td height="23" colspan="3">&nbsp;</td>
                        
                        <td class="datos">Fijo</td>
                        <td>
                          <html:text property="txtFijo" size="15" title="Egresos Netos" maxlength="13"
                            onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                            onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" styleClass="input-upper"/>
                        </td>
                        
                      </tr>
                      <tr class="etiquetaprinc">
                        <td height="26" class="datos">Variable</td>
                        <td height="24" colspan="2" >
                          <html:text property="txtVariable" title="Ingresos Variables" size="15" styleId="txtVariable"
                            maxlength="13" onkeypress="return KeyPressNum2(10,2,this)"
                            onfocus="this.value=strQuitaComas(this.value)" onblur="verificaImportes(this,1); jsValidaNegativo(this); this.value=strPonComas(this.value);" styleClass="input-upper"/>                          
                        </td>
                        <td height="23">&nbsp;</td>
                        <td height="24">                 
                          <html:text property="txtConceptoVariable" maxlength="25" title="Concepto Variable" size="25"
                            onkeypress="keyPressStr2(1);" styleClass="input-upper"/>
                        </td>
                        <td height="23">&nbsp;</td>
                        
                        <td height="24" colspan="1" class="datos">Alquiler / Hipoteca </td>
                        <td>
                          <html:text property="txtAlquiler" title="Alquiler / Hipoteca" maxlength="13" size="15"
                            onkeypress="return KeyPressNum2(10,2,this)"
                            onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" styleClass="input-upper"/>                            
                            <%if(((String) session.getAttribute("cve_vivienda")).equals("2")||
                                 ((String) session.getAttribute("cve_vivienda")).equals("3")){%>
                            	<span class="Estilo3">*</span>
                            <%}%>
                        </td>
                        
                        
                      </tr>
                      <tr class="etiquetaprinc">
                        <td height="26" class="datos">Otros Ingresos</td>
                        <td colspan="2">
                          <html:text property="txtOtrosIngresos" size="15" title="Otros Ingresos" maxlength="13" styleId="txtOtrosIngresos"
                            onkeypress="return KeyPressNum2(10,2,this)"
                            onfocus="this.value=strQuitaComas(this.value)" onblur="verificaImportes(this,2); jsValidaNegativo(this); this.value=strPonComas(this.value);" styleClass="input-upper"/>                          
                        </td>
                        <td height="23">&nbsp;</td>
                        <td>                          
                          <html:text property="txtConceptoOtrosIngresos" title="Concepto Otros Ingresos" maxlength="25"
                            size="25" onkeypress="keyPressStr2(1);" styleClass="input-upper"/>
                        </td>
                        <td colspan="3">&nbsp;</td>   
                      </tr>
                      <tr class="etiquetaprinc">
                        <td height="26" class="datos">Vehiculo Propio</td>
                        <td >
                          <html:select property="cboVehiculoPropio" styleClass="etiquetaprinc" title="Vehiculo Propio" 
                            style="Width:50px;" onchange="autoSN();">
                            <option value="N">NO</option>
                            <option value="S">SI</option>
                          </html:select>
                        </td>
                        <td height="26" align="righ" class="datos">Descripci&oacute;n</td>
                        <td height="23">&nbsp;</td>
                        <td colspan="3">                          
                          <html:text property="txtModeloAnio" title="Marca/Modelo" maxlength="40" size="54" onkeypress="keyPressStr2(1);" styleClass="input-upper"/>
                        </td>
                        <td >&nbsp;</td>                 
                      </tr>
                      <tr class="etiquetaprinc">
                        <td height="26" class="datos">Valor del Patrimonio</td>
                        <td colspan="2">
                          <html:text property="txtPatrimonio" size="15" title="Valor del Patrimonio"
                            maxlength="13" onkeypress="return KeyPressNum2(10,2,this)"
                            onfocus="this.value=strQuitaComas(this.value)" onblur="verificaImportes(this,3); jsValidaNegativo(this); this.value=strPonComas(this.value);" styleClass="input-upper"/>                          
                        </td>
                        <td height="23">&nbsp;</td>
                        <td colspan="2">                          
                          <html:text property="txtConceptoPatrimonio" title="Concepto Patrimonio" maxlength="40" size="54"
                            onkeypress="keyPressStr2(1);" styleClass="input-upper"/>
                        </td>
                        <td >&nbsp;</td>
                        </tr>
                        <tr class="etiquetaprinc">
                        <td height="26" class="datos">Origen de los recursos</td>
                    	<td colspan="2">
		                    <html:select property="cboOrigenRecursos" onchange="jsActualizaDetalle()" style="Width:90%;" styleClass="input-upper">
		                      <html:optionsCollection property="listaOrigenRecursos" label="nombre" value="valor"/>
		                    </html:select>
		                <span class="Estilo3">*</span>
                  		</td>    
                  		
                  		<td class="datos">
                  			efirma:
                  		</td>
                  		<td>
                  		    <html:text property="efirma" styleId="efirma" title="efirma" maxlength="15" size="15" styleClass="input-upper" onkeypress="keyPressStr2(1);" />
                  		</td>
                  		
                  		<td height="23">&nbsp;</td>
                  		<td colspan="2">
                  			
                  			<div id="muestraDetalle" style="display:none;">
                  				<html:text property="detalleOrigenOtros" title="Detalle" maxlength="80" size="54" styleClass="input-upper"/>
                  			</div>
                  			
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
              <table width="90%" border="0" cellpadding="0" cellspacing="0" align="left">
                <tr>
                  <td colspan="6" class="SubTit">Referencias Bancarias</td>
                </tr>
                <tr>
                  <td colspan="6">&nbsp;</td>
                </tr>
                <tr>
                  <td width="8%" class="datos">Banco</td>
                  <td width="20%">
                    <html:select property="cboBanco" style="Width:63%;" styleClass="input-upper" >
                       <html:option key="seleccionar" value=""></html:option>
                      <html:optionsCollection property="listaBanco" label="nombre" value="valor" />
                    </html:select>
                  </td>
                  <td width="17%" class="datos"><span>Tipo de Cuenta</span></td>
                  <td width="21%">
                    <html:select property="cboTipoCta" style="Width:70%;" styleClass="input-upper">
                      <html:optionsCollection property="listaTipoCuenta" label="nombre" value="valor"/>
                    </html:select>
                  </td>
                  <td width="15%" class="datos">No de Cuenta</td>
                  <td width="21%">
                    <html:text property="txtNumCuenta" size="25" maxlength="18"
                      onkeypress="return KeyPressNum(0,0,this)" onblur="" styleClass="input-upper"/>
                  </td>
                </tr>                
              </table>
           </td>
          </tr>
          <tr>
            <td>&nbsp;</td>
            </tr>
          <tr>
           <td>
              <table width="65%" border="0" cellpadding="0" cellspacing="1" align="left">
                <tr>                  
                  <td width="20%" class="trHeader" colspan="2">&nbsp;</td>
                  <td width="22%" align="center" class="trHeader">Ultimo Mes</td>
                  <td width="22%" align="center" class="trHeader">Penultimo Mes </td>
                  <td width="22%" align="center" class="trHeader">Antepenultimo Mes </td>
                </tr>   
                <tr>
                  <td >&nbsp;</td>
                  <td class="datos" align="center" height="24">Ingresos</td>
                  <td align="center">
                    <html:text property="txtIngresosUlt" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);" styleClass="input-upper"/>
                  </td>
                  <td align="center">
                    <html:text property="txtIngresosPen" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);" styleClass="input-upper"/>
                  </td>
                  <td align="center">
                    <html:text property="txtIngresosAnt" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);" styleClass="input-upper"/>
                  </td>
                </tr>
                <tr>
                  <td>&nbsp;</td>
                  <td class="datos" align="center" height="24">Egresos</td>
                  <td align="center">
                    <html:text property="txtEgresosUlt" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);" styleClass="input-upper"/>
                  </td>
                  <td align="center">
                    <html:text property="txtEgresosPen" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);" styleClass="input-upper"/>
                  </td>
                  <td align="center">
                    <html:text property="txtEgresosAnt" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);" styleClass="input-upper"/>
                  </td>
                </tr>
                <tr>
                  <td>&nbsp;</td>
                  <td class="datos" align="center" height="24">Saldo Promedio</td>
                  <td align="center">
                    <html:text property="txtPromedioUlt" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);" styleClass="input-upper"/>
                  </td>
                  <td align="center">
                    <html:text property="txtPromedioPen" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);" styleClass="input-upper"/>
                  </td>
                  <td align="center">
                    <html:text property="txtPromedioAnt" size="15" maxlength="13"
                      onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)"
                      onblur="this.value=strPonComas(this.value);" styleClass="input-upper"/>
                  </td>
                </tr>
              </table>
            </td>
          </tr>
          <tr>
            <td>&nbsp;</td>
          </tr>          
          <tr>
           <td>
            <table width="95%" height="54">
              <tr>
                 <td width="80%">&nbsp;</td>
                <td width="20%">
                 <div align="center">
                   <botonTag:imageLink img="save.png"    action="GUARDAR DATOS" id="GUARDAR DATOS" call="JavaScript:jsGuardar();" page="pgInformacion_Economica" key="btnGuardar_DatosInformacionEconomica"  />
                   <!-- Botón Guardar  -->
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
  <html:hidden property="op"/>
</html:form>
</div>
</body>
</html>
