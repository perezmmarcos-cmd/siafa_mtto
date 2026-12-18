<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">  
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

<script>
	
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

	function jsLimpia()
	{
		document.getElementById("snsaldo").innerHTML="";
		document.getElementById("splazo").innerHTML="";
		document.getElementById("smensual").innerHTML="";
		document.getElementById("sliquida").innerHTML="";
		frmSimulador.txtFecha.value = "";
		frmSimulador.cboEsquema.value = "";
		if(frmSimulador.txtPago != undefined)
			frmSimulador.txtPago.value = "";
	}
	function jsSubmit(op)
	{
		frmSimulador.op.value = op;  
		fnMensajeProcesandoNew('<%=request.getContextPath()%>');
		if(frmSimulador.txtPago != undefined)
			frmSimulador.txtPago.value = strQuitaComas(frmSimulador.txtPago.value);
		frmSimulador.submit();
	}

	function jsGeneraPDF()
	{
		if(frmSimulador.cboEsquema.value == "" || frmSimulador.idProsOper.value == "")
			return;
		var cadena="idProsOper="+frmSimulador.idProsOper.value;
		cadena+="&esquema="+frmSimulador.cboEsquema.value;
		if(frmSimulador.txtFecha.value != "")
			cadena+="&fechaCalculo="+frmSimulador.txtFecha.value;
		if(frmSimulador.txtPago != undefined && frmSimulador.txtPago.value != "")
			cadena+="&pago="+strQuitaComas(frmSimulador.txtPago.value);
		window.open("<%=request.getContextPath()%>/PagoAnticipadoPDF.do?"+cadena,"","menubar=NO,resizable=YES,toolbar=YES,location=NO");  
	}

	function jsRegresar()
	{
		document.location.href = '<%=request.getContextPath()%>/criteriosConsulta.do?op=init'
	}
	
	function jsLoad()
	{
		if(frmSimulador.txtPago != undefined)
			frmSimulador.txtPago.value = strPonComas(frmSimulador.txtPago.value);
	}

</script>

</head>
<body leftmargin="0" onload="jsLoad();" class="GridItem" onKeyDown="javascript:jsVerificarF5()">
  <html:form method="POST" action="/consultas/Simulador" >
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
  	  <tr>
        <td class="TitPrinc"><bean:message key="simuladorP.tituloprincipal"/></td>
  	  </tr>
      <tr><td>&nbsp;</td></tr> 	
	  <tr>
		<td>
			<table width="90%" border="0" cellpadding="0" cellspacing="0">
				<logic:messagesPresent>
					<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
				</logic:messagesPresent>
				<html:messages id="msg" message="true">
					<tr class="datos"><td><bean:write name="msg"/></td></tr>
				</html:messages>
			</table>
		</td>
	  </tr>
  	  <tr>
  		<td>
  		  <table width="100%" border="0" cellspacing="0" cellpadding="0" >
  		    <tr>
  			  <td class="SubTit"><bean:message key="simuladorP.subtitulooperacion"/></td>
  			</tr>
  		  </table>
  		</td>
  	  </tr>
	  
  	  
  	  <tr>
  		<td>
  		  <table border="0" cellspacing="0" cellpadding="0" >
  		    <tr>
  			  <td class="datos"><bean:message key="simuladorP.contrato"/></td>
  			  <td class="datosDinamicos3"><bean:write name="frmSimulador" property="txtContrato"/></td>
  			  <td class="datos"><bean:message key="simuladorP.cliente"/></td>
			  <td class="datosDinamicos3" nowrap><bean:write property="txtCliente" name="frmSimulador"/></td>				
  			</tr>
  			<tr>
  			  <td class="datos"><bean:message key="simuladorP.monto"/></td>
  			  <td align="right" class="datosDinamicos3">
				<c:if test="${frmSmlPagos.txtMonto != null && frmSmlPagos.txtMonto != 'null'}" >
				<fmt:formatNumber value="${frmSmlPagos.txtMonto}" type="currency" />
				</c:if>
			  </td>
  			  <td class="datos"><bean:message key="simuladorP.saldo" /></td>
			  <td align="right" class="datosDinamicos3">
				<c:if test="${frmSmlPagos.txtSaldo != null && frmSmlPagos.txtSaldo != 'null'}" ><fmt:formatNumber value="${frmSmlPagos.txtSaldo}" type="currency" /></c:if>
			  </td>
  			  <td class="datos"><bean:message key="simuladorP.mensualidadantes"/></td>
  			  <td align="right" class="datosDinamicos3">
				<c:if test="${frmSmlPagos.txtMensualidadAntes != null && frmSmlPagos.txtMensualidadAntes != 'null'}" ><fmt:formatNumber value="${frmSmlPagos.txtMensualidadAntes}" type="currency" /></c:if>
			  </td>
			  <td class="datos"><bean:message key="catalog.tarifas.plazoInicial"/></td>
  			  <td align="right" class="datosDinamicos3"><bean:write name="frmSimulador" property="txtPlazo" /></td>
  			  <td class="datos"><bean:message key="simuladorP.plazoantes"/></td>
			  <td align="right" class="datosDinamicos3"><bean:write property="txtPlazoNow" name="frmSimulador"/></td>
			</tr>
		  </table>
  		</td>
  	  </tr>  	
  	  			  		
	  <logic:equal name="frmSimulador" property="muestraImpagados" value="S">					
	    <tr>
  		  <td>
  			<table width="100%" border="0" cellspacing="0" cellpadding="0" >
  			  <tr>
  				<td class="SubTit"><bean:message key="simuladorP.subtituloimpagados"/></td>
  			  </tr>
  			</table>
  		  </td>
  	    </tr> 
  	    <tr><td>&nbsp;</td></tr>  	
  	    <tr>
  	      <td align="center">
  	        <display:table  name="lstImpagados" pagesize="6" id="row" class="EstiloFM" style="datosConFondo" requestURI="/consultas/Simulador.do">
			  <display:column property="numeroRecibo" title="No. Recibo" style="Width:80px;" />
			  <display:column property="fechaExigibilidad" format="{0,date,dd/MM/yyyy}" title="Vencimiento" style="Width:110px;" />
			  <display:column property="saldoAmortizacion" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" title="Importe" style="Width:100px;" />
		      <display:column property="saldoInteres" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" title="Interes" style="Width:100px;" />
			  <display:column property="saldoIva" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" title="IVA" style="Width:100px;" />
			  <display:column property="nominal" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" title="Nominal" style="Width:90px;" />
			  <display:column property="moratorios" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" title="Moratorio" style="Width:110px;" />
			  <display:column property="ivaMoratorios" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" title="Iva Moratorios" style="Width:120px;"/>
			  <display:column property="cobranza" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" title="Cobranza" style="Width:110px;" />
			  <display:column property="mensualidad" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" title="Total" style="Width:110px;" />
            </display:table>
          </td>
        </tr>
        <tr><td>&nbsp;</td></tr> 
      </logic:equal>					  	  				
  	  <tr>
  		<td>
  		  <table width="100%" border="0" cellspacing="0" cellpadding="0" >
  			<tr>
  			  <td class="SubTit"><bean:message key="simuladorP.subtitulocalculos"/></td>
  			</tr>
  		  </table>   		    			
  		</td>
  	  </tr>
  	  <tr><td>&nbsp;</td></tr>  	
  	  
  	  
  	  <tr>
  	  <td>
  	  <table>
  	  <tr>
								            <td class="datos">Diferido Interes Inicial</td>
								             	<td class="datosNumero"><bean:write name="frmSmlPagos" property="origenComisionInteres" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Diferido Iva Inicial</td>
								             	<td class="datosNumero"><bean:write name="frmSmlPagos" property="origenComisionIva" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Diferido Interes Cobrado</td>
								             	<td class="datosNumero"><bean:write name="frmSmlPagos" property="cobradoComisionInteres" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Diferido Iva Cobrado</td>
								             	<td class="datosNumero"><bean:write name="frmSmlPagos" property="cobradoComisionIva" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Diferido Interes Pendiente</td>
								             	<td class="datosNumero"><bean:write name="frmSmlPagos" property="pendienteComisionInteres" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Diferido Iva Pendiente</td>
								             	<td class="datosNumero"><bean:write name="frmSmlPagos" property="pendienteComisionIva" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Comisión Interes Promedio</td>
								             	<td class="datosNumero"><bean:write name="frmSmlPagos" property="comisionInteresParcial" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Comisión Iva Promedio</td>
								             	<td class="datosNumero"><bean:write name="frmSmlPagos" property="comisionIvaParcial" format="$ ###,##0.00"/></td>
											</tr>											
  	  </table>
  	  </td>
  	  </tr>
  	  
											
  	  
  	  <tr>  	
  		<td>
			<table width="100%" border="0" cellspacing="0" cellpadding="0" >
				<tr>
					<td>
  		  <table align="left" width="50%" border="0" cellspacing="0" cellpadding="0">
  	        <tr>
  			  <td align="right" class="datos"><bean:message key="simuladorP.esquema"/></td>
  			  <td >
  			    <html:select property="cboEsquema" style="Width:180px;" styleClass="datos" onchange="jsSubmit('verificaEsquema')">
                  <html:optionsCollection property="lstEsquemas" label="nombre" value="valor"/>
                </html:select>
  			  </td>  					
  			</tr>
  			<tr>
  			  <td align="right" class="datos"><bean:message key="simuladorP.fecha"/></td>
  			  <td>
  			    <html:text property="txtFecha" size="12" readonly="true" styleClass="datosTxtEntrada"/>&nbsp;
					<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario" border="0"/>              
                	<script type="text/javascript">
                  		Calendar.setup({
                  		inputField     :    "txtFecha",
                  		ifFormat       :    "%d/%m/%Y",
                  		button         :    "imgCalendario"});
                	</script>
              </td>
              <td></td>
  			</tr>
  			<tr>
			<logic:equal name="frmSimulador" property="muestraAnticipo" value="S">
			  <td class="datos"><bean:message key="simuladorP.pago"/></td>
			  <td>
				<html:text property="txtPago" onkeypress="KeyPressNum2(12,2,this);" onfocus="this.value=strQuitaComas(this.value)"
				 onblur="this.value=strPonComas(this.value)" styleClass="datosTxtEntrada"/>
			  </td>
			</logic:equal>  
			</tr>
		  </table>														
  		</td>
  		<td>
  		  <table align="left" width="50%" border="0" cellspacing="0" cellpadding="0">
  	        <tr>
  			  <td class="datos" nowrap>
  			    <img onclick="jsSubmit('muestraImpagados')" src="<%=request.getContextPath()%>/media/images/folder_search.gif" id="imgFolder" border="0"/>  					
  				<bean:message key="simuladorP.impagados"/>
  			  </td>
			  <td class="datosDinamicos3" nowrap>
				<c:if test="${frmSmlPagos.txtImpagados != null && frmSmlPagos.txtImpagados != 'null'}" ><fmt:formatNumber value="${frmSmlPagos.txtImpagados}" type="currency" /></c:if>
			  </td>
  			</tr>
  			<tr>
  		      <td class="datos" nowrap><bean:message key="simuladorP.nuevosaldo"/></td>
			  <td class="datosDinamicos3" id="snsaldo">
				<c:if test="${frmSmlPagos.txtNuevoSaldo != null && frmSmlPagos.txtNuevoSaldo != 'null'}" ><fmt:formatNumber value="${frmSmlPagos.txtNuevoSaldo}" type="currency" /></c:if>
			  </td>
  			</tr>
  			<tr>
  			  <td class="datos" nowrap><bean:message key="simuladorP.plazo"/></td>
			  <td class="datosDinamicos3" id="splazo"><bean:write property="txtPlazoSimu" name="frmSimulador"/></td>					
			</tr>
			<tr>
  		      <td class="datos" nowrap><bean:message key="simuladorP.mensualidad"/></td>
			  <td class="datosDinamicos3" id="smensual">
				<c:if test="${frmSmlPagos.txtMensualidad != null && frmSmlPagos.txtMensualidad != 'null'}" ><fmt:formatNumber value="${frmSmlPagos.txtMensualidad}" type="currency" /></c:if>
			  </td>
  			</tr>
  			<tr>
  		      <td class="datos" nowrap><bean:message key="simuladorP.liquidacion"/></td>
			  <td class="datosDinamicos3" id="sliquida">
				<c:if test="${frmSmlPagos.txtLiquidacion != null && frmSmlPagos.txtLiquidacion != 'null'}" ><fmt:formatNumber value="${frmSmlPagos.txtLiquidacion}" type="currency" /></c:if>
			  </td>  					  									
  			</tr>	
		  </table>
  		</td>
  	  </tr>
  	  <tr>
  	  	<td>
  	  		<a href="#" type="button" class="boton" id="btnCalcular" onclick="jsSubmit('calcula')">Calcular</a>&nbsp;&nbsp;
        	<a href="#" type="button" class="boton" id="btnAmortiza" onclick="jsGeneraPDF()">Amortizacion</a>&nbsp;&nbsp;
            <a href="#" type="button" class="boton" id="btnLimpiar"  onclick="jsLimpia()">Limpiar</a>&nbsp;&nbsp;
        	<a href="#" type="button" class="boton" id="btnRegresar" onclick="jsRegresar()" >Regresar</a>
       	</td>
  	  </tr>
    </table>  
    <html:hidden property="op"/>
    <html:hidden property="muestraImpagados"/>  
    <html:hidden property="idProsOper"/>
    <html:hidden property="muestraAnticipo"/>
    </table>
 </html:form>
</body>
</html>