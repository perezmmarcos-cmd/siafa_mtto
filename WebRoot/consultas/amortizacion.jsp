<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsSubmit(op)
{
}
</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/Amortizacion" >
  <table border="0" cellspacing="0" cellpadding="0">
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
    	<td align="CENTER">
        	<table width="70%" border="0" cellspacing="0" cellpadding="0">
           		<tr>
	    			<td class="datos"><bean:message key="tablaA.contrato"/></td>
	    			<td class="datosDinamicos3">${bnAmtz.oper.numeroContrato}</td>
	    			<td class="datos"><bean:message key="tablaA.nombre"/></td>
	    			<td class="datosDinamicos3">${bnAmtz.client.nombre}&nbsp;${bnAmtz.client.paterno}&nbsp;${bnAmtz.client.materno}</td>
	    			<td class="datos">Fecha Firma</td>
	    			<td class="datosDinamicos3">${bnAmtz.fechaFirmaTxt}</td>
	      		</tr>
        	</table>
      	</td>
    </tr>
  	<tr>
  	  <td align="center">
  	      	<br/>
  	     <table align="center"  width="1205px" border="0" cellspacing="0" cellpadding="0" class="EstiloFM" style="datosConFondo">
  	       <tr>
      	     <td>
               <display:table name="bnAmtz.lstAmortiza" id="row" class="EstiloFM" style="datosConFondo" pagesize="18" requestURI="/Amortizacion.do">
	             <display:column property="id.numeroRecibo"  titleKey="numeroReciboLabel" style="Width:90px;" />
				 <display:column property="amortizaciones" titleKey="generaDomiciliado.fechaExigibilidad" style="Width:105px;" decorator="finanmadrid.comun.dominio.decora.ExigeColumnDecora" />
				 <display:column property="amortizaciones.insoluto" titleKey="liquidacion.saldoInsoluto" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" style="Width:130px; text-align: right;" />
				 <display:column titleKey="simuladorP.mensualidad" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" style="Width:130px; text-align: right;" >
		         	${ row.amortizaciones.amortizacion + row.amortizaciones.extra + row.amortizaciones.interes + row.amortizaciones.iva }
		         </display:column>
				 <display:column titleKey="amortizacion.moratorio" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" style="Width:130px; text-align: right;" >
		         	${ row.penalizaciones.importe + row.penalizaciones.iva }
		         </display:column>
				 <display:column title="Cobrado" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" style="Width:130px; text-align: right;" >
		         	${  row.cobroAmortizacionIn + row.cobroInteresIn + row.cobroIvaIn + 
		         		row.cobroAmortizacionOut + row.cobroInteresOut + row.cobroIvaOut +
						row.cobroPenaIn + row.cobroIvaPenaIn + row.cobroPenaOut + row.cobroIvaPenaOut}
		         </display:column>
				 <display:column property="detCobros.cobros.fechaCobro" titleKey="cargaCobros.fecha_pago" style="Width:120px; text-align: center;" decorator="finanmadrid.comun.dominio.decora.FechaColDeco" />
				 <display:column property="lnkIncidencia" title="Incidencias" style="Width:100px; text-align: center;" />
  		       </display:table>
             </td>
           </tr>
         </table>
      </td>
    </tr>
  </table>
</html:form>
</body>
</html>