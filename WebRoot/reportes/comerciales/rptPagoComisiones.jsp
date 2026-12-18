<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script>
	function jsGenerarReporte(tipoReporte) {
		
		if (!jsRequeridosTodos("propietario", document.siafaForm)) {
			alert('Propietario es requerido para generar el reporte');
			return;
		}
		
		if (!jsRequeridoAlMenosUno("cboPeriodo,txtFechaInicio,txtFechaFin", document.siafaForm)) {
			alert('Es necesario ingresar Periodo o Rango de fechas');
			return;
		}
		
		calculos.getValidacionRangoFechas(document.getElementById("txtFechaInicio").value,document.getElementById("txtFechaFin").value,function(result){
			if(result != '') {
                alert(result);
            } else {
            	document.getElementById("tipoReporte").value = tipoReporte;
        		
        		document.getElementById("op").value = "generarArchivo";
        		if (tipoReporte == 1) {
        			document.getElementById("subOp").value = "PagoComisionistas";
        		} else if (tipoReporte == 2) {
        			document.getElementById("subOp").value = "PagoComisionistasDetalle";
        		}
        	 	document.siafaForm.submit();
            }
    	});	
		
	}
	
	function jsLimpiar() {
		document.getElementById("txtFechaInicio").value= "";
		document.getElementById("txtFechaFin").value= "";
		document.getElementById("propietario").value= "";
		document.getElementById("cboPeriodo").value= "";
		document.getElementById("txtContrato").value= "";
	}
	
	function jsCarga() {
	}

</script>
<html:form method="REQUEST" action="/rptPagoComisiones">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr><td height="30px"/></tr>
		<tr>
			<td>
				<table align="center" width="800px">
					<tr>
						<td>
							<fieldset
								style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
								<legend>
									Datos Contrato
								</legend>
								<table border="0" >
									<tr height="5px"><td>&nbsp;</td>
									<tr>
										<td width="50px">
											&nbsp;
										</td>

										<td width="85px" class="datosEtiqueta" >
											Propietario:
										</td>
										<td>
											<html:select name="siafaForm" property="propietario" styleId="propietario" size="3" style="Width:130px;" styleClass="datos">
												<html:optionsCollection property="lstPropietarios" label="descripcion" value="clave" />
											</html:select>
										</td>
										<td width="50px">
											&nbsp;
										</td>
										<td class="datos">
											<bean:message key="ProcesosContables.contrato" />
										</td>
										<td>
											&nbsp;
										</td>
										<td>
											<html:text name="siafaForm" property="txtContrato" styleId="txtContrato" size="17" styleClass="datosTxtEntrada" />
										</td>
										<td>
											&nbsp;
										</td>
									</tr>
								</table>
							</fieldset>
						</td>
					</tr>
					<tr height=10px"><td>&nbsp;</td>
					<tr>
						<td>
							<fieldset
								style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
								<legend>
									Periodo 
								</legend>
								<table border="0">
									<tr height="5px"><td>&nbsp;</td>
									<tr>
										<td width="50px">
											&nbsp;
										</td>
										<td width="85px" class="datosEtiqueta">
											<bean:message key="ProcesosContables.periodo" />
										</td>
										<td>
											<html:select name="siafaForm" property="cboPeriodo" styleId="cboPeriodo" styleClass="datos" >
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection name="siafaForm" property="lstPeriodos" label="descripcion" value="clave" />
											</html:select>
										</td>
										<td width="50px">
											&nbsp;
										</td>
										<td>
											<table>
												<tr>
													<td class="datosEtiqueta">
														Inicio:
													</td>
													<td width="120px">
														<html:text name="siafaForm" property="txtFechaInicio" size="16" styleId="txtFechaInicio"
															readonly="true" styleClass="datosTxtEntrada" />
													</td>
													<td width="20px">	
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
													<td width="20px">
														&nbsp;
													</td>
													<td class="datosEtiqueta">
														Fin:
													</td>
													<td width="120px">
														<html:text name="siafaForm" property="txtFechaFin" size="16" readonly="true" styleId="txtFechaFin"
															styleClass="datosTxtEntrada" />
													</td>
													<td width="20px">
														<img
															src="<%=request.getContextPath()%>/media/images/calendar.gif"
															id="imgCalendario2" border="0" />
															<script type="text/javascript">
																Calendar.setup( {
																	inputField : "txtFechaFin",
																	ifFormat : "%d/%m/%Y",
																	button : "imgCalendario2"
																});
															</script>
													</td>
												</tr>
											</table>
										</td>
									</tr>
								</table>
							</fieldset>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr height="40px"><td>&nbsp;</td>
		</tr>
		<tr>
			<td width="100%" align="center">
				<table>
		             <tr>	
		           		<td align="left">
	  	    				<table width="340px" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td>
										<botonTag:boton action="Generar Reporte" id="btnComisiones" call="jsGenerarReporte(1);" proceso="3" name="siafaForm" />	
									</td>
									<td>
										<botonTag:boton action="Generar Detalle" id="btnComisionistas" call="jsGenerarReporte(2);" proceso="3" name="siafaForm" />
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
	<html:hidden name="siafaForm" property="tipoReporte" styleId="tipoReporte" />
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
		

</html:form>