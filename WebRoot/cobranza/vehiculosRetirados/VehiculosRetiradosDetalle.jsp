<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
<title><bean:message key="general.titulo"/></title>
	<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
	<link href="<%=request.getContextPath()%>/media/css/EstiloAutorizaciones.css" rel="stylesheet" type="text/css">	
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" />
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />
	<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
	<script type="text/javascript" src="scripts/tools.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>	
	<script src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'></script>
	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>

<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	function jsRegresar()
	{
			frmVehiculosRetirados.op.value = "ven";
		 	frmVehiculosRetirados.submit();
	}
	function jsRegresar(){
	document.location.href = '/siafa/criteriosConsulta.do'
	}
	
	
</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">

  <html:form action="/vehiculos" method="post">
  <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
  
    <tr>
      <td>
        <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc"><bean:message key="ConsultaD.tituloprincipal"/></td>
          </tr>
        </table>
      </td> 
    </tr>	
      
    <tr>
      <td>
        <table width="100%" height="10%" border="0" cellspacing="0" cellpadding="0">
          <tr height="5">
              <tiles:insert attribute="contrato"  />
           </tr>
        </table>
      </td>
    </tr>
     <tr>
       <td> &nbsp; </td>
     </tr>
          
     <tr>     
      <td>    
         <table width="100%" height="10%" border="0" cellspacing="0" cellpadding="0"> 
          <tr>
            <td class="SubTit"><bean:message key="ConsultaD.subtituloprincipal"/></td>
          </tr>
        </table>
      </td>      
    </tr>


    <tr>
    
      <td>
        <table width="80%" height="10%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            		<tiles:insert attribute="datosVehiculo"  />
          </tr>
        </table>
       </td>
     </tr>
     <tr>
       <td>
         <table width="100%" border="0" cellspacing="0" cellpadding="0">
           <tr>
             <td class="SubTit">Datos de Operacion para Vehiculos Retirados</td>
           </tr>
         </table>
       </td>
     </tr>
     <tr> 
       <td>  
         <table width="100%" border="0" >
         
           <tr>
           <td>
           <table width="100%" align="left" border="0" >
            <tr> 
             <td width="30%" class="datos">
 				<tiles:insert attribute="insolutos"/>
 			</td>
 			<td width="30%" class="datos">
 				<tiles:insert attribute="impagados"/>
 			</td> 			

 			

 			
 			<td width="30%" class="datos">
 		 		<table width="100%" height="10%" border="0" cellspacing="0" cellpadding="0">
		            <tr> 
		             <td width="10%" class="datos">Monto Venta</td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3">$<bean:write name="frmVehiculosRetirados" property="txtMontoVenta"/></td>    
		           </tr>
		            <!-- fields empty -->  
		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 
		           <tr>
		             <td width="10%" class="datos"></td>
					 <td width="1%"> &nbsp; </td>
		             <td width="10%" class="datosDinamicos3"></td>
		             <td width="1%"> &nbsp; </td> 
		           </tr> 



		           
		       </table>
 			</td>
 			<td width="10%" class="datos">
 			
 			</td>
 		
           </tr>
           </table>
           </td>
           </tr>
         </table>
         
   </table>

		</html:form>
		</body>
</html:html>


