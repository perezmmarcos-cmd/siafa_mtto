<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%
	response.setHeader("Cache-Control", "no-cache");
	response.setHeader("Cache-Control", "no-store");
	response.setHeader("Pragma", "no-cache");
	response.setDateHeader("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
	<title>:: FINANMADRID :: Autorizaciones</title>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
	<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css"
		rel="stylesheet" type="text/css">
	<link
		href="<%=request.getContextPath()%>/media/css/EstiloAutorizaciones.css"
		rel="stylesheet" type="text/css">

	<script type="text/javascript"
		src="<%=request.getContextPath()%>/scripts/util.js"></script>
	<script type="text/javascript" src="scripts/tools.js"></script>
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
	<link rel="stylesheet" type="text/css"
		href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" />
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
	<link rel="stylesheet" type="text/css"
		href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
	<link rel="stylesheet" type="text/css"
		href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />
	<script src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'></script>
	<script language="javascript">
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	window.name="datosUnidadTemplate";
		// Valida la tecla oprimida y si es Enter, lanza el evento click del boton indicado
		function jsValidaEnter(boton){
			if(window.event.keyCode == 13) 
				 document.getElementById(boton).click();
		}
	</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">
	<table align="center" width="95%">
		<tr>
			<td width="100%">
				<html:form method="POST" action="solicitantes">
					<table align="center" width="100%">
						<tr align="center">
							<td>
								<table width="100%">
									<tr>
										<td width="100%" align="left">
											<tiles:get name="bodyDetalleSolicitud" />
										</td>
									</tr>
									<tiles:get name="bodyEncabezadoDetal" />
									<tr>
										<td align="left">
											<tiles:get name="subMenuDetalleSolicitud" />
										</td>
									</tr>
									<tr>
										<td>
											<div id="ventana1" style="visibility: false;">
												<div id="panel1" style="width: 100%; height: 100%;">
												</div>
											</div>
										</td>
									</tr>
									<tr>
										<td width="100%" align="left">
											<table width="100%" cellpadding="0" cellspacing="0"
												border="0">
												<tr>
													<td width="10px"></td>
													<td>
														<table width="100%" cellpadding="0" cellspacing="0"
															border="0">
															<tr>
																<td width="100%">
																	<tiles:get name="body" />
																</td>
															</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
					<html:hidden name="autorizacionesHomeForm" property="op" styleId="op" />
					<html:hidden name="autorizacionesHomeForm" property="forward" />
					<nested:hidden name="autorizacionesHomeForm"
						property="solicitante.id.rfc" />
					<nested:hidden name="autorizacionesHomeForm"
						property="solicitante.id.tipoSolicitante" />
					<nested:hidden name="autorizacionesHomeForm"
						property="solicitante.tipoPersona" />
					<nested:hidden name="autorizacionesHomeForm"
						property="solicitante.idPersona" />
					<nested:hidden name="autorizacionesHomeForm"
						property="solicitud.cliente.idProsOper" />
				</html:form>
			</td>
		</tr>
	</table>
</body>
</html:html>