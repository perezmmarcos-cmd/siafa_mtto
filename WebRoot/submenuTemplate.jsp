<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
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
	
	<link rel="SHORTCUT ICON" href="<%=request.getContextPath()%>/media/images/logo.ico"/>
	
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/media/css/EstiloFM.css"  >
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/media/css/EstiloSubmenu.css" >
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/media/css/EstiloSubmenuRojo.css" >
	
	<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />	
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 		
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />

	<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/tools.js"></script>	
	<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/fm-1.0.0.js"></script>
	 
	<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/menus.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/cobranza.js"></script>	
	<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/calculos.js" ></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/credito.js" ></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/catalogos.js"></script>	
	<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/procesosActivos.js"></script>
    <script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>


	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
	
	<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
	
	
	
	<script language="javascript">
			window.name="siafaTemplate";
			
			function jsVerificarF5(){
				var tecla=window.event.keyCode;
				if (tecla==116) {
					event.keyCode=0;
					event.returnValue=false;
				}
			}
			
			// Valida la tecla oprimida y si es Enter, lanza el evento click del boton indicado
			function jsValidaEnter(boton){
				if(window.event.keyCode == 13) {
					 document.getElementById(boton).click();
				}
			}
			
			
			function jsCarga(){}
	</script>
	<html:base/>
</head>
<body onload="javascript:iniciaMascara();jsCarga();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv />
	<div id="divBody">
		<html:form method="REQUEST" action="${siafaForm.action}">
			<table align="right" width="100%" border="0" cellpadding="0" cellspacing="0" >
					<tr>
					<td width="100%"><tiles:insert attribute="tituloPantalla" /></td>
				</tr>
				<tr>	
					<td width="100%">
						<table align="right" width="99%" border="0" cellpadding="0" cellspacing="0">
							<tr>
								<td>
									<tiles:insert attribute="submenu" />
								</td>
							</tr>
							<tr><td height="2px" ></td></tr>
							<tr>
								<td>
									<!-- <fieldset
										style="width: 100%; border-top-color: #333333; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
									 -->
										<table width="99%" border="0" align="right">
											<tr>
												<td>
													<div id="divEdicion" style="visibility: false;"/>
												</td>
											</tr>
											<tr>
												<td width="100%"><tiles:insert attribute="resumen" ignore="true" /></td>
											</tr>
											<tr>
												<td width="100%"><tiles:insert attribute="subsubmenu" ignore="true" /></td>
											</tr>
											<tr>
												<td width="100%"><tiles:insert attribute="body" ignore="true"/></td>
											</tr>
										</table>
									<!--</fieldset>-->
								</td>
							</tr>
						</table>
					</td>				
				</tr>
			</table>
			<html:hidden name="siafaForm" property="idEntidad" styleId="idEntidad" />
		</html:form>
	</div>
</body>
</html:html>