<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
<title><bean:message key="general.titulo" /></title>	
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/procesosActivos.js'></script>
	
<script type="text/javascript">
	
function jsVerificarF5(){
var tecla=window.event.keyCode;
	if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
	}
}
		
		
function jsRegresar() {
	window.close();
}

function consultar(idPuc, idDoc, idUsuario, nombredocumento) {
	document.getElementById("idPucParametro").value=idPuc;
	document.getElementById("idDocParametro").value=idDoc;
	document.getElementById("idUsuarioParametro").value=idUsuario;
	document.getElementById("nombredocumentoParametro").value=nombredocumento
	document.getElementById("idProsOper");
	document.getElementById("op").value="consultar";
	document.forms[0].submit();
}
		
		
		
		
	</script>
	<html:base/>

</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv />
	<div id="divBody">

		<html:form action="/ConsultaExpedientesPucBucAction.do" method="POST" enctype="multipart/form-data">
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="Estilo3" align="left"><logic:messagesPresent>
							<html:messages id="error">
								<bean:write name="error" filter="false" />
							</html:messages>
						</logic:messagesPresent></td>
				</tr>
				<tr>
					<td class="mensaje" align="left"><logic:messagesPresent
							message="true">
							<html:messages id="message" message="true">
								<bean:write name="message" filter="false" />
							</html:messages>
						</logic:messagesPresent></td>
				</tr>
				<tr>
					<td class="LabelRed">
				<nested:write name="frmConsultaExpedientePucBuc" property="mensajeExitoProceso" />	
					</td>
				</tr>
				<tr>
					<td class="TitPrinc"> Archivos Puc Buc </td>
				</tr>
			</table>
			<table>
				<tr>
					<td width="50" class="datos">Solicitud</td>
					<td width="100" class="datosDinamicos3"><nested:write name="frmConsultaExpedientePucBuc" property="idProsOper" /></td>
					<td width="50" class="datos">Nombre</td>
					<td width="300" class="datosDinamicos3"><nested:write name="frmConsultaExpedientePucBuc" property="nombreCliente" /></td>
					<td width="30" class="datos">Contrato</td>
					<td width="30" class="datosDinamicos3"><nested:write name="frmConsultaExpedientePucBuc" property="numeroContrato" /></td>
				</tr>
			</table>

			
			<table border="1" width="303">
				<display:table id="identificador"
					name="frmConsultaExpedientePucBuc.listaFormateadaPucBuc" class="EstiloFM"
					style="Width: 50%;" requestURI="/ConsultaExpedientesPucBucAction.do">
					
					<display:column title="Categoria" headerClass="hd11"
						style="text-align: center; Width:10%">
						<nested:write name="identificador" property="nombreCategoria" />
					</display:column>

					<display:column title="Documento" headerClass="hd11"
						style="text-align: center; Width:10%">
						<a
							href="javaScript:consultar('${identificador.idPuc}','${identificador.idDoc}','${identificador.idUsuario}','${identificador.nombredocumento}')">
							<nested:write name="identificador" property="nombredocumento" />
						</a>
					</display:column>

				</display:table>
			</table>
			
			
			
			<br />
			<br />
			
			<table border="0" width="303">
				<tr>
				<td>
						<html:link styleId="btnRegresar" styleClass="boton" href="JavaScript:jsRegresar();" >Cerrar</html:link>	
				</td>
				</tr>
			</table>
			
					
			<html:hidden property="idProsOper" styleId="idProsOper" />
			<html:hidden property="op" styleId="op" />
			<html:hidden property="idPucParametro" styleId="idPucParametro" />
			<html:hidden property="idDocParametro" styleId="idDocParametro" />
			<html:hidden property="idUsuarioParametro" styleId="idUsuarioParametro" />
			<html:hidden property="nombredocumentoParametro" styleId="nombredocumentoParametro" />
			
	</html:form>
	</div>
</body>
</html:html>