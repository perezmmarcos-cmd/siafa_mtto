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
<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}


function jsGuardar() {
	
	if(document.getElementById("comentarios").value == "" ){
		alert('Favor de ingresar todos los datos..');
	}else{
		document.getElementById("op").value = "Guardar";	
		 mostrarMascara();
	  	 document.forms[0].submit();
	}
}



</script>

</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/EstatusIncompletoAction">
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
		   </table>

		  <table width="100%" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td class="LabelRed">
		        <nested:write name="siafaForm" property="mensajeExito"  />
		      </td>
		    </tr>
		   </table>
		
		 <table width="100%" border="0" align="center" >
				    <tr>
				    <td>
				    	
					    <table width="100%" align="center" >   
					 	<tr>
					 	<td class="SubTit" colspan="10">
					 	Estatus Incompleto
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
				 		<td>
				 		Cambiar Estatus de Incompleto:
						<nested:textarea name="siafaForm" property="comentarios" styleId="comentarios" cols="50" rows="10"  style="text-transform: uppercase;"
  						/>
					 	</tr>
					 	
					 	<logic:equal name="siafaForm" property="visionAnalista"	value="true">
					 	<tr>
					 	<td align="center">
					 	<a href="#" type="button" class="boton" id="btnModificar" onclick="jsGuardar()">cambiar estatus incompleto</a>
					 	</td>
					 	</tr>
					 	</logic:equal>
					 	<logic:equal name="siafaForm" property="visionAnalista"	value="false">
					 	<tr>
					 	<td align="center">
					 	<a href="#" type="button" class="boton" id="btnModificar" onclick="jsGuardar()">completar</a>
					 	</td>
					 	</tr>
					 	</logic:equal>
					 	
					 	
					 	<tr>
				 		<td class="LabelRed">
				 		Estatus Actual:
				 		<nested:write name="siafaForm" property="estatusIncompletoDescripcion"  />
						</tr>
					 	
						</table>
						
				 	</td>
				 	</tr>
		</table>




   <html:hidden property="op" styleId="op" />
   <html:hidden property="idProsOper" styleId="idProsOper" />
   
</html:form>
</div>
</body>
</html>
