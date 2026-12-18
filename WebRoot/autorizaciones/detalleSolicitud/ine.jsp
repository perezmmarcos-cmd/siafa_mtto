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
<title>Expediente Calidad</title>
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


</script>

</head>
<body onKeyDown="javascript:jsVerificarF5()" onLoad="iniciaMascara();" >
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/CalidadDatosAction">
		  
		  
	   	<table align="center" width="70%" cellspacing="0" cellpadding="0" border="0">
	    	<tr>
				<td align="center" class="SubTit" colspan="2">
					Solicitudes Anteriores con Finanmadrid con el número de INE
				</td>
			</tr>
	    </table>
   	  
   
   
   	<table align="center" width="50%">
			<display:table name="autorizacionesHomeForm.listaIne" pagesize="10" id="row" class="EstiloFM" style="datosConFondo" 
	      			   					   requestURI="/CalidadDatosAction.do" >
		    <display:column title="Solicitud" headerClass="hd11" style="text-align: center; Width:10%" >
					<nested:write name="row" property="idProsOper" />
		    </display:column>
		    <display:column title="Estatus" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="estatus" />
		    </display:column>
		    		    <display:column title="Cliente" headerClass="hd11" style="text-align: center; Width:25%">
					<nested:write name="row" property="cliente" />
		    </display:column>  
		    <display:column title="Tipo" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="tipo" />
		    </display:column>  		      
		    <display:column title="Fecha" headerClass="hd11" style="text-align: center; Width:10%" >
					<nested:write name="row" property="fecha" formatKey="formato.fecha_tiempo" />
		    </display:column>   
		    <display:column title="Importe Operación" headerClass="hd11" style="text-align: center; Width:10%" >
					<nested:write name="row" property="montoFinanciado" format="$###,##0.00" />
		    </display:column>     
		    <display:column title="Importe Impagados" headerClass="hd11" style="text-align: center; Width:10%" >
					<nested:write name="row" property="saldosImpagados" format="$###,##0.00" />
		    </display:column>     		      
		    <display:column title="Numero Impagados" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="recibos" />
		    </display:column>     
		    <display:column title="Saldo Insoluto" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="insoluto" format="$###,##0.00" />
		    </display:column>     
		    <display:column title="Incidencias" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="incidencias" />
		    </display:column>   		
		    		
		    		      
			</display:table>
    </table>
   
   
   
   
   <html:hidden property="op" styleId="op" />
   <html:hidden property="idProsOper" styleId="idProsOper" />
   <html:hidden property="subOp" styleId="subOp" />

</html:form>
</div>
</body>
</html>
