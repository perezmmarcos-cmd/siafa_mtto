<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
</head>
<body>
<html:form method="POST" action="/amortizacionContable" >
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td>
        <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc"><bean:message key="tablaA.tituloAC"/></td>
          </tr>
        </table>
      </td>      
    </tr>
  	<tr>
  	  <td>
  	     <table width="1150px"  align="center" border="0" cellspacing="0" cellpadding="0" class="EstiloFM" style="datosConFondo">
  	       <tr>
      	     <td>
               <display:table name="frmAmortizacion.listAmortizacion" id="row" class="EstiloFM" style="datosConFondo" pagesize="18" requestURI="/amortizacionContable.do">
	             <display:column property="id.numeroRecibo" title="Recibo"  style="Width:60px;"  />				
		         <display:column property="insoluto" title="Saldo insoluto" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator"
		         	style="Width:120px; text-align: right;" />
		         <display:column property="amortizacion" title="Amortizacion" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" 
		         	style="Width:120px; text-align: right;" />
		         <display:column property="interes" title="Interes" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" 
		         	style="Width:120px; text-align: right;" />
		         <display:column property="iva" title="IVA" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" 
		         	style="Width:120px; text-align: right;" />
		         <display:column property="cCapital" title="C_Capital" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" 
		         	style="Width:120px; text-align: right;" />
		         <display:column property="cInteres" title="C_Interes" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" 
		         	style="Width:120px; text-align: right;" />
		         <display:column property="cIva" title="C_IVA" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" 
		         	style="Width:120px; text-align: right;" />
		         <display:column property="siProvisionInteres" title="Provision Intereses" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" 
		         	style="Width:120px; text-align: right;" />
		         <display:column property="siProvisionIva" title="Provision IVA" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" 
		         	style="Width:120px; text-align: right;" />
  		       </display:table>
             </td>
           </tr>
         </table>
      </td>
    </tr>
  </table>
  <br>
  <br>
</html:form>
</body>
</html>