<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script>
	function jsGenerarReporte(){
		
		if (!jsRequeridosTodos("fechaInicial,fechaFinal", document.siafaForm)) {
			alert('Ambas fechas son requeridas para generar el reporte');
			return;
		} 
		
		calculos.getValidacionRangoFechas(document.getElementById("fechaInicial").value,document.getElementById("fechaFinal").value,function(result){
			if(result != '') {
	            alert(result);
	        } else {
	        	document.getElementById("op").value = "generarArchivo";
	        	document.getElementById("subOp").value = "Jato";
				document.siafaForm.submit();
	        }
		});
	}
	
	function jsLimpiar() {
		document.getElementById("fechaInicial").value= "";
		document.getElementById("fechaFinal").value= "";
	}
	
	function jsSubmit() {
		siafaForm.op.value = 'generarArchivo';
	  	siafaForm.submit();
	}
	
	function jsCarga() {}
	
</script>
<html:form method="REQUEST" action="/rptSiafa/comercial/ReportesJato">
<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr><td height="30px">&nbsp;</td></tr>
	
	<tr>
		<td  align="center">
			<fieldset style="width: 700px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Fecha Activación Contrato
					</legend>
					<table >	
						<tr><td height="5px" /></tr>
						<tr>
							<td class="datosEtiqueta">Inicio:</td>
			        		<td width="120px">
								<html:text name="siafaForm" property="fechaInicial" styleId="fechaInicial" readonly="true" styleClass="datosTxtEntrada" size="15"/>
							</td>
							<td width="20px">
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
									<script type="text/javascript">
									  Calendar.setup({
									  inputField     :    "fechaInicial",
									  ifFormat       :    "%d/%m/%Y",
									  button         :    "imgCalendario1",
										disableFunc: function(date) {
			          						var now= new Date();
			        						return (date.getTime() >= now.getTime());
			    						}
										});
									</script>
							</td>
							<td width="20px">&nbsp;</td>
				            <td class="datosEtiqueta">Fin:</td>
				        	<td width="120px">
								<html:text name="siafaForm" property="fechaFinal" styleId="fechaFinal" readonly="true" styleClass="datosTxtEntrada" size="15"/>
							</td>
							<td width="20px">
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
								<script type="text/javascript">
								  Calendar.setup({
								  inputField     :    "fechaFinal",
								  ifFormat       :    "%d/%m/%Y",
								  button         :    "imgCalendario2",
									disableFunc: function(date) {
		          						var now= new Date();
		        						return (date.getTime() >= now.getTime());
		    						}
									});
								</script>
							</td>
						</tr>
					</table>
				</fieldset>
			</td>
		</tr>
		<tr height="30px"><td>&nbsp;</td></tr>
		<tr>
			<td width="100%" align="center">
				<table>
		             <tr>	
		           		<td align="left">
	  	    				<table width="340px" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td>
										<botonTag:boton action="Generar Reporte" id="btnGenerarRpt" call="jsGenerarReporte();" proceso="3" name="siafaForm" />	
									</td>
									<td>
									</td>
								</tr>
							</table>
						</td>
						<td width="70px"></td>
		           		<td width="80px" align="right">
	  	    				<html:button property="btnLimpiar" value="Limpiar" styleClass="boton" onclick="jsLimpiar()"/>
						</td>
	       			</tr>
				</table>
			</td>
		</tr>
 </table>
  <html:hidden name="siafaForm" property="op"/>
  <html:hidden name="siafaForm" property="subOp" styleId="subOp"/>
</html:form>
