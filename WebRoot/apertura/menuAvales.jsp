<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ page contentType="text/html; charset=iso-8859-1"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
response.setHeader("Cache-Control","no-cache");
response.setHeader("Cache-Control","no-store");
response.setHeader("Pragma","no-cache"); 
response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
	<title>:: FINANMADRID :: Apertura</title>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
	<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
	<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
	<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
function js_Load(){
 
}

function jsAgregar(){
    frmMenuAvales.op.value="Alta";
    mostrarMascara();
    frmMenuAvales.submit();  
}

function jsModificar(){
	
  if (frmMenuAvales.idPersonaAval.value != ''){	
    frmMenuAvales.op.value="Modificar";
    mostrarMascara();
    frmMenuAvales.submit();
  }
  else{
    alert('Seleccionar registro');
  }
}

function jsEliminar(){  
  mostrarMascara();
  frmMenuAvales.submit();
}

function jsStatus(){
	if (frmMenuAvales.idPersonaAval.value != ''){
		frmMenuAvales.op.value="Estatus";
		mostrarMascara();
		frmMenuAvales.submit();
	} else {
		alert('Seleccionar registro');
	}
}

function jsLimpiar(){
  frmMenuAvales.op.value="Limpiar";
  mostrarMascara();
  frmMenuAvales.submit();
}

function enviarAval(idPersonaAval, tipoPersona, activo) {
	
	frmMenuAvales.op.value = 'Consultar';
	frmMenuAvales.idPersonaAval.value = idPersonaAval;
	frmMenuAvales.cboTipoPersona.value = tipoPersona;
	frmMenuAvales.activo.value = activo;
	mostrarMascara();
	frmMenuAvales.submit();
}

window.name="menuAvales";
</script>

<STYLE type="text/css">
  A:link {COLOR: red; TEXT-DECORATION: none}
  A:visited {COLOR: red; TEXT-DECORATION: none}
  A:active {TEXT-DECORATION: none}
  A:hover {COLOR: blue; TEXT-DECORATION: underline}
.Estilo3 {color: #FF0000}
</STYLE>

</head>
<body leftmargin="0" marginwidth="" class="GridItem" onload="js_Load();iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
	<html:form method="POST" action="/MenuAvales">
		<table align="center" width="95%">
			<tr>
				<td class="Estilo3" align="left">
					<logic:messagesPresent>
						<html:messages id="error">
							<bean:write name="error" />
						</html:messages>
					</logic:messagesPresent>
				</td>
			</tr>
			<tr>
				<td class="mensaje" align="left">
					<logic:messagesPresent message="true" >
						<html:messages id="message" message="true">
							<bean:write name="message"/>
						</html:messages>
					</logic:messagesPresent>
				</td>
			</tr>
			<tr class="pestana" align="center">
				<td width="100%">
					<table width="100%">
						<tr>
							<td colspan="4" align="center" class="TitPrinc">
								Apertura de Cr&eacute;ditos
							</td>
						</tr>
					</table>
				</td>
			</tr>
			<tr>
				<td>
					<%@include file="menu.jsp"%>
				</td>
			</tr>
			<tr>
				<td width="100%">
					<table width="95%" border="0" align="center" cellpadding="0"
						cellspacing="0">
						<tr>
							<td>
								<table width="95%" align="center" border="0" cellspacing="0"
									cellpadding="0">
									<tr>
										<td colspan="11" height="3"></td>
									</tr>
									<tr>
										<td colspan="11" height="5px"></td>
									</tr>
									<tr height="30">
										<td width="10%" class="datos"> Tipo Persona:</td>
										<td width="20%">
											<html:select property="cboTipoPersona" style="Width:150px;" styleClass="input-upper">
							  					<html:optionsCollection property="listTipoPersona" label="descripcion" value="id"  />
											</html:select>
										</td>
										<td width="5%" />
										<td width="18%" />
										<td width="47%" />
									</tr>
									<tr height="30">
										<td class="datos"><span class="etiquetaprinc">R.F.C.</span></td>
										<td><html:text property="txtRFC" maxlength="15" readonly="true" styleClass="input-upper"/></td>
										<td>
											&nbsp;
										</td>
										<td class="datos">Nombre / Raz&oacute;n social:</td>
										<td><html:text property="txtNombre" size="45" maxlength="45" readonly="true" styleClass="input-upper"/></td>
									</tr>
									<tr valign="top">
										<td valign="top" class="datos">Paterno:</td>
										<td><html:text property="txtPaterno" maxlength="15" readonly="true" styleClass="input-upper"/></td>
										<td>&nbsp;</td>
										<td align="left" valign="top" class="datos">Materno:</td>
										<td><html:text property="txtMaterno" maxlength="15" readonly="true" styleClass="input-upper"/></td>
										<td>&nbsp;</td>
									</tr>
									<tr height="15" />									
									<tr>
										<td colspan="11" align="center">
											<table width="99%">
												<tr>
													<td align="left">
														<a href="#" type="button" class="boton" id="btnAgregar"
															onclick="jsAgregar()">Nuevo</a> &nbsp;&nbsp;
														<a href="#" type="button" class="boton" id="btnModificar"
															onclick="jsModificar()">Modificar</a> &nbsp;&nbsp;
														<a href="#" type="button" class="boton" id="btnStatus"
															onclick="jsStatus()">Activar | Cancelar</a> &nbsp;&nbsp;
														<a href="#" type="button" class="boton" id="btnLimpiar"
															onclick="jsLimpiar()">Limpiar</a>
													</td>
													<td valign="top"></td>
												</tr>
											</table>
										</td>
									</tr>
									<tr height="20"/>
									<tr>
										<td colspan="8" align="left" >
											<display:table name="listaValor" id="row" pagesize="5" 
												class="EstiloFM" 
												requestURI="MenuAvales.do" >
												<display:column title="Nombre"  
													class="aval_column_nombre" >
													<a  style="color:#333333;"  href="javaScript:javaScript:enviarAval(${row.id.idPersona},'${row.id.tipoPersona}','${row.id.statusActivo}');">
														${row.id.nombre}
													</a>
													</display:column>
												<display:column title="Tipo de Aval"
													class="aval_column_tipo">
													<a  style="color:#333333;"  href="javaScript:javaScript:enviarAval(${row.id.idPersona},'${row.id.tipoPersona}','${row.id.statusActivo}');">
														${row.id.tipo}
													</a>
													</display:column>
												<display:column title="Activo" headerClass="hd1"
													class="aval_column_estatus">
													<a  style="color:#333333;"  href="javaScript:javaScript:enviarAval(${row.id.idPersona},'${row.id.tipoPersona}','${row.id.statusActivo}');">
														${row.id.statusActivo}
													</a>
													</display:column>
											</display:table>
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		<html:hidden property="idProsOper" />
		<html:hidden property="idPersona" />
		<html:hidden property="tipoPersona" />
		<html:hidden property="idPersonaAval" />
		<html:hidden property="op" />
		<html:hidden property="activo" />
	</html:form>
	</div>
</body>
</html:html>
