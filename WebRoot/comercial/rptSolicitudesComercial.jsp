<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script type="text/javascript">

	function jsGenerarReporte() {
		
		
		if (!jsRequeridoAlMenosUno("fechaEntradaInicial,fechaEntradaFinal,fechaFirmaInicial,fechaFirmaFinal,fechaActivacionInicial,fechaActivacionFinal", document.siafaForm)) {
			alert('Es necesario ingresar al menos un filtro de búsqueda');
			return;
		}
		
		calculos.getValidacionRangoFechas(document.getElementById("fechaEntradaInicial").value,document.getElementById("fechaEntradaFinal").value,function(result){
			if(result != '') {
	               alert("Fecha Entrada: \n\n"+result);
            } else {
            	calculos.getValidacionRangoFechas(document.getElementById("fechaFirmaInicial").value,document.getElementById("fechaFirmaFinal").value,function(result){
        			if(result != '') {
        	               alert("Fecha Firma: \n\n"+result);
                    } else {
                    	calculos.getValidacionRangoFechas(document.getElementById("fechaActivacionInicial").value,document.getElementById("fechaActivacionFinal").value,function(result){
                			if(result != '') {
                	               alert("Fecha Activación: \n\n"+result);
                            } else {

				               	document.getElementById("op").value = 'generarArchivo';
				            	document.getElementById("subOp").value = 'SolicitudesComerciales';
								siafaForm.submit();
                            }
                        });
                    }
                });
            }
        });
		
	}
	
	
	function jsLimpiar() {
		document.getElementById("fechaEntradaInicial").value= "";
		document.getElementById("fechaEntradaFinal").value= "";
		document.getElementById("fechaFirmaInicial").value= "";
		document.getElementById("fechaFirmaFinal").value= "";
		document.getElementById("fechaActivacionInicial").value= "";
		document.getElementById("fechaActivacionFinal").value= "";
	}
	
	function jsCarga() {
	}

</script>
<html:form method="POST" action="/RptSolicitudesComercialAction">
	<table align="center" width="100%" cellspacing="0" cellpadding="0" border="0">
		<tr><td height="30px" /></tr>
		<tr>
			<td  align="center">
				<fieldset
					style="width: 700px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Fecha Entrada Solicitud
					</legend>
					<table >	
						<tr><td height="5px" /></tr>
						<tr>
							<td class="datosEtiqueta">Inicio:</td>
			        		<td width="120px">
								<html:text name="siafaForm" property="fechaEntradaInicial" styleId="fechaEntradaInicial" readonly="true" styleClass="datosTxtEntrada" size="15"/>
							</td>
							<td width="20px">
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
									<script type="text/javascript">
									  Calendar.setup({
									  inputField     :    "fechaEntradaInicial",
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
								<html:text name="siafaForm" property="fechaEntradaFinal" styleId="fechaEntradaFinal" readonly="true" styleClass="datosTxtEntrada" size="15"/>
							</td>
							<td width="20px">
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
								<script type="text/javascript">
								  Calendar.setup({
								  inputField     :    "fechaEntradaFinal",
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
		<tr><td height="20px" /></tr>
		<tr >
			<td align="center">
				<fieldset
					style="width: 700px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Fecha Firma Contrato
					</legend>
					<table>
						<tr><td height="5px" /></tr>	
						<tr>
							<td class="datosEtiqueta">Inicio:</td>
		  					<td width="120px">
								<html:text name="siafaForm" property="fechaFirmaInicial" styleId="fechaFirmaInicial" readonly="true" styleClass="datosTxtEntrada" size="15"/>
							</td>
							<td width="20px">
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario3" border="0"/>             
								<script type="text/javascript">
								  Calendar.setup({
								  inputField     :    "fechaFirmaInicial",
								  ifFormat       :    "%d/%m/%Y",
								  button         :    "imgCalendario3",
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
								<html:text name="siafaForm" property="fechaFirmaFinal" styleId="fechaFirmaFinal" readonly="true" styleClass="datosTxtEntrada" size="15"/>
							</td>
							<td width="20px">
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario4" border="0"/>             
								<script type="text/javascript">
								  Calendar.setup({
								  inputField     :    "fechaFirmaFinal",
								  ifFormat       :    "%d/%m/%Y",
								  button         :    "imgCalendario4",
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
		<tr><td height="20px" /></tr>
		<tr>
			<td align="center">
				<fieldset
					style="width: 700px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Fecha Activación Contrato
					</legend>
					<table>	
						<tr><td height="5px" /></tr>
						<tr>
							<td class="datosEtiqueta">Inicio:</td>
		  					<td width="120px">
								<html:text name="siafaForm" property="fechaActivacionInicial" styleId="fechaActivacionInicial" readonly="true" styleClass="datosTxtEntrada" size="15"/>
							</td>
							<td width="20px">
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario5" border="0"/>             
								<script type="text/javascript">
								  Calendar.setup({
								  inputField     :    "fechaActivacionInicial",
								  ifFormat       :    "%d/%m/%Y",
								  button         :    "imgCalendario5",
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
								<html:text name="siafaForm" property="fechaActivacionFinal" styleId="fechaActivacionFinal" readonly="true" styleClass="datosTxtEntrada" size="15"/>
							</td>
							<td width="20px">
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario6" border="0"/>             
								<script type="text/javascript">
								  Calendar.setup({
								  inputField     :    "fechaActivacionFinal",
								  ifFormat       :    "%d/%m/%Y",
								  button         :    "imgCalendario6",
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
	
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
