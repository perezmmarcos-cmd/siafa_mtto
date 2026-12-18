<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>

<table border="0" align="left" cellpadding="0" cellspacing="0">
	<tr>
		<td>
			<div id="menuAutorizaciones">
				<ul id="primary">
					<logic:present name="menuAutorizaciones">
						<logic:iterate id="item" name="menuAutorizaciones">
							<li>
								<html:link action="${item.link}">
									<span> 
										<bean:write name="item" property="descripcion" /> 
									</span>
								</html:link>
							</li>
						</logic:iterate>
					</logic:present>
				</UL>
			</div>
		</td>
	</tr>
</table>