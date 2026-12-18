<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	function jsGuardarAsignacionVisitadores()
	{
		frmVisitadores.op.value = "guarda";
		frmVisitadores.submit();
		//jsReFresh();
	}
	
	function jsReFresh()
	{ 
	  location.reload(true);
	}


</script>
<title><bean:message key="titulo.cobranza" /></title>
</head>
<body onload="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
	<html:form method="POST" action="visitadores">

		<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td class="TitPrinc" align="center"><bean:message key="titulo.Visitadores" /></td>
		  	</tr>
  		</table>		  	
		<br/>
		<br/>
		<center>

		<table width="80%" align="center" border="0" cellspacing="0" cellpadding="0">
					<tr class="datosConFondo">
						<td>Contrato</td>
						<td>Nombre </td>
						<td>Empresa </td>
						<td>Asignacion de Visitadores</td>
					</tr>
					<tr>
				 <!-- Iteracion para Visitados (Operaciones) -->	
				<nested:iterate id="iterador" name="frmVisitadores" property="visitadosList" type="finanmadrid.persistencia.pojo.SqlVisitados" indexId="index">	
				        <tr>
						<td>
							<bean:write  name="iterador" property="operaciones.numeroContrato"/>
							<html:hidden name="iterador" property="operaciones.idOper"/>					  		
					  		<nested:hidden name="iterador" property="detalle.idRelDetalleCartera" indexed="true" />
						</td>
						<td align="left">
							<bean:write  name="iterador" property="nameComplete"/>
						</td>
						<td>
							<bean:write  name="iterador" property="detalle.empresasCartera.nombre"/>
						</td>
			      <!-- Visitadores -->
			      
			 			<td>
						
							<nested:select name="iterador" property="cobradores.idCobrador" indexed="true" >
								<html:optionsCollection name="frmVisitadores" property="visitadoresListFormat" label="nombre" value="valor"/>
							</nested:select>
						</td>
					</tr>
			  </nested:iterate>
			       </tr>
	  </table>


	  </center>
	  <table width="80%" align="center" border="0" cellspacing="0" cellpadding="0">
  	   		<tr>
			<td>
                <html:button property="btnSearch" value="Asignar" styleClass="boton"  onclick="jsGuardarAsignacionVisitadores();"/>
			</td>
			</tr>	
	  </table>
  		<html:hidden property="op"/>

  		
  </html:form>
</div>	
</body>
<botonTag:mask/>
</html>