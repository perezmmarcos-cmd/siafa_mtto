<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
<title>:: FINANMADRID :: Pago Comisión</title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<script>

///------------------------Envio de parametros para la action PagoComisionistaText

	function jsEnviarComisionistasRptPagoComi()
	{
 		var parametrosCib='<%=request.getContextPath()%>/txt/PagoComisionistaText.do?op=generarTxtCib&fechaFin='+document.getElementById("fechaFin").value+'&fechaInicio='+document.getElementById("fechaInicio").value+'';
 		window.open(parametrosCib,"","menubar=NO,resizable=YES,toolbar=YES,location=NO");
		
		var parametrosCib='<%=request.getContextPath()%>/txt/PagoComisionistaText.do?op=generarTxtStp&fechaFin='+document.getElementById("fechaFin").value+'&fechaInicio='+document.getElementById("fechaInicio").value+'';
		window.open(parametrosCib,"","menubar=NO,resizable=YES,toolbar=YES,location=NO");
		
<%-- 		var parametrosBanco='<%=request.getContextPath()%>/txt/PagoComisionistaText.do?op=generarTxtBancomer&fechaFin='+document.getElementById("fechaFin").value+'&fechaInicio='+document.getElementById("fechaInicio").value+''; --%>
	  //  window.open(parametrosBanco,"","menubar=NO,resizable=YES,toolbar=YES,location=NO");
		
<%-- 	    var parametrosInter='<%=request.getContextPath()%>/txt/PagoComisionistaText.do?op=generarTxtInterbancario&fechaFin='+document.getElementById("fechaFin").value+'&fechaInicio='+document.getElementById("fechaInicio").value+''; --%>
	//	window.open(parametrosInter,"","menubar=NO,resizable=YES,toolbar=YES,location=NO");
	}

	function jsCarga(){
	}

function jsSubmit()
{
	document.getElementById("op").value="fillGrid";			
	document.forms[0].submit();	
}


function jsExportarXls(){
	document.getElementById("op").value="reporteXls";			
	document.forms[0].submit();	
}



    
</script>
<html:form method="POST" action="/RptPagoComisionista" >
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr><td>&nbsp;</td></tr>
    
    <tr height="12">
  	  <td>
  	  
  	    <table width="100%" align="center">
          <tr>
            <td class="TitPrinc">Pago Comisión</td>
          </tr>
        </table>
  	  
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit">Comisionista</td>
          </tr>
          <br/>
          <br/>
    
        </table>
  	  </td>
  	</tr>
    <tr>	
    <td>
    <table width="100%" border="0" cellspacing="0" cellpadding="0"> 
	<tr>
	<td> 
	<table> 
	<tr>
		
		<td class="datos" align="left">Nombre/Razón Social</td>
		<td><nested:text name="frmRptPagoComisionista" property="nombreComi" styleId="nombreComi" styleClass="input-upper" size="20" maxlength="80" onkeypress="return keyPressStr2(0)"></nested:text></td>
		<td class="datos" align="left">Paterno</td>
		<td><nested:text name="frmRptPagoComisionista" property="paternoComisionista" styleId="paternoComisionista" styleClass="input-upper" size="20" maxlength="80" onkeypress="return keyPressStr2(0)"></nested:text></td>
		<td class="datos" align="left">Materno</td>
		<td><nested:text name="frmRptPagoComisionista" property="maternoComisionista" styleId="maternoComisionista" styleClass="input-upper" size="20" maxlength="80" onkeypress="return keyPressStr2(0)"></nested:text></td>
		<td class="datos" align="left">RFC</td>
		<td><nested:text name="frmRptPagoComisionista" property="rfcComisionista" styleId="rfcComisionista" styleClass="input-upper" size="20" maxlength="14"></nested:text></td>		
	</tr>
	</table>
	</td>
	</tr>
	</table>
    </td>
    
    </tr>
    <tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit">Fecha Pago</td>
          </tr>
        </table>
  	  </td>
  	</tr>
  	<tr>
  	<td>
  	<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
  	  <tr>
  		   <td width="10%" class="datos">Fecha Inicio</td>	
           <td width="30%">
              <html:text name="frmRptPagoComisionista" property="fechaInicio" styleId="fechaInicio" readonly="true" styleClass="datosTxtEntrada" />
              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
                <script type="text/javascript">
                  Calendar.setup({
                  inputField     :    "fechaInicio",
                  ifFormat       :    "%d/%m/%Y",
                  button         :    "imgCalendario2"});
                </script>
            </td>
                
                
        <td class="datos"><bean:message key="PagoProv.hora_inicio"/></td>
        <td>
          <html:select property="cboHoraIni" style="Width:40px;" styleClass="datos">
            <html:optionsCollection property="lstHoraIni" label="nombre" value="valor"/>
          </html:select>
          &nbsp;:&nbsp;
          <html:select property="cboMinIni" style="Width:40px;" styleClass="datos">
            <html:optionsCollection property="lstMinIni" label="nombre" value="valor"/>
          </html:select>
        </td>
            	
            	
            	<td width="10%" class="datos">Fecha Final</td>
            	<td width="20%">
					<html:text name="frmRptPagoComisionista" property="fechaFin" styleId="fechaFin" readonly="true" styleClass="datosTxtEntrada" size="15"/>
				<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
					<script type="text/javascript">
					  Calendar.setup({
					  inputField     :    "fechaFin",
					  ifFormat       :    "%d/%m/%Y",
					  button         :    "imgCalendario1"});
					</script>
				</td>
                
                
        <td class="datos"><bean:message key="PagoProv.hora_fin"/></td>
        <td>
          <html:select property="cboHoraFin" style="Width:40px;" styleClass="datos">
            <html:optionsCollection property="lstHoraFin" label="nombre" value="valor"/>
          </html:select>
          &nbsp;:&nbsp;
          <html:select property="cboMinFin" style="Width:40px;" styleClass="datos">
            <html:optionsCollection property="lstMinFin" label="nombre" value="valor"/>
          </html:select>
        </td>
  	  </tr>
  	</table>
  	</td>  	
  	</tr>
  <tr><td>&nbsp;</td></tr>
    <tr>
      <td>
       	 <html:button property="btnSearch" value="Consultar" styleClass="boton" onclick="jsSubmit();"/>
         <html:button property="btnLimpiar" value="Limpiar" styleClass="boton" onclick="jsLimpiarRptPagoComi()"/>
	     <html:button property="btnEnviar" value="Exportar" styleClass="boton" onclick="jsEnviarComisionistasRptPagoComi()"/>
	     <html:button property="btnEnviar" value="Detalle" styleClass="boton" onclick="jsExportarXls()"/>
	     
      </td>
    </tr>
    <tr><td>&nbsp;</td></tr>  	
    <tr>
      <td align="center">
    	
	  		 <display:table name="lstPagosComis" pagesize="10" id="row" class="EstiloFM" style="datosConFondo"
			   requestURI="RptPagoComisionista.do" style="Width:960px; text-align: center;">
			    <display:column property="numeroContrato"     title="Contrato" style="Width:100px; text-align: center;"/>
			    <display:column property="fechaPago"          title="Fecha Pago" style="Width:80px; text-align: center;" />
				<display:column property="fechaActi"          title="Fecha Activacion" style="Width:80px; text-align: center;" />
				<display:column property="nombreComisionista" title="Comisionista"  style="Width:300px; text-align: left;"/>
				<display:column property="rfcComisionista"    title="Rfc Comisionista" style="Width:100px; text-align: left;"/>
				<display:column property="nombreCliente"      title="Cliente" style="Width:300px; text-align: left;"/>
				<display:column property="destino"            title="Destino"  style="Width:100px; text-align: center;"/>				
				<display:column property="importePago"            title="Monto" style="Width:80px; text-align: right;" />				
			  </display:table>
	  	
	  	
	  </td>
    </tr>  
  </table>
  <html:hidden name="frmRptPagoComisionista" property="op" styleId="op"/>
  <html:hidden property="cboHoraIni" styleId="cboHoraIni"/>
  <html:hidden property="cboMinIni" styleId="cboMinIni"/>  
  <html:hidden property="cboHoraFin" styleId="cboHoraFin"/>
  <html:hidden property="cboMinFin" styleId="cboMinFin"/>
 <html:hidden property="nombreComi" styleId="nombreComi"/>  
  <html:hidden property="paternoComisionista" styleId="paternoComisionista"/>
  <html:hidden property="maternoComisionista" styleId="maternoComisionista"/>
   
</html:form>