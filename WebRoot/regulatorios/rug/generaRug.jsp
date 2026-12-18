<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>

<link rel="stylesheet" type="text/css" media="all"
	href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css"
	title="Aqua" />
<script type="text/javascript"
	src="<%=request.getContextPath()%>/media/calendar/calendar.js">
</script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js">
</script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js">
</script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/scripts/util.js">
</script>
<script type="text/javascript">


function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
function generaReporte() {
	if (document.getElementById("chkRepPFisica").checked == false
			&& document.getElementById("chkRepPMoral").checked == false) {
		alert("Debe seleccionar al menos Persona Fisica o Moral");
		return;
	}

	if (document.getElementById("fechaInicioAct").value == "") {
		alert("La fecha es un valor requerido");
		return;
	}
	if (document.getElementById("fechaFinActivacion").value == "") {
		alert("La fecha es un valor requerido");
		return;
	}
	if(!validaRangoFechas(document.getElementById('fechaInicioAct'), 
						 document.getElementById('fechaFinActivacion'), 
						 document.getElementById('fecha_generacion')) )
		{
			return ;
		}
	var numDias = devuelveDias(document.getElementById('fechaInicioAct').value, 
			 				   document.getElementById('fechaFinActivacion').value);
// 	if(numDias > 730){
// 		alert ('El rango de fechas no puede ser mayor a dos años');
// 	}
		
	document.getElementById("op").value = 'ejecutaReporte';
	document.forms[0].submit();
}

function jsMuestraSeccionInscripcion(obj){//alert(obj.value);
// alert("Entro a jsMuestraSeccionInscripcion");
	var elemInscribe = document.getElementById('dvInscripcion');
	var elemCancela = document.getElementById('dvCancelacion');
	
 	if(obj.value=='0'){
 		elemInscribe.style.display="block";
 		elemCancela.style.display="none";
 		
	}else{//Cancela
		elemInscribe.style.display="none";
		elemCancela.style.display="block";
		if(frmRug.radtipoCancelacion[0].checked == true || frmRug.radtipoCancelacion[1].checked == true){
			jsMuestraSeccionCancela( document.getElementById('radtipoCancelacion'));	
		}
		
	}
}

function jsMuestraSeccionCancela(check){
// 	alert("Entro a jsMuestraSeccionCancela");
 	var elemPropietario = document.getElementById('dvPropietario');
 	var elemLiquidado   = document.getElementById('dvLiquidados');
	var elemRangos = document.getElementById('dvRangosAnticipadas');
	//alert('el valor del check es: '+check.value );
	
	if(frmRug.radtipoCancelacion[0].checked){
		elemPropietario.style.display="block";
		elemRangos.style.display="none";
		elemLiquidado.style.display="none";
	}else if(frmRug.radtipoCancelacion[1].checked){//venta de cartera
// 		alert('entro');
		elemPropietario.style.display="none";
		elemRangos.style.display="block";
		elemLiquidado.style.display="block";		
	}	else{
		elemPropietario.style.display="none";
		elemRangos.style.display="none";
		elemLiquidado.style.display="none";
		
	}
}
function generaArchivo() {
	var valorCombo = document.getElementById("comboTipoTramite").value;
	//alert(valorCombo);
	if(valorCombo==1){//son cancelaciones
		
		/*alert(frmRug.radtipoCancelacion[0].checked);
		alert(frmRug.radtipoCancelacion[1].checked );*/
		if(frmRug.radtipoCancelacion[0].checked == false && frmRug.radtipoCancelacion[1].checked == false){
			alert("Debe indicar si la cancelacion es por venta de cartera o por liquidados");
			return;
		}
		if(frmRug.radtipoCancelacion[1].checked == true){
			if (frmRug.txtFecIniCancela.value ==""){
				alert("Debe indicar fecha de incio de cancelados");
				return;	 
			}
			if (frmRug.txtFecFinCancela.value ==""){
				alert("Debe indicar fecha de Fin de cancelados");
				return;	 
			}
		}
		if(!validaRangoFechas(document.getElementById('txtFecIniCancela'), 
					 document.getElementById('txtFecFinCancela'), 
					 document.getElementById('fecha_generacion')) )
	{
		return ;
	}
		document.getElementById("op").value = 'generaAsientos';
		document.forms[0].submit();
		mostrarMascara();
		return;
	}
	if (document.getElementById("chkPMoral").checked == false
			&& document.getElementById("chkPFisica").checked == false) {
		alert("Debe seleccionar al menos Persona Fisica o Moral");
		return;
	}

	if (document.getElementById("txtFecAct").value == "") {
		alert("La fecha es un valor requerido");
		return;
	}

	if (validafechaAntHoy(document.getElementById("txtFecAct").value) == false) {
		alert('La fecha debe ser menor a hoy');
		return;
	}

	var diferencia = devuelveDiasHastaHoy(document.getElementById("txtFecAct").value);
	if (diferencia > 1096) {
		alert('No puede capturar fechas mayores a tres años');
		return;
	}
	document.getElementById("op").value = 'generaAsientos';
	document.forms[0].submit();
	mostrarMascara();
}

function jsCarga() {
	var error = document.getElementById("banError").value;
 	jsMuestraSeccionInscripcion(document.getElementById('comboTipoTramite'));
 	jsMuestraSeccionCancela( document.getElementById('radtipoCancelacion'));
	var url = "";
	//frmRug.radtipoCancelacion[0].checked == true 
//  	alert("banTipoCancela:" +document.getElementById('banTipoCancela').value );

	if (document.getElementById("op").value == "generaAsientos"
			&& document.getElementById("comboTipoTramite").value == 0
			&& error.length == 0) {

		url = "<%=request.getContextPath()%>/regulatorios/download_asientos.jsp?"
				+ "path="
				+ document.getElementById("path").value
				+ "&file="
				+ document.getElementById("nombreArchivo").value
				+ "&fecha="
				+ document.getElementById("fecha_generacion").value
				+ "_" + document.getElementById("txtRegsTotales").value			
				+ "&ext=.xml";

// 				alert (url);
		document.location = url;

	}
	if (document.getElementById("op").value == "generaAsientos"
		&& document.getElementById("comboTipoTramite").value == 1
		&& error.length == 0) {
		var tipoCancela ="";
		var textoComboTipoCancela ="";
		if(frmRug.radtipoCancelacion[0].checked == true){
			tipoCancela = "VC";
			textoComboTipoCancela = document.getElementById("comboPropVentaC").options[document.getElementById("comboPropVentaC").selectedIndex].text;
		}else{
			tipoCancela= "LA";
			textoComboTipoCancela =document.getElementById("comboLiquAnt").options[document.getElementById("comboLiquAnt").selectedIndex].text;
		}
			
		
		url = "<%=request.getContextPath()%>/regulatorios/download_asientos.jsp?"
			+ "path="
			+ document.getElementById("path").value
			+ "&file="
			+ document.getElementById("nombreArchivo").value + 'cancel'
			
			+ "&fecha="  + document.getElementById("fecha_generacion").value + "_"+ tipoCancela + "_" + textoComboTipoCancela 
						 + "_" + document.getElementById("txtRegsTotales").value			
			+ "&ext=.xml";
// 				alert (url);
		document.location = url;
		
		url = "<%=request.getContextPath()%>/regulatorios/download_asientos.jsp?"
			+ "path="
			+ document.getElementById("path").value
			+ "&file="
			+ document.getElementById("nombreArchivo").value + 'inscrip'
			+ "&fecha=" + document.getElementById("fecha_generacion").value + "_" + tipoCancela + "_" + textoComboTipoCancela 
						+ "_" + document.getElementById("txtRegsTotales").value
			+ "&ext=.xml";
		
// 			alert (url);
//si es cancelado y liquidados anticipadamente abre la ventana
		if(frmRug.radtipoCancelacion[0].checked == true){
			window.open(url, "nuevo", "directories=no, location=no, menubar=no, scrollbars=yes, statusbar=no, tittlebar=no, width=400, height=400");
		}
				
	}
	if ((document.getElementById("op").value == "cargaRUGM" || document.getElementById("op").value == "cargaCanceladosRUGM") && error.length == 0) {
//				alert(error);	
		url = "<%=request.getContextPath()%>/regulatorios/download_asientos.jsp?"
				+ "path="
				+ document.getElementById("path").value
				+ "&file="
				+ document.getElementById("nombreArchivo").value
				+ "&fecha="
				+ document.getElementById("fecha_generacion").value
				+ "&ext=.txt";
// 				alert(url);
		document.location = url;
	}
}
function jsCargaInscRUGM() {

	var nFile = document.getElementById("pathArchInscripciones").value;
	
	if(nFile ==""){
		alert('Debe indicar el archivo a procesar.');
		return;
	}
	var extension = (/[.]/.exec(nFile)) ? /[^.]+$/.exec(nFile) : undefined;

	document.getElementById("ext").value = extension;

	document.getElementById("op").value = "cargaRUGM";
	document.forms[0].submit();
}
function jsCargaCancelRUGM(){
	var nFile = document.getElementById("pathArchCancelaciones").value;
	
	if(nFile ==""){
		alert('Debe indicar el archivo a procesar.');
		return;
	}
	var extension = (/[.]/.exec(nFile)) ? /[^.]+$/.exec(nFile) : undefined;

	document.getElementById("ext").value = extension;

	document.getElementById("op").value = "cargaCanceladosRUGM";
	document.forms[0].submit();	
}
</script>
<html:form method="POST" action="/regulatorios/rug"
	enctype="multipart/form-data">
	<table width="60%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<td>
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="SubTit">
							<bean:message key="rug.subtitulo1" />
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td width="100%">
				<table border="0" width="65%">
					<tr>
						<br />
						<td class="datos" width="10%">
							<bean:message key="rug.titulo.combo" />
						</td>
						<td width="30%">
							<html:select name="frmRug" property="comboTipoTramite" onchange="jsMuestraSeccionInscripcion(this)"
								styleId="comboTipoTramite">
								<html:optionsCollection property="listaTipoTramite"
									label="descripcion" value="clave" />
							</html:select>
						</td>
						<td width="40%" align="left">
							<html:link href="javaScript:generaArchivo()" styleClass="boton" styleId="Generar">
								<bean:message key="boton.file" />
							</html:link>
						</td>
					</tr>
				</table>
				<!-- Secciones inscripciones - cancelaciones -->
				<table width="100%" border="0">
					<tr>
						<td>
							<!-- Seccion inscripcion -->
							<div id="dvInscripcion" style="display: block;">
								<table>
									<tr>
										<td width="10%" align="right">
											<html:checkbox property="chkPFisica" styleId="chkPFisica"
												value=""></html:checkbox>
										</td>
										<td width="20%" class="datos">
											Persona Fisica
										</td>
										<td width="10%" align="right">
											<html:checkbox property="chkPMoral" styleId="chkPMoral" value="M"></html:checkbox>
										</td>
										<td width="20%" class="datos">
											Persona Moral
										</td>
				
										<td width="10%" class="datos">
											Fecha Activacion
										</td>
										<td width="30%">
											<input type="text" name="txtFecAct"
												value="<bean:write name="frmRug" property="txtFecAct"/>"
												readonly="readonly" id="txtFecAct" class="datosTxtEntrada">
				
											<img src="/siafa/media/images/calendar.gif" id="imgCalendario1"
												border="0" />
											<script type="text/javascript">
												Calendar.setup( {
													inputField : "txtFecAct",
													ifFormat : "%d/%m/%Y",
													button : "imgCalendario1"
												});
											</script>
									    </td>
									</tr>
								</table>							
							</div>
							<div id="dvCancelacion" style="display: none;">
								<table border='0'>
									<tr>
										<td>Venta Cartera
											<html:radio property="radtipoCancelacion" styleId="radtipoCancelacion"  
														value="1" onclick="jsMuestraSeccionCancela(this)" />
										</td>
										<td>Liquidados Anticipadamente
											<html:radio property="radtipoCancelacion" styleId="radtipoCancelacion" 
														value="2" onclick="jsMuestraSeccionCancela(this)" />
										</td>
									</tr>
									<tr>
										<td>
											<div id="dvPropietario" style="display: none;">
												
													Propietario
											    	<html:select name="frmRug" property="comboPropVentaC"
														styleId="comboPropVentaC">
														<html:option key="seleccionar" value="0">Todos</html:option>
														<html:optionsCollection property="listaPropVentaC"
															label="descripcion" value="clave" />
													</html:select>											
												
											</div>
											<div id="dvLiquidados" style="display: none;">
												
													Propietario
											    	<html:select name="frmRug" property="comboLiquAnt"
														styleId="comboLiquAnt">
		<!-- 												<html:option key="seleccionar" value="0">Todos</html:option> -->
														<html:optionsCollection property="listaLiquidadosAnt"
															label="descripcion" value="clave" />
													</html:select>
												
											</div>
										</td>
									</tr>
								</table>
								<table>

									<tr>
										<td>
											<div id="dvRangosAnticipadas" style="display: none;">
												<table >
													<tr>
														<td width="13%" class="datos">Fecha Inicio Cancelacion</td>
														<td width="25%"><input type="text" name="txtFecIniCancela"
															value="<bean:write name="frmRug" property="txtFecIniCancela"/>"
															readonly="readonly" id="txtFecIniCancela" class="datosTxtEntrada">
								
															<img src="/siafa/media/images/calendar.gif" id="imgCalendario4"
															border="0" /> <script type="text/javascript">
																Calendar.setup({
																	inputField : "txtFecIniCancela",
																	ifFormat : "%d/%m/%Y",
																	button : "imgCalendario4"
																});
															</script></td>
														<td width="10%" class="datos">Fecha Fin Cancelacion</td>
														<td width="25%"><input type="text" name="txtFecFinCancela"
															value="<bean:write name="frmRug" property="txtFecFinCancela"/>"
															readonly="readonly" id="txtFecFinCancela"
															class="datosTxtEntrada"> <img
															src="/siafa/media/images/calendar.gif" id="imgCalendario5"
															border="0" /> <script type="text/javascript">
																Calendar.setup({
																	inputField : "txtFecFinCancela",
																	ifFormat : "%d/%m/%Y",
																	button : "imgCalendario5"
																});
															</script>
														</td>
													</tr>
												</table>
											</div>
										</td>	
									</tr>
								</table>
							</div>
						</td>
					</tr>						
				</table>
			</td>
		</tr>
		<tr>
			<td>
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<tr><br /><br />
						<td class="SubTit"><bean:message key="rug.subtitulo2" /></td>
					</tr>
					<tr>	<td>	<br />	</td>	</tr>
					<tr>
						<td><html:file property="pathArchInscripciones" styleId="pathArchInscripciones"
								size="60" styleClass="datosTxtEntrada">
							</html:file>
							<html:link href="javaScript:jsCargaInscRUGM()" styleClass="boton"
										styleId="btnCrg">Inscripcion RUG
							</html:link>
						</td>
					</tr>
					<tr>	<td>	<br />	</td>	</tr>
					<tr>
						<td><html:file property="pathArchCancelaciones" styleId="pathArchCancelaciones"
								size="60" styleClass="datosTxtEntrada"></html:file> 
							
								
							<html:link href="javaScript:jsCargaCancelRUGM()" styleClass="boton"
										styleId="btnCrg">Cancelacion RUG
							</html:link>
						</td>
								
					</tr>
				</table></td>
		</tr>
		<!-- Seccion para reporte -->
		<tr>
			<td><br /><br /><br />
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="SubTit"><bean:message key="rug.subtReporte" /></td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td>
				<table border="0" width="100%">
					<tr>
						
						<td class="datos" width="10%"><bean:message
								key="rug.titulo.comboEstatus" /></td>
						<td width="17%"><html:select name="frmRug"
								property="comboStatusRUG" styleId="comboStatusRUG">
								<html:optionsCollection property="listaEstatusRUG"
									label="descripcion" value="clave" />
							</html:select></td>
						<td width="13%" class="datos">Fecha Inicio Activacion</td>
						<td width="25%"><input type="text" name="fechaInicioAct"
							value="<bean:write name="frmRug" property="fechaInicioAct"/>"
							readonly="readonly" id="fechaInicioAct" class="datosTxtEntrada">

							<img src="/siafa/media/images/calendar.gif" id="imgCalendario2"
							border="0" /> <script type="text/javascript">
								Calendar.setup({
									inputField : "fechaInicioAct",
									ifFormat : "%d/%m/%Y",
									button : "imgCalendario2"
								});
							</script></td>
						<td width="10%" class="datos">Fecha Fin Activacion</td>
						<td width="25%"><input type="text" name="fechaFinActivacion"
							value="<bean:write name="frmRug" property="fechaFinActivacion"/>"
							readonly="readonly" id="fechaFinActivacion"
							class="datosTxtEntrada"> <img
							src="/siafa/media/images/calendar.gif" id="imgCalendario3"
							border="0" /> <script type="text/javascript">
								Calendar.setup({
									inputField : "fechaFinActivacion",
									ifFormat : "%d/%m/%Y",
									button : "imgCalendario3"
								});
							</script>
						</td>
					</tr>
				</table>
				<table border="0" width="100%">
					<tr>
						<td width="10%" align="right"><html:checkbox
								property="chkRepPFisica" styleId="chkRepPFisica" value=""></html:checkbox>
						</td>
						<td width="20%" class="datos">Persona Fisica</td>
						<td width="10%" align="right"><html:checkbox
								property="chkRepPMoral" styleId="chkRepPMoral" value="RM"></html:checkbox>
						</td>
						<td width="20%" class="datos">Persona Moral</td>
						<td height="40" align="left"><html:link
								href="javaScript:generaReporte()" styleClass="boton"
								styleId="GenerarReporte">
								<bean:message key="boton.reporte" />
							</html:link></td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<html:hidden property="op" />
	<html:hidden property="nombreArchivo" />
	<html:hidden property="fecha_generacion" />
	<html:hidden property="txtFecAct" />
	<html:hidden property="ext" />
	<html:hidden property="banError" />
	<html:hidden property="path" />
	<html:hidden property="banTipoCancela" />
	<html:hidden property="txtRegsTotales" />
</html:form>
