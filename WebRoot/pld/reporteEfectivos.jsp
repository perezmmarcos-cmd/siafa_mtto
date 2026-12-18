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

	function jsConsultar(){
				document.getElementById("op").value="consultar";
				mostrarMascara();
				document.forms[0].submit();
	}


	function jsGenerar(){
				document.getElementById("op").value="generarReporte";
				document.forms[0].submit();
	}
	
	function jsLimpiar(){
		document.getElementById("importe").value= "";
		document.getElementById("nombre").value= "";
		document.getElementById("materno").value= "";
		document.getElementById("paterno").value= "";
		document.getElementById("fechaInicio").value= "";
		document.getElementById("fechaFin").value= "";
		document.getElementById("contrato").value= "";
		document.getElementById("comboBancos").value= "";
		document.getElementById("op").value="init";
		mostrarMascara();
		document.forms[0].submit();
	}

	
</script>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/reporteEfectivosAction">
	<table align="center" width="100%" cellspacing="0" cellpadding="0" border="0">
	
		<tr>
			<td align="center" class="SubTit" colspan="2">
				Reporte Efectivos PLD
			</td>
		</tr>
		
		<tr class="pestana" align="center">
			<td width="15px">
			</td>
			<td>
				<table class="datos" width="100%">
					<tr>
						<td align="left">


							<table width="100%" cellspacing="0" cellpadding="0" border="0">
								<tr>
								<td>
										<table align="left" border="0">
											<tr>


													
													<td class="datos" align="left" width="10%">
														Contrato
													</td>
													
													
													<td align="left" width="20%">
	          												<nested:text name="siafaForm" property="contrato" styleId="contrato" styleClass="input-upper" size="15" maxlength="15" onkeypress="return KeyPressNum(0,0,this)"  onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
													</td>
													<td class="datos" align="right" width="10%">
														Nombre
													</td>
													<td align="left" width="30%">
	          												<nested:text name="siafaForm" property="nombre" styleId="nombre" styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);"/>
													</td>
													<td class="datos" align="right" width="10%">
														Paterno
													</td>
													<td align="left" width="30%">
	          												<nested:text name="siafaForm" property="paterno" styleId="paterno" styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);"/>
													</td>
													<td class="datos" align="right" width="10%">
														Materno
													</td>
													<td align="left" width="30%">
	          												<nested:text name="siafaForm" property="materno" styleId="materno" styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);"/>
													</td>
												
											</tr>
											
										</table>
								</td>
								</tr>
								</table>
								
								
								<table>
								<tr>
								<td class="datos">Fecha Inicio:</td>
					            <td class="datos">
					            
					              <html:text name="siafaForm" property="fechaInicio" styleId="fechaInicio" readonly="true" styleClass="datosTxtEntrada" />
					              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
					                <script type="text/javascript">
					                  Calendar.setup({
					                  inputField     :    "fechaInicio",
					                  ifFormat       :    "%d/%m/%Y",
					                  button         :    "imgCalendario1"});
					                </script>
					            </td>
					           
					           <td class="datos">Fecha Fin:</td>
					           <td class="datos">
					              <html:text name="siafaForm" property="fechaFin"  styleId="fechaFin" readonly="true" styleClass="datosTxtEntrada" />
					              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
					                <script type="text/javascript">
					                  Calendar.setup({
					                  inputField     :    "fechaFin",
					                  ifFormat       :    "%d/%m/%Y",
					                  button         :    "imgCalendario2"});
					                </script>
					            </td>
					         	</tr>
								</table>
								
						
							<table>
							<tr>
							
							            <td class="datos">Bancos:</td>
										<td class="datos" align="left">
														<html:select property="comboBancos" >
														<html:option value="---- Seleccionar ----"></html:option>
														<html:optionsCollection property="listaBancos" label="descripcion" value="clave"  />
														</html:select>
											</td>
											
								            <td class="datos">Importe mayor o igual a:</td>
					                		<td class="datos">
					                		
         												<nested:text name="siafaForm" property="importe" styleId="importe" styleClass="input-upper" size="20" maxlength="80" onkeypress="return KeyPressNum(0,0,this)" onblur="jsValidarContrato();"/>
											</td>
							
							</tr>	
							</table>
								
								
								
							<table>
							<tr>
							
									<td>
										<table align="left" border="0">
											<tr>
													<td align="left" width="10%">
	          										    <html:button property="consultar" value="consultar" styleClass="boton"  onclick="jsConsultar();"/>
	          										</td>
													<td align="left" width="10%">
	          										    <html:button property="generar" value="generar" styleClass="boton"  onclick="jsGenerar();"/>
	          										</td>
													<td align="left" width="10%">
	          											<html:button property="limpiar" value="Limpiar" styleClass="boton"  onclick="jsLimpiar();"/>
	          											
													</td>
											</tr>
										</table>
								</td>	
							</tr>	
							</table>
								
							<table align="center" width="50%">
								<display:table name="siafaForm.listaReporteEfectivos" pagesize="10" id="row" class="EstiloFM" style="datosConFondo" 
						      			   					   requestURI="/reporteEfectivosAction.do" >

								    <display:column title="banco" headerClass="hd11" style="text-align: left; Width:20%">
											<nested:write name="row" property="banco" />
								    </display:column>
								    <display:column title="fechaCobro" headerClass="hd11" style="text-align: center; Width:10%" >
											<nested:write name="row" property="fechaCobro" />
								    </display:column>									
								    <display:column title="cliente" headerClass="hd11" style="text-align: center; Width:10%" >
											<nested:write name="row" property="cliente" />
								    </display:column>									
								    <display:column title="numeroContrato" headerClass="hd11" style="text-align: center; Width:10%" >
											<nested:write name="row" property="numeroContrato" />
								    </display:column>	
								    <display:column title="impCobro" headerClass="hd11" style="text-align: center; Width:10%" >
											<nested:write name="row" property="impCobro" />
								    </display:column>	
								    <display:column title="propietario" headerClass="hd11" style="text-align: center; Width:10%" >
											<nested:write name="row" property="propietario" />
								    </display:column>	
								    <display:column title="tipoPago" headerClass="hd11" style="text-align: center; Width:10%" >
											<nested:write name="row" property="tipoPago" />
								    </display:column>	
								    <display:column title="impCobroEfectivo" headerClass="hd11" style="text-align: center; Width:10%" >
											<nested:write name="row" property="impCobroEfectivo" />
								    </display:column>	
								    								
								</display:table>
					       </table>
								
								
								
	
									</td>
								</tr>	
							</table>
						</td>
					</tr>
					
					
				</table>
	
	<nested:hidden name="siafaForm" property="op" styleId="op" />
</html:form>
</div>
</body>
</html:html>