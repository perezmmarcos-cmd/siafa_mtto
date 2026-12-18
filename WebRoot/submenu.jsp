<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<div id="submenuSiafa">
	<ul id="primary">
		<logic:present name="siafaForm" property="pantallaBean.menu">
			<logic:iterate id="item" name="siafaForm" property="pantallaBean.menu">
				<li class="nivel1">

					<logic:empty name="item" property="subMenu">
						<html:link action="${item.link}">
							<bean:write name="item" property="descripcion" />
						</html:link>
					</logic:empty>

					<logic:notEmpty name="item" property="subMenu">
						<span id="ssubmenuSiafa">
							<bean:write name="item" property="descripcion" />
						</span>
						<ul id="secondary">
							<logic:iterate id="subMenuId" name="item" property="subMenu" indexId="item2">
								<li class="nivel2">
									<html:link action="${subMenuId.link}">
										<bean:write name="subMenuId" property="descripcion" />
									</html:link>
								</li>
							</logic:iterate>
						</ul>
					</logic:notEmpty>
				</li>
			</logic:iterate>
		</logic:present>
	</UL>
</div>
