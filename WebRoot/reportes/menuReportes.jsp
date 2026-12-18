<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<table width="100%" border="0" align="left" cellpadding="0"
	cellspacing="0">
	<tr>
		<td>
			<div id="menuReportes">
				<ul id="primary">
					<logic:present name="siafaForm" property="menu">
						<logic:iterate id="item" name="siafaForm" property="menu">
							<li class="nivel1">

								<logic:empty name="item" property="subMenu">
									<html:link action="${item.link}">
										<bean:write name="item" property="descripcion" />
									</html:link>
								</logic:empty>

								<logic:notEmpty name="item" property="subMenu">
									<span id="smenuReporte">
										<bean:write name="item" property="descripcion" />
									</span>
								</logic:notEmpty>
								
									<ul id="secondary">
										<logic:iterate id="subMenuId" name="item" property="subMenu" indexId="item2">
											<li>
												<html:link action="${subMenuId.link}">
													<bean:write name="subMenuId" property="descripcion" />
												</html:link>
											</li>
										</logic:iterate>
									</UL>
							</li>
						</logic:iterate>
					</logic:present>
				</UL>
			</div>
		</td>
	</tr>
</table>
<nested:hidden name="siafaForm" property="user.idUsuario" styleId="idUsuario" />
<nested:hidden name="siafaForm" property="idUsr" styleId="idUsr" />




