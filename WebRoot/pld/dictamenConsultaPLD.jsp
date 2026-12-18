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
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>

<html>
<head>
<title>:: FINANMADRID :: PLD</title>

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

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
</head>
<script type="text/javascript">
	
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

	function jsConsultar(){
		if(document.getElementById("idProsOper").value == "" && document.getElementById("numeroContrato").value == ""){
			alert("Ingrese contrato o solicitud");	
		}else{
			document.getElementById("op").value="consultar";
			document.getElementById("idProsOper").value;
			document.getElementById("numeroContrato").value;
			document.forms[0].submit();
		}
	}
	
	
	function jsCarga() {
		// Metodo que se ejecuta al inicializar la carga de la pagina
	}
</script>
<body>
<html:form method="POST" action="/DictamenPldAction">
	<table align="center" width="100%" cellspacing="0" cellpadding="0" border="0">
		<tr>
			<td align="center" class="SubTit" colspan="2">
				Dictamen de Autorizaciones PLD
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
										Validaciones
									</td>
								</tr>
								<tr>
								<td>
										<table align="left" border="0">
											<tr>
													<td class="datos" align="left" width="10%">
														Num. Solicitud
													</td>
													<td align="left" width="20%">
	          												<nested:text name="frmDictamenPld" property="idProsOper" styleId="idProsOper" styleClass="input-upper" size="6" maxlength="6" onkeypress="return KeyPressNum(0,0,this)"  onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
													</td>
													
													<td class="datos" width="35%"> 
													<nested:write name="frmDictamenPld" 
													property="estatusGeneral"  />
													
													
											</tr>
										</table>
								</td>
								</tr>
								
								
								<tr>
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
	          												<nested:text name="frmDictamenPld" property="nombreTitularCompleto" styleId="nombreTitularCompleto" styleClass="input-upper" size="35" maxlength="35" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													
													<td class="datos" align="left" width="10%">
														Profesion
													</td>
													<td align="left" width="20%">
	          												<nested:text name="frmDictamenPld" property="profesionTitular" styleId="profesionTitular" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Puesto
													</td>
													<td align="left" width="30%">
	          											<nested:text name="frmDictamenPld" property="puestoTitular" styleId="puestoTitular" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Tipo de Contrato
													</td>
													<td align="left" width="30%">
	          											<nested:text name="frmDictamenPld" property="tipoContratoTitular" styleId="tipoContratoTitular" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
											</tr>
											<tr>
													<td class="datos" align="right" width="10%">
														Empresa
													</td>
													<td align="left" width="30%">
														<nested:text name="frmDictamenPld" property="empresaTitular" styleId="empresaTitular" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Giro
													</td>
													<td align="left" width="30%">
														<nested:text name="frmDictamenPld" property="giroTitular" styleId="giroTitular" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Actividad
													</td>
													<td align="left" width="30%">
														<nested:text name="frmDictamenPld" property="actividadTitular" styleId="actividadTitular" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
											</tr>
								
								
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
	          												<nested:text name="frmDictamenPld" property="nombreAvalCompleto" styleId="nombreAvalCompleto" styleClass="input-upper" size="35" maxlength="35" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="left" width="10%">
														Profesion
													</td>
													<td align="left" width="20%">
	          												<nested:text name="frmDictamenPld" property="profesionAval" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Puesto
													</td>
													<td align="left" width="30%">
	          												<nested:text name="frmDictamenPld" property="puestoAval" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Tipo de Contrato
													</td>
													<td align="left" width="30%">
														<nested:text name="frmDictamenPld" property="tipoContratoAval" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
												</tr>
												<tr>
													<td class="datos" align="right" width="10%">
														Empresa
													</td>
													<td align="left" width="30%">
														<nested:text name="frmDictamenPld" property="empresaAval" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Giro
													</td>
													<td align="left" width="30%">
														<nested:text name="frmDictamenPld" property="giroAval" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Actividad
													</td>
													<td align="left" width="30%">
														<nested:text name="frmDictamenPld" property="actividadAval" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
												</tr>
					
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
	          												<nested:text name="frmDictamenPld" property="nombreAvalCompleto2" styleId="nombreAvalCompleto" styleClass="input-upper" size="35" maxlength="35" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="left" width="10%">
														Profesion
													</td>
													<td align="left" width="20%">
	          												<nested:text name="frmDictamenPld" property="profesionAval2" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Puesto
													</td>
													<td align="left" width="30%">
	          												<nested:text name="frmDictamenPld" property="puestoAval2" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Tipo de Contrato
													</td>
													<td align="left" width="30%">
														<nested:text name="frmDictamenPld" property="tipoContratoAval2" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
												</tr>
												<tr>
													<td class="datos" align="right" width="10%">
														Empresa
													</td>
													<td align="left" width="30%">
														<nested:text name="frmDictamenPld" property="empresaAval2" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Giro
													</td>
													<td align="left" width="30%">
														<nested:text name="frmDictamenPld" property="giroAval2" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													<td class="datos" align="right" width="10%">
														Actividad
													</td>
													<td align="left" width="30%">
														<nested:text name="frmDictamenPld" property="actividadAval2" styleId="profesionAval" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
												</tr>
										</table>
								</td>
								</tr>
								
								<tr>
									<td align="left" class="SubTit" width="100%">
										Dictamen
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
	          												<nested:textarea name="frmDictamenPld" property="dictamen"  styleId="dictamen"  cols="100" rows="3"/>
													</td>
													<td class="datos" align="right" width="10%">
														Clasificacion de Riesgo
													</td>
													<td align="left" width="10%">
														<nested:text name="frmDictamenPld" property="clasificacion" styleId="clasificacion" styleClass="input-upper" size="15" maxlength="15" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
													
											</tr>
										</table>
								</td>
								</tr>
									
								<tr>
									<td align="left" class="SubTit" width="100%">
										Bítacora de Cambios
									</td>
								</tr>		
								
								<tr>
								<td>
								
									<table align="center" width="50%">
										<display:table name="frmDictamenPld.listaBitacora" pagesize="10" id="row" class="EstiloFM" style="datosConFondo" 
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
								<td align="center" class="SubTit" colspan="2">
									<nested:write name="frmDictamenPld"  property="proveedorRecursos"  />
								</td>
								</tr>
								
								<tr>
										<td align="center"  colspan="4">
										<table align="center" width="100%"> 
											<display:table name="frmDictamenPld.listaAccionistas" pagesize="10" id="row" class="EstiloFM" style="datosConFondo" 
									      			   					   requestURI="/DictamenPldAction.do" >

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
				
									
									
							</table>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	
	<nested:hidden name="frmDictamenPld" property="op" styleId="op" />
	<nested:hidden name="frmDictamenPld" property="idProsOper" styleId="idProsOper"/>
	<nested:hidden name="frmDictamenPld" property="numeroContrato" styleId="numeroContrato"/>
	<nested:hidden name="frmDictamenPld" property="dictamen" styleId="dictamen" />
</html:form>
</body>
</html>