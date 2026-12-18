<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<tr class="pestana" align="center">
	<td>
		<table width="100%" border="0">
			<tr class="pestana" align="center">
				<td>
					<table width="100%">
						<tr>
							<td colspan="4" align="center" class="TitPrinc">
								Autorizaciones
							</td>
						</tr>
					</table>
				</td>
			</tr>
			<tr>
				<logic:equal value="true" name="autorizacionesHomeForm" property="paginaInicio">
					<td align="center" class="comunicadoWhite">	
						<tiles:getAsString name="ingresadasReconsiderar" ignore="true"/>
					</td>
				</logic:equal>
				<logic:equal value="false" name="autorizacionesHomeForm" property="paginaInicio">
					<td align="center" class="comunicadoBlack">	
						<tiles:getAsString name="ingresadasReconsiderar" ignore="true"/>
					</td>
				</logic:equal>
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

