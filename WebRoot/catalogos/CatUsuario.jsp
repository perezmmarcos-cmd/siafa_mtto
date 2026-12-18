<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>


<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/niveles.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsBorraDato(hdmodif){
  frmCatUsuarioForm.op.value = 'Cargar';
  frmCatUsuarioForm.hdmodif.value = hdmodif;
  fnMensajeProcesandoNew('<%=request.getContextPath()%>');
  frmCatUsuarioForm.submit();
}

function jsSubmit(op){
  if (!manipulaObj("txtNombreUsuario,cboPerfil, cboStatusUsuario, txtPassword, txtConfirmacionPassword, txtNombre,"+ 
      "txtRfc, radCabecera, cboCanal, cboCalle, txtCalle, txtNoExt, txtCp, cboColonia, radVisible", document.frmCatUsuarioForm, "V")) { 
    frmCatUsuarioForm.op.value = op;
    //obtenTarifas();
    fnMensajeProcesandoNew('<%=request.getContextPath()%>');
    frmCatUsuarioForm.submit();
  }
}

function jsRegresar(){
	document.location.href = '/siafa/seguridad/consultaUsuarios.do'
}

/*
function insertar() {
    obj=document.getElementById('cboTarifa');
    if (obj.selectedIndex==-1) return;
    valor=obj.value;
    txt=obj.options[obj.selectedIndex].text;
    obj.options[obj.selectedIndex]=null;
    obj2=document.getElementById('cboTarifa2');
    opc = new Option(txt,valor);
    eval(obj2.options[obj2.options.length]=opc);
}
function eliminar(){
    obj2=document.getElementById('cboTarifa2');
    if (obj2.selectedIndex==-1) return;
    valor=obj2.value;
    txt=obj2.options[obj2.selectedIndex].text;
    obj2.options[obj2.selectedIndex]=null;
    obj1=document.getElementById('cboTarifa');
    opc = new Option(txt,valor);
    eval(obj1.options[obj1.options.length]=opc);
}
function vaciar() {
  obj2 = document.getElementById('cboTarifa2');
  num = obj2.options.length;
  for (i=num-1; i>=0; i--) {
    txt=obj2.options[i].text;
    valor=obj2.options[i].value;
    obj2.options[i]=null;
    obj=document.getElementById('cboTarifa');
    opc = new Option(txt,valor);
    eval(obj.options[obj.options.length]=opc);
  }
}
function todos() {
  obj2 = document.getElementById('cboTarifa');
  num = obj2.options.length;
  for (i=num-1; i>=0; i--) {
    txt=obj2.options[i].text;
    valor=obj2.options[i].value;
    obj2.options[i]=null;
    obj=document.getElementById('cboTarifa2');
    opc = new Option(txt,valor);
    eval(obj.options[obj.options.length]=opc);
  }
}


function jsNiveles(op,target)
{
	if(op == "" || op == -1)
		return;
	if(target == 'dspNivel2')
	{
		niveles.getNv2(op.value,function(dwrs){fill(dwrs,target)});
		dwr.util.removeAllOptions('dspNivel3');
		dwr.util.removeAllOptions('dspNivel4');
		dwr.util.removeAllOptions('dspNivel5');
	}
  	
	if(target == 'dspNivel3')
	{
  		niveles.getNv3(op.value,function(dwrs){fill(dwrs,target)});
		dwr.util.removeAllOptions('dspNivel4');
		dwr.util.removeAllOptions('dspNivel5');
	}
	if(target == 'dspNivel4')
	{
  		niveles.getNv4(op.value,function(dwrs){fill(dwrs,target)});
		dwr.util.removeAllOptions('dspNivel5');
	}
	if(target == 'dspNivel5')
  		niveles.getNv5(op.value,function(dwrs){fill(dwrs,target)});
}
*/

function fill(dwrs,target)
{
	if (dwrs != null && typeof dwrs == 'object')
	{
		dwr.util.removeAllOptions(target);
		dwr.util.addOptions(target, dwrs, 
		function(dwrs)
		{
		  	var anOption = document.createElement("OPTION") 
			var comboTest = document.getElementById(target);
			anOption.text = dwrs.nombre; 
			anOption.value = dwrs.valor;
			comboTest.options.add(anOption);
		});
	} 
}

function jsValidaPassword(campo){
	var pass = campo.value;
	pass = new String (pass);
	if(pass.length > 0 && pass.length < 8){
	   alert("La longitud del password debe ser de 8 o más caracteres")
	   campo.value = "";
	   campo.focus();
	   return;
	}	
}

function jsValidaPasswordRep(campo){
	var pass = campo.value;
	pass = new String (pass);
	if(pass.length > 0 && pass.length < 8){
	   alert("La longitud del password debe ser de 8 o más caracteres")
	   campo.value = "";
	   campo.focus();
	   return;
	}	
}

function jsValidaCP(campo){
  	var CP =  campo.value;
  	CP =  new String (CP);
  	if(CP.length > 0 && CP.length < 5)
  	{
    	alert("Verifique: Codigo postal - Longitud Incorrecta")
    	campo.value = "";
    	campo.focus();
       	return;
  	}
  	target=new Array ('dspCds','dspCols','dspEdos');  	
  	catalogos.mkCd(CP, function(dwrs){fill(dwrs,target[0])});
	catalogos.mkCol(CP, function(dwrs){
		fill(dwrs,target[1])
		if(document.getElementById(target[1]).options.length == 0)
		{
			alert('No existe el Codigo Postal');
			campo.focus();
		}
	});
	catalogos.mkEdo(CP, function(dwrs){fill(dwrs,target[2])});
}

function jsVerficaCeros(campo){
  var texto = campo.value;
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

/*
function obtenTarifas(){		
  //guarda los elementos en un hidden field, separado por pipes
  obj2 = document.getElementById('cboTarifa2');
  frmCatUsuarioForm.hidLstTarifas.value = '';
  var strTar = '';
  for(var i=0; i < obj2.options.length; i++){  
	strTar += obj2.options[i].value + '|';		
  }	
  frmCatUsuarioForm.hidLstTarifas.value = strTar;
}
*/

</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/catalogos/catUsuario" >
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
            <td class="TitPrinc" align="center"><bean:message key="catusuario.catusuario"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <br>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
  	  <td>
   	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="catusuario.usuario"/></td>
          </tr>
        </table>
      </td>
    </tr>
  </table>  
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">	
    <tr>
	  <td>
	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr height="25">
	        <td class="datos"><bean:message key="catusuario.nombreusuario"/></td> 
			<td>
			  <html:text property="txtNombreUsuario" size="25" maxlength="45" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(1);"/><span class="pestana">*</span>
			</td>
			<td class="datos"><bean:message key="catusuario.perfil"/></td> 
			<td>
			  <html:select property="cboPerfil" style="Width:160px;" styleClass="datosTxtEntrada">
                <html:optionsCollection property="lstPerfil" label="nombre" value="valor"/>
              </html:select><span class="pestana">*</span>
			</td>
			<td class="datos"><bean:message key="catusuario.statususuario"/></td> 
			<td colspan="3">
			  <html:select property="cboStatusUsuario" style="Width:160px;" styleClass="datosTxtEntrada">
                <html:optionsCollection property="lstStatusUsuario" label="nombre" value="valor"/>
              </html:select><span class="pestana">*</span>
			</td>
		  </tr>
		  <tr height="25">
			<td class="datos"><bean:message key="catusuario.pass"/></td>    
			<td>
			  <html:password property="txtPassword" size="25" maxlength="45" styleClass="datosTxtEntrada" 
			    onkeypress=""
                onblur="jsValidaPassword(this);"/><span class="pestana">*</span>
              </td>
		    <td  class="datos"><bean:message key="catusuario.cpass"/></td>
            <td>
              <html:password property="txtConfirmacionPassword" size="25" maxlength="45" styleClass="datosTxtEntrada" 
               onblur="jsValidaPassword(this);"
                 
                />
                <span class="pestana">*</span>
            </td>
            <td class="datos">
            	Tipo Sesion
            </td>
            <td>
              <html:select property="comboTipoSesion" style="Width:160px;" styleClass="datosTxtEntrada">
                <html:optionsCollection property="tipoSesionList"  label="nombre" value="valor"/>
              </html:select><span class="pestana">*</span>
            </td>
            
            
            
<%--            onblur="jsValidaPassword(this);"--%>
		  </tr>
		  
		  <tr>
			  <td class="datos">
			  	Fecha Ult Modif Estatus:
			  </td>
			  <td class="datos">
			  	<nested:write name="frmCatUsuarioForm" property="fechaCambioStatus" />
			  </td>
			  <td class="datos">
				Usuario Ult Modif Estatus:
			  </td>
			  <td class="datos">
			  	<nested:write name="frmCatUsuarioForm" property="usuarioCambioStatus" />
			  </td>
			  
		  </tr>
		  
        </table>
      </td>
    </tr>
  </table> 
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td>
   	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="catusuario.datospersonales"/></td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr height="25">
      <td class="datos"><bean:message key="catusuario.nombrecanal"/></td>
      <td><html:text property="txtNombre" size="30" maxlength="45" styleClass="datosTxtEntrada" onkeypress="keyPressStr6();"/><span class="pestana">*</span></td>
      <td class="datos"><bean:message key="catusuario.paternocanal"/></td>
      <td><html:text property="txtPaterno" size="30" maxlength="45" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0);"/><span class="pestana">*</span></td>
      <td class="datos"><bean:message key="catusuario.maternocanal"/></td>
      <td><html:text property="txtMaterno" size="30" maxlength="45" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0);"/><span class="pestana">*</span></td>
    </tr>
    <tr height="25">      
	  <td class="datos"><bean:message key="catusuario.rfc"/></td>
	  <td><html:text property="txtRfc" size="30" maxlength="13" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(1);" /><span class="pestana">*</span></td>
	  <td class="datos"><bean:message key="catusuario.email"/></td>
      <td colspan="3"><html:text property="txtEmail" onblur="isEmailAddress(txtEmail);" size="41" maxlength="65" styleClass="datosTxtEntrada" /></td>
	</tr>
    <tr height="25">
      <td class="datos"><bean:message key="catusuario.cabeceragrupo"/></td>
      <td class="datos">
        <bean:message key="catusuario.si"/><html:radio property="radCabecera" title="SI" style="vertical-align:bottom" value="S"/>&nbsp;&nbsp;
        <bean:message key="catusuario.no"/><html:radio property="radCabecera" title="NO" style="vertical-align:bottom" value="N"/><span class="pestana">*</span>
      </td>
      <td class="datos"><bean:message key="catusuario.canal"/></td>
      <td>
        <html:select property="cboCanal" style="Width:240px;" styleClass="datosTxtEntrada">
      	  <html:optionsCollection property="lstCanales" label="nombre" value="valor"/>
        </html:select><span class="pestana">*</span>
      </td>
      <td class="datos"><bean:message key="catusuario.grupo"/></td>
      <td>
        <html:select property="cboGrupo" style="Width:240px;" styleClass="datosTxtEntrada">
          <html:optionsCollection property="lstGrupo" label="nombre" value="valor"/>
        </html:select><span class="pestana">*</span>
      </td>
    </tr>    
  </table>
<%--  Se comentan las siguientes lineas, en la etapa de Rediseño del tema de Estructura Comercial se debe depurar completamente --%>
<%--  
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">   
    <tr>
  	  <td>
   	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="catusuario.asignartarifas"/></td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  </br>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td><div align="right">
        <html:select property="cboTarifa"  style="Width:400px; height :105px;" styleClass="datosTxtEntrada" multiple="true">
          <html:optionsCollection property="lstTarifa" label="nombre" value="valor"/>
        </html:select></div>
      </td>
      <td>
        <div align="center">
          <html:button property="btnConsultar" value="Todos" styleClass="boton" onclick="todos()"/><br>
          <html:button property="btnConsultar" value="Inserta >>" styleClass="boton" onclick="insertar()"/><br>
          <html:button property="btnConsultar" value="<<Borrar" styleClass="boton" onclick="eliminar()"/><br>
          <html:button property="btnConsultar" value="Vaciar" styleClass="boton" onclick="vaciar()"/>
        </div>
      </td>
      <td>
        <div align="center">
          
        </div>
      </td>
      <td>
        <html:select property="cboTarifa2"  style="Width:400px; height :105px;" styleClass="datosTxtEntrada" multiple="true">
          <html:optionsCollection property="lstTarifa2" label="nombre" value="valor"/>
        </html:select>
      </td>
    </tr>    
  </table>
  
  
  <br>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
  	  <td>
   	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="catusuario.estructuraorg"/></td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr height="25">
      <td class="datos" width="100px"><bean:message key="catusuario.pais"/></td> 
      <td>
      	
        <html:select property="cboPais" style="Width:100px;" styleClass="datosTxtEntrada">
          <html:optionsCollection property="lstPais" label="nombre" value="valor"/>
        </html:select><span class="pestana">*</span>
      
      </td>
      <td class="datos"><bean:message key="catusuario.compania"/></td> 
      <td>
      	
      	
        <html:select property="cboCompania" style="Width:170px;" styleClass="datosTxtEntrada">
          <html:optionsCollection property="lstCompania" label="nombre" value="valor"/>
        </html:select><span class="pestana">*</span>
        
      </td>
      <td class="datos"><bean:message key="catusuario.tipoUsuario"/><span class="pestana">*</span></td>
      <td class="datos">
        <bean:message key="catusuario.si"/>&nbsp;&nbsp;<html:radio property="radTipo" title="SI" style="vertical-align:bottom" value="S"/><br>
        <bean:message key="catusuario.no"/><html:radio property="radTipo" title="NO" style="vertical-align:bottom" value="N"/>
      </td>
      <td class="datos"><bean:message key="catusuario.visible"/><span class="pestana">*</span></td>
      <td class="datos">
        <bean:message key="catusuario.si"/>&nbsp;&nbsp;<html:radio property="radVisible" title="SI" style="vertical-align:bottom" value="S"/><br>
        <bean:message key="catusuario.no"/><html:radio property="radVisible" title="NO" style="vertical-align:bottom" value="N"/>
      </td>
      <td class="datos"><bean:message key="catusuario.asignaDependencia"/>&nbsp;&nbsp;&nbsp;&nbsp;</td> 
      <td>
        <html:select property="cboDependencia" style="Width:200px;" styleClass="datosTxtEntrada">
          <html:optionsCollection property="lstDependencia" label="nombre" value="valor"/>
        </html:select>
      </td>
    </tr>
    <tr height="25">
      <td colspan="10">
        <table>
          <tr>
            <td class="datos">Oficina</td>
            <td>
            	<html:text property="cboNivel1"></html:text>
              <html:select property="cboNivel1" title="Oficina" onchange="jsNiveles(this, 'dspNivel2');" style="Width:165px;">
                <html:optionsCollection property="lstNivel1" label="nombre" value="valor"/>
              </html:select>
            
            </td>
            <td class="datos">Asesor</td>
            <td>
            <html:text property="cboNivel2"></html:text>
              <html:select property="cboNivel2" styleId="dspNivel2" title="Asesor" onchange="jsNiveles(this, 'dspNivel3');" style="Width:165px;">
                <html:optionsCollection property="lstNivel2" label="nombre" value="valor"/>
              </html:select>
            </td>
            <td class="datos">Prescriptor</td>
            <td>
            <html:text property="cboNivel3"></html:text>
              <html:select property="cboNivel3" title="Prescriptor" styleId="dspNivel3" onchange="jsNiveles(this, 'dspNivel4');" style="Width:165px;">
                <html:optionsCollection property="lstNivel3" label="nombre" value="valor"/>
              </html:select>
            </td>
            <td class="datos">Agente</td>
            <td>
            <html:text property="cboNivel4"></html:text>
              <html:select property="cboNivel4" title="Agente" styleId="dspNivel4" onchange="jsNiveles(this, 'dspNivel5');" style="Width:165px;">
                <html:optionsCollection property="lstNivel4" label="nombre" value="valor"/>
              </html:select>
            </td>
            <td class="datos">Tramitador</td>
            <td>
            <html:text property="cboNivel5"></html:text>
              <html:select property="cboNivel5" title="Tramitador" onchange="" styleId="dspNivel5" style="Width:165px;">
                <html:optionsCollection property="lstNivel5" label="nombre" value="valor"/>
              </html:select>
            </td>
          </tr>
        </table>      
      </td>      
    </tr>    
  </table>
  --%>
  <table width="95%" align="center" border="0" cellpadding="0" cellspacing="0" >
    <tr>
      <td colspan="6" class="SubTit"><bean:message key="telefonos.titulo"/></td>
    </tr>
  </table>
  <table width="95%" align="center" border="0" cellpadding="0" cellspacing="0" >
    <tr>
      <td colspan="6">
        <table width="50%" align="center">
          <tr height="25">
            <td width="20%" align="center" class="datosTxtEntrada"><bean:message key="telefonos.tipo"/></td>
            <td width="10%" align="center" class="etiqueta">&nbsp;</td>
            <td width="20%" align="center" class="datosTxtEntrada"><bean:message key="telefonos.lada"/></td>
            <td width="10%" align="center" class="etiqueta">&nbsp;</td>
            <td width="20%" align="center" class="datosTxtEntrada"><bean:message key="telefonos.numero"/></td>
            <td width="10%" align="center" class="etiqueta">&nbsp;</td>
          </tr>
          <tr height="25">
            <td>
              <html:select property="cboTipoTel1" style="Width:90px;" styleClass="datosTxtEntrada">
                <html:optionsCollection property="lstTipoTel1" label="nombre" value="valor"/>
              </html:select>
            </td>
            <td>-</td>
            <td>
              <html:text property="txtLada1" size="5" title="Lada" maxlength="3" styleClass="datosTxtEntrada"
                onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this);"/><span class="pestana">*</span>
            </td>
            <td>-</td>
            <td>
              <html:text property="txtTel1" size="10" title="Telefono" maxlength="8" styleClass="datosTxtEntrada"
                onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this)"/><span class="pestana">*</span>
            </td>
            <td></td>
          </tr>  
          <tr height="25">
            <td>
              <html:select property="cboTipoTel2" style="Width:90px;" styleClass="datosTxtEntrada">
                <html:optionsCollection property="lstTipoTel2" label="nombre" value="valor"/>
              </html:select>
            </td>
            <td>-</td>
            <td>
              <html:text property="txtLada2" size="5" title="Lada" maxlength="3" styleClass="datosTxtEntrada"
                onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this);"/><span class="pestana">*</span>
            </td>
            <td>-</td>
            <td>
              <html:text property="txtTel2" size="10" title="Telefono" maxlength="8" styleClass="datosTxtEntrada"
                onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this)"/><span class="pestana">*</span>
            </td>
            <td></td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
  	  <td>
   	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="catusuario.dimicilio"/></td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">     
    <tr height="25">  
      <td class="datos"><bean:message key="domicilio.domicilio"/></td>  
      <td>   
        <html:select property="cboCalle" title="Opci&oacute;n de Calle" style="Width:160px;" styleClass="datosTxtEntrada">
          <html:optionsCollection property="lstCalle" label="nombre" value="valor"/>
        </html:select><span class="pestana">*</span>
        <br>
        <html:text property="txtCalle" size="30" styleClass="datosTxtEntrada" maxlength="30" onkeypress="keyPressStr2(1);"/><span class="pestana">*</span>
      </td>                
      <td class="datos"><bean:message key="domicilio.noExt"/></td>  
      <td><html:text property="txtNoExt" styleClass="datosTxtEntrada" maxlength="5" size="5" onkeypress="return KeyPressNum(0,0,this)"/><span class="pestana">*</span></td>       
      <td class="datos"><bean:message key="domicilio.noInt"/></td>  
      <td><html:text property="txtNoInt" styleClass="datosTxtEntrada" maxlength="5" size="5" onkeypress="return KeyPressNum(0,0,this)"/></td>     
    </tr>      
    <tr height="25">  
      <td class="datos"><bean:message key="domicilio.cp"/></td>  
      <td>   
        <html:text property="txtCp" size="6" maxlength="5" onkeypress="return KeyPressNum(0,0,this)"
            		   onblur="if (jsVerficaCeros(this)){ jsValidaCP(this); }"/>
        <span class="pestana">*</span>
      </td>                
      <td class="datos"><bean:message key="domicilio.estado"/></td>  
      <td>
        <html:select property="cboEstado" styleId="dspEdos" onchange="" style="Width:165px;">
          <html:optionsCollection property="listEdo" label="nombre" value="valor"/>
        </html:select><span class="pestana">*</span>
      </td>    
    </tr>      
    <tr height="25">  
      <td class="datos"><bean:message key="domicilio.ciudad"/></td>  
      <td>   
        <html:select property="cboCiudad" styleId="dspCds" onchange="" style="Width:200px;">
          <html:optionsCollection property="listCd" label="nombre" value="valor"/>
        </html:select><span class="pestana">*</span>
      </td>                
      <td class="datos"><bean:message key="domicilio.colonia"/></td>  
      <td>
        <html:select property="cboColonia" styleId="dspCols" onchange="" style="Width:220px;">
          <html:optionsCollection property="listCol" label="nombre" value="valor"/>
        </html:select><span class="pestana">*</span>
      </td>
    </tr>
  </table>      
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">  
    <tr height="20">
      <td colspan="6" align="center" class="Estilo3"><bean:write name="frmCatUsuarioForm" property="msg"/></td>
    </tr>  
    <tr>
      <td colspan="6">
        <table width="95%" height="54">
          <tr>
            <td width="88%">&nbsp;</td>
            <td width="5%">
              <a href="javaScript: jsRegresar()"><div align="center"><img src="<%=request.getContextPath()%>/images/search_f2.png" width="24" height="24"  border=0></div><div align="center">CONSULTAR</div></a>
            </td> 
            <td width="2">&nbsp;&nbsp;</td>           
            <td width="5%">
              <a href="javaScript: jsSubmit('Guardar')"><div align="center"><img src="<%=request.getContextPath()%>/images/save.png" width="24" height="24"  border=0></div><div align="center">GUARDAR DATOS</div></a>
            </td>
          </tr>               
        </table>
      </td>
    </tr>
  </table>
  <html:hidden property="op"/> 
  <html:hidden property="idDatosPerNivel"/>
  <html:hidden property="idUsuario"/>
<%--  <html:hidden property="hidLstTarifas"/>--%>
<html:hidden property="cboPais"></html:hidden>
<html:hidden property="cboCompania"></html:hidden>
</html:form>
</body>
</html>