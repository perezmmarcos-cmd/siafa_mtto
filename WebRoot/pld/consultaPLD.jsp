<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>


<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
<title>:: FINANMADRID :: PLD</title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/procesosActivos.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>


<script>
	
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}


	function validarRango(){
		return validaRangoFechas(document.getElementById('fechaInicial'), document.getElementById('fechaFinal'), document.getElementById('fechaActual'))
	}
	
	function jsLimpiar() {
		
		document.getElementById('idProsOper').value = "";
		document.getElementById('fechaInicial').value = "";
		document.getElementById('fechaFinal').value = "";
		document.getElementById('contrato').value = "";
		document.getElementById('tipoPersona').value = ""
		comboAsigna = document.getElementById('idAsignacionSolPres').value = "";
		comboAsigna.selectedIndex ="";
		comboDatos = document.getElementById('idDatosPerNivel').value = "";
		comboDatos.selectedIndex ="";
		comboPerfil = document.getElementById('cvePerfil').value = "";
		comboPerfil.selectedIndex ="";
		comboEstatus = document.getElementById('estatusId').value = "";
		comboEstatus.selectedIndex ="";
		comboClasificacion = document.getElementById('comboClasificacion').value = "";
		comboClasificacion.selectedIndex ="";
		document.getElementById('paternoCliente').value = "";
		document.getElementById('maternoCliente').value = "";
		document.getElementById('nombreCliente').value = "";
		document.getElementById('paternoPrescriptor').value = "";
		document.getElementById('maternoPrescriptor').value = "";
		document.getElementById('nombrePrescriptor').value = "";
		document.getElementById('rfcPrescriptor').value = "";
		document.getElementById('paternoClienteB').value = "";
		document.getElementById('maternoClienteB').value = "";
		document.getElementById('nombreClienteB').value = "";
		comboOficina = document.getElementById("oficinaId");
		comboOficina.selectedIndex ="";
		document.getElementById('op').value="init";
		document.getElementById('subOp').value="init";
		document.forms[0].submit();
	}

	function jsCarga() {
		// Metodo que se ejecuta al inicializar la carga de la pagina
	}

	function jsCallSolicitudAutorizaciones(idProsOPer){
		document.getElementById('idProsOPer').value = idProsOPer;
		frmConsultaPld.op.value = "solicitudesPorCriterio";
		frmConsultaPld.subOp.value = "solicitudesPorCriterio";
		frmConsultaPld.submit();   
	}
	
	
	function jsValidarContrato(){
		
		if( document.getElementById("contrato").value != ""){
		
				var contrato = document.getElementById("contrato").value;
				cobranza.getContratoValido(contrato,function(result){
				if(result != 0)
				{
					var solicitud = result;
					document.getElementById('idProsOper').value=solicitud;
					
					}else{
						document.getElementById("contrato").value = "";
						alert("Ingrese un contrato valido, con 13 digitos!!");
					}
				});
		}
		
	}
	
	function jsValidarSolicitud(){
		if(document.getElementById("idProsOper").value == ""){
			alert("Ingrese solicitud");	
		}else{
				if(document.getElementById("idProsOper").value != null || document.getElementById("idProsOper").value != ""){
				var sol = document.getElementById("idProsOper").value;
				cobranza.getidProsOper(sol,function(result){
				if(result != 0)
				{
					var solicitud = result;
					document.getElementById('idProsOper').value=solicitud;
					document.forms[0].submit();
					
					}else{
						alert("Ingrese una solicitud valida!!");
						document.getElementById('idProsOper').value="";
					}
				});
	            }
		}
		
	}
	
	function jsConsultarPLD() {
		
		if(
				
				document.getElementById('estatusId').value == "" &&
				document.getElementById('idProsOper').value == "" &&
				document.getElementById('fechaInicial').value == "" &&
				document.getElementById('fechaFinal').value == "" &&
				document.getElementById('contrato').value == "" &&
				document.getElementById('paternoCliente').value == "" &&
				document.getElementById('maternoCliente').value == "" &&
				document.getElementById('nombreCliente').value == "" &&
				document.getElementById('paternoPrescriptor').value == "" &&
				document.getElementById('maternoPrescriptor').value == "" &&
				document.getElementById('nombrePrescriptor').value == "" &&
				document.getElementById('rfcPrescriptor').value == "" &&
				document.getElementById('paternoClienteB').value == "" &&
				document.getElementById('maternoClienteB').value == "" &&
				document.getElementById('nombreClienteB').value == ""
		){
				alert("Ingrese información en la cajas de texto.");
		}else{
				document.getElementById('op').value="consultar";
				document.getElementById("subOp").value="consultar";
				document.getElementById("idProsOper").value;
				document.getElementById("contrato").value;
				document.forms[0].submit();	
		}
		
	}
	
	
	function jsExportar(){
		
		  if(
				  
				document.getElementById('idProsOper').value == "" &&
				document.getElementById('fechaInicial').value == "" &&
				document.getElementById('fechaFinal').value == "" &&
				document.getElementById('contrato').value == "" &&
				document.getElementById('paternoCliente').value == "" &&
				document.getElementById('maternoCliente').value == "" &&
				document.getElementById('nombreCliente').value == "" &&
				document.getElementById('paternoPrescriptor').value == "" &&
				document.getElementById('maternoPrescriptor').value == "" &&
				document.getElementById('nombrePrescriptor').value == "" &&
				document.getElementById('rfcPrescriptor').value == "" &&
				document.getElementById('paternoClienteB').value == "" &&
				document.getElementById('maternoClienteB').value == "" &&
				document.getElementById('nombreClienteB').value == ""
		){
				alert("Ingrese información en la cajas de texto.");
		}else{
				document.getElementById("op").value="generarArchivo";
				document.getElementById("subOp").value="exportarConsultaPld";
				document.getElementById("idProsOper").value;
				document.getElementById("contrato").value;
				document.forms[0].submit();
		}
		

	}
	
	function jsCallValidacion(idProsOper){
		    alert("Enviar Accion a Autorizaciones PLD: solicitud.- "+idProsOper);
			document.getElementById("op").value="validacion";
			document.getElementById("subOp").value="validacion";
			
			document.getElementById("idProsOper").value = idProsOper;
			document.forms[0].submit();
	}
	
	
</script>
</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/ConsultaPldAction">
	<table align="left" width="100%"  border="0">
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
			<td align="center" class="SubTit" >
				Consultas PLD
			</td>
		</tr>

		<tr class="pestana" align="left">
			<td>
				<table width="100%">
					<tr>
						<td align="left">
							<table width="100%" cellspacing="0" cellpadding="0" border="0">
								<tr>
									<td align="left" class="SubTit" width="100%">
										Busqueda
									</td>
								</tr>
								<tr>
									<td height="8px">
									</td>
								</tr>
								<tr>
									<td>
										<table align="left" border="0">
											<tr>
							<td class="datos" align="left" width="10%">
								Num. Solicitud
								:
							</td>
							<td align="left" width="20%">
								<nested:text
									property="idProsOper"  styleClass="input-upper" size="7"
									maxlength="6"
									onblur="trimTextBox(this);eliminarDobleEspacio(this);jsValidarSolicitud();" />
							</td>
							<td class="datos" align="right" width="10%">
								Estatus
								:
							</td>
							<td align="left" width="30%">
								<nested:select property="estatusId">
									<nested:optionsCollection label="descripcion" value="cveStatus" property="estatusList" />
								</nested:select>
							</td>
							<td class="datos" align="right" width="10%">
								Oficina
								:
							</td>
							<td align="left" width="10%">
								<nested:select property="oficinaId">
									<nested:optionsCollection label="nombre" value="valor" property="oficinasList" />
								</nested:select>
							</td>
							
							<td class="datos" align="right" width="10%">
								Calificación 
								:
							</td>
							<td>
							<html:select property="comboClasificacion" styleId="comboClasificacion"> 
							<html:option value="---- Selecionar ----"></html:option>
								<html:optionsCollection property="listaOrganizaComboClasi" label="descripcion" value="clave"  />
							</html:select>
							</td>
							
									</tr>
						<tr>
												<td class="datos" align="left" width="10%">
													Contrato
													:
												</td>
												<td align="left" width="20%">
													<nested:text name="frmConsultaPld" property="contrato" styleId="contrato" styleClass="input-upper" size="20" maxlength="80" onkeypress="return KeyPressNum(0,0,this)" onblur="jsValidarContrato();" />
												</td>
													<td class="datos" align="right" width="10%">
																Fecha Inicial
																:
													</td>
				
				<td width="30%">
	                <html:text name="frmConsultaPld" property="fechaInicial" styleId="fechaInicial" readonly="true" styleClass="datosTxtEntrada" />
                <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario" border="0"/>             
	                <script type="text/javascript">
	                  Calendar.setup({
	                  inputField     :    "fechaInicial",
	                  ifFormat       :    "%d/%m/%Y",
	                  button         :    "imgCalendario"});
	                </script>
                </td>
				
				
				<td class="datos" align="right" width="10%">
						Fecha Inicial
						:
			    </td>
				<td width="30%">
	                <html:text name="frmConsultaPld" property="fechaFinal" styleId="fechaFinal" readonly="true" styleClass="datosTxtEntrada" />
                <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario0" border="0"/>             
	                <script type="text/javascript">
	                  Calendar.setup({
	                  inputField     :    "fechaFinal",
	                  ifFormat       :    "%d/%m/%Y",
	                  button         :    "imgCalendario0"});
	                </script>
                </td>
				
					  </tr>
													</table>
												</td>
												

										</table>
									</td>
								</tr>
								
								<tr>
									<td align="left" class="SubTit" >
										Busqueda por Operador
									</td>
								</tr>

								<tr>
									<td>
										<table align="left">
											<tr>
												<td class="datos" align="left">
													Operador
												</td>
												<td align="left" >
													<nested:select
														property="idDatosPerNivel"
														>
														<nested:optionsCollection label="nombre" value="valor"
															property="operadoresList" />
													</nested:select>
												</td>
												<td align="left" >
													<table align="left" cellpadding="2">
														<tr>
															<td class="datos" align="left">
																Perfil
															</td>
															<td align="left">
																<nested:select property="cvePerfil" >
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
									<td align="left" class="SubTit" >
										Búsqueda por Cliente / Aval
									</td>
								</tr>


								<tr>
									<td class="titulo-detalle" align="left" >
										<table border="0">
											<tr>
												<td class="datos" align="left">
													Nombre o Raz&oacute;n Social
													:
												</td>
												<td>
													<nested:text
														property="nombreCliente"
														 size="50" maxlength="50" title="Nombre"
														styleClass="input-upper"
														onkeypress="return keyPressStr2(0)"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
												</td>
												<td class="datos" align="left">
													Paterno (Físicas)
													:
												</td>
												<td>
													<nested:text
														property="paternoCliente"
														 size="15" maxlength="15" title="Paterno"
														styleClass="input-upper"
														onkeypress="return keyPressStr2(0)"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>
												<td class="datos" align="left">
													Materno (Físicas)
													:
												</td>
												<td>
													<nested:text
														property="maternoCliente"
														size="15" maxlength="15" title="Materno"
														styleClass="input-upper"
														onkeypress="return keyPressStr2(0)"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>
											<td class="datos">Tipo Cliente</td>
								            <td> 
								            	<html:select styleClass="tipoPersona" property="tipoPersona">
								            		<html:optionsCollection property="lsTpCliente" label="nombre" value="valor"/>
								            	</html:select>
								            </td>
											</tr>
										</table>
									</td>
								</tr>
								
								<tr>
									<td align="left" class="SubTit" >
										Busqueda Beneficiario
									</td>
								</tr>
								<tr>
								<td class="titulo-detalle" align="left" >
								<table border="0">
								<tr>
												<td class="datos" align="left">
													Nombre de beneficiario
													:
												</td>
												<td>
													<nested:text
														property="nombreClienteB"
														 size="50" maxlength="50" title="Nombre"
														styleClass="input-upper"
														onkeypress="return keyPressStr2(0)"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
												</td>
												<td class="datos" align="left">
													Paterno (Fisicas)
													:
												</td>
												
												<td>
													<nested:text
														property="paternoClienteB"
														 size="15" maxlength="15" title="Paterno"
														styleClass="input-upper"
														onkeypress="return keyPressStr2(0)"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>
												<td class="datos" align="left">
													Materno (Fisicas)
													:
												</td>
												<td>
													<nested:text
														property="maternoClienteB"
														size="15" maxlength="15" title="Materno"
														styleClass="input-upper"
														onkeypress="return keyPressStr2(0)"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>
								</tr>			
								</table>
								</td>				
								</tr>
								
							
								
								
							<tr>
									<td class="SubTit" align="left" >
										Búsqueda de Prescriptor
									</td>
							</tr>
							<tr>
									<td class="titulo-detalle" align="left" >
										<table>
											<tr>
												<td class="datos" align="left">
													Nombre o Raz&oacute;n Social
													:
												</td>
												<td align="left">
													<nested:text
														property="nombrePrescriptor"
														styleClass="input-upper"
														title="Nombre Prescriptor" size="50" maxlength="50"
														onkeypress="return keyPressStr2(0)"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>
												<td class="datos" align="left">
													Paterno (Fisicas)
												</td>
												<td align="left">
													<nested:text
														property="paternoPrescriptor"
														styleClass="input-upper"
														title="Apeido Paterno Prescriptor" size="15"
														maxlength="15"
														onkeypress="return keyPressStr2(0)"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>
												<td class="datos" align="left">
													Materno (Fisicas)
												</td>
												<td align="left">
													<nested:text
														property="maternoPrescriptor"
														styleClass="input-upper"
														title="Apeido Materno Prescriptor" size="15"
														maxlength="15"
														onkeypress="return keyPressStr2(0)"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>
												
												<td class="datos" align="left">
													RFC
												</td>
												<td align="left">
													<nested:text
														property="rfcPrescriptor"
														styleClass="input-upper"
														title="Apeido Materno Prescriptor" size="15"
														maxlength="15"
														onkeypress="keyPressStr2(1);"		
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>
												
											</tr>
										</table>
									</td>
							</tr>
								
								
								

								<tr>
									<td>
										<table width="20%">
											<tr>
												<td align="left">
			                  	<html:button property="btnSearch" value="Consultar" styleClass="boton"  onclick="jsConsultarPLD();"/>

												</td>
												<td align="left">
			                  	<html:button property="btnClean" value="Limpiar" styleClass="boton"  onclick="jsLimpiar();"/>
												</td>
												<td align="left">
			                  	<botonTag:boton action="Exportar" id="btnConsultaPld" call="jsExportar();" proceso="3" name="frmConsultaPld" />								
			                  	
												</td>

											</tr>
										</table>
									</td>
								</tr>
								
								
								
							</table>
						</td>
					</tr>
					<tr>
						<td align="left">
							<display:table 
							  name="frmConsultaPld.listaGrid"
							  id="iterador" 
							  pagesize="10"
							  class="EstiloFM" 
							  style="Width: 100%;"
							  requestURI="/ConsultaPldAction.do?op=init"
							  >
								<display:column title="Solicitud" headerClass="hd11" style="Width:5%;">
									${iterador.id.idProsOper}
								</display:column>
								<display:column title="Fecha" headerClass="hd11" style="Width:11%;" >
									${iterador.fechaFormateada}
							    </display:column>
								<display:column title="Nombre del Cliente" headerClass="hd11" style="Width:25%; text-align: left;">
									${iterador.nombreCompleto}
								</display:column>
								<display:column title="TIPO"  headerClass="hd11" style="Width:5%; text-align: left;">
									${iterador.tipoPersona}
								</display:column>
								<display:column title="RFC"  headerClass="hd11" style="Width:5%; text-align: left;">
									${iterador.rfc}
								</display:column>
								<display:column title="Importe Financiado" headerClass="hd11" style="Width:7%; text-align: right;">
									${iterador.montoFormateada}								
								</display:column>
								<display:column title="Estatus Solicitud" headerClass="hd6" style="Width:9%; text-align: center;">
									${iterador.estatus}
								</display:column>
								<display:column title="Beneficiario" headerClass="hd6" style="Width:9%; text-align: center;">
									${iterador.beneficiario}
								</display:column>
								
								
								
							     <display:column title="Detalle" headerClass="hd1IAction"  style="Width:5%;">
										<html:link href="javaScript:jsCallSolicitudAutorizaciones(${iterador.id.idProsOper})">
											<img src="<%=request.getContextPath()%>/media/images/modificar.gif" alt="Editar" width="18px" height="12px" border="0" hspace="0" vspace="0" />
										</html:link>
								</display:column>	
								
								<display:column title="Validacion" headerClass="hd1IAction"  style="Width:5%;">
								<c:if test="${iterador.cveStatus == 11  || iterador.cveStatus == 4 }" >
								<c:if test="${iterador.idClasificacion == 3 || iterador.idClasificacion == null }" >
										<html:link href="javaScript:jsCallValidacion(${iterador.id.idProsOper})">
											<img src="<%=request.getContextPath()%>/media/images/query.png" alt="Editar" width="18px" height="12px" border="0" hspace="0" vspace="0" />
										</html:link>
								</c:if>
								</c:if>
								</display:column>
							</display:table>
						</td>
					</tr>
	</table>


	<nested:hidden name="frmConsultaPld" property="subOp" styleId="subOp" />
	<nested:hidden name="frmConsultaPld" property="op" styleId="op" />
	<nested:hidden name="frmConsultaPld" property="contrato" styleId="contrato"/>
	<nested:hidden name="frmConsultaPld" property="tipoPersona" styleId="tipoPersona"/>
	<nested:hidden name="frmConsultaPld" property="idAsignacionSolPres" styleId="idAsignacionSolPres"/>
	<nested:hidden name="frmConsultaPld" property="idDatosPerNivel" styleId="idDatosPerNivel"/>
	<nested:hidden name="frmConsultaPld" property="cvePerfil" styleId="cvePerfil"/>
	<nested:hidden name="frmConsultaPld" property="estatusId" styleId="estatusId"/>
	<nested:hidden name="frmConsultaPld" property="paternoCliente" styleId="paternoCliente"/>
	<nested:hidden name="frmConsultaPld" property="maternoCliente" styleId="maternoCliente"/>
	<nested:hidden name="frmConsultaPld" property="nombreCliente" styleId="nombreCliente"/>
	<nested:hidden name="frmConsultaPld" property="paternoPrescriptor" styleId="paternoPrescriptor"/>
	<nested:hidden name="frmConsultaPld" property="maternoPrescriptor" styleId="maternoPrescriptor"/>
	<nested:hidden name="frmConsultaPld" property="nombrePrescriptor" styleId="nombrePrescriptor"/>
	<nested:hidden name="frmConsultaPld" property="rfcPrescriptor" styleId="rfcPrescriptor"/>
	<nested:hidden name="frmConsultaPld" property="oficinaId" styleId="oficinaId"/>
	<nested:hidden name="frmConsultaPld" property="idPersona" styleId="idPersona"/>
	<nested:hidden name="frmConsultaPld" property="rfc" styleId="rfc"/>
	<nested:hidden name="frmConsultaPld" property="idProsOper" styleId="idProsOper"/>
	
</html:form>
</div>
</body>
</html>