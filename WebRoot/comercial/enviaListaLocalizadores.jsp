<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

<script>
function jsGeneraPre() {

	if (document.getElementById("fechaCaptura").value == "") {
		alert("La fecha es un valor requerido");
		return;
	}
	
	document.getElementById("op").value = "procesaContratos";
	document.frmEnvioInstalaLoc.submit();
}
</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/instalaLocalizador"  >
			<table width="100%" align="center" border="0" cellspacing="0"
				cellpadding="0">
				<tr>					
					<td class="SubTit" align="left">
						Requisicion de instalacion de localizadores
					</td>
				</tr>
				<tr>
				</tr>
			</table>
			<table  width="60%" align="center" border="0" cellspacing="0" 
				cellpadding="0">
				<tr>
					<td colspan="3">
						<table width="100%" border="0" align="center">
							<tr>
								<td class="LabelRed" align="center" height="20">
									<DIV id="Msjs">
										<bean:write name="frmEnvioInstalaLoc" property="msg" />
									</DIV>
								</td>
							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<td width="25%" class="datosEtiqueta"  >
						Fecha de Captura: &nbsp;
					</td>
					<td width="25%"><html:text name="frmEnvioInstalaLoc"
							property="fechaCaptura" styleId="fechaCaptura" readonly="true"
							styleClass="datosTxtEntrada" size="15" /> <img
						src="<%=request.getContextPath()%>/media/images/calendar.gif"
						id="imgCalendario8" border="0" /> <script type="text/javascript">
							Calendar.setup({
								inputField : "fechaCaptura",
								ifFormat : "%d/%m/%Y",
								button : "imgCalendario8"
							});
						</script>
					</td>
					<td>
						<table width="100%" border="0" cellspacing="0" cellpadding="0"
							align="center">
							<tr >
								<td width="50%" align="right">Enviar solicitud:&nbsp;</td>
								<td width="50%">
									<html:button property="btnXLS" value="Send"
										styleClass="boton" onclick="jsGeneraPre()" />
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
  <html:hidden property="op"/>
  <html:hidden property="fechaActual" />
</html:form>
</body>
</html>