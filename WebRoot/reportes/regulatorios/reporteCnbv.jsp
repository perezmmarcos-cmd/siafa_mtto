<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>


<script>
	function jsGenerarReporte() {
		
		if (!jsRequeridosTodos("cboSeries,cboReportes,cboPeriodo,cboFormato", document.siafaForm)) {
			alert('Todos los filtros son requeridos para generar el reporte');
			return;
		} 
		document.getElementById("op").value = "generarArchivo";
		document.siafaForm.submit();
	}

	function jsSeries(idSerie){
		if(idSerie == ""){
			return;
		}
		catalogos.getReportesCNBV(idSerie,function(data){
			fillClaveDescripcionSelect(data, "cboReportes");									  	
		});
	}

	
	function jsLimpiar(){
		document.siafaForm.cboReportes[0].selected = true;
		document.siafaForm.cboSeries[0].selected = true;
		document.siafaForm.cboPeriodo[0].selected = true;
		document.siafaForm.cboFormato[0].selected = true;
}
	

</script>
<html:form method="REQUEST" action="/reportes/regulatorios/ReporteCnbv">
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="left">
							Reporte Regulatorio Cnbv
			</td>
		</tr>
		<tr>
			<td height="50px">
			</td>
		</tr>
	</table>
	<table width="95%" align="center">
		<tr>
			<td align="center">
				<table width="800px" border="0" align="center">

				  <tr>
				  		<td class="datos" align="left" width="110px">
							Serie:  &nbsp;
											</td>
						<td width="150px" align="left">
							<nested:select property="cboSeries" styleId="cboSeries" onchange="jsSeries(this.value)">
								<html:option value="" key="seleccionar" />
								<option value="R04">R04</option>
								<option value="R26">R26</option>
							</nested:select>
						</td>
						
						<td class="datos" align="left" width="110px">
							Sub reporte:  &nbsp;
						</td>	
						<td width="150px" align="left">
							<nested:select property="cboReportes" styleId="cboReportes">
								<html:option value="" key="seleccionar" />
								<nested:optionsCollection label="descripcion" value="clave" property="catCnbvReportes" />
							</nested:select>
						</td>
						
				  </tr>
				  <tr><td height="10px" colspan="4" /></tr>
				  <tr>
						<td class="datos" align="left" width="110px">
							Periodo (YYYYMM): &nbsp;

						</td>
						<td width="150px" align="left" colspan="3">
							<nested:select property="cboPeriodo" styleId="cboPeriodo">
								<html:option value="" key="seleccionar" />
								<nested:optionsCollection label="periodo" value="idPeriodo"
									property="periodosContables" />
							</nested:select>
						</td>
					</tr>
					<tr><td height="10px" colspan="4" /></tr>
					
				 <tr>
				  		<td class="datos" align="left" width="110px">
							Formato:  &nbsp;
											</td>	
						<td width="150px" align="left" colspan="3">
							<nested:select property="cboFormato" styleId="cboFormato">
								<html:option value="" key="seleccionar" />
								<option value="validacion">Validacion </option>
								<option value="cnbv">CNBV</option>
							</nested:select>
						</td>
				  </tr>				
					<tr>
						<td height="40px" colspan="4" />
					</tr>
					<tr>
						<td align="center" colspan="4">
							<table>
								<tr>
									<td align="center">
										<html:link href="javaScript:jsGenerarReporte()"
											styleClass="boton" styleId="btnGenerarRpt">Generar Reporte</html:link>
									</td>
									<td width="50px" />
									<td align="center">
										<html:link href="javaScript:jsLimpiar()"
											styleClass="boton" styleId="btnBorrar">Limpiar</html:link>
									</td>
								</tr>
							</table>		
						</td>
				   </tr>
				  
				</table>
			</td>
		</tr>
	</table>
	<nested:hidden name="siafaForm" property="op" styleId="op" />
</html:form>
