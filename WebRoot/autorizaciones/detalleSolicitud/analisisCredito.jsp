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


function guardarAnalisis() {
	if(document.getElementById("comboCausaAval").value != '---- Seleccionar ----' && document.getElementById("comboEstudio").value != '---- Seleccionar ----' &&
				document.getElementById("comboVisitaOcular").value != '---- Seleccionar ----' && document.getElementById("comboCausaRechazo").value != '---- Seleccionar ----' &&
					document.getElementById("comboQuienRecomienda").value != '---- Seleccionar ----' && document.getElementById("comboCausaIncompleto").value != '---- Seleccionar ----' &&
							document.getElementById("comboAtribuibleComercial").value != '---- Seleccionar ----'){
							 document.getElementById("op").value = "Guardar";	
							 mostrarMascara();
						  	 document.forms[0].submit();
	}else{
			alert('Favor de ingresar la informacion de todos los combos..')
	}
}



</script>

</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/AnalisisCredito">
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

		
		 <table width="100%" border="0" align="center" >
				    <tr>
				    <td>
				    	
					    <table width="100%" align="center" >   
					 	<tr>
					 	<td class="SubTit" colspan="10">
					 	Analisis de Credito
					 	</td>
					 	</tr>
						</table>
						
				 	</td>
				 	</tr>
		</table>


	<table width="100%" border="0" align="center">
			
			<tr>
											
				<td class="datos" align="right" width="35%" >
					Causa del Aval:
				</td>
				<td align="left" width="15%">
							<html:select property="comboCausaAval" styleId="comboCausaAval">
							<html:option value="---- Seleccionar ----"></html:option>
							<html:optionsCollection property="listaCausaAval" label="descripcion" value="clave"  />
							</html:select>
				</td>
								<td class="datos" align="right" width="35%" >
					Estudio:
				</td>
				<td align="left" width="15%">
							<html:select property="comboEstudio" styleId="comboEstudio">
							<html:option value="---- Seleccionar ----"></html:option>
							<html:optionsCollection property="listaEstudio" label="descripcion" value="clave"  />
							</html:select>
				</td>
								<td class="datos" align="right" width="35%" >
					Visita Ocular:
				</td>
				<td align="left" width="15%">
							<html:select property="comboVisitaOcular" styleId="comboVisitaOcular">
							<html:option value="---- Seleccionar ----"></html:option>
							<html:optionsCollection property="listaVisitaOcular" label="descripcion" value="clave"  />
							</html:select>
				</td>


			</tr>
			<tr>
				<td class="datos" align="right" width="35%" >
					Causa Rechazo:
				</td>
				<td align="left" width="15%">
							<html:select property="comboCausaRechazo" styleId="comboCausaRechazo">
							<html:option value="---- Seleccionar ----"></html:option>
							<html:optionsCollection property="listaCausaRechazo" label="descripcion" value="clave"  />
							</html:select>
				</td>
				<td class="datos" align="right" width="35%" >
					Quien Recomienda:
				</td>
				<td align="left" width="15%">
							<html:select property="comboQuienRecomienda" styleId="comboQuienRecomienda">
							<html:option value="---- Seleccionar ----"></html:option>
							<html:optionsCollection property="listaQuienRecomienda" label="descripcion" value="clave"  />
							</html:select>
				</td>
				<td class="datos" align="right" width="35%" >
					Atribuible al comercial:
				</td>
				<td align="left" width="15%">
							<html:select property="comboAtribuibleComercial" styleId="comboAtribuibleComercial">
							<html:option value="---- Seleccionar ----"></html:option>
							<html:optionsCollection property="listaAtribuibleComercial" label="descripcion" value="clave"  />
							</html:select>
				</td>
			
			</tr>
			<tr>
				<td class="datos" align="right" width="35%" >
					Incompleto, devolver a comercial:
				</td>
				<td align="left" width="15%">
							<html:select property="comboCausaIncompleto" styleId="comboCausaIncompleto">
							<html:optionsCollection property="listaCausaIncompleto" label="descripcion" value="clave"  />
							</html:select>
				</td>
			
			</tr>
			
			<tr>
				<td align="left" width="10%">
						<html:button property="guardar" value="Guardar" styleClass="boton"  onclick="guardarAnalisis();"/>
				</td>
			</tr>			
			
			
			
			
	
	</table>


   <html:hidden property="op" styleId="op" />
   <html:hidden property="idProsOper" styleId="idProsOper" />
   
</html:form>
</div>
</body>
</html>
