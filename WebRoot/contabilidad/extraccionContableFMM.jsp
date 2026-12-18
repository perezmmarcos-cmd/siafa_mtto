<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>	
<script>
	  function extraerArchivo() {
            if (!manipulaObj("cboTipoProceso,cboTipoArchivo",document.siafaForm, "V")) {
                  if(comparaFecha(siafaForm.txtFechaInicio, siafaForm.txtFechaFin,"La Fecha Fin no puede ser menor")) {
                        if (jsRequeridos("txtFechaInicio,txtFechaFin",siafaForm) || jsRequeridos("cboPeriodo",siafaForm)) {                                  
                             document.getElementById("op").value = 'generarContable'+document.getElementById("cboTipoArchivo").value;
                             document.siafaForm.submit();
                        } else {
                             alert('El Periodo o las Fechas son requeridos');
                        }
                  }
            }
      }
	  
	 function extraerArchivoSci() {
            if (!manipulaObj("cboTipoProceso,cboTipoArchivo",document.siafaForm, "V")) {
                  if(comparaFecha(siafaForm.txtFechaInicio, siafaForm.txtFechaFin,"La Fecha Fin no puede ser menor")) {
                        if (jsRequeridos("txtFechaInicio,txtFechaFin",siafaForm) || jsRequeridos("cboPeriodo",siafaForm)) {   
                        	
                        	if(document.getElementById("cboTipoProceso").value == 21 || document.getElementById("cboTipoProceso").value == 22 || document.getElementById("cboTipoProceso").value == 23 ||
										document.getElementById("cboTipoProceso").value == 24){
								         alert("se generará el archivo");
			                        	 document.getElementById("op").value = 'generarSciMapeado'+document.getElementById("cboTipoArchivo").value;
			                             document.siafaForm.submit();
							}else{
										 alert("se generará el archivo");
			                        	 document.getElementById("op").value = 'generarSci'+document.getElementById("cboTipoArchivo").value;
			                             document.siafaForm.submit();
								
							}
                             
                             
                             
                        } else {
                             alert('El Periodo o las Fechas son requeridos');
                        }
                  }
            }
      }
	  
	 	  /*  guarda en bitacora la informacion que se generarara en el txt */
	  function jsGuardarPeriodoSci() {
	 		alert("Guardar Poliza..");  
 			if(!confirm("¿Deseas guardar el nuevo archivo de SCI? ")){
 				return;
 			}else{
				if (!manipulaObj("cboTipoProceso",document.siafaForm, "V")) {
					if(comparaFecha(siafaForm.txtFechaInicio, siafaForm.txtFechaFin,"La Fecha Fin no puede ser menor")) {
						if (jsRequeridos("cboPeriodo",siafaForm)) {
							
							cobranza.getValidaPeriodo(document.getElementById("cboTipoProceso").value,function(result){
								if(result == 0){
									jsValida1();
								}else if(result == 2){
									jsValida2();
								}else if(result == 1){
									alert("genera el txt antes de guardar");
								}
							});
						}else {
							alert('El Periodo es requerido');
					     }
					}
		}
		}		
	}
	 	  
	  function jsValida1(){
		 	cobranza.getIdPeriodoSci(document.getElementById("cboPeriodo").value,function(resul){
			if(resul == 3){
				alert("No puedes generar periodos anteriores");
			}
			if(resul == 4){
				document.getElementById("op").value = 'guardarPeriodo';
				mostrarMascara();
				document.siafaForm.submit();							
			}
			if(resul == 5){
				alert("se tiene que seleccionar el periodo secuencialmente");
			}
			
		});
	  }
	  
	  function jsValida2(){
			cobranza.getIdPeriodoSci(document.getElementById("cboPeriodo").value,function(resul){
			if(resul == 3){
				alert("No puedes generar periodos anteriores");
			}
			if(resul == 4){
				document.getElementById("op").value = 'guardarPeriodo';
				mostrarMascara();
				document.siafaForm.submit();							
			}
			if(resul == 5){
				alert("se tiene que seleccionar el periodo secuencialmente");
			}
			
		});
	  }
	  
	  function jsGenerarArchivo() {
		  		
				if (!manipulaObj("cboTipoProceso",document.siafaForm, "V")) {
					if(comparaFecha(siafaForm.txtFechaInicio, siafaForm.txtFechaFin,"La Fecha Fin no puede ser menor")) {
						if (jsRequeridos("cboPeriodo",siafaForm)) {
							
							cobranza.getValidaPeriodo(document.getElementById("cboTipoProceso").value,function(result){
								if(result == 2)
								{
									alert("guarda SCI, antes de exportar");
								}else{
									alert("se generará el archivo");
									mostrarMascara();
									if(document.getElementById("cboTipoProceso").value == 21 || document.getElementById("cboTipoProceso").value == 22 || document.getElementById("cboTipoProceso").value == 23 ||
												document.getElementById("cboTipoProceso").value == 24){
										document.getElementById("op").value = 'generarArchivoMapeadoSci';
									}else{
										document.getElementById("op").value = 'generarArchivo';
									}
									document.siafaForm.submit();
								}
							});
							
						}else {
							alert('El Periodo es requerido');
					     }
					}
			  	}
		}
	  
	  
	function jsValidaProceso(cboProcesos){
		var cboTrans = document.getElementById("cboTransaccion");
		dwr.util.removeAllOptions(cboTrans.id);
		catalogos.getTransacciones(cboProcesos.value,
			function(dwrs){
				fillClaveDescripcionSelect(dwrs, cboTrans.id);
			}
		);
	}
	
	function jsValidaBanco(cboBanco){
		var cboTipoCobro = document.getElementById("cboTipoCobro");
		if (cboBanco.value == 69){
			cboTipoCobro.style.visibility = 'visible';
		} else {
			cboTipoCobro.style.visibility = 'hidden';
		}
	}
	
	function jsCarga() {
	}

	function jsLimpiar(){
		var cajaDeTexto;
		cajaDeTexto = document.getElementById("txtContrato");
		cajaDeTexto.value = "";
		cajaDeTexto = document.getElementById("txtFechaInicio");
		cajaDeTexto.value = "";
		cajaDeTexto = document.getElementById("txtFechaFin");
		cajaDeTexto.value = "";
		cajaDeTexto = document.getElementById("mensaje");
		cajaDeTexto.value = "";
		combo = document.getElementById("consumoComercialCombo");
		combo.selectedIndex = "";
		combo = document.getElementById("cveTipoPersnoa");
		combo.selectedIndex = "";
		combo = document.getElementById("cboPeriodo");
		combo.selectedIndex = "";
		combo = document.getElementById("cboTipoProceso");
		combo.selectedIndex = "";
		combo = document.getElementById("cboTransaccion");
		combo.selectedIndex = "";
		combo = document.getElementById("cboBanco");
		combo.selectedIndex = "";
		combo = document.getElementById("cboTipoCobro");
		combo.selectedIndex = "";
		combo = document.getElementById("cboTipoArchivo");
		combo.selectedIndex = "";
	}
	
	function jsElijePersona(){
		var cboConsumo=document.getElementById("consumoComercialCombo").value;
		if(cboConsumo == 1){
			document.siafaForm.cveTipoPersnoa.options[2] = null;
		}
    	if(cboConsumo == 2){
            document.getElementById("op").value = "init";
            document.siafaForm.submit();
		}
	}
	
</script>

<html:form method="POST" action="/extraccionContableFMM">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td>
				<table align="center" width="85%">
					<tr>
						<td>
							<fieldset
								style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
								<legend>
									Datos Contrato
								</legend>
								<table>
									<tr>
										<td width="100px">
											&nbsp;
										</td>

										<td class="datos">
											Propietario:
										</td>
										<td>
											&nbsp;
										</td>
										<td colspan="5" class="datos">
											FINANMADRID
											<html:hidden property="cboCartera" styleId="cboCartera" value="1"/>
										</td>
										<td>
											&nbsp;
										</td>
										
										<td align="left" class="datos" width="80px">
										Tipo Cartera:
										</td>
										<td align="left" nowrap="nowrap" width="150px">
											<html:select property="consumoComercialCombo" styleId="consumoComercialCombo" styleClass="datos" onchange="jsElijePersona();">
												<html:option key="seleccionar" value=""></html:option>
		                						<html:optionsCollection property="consmoComercialList" label="descripcion" value="clave"/>
		                					</html:select>
										</td>
										
										<td align="left" class="datos" width="80px">
										Tipo Persona:
										</td>
										<td align="left" nowrap="nowrap" width="150px">
											<html:select property="cveTipoPersnoa" styleId="cveTipoPersnoa"  styleClass="datos">
												<html:option key="seleccionar" value=""></html:option>
		                						<html:optionsCollection property="tipoPersonaList" label="descripcion" value="clave"/>
		                					</html:select>
										</td>
										<td class="datos">
											<bean:message key="ProcesosContables.contrato" />
										</td>
										<td>
											&nbsp;
										</td>
										<td>
											<html:text property="txtContrato" styleId="txtContrato" size="17" 
												styleClass="datosTxtEntrada" />
										</td>
										<td>
											&nbsp;
										</td>
									</tr>
								</table>
							</fieldset>
						</td>
					</tr>
					<tr>
						<td>
							&nbsp;
						</td>
					</tr>
					<tr>
						<td>
							<fieldset
								style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
								<legend>
									Periodo Contable
								</legend>
								<table>
									<tr>
										<td width="100px">
											&nbsp;
										</td>
										<td class="datos">
											<bean:message key="ProcesosContables.periodo" />
										</td>
										<td>
											&nbsp;
										</td>
										<td>
											<html:select property="cboPeriodo" styleId="cboPeriodo" styleClass="datos" >
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstPeriodos" label="descripcion" value="clave" />
											</html:select>
										</td>
										<td class="datos">
											<bean:message key="ProcesosContables.fechaInicio" />
										</td>
										<td>
											&nbsp;
										</td>
										<td>
											<html:text property="txtFechaInicio" size="16" styleId="txtFechaInicio"
												readonly="true" styleClass="datosTxtEntrada" />
											&nbsp;	
											<img
												src="<%=request.getContextPath()%>/media/images/calendar.gif"
												id="imgCalendario1" border="0" />
											<script type="text/javascript">
												Calendar.setup( {
													inputField : "txtFechaInicio",
													ifFormat : "%d/%m/%Y",
													button : "imgCalendario1"
												});
											</script>
										</td>
										<td>
											&nbsp;
										</td>
										<td class="datos">
											<bean:message key="ProcesosContables.fechaFin" />
										</td>
										<td>
											&nbsp;
										</td>
										<td>
											<html:text property="txtFechaFin" size="16" readonly="true" styleId="txtFechaFin"
												styleClass="datosTxtEntrada" />
											<img
												src="<%=request.getContextPath()%>/media/images/calendar.gif"
												id="imgCalendario2" border="0" />
												<script type="text/javascript">
													Calendar.setup( {
														inputField : "txtFechaFin",
														ifFormat : "%d/%m/%Y",
														button : "imgCalendario2"
													});
												</script>
										</td>
									</tr>
								</table>
							</fieldset>
						</td>
					</tr>
					<tr>
						<td>
							&nbsp;
						</td>
					</tr>
					<tr>
						<td>
							<fieldset
								style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
								<legend>
									Transacciones
								</legend>
								<table>
									<tr>
										<td width="100px">
											&nbsp;
										</td>
										<td class="datos">
											<bean:message key="ProcesosContables.proceso" />
										</td>
										<td>
											&nbsp;
										</td>
										<td>
											<html:select property="cboTipoProceso" styleId="cboTipoProceso" style="Width:300px;" styleClass="datos" onchange="javaScript:jsValidaProceso(this);" >
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstProcesos" label="descripcion" value="clave" />
											</html:select>
										</td>
										<td>
											&nbsp;
										</td>
										<td class="datos">
											<bean:message key="ProcesosContables.transaccion" />
										</td>
										<td>
											&nbsp;
										</td>
										<td>
											<html:select property="cboTransaccion" styleId="cboTransaccion" style="Width:300px;" styleClass="datos" >
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstTransaccion" label="descripcion" value="clave" />
											</html:select>
										</td>
									</tr>
								</table>
							</fieldset>
						</td>
					</tr>
					<tr>
						<td>
							&nbsp;
						</td>
					</tr>
					<tr>
						<td>
							<fieldset
								style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
								<legend>
									Cobros
								</legend>
								<table>
									<tr>
										<td width="100px">
											&nbsp;
										</td>
										<td class="datos">
											<bean:message key="ProcesosContables.banco" />
										</td>
										<td>
											&nbsp;
										</td>
										<td>
											<html:select property="cboBanco" styleId="cboBanco" style="Width:160px;" styleClass="datos" onchange="javaScript:jsValidaBanco(this)">
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstBancos" label="descripcion" value="clave" />
											</html:select>
										</td>
										<td>
										</td>
											<td class="datos">
												<bean:message key="ProcesosContables.tipoCobro" />
											</td>
											<td>
												&nbsp;
											</td>
											<td colspan="9">
												<html:select property="cboTipoCobro" styleId="cboTipoCobro"  style="Width:110px;visibility:hidden;" styleClass="datos" >
													<html:option key="seleccionar" value=""></html:option>
													<html:optionsCollection property="lstTiposCobro"label="descripcion" value="clave" />
												</html:select>
											</td>
									</tr>
								</table>
							</fieldset>
						</td>
					</tr>
					<tr>
						<td>
							&nbsp;
						</td>
					</tr>
					<tr>
						<td>
							<fieldset
								style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
								<legend>
									Formato
								</legend>
								<table>
									<tr>
										<td width="100px">
											&nbsp;
										</td>
										<td class="datos">
											<bean:message key="ProcesosContables.tipoArchivo" />
										</td>
										<td>
											&nbsp;
										</td>
										<td>
											<html:select property="cboTipoArchivo" styleId="cboTipoArchivo" style="Width:120px;" styleClass="datos">
												<html:option key="seleccionar" value=""></html:option>
												<html:optionsCollection property="lstTipoArchivo" label="nombre" value="valor" />
											</html:select>
										</td>
									</tr>
								</table>
							</fieldset>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td>
				&nbsp;
			</td>
		</tr>
		<tr>
			<td width="100%" align="center">
				<table width="800px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td>
							<html:link href="javaScript:extraerArchivo()"
								styleClass="boton" styleId="btnExtraerArchivo">Extraer Archivo</html:link>
						</td>
						<td>
							<html:link href="javaScript:jsLimpiar()"
								styleClass="boton" styleId="btnLimpiar">Limpiar</html:link>
						</td>
						<td>
							<html:link href="javaScript:extraerArchivoSci()"
								styleClass="boton" styleId="btnExtraerArchivoSci">Consultar Poliza</html:link>
						</td>
						<td>
							<html:link href="javaScript:jsGuardarPeriodoSci()"
								styleClass="boton" styleId="btnGuardarPeriodo">Guardar Poliza</html:link>
						</td>
						<td>
							<html:link href="javaScript:jsGenerarArchivo()"
								styleClass="boton" styleId="btnGenerarArchivo">Generar Poliza</html:link>
						</td>																		
					</tr>
					<tr>
							<td colspan="6">
									<bean:write name="siafaForm" property="mensaje" />
							</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<html:hidden property="mensaje" styleId="mensaje"/>
	<html:hidden property="op" styleId="op"/>
	
</html:form>
