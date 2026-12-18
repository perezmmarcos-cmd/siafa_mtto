<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-tiles" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html:html lang="true">
<head>
	<title><bean:message key="general.titulo"/></title>
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/media/css/EstiloFM.css">
	<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script>

function jsSubmit(op)
{
  frmCalculaMoratorios.op.value = op;
  jsQuitaComas();
  mostrarMascara(); 
  frmCalculaMoratorios.submit();
}

  function jsQuitaComas()
  {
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
  
  function jsPonComas()
  {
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
<body onLoad="iniciaMascara();jsPonComas();">
	<botonTag:maskCobran/>
	<div id="divBody">
  <html:form method="POST" action="/mdoProcesos/cobros/CalculaMoratorios" >
	<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
	  <tr>
		<td class="TitPrinc" align="center"><bean:message key="calculaMoratorios.titleIncumplimientos" /></td>
	  </tr>
	  <tr><td>&nbsp;</td></tr>
	  <tr>
	 	<td class="SubTit">Calculo Moratorios 
	 	</td>
	  </tr>
	  <tr>
		<td>
		  <table width="90%" border="0" cellpadding="0" cellspacing="0">
			<tr class="datos">
			  <td ><bean:message key="calculaMoratorios.contratoLabel"/></td>
			  <td class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="txtIdContrato" /></td>
			  <td><bean:message key="cargaCobros.referencia"/></td>
			  <td class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="reference" /></td>
			  <td ><bean:message key="calculaMoratorios.clienteLabel"/></td>
			  <td class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="txtNombreCliente" /></td>
			  <td ><bean:message key="calculaMoratorios.prescriptorLabel"/></td>
			  <td class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="txtPrescriptor" /></td>
			</tr>
			<tr class="datos">
			  <td ><bean:message key="calculaMoratorios.proveedorLabel"/></td>
			  <td class="datosDinamicos3" colspan="3"><bean:write name="frmCalculaMoratorios" property="txtProveedor" /></td>
			  <td ><bean:message key="calculaMoratorios.autoLabel"/></td>
			  <td class="datosDinamicos3">
			  	<bean:write name="frmCalculaMoratorios" property="txtMarca" />&nbsp;
			  	<bean:write name="frmCalculaMoratorios" property="txtModelo" />&nbsp;
			    <bean:write name="frmCalculaMoratorios" property="txtAnio" />
			  </td>	  
			</tr>
		  </table>
		</td>
      </tr>
      <tr>
        <td>
          <table width="90%" border="0" cellpadding="0" cellspacing="0">
			<tr class="datos">
			  <td width="9%"><bean:message key="calculaMoratorios.insulutoLabel"/></td>
			  <td width="9%" class="datosDinamicos3"><fmt:formatNumber value="${frmMoras.txtInsuluto}" type="currency" /></td>
			  <td width="5%" ><bean:message key="calculaMoratorios.tasaLabel"/></td>
			  <td width="7%" class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="txtTasa" /> %</td>
			  <td width="5%"><bean:message key="calculaMoratorios.plazoLabel"/></td>
			  <td width="5%" class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="txtPlazo" /></td>
			  <td width="11%"><bean:message key="calculaMoratorios.fechafinalLabel"/></td>
			  <td width="7%" class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="txtFechaVencimiento" /></td>
			  <td width="7%"><bean:message key="calculaMoratorios.montopagoLabel"/></td>
			  <td width="9%" class="datosDinamicos3"><fmt:formatNumber value="${frmMoras.txtMontoPago}" type="currency" /></td>
			  <td width="5%"><bean:message key="calculaMoratorios.statusLabel"/></td>
			  <td width="8%" class="datosDinamicos3"><bean:write name="frmCalculaMoratorios" property="txtStatus" /></td>  
			</tr>
          </table>
        </td>
      </tr>
	  <tr>
		<td class="SubTit"><bean:message key="calculaMoratorios.listaImpagadosTitle" /></td>
	  </tr>
	  <tr><td>&nbsp;</td></tr>
	  <tr>
        <td>
          <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">  
	        <tr>
	          <td width="50">&nbsp;</td>
		      <td>
		  		<table width="990" align="center" border="0" cellspacing="0" cellpadding="0">
				  <tr class="datosConFondo">
			  	    <td width="70" align="center"><bean:message key="calculaMoratorios.numeroReciboLabel"></bean:message></td>
			  	    <td width="90" align="center"><bean:message key="calculaMoratorios.vencimientoLabel"></bean:message></td>
			  	    <td width="90" align="center"><bean:message key="calculaMoratorios.nominalLabel"></bean:message></td>
			  	    <td width="90" align="center"><bean:message key="calculaMoratorios.importeLabel"></bean:message></td>			  	    
			  	    <td width="90" align="center"><bean:message key="calculaMoratorios.tasaDiez"></bean:message></td>
			  	    <td width="90" align="center"><bean:message key="calculaMoratorios.dobleTasa"></bean:message></td>
			  	    <td width="90" align="center"><bean:message key="calculaMoratorios.moraAsignadaLabel"></bean:message></td>
			  	    <td width="90" align="center"><bean:message key="calculaMoratorios.moraPagadaLabel"></bean:message></td>
			  	    <td width="90" align="center"><bean:message key="calculaMoratorios.difMoratorio"></bean:message></td>
			  	    <td width="103" align="center">
			  	    	Asignando<br>
			  	    	<bean:message key="calculaMoratorios.moratorioCobranzaLabel" />
			  	    </td>			  	    
			  	    <td width="90" align="center"><bean:message key="calculaMoratorios.totalLabel"></bean:message></td>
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
	                  <logic:iterate id="calculaMoratoriosBean" name="frmCalculaMoratorios" property="orderList" 
	                      type="finanmadrid.beans.procesos.cobros.CalculaMoratoriosBean" indexId="inx">	            
	                    <tr class="datos<bean:write name="calculaMoratoriosBean" property="registroPar"/>">
                          <td width="70" align="center"><bean:write name="calculaMoratoriosBean" property="numeroRecibo"/></td>
			              <td width="90" align="center"><bean:write name="calculaMoratoriosBean" property="fechaExigibilidad"/></td>
			              <td width="90" align="center"><bean:write name="calculaMoratoriosBean" property="nominalMnd"/></td>
			              <td width="90" align="center"><bean:write name="calculaMoratoriosBean" property="saldoAmortizaMnd"/></td>			              
			              <td width="90" align="center"><bean:write name="calculaMoratoriosBean" property="tasaDiezMnd"/></td>
			              <td width="90" align="center"><bean:write name="calculaMoratoriosBean" property="dobleTasaMnd"/></td>
			              <td width="90" align="center"><bean:write name="calculaMoratoriosBean" property="moraAsignadaMnd"/></td>
			              <td width="90" align="center"><bean:write name="calculaMoratoriosBean" property="moraPagadaMnd"/></td>
			              <td width="90" align="center"><bean:write name="calculaMoratoriosBean" property="pendienteMoraMnd"/></td>
			              
			                <logic:equal name="frmCalculaMoratorios" property="condonacionUsuario" value="usuarioConvencional">
					          	 	<td width="103" align="center">
					          	 	<nested:write name="calculaMoratoriosBean" property="descMoratorios" />
		                      		</td>	
		                      </logic:equal>
				              
				              <logic:equal name="frmCalculaMoratorios" property="condonacionUsuario" value="usuarioGerencial">
					              <td width="103" align="center">
					                <html:text name="calculaMoratoriosBean" property="descMoratorios" styleClass="datosTxtEntrada"
					                 size="10" indexed="true" onkeypress="return KeyPressNum2(10,2,this)"
					                 onfocus="this.value=strQuitaComas(this.value)" onblur="this.value=strPonComas(this.value);" />				              
					              </td>		
					         </logic:equal>
			             
			              
			             <!-- 
			             <logic:equal name="frmCalculaMoratorios" property="muestraEdicionMoratorio" value="N"> 
				                  <td width="103" align="center">
					                <html:text name="calculaMoratoriosBean" property="descMoratorios" styleClass="datosTxtEntrada"
					                 size="10" indexed="true" onkeypress="return KeyPressNum2(10,2,this)"
					                 onfocus="this.value=strQuitaComas(this.value)" onblur="this.value=strPonComas(this.value);" />				              
					              </td>		
					     </logic:equal> 
			              --> 
			              
			              	            
                          <td width="90" align="right">
                          	<bean:write name="calculaMoratoriosBean" property="totalMnd"/>
                          	<html:hidden name="calculaMoratoriosBean" property="numeroRecibo" indexed="true"/>
                          	<html:hidden name="calculaMoratoriosBean" property="fechaExigibilidad" indexed="true"/>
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
                          </td>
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
	                <td width="130"><bean:message key="calculaMoratorios.totalImpagadosLabel" /></td>
	                <td width="70" align="right"><fmt:formatNumber value="${frmMoras.txtTotalImpagados}" type="currency"/></td>
	              </tr>
	              <tr class="datos">
	                <td align="center">
	                	<table width="90%" border="0" cellpadding="0" cellspacing="0"> 
	                		<logic:messagesPresent>
								<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
							</logic:messagesPresent>
							<html:messages id="msg" message="true">
								<tr class="datos"><td><bean:write name="msg"/></td></tr>
							</html:messages>
						</table>
	                </td>
	                <td><bean:message key="calculaMoratorios.montoPagoLabel"/></td>
	                <td align="right"><fmt:formatNumber value="${frmMoras.txtMontoPago}" type="currency"/></td>
	              </tr>
	              <tr class="datos">
	                <td align="right">
	                  <html:button property="btnCalcular" value="Calcular" styleClass="boton" onclick="jsSubmit('Calcular')"/>&nbsp;&nbsp;&nbsp;
	                  <html:button property="btnAplicar" value="Aplicar" styleClass="boton" onclick="jsSubmit('Aplicar')"/>&nbsp;&nbsp;&nbsp; 
	                </td>
	                <td><bean:message key="calculaMoratorios.pagoVsLabel" /></td>
	                <td align="right"><fmt:formatNumber value="${frmMoras.txtPagoVsImpagados}" type="currency"/></td>
	              </tr>
	            </table>
	          </td>
	          <td>&nbsp;</td>
	        </tr>
          </table>
        </td>
	  </tr>
	</table>
	<html:hidden property="op"/>
	<html:hidden property="idOper"/>
	<html:hidden property="idCobro"/>
  </html:form>
  </div>
</body>
</html:html>