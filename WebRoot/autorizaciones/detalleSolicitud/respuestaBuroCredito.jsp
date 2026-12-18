<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>

<html>
	<head>
		<link href="<%=request.getContextPath()%>/media/css/EstiloAutorizaciones.css" rel="stylesheet" type="text/css">
	</head>
	<script type="text/javascript">
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	
	function setContentAsParam(op) {
			autorizacionesHomeForm.op.value = op;
    		autorizacionesHomeForm.hiddenHtml.value = document.getElementById('content').innerHTML;
    		autorizacionesHomeForm.submit();
		}
	</script>
	<body onKeyDown="javascript:jsVerificarF5()">
	<html:form method="POST" action="reporteBuroDeCredito">
		<div id="content">
		<table border="0" align="center" width="100%">
			<tr>
				<td width="50%"><img src="<%=request.getContextPath()+"/images/logo.gif"%>" align="left" /></td>
				<td width="50%" align="right" valign="bottom" >
					<table cellpadding="0" cellspacing="0" border="0">
						<tr>
							<td align="right" style="font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: right;letter-spacing: 3px;">
								Fecha de consulta:&nbsp;
							</td>
							<td style="font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;letter-spacing: 3px;">
								<bean:write name="autorizacionesHomeForm" property="respuesta.fechaConsultaBuro" formatKey="formato.fechas.diamesyear" />
							</td>
						</tr>
						<tr>
							<td align="right"  style="font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: right;letter-spacing: 3px;">
								No. de Control de Buró:&nbsp;
							</td>
							<td style="font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;letter-spacing: 3px;">
								<bean:write name="autorizacionesHomeForm" property="respuesta.numeroControlBuro" />
							</td>
						</tr>
					</table>
				</td>
			</tr>
			<tr><td>&nbsp;</td></tr>
		</table>
		<table border="2" bordercolor="#0000" align="center" width="100%">
			<tr>
				<td>
					<table cellpadding="0" cellspacing="0" width="100%">
						<tr>
							<td width="100%">
								<table  cellspacing="0" width="100%">
									<tr><td width="100%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: center;letter-spacing: 3px;">DATOS GENERALES</td></tr>
								</table>
							</td>
						</tr>
						<tr>
							<td width="100%">
								<table width="100%" cellspacing="0" cellpadding="1" border="1" bordercolor="#0000" style="font-family: Arial, Helvetica, sans-serif;font-style: normal; border-width: 1px;border-style: solid;border-color: #000000;color: #000000;">
									<tr>
										<td width="15%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">
										NOMBRE</td>
										<td width="15%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">APELLIDOS</td>
										<td width="10%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">RFC</td>
										<td width="20%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">FECHA DE NACIMIENTO</td>
										<td width="10%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">IFE</td>
										<td width="10%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">CURP</td>
										<td width="20%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">REGISTRO EN BC</td>
									</tr>
									<logic:notEmpty name="autorizacionesHomeForm" property="respuesta.nombre">
										<tr>
											<td style="font-size: 8px;">
												<bean:write name="autorizacionesHomeForm"
													property="respuesta.nombre.primerNombre" />&nbsp;
											</td>
											<td style="font-size: 8px;">
											<bean:write name="autorizacionesHomeForm"
													property="respuesta.nombre.apellidoMaterno" />
													&nbsp;
												<bean:write name="autorizacionesHomeForm"
													property="respuesta.nombre.apellidoPaterno" />
												
											</td>
											<td style="font-size: 8px;">
												<bean:write name="autorizacionesHomeForm"
													property="respuesta.nombre.rfc" />&nbsp;
											</td>
											<td style="font-size: 8px;">
												<bean:write name="autorizacionesHomeForm"
													property="respuesta.nombre.fechadeNacimiento"
													 formatKey="formato.fechas.mesyear" />&nbsp;
											</td>
											<td style="font-size: 8px;">
												<bean:write name="autorizacionesHomeForm"
													property="respuesta.nombre.registroIFE" />&nbsp;
											</td>
											<td style="font-size: 8px;">
												<bean:write name="autorizacionesHomeForm"
													property="respuesta.nombre.clavedeotrospais" />&nbsp;
											</td>
											<td style="font-size: 8px;">
												<logic:notEmpty name="autorizacionesHomeForm"
													property="respuesta.resumenes">
													<logic:iterate name="autorizacionesHomeForm"
														property="respuesta.resumenes" id="resumenFecha" indexId="numMensaje">
															<logic:equal value="0" name="numMensaje">
																<bean:write name="resumenFecha"
																	property="fechadeingresoalaBasedeDatos" formatKey="formato.fechas.diamesyear" />
															</logic:equal>
													</logic:iterate>
												</logic:notEmpty>
											</td>
										</tr>
									</logic:notEmpty>
									<logic:empty name="autorizacionesHomeForm" property="respuesta.nombre">
										<tr>
											<td align="center" colspan="7">
												No hay datos generales
											</td>
										</tr>
									</logic:empty>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>

		<br/>
		<table border="2" bordercolor="#0000" align="center" width="100%">
			<tr>
				<td>
					<table cellpadding="0" cellspacing="0" width="100%" >
						<tr>
							<td width="100%">
								<table width="100%" cellspacing="0" width="100%">
									<tr><td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: center;letter-spacing: 3px;">DOMICILIO(S) REPORTADO(S)</td></tr>
								</table>
							</td>
						</tr>
						<tr>
							<td width="100%">
								<table width="100%" cellspacing="0" cellpadding="1" border="1" bordercolor="#0000" style="font-family: Arial, Helvetica, sans-serif;font-style: normal; border-width: 1px;border-style: solid;border-color: #000000;color: #000000;">
									<tr>
										<td width="2%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">NUM</td>
										<td width="20%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">CALLE Y NUMERO</td>
										<td width="18%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">COLONIA</td>
										<td width="10%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">DEL. / MPIO.</td>
										<td width="10%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">CIUDAD</td>
										<td width="10%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">EDO.</td>
										<td width="10%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">C.P.</td>
										<td width="10%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">TEL.</td>
										<td width="10%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">REGISTRO EN BC</td>
									</tr>
									<logic:notEmpty name="autorizacionesHomeForm" property="respuesta.direcciones">
										<logic:iterate name="autorizacionesHomeForm"
											property="respuesta.direcciones" id="direccion" indexId="numDomicilio">
											<%if(numDomicilio%2==1){ %>
												<tr>
											<%}else{%>
												<tr bgcolor="#E0E0E0">
											<%}%>
												<td style="font-size: 10px;"><%=numDomicilio+1%></td>
												<td style="font-size: 8px;">
													<bean:write name="direccion" property="direccion1" />&nbsp;
													<bean:write name="direccion" property="direccion2" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="direccion" property="coloniaoPoblacion" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="direccion" property="delegacionoMunicipio" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="direccion" property="ciudad" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="direccion" property="estado" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="direccion" property="codigoPostal" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="direccion" property="telefono" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="direccion"
														property="fechaReportedeDomicilio" formatKey="formato.fechas.diamesyear" />&nbsp;
												</td>
											</tr>
										</logic:iterate>
									</logic:notEmpty>
									<logic:empty name="autorizacionesHomeForm"
										property="respuesta.direcciones">
										<tr>
											<td align="center" colspan="9">
												No existen direciones
											</td>
										</tr>
									</logic:empty>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		
		
		<br/>
		<table border="2" bordercolor="#0000" align="center" width="100%">
			<tr>
				<td>
					<table cellpadding="0" cellspacing="0"  width="100%" >
						<tr>
							<td width="100%">
								<table width="100%" cellspacing="0">
									<tr><td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: center;letter-spacing: 3px;">DOMICILIO(S) DE EMPLEO(S) REPORTADO(S)</td></tr>
								</table>
							</td>
						</tr>
						<tr>
							<td>
								<table width="100%" cellspacing="0" cellpadding="1" border="1" bordercolor="#0000" style="font-family: Arial, Helvetica, sans-serif;font-style: normal; border-width: 1px;border-style: solid;border-color: #000000;color: #000000;">
									<tr>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">NUM</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">COMPAÑIA</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">PUESTO</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">SALARIO</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">BASE</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">CALLE Y NUMERO</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">COLONIA</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">DEL. / MPIO.</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">CIUDAD</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">EDO.</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">C.P.</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">TEL.</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">REGISTRO EN BC</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">FECHA DE CONTRATACION</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">ULTIMO DIA DE EMPLEO</td>
									</tr>				
									<logic:notEmpty name="autorizacionesHomeForm" property="respuesta.empleos">
										<logic:iterate name="autorizacionesHomeForm"
											property="respuesta.empleos" id="empleo" indexId="empleoId">
											<%if(empleoId%2==1){ %>
												<tr>
											<%}else{%>
												<tr bgcolor="#E0E0E0">
											<%}%>
												<td style="font-size: 8px;">
													<bean:write name="empleoId" />
												</td>
												<td style="font-size: 8px;">
													<bean:write name="empleo" property="nombrepatronoempresa" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="empleo" property="cargo" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="empleo" property="salario" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="empleo" property="baseSalarial" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="empleo" property="direccion1" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="empleo" property="coloniaoPoblacion" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="empleo" property="delegacionoMunicipio" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="empleo" property="ciudad" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="empleo" property="estado" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="empleo" property="codigoPostal" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="empleo" property="telefono" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="empleo" property="fechaReporteEmpleo" formatKey="formato.fechas.diamesyear" />&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="empleo" property="fechadeContratacion" formatKey="formato.fechas.diamesyear"/>&nbsp;
												</td>
												<td style="font-size: 8px;">
													<bean:write name="empleo" property="fechaUltimoDiaEmpleo" formatKey="formato.fechas.diamesyear" />&nbsp;
												</td>
											</tr>
										</logic:iterate>
									</logic:notEmpty>
									<logic:empty name="autorizacionesHomeForm" property="respuesta.empleos">
										<tr>
											<td align="center" colspan="15">
												No existen direciones de empleos
											</td>
										</tr>
									</logic:empty>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>


		<br />
		<table border="2" bordercolor="#0000" align="center" width="100%">
			<tr>
				<td>
					<table cellpadding="0" cellspacing="0" width="100%">
						<tr>
							<td width="100%">
								<table width="100%" cellspacing="0">
									<tr><td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: center;letter-spacing: 3px;">MENSAJES</td></tr>
								</table>
							</td>
						</tr>
						<tr>
							<td>
								<table width="100%" cellspacing="0" cellpadding="1" border="1" bordercolor="#0000" style="font-family: Arial, Helvetica, sans-serif;font-style: normal; border-width: 1px;border-style: solid;border-color: #000000;color: #000000;">
									<logic:notEmpty name="autorizacionesHomeForm"
										property="respuesta.resumenes">
										<logic:iterate name="autorizacionesHomeForm"
											property="respuesta.resumenes" id="resumen" indexId="numMensaje">
											<logic:equal value="NNNNN" name="resumen"
												property="mensajesdeAlerta">
												<tr>
													<td style="font-size: 8px;" align="center">
														No existen mensajes
													</td>
												</tr>
											</logic:equal>
											<logic:notEqual value="NNNNN" name="resumen"
												property="mensajesdeAlerta">
												<logic:equal value="1" name="numMensaje">
													<logic:notEmpty name="resumen" property="mensajeAlerta1">
														<tr>
															<td style="font-size: 8px;"><%=numMensaje + 1%></td>
															<td style="font-size: 8px;">
																<bean:write name="resumen" property="mensajeAlerta1" />
															</td>
														</tr>
													</logic:notEmpty>
													<logic:notEmpty name="resumen" property="mensajeAlerta2">
														<tr>
															<td style="font-size: 8px;"><%=numMensaje + 1%></td>
															<td style="font-size: 8px;">
																<bean:write name="resumen" property="mensajeAlerta2" />
															</td>
														</tr>
													</logic:notEmpty>
													<logic:notEmpty name="resumen" property="mensajeAlerta3">
														<tr>
															<td style="font-size: 8px;"><%=numMensaje + 1%></td>
															<td style="font-size: 8px;">
																<bean:write name="resumen" property="mensajeAlerta3" />
															</td>
														</tr>
													</logic:notEmpty>
													<logic:notEmpty name="resumen" property="mensajeAlerta4">
														<tr>
															<td style="font-size: 8px;"><%=numMensaje + 1%></td>
															<td style="font-size: 8px;">
																<bean:write name="resumen" property="mensajeAlerta4" />
															</td>
														</tr>
													</logic:notEmpty>
												</logic:equal>
											</logic:notEqual>
										</logic:iterate>
									</logic:notEmpty>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		
		<br/>
		<table border="2" bordercolor="#0000" align="center" width="100%">
			<tr>
				<td>
					<table cellpadding="0" cellspacing="0" width="100%" >
						<tr>
							<td width="100%">
								<table width="100%" cellspacing="0" width="100%">
									<tr><td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: center;letter-spacing: 3px;">INFORMACIÓN EN HAWK</td></tr>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>

		<logic:notEmpty name="autorizacionesHomeForm" property="respuesta.hawkAlerHI">
		<logic:iterate name="autorizacionesHomeForm"
			property="respuesta.hawkAlerHI" id="halerthi" indexId="numAlert">
			<table border="2" bordercolor="#0000" align="center" width="100%">
				<tr>
					<td>
						<table cellpadding="0" cellspacing="0" width="100%" >
							<tr>
								<td width="100%">
									<table width="100%" cellspacing="0" cellpadding="1" border="1" bordercolor="#0000" style="font-family: Arial, Helvetica, sans-serif;font-style: normal; border-width: 1px;border-style: solid;border-color: #000000;color: #000000;">
										<tr>
											<td colspan="5" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: center;letter-spacing: 3px;">
												<bean:write name="halerthi" property="tipoAnomalia" />
											</td>
										</tr>
										<tr>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">FECHA REPORTE</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">RESPONSABILIDAD</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">REPORTADO POR</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">MENSAJE</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">COINCIDENCIA POR DATOS EN:</td>
										</tr>
										<tr>
											<td style="font-size: 8px;"><bean:write name="halerthi" property="fechadeReporte" formatKey="formato.fechas.diamesyear"/></td>
											<td style="font-size: 8px;"><bean:write name="halerthi" property="responsabilidad" /></td>
											<td style="font-size: 8px;"><bean:write name="halerthi" property="tipodeInstitucion" /></td>
											<td style="font-size: 8px;"><bean:write name="halerthi" property="descripcion" /></td>
											<td style="font-size: 8px;"><bean:write name="halerthi" property="mensaje" /></td>
										</tr>
									</table>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</logic:iterate>
		</logic:notEmpty>
	
		<logic:notEmpty name="autorizacionesHomeForm"
		property="respuesta.declaracion">
		<br />
		<table border="2" bordercolor="#0000" align="center" width="100%">
			<tr>
				<td>
					<table cellpadding="0" cellspacing="0" width="100%">
						<tr>
							<td width="100%">
								<table width="100%" cellspacing="0">
									<tr><td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: center;letter-spacing: 3px;">DECLARACIONES DEL CONSUMIDOR</td></tr>
								</table>
							</td>
						</tr>
						<tr>
							<td>
								<table width="100%" cellspacing="0" cellpadding="1" border="1" bordercolor="#0000" style="font-family: Arial, Helvetica, sans-serif;font-style: normal; border-width: 1px;border-style: solid;border-color: #000000;color: #000000;">
									<tr>
										<td style="font-size: 8px;" align="center">
											<bean:write name="autorizacionesHomeForm" property="respuesta.declaracion.declaraciondelConsumidor" />
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		</logic:notEmpty>
		
	
	
		<br/>
		<table border="2" bordercolor="#0000" align="center" width="100%">
			<tr>
				<td>
					<table cellpadding="0" cellspacing="0" width="100%">
						<tr>
							<td width="100%">
								<table width="100%" cellspacing="0" >
									<tr><td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: center;letter-spacing: 3px;">DETALLE DE LOS CREDITOS</td></tr>
								</table>
							</td>
						</tr>
						<tr>
							<td width="100%">
								<table width="100%" cellspacing="0" cellpadding="0" border="1" bordercolor="#000000" style="font-family: Arial, Helvetica, sans-serif;font-style: normal; border-width: 1px;border-style: solid;border-color: #000000;color: #000000;">
									<tr>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" rowspan="2" width="2%">#</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" rowspan="2" width="6%">TIPO DE:<br/>CREDITO,<br/>CUENTA,<br/>RESPON-<br/>SABILIDAD</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" rowspan="2" width="6%">OTOR-<br/>GANTE<br/>NO.<br/>DE CUENTA</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" rowspan="2" width="2%">MO<br/>NE<br/>DA</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" colspan="6" width="30%">FECHAS</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" colspan="5" width="35%">IMPORTES</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" rowspan="2" width="8%">FORMA<br/>DE<br/>PAGO<br/>EN<br/>FECHA<br/>ACTUALI-<br/>ZACION</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" width="3%">MAX<br/>MOROS</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" rowspan="2" width="8%">HISTORICO DE PAGOS<br />CLAVE DE OBSERVACION</td>
									</tr>
									<tr>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">ACTUA-<br/>LIZADO<br/>AL</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">APER-<br/>TURA</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">ULTIMO<br/>PAGO</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">ULTIMA<br/>COMPRA</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">CIERRE</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">ULTIMA<br/>FECHA<br/>EN<br/>SALDO=0</td>
										
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">LIMITE<br/>DE<br/>CREDITO</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">CREDITO<br/>MAXIMO</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">SALDO<br/>ACTUAL</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">MONTO</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">MONTO<br/>A<br/>PAGAR</td>
										
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">MOP<br/>FECHA<br/>IMPORTE</td>
									</tr>
									<logic:notEmpty name="autorizacionesHomeForm"
										property="respuesta.cuentas">
										<logic:iterate name="autorizacionesHomeForm"
											property="respuesta.cuentas" id="cuenta" indexId="numCuenta">
											<%if(numCuenta%2==1){ %>
												<tr>
											<%}else{%>
												<tr bgcolor="#E0E0E0">
											<%}%>
												<td style="font-size: 7px;">
													<%=numCuenta+1 %>
												</td>
												<td style="font-size: 7px;">
													<bean:write name="cuenta" property="tipodeContrato" /><br/>
													<bean:write name="cuenta" property="tipodeCuenta" /><br/>
													<bean:write name="cuenta" property="tipodeResponsabilidad" />
													&nbsp;
												</td>
												<td style="font-size: 7px;">
													<bean:write name="cuenta" property="nombredelotorgante" /><br/>
													<bean:write name="cuenta" property="numerodeCuentaActual" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="cuenta" property="claveMoneda" />&nbsp;
												</td>
												<td style="font-size: 7px;">
													<bean:write name="cuenta" property="fechadeActualizacion" formatKey="formato.fechas.mesyear" />&nbsp;
												</td>
												<td style="font-size: 7px;">
													<bean:write name="cuenta" property="fechadeApertura" formatKey="formato.fechas.mesyear" />&nbsp;
												</td>
												<td style="font-size: 7px;">
													<bean:write name="cuenta" property="fechadeultimoPago" formatKey="formato.fechas.mesyear" />&nbsp;
												</td>
												<td style="font-size: 7px;">
													<bean:write name="cuenta" property="fechadeultimaCompra" formatKey="formato.fechas.mesyear" />&nbsp;
												</td>
												<td style="font-size: 7px;" style="font-size: 10px;">
													<bean:write name="cuenta" property="fechadeCierre" formatKey="formato.fechas.mesyear" />&nbsp;
												</td>
												<td style="font-size: 7px;">
													<bean:write name="cuenta" property="ultimafechaenCeros" formatKey="formato.fechas.mesyear" />&nbsp;
												</td>
												<td style="font-size: 7px;" align="left">
													<bean:write name="cuenta" property="limitedeCredito" format="###0" />&nbsp;
												</td>
												<td style="font-size: 7px;" align="left">
													<bean:write name="cuenta" property="creditoMaximo"  format="###0"/>&nbsp;
												</td>
												<td style="font-size:7px;" align="left">
													<bean:write name="cuenta" property="saldoActual" />&nbsp;
												</td>
												<td style="font-size: 7px;" align="left">
													<bean:write name="cuenta" property="saldoVencido" />&nbsp;
												</td>
												<td  style="font-size: 7px;" align="left">
													<bean:write name="cuenta" property="montoaPagar" /><br/>
													<bean:write name="cuenta" property="frecuenciadePagos" /><br/>
													<bean:write name="cuenta" property="numerodePagos" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="cuenta" property="idFormadePagoMOPActual" />=<bean:write name="cuenta" property="formadePagoMOPActual" />&nbsp;
												</td>
												<td style="font-size: 7px;">
													<bean:write name="cuenta"
														property="mopHistoricomasGrave"/><br />
													<bean:write name="cuenta"
														property="fechaHistoricadeMorosidadmasGrave" formatKey="formato.fechas.mesyear" /><br />&nbsp;
													<bean:write name="cuenta"
														property="importeSaldoMorosidadmasGrave"/>
												</td>
												<td style="font-family: Arial, Helvetica, sans-serif;font-size: 9px;font-style: normal;letter-spacing: 1px;text-align: center; border:none;">
													<logic:notEmpty name="cuenta" property="historicodePagos">
														<table width="100%" cellspacing="0" cellpadding="0" border="1" bordercolor="#000000" style="font-family: Arial, Helvetica, sans-serif;font-size: 9px;font-style: normal;letter-spacing: 1px;text-align: center;border-width: 1px;border-style: solid;border-color: #000000;color: #000000;">
															<tr>
																<td style="font-size: 7px;" align="center">
																	<bean:write name="cuenta" property="anioUnoHistoricoPagos" ignore="true"/>
																</td>
																<td style="font-size: 7px;" align="center">
																	<bean:write name="cuenta" property="anioDosHistoricoPagos" ignore="true"/>
																</td>
																<td style="font-size: 7px;" align="center">
																	<bean:write name="cuenta" property="anioTresHistoricoPagos" ignore="true"/>
																</td>
															</tr>
															<tr>
																<td style="font-size: 7px;">
																	<bean:write name="cuenta" property="mesesUnoHistoricoPagos" ignore="true"/>
																</td>
																<td style="font-size: 7px;">
																	<bean:write name="cuenta" property="mesesDosHistoricoPagos" ignore="true"/>
																</td>
																<td style="font-size: 7px;">
																	<bean:write name="cuenta" property="mesesTresHistoricoPagos" ignore="true"/>
																</td>
															</tr>
															<tr>
																<td style="font-size: 7px;">
																	<bean:write name="cuenta" property="historicoPagosUno" ignore="true"/>
																</td>
																<td style="font-size: 7px;">
																	<bean:write name="cuenta" property="historicoPagosDos" ignore="true"/>
																</td>
																<td style="font-size: 7px;">
																	<bean:write name="cuenta" property="historicoPagosTres" ignore="true"/>
																</td>
															</tr>
															
															<tr>
																<td style="font-size: 7px;" colspan="3">
																	<bean:write name="cuenta" property="observacionCuenta" ignore="true"/>
																</td>
															</tr>
														</table>
													</logic:notEmpty>
												</td>
											</tr>
										</logic:iterate>
									</logic:notEmpty>
				
									<logic:empty name="autorizacionesHomeForm" property="respuesta.cuentas">
										<tr>
											<td align="center" colspan="18">
												No existen cuentas
											</td>
										</tr>
									</logic:empty>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		<table border="2" bordercolor="#0000" align="center" width="100%">
			<tr>
				<td width="10%"></td>
				<td width="10%"></td>
				<td width="80%"></td>
			</tr>
			
			<tr>
				<td width="10%" style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: left;letter-spacing: 3px;">
					BC SCORE	
				</td>
			<logic:empty name="autorizacionesHomeForm" property="respuesta.scores">
				<td  style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: left;letter-spacing: 3px;">
					NO DISPONIBLE
				</td>
				<td>
				</td>
			</logic:empty>
			
			<logic:iterate name="autorizacionesHomeForm" property="respuesta.scores" id="bcscores" indexId="numResumen">
				<logic:notEmpty name="bcscores" property="valordeScore">
					<%if(numResumen%2==1){ %>
						<td  bgcolor="#E0E0E0" style="font-size: 9px;"  >
					<%}else{%>
						<td   style="font-size: 9px;">
					<%}%>
						<bean:write name="bcscores" property="valordeScore" />
					</td>
					
					<logic:notEmpty name="bcscores" property="descCodigoExclusion">
						<%if(numResumen%2==1){ %>
							<td    style="font-family: Arial, Helvetica, sans-serif;font-size: 9px;font-style: normal;letter-spacing: 1px;text-align: center; border:none;" >
						<%}else{%>
							<td    style="font-family: Arial, Helvetica, sans-serif;font-size: 9px;font-style: normal;letter-spacing: 1px;text-align: center; border:none;">
						<%}%>
							<bean:write name="bcscores" property="descCodigoExclusion" />
						</td>
					</logic:notEmpty>
				
					<logic:empty name="bcscores" property="descCodigoExclusion">
						<td>
						</td>
					</logic:empty>
				</logic:notEmpty >
				
					
				<logic:empty name="bcscores" property="valordeScore">
					<td>
						<bean:write name="bcscores" property="codigodeError" />
					</td>
					<td>
						<bean:write name="bcscores" property="descCodigoError" />
					</td>
				</logic:empty>
					
					
			</logic:iterate>
			
			</tr>
		</table>
		<logic:notEmpty name="autorizacionesHomeForm"
		property="respuesta.resumenCuentasPesos">
<!-- 			<br/> -->
			<table border="2" bordercolor="#0000" align="center" width="100%">
				<tr>
					<td width="100%">
						<table cellpadding="0" cellspacing="0"  width="100%">
							<tr>
								<td width="100%">
									<table width="100%" cellspacing="0" width="100%">
										<tr><td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: center;letter-spacing: 3px;">RESUMEN DE CREDITOS (M. N.)</td></tr>
									</table>
								</td>
							</tr>
							<tr>
								<td width="100%">
									<table width="100%" cellspacing="0" cellpadding="1" border="1" bordercolor="#000000" style="font-family: Arial, Helvetica, sans-serif;font-style: normal; border-width: 1px;border-style: solid;border-color: #000000;color: #000000;">
										<tr>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" rowspan="2">
											MOP</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" colspan="6">CUENTAS ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" colspan="5">CUENTAS CERRADAS</td>
										</tr>
										<tr>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">CUENTAS<br/>ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">LIMITE<br/>ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">MAXIMO<br/>ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">SALDO<br/>ACTUAL<br/>ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">SALDO<br/>VENCIDO<br/>ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">PAGO A<br/>REALIZAR</td>
											
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">CUENTAS<br/>CERRADAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">LIMITE<br/>CERRADAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">MAXIMO<br/>CERRADAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">SALDO<br/>ACTUAL<br/>CERRADAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">MONTO<br/>CERRADAS</td>
										</tr>
										<logic:iterate name="autorizacionesHomeForm"
											property="respuesta.resumenCuentasPesos" id="resumenCtaPesos" indexId="numResumen">
											<%if(numResumen%2==1){ %>
												<tr>
											<%}else{%>
												<tr bgcolor="#E0E0E0">
											<%}%>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaPesos" property="mop" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaPesos" property="numeroDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaPesos" property="limiteDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaPesos" property="maximoDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaPesos" property="saldoActualDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaPesos" property="montoDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaPesos" property="pagoARealizarDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaPesos" property="numeroDeCuentasCerradas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaPesos" property="limiteDeCuentasCerradas" />
												</td>
												<td align="left" style="font-size: 7px;">
													<bean:write name="resumenCtaPesos" property="maximoDeCuentasCerradas" />
												</td>
												<td align="left" style="font-size: 7px;">
													<bean:write name="resumenCtaPesos" property="saldoActualDeCuentasCerradas" />
												</td>
												<td align="left" style="font-size: 7px;">
													<bean:write name="resumenCtaPesos" property="montoDeCuentasCerradas" />
												</td>
											</tr>
										</logic:iterate>
									</table>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</logic:notEmpty>
		
		<logic:notEmpty name="autorizacionesHomeForm"
		property="respuesta.resumenCuentasDolares">
			<br/>
			<table border="2" bordercolor="#0000" align="center" width="100%">
				<tr>
					<td width="100%">
						<table cellpadding="0" cellspacing="0"  width="100%">
							<tr>
								<td width="100%">
									<table width="100%" cellspacing="0" width="100%">
										<tr><td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: center;letter-spacing: 3px;">RESUMEN DE CREDITOS (DOLARES)</td></tr>
									</table>
								</td>
							</tr>
							<tr>
								<td width="100%">
									<table width="100%" cellspacing="0" cellpadding="1" border="1" bordercolor="#000000" style="font-family: Arial, Helvetica, sans-serif;font-style: normal; border-width: 1px;border-style: solid;border-color: #000000;color: #000000;">
										<tr>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" rowspan="2">
											MOP</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" colspan="6">CUENTAS ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" colspan="5">CUENTAS CERRADAS</td>
										</tr>
										<tr>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">CUENTAS<br/>ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">LIMITE<br/>ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">MAXIMO<br/>ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">SALDO<br/>ACTUAL<br/>ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">SALDO<br/>VENCIDO<br/>ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">PAGO A<br/>REALIZAR</td>
											
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">CUENTAS<br/>CERRADAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">LIMITE<br/>CERRADAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">MAXIMO<br/>CERRADAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">SALDO<br/>ACTUAL<br/>CERRADAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">MONTO<br/>CERRADAS</td>
										</tr>
										<logic:iterate name="autorizacionesHomeForm"
											property="respuesta.resumenCuentasDolares" id="resumenCtaDolar" indexId="numResumen">
											<%if(numResumen%2==1){ %>
												<tr>
											<%}else{%>
												<tr bgcolor="#E0E0E0">
											<%}%>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaDolar" property="mop" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaDolar" property="numeroDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaDolar" property="limiteDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaDolar" property="maximoDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaDolar" property="saldoActualDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaDolar" property="montoDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaDolar" property="pagoARealizarDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaDolar" property="numeroDeCuentasCerradas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaDolar" property="limiteDeCuentasCerradas" />
												</td>
												<td align="left" style="font-size: 7px;">
													<bean:write name="resumenCtaDolar" property="maximoDeCuentasCerradas" />
												</td>
												<td align="left" style="font-size: 7px;">
													<bean:write name="resumenCtaDolar" property="saldoActualDeCuentasCerradas" />
												</td>
												<td align="left" style="font-size: 7px;">
													<bean:write name="resumenCtaDolar" property="montoDeCuentasCerradas" />
												</td>
											</tr>
										</logic:iterate>
									</table>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</logic:notEmpty>
		
		<logic:notEmpty name="autorizacionesHomeForm"
		property="respuesta.resumenCuentasUnidadesInversion">
			<br/>
			<table border="2" bordercolor="#0000" align="center" width="100%">
				<tr>
					<td width="100%">
						<table cellpadding="0" cellspacing="0"  width="100%">
							<tr>
								<td width="100%">
									<table width="100%" cellspacing="0" width="100%">
										<tr><td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: center;letter-spacing: 3px;">RESUMEN DE CREDITOS (UNIDADES DE INVERSION)</td></tr>
									</table>
								</td>
							</tr>
							<tr>
								<td width="100%">
									<table width="100%" cellspacing="0" cellpadding="1" border="1" bordercolor="#000000" style="font-family: Arial, Helvetica, sans-serif;font-style: normal; border-width: 1px;border-style: solid;border-color: #000000;color: #000000;">
										<tr>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" rowspan="2">
											MOP</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" colspan="6">CUENTAS ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;" colspan="5">CUENTAS CERRADAS</td>
										</tr>
										<tr>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">CUENTAS<br/>ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">LIMITE<br/>ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">MAXIMO<br/>ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">SALDO<br/>ACTUAL<br/>ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">SALDO<br/>VENCIDO<br/>ABIERTAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">PAGO A<br/>REALIZAR</td>
											
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">CUENTAS<br/>CERRADAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">LIMITE<br/>CERRADAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">MAXIMO<br/>CERRADAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">SALDO<br/>ACTUAL<br/>CERRADAS</td>
											<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 7px;font-weight: bold;font-style: normal;text-align: center;">MONTO<br/>CERRADAS</td>
										</tr>
										<logic:iterate name="autorizacionesHomeForm"
											property="respuesta.resumenCuentasUnidadesInversion" id="resumenCtaUnidadInversion" indexId="numResumen">
											<%if(numResumen%2==1){ %>
												<tr>
											<%}else{%>
												<tr bgcolor="#E0E0E0">
											<%}%>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaUnidadInversion" property="mop" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaUnidadInversion" property="numeroDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaUnidadInversion" property="limiteDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaUnidadInversion" property="maximoDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaUnidadInversion" property="saldoActualDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaUnidadInversion" property="montoDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaUnidadInversion" property="pagoARealizarDeCuentasAbiertas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaUnidadInversion" property="numeroDeCuentasCerradas" />
												</td>
												<td style="font-size: 7px;">
													<bean:write name="resumenCtaUnidadInversion" property="limiteDeCuentasCerradas" />
												</td>
												<td align="left" style="font-size: 7px;">
													<bean:write name="resumenCtaUnidadInversion" property="maximoDeCuentasCerradas" />
												</td>
												<td align="left" style="font-size: 7px;">
													<bean:write name="resumenCtaUnidadInversion" property="saldoActualDeCuentasCerradas" />
												</td>
												<td align="left" style="font-size: 7px;">
													<bean:write name="resumenCtaUnidadInversion" property="montoDeCuentasCerradas" />
												</td>
											</tr>
										</logic:iterate>
									</table>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</logic:notEmpty>
		
		
		<br/>
		<table border="2" bordercolor="#0000" align="center" width="100%" >
			<tr>
				<td width="100%">
					<table cellpadding="0" cellspacing="0" width="100%">
						<tr>
							<td width="100%">
								<table width="100%" cellspacing="0">
									<tr><td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 10px;font-weight: bold;font-style: normal;text-align: center;letter-spacing: 3px;">DETALLE DE LAS CONSULTAS</td></tr>
								</table>
							</td>
						</tr>
						<tr>
							<td width="100%">
								<table width="100%" cellspacing="0" cellpadding="1" border="1" bordercolor="#000000" style="font-family: Arial, Helvetica, sans-serif;font-style: normal; border-width: 1px;border-style: solid;border-color: #000000;color: #000000;">
									<tr>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">OTORGANTE</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">FECHA DE LA CONSULTA</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">RESPONSABILIDAD</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">TIPO DE CONTRATO</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">IMPORTE</td>
										<td style="background-color: #C8C8C8;font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-weight: bold;font-style: normal;text-align: center;">TIPO DE MONEDA</td>
									</tr>
									<logic:notEmpty name="autorizacionesHomeForm"
										property="respuesta.consultas">
										<logic:iterate name="autorizacionesHomeForm"
											property="respuesta.consultas" id="consulta" indexId="numConsulta">
											<%if(numConsulta%2==1){ %>
												<tr>
											<%}else{%>
												<tr bgcolor="#E0E0E0">
											<%}%>
												<td style="font-size: 8px;">
													<bean:write name="consulta" property="nombredelOtorgante" />
												</td>
												<td style="font-size: 8px;">
													<bean:write name="consulta" property="fechadeenqueBuroregistrolaconsulta" formatKey="formato.fechas.diamesyear" />
												</td>
												<td style="font-size: 8px;">
													<bean:write name="consulta" property="indicadorTipodeResponsabilidad" />
												</td>
												<td style="font-size: 8px;">
													<bean:write name="consulta" property="tipodeContrato" />
												</td>
												<td style="font-size: 8px;">
													<bean:write name="consulta" property="importeContrato" />
												</td>
												<td style="font-size: 8px;">
													<bean:write name="consulta" property="claveMoneda" />&nbsp;
												</td>
											</tr>
										</logic:iterate>
									</logic:notEmpty>
				
									<logic:empty name="autorizacionesHomeForm" property="respuesta.consultas">
										<tr>
											<td align="center" colspan="18" >
												No existen consultas.
											</td>
										</tr>
									</logic:empty>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		</div>
		<html:hidden name="autorizacionesHomeForm" property="op"/>
		<html:hidden name="autorizacionesHomeForm" property="idSolicitud"/>
		<html:hidden name="autorizacionesHomeForm" property="hiddenHtml"/>
	</html:form>
	</body>
</html>