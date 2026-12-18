<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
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
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
  <script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
  <script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
  <script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<logic:equal name="frmCobranza" property="op" value="expExcel">
  <script>
  	window.open("<%=request.getContextPath()%>/CobranzaXLS","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
  </script>
</logic:equal>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>
	
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	function jsSubmit(op)
	{
	  	frmCobranza.op.value = op;
	  	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	  	frmCobranza.submit();
	}
</script>
<title><bean:message key="titulo.cobranza" /></title>
</head>
<body onload="jsLoad();" onKeyDown="javascript:jsVerificarF5()">
	<html:form method="POST" action="Cobranza">
		<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td class="TitPrinc" align="center"><bean:message key="titulo.cobranza" /></td>
		  	</tr>
		  	<tr>
		  		<td>
		  			<table>
		  				<tr>
		  					<td class="datos"><bean:message key="cobranza.empresa" /></td>
		  					<td>
		  						<html:select property="txtEmpCobra" onchange="jsCobrasEmp(this.value,'')">
		  							<html:optionsCollection property="lstEmpsCarte" label="nombre" value="valor"/>
		  						</html:select>
		  					</td>
		  					<td id="ilcobra" class="datos"><bean:message key="cobranza.cobrador" /></td>
		  					<td id="iccobra" >
		  						<html:select property="txtCobra">
		  							<html:optionsCollection property="lstCobras" label="nombre" value="valor"/>
		  						</html:select>
		  					</td>
		  				</tr>
		  			</table>
		  		</td>
		  	</tr>
			<tr><td>
				<table width="90%" border="0" cellpadding="0" cellspacing="0">
				<logic:messagesPresent>
					<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
				</logic:messagesPresent>
				<html:messages id="msg" message="true">
					<tr class="datos"><td><bean:write name="msg"/></td></tr>
				</html:messages>
				</table>
			</td></tr>
		  	<tr>
		  		<td>
		  			<table>
		  				<tr>
		  					<td>
		  						<div id="breasigna">
		  							<html:button property="btnAsgManual" styleClass="boton" onclick="jsSubmit('manualCarte')">
										<bean:message key="cobranza.ManualAsigna"/>	
									</html:button>
		  						</div>
		  					</td>
		  				</tr>
		  			</table>
		  		</td>
		  	</tr>
		  	<tr>
		  		<td>
			      <display:table  name="pgLstCobranza" id="row" pagesize="10" class="EstiloFM" style="datosConFondo" requestURI="Cobranza.do"
			       style="Width:970px; text-align: center;">
				    <display:column property="id.detalleCartera.id.operaciones.numeroContrato" title="Contrato"
				     headerClass="hd8" style="Width:90px; text-align: center;" />
				  	<display:column title="Nombre de Cliente" headerClass="hd1" style="Width:300px; text-align: left;"  >
			      		${row.id.vwClientesProspecto.nombre}&nbsp;
			      		${row.id.vwClientesProspecto.paterno}&nbsp;
			      		${row.id.vwClientesProspecto.materno}
		        	</display:column>
				    <display:column property="saldosImpagados.recibosImpagados" title="Recibos Impagados" headerClass="hd2"
				     style="Width:100px; text-align: center;" />
				    <display:column property="id.detalleCartera.monto" title="Adeudo" headerClass="hd8" 
				     style="Width:90px; text-align: center;" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" />
				    <display:column title="Cobro" headerClass="hd8" style="Width:90px; text-align: center;" 
				     decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator">
				     	${row.cobroAmortizacion + row.cobroInteres + row.cobroIva}
				    </display:column>
				    <display:column property="cobroInteres" title="Interes" headerClass="hd8" style="Width:90px; text-align: center;" 
				     decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" />
				    <display:column property="cobroMoratorio" title="Moratorio" headerClass="hd8" style="Width:90px; text-align: center;" 
				     decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" />
				    <display:column property="ultimoCobro" title="Fecha Cobro" headerClass="hd8" style="Width:90px; text-align: center;"
				     decorator="finanmadrid.comun.dominio.decora.ExigeColumnDecora" />
				    <display:column titleKey="cobranza.ManualAsigna" headerClass="hd8"
				     style="Width:90px; text-align: center;" >
				     	<a href="javaScript:jsManualAsigna(${row.id.detalleCartera.id.operaciones.idOper})" >
				     		<bean:message key="cobranza.ManualAsigna"/>
				     	</a>
				    </display:column>
			      </display:table>
		  		</td>
		  	</tr>
  		</table>
  		<html:hidden property="op"/>
	</html:form>
</body>
</html>