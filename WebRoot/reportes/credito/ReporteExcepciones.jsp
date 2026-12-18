<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script type="text/javascript">
		function jsGenerarReporte() {	
			if (!jsRequeridosTodos("cboPeriodo", document.siafaForm)) {
					alert('Todos los filtros son requeridos para generar el reporte');
					return;
			} 
			document.getElementById("op").value = "generarArchivo";
			document.getElementById("subOp").value = "E";
			document.siafaForm.submit();	
		}
		
</script>
<html:form method="REQUEST" action="/rptSiafa/credito/ReporteExcepciones">
	<table width="95%" align="center">
		<tr>
			<td height="35px">
			</td>
		</tr>
		<tr>
			<td align="center">
				<fieldset
					style="width: 90%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Parametros
					</legend>
					<table width="60%" align="center">
						<tr>
							<td class="datos" width="100px" align="left">
								Periodo (YYYYMM):
							</td>
							<td align="left" width="200px">
								<html:select property="cboPeriodo" styleId="cboPeriodo">
									<html:option value="" key="seleccionar" />
									<html:optionsCollection label="periodo" value="idPeriodo" property="periodosContables" />
								</html:select>
							</td>
							
						</tr>
					</table>
				</fieldset>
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
							<botonTag:boton action="Generar&nbsp;Reporte" id="btnRptGenerar" call="jsGenerarReporte();" proceso="3" name="siafaForm" />	
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>