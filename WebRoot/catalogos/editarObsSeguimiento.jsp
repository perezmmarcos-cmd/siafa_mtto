<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html:html>
<head>
	<title><bean:message key="rechazo.titulo"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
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

function jsguardaObservacion(op){
	siafaForm.op.value = op;
	if(document.getElementById("observacion").value.length <= 800){
		//alert(document.getElementById("observacion").value.length);
		siafaForm.submit();
	}else{
		alert('Excediste el máximo de caracteres permitidos para el campo de Observaciones');
	}
	//siafaForm.submit();
}
</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">
	<html:form action="/seguimiento/seguimientoOperaciones" method="post">

	<table width="100%" >
		<tr>
			<td>
	         	<table width="100%">
	           		<tr>
	             		<td class="SubTit">Observaciones Seguimiento</td>
	           		</tr>
	         	</table>
	       	</td>
	   	</tr>
	</table>
	<div id="ventana">
	<table >
		<tr>
			<td>
				<table width="100%" border="0">
					<tr>
						<td class="datos" width="90%" >
		         			<bean:message key="rechazo.combo"/>
						</td>
						<td width="10%">
							<html:select property="cboCatObservacion"> 
								<html:optionsCollection property="lstCategoObserva" label="descripcion" value="idCategoriaObs"  />
							</html:select>
						</td>
					</tr>	
				</table>
			</td>
		</tr>
	</table>
	
	<table>	        	
		<tr>
			<td class="datos" >
				<bean:message key="rechazo.observacion"/>
			</td>
			<td> 
				<html:textarea rows="4" cols="50" styleClass="datosTxtEntrada" name="siafaForm" property="observacion" styleId="observacion" />
				<script type="text/javascript">
    				document.getElementById('observacion').setAttribute('maxlength', '200');
				</script>
			</td>
		</tr>
	</table>

	<table>	        	
		<tr>
			<td>
			<logic:notEqual name="siafaForm" property="mensaje" value="CREDITO">
				<html:link href="javaScript:jsguardaObservacion('guardaObs');" styleClass="boton" styleId="Consultar">Guardar</html:link>
			</logic:notEqual>														          		
			</td>
		</tr>
	</table>
	
	<table width="100%" >
		<tr>
			<td width="100%">
				<table width="100%" border="0" cellpadding="0" cellspacing="0">
					<html:messages id="msg" message="true">
						<tr class="datos"><td><bean:write name="msg"/></td></tr>
					</html:messages>
				</table>
			</td>
		</tr> 
	</table>

	</div>
	
	<html:hidden property = "idProsOper" />		
	<html:hidden property = "op" />
	<html:hidden property = "mensaje" />
	<html:hidden property = "idBitSeg" />
	</html:form>
</body>
</html:html>

