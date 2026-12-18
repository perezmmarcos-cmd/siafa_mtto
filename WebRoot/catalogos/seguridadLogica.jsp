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


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 

<script type='text/javascript' src='<%=request.getContextPath()%>/scripts/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
  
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
	function jsActualizarNoIntentos(){
		document.getElementById("intentosBloqueo").value;
		document.getElementById("op").value="actualizarBloqueo";
		mostrarMascara();
		document.forms[0].submit();
	}
	function jsActualizarDias(){
		document.getElementById("maxDiasInactividad").value;
		document.getElementById("op").value="actualizarDias";
		mostrarMascara();
		document.forms[0].submit();
	}
	function jsActualizarDiasConteo(){
		document.getElementById("maxDiasCambioPass").value;
		document.getElementById("op").value="actualizarDiasConteo";
		mostrarMascara();
		document.forms[0].submit();
	}

	function jsActualizarHistorico(){
		if(document.getElementById("maxPasswordsAValidar").value ==0){
			alert("El valor del parametro debe ser mayor a cero");
		}else{
			document.getElementById("op").value="actualizarHistorico";
			mostrarMascara();
			document.forms[0].submit();
		}
	}
	
	function jsActualizarMinutosSesion(){
		document.getElementById("minutosSesion").value;
		document.getElementById("op").value="actualizarMinutos";
		mostrarMascara();
		document.forms[0].submit();
	}
	
</script>
</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
<botonTag:maskDiv/>
<div id="divBody">
<html:form method="POST" action="/catalogos/seguridadLogica">

		<table width="80%" align="center">
			<tr>
				<td align="center" class="TitPrinc">
					Parámetros Seguridad Lógica
				</td>
			</tr>
		</table>

				<table width="80%" align="center" border="0">
					<tr>
						<td align="center" class="SubTit" colspan="10">
							Maximo Numero de Intentos Fallidos
						</td>
					</tr>
					<tr>
						<td width="15%" class="datos" align="left">
							No. de Intentos Fallidos:
						</td>
						<td width="5%" align="left">
							<html:text property="intentosBloqueo" size="3"
								styleClass="datosTxtEntrada" title="intentosBloqueo"
								maxlength="4" styleId="curp"
								onkeypress="return KeyPressNum(0,0,this)" />
						</td>
						<td width="75%" align="left">
							<html:link href="javaScript:jsActualizarNoIntentos()"
								styleClass="boton" styleId="Consultar">Actualizar</html:link>
						</td>
					</tr>
					<tr>
						<td colspan="10">
							<br>
						</td>
					</tr>
					<tr>
						<td align="center" class="SubTit" colspan="10">
							Maximo Dias de Inactividad
						</td>
					</tr>
					<tr>
						<td width="15%" class="datos" align="left">
							Dias de inactividad:
						</td>
						<td width="5%" align="left">
							<html:text property="maxDiasInactividad" size="3"
								styleClass="datosTxtEntrada" title="maxDiasInactividad"
								maxlength="4" styleId="maxDiasInactividadId"
								onkeypress="return KeyPressNum(0,0,this)" />
						</td>
						<td width="75%" align="left">
							<html:link href="javaScript:jsActualizarDias()"
								styleClass="boton" styleId="Consultar">Actualizar</html:link>
						</td>
					</tr>
					
					<tr>
						<td colspan="10">
							<br>
						</td>
					</tr>
					<tr>
						<td align="center" class="SubTit" colspan="10">
							Maximo Dias Ultimo Password
						</td>
					</tr>
					<tr>
						<td width="15%" class="datos" align="left">
							Dias ultimo password:
						</td>
						<td width="5%" align="left">
							<html:text property="maxDiasCambioPass" size="3"
								styleClass="datosTxtEntrada" title="maxDiasCambioPass"
								maxlength="4" styleId="maxDiasCambioPassId"
								onkeypress="return KeyPressNum(0,0,this)" />
						</td>
						<td width="75%" align="left">
							<html:link href="javaScript:jsActualizarDiasConteo()"
								styleClass="boton" styleId="Consultar">Actualizar</html:link>
						</td>
					</tr>
					<tr>
						<td colspan="10">
							<br>
						</td>
					</tr>
					<tr>
						<td align="center" class="SubTit" colspan="10">
							Numero de Contraseñas Historicas a Validar:
						</td>
					</tr>
					<tr>
						<td width="15%" class="datos" align="left">
							Contraseñas historicas:
						</td>
						<td width="5%" align="left">
							<html:text property="maxPasswordsAValidar" size="3"
								styleClass="datosTxtEntrada" title="max Historico Contraseña"
								maxlength="4" styleId="maxPasswordsAValidarId"
								onkeypress="return KeyPressNum(0,0,this)" />
						</td>
						<td width="75%" align="left">
							<html:link href="javaScript:jsActualizarHistorico()"
								styleClass="boton" styleId="Consultar">Actualizar</html:link>
						</td>
					</tr>
					
					<tr>
							<td align="center" class="SubTit" colspan="10">
								Numero de Minutos para Recuperar sesión:
							</td>
					</tr>	
					
					<tr>
									<td width="15%" class="datos" align="left">
										No Minutos por sesión:
									</td>
									<td width="5%" align="left">
										<html:text property="minutosSesion" size="3"
											styleClass="datosTxtEntrada" title="intentosBloqueo"
											maxlength="4" styleId="minutosSesion"
											onkeypress="return KeyPressNum(0,0,this)" />
									</td>
									
									<td width="75%" align="left">
										<html:link href="javaScript:jsActualizarMinutosSesion()"
											styleClass="boton" styleId="Consultar">Actualizar</html:link>
									</td>
									
					</tr>
					
					<tr>
						<td colspan="10">
							<br>
						</td>
					</tr>					
					<tr>
						<td class="SubTit" width="20%" align="right" colspan="10">
							<nested:write property="mensajePersonalizado" />
						</td>
					</tr>
					
								
				</table>
				
			<tr>
				<td colspan="10">
					<br>
				</td>
			</tr>		
				
			
  <html:hidden property="op" styleId="op" /> 
  <html:hidden property="intentosBloqueo" styleId="intentosBloqueo" />
  <html:hidden property="maxDiasInactividad" styleId="maxDiasInactividad" />  
 
</html:form>
</div>
</body>
</html>