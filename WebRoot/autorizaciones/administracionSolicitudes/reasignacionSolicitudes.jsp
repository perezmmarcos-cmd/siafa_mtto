<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<script type="text/javascript">
	function jsAccion(idProsOper, idPersona, tipoPersona, rfc, opcion) {
		document.getElementById('solicitud.cliente.idProsOper').value = idProsOper;
		document.getElementById('solicitante.idPersona').value = idPersona;
		document.getElementById('solicitante.tipoPersona').value = tipoPersona;
		document.getElementById('solicitante.id.rfc').value = rfc;
		document.getElementById('solicitante.id.tipoSolicitante').value = 'TITULAR';
		autorizacionesHomeForm.op.value = opcion;
		autorizacionesHomeForm.submit();
	}
	function jsConsultar() {		
		autorizacionesHomeForm.op.value = 'Consultar';
		mostrarMascara();		 
		autorizacionesHomeForm.submit();		
	}
	function jsCarga(){
		//Agregar codigo aqui para inicializar objetos o metodos al cargar la pagina.		 
	}
	function jsMuestraControlesReasignacion(){
		// Muestra los controles de reasignacion
		if(checkSeleccionados(autorizacionesHomeForm,"seleccionada"))
			document.getElementById("ctrlsReasignacion").style.visibility = "visible";
		else
			alert('Debe seleccionar al menos una solicitud');
		return false;
	}
	
	function jsReseteaControlesReasignacion(){
		// Se ocultan los controles de Reasignacion
		document.getElementById("ctrlsReasignacion").style.visibility = "hidden";
		// Se desconfirman todas las cajas de confirmacion de las solicitudes		
		for(var i = 0; i < autorizacionesHomeForm.length; i++)		
			if(autorizacionesHomeForm.elements[i].name == "seleccionada")
				autorizacionesHomeForm.elements[i].checked = false;
		// Se deseleccionan todas las opciones del selector oculto de solicitudes
		var solicitudes = document.getElementById("selSolicitudes");		  
		for (i = 0; i < solicitudes.length; i++)
			solicitudes.options[i].selected = false;	
		return false;
	}
	function jsAlternarConfirmacionSolicitudes(confirmacion){
		// Se alternan las confirmaciones de todas las cajas de confirmacion de las solicitudes
		for(var i = 0; i < autorizacionesHomeForm.length; i++)		
			if(autorizacionesHomeForm.elements[i].name == "seleccionada")
				autorizacionesHomeForm.elements[i].checked = confirmacion;
		// Se alternan tambien si estan o no seleccionadas todas las opciones del selector oculto 
		var solicitudes = document.getElementById("selSolicitudes");		  
		for (i = 0; i < solicitudes.length; i++)
			solicitudes.options[i].selected = confirmacion;		
	}
	function jsGuardar(){
		if(checkSeleccionados(autorizacionesHomeForm,"seleccionada")){
			autorizacionesHomeForm.op.value = 'Guardar';
			mostrarMascara();
			autorizacionesHomeForm.submit();			
		}else {
			alert('Debe seleccionar al menos una solicitud');
		}
	}
	function jsConfirmarSolicitud(cajaConfirmacion){
		if(!cajaConfirmacion.checked) 
			document.getElementById('chkBxTodasSel').checked = false;
		// Seleccionamos o Deseleccionamos la opcion equivalente del selector oculto
		// segun si la solicitud esta confirmada o no en la tabla		
		var solicitudes = document.getElementById("selSolicitudes");				  
		for (var i = 0; i < solicitudes.length; i++){
			var solicitud = solicitudes.options[i];
			if(solicitud.text == cajaConfirmacion.value){
				solicitud.selected = cajaConfirmacion.checked;
				return;
			}
		}
	}
</script>
<html:form method="POST" action="/reasignacionSolicitudes">
	<table align="center" width="100%">
		<tr class="pestana" align="center">
			<td>
				<table width="100%">
					<tr>
						<td align="center" class="SubTit" colspan="3">
							<bean:message key="Autorizaciones.ReasignacionSolicitud.Titulo"/>
						</td>
						<td/>
					</tr>
					<tr>
						<td height="8px" colspan="3"/>
					</tr>					
					<tr>
						<td width="20%" align="left" class="SubTit">
							Ejecutivo:
						</td>
						<td width="2"></td>
						<td width="78%" align="left" class="SubTit">
							Consulta de Solicitudes
						</td>
						<td/>
					</tr>
					<tr>
						<td height="8px" colspan="3"/>
					</tr>
					<tr>
						<td valign="top" align="left" >							
							<html:select size="30" property="operadorBean.idDatosPerNivel" styleId="analistasSel" styleClass="input-upper" onclick="javaScript:jsConsultar();">
						    	<html:optionsCollection label="nombre" value="valor" property="analistasList"/>
						    </html:select>
						</td>						
						<td></td>
						<td valign="top" align="left">
							<table>
								<tr>
									<td align="left">
										<html:link action="/reasignacionSolicitudes" styleClass="boton" styleId="btnReasignar" onclick="return jsMuestraControlesReasignacion();">Reasignar</html:link>										
									</td>
									<td align="left">
										<div style="visibility:hidden;" id="ctrlsReasignacion">
											<table>
												<tr>
													<td align="center">
														<html:select property="analistaReasignacionBean.idDatosPerNivel" styleId="analistasReasignacionSel" styleClass="input-upper">
													    	<html:optionsCollection label="nombre" value="valor" property="analistasReasingacionList"/>
													    </html:select>
													</td>
													<td align="left">
														<html:link href="javaScript:jsGuardar()" styleClass="boton" styleId="Guardar">Aceptar</html:link>
													</td>
													<td align="left">
														<html:link action="/reasignacionSolicitudes" styleClass="boton" onclick="return jsReseteaControlesReasignacion();">Cancelar</html:link>
													</td>
												</tr>
											</table>
										</div>
									</td>
								</tr>
								<tr>
									<td valign="top" align="left" colspan="2">
											<display:table uid="catSolicitudes" id="solicitud"
												name="autorizacionesHomeForm.attPagCatSolicitudes.elementList"
												partialList="true"
												size="autorizacionesHomeForm.attPagCatSolicitudes.maxRows"
												pagesize="${autorizacionesHomeForm.attPagCatSolicitudes.pageSize}"
												sort="external" class="EstiloFM"
												requestURI="/reasignacionSolicitudes.do">
												<display:column
													title="<input type='checkbox' name='seleccionada' id='chkBxTodasSel' onclick='jsAlternarConfirmacionSolicitudes(this.checked);'/>"
													headerClass="hd1IAction">
													<html:checkbox name="solicitud" property="seleccionada"
														value="${solicitud.cliente.idProsOper}"
														onclick="jsConfirmarSolicitud(this);" />
												</display:column>
												<display:column title="Solicitud" style="Width:100px;" headerClass="hd11">
													<nested:write name="solicitud" property="cliente.idProsOper" />
												</display:column>
												<display:column title="Fecha" 
												                style="Width:175px;" headerClass="hd11">
													            <nested:write name="solicitud"
														        property="cliente.prospectoOperaciones.fechaEntrada"
														        formatKey="formato.fecha_tiempo" />
												</display:column>
												<display:column title="Cliente" 
													            style="Width:480px; text-align: left;" headerClass="hd11">
													            <nested:write name="solicitud"
														        property="cliente.nombreCompletoN" />
												</display:column>
												<display:column 
												               title="Prescriptor"
													           style="Width:480px; text-align: left;" headerClass="hd11">
													           <nested:write name="solicitud"
														       property="cliente.prospectoOperaciones.datosPerNiveles.nombreCompletoN" />
												</display:column>
												<display:column title="Estatus Solicitud" headerClass="hd6"
													property="cliente.prospectoOperaciones.catStatusOperacion.descripcion" 
												/>
												<display:column title="Detalle" headerClass="hd1IAction"
													style="Width:50px;">
													<html:link
														href="javaScript:jsAccion('${solicitud.cliente.idProsOper}','${solicitud.cliente.idPersona}','${solicitud.cliente.tp}','${solicitud.cliente.rfc}','Editar')">
														<img src="../media/images/modificar.gif" alt="Detalle"
															width="18px" height="12px" border="0" hspace="0"
															vspace="0" />
													</html:link>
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
	<div style="display:none;">
		<html:select property="solicitudesAReasignarArray" styleId="selSolicitudes" multiple="true">
		   	<html:optionsCollection label="cliente.idProsOper" value="cliente.idProsOper" property="attPagCatSolicitudes.elementList"/>
		</html:select>
	</div>
	<html:hidden property="op" styleId="op"/>
	<nested:hidden property="solicitud.cliente.idProsOper" styleId="solicitud.cliente.idProsOper"/>
	<nested:hidden property="solicitante.idPersona" styleId="solicitante.idPersona"/>
	<nested:hidden property="solicitante.tipoPersona" styleId="solicitante.tipoPersona"/>
	<nested:hidden property="solicitante.id.rfc" styleId="solicitante.id.rfc"/>
	<nested:hidden property="solicitante.id.tipoSolicitante" styleId="solicitante.id.tipoSolicitante"/>
</html:form>

