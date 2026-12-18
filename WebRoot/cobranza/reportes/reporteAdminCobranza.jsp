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

<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/procesosActivos.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>


<script>
    function jsVerificarF5(){
		var tecla=window.event.keyCode;
			if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
			}
	}
    
	function jsConsulta(){
		document.getElementById("tipoReporte").value="false";
		document.getElementById("op").value="generarArchivo";
		document.getElementById("subOp").value = "adminCobranza";
		document.forms[0].submit();		
	}
	
	function jsConsultaFallidos(){
		document.getElementById("tipoReporte").value="true";	
		document.getElementById("op").value="generarArchivo";
		document.getElementById("subOp").value = "adminCobranzaFallidos";
		document.forms[0].submit();		
	}

</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">
	<html:form action="/ReporteAdminCobranza" method="post">
		<table width="100%" border="0" cellspacing="0" cellpadding="0"
			align="center">
			<tr>
				<td align="center" class="TitPrinc">
					Reporte Administración de Cobranza Cartera Viva
				</td>
			</tr>
			<tr>
				<td>
					&nbsp;
				</td>
			</tr>
			<tr>
				<td align="left" class="SubTit">
					Generacion de Reporte EXCEL para Cartera viva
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
			<td class="datos" width="100%" >
		         Repote cartera viva 
			</td>
			</tr>	
			</table>
		
			</td>
			<td >
		   <table border="0" cellspacing="0" width="100%" align="center">	        	
			                  	<tr>
			                  	<td width="100%">
			                  		<botonTag:boton action="Generar" id="btnCarteraViva" call="jsConsulta();" proceso="3" name="frmReporteAdminCobranza" />								
			                    </td>
						        </tr>
		   </table>	 
		  </td>
		  </tr>
		  </table>
		  
		  
		  <table>
			<tr>
			<td>
			<table width="100%" border="0">
			<tr>
			<td class="datos" width="100%" >
		         Reporte de fallidos 
			</td>
			</tr>	
			</table>
		
			</td>
			<td >
		   <table border="0" cellspacing="0" width="100%" align="center">	        	
			                  	<tr>
			                  	<td width="100%">
			                  	<botonTag:boton action="Generar" id="btnFallidos" call="jsConsultaFallidos();" proceso="3" name="frmReporteAdminCobranza" />								
						        </td>
						        </tr>
		   </table>	 
		  </td>
		  </tr>
		  </table>
		
		<nested:hidden name="frmReporteAdminCobranza" property="op" styleId="op" />
		<nested:hidden name="frmReporteAdminCobranza" property="tipoReporte" styleId="tipoReporte" />
		<nested:hidden name="frmReporteAdminCobranza" property="subOp" styleId="subOp" />
		</html:form>

</body>
</html:html>

