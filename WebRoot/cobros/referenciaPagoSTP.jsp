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

<script type='text/javascript' src='<%=request.getContextPath()%>/scripts/util.js'></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Format.js"></script>

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>



<script>
	
	function jsConsultar(subop){
		document.getElementById("op").value="consultar";
		document.getElementById("subOp").value=subop;//"referencia";
		document.forms[0].submit();
	}
	function jsLimpiar(){
		document.getElementById("op").value="init";
		document.forms[0].submit();
	}
	function jsGuardar(){
		document.getElementById("op").value="guardar";
// 		document.getElementById("subOp").value="consultarSubOp";
		document.forms[0].submit();
	}


	
</script>
<html:form method="POST" action="/ReferenciaPagosSTP" enctype="multipart/form-data">

	<table width="100%"> 
		<tr>
			<td align="center" class="TitPrinc" >
				CUENTAS CLABE STP
			</td>
		</tr>	
	</table>



	<table width="100%">
	<tr>
	<td>
	<table  width="100%">
		<tr>
			<td align="left" class="SubTit" >
				Generar reporte historico de referencias
			</td>
		</tr>	
	</table>
	</tr>
	
	
	<tr>
	<td>
		<table border="0">
			<tr>
				<td align="left" width="10%">
	 				<html:button property="consultar" value="Consultar Coppel" styleClass="boton"  onclick="jsConsultar('Bancoppel');"/>
	 				Consultar Bancoppel
				</td>
			</tr>
			<tr>
				<td align="left" width="10%">
	 				<html:button property="consultar" value="Consultar Panel" styleClass="boton"  onclick="jsConsultar('Panel');"/>
					Consultar Panel
				</td>
			</tr>			
		</table>
	</td>
	</tr>

	

	
	
	</table>

	
	<html:hidden   name="siafaForm" property="idProsOper"  styleId="idProsOper" />
	<html:hidden   name="siafaForm" property="subOp"       styleId="subOp" />
	
	<nested:hidden name="siafaForm" property="op"          styleId="op"/>
	
	
</html:form>
