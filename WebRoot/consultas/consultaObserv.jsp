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

function jsPrintTable()
{
  	window.open("<%=request.getContextPath()%>/AmortizaVigentePDF","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
}

function jsCerrar(){
	window.close();
}


</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/consultas/ConsultaObserv" >
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td>
        <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc"><bean:message key="tablaO.tituloprincipal"/></td>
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
  	     <table width="1150px"  align="center" border="0" cellspacing="0" cellpadding="0" class="EstiloFM" style="datosConFondo">
  	       <tr>
      	     <td>
               <display:table name="frmConsultaObservForm.observacionesNormalesList" id="row" class="EstiloFM" style="datosConFondo" pagesize="18" requestURI="/consultas/ConsultaObserv.do">
	            				
		         <display:column property="fechaObservacion" format="{0,date,dd/MM/yyyy HH:mm}" title="Fecha Observacion" style="Width:208px;" />		         
		         <display:column property="observacion" title="Observacion" style="Width:734px;" />
		         <display:column property="usuario" title="Usuario" style="Width:208px;" />
		         
  		       </display:table>
             </td>
           </tr>
         </table>
      </td>
    </tr>
    
    
    
    <tr>
  	  <td>
  	     <table width="1150px"  align="center" border="0" cellspacing="0" cellpadding="0" class="EstiloFM" style="datosConFondo">
  	       <tr>
      	     <td>
               <display:table name="frmConsultaObservForm.observacionesPendientesList" id="row" class="EstiloFM" style="datosConFondo" pagesize="18" requestURI="/consultas/ConsultaObserv.do">
	            				
		         <display:column property="fechaObservacion" format="{0,date,dd/MM/yyyy HH:mm}" title="Fecha Observacion" style="Width:208px;" />		         
		         <display:column property="observacion" title="Para Pago Cumplir con:" style="Width:734px;" />
		         <display:column property="usuario" title="Usuario" style="Width:208px;" />
		         
  		       </display:table>
             </td>
           </tr>
         </table>
      </td>
    </tr>
    
    
    <tr>
  	  <td>
    	<table width="1150px" align="center" border="0" cellspacing="0" cellpadding="0" class="EstiloFM" style="datosConFondo">
          <tr>
          	
          	<td width="208px">&nbsp;</td>
          	<td width="734px">&nbsp;</td>
          	<td width="208px">&nbsp;</td>

           </tr>              
        </table>
      </td>
    </tr>
    
    
 </table>
 
 
  <br>
  <tr>
    <td> <center>
      <a href="#" type="button" class="boton" id="btnRegresar" onclick="jsCerrar()" > Cerrar </a>
	  
	  </center>
	</td>
  </tr>
  <br>
  <br>
</html:form>
</body>
</html>   
    
    