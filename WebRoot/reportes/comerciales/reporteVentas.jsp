<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>

<script>
	function jsGenerarReporte(){
		
		if (!jsRequeridosTodos("txtFechaInicio,txtFechaFin", document.siafaForm)) {
			alert('Ambas fechas son requeridas para generar el reporte');
			return;
		} 
		
		calculos.getValidacionRangoFechas(document.getElementById("txtFechaInicio").value,document.getElementById("txtFechaFin").value,
			function(result){
				if(result != '') {
		            alert(result);
		        } else {
		        	document.getElementById("op").value = "generarArchivo";
		        	document.getElementById("subOp").value = "VentaCoordinaciones";
					document.siafaForm.submit();
		        }
			}
		);
	}

	function jsSubmit() {
			
		var path = "<%=request.getContextPath()%>/RptVentaXLS" 
		if(siafaForm.txtFechaInicio.value != "" || siafaForm.txtFechaFin.value != "") {
			
				path = path + "?";
			if(siafaForm.txtFechaInicio.value != "")
				path = path + "fini=" + siafaForm.txtFechaInicio.value;
			if(siafaForm.txtFechaInicio != "" && siafaForm.txtFechaFin.value != "")
				path = path + "&";
			if(siafaForm.txtFechaFin.value != "")
				path = path + "ffin=" + siafaForm.txtFechaFin.value;
		}
	  	window.open(path,"","menubar=NO,resizable=YES,toolbar=NO,titlebar=NO,status=NO,location=NO,top=300,left=300,width=200,height=100");

	}
	
	function jsLimpiar() {
		document.getElementById("txtFechaInicio").value= "";
		document.getElementById("txtFechaFin").value= "";
	}
	
	function jsCarga() {}
	
</script>
<html:form method="request" action="/rptSiafa/comercial/reporteVentas">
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
								<html:text name="siafaForm" property="txtFechaInicio" styleId="txtFechaInicio" readonly="true" styleClass="datosTxtEntrada" size="15"/>
							</td>
							<td width="20px">
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
									<script type="text/javascript">
									  Calendar.setup({
									  inputField     :    "txtFechaInicio",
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
								<html:text name="siafaForm" property="txtFechaFin" styleId="txtFechaFin" readonly="true" styleClass="datosTxtEntrada" size="15"/>
							</td>
							<td width="20px">
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
								<script type="text/javascript">
								  Calendar.setup({
								  inputField     :    "txtFechaFin",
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
									<!--  
										<botonTag:boton action="Generar Reporte" id="btnGenerarRpt" call="jsGenerarReporte();" proceso="3" name="siafaForm" />
									-->
										<html:button property="btnRptVenta" style="width:150px" styleClass="boton" onclick="jsSubmit()" >
											Generar&nbsp;Reporte
										</html:button>		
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
 <html:hidden name="siafaForm" property="op" styleId="op"/>
 <html:hidden name="siafaForm" property="subOp" styleId="subOp"/>
</html:form>
