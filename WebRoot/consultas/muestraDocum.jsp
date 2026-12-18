<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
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
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/credito.js'></script>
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
		
		function jsEliminaDocumento(idDoc,solicitud,nombre, categoria,fechaCreacion){
			cobranza.getPerfilValidoElimina(idDoc,solicitud,function(result){
				if(result == true ){
					if (!confirm('Confirme la Eliminación de este Documento')){
						return;						   				
					}else{
						mostrarMascara();
						document.location.href = "<%=request.getContextPath()%>/consultas/ConsultaDocum.do?idProsOper=<bean:write name='frmConsultaDocumForm' property='idProsOper'/>&op=eliminar&idDoc="+idDoc+"&nombre="+nombre+"&categoria="+categoria+"&fechaCreacion="+fechaCreacion;
					}
								
				}else{
					alert('Perfil no autorizado para eliminar documentos');
				}
			});
		}
	
		function jsActualizaControl(){
				document.getElementById("idProsOper");
				document.getElementById("op").value="actualizaControl";
				document.forms[0].submit();
		}
	
	
		function jsSubmit(op) {  
			
		  frmConsultaDocumForm.op.value = op;
		  var cboTipoDoc	= frmConsultaDocumForm.cboTipoDocumento.value;
		  var fileArchivo	= frmConsultaDocumForm.fileArchivo.value;  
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
		  		document.frmConsultaDocumForm.submit();
		  	} else {
		  		alert(msg);
		  	}
		  }  
		  return ok;
		}
		
		function jsRegresar() {
		
		cobranza.getGuardarControlExpediente(<bean:write name="frmConsultaDocumForm" property="idProsOper"/>,function(result){
		if(result == "EXPEDIENTE_NO_CONTROLADO"){
			alert("El expediente se encuentra abierto y puede ser modificado. Pulse el botón CONTROL EXPEDIENTE para evitar modificaciones incorrectas  ");
		}
		});			
			
			
			
			var dato = document.getElementById("muestraBotonRegresar").value;
			if(dato == 'true' ){
					document.location.href ='<%=request.getContextPath()%>/consultas/ConsultaD.do?idProsOper=<bean:write name="frmConsultaDocumForm" property="idProsOper"/>';
			}else if(dato == 'false'){
				window.close();
			}
		}
		
		function consultar(idDoc, nombreArchivo, contrato) {
			var idUsuario = document.getElementById("idUsuario").value;
			procesosActivos.validarDescargaArchivos(idUsuario,
		    		function(data){
		    			if (data){    				
		    				alert('Espere un momento, la solicitud de descarga anterior continua en proceso...');    			
				    	} else {
				    		var idProsOper = document.getElementById("idProsOper");
				    		document.location.href = "<%=request.getContextPath()%>/consultas/ConsultaDocum.do?op=consulta&idDoc="+idDoc+"&nombreArchivo="+nombreArchivo+"&numeroContrato="+contrato+"&idProsOper="+idProsOper.value;	    		
				    	}
				    }
			);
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
		
		function jsDocumentosPuc(){
		  window.open("<%=request.getContextPath()%>/ConsultaExpedientesPucBucAction.do?idProsOper="+<bean:write name="frmConsultaDocumForm" property="idProsOper"/>,"", "width=600,height=600,scrollbars=YES,modal=yes");
		}
		
		function jsImportar(){
			document.getElementById("idProsOper");
			document.getElementById("op").value="Importar";
			jsSubmit('Importar');
			
		}
		
		function jsOcultarSubidaArchivos(){
			var elemUp = document.getElementById('hideSubida');
			cobranza.getPerfilUpExpediente(<bean:write name="frmConsultaDocumForm" property="idProsOper"/>,function(result){
			    cobranza.getobtenerIdPerfil(<bean:write name="frmConsultaDocumForm" property="idProsOper"/>,function(result2){
			    		if(result == true){
			    				elemUp.style.display="block";
			    		}else if(result2 == true){	
			    				elemUp.style.display="block";
			    		}
			   	});    
			});	
		}
		
		function jsSegurosInfo(){
			
			var comboTipoDocumento =  frmConsultaDocumForm.cboTipoDocumento.value; 
			 cobranza.getobtenerIdPerfil(<bean:write name="frmConsultaDocumForm" property="idProsOper"/>,function(result2){
				if(result2 == true){
					if(comboTipoDocumento == 2){
						window.open("<%=request.getContextPath()%>/ConsultaActualizaPolizaAutoAction.do?op=init&idProsOper="+frmConsultaDocumForm.idProsOper.value,"", "width=700,height=250,scrollbars=YES,modal=yes");
		 			}		 
				}
				
			 }); 
		}
		
		
		function jsRevisaDocumento(idDoc,solicitud,nombre, categoria){
			cobranza.getPerfilValidoRevisado(solicitud,function(result){
				if(result == true ){
					if (!confirm('Confirme la Revision de este Documento')){
						return;						   				
					}else{
						mostrarMascara();
						document.location.href = "<%=request.getContextPath()%>/consultas/ConsultaDocum.do?idProsOper=<bean:write name='frmConsultaDocumForm' property='idProsOper'/>&op=revisar&idDoc="+idDoc+"&nombre="+nombre+"&categoria="+categoria;
					}
								
				}else{
					alert('Perfil no autorizado para Revizar documentos');
				}
			});

		}
		
		function jsZipDescarga(){
			document.location.href = "<%=request.getContextPath()%>/consultas/ConsultaDocum.do?idProsOper=<bean:write name='frmConsultaDocumForm' property='idProsOper'/>&op=zipear";
		}
		
		function jsZipDescargaMasivo(){
			var cadena = document.getElementById('idSolicitudes').value;
			document.location.href = "<%=request.getContextPath()%>/consultas/ConsultaDocum.do?idProsOper=<bean:write name='frmConsultaDocumForm' property='idProsOper'/>&op=zipearMasivo&idSolicitudes=" + cadena;
		}
		
	</script>
	<html:base/>

</head>
<body onLoad="iniciaMascara();jsOcultarSubidaArchivos();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv />
	<div id="divBody">

		<html:form action="/consultas/ConsultaDocum.do" method="POST" enctype="multipart/form-data">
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
			<table>
				<tr>
					<td width="50" class="datos">Solicitud</td>
					<td width="100" class="datosDinamicos3"><%=request.getAttribute("CONTRATO")%></td>
					<td width="50" class="datos">Nombre</td>
					<td width="300" class="datosDinamicos3"><%=request.getAttribute("NOMBRE")%></td>
					<td width="30" class="datos">Contrato</td>
					<td width="30" class="datosDinamicos3"><nested:write name="frmConsultaDocumForm" property="numeroContrato" /></td>
				</tr>
			</table>

			<table width="50%" height="10%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="LabelRed"> 
						<nested:write name="frmConsultaDocumForm" property="mensajeServidorExpedientes" />
					</td>
				</tr>
			</table>

			<table width="50%" height="10%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="SubTit"> 
						<nested:write name="frmConsultaDocumForm" property="mensajeBloqueoExpediente" />
					</td>
				</tr>
			</table>
			
			<table border="1" width="303">
				<display:table id="identificador" name="frmConsultaDocumForm.listFormateado" class="EstiloFM" style="Width: 50%;" requestURI="/consultas/ConsultaDocum.do">
					
					<display:column title="Categoria" headerClass="hd11"
						style="text-align: center; Width:10%">
						<nested:write name="identificador" property="nombreCategoria" />
					</display:column>

					<display:column title="Documento" headerClass="hd11"
						style="text-align: center; Width:10%">
						<a
							href="javaScript:consultar('${identificador.id}','${identificador.nombredocumento}','${identificador.contrato}')">
							<nested:write name="identificador" property="nombredocumento" />
						</a>
					</display:column>

					<display:column title="Eliminar" headerClass="hd11"
						style="text-align: center; Width:10%">
						<a
							href="javaScript:jsEliminaDocumento('${identificador.id}','${identificador.contrato}','${identificador.nombredocumento}','${identificador.nombreCategoria}','${identificador.fechaCreacion}')">
							<img
							src="<%=request.getContextPath()%>/media/images/eliminar.png"
							width="18" height="17" border="0">
						</a>
					</display:column>
					
					
					<display:column title="Revisado" headerClass="hd11" style="text-align: center; Width:10%">
						
						<c:if test="${identificador.revisado == 'S' }" >
						<a
							href="javaScript:jsRevisaDocumento('${identificador.id}','${identificador.contrato}','${identificador.nombredocumento}','${identificador.nombreCategoria}')">
							<img
							src="<%=request.getContextPath()%>/media/images/asignar.png"
							width="18" height="17" border="0">
						</a>
						</c:if>
						<c:if test="${identificador.revisado == 'N' }" >
						<a
							href="javaScript:jsRevisaDocumento('${identificador.id}','${identificador.contrato}','${identificador.nombredocumento}','${identificador.nombreCategoria}')">
							<img
							src="<%=request.getContextPath()%>/media/images/eliminar.png"
							width="18" height="17" border="0">
						</a>
						</c:if>
						<c:if test="${identificador.revisado == null }" >
						<a
							href="javaScript:jsRevisaDocumento('${identificador.id}','${identificador.contrato}','${identificador.nombredocumento}','${identificador.nombreCategoria}')">
							<img
							src="<%=request.getContextPath()%>/media/images/eliminar.png"
							width="18" height="17" border="0">
						</a>
						</c:if>
						
					</display:column>
					
					<logic:equal name="frmConsultaDocumForm" property="mostrarMecanismoDocumentos"	value="false">
					<display:column title="Zip" headerClass="hd11" style="text-align: center; Width:10%">
						<a href="javaScript:jsZipDescarga()">
							<img src="<%=request.getContextPath()%>/media/images/query.png" width="18" height="17" border="0">
						</a>
					</display:column>
					</logic:equal>
					
					<logic:equal name="frmConsultaDocumForm" property="mostrarMecanismoDocumentos"	value="false">
					<logic:equal name="frmConsultaDocumForm" property="mostrarMasivoZip"	value="true">
					<display:column title="Zip Masivo" headerClass="hd11" style="text-align: center; Width:10%">
						<a href="javaScript:jsZipDescargaMasivo()">
							<img src="<%=request.getContextPath()%>/media/images/query.png" width="18" height="17" border="0">
						</a>
					</display:column>
					</logic:equal>
					</logic:equal>
				</display:table>
			</table>
			
			<table>
				<tr>
					<td align="left"><font color="red"><b><bean:write name="frmConsultaDocumForm" property="mensajePuc"></bean:write></b></font>
					</td>
				</tr>
			</table>
			
			
			<logic:equal name="frmConsultaDocumForm" property="controlProspectoPuc" value="EXISTE_ID_PUCBUC">
			<table>
				<tr>
					<td align="left" colspan="2"><b></b></td>
					<td>
						<botonTag:boton action="Documentos Puc Buc"
							id="btnProspectoPucBucId" call="JavaScript:jsDocumentosPuc();"
							page="pgDocumentum" key="btnProspectoPucBuc"
							name="frmConsultaDocumForm" />
					</td>
				</tr>
			</table>
			</logic:equal>
			
			<table>
				<tr>
					<td>
						<BR/>
					</td>

				</tr>
			</table>
			
		    <table border="1" bordercolor="#fc0000">
				<tr align="center">
				<td>
				<logic:equal name="frmConsultaDocumForm" property="mostrarAgencia" value="true">
					<table width="100%" height="10%">
						<tr>
									<td class="LabelYellowGrande">
										<b>Antes de mandar FORMATO A PAGO revisa los datos de la AGENCIA</b>
									</td>
						</tr>
					</table>
				</logic:equal>
				</td>
				</tr>
				<tr align="left">
				<td>
					<logic:equal name="frmConsultaDocumForm" property="mostrarAgencia" value="true">
						<table width="100%" height="10%">
							<tr>
										<td class="LabelYellowGrande">
											<b><nested:write name="frmConsultaDocumForm" property="cuentaCompletaAuto"  /></b>
										</td>
							</tr>
						</table>
					</logic:equal>
					</td>
				</tr>
				<tr>
				<td align="left">
					<logic:equal name="frmConsultaDocumForm" property="mostrarAgencia" value="true">
						<table width="100%" height="10%">
							<tr>
										<td class="LabelAzul">
											<b>- En caso de necesitarlo se edita la agencia en detalle de la operacion</b>
										</td>
							</tr>
						</table>
					</logic:equal>
					</td>
				</tr>
				
			</table>
			
			<table>
				<tr>
					<td>
						<BR/>
					</td>

				</tr>
			</table>
		
			<logic:equal name="frmConsultaDocumForm" property="controlValidaExpedientes" value="EXPEDIENTE_COMPLETO">
				<logic:equal name="frmConsultaDocumForm" property="enFormalizacion" value="false">
					<table>
						<tr>
							<td align="left" colspan="2"><b>Enviar formato de pago a Formalización:</b></td>
							<td>
								<botonTag:boton action="Enviar Formato de Pago"
									id="btnFtoPago" call="JavaScript:jsEnviarMesaControl();"
									page="pgDocumentum" key="btnFtoPagoDocumentos"
									name="frmConsultaDocumForm" />
							</td>
							<td align="left"><font color="red"><b><bean:write
											name="frmConsultaDocumForm" property="mensajeValidacionPld"></bean:write></b></font>
							</td>
						</tr>
					</table>
				</logic:equal>
			</logic:equal>
			<table>
				<tr>
					<td align="left">
						<logic:equal name="frmConsultaDocumForm" property="enFormalizacion" value="true">
							 <font color="red"><b>La solicitud ha sido enviada a Formalización</b></font>
						</logic:equal>
					</td>
				</tr>
			</table>

			<table>
				<tr>
					<td class="LabelRed">
						<bean:write name="frmConsultaDocumForm" property="mensajeEstudioSocioeconomico"></bean:write>
					</td>
				</tr>
			</table>
			
			<br>
			<%=request.getAttribute("MSG")%>
			<br>
			
			<logic:equal name="frmConsultaDocumForm" property="mostrarMecanismoDocumentos"	value="false">
			<logic:equal name="frmConsultaDocumForm" property="mostrarMasivoZip"	value="true">
			<table width="100%" height="10%" border="0" cellspacing="0"
				cellpadding="0">
       				<tr>
				      <td class="datos" align="left">
				      	 &nbsp; &nbsp; Solicitudes: &nbsp; &nbsp;
				      </td>
				      <td class="datos" align="left" valign="top">
				      	<i><font color="brown">* Ingresar los folios de las operaciones delimitados por coma(,)</font></i>
						<html:textarea  name="frmConsultaDocumForm" property="idSolicitudes" cols="60" rows="8"></html:textarea>		      
				      </td>
				    </tr>
			</table>
			</logic:equal>
			</logic:equal>
			
			<logic:equal name="frmConsultaDocumForm" property="mostrarMecanismoDocumentos"	value="true">
			<table width="100%" height="10%" border="0" cellspacing="0"
				cellpadding="0">
				<tr>
					<td class="SubTit">Almacenamiento de Documentos</td>
				</tr>
			</table>
			</logic:equal>
			
			<table>
				<tr>
					<td width="50%">

						<div id="hideSubida" style="display:none;">
							<table>
								<tr>
									<td align="left" colspan="2">
										<b>Ingrese información para importar documento:</b>
									</td>
									<td align="left" colspan="2" class="LabelRed">
										<b><nested:write name="frmConsultaDocumForm" property="mensajeGuardadoArchivo" /></b>
									</td>
								</tr>
								<tr>
									<td align="left" colspan="2"><font color="red"><bean:write
												name="frmConsultaDocumForm" property="message" /></font> 
										<font color="green">
											<bean:write name="frmConsultaDocumForm" property="okMessage" />
										</font>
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
											key="btnImportarDocumentos" name="frmConsultaDocumForm" />
									</td>
								</tr>
							</table>
						</div>
						<logic:equal name="frmConsultaDocumForm" property="mostrarMecanismoDocumentos"	value="true">
						<table>
							<tr>
								<td>
									<botonTag:boton action="Controlar Expediente"
										id="ControlDoc" call="JavaScript:jsActualizaControl();"
										page="pgDocumentum" key="btnEliminarDocumentos"
										name="frmConsultaDocumForm" />
								</td>
							</tr>
						</table>
					    </logic:equal>
					</td>
				</tr>
				<tr>
				<td>
					<table width="100%" height="10%" border="0" cellspacing="0" cellpadding="0">
						<tr>
							<td>
								<logic:equal name="frmConsultaDocumForm" property="controlValidaExpedientes" value="EXPEDIENTE_COMPLETO">
									<table width="100%" height="10%" border="0" cellspacing="0" cellpadding="0">
										<tr>
											<td class="SubTit">Validar Documentos</td>
										</tr>
									</table>
									<table>
										<tr>
											<td align="left" colspan="2">
												<b>Permitir Aprobación de Credito:</b>
											</td>
											<td>
												<botonTag:boton action="Activar Revisión"
													id="activarRevisionDoc"
													call="JavaScript:jsExpedienteValido();" page="pgDocumentum"
													key="btnSeccionAlmacenamientoDocum"
													name="frmConsultaDocumForm" />
											</td>
											<td width="100" class="datosDinamicos3">
												<nested:write name="frmConsultaDocumForm" property="mensajeExpedienteValido" />
											</td>
										</tr>
									</table>
								</logic:equal>
							</td>
						</tr>
					</table>
					</td>
				</tr>
				
				<tr>
				<td>
					<logic:equal name="frmConsultaDocumForm" property="mostrarMecanismoDocumentos"	value="true">
					<table width="100%" height="10%" border="0" cellspacing="0" cellpadding="0">
						<tr>
									<td class="LabelAzul">
										<b>Lista de documentos obligatorios:</b>
									</td>
						</tr>
						<tr>
									<td class="LabelAzul">
										<b>----Titular:</b>
									</td>
						</tr>
						<tr>
									<td class="LabelAzul">
										<b>1.-contrato_facturas 2.-seguros 3.-identificacion_titular 4.-comprobate_domi_titular  5.-ingresos 6.-solicitud 7.-buro</b>
									</td>
						</tr>
						<tr>
									<td class="LabelAzul">
										<b>---Complemento Aval:</b>
									</td>
						</tr>
						<tr>
									<td class="LabelAzul">
										<b>8.-identificacion_aval 9.-comprobante_domi_aval</b>
									</td>
						</tr>
					</table>
					</logic:equal>
					</td>
				</tr>


			</table>
			<html:link styleId="btnRegresar" styleClass="boton" href="JavaScript:jsRegresar();" >Regresar</html:link>
			
			<br />
			<br />
			
			<html:hidden property="idProsOper" styleId="idProsOper" />
			<html:hidden property="idDoc" styleId="idDoc" />
			<html:hidden property="nombreArchivo" styleId="nombreArchivo" />
			<html:hidden property="categoria" styleId="categoria" />
			<html:hidden property="nombre" styleId="nombre" />
			<html:hidden property="idUsuario" styleId="idUsuario" />
			<html:hidden property="op" styleId="op" />
			<html:hidden property="muestraBotonRegresar" styleId="muestraBotonRegresar" />
			<html:hidden property="idSolicitudes" styleId="idSolicitudes" />
	</html:form>
	</div>
</body>
</html:html>