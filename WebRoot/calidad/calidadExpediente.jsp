<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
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
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
	<script type="text/javascript">
	
		function jsVerificarF5(){
		var tecla=window.event.keyCode;
			if (tecla==116) {
				event.keyCode=0;
				event.returnValue=false;
			}
		}
		

	
		function jsActualizaControl(){
				document.getElementById("idProsOper");
				document.getElementById("op").value="actualizaControl";
				document.forms[0].submit();
		}
	
	
		function jsSubmit(op) {  
			
		  frmCalidadExpediennte.op.value = op;
		  var cboTipoDoc	= frmCalidadExpediennte.cboTipoDocumento.value;
		  var fileArchivo	= frmCalidadExpediennte.fileArchivo.value;  
		  var ok = true;
		  var msg = "ATENCIÓN verifique los siguentes datos: \n";
		  var Archivo 		= fileArchivo.substring(fileArchivo.lastIndexOf("\\")+1);
		  var patron = new RegExp("^([a-zA-Z0-9 _-]+)\.([a-zA-Z0-9]+)$","g");
		  
		  if(op != null)
		  {
		
		  	if (cboTipoDoc == "") 
		  	{ 
		  		msg += "\n\tSeleccione un Tipo de Documento";
		  		ok = false; 
		  	}
		  	if (fileArchivo == "") 
		  	{ 
		  		msg += "\n\tSeleccione un Documento";
		  		ok = false; 
		  	}	
		  	if(!patron.test(Archivo))
		  	{
		  		msg += "\n\tEl Nombre del Documento contiene caracteres invalidos";
		  		ok = false;
		  	}
		  	if (ok) {
		  		mostrarMascara();
		  		document.frmCalidadExpediennte.submit();
		  	} else {
		  		alert(msg);
		  	}
		  }  
		  return ok;
		}
		
		function descargar(idDoc, nombreArchivo, contrato) {
	    		var idProsOper = document.getElementById("idProsOper");
	    		document.location.href = "<%=request.getContextPath()%>/CalidadExpediennteAction.do?op=generarArchivo&subOp=consulta&idDoc="+idDoc+"&nombreArchivo="+nombreArchivo+"&numeroContrato="+contrato+"&idProsOper="+idProsOper.value;	    		
		}
		
		function jsExpedienteValido(){
			document.getElementById("idProsOper");
			document.getElementById("op").value="validarExpediente";
			document.forms[0].submit();
		}
		
		function jsEnviarMesaControl(){
			document.getElementById("idProsOper");
			document.getElementById("op").value="cambioEstatus";
			mostrarMascara();
			document.forms[0].submit();
		}
		
		function jsImportar(){
			document.getElementById("idProsOper");
			document.getElementById("op").value="generarArchivo";
			document.getElementById("subOp").value="descarga";
			jsSubmit('generarArchivo');
			
		}
		
		function jsOcultarSubidaArchivos(){
			var elemUp = document.getElementById('hideSubida');
			cobranza.getPerfilUpExpediente(<bean:write name="frmCalidadExpediennte" property="idProsOper"/>,function(result){
			    cobranza.getobtenerIdPerfil(<bean:write name="frmCalidadExpediennte" property="idProsOper"/>,function(result2){
			    		if(result == true){
			    				elemUp.style.display="block";
			    		}else if(result2 == true){	
			    				elemUp.style.display="block";
			    		}
			   	});    
			});	
		}
		
		function jsSegurosInfo(){
			
			var comboTipoDocumento =  frmCalidadExpediennte.cboTipoDocumento.value; 
			 cobranza.getobtenerIdPerfil(<bean:write name="frmCalidadExpediennte" property="idProsOper"/>,function(result2){
				if(result2 == true){
					if(comboTipoDocumento == 2){
						window.open("<%=request.getContextPath()%>/ConsultaActualizaPolizaAutoAction.do?op=init&idProsOper="+frmCalidadExpediennte.idProsOper.value,"", "width=700,height=250,scrollbars=YES,modal=yes");
		 			}		 
				}
				
			 }); 
		}
		
		
	</script>
	<html:base/>

</head>
<body onLoad="iniciaMascara();jsOcultarSubidaArchivos();" onKeyDown="javascript:jsVerificarF5()">
	<html:form action="/CalidadExpediennteAction" method="POST" enctype="multipart/form-data">
	<botonTag:maskDiv />
	<div id="divBody">
	
	
		<table>
		<tr>
			<td>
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
					<td class="TitPrinc"><bean:message
							key="tablaDoc.tituloprincipal" /></td>
				</tr>
			</table>

			<br>
			<%=request.getAttribute("MSG")%>
			<br>
		   <table width="100%" height="10%" border="0" cellspacing="0"
				cellpadding="0">
				<tr>
					<td class="SubTit">Almacenamiento de Documentos</td>
				</tr>
			</table>
			<table>
				<tr>
				
				
				<td>
				
				
							<table>
				<tr>
					<td width="50" class="datos">Solicitud</td>
					<td width="100" class="datosDinamicos3"><%=request.getAttribute("CONTRATO")%></td>
					<td width="50" class="datos">Nombre</td>
					<td width="300" class="datosDinamicos3"><%=request.getAttribute("NOMBRE")%></td>
					<td width="30" class="datos">Contrato</td>
					<td width="30" class="datosDinamicos3"><nested:write name="frmCalidadExpediennte" property="numeroContrato" /></td>
				</tr>
			</table>
			<table border="1" width="303">
				<display:table id="identificador"
					name="frmCalidadExpediennte.listFormateado" class="EstiloFM"
					style="Width: 50%;" requestURI="/CalidadExpediennteAction.do">
					<display:column title="Categoria" headerClass="hd11"
						style="text-align: center; Width:10%">
						<nested:write name="identificador" property="nombreCategoria" />
					</display:column>

					<display:column title="Documento" headerClass="hd11"
						style="text-align: center; Width:10%">
						<a
							href="javaScript:descargar('${identificador.id}','${identificador.nombredocumento}','${identificador.contrato}')">
							<nested:write name="identificador" property="nombredocumento" />
						</a>
					</display:column>

				</display:table>
			</table>
				
				</td>
				
				
					<td width="50%">

							<table>
								<tr>
									<td align="left" colspan="2">
										<b>Ingrese información para importar documento:</b>
									</td>
									<td align="left" colspan="2" class="LabelRed">
										<b><nested:write name="frmCalidadExpediennte" property="mensajeGuardadoArchivo" /></b>
									</td>
								</tr>

								<tr height="12">
									<td class="datos" align="right">Tipo de Documento:</td>
									<td>
										<html:select property="cboTipoDocumento"
											styleId="cboTipoDocumento" styleClass="input-upper"
											onchange="jsSegurosInfo();">
											<html:optionsCollection property="listTipoDocumento" label="descripcion" value="idCatExpedientes" />
										</html:select></td>
								</tr>
								<tr>
									<td class="datos" align="right">Archivo:</td>
									<td align="left"><html:file property="fileArchivo" /></td>
								</tr>
								<tr>
									<td align="center" colspan="2">
										<botonTag:boton
											action="Importar" id="btnImportar"
											call="JavaScript:jsImportar();" page="pgDocumentum"
											key="btnImportarDocumentos" name="frmCalidadExpediennte" />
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
			<html:hidden property="idDoc" styleId="idDoc" />
			<html:hidden property="nombreArchivo" styleId="nombreArchivo" />
			<html:hidden property="op" styleId="op" />
			<html:hidden property="subOp" styleId="subOp" />


	</div>
	</html:form>
</body>
