<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 

<script type='text/javascript' src='<%=request.getContextPath()%>/scripts/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
  
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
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

function jsConsultaContrato(){
	if(document.getElementById("numeroContrato").value == "" ){
		alert("Ingrese el numeroContrato...");
	}else{
		document.getElementById("numeroContrato").value;
		document.getElementById("op").value="consultaContrato";
		mostrarMascara();
		document.forms[0].submit();
	}
}	

function jsConsultarErrores(){
	document.getElementById("op").value="consultarArchivoErrores";
	mostrarMascara();
	document.forms[0].submit();
}

function jsMuestraError(idCargaArchivo, nombreArchivo){
	var url = "<%=request.getContextPath()%>/consultaErroresCargaArchivos.do?";
		url += "op=Listar";
        url += "&idCargaArchivo=" + idCargaArchivo;
        url +="&nombreArchivoEntrada=" + nombreArchivo;
  	window.open(url,"", "menubar=NO,resizable=NO,toolbar=NO,location=NO,width=600,height=550,scrollbars=YES,modal=yes");
  	
}

function jsLimpiar(){
	document.getElementById("fechaCreacionInicio").value= "";
	document.getElementById("fechaCreacionFinal").value= "";
	document.getElementById("nombreArchivoEntrada").value= ""; 
	
}

function jsRenovacionVidaIndividualRetro(idOper,idNiveladaRangos,idProsOper){
	
	if(!confirm("Ejecutara la Renovacion Nivelada individual de Seguro Vida ? ")){
		return;
	}
	document.getElementById("idProsOper").value=idProsOper;
	document.getElementById("idOper").value=idOper;
	document.getElementById("idNiveladaRangos").value=idNiveladaRangos;
	document.getElementById("op").value="renovacionIndividualVidaRetro";
	mostrarMascara();
	document.forms[0].submit();
}

function jsRenovacionAutoIndividualRetro(idOper,idNiveladaRangos,idProsOper){
	
	if(!confirm("Ejecutara la Renovacion Nivelada individual de Seguro Auto ? ")){
		return;
	}
	document.getElementById("idProsOper").value=idProsOper;
	document.getElementById("idOper").value=idOper;
	document.getElementById("idNiveladaRangos").value=idNiveladaRangos;
	document.getElementById("op").value="renovacionIndividualAutoRetro";
	mostrarMascara();
	document.forms[0].submit();
}

function jsRenovacionVidaIndividualNormal(idOper,idNiveladaRangos,idProsOper){
	
	if(!confirm("Ejecutara la Renovacion Nivelada individual de Seguro Vida ? ")){
		return;
	}
	document.getElementById("idProsOper").value=idProsOper;
	document.getElementById("idOper").value=idOper;
	document.getElementById("idNiveladaRangos").value=idNiveladaRangos;
	document.getElementById("op").value="renovacionIndividualVidaNormal";
	mostrarMascara();
	document.forms[0].submit();
}

function jsRenovacionAutoIndividualNormal(idOper,idNiveladaRangos,idProsOper){
	
	if(!confirm("Ejecutara la Renovacion Nivelada individual de Seguro Auto ? ")){
		return;
	}
	document.getElementById("idProsOper").value=idProsOper;
	document.getElementById("idOper").value=idOper;
	document.getElementById("idNiveladaRangos").value=idNiveladaRangos;
	document.getElementById("op").value="renovacionIndividualAutoNormal";
	mostrarMascara();
	document.forms[0].submit();
}

function jsEjecutarRetroVidaMasiva(){
	if(!confirm("Ejecutara la Renovacion Nivelada masiva de Seguro Vida ? ")){
		return;
	}
	document.getElementById("op").value="ejecutarMasivoVida";
	mostrarMascara();
	document.forms[0].submit();
}

function jsEjecutarRetroAutoMasiva(){
	if(!confirm("Ejecutara la Renovacion Nivelada masiva de Seguro Auto ? ")){
		return;
	}
	document.getElementById("op").value="ejecutarMasivoAuto"; 
	mostrarMascara();
	document.forms[0].submit();
}


function jsEjecutarVidaMasiva(){
	if(!confirm("Ejecutara la Renovacion Nivelada masiva de Seguro Vida ? ")){
		return;
	}
	document.getElementById("op").value="ejecutarCandidatoMasivoVida";
	mostrarMascara();
	document.forms[0].submit();
}

function jsEjecutarAutoMasiva(){
	if(!confirm("Ejecutara la Renovacion Nivelada masiva de Seguro Auto ? ")){
		return;
	}
	document.getElementById("op").value="ejecutarCandidatoMasivoAuto"; 
	mostrarMascara();
	document.forms[0].submit();
}

function jsActualizarModoAutomaticoVida(){
	if(!confirm("Actualizara el cambio de modo automatico vida ? ")){
		return;
	}
	
	if(document.getElementById("numeroContrato").value == "" ){
		alert("Ingrese el numeroContrato...");
	}else{
		document.getElementById("numeroContrato").value;
		document.getElementById("op").value="actualizarModoAutomaticoVida"; 
		document.forms[0].submit();
	}
}

function jsActualizarModoAutomaticoAuto(){
	if(!confirm("Actualizara el cambio de modo automatico auto ? ")){
		return;
	}
	
	if(document.getElementById("numeroContrato").value == "" ){
		alert("Ingrese el numeroContrato...");
	}else{
		document.getElementById("numeroContrato").value;
		document.getElementById("op").value="actualizarModoAutomaticoAuto"; 
		document.forms[0].submit();
	}
}

function jsExportarExternasInactivasVida(){
	document.getElementById("op").value="exportarInactivasVida"; 
	document.forms[0].submit();
}

function jsExportarExternasInactivasAuto(){
	document.getElementById("op").value="exportarInactivasAuto"; 
	document.forms[0].submit();
}

function jsExportarExternasInactivasVidaRetro(){
	document.getElementById("op").value="exportarInactivasVidaRetro"; 
	document.forms[0].submit();
}

function jsExportarExternasInactivasAutoRetro(){
	document.getElementById("op").value="exportarInactivasAutoRetro"; 
	document.forms[0].submit();
}

function jsExportarResidualVida(){
	document.getElementById("op").value="exportarResidualesVida"; 
	document.forms[0].submit();
}

function jsExportarResidualAuto(){
	document.getElementById("op").value="exportarResidualesAuto"; 
	document.forms[0].submit();
}

function jsContingenciaDesactivaVida(){
	document.getElementById("op").value="estatusContingenciaDesactivaVida"; 
	document.forms[0].submit();
}

function jsContingenciaDesactivaAuto(){
	document.getElementById("op").value="estatusContingenciaDesactivaAuto"; 
	document.forms[0].submit();
}

function jsContingenciaExtraVida(){
	document.getElementById("op").value="estatusContingenciaExtraVida"; 
	document.forms[0].submit();
}

function jsContingenciaExtraAuto(){
	document.getElementById("op").value="estatusContingenciaExtraAuto"; 
	document.forms[0].submit();
}

function jsEnvioConsultas(nombreArchivo){
	document.getElementById("nombreArchivoEntrada").value = nombreArchivo;
	window.open("<%=request.getContextPath()%>/ConsultaRenovacionesSeguros.do?op=enviarAccion&nombreArchivoEntrada="+document.getElementById("nombreArchivoEntrada").value,"", "width=1000,height=700,scrollbars=YES,modal=yes");
}

</script>

</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskCobran/>
	<div id="divBody">

<html:form method="POST" action="/RenovacionSegurosNiveladaAction">
		  <table width="100%" border="0" cellspacing="0" cellpadding="0">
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
		    <tr>
				<td class="LabelRedGrande" align="center"> 
						<bean:write name="siafaForm" property="mensajeExito"/>
				</td>
			</tr>
		   </table>


			<table width="100%" align="center" border="0" cellspacing="0"
				cellpadding="0">
				<tr>
					<td class="TitPrinc"><CENTER>Renovacion de Seguros Nivelados</CENTER></td>
				</tr>
				<tr>
					<td height="15px">
					</td>
				</tr>
			</table>
			
 
		    <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
				    <tr>
				      <td class="SubTit" align="left">A.- Consulta de historico de coberturas por contrato</td>
				    </tr>
				    <tr>
						<td height="20px">
						</td>
					</tr>
			</table>
			
			<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
			<tr>
		  		<td class="LabelAzul">* Se consulta por contrato los rangos de coberturas establecidos de origen</td>
		    </tr>
		    
		    <tr>
		  		<td class="LabelAzul">* Se cambia el MODO AUTOMATICO a manual</td>
		    </tr>
			</table>
			
			<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
				    <tr>
				        <td class="datos">
							NUMERO DE CONTRATO: 
							<span class="Estilo3">*</span>
							<html:text  name="siafaForm" property="numeroContrato"	styleId="numeroContrato"  onkeypress="return KeyPressNum(0,0,this)" onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
							<a href="#" type="button" class="boton" id="btnModificar" onclick="jsConsultaContrato()">consultar x contrato</a>
						</td>
				    </tr>
				    <tr>
						<td class="LabelRed">
							<a href="#" type="button" class="boton" id="btnModificar" onclick="jsActualizarModoAutomaticoAuto()">switch modo automatico Auto</a>
							<bean:write name="siafaForm" property="leyendaModoAutomaticoAuto"/>
						</td>
				    </tr>
				    <tr>
				    <td>
				    <BR/>
				    </td>
				    </tr>
				    <tr>
						<td class="LabelRed">
							<a href="#" type="button" class="boton" id="btnModificar" onclick="jsActualizarModoAutomaticoVida()">switch modo automatico Vida</a>
							<bean:write name="siafaForm" property="leyendaModoAutomaticoVida"/>
						</td>						
				    </tr>
				    
				    <tr>
				    <td>
				    <BR/>
				    </td>
				    </tr>
				    
				    <tr>
						<td class="datos">
							<bean:write name="siafaForm" property="estatus"/>
						</td>
				    </tr>
				    <tr>
						<td class="datos">
							<bean:write name="siafaForm" property="tipoPesona"/>
						</td>
				    </tr>
				    <tr>
						<td class="datos">
							<bean:write name="siafaForm" property="fechaFirma"/>
						</td>
				    </tr>
				    <tr>
						<td class="datos">
							<bean:write name="siafaForm" property="contado"/>
						</td>
				    </tr>
				    <tr>
						<td class="LabelAzul">
							 - <bean:write name="siafaForm" property="rangosParametrosDias"/>
						</td>
				    </tr>
			</table>
			
			<logic:equal name="siafaForm" property="determinaContingencia" value="CONTRATO_CON_CONTINGENCIA">
			<table  width="50%" align="center" border="2" bordercolor="#0000">
					<tr>
						<td class="datos">
							<bean:write name="siafaForm" property="determinaContingencia"/>
						</td>
				    </tr>
				    <tr>
				    	<td class="datos">
							Paso 1.- colocar N en rango final
						</td>
						<td class="datos">
							<a href="#" type="button" class="boton" id="btnModificar" onclick="jsContingenciaDesactivaVida()">paso 1 vida</a>
						</td>
						<td class="datos">
							<a href="#" type="button" class="boton" id="btnModificar" onclick="jsContingenciaDesactivaAuto()">paso 1 auto</a>
						</td>
				    </tr>
				    <tr>
				    	<td class="datos">
							Paso 2.- habilitar fecha actual para renovar
						</td>
						<td class="datos">
							<a href="#" type="button" class="boton" id="btnModificar" onclick="jsContingenciaExtraVida()">paso 2 vida</a>
						</td>
						<td class="datos">
							<a href="#" type="button" class="boton" id="btnModificar" onclick="jsContingenciaExtraAuto()">paso 2 auto</a>
						</td>
				    </tr>
			</table>
			</logic:equal>
			
		   <table width="980" align="center" border="0" cellspacing="0" cellpadding="0">
           <tr>
            <td width="50" align="center"></td>
            <td width="1200" class="datos" align="center">
            
                  <display:table
							    name="siafaForm.listaContrato"
							    pagesize="10" 
							    id="identificador"
							    class="EstiloFM"
							    style="Width: 100%;"
							    requestURI="/RenovacionSegurosNiveladaAction.do"
							  	>	
							  	
							  	<c:if test="${identificador.reciboInicial == 1 }" >
							  	
							    <display:column title="Cliente" headerClass="hd11" style="text-align: center; Width:20%; color:red;">
								       		<nested:write name="identificador" property="nombreCliente" />
							    </display:column>

								<display:column title="Control dias" headerClass="hd11" style="text-align: center; Width:10%; color:red;">
							    	<nested:write name="identificador" property="controlRenovacion" />
							    </display:column>
							    <display:column title="Fecha Exigible Inicio" headerClass="hd11" style="text-align: center; Width:10%; color:red;">
							    	<nested:write name="identificador" property="fechaExigibleRangoArranque" format="dd/MM/yyyy"/>
							    </display:column>								    
							    <display:column title="Fecha Exigible Fin" headerClass="hd11" style="text-align: center; Width:10%; color:red;">
							    	<nested:write name="identificador" property="fechaExigibleRangoTermino" format="dd/MM/yyyy" />
							    </display:column>								    
							    <display:column title="Vida monto" headerClass="hd11" style="text-align: center; Width:10%; color:red;">
							    	<nested:write name="identificador" property="montoVida"  format="###,##0.00"/>
							    </display:column>								    
							    <display:column title="Auto monto" headerClass="hd11" style="text-align: center; Width:10%; color:red;">
							    	<nested:write name="identificador" property="montoAuto"  format="###,##0.00"/>
							    </display:column>								    
							    <display:column title="Vida activo" headerClass="hd11" style="text-align: center; Width:5%; color:red;">
							    	<nested:write name="identificador" property="seguroVidaActivo" />
							    </display:column>								    
							    <display:column title="Auto activo" headerClass="hd11" style="text-align: center; Width:5%; color:red;">
							    	<nested:write name="identificador" property="seguroAutoActivo" />
							    </display:column>			
							    <display:column title="P extra vida" headerClass="hd11" style="text-align: center; Width:5%; color:red;">
							    	<nested:write name="identificador" property="polizaExtraVida" />
							    </display:column>								    
							    <display:column title="P extra auto" headerClass="hd11" style="text-align: center; Width:5%; color:red;">
							    	<nested:write name="identificador" property="polizaExtraAuto" />
							    </display:column>						    
							    <display:column title="Contrato" headerClass="hd11" style="text-align: center; Width:10%; color:red;">
							    	<nested:write name="identificador" property="numeroContrato" />
							    </display:column>	
							    
							    </c:if>
							    
							    <c:if test="${identificador.reciboInicial != 1 }" >
							  	
							    <display:column title="Cliente" headerClass="hd11" style="text-align: center; Width:20%">
								       		<nested:write name="identificador" property="nombreCliente" />
							    </display:column>

								<display:column title="Control dias" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="controlRenovacion" />
							    </display:column>
							    <display:column title="Fecha Exigible Inicio" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="fechaExigibleRangoArranque" format="dd/MM/yyyy"/>
							    </display:column>								    
							    <display:column title="Fecha Exigible Fin" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="fechaExigibleRangoTermino" format="dd/MM/yyyy" />
							    </display:column>								    
							    <display:column title="Vida monto" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="montoVida"  format="###,##0.00"/>
							    </display:column>								    
							    <display:column title="Auto monto" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="montoAuto"  format="###,##0.00"/>
							    </display:column>								    
							    <display:column title="Vida activo" headerClass="hd11" style="text-align: center; Width:5%">
							    	<nested:write name="identificador" property="seguroVidaActivo" />
							    </display:column>								    
							    <display:column title="Auto activo" headerClass="hd11" style="text-align: center; Width:5%">
							    	<nested:write name="identificador" property="seguroAutoActivo" />
							    </display:column>			
							    <display:column title="P extra vida" headerClass="hd11" style="text-align: center; Width:5%">
							    	<nested:write name="identificador" property="polizaExtraVida" />
							    </display:column>								    
							    <display:column title="P extra auto" headerClass="hd11" style="text-align: center; Width:5%">
							    	<nested:write name="identificador" property="polizaExtraAuto" />
							    </display:column>						    
							    <display:column title="Contrato" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="numeroContrato" />
							    </display:column>	
							    
							    </c:if>
							    
 					</display:table>

                </td>
              </tr>
              </table>
			
		    <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
				    <tr>
				      <td class="SubTit" align="left">B.- Candidatos a renovacion automatica VIDA y AUTO >>>>>>>>>>>>></td>
				    </tr>
				    <tr>
						<td height="20px">
						</td>
					</tr>
			</table>
			
			<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
			<tr>
		  		<td class="LabelAzul">* Se presentan los contratos que el sistema intentara renovar de forma automatica</td>
		    </tr>
			</table>
			
		  <table width="980" align="center" border="0" cellspacing="0" cellpadding="0">
		     <tr>
				<td height="50" align="left" colspan="5"> 
					<table align="left">
						<tr>
							<td>
							<html:link href="javaScript:jsEjecutarVidaMasiva()" styleClass="boton" styleId="Agregar">
								ejecutar masivo vida
							</html:link>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		    <tr>
				<td height="50" align="left" colspan="5"> 
					<table align="left">
						<tr>
							<td>
							<html:link href="javaScript:jsExportarExternasInactivasVida()" styleClass="boton" styleId="Agregar">
								LAYOUT manual vida
							</html:link>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		   <tr>
            <td width="50" align="center"></td>
            <td width="1200" class="datos" align="center">
            
                  <display:table
							    name="siafaForm.listaCandidatosVida"
							    pagesize="10" 
							    id="identificador"
							    class="EstiloFM"
							    style="Width: 100%;"
							    requestURI="/RenovacionSegurosNiveladaAction.do"
							  	>	
							    <display:column title="Cliente" headerClass="hd11" style="text-align: center; Width:20%">
								       		<nested:write name="identificador" property="nombreCliente" />
							    </display:column>

								<display:column title="Control dias" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="controlRenovacion" />
							    </display:column>
							    <display:column title="Fecha Exigible Inicio" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="fechaExigibleRangoArranque" format="dd/MM/yyyy"/>
							    </display:column>								    
							    <display:column title="Fecha Exigible Fin" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="fechaExigibleRangoTermino" format="dd/MM/yyyy"/>
							    </display:column>								    
							    <display:column title="Vida monto" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="montoVida"  format="###,##0.00"/>
							    </display:column>								    
							    <display:column title="Vida activo" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="seguroVidaActivo" />
							    </display:column>					
							    <display:column title="Contrato" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="numeroContrato" />
							    </display:column>	
							    <display:column title="MODO VIDA" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="modoRenovacionAutomaticoVida" />
							    </display:column>	
							    <logic:equal name="siafaForm" property="visibleRenovacionIndividualNivelada" value="ACTIVO">	
								    <display:column title="Renovar Vida" headerClass="hd11" style="text-align: center; Width:10%">
										<html:link href="javaScript:jsRenovacionVidaIndividualNormal('${identificador.idOper}','${identificador.idNiveladaRangos}','${identificador.idProsOper}')">
											<img src="<%=request.getContextPath()+"/images/addedit.png"%>"  width="18px" height="12px"/>
										</html:link>
									</display:column>
							    </logic:equal>	    
 					</display:table>

                </td>
              </tr>
              </table>
              
           <table width="980" align="center" border="0" cellspacing="0" cellpadding="0">
           	<tr>
				<td height="50" align="left" colspan="5"> 
					<table align="left">
						<tr>
							<td>
							<html:link href="javaScript:jsEjecutarAutoMasiva()" styleClass="boton" styleId="Agregar">
								ejecutar masivo auto
							</html:link>
							</td>
						</tr>
					</table>
				</td>
			</tr>
             <tr>
				<td height="50" align="left" colspan="5"> 
					<table align="left">
						<tr>
							<td>
							<html:link href="javaScript:jsExportarExternasInactivasAuto()" styleClass="boton" styleId="Agregar">
								LAYOUT manual auto
							</html:link>
							</td>
						</tr>
					</table>
				</td>
			</tr>
           <tr>
            <td width="50" align="center"></td>
            <td width="1200" class="datos" align="center">
            
                  <display:table
							    name="siafaForm.listaCandidatosAuto"
							    pagesize="10" 
							    id="identificador"
							    class="EstiloFM"
							    style="Width: 100%;"
							    requestURI="/RenovacionSegurosNiveladaAction.do"
							  	>	
							    <display:column title="Cliente" headerClass="hd11" style="text-align: center; Width:20%">
								       		<nested:write name="identificador" property="nombreCliente" />
							    </display:column>

								<display:column title="Control dias" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="controlRenovacion" />
							    </display:column>
							    <display:column title="Fecha Exigible Inicio" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="fechaExigibleRangoArranque" format="dd/MM/yyyy"/>
							    </display:column>								    
							    <display:column title="Fecha Exigible Fin" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="fechaExigibleRangoTermino" format="dd/MM/yyyy"/>
							    </display:column>								    
							    <display:column title="Auto monto" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="montoAuto"  format="###,##0.00"/>
							    </display:column>								    
							    <display:column title="Auto activo" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="seguroAutoActivo" />
							    </display:column>
							    <display:column title="Contrato" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="numeroContrato" />
							    </display:column>	
							    <display:column title="MODO AUTO" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="modoRenovacionAutomaticoAuto" />
							    </display:column>	
							    <logic:equal name="siafaForm" property="visibleRenovacionIndividualNivelada" value="ACTIVO">	
								    <display:column title="Renovar Auto" headerClass="hd11" style="text-align: center; Width:10%">
										<html:link href="javaScript:jsRenovacionAutoIndividualNormal('${identificador.idOper}','${identificador.idNiveladaRangos}','${identificador.idProsOper}')">
											<img src="<%=request.getContextPath()+"/images/addedit.png"%>"  width="18px" height="12px" />
										</html:link>
									</display:column>
							    </logic:equal>							    
 					</display:table>

                </td>
              </tr>
              </table>
     
     
     		 <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
				    <tr>
				      <td class="SubTit" align="left">C.- Candidatos a renovacion retroactiva VIDA y AUTO</td>
				    </tr>
				    <tr>
						<td height="20px">
						</td>
					</tr>
			</table>
		   
		    <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
			<tr>
		  		<td class="LabelAzul">* Se presentan los contratos que el sistema NO RENOVO por validaciones</td>
		    </tr>
			</table>

   
  			<table width="980" align="center" border="0" cellspacing="0" cellpadding="0">
  			<tr>
				<td height="50" align="left" colspan="5"> 
					<table align="left">
						<tr>
							<td>
							<html:link href="javaScript:jsEjecutarRetroVidaMasiva()" styleClass="boton" styleId="Agregar">
								ejecutar retroactivo masivo vida
							</html:link>
							</td>
						</tr>
					</table>
				</td>
			</tr>
			<tr>
				<td height="50" align="left" colspan="5"> 
					<table align="left">
						<tr>
							<td>
							<html:link href="javaScript:jsExportarExternasInactivasVidaRetro()" styleClass="boton" styleId="Agregar">
								LAYOUT manual vida
							</html:link>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		   <tr>
            <td width="50" align="center"></td>
            <td width="1200" class="datos" align="center">
            
                  <display:table
							    name="siafaForm.listaRetroactivosVida"
							    pagesize="10" 
							    id="identificador"
							    class="EstiloFM"
							    style="Width: 100%;"
							    requestURI="/RenovacionSegurosNiveladaAction.do"
							  	>	
							    <display:column title="Cliente" headerClass="hd11" style="text-align: center; Width:20%">
								       		<nested:write name="identificador" property="nombreCliente" />
							    </display:column>

								<display:column title="Control dias" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="controlRenovacion" />
							    </display:column>
							    <display:column title="Fecha Exigible Inicio" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="fechaExigibleRangoArranque" format="dd/MM/yyyy"/>
							    </display:column>								    
							    <display:column title="Fecha Exigible Fin" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="fechaExigibleRangoTermino" format="dd/MM/yyyy"/>
							    </display:column>								    
							    <display:column title="Vida monto" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="montoVida"  format="###,##0.00"/>
							    </display:column>								    
							    <display:column title="Vida activo" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="seguroVidaActivo" />
							    </display:column>								    
							    <display:column title="Contrato" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="numeroContrato" />
							    </display:column>	
							    <display:column title="MODO VIDA" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="modoRenovacionAutomaticoVida" />
							    </display:column>				    
							    <display:column title="Renovar Vida" headerClass="hd11" style="text-align: center; Width:10%">
									<html:link href="javaScript:jsRenovacionVidaIndividualRetro('${identificador.idOper}','${identificador.idNiveladaRangos}','${identificador.idProsOper}')">
										<img src="<%=request.getContextPath()+"/images/addedit.png"%>"  width="18px" height="12px"/>
									</html:link>
								</display:column>
							    
 					</display:table>

                </td>
              </tr>
              </table>



			<table width="980" align="center" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td height="50" align="left" colspan="5"> 
					<table align="left">
						<tr>
							<td>
							<html:link href="javaScript:jsEjecutarRetroAutoMasiva()" styleClass="boton" styleId="Agregar">
								ejecutar retroactivo masivo auto
							</html:link>
							</td>
						</tr>
					</table>
				</td>
			</tr>
			<tr>
				<td height="50" align="left" colspan="5"> 
					<table align="left">
						<tr>
							<td>
							<html:link href="javaScript:jsExportarExternasInactivasAutoRetro()" styleClass="boton" styleId="Agregar">
								LAYOUT manual auto
							</html:link>
							</td>
						</tr>
					</table>
				</td>
			</tr>
	       <tr>
            <td width="50" align="center"></td>
            <td width="1200" class="datos" align="center">
            
                  <display:table
							    name="siafaForm.listaRetroactivosAuto"
							    pagesize="10" 
							    id="identificador"
							    class="EstiloFM"
							    style="Width: 100%;"
							    requestURI="/RenovacionSegurosNiveladaAction.do"
							  	>	
							    <display:column title="Cliente" headerClass="hd11" style="text-align: center; Width:20%">
								       		<nested:write name="identificador" property="nombreCliente" />
							    </display:column>

								<display:column title="Control dias" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="controlRenovacion" />
							    </display:column>
							    <display:column title="Fecha Exigible Inicio" headerClass="hd11" style="text-align: center; Width:10%" >
							    	<nested:write name="identificador" property="fechaExigibleRangoArranque" format="dd/MM/yyyy"/>
							    </display:column>								    
							    <display:column title="Fecha Exigible Fin" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="fechaExigibleRangoTermino" format="dd/MM/yyyy"/>
							    </display:column>								    
							    <display:column title="Auto monto" headerClass="hd11" style="text-align: center; Width:10%" >
							    	<nested:write name="identificador" property="montoAuto" format="###,##0.00"/>
							    </display:column>								    
							    <display:column title="Auto activo" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="seguroAutoActivo" />
							    </display:column>								    
							    <display:column title="Contrato" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="numeroContrato" />
							    </display:column>	
							    <display:column title="MODO AUTO" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="modoRenovacionAutomaticoAuto" />
							    </display:column>								    
							    <display:column title="Renovar Auto" headerClass="hd11" style="text-align: center; Width:10%">
									<html:link href="javaScript:jsRenovacionAutoIndividualRetro('${identificador.idOper}','${identificador.idNiveladaRangos}','${identificador.idProsOper}')">
										<img src="<%=request.getContextPath()+"/images/addedit.png"%>"  width="18px" height="12px" />
									</html:link>
								</display:column>
							    
 					</display:table>

                </td>
              </tr>
              </table>

	
	
	
	    <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td class="SubTit" align="center">D.- Bitacora de Errores Renovacion Nivelada</td>
		    </tr>
		    <tr>
				<td height="20px">
				</td>
			</tr>
		</table>
     
     
	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td align="left">
					<table width="75%" border="0" cellspacing="0" cellpadding="0">
						<tr>
						<td class="datos" width="10%">
							Nombre:
						</td>
						<td align="left" width="30%">
	   						<nested:text name="siafaForm" property="nombreArchivoEntrada" styleId="nombreArchivoEntrada" styleClass="input-upper" size="50" maxlength="50"/>
						</td>
						<td width="10%" class="datos">Fecha Inicial:</td>
			            <td width="20%">
			              <html:text name="siafaForm" property="fechaCreacionInicio" styleId="fechaCreacionInicio" readonly="true" styleClass="datosTxtEntrada" />
			              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
			                <script type="text/javascript">
			                  Calendar.setup({
			                  inputField     :    "fechaCreacionInicio",
			                  ifFormat       :    "%d/%m/%Y",
			                  button         :    "imgCalendario1"});
			                </script>
			            </td>
						
						<td width="10%" class="datos">Fecha Final:</td>
			            <td width="20%">
			              <html:text name="siafaForm" property="fechaCreacionFinal" styleId="fechaCreacionFinal" readonly="true" styleClass="datosTxtEntrada" />
			              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
			                <script type="text/javascript">
			                  Calendar.setup({
			                  inputField     :    "fechaCreacionFinal",
			                  ifFormat       :    "%d/%m/%Y",
			                  button         :    "imgCalendario2"});
			                </script>
			            </td>
						</tr>
					</table>
				</td>
			</tr>
			<tr>
				<td colspan="2">
					<br/>
				</td>
			</tr>
			
			<tr>
				<td height="50" align="left" colspan="5"> 
					<table align="left">
						<tr>
							<td>
							<html:link href="javaScript:jsConsultarErrores()" styleClass="boton" styleId="Agregar">
								consultar
							</html:link>
							</td>
							<td>
							<html:link href="javaScript:jsLimpiar()" styleClass="boton" styleId="Agregar">
								limpiar
							</html:link>
							</td>
	
						</tr>
					</table>
				</td>
			</tr>
		</table>  
	
		    <table width="980" align="center" border="0" cellspacing="0" cellpadding="0">
	          <tr>
	            <td width="50" align="center"></td>
	            <td width="1200" class="datos" align="center">
	            
	                  <display:table
								    name="siafaForm.cargaArchivoList"
								    pagesize="10" 
								    id="identificador"
								    class="EstiloFM"
								    style="Width: 100%;"
								    requestURI="/RenovacionSegurosNiveladaAction.do"
								  	>	
								    <display:column title="Nombre Archivo" headerClass="hd11" style="text-align: center; Width:20%">
							 	   		<a href="javaScript:jsEnvioConsultas('${identificador.nombreArchivo}')" >
							 	   			<nested:write name="identificador" property="nombreArchivo" />
							 	   		</a>
								    </display:column>

								    <display:column title="Fecha Creacion" headerClass="hd11" style="text-align: center; Width:10%">
								    	<nested:write name="identificador" property="fechaCreacion" />
								    </display:column>
								    <display:column title="Id" headerClass="hd11" style="text-align: center; Width:5%">							    	
								    	<a href="javaScript:jsMuestraError('${identificador.idCargaArchivo}','${identificador.nombreArchivo}')" >
										   		<nested:write name="identificador" property="idCargaArchivo"/>
									    </a>
								    </display:column>
								    <display:column title="Detalle" headerClass="hd11" style="text-align: center; Width:5%">
									    <html:link
											href="javaScript:jsMuestraError('${identificador.idCargaArchivo}','${identificador.nombreArchivo}')">
											<img src="./images/verde.gif" alt="Detalle"
												width="12px" height="12px" border="0" hspace="0"
												vspace="0" />
										</html:link>
									</display:column>
						</display:table>
	                </td>
	              </tr>
	      </table>
	
     	 <table width="100%" align="left" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td class="SubTit" align="left">E.- contratos con tabla residual</td>
		    </tr>

			<tr>
		  		<td class="LabelAzul">* Se exportan los contratos que por pago a capital cambiaron la vigencia de la tabla de amortizacion</td>
		    </tr>
		
			
		    <tr>
				<td align="center">
				<html:link href="javaScript:jsExportarResidualVida()" styleClass="boton" styleId="Agregar">
					residuales vida
				</html:link>
				</td>
			</tr>
			<tr>
			<td>
			<BR/>
			</td>
			</tr>
			<tr>
				<td align="center">
				<html:link href="javaScript:jsExportarResidualAuto()" styleClass="boton" styleId="Agregar">
					residuales auto
				</html:link>
				</td>
			</tr>
			<tr>
			<td>
			<BR/>
			</td>
			</tr>
			
		</table>
		
		
		

   <html:hidden property="op" styleId="op"/>
   <html:hidden property="idOper" styleId="idOper"/>
   <html:hidden property="idNiveladaRangos" styleId="idNiveladaRangos"/>
   <html:hidden property="idProsOper" styleId="idProsOper"/>
   
</html:form>
</div>
</body>
</html>
