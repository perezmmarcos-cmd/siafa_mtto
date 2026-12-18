<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<table width="100%" border="0" align="left" cellpadding="0" cellspacing="0">
	<tr>
		<td>
			<div id="submenuRojo">
				<ul id="primary">
					<logic:present name="siafaForm" property="pantallaBean.submenu">
						<logic:iterate id="item" name="siafaForm" property="pantallaBean.submenu">
							<li>
								<logic:notEqual name="siafaForm" property="cvePantallaActiva"  value="${item.cvePantalla}">
									<logic:notEmpty name="siafaForm" property="idEntidad">									
										<html:link action="${item.link}&idEntidad=${siafaForm.idEntidad}">
											<div id="submenuRojo_no_selecc">
												<bean:write name="item" property="descripcion" />
											</div>	
										</html:link>
									</logic:notEmpty>
									<logic:empty name="siafaForm" property="idEntidad">
										<div id="submenuRojo_no_sele_2">
											<bean:write name="item" property="descripcion" />
										</div>	
									</logic:empty>	
								</logic:notEqual>
								<logic:equal name="siafaForm" property="cvePantallaActiva"  value="${item.cvePantalla}">
									<div id="submenuRojo_selecc">
										<bean:write name="item" property="descripcion" />
									</div>	
								</logic:equal>	
							</li>
						</logic:iterate>
					</logic:present>
				</UL>
			</div>
		</td>
	</tr>
	<tr><td height="1px" bgcolor="#8D0B0B" width="100%" align="left"></td></tr>
</table>