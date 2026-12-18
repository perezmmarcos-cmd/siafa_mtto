<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
	<link rel="stylesheet" type="text/css"
		href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
	<link rel="stylesheet" type="text/css"
		href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />
	<script src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'></script>
<table align="left" width="100%" cellspacing="0" cellpadding="0"
	border="0">
	<tr>
		<td width="100%">
			<div  id="generales">
				<table width="100%">

					<tr>
						<td colspan="2">
							<table width="100%" border="0">
								<tr>
									<td colspan="5" align="left" class="SubTit">
										<bean:message key="autorizaciones.scorign" />
									</td>
								</tr>
								<tr>
									<td>
										
									</td>
								</tr>
								<tr>
									<td>
										<html:link href="javaScript:jsCalcular()" styleClass="boton"
													styleId="Calcular">Consultar</html:link>
									</td>
								</tr>

								<tr>
									<td align="center">
										<table width="80%" border="1" cellpadding="1" cellspacing="0"
											class="tableDojo2">

											<thead>
												<tr>
													<th class="datos">
														<strong><bean:message
																key="autorizaciones.scorign.rubro" />
														</strong>
													</th>
													<th class="datos" colspan=3>
														<strong><bean:message
																key="autorizaciones.scorign.t" />
														</strong>
													</th>
												</tr>
											</thead>
											<tbody>
												<tr>
													<td colspan=4 class="datos" bgcolor="#8a8a8a">
														<strong><bean:message
																key="autorizaciones.scorign.intervenientes" />
														</strong>
													</td>
												</tr>
												<tr>
													<td align="left" class="datos">
														<bean:message key="autorizaciones.scorign.balance.caja" />
													</td>
													<td align="right">
														<strong><bean:write name="autorizacionesHomeForm" property="scoring.balCaja" format="$ ###,##0.00"/></strong>
													</td>
													<td align="right">
														<strong>$0.00</strong>
													</td>
													<td align="right">
														<strong>$0.00</strong>
													</td>
												</tr>
												<tr>
													<td align="left" class="datos">
														<bean:message key="autorizaciones.scorign.ratio.cobertura" />
													</td>
													<td align="right">
														<strong><bean:write name="autorizacionesHomeForm" property="scoring.cobertura" format="##0.00"/></strong>
													</td>
													<td align="right">
														<strong>0</strong>
													</td>
													<td align="right">
														<strong>0</strong>
													</td>
												</tr>
												<tr bgcolor="#FFD7CF">
													<td align="left" class="datos" bgcolor="#FFD7CF">
														<bean:message
															key="autorizaciones.scorign.dictamen.balance.caja" />
													</td>
													<td bgcolor="#FFD7CF">
														<strong><bean:write name="autorizacionesHomeForm" property="scoring.dicBc" /></strong>
													</td>
													<td bgcolor="#FFD7CF">
														<strong></strong>
													</td>
													<td bgcolor="#FFD7CF">
														<strong></strong>
													</td>
												</tr>
												<tr>
													<td align="left" class="datos">
														<bean:message
															key="autorizaciones.scorign.probabilidad.mora" />
													</td>
													<td align="right">
														<strong><bean:write name="autorizacionesHomeForm" property="scoring.probMor" format="##0.00"/>%</strong>
													</td>
													<td align="right">
														<strong></strong>
													</td>
													<td align="right">
														<strong></strong>
													</td>
												</tr>
												<tr bgcolor="#FFD7CF">
													<td align="left" class="datos">
														<bean:message key="autorizaciones.scorign.dictamen.perfil" />
													</td>
													<td>
														<strong><bean:write name="autorizacionesHomeForm" property="scoring.dicPerfil" /></strong>
													</td>
													<td>
														<strong></strong>
													</td>
													<td>
														<strong></strong>
													</td>
												</tr>
												<tr bgcolor="#DB726B">
													<td align="left" class="datos">
														<bean:message
															key="autorizaciones.scorign.dictamen.automatico.interveniente" />
													</td>
													<td>
														<strong><bean:write name="autorizacionesHomeForm" property="scoring.dicPerfil" /></strong>
													</td>
													<td>
														<strong></strong>
													</td>
													<td>
														<strong></strong>
													</td>
												</tr>
												<tr bgcolor="#DB726B">
													<td align="left" class="datos">
														<bean:message
															key="autorizaciones.scorign.dictamen.buro.interveniente" />
													</td>
													<td>
														<strong>DUDA</strong>
													</td>
													<td>
														<strong></strong>
													</td>
													<td>
														<strong></strong>
													</td>
												</tr>
												<tr bgcolor="#DB726B">
													<td align="left" class="datos">
														<bean:message
															key="autorizaciones.scorign.dictamen.final.interveniente" />
													</td>
													<td>
														<strong><bean:write name="autorizacionesHomeForm" property="scoring.dicFinal" /></strong>
													</td>
													<td>
														<strong></strong>
													</td>
													<td>
														<strong></strong>
													</td>
												</tr>
												<tr>
													<td colspan=4 align=center bgcolor="#8a8a8a">
														<strong> <bean:message
																key="autorizaciones.scorign.operacion" />
														</strong>
													</td>
												</tr>
												<tr align="center" bgcolor="#ff5b5b">
													<td align="left" class="datos" bgcolor="#ff5b5b" colspan=1>
														<bean:message
															key="autorizaciones.scorign.dictamen.operacion" />
													</td>
													<td colspan=3>
														<strong> <bean:write name="autorizacionesHomeForm" property="scoring.dicBuro" /></strong>
													</td>
												</tr>
												<tr align="center" bgcolor="#ff5b5b">
													<td align="left" bgcolor="#ff5b5b" class="datos">
														<strong> <bean:message
																key="autorizaciones.scorign.dictamen.buro.operacion" />
														</strong>
													</td>
													<td colspan=3>
														<strong>DUDA</strong>
													</td>
												</tr>
												<tr align="center" bgcolor="#FF2222">
													<td align="left" bgcolor="#FF2222" class="datos">
														<strong><bean:message
																key="autorizaciones.scorign.dictamen.final" />
														</strong>
													</td>
													<td colspan=3>
														<strong><bean:write name="autorizacionesHomeForm" property="scoring.dicFinalop" /></strong>
													</td>
												</tr>
											</tbody>
										</table>
									</td>

								</tr>

							</table>
						</td>
					</tr>
				</table>
			</div>
		</td>
	</tr>
</table>

