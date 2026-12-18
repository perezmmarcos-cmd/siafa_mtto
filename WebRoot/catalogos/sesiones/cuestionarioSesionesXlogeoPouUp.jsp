<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<%
	response.setHeader("Cache-Control", "no-cache");
	response.setHeader("Cache-Control", "no-store");
	response.setHeader("Pragma", "no-cache");
	response.setDateHeader("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo" /></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css"	rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css"title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript"src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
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
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>
function jsVerificarF5() {
	var tecla = window.event.keyCode;
	if (tecla == 116) {
		event.keyCode = 0;
		event.returnValue = false;
	}
}

function jsPreguntaSesion(idPregunta){
	 document.getElementById("op").value = "guardarIngreso";	
     document.getElementById("idPregunta").value = idPregunta;
  	 document.forms[0].submit();
}

function jsConfirmarRespuestas(){
	
		var out = '';
	    //Se añaden las letras validas
	    var filtro = 'abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890';//Caracteres validos
		var objeto = document.getElementById("respuesta").value;
	    for (var i=0; i<objeto.length; i++)
	       if (filtro.indexOf(objeto.charAt(i)) != -1) 
	       out += objeto.charAt(i);
		
		if(out == ''){
			alert("Se detectaron caracteres extraños..");
			return;
		}
	
	
		if(document.getElementById("respuesta").value == ""){
				 alert("Ingrese la respuesta");
		}else{
				 document.getElementById("op").value = "guardarIngreso";	
			     document.getElementById("respuesta").value;
			  	 document.forms[0].submit();
		}
  	 
}

function jsEliminarPreguntas(idBitacPreguntas){
	 document.getElementById("op").value = "eliminarPreguntas";	
	 document.getElementById("idBitacPreguntas").value = idBitacPreguntas;	
  	 document.forms[0].submit();
}

function jsContinuarLogin(){
	    document.location.href ='<%=request.getContextPath()%>/Index.do';
}

function mayus(objeto) {
	document.getElementById("respuesta").value = objeto.value.toUpperCase();
}




</script>
	</head>
	<body onKeyDown="javascript:jsVerificarF5()" >
		<html:form method="POST" action="/cuestionarioSesionesXlogeoPouUpAction">
		
		
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
				<td align="center" class="TitPrinc">
								<nested:write name="siafaForm" property="preguntaViaje" />
				</td>
			</tr>
		</table>
	
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<td align="center" class="SubTit" colspan="2">
				1.- Ingresa la respuesta
			</td>
		</tr>
		</table>
	
		<table align="center" width="50%">
			<tr>
				<td>
		        	<nested:textarea name="siafaForm" property="respuesta"  styleId="respuesta"  cols="50" rows="3" onkeyup="mayus(this);"/>
				</td>
			</tr>	
		    <tr>
				<td align="center" class="SubTit" colspan="2">
					2.- Oprime el botón Confirmar Respuestas
				</td>
		    </tr>
			<tr>
				<td align="center">
					<a href="#" type="button" class="boton"	id="btnModificar" onclick="jsConfirmarRespuestas()">Guardar Respuesta</a>
				</td>
			</tr>
		</table>
		
		<table border="0" align="center" width="50%" class="LabelRed">
			<tr>
			<td class="LabelRed">
				<nested:write name="siafaForm" property="mensajeValidado" />
			</td>
			</tr>
		</table>	
	
	
	    <html:hidden property="op" styleId="op"/>
	    <html:hidden property="idPregunta" styleId="idPregunta"/>
	    <html:hidden property="idBitacPreguntas" styleId="idBitacPreguntas"/>
	    <html:hidden property="mensajeValidado" styleId="mensajeValidado"/>
	    
	    
	  </html:form>
	</body>
</html>
