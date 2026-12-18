<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

 	
<script type="text/javascript">
	
	var windNuevo;	
	var windCanales;
	var windPlazos;
	var windAutoriza;
	var windTarifaCanales;
	
	function jsCloseNuevo() {
		windNuevo.hide();	
	}	
	
	function jsCloseCanales() {
		windCanales.hide();	
	}
	
	function jsClosePlazos() {
		windPlazos.hide();	
	}
	
	function jsCloseTarifaCanales() {
		windTarifaCanales.hide();	
	}
	
	function jsCloseAutoriza() {
		windAutoriza.hide();	
	}
	
	function linkVentana(url,strDiv,wind,strWind,pWidth,pHeight) {
		alert('1');		
		var iframe = Ext.get(strWind);		
		alert(iframe);
		if(!iframe) {
			alert('2');
			
			if (strWind == 'windNuevo') {
				windNuevo = generarVentana(url,strDiv,strWind,pWidth,pHeight);
				alert(windNuevo);
				windNuevo.show(); 
			} else if (strWind == 'windCanales') {
				alert('4');
				windCanales = generarVentana(url,strDiv,strWind,pWidth,pHeight);
				alert(windCanales);
				windCanales.show();
			} else if (strWind == 'windPlazos') {
				alert('5');
				windPlazos = generarVentana(url,strDiv,strWind,pWidth,pHeight);
				alert(windPlazos);
				windPlazos.show();
			} else if (strWind == 'windTarifaCanales') {
				alert('6');
				windTarifaCanales = generarVentana(url,strDiv,strWind,pWidth,pHeight);
				alert(windTarifaCanales);
				windTarifaCanales.show();
			} else if (strWind == 'windAutoriza') {
				windAutoriza = generarVentana(url,strDiv,strWind,pWidth,pHeight);
				windAutoriza.show();
			} 
		} else {
			alert('3');
			alert(wind);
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
	
	function jsEditar(cveTarifa) {
		var uri='<%=request.getContextPath()%>/catalogos/tarifaEdicion.do?';
		uri= uri + 'op=init';
		uri= uri + '&cveTarifa=' + cveTarifa;
		linkVentana(uri, 'divEdicion', windNuevo, 'windNuevo', 850, 450);
	}
	
	function jsPlazos(cveTarifa) {
		var uri='<%=request.getContextPath()%>/catalogos/tarifaPlazos.do?';
		uri = uri + 'op=init';
		uri = uri + '&cveTarifa=' + cveTarifa;
		linkVentana(uri, 'divPlazos', windPlazos, 'windPlazos', 1100, 350);
	}
	
	function jsCanales() {
		var uri='<%=request.getContextPath()%>/catalogos/canalTarifas.do?';
		uri = uri + 'op=init';
		linkVentana(uri, 'divCanales', windCanales, 'windCanales', 1100, 350);
	}
	
	function jsTarifaCanales(cveTarifa) {
		var uri='<%=request.getContextPath()%>/catalogos/tarifaCanales.do?';
		uri= uri + 'op=init';
		uri= uri + '&cveTarifa=' + cveTarifa;
		linkVentana(uri, 'divTarifaCanales', windTarifaCanales, 'windTarifaCanales', 1100, 350);
	}
	
	function jsAutoriza(cveTarifa) {
		var uri='<%=request.getContextPath()%>/catalogos/tarifaAutoriza.do?';
		uri= uri + 'op=init';
		uri= uri + '&cveTarifa=' + cveTarifa;		
		linkVentana(uri,'divAutoriza',windAutoriza,'windAutoriza',400,250);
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
	
	function jsLimpiar() {
		document.getElementById('txtNombre').value = '';
		document.getElementById('txtFechaIni').value = '';
		document.getElementById('txtFechaFin').value = '';
		document.getElementById('cboTipoPersona').value = '';
		document.getElementById('cboTipoPlan').value = '';
		document.getElementById('cboTipoAuto').value = '';
		document.getElementById('cboAntiguedad').value = '';
		document.getElementById('cboEmpleado').value = '';
	}
	
</script>

</head>
<html:form method="POST" action="/catalogos/tarifas">
	<table width="100%" align="right" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td>
				<div id="divPlazos" style="visibility: false;"/>
				<div id="divCanales" style="visibility: false;"/>
				<div id="divAutoriza" style="visibility: false;"/>
				<div id="divTarifaCanales" style="visibility: false;"/>
			</td>
		</tr>
		<tr>
			<td class="SubTit" align="left">
				<bean:message key="catalog.tarifas.title" />
			</td>
		</tr>
		<tr>
			<td>
				<table width="98%" border="0" align="center">	
					<tr>
						<td height="20px"/>
					</tr>		
					<tr>
						<td align="center" >
							<table border="0" cellpadding="0" cellspacing="0" align="center" >
								<tr class="datos">
									<td width="60px"><bean:message key="cattarifas.nombre" /></td>
									<td width="370" colspan="3">
										<html:text name="siafaForm" property="txtNombre" styleId="txtNombre" styleClass="datosTxtEntrada" size="55" maxlength="60" onkeypress="keyPressStr(1);" />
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
											<html:select name="siafaForm" property="cboTipoPlan" styleId="cboTipoPlan" style="Width:180px;" styleClass="datosTxtEntrada">
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstTipoPlan" label="nombre"
													value="valor" />
											</html:select></td>
										<td align="left"><bean:message key="cattarifas.tipoAuto" />
										</td>
										<td align="left">
											<html:select name="siafaForm" property="cboTipoAuto" styleId="cboTipoAuto" style="Width:120px;" styleClass="datosTxtEntrada" onchange="jsAntiguedad()">
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstTipoAuto" label="descripcion" value="clave" />
											</html:select></td>
										<td align="left"><bean:message key="cattarifas.tipoPersona" /></td>
										<td align="left">
											<html:select name="siafaForm" property="cboTipoPersona" styleId="cboTipoPersona" style="Width:120px;" styleClass="datosTxtEntrada">
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstTipoPersona"
													label="nombre" value="valor" />
											</html:select>
										</td>
										<td align="left"><bean:message key="catalog.tarifas.empleado" /></td>
										<td align="left">
											<html:select name="siafaForm" property="cboEmpleado" styleId="cboEmpleado" style="Width:120px;" styleClass="datosTxtEntrada">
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
											<html:link  href="javaScript:jsEditar()" styleClass="boton" styleId="CargarLnk">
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
										<nested:write name="row" property="nombre" />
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
								<display:column title="Tipo Plann" style="Width:200px; text-align: center;" >
									<html:link href="javaScript:jsEditar('${row.cveTarifa}')" >
										<nested:write name="row" property="descVariante" />
									</html:link>	
								</display:column>
								<display:column title="Estatus" style="Width:200px; text-align: center;" >
									<html:link href="javaScript:jsAutoriza('${row.cveTarifa}')" >
										<logic:equal name="row" property="fechaInicioVigenciaF" value="01/01/2000">
											Req Autorización	
										</logic:equal>
									</html:link>		
								</display:column>
							    <display:column title="Plazos" headerClass="hd1IAction" style="Width:10% text-align: center;">
							    	<html:link href="javaScript:jsPlazos('${row.cveTarifa}')">
							    		<img src="../media/images/modificar.gif" alt="Editar" width="18px" height="12px" border="0" hspace="0" vspace="0"/>							    		
							    	</html:link>
							    </display:column>
							    <display:column title="Canales" headerClass="hd1IAction" style="Width:10% text-align: center;">
							    	<html:link href="javaScript:jsTarifaCanales('${row.cveTarifa}')">
							    		<img src="../media/images/modificar.gif" alt="Canales" width="18px" height="12px" border="0" hspace="0" vspace="0"/>							    		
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
	<html:hidden name="siafaForm" property ="cveTarifa" styleId="cveTarifa" />
</html:form>
