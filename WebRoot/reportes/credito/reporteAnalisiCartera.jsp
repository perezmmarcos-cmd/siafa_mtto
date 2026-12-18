<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>



<script type="text/javascript">
	
	function jsExportaXLS() {
		
		if (!jsRequeridosTodos("fechaInicio, fechaFin", document.siafaForm)) {
			alert('Ingresar Fecha Inicio y Fecha Fin');
			return;
		} 
		document.getElementById("fechaInicio").value;
		document.getElementById("fechaFin").value;
		document.getElementById("op").value = "generarArchivo";
		document.getElementById("subOp").value = "rptAnalisisCartera";
		document.siafaForm.submit();
		
	}

	function jsCarga() {
		jsShowCartera();
		
	}

</script>
<html:form method="POST" action="/rptSiafa/credito/RptAnalisisCarteraAction">
	<table align="center" width="100%">
		<tr><td height="30px"> </td></tr>
		<tr>
			<td align="center">
				<fieldset style="width: 700px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Reporte Analisis de Cartera
					</legend>
				</fieldset>
			</td>
		</tr>
		<tr><td height="15px" /></tr>
		<tr>
			<td align="center">
					
					<table width="600px">
						<tr><td height="10px" /></tr>
						<tr>
							
							<td width="10%" class="datos">Fecha Inicio</td>
				            <td width="30%">
				              <html:text name="siafaForm" property="fechaInicio" styleId="fechaInicio" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaInicio",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario1"});
				                </script>
				            </td>
				            <td width="10%" class="datos">
				            	Fecha Fin
				            </td>
				            <td width="30%">
				              <html:text name="siafaForm" property="fechaFin"  styleId="fechaFin" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaFin",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario2"});
				                </script>
				            </td>
							
						
						</tr>
					
						
						
					</table>
					
					<table>
					
					
					<tr>
			 
			 		<td>
					<display:table name="siafaForm.listaAnalisis" pagesize="100" id="row" class="EstiloFM" style="datosConFondo" 
            			   requestURI="/rptSiafa/credito/RptAnalisisCarteraAction.do?op=init" >

							    <display:column title="oficina" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="oficina" />
							    </display:column>
							    <display:column title="asesor" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="asesor" />
							    </display:column>
							    <display:column title="estatus" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="estatus" />
							    </display:column>
							    <display:column title="solicitud" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="solicitud" />
							    </display:column>
							    <display:column title="fecha_captura" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="fecha_captura" />
							    </display:column>
								 <display:column title="fecha_activacion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="fecha_activacion" />
							    </display:column>
							    <display:column title="PERSONALIDAD_JURIDICA" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="PERSONALIDAD_JURIDICA" />
							    </display:column>
							    <display:column title="nombre_titular" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="nombre_titular" />
							    </display:column>
							    <display:column title="rfc" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="rfc" />
							    </display:column>
							    <display:column title="genero" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="genero" />
							    </display:column>
							    <display:column title="estado_civil" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="estado_civil" />
							    </display:column>
							    <display:column title="edad" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="edad" />
							    </display:column>
							    <display:column title="RFC_AVAL" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="RFC_AVAL" />
							    </display:column>
							    <display:column title="identificacion_titular" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="identificacion_titular" />
							    </display:column>
							    <display:column title="identificacion_aval" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="identificacion_aval" />
							    </display:column>
							    <display:column title="tipo_domicilio" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="tipo_domicilio" />
							    </display:column>
							    <display:column title="arraigo_anios" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="arraigo_anios" />
							    </display:column>
							    <display:column title="arraigo_meses" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="arraigo_meses" />
							    </display:column>							
								<display:column title="ciudad" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="ciudad" />
							    </display:column>							
								<display:column title="estado" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="estado" />
							    </display:column>							
								<display:column title="arraigo_laboral_anios" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="arraigo_laboral_anios" />
							    </display:column>							
								<display:column title="arraigo_laboreal_meses" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="arraigo_laboreal_meses" />
							    </display:column>							
								<display:column title="puesto_titular" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="puesto_titular" />
							    </display:column>							
								<display:column title="tipo_contrato" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="tipo_contrato" />
							    </display:column>							
								<display:column title="nombre_empresa" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="nombre_empresa" />
							    </display:column>							
								<display:column title="arraigo_empleo_anios_aval" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="arraigo_empleo_anios_aval" />
							    </display:column>							
								<display:column title="arraigo_empleo_meses_aval" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="arraigo_empleo_meses_aval" />
							    </display:column>							
								<display:column title="estado_aval" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="estado_aval" />
							    </display:column>							
								<display:column title="ciudad_aval" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="ciudad_aval" />
							    </display:column>							
								<display:column title="ingreso_fijo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="ingreso_fijo" />
							    </display:column>							
								<display:column title="ingreso_bien_raiz" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="ingreso_bien_raiz" />
							    </display:column>							
								<display:column title="otro_ingreso" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="otro_ingreso" />
							    </display:column>							
								<display:column title="patrimonio" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="patrimonio" />
							    </display:column>							
								<display:column title="ingreso_bruto" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="ingreso_bruto" />
							    </display:column>							
								<display:column title="total_ingresos" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="total_ingresos" />
							    </display:column>							
								<display:column title="CAPACIDAD_PAGO_TITULAR" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="CAPACIDAD_PAGO_TITULAR" />
							    </display:column>	
								
								<display:column title="puesto_aval" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="puesto_aval" />
							    </display:column>							
								<display:column title="ingreso_fijo_aval" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="ingreso_fijo_aval" />
							    </display:column>							
								
								<display:column title="ingreso_bien_raiz_aval" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="ingreso_bien_raiz_aval" />
							    </display:column>							
								
								<display:column title="otro_ingreso_aval" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="otro_ingreso_aval" />
							    </display:column>							
								
								<display:column title="patrimonio_aval" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="patrimonio_aval" />
							    </display:column>							
								<display:column title="ingreso_bruto_aval" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="ingreso_bruto_aval" />
							    </display:column>							
								<display:column title="total_ingresos_aval" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="total_ingresos_aval" />
							    </display:column>							
								
								<display:column title="CAPACIDAD_PAGO_AVAL" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="CAPACIDAD_PAGO_AVAL" />
							    </display:column>							
								
								<display:column title="ingresos_mancomunados" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="ingresos_mancomunados" />
							    </display:column>							
								
								<display:column title="marca" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="marca" />
							    </display:column>							
								
								<display:column title="modelo" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="modelo" />
							    </display:column>
							   							
														
								<display:column title="dictamen_titular_inicial" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="dictamen_titular_inicial" />
							    </display:column>							
								<display:column title="dictamen_aval_inicial" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="dictamen_aval_inicial" />
							    </display:column>							
								<display:column title="dictamen_aval_inicial" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="dictamen_aval_inicial" />
							    </display:column>							
								<display:column title="dictamen_titular_final" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="dictamen_titular_final" />
							    </display:column>							
								<display:column title="dictamen_aval_final" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="dictamen_aval_final" />
							    </display:column>							
								<display:column title="dictamen_operacion" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="dictamen_operacion" />
							    </display:column>							
								<display:column title="numero_contrato" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="numero_contrato" />
							    </display:column>							
								<display:column title="estatus_credito" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="estatus_credito" />
							    </display:column>							
								<display:column title="cartera_actual" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="cartera_actual" />
							    </display:column>							
								<display:column title="usuario" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="usuario" />
							    </display:column>							
								<display:column title="firma_facultada" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="firma_facultada" />
							    </display:column>							
								<display:column title="nombre_funcionario" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="nombre_funcionario" />
							    </display:column>	
								
								
								
								
					</display:table>
	    			</td>
			 
			 </tr>
			 

					
					</table>
					
					
			</td>
		</tr>   
		<tr>
			<td height="30px">
				 
			</td>
		</tr>
		<tr>
		<td width="100%" align="center">
			<table>
	             <tr>	
	           		<td align="left">
  	    				<table width="340px" border="0" cellspacing="0" cellpadding="0">
							<tr>
								<td>
									<botonTag:boton action="Generar Reporte" id="btnRptGenerar" call="jsExportaXLS();" proceso="3" name="siafaForm" />  
								</td>
								<td>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</td>
	</tr>  
	</table>
	 <html:hidden name="siafaForm" property="op" styleId="op" />
	 <html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
