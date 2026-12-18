<%@ page contentType="text/html; charset=iso-8859-1" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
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
  Habilitacombo(frmRefPersonalesEdicion.cboEstado,false);
  Habilitacombo(frmRefPersonalesEdicion.cboCiudad,false);
  jsCPFound();
}

function jsCPFound(){
  var msgCP = '<%=(String) session.getAttribute("msgCP")%>';	
  if (msgCP == '0'){
    alert('No existe el Codigo Postal');
    frmRefPersonalesEdicion.txtCP.focus();
    return;
  } 
  if (msgCP == '1'){
    frmRefPersonalesEdicion.cboColonia.focus();
    
  }  
}
function jsValidaRelacion(){
	var relacion = document.getElementById("cboRelacion")	     
	if(relacion.selectedIndex == 0)
	{
		alert('Campo requerido');
		relacion.focus();
		return false;
	}	
	else
		return true;
}
function jsValidaTipoTel(){	
	var tipoTel = document.getElementById("cboTipoTel")     
	if(tipoTel.selectedIndex == 0)
	{
		alert('Campo requerido');
		tipoTel.focus();
		return false;
	}
	else
		return true;
}
function jsAgregar(){
	
	
  if (jsValidarRequeridos("txtPaterno, txtNombre", frmRefPersonalesEdicion)
  		&& jsValidaRelacion()
  		&& jsValidarRequeridos("txtAniosConocerlo", frmRefPersonalesEdicion)
  		&& jsValidaTipoTel()
      	&& jsValidarRequeridos("txtLada, txtTelefono", frmRefPersonalesEdicion)){  
    frmRefPersonalesEdicion.op.value='Alta';    
    frmRefPersonalesEdicion.opCP.value='';
    Habilitacombo(frmRefPersonalesEdicion.cboEstado,true);
    Habilitacombo(frmRefPersonalesEdicion.cboCiudad,true);  
        
    mostrarMascara();
    frmRefPersonalesEdicion.submit();
  }
  else{return;}  
}

function jsEliminar(){
  frmRefPersonalesEdicion.op.value="Eliminar";
  frmRefPersonalesEdicion.opCP.value='';
  Habilitacombo(frmRefPersonalesEdicion.cboEstado,true);
  Habilitacombo(frmRefPersonalesEdicion.cboCiudad,true);
  mostrarMascara();
  frmRefPersonalesEdicion.submit();
}

function jsLimpiar(){
  frmRefPersonalesEdicion.op.value="Limpiar";
  frmRefPersonalesEdicion.opCP.value='';
  Habilitacombo(frmRefPersonalesEdicion.cboEstado,true);
  Habilitacombo(frmRefPersonalesEdicion.cboCiudad,true);
  mostrarMascara();
  frmRefPersonalesEdicion.submit();
}

function enviarRefPersona(valor){
  frmRefPersonalesEdicion.op.value='Consulta';
  frmRefPersonalesEdicion.opCP.value='1';
  frmRefPersonalesEdicion.idRefPersonales.value=valor;
  mostrarMascara();
  frmRefPersonalesEdicion.submit();
}

function trim(s) {
  return s.replace( /^\s*/, "" ).replace( /\s*$/, "" );
}

function jsValidaCP(campo){
  var CP =  campo.value;
  CP =  new String (CP);
  CP = trim(CP);
  if(CP.length > 0 && CP.length < 5){
    alert("Verifique: Codigo postal - Longitud Incorrecta")
    campo.value = "";
    campo.focus();
       return;
  }
  jsSubmit("data");

}

function jsSubmit(opt)
{
	Habilitacombo(frmRefPersonalesEdicion.cboEstado,true);
    Habilitacombo(frmRefPersonalesEdicion.cboCiudad,true);
    frmRefPersonalesEdicion.op.value=opt;
    mostrarMascara();
    frmRefPersonalesEdicion.submit();
}

function verificaCP(){
if (frmRefPersonalesEdicion.cboCiudad.options.length==1){
  	alert ('El Código Postal no existe');
  	frmRefPersonalesEdicion.txtCP.focus();
  }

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
    lada =  frmRefPersonalesEdicion.txtLada.value;
    telefono =  frmRefPersonalesEdicion.txtTelefono.value;
    ext = frmRefPersonalesEdicion.txtExtension.value;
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
        frmRefPersonalesEdicion.txtLada.value = "";
        frmRefPersonalesEdicion.txtTelefono.value = "";
        ext = frmRefPersonalesEdicion.txtExtension.value;
        frmRefPersonalesEdicion.txtLada.focus();
      }
    }
  }
}

function jsValidaAnios(theElement){
  var texto = trim(theElement.value);  
  if (texto.length > 0){
    if(texto * 1 == 0){
      alert('Debe Ingresar Un Número Mayor a 0');
      theElement.value = "";
      theElement.focus();
      return false;
    }
    else {
      var valor = texto * 1;
      if (valor > getEdad("<%=(String) session.getAttribute("fhNow")%>")){
        alert('Los años no pueden ser mayor a la edad del Titular');
        theElement.value = "";
        theElement.focus();
        return false;
      }
      else{
        theElement.value = valor;
        return true; 
      }         
    }
  }
  else {return true;}
  
}

function getEdad(nFech)
{
   var strFech = "<%=(String) session.getAttribute("fhNac")%>";
   var date = strFech.split("/");
   var iniWrk = nFech.split("/");
   var edad=iniWrk[2] - date[2] - 1;
   if ( iniWrk[1] + 1 - date[1] < 0)
      return edad;
   if ( iniWrk[1] + 1 - date[1] > 0)
      return edad+1;
   if ( iniWrk[0] - date[0] >= 0)
      return edad + 1
   return edad;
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
<body leftmargin="0" marginwidth="" class="GridItem" onload="iniciaMascara();jsCarga();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/RefPersonalesEdicion">
  <table align="center" width="95%">
    <tr>
      <td width="100%">
        <table width="100%" border="0" align="left">
          <tr>
          <td class="LabelRed">
              <bean:write name="frmRefPersonalesEdicion" property="mensajeValidador"/>
          </td>
          </tr>          
        
          <tr>
              <td class="SubTit">Referencias (1 Familiar y 1 no familiar mínimo)</td>
          </tr>          
          <tr>
             <td>            
              <table width="60%" id="tblDatos"  align="center" border="0" cellspacing="2">                
                <tr class="datosConFondo">
                  <td width="70%" align="center">Nombre</td>
                  <td width="30%" align="center">Relación</td>
                </tr>
                	<%int i=0; %>
	                <logic:notEmpty name="listaValor">
	                	<logic:iterate id="valorItem" name="listaValor">
	                	<%if(i%2==0) {%>
	                	<tr class="datos1" onClick="javascript:enviarRefPersona('<bean:write name="valorItem" property="idRefPersonales"/>');">
	                	<%}else{ %>
	                	<tr class="datos2" onClick="javascript:enviarRefPersona('<bean:write name="valorItem" property="idRefPersonales"/>');">
	                	<%} %>
	                	<td><bean:write name="valorItem" property="nombre"/>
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
          <tr>
          	<td>&nbsp;</td>
          </tr>
          <tr>
            <td>
              <table width="95%" border="0" align="left">
                <tr>
                  <td colspan="6" class="SubTit">Datos de la Referencia</td>
                </tr>
                <tr>
            		<td colspan="6" height="8"></td>
            	</tr>
                <tr>
                  <td class="datos">Paterno</td>
                  <td>
                    <html:text property="txtPaterno" maxlength="15" title="Paterno" onkeypress="keyPressStr2(0);" styleClass="input-upper"/>
                      <span class="Estilo3">*</span>
                  </td>
                  <td class="datos">Materno</td>
                  <td>
                    <html:text property="txtMaterno" maxlength="15" title="Materno" onkeypress="keyPressStr2(0);" styleClass="input-upper"/>
                  </td>
                  <td class="datos">Nombre (s)</td>
                  <td>
                    <html:text property="txtNombre" maxlength="45"  title="Nombre" onkeypress="keyPressStr2(0);" styleClass="input-upper"/>
                  	  <span class="Estilo3">*</span>
                  </td>
                </tr>  
                <tr>
                  <td class="datos">Relaci&oacute;n:</td>
                  <td class="etiquetaprinc">
                    <html:select property="cboRelacion" title="Opción de Relacion" style="Width:145px;" styleClass="input-upper" >
                      <html:optionsCollection property="listaParentescos" label="nombre" value="valor"/>
                    </html:select>
                    <span class="Estilo3">*</span>
                  </td>
                  <td class="datos">A&ntilde;os de Conocerlo </td>
                  <td>
                    <html:text property="txtAniosConocerlo" size="4" title="Años de Conocerlo"
                      maxlength="2" onkeypress="return KeyPressNum(0,0,this)" onblur="jsValidaAnios(this);" styleClass="input-upper"/>
                    <span class="Estilo3">*</span>
                  </td>
                  <td colspan="2">&nbsp;</td>
                </tr>
                <tr>
            		<td colspan="6" heigh="8"></td>
            	</tr>
                <tr>
              		<td colspan="6" class="SubTit">Domicilio</td>
          		</tr>
          		<tr>
          			<td colspan="6" heigh="8"></td>
          		</tr>               
                <tr>
                  <td class="datos" valign="top">Domicilio</td>
                  <td>                    
                    <html:select property="cboCalle" styleClass="input-upper" title="Opción de Calle"  style="cboCalle">
                        <html:optionsCollection property="listaCalles" label="nombre" value="valor"/>
                    </html:select>    
                                   
                    <br>
                    <html:text property="txtCalle" styleClass="input-upper" size="30" title="Calle" styleId="txtCalle"
                      maxlength="30" onkeypress="keyPressStr2(1);" />
                    <br>
                  </td>
                  <td class="datos" valign="top">No. Ext</td>
                  <td valign="top">
                    <html:text property="txtNoExt" styleClass="input-upper" size="5" title="No. Ext" styleId="txtNoExt" 
                      maxlength="30" onkeypress="keyPressStr2(1);"/>
                  
                  </td>
                  <td valign="top" class="datos">No. Int</td>
                  <td valign="top" align="left">
                    <html:text property="txtNoInt" styleClass="input-upper" size="5" title="No. Int" styleId="txtNoInt"
                      maxlength="30" onkeypress="keyPressStr2(1);"/>
                  </td>
                </tr>
                <tr>
                  <td class="datos">CP</td>
                  <td>
                    <html:text property="txtCP" size="6" maxlength="5" onkeypress="return KeyPressNum(0,0,this)"
            		 onblur="if (jsVerficaCeros(this)){ jsValidaCP(this); }" styleClass="input-upper"/>
                  
                  </td>
                  <td class="datos">Estado</td>
                  <td>
                    <html:select property="cboEstado" onchange="" style="Width:165px;" styleClass="input-upper" styleId="cboEstado">
                  	  <html:optionsCollection property="listEdo" label="nombre" value="valor"/>
                    </html:select>
                  
                  </td>
                  <td colspan="2">&nbsp;</td>
                </tr>
                <tr>
                  <td class="datos">Ciudad</td>
                  <td>
                  	<html:select property="cboCiudad" onchange="" style="Width:200px;" styleClass="input-upper" styleId="cboCiudad">
                  		<html:optionsCollection property="listCd" label="nombre" value="valor"/>
                  	</html:select>
                  
                  </td>
                  <td class="datos">Colonia</td>
                  <td>
                    <html:select property="cboColonia" onchange="" style="Width:230px;" styleClass="input-upper" styleId="cboColonia">
                  		<html:optionsCollection property="listCol" label="nombre" value="valor"/>
                    </html:select>
                  
                  </td>
                  <td colspan="2">&nbsp;</td>
                </tr>   
                <tr>
                  <td colspan="6" heigh="8"></td>
                </tr>        
                <tr>
                  <td class="SubTit" colspan="6">
                  	Tel&eacute;fono <span class="Estilo3">*</span>
                  </td>
                </tr>
			    <tr>
				  <td colspan="6" align="left">	    
				  	<table width="70%" align="left">
						  <tr>
							<td width="10%" class="datos">
								<div align="center">
									<bean:message key="telefonos.tipo" />
								</div>
							</td>
							<td width="8%" align="center" class="datos">
								<bean:message key="telefonos.lada" />
							</td>
							<td width="2%" class="etiqueta">
								&nbsp;
							</td>
							<td width="15%" align="center" class="datos">
								<bean:message key="telefonos.numero" />
							</td>
							<td width="6%" align="center">
								&nbsp;
							</td>
							<td width="8%" class="datos">
								<div align="center">
									<bean:message key="telefonos.ext" />
								</div>
							</td>
						  </tr>
                      	  <tr>
                        	<td align="left">
                           	  <html:select property="cboTipoTel" title="Opción de Telefono" style="Width:100px;" styleClass="input-upper">
                 			  	<html:optionsCollection property="listaTelefonos" label="nombre" value="valor"/>
               	  			  </html:select>
               	  			  <span class="Estilo3">*</span>
                        	</td>
                        	<td align="left">
                                <html:text property="txtLada" title="Lada" size="5" maxlength="3"
                            	    onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this);" styleClass="input-upper"/>
                            	 <span class="Estilo3">*</span>
                        	</td>
                        	<td align="center">-</td>
                        	<td align="left">
                          	  	 <html:text property="txtTelefono" title="Telefono" size="20" maxlength="8"
                            		onkeypress="KeyPressNum(0,0,this);" onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel(1);}" styleClass="input-upper"/>
                            	 <span class="Estilo3">*</span>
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
                <tr height="25">
                  <td colspan="6" align="left">
                  	<span class="Estilo3"><%=(String) session.getAttribute("msg")%></span>
                  </td>
                </tr>                
              </table>
             </td>
            </tr>            
            <tr>
           <logic:equal name="frmRefPersonalesEdicion" property="visualizarBotones"	value="VISIBLE_IMPRESO">	
		     <td>
              <table width="45%" align="left">
                <tr class="etiquetaprinc">
                  <td align="left" width="30%">
                    <a href="#" type="button" class="boton" onclick="jsAgregar()">Almacenar</a>
                  </td>
                  <td align="left" width="30%">
                    <a href="#" type="button" class="boton" onclick="jsEliminar()">Eliminar</a>
                  </td>
				  <td align="left" width="30%">
                    <a href="#" type="button" class="boton" onclick="jsLimpiar()">Limpiar</a>
                  </td>
                </tr>
              </table>  
             </td>
             </logic:equal>
            </tr>            
            
        </table>
     </td>
   </tr>
</table>    
  <html:hidden property="op"/>
  <html:hidden property="idRefPersonales"/>
  <html:hidden property="opCP"/>
  <html:hidden property="idProsOper" styleId="idProsOper"/>
</html:form>
</div>
</body>
</html:html>
