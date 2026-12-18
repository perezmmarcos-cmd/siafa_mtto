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
  frmSimulador.op.value = op;
  frmSimulador.submit();
}

function jsPrintTable()
{
  	window.open("<%=request.getContextPath()%>/AmortizaVigentePDF","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
}

function jsRegresar(){
	document.location.href ='<%=request.getContextPath()%>/consultas/ConsultaD.do?idProsOper=<bean:write name="frmConsultaAvalForm" property="idProsOper"/>&idOper=<bean:write name="frmConsultaAvalForm" property="idOper"/>';
}
</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/consultas/ConsultaAval" >
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td>
        <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc"><bean:message key="tablaAval.tituloprincipal"/></td>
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
               <display:table name="arrayAva" id="row" class="EstiloFM" style="datosConFondo" pagesize="18" requestURI="/consultas/ConsultaAval.do">
	             <display:column property="nombre"  title="Nombre"  style="Width:200px;"  />				
		         <display:column property="domicilio" title="Domicilio" style="Width:350x;" />		         
		         <display:column property="rfc" title="RFC" style="Width:200px;" />
		         <display:column property="tel" title="Telefono" style="Width:200px;" />
		         <display:column property="tipo" title="Tipo" style="Width:200px;" />		         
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
          	<td width="200px">&nbsp;</td>
          	<td width="350px">&nbsp;</td>
          	<td width="200px">&nbsp;</td>
			<td width="200px">&nbsp;</td>
          	<td width="200px">&nbsp;</td>
           </tr>              
        </table>
      </td>
    </tr>
    <html:hidden property="idProsOper" styleId="idProsOper"/>
 	<html:hidden property="idOper" styleId="idOper"/>
    
 </table>
 
 
  <br>
  <tr>
    <td> <center>
      <a href="#" type="button" class="boton" id="btnRegresar" onclick="jsRegresar()" > Regresar </a>
	  
	  </center>
	</td>
  </tr>
  <br>
  <br>
</html:form>
</body>
</html>   
    
    