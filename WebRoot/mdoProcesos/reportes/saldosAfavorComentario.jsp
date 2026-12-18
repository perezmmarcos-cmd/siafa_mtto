<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>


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



<head>
<title><bean:message key="general.titulo"/></title>

<script>
  

  function jsObservacion(idSaldosDevolucion,idProsOper){
	    uri='cuestionarioSesionesAdminisEditarPreguntaAction.do?op=consultar&idSaldosDevolucion='+idSaldosDevolucion;
    	linkTreePreguntasSesionAdmin(uri);
		windPreguntasSesionAdmin.show().focus();

  }

  function jsGuardar(){
	  	document.getElementById("op").value="guardar";
		document.getElementById("observacionAdmin").value;
		document.forms[0].submit();
  }
  
</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/saldosAfavorObservacionAction">
<table align="center" border="0">

	<tr>
		<td class="SubTit" align="center" >Consultar Saldos a Favor Comentario</td>
	</tr>
	<tr>
	<td>
		observación: 
	</td>
	</tr>
	<tr>
	<td>
		   <nested:textarea name="siafaForm" property="observacionAdmin"  styleId="observacionAdmin"  cols="50" rows="10"/>
	</td>
	</tr>
	<tr>
	<td>
		   <html:button property="consultar" value="Guardar" styleClass="boton"  onclick="jsGuardar()"/>
     </td>
	</tr>
	<tr>
	<td class="LabelRed">
			<nested:write name="siafaForm" property="mensajeGuardarCatalogo" />
	</td>
	</tr>
	
</table>



<nested:hidden name="siafaForm" property="idProsOper" styleId="idProsOper" />
<nested:hidden name="siafaForm" property="op" styleId="op" />
<nested:hidden name="siafaForm" property="subOp" styleId="subOp" />
<nested:hidden name="siafaForm" property="idSaldosDevolucion" styleId="idSaldosDevolucion" />
</html:form>
</body>