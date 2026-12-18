<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<tr class="pestana" align="center">
	<td>
		<table width="100%" border="0" cellpadding="0" cellspacing="0">
			<tr>
				<td align="center" class="TitPrinc" width="100%">
					<bean:write name="siafaForm" property="pantallaBean.titulo" />
					<logic:notEmpty name="siafaForm" property="nombreSubPantalla">
						&nbsp;-&nbsp;<bean:write name="siafaForm" property="nombreSubPantalla" /> 
					</logic:notEmpty>
					<logic:notEmpty name="siafaForm" property="nombrePantallaActiva">
						&nbsp;-&nbsp;<bean:write name="siafaForm" property="nombrePantallaActiva" />
					</logic:notEmpty>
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

