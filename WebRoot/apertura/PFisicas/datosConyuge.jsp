<%@ page import="hildebrando.framework.util.Fechas"%>

<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<%
java.util.Date FechaAct = new java.util.Date();
String Fecha=Fechas.strFormateaFecha(FechaAct,"dd/MM/yyyy", false);
    
response.setHeader("Cache-Control","no-cache");
response.setHeader("Cache-Control","no-store");
response.setHeader("Pragma","no-cache"); 
response.setDateHeader ("Expires", 0);
%>
<html:html>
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
	document.frmDatosConyuge.txtRFC.value = '<bean:write name="formaConyuge"  property="txtRFC" />';
	posicionaCombo(document.frmDatosConyuge.cboProfesion,'<bean:write name="formaConyuge"  property="cboProfesion" />');
	posicionaCombo(document.frmDatosConyuge.cboGiroEmpresa,'<bean:write name="formaConyuge"  property="cboGiroEmpresa" />');
	posicionaCombo(document.frmDatosConyuge.cboTipoContrato,'<bean:write name="formaConyuge"  property="cboTipoContrato" />');	
	jsValidaProfesion();
}

function jsValidaProfesion(){
  if((document.frmDatosConyuge.cboProfesion.value == 29 ||
       document.frmDatosConyuge.cboProfesion.value == 30 ||
       document.frmDatosConyuge.cboProfesion.value == 32 ||
       document.frmDatosConyuge.cboProfesion.value == 34) ){
       posicionaCombo(document.frmDatosConyuge.cboGiroEmpresa,"0");
       posicionaCombo(document.frmDatosConyuge.cboTipoContrato,"0");
       document.frmDatosConyuge.txtPuesto.value = '';
       document.frmDatosConyuge.txtEmpresa.value = '';
       document.frmDatosConyuge.txtInicioLaboral.value = '';
       document.frmDatosConyuge.txtContratoAct.value = '';
       document.frmDatosConyuge.txtIngresosFijos.value = '0.00';
       document.frmDatosConyuge.txtIngresosVariables.value = '0.00';
       document.frmDatosConyuge.txtConceptoVariables.value = '';
       document.frmDatosConyuge.txtOtrosIngresos.value = '0.00';
       document.frmDatosConyuge.txtActEmpresa.value = '';       
       document.frmDatosConyuge.txtConceptoOtrosIngresos.value = '';
       jsHabilita(false);       
  }
  else{
       jsHabilita(true); 
  }
}

function jsHabilita(valor){
       Habilitacombo(document.frmDatosConyuge.cboGiroEmpresa,valor);
       Habilitacombo(document.frmDatosConyuge.cboTipoContrato,valor);
       Habilitatexto(document.frmDatosConyuge.txtConceptoOtrosIngresos,valor);       
       Habilitatexto(document.frmDatosConyuge.txtActEmpresa,valor);
       Habilitatexto(document.frmDatosConyuge.txtPuesto,valor);
       Habilitatexto(document.frmDatosConyuge.txtEmpresa,valor);
       Habilitatexto(document.frmDatosConyuge.txtInicioLaboral,valor);
       Habilitatexto(document.frmDatosConyuge.txtContratoAct,valor);
       Habilitatexto(document.frmDatosConyuge.txtIngresosFijos,valor);
       Habilitatexto(document.frmDatosConyuge.txtIngresosVariables,valor);
       Habilitatexto(document.frmDatosConyuge.txtConceptoVariables,valor);
       Habilitatexto(document.frmDatosConyuge.txtOtrosIngresos,valor);
}

function jsValidaProfesionRequerido(){
	var profesion = document.frmDatosConyuge.cboProfesion.value;	     
	if(profesion == "")
	{
		alert('Campo requerido');
		profesion.focus();
		return false;
	}	
	else{
		return true;
	}
}

function jsGuardar(){
  if (jsValidarRequeridos("txtPaterno, txtNombre, txtRFC", frmDatosConyuge)
  		&& jsValidaProfesionRequerido()){  
    if(!(document.frmDatosConyuge.cboProfesion.value == 29 ||
       document.frmDatosConyuge.cboProfesion.value == 30 ||
       document.frmDatosConyuge.cboProfesion.value == 32 ||
       document.frmDatosConyuge.cboProfesion.value == 34) ){
       if (strQuitaComas(frmDatosConyuge.txtIngresosFijos.value)=="0.00"&&
           strQuitaComas(frmDatosConyuge.txtIngresosVariables.value)=="0.00"&&
           strQuitaComas(frmDatosConyuge.txtOtrosIngresos.value)=="0.00"){
         alert('Debe Capturar un Ingreso Mensual');
         frmDatosConyuge.txtIngresosFijos.focus();
         return;
       }      
       if (strQuitaComas(frmDatosConyuge.txtIngresosVariables.value)!="0.00"&&
           frmDatosConyuge.txtConceptoVariables.value.length == 0){
          alert('Debe Ingresar un Concepto del Ingreso Variable');
          frmDatosConyuge.txtConceptoVariables.focus();
          return;
       }
       if (strQuitaComas(frmDatosConyuge.txtOtrosIngresos.value)!="0.00"&&
                frmDatosConyuge.txtConceptoOtrosIngresos.value.length == 0){
          alert('Debe Ingresar un Concepto de Otros Ingresos');
          frmDatosConyuge.txtConceptoOtrosIngresos.focus();
          return;
       }
    }
    frmDatosConyuge.txtIngresosFijos.value = strQuitaComas(frmDatosConyuge.txtIngresosFijos.value);
    frmDatosConyuge.txtIngresosVariables.value = strQuitaComas( frmDatosConyuge.txtIngresosVariables.value);
    frmDatosConyuge.txtOtrosIngresos.value = strQuitaComas(frmDatosConyuge.txtOtrosIngresos.value);
    frmDatosConyuge.op.value="Alta";
    jsHabilita(true);
    jsQuitaComas();   
    
    mostrarMascara();
    frmDatosConyuge.submit();
  }
}

function calcularRFC(){
  if (document.frmDatosConyuge.txtNombre.value != "" &&
      document.frmDatosConyuge.txtPaterno.value != "" &&
      document.frmDatosConyuge.txtFechaNacimiento.value != "" ){
      document.frmDatosConyuge.op.value="RFC";
      
      mostrarMascara();
      document.frmDatosConyuge.submit();
  } else {
    document.frmDatosConyuge.txtCliRfc.value = "";
  }
}

function VeriFecha(){
  var fecha=document.frmDatosConyuge.txtFechaNacimiento.value;
  var anio= Number(fecha.substring(6,10)) + 18;
  fecha=fecha.substring(0,6)+ anio;
  document.frmDatosConyuge.txtFechaN.value=fecha;
  if (!FechaMenor(document.frmDatosConyuge.txtFechaN,document.frmDatosConyuge.txtFechaAct)){
    document.frmDatosConyuge.txtFechaNacimiento.focus();
    document.frmDatosConyuge.txtFechaNacimiento.value="";
  }
}

function formatoNumerico(element) {
  var cantidad;
  cantidad=redondear(element.value, 2);
  element.value=cantidad;
  element.value=strPonComas(element.value);
}

function jsQuitaComas(){
  frmDatosConyuge.txtIngresosFijos.value = strQuitaComas(frmDatosConyuge.txtIngresosFijos.value);
  frmDatosConyuge.txtIngresosVariables.value = strQuitaComas(frmDatosConyuge.txtIngresosVariables.value);
  frmDatosConyuge.txtOtrosIngresos.value = strQuitaComas(frmDatosConyuge.txtOtrosIngresos.value);
}

function jsPonComas(){
  frmDatosConyuge.txtIngresosFijos.value = strPonComas(frmDatosConyuge.txtIngresosFijos.value);
  frmDatosConyuge.txtIngresosVariables.value = strPonComas(frmDatosConyuge.txtIngresosVariables.value);
  frmDatosConyuge.txtOtrosIngresos.value = strPonComas(frmDatosConyuge.txtOtrosIngresos.value);
}

function verificaImportes(campo,id) { 
  var texto = campo.value;
  if (texto.length > 0){
    if(texto * 1 == 0){
      if(id==1){frmDatosConyuge.txtConceptoVariables.value = "";}
      else if(id==2) {frmDatosConyuge.txtConceptoOtrosIngresos.value = "";}
      return false;
    }else {return true;}
  }else{
    return true;  
  } 
}

function validaFechaActual(txtFec){
  var inicio=txtFec.value.substring(6,10)
    +"/"+txtFec.value.substring(3,5)
    +"/"+txtFec.value.substring(0,2)
  var dFechaHoy = new Date();
  var dFecha = new Date(inicio);
  if(dFecha > dFechaHoy) {
    alert("No puede ingresar una fecha mayor a la de hoy");
    txtFec.value="";
  }
}

function isMin(fContra)
{
  if(frmDatosConyuge.txtInicioLaboral.value!="" && fContra.value!=""){
  	  var dContra = fContra.value.split("/");
	  //if(frmDatosConyuge.txtInicioLaboral.value == "")
	  //{
	  //   alert("Verificar inicio laboral.");
	  //   frmDatosConyuge.txtInicioLaboral.value = fContra.value;
	  //   return;
	  //}
	  var dIniLab = frmDatosConyuge.txtInicioLaboral.value.split("/");
	
	  var yContra =dContra[2] + dContra[1] + dContra[0];
	  var yIniLab =dIniLab[2] + dIniLab[1] + dIniLab[0];
	  
	  if(yContra <= yIniLab)
	  {
	     alert("Verificar inicio de contrato.");
	     fContra.value="";
	     return;
	  }
	  calcula();
  }
  
}

function jsFMax(fecha)
{
   if(fecha.value=="")
   	 return true;
   var fMax = "<%=(String) session.getAttribute("fNow")%>";
   var arFech = fecha.value.split("/");
   var vFech = arFech[2]*10000 + arFech[1]*100 + arFech[0] * 1;
   if(fMax>vFech)
   	 return true;
   alert("verificar fecha");
   fecha.value="";
   return false;
}

function calculaEdad(txtFecha)
{
   if(getEdad(txtFecha.value)<=16)
   {
     alert('verificar inicio laboral');
     txtFecha.value = '';
     return;
   }
}

function getEdad(nFech)
{
   var strFech = frmDatosConyuge.txtFechaNacimiento.value;
   var date = strFech.split("/");
   var iniWrk = nFech.split("/");
   var edad=iniWrk[2] - date[2] - 1;
   if ( iniWrk[1] + 1 - date[1] < 0)
      return edad;
   if ( iniWrk[1] + 1 - date[1] > 0)
      return edad+1;
   if ( iniWrk[0] - date[0] >= 0)
      return edad + 1;
   return edad;
}

  window.name="datosConyuge";

</script>

</head>
<body leftmargin="0" marginwidth="" class="GridItem" onLoad="iniciaMascara();jsCarga();jsPonComas();" onKeyDown="javascript:jsVerificarF5()">
<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/DatosConyuge">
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
              <table width="95%" border="0" cellpadding="0" cellspacing="0" align="left">
                <tr>
                  <td colspan="6" class="SubTit">Datos del Cónyuge</td>
                </tr>
                <tr>
    				<td colspan="6" height="8"></td>
				</tr>
                <tr>
                  <td class="datos">Paterno</td>
                  <td>
                    <html:text property="txtPaterno" styleClass="input-upper" maxlength="15" 
                     title="Paterno" onkeypress="keyPressStr2(0);" onblur="calcularRFC();"/>
                    <span class="Estilo3">*</span>
                  </td>
                  <td class="datos">Materno</td>
                  <td>
                    <html:text property="txtMaterno" styleClass="input-upper" maxlength="15" title="Materno" 
                     onkeypress="keyPressStr2(0);" onblur="calcularRFC();"/>
                  </td>
                  <td class="datos">Nombre (s)</td>
                  <td>
                  	<html:text property="txtNombre" styleClass="input-upper" maxlength="45"  title="Nombre" 
                  	 onkeypress="keyPressStr2(0);" onblur="calcularRFC();"/>
                  <span class="Estilo3"> *</span></td>
                </tr>
                <tr>
                  <td width="10%" height="26" class="datos">Fecha de Nacimiento </td>
                  <td width="22%"><html:text property="txtFechaNacimiento" size="13" title="Contrato Actual" maxlength="10" readonly="true" styleClass="input-upper"/>
                    &nbsp;<a href="javascript:MuestraCalendario(document.frmDatosConyuge.txtFechaNacimiento,'<%=request.getContextPath()%>/general/','false'); validaFechaActual(document.frmDatosConyuge.txtFechaNacimiento); calcularRFC();">
                    <IMG vaalt="Indicar la fecha" align="absmiddle" border="0" src="<%=request.getContextPath()%>/images/calendar.gif"></a><span class="Estilo3">*</span> </td>
                  <td width="12%"class="datos">R.F.C. <br><span class="Campo">XXXXAAMMDDXXX</span></td>
                  <td width="22%">
                    <html:text property="txtRFC" styleClass="input-upper" maxlength="13" readonly="true"/>
                  </td>
                  <td width="35%" colspan="2">&nbsp;</td>
                </tr>
                <tr>
    				<td colspan="6" height="8"></td>
				</tr>                
                <tr>
                  <td colspan="6" class="SubTit">Datos Laborales</td>
                </tr>
                <tr>
    				<td colspan="6" height="8"></td>
				</tr> 
                <tr>
                  <td height="26" class="datos"><span>Profesi&oacute;n</span></td>
                  <td>
                    <span class="etiquetaprinc">
                      <html:select property="cboProfesion" styleClass="etiquetaprinc"
                        style="Width:170px;" title="Profesion" onchange="jsValidaProfesion()" >                        
                        <html:optionsCollection property="listaProfesion" label="nombre" value="valor"/>
                      </html:select>
                      <span class="Estilo3">*</span>
                    </span>
                  </td>
                  <td class="datos"><span>Puesto</span></td>
                  <td>
                    <html:text property="txtPuesto" styleClass="input-upper" size="25" title="Puesto" 
                      maxlength="25"  onkeypress="keyPressStr2(1);"/>
                  </td>
                  <td class="datos"><span>Empresa</span></td>
                  <td>
                    <html:text property="txtEmpresa" styleClass="input-upper" size="25" title="Empresa" 
                      maxlength="45" onkeypress="keyPressStr2(1);"/>
                  </td>
                </tr>
                <tr>
                  <td height="26" class="datos"><span>Giro de la Empresa</span></td>
                  <td>
                    <span class="etiquetaprinc">
                      <html:select property="cboGiroEmpresa" styleClass="input-upper" style="Width:170px;" >
                        <html:option value="0">&nbsp; </html:option>
                        <html:optionsCollection property="listaGiro" label="nombre" value="valor"/>
                      </html:select>
                    </span>
                  </td>
                  <td height="26" class="datos"><span>Actividad Principal </span></td>
                  <td>
                    <html:text property="txtActEmpresa" size="25" title="Actividad Principal" maxlength="45" onkeypress="keyPressStr2(1);" styleClass="input-upper"/>
                  </td>
                  <td class="datos">Tipo de contrato actual</td>
                  <td>
                    <span class="etiquetaprinc">
                      <html:select property="cboTipoContrato" styleClass="etiquetaprinc"
                  	    style="Width:145px;" title="Tipo Contrato" >
                  	    <html:optionsCollection property="listaTipoContrato" label="nombre" value="valor"/>
                      </html:select>
                    </span>
                  </td>
                </tr>
                <tr>
                  <td height="26" class="datos">Inicio Laboral</td>
                  <td>                    
                    <html:text property="txtInicioLaboral" styleClass="input-upper" size="13" title="Inicio Laboral" 
                      maxlength="10"  readonly="true" onfocus="calculaEdad(this);jsFMax(this);"/>
                    &nbsp;<a href="javascript:MuestraCalendario(document.frmDatosConyuge.txtInicioLaboral,'<%=request.getContextPath()%>/general/','false');document.frmDatosConyuge.txtInicioLaboral.focus()">
                    <IMG vaalt="Indicar la fecha" align="absmiddle" border="0" src="<%=request.getContextPath()%>/images/calendar.gif"></a>                    
                  </td>
                  <td height="24" class="datos">Fecha del contrato actual </td>
                  <td>
                    <html:text property="txtContratoAct" styleClass="input-upper" size="13" title="Contrato Actual"  
                      maxlength="10" readonly="true"  onfocus="isMin(this);jsFMax(this);"/>
                    &nbsp;<a href="javascript:MuestraCalendario(document.frmDatosConyuge.txtContratoAct,'<%=request.getContextPath()%>/general/','false');document.frmDatosConyuge.txtContratoAct.focus()">
                    <IMG vaalt="Indicar la fecha" align="absmiddle" border="0" src="<%=request.getContextPath()%>/images/calendar.gif"></a>
                  </td>
                  <td height="24" valign="top" class="etiquetaprinc">&nbsp;</td>
                  <td width="191"><span class="etiquetaprinc"></span></td>
                </tr>
              </table>
            </td>
          </tr>
          <tr>
  			<td colspan="6" height="8"></td>
		  </tr>
          <tr>
             <td colspan="6" class="SubTit">
	             Información Económica
	             <span class="Estilo3">*</span>
             </td>
          </tr>
          <tr>
    		<td colspan="6" height="8"></td>
		  </tr>
          <tr>
           <td>
              <table width="65%" border="0" cellpadding="0" cellspacing="0" align="left">
                <tr class="etiquetaprinc">
                  <td>
                    <table border="0" cellpadding="0" cellspacing="0" align="left">
                      <tr class="etiquetaprinc">
                        <td width="8%" >&nbsp;</td>
                        <td width="8%" class="trHeader" align="left">Ingresos mensuales</td>
                        <td width="1%">&nbsp;</td>
                        <td width="10%" class="trHeader" align="left">Concepto</td>
                      </tr>
                      <tr class="etiquetaprinc">
                        <td height="26" class="datos">Fijo</td>
                        <td>
                          <html:text property="txtIngresosFijos" styleClass="input-upper" size="15" title="Ingresos Fijos" 
                            maxlength="13" onkeypress="return KeyPressNum2(10,2,this)" 
                            onfocus="this.value=strQuitaComas(this.value)" onblur="formatoNumerico(this)"/>
                        </td>
                        <td colspan="2">&nbsp;</td>
                      </tr>
                      <tr class="etiquetaprinc">
                        <td height="26" class="datos">Variable</td>
                        <td height="24">
                          <html:text property="txtIngresosVariables" styleClass="input-upper" size="15" title="Ingresos Variables" 
                            maxlength="13" onkeypress="return KeyPressNum2(10,2,this)" 
                            onfocus="this.value=strQuitaComas(this.value)" onblur="verificaImportes(this,1); formatoNumerico(this);"/>
                        </td>
                        <td >&nbsp;</td>
                        <td height="24">
                          <html:text property="txtConceptoVariables" styleClass="input-upper" size="25"  title="Concepto Variables"
                          maxlength="25" onkeypress="keyPressStr2(1);"/>
                        </td>
                      </tr>
                      <tr class="etiquetaprinc">
                        <td height="26" class="datos">Otros Ingresos</td>
                        <td>
                          <html:text property="txtOtrosIngresos" styleClass="input-upper" size="15" title="Otros Ingresos" 
                            maxlength="13" onkeypress="return KeyPressNum2(10,2,this)" 
                            onfocus="this.value=strQuitaComas(this.value)" onblur="verificaImportes(this,2); formatoNumerico(this);"/>                          
                        </td>
                        <td >&nbsp;</td>
                        <td>                          
                          <html:text property="txtConceptoOtrosIngresos" styleClass="input-upper" title="Concepto Otros Ingresos" size="25"  
                            maxlength="25" onkeypress="keyPressStr2(1);"/>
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
            <table width="95%" height="54">
              <tr>
                <td width="95%" colspan="3" class="datos"><bean:write name="frmDatosConyuge" property="msg"/></td>
                <td width="5%" align="center">
                  <a href="javaScript: jsGuardar()">                  	
               		<img src="<%=request.getContextPath()%>/images/save.png" width="24" height="24"  border="0">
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
  <html:hidden property="op"/>
  <input type="hidden" name="txtFechaN"/>
  <input type="hidden" name="txtFechaAct"  value="<%=Fecha%>"/>
  <input name="txtFecha" id="txtFecha" type="hidden" value="<%=Fecha%>"/>  
</html:form>
</div>
</body>
</html:html>

