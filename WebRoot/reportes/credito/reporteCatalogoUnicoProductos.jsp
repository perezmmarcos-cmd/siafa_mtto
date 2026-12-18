<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<script type="text/javascript">
		function jsGenerarReporte(opc) {

			if (!jsRequeridosTodos("cboPeriodo", document.siafaForm)) {
					alert('Todos los filtros son requeridos para generar el reporte');
					return;
			}
			if(opc != null){
							
				if (opc == '1'){
					document.getElementById("op").value = "generarArchivo";
					document.getElementById("subOp").value = "1";
					document.siafaForm.submit();	
				}else if (opc == '2'){
					document.getElementById("op").value = "generarArchivo";
					document.getElementById("subOp").value = "2";
					document.siafaForm.submit();	
				}else {
					document.getElementById("op").value = "generarArchivo";
					document.getElementById("subOp").value = "3";
					document.siafaForm.submit();	
				}
			}
		}
		
</script>
<html:form method="REQUEST" action="/ReporteCatalogoUnicoProductos">
	<tr>
		<td class="SubTit">Reporte Catalogo Unico de Productos</td>
	</tr>  		
	<tr><td height="50px">&nbsp;</td></tr>
	<tr>
		<td align="center">
			<table width="75%" align="center">
				<tr>
					<td>
						<fieldset
							style="width: 90%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
							<legend>
								Parámetros
							</legend>
							<table width="60%" align="center">
								<tr>
									<td class="datos" width="100px" align="left">
										Periodo (YYYYMM):
									</td>
									<td align="left" width="200px">
										<nested:select property="cboPeriodo" styleId="cboPeriodo">
											<html:option value="" key="seleccionar" />
											<nested:optionsCollection label="periodo" value="idPeriodo"
												property="periodosContables" />
										</nested:select>
									</td>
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
									<html:link href="javaScript:jsGenerarReporte('1')"
										styleClass="boton" styleId="btnGenerarReporte">Productos_General</html:link>
								</td>
								<td>
									<html:link href="javaScript:jsGenerarReporte('2')"
										styleClass="boton" styleId="btnGenerarReporte">Productos_Base_Operativa</html:link>
								</td>
								<td>
									<html:link href="javaScript:jsGenerarReporte('3')"
										styleClass="boton" styleId="btnGenerarReporte">Productos_CNR</html:link>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
			<nested:hidden name="siafaForm" property="op" styleId="op" />
			<nested:hidden name="siafaForm" property="subOp" styleId="subOp" />
		</td>
	</tr>
</html:form>