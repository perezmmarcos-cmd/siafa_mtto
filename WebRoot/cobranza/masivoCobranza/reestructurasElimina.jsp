<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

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

function jsEliminar(idOperViejo){
	if(!confirm("Desea eliminar el vinculo de la solicitud ? ")){
		return;
	}
	document.getElementById("op").value="eliminarCorrespondencia";
	document.getElementById("idOperViejoEliminar").value=idOperViejo;
	mostrarMascara();
	document.forms[0].submit();
}


</script>
</head>
<body onLoad="iniciaMascara();"  onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">

<html:form method="POST" action="/reestructurasEliminaAction" enctype="multipart/form-data">
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
  	<tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center">Reestructura Eliminar</td>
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
				<td class="mensaje" align="left">
							<bean:write name="siafaForm" property="mensajeCobranza" />
				</td>
			</tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <br>
  
  
   <table width="100%" border="0">
				<tr>
				<td align="center">
				  <table border="0">
				  
					
					
						<tr>
						<td>
							<table cellpadding="0" cellspacing="0" align="center"> 
							  <tr>
							    <td align="center">
							        <display:table name="siafaForm.listaCandidatosCobranza" id="row" pagesize="100" class="EstiloFM" style="datosConFondo"  requestURI="reestructurasEliminaAction.do" >
												<display:column title="Operacion Vieja" headerClass="hd8" style="Width:100px; text-align: center; no-wrap;">
													${row.operacionVieja}
												</display:column>
												<display:column title="Estatus Operacion Vieja" headerClass="hd8" style="Width:100px; text-align: center; no-wrap;">
													${row.estatusOperacionVieja}
												</display:column>
												<display:column title="Solicitud Nueva" headerClass="hd8" style="Width:100px; text-align: center; no-wrap;">
													${row.solicitudNueva}
												</display:column>
												<display:column title="Estatus Solicitud Nueva" style="Width:100px; text-align: center; no-wrap;" headerClass="hd8">
													${row.estatusSolicitudNueva}
												</display:column>
												
												<display:column title="Fecha Aplicacion Reestructura" style="Width:100px; text-align: center; no-wrap;" headerClass="hd8">
													${row.fechaAplicacionReestructura}
												</display:column>
												<display:column title="Opcion">
													<a  style="color:#333333;"  href="javaScript:jsEliminar(${row.operacionVieja});">
														ELIMINAR
													</a>
												</display:column>
												
												
							      </display:table>
								</td>
							  </tr>
							</table> 
						</td>
					    </tr>
					    
					<tr>
					<td>				

					</td>
					</tr>
					
					
				</table>
			</td>
		</tr>
	</table> 
	
	 
	 

  <html:hidden name="siafaForm" property="op" styleId="op"/>
  <html:hidden name="siafaForm" property="idOperViejoEliminar" styleId="idOperViejoEliminar"/>
  
</html:form>
</div>

</body>
</html>
