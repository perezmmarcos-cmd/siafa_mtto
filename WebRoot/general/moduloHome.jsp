<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>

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
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		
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

	<body  class="Home" onload="javascript:iniciaMascara();jsCarga();" onKeyDown="javascript:jsVerificarF5()">
		<botonTag:maskDiv />
		
		<div id="bgTopDiv">
		
			<div id="divBody">
				<table align="right" width="100%" border="0" cellpadding="0" cellspacing="0" >
					<tr>
						<td>
							<tiles:insert attribute="tituloPantalla" />
						</td>
					</tr>
			  		<tr>
						<td width="100%">
							<table align="right" width="99%" border="0" cellpadding="0" cellspacing="0">
								<tr>
									<td>
										<tiles:insert attribute="submenu" />
									</td>
								</tr>
							</table>
						</td>				
					</tr>
				</table>
			</div>
		</div>
	</body>
</html:html>
