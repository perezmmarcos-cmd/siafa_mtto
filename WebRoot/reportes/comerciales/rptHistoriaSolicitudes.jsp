<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script>
	
	function jsGenerarReporte() {
		
		if (!jsRequeridosTodos("cboPeriodoInicio,cboPeriodoFin", document.siafaForm)) {
			alert('Ambos periodos son requeridos para generar el reporte');
			return;
		} 
		
		cobranza.getValidaFecha(document.getElementById("cboPeriodoInicio").value,document.getElementById("cboPeriodoFin").value,function(result){
			if(result != '') {
	            alert(result);
	        } else {
	        	document.getElementById("op").value = "generarArchivo";
	        	document.getElementById("subOp").value = "HistoricoSolicitudes";
				document.siafaForm.submit();
	        }
		});	
	}

	function jsLimpiar() {
		document.getElementById("cboPeriodoInicio").value= "";
		document.getElementById("cboPeriodoFin").value= "";
	}
	
	function jsCarga() {}

</script>
<html:form method="REQUEST" action="/rptHistoriaSolicitudes">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr><td height="30px"/></tr>
		<tr>
			<td align="center">
				<table align="center" width="85%" border="0">
					<tr>
						<td align="center">
							<fieldset
								style="width: 600px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
								<legend>
										Periodo 
								</legend>
								<table align="center" cellspacing="5px" cellpadding="5px" border="0">
									<tr><td height="10px"/></tr>
									<tr>
										<td width="50px" class="datosEtiqueta">
											Incio: &nbsp;
										</td>
										<td>
											<html:select property="cboPeriodoInicio" styleId="cboPeriodoInicio" styleClass="datos" >
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstPeriodos" label="descripcion" value="clave" />
											</html:select>
										</td>
										<td width="50px">
											&nbsp;
										</td>
										<td class="datosEtiqueta" width="50px">
											Fin: &nbsp;
										</td>
										<td>
											<html:select property="cboPeriodoFin" styleId="cboPeriodoFin" styleClass="datos" >
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstPeriodos" label="descripcion" value="clave" />
											</html:select>
										</td>
									</tr>
								</table>
							</fieldset>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr height="40px"><td></td></tr>
		<tr>
			<td width="100%" align="center">
				<table>
		             <tr>	
		           		<td align="left">
	  	    				<table width="340px" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td>
										<botonTag:boton action="Generar Reporte" id="btnExtraerArchivo" call="jsGenerarReporte();" proceso="3" name="siafaForm" />	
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
