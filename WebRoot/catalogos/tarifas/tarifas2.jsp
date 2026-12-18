<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

 	
<script type="text/javascript">
	
	var windVigencia;	
	var windCanales;	
	
	
	function jsCloseVigencia() {
		windVigencia.hide();	
	}	
	
	function jsCloseCanales() {
		windCanales.hide();	
	}	
	
	
	function linkVentana(url,strDiv,wind,strWind,pWidth,pHeight) {
		
		var iframe = Ext.get(strWind);		
		if(!iframe) {
			
			if (strWind == 'windVigencia') {
				windVigencia = generarVentana(url,strDiv,strWind,pWidth,pHeight);
				windVigencia.show(); 
			} else if (strWind == 'windCanales') {
				windCanales = generarVentana(url,strDiv,strWind,pWidth,pHeight);
				windCanales.show();
			}
			
		} else {
	        iframe.dom.src = url;
	        wind.show();
		}
			
	}
	
	function generarVentana(url,strDiv,strWind,pWidth,pHeight) {
		
		return new Ext.Window({
	            applyTo     : strDiv,
	            layout      : 'fit',
	            width       : pWidth,
	            height      : pHeight,
	            y			: 10,
	            closable	: true,
	            closeAction: 'hide',
	            plain       : true,
	            modal		: true,
	            draggable	: false,
	            expandOnShow  : true,
	            html: '<iFrame src="'+url+'" name="'+strWind+'" id="'+strWind+'" style="width: '+pWidth+'px; height: '+pHeight+'px;" frameborder="0"></iFrame>'
	        });
	}
	
	function jsVigencia(cveTarifa) {
		var uri='<%=request.getContextPath()%>/catalogos/tarifaVigencia.do?';
		uri = uri + 'op=init';
		uri = uri + '&cveTarifa=' + cveTarifa;
		linkVentana(uri, 'divCanales', windVigencia, 'windVigencia', 800, 230);
	}
	
	function jsCanales() {
		var uri='<%=request.getContextPath()%>/catalogos/canalTarifas.do?';
		uri = uri + 'op=init';
		linkVentana(uri, 'divCanales', windCanales, 'windCanales', 1100, 400);
	}
	
	function jsConsultar() {
		document.getElementById('op').value = 'consultar';
		mostrarMascara();
		document.siafaForm.submit();
	}
	
	function jsGenerar() {
		document.getElementById('op').value = 'generarArchivo';
		document.siafaForm.submit();
	}
	
	function jsNuevo() {
		
		document.getElementById('op').value = 'guardar';
		jsLimpiar();
		
		mostrarMascara();
		document.siafaForm.submit();
	}
	
	function jsEditar(cveTarifa) {
		
		document.getElementById('idEntidad').value = cveTarifa; 		
		document.getElementById('op').value = 'guardar';				
		mostrarMascara();
		document.siafaForm.submit();
	}
	
	function jsLimpiar() {
		document.getElementById('nombre').value = '';
		document.getElementById('txtFechaIni').value = '';
		document.getElementById('txtFechaFin').value = '';
		document.getElementById('idTipoPersonaTarifa').value = '';
		document.getElementById('idVariante').value = '';
		document.getElementById('idTipoAutoTarifa').value = '';		
		document.getElementById('idClienteEmpleado').value = '';
		document.getElementById('idEntidad').value = '';
	}
	
</script>

</head>
<html:form method="POST" action="/catalogos/tarifas">
	<table width="100%" align="right" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td>
				<div id="divCanales" style="visibility: false;"/>
			</td>
		</tr>
		<tr>
			<td>
				<table width="98%" border="0" align="center">	
					<tr>
						<td height="20px" />
					</tr>
					<tr>
						<td align="center" >
							<table border="0" cellpadding="0" cellspacing="0" align="center" >
								<tr class="datos">
									<td width="60px"><bean:message key="cattarifas.nombre" /></td>
									<td width="370" colspan="3">
										<html:text name="siafaForm" property="nombre" styleId="nombre" styleClass="datosTxtEntrada" size="55" maxlength="60" onkeypress="keyPressStr(1);" />
									</td>
									<td width="80px"><bean:message key="cattarifas.fechaIniVig" /></td>
									<td width="150px">
										<html:text name="siafaForm" property="txtFechaIni" styleId="txtFechaIni" styleClass="datosTxtEntrada" maxlength="10" size="12" readonly="true" onchange="jsValidaFechaIniTarifa(siafaForm.txtFechaIni.value)" />
										<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario0" />
										<script type="text/javascript"> 
											Calendar.setup( {
												inputField :"txtFechaIni",
												ifFormat : "%d/%m/%Y",
												button : "imgCalendario0"});
										</script>
									</td>
									<td width="70px"><bean:message key="cattarifas.fechaFinVig" /></td>
									<td width="130px" col>
										<html:text name="siafaForm" property="txtFechaFin" styleId="txtFechaFin" styleClass="datosTxtEntrada" maxlength="10" size="12" readonly="true" onchange="jsValidaFechaFinTarifa(siafaForm.txtFechaFin.value)" />
										<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" />
										<script type="text/javascript"> 
											Calendar.setup( {
												inputField : "txtFechaFin",
												ifFormat : "%d/%m/%Y",
												button : "imgCalendario1"});
										</script>
									</td>
								</tr>
								<tr>
									<td height="15px"></td>
								</tr>
								<tr class="datos">
										<td align="left"><bean:message key="cattarifas.tipoPlan" /></td>
										<td align="left">
											<html:select name="siafaForm" property="idVariante" styleId="idVariante" style="Width:180px;" styleClass="datosTxtEntrada">
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstTipoPlan" label="descripcion" value="clave" />
											</html:select></td>
										<td align="left"><bean:message key="cattarifas.tipoAuto" />
										</td>
										<td align="left">
											<html:select name="siafaForm" property="idTipoAutoTarifa" styleId="idTipoAutoTarifa" style="Width:120px;" styleClass="datosTxtEntrada" onchange="jsAntiguedad()">
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstTipoAuto" label="descripcion" value="clave" />
											</html:select></td>
										<td align="left"><bean:message key="cattarifas.tipoPersona" /></td>
										<td align="left">
											<html:select name="siafaForm" property="idTipoPersonaTarifa" styleId="idTipoPersonaTarifa" style="Width:120px;" styleClass="datosTxtEntrada">
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstTipoPersona" label="descripcion" value="clave" />
											</html:select>
										</td>
										<td align="left"><bean:message key="catalog.tarifas.empleado" /></td>
										<td align="left">
											<html:select name="siafaForm" property="idClienteEmpleado" styleId="idClienteEmpleado" style="Width:120px;" styleClass="datosTxtEntrada">
												<html:option key="seleccionar" value=""></html:option>
												<html:option value="2">SI</html:option>
												<html:option value="1">NO</html:option>
											</html:select>
										</td>
									</tr>
								</table>
							</td>
				  		</tr>
						<tr>
							<td height="25px" />
						</tr>
						<tr>
							<td align="center">
								<table width="600px" border="0" cellpadding="0" cellspacing="0" align="center">
									<tr>
										<td>
											<html:link  href="javaScript:jsNuevo()" styleClass="boton" styleId="CargarLnk">
												<bean:message key="boton.nuevo" />
											</html:link>
										</td>
										<td>
											<html:link  href="javaScript:jsCanales()" styleClass="boton" styleId="CargarLnk">
												<bean:message key="cattarifas.canales" />
											</html:link>
										</td>
										<td width="150px"></td>
										<td>
											<html:link href="javaScript:jsConsultar()" styleClass="boton" styleId="ConsultarLnk">
												<bean:message key="boton.consultar" />
											</html:link>
				       					</td>
				       					<td>
				       						<html:link href="javaScript:jsLimpiar()" styleClass="boton" styleId="limpiarBtn">
												<bean:message key="boton.limpiar" />
											</html:link>
				       					</td>
				       					<td>
					       					<html:link href="javaScript:jsGenerar()" styleClass="boton" styleId="GenerarLnk">
					       						Tarifas&nbsp;Activas
											</html:link>	
				       					</td>
									</tr>
								</table>
							</td>
						</tr>
						<tr><td height="25px"></td></tr>
						<tr>
							<td align="center">
								<display:table name="siafaForm.lstTarifas" 
								id="row" 
								pagesize="12"
								class="EstiloFM" 
								style="Width:1000px; text-align: center;"
								requestURI="/catalogos/tarifas.do">
								<display:column title="Tarifa" style="Width:300px; text-align: left;" >
									<html:link href="javaScript:jsEditar('${row.cveTarifa}')" >
										<div style="width:100%;">
											<nested:write name="row" property="nombre" />
										</div>
									</html:link>
								</display:column>
								<display:column title="Clave" style="Width:10px; text-align: center;" >
									<html:link href="javaScript:jsEditar('${row.cveTarifa}')" >
										<nested:write name="row" property="cveTarifa" />
									</html:link>
								</display:column>
								
								<display:column title="Vencimiento" style="Width:100px; text-align: center;" >
									<html:link href="javaScript:jsEditar('${row.cveTarifa}')" >
										<nested:write name="row" property="fechaFinVigenciaF" />
									</html:link>
								</display:column>
								<display:column title="Tipo Persona" style="Width:100px; text-align: center;" >
									<html:link href="javaScript:jsEditar('${row.cveTarifa}')" >
										<nested:write name="row" property="descTipoPersonaTarifa" />
									</html:link>
								</display:column>
								<display:column title="Empleado" style="Width:60px; text-align: center;" >
									<html:link href="javaScript:jsEditar('${row.cveTarifa}')" >
										<nested:write name="row" property="descClienteEmpleado" />
									</html:link>
								</display:column>
								<display:column title="Tipo Auto" style="Width:100px; text-align: center;" >
									<html:link href="javaScript:jsEditar('${row.cveTarifa}')" > 
										<nested:write name="row" property="descTipoAutoTarifa" />
									</html:link>	
								</display:column>
								<display:column title="Tipo Plan" style="Width:200px; text-align: center;" >
									<html:link href="javaScript:jsEditar('${row.cveTarifa}')" >
										<nested:write name="row" property="descVariante" />
									</html:link>	
								</display:column>
								<display:column title="Estatus" style="Width:150px; text-align: center;" >
									<html:link href="javaScript:jsEditar('${row.cveTarifa}')" >
										<nested:write name="row" property="descEstatusTarifa" />
									</html:link>		
								</display:column>
								<display:column title="Tasa Base" style="Width:80px; text-align: center;" >
									<html:link href="javaScript:jsEditar('${row.cveTarifa}')" >
										<nested:write name="row" property="tasaBase" />
									</html:link>		
								</display:column>
								<display:column title="Cotizaciones" style="Width:100px; text-align: center;" >
									<html:link href="javaScript:jsEditar('${row.cveTarifa}')" >
										<nested:write name="row" property="numCotizaciones" />
									</html:link>		
								</display:column>
								<display:column title="Vigencia" style="Width:100px; text-align: center;" >
									<html:link href="javaScript:jsVigencia('${row.cveTarifa}','Editar')">
							    		<img src="../media/images/calendar.gif" alt="Editar" width="18px" height="12px" border="0" hspace="0" vspace="0"/>							    		
							    	</html:link>
								</display:column>
							</display:table>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>	 
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
	<html:hidden name="siafaForm" property="idEntidad" styleId="idEntidad" />
</html:form>
