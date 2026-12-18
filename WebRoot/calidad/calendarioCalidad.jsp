<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/grid.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/RowEditor.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/PagingStore.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/utilerias.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Format.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Date.js"></script>
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script>

function jsGuardarCalendario(){
	document.getElementById("idProsOper").value;
	document.getElementById("op").value="guardar";
	document.forms[0].submit();
}


</script>

</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/CalidadCalendarioAction">
		  
		  
		  <table width="70%" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td>
		        <table width="100%" height="30" border="0" cellspacing="0" cellpadding="0">
				<logic:messagesPresent>
					<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
				</logic:messagesPresent>
				<html:messages id="msg" message="true">
					<tr class="datos"><td><bean:write name="msg"/></td></tr>
				</html:messages>
		        </table>
		      </td>
		    </tr>
		   </table>
   
	    <table align="center">

    	<tr>
			<td align="center" class="SubTit">
				Calendario Calidad
			</td>
		</tr>

	     <tr>
				<td class="datos" width="30%">
	              Fecha Programada:<html:text name="frmCalidadCalendario" property="fechaCapturaCalendario" styleId="fechaCapturaCalendario" readonly="true" styleClass="datosTxtEntrada" />
	              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
	                <script type="text/javascript">
	                  Calendar.setup({
	                  inputField     :    "fechaCapturaCalendario",
	                  ifFormat       :    "%d/%m/%Y",
	                  button         :    "imgCalendario1"});
	                </script>
	             <html:button property="consultar" value="Guardar" styleClass="boton"  onclick="jsGuardarCalendario();"/>
	            </td>
	     </tr>
	
	     <tr>
         <td>
         	 <display:table name="calidadList"  id="row" pagesize="10" class="EstiloFM" style="datosConFondo"
								requestURI="CalidadCalendarioAction.do" >
						<display:column title="Solicitud" headerClass="hd1" style="width:130px;" >
								<nested:write name="row" property="idProsOper" /> 
						</display:column>		
						<display:column title="Nombre" headerClass="hd1" style="width:600px;">
								<nested:write name="row" property="cliente" /> 
						</display:column>	
						<display:column title="Oficina" headerClass="hd1" style="width:150px;">
								<nested:write name="row" property="oficina" /> 
						</display:column>
						<display:column title="Asesor" headerClass="hd1" style="width:150px;">
								<nested:write name="row" property="asesor" /> 
						</display:column>
						<display:column title="Estatus" headerClass="hd1" style="width:150px;">
								<nested:write name="row" property="oficina" /> 
						</display:column>
						<display:column title="Fecha Programada" headerClass="hd1" style="width:150px;">
								<nested:write name="row" property="fechaProgramacion" formatKey="formato.fecha_tiempo"/> 
						</display:column>
						
						
						
				</display:table> 
          </td>
          </tr>
	    </table>
	    
   
   
   <html:hidden property="op" styleId="op"/>
   <html:hidden property="idProsOper" styleId="idProsOper" />
   
</html:form>
</body>
</html>
