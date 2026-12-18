<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/vehiculos.js'></script>

<script type="text/javascript">
	
	function jsValidaFechaIniTarifa(fecha) {
		var DateField=fecha;
		var DateValue = "";
		var dValida=0;
		var mValida=0;
		var aValida=0;
		var dHoy=0;
		var mHoy=0;
		var aHoy=0;
	
		 d = new Date();
	
		dHoy=parseInt(d.getDate(),10);
		mHoy=parseInt(d.getMonth(),10);
		mHoy=mHoy+1;
		aHoy=parseInt(d.getYear(),10);
		 
		dValida=parseInt(fecha.substr(0,2),10);
		mValida=parseInt(fecha.substr(3,2),10);
		aValida=parseInt(fecha.substr(6,4),10);
	
	
		if(aValida >= aHoy)
		  {
		   if(aValida == aHoy)
		      {
		        if(mValida >= mHoy)
		          {
		           if(mValida == mHoy)
		             {
		              if(dValida < (dHoy-2))
		                { 
		                  alert('Fecha Incorrecta - Máximo 3 días de anterioridad DIA');
		                  if(siafaForm.txtFechaIni)
		                     siafaForm.txtFechaIni.value="";
		                  if(siafaForm.txtFechaIniTmp)
		                     siafaForm.txtFechaIniTmp.value="";     
		                }
		             }
		          }
		          else
		           {
		            alert('Fecha Incorrecta - Máximo 3 días de anterioridad MES');
		             if(siafaForm.txtFechaIni)
		               siafaForm.txtFechaIni.value="";
		             if(siafaForm.txtFechaIniTmp)
		               siafaForm.txtFechaIniTmp.value="";     
		           } 
		      }
		  }
		  else
		  {
		   alert('Fecha Incorrecta - Máximo 3 días de anterioridad AÑO');
		   if(siafaForm.txtFechaIni)
		      siafaForm.txtFechaIni.value="";
		   if(siafaForm.txtFechaIniTmp)
		      siafaForm.txtFechaIniTmp.value="";     
		  }
	}

	function jsValidaFechaFinTarifa(fecha) {
		var DateField=fecha;
		var DateValue = "";
		var dValida=0;
		var mValida=0;
		var aValida=0;
		var dHoy=0;
		var mHoy=0;
		var aHoy=0;
	
		 d = new Date();
	
		dHoy=parseInt(d.getDate(),10);
		mHoy=parseInt(d.getMonth(),10);
		mHoy=mHoy+1;
		aHoy=parseInt(d.getYear(),10);
		 
		dValida=parseInt(fecha.substr(0,2),10);
		mValida=parseInt(fecha.substr(3,2),10);
		aValida=parseInt(fecha.substr(6,4),10);
	
		if(aValida >= aHoy) {
		   if(aValida == aHoy) {
		        if(mValida >= mHoy) {
		           if(mValida == mHoy) {
		              if(dValida < dHoy) { 
		                  alert('Fecha No puede ser anterior al día de hoy');
		                  if(siafaForm.txtFechaFin)
		                     siafaForm.txtFechaFin.value="";
		                  if(siafaForm.txtFechaFinTmp)
		                     siafaForm.txtFechaFinTmp.value="";     
		                }
		             }
		          }
		          else {
		            alert('Fecha No puede ser anterior al día de hoy');
		             if(siafaForm.txtFechaFin)
		               siafaForm.txtFechaFin.value="";
		             if(siafaForm.txtFechaFinTmp)
		               siafaForm.txtFechaFinTmp.value="";     
		          } 
		      }
		  }
		  else
		  {
		   alert('Fecha No puede ser anterior al día de hoy');
		   if(siafaForm.txtFechaFin)
		      siafaForm.txtFechaFin.value="";
		   if(siafaForm.txtFechaFinTmp)
		      siafaForm.txtFechaFinTmp.value="";     
		  }
	}
	
	function jsCancelar() {
		siafaForm.op.value = 'cancelar';
		siafaForm.submit(); 			
	}
	
	function jsGuardar() {		
		if (jsValidarRequeridos("nombre,idVariante,idTipoAutoTarifa,txtFechaIni,txtFechaFin,idTipoPersonaTarifa,idClienteEmpleado,cveRamo,cveUsoVehiculo",siafaForm)) {
			siafaForm.op.value = 'guardar';
			mostrarMascara();
			siafaForm.submit();
		}
	}

	function jsAntiguedad() {
		  if (siafaForm.idTipoAutoTarifa.value == "" || siafaForm.idTipoAutoTarifa.value == "1") {
		    document.getElementById('antiguedad').style.display='none';
		  } else {  
		    document.getElementById('antiguedad').style.display='block';
		  }
	}
	
	function jsCarga() {
		jsAntiguedad();
	}
	
	function jsCargaUso(tipoVehiculo) {
		//alert('ENTRE');
		var tipo = tipoVehiculo.value;
		var sel = document.getElementById("cveUsoVehiculo");
		sel.remove(sel.selectedIndex);

		vehiculos.mkUsoTarifa(tipo,  function(dwrs) {
			fillClaveDescripcionSelect(dwrs, 'cveUsoVehiculo');
		});

	}
	
	
	
	
	window.onload = function() {
		ocultarPlazoCarencia();
  		iniciaMascara();
	};
	


	function ocultarPlazoCarencia(){
		var el = document.getElementById('hidePlazo');
		if(document.getElementById('idVariante').value == '3'){
			el.style.display="block";
		}
	}
	
	
	function ocultarPlazoXplan(){
		var el = document.getElementById('hidePlazo');
		if(document.getElementById('idVariante').value == '3'){
			el.style.display="block";
		}else{
			el.style.display="none";
			document.getElementById('comboPlazoCarencia').value = '';
		}
	}
</script>
<html:form method="POST" action="${siafaForm.action}" >
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td height="25px"></td>
		</tr>
		<tr>
			<td align="center">
				<table border="0" cellpadding="0" cellspacing="0" align="center" >
					<tr>
						<td align="center">
							<table border="0" cellpadding="0" cellspacing="5" align="center" >
								<tr class="datos">
									
									<td width="70px"><bean:message key="cattarifas.nombre" /></td>
									<td width="330px" colspan="2">
										<html:text name="siafaForm" property="nombre" styleId="nombre" styleClass="datosTxtEntrada" size="55" maxlength="60" onkeypress="keyPressStr3(1)" />
									</td>						
									<td width="75px"><bean:message key="cattarifas.tipoPlan" /></td>
									<td align="left">
										<html:select name="siafaForm" property="idVariante" styleId="idVariante" style="Width:180px;" 
										styleClass="datosTxtEntrada" onchange="ocultarPlazoXplan();">
											<html:option key="seleccionar" value=""></html:option>
											<html:optionsCollection property="lstTipoPlan" label="descripcion" value="clave" />
										</html:select>
									</td>
									
									<logic:equal name="siafaForm" property="apagarAnualNivelado" value="ACTIVO">
									<td >Tipo Poliza:</td>
									<td >
										<html:select name="siafaForm" property="comboTipoPoliza" styleId="comboTipoPoliza" style="Width:180px;"  styleClass="datosTxtEntrada" multiple="true" >
											<html:optionsCollection property="lstTipoPoliza" label="descripcion" value="clave" />
										</html:select>
									</td>
									<td>
										<nested:write name="siafaForm" property="descripcionPolizasTarifas"  />
									</td>
									</logic:equal>
									
									<td colspan="2">
									
									
					<div id="hidePlazo" style="display:none;">
					<table>
					<tr>
						<td width="75px">
							Plazo Maximo Carencia
						</td>
						<td>
						
					<html:select name="siafaForm" property="comboPlazoCarencia"
						style="Width:100px;" styleClass="datosTxtEntrada">
						<html:option key="seleccionar" value=""></html:option>
						<html:optionsCollection property="lstPlazoCarencia" label="descripcion" value="clave" />
					</html:select>
						
						
						</td>
					</tr>
					</table>
					</div>
					

										
									</td>	
									
									
									
									
								</tr>	
								<tr>
									<td height="5px" colspan="2"></td>
								</tr>
								<tr class="datos">
									<td width="90px"><bean:message key="cattarifas.tipoAuto" /></td>
									<td width="210px">
										<html:select name="siafaForm" property="idTipoAutoTarifa" styleId="idTipoAutoTarifa" 
											style="Width:120px;" styleClass="datosTxtEntrada" onchange="jsAntiguedad()">
											<html:option key="seleccionar" value=""></html:option>
											<html:optionsCollection property="lstTipoAuto" label="descripcion" value="clave" />
										</html:select>
									</td>
									<td width="75px">
										<bean:message key="cattarifas.antiguedad" />
									</td>
									<td align="left" colspan="2">
										<html:select name="siafaForm" property="antiguedad" styleId="antiguedad" 
											style="Width:100px;" styleClass="datosTxtEntrada">
											<html:option key="seleccionar" value=""></html:option>
											<html:optionsCollection property="lstAnios" label="descripcion" value="clave" />
										</html:select>
									</td>	
									
								
									
														
								</tr>
								<tr>
									<td height="5px"></td>
								</tr>
								<tr class="datos">
									<td><bean:message key="cattarifas.fechaIniVig" /></td>
									<td align="left">
										<html:text name="siafaForm" property="txtFechaIni" styleId="txtFechaIni" styleClass="datosTxtEntrada" maxlength="10" size="12" readonly="true" onchange="jsValidaFechaIniTarifa(siafaForm.txtFechaIni.value)" />
										<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario" border="0" />
										<script type="text/javascript"> Calendar.setup( {inputField : "txtFechaIni",ifFormat : "%d/%m/%Y",button : "imgCalendario"});</script>
									</td>
									<td><bean:message key="cattarifas.fechaFinVig" /></td>
									<td align="left" colspan="2">
										<html:text name="siafaForm" property="txtFechaFin" styleId="txtFechaFin" styleClass="datosTxtEntrada" maxlength="10" size="12" readonly="true" onchange="jsValidaFechaFinTarifa(siafaForm.txtFechaFin.value)" />
											<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0" />
											<script type="text/javascript"> Calendar.setup( {inputField : "txtFechaFin",ifFormat : "%d/%m/%Y",button : "imgCalendario2"});</script>
									</td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td height="15px"></td>
					</tr>
					<tr>
						<td align="center"> 
							<fieldset
								style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
								<legend>
									Tipo Cliente
								</legend>
								<table cellpadding="0" cellspacing="6" align="center">
									<tr>
										<td height="15px" colspan="4"></td>
									</tr>
									<tr class="datos">
										<td width="80px" align="left">
											<bean:message key="cattarifas.tipoPersona" />
										</td>
										<td width="165px">
											<html:select name="siafaForm" property="idTipoPersonaTarifa" styleId="idTipoPersonaTarifa" style="Width:120px;" styleClass="datosTxtEntrada">
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstTipoPersona" label="descripcion" value="clave" />
											</html:select>
										</td>
										<td width="65px" align="left">
											<bean:message key="cattarifas.empleado" />
										</td>
										<td>
											<html:select name="siafaForm" property="idClienteEmpleado" styleId="idClienteEmpleado" style="Width:120px;" styleClass="datosTxtEntrada">
												<html:option key="seleccionar" value=""></html:option>
												<html:option value="1">NO</html:option>
												<html:option value="2">SI</html:option>
											</html:select>
										</td>
									</tr>
								</table>
							</fieldset>
						</td>
					</tr>
					<tr><td><br/></td></tr>
					<tr>
						<td align="center"> 
							<fieldset
								style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
								<legend>
									Tipo de Unidad
								</legend>
								<table cellpadding="0" cellspacing="6" align="center">
									<tr>
										<td height="15px" colspan="4"></td>
									</tr>
									<tr class="datos">
										<td width="65px" align="left">
											<bean:message key="cattarifas.ramo" />
										</td>
										<td>
											<html:select name="siafaForm" property="cveRamo" styleId="idRamo" style="Width:120px;" styleClass="datosTxtEntrada" onchange="jsCargaUso(this)" >
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstRamo" label="descripcion" value="clave" />
											</html:select>
										</td>
										<td width="80px" align="left">
											<bean:message key="cattarifas.uso" />
										</td>
										<td width="165px">
											<html:select name="siafaForm" property="cveUsoVehiculo" styleId="cveUsoVehiculo" style="Width:120px;" styleClass="datosTxtEntrada">
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstUso" label="descripcion" value="clave" />
											</html:select>
										</td>
									</tr>
								</table>
							</fieldset>
						</td>
					</tr>
					
					<tr>
						<td height="15px"></td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td height="20px" />
		</tr>
		<tr>
			<td height="50" align="right" colspan="5"> 
				<table align="right" width="180px">
					<tr>
						<td>
							<html:link href="javaScript:jsGuardar()" styleClass="boton" styleId="GuardarBtn">
								<bean:message key="boton.guardar" />
							</html:link>
						</td>
						<td>
							<html:link href="javaScript:jsCancelar()" styleClass="boton" styleId="CancelarBtn">
								<bean:message key="boton.back" />
							</html:link>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
	<html:hidden name="siafaForm" property="idEntidad" styleId="idEntidad" />
	<html:hidden name="siafaForm" property="comboPlazoCarencia" styleId="comboPlazoCarencia" />
	
</html:form>