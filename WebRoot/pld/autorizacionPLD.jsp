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

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html:html>
<head>
<title><bean:message key="general.titulo"/></title>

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


</head>
<script type="text/javascript">

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

	function jsValidarSolicitudConsulta(){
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
					document.getElementById("op").value="consultar";
					document.getElementById("numeroContrato").value;
					mostrarMascara();
					document.forms[0].submit();
					
					}else{
						alert("Ingrese una solicitud valida!!");
						document.getElementById('idProsOper').value="";
					}
				});
	            }
		}
		
	}

	function guardarDictamen(){
		if(confirm("¿Esta seguro que desea guardar el dictamen con la información ingresada?") == true){
		
			if(document.getElementById("dictamen").value == "" || document.getElementById("comboClasificacion").value == "" || 
					document.getElementById("comboClasificacion").value == "0" || document.getElementById("comboClasificacion").value == "---- Seleccionar ----" || 
					document.getElementById("comboClasificacion").value == 0  ){
				alert("Ingrese Dictamen y Clasificación de Riesgos ");
			}else{
				document.getElementById("op").value="guardarDictamen";
				document.getElementById("comboClasificacion").value;
				document.getElementById("idProsOper").value;
				document.getElementById("numeroContrato").value;
				mostrarMascara();
				document.forms[0].submit();
			}
		
		}
	}
	
	function jsLimpiar(){
		document.getElementById("idProsOper").value= "";
		document.getElementById("numeroContrato").value= "";
		document.getElementById("nombreTitularCompleto").value= "";
		document.getElementById("nombreAvalCompleto").value= "";
		document.getElementById("nombreAvalCompleto2").value= "";
		document.getElementById("profesionTitular").value= "";
		document.getElementById("puestoTitular").value= "";
		document.getElementById("tipoContratoTitular").value= "";
		document.getElementById("empresaTitular").value= "";
		document.getElementById("giroTitular").value= "";
		document.getElementById("actividadTitular").value= "";
		document.getElementById("profesionAval").value= "";
		document.getElementById("puestoAval").value= "";
		document.getElementById("tipoContratoAval").value= "";
		document.getElementById("empresaAval").value= "";
		document.getElementById("giroAval").value= "";
		document.getElementById("actividadAval").value= "";
		document.getElementById("profesionAval2").value= "";
		document.getElementById("puestoAval2").value= "";
		document.getElementById("tipoContratoAval2").value= "";
		document.getElementById("empresaAval2").value= "";
		document.getElementById("giroAval2").value= "";
		document.getElementById("actividadAval2").value= "";
		document.getElementById("dictamen").value= "";
		document.getElementById("profesionTitular").value= "";
		
		document.getElementById("op").value="init";
		mostrarMascara();
		document.forms[0].submit();
	}

	function jsExpediente(){
		if(document.getElementById("numeroContrato").value == ""){
			alert("Ingrese contrato");	
		}
		else{
		if( document.getElementById("numeroContrato").value != ""){
		
				var contrato = document.getElementById("numeroContrato").value;
				cobranza.getContratoValido(contrato,function(result){
				if(result != 0)
				{
					var solicitud = result;
					document.getElementById('idProsOper').value=solicitud;
					
					var surl = "<%=request.getContextPath()%>";
					surl += "/consultas/ConsultaDocum.do";
					window.open(surl+"?idProsOper="+document.getElementById('idProsOper').value,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=1300,height=700");
					
					}else{
						alert("Ingrese un contrato valido!!");
					}
				});
		}else if(document.getElementById("idProsOper").value != null || document.getElementById("idProsOper").value != ""){
		
				var contrato = document.getElementById("idProsOper").value;
				
				cobranza.getidProsOper(contrato,function(result){
				if(result != 0)
				{
					var solicitud = result;
					document.getElementById('idProsOper').value=solicitud;
					
					var surl = "<%=request.getContextPath()%>";
					surl += "/consultas/ConsultaDocum.do";
					window.open(surl+"?idProsOper="+document.getElementById('idProsOper').value,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=1300,height=700");
					
					}else{
						alert("Ingrese una solicitud valida!!");
					}
				});
		}
		}
  }
		
	
	function jsValidarContrato(){
		
		if( document.getElementById("numeroContrato").value != ""){
		
				var contrato = document.getElementById("numeroContrato").value;
				cobranza.getContratoValido(contrato,function(result){
				if(result != 0)
				{
					var solicitud = result;
					document.getElementById('idProsOper').value=solicitud;
					
					}else{
						document.getElementById("numeroContrato").value = "";
						alert("Ingrese un contrato valido, con 13 digitos!!");
					}
				});
		}
		
	}
	
	
	
	function jsRiesgoAlto(){
			document.getElementById("op").value="generarReporteRiesgoAlto";
			document.forms[0].submit();
	}
	
	function jsRiesgoBajoMedio(){
		document.getElementById("op").value="generarReporteRiesgoBajoMedio";
		document.forms[0].submit();
	}
	
	
</script>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/AutorizacionPldAction">
	<table align="center" width="100%" cellspacing="0" cellpadding="0" border="0">
	
		<tr>
			<td align="center" class="SubTit" colspan="2">
				Dictamen de Autorizaciones PLD
			</td>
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
								<td>
										<table align="left" border="0">
											<tr>
													<td class="datos" align="left" width="10%">
														Num. Solicitud
													</td>
													<td align="left" width="20%">
	          												<nested:text name="frmAutorizacionPld" property="idProsOper" styleId="idProsOper" styleClass="input-upper" size="6" maxlength="6" onkeypress="return KeyPressNum(0,0,this)"  onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
													</td>
													<td class="datos" align="right" width="10%">
														No de Contrato
													</td>
													<td align="left" width="30%">
	          												<nested:text name="frmAutorizacionPld" property="numeroContrato" styleId="numeroContrato" styleClass="input-upper" size="20" maxlength="80" onkeypress="return KeyPressNum(0,0,this)" onblur="jsValidarContrato();"/>
													</td>
													
													<td class="datos" width="35%"> 
													<nested:write name="frmAutorizacionPld" 
													property="estatusGeneral"  />

				
											</tr>
											

									    
											
											
											
										</table>
								</td>
								</tr>
								
								
								<tr>
								<td>
										<table align="left" border="0">
											<tr>
													<td align="left" width="10%">
	          											<html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsValidarSolicitudConsulta();"/>

													</td>
													<td align="left" width="10%">
	          											<html:button property="limpiar" value="Limpiar" styleClass="boton"  onclick="jsLimpiar();"/>
	          											
													</td>
													<td align="left" width="10%">
	          										    <html:button property="expediente" value="Expediente" styleClass="boton"  onclick="jsExpediente();"/>
	          										</td>
													
											</tr>
										</table>
								</td>
								</tr>
								<tr>
									<td align="left" class="SubTit" width="100%">
										INFORMACION TITULAR
									</td>
								</tr>	
								<tr>
								<td>
										<table align="left" border="0">
											<tr>
													<td class="datos" align="left" width="10%">
														Nombre de titular
													</td>
													<td align="left" width="10%">
	          												<nested:text name="frmAutorizacionPld" property="nombreTitularCompleto" styleId="nombreTitularCompleto" styleClass="input-upper" size="35" maxlength="35" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="left" width="10%">
														Profesion
													</td>
													<td align="left" width="20%">
	          												<nested:text name="frmAutorizacionPld" property="profesionTitular" styleId="profesionTitular" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Puesto
													</td>
													<td align="left" width="30%">
	          											<nested:text name="frmAutorizacionPld" property="puestoTitular" styleId="puestoTitular" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Tipo de Contrato
													</td>
													<td align="left" width="30%">
	          											<nested:text name="frmAutorizacionPld" property="tipoContratoTitular" styleId="tipoContratoTitular" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
											</tr>
										</table>
								</td>
								</tr>
								
								<tr>
								<td>
										<table align="left">
											<tr>
											
													<td class="datos" align="right" width="10%">
														Empresa
													</td>
													<td align="left" width="30%">
														<nested:text name="frmAutorizacionPld" property="empresaTitular" styleId="empresaTitular" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Giro
													</td>
													<td align="left" width="30%">
														<nested:text name="frmAutorizacionPld" property="giroTitular" styleId="giroTitular" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Actividad
													</td>
													<td align="left" width="30%">
														<nested:text name="frmAutorizacionPld" property="actividadTitular" styleId="actividadTitular" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>


										</table>
								</td>
								</tr>
								
								
								
								
								
								
								<tr>
									<td align="left" class="SubTit" width="100%">
										INFORMACION AVAL
									</td>
								</tr>	
								<tr>
								<td>
										<table align="left" border="0">
											<tr>
													<td class="datos" align="left" width="10%">
														Nombre del Aval
													</td>
													<td align="left" width="10%">
	          												<nested:text name="frmAutorizacionPld" property="nombreAvalCompleto" styleId="nombreAvalCompleto" styleClass="input-upper" size="35" maxlength="35" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="left" width="10%">
														Profesion
													</td>
													<td align="left" width="20%">
	          												<nested:text name="frmAutorizacionPld" property="profesionAval" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Puesto
													</td>
													<td align="left" width="30%">
	          												<nested:text name="frmAutorizacionPld" property="puestoAval" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Tipo de Contrato
													</td>
													<td align="left" width="30%">
														<nested:text name="frmAutorizacionPld" property="tipoContratoAval" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
						
										</table>
								</td>
								</tr>
								
								
								<tr>
								<td>
										<table align="left">
											<tr>
													<td class="datos" align="right" width="10%">
														Empresa
													</td>
													<td align="left" width="30%">
														<nested:text name="frmAutorizacionPld" property="empresaAval" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>

													<td class="datos" align="right" width="10%">
														Giro
													</td>
													<td align="left" width="30%">
														<nested:text name="frmAutorizacionPld" property="giroAval" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Actividad
													</td>
													<td align="left" width="30%">
														<nested:text name="frmAutorizacionPld" property="actividadAval" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>

										</table>
								</td>
								</tr>
								
								
								
								
								<tr>
									<td align="left" class="SubTit" width="100%">
										INFORMACION AVAL 2
									</td>
								</tr>	
								<tr>
								<td>
										<table align="left" border="0">
											<tr>
													<td class="datos" align="left" width="10%">
														Nombre del Aval
													</td>
													<td align="left" width="10%">
	          												<nested:text name="frmAutorizacionPld" property="nombreAvalCompleto2" styleId="nombreAvalCompleto" styleClass="input-upper" size="35" maxlength="35" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="left" width="10%">
														Profesion
													</td>
													<td align="left" width="20%">
	          												<nested:text name="frmAutorizacionPld" property="profesionAval2" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Puesto
													</td>
													<td align="left" width="30%">
	          												<nested:text name="frmAutorizacionPld" property="puestoAval2" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Tipo de Contrato
													</td>
													<td align="left" width="30%">
														<nested:text name="frmAutorizacionPld" property="tipoContratoAval2" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
	
	
									
										</table>
								</td>
								</tr>
								
								
								<tr>
								<td>
								<table align="left">
								<tr>
													<td class="datos" align="right" width="10%">
														Empresa
													</td>
													<td align="left" width="30%">
														<nested:text name="frmAutorizacionPld" property="empresaAval2" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Giro
													</td>
													<td align="left" width="30%">
														<nested:text name="frmAutorizacionPld" property="giroAval2" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Actividad
													</td>
													<td align="left" width="30%">
														<nested:text name="frmAutorizacionPld" property="actividadAval2" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>


										</table>
								</td>
								</tr>

								
								<tr>
									<td align="left" class="SubTit" width="100%">
										DICTAMEN
									</td>
								</tr>	
								
								<tr>
								<td>
										<table align="left">
											<tr>
													<td class="datos" align="left" width="10%">
														Dictamen
													</td>
													<td align="left" width="50%">
	          												<nested:textarea name="frmAutorizacionPld" property="dictamen"  styleId="dictamen"  cols="80" rows="3"/>
													</td>
											
											
											
											
											<td class="datos" align="right" width="35%" >
												Clasificacion de Riesgos
											</td>
											<td align="left" width="15%">
														<html:select property="comboClasificacion" >
														<html:option value="---- Seleccionar ----"></html:option>
														<html:optionsCollection property="listaOrganizaComboClasi" label="descripcion" value="clave"  />
														</html:select>
											</td>
											
											
											<td align="left" width="10%">
													<html:button property="guardar" value="Guardar" styleClass="boton"  onclick="guardarDictamen();"/>
											</td>
										
										
										</tr>
										
										
										<tr>
			
										</tr>
										
										</table>
								</td>
								
								</tr>
									
							</table>
						</td>
					</tr>
					
					<tr>
					
					
															
										
										<td>
										<table>
											<display:table name="frmAutorizacionPld.listaBitacora" pagesize="10" id="row" class="EstiloFM"
									      			   					   requestURI="/AutorizacionPldAction.do" >

											    <display:column title="Fecha" headerClass="hd11" style="text-align: left; Width:20%">
														<nested:write name="row" property="fecha" />
											    </display:column>
											    <display:column title="Dictamen" headerClass="hd11" style="text-align: center; Width:10%" >
														<nested:write name="row" property="dictamen" />
											    </display:column>									
											    <display:column title="Usuario" headerClass="hd11" style="text-align: center; Width:10%" >
														<nested:write name="row" property="catUsuarios.usuario" />
											    </display:column>									
											    <display:column title="Riesgo" headerClass="hd11" style="text-align: center; Width:10%" >
														<nested:write name="row" property="fmatfTcatClasificacionRies.descripcion" />
											    </display:column>	
											    								
											</display:table>
								       </table>
   									   </td>
					
					</tr>
					
					<tr>
					<td class="SubTit" colspan="2">
						<nested:write name="frmAutorizacionPld"  property="proveedorRecursos"  />
					</td>
					</tr>
					
					<tr>
								<td colspan="4">
										<table>
											<display:table name="frmAutorizacionPld.listaAccionistas" pagesize="10" id="row" class="EstiloFM" 
									      			   					   requestURI="/AutorizacionPldAction.do" >

											    <display:column title="IDENTIFICADOR" headerClass="hd11" style="text-align: center; Width:20%">
														<nested:write name="row" property="idPersona" />
											    </display:column>
											    <display:column title="DATOS DEL PROPIETARIO REAL" headerClass="hd11" style="text-align: left; Width:80%" >
														<nested:write name="row" property="datosAccionistas" />
											    </display:column>									
											</display:table>
								       </table>
   							   </td>
					</tr>
					
					
					<tr>
					<td>
					<table>
					<tr>
						<td  class="SubTit" colspan="2">
							Reporte de Riesgo
						</td>
					</tr>
					<tr>
					
				 <td>
		         <a href="#" type="button" class="boton" id="btnActualiza" onclick="jsRiesgoAlto()" >
				   riesgo_alto
				 </a>
		       </td>
		        <td>
		         <a href="#" type="button" class="boton" id="btnActualiza" onclick="jsRiesgoBajoMedio()" >
				   riesgo_medio_bajo
				 </a>
		       </td>
					
						
						
					</tr>
					</table>
					</td>
					</tr>
					
				</table>
			</td>
		</tr>
	</table>
	
	<nested:hidden name="frmAutorizacionPld" property="op" styleId="op" />
	<nested:hidden name="frmAutorizacionPld" property="idProsOper" styleId="idProsOper"/>
	<nested:hidden name="frmAutorizacionPld" property="numeroContrato" styleId="numeroContrato"/>
	<nested:hidden name="frmAutorizacionPld" property="dictamen" styleId="dictamen" />
</html:form>
</div>
</body>
</html:html>