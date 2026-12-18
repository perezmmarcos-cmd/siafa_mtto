<%@ taglib uri="/WEB-INF/struts-html.tld"  prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld"  prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld"  prefix="nested" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html>
	<head>
		<title>:: FINANMADRID :: Consultas</title>
		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
		<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1" />
		<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/fm-1.0.0.js">
</script>

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<script type="text/javascript">

function jsVerificarF5(){	
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
		
function jsDoPrint() {

	var cboTipoPersona = document.getElementById("cliente.tipoPersona").value;
	var idProsOper = document.getElementById("solicitud.idProsOper").value;

	if (cboTipoPersona == 1) {
		
		cobranza.getConsultarTipoSolicitud(idProsOper,function(result){
			if(result == 3){
				window.open( "<%=request.getContextPath()%>/SolOperaFisicaPDF.do?op=init&idProsOper="+ idProsOper, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
			}else if(result == 2){
				window.open( "<%=request.getContextPath()%>/SolOperaFisicaPDF.do?op=init&idProsOper="+ idProsOper, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
				window.open( "<%=request.getContextPath()%>/FormatoUnicoPepPDF.do?op=init&idProsOper="+ idProsOper, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
			}else if(result == 1){
				    window.open( "<%=request.getContextPath()%>/SolOperaFisicaPDF.do?op=init&idProsOper="+ idProsOper, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
					window.open( "<%=request.getContextPath()%>/ProveedorRecursosPDF.do?op=init&idProsOper="+ idProsOper, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
			}else if(result == 0){
				    window.open( "<%=request.getContextPath()%>/SolOperaFisicaPDF.do?op=init&idProsOper="+ idProsOper, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
					window.open( "<%=request.getContextPath()%>/ProveedorRecursosPDF.do?op=init&idProsOper="+ idProsOper, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
					window.open( "<%=request.getContextPath()%>/FormatoUnicoPepPDF.do?op=init&idProsOper="+ idProsOper, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
			}	
			
		});
		
		
	
		
		
	} else if (cboTipoPersona == 2) {
			window.open( "<%=request.getContextPath()%>/SolOperaMoralPDF.do?op=init&idProsOper="+ idProsOper, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
	}
	
	
}

function jsSubmit(op) {	
	
	frmAperturaConsulta.op.value = op;
	mostrarMascara();
	frmAperturaConsulta.submit();
	
}

function aboutSubmit2(num_solicitud, id_persona, tipo_persona, cveEstatus) {

	document.getElementById("solicitud.idProsOper").value = num_solicitud;
	document.getElementById("solicitud.estatusId").value = cveEstatus;
	document.getElementById("cliente.idPersona").value = id_persona;
	document.getElementById("cliente.tipoPersona").value = tipo_persona;
	
	jsSubmit('Cargar');
	
}


function jsRestructurarImpreso(){
		var idProsOper = document.getElementById("solicitud.idProsOper").value;
		window.open("<%=request.getContextPath()%>/restructurarImpreso.do?op=restructurar&idProsOper="+idProsOper,"", "width=700,height=200,scrollbars=YES,modal=yes");	

}

function jsMensajesPasoImpreso(){
		var idProsOper = document.getElementById("solicitud.idProsOper").value;
		window.open("<%=request.getContextPath()%>/mensajesPaseImpresoAction.do?op=consultarMensajes&idProsOper="+idProsOper,"", "width=1000,height=700,scrollbars=YES,modal=yes");	

}

function jsIncompleto(){
	var idProsOper = document.getElementById("solicitud.idProsOper").value;
	window.open("<%=request.getContextPath()%>/EstatusIncompletoAction.do?op=init&idProsOper="+idProsOper,"", "width=800,height=400,scrollbars=YES,modal=yes");
}

function jsAccionista1(){
			var idProsOper = document.getElementById("solicitud.idProsOper").value;
			cobranza.getAccion1(idProsOper,function(result){
			
			window.open( "<%=request.getContextPath()%>/FormatoUnicoMoralesPDF.do?op=init&idProsOper="+ idProsOper+"&idPersona="+result, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
				
				
			});
}

function jsAccionista2(){
			var idProsOper = document.getElementById("solicitud.idProsOper").value;
			cobranza.getAccion2(idProsOper,function(result){
			
			window.open( "<%=request.getContextPath()%>/FormatoUnicoMoralesPDF.do?op=init&idProsOper="+ idProsOper+"&idPersona="+result, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
				
				
			});
}

function jsAccionista3(){
			var idProsOper = document.getElementById("solicitud.idProsOper").value;
			cobranza.getAccion3(idProsOper,function(result){
			
			window.open( "<%=request.getContextPath()%>/FormatoUnicoMoralesPDF.do?op=init&idProsOper="+ idProsOper+"&idPersona="+result, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
				
				
			});
}

function jsAccionista4(){
			var idProsOper = document.getElementById("solicitud.idProsOper").value;
			cobranza.getAccion4(idProsOper,function(result){
			
			window.open( "<%=request.getContextPath()%>/FormatoUnicoMoralesPDF.do?op=init&idProsOper="+ idProsOper+"&idPersona="+result, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
				
				
			});
}






</script>
	</head>
	<body class="datos" onKeyDown="jsVerificarF5();" onload="iniciaMascara();verificaRegs();">
		<botonTag:maskDiv />
		<div id="divBody">
			<html:form styleId="frmAperturaConsulta" action="/AperturaConsulta"
				method="POST">
				<table align="center" width="95%">
					<tr class="pestana" align="center">
						<td>
							<table width="100%">
								<tr>
									<td colspan="4" align="center" class="TitPrinc">
										Apertura&nbsp;de&nbsp;Cr&eacute;ditos
									</td>
								</tr>
							</table>
						</td>
					</tr>
							<tr>
							<td colspan="4" align="center" class="Estilo3">
								<nested:write name="frmAperturaConsulta"  property="mensajeReestrctura"  />
							</td>
							<td colspan="4" align="center" class="Estilo3">
								<nested:write name="frmAperturaConsulta"  property="mensajeBlockP"  />
							</td>
							</tr>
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
							<logic:messagesPresent message="true">
								<html:messages id="message" message="true">
									<bean:write name="message" />
								</html:messages>
							</logic:messagesPresent>
						</td>
					</tr>
					<tr>
						<td width="100%">
							<table width="100%" border="0">
								<tr>
									<td colspan="4">
										<table width="100%" border="0">
											<tr>
												<td colspan="6" class="SubTit">
													Prescriptor
												</td>
											</tr>
											<tr height="12">
												<td class="datos">
													R.F.C.
												</td>
												<td colspan="4">
													<nested:text name="frmAperturaConsulta" property="prescriptor.rfc" styleId="prescriptor.rfc"  
														styleClass="input-upper" onkeypress="keyPressStr2(1);"  onblur="trimEspacios(this);"
														size="20">
													</nested:text>
												</td>
											</tr>
											<tr height="12">
												<td class="datos">
													Nombre:
												</td>
												<td>
													<nested:text name="frmAperturaConsulta" property="prescriptor.nombre" styleId="prescriptor.nombre" onblur="trimEspacios(this);" 
														styleClass="input-upper" onkeypress="keyPressStr6()" size="30"></nested:text>
												</td>
												<td class="datos">
													Apellido&nbsp;Paterno:
												</td>
												<td>
													<nested:text name="frmAperturaConsulta" property="prescriptor.paterno" styleId="prescriptor.paterno" onblur="trimEspacios(this);" 
														styleClass="input-upper" onkeypress="keyPressStr2(0)" size="30"></nested:text>
												</td>
												<td class="datos">
													Apellido&nbsp;Materno:
												</td>
												<td>
													<nested:text name="frmAperturaConsulta" property="prescriptor.materno" styleId="prescriptor.materno" onblur="trimEspacios(this);" 
														styleClass="input-upper" onkeypress="keyPressStr2(0)" size="30"></nested:text>
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr>
									<td colspan="4">
										<table width="100%" border="0">
											<tr>
												<td colspan="6" class="SubTit">
													Cliente
												</td>
											</tr>
											<tr height="12">
												<td class="datos">
													Tipo Cliente
												</td>
												<td>
													<html:select name="frmAperturaConsulta" property="cliente.tipoPersona"
														styleClass="input-upper">
														<html:optionsCollection property="listTipoPersona"
															label="descripcion" value="clave" />
													</html:select>
												</td>
												<td class="datos">
													R.F.C.
												</td>
												<td colspan="3">
													<nested:text name="frmAperturaConsulta" property="cliente.rfc" styleId="cliente.rfc" styleClass="input-upper" size="20" onblur="trimEspacios(this);"
														onkeypress="keyPressStr2(1);" />
												</td>
											</tr>
											<tr height="12">
												<td class="datos">
													Nombre/Raz&oacute;n Social
												</td>
												<td>
													<nested:text name="frmAperturaConsulta" property="cliente.nombre" styleId="cliente.nombre" 
														styleClass="input-upper" size="30" onkeypress="keyPressStr2(0)" onblur="trimEspacios(this);" />
												</td>
												<td class="datos">
													Apellido&nbsp;Paterno
												</td>
												<td>
													<nested:text name="frmAperturaConsulta" property="cliente.paterno" styleId="cliente.paterno" styleClass="input-upper"
														size="30" onkeypress="keyPressStr2(0)" onblur="trimEspacios(this);"/>
												</td>
												<td class="datos">
													Apellido&nbsp;Materno
												</td>
												<td>
													<nested:text name="frmAperturaConsulta" property="cliente.materno" styleId="cliente.materno" styleClass="input-upper"
														size="30" onkeypress="keyPressStr2(0)" onblur="trimEspacios(this);"/>
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr>
									<td colspan="4">
										<table width="100%" border="0">
											<tr>
												<td colspan="8" class="SubTit">
													Operacion
												</td>
											</tr>
											<tr height="12">
												<td class="datos">
													Status
												</td>
												<td>
													<html:select name="frmAperturaConsulta" property="solicitud.estatusId" styleId="solicitud.estatusId" styleClass="input-upper">
														<html:option value=""> ---- Seleccionar ---- </html:option>
														<html:optionsCollection property="listEstatus"
															label="descripcion" value="clave" />
													</html:select>
												</td>
												<td class="datos">
													Numero de Solicitud:&nbsp;
												</td>
												<td>
													<nested:text name="frmAperturaConsulta" property="solicitud.idProsOper" styleId="solicitud.idProsOper" 
														styleClass="input-upper" onkeypress="return KeyPressNum(0,0,this)" onblur="trimEspacios(this);" size="6" />
												</td>
												<td class="datos">
													Fecha Inicio 
												</td>
												<td>
													<nested:text name="frmAperturaConsulta" property="solicitud.fechaEntrada" styleId="solicitud.fechaEntrada"  
														styleClass="input-upper" size="13" readonly="true" />
													&nbsp;
													<a
														href="javascript:MuestraCalendario(document.getElementById('solicitud.fechaEntrada'),'<%=request.getContextPath()%>/general/','false')">
														<img name="imgFecIni" alt="Indicar la fecha"
															align="middle" border="0"
															src="<%=request.getContextPath()%>/images/calendar.gif" />
													</a>
												</td>
												<td class="datos">
													Fecha Fin
												</td>
												<td>
													<nested:text name="frmAperturaConsulta" property="solicitud.fechaFinal" styleId="solicitud.fechaFinal"
														styleClass="input-upper" size="13" readonly="true" />
													&nbsp;
													<a
														href="javascript:MuestraCalendario(document.getElementById('solicitud.fechaFinal'),'<%=request.getContextPath()%>/general/','false')">
														<img name="imgFecFin" alt="Indicar la fecha"
															align="middle" border="0"
															src="<%=request.getContextPath()%>/images/calendar.gif" />
													</a>
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr>
									<td colspan="4">
										<table width="100%">
											<tr>
												<td>
													<botonTag:boton action="Nuevo" id="Nuevo"
														call="JavaScript:jsSubmit('Alta');" page="pgApertura"
														key="btnNuevo" />
													<!-- Botón Nuevo -->
													&nbsp;

													<nested:present name="frmAperturaConsulta" property="solicitud.idProsOper">
														<nested:equal name="frmAperturaConsulta" property="modificable" value="true"> 
														<botonTag:boton action="Modificar" id="Modificar"
															call="JavaScript:jsSubmit('Modificar');" page="pgApertura"
															key="btnModificar" />
														<!-- Botón Modificar -->
				                  					&nbsp; 
				                  						</nested:equal>
			                  						</nested:present>

													<botonTag:boton action="Consultar" id="Consultar"
														call="JavaScript:jsSubmit('Consultar');"
														page="pgApertura" key="btnConsultar" />
													<!-- Botón Consultar -->
													&nbsp;

													<botonTag:boton action="Limpiar" id="Limpiar"
														call="JavaScript:jsSubmit('Limpiar');"
														page="pgApertura" key="btnLimpiar" />
													<!-- Botón Limpiar -->
													&nbsp;
													<nested:present name="frmAperturaConsulta" property="solicitud.idProsOper">
														<botonTag:boton action="Imprimir Solicitud" id="Imprimir Solicitud" call="JavaScript:jsDoPrint();"
															page="pgApertura" key="btnImprimir_solicitud" />
														<!-- Botón Imprimir Solicitud -->
														  &nbsp;
														  <botonTag:boton action="Observaciones" id="Observaciones" call="JavaScript:jsSubmit('Observaciones');" page="pgApertura"
															key="btnObservaciones" />
														<!-- Botón Observaciones -->
													</nested:present>
														   &nbsp;											
														
														<logic:equal name="frmAperturaConsulta" property="mensajeBlockEspejo" value="ACTIVO">
														<nested:present name="frmAperturaConsulta" property="solicitud.idProsOper">
															<botonTag:boton action="Restructurar Impreso" id="Restructurar Impreso"
																call="JavaScript:jsRestructurarImpreso();" page="pgApertura" key="btnRestructurar_impresion" />
															&nbsp; 
														</nested:present>
														</logic:equal>
														<nested:present name="frmAperturaConsulta" property="solicitud.idProsOper">
															<botonTag:boton action="Faltantes" id="Faltantes"
																call="JavaScript:jsMensajesPasoImpreso();" page="pgApertura" key="btnCapturasFaltantes" />
															&nbsp; 
														</nested:present>
														<nested:present name="frmAperturaConsulta" property="solicitud.idProsOper">
															<botonTag:boton action="completar" id="completar"
																call="JavaScript:jsIncompleto();" page="pgApertura" key="btnCapturasFaltantes" />
															&nbsp; 
														</nested:present>	
																										
													
													<logic:equal name="frmAperturaConsulta" property="cliente.tipoPersona" value="2">	
													
													<botonTag:boton action="Acc1" id="Acc1"
															call="JavaScript:jsAccionista1();" page="pgApertura"
															key="btnModificar" />
				                  						&nbsp; 
				                  					<botonTag:boton action="Acc2" id="Acc2"
															call="JavaScript:jsAccionista2();" page="pgApertura"
															key="btnModificar" />
				                  						&nbsp; 
				                  					<botonTag:boton action="Acc3" id="Acc3"
															call="JavaScript:jsAccionista3();" page="pgApertura"
															key="btnModificar" />
				                  						&nbsp; 
				                  					<botonTag:boton action="Acc4" id="Acc4"
															call="JavaScript:jsAccionista4();" page="pgApertura"
															key="btnModificar" />
				                  						&nbsp; 
				                  					</logic:equal>
												</td>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td height="10px">
						</td>
					</tr>
					<tr>
						<td align="center">
							<display:table name="frmAperturaConsulta.solicitudesList"  
								id="row"  class="EstiloFM"
								partialList="true" 
								size="${frmAperturaConsulta.paginadorConsulta.maxRows}" 
						  		pagesize="${frmAperturaConsulta.paginadorConsulta.pageSize}"
								requestURI="/AperturaConsulta.do?op=consultar">
								<display:column title="Fecha&nbsp;Entrada" headerClass="hd1">
									<a href="javaScript:aboutSubmit2('${row.idProsOper}','${row.idPersona}','${row.tipoPersona}','${row.cveEstatus}')">
										<nested:write name="row" property="fechaSolicitud" formatKey="formato.fecha_tiempo"/> 
									</a>
								</display:column>
								<display:column title="Num.&nbsp;&nbsp;Solicitud" headerClass="hd2">
									<a href="javaScript:aboutSubmit2('${row.idProsOper}','${row.idPersona}','${row.tipoPersona}','${row.cveEstatus}')">
										${row.idProsOper} </a>
								</display:column>
								<display:column title="Cliente" style="Width:300px; text-align: left;">
									<a href="javaScript:aboutSubmit2('${row.idProsOper}','${row.idPersona}','${row.tipoPersona}','${row.cveEstatus}')">
										${row.cliente} </a>
								</display:column>
								<display:column title="Prescriptor" style="Width:300px; text-align: left;">
									<a href="javaScript:aboutSubmit2('${row.idProsOper}','${row.idPersona}','${row.tipoPersona}','${row.cveEstatus}')">
										${row.prescriptor} </a>
								</display:column>
								<display:column title="Imp.&nbsp;Financiado" style="Width:130px; text-align: right;">
									<a href="javaScript:aboutSubmit2('${row.idProsOper}','${row.idPersona}','${row.tipoPersona}','${row.cveEstatus}')">
										<nested:write name="row" property="importeFinanciado" format="$###,##0.00"/>
									</a>
								</display:column>
								<display:column title="Estatus" headerClass="hd6">
									<a href="javaScript:aboutSubmit2('${row.idProsOper}','${row.idPersona}','${row.tipoPersona}','${row.cveEstatus}')">
										${row.estatus} </a>
								</display:column>
								<display:column title="Observaciones" headerClass="hd7">
									<a href="javaScript:aboutSubmit2('${row.idProsOper}','${row.idPersona}','${row.tipoPersona}','${row.cveEstatus}')">
										&nbsp;Obs:&nbsp;${row.observaciones}&nbsp;&nbsp;Pend:&nbsp;${row.pendientes}&nbsp;
									</a>
								</display:column>
							</display:table>
						</td>
					</tr>
				</table>
				
				<html:hidden name="frmAperturaConsulta" property="cliente.idPersona" styleId="cliente.idPersona"/>
				<html:hidden name="frmAperturaConsulta" property="solicitud.idProsOper" styleId="solicitud.idProsOper"/>
				<html:hidden name="frmAperturaConsulta" property="op" styleId="op" />
				<html:hidden name="frmAperturaConsulta" property="cliente.tipoPersona" styleId="cliente.tipoPersona" />
			
			</html:form>
		</div>
	</body>
</html>
