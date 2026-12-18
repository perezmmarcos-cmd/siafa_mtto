<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>

	<title>key="general.titulo"</title>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
	
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/media/css/EstiloFM.css" />
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/media/css/EstiloAutorizaciones.css" />	
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" media="all" />
	
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" />
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />
	
	
	<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/tools.js" ></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js" ></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/fm-1.0.0.js"></script>

	<script language="javascript" src="<%=request.getContextPath()%>/media/scripts/catalogos/catalogos.js"></script>
	
	<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

	<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/cobranza.js"></script>	
	<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/catalogos.js"></script>	
	<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/engine.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/util.js"></script>

	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>	
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js"></script>	
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/grid.js" ></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/RowEditor.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/PagingStore.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/utilerias.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Format.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Date.js"></script>
	
	
	<script language="javascript">
			window.name="siafaTemplate";
			// Valida la tecla oprimida y si es Enter, lanza el evento click del boton indicado
			function jsValidaEnter(boton){
				if(window.event.keyCode == 13) {
					 document.getElementById(boton).click();
				}
			}
			function jsCarga(){}
	</script>
	
</head>
<body onload="javascript:iniciaMascara();jsCarga();">
<botonTag:mask/>
<div id="divBody">

		<div id="divMascara" style="width:100%; height:100%;position: absolute; top:0; left:0;text-align:center;opacity:0.5;filter:alpha(opacity=50); background-color: #000000;">
			<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<td valign="middle" align="center">
						<table border="0" cellpadding="0" cellspacing="0">
							<tr><td><img src="<%=request.getContextPath()%>/images/Ventana_procesando.gif"></td></tr>
							<tr><td align="left"><font class="textSub">Cargando página...</font></td></tr>
						</table>
					</td>
				</tr>
			</table>
		</div>
		<div id="divBody">
			<table align="center" width="95%">
				<tr class="pestana" align="center">
					<td>
						<table width="100%" border="0">
							<tr>
								<td colspan="4" align="center" class="TitPrinc">
									<table cellpadding="0" cellspacing="0" border="0" width="100%">
										<tr>
											<td width="100%">
												<tiles:getAsString name="titulo" />
											</td>
										</tr>
									</table>
								</td>
							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<td class="Estilo3" align="left">
						<logic:messagesPresent>
							<html:messages id="error">
								<bean:write name="error" />
							</html:messages>
						</logic:messagesPresent>
					</td>
				</tr>
				<tr>
					<td class="mensaje" align="left">
						<logic:messagesPresent message="true">
							<html:messages id="message" message="true">
								<bean:write name="message" />
							</html:messages>
						</logic:messagesPresent>
					</td>
				</tr>
				<tr>
					<td>
						<div id="divPantSec" style="visibility: false;">
						</div>
					</td>
				</tr>
				<tr>
					<td width="100%">
						<tiles:insert attribute="body" ignore="true" />
					</td>
				</tr>
			</table>
		</div>
		</div>
</body>
</html:html>