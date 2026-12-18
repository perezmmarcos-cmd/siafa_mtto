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
<head>
<title><bean:message key="general.titulo"/></title>
<script>
function jsVerificarF5(){
	var tecla=window.event.keyCode;
		if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
	}
}
		
function jsSeteoSeguros(){
		var auto = document.getElementById('seguroAuto').value;
		var vida = document.getElementById('seguroVida').value;
		var idProsOper = document.getElementById("idProsOper").value
		alert(auto);
		alert(vida);
		alert(idProsOper);
		
		document.location.href("<%=request.getContextPath()%>/MultiCotizador.do?op='seteoSeguros'&idProsOper="+document.getElementById("idProsOper").value&seguroAuto=auto&seguroVida=vida,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");

	
}
		

</script>
	</head>
	<body onload="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
		<botonTag:maskCobran />
		<div id="divBody">
			<html:form method="POST" action="/Cotizador">
				<table align="center" width="95%">
					<tr class="pestana" align="center">
						<td width="100%">
							<table width="100%">
								<tr>
									<td colspan="4" align="center" class="TitPrinc">
										MultiCotizador
									</td>
								</tr>
							</table>
						</td>
					</tr>

					<tr>
						<td width="100%">
							<table width="95%" border="0" align="center" cellpadding="0"
								cellspacing="0">
								<tr>
									<td>
										<table width="90%" border="0" cellpadding="0" cellspacing="0">
											<logic:messagesPresent>
												<html:messages id="error">
													<tr>
														<td class="Estilo3">
															<bean:write name="error" />
														</td>
													</tr>
												</html:messages>
											</logic:messagesPresent>
											<html:messages id="msg" message="true">
													<tr class="Estilo3">
													<td>
														<bean:write name="msg" />
													</td>
												</tr>
											</html:messages>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
				
				<table>
				<tr>
					<td class="LabelRed">
						Seguro Auto
					</td>
					<td class="LabelRed">
					<html:text property="seguroAuto" styleId="seguroAuto"
						size="12" maxlength="11"
						onkeypress="KeyPressNum2(12,2,this);"
						onfocus="this.value=strQuitaComas(this.value)" />
					</td>
				 </tr>
				 <tr>
					<td class="LabelRed">
						Seguro Vida
					</td>
					<td class="LabelRed">
					<html:text property="seguroVida" styleId="seguroVida"
						size="12" maxlength="11"
						onkeypress="KeyPressNum2(12,2,this);"
						onfocus="this.value=strQuitaComas(this.value)" />
					</td>
				 </tr>
				</table>
				
				<table>
				<tr>
					<td width="19%">
						<a href="#" type="button" class="boton"
							id="btnModificar" onclick="jsSeteoSeguros()">Enviar</a>
					</td>
				</tr>
				</table>
				
				
				<html:hidden name="frmOperaciones" property="idProsOper" styleId="idProsOper" />
				<html:hidden name="frmOperaciones" property="op" styleId="op" />
			</html:form>
		</div>
	</body>
</html:html>