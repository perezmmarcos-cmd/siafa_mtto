<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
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

function jsConsultar(){
	if((document.getElementById("txtFechaInicio").value != "" && document.getElementById("txtFechaFin").value != "") || 
			(document.getElementById("txtContrato").value != "") ){
		document.getElementById("op").value="consultarCobros";
		mostrarMascara();
		document.forms[0].submit();	
	}else{
		alert("Favor de ingresar fechas o contrato..");
	}
}

function jsReporte(){
	if((document.getElementById("txtFechaInicio").value != "" && document.getElementById("txtFechaFin").value != "") || 
			(document.getElementById("txtContrato").value != "") ){
		document.getElementById("op").value="generarReporte";
		document.forms[0].submit();	
	}else{
		alert("Favor de ingresar fechas o contrato..");
	}
}

function jsLimpiar(){

	document.getElementById("txtNombre").value="";
	document.getElementById("txtPaterno").value="";
	document.getElementById("txtMaterno").value="";
	document.getElementById("txtContrato").value="";
	document.getElementById("txtFechaInicio").value="";
	document.getElementById("txtFechaFin").value="";
	document.getElementById("cboBancos").value="";
	document.getElementById("op").value="";
	mostrarMascara();
	document.forms[0].submit();	
	
	
}

</script>
</head>
<body onload="javascript:iniciaMascara();">
<botonTag:maskDiv/>
<div id="divCarga">

<html:form method="POST" action="/mdoProcesos/cobros/ConsultaCobrosAplicados">
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
  	<tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center">Consulta Cobros Aplicados</td>
          </tr>
        </table>
  	  </td>
  	</tr>
 </table>
 <br>
 <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
  	<tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit">Datos de extraccion</td>
          </tr>
        </table>
  	  </td>
  	</tr>
 </table>
 <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0" align="center">
  	<tr><td>&nbsp;</td></tr>
  	<tr height="18">
  	  <td width="100" class="datos" align="left" >Contrato</td>
      <td width="100"><html:text property="txtContrato" size="20" maxlength="13" styleClass="datosTxtEntrada" onkeypress="return KeyPressNum(0,0,this)"/></td>
      <td width="110" class="datos">Fecha Inicio</td>
      <td width="135">
         <html:text property="txtFechaInicio" styleId="txtFechaInicio" size="13" readonly="true" styleClass="datosTxtEntrada"/>&nbsp;
         <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendarioInicio" border="0"/>              
            <script type="text/javascript">
               Calendar.setup({
               inputField     :    "txtFechaInicio",
               ifFormat       :    "%d/%m/%Y",
               button         :    "imgCalendarioInicio"});
            </script>
      </td>
      <td width="110" class="datos">Fecha Fin</td>
      <td width="135">
         <html:text property="txtFechaFin" styleId="txtFechaFin" size="13" readonly="true" styleClass="datosTxtEntrada"/>&nbsp;
         <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendarioFin" border="0"/>              
            <script type="text/javascript">
               Calendar.setup({
               inputField     :    "txtFechaFin",
               ifFormat       :    "%d/%m/%Y",
               button         :    "imgCalendarioFin"});
            </script>
      </td>
  	</tr>
  	<tr height="18">
  	  <td class="datos">Nombre</td>
      <td><html:text property="txtNombre" styleId="txtNombre" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"></html:text></td>
      <td class="datos">Paterno</td>
      <td><html:text property="txtPaterno" styleId="txtPaterno" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"></html:text></td>
      <td class="datos">Materno</td>
      <td><html:text property="txtMaterno" styleId="txtMaterno" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"></html:text></td>
  	</tr>
    <tr height="18">
      <td class="datos">Banco</td>
      <td>
        <html:select property="cboBancos" style="Width:170px;" styleClass="datos">
          <html:optionsCollection property="lstBancos" label="nombre" value="valor"/>
        </html:select>
      </td>
      <td>&nbsp;</td>
      <td>&nbsp;</td>
    </tr>
  </table>
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr><td>&nbsp;</td></tr>
    <tr height="18">
      <td>
        <a href="#" type="button" class="boton" id="btnConsultar" onclick="jsConsultar()" >Consultar</a>&nbsp;
		<a href="#" type="button" class="boton" id="btnLimpiar" onclick="jsLimpiar()" >Limpiar</a>&nbsp;
		<a href="#" type="button" class="boton" id="btnGenerar" onclick="jsReporte()" >Generar Archivo </a>
      </td>
    </tr>
    <tr><td>&nbsp;</td></tr>  
    <tr>
      <td align="center">
        <table width="100%" border="0" cellspacing="0" cellpadding="0" >    			   
    	  <tr>
    	    <td>
			  <display:table name="frmConsultaCobrosAplicados.lstCobrosAplicados" pagesize="10" id="row" class="EstiloFM" style="datosConFondo" 
			    requestURI="/mdoProcesos/cobros/ConsultaCobrosAplicados.do" style="Width:1130px; text-align: center;">
			    
				<display:column title="Contrato" style="Width:110px; text-align: center;"  >
		          ${row.numeroContrato}
				</display:column>

				<display:column title="Estatus Contrato" style="Width:110px; text-align: center;"  >
		          ${row.estatus}
				</display:column>

			    <display:column title="Fecha Deposito" property="fechaCobro" 
			      style="Width:100px; text-align: center;" format="{0,date,dd/MM/yyyy}"  />
				
				<display:column title="Recibo" style="Width:90px; text-align: center;"  >
		          ${row.id.numeroRecibo}
				</display:column>

			    <display:column title="Fecha Exigibilidad" property="fechaExigibilidad" 
			      style="Width:100px; text-align: center;" format="{0,date,dd/MM/yyyy}"  />
				
				<display:column title="Cliente" style="Width:320px; text-align: left;"  >
		          ${row.nombre}&nbsp;${row.paterno}&nbsp;${row.materno}
				</display:column>
				
				<display:column title="Banco" style="Width:180px; text-align: left;"  >
		          ${row.banco}
				</display:column>					
				
				<display:column title="Monto Depositado" property="impCobro" style="Width:110px; text-align: center;" 
				  format="$ {0,number,###,###,##0.00}" />
				
				<display:column title="Tipo Aplicacion" style="Width:180px; text-align: left;"  >
		          ${row.tipoAplicacion}
				</display:column>					
				
				<display:column title="Cobro Disperso" property="importeNominal" style="Width:110px; text-align: center;" 
				  format="$ {0,number,###,###,##0.00}" />

				<display:column title="Estatus Recibo" style="Width:180px; text-align: left;"  >
		          ${row.estatusRecibo}
				</display:column>					
			  
			  </display:table>    			
    		</td>
    	  </tr>		
    	</table>
      </td>
    </tr>   
  </table>
  <html:hidden property="op" styleId="op"/>   
</html:form>
</div>
</body>
</html>