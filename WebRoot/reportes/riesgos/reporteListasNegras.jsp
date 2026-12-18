<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script>
function jsGenerarReporte() {
	if(document.getElementById("fechaInicio").value == "" || document.getElementById("fechaFinal").value == "" )  {
		alert("ingresar ambas fechas para continuar");
	}else{
		document.getElementById("op").value = "generarArchivo";
		document.getElementById("subOp").value = "listasNegras";
		document.siafaForm.submit();
	}

}

</script>

<html:form method="REQUEST" action="/reportes/riesgos/ReporteListasNegrasAction">
	<table>
		<tr>
			<td class="SubTit">
							Reporte Listas Negras
			</td>
		</tr>
		<tr>
			<td>
			</td>
		</tr>
		
		<tr>
			<td>
				<table>
						
						
						
						<tr>
						
				            <td>
				            Fecha Inicio:
				              <html:text name="siafaForm" property="fechaInicio" styleId="fechaInicio" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaInicio",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario1"});
				                </script>
				            </td>

				            <td>
				            Fecha Fin:
				              <html:text name="siafaForm" property="fechaFinal"  styleId="fechaFinal" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaFinal",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario2"});
				                </script>
				            </td>
							</tr>
			  	  	
			  	  	<tr>
					<td>
					</td>
					</tr>
			  	  	
					<tr>
				
						<td>
							<a href="#" type="button" class="boton" id="btnModificar" onclick="jsGenerarReporte()">Generar</a>	
						</td>
					</tr>
				</table>

			</td>
		</tr>
		
		
	</table>
	<nested:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
