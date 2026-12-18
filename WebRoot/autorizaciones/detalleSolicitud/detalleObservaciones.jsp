<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>

<script type="text/javascript">
	function jsCarga() {
		return null;
	}
</script>

<table width="100%">
	<tr>
		<td width="100%" colspan="2">

			<table width="100%" border="0">
				<tr>
					<td colspan="5" align="center" class="SubTit">
						<bean:message
							key="autorizaciones.observaciones.documentacion.oportada" />
					</td>
				</tr>
				<tr>
					<td colspan=2>
						<table width="100%">
							<tr>
								<td class="datos3" width="10%">
									SOLICITANTE
								</td>
								<td class="input-upper" colspan=3>
									<bean:write name="autorizacionesHomeForm" property="solicitud.cliente.nombreCompletoN" />
								</td>
							</tr>
						</table>
					</td>
				</tr>
				<%
					int c = 0;
				%>
				<tr>
					<td width="50%" valign="top">
						<table width="100%">
								<logic:iterate name="autorizacionesHomeForm" property="documentosTitular" id="docsTitular">
									<tr style="border-top: 0px; border-bottom: 0px;">
										<%
											if (c % 2 == 0) {
										%>
										<td class="datos3s" width="20%">
											<bean:write name="docsTitular" property="id.catTipoDocumentos.descripcion" />&nbsp;
										</td>
										<td class="input-upper">
											<bean:write name="docsTitular" property="descripcion" />&nbsp;
										</td>
										<%
											}c++;
										%>
									</tr>
								</logic:iterate>
						</table>
					</td>
					<%
						c = 0;
					%>
					<td width="50%" valign="top">
						<table width="100%">
							<logic:iterate name="autorizacionesHomeForm" property="documentosTitular" id="docsTitular">
								<tr style="border-top: 0px; border-bottom: 0px;">
									<%
										if (c % 2 != 0) {
									%>
									<td class="datos3s" width="20%">
										<bean:write name="docsTitular" property="id.catTipoDocumentos.descripcion" />&nbsp;
									</td>
									<td class="input-upper">
										<bean:write name="docsTitular" property="descripcion" />&nbsp;
									</td>
									<%
										}c++;
									%>
								</tr>
							</logic:iterate>
						</table>
					</td>
				</tr>
			</table>
		</td>
	</tr>
	<tr>
		<td width="50%" valign="top">

			<table width="100%" border="0">
				<thead>
					<tr>
						<th colspan="5" align="center" class="SubTit">
							<bean:message
								key="autorizaciones.observaciones.documento.avales.fisicos" />
						</th>
					</tr>
				</thead>
				<tbody>
					<logic:present name="autorizacionesHomeForm" property="documentosAval">
						<tr>
							<td class="input-upper" colspan="2">
								<logic:present name="autorizacionesHomeForm" property="aval.id">
										<bean:write name="autorizacionesHomeForm" property="aval.id.nombre" />
								</logic:present>
							</td>
						</tr>
						<logic:iterate name="autorizacionesHomeForm" property="documentosAval" id="docsAval">
							<tr>
								<td class="datos3" width="24%">
									<bean:write name="docsAval" property="id.catTipoDocumentos.descripcion" />
									&nbsp;
								</td>
								<td class="input-upper" width="76%">
									<bean:write name="docsAval" property="descripcion" />
									&nbsp;
								</td>
							</tr>
						</logic:iterate>
					</logic:present>
					<logic:notPresent name="autorizacionesHomeForm" property="documentosAval">
						<td class="input-upper">
							No hay datos.
						</td>
					</logic:notPresent>
				</tbody>
			</table>
		</td>
		<td width="50%" height="100%" valign="top">
			<table width="100%" border="0" height="100%">
				<thead>
					<tr>
						<th align="center" class="SubTit">
							<bean:message key="autorizaciones.depositarios" />
						</th>
					</tr>
				</thead>
				<tbody>
					<tr>
						<td class="input-upper">
							<logic:present name="autorizacionesHomeForm" property="depositario.fisicas">
								<bean:write name="autorizacionesHomeForm" property="depositario.fisicas.nombre" />&nbsp;
								<bean:write name="autorizacionesHomeForm" property="depositario.fisicas.paterno" />&nbsp;
								<bean:write name="autorizacionesHomeForm" property="depositario.fisicas.materno" />&nbsp;
							</logic:present>
							<logic:notPresent name="autorizacionesHomeForm" property="depositario">
									Nombre del depositario.
							</logic:notPresent>
						</td>
					</tr>
					<tr></tr>
					<tr></tr>
					<tr>
					</tr>
					<tr>
					</tr>
					<tr>
					</tr>
				</tbody>
			</table>
		</td>
	</tr>
	
</table>


