<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
	response.setHeader("Cache-Control", "no-cache");
	response.setHeader("Cache-Control", "no-store");
	response.setHeader("Pragma", "no-cache");
	response.setDateHeader("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
	<title>:: FINANMADRID :: Consultas</title>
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
	
function  validarPunto(){
var cadena; 
cadena = frmDatosGralesAval.txtNombre.value;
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
frmDatosGralesAval.txtNombre.value=cadena;
}
else if(nueve=="........."){
cadena=cadena.substring(9,cadena.length)
frmDatosGralesAval.txtNombre.value=cadena;
}
else if(ocho=="........"){
cadena=cadena.substring(8,cadena.length)
frmDatosGralesAval.txtNombre.value=cadena;
}
else if(siete=="......."){
cadena=cadena.substring(7,cadena.length)
frmDatosGralesAval.txtNombre.value=cadena;
}
else if(seis=="......"){
cadena=cadena.substring(6,cadena.length)
frmDatosGralesAval.txtNombre.value=cadena;
}
else if(cinco=="....."){
cadena=cadena.substring(5,cadena.length)
frmDatosGralesAval.txtNombre.value=cadena;
}
else if(cuatro=="...."){
cadena=cadena.substring(4,cadena.length)
frmDatosGralesAval.txtNombre.value=cadena;
}
else if(tres=="..."){
cadena=cadena.substring(3,cadena.length)
frmDatosGralesAval.txtNombre.value=cadena;
}
else if(dos==".."){
cadena=cadena.substring(2,cadena.length)
frmDatosGralesAval.txtNombre.value=cadena;
}else if(uno=="."){
cadena=cadena.substring(1,cadena.length)
frmDatosGralesAval.txtNombre.value=cadena;
}
else{}
quitarArticulos();
}// fin de metodo
	
		function quitarArticulos(){
		var cade2;
		var cade=frmDatosGralesAval.txtNombre.value; 
		cade=cade.substring(0,3);
		if(cade=="CP."){
		alert("No puedes ingresar este articulo:"+cade)
		cade2=frmDatosGralesAval.txtNombre.value.substring(4,frmDatosGralesAval.txtNombre.value.size);  
		frmDatosGralesAval.txtNombre.value=cade2;
		}
		var cadenaArticulo2;
		var cadenaArticulo=frmDatosGralesAval.txtNombre.value; 
		cadenaArticulo=cadenaArticulo.substring(0,4);
		if(cadenaArticulo =="ING.")
		{
		alert("No puedes ingresar este articulo:"+cadenaArticulo)
		cadenaArticulo2=frmDatosGralesAval.txtNombre.value.substring(5,frmDatosGralesAval.txtNombre.value.size); 
		frmDatosGralesAval.txtNombre.value=cadenaArticulo2;
		}if(cadenaArticulo == "DOC.")
		{
		alert("No puedes ingresar este articulo:"+cadenaArticulo)
		cadenaArticulo2=frmDatosGralesAval.txtNombre.value.substring(5,frmDatosGralesAval.txtNombre.value.size); 
		frmDatosGralesAval.txtNombre.value=cadenaArticulo2;
		}if(cadenaArticulo == "ARQ.")
		{
		alert("No puedes ingresar este articulo:"+cadenaArticulo)
		cadenaArticulo2=frmDatosGralesAval.txtNombre.value.substring(5,frmDatosGralesAval.txtNombre.value.size); 
		frmDatosGralesAval.txtNombre.value=cadenaArticulo2;
		}if(cadenaArticulo == "LIC.")
		{
		alert("No puedes ingresar este articulo:"+cadenaArticulo)
		cadenaArticulo2=frmDatosGralesAval.txtNombre.value.substring(5,frmDatosGralesAval.txtNombre.value.size);  
		frmDatosGralesAval.txtNombre.value=cadenaArticulo2;
		}
		}

		
function dobleEspacio(){
var retorno;
retorno=frmDatosGralesAval.txtNombre.value.replace(/[" "]+/g, " "); 
frmDatosGralesAval.txtNombre.value=retorno;
}
function trimEspaciosN(){
var retorno;
retorno=frmDatosGralesAval.txtNombre.value.replace(/^\s+/g,"");
retorno=retorno.replace(/\s+$/g,"");
frmDatosGralesAval.txtNombre.value=retorno;
}

function trimEspaciosP(){
var retorno;
retorno=frmDatosGralesAval.txtPaterno.value.replace(/^\s+/g,"");
retorno=retorno.replace(/\s+$/g,"");
frmDatosGralesAval.txtPaterno.value=retorno;
}

function trimEspaciosM(){
var retorno;
retorno=frmDatosGralesAval.txtMaterno.value.replace(/^\s+/g,"");
retorno=retorno.replace(/\s+$/g,"");
frmDatosGralesAval.txtMaterno.value=retorno;
}

        	var windFact;
		    function  showVentana(){
				if(windFact){
					windFact.show();
				}
				if(!windFact){
		   			document.getElementById('tbDomAnt').style.display="block"
					windFact=generateWin('direccionAnte','panel',800,420);
					windFact.show();
				}			
	        }
	function js_Load(){
			Habilitacombo(frmDatosGralesAval.cboNacionalidad,false);
		   	Habilitacombo(frmDatosGralesAval.cboEstado,false);
			Habilitacombo(frmDatosGralesAval.cboCiudad,false);
			Habilitacombo(frmDatosGralesAval.cboEstadoAnt,false);
			Habilitacombo(frmDatosGralesAval.cboCiudadAnt,false);
			jsVcargo();
			btnAntEmpleo();
		}
	function jsVcargo(){
			if(frmDatosGralesAval.cboVcargoPublico.value == 'S' ){
		    	frmDatosGralesAval.txtCargoPublico.disabled= false;
		    }else if(frmDatosGralesAval.cboVcargoPublico.value == 'N' ){ 
		        frmDatosGralesAval.txtCargoPublico.disabled= true;
		        frmDatosGralesAval.txtCargoPublico.value="";
		    }
		}


	function jsGuardar(empleoAnterior){
			 if(empleoAnterior==false){		
				Habilitacombo(frmDatosGralesAval.cboNacionalidad,true);
				Habilitacombo(frmDatosGralesAval.cboEstado,true);
				Habilitacombo(frmDatosGralesAval.cboCiudad,true);
				Habilitacombo(frmDatosGralesAval.cboEstadoAnt,true);
				Habilitacombo(frmDatosGralesAval.cboCiudadAnt,true);
				
			 	if (!jsValidarRequeridos("txtNombre,txtFechaNacimiento,txtCliRfc,cboLugNacimiento,cboSexo,cboEdoCivil,cboEstudios,txtDependientes,cboTipoCasa,txtAniosResidencia,cboParentesco,"+
					"cboCalle,txtCalle,txtNoExt,txtCP,cboColonia,txtLada1,txtTelefono1,txtCurp", frmDatosGralesAval)) {
					js_Load();			    
				    return;
				}
			  	
			  	//Valida valor requerido de Cargo Publico
			  	if (frmDatosGralesAval.cboVcargoPublico.value == 'S' && !jsValidarRequeridos("txtCargoPublico",frmDatosGralesAval)) {
			  		js_Load();
			 		return;
				}
				
				//Valida requeridos de Domicilio Anterior
				var anios=frmDatosGralesAval.txtAniosResidencia.value * 1;
			    if(anios <= 1 && document.getElementById('tbDomAnt').style.display == 'block') {
			    	if(!jsValidarRequeridosDes("cboCalleAnt,txtCalleAnt,txtNoExtAnt,txtCPAnt,cboColoniaAnt","Domicilio anterior(calle) ,Domicilio anterior(calle),Domicilio anterior(No. Ext),Domicilio anterior(CP),Domicilio anterior(Colonia)", frmDatosGralesAval)) {			      	
				        js_Load();
				        return;
			      	}
			    }
			  	
			    //verifica Otro Telefono
			    if(!((frmDatosGralesAval.cboTipoTel2.value != '' && frmDatosGralesAval.txtLada2.value.length > 0 && 
			      frmDatosGralesAval.txtTelefono2.value.length>0)|| (frmDatosGralesAval.cboTipoTel2.value == '' && 
			      frmDatosGralesAval.txtLada2.value.length==0 && frmDatosGralesAval.txtTelefono2.value.length==0)))
			    {
			      alert("Debe Ingresar Todos los Datos de Otro Teléfono");
			      frmDatosGralesAval.txtTelefono2.focus();
			      js_Load();
			      return;
			    }
			    //verifica Fax
			    if(!((frmDatosGralesAval.txtLadaFax.value.length > 0 && frmDatosGralesAval.txtTelefonoFax.value.length>0)||
			        (frmDatosGralesAval.txtLadaFax.value.length == 0 && frmDatosGralesAval.txtTelefonoFax.value.length==0)))
			    {
			      alert("Debe Ingresar Todos los Datos del Fax");
			      js_Load();
			      return;
			    }
				
				apertura.existeEnLaMismaOperacion(frmDatosGralesAval.idProsOper.value, frmDatosGralesAval.idPersonaAval.value, 'FISICA', frmDatosGralesAval.txtCliRfc.value,
		    		function(data){
		    			if (data){    				
		    				alert('Imposible continuar con la operacion, el RFC ya ha sido registrado para esta operación');
				    	} else {
				    		apertura.existeEnOtraOperacion(frmDatosGralesAval.idProsOper.value, 'FISICA', frmDatosGralesAval.txtCliRfc.value,
					    		function(data) {
					    			if (data) {
										if (!confirm('El RFC está asociado a otra(s) operacion(es), ¿Desea continuar?')){
							   				document.frmDatosGralesAval.txtPaterno.focus();
							   				js_Load();
							   				return;
							   			}
							    	}
							    	frmDatosGralesAval.op.value	= 'Guardar';
							    	
							    	mostrarMascara();
									frmDatosGralesAval.submit();
					    		}
					    	);
				    	}
		    		}
		    	);
		}else{
			if (jsValidarRequeridosDes("cboCalleAnt,txtCalleAnt,txtNoExtAnt,txtCPAnt,cboColoniaAnt,txtCurp","Domicilio anterior(calle) ,Domicilio anterior(calle),Domicilio anterior(No. Ext),Domicilio anterior(CP),Domicilio anterior(Colonia),CURP", frmDatosGralesAval))
				windFact.hide();
		}
		
		}	
		function winDomicilio(){	
			if(!windFact){
		    document.getElementById('tbDomAnt').style.display="block"
			windFact=generateWin('direccionAnte',"panel",800,420); 
			}	
	    }
		function jsValidaAnioResidencia(anios, bMsg){
		  if (document.frmDatosGralesAval.txtFechaNacimiento.value != ""){
		    if (frmDatosGralesAval.txtAniosResidencia.value != ""){
		      anios = Number(anios.value);
		      var resid = anios;
		      var edad = getEdad(frmDatosGralesAval.txtFechaNacimiento.value, frmDatosGralesAval.nowDate.value);
		      if (resid <= edad){
		       var anios = frmDatosGralesAval.txtAniosResidencia.value;
		        if(anios <= 1){
		          winDomicilio();
		          windFact.show();
				  document.getElementById('btnDireccionAnterior').style.display='block';
		        }
		        else{
		          document.getElementById('btnDireccionAnterior').style.display='none';
		        }
		          }
		      else{
		        frmDatosGralesAval.txtAniosResidencia.value = "";
		        frmDatosGralesAval.txtAniosResidencia.focus();
		        if(bMsg == true)
		        	alert('Verificar Años de Residencia');
		      }
		    }
		    else {
		      document.getElementById('tbDomAnt').style.display='none';
			  document.getElementById('btnDireccionAnterior').style.display="none"
		    }
		  }
		  else{
		    frmDatosGralesAval.txtAniosResidencia.value = "";
		    if(bMsg == true)
		    	alert('Debe Capturar Antes Fecha de Nacimiento');
		  }
		}
	function btnAntEmpleo(){
			if (frmDatosGralesAval.txtAniosResidencia.value != ""){
			    var anios = frmDatosGralesAval.txtAniosResidencia.value;
			    if(parseInt(anios) <= 1){
			          document.getElementById('btnDireccionAnterior').style.display="block";
				}
			}
		}
		
		function jsValidaLongitudTel(aux){
		  var digitos = 0;
		  var lada;
		  var telefono;
		
		  if(aux == 1 ){
		     lada =  document.frmDatosGralesAval.txtLada1.value;
		     telefono =  document.frmDatosGralesAval.txtTelefono1.value;
		  }
		  if(aux == 2 ){
		     lada =  document.frmDatosGralesAval.txtLada2.value;
		     telefono =  document.frmDatosGralesAval.txtTelefono2.value;
		     tipo = document.frmDatosGralesAval.cboTipoTel2.value;
		  }
		  if(aux == 3 ){
		     lada =  document.frmDatosGralesAval.txtLadaFax.value;
		     telefono =  document.frmDatosGralesAval.txtTelefonoFax.value;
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
		     	  document.frmDatosGralesAval.txtLada1.value = "";
		     	  document.frmDatosGralesAval.txtTelefono1.value = "";
		          document.frmDatosGralesAval.txtLada1.focus();
		        }
		        if(aux == 2 ){
		         document.frmDatosGralesAval.txtLada2.value = "";
		         document.frmDatosGralesAval.txtTelefono2.value = "";
		         document.frmDatosGralesAval.txtLada2.focus();
		        }
		        if(aux == 3 ){
		         document.frmDatosGralesAval.txtLadaFax.value = "";
		         document.frmDatosGralesAval.txtTelefonoFax.value = "";
		         document.frmDatosGralesAval.txtLadaFax.focus();
		        }
		        return false;
		    }
		    else{    	
		    	if (aux == 2 && tipo == ''){
		    		alert("El tipo de telefono es requerido");
		    		document.frmDatosGralesAval.cboTipoTel2.focus();
		    	}
		    	
		    }
		    return true;
		  }
		  return false;
		}
		
		function jsFechaNacimiento() {
			MuestraCalendario(frmDatosGralesAval.txtFechaNacimiento,'<%=request.getContextPath()%>/general/','false');			
			
			if (jsValidarMayoriaDeEdad(frmDatosGralesAval.txtFechaNacimiento.value, frmDatosGralesAval.nowDate.value )) {
				calcularRFC(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtFechaNacimiento.value, 'txtCliRfc');
			} else {
				frmDatosGralesAval.txtFechaNacimiento.value = "";
				alert("Solicitante menor de edad.");
			}
			frmDatosGralesAval.txtFechaNacimiento.focus();
		}
		
		window.name="datosGenerales";
	</script>

	<STYLE type="text/css">
A:link {
	COLOR: red;
	TEXT-DECORATION: none
}

A:visited {
	COLOR: red;
	TEXT-DECORATION: none
}

A:active {
	TEXT-DECORATION: none
}

A:hover {
	COLOR: blue;
	TEXT-DECORATION: underline
}

.Estilo3 {
	color: #FF0000
}
</STYLE>

</head>
<body leftmargin="0" marginwidth="" class="GridItem" onLoad="js_Load();iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
	
	<html:errors />

	<html:form method="POST" action="/DatosGeneralesAval">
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
					<table width="95%" border="0" align="center" cellpadding="0"
						cellspacing="0">
						<tr><%@include file="../../menu.jsp"%></tr>
					</table>
				</td>
			</tr>
			<tr>
				<td width="100%">
						<table width="95%" border="0" align="center">
						<tr>
							<td>
								<table width="95%" border="0" align="center" cellpadding="0"
									cellspacing="0">
									<tr>
										<td colspan="3" class="SubTit">
											Datos del Aval
										</td>
									</tr>
									<tr>
										<td colspan="3">
											<table width="100%" border="0" cellspacing="0"
												cellpadding="0">
												<tr>
														<!-- Modificación para bloquear los datos  -->
														<!-- @author gerflore -->
														<!-- @since 2012/04/02 -->
														<logic:iterate id="valorMenu" name="subMenu"
															indexId="indice">
														<!-- 	-<bean:write name="indice"/>- -->
														<!-- 	-<bean:write name="valorMenu" property="descripcion"/>- -->
														<!-- 	-<bean:write name="valorMenu" property="seleccionado"/>- -->
															<logic:equal name="valorMenu" property="descripcion"
																value="Referencias de Crédito">
																<td class="datos">
																	Paterno
																</td>
																<td>
																	<logic:equal name="valorMenu" property="seleccionado"
																		value="0">
																		<logic:equal value="/siafa/images/tache.gif"
																			name="valorMenu" property="imagen">
																			<html:text property="txtPaterno" styleId="txtPaterno"
																				size="20" maxlength="80" title="Paterno"
																				onkeypress="keyPressStr2(0);"
																				onblur="trimEspaciosP(); calcularRFC(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtFechaNacimiento.value, 'txtCliRfc');
																										 calcularCurp(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtCliRfc.value,frmDatosGralesAval.cboSexo.value,frmDatosGralesAval.cboLugNacimiento.value, 'txtCurp');" />
																		</logic:equal>
																		<logic:equal value="/siafa/images/paloma.gif"
																			name="valorMenu" property="imagen">
																			<html:text property="txtPaterno" styleId="txtPaterno"
																				size="20" maxlength="80" title="Paterno"
																				readonly="true" onkeypress="keyPressStr2(0);"
																				onblur="trimEspaciosP(); calcularRFC(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtFechaNacimiento.value, 'txtCliRfc');
																										 calcularCurp(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtCliRfc.value,frmDatosGralesAval.cboSexo.value,frmDatosGralesAval.cboLugNacimiento.value, 'txtCurp');" />
																		</logic:equal>
																	</logic:equal>
																	<logic:equal name="valorMenu" property="seleccionado"
																		value="2">
																		<logic:equal value="/siafa/images/tache.gif"
																			name="valorMenu" property="imagen">
																			<html:text property="txtPaterno" styleId="txtPaterno"
																				size="20" maxlength="80" title="Paterno"
																				onkeypress="keyPressStr2(0);"
																				onblur="trimEspaciosP(); calcularRFC(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtFechaNacimiento.value, 'txtCliRfc');
																										 calcularCurp(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtCliRfc.value,frmDatosGralesAval.cboSexo.value,frmDatosGralesAval.cboLugNacimiento.value, 'txtCurp');" />
																		</logic:equal>
																		<logic:equal value="/siafa/images/paloma.gif"
																			name="valorMenu" property="imagen">
																			<html:text property="txtPaterno" styleId="txtPaterno"
																				size="20" maxlength="80" title="Paterno"
																				readonly="true" onkeypress="keyPressStr2(0);"
																				onblur="trimEspaciosP(); calcularRFC(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtFechaNacimiento.value, 'txtCliRfc');
																										 calcularCurp(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtCliRfc.value,frmDatosGralesAval.cboSexo.value,frmDatosGralesAval.cboLugNacimiento.value, 'txtCurp');" />
																		</logic:equal>
																	</logic:equal>
																	<span class="Estilo3"></span>
																</td>
																<td class="datos">
																	Materno
																</td>
																<td>
																	<logic:equal name="valorMenu" property="seleccionado"
																		value="0">
																		<logic:equal value="/siafa/images/tache.gif"
																			name="valorMenu" property="imagen">
																			<html:text property="txtMaterno" styleId="txtMaterno"
																				size="20" maxlength="80" title="Materno"
																				onkeypress="keyPressStr2(0);"
																				onblur="trimEspaciosM(); calcularRFC(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtFechaNacimiento.value, 'txtCliRfc');
																										 calcularCurp(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtCliRfc.value,frmDatosGralesAval.cboSexo.value,frmDatosGralesAval.cboLugNacimiento.value, 'txtCurp');" />
																		</logic:equal>
																		<logic:equal value="/siafa/images/paloma.gif"
																			name="valorMenu" property="imagen">
																			<html:text property="txtMaterno" styleId="txtMaterno"
																				size="20" maxlength="80" title="Materno"
																				readonly="true" onkeypress="keyPressStr2(0);"
																				onblur="trimEspaciosM(); calcularRFC(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtFechaNacimiento.value, 'txtCliRfc');
																									     calcularCurp(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtCliRfc.value,frmDatosGralesAval.cboSexo.value,frmDatosGralesAval.cboLugNacimiento.value, 'txtCurp');" />
																		</logic:equal>
																	</logic:equal>
																	<logic:equal name="valorMenu" property="seleccionado"
																		value="2">
																		<logic:equal value="/siafa/images/tache.gif"
																			name="valorMenu" property="imagen">
																			<html:text property="txtMaterno" styleId="txtMaterno"
																				size="20" maxlength="80" title="Materno"
																				onkeypress="keyPressStr2(0);"
																				onblur="trimEspaciosM(); calcularRFC(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtFechaNacimiento.value, 'txtCliRfc');
																										 calcularCurp(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtCliRfc.value,frmDatosGralesAval.cboSexo.value,frmDatosGralesAval.cboLugNacimiento.value, 'txtCurp');" />
																		</logic:equal>
																		<logic:equal value="/siafa/images/paloma.gif"
																			name="valorMenu" property="imagen">
																			<html:text property="txtMaterno" styleId="txtMaterno"
																				size="20" maxlength="80" title="Materno"
																				readonly="true" onkeypress="keyPressStr2(0);"
																				onblur="trimEspaciosM(); calcularRFC(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtFechaNacimiento.value, 'txtCliRfc');
																										 calcularCurp(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtCliRfc.value,frmDatosGralesAval.cboSexo.value,frmDatosGralesAval.cboLugNacimiento.value, 'txtCurp');" />
																		</logic:equal>
																	</logic:equal>
																</td>
																<td class="datos">
																	Nombre (s)
																</td>
																<td>
																	<logic:equal name="valorMenu" property="seleccionado"
																		value="0">
																		<logic:equal value="/siafa/images/tache.gif"
																			name="valorMenu" property="imagen">

																			<html:text property="txtNombre" styleId="txtNombre"
																				size="20" maxlength="80" title="Nombre"
																				onkeypress="keyPressStr2(0);"
																				onblur="trimEspaciosN(); quitarArticulos(); dobleEspacio(); validarPunto(); calcularRFC(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtFechaNacimiento.value, 'txtCliRfc');
																																							calcularCurp(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtCliRfc.value,frmDatosGralesAval.cboSexo.value,frmDatosGralesAval.cboLugNacimiento.value, 'txtCurp');" />
																		</logic:equal>
																		<logic:equal value="/siafa/images/paloma.gif"
																			name="valorMenu" property="imagen">
																			<html:text property="txtNombre" styleId="txtNombre"
																				size="20" maxlength="80" title="Nombre"
																				readonly="true" onkeypress="keyPressStr2(0);"
																				onblur="trimEspaciosN(); quitarArticulos(); dobleEspacio(); validarPunto(); calcularRFC(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtFechaNacimiento.value, 'txtCliRfc');
																																							calcularCurp(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtCliRfc.value,frmDatosGralesAval.cboSexo.value,frmDatosGralesAval.cboLugNacimiento.value, 'txtCurp');" />
																		</logic:equal>
																	</logic:equal>
																	<logic:equal name="valorMenu" property="seleccionado"
																		value="2">
																		<logic:equal value="/siafa/images/tache.gif"
																			name="valorMenu" property="imagen">

																			<html:text property="txtNombre" styleId="txtNombre"
																				size="20" maxlength="80" title="Nombre"
																				onkeypress="keyPressStr2(0);"
																				onblur="trimEspaciosN(); quitarArticulos(); dobleEspacio(); validarPunto(); calcularRFC(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtFechaNacimiento.value, 'txtCliRfc');
																																							calcularCurp(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtCliRfc.value,frmDatosGralesAval.cboSexo.value,frmDatosGralesAval.cboLugNacimiento.value, 'txtCurp');" />
																		</logic:equal>
																		<logic:equal value="/siafa/images/paloma.gif"
																			name="valorMenu" property="imagen">
																			<html:text property="txtNombre" styleId="txtNombre"
																				size="20" maxlength="80" title="Nombre"
																				readonly="true" onkeypress="keyPressStr2(0);"
																				onblur="trimEspaciosN(); quitarArticulos(); dobleEspacio(); validarPunto(); calcularRFC(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtFechaNacimiento.value, 'txtCliRfc');
																																							calcularCurp(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtCliRfc.value,frmDatosGralesAval.cboSexo.value,frmDatosGralesAval.cboLugNacimiento.value, 'txtCurp');" />
																		</logic:equal>
																	</logic:equal>
																	<span class="Estilo3"> *</span>
																</td>
															</logic:equal>
														</logic:iterate>
														<!-- ------------- -->
													</tr>
												<tr>
													<td width="10%" class="datos">
														Fecha de Nacimiento
													</td>
													<td width="22%">
														<html:text property="txtFechaNacimiento" size="13"
															title="Fecha Nacimiento" maxlength="10"
															styleId="txtFechaNacimiento" readonly="true" />
														&nbsp;
														<a href="javascript:jsFechaNacimiento();"> <IMG
																title="Indicar la fecha" align="middle" border="0"
																src="<%=request.getContextPath()%>/images/calendar.gif">
														</a>
														<span class="Estilo3">*</span>
													</td>
													<td width="12%">
														&nbsp;
													</td>
													<td width="21%">
														&nbsp;
													</td>
													<td width="14%">
														&nbsp;
													</td>
													<td width="21%">
														&nbsp;
													</td>
												</tr>
												<tr>
													<td width="10%" class="datos">
														R.F.C.
														<br>
														<span class="Campo">XXXXAAMMDDXXX</span>
													</td>
													<td width="22%">
														<html:text property="txtCliRfc" styleId="txtCliRfc"
															maxlength="13" readonly="true" />
													</td>
													<td width="14%" class="datos">
														Lugar de Nacimiento
													</td>
													<td width="21%">
														<html:select property="cboLugNacimiento"
															styleId="cboLugNacimiento" style="Width:165px;"
															onchange="jsVerificaLugarNacimiento(cboLugNacimiento.value,'cboNacionalidad');"
															onblur="calcularCurp(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtCliRfc.value,frmDatosGralesAval.cboSexo.value,frmDatosGralesAval.cboLugNacimiento.value, 'txtCurp');">
															<html:optionsCollection property="listEdoNac"
																label="nombre" value="valor" />
														</html:select>
														<span class="Estilo3">*</span>
													</td>
													
													<td class="datos">
														Sexo
													</td>
													<td>
														<html:select property="cboSexo" styleId="cboSexo"
															style="Width:140px;"
															onblur="calcularCurp(frmDatosGralesAval.txtNombre.value, frmDatosGralesAval.txtPaterno.value, frmDatosGralesAval.txtMaterno.value, frmDatosGralesAval.txtCliRfc.value,frmDatosGralesAval.cboSexo.value,frmDatosGralesAval.cboLugNacimiento.value, 'txtCurp');">
															<html:option value="">Seleccione</html:option>
															<html:option value="M">Masculino</html:option>
															<html:option value="F">Femenino</html:option>
														</html:select>
														<span class="Estilo3">*</span>
													</td>
													
													
												</tr>
												<tr>
													<td width="12%" class="datos">
														CURP
													</td>
													<td width="21%">
														<html:text property="txtCurp" styleId="txtCurp"  size="25"
															maxlength="18" onkeypress="keyPressStr2(1);" onblur="jsCurpValida();" />
													<span class="Estilo3"> *</span>		
													</td>
													
													
													
													
													<td class="datos">
														Estado Civil
													</td>
													<td>
														<html:select property="cboEdoCivil" styleId="cboEdoCivil"
															style="Width:225px;">
															<html:optionsCollection property="listEdoCiv"
																label="nombre" value="valor" />
														</html:select>
														<span class="Estilo3">*</span>
													</td>
													<td class="datos">
														Nacionalidad
													</td>
													<td>
														<html:select property="cboNacionalidad" styleId="cboNacionalidad"
															style="Width:165px;" title="Nacionalidad">
															<html:optionsCollection property="listNacio"
																label="nombre" value="valor" />
														</html:select>
													</td>
												</tr>
												<tr>
													<td class="datos">
														Email
													</td>
													<td>
														<html:text property="txtEmail" size="30"
															styleId="txtEmail" maxlength="100"
															onblur="isEmailAddress(txtEmail);" />
													</td>
													<td class="datos">
														Grado Maximo de Estudios
													</td>
													<td>
														<html:select property="cboEstudios" styleId="cboEstudios"
															style="Width:165px;">
															<html:optionsCollection property="listaStudy"
																label="nombre" value="valor" />
														</html:select>
														<span class="Estilo3">*</span>
													</td>
													<td class="datos">
														Dependientes (Incluyendo el cliente)
													</td>
													<td>
														<html:text property="txtDependientes"
															styleId="txtDependientes" size="5" maxlength="2"
															onkeypress="KeyPressNum(0,0,this);"
															onblur="jsValidarAnios(this);" />
														<span class="Estilo3">*</span>
													</td>
												</tr>
												<tr>
													<td class="datos">
														Situaci&oacute;n Vivienda
													</td>
													<td>
														<html:select property="cboTipoCasa" styleId="cboTipoCasa"
															style="Width:150px;">
															<html:optionsCollection property="listSitViven"
																label="nombre" value="valor" />
														</html:select>
														<span class="Estilo3">*</span>
													</td>
													<td>
														A&ntilde;os de residencia
													</td>
													<td>
														<html:text property="txtAniosResidencia" size="5"
															styleId="txtAniosResidencia" maxlength="2"
															onkeypress="KeyPressNum(0,0,this);"
															onblur="jsValidaAnioResidencia(this,true)" />
														<span class="Estilo3">*</span>
													</td>
													<td class="datos">
														Parentesco
													</td>
													<td>
														<html:select property="cboParentesco"
															styleId="cboParentesco" onchange="" style="Width:170px;">
															<html:optionsCollection property="listaParentescos"
																label="nombre" value="valor" />
														</html:select>
														<span class="Estilo3">*</span>
													</td>
												</tr>
												<tr>
													<td colspan="3" class="datos">
														¿Ocupa o ha ocupado durante los &uacute;ltimos 6 años
														alg&uacute;n cargo en la funci&oacute;n p&uacute;blica?
													</td>
													<td>
														<html:select property="cboVcargoPublico"
															styleId="cboVcargoPublico3" onchange="jsVcargo()"
															style="Width:140px;">
															<html:option value="N">No</html:option>
															<html:option value="S">Si</html:option>
														</html:select>
														<span class="Estilo3">*</span>
													</td>
													<td class="datos">
														Cargo
													</td>
													<td>
														<html:text property="txtCargoPublico"
															disabled="${frmDatosGralesAval.cboVcargoPublico == 'N'}"
															styleId="txtCargoPublico" maxlength="80"
															title="Cargopublico" onkeypress="keyPressStr2(1)" />
													</td>
												</tr>

												<tr>
													<td colspan="6" width="100%">
												<div id="direccionAnte">
												<div id="panel">	
	                  	                        <table width="100%" height="100%"  border="0" cellpadding="0" cellspacing="0" align="center" id="tbDomAnt" style="display:none;">

															<tr>
																<td class="SubTit" colspan="6">
																	Direcci&oacute;n Anterior
																</td>
															</tr>
															<tr>
																<td width="7%">
																	&nbsp;
																</td>
																<td width="25%">
																	&nbsp;
																</td>
																<td width="7%">
																	&nbsp;
																</td>
																<td width="60%">
																	&nbsp;
																</td>
															</tr>
															<tr>
																<td>
																	&nbsp;
																</td>
																<td class="datos" align="left">
																	<strong>Tipo:</strong>
																</td>
																<td class="datos" align="left">
																	<strong>Nombre:</strong>
																</td>
															</tr>
															<tr>
																<td>
																	Calle
																</td>
																<td>
																	<html:select property="cboCalleAnt"
																		styleId="cboCalleAnt" title="Opci&oacute;n de Calle">
																		<html:optionsCollection property="listaCalles"
																			label="nombre" value="valor" />
																	</html:select>
																	<span class="Estilo3">*</span>
																</td>
																<td colspan="2">
																	<html:text property="txtCalleAnt" styleId="txtCalleAnt"
																		size="30" maxlength="30" title="Calle"
																		onkeypress="keyPressStr2(1);" />
																	<span class="Estilo3">*</span>
																</td>
															</tr>
															<tr>
																<td width="">
																	&nbsp;
																</td>
															</tr>
															<tr>
																<td>
																	No. Ext
																</td>
																<td>
																	<html:text property="txtNoExtAnt" size="15"
																		styleId="txtNoExtAnt" maxlength="30"
																		onkeypress="keyPressStr2(1);" />
																	<span class="Estilo3">*</span>
																	<br>
																</td>
																<td>
																	No. Int
																</td>
																<td>
																	<html:text property="txtNoIntAnt" size="15"
																		styleId="txtNoIntAnt" maxlength="30"
																		onkeypress="keyPressStr2(1);" />
																	<br>
																</td>
															</tr>
															<tr>
																<td>
																	CP
																	<br>
																</td>
																<td>
																	<html:text property="txtCPAnt" styleId="txtCPAnt"
																		size="6" maxlength="5"
																		onkeypress="return KeyPressNum(0,0,this)"
																		onblur="if (jsVerficaCeros(this)){ jsValidarCodigoPostal(this,frmDatosGralesAval.cboEstadoAnt, frmDatosGralesAval.cboCiudadAnt, frmDatosGralesAval.cboColoniaAnt); }" />
																	<span class="Estilo3">*</span>
																	<br>
																</td>
																<td>
																	Estado
																	<br>
																</td>
																<td>
																	<html:select property="cboEstadoAnt"
																		styleId="cboEstadoAnt" style="Width:165px;">
																		<html:optionsCollection property="listEdoOld"
																			label="nombre" value="valor" />
																	</html:select>
																</td>
															</tr>
															<tr>
																<td>
																	Ciudad
																	<br>
																</td>
																<td>
																	<html:select property="cboCiudadAnt"
																		styleId="cboCiudadAnt" onchange=""
																		style="Width:200px;">
																		<html:optionsCollection property="listCdOld"
																			label="nombre" value="valor" />
																	</html:select>																	
																</td>
																<td>
																	Colonia
																	<br>
																</td>
																<td>
																	<html:select property="cboColoniaAnt"
																		styleId="cboColoniaAnt" onchange=""
																		style="Width:230px;">
																		<html:optionsCollection property="listColOld"
																			label="nombre" value="valor" />
																	</html:select>
																	<span class="Estilo3">*</span>
																	<br>
																</td>
															</tr>
						  <tr> <!--  va adentro de la ventanita -->
						  <td width="30%">
						  <div align="left">
						  <botonTag:boton action="Guardar Direccion Anterior"
							    		  call="JavaScript:jsGuardar(true);"
										  id="btnGuardarDireccion"/>
	   					  </div>
						  </td>
						  </tr>	
															<tr>
																<td width="">
																	&nbsp;
																</td>
															</tr>
														</table>
													</td>
												</tr>
												</div>
												</div>
												<tr>
													<td colspan="6">
														<table width="100%" border="0" cellpadding="0"
															cellspacing="0" align="center" id="tbDom">
															<tr>
																<td class="SubTit" colspan="6">
																	Direcci&oacute;n Actual
																</td>
															</tr>
															<tr>
																<td width="7%">
																	&nbsp;
																</td>
																<td width="25%">
																	&nbsp;
																</td>
																<td width="7%">
																	&nbsp;
																</td>
																<td width="60%">
																	&nbsp;
																</td>
															</tr>
															<tr>
																<td>
																	&nbsp;
																</td>
																<td class="datos" align="left">
																	<strong>Tipo:</strong>
																</td>
																<td class="datos" align="left">
																	<strong>Nombre:</strong>
																</td>
									<td width="60%" align="center">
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
															</tr>
															<tr>
																<td class="datos">
																	Calle
																</td>
																<td>
																	<html:select property="cboCalle" styleId="cboCalle"
																		title="Opci&oacute;n de Calle">
																		<html:optionsCollection property="listaCalles"
																			label="nombre" value="valor" />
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
																<td>
																	&nbsp;
																</td>
															</tr>
															<tr>
																<td class="datos">
																	No. Ext
																</td>
																<td>
																	<html:text property="txtNoExt" size="15"
																		styleId="txtNoExt" maxlength="30"
																		onkeypress="keyPressStr2(1);" />
																	<span class="Estilo3">*</span>
																</td>
																<td class="datos">
																	No. Int
																</td>
																<td>
																	<html:text property="txtNoInt" size="15"
																		styleId="txtNoInt" maxlength="30"
																		onkeypress="keyPressStr2(1);" />
																</td>
															</tr>
															<tr>
																<td class="datos">
																	CP
																</td>
																<td>
																	<html:text property="txtCP" size="6" maxlength="5"
																		onkeypress="return KeyPressNum(0,0,this)"
																		onblur="if (jsVerficaCeros(this)){ jsValidarCodigoPostal(this,frmDatosGralesAval.cboEstado, frmDatosGralesAval.cboCiudad, frmDatosGralesAval.cboColonia); }" />
																	<span class="Estilo3">*</span>
																</td>
																<td class="datos">
																	Estado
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
																	Ciudad
																</td>
																<td>
																	<html:select property="cboCiudad" styleId="cboCiudad"
																		onchange="" style="Width:200px;">
																		<html:optionsCollection property="listCd"
																			label="nombre" value="valor" />
																	</html:select>																	
																</td>
																<td class="datos">
																	Colonia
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
																<td>
																	&nbsp;
																</td>
															</tr>
														</table>
													</td>
												</tr>												
												<tr>
													<td class="SubTit" colspan="6">
														Telefonos
													</td>
												</tr>
												<tr>
													<td>
														&nbsp;
													</td>
												</tr>
												<tr>
													<td colspan="6">
														<table width="50%" align="left">
															<tr>
																<td width="40%" class="datos">
																	<div align="left">
																		<strong>Tipo:</strong>
																	</div>
																</td>
																<td width="20%" align="left" class="datos">
																	<strong>Lada:</strong>
																</td>
																<td width="5%" class="etiqueta">
																	&nbsp;
																</td>
																<td width="35%" align="left" class="datos">
																	<strong>N&uacute;mero:</strong>
																</td>
															</tr>
															<tr>

																<td class="datos">
																	<div align="left">
																		Casa
																	</div>
																</td>
																<td align="left">
																	<html:text property="txtLada1" size="5" title="Lada"
																		maxlength="3" onkeypress="KeyPressNum(0,0,this);"
																		onblur="jsVerficaCeros(this);" />
																	<span class="Estilo3">*</span>
																</td>
																<td align="left">
																	-
																</td>
																<td align="left">
																	<html:text property="txtTelefono1" size="20"
																		title="Telefono" maxlength="8"
																		onkeypress="KeyPressNum(0,0,this);"
																		onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel(1);}" />
																	<span class="Estilo3">*</span>
																</td>
															</tr>
															<tr>
																<td>
																	<div align="left">
																		<html:select property="cboTipoTel2"
																			styleId="cboTipoTel2" style="Width:150px;">
																			<html:optionsCollection property="listaTeles"
																				label="nombre" value="valor" />
																		</html:select>
																	</div>
																</td>
																<td align="left">
																	<html:text property="txtLada2" size="5" title="Lada"
																		maxlength="3" onkeypress="KeyPressNum(0,0,this);"
																		onblur="jsVerficaCeros(this);" />
																</td>
																<td>
																	<div align="left">
																		-
																	</div>
																</td>
																<td>
																	<div align="left">
																		<html:text property="txtTelefono2" size="20"
																			title="Telefono" maxlength="8"
																			onkeypress="KeyPressNum(0,0,this);"
																			onblur="if (jsVerficaCeros(this)) jsValidaLongitudTel(2);" />
																	</div>
																</td>
															</tr>
															<tr>
																<td class="datos">
																	<div align="left">
																		Fax
																	</div>
																</td>
																<td>
																	<div align="left">
																		<html:text property="txtLadaFax" size="5" title="Lada"
																			maxlength="3" onkeypress="KeyPressNum(0,0,this);"
																			onblur="jsVerficaCeros(this);" />
																	</div>
																</td>
																<td>
																	<div align="left">
																		-
																	</div>
																</td>
																<td>
																	<div align="left">
																		<html:text property="txtTelefonoFax" size="20"
																			title="Telefono" maxlength="8"
																			onkeypress="KeyPressNum(0,0,this);"
																			onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel(3);}" />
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
										<td width="95%">
											&nbsp;
										</td>
										<td width="5%">
											<a href="javaScript: jsGuardar(false)">
												<div align="center">
													<img src="<%=request.getContextPath()%>/images/save.png"
														width="24" height="24" border="0">
												</div>
												<div align="center">
													GUARDAR DATOS
												</div> </a>
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		<!-- Parametros utilizados para validaciones -->
		<html:hidden property="idProsOper" styleId="idProsOper" />
		<html:hidden property="idPersona" styleId="idPersona" />
		<html:hidden property="idPersonaAval" styleId="idPersonaAval" />
		<html:hidden property="nowDate" />
		<html:hidden property="op" />
	</html:form>
	</div>
</body>
</html:html>
