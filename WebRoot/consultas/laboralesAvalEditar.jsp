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
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" />
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/scripts/catalogos/ventanasApertura.js"></script>
<script src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'></script>


<script>


function jsValidaAntEmpleo(){
	
	if (siafaForm.txtAntigLaboralAnio.value != ""){
	    var anios = siafaForm.txtAntigLaboralAnio.value;
	    var mesess = siafaForm.txtAntigLaboral.value;
	}
}



	function jsValidaMeses(){
		if(document.getElementById('txtAntigLaboral').value>12){
			document.getElementById('txtAntigLaboral').value = 11;
		}
	}

	

function isMin(fContra) {
		  
		  var dContra = fContra.value.split("/");
		  	
		  if(siafaForm.txtInicioLaboral.value == "")
		  {
			 	
		     alert("Verificar inicio laboral.");
		     siafaForm.txtInicioLaboral.value = "";
		     siafaForm.txtContratoActual.value = "";
		     siafaForm.txtAntigLaboral.value = "";
		     jsValidaAntEmpleo();
		     return false;
		  }
		  
		  var dIniLab = siafaForm.txtInicioLaboral.value.split("/");
		
		  var yContra =dContra[2] + dContra[1] + dContra[0];
		  var yIniLab =dIniLab[2] + dIniLab[1] + dIniLab[0];
		  
		  if(yContra < yIniLab)
		  {
			  
			 
		     alert("Verificar inicio de contrato.");
		     fContra.value="";
		     siafaForm.txtAntigLaboral.value = "";
		     jsValidaAntEmpleo();
		     return false;
		  }
		  
		  calcularAniosMesesDias(); 
		  return true;
}

function validate_fecha(fecha){
    var patron=new RegExp("^(19|20)+([0-9]{2})([-])([0-9]{1,2})([-])([0-9]{1,2})$");
 
    if(fecha.search(patron)==0)
    {
        var values=fecha.split("-");
        if(isValidDate(values[2],values[1],values[0]))
        {
            return true;
        }
    }
    return false;
}

function isValidDate(day,month,year){
    var dteDate;
    month=month-1;
    dteDate=new Date(year,month,day);
    return ((day==dteDate.getDate()) && (month==dteDate.getMonth()) && (year==dteDate.getFullYear()));
}

function calcularAniosMesesDias(){
	
	fechaGeneral = document.getElementById("txtContratoActual").value;
	
	anioZ = fechaGeneral.substring(6, 10);
	mesZ  = fechaGeneral.substring(3, 5);
	diaZ  = fechaGeneral.substring(0, 2);
	
	var fecha=anioZ+"-"+mesZ+"-"+diaZ;
	if(validate_fecha(fecha)==true){
	    var values=fecha.split("-");
        var dia = values[2];
        var mes = values[1];
        var ano = values[0];
 
        var fecha_hoy = new Date();
        var ahora_ano = fecha_hoy.getYear();
        var ahora_mes = fecha_hoy.getMonth()+1;
        var ahora_dia = fecha_hoy.getDate();
 
        var edad = (ahora_ano + 1900) - ano;
        if ( ahora_mes < mes )
        {
            edad--;
        }
        if ((mes == ahora_mes) && (ahora_dia < dia))
        {
            edad--;
        }
        if (edad > 1900)
        {
            edad -= 1900;
        }
 
        var meses=0;
        if(ahora_mes>mes)
            meses=ahora_mes-mes;
        if(ahora_mes<mes)
            meses=12-(mes-ahora_mes);
        if(ahora_mes==mes && dia>ahora_dia)
            meses=11;
 
        var dias=0;
        if(ahora_dia>dia)
            dias=ahora_dia-dia;
        if(ahora_dia<dia)
        {
            ultimoDiaMes=new Date(ahora_ano, ahora_mes, 0);
            dias=ultimoDiaMes.getDate()-(dia-ahora_dia);
        }
        
        
		if(edad>100){
			
		   document.siafaForm.txtAntigLaboralAnio.value = 0;
		   document.siafaForm.txtAntigLaboralAnio.focus();  
		   document.siafaForm.txtAntigLaboral.value = meses;
		   document.siafaForm.txtAntigLaboral.focus();  
		}else{
			
		   document.siafaForm.txtAntigLaboralAnio.value = edad;
		   document.siafaForm.txtAntigLaboralAnio.focus();  
		   document.siafaForm.txtAntigLaboral.value = meses;
		   document.siafaForm.txtAntigLaboral.focus();  
		}
		
		
    }else{
		alert("Fecha Incorrecta");
    }
}




function jsVerificarF5(){
	var tecla=window.event.keyCode;
	if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
	}
}


function jsGuardarLaborales() {

if(	document.getElementById('cboProfesion').value == '' ||
	document.getElementById('txtInicioLaboral').value == '' ||
	document.getElementById('txtContratoActual').value == '' ||
	document.getElementById('cboEmpleoInegi').value == '' ||
	document.getElementById('cboActividadCnbv').value == '' ||
	document.getElementById('cboTipoContrato').value == '' ||
	document.getElementById('txtEmpresa').value == '' ||
	document.getElementById('txtPuesto').value == '' ||
	document.getElementById('cboGiroEmpresa').value == '' ||
	document.getElementById('txtActEmpresa').value == '' ||
	document.getElementById('txtAntigLaboral').value == '' ||
	document.getElementById('txtAntigLaboralAnio').value == ''
){
		alert("Ingrese todos los datos");	
}else{
			document.getElementById('cboProfesion').value;
			document.getElementById('txtInicioLaboral').value;
			document.getElementById('txtContratoActual').value;
			document.getElementById('cboEmpleoInegi').value;
			document.getElementById('cboActividadCnbv').value;
			document.getElementById('cboTipoContrato').value;
			document.getElementById('txtEmpresa').value;
			document.getElementById('txtPuesto').value;
			document.getElementById('cboGiroEmpresa').value;
			document.getElementById('txtActEmpresa').value;
			document.getElementById('txtAntigLaboral').value;
			document.getElementById('txtAntigLaboralAnio').value;
			document.getElementById('cboClienteEmpleado').value;
			document.getElementById('cboColonia').value;
			document.getElementById('txtCP').value;
			document.getElementById('cboEstado').value;
			document.getElementById('cboCiudad').value;
			document.getElementById("op").value="ActualizarLaboral";
			jsQuitaComas();
			document.forms[0].submit();
}
		
		
}


	function jsIngresosBrutos(){
		
		if(document.getElementById('brutosTxt').value == null || document.getElementById('brutosTxt').value == ""){
			alert("Ingrese un monto para actualizar el Importe Bruto");	
		}else{
			document.getElementById('brutosTxt').value;
			document.getElementById('netoTxt').value;
			document.getElementById('variableTxt').value;
			document.getElementById('otrosIngresosTxt').value;
			document.getElementById('ingresoOtroConceptoTxt').value;
			document.getElementById('ingresoBienRaizOtroConceptoTxt').value;

			document.getElementById("op").value="ActualizarBrutos";
			jsQuitaComas();
			document.forms[0].submit();
			
			
		}
		jsPonComas();
	}

function jsQuitaComas(){
	     siafaForm.brutosTxt.value = strQuitaComas(siafaForm.brutosTxt.value);
	     siafaForm.netoTxt.value = strQuitaComas(siafaForm.netoTxt.value);
	     siafaForm.variableTxt.value = strQuitaComas(siafaForm.variableTxt.value);
	     siafaForm.otrosIngresosTxt.value = strQuitaComas(siafaForm.otrosIngresosTxt.value);

  }

 function jsPonComas(){
     siafaForm.brutosTxt.value = strPonComas(siafaForm.brutosTxt.value);
     siafaForm.netoTxt.value = strPonComas(siafaForm.netoTxt.value);
     siafaForm.variableTxt.value = strPonComas(siafaForm.variableTxt.value);
     siafaForm.otrosIngresosTxt.value = strPonComas(siafaForm.otrosIngresosTxt.value);
     
  }

 function js_Load() {
	Habilitacombo(document.siafaForm.cboEstado, false);
	Habilitacombo(document.siafaForm.cboCiudad, false);
	
 }

</script>
</head>
<body onLoad="iniciaMascara();js_Load();"  onKeyDown="javascript:jsVerificarF5()" >
	<botonTag:maskDiv/>
	<div id="divBody">

<html:form method="POST" action="/LaboralesAvalEditarAction" >
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
  	<tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center">Edicion de Datos Laborales para AVAL</td>
          </tr>
          <tr>
				<td class="Estilo3" align="left">
					<logic:messagesPresent>
						<html:messages id="message">
							<bean:write name="message" />
						</html:messages>
					</logic:messagesPresent>
				</td>
			</tr>
			<tr>
				<td class="mensaje" align="left">
					<logic:messagesPresent message="true">
						<html:messages id="message" message="true">
							<bean:write name="message" />
						</html:messages>
					</logic:messagesPresent>
				</td>
	    </table>
  	  </td>
  	</tr>
  </table>
  <br>
  
  
  
  <table width="95%" border="0" align="center">
  
							  <tr>
							  <td class="LabelRed">
							  <nested:write name="siafaForm"  property="mensajeLaborales"  />
							  </td>
							  </tr>
							  
							<tr>
								<td>
									<table width="100%" border="0" align="center">
										<tr>
											<td>
												<table width="100%" border="0" cellpadding="0" cellspacing="0">
													
												   <tr>
													<td>Brutos:</td><td><html:text name="siafaForm" property="brutosTxt" styleId="brutosTxt" styleClass="input-upper" size="10" maxlength="80"  onkeypress="return KeyPressNum2(10,2,this)"
							                            onfocus="this.value=strQuitaComas(this.value)"  onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" /></td>
												   </tr>
												   <tr>
												   <td>Neto:</td><td><html:text name="siafaForm" property="netoTxt" styleId="netoTxt" styleClass="input-upper" size="10" maxlength="80" onkeypress="return KeyPressNum2(10,2,this)"
							                            onfocus="this.value=strQuitaComas(this.value)"  onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" /></td>
												   </tr>
												   <tr>
												   <td>Variable:</td><td><html:text name="siafaForm" property="variableTxt" styleId="variableTxt" styleClass="input-upper" size="10" maxlength="80" onkeypress="return KeyPressNum2(10,2,this)"
							                            onfocus="this.value=strQuitaComas(this.value)"  onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" /></td>
												   <td>
												   <html:text name="siafaForm" property="ingresoBienRaizOtroConceptoTxt" 
												   styleId="ingresoBienRaizOtroConceptoTxt" styleClass="input-upper" size="10" 
												   maxlength="80" onkeypress="keyPressStr2(1);" />
												   </td>
												   </tr>
												   <tr>
												   <td>Otros Ingresos:</td><td><html:text name="siafaForm" property="otrosIngresosTxt" styleId="otrosIngresosTxt" styleClass="input-upper" size="10" maxlength="80" onkeypress="return KeyPressNum2(10,2,this)"
							                            onfocus="this.value=strQuitaComas(this.value)"  onblur="jsValidaNegativo(this); this.value=strPonComas(this.value);" /></td>
												   <td>
												   <html:text name="siafaForm" property="ingresoOtroConceptoTxt" 
												   styleId="ingresoOtroConceptoTxt" styleClass="input-upper" size="10" 
												   maxlength="80" onkeypress="keyPressStr2(1);" />
												   </td>
													</tr>
													<tr>
													 <td>
													<html:button property="btnSearch" value="Guardar" styleClass="boton"  onclick="jsIngresosBrutos();"/>
													  </td>
													</tr>	
													
												    </table>
											</td>
										</tr>

										<tr>
											<td class="SubTit">
												empleos
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%" align="center" border="0"
													cellpadding="0" cellspacing="0">
													
													<tr height="21">
														<td width="160" class="datos">
															Profesion
															:
														</td>
														<td>
															<html:select property="cboProfesion" styleId="cboProfesion"
																styleClass="input-upper" style="Width:225px;"
																title="Profesión">
																<html:optionsCollection property="listaStudy"
																	label="nombre" value="valor" />
															</html:select>
															<span class="Estilo3">*</span>
														</td>
													</tr>
													<tr height="21">
														<td class="datos">
															Inicio Laboral
															:
														</td>
														<td>
															<html:text property="txtInicioLaboral"
																styleClass="input-upper" maxlength="10"
																title="Inicio Laboral"
																
																readonly="true" />
															 
															<a
																href="javascript:MuestraCalendario(document.siafaForm.txtInicioLaboral,'<%=request.getContextPath()%>/general/','false');
                      document.siafaForm.txtInicioLaboral.focus()">
																<IMG border="0"m
																	src="<%=request.getContextPath()%>/images/calendar.gif">
															</a>
															<span class="Estilo3">*</span>
														</td>
													</tr>
													
													
													<tr>
													<td class="datos">
													Empleo INEGI :
													</td>
													<td>
															<html:select property="cboEmpleoInegi" styleId="cboEmpleoInegi"
																styleClass="input-upper" style="Width:225px;"
																title="Profesión">
																<html:optionsCollection property="listaEmpleoInegi"
																	label="nombre" value="valor" />
															</html:select>
															<span class="Estilo3">*</span>
													</td>
													</tr>
													
													<tr>
													<td class="datos">
													Actividad Cnbv :
													</td>
													<td>
															<html:select property="cboActividadCnbv" styleId="cboActividadCnbv"
																styleClass="input-upper" style="Width:225px;"
																title="Profesión">
																<html:optionsCollection property="listaActividadCnbv"
																	label="nombre" value="valor" />
															</html:select>
															<span class="Estilo3">*</span>
													</td>
													</tr>
													

													<tr>
													<td class="datos">
													Empleado CIGrupo :
													</td>
													<td>
															<html:select property="cboClienteEmpleado" styleClass="input-upper" style="Width:225px;"
																title="Profesión"  styleId="cboClienteEmpleado">
																<html:optionsCollection property="listaClienteEmpleado"
																	label="nombre" value="valor" />
															</html:select>
													</td>
													</tr>
													
													
												</table>
											</td>
										</tr>
										
										<tr>
											<td class="SubTit">
												empleo actual
											</td>
										</tr>
										<tr>
											<td>
												<table width="100%" align="center" border="0"
													cellpadding="0" cellspacing="0">
													<tr>
														<td height="24" width="170px" class="datos">
															Fecha del contrato Actual
															:
														</td>
														<td colspan="4">
															<table width="100%" align="left" border="0"
																cellpadding="0" cellspacing="0">
																<tr>
																	<td>
																		<html:text property="txtContratoActual" styleId="txtContratoActual"  maxlength="13"
																			title="Contrato Actual"
																			onfocus="isMin(this)"
																			readonly="true" styleClass="input-upper" />
																		 
																		<a
																			href="javascript:MuestraCalendario
																			(document.siafaForm.txtContratoActual,'<%=request.getContextPath()%>/general/','false');
			                      								document.siafaForm.txtContratoActual.focus()">
																			<IMG border="0"
																				src="<%=request.getContextPath()%>/images/calendar.gif">
																		</a>
																		<span class="Estilo3">*</span>
																	</td>
																	
																</tr>
															</table>
														</td>
													</tr>
													<tr>
														<td height="24" width="170px" valign="top" class="datos">
															tipo contrato
															:
														</td>
														<td colspan="3">
															<span class="etiquetaprinc"> <html:select
																	property="cboTipoContrato" styleClass="input-upper"
																	style="Width:145px;" title="Tipo Contrato">
																	<html:optionsCollection property="listaContra"
																		label="nombre" value="valor" />
																</html:select> </span>
															<span class="Estilo3">*</span>
														</td>
													</tr>
													<tr>
														<td height="24" width="170px" class="datos">
															Puesto
															:
														</td>
														<td colspan="3">
															<html:text property="txtPuesto" styleClass="input-upper"
																maxlength="35" size="40" title="Puesto"
																onkeypress="keyPressStr2(1);" />
															<span class="Estilo3">*</span>
														</td>
													</tr>
													<tr>
														<td height="24" width="170px" class="datos">
															Empresa 
															:
														</td>
														<td colspan="3">
															<html:text property="txtEmpresa" styleClass="input-upper"
																maxlength="45" size="50" title="Empresa"
																onkeypress="keyPressStr2(1);" />
															<span class="Estilo3">*</span>
														</td>
													</tr>
													<tr>
														<td height="24" width="170px" valign="top" class="datos">
															Giro
															:
														</td>
														<td colspan="3">
															<span class="etiquetaprinc"> <html:select
																	property="cboGiroEmpresa" title="Giro de la Empresa"
																	styleClass="input-upper" styleClass="input-upper"
																	style="Width:260px;">
																	<html:optionsCollection property="listaActs"
																		label="nombre" value="valor" />
																</html:select> </span>
															<span class="Estilo3">*</span>
														</td>
													</tr>
													
													
													<tr>
													<td class="datos">
													Sector de Empresa: 
													</td>
													<td>
															<html:select property="cboSectorEmpresa"
																styleClass="input-upper" style="Width:225px;"
																title="Profesión">
																<html:optionsCollection property="listaSectorEmpresa"
																	label="nombre" value="valor" />
															</html:select>
															<span class="Estilo3">*</span>
													</td>
													</tr>
													
													
													<tr>
														<td height="24" width="170px" class="datos">
															actividad
															:
														</td>
														<td colspan="3">
															<html:text property="txtActEmpresa" size="34"
																styleClass="input-upper" maxlength="45" size="50"
																title="Actividad Principal"
																onkeypress="keyPressStr2(1);" />
															<span class="Estilo3">*</span>
														</td>
													</tr>
													<tr>
														<td width="170px" class="datos">
															Email 
															:
														</td>
														<td align="left">
															<html:text property="txtEmail" styleClass="input-upper" styleId="txtEmail"
																maxlength="60" title="Email" size="24"
																onblur="isEmailAddress(txtEmail);" />
														
														</td>
														<td width="170px" class="datos">
															pagina web
															:
														</td>
														<td valign="top" align="left">
															http://
															<html:text property="txtWeb" styleClass="input-upper"
																size="38" maxlength="60" title="Página Web"
																onblur="jsInitWeb(txtWeb);" />
														</td>
													</tr>
													<tr>
	<td height="24" class="datos">
		Antiguedad Empleo
		:
	</td>
	<td >
		<html:text property="txtAntigLaboralAnio" styleId="txtAntigLaboralAnio"
			styleClass="input-upper" maxlength=""
			title="Antigüedad Empleo" size="4"
			onfocus="jsValidaAntEmpleo()" />
		<span class="Estilo3">*</span>
		  Años
	</td>
	
	<td height="24" class="datos">
	</td>
	<td>
		<html:text property="txtAntigLaboral" styleId="txtAntigLaboral"
			styleClass="input-upper" maxlength=""
			title="Antigüedad Empleo" size="4"
			onfocus="jsValidaAntEmpleo();jsValidaMeses();"
			/>
		<span class="Estilo3">*</span>
		Meses
		(en caso de ser menor o igual a 1 año, capturar empleo anterior) 
	</td>




	</tr>
													
													
	<tr>
	  <td class="datos">
		 Nombre del jefe inmediato (si tiene menos de un año en el empleo actual).
	  </td>
	  <td>
			<html:text property="nombreJefeInmediato" styleClass="input-upper"
		maxlength="35" size="40" title="nombreJefeInmediato"
		onblur="jsValidarNombreJefe();" 
		onkeypress="keyPressStr2(1);" />
		
	  </td>
	</tr>												
												</table>
											</td>
										</tr>

										<tr>
											<td class="SubTit">
												Domicilio del Empleo Actual
												<span class="Estilo3">*</span>
											</td>
										</tr>
										
										
										<tr>
											<td>
												<table width="100%" border="0" cellpadding="0"
													cellspacing="0" align="center" id="tbDom">
													<tr>
														<td width="7%">
															 
														</td>
														<td class="datos" align="left" width="25%" valign="top">
															<strong>Calle
															</strong>
														</td>
														<td class="datos" align="left" width="7%" valign="top">
															<strong>Nombre</strong>
														</td>
													</tr>
													<tr>
														<td class="datos">
															calle
														</td>
														<td>
															<html:select property="cboCalle" styleId="cboCalle"
																styleClass="input-upper" title="Opción de Calle">
																<html:optionsCollection property="listaCalles"
																	label="nombre" value="valor" />
															</html:select>
															<span class="Estilo3">*</span>
															<br>
														</td>
														<td valign="middle" colspan="2" align="left">
															<html:text property="txtCalle" styleId="txtCalle"
																styleClass="input-upper" size="28" maxlength="60"
																onkeypress="keyPressStr2(1);" />
															<span class="Estilo3">*</span>
														</td>
													</tr>
													<tr>
														<td class="datos">
															no ext
														</td>
														<td>
															<html:text property="txtNoExt" size="15"
																styleClass="input-upper" styleId="txtNoExt"
																maxlength="30" onkeypress="keyPressStr2(1);" />
															<span class="Estilo3">*</span>
														</td>
														<td class="datos">
															no int
														</td>
														<td>
															<html:text property="txtNoInt" size="15"
																styleClass="input-upper" styleId="txtNoInt"
																maxlength="30" onkeypress="keyPressStr2(1);" />
														</td>
													</tr>
													<tr>
														<td class="datos">
															CP:
														</td>
														<td>
															<html:text property="txtCP" styleId="txtCP" size="6" maxlength="5"
																styleClass="input-upper"
																onkeypress="return KeyPressNum(0,0,this)"
																onblur="if (jsVerficaCeros(this)){ jsValidarCodigoPostal(this,siafaForm.cboEstado, siafaForm.cboCiudad, siafaForm.cboColonia); }" />
															<span class="Estilo3">*</span>
														</td>
														<td class="datos">
															Estado
														</td>
														<td>
															<html:select property="cboEstado" styleId="cboEstado"
																onchange="" style="Width:165px;"
																styleClass="input-upper">
																<html:optionsCollection property="listEdo"
																	label="nombre" value="valor" />
															</html:select>
														</td>
													</tr>
													<tr>
														<td class="datos">
															Ciudad:
														</td>
														<td>
															<html:select property="cboCiudad" styleId="cboCiudad"
																onchange="" style="Width:200px;"
																styleClass="input-upper">
																<html:optionsCollection property="listCd" label="nombre"
																	value="valor" />
															</html:select>
														</td>
														<td class="datos">
															colonia
														</td>
														<td>
															<html:select property="cboColonia" styleId="cboColonia"
																onchange="" style="Width:220px;"
																styleClass="input-upper">
																<html:optionsCollection property="listCol"
																	label="nombre" value="valor" />
															</html:select>
															<span class="Estilo3">*</span>
														</td>
													</tr>
													
												</table>
											</td>
										</tr>
										
										<tr>
										
										</tr>
										
										<tr>
										
										</tr>

										
										<tr>
											
										</tr>
										
										
										<tr>
											<td class="SubTit" colspan="6">
												empleo actual
												<span class="Estilo3">*</span>
											</td>
										</tr>
										<tr>
											<td colspan="6">
												<table width="500px" align="left">
													<tr>
														<td class="datos">
															<div align="center">
																 
															</div>
														</td>
														<td align="center" class="datos">
															lada
														</td>
														<td class="etiqueta">
															 
														</td>
														<td align="center" class="datos">
															numero
														</td>
														<td align="center">
															 
														</td>
														<td class="datos">
															<div align="center">
																ext
															</div>
														</td>
													</tr>
													<tr>
														<td valign="middle">
															<div align="left">
																oficina
															</div>
														</td>
														<td align="left" valign="top">
															<table>
																<tr>
																	<td>
																		<html:text property="txtLada1" maxlength="3"
																			title="Lada" size="5"
																			onkeypress="KeyPressNum(0,0,this);"
																			onblur="jsVerficaCeros(this)"
																			styleClass="input-upper" />
																	</td>
																	<td>
																		<span class="Estilo3">*</span>
																	</td>
																</tr>
															</table>
														</td>
														<td align="center" valign="top">
															-
														</td>
														<td align="left" valign="top">
															<table>
																<tr>
																	<td>
																		<html:text property="txtTelefono1" size="20"
																			maxlength="8" size="20" title="Número  de Telefonico"
																			onkeypress="KeyPressNum(0,0,this);"
																			onblur="jsVerficaCeros(this);jsValidaLongitudTel(1);"
																			styleClass="input-upper" />
																	</td>
																	<td>
																		<span class="Estilo3">*</span>
																	</td>
																</tr>
															</table>
														</td>
														<td align="center" valign="top">
															-
														</td>
														<td class="etiqueta" valign="top">
															<div align="center">
																<html:text property="txtExtension1" maxlength="5"
																	title="Extensión" size="10"
																	onkeypress="KeyPressNum(0,0,this);"
																	onblur="jsVerficaCeros(this)" styleClass="input-upper" />
															</div>
														</td>
													</tr>
													<tr>
														<td>
															<div align="left">
																fax
															</div>
														</td>
														<td width="8%">
															<div align="left">
																<html:text property="txtLada2" maxlength="3"
																	title="Lada" size="5"
																	onkeypress="KeyPressNum(0,0,this);"
																	onblur="jsVerficaCeros(this)" styleClass="input-upper" />
															</div>
														</td>
														<td width="4%">
															<div align="center">
																-
															</div>
														</td>
														<td width="14%">
															<div align="left">
																<html:text property="txtTelefono2" maxlength="8"
																	title="Telefono" size="20"
																	onkeypress="KeyPressNum(0,0,this);"
																	onblur="jsVerficaCeros(this); jsValidaLongitudTel(2);"
																	styleClass="input-upper" />
															</div>
														</td>
														<td align="center">
															-
														</td>
														<td class="etiqueta">
															<div align="center">
																<html:text property="txtExtension2" maxlength="5"
																	title="Ext" size="10"
																	onkeypress="KeyPressNum(0,0,this);"
																	onblur="jsVerficaCeros(this)" styleClass="input-upper" />
															</div>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td>
												<table width="95%" height="54">
													<tr>
														<td>
														<html:button property="btnSearch" value="Guardar" styleClass="boton"  onclick="jsGuardarLaborales();"/>
														</td>
													</tr>
												</table>
											</td>
										</tr>
									</table>
								</td>
							</tr>
						</table>

  <html:hidden name="siafaForm" property="op" styleId="op"/>
  <html:hidden name="siafaForm" property="idProsOper" styleId="idProsOper"/>
  <html:hidden name="siafaForm" property="cboEstado" styleId="cboEstado"/>
  
</html:form>
</div>

</body>
</html:html>
