<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title><bean:message key="general.titulo" /></title>
		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
		<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
	</head>
	<e>
		<html:form method="POST" action="/scoringReglasElicitadas">
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="SubTit" align="center">
						<bean:message key="Autorizaciones.DetalleSolicitud.scoring.reglasElicitadas" />
					</td>
				</tr>
				<tr>
					<td class="mensaje">
						<logic:messagesPresent message="true">
							<html:messages id="message" message="true">
								<bean:write name="message" />
							</html:messages>
						</logic:messagesPresent>
					</td>
				</tr>
				<tr>
					<td align="left" height="10px">
						
					</td>
				</tr>	
				<tr>
					<td align="left">
						<display:table name="autorizacionesHomeForm.scoringReglases" id="regla" pagesize="5" 
								class="EstiloFM" style="datosConFondo" excludedParams="*" 
								requestURI="/scoringReglasElicitadas.do">
							<display:column title="Id" headerClass="hd1" style="Width:20px; text-align: center;">
					    		<nested:write name="regla" property="idRegla" />
					    	</display:column>			
					    	<display:column title="Nombre Regla" headerClass="hd1" style="Width:100px; text-align: left;">
					    		<nested:write name="regla" property="nombre" />
					    	</display:column>
					    	<display:column title="Dictamen Antes Regla" headerClass="hd1" style="Width:100px; text-align: left;">
					    		<nested:write name="regla" property="catDictamenByDictamenAntesRegla.descripcion" />
					    	</display:column>
					    	<display:column title="Dictamen Despues Regla" headerClass="hd1" style="Width:100px; text-align: left;">
					    		<nested:write name="regla" property="catDictamenByDictamenDespuesRegla.descripcion" />
					    	</display:column>
					    	<display:column title="Valor" headerClass="hd1" style="Width:100px; text-align: left;">
					    		<nested:write name="regla" property="valor" />
					    	</display:column>
						</display:table>
					</td>
				</tr>
				<tr>
					<td class="Estilo3" align="center">
						<logic:messagesPresent>
							<html:messages id="error">
								<bean:write name="error" />
							</html:messages>
						</logic:messagesPresent>
					</td>
				</tr>
			</table>
			<html:hidden name="autorizacionesHomeForm" property="op"/>
			<html:hidden name="autorizacionesHomeForm" property="idScoringPerfil"/>
		</html:form>
	</body>
</html>
