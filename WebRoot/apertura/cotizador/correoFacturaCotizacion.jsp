<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<title><bean:message key="general.titulo" /></title>
		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
		<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
		<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />		
		<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/engine.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/util.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/interface/autorizaciones.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/interface/apertura.js'></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>	
		<script src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'></script>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
		<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
		function jsCancelar(){
			apertura.isFacturado(document.getElementById("idProsOper").value,document.getElementById("idPersona").value, document.getElementById("tipoPersona").value,
				
				function(dwrs){
					if(dwrs){
						window.parent.jsAsignaCheckedFacturado(0);
					}if(dwrs==false){
						window.parent.jsAsignaCheckedFacturado(1);						
					}if(dwrs==null){
						window.parent.jsAsignaCheckedFacturado(2);
					}
					window.parent.jsCloseCorreo();
				}	
			);
			
		}		
		
		function jsGuardar() {
			if (jsValidarRequeridos("mail",frmCorreoCotizador)){
					document.getElementById('op').value = 'guardar';
					mostrarMascara();
		 			if(frmCorreoCotizador.submit());
		 			alert("Se Actualizo Correo; NO olvidar el Ingresar Domicilio Fiscal.. ");
		 			window.parent.jsCloseCorreo();
		 	} 
			
		}
		
		
</script>
	</head>
	<body onload="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
		<html:form method="POST" action="/correoCotizador">
			
			<div id="divMascara" style="width:100%; height:100%;position: absolute; top:0; left:0;text-align:center;opacity:0.5;filter:alpha(opacity=50); background-color: #000000;">
				<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0">
					<tr>
						<td valign="middle" align="center">
							<table border="0" cellpadding="0" cellspacing="0">
								<tr><td><img src="<%=request.getContextPath()%>/images/Ventana_procesando.gif"></td></tr>
								<tr><td align="left"><font class="textSub">Cargando página...</font></td></tr>
							</table>
						</td>
					</tr>
				</table>
			</div>
			<table width="100%">
				<tr>
					<td class="SubTit"  align="left">
						CORREO ELECTRONICO
					</td>
				</tr>
				<tr>
					<td height="15px"></td>
				</tr>
				<tr>
					<td align="left">
						<table>
							<tr>
								<td width="60px">
									Correo:
								</td>
								<td>
									<html:text styleId="mail" name="frmCorreoCotizador" property="mail" onblur="isEmailAddress(mail);" size="80"/>
								</td>
							</tr>
						</table>
						
					</td>
				</tr>
				<tr>
					<td height="15px"></td>
				</tr>
				<tr>
					<td align="right">
						<table>
							<tr>
								<td>
									<html:button styleId="guardar" value="Guardar" property="save"
										styleClass="boton" onclick="jsGuardar()" />
								</td>
								<td>
									<html:button styleId="cancelar" value="Cancelar"
										property="cancel" styleClass="boton" onclick="jsCancelar()" />
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>


			<html:hidden name="frmCorreoCotizador" property="op" styleId="op"/>
			<html:hidden name="frmCorreoCotizador" property="idProsOper" styleId="idProsOper"/>
			<html:hidden name="frmCorreoCotizador" property="idPersona" styleId="idPersona"/>
			<html:hidden name="frmCorreoCotizador" property="tipoPersona" styleId="tipoPersona"/>
		</html:form>
	</body>
</html>
