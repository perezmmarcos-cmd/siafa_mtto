<%@ page contentType="text/html; charset=iso-8859-1" language="java" errorPage=""%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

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



<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsGuardarFacturar(){
	  if(document.getElementsByName("facturado")[0].checked == true || document.getElementsByName("facturado")[1].checked == true){
			document.getElementById("idProsOper").value;
			document.getElementById("op").value="aceptarFacturacion";
			mostrarMascara();
			document.forms[0].submit();
	  }else{
	 	 alert("Ingresa Si o No..");
	  }
}

function jsGuardarDomicilioFiscal(){
	  if(document.getElementById("cboColoniaDomiFiscal").value == ""){
		  alert("Ingresa colonia de la direccion fiscal..");
	  }else{
			document.getElementById("idProsOper").value;
			document.getElementById("op").value="direccionFiscal";
			mostrarMascara();
			document.forms[0].submit();
	  }
	
}

function jsGuardarDomicilioAval(){
	  if(document.getElementById("cboColoniaDomiAval").value == ""){
		  alert("Ingresa colonia de la direccion Aval..");
	  }else{
			document.getElementById("idProsOper").value;
			document.getElementById("op").value="direccionAval";
			mostrarMascara();
			document.forms[0].submit();
	  }
	
}




function jsGuardarNombreCorto(){
	  if(document.getElementById("nombreCorto").value == ""){
		  alert("Ingresa datos en Nombre Comercial");
	  }else{
			document.getElementById("idProsOper").value;
			document.getElementById("op").value="razonSocialCorta";
			mostrarMascara();
			document.forms[0].submit();
	  }
	
}

function jsGuardarRegimenFiscal(){
	  if(document.getElementById("comboRegimenFiscal").value == ""){
		  alert("Elije algun Regimen Fiscal");
	  }else{
			document.getElementById("idProsOper").value;
			document.getElementById("op").value="regimenFiscal";
			mostrarMascara();
			document.forms[0].submit();
	  }
	
}

function jsGuardarSituacionVivienda(){
	  if(document.getElementById("comboSituacionVivienda").value == "---- Selecionar ----"){
		  alert("Elije alguna situacion de vivienda");
	  }else{
			document.getElementById("idProsOper").value;
			document.getElementById("op").value="situacionVivienda";
			mostrarMascara();
			document.forms[0].submit();
	  }
	
}


function jsGuardarSituacionViviendaAval(){
	  if(document.getElementById("comboSituacionViviendaAval").value == "---- Selecionar ----"){
		  alert("Elije alguna situacion de vivienda");
	  }else{
			document.getElementById("idProsOper").value;
			document.getElementById("op").value="situacionViviendaAval";
			mostrarMascara();
			document.forms[0].submit();
	  }
	
}

function jsSubmit(op){
	if(!isEmailAddress(document.getElementById("mail"))){
		return ;
	}
	if(document.getElementById("txtTel2_mod").value==""&&document.getElementById("txtTel1_mod").value==""){
		alert("Debe existir por lo menos el telefono de casa");
		return ;
	}
	if(document.getElementById("cboTipoTel1").value==""&&document.getElementById("cboTipoTel2").value==""){
		alert("Debe existir  un telefono de casa");
		return ;
	}
	if(document.getElementById("txtTel2_mod").value==""&&document.getElementById("txtTel1_mod").value!=""&&document.getElementById("cboTipoTel1").value!=1){
		alert("Debe existir un telefono de casa");
		return ;
	}
	if(document.getElementById("txtTel1_mod").value==""&&document.getElementById("txtTel2_mod").value!=""&&document.getElementById("cboTipoTel2").value!=1){
		alert("Debe existir un telefono de casa");
		return ;
	}
  frmActualizarDomicilio.op.value = op;
  frmActualizarDomicilio.submit();
}

function fill(dwrs,target){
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

function jsMetodoValida(campo){
	if(jsVerficaCeros(campo)){jsValidaCP(campo);}
}

function jsCerrar(){
  window.close();
}

function jsValidaLongitudTel(aux){
		var digitos = 0;
		var lada;
		var telefono;
			
		if(aux == 1 ){
			 lada =  frmActualizarDomicilio.txtLada1.value;
			 telefono =  frmActualizarDomicilio.txtTel1_mod.value;
		}
		if(aux == 2 ){
			 lada =  frmActualizarDomicilio.txtLada2.value;
			 telefono =  frmActualizarDomicilio.txtTel2_mod.value;
		}
			
		lada = new String (lada);
		lada = trim(lada);

		telefono = new String (telefono);
		telefono = trim(telefono);
		if (lada.length>0 || telefono.length>0)
		{
			digitos = Number(lada.length) + Number(telefono.length);
			if(digitos < 10 || digitos > 10){
				alert("Verifique: Lada y Telefono - Longitud Incorrecta");
				if(aux == 1 ){
				  frmActualizarDomicilio.txtLada1.value = "";
				  frmActualizarDomicilio.txtTel1_mod.value = "";
				  frmActualizarDomicilio.txtLada1.focus();
				}
				if(aux == 2 ){
				 frmActualizarDomicilio.txtLada2.value = "";
				 frmActualizarDomicilio.txtTel2_mod.value = "";
				 frmActualizarDomicilio.txtLada2.focus();
				}
				return false;
			}
			return true;
		}
		return false;
}

function jsExentoIVA(opcionIVA){
 	var listaIVA = document.getElementById("iva");
 	var sinIvaE=new Option('EXENTO',5);
 	var sinIvaC=new Option('0.16',3);
 	var sinIvaN=new Option('0.11',4);
	if (opcionIVA == 'S'){
		emptySelect("iva");
		listaIVA.options.add(sinIvaE);
		listaIVA.selectedIndex=0;
	}else{
		emptySelect("iva");
		listaIVA.options.add(sinIvaC);
		listaIVA.options.add(sinIvaN);
	}
}
/**********************
* Vaciar desplegable: recibe el ID del elemento
********/
function emptySelect(objID){
	while($(objID).childNodes[0]){
		$(objID).removeChild($(objID).childNodes[0]);
	}
}


  function jsValidaProv(element){
    posicionaCombo(document.frmActualizarDomicilio.provRfc,element.value);
    posicionaCombo(document.frmActualizarDomicilio.nomProv,element.value);
  }

  function jsGuardarAgencia(){
    if(!confirm("Desea cambiar el proveedor de vehiculo (AGENCIA) ? ")){
		return;
	  }
	  
	  if(document.getElementById("nomProv").value == ""){
		  alert("Ingresa algun proveedor..");
	  }else{
			document.getElementById("nomProv").value;
			document.getElementById("op").value="proveedorVehiculo";
			mostrarMascara();
			document.forms[0].submit();
	  }
  }
	
  
  
    function jsGuardarAntiguedad(){
     if(document.getElementById("antiguedadViviendaAnios").value == "" || document.getElementById("antiguedadViviendaMeses").value == ""){
		  alert("Ingresa anios y meses de antiguedad vivienda..");
	  }else{
			document.getElementById("antiguedadViviendaAnios").value;
			document.getElementById("antiguedadViviendaMeses").value;
			document.getElementById("op").value="antiguedadVivienda";
			mostrarMascara();
			document.forms[0].submit();
	  }
  	}
  
    
    function jsGuardarAntiguedadAval(){
     if(document.getElementById("antiguedadViviendaAniosAval").value == "" || document.getElementById("antiguedadViviendaMesesAval").value == ""){
		  alert("Ingresa anios y meses de antiguedad vivienda..");
	  }else{
			document.getElementById("antiguedadViviendaAniosAval").value;
			document.getElementById("antiguedadViviendaMesesAval").value;
			document.getElementById("op").value="antiguedadViviendaAval";
			mostrarMascara();
			document.forms[0].submit();
	  }
  	}
  
    
    function jsGeneroTitular(){
      if(document.getElementById("comboGeneroTitular").value == ""){
  		  alert("Ingresa el genero del titular..");
  	  }else{
  			document.getElementById("comboGeneroTitular").value;
  			document.getElementById("op").value="generoTitular";
  			mostrarMascara();
  			document.forms[0].submit();
  	  }
    }
    
    function jsGeneroAval(){
        if(document.getElementById("comboGeneroAval").value == ""){
    		  alert("Ingresa el genero del aval..");
    	  }else{
    			document.getElementById("comboGeneroAval").value;
    			document.getElementById("op").value="generoAval";
    			mostrarMascara();
    			document.forms[0].submit();
    	  }
      }
    
    function jsBuscarProveedores(){
    			document.getElementById("activaProveedores").value;
    			document.getElementById("op").value="";
    			mostrarMascara();
    			document.forms[0].submit();
    }
    
    function jsNacimientoTitular(){
	      if(document.getElementById("comboLugarNacimiento").value == ""){
	  		  alert("Ingresa el estado de la lista..");
	  	  }else{
	  		document.getElementById("comboLugarNacimiento").value;
			document.getElementById("op").value="lugarNacimientoTitular";
			mostrarMascara();
			document.forms[0].submit();  	  
		  }
    }    
    
    function jsNacimientoAval(){
	      if(document.getElementById("comboLugarNacimiento").value == ""){
	  		  alert("Ingresa el estado de la lista..");
	  	  }else{
	  		document.getElementById("comboLugarNacimiento").value;
			document.getElementById("op").value="lugarNacimientoAval";
			mostrarMascara();
			document.forms[0].submit();
		 }
	}
    
    
    

</script>
<html:javascript formName="frmActualizarDomicilio" dynamicJavascript="true"	staticJavascript="false" />
</head>

<body onKeyDown="javascript:jsVerificarF5()" onLoad="iniciaMascara();">

<botonTag:maskDiv/>
<div id="divCarga">

<html:form method="POST" action="/consultas/ActualizarDomicilio">
		  <table width="100%" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td>
		        <table width="100%"  border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td class="SubTit">Editar domicilio, telefonos y correo para titular</td>
		          </tr>
		          <tr>
		            <td width="22%"> &nbsp; </td>
		          </tr>
		        </table>
		      </td>
		    </tr>
		    
		    
		    <tr>
		      <td>
		        <table width="100%"  border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td class="LabelRed"><nested:write name="frmActualizarDomicilio"  property="mensajeExitoProceso"  /></td>
		          </tr>
		          <tr>
		            <td width="22%"> &nbsp; </td>
		          </tr>
		        </table>
		      </td>
		    </tr>
		    
		    
		    <tr>
		      <td>
		        <table align="center" width="80%" border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td width="10%" class="datos">Calle:</td>
		            <td>
		              <html:select property="cboCalle" styleId="cboCalle" style="Width:90px;" >
		                <html:optionsCollection property="listCalle" label="nombre" value="valor"/>
		              </html:select>*
		              <html:text property="txtDir_mod" styleId="txtDir_mod" styleClass="datosTxtEntrada"/>*
		            </td> 
		            <td width="22%" class="datos"><bean:message key="Actualiza.ext"/></td>
		            <td><html:text property="txtExt_mod" styleId="txtExt_mod" size="5" styleClass="datosTxtEntrada"/>*</td>
		          </tr>
		          <tr>
		            <td width="22%" class="datos"><bean:message key="Actualiza.int"/></td>
		            <td><html:text property="txtInt_mod" styleId="txtInt_mod" size="5" styleClass="datosTxtEntrada"/></td>
		            <td width="22%" class="datos"><bean:message key="Actualiza.cp"/></td>
		            <td>
						<html:text property="txtCp_mod" size="6" maxlength="5" onkeypress="return KeyPressNum(0,0,this)" styleClass="datosTxtEntrada"
						onblur="if (jsVerficaCeros(this)){ jsValidaCP(this); }" styleId="txtCp_mod"/>*
					</td>
		          </tr>
		          <tr>
		            <td width="22%" class="datos"><bean:message key="Actualiza.estado"/></td>
		            <td>
		              <html:select property="cboEdo" styleId="dspEdos" disabled="true" style="Width:170px;" >
		                <html:optionsCollection property="listEdo" label="nombre" value="valor"/>
		              </html:select>
		            </td>
		            <td width="22%" class="datos"><bean:message key="Actualiza.ciudad"/></td>
		            <td>
		              <html:select property="cboCiu" styleId="dspCds" disabled="true" style="Width:170px;" >
		                <html:optionsCollection property="listCiu" label="nombre" value="valor"/>
		              </html:select>
		            </td>
		          </tr>
		          <tr>
		             <td width="22%" class="datos"><bean:message key="Actualiza.colonia"/></td>
		            <td>
		              <html:select property="cboColonia" styleId="dspCols" style="Width:170px;" >
		                <html:optionsCollection property="listCol" label="nombre" value="valor"/>
		              </html:select>*
		            </td>
		            <td> &nbsp; </td>
		            <td> &nbsp; </td>
		          </tr>
		        </table>
		      </td>
		    </tr>
		    
		    <tr>
		      <td>
		        <table align="center" width="80%" border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td width="10%" class="datos"><bean:message key="Actualiza.tipo"/></td>
		            <td> &nbsp; </td>
		            <td width="10%" class="datos"><bean:message key="Actualiza.lada"/></td>
		            <td> &nbsp; </td>
		            <td> &nbsp; </td>
		            <td width="10%" class="datos"><bean:message key="Actualiza.numero"/></td>
		          </tr>
		          
		          <tr>
		            <td>
		              <html:select property="cboTipoTel1" style="Width:90px;" styleId="cboTipoTel1">
		                <html:optionsCollection property="listTipo" label="nombre" value="valor"/>
		              </html:select>
		            </td>
		            <td> &nbsp; </td>
		            <td>
						<html:text property="txtLada1" size="5" styleId="txtLada1" styleClass="datosTxtEntrada" title="Lada" maxlength="3" onkeypress="KeyPressNum(0,0,this);"
						 onblur="jsVerficaCeros(this);"/>
					</td>
		            <td> &nbsp; </td>
		            <td>-</td>
		            <td>
						<html:text property="txtTel1_mod" size="20" styleClass="datosTxtEntrada" title="Telefono" maxlength="8" onkeypress="KeyPressNum(0,0,this);" 
						 onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel(1);}" styleId="txtTel1_mod"/>
					</td>
		          </tr>
		          
		          <tr>
		            <td>
		              <html:select property="cboTipoTel2" styleId="cboTipoTel2" style="Width:90px;" >
		                <html:optionsCollection property="listTipo" label="nombre" value="valor"/>
		              </html:select>
		            </td>
		            <td> &nbsp; </td>
		            <td>
						<html:text property="txtLada2" size="5" styleClass="datosTxtEntrada" title="Lada" maxlength="3" onkeypress="KeyPressNum(0,0,this);"
						 onblur="jsVerficaCeros(this);" styleId="txtLada2"/>
					</td>
		            <td> &nbsp; </td>
		            <td>-</td>
		            <td>
						<html:text property="txtTel2_mod" size="20" styleClass="datosTxtEntrada" title="Telefono" maxlength="8" onkeypress="KeyPressNum(0,0,this);"
						styleId="txtTel2_mod"/>
					</td>
		          </tr>
		          
		          
		           <tr>
		            <td>
		              <html:select property="cboTipoTel3" styleId="cboTipoTel3" style="Width:90px;" >
		                <html:optionsCollection property="listTipo" label="nombre" value="valor"/>
		              </html:select>
		            </td>
		            <td> &nbsp; </td>
		            <td>
						<html:text property="txtLada3" size="5" styleClass="datosTxtEntrada" title="Lada" maxlength="3" onkeypress="KeyPressNum(0,0,this);"
						 onblur="jsVerficaCeros(this);" styleId="txtLada2"/>
					</td>
		            <td> &nbsp; </td>
		            <td>-</td>
		            <td>
						<html:text property="txtTel3_mod" size="20" styleClass="datosTxtEntrada" title="Telefono" maxlength="8" onkeypress="KeyPressNum(0,0,this);"
						styleId="txtTel3_mod"/>
					</td>
		          </tr>
		          
		          
		          
		  	<tr>
		            <td width="22%"> &nbsp; </td>
		    </tr>
		        </table>
		      </td>
		    </tr>
		    
		    <tr>
		      <td>
		        <table align="center" width="80%" border="0" cellspacing="0" cellpadding="0">		
		    	<tr>
		            <td> &nbsp;<bean:message key="catproveedores.correo"/> </td>
		            <td><html:text property="mail" styleId="mail" size="50" styleClass="datosTxtEntrada" onblur="isEmailAddress(this);"/></td>
		          </tr>
		    </table>
		    </td>
		    </tr>
		    
		    <tr>
		    <td>
		    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		     <tr align="center" height="40">
		       <td>
		         <a href="#" type="button" class="boton" id="btnActualiza" 
				   onclick="jsSubmit('ACTUALIZA')" >
				   actualizar domicilio telef y correo
				 </a>
		       </td>
		     </tr>
		   </table>		
		    </td>
		    </tr>
		    
		    
		    <tr>
		      <td>
		        <table width="100%"  border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td class="SubTit">Editar situacion vivienda y antiguedad para titular</td>
		          </tr>
		          <tr>
		            <td width="22%"> &nbsp; </td>
		          </tr>
		        </table>
		      </td>
		    </tr>
		    
		    
		    <tr>
		   <td class="datos">
			Situacion Vivienda:
				<html:select property="comboSituacionVivienda" styleId="comboSituacionVivienda"> 
				<html:option value="---- Selecionar ----"></html:option>
					<html:optionsCollection property="listaSituacionVivienda" label="descripcion" value="clave"  />
				</html:select>
			<html:button property="vivienda" value="vivienda" styleClass="boton"  onclick="jsGuardarSituacionVivienda();"/>
			</td>
			<td>
		    </tr>
		    
		    <tr>
			<td class="datos">
			Anios vivienda:
				<html:text property="antiguedadViviendaAnios" styleId="antiguedadViviendaAnios" size="6" maxlength="5"
					styleClass="input-upper"
					onkeypress="return KeyPressNum(0,0,this)"
					
					 />
					 
					 
			Meses vivienda:
				<html:text property="antiguedadViviendaMeses" styleId="antiguedadViviendaMeses" size="6" maxlength="5"
					styleClass="input-upper"
					onkeypress="return KeyPressNum(0,0,this)"
					
					 />
			<html:button property="antiguedad" value="antiguedad" styleClass="boton"  onclick="jsGuardarAntiguedad();"/>
			</td>		 
		    </tr>
		    
		    
		    
		    <tr>
		      <td>
		        <table width="100%"  border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td class="SubTit">Editar domicilio obligado solidario</td>
		          </tr>
		          <tr>
		            <td width="22%"> &nbsp; </td>
		          </tr>
		        </table>
		      </td>
		    </tr>
		    
		    <tr>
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
								<html:select property="cboCalleDomiAval" styleId="cboCalleDomiAval"
									styleClass="input-upper" title="Opci&oacute;n de Calle">
									<html:optionsCollection property="listaCallesAval"
										label="nombre" value="valor" />
								</html:select>
								
								<br>
							</td>
							
						<td valign="middle" colspan="2" align="left">
								<html:text property="txtCalleDomiAval" styleId="txtCalleDomiAval"
									styleClass="input-upper" size="28" maxlength="60"
									onkeypress="keyPressStr2(1);" />
								
						</td>
						</tr>
						<tr>
							<td class="datos">
								No. Ext:
							</td>
							<td>
								<html:text property="txtNoExtDomiAval" styleId="txtNoExtDomiAval" size="15"
									styleClass="input-upper"
									maxlength="30" onkeypress="keyPressStr2(1);" />
								
							</td>
							<td class="datos">
								No. Int:
							</td>
							<td>
								<html:text property="txtNoIntDomiAval" styleId="txtNoIntDomiAval"  size="15"
									styleClass="input-upper"
									maxlength="30" onkeypress="keyPressStr2(1);" />
							</td>
						</tr>
						
						<tr>
							<td class="datos">
								Codigo Postal:
							</td>
							<td>
								<html:text property="txtCPDomiAval" styleId="txtCPDomiAval" size="6" maxlength="5"
									styleClass="input-upper"
									onkeypress="return KeyPressNum(0,0,this)"
									onblur="if (jsVerficaCeros(this)){ jsValidarCodigoPostal(this,frmActualizarDomicilio.cboEstadoDomiAval, frmActualizarDomicilio.cboCiudadDomiAval, frmActualizarDomicilio.cboColoniaDomiAval); }"
									 />
								
							</td>
							<td class="datos">
								Estado:
							</td>
							<td>
								<html:select property="cboEstadoDomiAval" styleId="cboEstadoDomiAval"
									onchange="" style="Width:165px;"
									styleClass="input-upper">
									<html:optionsCollection property="listEdoAval"
										label="nombre" value="valor" />
								</html:select>
							</td>
						</tr>
						
						<tr>
							<td class="datos">
								Ciudad:
							</td>
							<td>
								<html:select property="cboCiudadDomiAval" styleId="cboCiudadDomiAval"
									onchange="" style="Width:200px;"
									styleClass="input-upper">
									<html:optionsCollection property="listCdAval" label="nombre"
										value="valor" />
								</html:select>
							</td>
							<td class="datos">
								Colonia:
							</td>
							<td>
								<html:select property="cboColoniaDomiAval" styleId="cboColoniaDomiAval"
									onchange="" style="Width:220px;"
									styleClass="input-upper">
									<html:optionsCollection property="listColAval"
										label="nombre" value="valor" />
								</html:select>
								
							</td>
						
						</tr>
						
					</table>
				</td>
				</tr>
				
			 <tr>
		    <td>
		    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		     <tr align="center" height="40">
		       <td>
		         <a href="#" type="button" class="boton" id="btnActualiza" 
				   onclick="jsGuardarDomicilioAval()" >
				   actualizar domicilio
				 </a>
		       </td>
		     </tr>
		   </table>		
		    </td>
		    </tr>	
		    
		    
		    <tr>
		      <td>
		        <table width="100%"  border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td class="SubTit">Editar situacion vivienda y antiguedad para Aval</td>
		          </tr>
		          <tr>
		            <td width="22%"> &nbsp; </td>
		          </tr>
		        </table>
		      </td>
		    </tr>
		    
		    
		    <tr>
			   <td class="datos">
				Situacion Vivienda Aval:
					<html:select property="comboSituacionViviendaAval" styleId="comboSituacionViviendaAval" > 
					<html:option value="---- Selecionar ----"></html:option>
						<html:optionsCollection property="listaSituacionViviendaAval" label="descripcion" value="clave"  />
					</html:select>
				<html:button property="vivienda" value="vivienda" styleClass="boton"  onclick="jsGuardarSituacionViviendaAval();"/>
				</td>
				<td>
		    </tr>


			<tr>
			<td class="datos">
			Anios vivienda:
				<html:text property="antiguedadViviendaAniosAval" styleId="antiguedadViviendaAniosAval" size="6" maxlength="5"
					styleClass="input-upper"
					onkeypress="return KeyPressNum(0,0,this)"
					
					 />
					 
					 
			Meses vivienda:
				<html:text property="antiguedadViviendaMesesAval" styleId="antiguedadViviendaMesesAval" size="6" maxlength="5"
					styleClass="input-upper"
					onkeypress="return KeyPressNum(0,0,this)"
					
					 />
			<html:button property="antiguedad" value="antiguedad" styleClass="boton"  onclick="jsGuardarAntiguedadAval();"/>
			</td>		 
		    </tr>



		  
			<!-- 


		    <logic:equal value="S" name="frmActualizarDomicilio" property="sofom" >
		    <tr><td class="SubTit" colspan="10">Ley de IVA<span class="Estilo3"> *</span></td></tr>
		    <tr>
		     <td  width="150px" style="text-align:justify" >Exento de IVA:	</td>
		     <td>
		     <table width="100%" border="0">                      	
		             <tr>
		             	<td width="30%">SI</td>
		             	<td><html:radio property="exento" styleId="exento" title="Exento" style="vertical-align:bottom" value="1" onclick="jsExentoIVA('S')" /></td>
		             </tr>
		             
		             <tr>
		       		<td width="30%">NO</td>
		             	<td><html:radio property="exento" styleId="exento" title="Exento" style="vertical-align:bottom" value="2" onclick="jsExentoIVA('N')" /></td>
		             </tr>
		     </table>
		     </td>
		     <td width="50%"><label >Utilizará el vehículo para actividades empresariales, profesionales o arrendamiento.</label></td>
		    </tr>
		    <tr>
		    	<td width="10%" class="datos"><bean:message key="simuladorP.iva"/></td>
		    	<td width="10%" >
		    	<html:select property="iva" styleId="iva">
			    	<html:option value="3">0.16</html:option>
			    	<html:option value="4">0.11</html:option>
			    	<html:option value="5">EXENTO</html:option>
			    </html:select>
		    	</td>
		
		
		    </tr>
		    </logic:equal>
		     -->
		     
		    <tr>
		      <td>
		        <table width="100%" height="30" border="0" cellspacing="0" cellpadding="0">
				<logic:messagesPresent>
					<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
				</logic:messagesPresent>
				<html:messages id="msg" message="true">
					<tr class="datos"><td><bean:write name="msg"/></td></tr>
				</html:messages>
		        </table>
		      </td>
		    </tr>
		    
		    
		   </table>
		  					
		  					
		  					
		  <tr>
		      <td>
		        <table width="100%"  border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td class="SubTit">Editar domicilio fiscal</td>
		          </tr>
		          <tr>
		            <td width="22%"> &nbsp; </td>
		          </tr>
		        </table>
		      </td>
		    </tr>				
		  					
		  										
			<tr>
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
									onblur="if (jsVerficaCeros(this)){ jsValidarCodigoPostal(this,frmActualizarDomicilio.cboEstadoDomiFiscal, frmActualizarDomicilio.cboCiudadDomiFiscal, frmActualizarDomicilio.cboColoniaDomiFiscal); }"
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
			</tr>
		    <tr>
			<td>
				<html:button property="domi_fiscal" value="domi_fiscal" styleClass="boton"  onclick="jsGuardarDomicilioFiscal();"/>
			</td>
		    </tr>
		    
		    
		    
		   <tr>
		      <td>
		        <table width="100%"  border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td class="SubTit">Editar facturar si o no</td>
		          </tr>
		          <tr>
		            <td width="22%"> &nbsp; </td>
		          </tr>
		        </table>
		      </td>
		    </tr>	
		    
			<tr>
			<td class="datos" width="9%">
				Facturar
			</td>
			<td width="10%" valign="middle" onclick="">
				<table width="100%" border="0">
					
					<tr>
						<td class="datos" width="30%">
							SI
						</td>
						<td>
							<html:radio property="facturado" styleId="facturado" title="SI" style="vertical-align:bottom" value="S" />
						</td>
					</tr>
					<tr>
						<td class="datos" width="30%">
							NO
						</td>
						<td>
							<html:radio property="facturado" styleId="facturado" title="NO" style="vertical-align:bottom" value="N" />
						</td>
					</tr>
				</table>
			</td>
		</tr>
	    <tr>
		<td>
			<html:button property="facturar" value="facturar" styleClass="boton"  onclick="jsGuardarFacturar();"/>
		</td>
	    </tr>
	    
	    
	    
		    <tr>
		      <td>
		        <table width="100%"  border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td class="SubTit">Editar genero titular y aval</td>
		          </tr>

		        </table>
		      </td>
		    </tr>	
		    
    		<tr>
				<td class="datos">
					Genero para Titular Fisico:
					<nested:select property="comboGeneroTitular" styleId="comboGeneroTitular"> 
									<html:option value="">selecciona</html:option>                                                    
									<html:option value="M">MASCULINO</html:option>
									<html:option value="F">FEMENINO</html:option>
					</nested:select>
					<span class="Estilo3">*</span>
				</td>
				<td class="datos">
			     <a href="#" type="button" class="boton" onclick="jsGeneroTitular()" >
				   genero titular
				 </a>
		  		</td>
			</tr>
			
			
			 <tr>
				<td class="datos">
			    <BR/>
				<BR/>
		  		</td>
			</tr>
			
			
			<tr>
				<td class="datos">
					Genero para Aval Fisico:
					<nested:select property="comboGeneroAval" styleId="comboGeneroAval">   
									<html:option value="">selecciona</html:option>                                                  
									<html:option value="M">MASCULINO</html:option>
									<html:option value="F">FEMENINO</html:option>
					</nested:select>
					<span class="Estilo3">*</span>
				</td>
				<td class="datos">
			     <a href="#" type="button" class="boton" onclick="jsGeneroAval()" >
				   genero aval
				 </a>
		  		</td>
			</tr>
		    
		    
		    <tr>
		      <td>
		        <table width="100%"  border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td class="SubTit">Editar Lugar Nacimiento Titular y Aval</td>
		          </tr>

		        </table>
		      </td>
		    </tr>	
		    
    		<tr class="datos">

					<td class="datos">
						Nacimiento Titular:<nested:write name="frmActualizarDomicilio"  property="nacimientoTitular"  />
					</td>		  		
		  		
					<td class="datos">
						Nacimiento Aval:<nested:write name="frmActualizarDomicilio"  property="nacimientoAval"  />
					</td>
			 </tr>
			 
			 <tr class="datos">
			 <td>
			 <BR/>
			 </td>
			 </tr>
			
			
			<tr class="datos">
							<td class="datos">
							<html:select property="comboLugarNacimiento" styleId="comboLugarNacimiento" >
								<html:option key="seleccionar" value=""></html:option>
								<html:optionsCollection property="listaEstados" label="descripcion" value="clave" />
							</html:select>
					<span class="Estilo3">*</span>
				</td>
			</tr>
			
			 <tr class="datos">
				<td class="datos">
			     <a href="#" type="button" class="boton" onclick="jsNacimientoTitular()" >
				   naci. titular
				 </a>
		  		</td>
		  		
		  		<td class="datos">
			     <a href="#" type="button" class="boton" onclick="jsNacimientoAval()" >
				   naci. aval
				 </a>
		  		</td>
			</tr>
		    
		    
		    
		    
		    <tr>
		      <td>
		        <table width="100%">
		          <tr>
		            <td class="SubTit">Editar regimen fiscal</td>
		          </tr>
		          <tr>
		            <td width="22%"> &nbsp; </td>
		          </tr>
		        </table>
		      </td>
		    </tr>
		    
		    <tr>
			<td class="datos">
				Regimen Fiscal:
				<html:select property="comboRegimenFiscal" styleId="comboRegimenFiscal">
				<html:optionsCollection property="listaRegimenFiscal" label="nombre" value="valor" />
				</html:select>
			</td>
		    </tr>
		    <tr>
			<td>
				<html:button property="regimen" value="regimen" styleClass="boton"  onclick="jsGuardarRegimenFiscal();"/>
			</td>
		    </tr>
		    
		   	<tr>
		      <td>
		        <table width="100%"  border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td class="SubTit">Editar nombre comercial</td>
		          </tr>
		          <tr>
		            <td width="22%"> &nbsp; </td>
		          </tr>
		        </table>
		      </td>
		    </tr>
		   
		   <tr>
		   	<td class="datos">
				Nombre Comercial Para Morales (sin SA de CV):
			</td>
		    <td class="datos">
				<html:text property="nombreCorto" styleId="nombreCorto" size="50" onkeypress="keyMayus(this);" />
			</td>
			<td>
		    </tr>
		    
		    
		    <tr>
		    <td>
		    <html:button property="comercial" value="comercial" styleClass="boton"  onclick="jsGuardarNombreCorto();"/>
			</td>
			</tr>
			
			
			<tr>
		      <td>
		        <table width="100%"  border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td class="SubTit">Editar Proveedor de Vehiculo</td>
		          </tr>
		          <tr>
		            <td width="22%"> &nbsp; </td>
		          </tr>
		        </table>
		      </td>
		    </tr>
			
			
		  <tr>
		  <td>

					<table width="100%">
					
					<tr>
						<td class="datos" width="30%">
							 Selec para cargar proveedores
						</td>
						<td>
							<html:radio property="activaProveedores" title="Selecciona para cargar lista de proveedores" style="vertical-align:bottom" 
										styleId="activaProveedores" value="ACTIVO" onclick="jsBuscarProveedores();" />
						</td>
						
				        <td class="datos" width="30%" > <nested:write name="frmActualizarDomicilio"  property="nombreProveedor"  /></td>
		         
						
						
					</tr>
					
					
					<tr>
						<td width="5%" class="datos">
							RFC
						</td>
						<td width="14%">
							<html:select property="provRfc" styleId="provRfc" onchange="jsValidaProv(this)">
								<html:option key="seleccionar" value=""></html:option>
								<html:optionsCollection property="listaProveedor" label="descripcion" value="clave" />
							</html:select>
						</td>
						<td width="7%" class="datos">
							Nombre
						</td>
						<td width="33%">
							<html:select property="nomProv" styleId="nomProv" onchange="jsValidaProv(this)">
								<html:option key="seleccionar" value=""></html:option>
								<html:optionsCollection property="listaDesProveedor" label="descripcion" value="clave" />
							</html:select>
						</td>
					</tr>
					
					<tr>
						 <td>
		    				<html:button property="agencia" value="agencia" styleClass="boton"  onclick="jsGuardarAgencia();"/>
						 </td>
					</tr>
					
				</table>
		  
		  </td>
		  </tr>	
			
		  

   <html:hidden property="tp"/>
   <html:hidden property="op" styleId="op"/>
   <html:hidden property="idProsOper" styleId="idProsOper" />
   <html:hidden property="idProspecto" />
   <html:hidden property="idDomicilio" />
   <html:hidden property="idTelefono1" />
   <html:hidden property="idTelefono2" />
   <html:hidden property="idTelefono3" />
   
</html:form>
</div>
</body>
</html:html>
