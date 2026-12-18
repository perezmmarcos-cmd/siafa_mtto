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

	function jsActualizarTipoScoring() {
		
		if( document.getElementById("comboCatTipoScoring").value != '---- Seleccionar ----'){
			 document.getElementById("op").value = "guardarTipoScoring";	
			 mostrarMascara();
		  	 document.forms[0].submit();
		}else{
			alert("Favor de seleccionar Tipo de Scoring..");
		}
	}

</script>

</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/CatalogoScoringAdminAction.do">
		 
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
		        <nested:write name="siafaForm" property="mensajeSalida"  />
		      </td>
		    </tr>
		   </table>
		
		 <table width="100%" border="0" align="center" >
				    <tr>
				    <td>
				    	
					    <table width="100%" align="center" >   
					 	<tr>
					 	<td class="SubTit" >
					 	Control de Scoring por solicitud
					 	</td>
					 	</tr>
						</table>
						
				 	</td>
				 	</tr>
		</table>


	<table width="100%" border="0" align="center">
	
				<tr>
				<td class="datos" align="left" >
					Prospecto:
				</td>
				<td class="LabelRed" align="left" >
							<nested:write name="siafaForm" property="nombreCompleto"  />
				</td>
				<td class="datos" align="left" >
					Solicitud:
				</td>
				<td class="LabelRed" align="left" >
							<nested:write name="siafaForm" property="idProsOper"  />
				</td>
				
				<td class="datos" align="left" >
					Scoring Actual:
				</td>
				<td class="LabelRed" align="left" >
							<nested:write name="siafaForm" property="tipoScooring"  />
				</td>
				</tr>
	
			    <tr>
					<td class="datos" align="left" >
						Tipo Scoring disponibles:
					</td>
					<td align="left" width="15%">
								<html:select property="comboCatTipoScoring" styleId="comboCatTipoScoring">
								<html:option value="---- Seleccionar ----"></html:option>
								<html:optionsCollection property="tipoScoringList" label="descripcion" value="clave"  />
								</html:select>
					</td>
				</tr>
			
				<tr>
							<td>
							<html:link href="javaScript:jsActualizarTipoScoring()" styleClass="boton" styleId="Agregar">
								actualizar tipo scoring
							</html:link>
							</td>
				</tr>			
			
			
	</table>



   <html:hidden property="op" styleId="op" />
   <html:hidden property="idProsOper" styleId="idProsOper" />
   
</html:form>
</div>
</body>
</html>
