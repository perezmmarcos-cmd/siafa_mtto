<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<script type="text/javascript">
		function jsGenerarReporte() {
			
			if (!jsRequeridosTodos(",cboPeriodo", document.siafaForm)) {
				alert('Todos los filtros son requeridos para generar el reporte');
				return;
			} 
			
		    document.getElementById("op").value = "generarArchivo";			
			document.siafaForm.submit();	
		}
		function jsCarga() {}
</script>
<html:form method="REQUEST" action="/rptCarteraXOficina">
	<tr>
		<td class="SubTit">Reporte Cartera por Oficina</td>
	</tr>  		
	<tr><td height="50px">&nbsp;</td></tr>
	<tr>
		<td align="center">
			<table width="75%" align="center">
				<tr>
					<td>
						<table width="60%" align="center">
							<tr>

								<td class="datos">
									<bean:message key="ProcesosContables.fechaInicio" />
								</td>
								<td>
									&nbsp;
								</td>
								<td>
									<html:text property="txtFechaInicio" size="16" styleId="txtFechaInicio" readonly="true" styleClass="datosTxtEntrada" />
									&nbsp;	
									<img
										src="<%=request.getContextPath()%>/media/images/calendar.gif"
										id="imgCalendario1" border="0" />
									<script type="text/javascript">
										Calendar.setup( {
											inputField : "txtFechaInicio",
											ifFormat : "%d/%m/%Y",
											button : "imgCalendario1"
										});
									</script>
								</td>

								<td class="datos" width="100px" align="left">
									Periodo:
								</td>
								<td align="left" width="200px">
									<nested:select property="cboPeriodo" styleId="cboPeriodo">
										<html:option value="" key="seleccionar"> </html:option>
										<nested:optionsCollection label="periodo" value="idPeriodo" property="periodosContables" />
									</nested:select>
								</td>	
							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<td height="35px">
					</td>
				</tr>
				<tr>
					<td width="100%" align="center">
						<table width="300px" border="0" cellspacing="0" cellpadding="0">
							<tr>
								<td>
									<html:link href="javaScript:jsGenerarReporte()"
										styleClass="boton" styleId="btnGenerarReporte">Generar Reporte</html:link>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
			<nested:hidden name="siafaForm" property="op" styleId="op" />
		</td>
	</tr>
</html:form>
