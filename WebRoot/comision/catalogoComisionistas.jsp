<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
 
 
<script type='text/javascript' src='<%=request.getContextPath()%>/scripts/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
  
 

<script type="text/javascript">
	function jsObtenerRFC(){
		var fecha = document.getElementById('comisionista.nombre').value;
		
		calcularRFC(document.getElementById('comisionista.nombre').value, 
				document.getElementById('comisionista.paterno').value, 
				document.getElementById('comisionista.materno').value, 
				document.getElementById('fechaNacimiento').value, 'comisionista.comRfc');
		
	}
	function calcularRFC(nombre, paterno, materno, fechaNaciimento, combo) {
		//Todos llenos
		if (nombre != "" && paterno != "" && materno !=""  && fechaNaciimento != "" ) {
			catalogos.calcRFC(nombre, paterno, materno, fechaNaciimento,
				function(data) {
					dwr.util.setValue(combo,data);
				}
			);
			//paterno vacio
		} else if (nombre != "" && paterno == "" && materno != "" && fechaNaciimento != "" ) {
			catalogos.calcRFC(nombre, " ", materno, fechaNaciimento,
				function(data) { 
					dwr.util.setValue(combo,data);
				}
			);
			//materno vacio
		} else if (nombre != "" && paterno != "" &&  materno == "" && fechaNaciimento != "" ) {
			catalogos.calcRFC(nombre, paterno, " ", fechaNaciimento,
				function(data) {
					dwr.util.setValue(combo,data);
				}
			);
		} else {
		    dwr.util.setValue(combo,'');
		}
	}
	function jsVerificarFecha(obj){
		if(obj.value==""){
			return;
		}
		var res=VerificaDate( obj);
		if(res==false){
			alert("Verificar fecha de nacimiento(dd/mm/aaaa):");
			return;
		}
	}
	function jsValidarCP(tagCp, cboEstado, cboCiudad, cboColonia) {
		if (tagCp.value != '') {
			if (jsValidarLongitudCP(tagCp)) {
				domicilios.isCodigoPostal(tagCp.value,
					function(data) {
						if (data) {
							domicilios.consultarEstados(tagCp.value,function(dwrs){fillClaveDescripcionSelectAll(dwrs, cboEstado)});
							domicilios.consultarCiudades(tagCp.value, function(dwrs){fillClaveDescripcionSelectAll(dwrs, cboCiudad)});
							domicilios.consultarColonias(tagCp.value, function(dwrs){fillClaveDescripcionSelectAll(dwrs, cboColonia)});
						} else {
							tagCp.value = "";
							alert('No existe el Codigo Postal');
						}
					}); 
			} else {
				tagCp.value = "";
		    	alert("Verifique: Codigo postal - Longitud Incorrecta")
			}
		}
	}
	function jsLimpiarCampos(obj){
		if(obj.value ==""){
			document.getElementById('domicilio.cveEstado').value="";
			document.getElementById('domicilio.cveCiudad').value="";
			document.getElementById('domicilio.cveColonia').value="";
		}
	}
	
	function jsVerificarF5() {
		var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}	

	function jsSubmit(op, subOp) {
		document.getElementById("op").value = op;
		document.getElementById("subOp").value = subOp;
		
// 		if("reporte"!= subOp){
// 			mostrarMascara();
// 		}
	  	siafaForm.submit();
	}
		
	function jsBorraDato(hdmodif) {
		document.getElementById("hdmodif").value = hdmodif;
		document.getElementById("comisionista.idComisionista").value = hdmodif;
		jsSubmit('consultar','cargar');
	}
	function jsSeleccionarCta(cta, idBco,tipoCuenta){
//  	function jsSeleccionarCta(cta, tipoCuenta){
//  		document.getElementById("ctaSeleccionada").value = cta + ','+ tipoCuenta;
		document.getElementById("ctaSeleccionada").value = cta+','+idBco + ','+ tipoCuenta;
		document.getElementById("agregarCta").checked = false;
	}
	
	function jsLimpiarListaCtas(){
		document.getElementById("ctaSeleccionada").value = '';
		document.getElementById("radSelecCta") ;
		if(siafaForm.radSelecCta!=undefined){
			for (i = 0; i < siafaForm.radSelecCta.length; i++) {
				siafaForm.radSelecCta[i].checked= false;
			}	
		}
		
	}
	
	function jsValidaCampos(op) {
		
		 var tamanioFisica ;
		 var tamanioMoral;
		 
		 var doce = new String("12");
		 var trece = new String("13");
		 var tipoPersona = document.getElementById("comisionista.tipoPersona").value+ '';
				
		 var idTipoComisionista = document.getElementById("comisionista.idTipoComisionista").value+"";
		 
		 var tiposComisionistaFisica = document.getElementById("tiposComisionistaFisica").value+ '';
		 var tiposComisionistaMoral = document.getElementById("tiposComisionistaMoral").value+ '';
		
	  	if (!jsValidarRequeridosDes("comisionista.tipoPersona","Tipo persona", siafaForm)) {
	  		return;
	  	} else {
	  		if (tipoPersona == '1') {

	  			if(!jsValidarRequeridosDes("comisionista.idTipoComisionista,fechaNacimiento,comisionista.nombre,comisionista.paterno,comisionista.materno",
	  										"Tipo comisionista, Fecha Nac.,Nombre, Ap. Paterno, Ap. Materno", siafaForm) ){
	  				return;
	  			}
// 	  			if (!jsValidarRequeridos("comisionista.idTipoComisionista,fechaNacimiento,comisionista.nombre,comisionista.paterno,comisionista.materno",siafaForm)) {
// 	  				return;
// 	  			}
		  		
		  		tamanioFisica = new String(document.getElementById("comisionista.comRfc").value);
				tamanioFisica = tamanioFisica.replace("/\s/g","");
				if(tamanioFisica.length != trece){
					alert("Los RFC para personas Fisicas requieren 13 caracteres");
					return;
				}
				
				if(tiposComisionistaFisica.indexOf(idTipoComisionista)== -1){
					alert('El tipo de persona no corresponde con el tipo de regimen');
					return;
				}
					
				
	  		} else if (tipoPersona == '2') {
	  			if(!jsValidarRequeridosDes("comisionista.idTipoComisionista,comisionista.nombre",
							"Tipo comisionista,Ap. Materno", siafaForm) ){
					return;
				}
	  		
// 	  			if (!jsValidarRequeridos("comisionista.idTipoComisionista,comisionista.nombre",siafaForm)) {
// 	  				return;
// 	  			}
	  			tamanioMoral = new String(document.getElementById("comisionista.comRfc").value);
				tamanioMoral = tamanioMoral.replace("/\s/g","");
				if(tamanioMoral.length != doce){
					alert("Los RFC para personas Morales requieren 12 caracteres");
					return;
				}
				
				if(tiposComisionistaMoral.indexOf(idTipoComisionista)== -1){
					alert('El tipo de persona no corresponde con el tipo de regimen');
					return;
				}
	  			
	  		}
	  	}
	  	
	  	//seccion cuentas
	  	if(!jsValidarRequeridosDes("comisionista.idBanco,comisionista.cveTipoCuenta",
				"Banco, tipo cuenta", siafaForm) ){
			return;
		}
// 	  	if (!jsValidarRequeridos("comisionista.idBanco,comisionista.cveTipoCuenta",siafaForm)) {
// 				return;
// 			}
	  	
	  	var intTipoComisionista = idTipoComisionista*1;

	  	document.getElementById('comisionista.paterno').disabled = false;
		document.getElementById('comisionista.materno').disabled = false;
		document.getElementById('comisionista.nombre').disabled = false;
		document.getElementById('comisionista.tipoPersona').disabled = false;
	  
		
		var curpDato =  document.getElementById("comisionista.curp").value;

		switch (intTipoComisionista){
		case 1:		//Comisionista	 
			break;
		case 2:		//Honorarios	
			break;
		case 3:		//Asimilados
		case 10:		//Asimilados
			//seccion domicilio
			if(!jsValidarRequeridosDes("domicilio.cveTipoCalle", "Tipo de calle", siafaForm) ){
	  			return;
	  		}
	  		if(!jsValidarRequeridosDes("domicilio.calle", "calle", siafaForm) ){
	  			return;
	  		}
	  		if(!jsValidarRequeridosDes("domicilio.cp", "C.P.", siafaForm) ){
	  			return;
	  		}
	  		if(!jsValidarRequeridosDes("comisionista.curp", "CURP", siafaForm) ){
	  			return;
	  		}
			if(curpDato.length != 18){
				alert("Ingrese un curp con 18 caracteres");
				return;
			}
			break;
		case 4:		//R. Simplificado	1
			break;
		case 5:		//Persona Moral(PM)	2
			break;
		default:
			break;
		}
// 	   	return;
	
	   	if(op == 1){
	  		jsSubmit('guardar','registrar');
	  	}else{
	  		jsSubmit('guardar','modificar');
	  	}
	}
	
	function jsCargar(subOp,id) {
		document.getElementById("op").value = 'consultar';
		document.getElementById("subOp").value = subOp;
		document.getElementById("hdmodif").value = id;
		document.getElementById("comisionista.idComisionista").value = id;
	  	siafaForm.submit();
	}

	function jsVerificaTecla(num,obj) {
	    var indice=parseInt(num);
	    if((window.event.keyCode > 47 && window.event.keyCode < 58)||(window.event.keyCode > 95 && window.event.keyCode < 106)) {
			if(indice!=18) {
		  		indice = indice + 1;
		   	}
		   	eval('siafaForm.txtCuenta'+indice+'.focus()');
		   	return true;
	    }
     
     	if(window.event.keyCode == 8) {
	        if(obj=="") {
	           if(indice>4) {
	              indice=indice-1;
	              eval('siafaForm.txtCuenta'+indice+'.value=""');
	              eval('siafaForm.txtCuenta'+indice+'.focus()');
	              return true;
	           }
	        }
	     }
  	}
	
    function jsVerficaCeros(campo) {
      var texto = campo.value;
      if (texto.length > 0) {
         if(texto * 1 == 0) {
            alert("Verifique: Codigo postal");
            campo.value = "";
            campo.focus();
            return false;
         }
         else {
            return true;
         }
      }
      else {
         return true;
      }
   }
   
   function jsCatalogoEstatus(cboEstatus,elementCausas) {
		var cboCausas = document.getElementById(elementCausas);
		//dwr.util.removeAllOptions(cboCausas.id);
		//cboCausas.style.visibility = 'hidden';
		tipoPersona =cboEstatus.value *1;
		if(tipoPersona == 2){
			document.getElementById('comisionista.paterno').disabled = true;
			document.getElementById('comisionista.materno').disabled = true;
			document.getElementById('comisionista.paterno').value = "";
			document.getElementById('comisionista.materno').value = "";
			
			catalogos.tiposComisionista(tipoPersona,	function(dwrs){
					fillClaveDescripcionSelect(dwrs, cboCausas.id);
				}
			);
		}else{
			document.getElementById('comisionista.paterno').disabled = false;
			document.getElementById('comisionista.materno').disabled = false;
			catalogos.tiposComisionista(tipoPersona,	function(dwrs){
				fillClaveDescripcionSelect(dwrs, cboCausas.id);
			}
		);
		}
		//if(cboEstatus.value == 1){//Cancelado
		//	cboCausas.style.visibility = 'visible';
			
		//} 
	}
	
   function cargar(){
		if (document.getElementById("comisionista.tipoPersona").value != 1){
			document.getElementById("comisionista.idTipoComisionista").style.visibility = 'hidden';
		}
	}
   
   function validarEmail(valor) {
	   if(valor==""){
		   return;
	   }
	   var expr = /^([a-zA-Z0-9_\.\-])+\@(([a-zA-Z0-9\-])+\.)+([a-zA-Z0-9]{2,4})+$/;
   		if (!expr.test(valor)){
   			alert("La dirección de correo electrónico es incorrecta.");
   			document.getElementById("comisionista.email").value = "";
   		}
  }
   
   
  function jsVerificaTecla(num,obj)
  {
     var indice=parseInt(num);
     if((window.event.keyCode > 47 && window.event.keyCode < 58)||(window.event.keyCode > 95 && 
       window.event.keyCode < 106))
     {
	   if(indice!=18)
	  	 indice=indice+1;
	   eval('siafaForm.txtCuenta'+indice+'.focus()');
	   return true;
     }
     if(window.event.keyCode == 8)
     {
        if(obj=="")
        {
           if(indice>4)
           {
              indice=indice-1;
              eval('siafaForm.txtCuenta'+indice+'.value=""');
              eval('siafaForm.txtCuenta'+indice+'.focus()');
              return true;
           }
        }
     }
  }
   
   
   
 function jsVerificaTeclaVal(num,obj)
  {
     var indice=parseInt(num);
     if((window.event.keyCode > 47 && window.event.keyCode < 58)||(window.event.keyCode > 95 && 
       window.event.keyCode < 106))
     {
	   if(indice!=18)
	  	 indice=indice+1;
	   eval('siafaForm.txtValCuenta'+indice+'.focus()');
	   return true;
     }
     if(window.event.keyCode == 8)
     {
        if(obj=="")
        {
           if(indice>4)
           {
              indice=indice-1;
              eval('siafaForm.txtValCuenta'+indice+'.value=""');
              eval('siafaForm.txtValCuenta'+indice+'.focus()');
              return true;
           }
        }
     }
  }
   
   
    
function trimEspaciosCurp(){
	var retorno;
	retorno=document.getElementById("comisionista.curp").value.replace(/\s/g, "");
	document.getElementById("comisionista.curp").value=retorno;
}
 
function trimEspaciosRfc(){
	var retorno;
	retorno=document.getElementById("comisionista.comRfc").value.replace(/\s/g, "");
	document.getElementById("comisionista.comRfc").value=retorno;
}



</script>

<html:form method="POST" action="/catalogos/catComisionistas">
		<table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
				<td>
					<table width="100%" border="0" cellspacing="0" cellpadding="0">
						<tr>
							<td class="SubTit"><bean:message key="catcomisionistas.subtitulo" /></td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		

		<table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
				<td class="LabelRed">
					<table width="100%" border="0" cellspacing="0" cellpadding="0">
						<tr>
							<nested:write name="siafaForm" 
													property="mensajeHacienda"  />
						</tr>
					</table>
				</td>
			</tr>
		</table>
		
		
		<table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    		<tr>
      			<td>
        			<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
        				<tr>
        					<td class="datos">
								<bean:message key="catcomisionistas.persona" />
							</td>
							<logic:equal name="siafaForm" property="cargar" value="1">
							<td>
								<nested:select name="siafaForm" property="comisionista.tipoPersona" styleId="comisionista.tipoPersona" 
									style="Width:100px;" styleClass="datosTxtEntrada"
									onchange="jsCatalogoEstatus(this,'comisionista.idTipoComisionista')" disabled="true">
									<html:option key="seleccionar" value=""></html:option>
									<html:optionsCollection property="lstTipoPersona" label="descripcion" value="clave" />
								</nested:select>
								<span class="pestana">*</span>
							</td>
							</logic:equal>
							<logic:notEqual name="siafaForm" property="cargar" value="1">
							<td>
								<nested:select name="siafaForm" property="comisionista.tipoPersona" styleId="comisionista.tipoPersona" 
									style="Width:100px;" styleClass="datosTxtEntrada"
									onchange="jsCatalogoEstatus(this,'comisionista.idTipoComisionista')">
									<html:option key="seleccionar" value=""></html:option>
									<html:optionsCollection property="lstTipoPersona" label="descripcion" value="clave" />
								</nested:select>
								<span class="pestana">*</span>
							</td>
							</logic:notEqual>
							<td class="input-upper-a" align="left" colspan="2">
								<nested:select name="siafaForm" property="comisionista.idTipoComisionista" styleId="comisionista.idTipoComisionista"
									style="width:265px" >
									<html:option key="seleccionar" value=""></html:option>
									<nested:optionsCollection label="descripcion" name="siafaForm" value="clave" property="tipoComisionistaList" />
								</nested:select>
								<span class="pestana">*</span>
							</td>
							<td class="datos" style="width:131px">
								Fecha Nac.(dd/mm/aaaa)
							</td>
							<td >
								<nested:text name="siafaForm" property="fechaNacimiento" styleId="fechaNacimiento"
									size="11" maxlength="10" styleClass="datosTxtEntrada" onblur="jsVerificarFecha( this)"  />
															
							</td>
        				</tr>
        				<tr>
							<td class="datos">
								<bean:message key="catcomisionistas.nombre" />
							</td>
							<logic:equal name="siafaForm" property="cargar" value="1">
							<td>
								<nested:text name="siafaForm" property="comisionista.nombre" styleId="comisionista.nombre" 
									size="25" maxlength="100"
									styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0);" disabled="true"/>
							</td>							
							</logic:equal>
							<logic:notEqual name="siafaForm" property="cargar" value="1">
							<td>
								<nested:text name="siafaForm" property="comisionista.nombre" styleId="comisionista.nombre" 
									size="25" maxlength="100"
									styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0);" />
							</td>
							</logic:notEqual>
							<td class="datos">
								<bean:message key="catcomisionistas.paterno" />
							</td>
							<logic:equal name="siafaForm" property="cargar" value="1">
							<td>
								<nested:text name="siafaForm" property="comisionista.paterno" styleId="comisionista.paterno" 
									size="25" maxlength="40" 
									styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0);" disabled="true"/>
							</td>
							</logic:equal>
							<logic:notEqual name="siafaForm" property="cargar" value="1">
							<td>
								<nested:text name="siafaForm" property="comisionista.paterno" styleId="comisionista.paterno" 
									size="25" maxlength="40" 
									styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0);" />
							</td>							
							</logic:notEqual>
							<td class="datos" >
								<bean:message key="catcomisionistas.materno" />
							</td>
							<logic:equal name="siafaForm" property="cargar" value="1">
							<td >
								<nested:text name="siafaForm" property="comisionista.materno" styleId="comisionista.materno"
									size="25" maxlength="40" 
									styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0);" disabled="true"/>
							</td>
							</logic:equal>
							<logic:notEqual name="siafaForm" property="cargar" value="1">
							<td >
								<nested:text name="siafaForm" property="comisionista.materno" styleId="comisionista.materno"
									size="25" maxlength="40" 
									styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0);" />
							</td>
							</logic:notEqual>
		 			 	</tr>
          			 	<tr>
							<td class="datos">
								<bean:message key="catcomisionistas.rfc" />
							</td>
							
							<td>
								<nested:text name="siafaForm" property="comisionista.comRfc" styleId="comisionista.comRfc"
									size="25" maxlength="13"
									styleClass="datosTxtEntrada" alt="Capture RFC" onkeypress="keyPressStr2(1);" onfocus="jsObtenerRFC()" onblur="trimEspaciosRfc();"/>
									<span class="pestana">*</span>
							</td>
						
							<td class="datos">
								<bean:message key="catproveedores.correo" />
							</td>
							<td>
								<nested:text name="siafaForm" property="comisionista.email" styleId="comisionista.email"
									maxlength="100" size="40"
									onblur="validarEmail(this.value);" styleClass="datosTxtEntrada" />
<!-- 									<span class="pestana">*</span> -->
							</td>
							<td class="datos" >&nbsp;
							</td>
							<td class="datos" >&nbsp;
							</td>
		 				 </tr>
         				 <tr>
							<td class="datos"><bean:message key="catcomisionistas.bancos" /></td>
							<td><nested:select name="siafaForm" property="comisionista.idBanco" styleId="comisionista.idBanco"
									onchange="jsSubmit('consultar','cveBanco')" style="Width:160px;"
									styleClass="datosTxtEntrada">
									<html:option key="seleccionar" value=""></html:option>
									<html:optionsCollection property="lstBancos" label="descripcion" value="clave" />
								</nested:select>
								<span class="pestana">*</span>
							</td>
							
							<td class="datos">Tipo Cuenta</td>
							<td align="left">
								<html:select name="siafaForm" property="comisionista.cveTipoCuenta" styleId="comisionista.cveTipoCuenta" 
									style="Width:160px;" styleClass="datosTxtEntrada">
									<html:option key="seleccionar" value=""></html:option>
									<html:optionsCollection property="lstTipoCuenta" label="descripcion" value="clave" />
								</html:select><span class="pestana">*</span>
							</td>
							
							<td class="datos" colspan="2"><bean:message key="catcomisionistas.numCuenta"/>
<!-- 							</td> -->
<!-- 				            <td  align="left"> -->
				              
				              <html:text property="txtCuenta1" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(1,siafaForm.txtCuenta1.value)"
style="Width:7px;" maxlength="1"/>
<html:text property="txtCuenta2" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(2,siafaForm.txtCuenta2.value)"
style="Width:7px;" maxlength="1"/>
<html:text property="txtCuenta3" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(3,siafaForm.txtCuenta3.value)" 
style="Width:7px;" maxlength="1"/>
<html:text property="txtCuenta4" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(4,siafaForm.txtCuenta4.value)"
style="Width:7px;" maxlength="1" styleId="txtCuenta4"/>
<html:text property="txtCuenta5" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(5,siafaForm.txtCuenta5.value)" 
style="Width:7px;" maxlength="1" styleId="txtCuenta5"/>
<html:text property="txtCuenta6" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(6,siafaForm.txtCuenta6.value)" 
style="Width:7px;" maxlength="1" styleId="txtCuenta6"/>
<html:text property="txtCuenta7" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(7,siafaForm.txtCuenta7.value)" 
style="Width:7px;" maxlength="1" styleId="txtCuenta7"/>
<html:text property="txtCuenta8" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(8,siafaForm.txtCuenta8.value)" 
style="Width:7px;" maxlength="1" styleId="txtCuenta8"/>
<html:text property="txtCuenta9" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(9,siafaForm.txtCuenta9.value)" 
style="Width:7px;" maxlength="1" styleId="txtCuenta9"/>
<html:text property="txtCuenta10" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(10,siafaForm.txtCuenta10.value)" 
style="Width:7px;" maxlength="1" styleId="txtCuenta10"/>
<html:text property="txtCuenta11" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(11,siafaForm.txtCuenta11.value)" 
style="Width:7px;" maxlength="1" styleId="txtCuenta11"/>
<html:text property="txtCuenta12" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(12,siafaForm.txtCuenta12.value)" 
style="Width:7px;" maxlength="1" styleId="txtCuenta12"/>
<html:text property="txtCuenta13" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(13,siafaForm.txtCuenta13.value)" 
style="Width:7px;" maxlength="1" styleId="txtCuenta13"/>
<html:text property="txtCuenta14" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(14,siafaForm.txtCuenta14.value)" 
style="Width:7px;" maxlength="1" styleId="txtCuenta14"/>
<html:text property="txtCuenta15" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(15,siafaForm.txtCuenta15.value)" 
style="Width:7px;" maxlength="1" styleId="txtCuenta15"/>
<html:text property="txtCuenta16" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(16,siafaForm.txtCuenta16.value)" 
style="Width:7px;" maxlength="1" styleId="txtCuenta16"/>
<html:text property="txtCuenta17" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(17,siafaForm.txtCuenta17.value)" 
style="Width:7px;" maxlength="1" styleId="txtCuenta17"/>
<html:text property="txtCuenta18" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(18,siafaForm.txtCuenta18.value)" 
style="Width:7px;" maxlength="1" styleId="txtCuenta18"/>
				              
				              <span class="pestana">*</span>
				            
				             </td>
          				</tr>
          				<tr>
          					<td class="datos">Estatus</td>
          					<td align="left">
          						<nested:select name="siafaForm" property="comisionista.idEstatus" styleId="comisionista.estatus" style="Width:160px;"
									styleClass="datosTxtEntrada">
									<html:option key="seleccionar" value=""></html:option>
									<html:option value="1">ACTIVO</html:option>
									<html:option value="2">INACTIVO</html:option>	
								</nested:select>
								<span class="pestana">*</span>
          					</td>
          					<td class="datos"></td>
          					<td class="datos"></td>
							<td colspan="2" class="datos"><bean:message key="catcomisionistas.numCuenta"/>
<!-- 							</td> -->
<!-- 				            <td colspan="2" align="left"> -->
				              
				              
				              
<html:text property="txtValCuenta1" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(1,siafaForm.txtValCuenta1.value)"
style="Width:7px;" maxlength="1"/>
<html:text property="txtValCuenta2" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(2,siafaForm.txtValCuenta2.value)"
style="Width:7px;" maxlength="1"/>
<html:text property="txtValCuenta3" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(3,siafaForm.txtValCuenta3.value)" 
style="Width:7px;" maxlength="1"/>
<html:text property="txtValCuenta4" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(4,siafaForm.txtValCuenta4.value)"
style="Width:7px;" maxlength="1" styleId="txtValCuenta4"/>
<html:text property="txtValCuenta5" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(5,siafaForm.txtValCuenta5.value)" 
style="Width:7px;" maxlength="1" styleId="txtValCuenta5"/>
<html:text property="txtValCuenta6" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(6,siafaForm.txtValCuenta6.value)" 
style="Width:7px;" maxlength="1" styleId="txtValCuenta6"/>
<html:text property="txtValCuenta7" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(7,siafaForm.txtValCuenta7.value)" 
style="Width:7px;" maxlength="1" styleId="txtValCuenta7"/>
<html:text property="txtValCuenta8" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(8,siafaForm.txtValCuenta8.value)" 
style="Width:7px;" maxlength="1" styleId="txtValCuenta8"/>
<html:text property="txtValCuenta9" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(9,siafaForm.txtValCuenta9.value)" 
style="Width:7px;" maxlength="1" styleId="txtValCuenta9"/>
<html:text property="txtValCuenta10" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(10,siafaForm.txtValCuenta10.value)" 
style="Width:7px;" maxlength="1" styleId="txtValCuenta10"/>
<html:text property="txtValCuenta11" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(11,siafaForm.txtValCuenta11.value)" 
style="Width:7px;" maxlength="1" styleId="txtValCuenta11"/>
<html:text property="txtValCuenta12" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(12,siafaForm.txtValCuenta12.value)" 
style="Width:7px;" maxlength="1" styleId="txtValCuenta12"/>
<html:text property="txtValCuenta13" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(13,siafaForm.txtValCuenta13.value)" 
style="Width:7px;" maxlength="1" styleId="txtValCuenta13"/>
<html:text property="txtValCuenta14" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(14,siafaForm.txtValCuenta14.value)" 
style="Width:7px;" maxlength="1" styleId="txtValCuenta14"/>
<html:text property="txtValCuenta15" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(15,siafaForm.txtValCuenta15.value)" 
style="Width:7px;" maxlength="1" styleId="txtValCuenta15"/>
<html:text property="txtValCuenta16" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(16,siafaForm.txtValCuenta16.value)" 
style="Width:7px;" maxlength="1" styleId="txtValCuenta16"/>
<html:text property="txtValCuenta17" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(17,siafaForm.txtValCuenta17.value)" 
style="Width:7px;" maxlength="1" styleId="txtValCuenta17"/>
<html:text property="txtValCuenta18" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(18,siafaForm.txtValCuenta18.value)" 
style="Width:7px;" maxlength="1" styleId="txtValCuenta18"/>

				               
				              <span class="pestana">*</span>
<!-- 				            </td> -->
<!-- 				            <td class="datos"> -->
				            	<html:checkbox property="agregarCta" styleId="agregarCta" value="S" onclick="jsLimpiarListaCtas()"/>
				            	Agregar cuenta
				            </td>
				            
				            																
          				</tr>
          				
          				<tr>
	          				<td class="datos">
									Curp:
							</td>
	          				<td>
	         				        <nested:text name="siafaForm" property="comisionista.curp" styleId="comisionista.curp"
									size="25" maxlength="18"
									styleClass="datosTxtEntrada" onkeypress="keyPressStr2(1);" onblur="trimEspaciosCurp(this);" />
	          				
	          				</td>
	          				<td class="datos">&nbsp;</td>
							<td class="datos">&nbsp;</td>          				
          				<td class="datos" colspan="2">
							<table width="80%" align="center" border="0" cellspacing="0" cellpadding="0">
					          
					          	<logic:iterate id="row" name="siafaForm" 
	 								property="lstCuentasComisionista" 
	 								type="finanmadrid.persistencia.pojo.FmatfTCtasComisionista"
	 								indexId="inx"> 
	 						 <tr>
	 								<td align="center">
						       			Cuenta: ${row.id.numCuenta}
						       		</td> 
	 								<td align="center">
						       			Actualizar cuenta:
						       			<html:radio property="radSelecCta" styleId="radSelecCta" value='${row.id.numCuenta}' 
						       			onclick="jsSeleccionarCta(this.value, 
						       			'${row.idBco}',
						       			'${row.cveTipoCuenta}');" />					 
						       		</td> 

		 					</tr>	
		 						 </logic:iterate>    
					        </table>			
						</td>
          				</tr>
          				
          				</table>
        			</td>
         		</tr>
          		<tr>
          			<td>
          				<logic:equal name="siafaForm" property="cargar" value="1">
          				<table width="100%">
          				<tr>
								<td class="SubTit" colspan="8">
									<bean:message key="domicilio.titulo.actual" />
								</td>
							</tr>
							<tr>
								<td width="10%">
									&nbsp;
								</td>
								<td class="datos" align="left" width="25%" valign="bottom">
									<strong><bean:message key="domicilio.calle.tipo" />
									</strong>
								</td>
								<td class="datos" align="left" width="7%" valign="bottom">
									<strong><bean:message key="domicilio.calle.nombre" />
									</strong>
								</td>
								<td width="35%" align="center" colspan="2">									
								</td>
							</tr>
							<tr>
								<td class="datos">
									<bean:message key="Actualiza.calle" />
								</td>
								<td>
									<nested:select name="siafaForm" property="domicilio.cveTipoCalle"
										styleId="domicilio.cveTipoCalle" title="Opci&oacute;n de Calle">
										<html:option value="" key="seleccionar" disabled="true"/>
										<html:optionsCollection name="siafaForm" property="listaCalles" label="descripcion" value="clave" />
									</nested:select>
									<br>
								</td>
								<td valign="middle" colspan="2" align="left">
									<nested:text name="siafaForm" property="domicilio.calle" styleId="domicilio.calle" size="28" maxlength="60"
										onkeypress="keyPressStr2(1);" disabled="true"/>
								</td>
							</tr>
							<tr>
								<td class="datos">
									<bean:message key="domicilio.noExt" />
								</td>
								<td>
									<nested:text name="siafaForm" property="domicilio.numeroExt" styleId="domicilio.numeroExt" 
										maxlength="30" size="15"
										onkeypress="keyPressStr2(1);" disabled="true"/>
								</td>
								<td class="datos">
									<bean:message key="domicilio.noInt" />
								</td>
								<td>
									<nested:text name="siafaForm" property="domicilio.numeroInt"
										styleId="domicilio.numeroInt" size="15" maxlength="30"
										onkeypress="keyPressStr2(1);" disabled="true"/>
								</td>
							</tr>
							<tr>
								<td class="datos">
									<bean:message key="domicilio.cp" />
								</td>
								<td>
									<nested:text name="siafaForm" property="domicilio.cp" styleId="domicilio.cp" 
										size="6" maxlength="5" disabled="true"
										onkeypress="return KeyPressNum(0,0,this)" onchange="jsLimpiarCampos(this);"
										onblur="if (jsVerficaCeros(this)){ jsValidarCP(this,document.getElementById('domicilio.cveEstado'), document.getElementById('domicilio.cveCiudad'), document.getElementById('domicilio.cveColonia')); }" />
								</td>
								<td class="datos">
									<bean:message key="domicilio.estado" />
								</td>
								<td>
									<nested:select name="siafaForm" property="domicilio.cveEstado" styleId="domicilio.cveEstado" style="Width:165px;" disabled="true">
										<html:optionsCollection property="listEdo" label="descripcion" value="clave" />
									</nested:select>
								</td>
							</tr>
							<tr>
								<td class="datos">
									<bean:message key="domicilio.ciudad" />
								</td>
								<td>
									<html:select name="siafaForm" property="domicilio.cveCiudad" styleId="domicilio.cveCiudad" 
										style="Width:200px;" disabled="true">
										<html:optionsCollection property="listCd" label="descripcion" value="valor" />
									</html:select>
								</td>
								<td class="datos">
									<bean:message key="domicilio.colonia" />
								</td>
								<td>
									<html:select name="siafaForm" property="domicilio.cveColonia" styleId="domicilio.cveColonia" 
										style="Width:220px;" disabled="true">
										<html:optionsCollection property="listCol" label="descripcion" value="clave" />
									</html:select>
								</td>
							</tr>
        			</table>
        			</logic:equal>
        			<logic:notEqual name="siafaForm" property="cargar" value="1">
       				<table width="100%">
          				<tr>
								<td class="SubTit" colspan="8">
									<bean:message key="domicilio.titulo.actual" />
								</td>
							</tr>
							<tr>
								<td width="10%">
									&nbsp;
								</td>
								<td class="datos" align="left" width="25%" valign="bottom">
									<strong><bean:message key="domicilio.calle.tipo" />
									</strong>
								</td>
								<td class="datos" align="left" width="7%" valign="bottom">
									<strong><bean:message key="domicilio.calle.nombre" />
									</strong>
								</td>
								<td width="35%" align="center" colspan="2">									
								</td>
							</tr>
							<tr>
								<td class="datos">
									<bean:message key="Actualiza.calle" />
								</td>
								<td>
									<nested:select name="siafaForm" property="domicilio.cveTipoCalle"
										styleId="domicilio.cveTipoCalle" title="Opci&oacute;n de Calle">
										<html:option value="" key="seleccionar" />
										<html:optionsCollection name="siafaForm" property="listaCalles" label="descripcion" value="clave" />
									</nested:select>
									<br>
								</td>
								<td valign="middle" colspan="2" align="left">
									<nested:text name="siafaForm" property="domicilio.calle" styleId="domicilio.calle" size="28" maxlength="60"
										onkeypress="keyPressStr2(1);" />
								</td>
							</tr>
							<tr>
								<td class="datos">
									<bean:message key="domicilio.noExt" />
								</td>
								<td>
									<nested:text name="siafaForm" property="domicilio.numeroExt" styleId="domicilio.numeroExt" 
										maxlength="30" size="15"
										onkeypress="keyPressStr2(1);" />
								</td>
								<td class="datos">
									<bean:message key="domicilio.noInt" />
								</td>
								<td>
									<nested:text name="siafaForm" property="domicilio.numeroInt"
										styleId="domicilio.numeroInt" size="15" maxlength="30"
										onkeypress="keyPressStr2(1);" />
								</td>
							</tr>
							<tr>
								<td class="datos">
									<bean:message key="domicilio.cp" />
								</td>
								<td>
									<nested:text name="siafaForm" property="domicilio.cp" styleId="domicilio.cp" 
										size="6" maxlength="5"
										onkeypress="return KeyPressNum(0,0,this)" onchange="jsLimpiarCampos(this);"
										onblur="if (jsVerficaCeros(this)){ jsValidarCP(this,document.getElementById('domicilio.cveEstado'), document.getElementById('domicilio.cveCiudad'), document.getElementById('domicilio.cveColonia')); }" />
								</td>
								<td class="datos">
									<bean:message key="domicilio.estado" />
								</td>
								<td>
									<nested:select name="siafaForm" property="domicilio.cveEstado" styleId="domicilio.cveEstado" style="Width:165px;">
										<html:optionsCollection property="listEdo" label="descripcion" value="clave" />
									</nested:select>
								</td>
							</tr>
							<tr>
								<td class="datos">
									<bean:message key="domicilio.ciudad" />
								</td>
								<td>
									<html:select name="siafaForm" property="domicilio.cveCiudad" styleId="domicilio.cveCiudad" 
										style="Width:200px;">
										<html:optionsCollection property="listCd" label="descripcion" value="valor" />
									</html:select>
								</td>
								<td class="datos">
									<bean:message key="domicilio.colonia" />
								</td>
								<td>
									<html:select name="siafaForm" property="domicilio.cveColonia" styleId="domicilio.cveColonia" 
										style="Width:220px;">
										<html:optionsCollection property="listCol" label="descripcion" value="clave" />
									</html:select>
								</td>
							</tr>
        			</table>
        			</logic:notEqual>
        			</td>
         		</tr>
          		<tr>
          			<td>
         			<table width="100%" border="0" cellpadding="0" cellspacing="0">
						<tr>
							<td colspan="6" class="SubTit"><bean:message
									key="telefonos.titulo" />
							</td>
						</tr>
					</table>
					<logic:equal name="siafaForm" property="cargar" value="1">
					<table width="100%" border="0" cellpadding="0" cellspacing="0">
						<tr>
							<td colspan="6">
								<table width="50%" align="center">
									<tr>
										<td width="20%" align="center" class="datosTxtEntrada"><bean:message key="telefonos.tipo" /></td>
										<td width="10%" align="center" class="etiqueta">&nbsp;</td>
										<td width="20%" align="center" class="datosTxtEntrada"><bean:message key="telefonos.lada" /></td>
										<td width="10%" align="center" class="etiqueta">&nbsp;</td>
										<td width="20%" align="center" class="datosTxtEntrada"><bean:message key="telefonos.numero" /></td>
										<td width="10%" align="center" class="etiqueta">&nbsp;</td>
										<td width="20%" align="center" class="datosTxtEntrada"><bean:message key="telefonos.extencion" /></td>
									</tr>
									<tr>
										<td><nested:select name="siafaForm" property="telefono.cveTipoTelefono" styleId="telefono.cveTipoTelefono"
												style="Width:90px;" styleClass="datosTxtEntrada">
												<html:option value="" key="seleccionar" disabled="true"/>
												<html:optionsCollection property="lstTipoTel" label="descripcion" value="clave" />
											</nested:select></td>
										<td>-</td>
										<td><nested:text name="siafaForm" property="telefono.lada" styleId="telefono.lada" 
												size="5" title="Lada" maxlength="3"
												styleClass="datosTxtEntrada"
												onkeypress="KeyPressNum(0,0,this);"
												onblur="jsVerficaCeros(this);" disabled="true"/>
										</td>
										<td>-</td>
										<td><nested:text name="siafaForm" property="telefono.telefono" styleId="telefono.telefono" 
												size="10" title="Telefono"
												maxlength="8" styleClass="datosTxtEntrada"
												onkeypress="KeyPressNum(0,0,this);"
												onblur="jsVerficaCeros(this)" disabled="true"/>
										</td>
										<td>-</td>
										<td><nested:text name="siafaForm" property="telefono.extension" styleId="telefono.extension" 
												size="10" title="Extension"
												maxlength="8" styleClass="datosTxtEntrada"
												onkeypress="KeyPressNum(0,0,this);"
												onblur="jsVerficaCeros(this)" disabled="true"/></td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
					</logic:equal>
					<logic:notEqual name="siafaForm" property="cargar" value="1">
					<table width="100%" border="0" cellpadding="0" cellspacing="0">
						<tr>
							<td colspan="6">
								<table width="50%" align="center">
									<tr>
										<td width="20%" align="center" class="datosTxtEntrada"><bean:message key="telefonos.tipo" /></td>
										<td width="10%" align="center" class="etiqueta">&nbsp;</td>
										<td width="20%" align="center" class="datosTxtEntrada"><bean:message key="telefonos.lada" /></td>
										<td width="10%" align="center" class="etiqueta">&nbsp;</td>
										<td width="20%" align="center" class="datosTxtEntrada"><bean:message key="telefonos.numero" /></td>
										<td width="10%" align="center" class="etiqueta">&nbsp;</td>
										<td width="20%" align="center" class="datosTxtEntrada"><bean:message key="telefonos.extencion" /></td>
									</tr>
									<tr>
										<td><nested:select name="siafaForm" property="telefono.cveTipoTelefono" styleId="telefono.cveTipoTelefono"
												style="Width:90px;" styleClass="datosTxtEntrada">
												<html:option value="" key="seleccionar" />
												<html:optionsCollection property="lstTipoTel" label="descripcion" value="clave" />
											</nested:select></td>
										<td>-</td>
										<td><nested:text name="siafaForm" property="telefono.lada" styleId="telefono.lada" 
												size="5" title="Lada" maxlength="3"
												styleClass="datosTxtEntrada"
												onkeypress="KeyPressNum(0,0,this);"
												onblur="jsVerficaCeros(this);" />
										</td>
										<td>-</td>
										<td><nested:text name="siafaForm" property="telefono.telefono" styleId="telefono.telefono" 
												size="10" title="Telefono"
												maxlength="8" styleClass="datosTxtEntrada"
												onkeypress="KeyPressNum(0,0,this);"
												onblur="jsVerficaCeros(this)" />
										</td>
										<td>-</td>
										<td><nested:text name="siafaForm" property="telefono.extension" styleId="telefono.extension" 
												size="10" title="Extension"
												maxlength="8" styleClass="datosTxtEntrada"
												onkeypress="KeyPressNum(0,0,this);"
												onblur="jsVerficaCeros(this)" /></td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
					</logic:notEqual>
				</td>      
    </tr>
  </table>
  <table width="95%" border="0" cellpadding="0" cellspacing="0" align="center">
    <tr>
      <td>
        <table width="100%" align="center">
          <tr>
            <td colspan="3" class="pestana"><bean:write name="siafaForm" property="msg"/></td>
          </tr>
          <tr>
            <td height="50" align="center">
              <a href="#" type="button" class="boton" id="btnModificar" 
		    	onclick="jsValidaCampos('2')" >
				Modificar
		 	  </a>
              <a href="#" type="button" class="boton" id="btnRegistrar" 
		    	onclick="jsValidaCampos('1')" >
				Registrar
		 	  </a>
		 	  <a href="#" type="button" class="boton" id="btnLimpiar" 
		    	onclick="jsSubmit('limpiar','limpiar')" >
				Limpiar
		 	  </a>
		 	  <a href="#" type="button" class="boton" id="btnConsultar" 
		    	onclick="jsSubmit('consultar','lista')" >
				Consultar
		 	  </a>
		 	  <a href="#" type="button" class="boton" id="btnGenerarRep" 
		    	onclick="jsSubmit('consultar','reporte')" >
				Reporte
		 	  </a>
            </td>
          </tr>
        </table>
      </td>      
    </tr>
    <tr>
      <td>
        
        <table width="100%" align="center" border="1" cellspacing="0" cellpadding="0">
          <tr>  
            <td align="center">
              <display:table name="lstDatosComisionistaResul" pagesize="10" id="row" class="EstiloFM" style="datosConFondo" requestURI="catComisionistas.do" style="Width:500px; text-align: center;">
	    		
	    		<display:column title="Comisionista"  style="Width:250px; text-align: left;">
	    			<a href="javaScript:jsCargar('cargar','${row.idComisionista}')">${row.nombre} ${row.paterno} ${row.materno} </a>
	    		</display:column>
				<display:column title="R.F.C."  style="Width:120px; text-align: center;" >		
					<a href="javaScript:jsCargar('cargar','${row.idComisionista}')">${row.comRfc}</a>
				</display:column>
				<display:column title="Tipo de Cuenta"  style="Width:140px; text-align: center;" >
					<a href="javaScript:jsCargar('cargar','${row.idComisionista}')">${row.catTiposCuenta.descripcion}</a>
				</display:column>
				<display:column title="Numero de Cuenta"  style="Width:120px; text-align: center;" >
					<a href="javaScript:jsCargar('cargar','${row.idComisionista}')">${row.numCuenta}</a>
				</display:column>
				<display:column title="Banco"  style="Width:120px; text-align: center;" >
					<a href="javaScript:jsCargar('cargar','${row.idComisionista}')">${row.catBancos.descripcion}</a>
				</display:column>
				<display:column title="Tipo Persona"  style="Width:120px; text-align: center;" >
					<a href="javaScript:jsCargar('cargar','${row.idComisionista}')">${row.catPersonas.descripcion}</a>
				</display:column>
				<display:column title="Correo Electrónico"  style="Width:180px; text-align: left;" >
					<a href="javaScript:jsCargar('cargar','${row.idComisionista}')">${row.email}</a>
				</display:column>
				<display:column title="Activo"  style="Width:80px; text-align: center;" >
					<a href="javaScript:jsCargar('cargar','${row.idComisionista}')">${row.fmatfTEstatusComisionista.descripcion}</a>
				</display:column>
	  		  </display:table>
            </td> 
          </tr>
        </table>	
      </td> 
    </tr>    
  </table>  
  <html:hidden name="siafaForm" property="op" styleId="op"/> 
  <html:hidden name="siafaForm" property="subOp" styleId="subOp"/>
  <html:hidden name="siafaForm" property="hdmodif" styleId="hdmodif"/>  
  <nested:hidden name="siafaForm" property="comisionista.idComisionista" styleId="comisionista.idComisionista"/>
  <nested:hidden name="siafaForm" property="comisionista.numCuenta" styleId="comisionista.numCuenta"/>
  <nested:hidden name="siafaForm" property="domicilio.idDomicilio" styleId="domicilio.idDomicilio"/>
  <nested:hidden name="siafaForm" property="telefono.idTelefono" styleId="telefono.idTelefono"/>
  <nested:hidden name="siafaForm" property="cargar" styleId="cargar"/>
  <nested:hidden name="siafaForm" property="codigoCuentaValidador" styleId="codigoCuentaValidador"/>
  <html:hidden name="siafaForm" property="tiposComisionistaFisica" styleId="tiposComisionistaFisica"/>  
  <html:hidden name="siafaForm" property="tiposComisionistaMoral" styleId="tiposComisionistaMoral"/>  
  <html:hidden name="siafaForm" property="ctaSeleccionada" styleId="ctaSeleccionada"/>  
</html:form>
