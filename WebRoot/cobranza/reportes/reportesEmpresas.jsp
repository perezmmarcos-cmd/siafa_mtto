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

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html:html> 
<head>
	<title><bean:message key="general.titulo" />
	</title>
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
<script>
    function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	function jsElijePropietario(){
		document.getElementById("op").value="reportePropietario";			
		document.forms[0].submit();		
				
	}

</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">
	<html:form action="/StatCobranzaComXLS" method="post">
		<table width="100%" border="0" cellspacing="0" cellpadding="0"
			align="center">
			<tr>
				<td align="center" class="TitPrinc">
					Reporte de Empresas
				</td>
			</tr>
			<tr>
				<td>
					&nbsp;
				</td>
			</tr>
		</table>
		
		<table>
			<tr>
			<td>
			<table width="100%" border="0">
			<tr>
			<td class="datos" width="90%" >
		         Propietario
			</td>
			<td width="10%">
				<html:select property="cboPropietario"  onchange=""> 
				<html:option value="---- Selecionar ----"></html:option>
					<html:optionsCollection property="lstPropietario" label="descripcion" value="clave"  />
				</html:select>
			</td>
			</tr>	
			</table>
		
			</td>
			<td >
		   <table border="0" cellspacing="0" width="100%">	        	
			                  	<tr>
			                  	<td width="100%">
			                  	<html:button property="btnSearch" value="Generar" styleClass="boton"  onclick="jsElijePropietario();"/>
						        </td>
						        </tr>
		   </table>	 
		  </td>
		  </tr>
		  </table>
		
		<nested:hidden name="frmStatCobranza" property="op" styleId="op" />
		</html:form>

</body>
</html:html>

