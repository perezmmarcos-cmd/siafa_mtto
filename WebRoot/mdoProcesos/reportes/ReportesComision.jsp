<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<logic:equal name="frmReportesComisionSiafa" property="op" value="comiApertura">
  <script>
  	window.open("<%=request.getContextPath()%>/ReporteComisionApertura","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
  </script>
</logic:equal>
<logic:equal name="frmReportesComisionSiafa" property="op" value="comiCedida">
  <script>
  	window.open("<%=request.getContextPath()%>/ReporteComisionCedida","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
  </script>
</logic:equal>

<script>
function jsSubmit(op){
  frmReportesComisionSiafa.op.value = op;	
  fnMensajeProcesandoNew('<%=request.getContextPath()%>'); 
  frmReportesComisionSiafa.submit();
}
</script>
</head>

<body  >
<html:form method="REQUEST" action="/procesos/ReportesSIAFA/ReportesComision">
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
  	<tr>
      <td align="center" class="TitPrinc"><bean:message key="reportesSiafa.tituloprincipal"/></td>
  	</tr>
    <tr><td>&nbsp;</td></tr>
    <tr><td>&nbsp;</td></tr>
    <tr>
    <td>
  	<table width="20%" border="0" cellspacing="0" cellpadding="0" align="left">
  	  <tr><td>&nbsp;</td></tr>
  	  <tr><td>&nbsp;</td></tr>
  	  <tr><td>&nbsp;</td></tr>
  	  <tr><td>&nbsp;</td></tr>
  	  <tr><td>&nbsp;</td></tr>
  	  <tr><td>&nbsp;</td></tr>
  	  <tr><td>&nbsp;</td></tr>
  	  <tr><td>&nbsp;</td></tr>
	</table>
	</td>
	</tr>
	<tr> 
	<td> 
  	<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
  	  <tr>
  	    <td class="SubTit"><bean:message key="reporteSiafa.repComisionAp"/></td>
	  </tr>
	  <tr>
		<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center">	  
	  <tr><td><br>
  	    <html:button property="btnLimpiar" value="Rep. XLS" styleClass="boton" onclick="jsSubmit('comiApertura')"/>
		</td>
      </tr>
        </table>
  	  <tr><td>&nbsp;</td></tr>
  	  <tr><td>&nbsp;</td></tr>
  	  <tr>
  		<td class="SubTit"><bean:message key="reporteSiafa.repComisionCd"/></td>
	  </tr>
	  <tr>
		<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center">	  
	  <tr><td><br>
  	    <html:button property="btnLimpiar" value="Rep. XLS" styleClass="boton" onclick="jsSubmit('comiCedida')"/>
		</td>
	  </tr>
		</table>
  	  </tr>
  	  <tr><td>&nbsp;</td></tr>
    </table>
    </td>
    </tr>
  </table>
 <html:hidden property="op"/> 
</html:form>
</body>
</html>