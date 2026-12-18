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
		<script language="javascript"
			src="<%=request.getContextPath()%>/scripts/util.js">
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/util.js'>
</script>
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
function jsSubmit(op) {

	frmCatMarcasForm.op.value = op;
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	frmCatMarcasForm.submit();
}

function jsBorraDato(hdmodif) {
	frmCatMarcasForm.op.value = 'Cargar';
	frmCatMarcasForm.hdmodif.value = hdmodif;
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	frmCatMarcasForm.submit();
}

function jsValidaCampos(op) {
	var seleccionado = -1;
	texto = 'Ingrese Completos los Datos Requeridos:';
	if(op!='Consultar'){
		
	
	for ( var i = 0; i < frmCatMarcasForm.radBroker.length; i++) {
		if (frmCatMarcasForm.radBroker[i].checked)
			seleccionado = frmCatMarcasForm.radBroker[i].value;
	}
	if(seleccionado == -1 )
		texto = texto + '\n    Broker';
	if(frmCatMarcasForm.txtidMarcaBroker.value =="")
		texto = texto + '\n    Id Marca.';
	if(frmCatMarcasForm.txtDescripcionMarca.value =="")
		texto = texto + '\n    Descripcion.';
	}
	if (texto != 'Ingrese Completos los Datos Requeridos:'){
		alert(texto);
		return;
	}else
		jsSubmit(op);//'Registrar');
	
	
}

function jsSelRamo() {
	jsSubmit('cambiaRamo');
}
function jsSelMarca() {
	jsSubmit('validaMarca');
}
function jsOnload() {
	if(""!=frmCatMarcasForm.msg.value)
		alert(frmCatMarcasForm.msg.value);
}
function jsSelect(idMarca,descripcion, bloqueado, cveMarca) {
	frmCatMarcasForm.cboCveMarca.value = cveMarca;
	frmCatMarcasForm.txtidMarcaBroker.value=idMarca;
	frmCatMarcasForm.txtDescripcionMarca.value=descripcion;
	if(bloqueado=="BLOQUEADO"){
		frmCatMarcasForm.radBloqueado[0].checked =true;
		frmCatMarcasForm.radBloqueado[1].checked =false;
	}else{
		frmCatMarcasForm.radBloqueado[0].checked =false;
		frmCatMarcasForm.radBloqueado[1].checked =true;
	}
	
		
}
</script>
	</head>
	<body onKeyDown="javascript:jsVerificarF5()" onload="jsOnload();">
		<html:form method="POST" action="/catalogos/catMarcas">
			<table width="60%" border="0" cellspacing="0" cellpadding="0">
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
			</table>
			<br>
			<table width="57%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td>
						<table width="90%" border="0" cellspacing="0" cellpadding="0">
							<tr>
								<td class="SubTit">
									<bean:message key="catmarcas.subtitle" />
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
			<br>

			<table width="50%"  border="0">
				<tr>
					<td style="Width: 10%;" class="datos">
						<bean:message key="catunidades.broker" />
					</td>
					<td style="Width: 60%;" colspan="2">
						<html:radio property="radBroker" value="2" onclick="jsSubmit('Inicio');"
							> Lorant</html:radio>
						<html:radio property="radBroker" value="4" onclick="jsSubmit('Inicio');"
							> Murguia</html:radio>
					</td>
					<td style="Width: 30%;" class="datos">
					</td>
				</tr>
				<tr>
					<td class="datos" style="Width: 25%;">
						Id Marca
						<%--										<bean:message key="catunidades.idtipo" />--%>
					</td>
					<td style="Width: 25%;" class="datos">
						<html:text property="txtidMarcaBroker" size="5" maxlength="5"
							styleClass="datosTxtEntrada"
							onkeypress="return KeyPressNum(0,0,this)" />
					</td>
					<td style="Width: 25%;" class="datos">
						Descripcion
						<%--									<bean:message key="catunidades.marca" />--%>
					</td>
					<td style="Width: 25%;">
						<html:text property="txtDescripcionMarca" size="30"
							maxlength="30" styleClass="datosTxtEntrada"
							onkeypress="keyMayus(this);" />
					</td>
					<td style="Width: 80%;">
						<html:radio property="radBloqueado" value="true"> Bloqueado</html:radio>
						<html:radio property="radBloqueado" value="false"> Desbloqueado</html:radio>
					</td>
				</tr>
			</table>
					
			<table width="30%" align="left" border="0">
				<tr>
					<td height="50" align="left" >
						<a href="#" type="button" class="boton" id="btnRegistrar"
							onclick="jsValidaCampos('Registrar')"> Alta / Actualizar </a>
					</td>
					<td height="25" align="left" >
						<a href="#" type="button" class="boton" id="btnRegistrar"
							onclick="jsValidaCampos('Borrar')"> Borrar Marca </a>
					</td>
					<td height="25" align="left" >
						<a href="#" type="button" class="boton" id="btnConsultar"
							onclick="jsValidaCampos('Consultar')"> Consultar </a>
					</td>
				</tr>
				<tr>
					<td colspan="3">
						<table width="500" align="center" border="1" cellspacing="0"
							cellpadding="0">
							<tr>
								<td align="center">
									<display:table name="listaMarcasResul" id="row"
										pagesize="10" class="EstiloFM" 
										requestURI="catMarcas.do"
										style="Width:500px; text-align: center;">
										<display:column title="id Marca"
											style="Width:100px; text-align: center;" >
											<a href="javaScript:jsSelect('${row.idMarca}','${row.descripcion}','${row.bloqueadoDesc}','${row.cveMarca}')">
												${row.idMarca} 
												</a>
										</display:column>
										<display:column title="Descripcion"
											style="Width:200px; text-align: left;" >
											<a href="javaScript:jsSelect('${row.idMarca}','${row.descripcion}','${row.bloqueadoDesc}','${row.cveMarca}')">
												${row.descripcion} 
												</a>
										</display:column>
										<display:column title="bloqueado"
											style="Width:100px; text-align: center;" >
											<a href="javaScript:jsSelect('${row.idMarca}','${row.descripcion}','${row.bloqueadoDesc}','${row.cveMarca}')">
												${row.bloqueadoDesc} 
												</a>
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
			<html:hidden property="cboCveMarca" />
			<html:hidden property="msg" />
		</html:form>
	</body>
</html>
