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
	function jsIndividual(idBitacoraLogeoBean,usuarioBean){
		document.getElementById("op").value="DesbloquearIndivi";
		document.getElementById("idBitacoraLogeo").value = idBitacoraLogeoBean;
		document.getElementById("usuario").value = usuarioBean;
		mostrarMascara();
		document.forms[0].submit();
	}

	function jsDesbloquearMasiva(){
		document.getElementById("op").value="DesbloquearMasiva";
		mostrarMascara();
		document.forms[0].submit();
	}
	
	
</script>
</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
<botonTag:maskDiv/>
<div id="divBody">
<html:form method="POST" action="/catalogos/controlDesbloqueo">

		<table width="80%" align="center">
			<tr>
				<td align="center" class="TitPrinc">
					Control para Desbloqueo de Usuarios
				</td>
			</tr>
		</table>

		<table width="80%" align="center">
			<tr>
			<td>
            <display:table name="bloqueadosList" id="row" class="EstiloFM" style="datosConFondo" 
            			   requestURI="/catalogos/controlDesbloqueo.do" >

							    <display:column title="Id Bitacora" headerClass="hd11" style="text-align: center; Width:10%">
									     <nested:write name="row" property="idBitacoraLogeoBean" /> 
							    </display:column>

							    <display:column title="Usuario" headerClass="hd11" style="text-align: center; Width:20%">
										<nested:write name="row" property="usuarioBean" />
							    </display:column>
							    
							    <display:column title="Nombre de Usuario" headerClass="hd11" style="text-align: left; Width:40%">
										<nested:write name="row" property="nombreCompletoBean" />
							    </display:column>
							    
							    <display:column title="Tipo de bloqueo" headerClass="hd11" style="text-align: center; Width:20%">
							    		<html:hidden property="idBitacoraLogeo" styleId="idBitacoraLogeo" /> 
									    <html:hidden property="usuario"         styleId="usuario" /> 
										<nested:write name="row" property="descripcionBloqueo" />
							    </display:column>
							    <display:column title="Tipo de accion a realizar" headerClass="hd11" style="text-align: center; Width:10%">
										<a href="javaScript:jsIndividual('${row.idBitacoraLogeoBean}','${row.usuarioBean}')">
										Desbloquear
										</a>
							    </display:column>
			</display:table>
            </td>
            </tr>
            </table>
           
            <table width="80%" align="center">
	            <tr>
	            <td width="10%" class="datos">
	            		 Desbloqueo de Todos los Usuarios: 
	            		 <html:link href="javaScript:jsDesbloquearMasiva()" styleClass="boton" styleId="Consultar">Desbloqueo Total</html:link>														          		
	            </td>
			    </tr>
		    </table>
		    <table width="80%" align="center">
			<tr>
				<td colspan="10">
					<br>
				</td>
			</tr>		
			<tr>
				<td class="SubTit" width="20%" align="right" colspan="10">
					<nested:write property="mensajePersonalizado" />
				</td>
			</tr>
			</table>	
			
  <html:hidden property="op" styleId="op" /> 
  <html:hidden property="intentosBloqueo" styleId="intentosBloqueo" />
  <html:hidden property="maxDiasInactividad" styleId="maxDiasInactividad" />  
 
</html:form>
</div>
</body>
</html>