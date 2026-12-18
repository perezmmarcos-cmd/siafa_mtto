<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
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
		frmConsultaDeCobros.op.value = op;
		frmConsultaDeCobros.submit();
	}
	
	function jsRegresar(){
		document.location.href = '/siafa/criteriosConsulta.do?op=init'
	}
</script >
</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/consultas/ConsultaCobros">
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
  	<tr>
      <td class="TitPrinc"><bean:message key="ConsultaCobros.tituloprincipal"/></td>
  	</tr>
  	<tr>
  	  <td>&nbsp;</td>
  	</tr> 
  	<tr>
		<td class="Estilo3" align="left">
			<logic:messagesPresent>
				<html:messages id="error">
					<bean:write name="error" />
				</html:messages>
			</logic:messagesPresent>
		</td>
	</tr>
	<tr>
		<td class="mensaje" align="left">
			<logic:messagesPresent message="true">
				<html:messages id="message" message="true">
					<bean:write name="message" />
				</html:messages>
			</logic:messagesPresent>
		</td>
	</tr>	  	        
  	<tr>
  	  <td>
  		<table width="100%" border="0" cellspacing="0" cellpadding="0" >
  		  <tr>
  			<td class="SubTit"><bean:message key="ConsultaCobros.subtituloOperacion"/></td>  							
  		  </tr>
  		  <tr>
  			<td>
  		      <table width="100%" border="0" cellspacing="0" cellpadding="0" >
  			    <tr height="30">
  				  <td class="datos" width="8%"><bean:message key="ConsultaCobros.contrato"/></td>
  			  	  <td class="datosDinamicos3" width="12%"><bean:write name="frmConsultaDeCobros" property="txtContrato"/></td>
  			  	  <td class="datos" width="13%"><bean:message key="ConsultaCobros.nombreC"/></td>
  			  	  <td class="datosDinamicos3" width="62%">
	  			  	    <bean:write name="frmConsultaDeCobros" property="txtNombre"/>&nbsp;
	  			  	    <bean:write name="frmConsultaDeCobros" property="txtPaterno"/>&nbsp;
	  			  	    <bean:write name="frmConsultaDeCobros" property="txtMaterno"/>
  			  	  </td>
  				</tr> 						
  			  </table>
  			</td>  					
  		  </tr>  				
  		</table>  			
      </td>
    </tr>
    <tr>
  	  <td class="SubTit"><bean:message key="ConsultaCobros.subtituloCobros"/></td>  							
  	</tr>
    <tr><td>&nbsp;</td></tr> 
    <tr>
      <td>
        <table width="100%" border="0" cellspacing="0" cellpadding="0" >    			   
    	  <tr>    	  
    	    <td align="center">
			  <display:table name="lstRecibos" id="row" class="EstiloFM" pagesize="10"
			   requestURI="/consultas/ConsultaCobros.do" style="Width:950px; text-align: center;" >				
				<display:column property="id.amortizaciones.id.numeroRecibo" title="No. Recibo"  style="Width:90px;" />							
				<display:column property="fechaFacturacion" format="{0,date,dd/MM/yyyy}" title="Fecha de Vencimiento"
				 style="Width:100px;" />	
				<display:column property="id.detCobros.cobros.fechaCobro" format="{0,date,dd/MM/yyyy}" title="Fecha de Pago"
				 style="Width:100px;" />							
				<display:column property="id.amortizaciones.insoluto" format="$ {0,number,###,###,##0.00}" title="Insoluto"
				 style="Width:100px;" />							
				<display:column property="importe" format="$ {0,number,###,###,##0.00}" title="Mensualidad" style="Width:90px;" />							

				<display:column property="comisionTotal" format="$ {0,number,###,###,##0.00}" title="Importe de Comision"
				 style="Width:110px;" />

				<display:column property="id.detCobros.impCobro" format="$ {0,number,###,###,##0.00}" title="Importe Pagado"
				 style="Width:110px;" />

				<display:column property="comisionTotalPagada" format="$ {0,number,###,###,##0.00}" title="Importe Pagado Comision"
				 style="Width:110px;" />
				
				<display:column property="impDisperso" format="$ {0,number,###,###,##0.00}" title="Importe Disperso"
				 style="Width:110px;" />							

				<display:column property="id.detCobros.cobros.catTiposCobro.descripcion" title="Forma de Pago" style="Width:130px;"/>
				<display:column property="id.detCobros.cobros.catBancos.descripcion" title="Banco"  style="Width:200px;" />							
			  </display:table>    			
    		</td>
    	  </tr>	
    	  <tr><td>&nbsp;</td></tr> 
    	  <tr>
    	  	<td align="center">
    	  		<a href="#" type="button"  class="boton" id="btnRegresar" onclick="jsRegresar()" >Regresar</a>
    	  	</td>
    	  </tr>	
    	</table>
      </td>
    </tr>           
  </table>
  <html:hidden property="op"/>  
  <html:hidden property="idPrOper"/>
</html:form>
</body>
</html>
