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
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>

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

<script type="text/javascript">

function jsVerificarF5(){
	var tecla=window.event.keyCode;
	if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
	}
}




	
</script>
</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">

<html:form method="POST" action="/mensajesPaseImpresoAction">
	<table align="center" width="100%" cellspacing="0" cellpadding="0" border="0">
	
		<tr>
			<td align="center" class="SubTit" colspan="2">
				Mensajes para Indicar Capturas Faltantes en la Apertura de Credito
			</td>
		</tr>
		
		<tr class="pestana" align="center">
			<td width="15px">
			</td>
			<td>
				<table width="100%">
								<tr>
								<td>
								<table align="left" width="50%">
								<tr>
											<td width="90%">
											  <table width="100%" border="0" cellpadding="0" cellspacing="0">
												<logic:messagesPresent>
													<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
												</logic:messagesPresent>
												<html:messages id="msg" message="true">
													<tr class="LabelRed"><td><bean:write name="msg"/></td></tr>
												</html:messages>
											  </table>
											</td>
								 </tr>
								</table>
								</td>
								</tr>
								
								
								<tr>
									<td class="datos">
										Tipo comprobante de domicilio:
									</td>									
									<td class="LabelRed">
										<nested:write name="siafaForm" property="tipoComprobanteDomicilio" />
									</td>
								</tr>
								<tr>
									<td class="datos">
										Tipo de Identificacion:
									</td>									
									<td class="LabelRed">
										<nested:write name="siafaForm" property="tipoIdentificacion" />
									</td>
								</tr>
								<tr>
									<td class="datos">
										Beneficiario de Vida:
									</td>
									<td class="LabelRed">
										<nested:write name="siafaForm" property="beneficiarioVida" />
									</td>
								</tr>
								<tr>
									<td class="datos">
										Aseguradora en cotizador interno:
									</td>
									<td class="LabelRed">
										<nested:write name="siafaForm" property="aseguradora" />
									</td>
								</tr>
								<tr>
									<td class="datos">
										Pld Apertura:
									</td>
									<td class="LabelRed">
										<nested:write name="siafaForm" property="pldApertura" />
									</td>
								</tr>
								<tr>
									<td class="datos">
										Formularios para Accionistas(solo personas morales):
									</td>
									<td class="LabelRed">
										<nested:write name="siafaForm" property="formulariosAccionistas" />
									</td>
								</tr>							
								<tr>
									<td class="datos">
										Tipo de Propietario Real(solo personas morales):
									</td>
									<td class="LabelRed">
										<nested:write name="siafaForm" property="propietarioReal" />
									</td>
								</tr>								
							
							
									
							</table>
						</td>
					</tr>
					
			<logic:equal name="siafaForm" property="activarMensajeSubprime"	value="true">		
			<tr>
			<td >
			</td>
			<td>
				<table>
					<tr>
						<td class="datos">
							FaltantesSubPrimee:
						</td>
						<td class="LabelRed">
							<nested:textarea name="siafaForm" property="faltantesSubprime"  styleId="faltantesSubprime"  cols="100" rows="10"/>
						</td>
					</tr>								
				</table>
		    </td>
			</tr>
			<tr>
			<td >
			</td>
			<td>
				<table>
					<tr>
						<td class="datos">
							CondicionSubprime:
						</td>
						<td class="LabelRed">
							<nested:textarea name="siafaForm" property="condicionesTraspaso"  styleId="condicionesTraspaso"  cols="100" rows="5"/>
						</td>
					</tr>								
				</table>
		    </td>
			</tr>
			<tr>
			<td >
			</td>
			<td>
				<table>
					<tr>
						<td class="datos">
							VehiculoTraspasoo:
						</td>
						<td class="LabelRed">
							<nested:textarea name="siafaForm" property="datosVehiculoTraspaso"  styleId="datosVehiculoTraspaso"  cols="100" rows="3"/>
						</td>
					</tr>								
				</table>
		    </td>
			</tr>
			</logic:equal>		
			</table>
	

	
	<nested:hidden name="siafaForm" property="op" styleId="op" />
	<nested:hidden name="siafaForm" property="idProsOper" styleId="idProsOper"/>
</html:form>
</div>	
</body>
</html>