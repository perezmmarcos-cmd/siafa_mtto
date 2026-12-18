<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>


<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/grid.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/RowEditor.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/PagingStore.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/utilerias.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Format.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Date.js"></script>
<script type="text/javascript"  src="<%=request.getContextPath()%>/scripts/util.js"></script>

<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/interface/seguros.js'>
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/engine.js'>
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/util.js'>
</script>

<link rel="stylesheet" type="text/css" media="all"
	href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css"
	title="Aqua" />
<script type="text/javascript"
	src="<%=request.getContextPath()%>/media/calendar/calendar.js">
</script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js">
</script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js">
</script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/scripts/util.js">
</script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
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

function jsLoad(){

	//jsChangeTipoContacto();
	//alert(frmConsultaCampania.detEmailSeguimiento.value);
	var elemento = document.getElementById('dvEnviarMail');
	
	if(frmConsultaCampania.detEmailSeguimiento.value ==''){
		frmConsultaCampania.rbTipoCorreo[0].checked = true;
		frmConsultaCampania.rbTipoCorreo[1].checked = false;
		
		elemento.style.display="none";
	}else{
		frmConsultaCampania.rbTipoCorreo[0].checked = false;
		frmConsultaCampania.rbTipoCorreo[1].checked = true;
		elemento.style.display="block";
	}
	
	if(frmConsultaCampania.enviado.value =='S'){
		//alert(frmConsultaCampania.msg.value);
		parent.windMostrar.hide();
		parent.jsLimpiar();
	}
	
	jsValidaDependientes();
	//jsChangeEstatus(document.getElementById('cboEstatusSeguimiento'));
	var option =document.getElementById('cboEstatusSeguimiento');
		if(option.value == "1" ||option.value == ""){//si  acepto , setea el motivo  
		document.getElementById('cboMotivoRechazo').value = '';
		jsOcultaMotivoRechazo();
	}else{
		jsMuestraMotivoRechazo();
	}
}
function jsEnviaCorreo(){
	frmConsultaCampania.op.value = 	'EnviarCorreo';
	frmConsultaCampania.submit();  	
	
}
function jsMuestraPolizaEmision(){
	//surl2 =frmConsultaCampania.urlPoliza.value;
	var url = frmConsultaCampania.urlPoliza.value;
	if(url ==' '){
		alert('No se cuenta con el pdf de la poliza');
		return;
	}
	window.open(url,"","menubar=NO,resizable=YES,toolbar=NO,location=NO");
}
function jsmuestraTablaAmort(){
	url = "/siafa/AmortizaVigentePDF.do?idOper="+frmConsultaCampania.idOper.value;		
	window.open(url,"","menubar=NO,resizable=YES,toolbar=YES,location=NO");
} 
	
function jsChangeEmail(obj){ 
	if(isEmailAddress(obj)== false){
		return;
	}
	var elemento = document.getElementById('dvEnviarMail');
	elemento.style.display="none";
}
function jsValidaDependientes(){
	var valorContactado = document.getElementById('cboContactado').value ;
	//alert(valorContactado )
	if(document.getElementById('cboContactado').value == 1){//
		jsMuestraEstatusPol();
		jsMuestraMotivoRechazo();
	}else{
		jsOcultaEstatusPol();
		jsOcultaMotivoRechazo();
	}
}
function jsOcultaEstatusPol (){
	var elemEtiqEstatus = document.getElementById('dvEtiqEstatus');
	var elemEstatus = document.getElementById('dvEstatus');
	var elemEtiqEstatNo = document.getElementById('dvEtiqEstatusNo');
	var elemEstatusNo = document.getElementById('dvEstatusNo');
	
<%--	document.getElementById('cboEstatusSeguimiento').value = '-1';--%>
	elemEtiqEstatus.style.display="none";
	elemEstatus.style.display="none";
	elemEtiqEstatNo.style.display="block";
	elemEstatusNo.style.display="block";
}
function jsOcultaMotivoRechazo(){
	var elemMotivo = document.getElementById('dvMotivo');
	var elemEtiqMotiv = document.getElementById('dvEtiqMotivo');
	
	var elemMotivoNo = document.getElementById('dvMotivoNo');
	var elemEtiqMotNo = document.getElementById('dvEtiqMotivoNo');
	
<%--	document.getElementById('cboMotivoRechazo').value = '-1';		--%>
	elemMotivo.style.display="none";
	elemEtiqMotiv.style.display="none";
	
	elemMotivoNo.style.display="block";
	elemEtiqMotNo.style.display="block";
}


function jsMuestraEstatusPol (){
	var elemEtiqEstatus = document.getElementById('dvEtiqEstatus');
	var elemEstatus = document.getElementById('dvEstatus');
	var elemEtiqEstatNo = document.getElementById('dvEtiqEstatusNo');
	var elemEstatusNo = document.getElementById('dvEstatusNo');
	
<%--	document.getElementById('cboEstatusSeguimiento').value = '-1';--%>
	elemEtiqEstatus.style.display="block";
	elemEstatus.style.display="block";
	elemEtiqEstatNo.style.display="none";
	elemEstatusNo.style.display="none";
}
function jsMuestraMotivoRechazo(){
	var elemMotivo = document.getElementById('dvMotivo');
	var elemEtiqMotiv = document.getElementById('dvEtiqMotivo');
	var elemMotivoNo = document.getElementById('dvMotivoNo');
	var elemEtiqMotNo = document.getElementById('dvEtiqMotivoNo');
	
<%--	document.getElementById('cboMotivoRechazo').value = '-1';		--%>
	elemMotivo.style.display="block";
	elemEtiqMotiv.style.display="block";
	
	elemMotivoNo.style.display="none";
	elemEtiqMotNo.style.display="none";
}
function jsChangeContactado(option){	//alert(option.value);
	if(option.value!='')
		seguros.consultarCatTipoContacto(option.value, 	function(dwrs) {fillClaveDescripcionSelect(dwrs, 'cboTipoContacto');});
	else
		seguros.consultarCatTipoContacto('-99', 	function(dwrs) {fillClaveDescripcionSelect(dwrs, 'cboTipoContacto');});
	//alert(document.getElementById('cboTipoContacto').value);
	
	jsOcultaEstatusPol();
	jsOcultaMotivoRechazo();
	//alert(document.getElementById('cboEstatusSeguimiento').value  + ':'+	document.getElementById('cboMotivoRechazo').value );
	
}
function jsChangeTipoContacto(){
	var valorContactado = document.getElementById('cboContactado').value;
	
	if(valorContactado=='2' ||valorContactado=='3' ){	
		document.getElementById('cboEstatusSeguimiento').value = '-1';
		//document.getElementById('cboMotivoRechazo').value = '-1';
		jsChangeEstatus(document.getElementById('cboEstatusSeguimiento'));
		jsOcultaEstatusPol();
		jsOcultaMotivoRechazo();
	}else{
		jsMuestraEstatusPol();
<%--		jsMuestraMotivoRechazo();--%>
//alert(document.getElementById('cboEstatusSeguimiento').value  + ':'+	document.getElementById('cboMotivoRechazo').value );
	}
}
function jsChangeEstatus(option){	
	
	if(option.value == "1" ||option.value == ""){//si  acepto , setea el motivo  
		document.getElementById('cboMotivoRechazo').value = '';
		jsOcultaMotivoRechazo();
	}else{
		jsMuestraMotivoRechazo();
	}
		if(option.value != ""){
			seguros.consultarCatMotivos(option.value, function(dwrs) {
					fillClaveDescripcionSelect(dwrs, 'cboMotivoRechazo');
				});
		}//alert('valor combo motivo:' + document.getElementById('cboMotivoRechazo').value);
		
}

function jsSubmit(op){  
  	frmConsultaCampania.op.value = op;
	/*alert(document.getElementById('cboContactado').value +":"+
		document.getElementById('cboTipoContacto').value+":"+
		document.getElementById('cboEstatusSeguimiento').value+":"+
		document.getElementById('cboMotivoRechazo').value
		);
	*/
  	if(op=='GuardarDatos'){
  		if(!frmConsultaCampania.rbTipoCorreo[0].checked &&!frmConsultaCampania.rbTipoCorreo[1].checked){
  			alert('Debe especificar una direccion de correo');
  			return;
  		}
  		if(frmConsultaCampania.rbTipoCorreo[0].checked){
  			if(frmConsultaCampania.detEmailOriginal.value ==''){//si no hay correo de captura valida si existe el de solicitud
  				alert('No hay direccion de correo de cliente, debe capturar una');
  				return;
  			}else{
  				var guardar = confirm("Desea guardar la direccion: " +frmConsultaCampania.detEmailOriginal.value );
				if(!guardar)
					return;
				else{
					frmConsultaCampania.detEmailSeguimiento.value = frmConsultaCampania.detEmailOriginal.value;
				}
  			}
  		}
  		if(frmConsultaCampania.rbTipoCorreo[1].checked){
	  		if(frmConsultaCampania.detEmailSeguimiento.value ==''){
				alert('Debe capturar una direccion de correo');
				return;
	  		}
  		}
  		
  	}else{  	//alert(frmConsultaCampania.cboContactado.value);
	  	if(frmConsultaCampania.cboContactado.value =='-1' ||
	  			frmConsultaCampania.cboContactado.value ==''){
			alert('Debe indicar si fue contactado o no');
	  		return;
		}
		if (frmConsultaCampania.cboTipoContacto.value =='-1'||
  			frmConsultaCampania.cboTipoContacto.value ==''){
  			alert('Debe indicar el tipo de contacto');
  			return;
	  	}
	  	
	  	//alert(frmConsultaCampania.cboEstatusSeguimiento.value);
//		if(frmConsultaCampania.cboEstatusSeguimiento.value =='-1'||
//				frmConsultaCampania.cboEstatusSeguimiento.value ==''){
//			alert('Debe indicar el estatus de seguimiento');
//	  		return;
//		}
		
		//alert(frmConsultaCampania.cboMotivoRechazo.value);
//		if(frmConsultaCampania.cboEstatusSeguimiento.value !='1'){
//			if(frmConsultaCampania.cboMotivoRechazo.value == '-1'||
//					frmConsultaCampania.cboMotivoRechazo.value == ''){
//				alert('Debe indicar el motivo de rechazo');
//		  		return;
//			}
//		}
	}
  	frmConsultaCampania.submit();  
}

</script>
</head>
<body onLoad="jsLoad();" onKeyDown="javascript:jsVerificarF5()">


<div id="divBody">
<html:form method="POST" action="/ConsultaCampaniaSeguros" >
	<div style="visibility:hidden;" id="ventana"></div>
  	<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
  		<tr>
  			<td>
  				<table width="100%" border="0" align="center">
					<tr>
						<td class="LabelRed" align="center" height="20">
							<DIV id="Msjs">
								<bean:write name="frmConsultaCampania" property="msg" />
							</DIV>
						</td>
					</tr>
				</table>
  			</td>
  		</tr>
  	</table>
  	<br>
  	<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    	<tr>
			<td class="SubTit" colspan="3">
				<bean:message key="detalleCampania.titulo"/>
			</td>
		</tr>
		<tr>
			<td colspan="3">&nbsp;	</td>
		</tr>
		<tr>
			<td width="46%">
				<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center" id="tbDatosGen">
					<tr>
						<td class="datos" width="35%">
							<bean:message key="detalleCampania.nomb.Cliente"/>
						</td>
						<td width="75%" align="left">
							<bean:write name="frmConsultaCampania" property="detNombre"/>&nbsp;
						</td>
					</tr>
					<tr>
						<td class="datos" width="35%">
							<bean:message key="detalleCampania.credito"/> 
						</td>
						<td width="75%" align="left">
							<bean:write name="frmConsultaCampania" property="detContrato"/>&nbsp;
						</td>
					</tr>
					<tr>
						<td class="datos" width="35%">
							<bean:message key="detalleCampania.tipo.Poliza"/> 
						</td>
						<td width="75%" align="left">
							<bean:write name="frmConsultaCampania" property="detTipoPoliza"/>&nbsp;
						</td>
					</tr>
					<tr>
						<td class="datos" width="35%">
							<bean:message key="detalleCampania.poliza.Actual"/> 
						</td>
						<td width="75%" align="left">
							<bean:write name="frmConsultaCampania" property="detPolizaActual"/>&nbsp;
						</td>
					</tr>
					<tr>
						<td class="datos" width="35%">
							<bean:message key="detalleCampania.poliza.Anterior"/> 
						</td>
						<td width="75%" align="left">
							<bean:write name="frmConsultaCampania" property="detPolizaAnterior"/>&nbsp;
						</td>
					</tr>
					<tr>
						<td class="datos" width="35%">
							<bean:message key="detalleCampania.inicio.Vig"/> 
						</td>
						<td width="75%" align="left">
							<bean:write name="frmConsultaCampania" property="detInicioVig"/>&nbsp;
						</td>
					</tr>
					<tr>
						<td class="datos" width="35%">
							<bean:message key="detalleCampania.finVig"/> 
						</td>
						<td width="75%" align="left">
							<bean:write name="frmConsultaCampania" property="detFinVig"/>&nbsp;
						</td>
					</tr>
					<tr>
						<td class="datos" width="35%">
							<bean:message key="detalleCampania.mensualidadActual"/> 
						</td>
						<td width="75%" align="left">
							<bean:write name="frmConsultaCampania" property="detMensualidadAnt"/>&nbsp;
						</td>
					</tr>
					<tr>
						<td class="datos" width="35%">
							<bean:message key="detalleCampania.mensualidadNueva"/> 
						</td>
						<td width="75%" align="left">
							<bean:write name="frmConsultaCampania" property="detMensualidadNueva"/>&nbsp;
						</td>
					</tr>
				</table>
			</td>
			<td width="20%" valign="top">
				<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center" id="tbCombos">
					<tr>
						<td class="datos" width="20%">
							<bean:message key="detalleCampania.contactado"/> 
						</td>
					</tr>
					<tr>
						<td width="20%">
							<html:select property="cboContactado" 
							styleId="cboContactado" 
							title="Fue contactado" onchange="jsChangeContactado(this)">
<%--								<html:option key="---- Selecccionar ----" value=""></html:option>--%>
								<html:optionsCollection property="lstContactado" label="descripcion" value="clave" />
							</html:select>
							<br>
						</td>
					</tr>
					<tr>
						<td class="datos" width="20%">
							<bean:message key="detalleCampania.tipo.Contacto"/> 
						</td>
					</tr>
					<tr>
						<td width="20%">
							<html:select property="cboTipoContacto" styleId="cboTipoContacto" title=" "
							onchange="jsChangeTipoContacto()">
								<html:optionsCollection property="lstTipoContacto" label="descripcion" value="clave" />
							</html:select>
							<br>
						</td>
					</tr>
					<tr>
						<td class="datos" width="20%">
							<div id="dvEtiqEstatus" style="display: block;">
								<bean:message key="detalleCampania.estatus.Poliza"/>
							</div>
							<div id="dvEtiqEstatusNo" style="display: none;">
								&nbsp;
							</div> 
						</td>
					</tr>
					<tr>
						<td width="20%">
							<div id="dvEstatus" style="display: block;">
								<html:select property="cboEstatusSeguimiento" 
											styleId="cboEstatusSeguimiento" 
											title="Fue contactado" onchange="jsChangeEstatus(this)">
	<%--								<html:option key="" value="---- Selecccionar ----"></html:option>--%>
									<html:optionsCollection property="lstEstatusSeguimiento" label="descripcion" value="clave" />
								</html:select>
							</div>
							<div id="dvEstatusNo" style="display: none;">
								&nbsp;
							</div> 
							<br>
						</td>
					</tr>
					<tr>
						<td class="datos" width="20%">
						<div id="dvEtiqMotivo" style="display: block;">
							<bean:message key="detalleCampania.motivo"/>
						</div> 
						<div id="dvEtiqMotivoNo" style="display: none;">
							&nbsp;
						</div> 
						</td>
					</tr>
					<tr>
						<td width="20%">
						<div id="dvMotivo" style="display: block;">
								<html:select property="cboMotivoRechazo" styleId="cboMotivoRechazo" title=" ">
									<html:optionsCollection property="lstMotivoRechazo" label="descripcion" value="clave" />
								</html:select>
								<br>
						</div>
						<div id="dvMotivoNo" style="display: none;">
							&nbsp;
						</div> 
						</td>
					</tr>
				</table>
			</td>
			<td width="34%" valign="top">
				<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center" id="tbObs">
					<tr height="50%">
						<td width="100%" class="datos">
							<bean:message key="detalleCampania.observaciones"/>
						</td>
					</tr>
					<tr height="50%">
						<td width="100%">
							<html:textarea rows="7" cols="35" name="frmConsultaCampania" property="detObservaciones">
							</html:textarea>
						</td>
					</tr>
				</table>
				<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center" id="tbObs">					
				
				</table>
			</td>
		</tr>
    	<tr>
    	<td>
    	</td>
    </tr>
    <tr>
	    <td>
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr >
				<td width="25%" align="left">
					<a href="#" type="button" class="boton" id="controlador" onclick="jsMuestraPolizaEmision();" >Ver Poliza</a>
				</td>
				<td width="75%" align="left">
					<a href="#" type="button" class="boton" id="controlador" onclick="jsmuestraTablaAmort()" >Ver Tabla</a>
				</td>
			</tr>
			</table>
	    </td>
	    <td colspan="2" align="right">
	    	<table width="100%" border="0" cellspacing="0" cellpadding="0">
	    		<tr>
					<td width="25%" align="left">
						<html:radio property="rbTipoCorreo"  styleId="rbTipoCorreo" value="1"/>
						<bean:message key="detalleCampania.correo.Originacion"/>
					</td>
					<td width="50%" align="left">
					<bean:write name="frmConsultaCampania" property="detEmailOriginal"/>&nbsp;
					</td>
					<td width="25%">&nbsp;
<%--					Enviar Correo--%>
					</td>
				</tr>
				<tr>
					<td width="25%" align="left">
					<html:radio property="rbTipoCorreo"  styleId="rbTipoCorreo" value="2"/>
						<bean:message key="detalleCampania.correo.Electronico"/>
					</td>
					<td width="50%" align="left">
						<html:text name="frmConsultaCampania" size="40" property="detEmailSeguimiento" onchange="jsChangeEmail(this);"></html:text>
					</td>
					<td width="25%">
						<a href="#" type="button" class="boton" id="controlador" onclick="jsSubmit('GuardarDatos')" >Guardar Datos</a>	
					</td>
				</tr>            
	    	</table>
	    </td>
	    <td>
	    </td>
    </tr>
	<tr height="25">
      		<td colspan="1" align="right">
      			<a href="#" type="button" class="boton" id="controlador" onclick="jsSubmit('Guardar')" >Guardar</a>
      		</td>
      		<td colspan="2" align="right">
      			<div id="dvEnviarMail" style="display: none;">
      				<a href="#" type="button" class="boton" id="controlador" onclick="jsEnviaCorreo()" >Enviar Correo</a>
      			</div>
      			
      		</td>
      	</tr>
  	<html:hidden property="op" styleId="op"/>
  	<html:hidden property="cboContactado" styleId="cboContactado"/>
  	<html:hidden property="cboTipoContacto" styleId="cboTipoContacto"/>

	<html:hidden property="idPoliza" styleId="idPoliza"/>
	<html:hidden property="detNombre" styleId="detNombre"/>
	<html:hidden property="detContrato" styleId="detContrato"/>
	<html:hidden property="detTipoPoliza" styleId="detTipoPoliza"/>
	<html:hidden property="detPolizaActual" styleId="detPolizaActual"/>
	<html:hidden property="detPolizaAnterior" styleId="detPolizaAnterior"/>
	<html:hidden property="detInicioVig" styleId="detInicioVig"/>
	<html:hidden property="detFinVig" styleId="detFinVig"/>
	<html:hidden property="detMensualidadAnt" styleId="detMensualidadAnt"/>
	<html:hidden property="detMensualidadNueva" styleId="detMensualidadNueva"/>
	<html:hidden property="detEmailOriginal" styleId="detEmailOriginal"/>
	<html:hidden property="urlPoliza" styleId="urlPoliza"/>
	<html:hidden property="idOper" styleId="idOper"/>
	<html:hidden property="enviado" styleId="enviado"/>
	<html:hidden property="msg" styleId="msg"/>	  	
</table>
</html:form>
</div>
</body>
</html>
