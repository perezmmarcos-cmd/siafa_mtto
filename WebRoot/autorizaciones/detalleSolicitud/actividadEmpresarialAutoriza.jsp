<%@ page contentType="text/html; charset=iso-8859-1" language="java" errorPage=""%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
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

function jsBuscaBanxico() {
		document.getElementById("cboRamoBanxico").value;
		document.getElementById("op").value="";
		mostrarMascara();
		document.forms[0].submit();
}


function jsGuardarTitular() {
	
	if(!confirm("Desea Guardar datos de Titular ? ")){
		return;
	}
	
	if(document.getElementsByName("isActividadEmpresarial")[0].checked == true && document.getElementsByName("isActividadEmpresarial")[1].checked == false){
		
		if(document.getElementById("cboRamoBanxico").value == "" || document.getElementById("cboDescBanxico").value == ""){
			alert("Debes seleccionar ramo y actividad");
		}else{
			document.getElementById("op").value = "guardarTitular";
			mostrarMascara();
			document.forms[0].submit();
		}
		
	}else if(document.getElementsByName("isActividadEmpresarial")[1].checked == true && document.getElementsByName("isActividadEmpresarial")[0].checked == false){
		document.getElementById("op").value = "guardarTitular";
		mostrarMascara();
		document.forms[0].submit();
	}else{
		alert("Debes seleccionar tipo persona fisica");
	}
	
}

function jsGuardarAval() {
	
	if(!confirm("Desea Guardar datos de Aval ? ")){
		return;
	}
	
	
	if(document.getElementsByName("isActividadEmpresarial")[0].checked == true && document.getElementsByName("isActividadEmpresarial")[1].checked == false){
		
		if(document.getElementById("cboRamoBanxico").value == "" || document.getElementById("cboDescBanxico").value == ""){
			alert("Debes seleccionar ramo y actividad");
		}else{
			document.getElementById("op").value = "guardarAval";
			mostrarMascara();
			document.forms[0].submit();
		}
		
	}else if(document.getElementsByName("isActividadEmpresarial")[1].checked == true && document.getElementsByName("isActividadEmpresarial")[0].checked == false){
		document.getElementById("op").value = "guardarAval";
		mostrarMascara();
		document.forms[0].submit();
	}else{
		alert("Debes seleccionar tipo persona fisica");
	}
	
}

</script>

</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/ActividadEmpresarialAutorizaAction">
		 
		  <table width="100%" border="0" >
		    <tr>
		      <td>
		        <table width="100%" height="30" border="0" >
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

		  <table width="100%" border="0" >
		    <tr>
		      <td class="LabelRed">
		        <bean:write name="siafaForm" property="mensaje"  />
		      </td>
		    </tr>
		   </table>
		
		 <table width="100%" border="0" align="center" >
				    <tr>
				    <td>
				    	
					    <table width="100%" align="center" >   
					 	<tr>
					 	<td class="SubTit" >
					 	Edicion de Actividad Empresarial en Autorizaciones
					 	</td>
					 	</tr>
						</table>
						
				 	</td>
				 	</tr>
		</table>
		
		 <table width="100%" border="0" align="center" >
				    <tr>
				    <td>
				    	
					    <table width="100%" align="center" >   
					 	<tr>
					 	<td class="LabelAzul" >
					 		*Informacion.- Cuando se aplique el cambio para Persona Fisica con AE o Fisica Normal desde este modulo, se eliminara la cotizacion. 
					 	</td>
					 	</tr>
						</table>
						
				 	</td>
				 	</tr>
		</table>


		<table width="100%">
		<tr>
			<td width="100%">
				Persona Fisica con Actividad Empresarial:
				<span class="Estilo3">*</span>
			</td>
			<td width="50%">
				<table width="100%" border="0">
					<tr>
						<td width="30%">
							SI
						</td>
						<td>
							<html:radio property="isActividadEmpresarial"
								title="Actividad Empresarial"
								style="vertical-align:bottom" value="1"
								 />
						</td>
					</tr>

					<tr>
						<td width="30%">
							NO
						</td>
						<td>
							<html:radio property="isActividadEmpresarial"
								title="Fisico"
								style="vertical-align:bottom" value="2"
								 />
						</td>
					</tr>
				</table>
			</td>
			<td width="60%">
				
					<table width="100%">

						<tr>
							<td width="5%" height="28" class="datos">
								Ramo:
							</td>
							<td width="35%" height="28">
								<span class="etiquetaprinc"> 
								<html:select property="cboRamoBanxico" onchange="jsBuscaBanxico()" style="Width:295px;">
										<html:optionsCollection property="listRamoBanxico" label="nombre" value="valor" />
								</html:select> 
								</span>
							</td>
							<td width="8%" height="28" class="datos">
								Actividad:
							</td>
							<td width="35%">
									<span class="etiquetaprinc"> 
									<html:select property="cboDescBanxico" onchange="" style="Width:295px;">
										<html:optionsCollection property="listDescBanxico" label="nombre" value="valor" />
									</html:select> 
									</span>
							</td>
						</tr>
					</table>
				

			</td>
		</tr>
		
							
		<tr>
													<td>
													
								<fieldset
								style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
								<legend>
									Titular
								</legend>
													
													
													
													<table>
													<tr>
													<td>
										<a href="#" type="button" class="boton" onclick="jsGuardarTitular();">
											Guardar Titular
										</a>

													</td>
													</tr>
													
													
													<tr>
													<td>
													<BR/>
													</td>
													</tr>
													
																										
													<tr>
													<td>
													
													
													
			<table width="100%" border="0" >
		    <tr>
		      <td class="datos">
		        <bean:write name="siafaForm" property="informacionActividadTitular"  />
		      </td>
		    </tr>
		   </table>
													

													</td>
													</tr>
													</table>
													</fieldset>
													</td>
		</tr>
		
		
		<!--
		<tr>
													<td>
													
																					<fieldset
								style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
								<legend>
									Aval
								</legend>
													
													
													<table>
													<tr>
													<td>
													
													
													
										<a href="#" type="button" class="boton" onclick="jsGuardarAval();">
											Guardar Aval
										</a>

													</td>
													</tr>
													
													
													<tr>
													<td>
													<BR/>
													</td>
													</tr>
													
																										
													<tr>
													<td>
			  <table width="100%" border="0" >
		    <tr>
		      <td class="datos">
		        <bean:write name="siafaForm" property="informacionActividadAval"  />
		      </td>
		    </tr>
		   </table>
													</td>
													</tr>
													</table>
													</fieldset>
													</td>
		</tr>
		-->
		
	</table>
	
   <html:hidden name="siafaForm" property="op" styleId="op" />
   <html:hidden name="siafaForm" property="idProsOper" styleId="idProsOper" />

   <html:hidden name="siafaForm" property="cboDescBanxico" styleId="cboDescBanxico" />
   <html:hidden name="siafaForm" property="cboRamoBanxico" styleId="cboRamoBanxico" />
   <html:hidden name="siafaForm" property="isActividadEmpresarial" styleId="isActividadEmpresarial" />
   
   
</html:form>
</div>
</body>
</html:html>
