<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html:html lang="true">
<head>
	<title><bean:message key="general.titulo"/></title>
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/media/css/EstiloFM.css">
	<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script>

function jsSubmit(datoRecibo){
  document.getElementById("op").value = "Aplicar";
  document.getElementById("idOper").value;
  document.getElementById("idProsOper").value;
  document.getElementById("numeroReciboParametro").value = datoRecibo;
  mostrarMascara();
  jsQuitaComas();
  document.forms[0].submit();	
}

function jsQuitaComas(){
	var x = document.forms[0].elements;
	for (var i=0; i<x.length; i++)
	{
	  	idInx = x[i].name.split(".");  		
		if( idInx[1]=="descMoratorios" )
  	{
  		x[i].value = strQuitaComas(x[i].value)
  	}
	}
}
  
function jsPonComas(){
	var x = document.forms[0].elements;
	for (var i=0; i<x.length; i++)
	{
	  	idInx = x[i].name.split(".");  		
		if( idInx[1]=="descMoratorios" )
  	{
  		x[i].value = strPonComas(x[i].value)
  	}
	}
}


</script>
</head>
<body onLoad="jsPonComas();iniciaMascara();">
	<botonTag:maskCobran/>
	<div id="divBody">
  <html:form method="POST" action="Moratorios" >
	<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
	  <tr>
		<td class="TitPrinc" align="center">Calculo de Moratorios</td>
	  </tr>
	  <tr><td>&nbsp;</td></tr>
	  
	  <tr>
		<td class="SubTit">Pantalla Individual de Moratorios</td>
	  </tr>
	  
	  <tr>
		<td>
		  <table width="100%" border="0" cellpadding="0" cellspacing="0">
			<tr class="datos">
			  <td>Numero Contrato</td>
			  <td class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="txtIdContrato" /></td>
			  <td>Numero Referencia</td>
			  <td class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="numeroReferencia" /></td>
			  <td>Cliente</td>
			  <td colspan="9" class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="txtNombreCliente" /></td>
			  <td>Prescriptor</td>
			  <td colspan="10" class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="txtPrescriptor" /></td>

			</tr>
			<tr class="datos">
			  <td >Proveedor</td>
			  <td class="datosDinamicos3" colspan="3"><bean:write name="frmCalculaMoratorios" property="txtProveedor" /></td>
			  <td >Auto</td>
			  <td colspan="9" class="datosDinamicos3">
			  	<bean:write name="frmCalculaMoratorios" property="txtMarca" />&nbsp;
			  	<bean:write name="frmCalculaMoratorios" property="txtModelo" />&nbsp;
			    <bean:write name="frmCalculaMoratorios" property="txtAnio" />
			  </td>	
			 <td>
			  Incidencias
			</td>
			<td  class="datosDinamicos3" >
			<bean:write name="frmCalculaMoratorios" property="txtIncidencias" />
			</td>
			<td>
			  Peor Cartera
			</td>
			<td  colspan="1" class="datosDinamicos3" >
			<bean:write name="frmCalculaMoratorios" property="txtPeorCartera" />
			</td>
			</tr>
			<tr class="datos">
			  <td width="9%">Saldo Insoluto</td>
			  <td width="9%" class="datosDinamicos3"><fmt:formatNumber value="${frmCalculaMoratorios.txtInsuluto}" type="currency" /></td>
			  <td width="5%" >Tasa</td>
			  <td width="7%" class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="txtTasa" /> %</td>
			  <td width="11%">Fecha Vencimiento</td>
			  <td colspan="4" class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="txtFechaVencimiento" /></td>
			  <!-- 
			  <td width="8%">Monto Pago</td>
			  <td colspan="4" class="datosDinamicos3"><fmt:formatNumber value="${frmCalculaMoratorios.txtMontoPago}" type="currency" /></td>
			   -->
			  <td width="8%"></td>
			  <td colspan="4" class="datosDinamicos3"></td>
			  <td width="7%"><bean:message key="calculaMoratorios.plazoLabel"/></td>
			  <td colspan="1" class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="txtPlazo" /></td>

			  <td width="5%"><bean:message key="calculaMoratorios.statusLabel"/></td>
			  <td width="8%" class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="txtStatus" /></td>  
			</tr>
		  </table>
		</td>
      </tr>
      <tr>
        <td>

        </td>
      </tr>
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
		<td class="SubTit">Lista de Moratorios Por Recibo</td>
	  </tr>
	  <tr><td>&nbsp;</td></tr>
	  <tr>
        <td>
          <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">  
	        <tr>
	          <td width="50">&nbsp;</td>
		      <td>
		  		<table width="995" align="center" border="0" cellspacing="0" cellpadding="0">
				  <tr class="datosConFondo">
			  	     
			  	     <td width="70" align="center">Recibo</td>
			  	     <td width="90" align="center">Vencimiento</td>
			  	     <td width="90" align="center">Mensualidad Nominal</td>
			  	     <td width="90" align="center">Mensualidad Covid</td>
			  	     <td width="90" align="center">Pendiente Nominal</td>
			  	     <td width="90" align="center">Pendiente Covid</td>
			  	     <td width="90" align="center">Moratorio Calculado</td>
			  	     <td width="110" align="center">Moratorio Asignado</td>
			  	     <td width="90" align="center">Pagado Moratorio</td>
			  	     <td width="90" align="center">Pendiente Moratorio</td>
			  	     <td width="90" align="center">Pendiente Total</td>
			  	     <logic:equal name="frmCalculaMoratorios" property="condonacionUsuario" value="usuarioGerencial"> 
			  	     <td width="90" align="center">Aplicar Asignacion</td>
			  	     </logic:equal>
			  	  </tr>
		  	    </table>			
		 	  </td>
		 	  <td width="50">&nbsp;</td>
	  	    </tr>
	        <tr>
	          <td>&nbsp;</td>
	          <td>
			      <table width="990" align="center" border="0" cellspacing="0" cellpadding="0">
	                <logic:notEmpty name="frmCalculaMoratorios" property="orderList">
	                  <logic:iterate id="calculaMoratoriosBean" name="frmCalculaMoratorios" property="orderList" type="finanmadrid.beans.procesos.cobros.CalculaMoratoriosBean" indexId="inx">	            
	                    <tr class="datos<bean:write name="calculaMoratoriosBean" property="registroPar"/>">
                          	
                          	<html:hidden name="calculaMoratoriosBean" property="saldoAmortiza" indexed="true"/>
                          	<html:hidden name="calculaMoratoriosBean" property="nominal" indexed="true"/>
                          	<html:hidden name="calculaMoratoriosBean" property="moratorios" indexed="true"/>
                          	<html:hidden name="calculaMoratoriosBean" property="gastosCobranza" indexed="true"/>
                          	<html:hidden name="calculaMoratoriosBean" property="ivaGastosCobranza" indexed="true"/>
                          	<html:hidden name="calculaMoratoriosBean" property="total" indexed="true"/>
                          	<html:hidden name="calculaMoratoriosBean" property="registroPar" indexed="true"/>
                          	<html:hidden name="calculaMoratoriosBean" property="tasaDiez" indexed="true"/>
                          	<html:hidden name="calculaMoratoriosBean" property="dobleTasa" indexed="true"/>
                          	<html:hidden name="calculaMoratoriosBean" property="moraAsignada" indexed="true"/>
                          	
                          	
                          
                          	 
                          <html:hidden name="calculaMoratoriosBean" property="moraPagada" indexed="true"/>	 
                          	 
                          <td width="70" align="center"><bean:write name="calculaMoratoriosBean" property="numeroRecibo"/></td>
                          <html:hidden name="calculaMoratoriosBean" property="numeroRecibo" indexed="true"/>
                          
			              <td width="90" align="center"><bean:write name="calculaMoratoriosBean" property="fechaExigibilidad"/></td>
			              <html:hidden name="calculaMoratoriosBean" property="fechaExigibilidad" indexed="true"/>
			              
			              <td width="90" align="right"><bean:write name="calculaMoratoriosBean" property="montoMensualidadNominal" format="$ ###,##0.00" /></td>
			              <html:hidden name="calculaMoratoriosBean" property="montoMensualidadNominal" indexed="true"/>
			              
			              <td width="90" align="right"><bean:write name="calculaMoratoriosBean" property="montoMensualidadCovid" format="$ ###,##0.00" /></td>
			              <html:hidden name="calculaMoratoriosBean" property="montoMensualidadCovid" indexed="true"/>
			              
			              <td width="90" align="right"><bean:write name="calculaMoratoriosBean" property="pendienteNominal" format="$ ###,##0.00" /></td>
			              <html:hidden name="calculaMoratoriosBean" property="pendienteNominal" indexed="true"/>
			              
			              <td width="90" align="right"><bean:write name="calculaMoratoriosBean" property="pendienteCovid" format="$ ###,##0.00" /></td>
			              <html:hidden name="calculaMoratoriosBean" property="pendienteCovid" indexed="true"/>
			              
			              <td width="90" align="right"><bean:write name="calculaMoratoriosBean" property="moratorioCalculado" format="$ ###,##0.00" /></td>
			              <html:hidden name="calculaMoratoriosBean" property="moratorioCalculado" indexed="true"/>
			              
			              <logic:equal name="frmCalculaMoratorios" property="condonacionUsuario" value="usuarioGerencial"> 
	                          <td width="103" align="center">
				                <html:text name="calculaMoratoriosBean" property="descMoratorios" styleClass="datosTxtEntrada" size="10" indexed="true" 
								 onkeypress="return KeyPressNum2(10,2,this)" onfocus="this.value=strQuitaComas(this.value)" onblur="this.value=strPonComas(this.value);" />
				              </td>	
			              </logic:equal>
			              <logic:equal name="frmCalculaMoratorios" property="condonacionUsuario" value="usuarioConvencional"> 
	                          <td width="90" align="right"><bean:write name="calculaMoratoriosBean" property="descMoratorios" format="$ ###,##0.00" /></td>
			              </logic:equal>
			              <html:hidden name="calculaMoratoriosBean" property="descMoratorios" indexed="true"/>
			              
			              <td width="90" align="right"><bean:write name="calculaMoratoriosBean" property="penalizacionCobrado" format="$ ###,##0.00" /></td>
			              <html:hidden name="calculaMoratoriosBean" property="penalizacionCobrado" indexed="true"/>
			              
			              <td width="90" align="right"><bean:write name="calculaMoratoriosBean" property="pendientePenalizacion" format="$ ###,##0.00" /></td>
			              <html:hidden name="calculaMoratoriosBean" property="pendientePenalizacion" indexed="true"/>
			              
			              <td width="90" align="right"><bean:write name="calculaMoratoriosBean" property="pendienteTotal" format="$ ###,##0.00" /></td>
			              <html:hidden name="calculaMoratoriosBean" property="pendienteTotal" indexed="true"/>
			              
			              <logic:equal name="frmCalculaMoratorios" property="condonacionUsuario" value="usuarioGerencial"> 
			              <td width="70" align="center">   
			              <a href="#" type="button" class="boton" onclick="jsSubmit(<bean:write name='calculaMoratoriosBean' property='numeroRecibo'/>)">
			              	<bean:write name="calculaMoratoriosBean" property="numeroRecibo"/>
			              </a>
			              </td>
			              </logic:equal>
                        </tr>
                      </logic:iterate>
                    </logic:notEmpty>
                   
			      </table>
			      <br>
			      <br>
			      <br>
			      <br>
		      </td>
	        </tr>
	        <tr>
	          <td>&nbsp;</td>
	          <td>
	            <table width="900" align="center" border="0" cellspacing="0" cellpadding="0">
	              <tr class="datos">
	                <td width="650">&nbsp;</td>
	                <td width="130">Total Impagados</td>
	                <td width="70" align="right"><fmt:formatNumber value="${frmCalculaMoratorios.montoTotalDeuda}" type="currency" /></td>
	              </tr>
	              
	              <tr class="datos">
	                <td width="650">&nbsp;</td>
	                <td width="130">Monto Mensualidades</td>
	                <td width="70" align="right"><fmt:formatNumber value="${frmCalculaMoratorios.totalMensualidades}" type="currency" /></td>
	              </tr>
	              
	              <tr class="datos">
	                <td width="650">&nbsp;</td>
	                <td width="130">Diferencia</td>
	                <td width="70" align="right"><fmt:formatNumber value="${frmCalculaMoratorios.diferenciaDeudaMensualidades}" type="currency" /></td>
	              </tr>
	              <!-- 
	              <tr class="datos">
	                <td width="650">&nbsp;</td>
	                <td width="130">&nbsp;</td>
	                <td align="right">
	                  <html:button property="btnAplicar" value="Aplicar" styleClass="boton" onclick="jsSubmit('Aplicar')"/>&nbsp;&nbsp;&nbsp; 
	                </td>
	              </tr>
	               -->
	            </table>
	          </td>
	          <td>&nbsp;</td>
	        </tr>
          </table>
        </td>
	  </tr>
    </table>
    
    <html:hidden property="op" styleId="op"/>
    <html:hidden property="idOper" styleId="idOper"/>
    <html:hidden property="idCobro" styleId="idCobro"/>
    <html:hidden property="numeroReciboParametro" styleId="numeroReciboParametro"/>
    <html:hidden property="idProsOper" styleId="idProsOper"/>
    
  </html:form>	
  </div>
</body>
</html:html>
