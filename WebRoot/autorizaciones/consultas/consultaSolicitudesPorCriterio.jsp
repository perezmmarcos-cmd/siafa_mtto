<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>

<script type="text/javascript">
	function jsAccion(idProsOper, idPersona, tipoPersona, rfc, opcion) {
		document.getElementById('solicitud.cliente.idProsOper').value = strTrim(idProsOper);
		document.getElementById('solicitante.idPersona').value = strTrim(idPersona);
		document.getElementById('solicitante.tipoPersona').value = tipoPersona;
		document.getElementById('solicitante.id.rfc').value = rfc;
		document.getElementById('solicitante.id.tipoSolicitante').value = 'TITULAR'; 
		autorizacionesHomeForm.op.value = 'Editar';
		mostrarMascara();
		autorizacionesHomeForm.submit();
	}
	function jsConsultar() {
	
	
				if(
				document.getElementById("solicitudAsignadaBean.solicitudBean.idProsOper").value == "" &&
				document.getElementById("estatusSelect").value == 0 &&
				document.getElementById("oficinasSelect").value == 0 &&
				
				document.getElementById("datosPerNivel").value == 0 &&
				document.getElementById("perfilesSelect").value == 0 &&
				
				document.getElementById("solicitudAsignadaBean.solicitudBean.clienteBean.nombre").value == "" &&
				document.getElementById("solicitudAsignadaBean.solicitudBean.clienteBean.paterno").value == "" &&
				document.getElementById("solicitudAsignadaBean.solicitudBean.clienteBean.materno").value == "" &&
				
				document.getElementById("solicitudAsignadaBean.solicitudBean.prescriptorBean.nombre").value == "" &&
				document.getElementById("solicitudAsignadaBean.solicitudBean.prescriptorBean.paterno").value == "" &&
				document.getElementById("solicitudAsignadaBean.solicitudBean.prescriptorBean.materno").value == "" &&
				document.getElementById("fechaInicial").value == "" &&
				document.getElementById("fechaFinal").value == ""
				){
				
						alert("Se requiere la captura de algun campo para realizar la consulta.");			
						
				 }else{
				 		document.getElementById("solicitud.cliente.idProsOper").value = strTrim(document.getElementById("solicitud.cliente.idProsOper").value);
						autorizacionesHomeForm.op.value = 'Consultar';
						mostrarMascara();
						autorizacionesHomeForm.submit();
				 }
		
		
		
	}
	
	function jsExportarExcel(){
		if(validarRangoExcel()){
			autorizacionesHomeForm.op.value = "Exportar xls";
			autorizacionesHomeForm.submit();
		}else{

		}
	}
	
	function validarRango(){
		return validaRangoFechas(document.getElementById('fechaInicial'), document.getElementById('fechaFinal'), document.getElementById('fechaActual'))
	}

	function validarRangoExcel(){
		fechaInicial = document.getElementById('fechaInicial');
		fechaFinal = document.getElementById('fechaFinal');
		fechaActual = document.getElementById('fechaActual');
		fechaActual.value = getDate();
		//alert('Valores de fecha: Inicial '+fechaInicial.value+' Final '+fechaFinal.value+' Actual '+fechaActual.value);
		if(fechaInicial.value != '' && fechaFinal.value == ''){
			alert("Rango de fecha incorrecto, favor de indicar fecha final.")
			return false;
		}
		if(fechaFinal.value != '' && fechaInicial.value == ''){
			alert("Rango de fecha incorrecto, favor de indicar fecha inicial")
			return false;
		}
		if(fechaFinal.value == '' && fechaInicial.value == ''){
			alert("Rango de fecha incorrecto, favor de indicar fecha final y fecha inicial")
			return false;
		}
		if(fechaFinal.value != '' && fechaInicial.value != ''){
			if(!((booComparaFecha(fechaInicial,fechaActual))&&(booComparaFecha(fechaFinal,fechaActual )))){
				alert("Rango de fecha incorrecto, no puede incluir fechas mayores al día actual.")
				fechaInicial.value='';
				fechaFinal.value='';
				return false;
			}
			if(!(booComparaFecha(fechaInicial,fechaFinal))){
				alert("Rango de fecha incorrecto, fecha final debe ser mayor ó igual que fecha inicial.")
				fechaFinal.value='';
				return false;
			}
			return true;
		}
	}
		
	//return validaRangoFechas(document.getElementById('fechaInicial'), document.getElementById('fechaFinal'), document.getElementById('fechaActual'))
	
	function jsLimpiar() {
		var cajaDeTexto, combo;
		// Busqueda por Solicitud
		cajaDeTexto = document.getElementById("fechaInicial");
		cajaDeTexto.value = "";
		cajaDeTexto = document.getElementById("fechaFinal");
		cajaDeTexto.value = "";
		cajaDeTexto = document.getElementById("solicitudAsignadaBean.solicitudBean.idProsOper");
		cajaDeTexto.value = "";
		combo = document.getElementById("estatusSelect");
		combo.selectedIndex = "";
		combo = document.getElementById("oficinasSelect");
		combo.selectedIndex = "";		
		// Busqueda por Operador
		combo = document.getElementById("datosPerNivel");		
		combo.selectedIndex = 0;
		combo = document.getElementById("perfilesSelect");
		combo.selectedIndex = 0;
		
		// Busqueda por Cliente
		cajaDeTexto = document.getElementById("nombre");
		cajaDeTexto.value = "";
		cajaDeTexto = document.getElementById("paterno");
		cajaDeTexto.value = "";
		cajaDeTexto = document.getElementById("materno");
		cajaDeTexto.value = "";
		// Busqueda por Prescriptor
		cajaDeTexto = document.getElementById("nombrePrescriptor");
		cajaDeTexto.value = "";
		cajaDeTexto = document.getElementById("paternoPrescriptor");
		cajaDeTexto.value = "";
		cajaDeTexto = document.getElementById("maternoPrescriptor");
		cajaDeTexto.value = "";
		return false;
	}
	function jsCarga() {
		// Metodo que se ejecuta al inicializar la carga de la pagina
	}
	function jsDetalleSolicitud(idProsOper) {
		document.getElementById('solicitud.cliente.idProsOper').value = idProsOper;
		autorizacionesHomeForm.op.value = "Editar";
		autorizacionesHomeForm.submit();
	}
</script>
<html:form method="POST" action="/consultaSolicitudesPorCriterio">
	<table align="center" width="100%" cellspacing="0" cellpadding="0" border="0">
		<tr>
			<td align="center" class="SubTit" colspan="2">
				<bean:message key="Autorizaciones.Titulo_ConsultasPorCriterio" />
			</td>
		</tr>
		<tr>
			<td height="8px" colspan="2"/>
		</tr>
		<tr class="pestana" align="center">
			<td width="15px">
			</td>
			<td>
				<table width="100%">
					<tr>
						<td align="left">
							<table width="100%" cellspacing="0" cellpadding="0" border="0">
								<tr>
									<td align="left" class="SubTit" width="100%">
										Busqueda por Solicitud
									</td>
								</tr>
								<tr>
									<td height="8px">
									</td>
								</tr>
								<tr>
									<td>
										<table align="left">
											<tr>
												<td class="datos" align="left" width="10%">
													Num. Solicitud
												</td>
												<td align="left" width="20%">
													<nested:text
														property="solicitudAsignadaBean.solicitudBean.idProsOper" styleClass="input-upper" size="7"
														maxlength="6"
														onkeypress="jsValidaEnter('Consultar'); return KeyPressNum(0,0,this)"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>
												<td class="datos" align="right" width="10%">
													Estatus
												</td>
												<td align="left" width="30%">
													<nested:select
														property="solicitudAsignadaBean.solicitudBean.estatusId"
														styleId="estatusSelect">
														<nested:optionsCollection label="descripcion"
															value="cveStatus" property="estatusList" />
													</nested:select>
												</td>
												<td class="datos" align="right" width="10%">
													Oficina
												</td>
												<td align="left" width="30%">
													<nested:select
														property="solicitudAsignadaBean.solicitudBean.prescriptorBean.oficinaId"
														styleId="oficinasSelect">
														<nested:optionsCollection label="nombre" value="valor"
															property="oficinasList" />
													</nested:select>
												</td>
											</tr>
											<tr>
												<td align="left">
													<table align="left" width="120px">
														<tr>
															<td class="datos" align="left" >
																Fecha Captura: 
															</td>
														</tr>
													</table>
												</td>
												<td align="left" colspan="3">
													<table align="left" width="480px">
														<tr>
															<td class="datos" align="left" width="10%">
																Inicial
															</td>
															<td align="left" width="15%">
																<nested:text styleClass="input-upper"
																	property="solicitudAsignadaBean.solicitudBean.fechaEntrada" styleId="fechaInicial"
																	size="13" readonly="true" />
															</td>
															<td align="left" width="5%">
																<a
																	href="javascript:MuestraCalendario(autorizacionesHomeForm.fechaInicial,'<%=request.getContextPath()%>/general/','false')">
																	<img name="imgFechaInicial" alt="Indicar la fecha"
																		align="middle" border="0"
																		src="<%=request.getContextPath()%>/images/calendar.gif" />
																</a>
															</td>
															<td class="datos" align="left" width="10%">
																Final
															</td>
															<td align="left" width="15%">
																<nested:text styleClass="input-upper"
																	property="solicitudAsignadaBean.solicitudBean.fechaFinal" styleId="fechaFinal" size="13"
																	readonly="true" />
															</td>
															<td align="left" width="5%">
																<a
																	href="javascript:MuestraCalendario(autorizacionesHomeForm.fechaFinal,'<%=request.getContextPath()%>/general/','false')">
																	<img name="imgFechaInicial" alt="Indicar la fecha"
																		align="middle" border="0"
																		src="<%=request.getContextPath()%>/images/calendar.gif" />
																</a>
															</td>
														</tr>
													</table>
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr>
									<td height="8px" ></td>
								</tr>
								<tr>
									<td align="left" class="SubTit" >
										Busqueda por Operador
									</td>
								</tr>
								<tr>
									<td height="8px" >
									</td>
								</tr>
								<tr>
									<td>
										<table align="left">
											<tr>
												<td class="datos" align="left">
													Operador
												</td>
												<td align="left" colspan="2">
													<nested:select
														property="solicitudAsignadaBean.operadorBean.idDatosPerNivel"
														styleId="datosPerNivel">
														<nested:optionsCollection label="nombre" value="valor"
															property="operadoresList" />
													</nested:select>
												</td>
												<td align="left" colspan="3">
													<table align="left" cellpadding="2">
														<tr>
															<td class="datos" align="left">
																Perfil
															</td>
															<td align="left">
																<nested:select property="solicitudAsignadaBean.operadorBean.cvePerfil" styleId="perfilesSelect">
																	<nested:optionsCollection label="descripcion" value="cvePerfil" property="perfilesList" />
																</nested:select>
															</td>
														</tr>
													</table>
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr>
									<td height="8px" ></td>
								</tr>
								<tr>
									<td align="left" class="SubTit" >
										Búsqueda por Cliente
									</td>
								</tr>
								<tr>
									<td height="8px" ></td>
								</tr>
								<tr>
									<td class="titulo-detalle" align="left" >
										<table>
											<tr>
												<td class="datos" align="left">
													Nombre o Raz&oacute;n Social
												</td>
												<td>
													<nested:text
														property="solicitudAsignadaBean.solicitudBean.clienteBean.nombre"
														styleId="nombre" size="15" maxlength="15" title="Nombre"
														styleClass="input-upper"
														onkeypress="jsValidaEnter('Consultar'); keyPressStr2(0);" 
														onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
												</td>
												<td class="datos" align="left">
													Paterno (Físicas)
												</td>
												<td>
													<nested:text
														property="solicitudAsignadaBean.solicitudBean.clienteBean.paterno"
														styleId="paterno" size="15" maxlength="15" title="Paterno"
														styleClass="input-upper"
														onkeypress="jsValidaEnter('Consultar'); keyPressStr3(0)"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>
												<td class="datos" align="left">
													Materno (Físicas)
												</td>
												<td>
													<nested:text
														property="solicitudAsignadaBean.solicitudBean.clienteBean.materno"
														styleId="materno" size="15" maxlength="15" title="Materno"
														styleClass="input-upper"
														onkeypress="jsValidaEnter('Consultar'); keyPressStr3(0)"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr>
									<td height="8px"  />
								</tr>
								<tr>
									<td class="SubTit" align="left" >
										Búsqueda de Prescriptor
									</td>
								</tr>
								<tr>
									<td height="8px"  />
								</tr>
								<tr>
									<td class="titulo-detalle" align="left" >
										<table>
											<tr>
												<td class="datos" align="left">
													Nombre o Raz&oacute;n Social
												</td>
												<td align="left">
													<nested:text
														property="solicitudAsignadaBean.solicitudBean.prescriptorBean.nombre"
														styleId="nombrePrescriptor" styleClass="input-upper"
														title="Nombre Prescriptor" size="15" maxlength="15"
														onkeypress="jsValidaEnter('Consultar'); keyPressStr2(1);"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>
												<td class="datos" align="left">
													Paterno (Fisicas)
												</td>
												<td align="left">
													<nested:text
														property="solicitudAsignadaBean.solicitudBean.prescriptorBean.paterno"
														styleId="paternoPrescriptor" styleClass="input-upper"
														title="Apeido Paterno Prescriptor" size="15"
														maxlength="15"
														onkeypress="jsValidaEnter('Consultar'); keyPressStr2(1);"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>
												<td class="datos" align="left">
													Materno (Fisicas)
												</td>
												<td align="left">
													<nested:text
														property="solicitudAsignadaBean.solicitudBean.prescriptorBean.materno"
														styleId="maternoPrescriptor" styleClass="input-upper"
														title="Apeido Materno Prescriptor" size="15"
														maxlength="15"
														onkeypress="jsValidaEnter('Consultar'); keyPressStr2(1);"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr>
									<td height="25px"></td>
								</tr>
								<tr>
									<td>
										<table width="20%">
											<tr>
												<td align="left">
													<html:link href="javaScript:jsConsultar();"
														styleClass="boton" styleId="Consultar">Consultar</html:link>
												</td>
												<td align="left">
													<html:link action="consultaSolicitudesPorCriterio"
														onclick="return jsLimpiar();" styleClass="boton">Limpiar</html:link>
												</td>
												<nested:notEmpty name="autorizacionesHomeForm" property="solicitudesList">
													<td align="left">
														<html:link href="javaScript:jsExportarExcel();"
															styleClass="boton" styleId="Exportar">Exportar</html:link>
													</td>
												</nested:notEmpty>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td align="left">
							<display:table uid="catSolicitudes" id="solicitud" 
								name="autorizacionesHomeForm.solicitudesList" partialList="true"
								size="autorizacionesHomeForm.attPagCatSolicitudes.maxRows"
								pagesize="${autorizacionesHomeForm.attPagCatSolicitudes.pageSize}"
								requestURI="/consultaSolicitudesPorCriterio.do"
								class="EstiloFM"  style="Width: 100%;">
								<display:column title="Solicitud" headerClass="hd11" style="Width:5%;">
									<nested:write name="solicitud" property="cliente.idProsOper" />
								</display:column>
								<display:column title="Fecha Captura" headerClass="hd11" style="Width:11%;">
									<nested:write name="solicitud" property="fechaCaptura" formatKey="formato.fecha_tiempo"/>
							    </display:column>
							    <display:column title="Fecha Asignación" headerClass="hd11" style="Width:11%;">
									<nested:write name="solicitud" property="fechaEntrada" formatKey="formato.fecha_tiempo"/>
							    </display:column>							    
								<display:column title="Cliente" headerClass="hd11" style="Width:25%; text-align: left;">
									<nested:write name="solicitud" property="cliente.nombreCompletoN" />
								</display:column>
								<display:column title="Prescriptor"  headerClass="hd11" style="Width:15%; text-align: left;">
									${solicitud.cliente.prospectoOperaciones.datosPerNiveles.nombreCompletoN}
								</display:column>
								<display:column title="Asesor"  headerClass="hd11" style="Width:15%; text-align: left;">
									<nested:write name="solicitud" property="asesor.nombreCompletoN"/>
								</display:column>
								<display:column title="Importe Financiado" headerClass="hd11" style="Width:7%; text-align: right;">
									<nested:write name="solicitud" property="monto" format="$###,##0.00"/>									
								</display:column>
								<display:column title="Oficina" headerClass="hd6" style="Width:8%; text-align: center;">
									<nested:write name="solicitud" property="oficina.nombreCompletoN"/>
								</display:column>
								
								<c:if test="${solicitud.tipoRevision == 'NUEVA' }" >
								<display:column title="Estatus Solicitud" headerClass="hd6" style="Width:9%; text-align: center;">
									${solicitud.cliente.prospectoOperaciones.catStatusOperacion.descripcion}
								</display:column>
								</c:if>
								
								<c:if test="${solicitud.tipoRevision == 'VIEJA' }" >
								<display:column title="Estatus Solicitud" headerClass="hd6" style="Width:9%; text-align: center;" class="LabelVerde">
									${solicitud.cliente.prospectoOperaciones.catStatusOperacion.descripcion}
								</display:column>
								</c:if>
								
								<display:column title="Tipo Solicitud" headerClass="hd6" style="Width:9%; text-align: center;">
									<nested:write name="solicitud" property="marcaReestructura"/>
								</display:column>
								
								<logic:equal name="autorizacionesHomeForm" property="mostrarRepetitivos"  value="ACTIVO">
								<logic:equal name="autorizacionesHomeForm" property="mostrarRepetitivosPerfil"  value="ACTIVO">
								
									<c:if test="${solicitud.repetitivo == null }" >
									<display:column title="Repet" headerClass="hd6" style="Width:9%; text-align: center;">
										
									</display:column>
									</c:if>
									
									<c:if test="${solicitud.repetitivo != null }" >
								  	<display:column title="Repet" headerClass="hd6" style="Width:9%; text-align: center;" class="LabelMorado">
										SI
									</display:column>
									</c:if>
									
									<c:if test="${solicitud.buenPerfil == null }" >
									<display:column title="BuenP" headerClass="hd6" style="Width:9%; text-align: center;">
										
									</display:column>
									</c:if>
									
									<c:if test="${solicitud.buenPerfil != null }" >
								  	<display:column title="BuenP" headerClass="hd6" style="Width:9%; text-align: center;" class="LabelMorado">
										SI
									</display:column>
									</c:if>
									
								</logic:equal>
								</logic:equal>
								
								
							    <display:column title="Detalle" headerClass="hd1IAction"  style="Width:5%;">
				    				<html:link href="javaScript:jsAccion('${solicitud.cliente.idProsOper}','${solicitud.cliente.idPersona}','${solicitud.cliente.tp}','${solicitud.cliente.rfc}','Editar')">
				    					<img src="../media/images/modificar.gif" alt="Detalle" width="18px" height="12px"/>							    		
				    				</html:link>
				    			</display:column>
							</display:table>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<html:hidden property="fechaActual" value="" styleId="fechaActual" />
	<html:hidden name="autorizacionesHomeForm" property="op" styleId="op" />
	<nested:hidden name="autorizacionesHomeForm" property="solicitud.cliente.idProsOper" styleId="solicitud.cliente.idProsOper"/>
	<nested:hidden name="autorizacionesHomeForm" property="solicitante.idPersona" styleId="solicitante.idPersona"/>
	<nested:hidden name="autorizacionesHomeForm" property="solicitante.tipoPersona" styleId="solicitante.tipoPersona"/>
	<nested:hidden name="autorizacionesHomeForm" property="solicitante.id.rfc" styleId="solicitante.id.rfc"/>
	<nested:hidden name="autorizacionesHomeForm" property="solicitante.id.tipoSolicitante" styleId="solicitante.id.tipoSolicitante"/>
</html:form>