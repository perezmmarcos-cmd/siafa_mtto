<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ page contentType="text/html; charset=iso-8859-1"%>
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
	
	function jsAgregar(){    
	    frmMenuAccionistas.op.value = "Alta";
	 mostrarMascara();
	    frmMenuAccionistas.submit();  
	}
	
	function jsModificar(){
	  if (frmMenuAccionistas.idPersonaAccionista.value != ''){	
	    frmMenuAccionistas.op.value = "Modificar";
	   mostrarMascara();
	    frmMenuAccionistas.submit();
	  }
	  else{
	    alert('Seleccionar registro');
	  }
	}
	
	function jsEliminar(){
		if (frmMenuAccionistas.idPersonaAccionista.value != ''){
			frmMenuAccionistas.op.value="Eliminar";
			frmMenuAccionistas.txtRFC.value;
			 mostrarMascara();
			frmMenuAccionistas.submit();
		} else {
			alert('Seleccionar registro');
		}
	}
	
	function jsLimpiar(){
	  frmMenuAccionistas.op.value = "Limpiar";
	  mostrarMascara();
	  frmMenuAccionistas.submit();
	}
	
	function enviarAccionista(idPersonaAccionista, nombre, paterno, materno, rfc) {
		frmMenuAccionistas.op.value = "Consultar";
		frmMenuAccionistas.idPersonaAccionista.value = idPersonaAccionista;
		frmMenuAccionistas.txtNombre.value = nombre;
		frmMenuAccionistas.txtPaterno.value = paterno;
		frmMenuAccionistas.txtMaterno.value = materno;
		frmMenuAccionistas.txtRFC.value = rfc;
		frmMenuAccionistas.idPersonaPuente.value = idPersonaAccionista;
		 mostrarMascara();
		frmMenuAccionistas.submit();
	}

	window.name="menuAccionistas";
	
	function jsRegimen(idAccionista) {
			var url = "<%=request.getContextPath()%>/RegimenMoralesAction.do?";
	        url += "idProsOper=" + document.getElementById("idProsOper").value+"&idPersona="+ idAccionista;
			window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO,width=450,height=300");
	}
	
	function jsPrueba(){
		
		alert("llenar formulario.. ");
		
	}
	
	
	</script>

<STYLE type="text/css">
  A:link {COLOR: red; TEXT-DECORATION: none}
  A:visited {COLOR: red; TEXT-DECORATION: none}
  A:active {TEXT-DECORATION: none}
  A:hover {COLOR: blue; TEXT-DECORATION: underline}
.Estilo3 {color: #FF0000}
</STYLE>

</head>
<body leftmargin="0" marginwidth="" class="GridItem" onload="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
	<html:form method="POST" action="/MenuAccionistas">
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
					<%@include file="/apertura/menu.jsp"%>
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
									<tr height="8" />
									<tr height="30">
										<td width="10%" class="datos"><span class="etiquetaprinc">R.F.C.</span></td>
										<td width="20%"><html:text property="txtRFC" maxlength="15" readonly="true" styleClass="input-upper"/></td>
										<td width="5%"> 
											&nbsp;
										</td>
										<td width="12%" class="datos">Nombre (s)</td>
										<td width="55%"><html:text property="txtNombre" size="45" maxlength="45" readonly="true" styleClass="input-upper"/></td>
									</tr>
									<tr valign="top">
										<td valign="top" class="datos">Paterno</td>
										<td><html:text property="txtPaterno" maxlength="15" readonly="true" styleClass="input-upper"/></td>
										<td>&nbsp;</td>
										<td align="left" valign="top" class="datos">Materno</td>
										<td><html:text property="txtMaterno" maxlength="15" readonly="true" styleClass="input-upper"/></td>
										<td>&nbsp;</td>
									</tr>
									<tr height="15" />
									

										<td colspan="11" align="center">
											<table width="99%">
												<tr>
													<td align="left">
														<a href="#" type="button" class="boton" id="btnAgregar"
															onclick="jsAgregar()">Nuevo</a> &nbsp;&nbsp;
														<a href="#" type="button" class="boton" id="btnModificar"
															onclick="jsModificar()">Modificar</a> &nbsp;&nbsp;
														<a href="#" type="button" class="boton" id="btnStatus"
															onclick="jsEliminar()">Eliminar</a> &nbsp;&nbsp;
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
											<display:table name="accionistasList" id="row" pagesize="10" 
												class="EstiloFM"
												requestURI="MenuAccionistas.do" >
												<display:column title="Nombre"  
													class="aval_column_nombre" >
													<a href="javaScript:enviarAccionista(${row.idAccionista}, '${row.nombre}','${row.paterno}','${row.materno}','${row.rfc}');">
														${row.nombre} ${row.paterno} ${row.materno}
													</a>
													</display:column>
												<display:column title="RFC"
													class="aval_column_tipo">
													<a href="javaScript:enviarAccionista(${row.idAccionista}, '${row.nombre}','${row.paterno}','${row.materno}','${row.rfc}');">
														${row.rfc}
													</a>
												</display:column>
												<display:column title="Participación" headerClass="hd1"
													class="aval_column_estatus">
													<a  href="javaScript:enviarAccionista(${row.idAccionista}, '${row.nombre}','${row.paterno}','${row.materno}','${row.rfc}');">
														${row.participacion}
													</a>
												</display:column>
												<display:column title="Regimen" headerClass="hd1"
													class="aval_column_estatus">
													<a   href="javaScript:jsRegimen(${row.idAccionista});">
														${row.regimen}..
													</a>
												</display:column>													
												<display:column title="Regimen" headerClass="hd1"
													class="idAccionista">
													<a href="javaScript:jsRegimen(${row.idAccionista});">
														${row.idAccionista}..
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
		<html:hidden property="idProsOper" styleId="idProsOper" />
		<html:hidden property="idPersona" styleId="idPersona"/>
		<html:hidden property="tipoPersona" />
		<html:hidden property="idPersonaAccionista" styleId="idPersonaAccionista"/>
		<html:hidden property="op" styleId="op"/>
	</html:form>
</body>
</html:html>
