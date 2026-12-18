<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<script>
function jsSubmit(op){
  if(frmCambioContrasenia.txtPassword.value==""||frmCambioContrasenia.txtPasswordNew.value==""||frmCambioContrasenia.txtPasswordNewConf.value=="")
   {
     return;
   }

   if (jsValidaReglas(frmCambioContrasenia.txtPasswordNew) == false)
	   return;
   if (jsValidaReglas(frmCambioContrasenia.txtPasswordNewConf) == false)
	   return;
   frmCambioContrasenia.op.value = op;
   fnMensajeProcesandoNew('<%=request.getContextPath()%>');
   frmCambioContrasenia.submit();
    
}

function jsSubmitSistema(op){
		frmCambioContrasenia.op.value = "Flujo";
		fnMensajeProcesandoNew('<%=request.getContextPath()%>'); 
		frmCambioContrasenia.submit();
}

function jsCerrarPopup(){
	     cobranza.getControlPantallaContrasenia("botonCerrar",function(result){
				window.close();
	     });
}

function jsShowEtiquetaContinuarCorrecta(){
	cobranza.getDeterminarTipoPantalla("botonContinuar",function(result){
		var elemSistema = document.getElementById('hideContinuarSistema');
		var elemCerrar =  document.getElementById('hideCerrar');
	
		if( result == 1 ){
			elemCerrar.style.display="block";
		}
		
		if( result == null ){
			elemSistema.style.display="block";
		}
	
	});
	
}

function jsCancelar(){
  window.close();
}

function jsValidaPasswordAct(campo){
	var pass = campo.value;
	pass = new String (pass);
	if(pass.length > 0 && pass.length < 8){
	   alert("La longitud del password debe ser de 8 o más caracteres")
	   campo.value = "";
	   campo.focus();
	   return;
	}	
}

function jsValidaPasswordNue(campo){
	var pass = campo.value;
	pass = new String (pass);
	if(pass.length > 0 && pass.length < 8){
	   alert("La longitud del password debe ser de 8 o más caracteres")
	   campo.value = "";
	   campo.focus();
	   return;
	}	 
	jsValidaReglas(campo);
}

function jsValidaPasswordFullNuevo(campo){
	var pass = campo.value;
	pass = new String (pass);
	
	regex = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).+$/;
	
	if(!regex.test(pass)){
		   alert("El password debe contener al menos 1 mayuscula, 1 minuscula y 1 numero");
		   campo.value = "";
		   campo.focus();
		   return;
	}
}

function jsValidaPasswordNueRep(campo){
	var pass = campo.value;
	pass = new String (pass);
	if(pass.length > 0 && pass.length < 8){
	   alert("La longitud del password debe ser de 8 o más caracteres")
	   campo.value = "";
	   campo.focus();
	   return;
	}	
	jsValidaReglas(campo);
}

function jsValidaReglas(campo){
	var pass = campo.value;
	regexp = /(.)\1/;
	//|[A-Z][1]
	if (regexp.test(pass)){
		document.getElementById('lbl_repet').style.color = "red";
		document.getElementById('lbl_consec').style.color ="black";
		document.getElementById('lbl_espacio').style.color ="black";
		document.getElementById('lbl_institucion').style.color ="black";
		document.getElementById('lbl_usuario').style.color ="black";
		
		document.getElementById('div_reglas').style.visibility = 'visible';
		return false;
	}else{
		document.getElementById('div_reglas').style.visibility = 'hidden';
	}
	
	regexp =/\s/;
	if (regexp.test(pass)){
		document.getElementById('lbl_repet').style.color = "black";
		document.getElementById('lbl_consec').style.color ="black";
		document.getElementById('lbl_espacio').style.color ="red";
		document.getElementById('lbl_institucion').style.color ="black";
		document.getElementById('lbl_usuario').style.color ="black";
		
		document.getElementById('div_reglas').style.visibility = 'visible';
		return false;
	}else
	{
		document.getElementById('div_reglas').style.visibility = 'hidden';
	}
	
	if(validaConsecutivos(pass) == false){
		document.getElementById('lbl_repet').style.color = "black";
		document.getElementById('lbl_consec').style.color ="red";
		document.getElementById('lbl_espacio').style.color ="black";
		document.getElementById('lbl_institucion').style.color ="black";
		document.getElementById('lbl_usuario').style.color ="black";
		document.getElementById('div_reglas').style.visibility = 'visible';
		return false;
	}else{
		document.getElementById('div_reglas').style.visibility = 'hidden';
	}
	
	regexp =/finanmadrid/i;
	if (regexp.test(pass)){
		document.getElementById('lbl_repet').style.color = "black";
		document.getElementById('lbl_consec').style.color ="black";
		document.getElementById('lbl_espacio').style.color ="black";
		document.getElementById('lbl_institucion').style.color ="red";
		document.getElementById('lbl_usuario').style.color ="black";
		document.getElementById('div_reglas').style.visibility = 'visible';
		return false;
	}else{
		document.getElementById('div_reglas').style.visibility = 'hidden';
	}
	
	var usuario = document.getElementById('txtUsuario').value;
	regexp = new RegExp(usuario,"i");
	if (regexp.test(pass)){
		document.getElementById('lbl_repet').style.color = "black";
		document.getElementById('lbl_consec').style.color ="black";
		document.getElementById('lbl_espacio').style.color ="black";
		document.getElementById('lbl_institucion').style.color ="black";
		document.getElementById('lbl_usuario').style.color ="red";
		document.getElementById('div_reglas').style.visibility = 'visible';
		return false;
	}else{
		
		document.getElementById('div_reglas').style.visibility = 'hidden';
	}
	return true;
}
//funciones para validacion de password
function validaConsecutivos(pass){
	//valida caracteres consecutivos asc
	for (i= 0; i <pass.length; i++){
		if(pass.length >= 2 && i <= pass.length -2){
			
			var primera=0, segunda=0;
			primera =pass.charCodeAt(i);
			segunda = pass.charCodeAt(i+1);
			if (segunda == primera+1){
				return false;
				break;
			}
		}
	}

	return true;
}
</script>
</head>
<body onload="jsShowEtiquetaContinuarCorrecta();">
<html:form method="POST" action="/CambioContrasenia">
  
  <div id="hideContinuarSistema" style="display:none;">
  <table width="300" align="center" border="0" cellspacing="0" cellpadding="0" >
  	<tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center"><bean:message key="cambioContrasenia.tituloprincipal"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  	<tr>
	<td class="Estilo3" align="left">
		<logic:messagesPresent>
			<html:messages id="error">
				<bean:write name="error" />
			</html:messages>
		</logic:messagesPresent>
	</td>
</tr>
<tr>
	<td class="mensaje" align="left">
		<logic:messagesPresent message="true">
			<html:messages id="message" message="true">
				<bean:write name="message" /><br/><br/>
				<center><a href="#" type="button" class="boton" id="btnConsultar" onclick="jsSubmitSistema()" >Continuar a Sistema</a></center>
			
			</html:messages>
		</logic:messagesPresent>
	</td>
</tr>
 </table>
 </div>
 
 
   <div id="hideCerrar" style="display:none;">
  <table width="300" align="center" border="0" cellspacing="0" cellpadding="0" >
  	<tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center"><bean:message key="cambioContrasenia.tituloprincipal"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  	<tr>
	<td class="Estilo3" align="left">
		<logic:messagesPresent>
			<html:messages id="error">
				<bean:write name="error" />
			</html:messages>
		</logic:messagesPresent>
	</td>
</tr>
<tr>
	<td class="mensaje" align="left">
		<logic:messagesPresent message="true">
			<html:messages id="message" message="true">
				<bean:write name="message" /><br/><br/>
				<center><a href="#" type="button" class="boton" id="btnConsultar" onclick="jsCerrarPopup()" >Continuar a Sistema</a></center>
			
			</html:messages>
		</logic:messagesPresent>
	</td>
</tr>
 </table>
 </div>
 
 
 <br>
 <table width="300" align="center" border="0" cellspacing="0" cellpadding="0">
  	<tr>
  	  <td width="200" class="datos" align="left" ><bean:message key="cambioContrasenia.usuario"/></td>
      <td width="100">
      	<html:text property="txtUsuario" readonly="true" size="20" maxlength="13" styleClass="datosTxtEntrada" onkeypress="return KeyPressNum(0,0,this)"/>
      </td>      
  	</tr>
  	<tr>
  	  <td width="200" class="datos" align="left" ><bean:message key="cambioContrasenia.password"/></td>
      <td width="100"><html:password property="txtPassword" size="20" styleClass="datosTxtEntrada" 
          maxlength="15" onkeypress="" /></td>      
  	</tr>
  	<tr>
  	  <td width="200" class="datos" align="left" ><bean:message key="cambioContrasenia.passwordNew"/></td>
      <td width="100"><html:password property="txtPasswordNew" size="20" styleClass="datosTxtEntrada" 
          maxlength="15" onkeypress=""
                                  onblur="jsValidaPasswordNue(this);jsValidaPasswordFullNuevo(this)"/></td>      
  	</tr>
  	<tr>
  	  <td width="200" class="datos" align="left" ><bean:message key="cambioContrasenia.passwordNewConf"/></td>
      <td width="100"><html:password property="txtPasswordNewConf" size="20" styleClass="datosTxtEntrada" 
          maxlength="15" onkeypress=""
                                  onblur="jsValidaPasswordNueRep(this)"/></td>      
  	</tr>
    <tr>
  	  <td colspan="2" align="center">
  	  	<logic:messagesNotPresent message="true">
  	    	<a href="#" type="button" class="boton" id="btnConsultar" onclick="jsSubmit('Modificar')" >Aceptar</a>&nbsp;
  	    	<a href="#" type="button" class="boton" id="btnConsultar" onclick="jsCancelar()" >Cancelar</a>&nbsp;
  	    </logic:messagesNotPresent>
  	  </td>
  	</tr>  
  	<tr>
  				<td  class="mensaje" align="left" colspan="2">
				<div align="center" style="visibility: hidden" id="div_reglas" > 
				<label id="lbl_repet">No se permite capturar caracteres repetidos</label>   <br>
				<label id="lbl_consec">No se permiten capturar caracteres consecutivos</label> <br>
				<label id="lbl_espacio">No se permiten capturar espacios </label> <br>
				<label id="lbl_institucion">No se permite capturar el nombre de la institucion</label> <br>
				<label id="lbl_usuario">No se permite capturar el nombre del usuario</label>
				</div>
			</td>
  	</tr>
  </table>
  <html:hidden property="op"/>   
</html:form>
</body>
</html>
