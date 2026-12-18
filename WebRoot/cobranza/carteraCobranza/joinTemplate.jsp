<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
<title><bean:message key="titulo.cobranzaJoin" /></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script type='text/javascript' src='<%=request.getContextPath()%>/scripts/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script language="javascript">
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	function jsSubmit(op)
	{
		frmCobranzaJoin.op.value = op;
		frmCobranzaJoin.submit();
		//alert(op);
	}
	
	function jsAsignaRfc(rfc)
	{
		document.getElementById("idrfc").value=rfc;	
		jsSubmit("asignar");
	}
	
	window.name="joinTemplate";
</script>
<html:base/>
</head>
<body onload="javascript:iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
<botonTag:maskDiv/>
<html:form method="POST" action="/CobranzaJoin">
			<table align="center" width="95%">
				<tr class="pestana" align="center">
					<td>
						<table width="100%" border="0">
							<tr>
								<td colspan="4" align="center" class="TitPrinc">
									<table cellpadding="0" cellspacing="0" border="0" width="100%">
										<tr>
											<td width="100%"><tiles:getAsString name="titulo" ignore="true" /></td>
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
							<html:messages id="error"><bean:write name="error" /></html:messages>
						</logic:messagesPresent>
					</td>
				</tr>
				<tr>
					<td class="mensaje" align="left">
						<logic:messagesPresent message="true">
							<html:messages id="message" message="true"><bean:write name="message" /></html:messages>
						</logic:messagesPresent>
					</td>
				</tr>							
			
				<tr>
					<td width="100%" align="center">
						<tiles:insert attribute="body" ignore="true"/>
					</td>
				</tr>
				
			</table>
	<html:hidden property="op" styleId="idop" />
	<html:hidden property="rfc" styleId="idrfc" />
</html:form>
</body>
</html:html>