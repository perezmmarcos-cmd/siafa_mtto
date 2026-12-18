<%@ page contentType="text/html; charset=iso-8859-1" language="java" errorPage="" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<% int i=1;	%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsPago()
{
    frmAmortizacion.submit();
}

</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">
  <html:form action="/Amortizacion.do" method="post">    
	monto financiado 
	<html:text property="monFinan"/>
	tasa 
	<html:text property="tasa"/>
	iva 
	<html:text property="iva"/>
	plazo 
	<html:text property="plazo"/>
    <table border>
    <tr>
    	  <td colspan="6">mensualidades</td>    	  
    	</tr>
    	<tr>
    	  <td colspan="2">sin pagos extraordinarios</td>
    	  <td><html:text property="mens" readonly="true"/></td>
    	  <td colspan="2">con pagos extraordinarios</td>
    	  <td><html:text property="mensExt" readonly="true"/></td>
    	</tr>
    	<tr>
    	  <td></td>
    	  <td colspan="2">fechas</td>
    	</tr>
    	<tr>
    	  <td>Pago</td>
    	  <td>Inicial</td>
    	  <td>Final</td>
    	  <td>Amortizacion</td>
    	  <td>Interes</td>
    	  <td>Iva</td>
    	  <td>Extraordinario</td>
    	  <td>Mensualidad</td>
    	</tr>
    	<logic:notEmpty name="frmAmortizacion" property="pagos">
    	  <logic:iterate id="pago" name="frmAmortizacion" property="pagos" 
    	    type="finanmadrid.forms.apertura.cotizador.Pago" indexId="inx">
     	  <tr>
     	  	<td><%=i++ %></td>
     	  	<td><bean:write name="pago" property="strInit"/></td>
     	  	<td><bean:write name="pago" property="strFin"/></td>     	  	
    	    <td><bean:write name="pago" property="amor"/></td>
     	    <td><bean:write name="pago" property="inter"/></td>
    	    <td><bean:write name="pago" property="iva"/></td>
    	    <td><html:text name="pago" property="extra" indexed="true" onchange="jsPago()"/></td>
    	    <td><bean:write name="pago" property="mensual"/></td>
    	  </tr>
    	  </logic:iterate>
    	</logic:notEmpty>  
    </table>   
    <html:hidden property="pagAnual"/>    
    <a href="javaScript: jsPago()" class="input-button2">Inicia Test</a> 
  </html:form>
</body>
</html:html>