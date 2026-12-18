<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<%
      response.setHeader("Cache-Control","no-cache");
      response.setHeader("Cache-Control","no-store");
      response.setHeader("Pragma","no-cache");
      response.setDateHeader ("Expires", 0);
%>

<html>
<head>

  <title><bean:message key="general.titulo"/></title>
  <link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
  <script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
  <link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
  <script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
  <script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
  <script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/procesosActivos.js"></script>  
  <script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
  <script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
  <script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
  
  <meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
  <script type="text/javascript">
  
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
  
function jsSubmit(){
	if(!confirm("Desea cerrar los Expedientes?")){
		return;
	}
  siafaForm.op.value = "consultar";
  siafaForm.submit();
}


  </script>
</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form  method="POST" action="/ExpedientesAbiertosAction" >
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td class="TitPrinc"><CENTER>Expedientes Abiertos</CENTER></td>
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
  </table>
  <br>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td>
        <table width="100%"  border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit">Expedientes Abiertos </td>
          </tr>
        </table>
      </td>
    </tr>
   
   
   <tr>
   <td>
           <table width="800" border="0" cellspacing="0" cellpadding="0" align="center">
   
             <tr>
		            <td width="50"></td>
		            <td>
		              <table width="800" align="center">
		                <tr class="datosConFondo">
		                  <td width="80" align="center">Contrato</td>
		                  <td width="500" align="center">Cliente</td>
		              </table>
		            </td>
		   </tr>
   			</table>
   
   
   </td>
   </tr>
   
   
      <tr>
        <td class="datos" align="center">
          <table width="800" align="center" border="0" cellspacing="0" cellpadding="0">
          <tr>
           <td class="datos" align="center">
				 	  		<logic:iterate id="indicador" name="siafaForm" property="listaOperaciones" 
				                  type="finanmadrid.persistencia.pojo.SqlExpedientesAbiertos" indexId="inx">
				                  <tr>
			                        <td width="80" align="center"><bean:write name="indicador" property="numeroContrato"/></td>
			                        <td width="500" align="left"><bean:write name="indicador" property="nombreCliente"/></td>
                                  </tr>
			                </logic:iterate>
		     </td>
           </tr>
           </table>
      </td>
      </tr>
      
      <tr>
      <td>
      		<botonTag:boton   action="Cerrar" id="Cerrar" call="JavaScript:jsSubmit();"  />
      </td>
      </tr>
      <tr class="LabelRed">
      
      		<nested:write name="siafaForm" property="mensajeSalida" />
      
      </tr>
      
  </table>
  <html:hidden name="siafaForm" property="op" styleId="op" />
  <html:hidden name="siafaForm" property="subOp" styleId="subOp" />

</html:form>
</div>
</body>
</html>	