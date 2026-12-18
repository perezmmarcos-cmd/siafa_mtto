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
<logic:equal name="frmReportesBuroSiafa" property="op" value="diaXLS">
  <script>
  	window.open("<%=request.getContextPath()%>/ReporteBuroXLSDiario","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
  </script>
</logic:equal>
<logic:equal name="frmReportesBuroSiafa" property="op" value="diaINTF">
  <script>
  	window.open("<%=request.getContextPath()%>/ReporteBuroXLSDiario","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
  </script>
</logic:equal>
<logic:equal name="frmReportesBuroSiafa" property="op" value="menXLS">
  <script>
  	window.open("<%=request.getContextPath()%>/ReporteBuroXLSDiario","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
  </script>
</logic:equal>
<logic:equal name="frmReportesBuroSiafa" property="op" value="menINTF">
  <script>
  	window.open("<%=request.getContextPath()%>/ReporteBuroXLSDiario","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
  </script>|
</logic:equal>
<script>
function jsSubmit(op){
  frmReportesBuroSiafa.op.value = op;	
  fnMensajeProcesandoNew('<%=request.getContextPath()%>'); 
  frmReportesBuroSiafa.submit();
}
</script>
</head>

<body  >
<html:form method="REQUEST" action="/procesos/ReportesSIAFA/ReportesBuro">
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
  	<tr>
      <td align="center" class="TitPrinc"><bean:message key="reportesSiafa.tituloprincipal"/></td>
  	</tr>
    <tr><td>&nbsp;</td></tr>
    <tr><td>&nbsp;</td></tr>
    <tr>
    <td>
  	<table width="20%" border="0" cellspacing="0" cellpadding="0" align="left">
  	  <tr>
  	    <td class="datos"><bean:message key="persona.tperson"/></td>
		<td><br>
          <html:select property="cboTipoPersona" styleClass="datos">
            <html:optionsCollection property="lstTipoPersona" label="nombre" value="valor"/>
          </html:select>
          &nbsp;:&nbsp;
        </td>  	  
  	  </tr>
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
  	    <td class="SubTit"><bean:message key="reporteSiafa.repBuroRepDiario"/></td>
	  </tr>
	  <tr>
		<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center">	  
		<tr><td><br>
  	    <html:button property="btnLimpiar" value="Rep. XLS" styleClass="boton" onclick="jsSubmit('diaXLS')"/>
		</td>
		<td><br>
  	    <html:button property="btnLimpiar" value="Rep. INTF" styleClass="boton" onclick="jsSubmit('diaINTF')"/>
		</td>
        </tr>
        </table>
  	  <tr><td>&nbsp;</td></tr>
  	  <tr><td>&nbsp;</td></tr>
  		<tr>
  		<td class="SubTit"><bean:message key="reporteSiafa.repBuroRepMensual"/></td>
	  </tr>
	  <tr>
		<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center">	  
		<tr>
  		<td><br>
  	    <html:button property="btnLimpiar" value="Rep. XLS" styleClass="boton" onclick="jsSubmit('menXLS')"/>
		</td>
		<td><br>
  	    <html:button property="btnLimpiar" value="Rep. INTF" styleClass="boton" onclick="jsSubmit('menINTF')"/>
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