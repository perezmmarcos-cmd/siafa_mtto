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

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<head>
<title><bean:message key="general.titulo"/></title>

<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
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
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>


</head>
<script type="text/javascript">
	function jsComprobanteDomicilioTitular() {
		
		if(document.getElementById('comboComprobanteTitular').value != ''){
			document.getElementById('op').value = "guardar";
			document.getElementById('subOp').value ="guardarComprobanteTitular";
			mostrarMascara();
			document.forms[0].submit();

		}else{
			alert("Selecciona la alguna opcion de la lista desplegable");
		}
	}
	
	function jsComprobanteDomicilioAval1() {
		
		if(document.getElementById('comboComprobanteAval1').value != ''){
				document.getElementById('op').value = "guardar";
				document.getElementById('subOp').value ="guardarComprobanteAval1";
				mostrarMascara();
				document.forms[0].submit();
		}else{
			alert("Selecciona la alguna opcion de la lista desplegable");
		}
		

	}
	
	function jsComprobanteDomicilioAval2() {
		
		if(document.getElementById('comboComprobanteAval2').value != ''){
				document.getElementById('op').value = "guardar";
				document.getElementById('subOp').value ="guardarComprobanteAval2";
				mostrarMascara();
				document.forms[0].submit();
		}else{
			alert("Selecciona la alguna opcion de la lista desplegable");
		}
	}	
	
	
</script>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/ComprobantesDomicilioAction" >

	<table>
		<tr>
			<td align="center" class="SubTit" width="100%">
				Eleccion del Tipo de Comprobante de Domicilio Titular y Avales en caso de tenerlos
			</td>
		</tr>	
	</table>
	<table border="1">

		<tr>
			<td class="datos" width="40%">
				Seleccionar Tipo de Comprobante de Domicilio TITULAR:
			</td>
			<td class="datos" width="40%">
				<nested:write name="siafaForm" property="nombreTitular"  />
			</td>
			<td align="left" width="40%" colspan="2">
						<nested:select name="siafaForm"  property="comboComprobanteTitular" styleId="comboComprobanteTitular" style="Width:140px;">
							<html:option value="" key="seleccionar" />
							<html:option value="1">RECIBO_TELEFONO</html:option>
							<html:option value="2">RECIBO_LUZ</html:option>
							<html:option value="3">RECIBO_AGUA</html:option>
							<html:option value="4">RECIBO_PREDIAL</html:option>
							<html:option value="5">CONSTANCIA_INFO_FISCAL</html:option>
							<html:option value="6">INE</html:option>
						</nested:select>
						<span class="Estilo3">*</span>
			</td>
			<td align="left" width="40%">
				<html:button property="guardar" value="guardar" styleClass="boton"  onclick="jsComprobanteDomicilioTitular();"/>
			</td>
		</tr>
		
		
		<tr>
			<td class="datos" width="40%">
				Seleccionar Tipo de Comprobante de Domicilio AVAL 1:
			</td>
			<td class="datos" width="40%">
				<nested:write name="siafaForm" property="nombreAval1"  />
			</td>
			<td align="left" width="40%" colspan="2">
						<nested:select name="siafaForm"  property="comboComprobanteAval1" styleId="comboComprobanteAval1" style="Width:140px;">
							<html:option value="" key="seleccionar" />
							<html:option value="1">RECIBO_TELEFONO</html:option>
							<html:option value="2">RECIBO_LUZ</html:option>
							<html:option value="3">RECIBO_AGUA</html:option>
							<html:option value="4">RECIBO_PREDIAL</html:option>
							<html:option value="5">CONSTANCIA_INFO_FISCAL</html:option>
						</nested:select>
						<span class="Estilo3">*</span>
			</td>
			<td align="left" width="40%">
				<html:button property="guardar" value="guardar" styleClass="boton"  onclick="jsComprobanteDomicilioAval1();"/>
			</td>
		</tr>
		
		
	   	<tr>
			<td class="datos" width="40%">
				Seleccionar Tipo de Comprobante de Domicilio AVAL 2:
			</td>
			<td class="datos" width="40%">
				<nested:write name="siafaForm" property="nombreAval2"  />
			</td>
			<td align="left" width="40%" colspan="2">
						<nested:select name="siafaForm"  property="comboComprobanteAval2" styleId="comboComprobanteAval2" style="Width:140px;">
							<html:option value="" key="seleccionar" />
							<html:option value="1">RECIBO_TELEFONO</html:option>
							<html:option value="2">RECIBO_LUZ</html:option>
							<html:option value="3">RECIBO_AGUA</html:option>
							<html:option value="4">RECIBO_PREDIAL</html:option>
							<html:option value="5">CONSTANCIA_INFO_FISCAL</html:option>
						</nested:select>
						<span class="Estilo3">*</span>
			</td>
			<td align="left" width="40%">
				<html:button property="guardar" value="guardar" styleClass="boton"  onclick="jsComprobanteDomicilioAval2();"/>
			</td>
		</tr>	
		
		
		
		<tr>
			<td class="LabelRed" colspan="2">
					<nested:write name="siafaForm" property="mensajeExitoProceso"  />
			</td>
		</tr>
	</table>
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
	<html:hidden name="siafaForm" property="idProsOper" styleId="idProsOper" />

</html:form>
</div>
</body>