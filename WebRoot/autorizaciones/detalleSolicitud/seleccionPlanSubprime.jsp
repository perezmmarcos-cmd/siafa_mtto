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


function jsGuardarSubprime() {
	
	if(     document.getElementById("montoMaximo").value == "" || 
			document.getElementById("historicoMop").value == "" || 
			document.getElementById("historicoMopPagosFijos").value == "" ||
			document.getElementById("plazoMinimo").value == "" ||
			document.getElementById("plazoMaximo").value == "" ||
			document.getElementById("mesesLaboral").value == "" ||
			document.getElementById("bcScore").value == "" ||
			document.getElementById("capacidadPago").value == "" ||
			document.getElementById("aniosMinimo").value == "" ||
			document.getElementById("aniosMaximo").value == "" ||
			document.getElementById("mesesDomi").value == "" ||
			document.getElementById("montoMaximoRule1").value == "" ||
			document.getElementById("montoEngancheMinimoAval").value == "" ||
			document.getElementById("montoEngancheMinimoRule5").value == ""  ||
			document.getElementById("calc1AutomotrizHipotecaMopmayora3MontomaximoMayora").value == "" ||
			document.getElementById("calc1RevolvPagosfijosMop97MontomaximoMayora").value == "" ||
			document.getElementById("calc1RevolvPagosfijosMop97MontomaximoMenora").value == "" ||
			document.getElementById("calc1RevolvPagosfijosMop96MontomaximoMayora").value == "" ||
			document.getElementById("calc1RevolvPagosfijosMop96MontomaximoMenora").value == "" ||
			document.getElementById("calc1RevolvPagosfijosMopmayor3MontomaximoMayora").value == "" ||
			document.getElementById("calcSoportePagosFijosPorcentajeEnganche").value == "" ||
			document.getElementById("calcValidafinalMesesLaboradosConBcscorecero").value == "" ||
			document.getElementById("calcValidafinalMontofinanciadoMenor").value == ""
				
	){
		
		alert('Favor de ingresar todos los datos..');
							 
	}else{
		document.getElementById("op").value = "Guardar";	
		 mostrarMascara();
	  	 document.forms[0].submit();
	}
}



</script>

</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/SeleccionPlanesSubprimeAction">
		  <table width="100%" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td>
		        <table width="100%" height="30" border="0" cellspacing="0" cellpadding="0">
				<logic:messagesPresent>
					<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
				</logic:messagesPresent>
				<html:messages id="msg" message="true">
					<tr class="datos"><td><bean:write name="msg"/></td></tr>
				</html:messages>
		        </table>
		      </td>
		    </tr>
		   </table>

		  <table width="100%" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td class="LabelRed">
		        <nested:write name="frmSeleccionPlanSubprime" property="mensajeEstudio"  />
		      </td>
		    </tr>
		   </table>
		
		 <table width="100%" border="0" align="center" >
				    <tr>
				    <td>
				    	
					    <table width="100%" align="center" >   
					 	<tr>
					 	<td class="SubTit" colspan="10">
					 	Editor de Parametros Calculadora Subprime
					 	</td>
					 	</tr>
						</table>
						
				 	</td>
				 	</tr>
		</table>


	<table width="100%" border="0" align="center">
	
				<tr>
				<td class="LabelRed" align="left" width="35%" >
					Prospecto: <nested:write name="frmSeleccionPlanSubprime" property="nombreCliente"  />
				</td>
				<td class="LabelRed" align="left" width="35%" >
					Solicitud: <nested:write name="frmSeleccionPlanSubprime" property="idProsOper"  />
				</td>
				</tr>
	
	
			<tr>
				<td class="datos" align="left" width="35%" >
					*monto maximo para pagos fijos:
				</td>
				<td align="left" width="15%">
					<html:text  name="frmSeleccionPlanSubprime" property="montoMaximo"	styleId="montoMaximo"  />
				</td>

			</tr>
			
			<tr>
				<td class="datos" align="left" width="35%" >
					*historico de mop:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="historicoMop"	styleId="historicoMop"  />
				</td>
			</tr>
			
			<tr>
				<td class="datos" align="left" width="35%" >
					*historico de mop pagos fijos:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="historicoMopPagosFijos"	styleId="historicoMopPagosFijos"  />
				</td>
			</tr>
			

			
						<tr>
				<td class="datos" align="left" width="35%" >
					*bc score:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="bcScore"	styleId="bcScore"  />
				</td>
			</tr>
			

												<tr>
				<td class="datos" align="left" width="35%" >
					*cuentas calcula automotriz o hipoteca mop mayor a 3 'monto maximo' mayor a:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="calc1AutomotrizHipotecaMopmayora3MontomaximoMayora"	styleId="calc1AutomotrizHipotecaMopmayora3MontomaximoMayora"  />
				</td>
			</tr>
			
												<tr>
				<td class="datos" align="left" width="35%" >
					*cuentas calcula revolv o pagos fijos mop 97 'monto maximo' mayor a:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="calc1RevolvPagosfijosMop97MontomaximoMayora"	styleId="calc1RevolvPagosfijosMop97MontomaximoMayora"  />
				</td>
			</tr>
			
												<tr>
				<td class="datos" align="left" width="35%" >
					*cuentas calcula revolv o pagos fijos mop 97 'monto maximo' menor a:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="calc1RevolvPagosfijosMop97MontomaximoMenora"	styleId="calc1RevolvPagosfijosMop97MontomaximoMenora"  />
				</td>
			</tr>
			
												<tr>
				<td class="datos" align="left" width="35%" >
					*cuentas calcula revolv y pagos fijos mop 96 'monto maximo' mayor a:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="calc1RevolvPagosfijosMop96MontomaximoMayora"	styleId="calc1RevolvPagosfijosMop96MontomaximoMayora"  />
				</td>
			</tr>
			
												<tr>
				<td class="datos" align="left" width="35%" >
					*cuentas calcula revolv o pagos fijos mop 96 'monto maximo' menor a:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="calc1RevolvPagosfijosMop96MontomaximoMenora"	styleId="calc1RevolvPagosfijosMop96MontomaximoMenora"  />
				</td>
			</tr>
			
												<tr>
				<td class="datos" align="left" width="35%" >
					*cuentas calcula revolv o pagos fijos mop mayor a 3 'monto maximo' mayor a:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="calc1RevolvPagosfijosMopmayor3MontomaximoMayora"	styleId="calc1RevolvPagosfijosMopmayor3MontomaximoMayora"  />
				</td>
			</tr>
			
												<tr>
				<td class="datos" align="left" width="35%" >
					*cuentas soporte pagos fijos 'porcentaje enganche':
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="calcSoportePagosFijosPorcentajeEnganche"	styleId="calcSoportePagosFijosPorcentajeEnganche"  />
				</td>
			</tr>
			
												<tr>
				<td class="datos" align="left" width="35%" >
					*validacion final 'meses laborales' con bcscore cero:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="calcValidafinalMesesLaboradosConBcscorecero"	styleId="calcValidafinalMesesLaboradosConBcscorecero"  />
				</td>
			</tr>
			
												<tr>
				<td class="datos" align="left" width="35%" >
					*validacion final 'monto financiar':
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="calcValidafinalMontofinanciadoMenor"	styleId="calcValidafinalMontofinanciadoMenor"  />
				</td>
			</tr>
	
			
			
			
						<tr>
				<td class="datos" align="left" width="35%" >
					--plazo minimo:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="plazoMinimo"	styleId="plazoMinimo"  />
				</td>
			</tr>
			
						<tr>
				<td class="datos" align="left" width="35%" >
					--plazo maximo:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="plazoMaximo"	styleId="plazoMaximo"  />
				</td>
			</tr>
			
						<tr>
				<td class="datos" align="left" width="35%" >
					--meses laboral:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="mesesLaboral"	styleId="mesesLaboral"  />
				</td>
			</tr>
			
									<tr>
				<td class="datos" align="left" width="35%" >
					--meses laboral sin bc:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="mesesLaboralSinBc"	styleId="mesesLaboralSinBc"  />
				</td>
			</tr>
			
									<tr>
				<td class="datos" align="left" width="35%" >
					--capacidad pago:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="capacidadPago"	styleId="capacidadPago"  />
				</td>
			</tr>
			
						<tr>
				<td class="datos" align="left" width="35%" >
					--anios edad minimo:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="aniosMinimo"	styleId="aniosMinimo"  />
				</td>
			</tr>
			
						<tr>
				<td class="datos" align="left" width="35%" >
					--anios edad maximo:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="aniosMaximo"	styleId="aniosMaximo"  />
				</td>
			</tr>
			
						<tr>
				<td class="datos" align="left" width="35%" >
					--meses domicilio:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="mesesDomi"	styleId="mesesDomi"  />
				</td>
			</tr>
			
									<tr>
				<td class="datos" align="left" width="35%" >
					--'numero de creditos' con subprime vigente:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="cuantosClientesSubprime"	styleId="cuantosClientesSubprime"  />
				</td>
			</tr>
			
			
			
			
									<tr>
				<td class="datos" align="left" width="35%" >
					--bc score actual 0 con 'monto maximo':
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="montoMaximoRule1"	styleId="montoMaximoRule1"  />
				</td>
			</tr>
			
			
									<tr>
				<td class="datos" align="left" width="35%" >
					--'enganche minimo' con avales:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="montoEngancheMinimoAval"	styleId="montoEngancheMinimoAval"  />
				</td>
			</tr>
			
									<tr>
				<td class="datos" align="left" width="35%" >
					--'enganche minimo' por tener bcscore 0, empleo con 2 años y edad >= 22 años:
				</td>
				<td align="left" width="35%">
					<html:text  name="frmSeleccionPlanSubprime" property="montoEngancheMinimoRule5"	styleId="montoEngancheMinimoRule5"  />
				</td>
			</tr>
			
			
			
			
			
			
			<tr>
				<td align="left" width="10%">
						<html:button property="guardar" value="Guardar" styleClass="boton"  onclick="jsGuardarSubprime();"/>
				</td>
			</tr>			
			
			
			
			
	
	</table>


   <html:hidden property="op" styleId="op" />
   <html:hidden property="idProsOper" styleId="idProsOper" />
   
</html:form>
</div>
</body>
</html>
