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
<html:html>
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
</head>
<script type="text/javascript">

function jsVerificarF5(){
	var tecla=window.event.keyCode;
	if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
	}
}

function jsRestructurar(){
			document.getElementById("op").value="restructurarOperacion";
			document.getElementById("idProsOper").value;
			mostrarMascara();
			document.forms[0].submit();
}


	
</script>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/restructurarImpreso">
	<table align="center" width="100%" cellspacing="0" cellpadding="0" border="0">
	
		<tr>
			<td align="center" class="SubTit" colspan="2">
				Reestructura [Contrato Impreso] => [Solicitud Parcial]
			</td>
		</tr>
		
		<tr class="pestana" align="center">
			<td width="15px">
			</td>
			<td>
				<table width="100%">
								<tr>
								<td>
								<table align="left" width="50%">
								<tr>
											<td width="90%">
											  <table width="100%" border="0" cellpadding="0" cellspacing="0">
												<logic:messagesPresent>
													<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
												</logic:messagesPresent>
												<html:messages id="msg" message="true">
													<tr class="LabelRed"><td><bean:write name="msg"/></td></tr>
												</html:messages>
											  </table>
											</td>
								 </tr>
								</table>
								</td>
								</tr>
								
								
								<tr>
									<td class="datos">
										<nested:write name="frmRestructurarImpreso" property="numeroContrato" />
									</td>
								</tr>
								
								
								<tr>
									<td align="left" width="10%">
       									<html:button property="ejecutar" value="Ejecutar" styleClass="boton"  onclick="jsRestructurar();"/>
									</td>
								</tr>
								
								<tr>
									<td class="datos">
										<nested:write name="frmRestructurarImpreso" property="estatusSolicitud" />
									</td>
								</tr>
								<tr>
									<td class="LabelRed">
										<nested:write name="frmRestructurarImpreso" property="mensajeExito" />
									</td>
								</tr>
									
							</table>
						</td>
					</tr>
			</table>
	

	
	<nested:hidden name="frmRestructurarImpreso" property="op" styleId="op" />
	<nested:hidden name="frmRestructurarImpreso" property="idProsOper" styleId="idProsOper"/>
</div>	
</html:form>
</body>
</html:html>