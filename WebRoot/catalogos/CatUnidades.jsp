<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%
	response.setHeader("Cache-Control", "no-cache");
	response.setHeader("Cache-Control", "no-store");
	response.setHeader("Pragma", "no-cache");
	response.setDateHeader("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title><bean:message key="general.titulo" />
		</title>
		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css"
			rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<%-- <script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cotiza.js'></script> --%>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/vehiculos.js'></script>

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
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/grid.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/RowEditor.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/PagingStore.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/utilerias.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Format.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Date.js"></script>
		<meta http-equiv="Content-Type"
			content="text/html; charset=iso-8859-1">

		<script>
function jsVerificarF5() {
	var tecla = window.event.keyCode;
	if (tecla == 116) {
		event.keyCode = 0;
		event.returnValue = false;
	}
}

function jsSelect(op, param) {
	frmCatUnidadesForm.hdmodif.value = param;
	jsSubmit(op);
}

function jsSubmit(op) {

	frmCatUnidadesForm.op.value = op;
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	frmCatUnidadesForm.submit();
}

function jsBorraDato(hdmodif) {
	frmCatUnidadesForm.op.value = 'Cargar';
	frmCatUnidadesForm.hdmodif.value = hdmodif;
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	frmCatUnidadesForm.submit();
}

function jsValidaCampos() {
	var texto ="";
		texto = jsValidaCamposMurguia();
		if(texto!="")
			alert(texto);
		else
			jsSubmit('Registrar');
}
function jsValidaCamposMurguia() {
	texto = 'Ingrese Completos los Datos Requeridos:';

	if (frmCatUnidadesForm.idTipo.value == '')
		texto = texto + '\n    Id Tipo de la Unidad.';
	if (frmCatUnidadesForm.txtDescripcion.value == '')
		texto = texto + '\n    Descripcion de la Unidad.';
	if (frmCatUnidadesForm.txtIdDescripcion.value == '')
		texto = texto + '\n    Simbolo.';
	if (frmCatUnidadesForm.cboCveRamo.value == '0')
		texto = texto + '\n    Ramo.';
	if (frmCatUnidadesForm.cboCveMarca.value == '0')
		texto = texto + '\n    Marca.';
	if (frmCatUnidadesForm.cboAnio.value == '0')
		texto = texto + '\n    Año.';

	if (texto != 'Ingrese Completos los Datos Requeridos:')
		return texto;
	else
		return "";
}
/*function jsValidaCamposLorant() {
	texto = 'Ingrese Completos los Datos Requeridos:';
	
	if (frmCatUnidadesForm.idTipoLor.value == '')
		texto = texto + '\n    Id Tipo de la Unidad.';
	if (frmCatUnidadesForm.tipoLor.value == '')
		texto = texto + '\n    Tipo de la Unidad.';
	if (frmCatUnidadesForm.txtDescripcionLor.value == '')
		texto = texto + '\n    Descripcion de la Unidad.';
	if (frmCatUnidadesForm.txtIdDescripcionLor.value == '')
		texto = texto + '\n    Simbolo.';
	if (frmCatUnidadesForm.cboCveRamo.value == '0')
		texto = texto + '\n    Ramo.';
	if (frmCatUnidadesForm.cboCveMarca.value == '0')
		texto = texto + '\n    Marca.';
	if (frmCatUnidadesForm.cboAnio.value == '0')
		texto = texto + '\n    Año.';

	if (texto != 'Ingrese Completos los Datos Requeridos:')
		return texto;
	else
		return "";
}
*/
function jsValidaCamposBorrar() {
	
	if(frmCatUnidadesForm.hdmodif.value !="")
		jsSubmit('Borrar');
	else 
		alert("Consulte el registro a borrar");
}

function jsSelBroker() {
	limpiaCampos();
	jsSubmit('cambiaBroker');
}
function jsSelRamo() {
	limpiaCampos();
	jsSubmit('cambiaRamo');
}

function jsSelMarca(value) {
	if(value!=""){
		vehiculos.mkValidaMarca(value,
				function(data)
				{
					if (data == null)
						return;
					else{
						if(data!="")
							document.getElementById("dvLeyenda").innerHTML= data;
						else
							document.getElementById("dvLeyenda").innerHTML="";
					} 
// 						alert("entro");
					 		
				}); 
	}
}

function jsSelAnio(){
	limpiaCampos();
}
function jsAltaMarca() {
	jsMostrar();
	///catalogos/catMarcas
}
function limpiaCampos(){
	frmCatUnidadesForm.hdmodif.value = "";
	frmCatUnidadesForm.txtIdDescripcion.value= "";
	frmCatUnidadesForm.txtDescripcion.value= "";
	frmCatUnidadesForm.idTipo.value= "";
	
}
function jsOnload(){
	var seleccionado = -1;

}
var uri;
var windRegresar;
var windMostrar;

function jsMostrar(){
	frmCatUnidadesForm.op.value = "Inicio";
	var seleccionado = -1;
	for ( var i = 0; i < frmCatUnidadesForm.radBroker.length; i++) {
		if (frmCatUnidadesForm.radBroker[i].checked) {
			seleccionado = frmCatUnidadesForm.radBroker[i].value;
		}
	}
	
	uri = '<%=request.getContextPath()%>/catalogos/catMarcas.do?op=' + 'Inicio' + 
								'&radBroker=' + seleccionado +
								'&cboCveMarca=' +  frmCatUnidadesForm.cboCveMarca.value;
	linkTreeMostrar(uri);
	windMostrar.show().focus();	
}

function linkTreeMostrar(uri){
	if(!windMostrar){
		windMostrar = generateWinMostrar(uri);
	}
	else if(windMostrar){
		var iframe = Ext.get('windMostrar');				  		 	
            iframe.dom.src = uri;
	}
}

function generateWinMostrar(url){
	return new Ext.Window({
           applyTo     : 'ventana',
            layout      : 'fit',
            width       : 550,
            height      : 400,
            y			: 10,
            closable	: false,
            closeAction: 'hide',
            plain       : true,
            modal		: true,
            draggable	: false,
            expandOnShow  : true,
            html: '<iFrame src="'+url+'" name="windMostrar" id="windMostrar"   style="width: 1000px; height: 400px;" frameborder="10"></iFrame>',
            buttons: [{
               text     : 'Cerrar',
               handler  : function(){
               //windMostrar.hide();
               //jsReFresh();
               jsCerrar();
                }
            }
            ]
	});
}
function jsCerrar(){
	frmCatUnidadesForm.op.value = "Limpiar";
	frmCatUnidadesForm.submit();
}
function jsReFresh(){
	frmCatUnidadesForm.op.value = "Limpiar";
	location.reload(true);
}
</script>
	</head>
	<body onKeyDown="javascript:jsVerificarF5()" onload="jsOnload();">
		<html:form method="POST" action="/catalogos/catUnidades">
		<div style="visibility:hidden;" id="ventana"></div>
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td>
						<table width="100%" border="0" cellspacing="0" cellpadding="0">
							<tr>
								<td class="TitPrinc" align="center">
									<bean:message key="catunidades.title" />
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
			<br>
			<table width="100%" border=0" cellspacing="0" cellpadding="0">
			<tr>
					<logic:messagesPresent>
						<html:messages id="error">
							<tr>
								<td class="Estilo3">
									<bean:write name="error" />
								</td>
							</tr>
						</html:messages>
					</logic:messagesPresent>
					<html:messages id="msg" message="true">
						<tr class="datos">
							<td>
								<bean:write name="msg" />
							</td>
						</tr>
					</html:messages>
				</tr>
				<tr>
					<td>
						<table width="100%" border="0" cellspacing="0" cellpadding="0">
							<tr>
								<td class="SubTit">
									<bean:message key="catunidades.subtitle" />
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
			<br>
			<table width="100%" border="0"  cellspacing="0" cellpadding="0">
				<tr>
					<td width="20%">
						<table height="162" border="0">
							<tr>
								<td style="Width: 20%;" class="datos">
									<bean:message key="catunidades.broker" />
								</td>
								<td colspan="2" style="Width: 80%;">

									<html:radio property="radBroker" value="4"
										onclick="jsSelBroker();"> Murguia</html:radio>
									<html:radio property="radBroker" value="2"
										onclick="jsSelBroker();"> Lorant</html:radio>
								</td>
							</tr>
							<tr>
								<td class="datos" style="Width: 20%;">
									<bean:message key="catunidades.ramo" />
								</td>
								<td colspan="2" style="Width: 80%;">
									<html:select property="cboCveRamo" style="Width:60%;"
										styleClass="datosTxtEntrada" onchange="jsSelRamo();">
										<html:option key="seleccionar" value="0"></html:option>
										<html:optionsCollection property="lstCveRamo"
											label="descripcion" value="clave" />
									</html:select>
								</td>
							</tr>

							<tr>
								<td style="Width: 20%;" class="datos">
									<bean:message key="catunidades.marca" />
								</td>
								<td style="Width: 40%;">
									<html:select property="cboCveMarca" style="Width:100%;"
										styleClass="datosTxtEntrada" onchange="jsSelMarca(this.value);">
										<html:option key="seleccionar" value="0"></html:option>
										<html:optionsCollection property="lstCveMarca"
											label="descripcion" value="clave" />
									</html:select>
								</td>
								<td  style="Width: 40%;" class="pestana">
									<div  id="dvLeyenda">
										<bean:write name ="frmCatUnidadesForm" property="leyendaMarca" />
									</div>
								</td>
							</tr>

							<tr>
								<td style="Width: 20%;" class="datos">
									<bean:message key="catunidades.anio" />
								</td>
								<td colspan="2" style="Width: 80%;">
									<html:select property="cboAnio" style="Width:60%;"
										styleClass="datosTxtEntrada" onchange="jsSelAnio();">
										<html:option key="seleccionar" value="0"></html:option>
										<html:optionsCollection property="lstAnio" label="descripcion"
											value="clave" />
									</html:select>
								</td>
							</tr>
							<tr>
								<td class="datos" style="Width: 10%;">
									<bean:message key="catunidades.idtipo" />
								</td>
								<td colspan="2">
									<html:text property="idTipo" size="6" maxlength="6"
										styleClass="datosTxtEntrada" onkeypress="return KeyPressNum(0,0,this)" />
								</td>
							</tr>
							<tr>
								<td class="datos" style="Width: 10%;">
									<bean:message key="catunidades.simbolo" />
								</td>
								<td colspan="2">
									<html:text property="txtIdDescripcion" size="20"
										maxlength="20" styleClass="datosTxtEntrada"
										onkeypress="keyMayus(this);" />
								</td>
							</tr>
							<tr>
								<td class="datos" style="Width: 10%;">
									<bean:message key="catunidades.descripcion" />
								</td>
								<td colspan="2">
									<html:text property="txtDescripcion" size="50" maxlength="200"
										styleClass="datosTxtEntrada" onkeypress="keyMayus(this);" />
								</td>
							</tr>
						</table>
					</td>
					<td width="80%">
						<table id="tblGeneral" width="100%" border="0" >
						<tr>
						<td>
							<div id="dvMurguia" style="display: none;" >
								<table id="tblMurguia" width="100%" border="0" title="Murguia">
									<tr>
										<td class="SubTit" colspan="8">
											<bean:message key="catunidades.subtitleMur" />
										</td>
									</tr>
									<tr>
										<td class="datos" style="Width: 10%;">
											<bean:message key="catunidades.UDI" />
										</td>
										<td>
											<html:text property="txtPorcUDI" size="10" maxlength="10"
												styleClass="datosTxtEntrada" onkeypress="return KeyPressNum2(9,2,this)" />
										</td>
										<td>
											<a href="#" type="button" class="boton" id="btnActualizar"
											onclick="jsSubmit('act_UDI')"> Actualizar </a>
										</td>
									</tr>
								</table>
							</div>
						</td>
						</tr>
						</table>
						
					</td>

				</tr>
			</table>
			
			<table width="100%" align="center" border= "0">
				<tr>
					<td colspan="3" class="pestana">
						<bean:write name="frmCatUnidadesForm" property="msg" />
					</td>
				</tr>
				<tr>
					<td height="30" align="left">
						<a href="#" type="button" class="boton" id="btnRegistrar"
							onclick="jsValidaCampos()"> Registrar </a>

						<a href="#" type="button" class="boton" id="btnLimpiar"
							onclick="jsSubmit('Limpiar')"> Limpiar </a>
						<a href="#" type="button" class="boton" id="btnConsultar"
							onclick="jsSubmit('Consultar')"> Consultar </a>


						<a href="#" type="button" class="boton" id="btnBorrar"
							onclick="jsValidaCamposBorrar()"> Borrar </a>
					</td>
				</tr>
				<tr>
					<td height="30" align="left"><a href="#" type="button" class="boton" id="btnAltaMarca"
							onclick="jsAltaMarca()"> Mantenimiento Marcas </a>
					</td>
				</tr>
				
				<tr>
					<td>
						<table width="820" align="center" border="0" cellspacing="0"
							cellpadding="0">
							<tr>
								<td align="center">
									<display:table name="lstDatosUnidadesResul" id="row"
										pagesize="10" class="EstiloFM" 
										requestURI="catUnidades.do"
										style="Width:770px; text-align: center;">
										<display:column title="Marca"
											style="Width:250px; text-align: center;" paramId="hdmodif">
											<a
												href="javaScript:jsSelect('select','${row.id.catTiposRamo.cveRamo}|${row.id.catMarcas.cveMarca}|${row.id.anio}|${row.id.cveModelo}')">
												${row.id.catMarcas.descripcion} </a>
										</display:column>
										<display:column title="Modelo"
											style="Width:430px; text-align: left;" paramId="hdmodif">
											<a
												href="javaScript:jsSelect('select','${row.id.catTiposRamo.cveRamo}|${row.id.catMarcas.cveMarca}|${row.id.anio}|${row.id.cveModelo}')">
												${row.descripcion} </a>
										</display:column>
										<display:column title="Año"
											style="Width:120px; text-align: center;" paramId="hdmodif">
											<a
												href="javaScript:jsSelect('select','${row.id.catTiposRamo.cveRamo}|${row.id.catMarcas.cveMarca}|${row.id.anio}|${row.id.cveModelo}')">
												${row.id.anio} </a>
										</display:column>
										<display:column title="Ramo"
											style="Width:200px; text-align: center;" paramId="hdmodif">
											<a
												href="javaScript:jsSelect('select','${row.id.catTiposRamo.cveRamo}|${row.id.catMarcas.cveMarca}|${row.id.anio}|${row.id.cveModelo}')">
												${row.id.catTiposRamo.descripcion} </a>
										</display:column>
										<display:column title="Simbolo"
											style="Width:120px; text-align: center;" paramId="hdmodif">
											<a
												href="javaScript:jsSelect('select','${row.id.catTiposRamo.cveRamo}|${row.id.catMarcas.cveMarca}|${row.id.anio}|${row.id.cveModelo}')">
												${row.idDescripcion} </a>
										</display:column>

									</display:table>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
			<html:hidden property="op" />
			<html:hidden property="hdmodif" />
			<html:hidden property="radBroker"/>
			
			
<%-- 			<html:hidden name="frmCatUnidadesForm" property="leyendaMarca" styleId="leyendaMarca"/> --%>
				
		</html:form>
	</body>
</html>
