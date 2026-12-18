<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html:html>
<head>
	<title><bean:message key="rechazo.titulo"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/scoring.js'></script>
<script language="javascript"  src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script>
function jsVerificarF5(){
	var tecla=window.event.keyCode;
	if (tecla==116) {
	event.keyCode=0;
	event.returnValue=false;
	}
}

function jsGuardaMonto(monto,idCredito,montoPagar){
// 	if(montoPagar != monto.value)
// 		{
	
			scoring.guardaMontoMinimo( autorizacionesHomeForm.idScoringIndividual.value,idCredito, monto.value, function(resp){
				if (resp) {
					autorizacionesHomeForm.recalcular.value='SI';
					autorizacionesHomeForm.op.value = 'Calcular';
				}else{
					autorizacionesHomeForm.recalcular.value='NO';
					autorizacionesHomeForm.op.value = '';
				}
		// 		alert(autorizacionesHomeForm.recalcular.value);
			});
// 		}
}
function ponComasForm() {
	var x = document.getElementsByName('montoMinimo')
	var i;
	for (i = 0; i < x.length; i++) {	
		x[i].value = strPonComas(x[i].value);
	}	
}

</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()" onload="javascript:ponComasForm();">
	<html:form action="/scoring" method="post">
	<table width="100%" >
		<tr><td>
			<table width="100%">
	           		<tr><td class="SubTit">Edicion de pagos minimos</td></tr>
	         	</table>
	       	</td>
	   	</tr>
 		
	</table>
	<logic:notEmpty name="autorizacionesHomeForm" property="cuentasEdicion">
		<display:table name="autorizacionesHomeForm.cuentasEdicion" id="cta" class="EstiloFM"  style="Width: 100%;" >
			<display:column title="Num. Credito" headerClass="hd11" style="Width:10%; text-align: center; no-wrap;">
				${cta.idCredito}
			</display:column>
			<display:column title="Tipo de cuenta" headerClass="hd11" style="Width:10%; text-align: center; no-wrap;">
				${cta.idTipodeCuenta}
			</display:column>
			<display:column title="Saldo Actual" headerClass="hd11" style="Width:10%; text-align: center; no-wrap;" >
			<nested:write name="cta" property="saldoActual" format="$ #,##0.00" />
			</display:column>
			<display:column title="Saldo Vencido" headerClass="hd11" style="Width:10%; text-align: center; no-wrap;" >
				<nested:write name="cta" property="saldoVencido" format="$ #,##0.00" />
			</display:column>
			

			
			<display:column title="Estatus de la cuenta" headerClass="hd11" style="Width:10%; text-align: center; no-wrap;">
				<logic:empty name="cta" property="fechadeCierre" >ABIERTA</logic:empty>
				<logic:notEmpty name="cta" property="fechadeCierre" >CERRADA</logic:notEmpty>
			</display:column>
			
			<logic:notEqual name="cta" property="pagoMinimo" value="${cta.montoaPagar}">
				<display:column title="Pago Minimo" headerClass="hd11" style="Width:10%; background-color: yellow; text-align:center; no-wrap;" format="$ {0,number,0,000.00}">
					<html:text name="cta"  property="pagoMinimo" styleId="montoMinimo" onchange="jsGuardaMonto( this,${cta.idCredito},${cta.montoaPagar} );" onkeypress="return KeyPressNum2(10,2,this)"
                            onfocus="this.value=strQuitaComas(this.value)"  onblur="this.value=strPonComas(this.value);" styleClass="input-upper">
				</html:text>
				</display:column>
			</logic:notEqual>
			
			<logic:equal name="cta" property="pagoMinimo" value="${cta.montoaPagar}">
				<display:column title="Pago Minimo" headerClass="hd11" style="Width:10%; text-align: center; no-wrap;" >
					<html:text name="cta" property="pagoMinimo" styleId="montoMinimo" onchange="jsGuardaMonto( this,${cta.idCredito},${cta.montoaPagar} );" onkeypress="return KeyPressNum2(10,2,this)"
                            onfocus="this.value=strQuitaComas(this.value)"  onblur="this.value=strPonComas(this.value);" styleClass="input-upper">
				</html:text>
				</display:column>
			</logic:equal>
			<display:column title="Monto pagar" headerClass="hd11" style="Width:10%; text-align: center; no-wrap;" >
				<nested:write name="cta" property="montoaPagar" format="$ #,##0.00" />
			</display:column>
		</display:table>
	</logic:notEmpty>
	<table >
		<tr>
			<td>
				
			</td>
		</tr>
	</table>

	<table width="100%" >
		<tr>
			<td width="100%">
				<table width="100%" border="0" cellpadding="0" cellspacing="0">
					<html:messages id="msg" message="true">
						<tr class="datos"><td><bean:write name="msg"/></td></tr>
					</html:messages>
				</table>
			</td>
		</tr> 
	</table>

	
			
	<html:hidden property = "op" />
	<html:hidden property = "idScoringIndividual" />
	<html:hidden property = "recalcular" value="NO"/>

	</html:form>
</body>
</html:html>

