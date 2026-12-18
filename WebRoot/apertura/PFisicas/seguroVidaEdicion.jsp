<%@ page import="hildebrando.framework.util.Fechas"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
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
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function js_Load(){
  posicionaCombo(document.frmSeguroVidaEdicion.cboSexo,'<bean:write name="formaSeguro"  property="cboSexo" />');
  posicionaCombo(document.frmSeguroVidaEdicion.cboParentesco,'<bean:write name="formaSeguro"  property="cboParentesco" />');
  posicionaCombo(document.frmSeguroVidaEdicion.cboTipoTel,'<bean:write name="formaSeguro"  property="cboTipoTel" />');
  frmSeguroVidaEdicion.txtRFC.value = '<bean:write name="formaSeguro"  property="txtRFC" />';  
}

var sRen;
var sRenAnt;

function jsValidaSexo(){
	var sexo = document.frmSeguroVidaEdicion.cboSexo;	     
	if(sexo.selectedIndex == 0)
	{
		alert('Campo requerido');
		sexo.focus();
		return false;
	}	
	else
		return true;
}

function jsValidaParentesco(){
	var parentesco = document.frmSeguroVidaEdicion.cboParentesco;    
	if(parentesco.selectedIndex == 0)
	{
		alert('Campo requerido');
		parentesco.focus();
		return false;
	}	
	else
		return true;
}

function jsValidaFechaNacimiento(){
	var FechaNacimiento = document.frmSeguroVidaEdicion.txtFechaNacimiento.value;
	var cFechaNacimiento  = document.getElementById("calFechaNacimiento");
	if(FechaNacimiento == "")
	{
		alert('Campo requerido');
		cFechaNacimiento.focus();
		return false;
	}	
	else
		return true;
}

function jsAgregar(){
  if(jsValidarRequeridos("txtPaterno, txtNombre", frmSeguroVidaEdicion)
  	&& jsValidaFechaNacimiento() && jsValidarRequeridos("txtRFC", frmSeguroVidaEdicion)
  	&& jsValidaSexo() && jsValidaParentesco()){
    if(frmSeguroVidaEdicion.cboTipoTel.value != ""){
      if(!jsValidarRequeridos("txtLada, txtTelefono", frmSeguroVidaEdicion)){
        return;
      } 
    }
    frmSeguroVidaEdicion.op.value='Alta';
   mostrarMascara();
    frmSeguroVidaEdicion.submit();
  }
  else{return;}  
}

function jsEliminar(){
  frmSeguroVidaEdicion.op.value="Eliminar";
  mostrarMascara();
  frmSeguroVidaEdicion.submit();
}

function jsLimpiar(){
  frmSeguroVidaEdicion.op.value="Limpiar";
  mostrarMascara();
  frmSeguroVidaEdicion.submit();
}

function trim(s) {
  return s.replace( /^\s*/, "" ).replace( /\s*$/, "" );
}

function jsVerficaCeros(campo){
  var texto = trim(campo.value);
  if (texto.length > 0){
    if(texto * 1 == 0){
      alert("Verificar los datos");
      campo.value = "";
      campo.focus();
      return false;
    }
    else {return true;}
  }
  else {return true;}
}

function jsValidaLongitudTel(aux){
  var digitos = 0;
  var lada;
  var telefono;

  if(aux == 1 ){
    lada =  frmSeguroVidaEdicion.txtLada.value;
    telefono =  frmSeguroVidaEdicion.txtTelefono.value;
    ext = frmSeguroVidaEdicion.txtExtension.value;
  }

  lada = new String (lada);
  lada = trim(lada);

  telefono = new String (telefono);
  telefono = trim(telefono);

  if (lada.length>0 || telefono.length>0){
    digitos = Number(lada.length) + Number(telefono.length);

    if(digitos < 10 || digitos > 10){
      alert("Verifique: Lada y Telefono - Longitud Incorrecta")
      if(aux == 1 ){
        frmSeguroVidaEdicion.txtLada.value = "";
        frmSeguroVidaEdicion.txtTelefono.value = "";
        ext = frmSeguroVidaEdicion.txtExtension.value;
        frmSeguroVidaEdicion.txtLada.focus();
      }
    }
  }
}

function calcularRFC(){
  if (frmSeguroVidaEdicion.txtNombre.value != "" &&
      frmSeguroVidaEdicion.txtPaterno.value != "" &&
      frmSeguroVidaEdicion.txtFechaNacimiento.value != "" ){
      frmSeguroVidaEdicion.op.value='Rfc';
      mostrarMascara();
      frmSeguroVidaEdicion.submit();
  } else {
    frmSeguroVidaEdicion.txtRFC.value = "";
  }
}

function enviarBen(valor){
	frmSeguroVidaEdicion.op.value='Consulta';
	frmSeguroVidaEdicion.idBeneficiario.value=valor;
	 
	mostrarMascara();
	frmSeguroVidaEdicion.submit();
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

window.name="seguroVida";

function blinklink(objToBlink)
{
if (document.getElementById(objToBlink).style.visibility=="hidden")
	{
	document.getElementById(objToBlink).style.visibility="visible";
	}
else
	{
	document.getElementById(objToBlink).style.visibility="hidden";
	}
timer=setTimeout("blinklink('" + objToBlink + "')",750);
}

function stoptimer()
{
clearTimeout(timer);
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
<body leftmargin="0" marginwidth="" class="GridItem" onload="iniciaMascara();js_Load()" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/SeguroVidaEdicionAction">
  <table align="center" width="95%" >
    <tr>
      <td width="100%">
        <table width="95%" border="0" align="center" cellpadding="0" cellspacing="0">
          <tr>
          <td class="LabelRed">
              <bean:write name="frmSeguroVidaEdicion" property="mensajeValidador"/>
          </td>
          </tr>          
 
          <tr>
            <td>
              <table width="95%" border="0" cellpadding="0" cellspacing="0" align="center">
                <tr>
                  <td height="100%" colspan="3" valign="top">
                    <table width="100%" border="0" cellpadding="0" cellspacing="0" align="center">
                      <tr>
                        <td class="SubTit">Beneficiarios en caso de remanente (m&aacute;ximo 2) </td>
                      </tr>
                      <tr>
                        <td height="8" ></td>
                      </tr>
                      <tr>
                      	<td>
                     	  <table width="60%" id="tblDatos" align="center" border="0" cellspacing="2">
			                <tr class="datosConFondo">
			                  <td width="70%" align="center" >Nombre</td>
			                  <td width="30%" align="center" >Parentesco</td>
			                </tr> 
			                <%int i=0; %>
				              <logic:notEmpty name="listaValor">
				                <logic:iterate id="valorItem" name="listaValor">
				                <%if(i%2==0) {%>
				                  <tr class="datos1" onClick="javascript:enviarBen('<bean:write name="valorItem" property="idBeneficiario"/>');">
				                <%}else{ %>
				                  <tr class="datos2" onClick="javascript:enviarBen('<bean:write name="valorItem" property="idBeneficiario"/>');">
				                <%} %>
				                <td>
				                  <bean:write name="valorItem" property="nombre"/>
				                  &nbsp;<bean:write name="valorItem" property="paterno"/>
				                  &nbsp;<bean:write name="valorItem" property="materno"/>
				                </td>
				                <td align="center">
				                  &nbsp;<bean:write name="valorItem" property="catParentescos.descripcion"/>
				                </td>
				               </tr>
				               <%i++; %>
				                </logic:iterate>	                
				              </logic:notEmpty>               
			              </table>
                      	</td>
                      </tr>
                    </table>
                  </td>
                </tr>
                <tr>
                  <td colspan="3" class="Estilo3" align="center">
                  	<bean:write name="frmSeguroVidaEdicion" property="msg"/>
                  </td>
                </tr>
                <tr>
                  <td colspan="3" height="8"></td>
                </tr>
                <tr>
                  <td>
                    <table width="100%" border="0" cellpadding="0" cellspacing="0" align="center">
                      <tr>
                        <td colspan="6" class="SubTit">Datos del Beneficiario</td>
                      </tr>
                      <tr>
                        <td colspan="6" height="8" ></td>
                      </tr>
                      <tr>
                        <td class="datos">Paterno</td>
                  		<td><html:text property="txtPaterno" maxlength="45" title="Paterno" onkeypress="keyPressStr2(0);" onblur="calcularRFC();" styleClass="input-upper"/>
                    	 	<span class="Estilo3">*</span>
                    	</td>
                  		<td class="datos">Materno</td>
                  		<td><html:text property="txtMaterno" maxlength="45" title="Materno" onkeypress="keyPressStr2(0);" onblur="calcularRFC();" styleClass="input-upper"/></td>
                  		<td class="datos">Nombre (s)</td>
                  		<td><html:text property="txtNombre" maxlength="45"  title="Nombre" onkeypress="keyPressStr2(0);" onblur="calcularRFC();" styleClass="input-upper"/>
                  			<span class="Estilo3">*</span>
                  		</td>
                	  </tr>
                	  <tr>
                  	    <td width="10%" class="datos">Fecha de Nacimiento </td>
                  		
                  		
                  		
                  		<td width="22%"><html:text property="txtFechaNacimiento" size="13" title="Contrato Actual" maxlength="10" readonly="true" onblur="lostFocusDate(this);" styleClass="input-upper"/>
                    		&nbsp;<a onfocus="javascript:blinklink('reqFechaNacimiento');"
                    				onblur="javascript:stoptimer();" 
                    			name="calFechaNacimiento" href="javascript:MuestraCalendario(frmSeguroVidaEdicion.txtFechaNacimiento,'<%=request.getContextPath()%>/general/','false'); validaFechaActual(frmSeguroVidaEdicion.txtFechaNacimiento); calcularRFC();">
                    		<IMG vaalt="Indicar la fecha" align="absmiddle" border="0" src="<%=request.getContextPath()%>/images/calendar.gif"></a>
                    		<span id="reqFechaNacimiento" class="Estilo3">*</span>                 		                    		 
                    	</td>
                  		
                  		<td class="datos" valign="top">R.F.C.<br><span class="Campo">XXXXAAMMDDXXX</span></td>
                        <td>
                          	<html:text property="txtRFC" title="RFC" onkeypress="keyPressStr2(0);" maxlength="13" readonly="false" styleClass="input-upper"/>
                        	<span class="Estilo3">*</span>  
                        </td>                      
                        <td class="datos" valign="middle">Sexo:</td>
                        <td>
                          <html:select property="cboSexo" styleClass="input-upper" title="Opción de Sexo" style="width:145px ">
                            <option value="-1"> </option>
                            <option value="M">Masculino</option>
                            <option value="F">Femenino</option>
                          </html:select>
                          <span class="Estilo3">*</span>
                        </td>
                	  </tr>                      
                      <tr height="30">                        
                        <td class="datos" valign="middle">Parentesco:</td>
                        <td width="20%">
                          <html:select property="cboParentesco" title="Opción de Parentesco" style="Width:145px;" styleClass="input-upper">                      	    
                      	    <html:optionsCollection property="listaParentescos" label="nombre" value="valor"/>
                    	  </html:select>
                          <span class="Estilo3">*</span>
                        </td>
                        <td class="datos">Email:</td>
                        <td colspan="2">
                          <html:text property="txtEmail" styleClass="input-upper" size="30" title="Email"
                            maxlength="60" onblur="isEmailAddress(txtEmail);"/>
                        </td>
                  		<td width="21%">&nbsp;</td>
                      </tr>                      
                      <tr>
                        <td class="etiquetaprinc"  colspan="6">
                          <table width="100%">
                		    <tr>
                              <td class="SubTit" >Tel&eacute;fono</td>
                            </tr>
                            <tr>
                              <td heigh="8"></td>
                            </tr>
							<tr>
							  <td>
							    <table width="70%" align="left">
                          		    <tr>
                            			  <td width="17%" class="datos"><div align="center">Tipo:</div></td>
                            			  <td width="8%" align="center" class="datos">Lada:</td>
                            			  <td width="6%" class="etiqueta">&nbsp;</td>
                            			  <td width="14%" align="center" class="datos">N&uacute;mero:</td>
                            			  <td width="6%" align="center">&nbsp;</td>
                            			  <td width="8%"><div align="center" class="datos">Ext:</div></td>
                          			</tr>
                          			<tr>
                            			  <td align="left">
                              			<html:select property="cboTipoTel" title="Opción de Telefono" style="Width:100px;" styleClass="input-upper" >
                    			  			  <html:optionsCollection property="listaTelefonos" label="nombre" value="valor"/>
                  	  					</html:select>
                            			  </td>
                            			  <td align="left">
                              		    <html:text property="txtLada" title="Lada" size="5" maxlength="3"
                                			  onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this);" styleClass="input-upper"/>
                            			  </td>
                            			  <td align="center">-</td>
                            			  <td align="left">
                              		    <html:text property="txtTelefono" title="Telefono" size="20" maxlength="8"
                                			  onkeypress="KeyPressNum(0,0,this);" onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel(1);}" styleClass="input-upper"/>
                            			  </td>
                            			  <td align="center">-</td>
                            			  <td class="etiqueta" align="left">
                              		    <html:text property="txtExtension" size="10" title="Ext" maxlength="5" 
                                			  onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this);" styleClass="input-upper"/>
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
          	</td>
          </tr>
          <tr>
            <td>              
              <table width="45%" align="left">
              	<tr>
                  <td heigh="8" colspan="4"></td>
                </tr>
                <tr class="etiquetaprinc">
                 <logic:equal name="frmSeguroVidaEdicion" property="visualizarBotones"	value="VISIBLE_IMPRESO">
               		<td width="5%"></td>
                  <td align="left" width="30%">
                    <botonTag:boton   action="Almacenar" id="Almacenar" call="JavaScript:jsAgregar();" page="pgSeguro_Vida" key="btnAlmacenar"  />
					<!-- Botón Almacenar -->
                   </td>
                  <td align="left" width="30%">&nbsp;
                    <botonTag:boton   action="Eliminar" id="Eliminar" call="JavaScript:jsEliminar();" page="pgSeguro_Vida" key="btnEliminar"  />
					<!-- Botón Eliminar -->
                   </td>
				  <td align="left" width="30%">
				    <botonTag:boton   action="Limpiar" id="Limpiar" call="JavaScript:jsLimpiar();" page="pgSeguro_Vida" key="btnLimpiarSeguroVida"  />
					<!-- Botón Limpiar -->
                   </td>
                   </logic:equal>
                </tr>
              </table>              
            </td>
          </tr>
        </table>
      </td>
    </tr>
  </table>  
  <html:hidden property="op"/>
  <html:hidden property="txtFechaN" value="<%=Fecha%>"/>
  <html:hidden property="txtFechaAct"  value="<%=Fecha%>"/>
  <html:hidden property="txtFecha" value="<%=Fecha%>"/>  
  <html:hidden property="idBeneficiario"/>
  <html:hidden property="idProsOper" styleId="idProsOper"/>
  
</html:form>
</div>
</body>
</html:html>
