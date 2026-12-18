<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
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
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

<script>
function jsSubmit(op){
  	frmLiquidacion.op.value = op;  
  	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
  	frmLiquidacion.submit();
}

function jsCancelar(){
	window.close();
}
</script>

</head>
<body>
  <html:form method="POST" action="/mdoProcesos/cobros/CalculaLiquidacion" >
    <table width="360" border="0" cellspacing="0" cellpadding="0">
  	  <tr>
        <td class="TitPrinc"><bean:message key="liquidacion.tituloprincipal"/></td>
  	  </tr>
      <tr><td>&nbsp;</td></tr> 	 	   	
  	  <tr>  	
  		<td>
  		  <table align="center" width="95%" border="0" cellspacing="0" cellpadding="0"> 	
  		  									<tr>
								            	<td class="datos">Diferido Interes Inicial</td>
								             	<td class="datosNumero"><bean:write name="frmLiquidacion" property="origenComisionInteres" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Diferido Iva Inicial</td>
								             	<td class="datosNumero"><bean:write name="frmLiquidacion" property="origenComisionIva" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Diferido Interes Cobrado</td>
								             	<td class="datosNumero"><bean:write name="frmLiquidacion" property="cobradoComisionInteres" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Diferido Iva Cobrado</td>
								             	<td class="datosNumero"><bean:write name="frmLiquidacion" property="cobradoComisionIva" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Diferido Interes Pendiente</td>
								             	<td class="datosNumero"><bean:write name="frmLiquidacion" property="pendienteComisionInteres" format="$ ###,##0.00"/></td>
											</tr>
											<tr>
								            	<td class="datos">Diferido Iva Pendiente</td>
								             	<td class="datosNumero"><bean:write name="frmLiquidacion" property="pendienteComisionIva" format="$ ###,##0.00"/></td>
											</tr>
  		  
  		          
  			<tr>
  			  <td class="datos"><bean:message key="liquidacion.saldoInsoluto"/></td>
			  <td class="datosDinamicos3"><bean:write property="txtSaldoInsoluto" name="frmLiquidacion" format="$0,000.00"/></td> 
			</tr>
			<tr>
  			  <td class="datos"><bean:message key="liquidacion.impagados"/></td>
			  <td class="datosDinamicos3"><bean:write property="txtImpagados" name="frmLiquidacion" format="$0,000.00"/></td> 
			</tr>
			<tr>
  			  <td class="datos"><bean:message key="liquidacion.importeDeposito"/></td>
			  <td class="datosDinamicos3"><bean:write property="txtImporteDeposito" name="frmLiquidacion" format="$0,000.00"/></td> 
			</tr>
  			<tr>
  			  <td align="right" class="datos"><bean:message key="liquidacion.fechaLiquidacion"/></td>
  			  <td>
  			    <html:text styleId="txtFechaLiquidacion" property="txtFechaLiquidacion" size="12" readonly="true" styleClass="datosTxtEntrada"/>&nbsp;
					<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario" border="0"/>
					<script type="text/javascript">
                  		Calendar.setup({
                  			inputField :  "txtFechaLiquidacion",
                  			ifFormat   :  "%d/%m/%Y",
                  			button     :  "imgCalendario"});
                	</script>
					<a
						href="javascript:MuestraCalendario(document.getElementById('txtFechaLiquidacion'),'<%=request.getContextPath()%>/general/','false')">
						<img name="imgFecFin" alt="Indicar la fecha"
							align="middle" border="0"
							src="<%=request.getContextPath()%>/images/calendar.gif" />
					</a>
               		
              </td> 					  									
  			</tr>
  			<logic:equal name="frmLiquidacion" property="muestraTotal" value="S">
  			  <tr>
  			    <td class="datos"><bean:message key="liquidacion.totalLiquidar"/></td>
			    <td class="datosDinamicos3"><bean:write property="txtTotalLiquidar" name="frmLiquidacion" format="###,###,##0.00"/></td> 
			  </tr>
  			</logic:equal> 
  			<tr><td colspan="2">&nbsp;</td></tr> 
  			<tr><td colspan="2" class="datos"><bean:write name="frmLiquidacion" property="msg"/></td></tr> 
			<tr>
              <td colspan="2">
                &nbsp;
                <html:button property="btnCargar" value="Calcular" styleClass="boton" onclick="jsSubmit('calcular')"/>
                <!--
                <logic:empty name="frmLiquidacion" property="msg">
                	<html:button property="btnCargar" value="Guardar" styleClass="boton" onclick="jsSubmit('guardar')"/>
                </logic:empty>
                -->
                <html:button property="btnCargar" value="Cancelar" styleClass="boton" onclick="jsCancelar()"/>
              </td> 					  									
  			</tr>  			  			
		  </table>														
  		</td>
  	  </tr>  	     	
    </table>  
    <html:hidden property="op"/>
    <html:hidden property="muestraTotal"/>
    <html:hidden property="idProsOper"/>
    <html:hidden property="idDetCobro"/>
  </html:form>
</body>
</html>