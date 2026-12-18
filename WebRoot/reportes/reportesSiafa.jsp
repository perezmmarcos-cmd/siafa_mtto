<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<script type="text/javascript">
function jsCarga() {
}
</script>
<html:form method="POST" action="/reportesSiafa">
	<table align="center" width="100%">
		<tr class="pestana" align="center">
			<td>
				<table width="100%">
					<tr>
						<td>
							<body class="Home">
								<table width="100%" height="100%" border="0" cellpadding="0"
									cellspacing="0">
									<tr>
										<td align="center" valign="middle">
											<table width="100" border="0" cellpadding="0" cellspacing="0">
												<tr>
													<td>
														<object
															classid="clsid:D27CDB6E-AE6D-11cf-96B8-444553540000"
															codebase="http://download.macromedia.com/pub/shockwave/cabs/flash/swflash.cab#version=7,0,19,0"
															width="800" height="540">
															<param name="movie"
																value="<%=request.getContextPath()%>/media/images/dashInter.swf?ctxAct=<%=request.getContextPath()%>" />
															<param name="quality" value="high" />
															<param name="path" value="<%=request.getContextPath()%>" />
															<param name="wmode" value="transparent" />
															<embed
																src="<%=request.getContextPath()%>/media/images/dashInter.swf"
																quality="high"
																pluginspage="http://www.macromedia.com/go/getflashplayer"
																type="application/x-shockwave-flash" width="800"
																height="540">
															</embed>
														</object>
													</td>
												</tr>
											</table>
										</td>
									</tr>
								</table>
							</body>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
</html:form>
