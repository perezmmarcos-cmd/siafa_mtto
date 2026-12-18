<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested" %>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<html:html>
	<head>
		<title>:: FINANMADRID :: Apertura</title>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
	  	<script language="javascript"
		src="<%=request.getContextPath()%>/scripts/util.js"></script>
			<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
	<link rel="stylesheet" type="text/css"
		href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" />
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
	<link rel="stylesheet" type="text/css"
		href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
	<link rel="stylesheet" type="text/css"
		href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />
		<script type="text/javascript"
		src="<%=request.getContextPath()%>/media/scripts/catalogos/ventanasApertura.js"></script>
<script src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'></script>

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script language="javascript">		

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsCurpValida(){
	var curp = document.getElementById('txtCurp').value;
	if(curp.length != 18){
		alert("El curp se conforma de 18 caracteres!!");
		document.getElementById('txtCurp').value = "";
	}
}		
		
function  validarPunto() {
	var cadena; 
	cadena = frmDatosGrales.txtNombre.value;
	var uno=cadena.substring(0,1);
	var dos=cadena.substring(0,2);
	var tres=cadena.substring(0,3);
	var cuatro=cadena.substring(0,4);
	var cinco=cadena.substring(0,5);
	var seis=cadena.substring(0,6);
	var siete=cadena.substring(0,7);
	var ocho=cadena.substring(0,8);
	var nueve=cadena.substring(0,9);
	var diez=cadena.substring(0,10);
	
	if(diez==".........."){
	cadena=cadena.substring(10,cadena.length)
	frmDatosGrales.txtNombre.value=cadena;
	}
	else if(nueve=="........."){
	cadena=cadena.substring(9,cadena.length)
	frmDatosGrales.txtNombre.value=cadena;
	}
	else if(ocho=="........"){
	cadena=cadena.substring(8,cadena.length)
	frmDatosGrales.txtNombre.value=cadena;
	}
	else if(siete=="......."){
	cadena=cadena.substring(7,cadena.length)
	frmDatosGrales.txtNombre.value=cadena;
	}
	else if(seis=="......"){
	cadena=cadena.substring(6,cadena.length)
	frmDatosGrales.txtNombre.value=cadena;
	}
	else if(cinco=="....."){
	cadena=cadena.substring(5,cadena.length)
	frmDatosGrales.txtNombre.value=cadena;
	}
	else if(cuatro=="...."){
	cadena=cadena.substring(4,cadena.length)
	frmDatosGrales.txtNombre.value=cadena;
	}
	else if(tres=="..."){
	cadena=cadena.substring(3,cadena.length)
	frmDatosGrales.txtNombre.value=cadena;
	}
	else if(dos==".."){
	cadena=cadena.substring(2,cadena.length)
	frmDatosGrales.txtNombre.value=cadena;
	}else if(uno=="."){
	cadena=cadena.substring(1,cadena.length)
	frmDatosGrales.txtNombre.value=cadena;
	}
	else{}
	quitarArticulos();
}// fin de metodo
	
function quitarArticulos() {
		var cade2;
		var cade=frmDatosGrales.txtNombre.value; 
		cade=cade.substring(0,3);
		if(cade=="CP."){
		alert("No puedes ingresar este articulo:"+cade)
		cade2=frmDatosGrales.txtNombre.value.substring(4,frmDatosGrales.txtNombre.value.size);  
		frmDatosGrales.txtNombre.value=cade2;
		}
		var cadenaArticulo2;
		var cadenaArticulo=frmDatosGrales.txtNombre.value; 
		cadenaArticulo=cadenaArticulo.substring(0,4);
		if(cadenaArticulo =="ING.")
		{
		alert("No puedes ingresar este articulo:"+cadenaArticulo)
		cadenaArticulo2=frmDatosGrales.txtNombre.value.substring(5,frmDatosGrales.txtNombre.value.size); 
		frmDatosGrales.txtNombre.value=cadenaArticulo2;
		}if(cadenaArticulo == "DOC.")
		{
		alert("No puedes ingresar este articulo:"+cadenaArticulo)
		cadenaArticulo2=frmDatosGrales.txtNombre.value.substring(5,frmDatosGrales.txtNombre.value.size); 
		frmDatosGrales.txtNombre.value=cadenaArticulo2;
		}if(cadenaArticulo == "ARQ.")
		{
		alert("No puedes ingresar este articulo:"+cadenaArticulo)
		cadenaArticulo2=frmDatosGrales.txtNombre.value.substring(5,frmDatosGrales.txtNombre.value.size); 
		frmDatosGrales.txtNombre.value=cadenaArticulo2;
		}if(cadenaArticulo == "LIC.")
		{
		alert("No puedes ingresar este articulo:"+cadenaArticulo)
		cadenaArticulo2=frmDatosGrales.txtNombre.value.substring(5,frmDatosGrales.txtNombre.value.size);  
		frmDatosGrales.txtNombre.value=cadenaArticulo2;
		}
}

		
function dobleEspacio(){
var retorno;
	retorno=frmDatosGrales.txtNombre.value.replace(/[" "]+/g, " "); 
	frmDatosGrales.txtNombre.value=retorno;
}
function trimEspaciosN(){
	var retorno;
	retorno=frmDatosGrales.txtNombre.value.replace(/^\s+/g,"");
	retorno=retorno.replace(/\s+$/g,"");
	frmDatosGrales.txtNombre.value=retorno;
}

function trimEspaciosP(){
	var retorno;
	retorno=frmDatosGrales.txtPaterno.value.replace(/^\s+/g,"");
	retorno=retorno.replace(/\s+$/g,"");
	frmDatosGrales.txtPaterno.value=retorno;
}

function trimEspaciosM(){
	var retorno;
	retorno=frmDatosGrales.txtMaterno.value.replace(/^\s+/g,"");
	retorno=retorno.replace(/\s+$/g,"");
	frmDatosGrales.txtMaterno.value=retorno;
}



var windFact;
function  showVentana(){
		if(windFact){
			windFact.show();
		}
		if(!windFact){
   			document.getElementById('tbDomAnt').style.display="block"
			windFact=generateWin('direccionAnte','panel',800,410);
			windFact.show();
		}			
       }
		
function btnAntEmpleo(){
	if (frmDatosGrales.txtAniosResidencia.value != ""){
	    var anios = frmDatosGrales.txtAniosResidencia.value;
	    if(parseInt(anios) <= 1){
	          document.getElementById('btnDireccionAnterior').style.display="block";
		}
	}
}	
function enableCombos(ban){
	Habilitacombo(frmDatosGrales.cboNacionalidad, ban);
	Habilitacombo(frmDatosGrales.cboEstado, ban);
	Habilitacombo(frmDatosGrales.cboCiudad, ban);
	Habilitacombo(frmDatosGrales.cboEstadoAnt, ban);
	Habilitacombo(frmDatosGrales.cboCiudadAnt, ban);
	btnAntEmpleo();
}
			
function jsGuardar(empleoAnterior){
	 if(empleoAnterior==false){					
	  	enableCombos(true);
				
	  	//Valida el combo de Prescriptor
	    if (frmDatosGrales.txtDatos.value ==""){
	      alert("Debe Seleccionar el Prescriptor");
	      frmDatosGrales.cboNivel1.focus();
	      enableCombos(false);
	      return;
	    }
	  	//Valida requeridos de datos generales
		if (!jsValidarRequeridos("txtNombre,txtFechaNacimiento,txtCliRfc,cboLugNacimiento,cboSexo,cboEdoCivil,cboEstudios,txtDependientes,cboTipoCasa,txtAniosResidencia,"+
		"cboCalle,txtCalle,txtNoExt,txtCP,cboColonia,txtLada1,txtTelefono1,txtCurp", frmDatosGrales)) {
			enableCombos(false);
			return;
	  	}
	  	
  		//Valida valor requerido de Cargo Publico
		if (frmDatosGrales.cboVcargoPublico.value == 'S' && !jsValidarRequeridos("txtCargoPublico",frmDatosGrales)) {
			enableCombos(false);
		 	return;
		}
		
		//Valida requeridos de Domicilio Anterior
		var anios = frmDatosGrales.txtAniosResidencia.value * 1;
	    if(anios <= 1 && document.getElementById('tbDomAnt').style.display == 'block') {
	      if(!jsValidarRequeridosDes("cboCalleAnt,txtCalleAnt,txtNoExtAnt,txtCPAnt,cboColoniaAnt","Domicilio anterior(calle) ,Domicilio anterior(calle),Domicilio anterior(No. Ext),Domicilio anterior(CP),Domicilio anterior(Colonia)", frmDatosGrales)) {			        
	        enableCombos(false);
	        return;
	      }
	      
	    }
		    
	    //verifica Otro Telefono
	    if(((frmDatosGrales.cboTipoTel2.value!="" && frmDatosGrales.txtLada2.value.length>0 && frmDatosGrales.txtTelefono2.value.length>0)
	   		|| (frmDatosGrales.cboTipoTel2.value=="" && frmDatosGrales.txtLada2.value.length==0 && frmDatosGrales.txtTelefono2.value.length==0)) == false)
	    {
	      alert("Debe Ingresar Todos los Datos de Teléfono");
	      enableCombos(false);
	      return;
	    }
	    
	    //verifica Fax
	    if(((frmDatosGrales.txtLadaFax.value.length>0&&frmDatosGrales.txtTelefonoFax.value.length>0)||
	        (frmDatosGrales.txtLadaFax.value.length==0&&frmDatosGrales.txtTelefonoFax.value.length==0))==false)
	    {
	      alert("Debe Ingresar Todos los Datos del Fax");
	      enableCombos(false);
	      return;
	    }
		  
	    //Valida RFC
	    apertura.existeEnLaMismaOperacion(frmDatosGrales.idProsOper.value, frmDatosGrales.idPersona.value, 'FISICA', frmDatosGrales.txtCliRfc.value,
    		function(data){
    			if (data){    				
    				alert('Imposible continuar con la operacion, el RFC ya ha sido registrado para esta operación');
    				enableCombos(false);
		    	} else {
		    		apertura.existeEnOtraOperacion(frmDatosGrales.idProsOper.value, 'FISICA', frmDatosGrales.txtCliRfc.value,
			    		function(data){
			    			if (data){
								if (!confirm('El RFC está asociado a otra(s) operacion(es), ¿Desea continuar?')){
					   				frmDatosGrales.txtPaterno.focus();
					   				enableCombos(false);
					   				return;
					   			}
					    	}
					    	frmDatosGrales.op.value	= 'Guardar';
					  
					    	mostrarMascara();
					    	
							frmDatosGrales.submit();
			    		}
			    	);
		    	} 
    		}
    	);
	}else{
				if(jsValidarRequeridosDes("cboCalleAnt,txtCalleAnt,txtNoExtAnt,txtCPAnt,cboColoniaAnt,txtCurp","Domicilio anterior(calle) ,Domicilio anterior(calle),Domicilio anterior(No. Ext),Domicilio anterior(CP),Domicilio anterior(Colonia),CURP",frmDatosGrales)){
				windFact.hide();
				return; 
			}
		}
}

	
function jsSubmit(opt) {
    enableCombos(true);
    frmDatosGrales.op.value=opt;
 
    mostrarMascara();
    frmDatosGrales.submit();
}
	
function winDomicilio(){	
	if(!windFact){
   		document.getElementById('tbDomAnt').style.display="block"
	windFact=generateWin('direccionAnte',"panel",800,410);
	}	
}
	
			function jsValidaAnioResidencia(anios, bMsg){
			  if (frmDatosGrales.txtFechaNacimiento.value != ""){
			    if (frmDatosGrales.txtAniosResidencia.value != ""){
			      anios = Number(anios.value);
			      var resid = anios;
			      var edad = getEdad(frmDatosGrales.txtFechaNacimiento.value, frmDatosGrales.nowDate.value);
			      if (resid <= edad){
			        var anios = frmDatosGrales.txtAniosResidencia.value;
			         if(anios <= 1){
		          winDomicilio();
		          windFact.show();
		          document.getElementById('btnDireccionAnterior').style.display="block"
		        }
		        else{
		        
		       		document.getElementById('btnDireccionAnterior').style.display="none";
		        }
			      }
			      else{
			        frmDatosGrales.txtAniosResidencia.value = "";
			        frmDatosGrales.txtAniosResidencia.focus();
			        if(bMsg == true)
			        	alert('Verificar Años de Residencia');
			      }
			    }
			    else{
			      document.getElementById('tbDomAnt').style.display='none';
			      document.getElementById('btnDireccionAnterior').style.display="none"
			   	}
			  }
			  else{
			    frmDatosGrales.txtAniosResidencia.value = "";
			    if(bMsg == true)
			    	alert('Debe Capturar Antes Fecha de Nacimiento');
			  }
			}
	
			function jsValidaLongitudTel(aux){
			  var digitos = 0;
			  var lada;
			  var telefono;
			
			  if(aux == 1 ){
			     lada =  frmDatosGrales.txtLada1.value;
			     telefono =  frmDatosGrales.txtTelefono1.value;
			  }
			  if(aux == 2 ){
			     lada =  frmDatosGrales.txtLada2.value;
			     telefono =  frmDatosGrales.txtTelefono2.value;
			  }
			  if(aux == 3 ){
			     lada =  frmDatosGrales.txtLadaFax.value;
			     telefono =  frmDatosGrales.txtTelefonoFax.value;
			  }
			
			  lada = new String (lada);
			  lada = trim(lada);
			
			  telefono = new String (telefono);
			  telefono = trim(telefono);
			  if (lada.length>0 || telefono.length>0){
			    digitos = Number(lada.length) + Number(telefono.length);
			    if(digitos < 10 || digitos > 10){
			      alert("Verifique: Lada y Telefono - Longitud Incorrecta");
			        if(aux == 1 ){
			     	  frmDatosGrales.txtLada1.value = "";
			     	  frmDatosGrales.txtTelefono1.value = "";
			          frmDatosGrales.txtLada1.focus();
			        }
			        if(aux == 2 ){
			         frmDatosGrales.txtLada2.value = "";
			         frmDatosGrales.txtTelefono2.value = "";
			         frmDatosGrales.txtLada2.focus();
			        }
			        if(aux == 3 ){
			         frmDatosGrales.txtLadaFax.value = "";
			         frmDatosGrales.txtTelefonoFax.value = "";
			         frmDatosGrales.txtLadaFax.focus();
			        }
			        return false;
			    }
			    return true;
			  }
			  return false;
			}
	
			
			function jsFechaNacimiento() {
				MuestraCalendario(frmDatosGrales.txtFechaNacimiento,'<%=request.getContextPath()%>/general/','false');			
				
				if (jsValidarMayoriaDeEdad(frmDatosGrales.txtFechaNacimiento.value, frmDatosGrales.nowDate.value )) {
					calcularRFC(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtFechaNacimiento.value, 'txtCliRfc');
				} else {
					frmDatosGrales.txtFechaNacimiento.value = "";
					alert("Solicitante menor de edad.");
				}
				frmDatosGrales.txtFechaNacimiento.focus();
			}
			
			window.name="datosGenerales";
		</script>
	
		<STYLE type="text/css">
		  A:link {COLOR: red; TEXT-DECORATION: none}
		  A:visited {COLOR: red; TEXT-DECORATION: none}
		  A:active {TEXT-DECORATION: none}
		  A:hover {COLOR: blue; TEXT-DECORATION: underline}
		.Estilo3 {color: #FF0000}
		</STYLE>
	</head>
<body leftmargin="0" marginwidth="" class="GridItem" onLoad="iniciaMascara();enableCombos(false);" onKeyDown="javascript:jsVerificarF5()">
<botonTag:maskDiv/>
	<div id="divBody">
<html:errors/>
<html:form method="POST" action="/DatosGenerales">
  <table align="center" width="95%">
    <tr class="pestana" align="center">
      <td>
        <table width="100%">
          <tr>
            <td colspan="4" align="center" class="TitPrinc">
            	Apertura de Cr&eacute;ditos
            </td>
          </tr>
        </table>
      </td>
      </tr>      
      <tr>
        <td>
          <table width="95%"  border="0" align="center" cellpadding="0" cellspacing="0">
            <tr><td><%@include file="../menu.jsp"%></td></tr>
          </table>
        </td>
      </tr>
	  <tr>
	    <td width="100%">
	      <table width="95%" border="0" align="center">
		    <tr>
              <td>
                <table width="95%"  border="0" align="center" cellpadding="0" cellspacing="0">
                  <tr>
                    <td colspan="3">
                      <table>
                      	<tr>
                        	<td colspan="10" class="SubTit">Datos&nbsp;del&nbsp;Prescriptor</td>                                                
                		</tr>                        
                		<tr>
                        	<td colspan="10" height="4"></td>                                                
                		</tr>
                        <tr>
                          <td class="datos">Oficina</td>
                          <td>
                            <html:select property="cboNivel1" styleId="cboNivel1" title="Oficina" onchange="jsNiveles(this, 'cboNivel2','txtDatos');" style="Width:165px;">
                             	<html:option value="" key="seleccionar"/>
                              <html:optionsCollection property="lstNivel1"  label="nombre" value="valor"/>
                            </html:select>
                          </td>
                          <td class="datos">Asesor</td>
                          <td>
                            <html:select property="cboNivel2" styleId="cboNivel2" title="Asesor"
                             onchange="jsNiveles(this, 'cboNivel3','txtDatos');" style="Width:165px;">
                              <html:optionsCollection property="lstNivel2" label="nombre" value="valor"/>
                            </html:select>
                          </td>
                          <td class="datos">Prescriptor</td>
                          <td>
                            <html:select property="cboNivel3" title="Prescriptor" styleId="cboNivel3"
                             onchange="jsNiveles(this, 'cboNivel4','txtDatos');" style="Width:165px;">
                              <html:optionsCollection property="lstNivel3" label="nombre" value="valor"/>
                            </html:select>
                          </td>
                          <td class="datos">Agente</td>
                          <td>
                            <html:select property="cboNivel4" title="Agente" styleId="cboNivel4"
                             onchange="jsNiveles(this, '','txtDatos');" style="Width:165px;">
                              <html:optionsCollection property="lstNivel4" label="nombre" value="valor"/>
                            </html:select>
                          </td>
                          <td class="datos">Tramitador</td>
                          <td>
                            <html:select property="cboNivel5" title="Tramitador" onchange="" styleId="cboNivel5"
                             style="Width:165px;">
                              <html:optionsCollection property="lstNivel5" label="nombre" value="valor"/>
                            </html:select>
                          </td>
                        </tr>
                        <tr>
                         <td class="datos">Datos</td>
                          <td colspan="9">
                            <html:text property="txtDatos" title="Prescriptor" readonly="true" size="60"/>
                          </td>
                        </tr>
                      </table>
                    </td>
                  </tr>
                  <tr>
                    <td height="4"></td>
                  </tr>
                  <tr>
                    <td colspan="3" class="SubTit">Datos del Cliente</td>
                  </tr>
                  <tr>
                    <td height="8"></td>
                  </tr>
                  <tr>
                    <td colspan="3">
                      <table width="1132"  border="0" cellspacing="0" cellpadding="0" height="410">
									<tr>
										<!-- Modificación para bloquear los datos  -->
										<!-- @author gerflore -->
										<!-- @since 2012/04/02 -->
										
										<logic:iterate id="valorMenu" name="subMenu"
											indexId="indice">
											<logic:equal name="valorMenu" property="link" value="/siafa/CuestionarioBuro.do?">
											<td class="datos">
												Paterno
											</td>
											<td>
													<logic:equal value="/siafa/images/tache.gif" name="valorMenu" property="imagen" >
													<html:text property="txtPaterno"
														styleId="txtPaterno" size="20" maxlength="80"
														title="Paterno" onkeypress="keyPressStr3(0)"
														onblur="trimEspaciosP(); calcularRFC(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtFechaNacimiento.value, 'txtCliRfc');
																				 calcularCurp(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtCliRfc.value,frmDatosGrales.cboSexo.value,frmDatosGrales.cboLugNacimiento.value, 'txtCurp');" />
													</logic:equal>
													<logic:equal value="/siafa/images/paloma.gif" name="valorMenu" property="imagen" >
													<html:text  property="txtPaterno" readonly="true"
														styleId="txtPaterno" size="20" maxlength="80"
														title="Paterno" onkeypress="keyPressStr3(0)"
														onblur="trimEspaciosP(); calcularRFC(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtFechaNacimiento.value, 'txtCliRfc');
															                     calcularCurp(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtCliRfc.value,frmDatosGrales.cboSexo.value,frmDatosGrales.cboLugNacimiento.value, 'txtCurp');" />
													</logic:equal>																
											
												<span class="Estilo3"></span>
											</td>
											<td class="datos">
												Materno
											</td>
											<td>
													<logic:equal value="/siafa/images/tache.gif" name="valorMenu" property="imagen" >
												<html:text property="txtMaterno" styleId="txtMaterno"
													size="20" maxlength="80" title="Materno"
													onkeypress="keyPressStr3(0)"
													onblur="trimEspaciosM(); calcularRFC(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtFechaNacimiento.value, 'txtCliRfc');
																			 calcularCurp(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtCliRfc.value,frmDatosGrales.cboSexo.value,frmDatosGrales.cboLugNacimiento.value, 'txtCurp');" />
													</logic:equal>
													<logic:equal value="/siafa/images/paloma.gif" name="valorMenu" property="imagen" >
													<html:text property="txtMaterno" styleId="txtMaterno" readonly="true"
													size="20" maxlength="80" title="Materno"
													onkeypress="keyPressStr3(0)"
													onblur="trimEspaciosM(); calcularRFC(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtFechaNacimiento.value, 'txtCliRfc');
																			 calcularCurp(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtCliRfc.value,frmDatosGrales.cboSexo.value,frmDatosGrales.cboLugNacimiento.value, 'txtCurp');" />
													</logic:equal>	
											</td>
											<td class="datos">
												Nombre (s)
											</td>
											<td>
													<logic:equal value="/siafa/images/tache.gif" name="valorMenu" property="imagen" >
												<html:text property="txtNombre" styleId="txtNombre"
													size="20" maxlength="80" title="Nombre"
													onkeypress="keyPressStr2(0);"
													onblur="trimEspaciosN(); quitarArticulos(); dobleEspacio(); validarPunto(); calcularRFC(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtFechaNacimiento.value, 'txtCliRfc');
														                                                                        calcularCurp(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtCliRfc.value,frmDatosGrales.cboSexo.value,frmDatosGrales.cboLugNacimiento.value, 'txtCurp');" />
													</logic:equal>
													<logic:equal value="/siafa/images/paloma.gif" name="valorMenu" property="imagen" >
													<html:text property="txtNombre" styleId="txtNombre"
													size="20" maxlength="80" title="Nombre" readonly="true"
													onkeypress="keyPressStr2(0);"
													onblur="trimEspaciosN(); quitarArticulos(); dobleEspacio(); validarPunto(); calcularRFC(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtFechaNacimiento.value, 'txtCliRfc');
																																calcularCurp(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtCliRfc.value,frmDatosGrales.cboSexo.value,frmDatosGrales.cboLugNacimiento.value, 'txtCurp');" />
													</logic:equal>
												<span class="Estilo3"> *</span>
											</td>
									</logic:equal>
								</logic:iterate>
						</tr>
						<tr>
                          <td width="10%" class="datos">Fecha de Nacimiento </td>
                          <td width="22%">
                            <html:text property="txtFechaNacimiento" size="13" title="Fecha Nacimiento" maxlength="10" 
                             styleId="txtFechaNacimiento" readonly="true"/>
                            &nbsp;
                            <a href="javascript:jsFechaNacimiento();">
                              <IMG alt="Indicar la fecha" align="middle" border="0" 
                               src="<%=request.getContextPath()%>/images/calendar.gif">
                            </a>
                            <span class="Estilo3">*</span> 
                          </td>
                          <td width="12%"class="datos">R.F.C. <br><span class="Campo">XXXXAAMMDDXXX</span></td>
                          <td width="22%">
                            <html:text property="txtCliRfc" styleId="txtCliRfc" size="20" maxlength="13" readonly="true" onkeypress="keyPressStr2(1);"
                            onblur="calcularCurp(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtCliRfc.value,frmDatosGrales.cboSexo.value,frmDatosGrales.cboLugNacimiento.value, 'txtCurp');"/>
                          </td>

                        </tr>
                        <tr>
                          <td class="datos">Sexo</td>
		                  <td>
		                      <html:select property="cboSexo" styleId="cboSexo" style="Width:140px;"
		                      onblur="calcularCurp(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtCliRfc.value,frmDatosGrales.cboSexo.value,frmDatosGrales.cboLugNacimiento.value, 'txtCurp');">
		                        <html:option value="" key="seleccionar"/>
		                        <html:option value="M">Masculino</html:option>
		                        <html:option value="F">Femenino</html:option>
		                      </html:select>
		                      <span class="Estilo3">*</span>
		                  </td>
                          <td class="datos">Estado Civil</td>
                    <td>
                      <html:select property="cboEdoCivil" styleId="cboEdoCivil"  style="Width:220px;">
                      	<html:option value="" key="seleccionar"/>
                        <html:optionsCollection property="listEdoCiv" label="descripcion" value="clave"/>
                      </html:select>
                      <span class="Estilo3">*</span>
                    </td>
                    <td width="14%" class="datos">Nacionalidad</td>
                    <td width="21%">
                      <html:select property="cboNacionalidad" styleId="cboNacionalidad" style="Width:165px;" title="Nacionalidad">
                        <html:optionsCollection property="listNacio" label="nombre" value="valor"/>
                      </html:select>
                    </td>                     
                  </tr>
                  
                  <tr>
                    <td class="datos">Grado Maximo de Estudios</td>
                    <td>
                      <html:select property="cboEstudios" styleId="cboEstudios" style="Width:165px;">
                      	<html:option value="" key="seleccionar"/>
                        <html:optionsCollection property="listaStudy" label="descripcion" value="clave"/>
                      </html:select><span class="Estilo3">*</span>
                    </td>
                    <td class="datos">Lugar de Nacimiento</td>
                    <td >
                      <html:select  property="cboLugNacimiento" styleId="cboLugNacimiento" style="Width:165px;"
                       onchange="jsVerificaLugarNacimiento(cboLugNacimiento.value,'cboNacionalidad');"
                       onblur="calcularCurp(frmDatosGrales.txtNombre.value, frmDatosGrales.txtPaterno.value, frmDatosGrales.txtMaterno.value, frmDatosGrales.txtCliRfc.value,frmDatosGrales.cboSexo.value,frmDatosGrales.cboLugNacimiento.value, 'txtCurp');">
                       <html:option value="" key="seleccionar"/>
                  	    <html:optionsCollection property="listEdoNac" label="descripcion" value="clave"/>
                      </html:select>
                      <span class="Estilo3">*</span>
                    </td>
                    <td class="datos">Dependientes (Incluyendo el cliente)</td>
                    <td>
                      <html:text property="txtDependientes" styleId="txtDependientes" size="5" maxlength="2" 
                       onkeypress="KeyPressNum(0,0,this);" onblur="jsValidarAnios(this);"/>
                      <span class="Estilo3">*</span>
                    </td>                   
                  </tr>
                  
                  
                 <tr>
                          <td width="14%" class="datos">CURP</td>
                          <td width="21%">
                            <html:text property="txtCurp" styleId="txtCurp" size="25" maxlength="18" onkeypress="keyPressStr2(1);" onblur="jsCurpValida();" />
                         	<span class="Estilo3"> *</span>
                          </td>       
                  </tr>
                  
                  
                  <tr>
                    <td colspan="3" class="datos">¿Ocupa o ha ocupado durante los &uacute;ltimos 6 años alg&uacute;n cargo en la funci&oacute;n p&uacute;blica?</td>
                    <td>
                      <html:select property="cboVcargoPublico" styleId="cboVcargoPublico" onchange="jsValidarCargo(this,frmDatosGrales.txtCargoPublico)"
                       style="Width:140px;">
                        <html:option value="N">No</html:option>
                        <html:option value="S">Si</html:option>
                      </html:select>
                      <span class="Estilo3">*</span>                      
                    </td>
                    <td class="datos">Cargo</td>
                    <td>
                    	<html:text property="txtCargoPublico" disabled="${frmDatosGrales.cboVcargoPublico == 'N'}" styleId="txtCargoPublico" size="20" maxlength="80" title="Cargo Publico" 
                    	onkeypress="keyPressStr2(1)"/>
                    </td>
                </tr>
                <tr>
                    <td class="datos">Email</td>
                    <td>
                      <html:text property="txtEmail" size="30" styleId="txtEmail" maxlength="100" 
                       onblur="isEmailAddress(txtEmail);" />
                    </td>
                    <td class="datos">Situaci&oacute;n Vivienda</td>
                    <td>
                      <html:select property="cboTipoCasa" styleId="cboTipoCasa" style="Width:200px;">
                       	<html:option value="" key="seleccionar"/>
                        <html:optionsCollection property="listSitViven" label="descripcion" value="clave"/>
                      </html:select>
                      <span class="Estilo3">*</span>
                    </td>
                    <td class="datos">A&ntilde;os de residencia</td>
                    <td>
                      <html:text property="txtAniosResidencia" size="5" styleId="txtAniosResidencia" maxlength="2"
                       onkeypress="KeyPressNum(0,0,this);" onblur="jsValidaAnioResidencia(this,true)" />
                      <span class="Estilo3">*</span>
                    </td>                    
				</tr>  
                  <tr>
                    <td height="4" colspan="6"></td>
                  </tr>  
                  <tr>
                  	<td colspan="6">
                  		<div id="direccionAnte">
						<div id="panel">
	                  	<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center" id="tbDomAnt" style="display:none;">
		                  <tr>
		                    <td class="SubTit" colspan="6">
		                      Direcci&oacute;n Anterior
		                  	</td>
		                  </tr>
		                  <tr>
		                    <td height="4" colspan="4"></td>		                    
		                  </tr>
		                  <tr>
		                    <td width="7%">&nbsp;</td>
		                    <td width="25%" class="datos" align="left"><strong>Tipo:</strong></td>
		                    <td width="7%" class="datos" align="left"><strong>Nombre:</strong></td>
		                    <td width="60%"></td>
		                  </tr>
		                  <tr>
		                    <td>Calle</td>
		                    <td>
		                      <html:select property="cboCalleAnt" styleId="cboCalleAnt" title="Opci&oacute;n de Calle">
		                      	<html:option value="" key="seleccionar"/>
		                        <html:optionsCollection property="listaCalles" label="nombre" value="valor"/>
		                      </html:select><span class="Estilo3">*</span>
		                      </td>
		                      <td colspan="2">
		                      <html:text property="txtCalleAnt" styleId="txtCalleAnt" size="30" maxlength="30" 
		                       title="Calle" onkeypress="keyPressStr2(1);"/>
		                      <span class="Estilo3">*</span>		                      
		                    </td>
		                    </tr>
		                    <tr>
			                    <td height="4"></td>
		                  	</tr>
		                    <tr>
		                    <td>No. Extt</td>
		                    <td>
		                      <html:text property="txtNoExtAnt" size="15" styleId="txtNoExtAnt" maxlength="30" 
		                       onkeypress="keyPressStr2(1);"/><span class="Estilo3">*</span>
		                      <br>
		                    </td>
		                    <td>No. Int</td>
		                    <td>
		                      <html:text property="txtNoIntAnt" size="15" styleId="txtNoIntAnt" maxlength="30" 
		                       onkeypress="keyPressStr2(1);"/>
		                      <br>
		                    </td>
		                  </tr>
		                  <tr>
		                    <td>CP<br></td>
		                    <td>
		                      <html:text property="txtCPAnt" styleId="txtCPAnt" size="6" maxlength="5" onkeypress="return KeyPressNum(0,0,this)" 
		                       onblur="if (jsVerficaCeros(this)){ jsValidarCodigoPostal(this,frmDatosGrales.cboEstadoAnt, frmDatosGrales.cboCiudadAnt, frmDatosGrales.cboColoniaAnt); }"/>
		                      <span class="Estilo3">*</span>
		                      <br>
		                    </td>
		                    <td>Estado<br></td>
		                    <td>
		                      <html:select property="cboEstadoAnt" styleId="cboEstadoAnt" style="Width:165px;">
		                  	    <html:optionsCollection property="listEdoOld" label="nombre" value="valor"/>
		                      </html:select>		                      
		                      <br>
		                    </td>
		                  </tr>
		                  <tr>
		                    <td>Ciudad<br></td>
		                    <td>
		                      <html:select property="cboCiudadAnt" styleId="cboCiudadAnt" onchange="" style="Width:200px;">
		                  	    <html:optionsCollection property="listCdOld" label="nombre" value="valor"/>
		                  	  </html:select>		                  	  
		                      <br>
		                    </td>
		                    <td>Colonia<br></td>
		                    <td>
		                      <html:select property="cboColoniaAnt" styleId="cboColoniaAnt" onchange="" style="Width:230px;">
		                        <html:optionsCollection property="listColOld" label="nombre" value="valor"/>
		                  	  </html:select>
		                  	  <span class="Estilo3">*</span>
		                      <br>
		                    </td>
		                  </tr>
						  <tr> <!--  va adentro de la la ventanita -->
						  <td width="30%">
						  <div align="left">
						  <botonTag:boton action="Guardar Direccion Anterior"
							    		  call="JavaScript:jsGuardar(true);"
										  id="btnGuardarDireccion"/>
	   					  </div>
						  </td>
						  </tr>	
		                  <tr>
			                    <td height="8" colspan="4"></td>
		                  </tr>
	                	</table>
	                	</div>
						</div>
                  	</td>
                  </tr>
					<tr>
						<td colspan="6">
							<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center" id="tbDom">
								<tr>
									<td class="SubTit" colspan="6">
										<bean:message key="domicilio.titulo.actual"/>
									</td>
								</tr>
								<tr>
									<td width="10%">
										&nbsp;
									</td>
									<td class="datos" align="left" width="25%" valign="bottom">
										<strong><bean:message key="domicilio.calle.tipo"/></strong>
									</td>
									<td class="datos" align="left" width="7%" valign="bottom">
										<strong><bean:message key="domicilio.calle.nombre"/></strong>
									</td>
									<td width="35%" align="center">
										<table>
											<tr>
												<td width="20%" height="5%" id="btnDireccionAnterior" style="display:none;">
													<!--   va afuera -->
													<botonTag:boton action="Dirección Anterior" 
													id="btnInformeFacturacion" 
													call="javascript:showVentana();"/>
												</td>	
											</tr>	
										</table>
									</td>
									<td width="30%" align="center">
										<table>
											<tr>
												  <td width="20%" height="5%" id="btnDomicilioAnterior" style="display:none;">
																	<botonTag:boton action="Dirección Anterior" 
																	                id="btnInformeFacturacion" 
																					call="javascript:showVentana();"/>
																	
												  </td>	
											</tr>	
										</table>
									</td>
								</tr>
								<tr>
									<td class="datos">
										<bean:message key="Actualiza.calle"/>
									</td>
									<td>
										<html:select property="cboCalle" styleId="cboCalle" title="Opci&oacute;n de Calle">
											<html:option value="" key="seleccionar"/>
											<html:optionsCollection property="listaCalles" label="descripcion" value="clave" />
										</html:select>
										<span class="Estilo3">*</span>
										<br>
									</td>
									<td valign="middle" colspan="2" align="left">
										<html:text property="txtCalle" styleId="txtCalle"
											size="28" maxlength="60" onkeypress="keyPressStr2(1);" />
										<span class="Estilo3">*</span>
									</td>
								</tr>
								<tr>
									<td class="datos">
										<bean:message key="domicilio.noExt"/>
									</td>
									<td>
										<html:text property="txtNoExt" size="15"
											styleId="txtNoExt" maxlength="30"
											onkeypress="keyPressStr2(1);" />
										<span class="Estilo3">*</span>
									</td>
									<td class="datos">
										<bean:message key="domicilio.noInt"/>
									</td>
									<td>
										<html:text property="txtNoInt" size="15"
											styleId="txtNoInt" maxlength="30"
											onkeypress="keyPressStr2(1);" />
									</td>
								</tr>
								<tr>
									<td class="datos">
										CP:
									</td>
									<td>
										<html:text property="txtCP" size="6" maxlength="5"
											onkeypress="return KeyPressNum(0,0,this)"
											onblur="if (jsVerficaCeros(this)){ jsValidarCodigoPostal(this,frmDatosGrales.cboEstado, frmDatosGrales.cboCiudad, frmDatosGrales.cboColonia); }" />
										<span class="Estilo3">*</span>
									</td>
									<td class="datos">
										<bean:message key="domicilio.estado"/>
									</td>
									<td>
										<html:select property="cboEstado" styleId="cboEstado"
											onchange="" style="Width:165px;">
											<html:optionsCollection property="listEdo"
												label="nombre" value="valor" />
										</html:select>																	
									</td>
								</tr>
								<tr>
									<td class="datos">
										<bean:message key="domicilio.ciudad"/>
									</td>
									<td>
										<html:select property="cboCiudad" styleId="cboCiudad"
											onchange="" style="Width:200px;">
											<html:optionsCollection property="listCd"
												label="nombre" value="valor" />
										</html:select>																	
									</td>
									<td class="datos">
										<bean:message key="domicilio.colonia"/>
									</td>
									<td>
										<html:select property="cboColonia" styleId="cboColonia"
											onchange="" style="Width:220px;">
											<html:optionsCollection property="listCol"
												label="nombre" value="valor" />
										</html:select>
										<span class="Estilo3">*</span>
									</td>
								</tr>
								<tr>
									<td colspan="4" height="4"></td>
								</tr>
							</table>
						</td>
					</tr>
				  <tr>
                    <td class="SubTit" colspan="6">
                      <bean:message key="telefonos.titulo"/>
                    </td>
                  </tr>
                  <tr>
					<td colspan="6" height="4"></td>
				  </tr>
                  <tr>
                    <td colspan="6">
                      <table width="50%" align="left">
                        <tr>	
                          <td width="40%" class="datos">
                         	<strong><bean:message key="telefonos.tipo"/></strong>
                          </td>
                          <td width="20%" align="left" class="datos"><strong><bean:message key="telefonos.lada"/></strong></td>
                          <td width="5%" class="etiqueta">&nbsp;</td>
                          <td width="35%" align="left" class="datos"><strong><bean:message key="telefonos.numero"/></strong></td>
                        </tr>
                        <tr>
                          
                          <td class="datos"><div align="left"><bean:message key="telefonos.casa"/></div></td>
                          <td align="left">
                            <html:text property="txtLada1" size="5" title="Lada" maxlength="3" 
                             onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this);"/>
                             <span class="Estilo3">*</span>
                          </td>
                          <td align="left">-</td>
                          <td align="left">
                            <html:text property="txtTelefono1" size="20" title="Telefono" maxlength="8" 
                             onkeypress="KeyPressNum(0,0,this);" onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel(1);}"/>
                             <span class="Estilo3">*</span>
                          </td>
                        </tr>
                        <tr>
                          <td>
                            <div align="left">
                              <html:select property="cboTipoTel2" styleId="cboTipoTel2" style="Width:150px;">
                              	<html:option value="" key="seleccionar"/>
                                <html:optionsCollection property="listaTeles" label="descripcion" value="clave"/>
                              </html:select>
                            </div>
                          </td>
                          <td  align="left">
                            <html:text property="txtLada2" size="5" title="Lada" maxlength="3" 
                             onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this);"/>
                          </td>
                          <td><div align="left">-</div></td>
                          <td>
                            <div align="left">
                              <html:text property="txtTelefono2" size="20" title="Telefono" maxlength="8" 
                               onkeypress="KeyPressNum(0,0,this);" onblur="if (jsVerficaCeros(this)) jsValidaLongitudTel(2);"/>
                            </div>
                          </td>
                        </tr>
                        <tr>
                          <td class="datos"><div align="left"><bean:message key="telefonos.fax"/></div></td>
                          <td >
                            <div align="left">
                              <html:text property="txtLadaFax" size="5" title="Lada" maxlength="3" 
                               onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this);"/>
                            </div>
                          </td>
                          <td ><div align="left">-</div></td>
                          <td >
                            <div align="left">
                              <html:text property="txtTelefonoFax" size="20" title="Telefono" maxlength="8" 
                               onkeypress="KeyPressNum(0,0,this);" onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel(3);}"/>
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
        </td>
      </tr>
      <tr>
        <td>
          <table width="95%" height="54">
            <tr>
                <td width="80%">&nbsp;</td>
              <td width="20%" align="center"><!-- Botón Guardar  -->
                <botonTag:imageLink img="save.png" action="GUARDAR DATOS" id="GUARDAR DATOS" call="JavaScript:jsGuardar(false);" page="pgDatos_Generales" key="btnGuardar_DatosGenerales"  />
              </td>
            </tr>               
          </table>
        </td>
      </tr>
    </table>
  </td>
</tr>
</table>
	<html:hidden name="frmDatosGrales" property="idProsOper" styleId="idProsOper"/>
	<html:hidden name="frmDatosGrales" property="hdDatosNvl" styleId="hdDatosNvl"/>
  	<html:hidden name="frmDatosGrales" property="idPersona" styleId="idPersona"/>
	<html:hidden name="frmDatosGrales" property="op"/>
	<html:hidden name="frmDatosGrales" property="nowDate" />
</html:form>
</div>
</body>
</html:html>