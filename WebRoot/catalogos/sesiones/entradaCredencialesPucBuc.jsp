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
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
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
<script>
function jsVerificarF5() {
	var tecla = window.event.keyCode;
	if (tecla == 116) {
		event.keyCode = 0;
		event.returnValue = false;
	}
}


function guardarDato(){
	
	if(document.getElementById("usuario").value == "" || document.getElementById("password").value == ""){
		alert("Ingresa usurio y password");
	}else{
		document.getElementById("op").value = "guardar";	
		document.getElementById("usuario").value;
		document.getElementById("password").value;
		document.forms[0].submit();
	}

	
}



</script>
	</head>
	<body onKeyDown="javascript:jsVerificarF5()" >
		<html:form method="POST" action="/entradaCredencialesPucBucAction">
		
		<table width="80%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
				<td align="center" class="TitPrinc">
					Ingreso de Credenciales Puc Buc
				</td>
			</tr>
		</table>
		
		<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
		<td class="datos">
				USUARIO:
		</td>
				<td class="datos">
											<html:text 		property="usuario" 
																				
																				onkeyup="jsVerificaTecla(17,this.value)"
																				maxlength="20"
																				styleId="usuario" />			 							
		</td>
		</tr>
		<tr>
		<td class="datos">
				PASSWORD:
		</td>

				<td class="datos">
											<html:password 		property="password" 
																				
																				onkeyup="jsVerificaTecla(17,this.value)"
																				maxlength="20"
																				styleId="password" />			 							
									</td>
		
		</tr>
		
		<tr>
				<td class="datos">
					<html:button property="guardarCredenciales" value="Guardar" styleClass="boton"  onclick="guardarDato();"/>
				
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
	    <html:hidden property="mensajeValidado" styleId="mensajeValidado"/>
	  </html:form>
	</body>
</html>
