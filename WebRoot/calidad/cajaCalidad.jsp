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

function jsGuardar(){
	document.getElementById("idProsOper").value;
	document.getElementById("op").value="guardar";
	document.getElementById("guardarNota").value="";
	document.forms[0].submit();
}

function jsGuardarNota(){
	document.getElementById("idProsOper").value;
	document.getElementById("op").value="guardar";
	document.getElementById("guardarNota").value="activo";

	
	document.forms[0].submit();
}


</script>

</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/CalidadCajaAction">
		  
		  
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
   
	   	<table align="center" width="70%" cellspacing="0" cellpadding="0" border="0">
	    	<tr>
				<td align="center" class="SubTit" colspan="2">
					Calidad de Datos
				</td>
			</tr>
	    </table>
   
   
 		<table width="70%" align="center">
          <tr>
            <td>
              Ingresar Observacion:
              <html:textarea name="frmCalidadCaja" property="txtObservacion" styleId="txtObservacion" rows="5" cols="80" onkeypress="keyPressStr2(1);"></html:textarea>
            </td>
      	  </tr>
          
          
           <tr>
            <td align="center">
              <a href="#" type="button" class="boton" id="btnGuardar" onclick="jsGuardarNota()">Guardar Nota</a>
            </td>
          </tr>
          
          <tr>
            <td align="center">
              <a href="#" type="button" class="boton" id="btnGuardar" onclick="jsGuardar()">Guardar</a>
            </td>
          </tr>
         
         <tr>
         <td>
         	 <display:table name="frmCalidadCaja.observacionesList"  id="row" pagesize="10" class="EstiloFM" style="datosConFondo"
								requestURI="CalidadCajaAction.do" >
						<display:column title="Fecha" headerClass="hd1" style="width:130px;" >
								<nested:write name="row" property="fechaObservacion" formatKey="formato.fecha_tiempo"/> 
						</display:column>		
						<display:column title="Observación" headerClass="hd1" style="width:600px;">
								<nested:write name="row" property="observacion" /> 
						</display:column>	
						<display:column title="Usuario" headerClass="hd1" style="width:150px;">
								<nested:write name="row" property="usuario" /> 
						</display:column>
						
				</display:table> 
          </td>
          </tr>
          
          
         <tr>
         <td>
         	 <display:table name="frmCalidadCaja.notasList"  id="row" pagesize="10" class="EstiloFM"
								requestURI="CalidadCajaAction.do" >
						<display:column title="Fecha" headerClass="hd1" style="width:130px;" >
								<nested:write name="row" property="fechaObservacion" formatKey="formato.fecha_tiempo"/> 
						</display:column>		
						<display:column title="Notas" headerClass="hd1" style="width:600px;">
								<nested:write name="row" property="observacion" /> 
						</display:column>	
						<display:column title="Usuario" headerClass="hd1" style="width:150px;">
								<nested:write name="row" property="usuario" /> 
						</display:column>
						
				</display:table> 
          </td>
          </tr>
          
          
          
        </table>
 
   
   
   
   
   
     <html:hidden property="op" />
   <html:hidden property="idProsOper" styleId="idProsOper" />
   <html:hidden property="guardarNota" styleId="guardarNota" />
   
   
   
</html:form>
</body>
</html>
