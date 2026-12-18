<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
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

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsSubmit(op){
  frmSimulador.op.value = op;
  frmSimulador.submit();
}

function jsPrintTable(){
	window.open("<%=request.getContextPath()%>/AmortizaVigentePDF.do?idOper=${amortiza.idOper}&idProsOper=${amortiza.idProsOper}","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
}

function jsRegresar(){
	document.location.href = '/siafa/criteriosConsulta.do?op=init'
}
</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/consultas/Tabla" >
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td>
        <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc"><bean:message key="tablaA.tituloprincipal"/></td>
          </tr>
        </table>
      </td>   
    </tr>
    
    <tr>
      <td>
      	<table  width="25%" align="center" border="0" cellspacing="0" cellpadding="0">
		     <tr>
		   	  <td>&nbsp;</td>
              <td class="datosDinamicos3" align="center"><bean:message key="general.razon.social"/></td>
		     </tr>
	    </table>
      </td>
    </tr>   
    
    
    <tr>
      <td>
        <table width="80%" align="center" border="0" cellspacing="0" cellpadding="0">
          <tr>
           <td>&nbsp;</td>
           <td class="datos"><bean:message key="tablaA.contrato"/></td>
           <td class="datosDinamicos3">${amortiza.txtContrato}</td>
           <td class="datos"><bean:message key="cargaCobros.referencia"/></td>
           <td class="datosDinamicos3">${amortiza.txtReferencia}</td>
           <td >&nbsp;</td>
           <td class="datos"><bean:message key="tablaA.nombre"/></td>
           <td class="datosDinamicos3">${amortiza.txtNombreCliente}</td>
           <td class="datos">Fecha Firma</td>
		   <td class="datosDinamicos3">${amortiza.fechaFirma}</td>
           
          </tr>
         </table>

      </td>      
    </tr>
    
    <logic:equal name="amortiza" property="tipoContratoComisionInteres" value="COVID">	
    <tr>
      <td>
        <table width="80%" align="center" border="0">
          <tr>
           <td>&nbsp;</td>
           <td class="LabelRed"><bean:write name="amortiza" property="mensajeTiempoCarencia"/></td>
          </tr>
         </table>

      </td>      
    </tr>
	</logic:equal>
    
  	<tr>
  	  <td>
  	     <table width="1150px"  align="center" border="0" cellspacing="0" cellpadding="0" class="EstiloFM" >
  	       <tr>
      	     <td>
   <display:table name="amortiza.lstTablaAmortiza" id="row" class="EstiloFM" pagesize="18" requestURI="/consultas/Tabla.do">
	             <display:column property="id.numeroRecibo" title="Recibo"  style="Width:60px;"  />				
		         <display:column property="lnkExigible" title="Fecha Vencimiento" style="Width:100px;" />
		         <display:column property="amortizaciones.insoluto" title="Saldo insoluto" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" style="Width:120px; text-align: right;" />
		         <display:column value="${row.amortizaciones.amortizacion + row.amortizaciones.extra}" title="Amortizacion" style="Width:120px; text-align: right;" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" />
		         <display:column property="amortizaciones.interes" title="Interes" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" style="Width:120px; text-align: right;" />
		         <display:column property="amortizaciones.iva" title="IVA" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" style="Width:120px; text-align: right;" />
		         <display:column property="lnkMensual" title="Mensualidad" style="Width:120px; text-align: right;" />
		         <display:column property="lnkComiInteres" title="Comision Interes" style="Width:120px; text-align: right;" />
		         <display:column property="lnkComiIva" title="Comision Iva" style="Width:120px; text-align: right;" />
		         <display:column property="lnkPago" title="Pago Nominal" style="Width:120px; text-align: right;" />
		         <display:column property="pagadaComiInteres" title="Pago Int Comision" style="Width:120px; text-align: right;" />
		         <display:column property="pagadaComiIva" title="Pago Iva Comision" style="Width:120px; text-align: right;" />
		         <display:column property="lnkMora" title="Pago Penalización" style="Width:120px; text-align: right;" />
		         <display:column property="lnkStatus" title="Estatus Recibo" style="Width:150px;" />
  		       </display:table>
             </td>
           </tr>
         </table>
      </td>
    </tr>
    <tr>
  	  <td>
    	<table width="1150px" align="center" border="0" cellspacing="0" cellpadding="0" class="EstiloFM" >
          <tr>
          	<td width="60px">&nbsp;</td>
          	<td width="100px">&nbsp;</td>
          	<td width="120px">&nbsp;</td>
          	<td width="120px" class="datos" align="left"><bean:message key="tablaA.etiqueta"/></td>
            <td width="120px" class="datos" align="center"><fmt:formatNumber value="${amortiza.dblAmortizacion}" type="currency"/></td>            
            <td width="120px" class="datos" align="right"><fmt:formatNumber value="${amortiza.dblInteres}" type="currency"/></td>
            <td width="120px" class="datos" align="right"><fmt:formatNumber value="${amortiza.dblIva}" type="currency"/></td>
            <td width="120px" class="datos" align="right"><fmt:formatNumber value="${amortiza.dblMensualidad}" type="currency"/></td>
            <td width="120px" class="datos" align="left"><fmt:formatNumber value="${amortiza.dblMoratorios}" type="currency"/></td>
            <td width="150px" class="datos"></td>
           </tr>              
        </table>
      </td>
    </tr>
  </table>
  <br>
  <tr>
    <td> <center>
      <a href="#" type="button" class="boton" id="btnRegresar" onclick="jsRegresar()" > Regresar </a>
	  <a href="#" type="button" class="boton" id="btnImprimir" onclick="jsPrintTable()" > Imprimir PDF </a>
	  </center>
	</td>
  </tr>
  <br>
  <br>	
</html:form>
</body>
</html>