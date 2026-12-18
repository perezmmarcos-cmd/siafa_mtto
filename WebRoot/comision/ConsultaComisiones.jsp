<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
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
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<logic:equal name="frmConsultaComisiones" property="op" value="xlsFComCed">
  <script>
  	window.open("<%=request.getContextPath()%>/ConsultaComisionCedidaXLS","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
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

function jsSubmit(op){
		if(validarRango()){
		  frmConsultaComisiones.op.value = op;
		  if(op!='xlsFComCed'){
		  	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
		  }
		  frmConsultaComisiones.submit();
		}
	}

	function jsAbrirComisiones(idOper){
		window.parent.frames['mainFrame'].location.href = "<%=request.getContextPath()%>/comision/Comision.do?idOper="+idOper;
	}

	function validarRango(){
		return validaRangoFechas(document.getElementById('txtFechaInicio'), document.getElementById('txtFechaFin'), document.getElementById('txtFechaActual'))
	}

</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/comision/ConsultaComisiones">
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
  	<tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center">Pago Comision</td>
          </tr>
          <tr>
				<td class="Estilo3" align="left">
					<logic:messagesPresent>
						<html:messages id="error">
							<bean:write name="error" />
						</html:messages>
					</logic:messagesPresent>
				</td>
			</tr>
			<tr>
				<td class="mensaje" align="left">
					<logic:messagesPresent message="true">
						<html:messages id="message" message="true">
							<bean:write name="message" />
						</html:messages>
					</logic:messagesPresent>
				</td>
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
            <td class="SubTit"><bean:message key="consultaComisiones.operacion"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0" align="center">
  	<tr height="23">
  	  <td width="100" class="datos" align="left" ><bean:message key="consultaComisiones.contrato"/></td>
      <td width="100">
      	<html:text property="txtContrato" size="20" maxlength="13" styleClass="datosTxtEntrada"
      	 onkeypress="return KeyPressNum(0,0,this)"/>
      </td>
      <td width="110" class="datos">
      	<bean:message key="consultaComisiones.fecha_inicio"/>
      </td>
      <td width="135">
      
         <html:text property="txtFechaInicio" size="13" readonly="true" styleClass="datosTxtEntrada" styleId="txtFechaInicio"/>&nbsp;
         <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendarioInicio" border="0"/>              
            <script type="text/javascript">
               Calendar.setup({
               inputField     :    "txtFechaInicio",
               ifFormat       :    "%d/%m/%Y",
               button         :    "imgCalendarioInicio"});
            </script>
      </td>
      <td width="110" class="datos"><bean:message key="consultaComisiones.fecha_fin"/></td>
      <td width="135">
         <html:text property="txtFechaFin" size="13" readonly="true" styleClass="datosTxtEntrada" styleId="txtFechaFin"/>&nbsp;
         <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendarioFin" border="0"/>              
            <script type="text/javascript">
               Calendar.setup({
               inputField     :    "txtFechaFin",
               ifFormat       :    "%d/%m/%Y",
               button         :    "imgCalendarioFin"});
            </script>
      </td>     
  	</tr>
  </table>
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="consultaComisiones.cliente"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0" align="center">
  	<tr height="23">
  	  <td class="datos"><bean:message key="consultaComisiones.rfc"/></td>
      <td><html:text property="txtRfcC" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(1);" size="20"></html:text></td>
  	  <td class="datos"><bean:message key="consultaComisiones.nombre"/></td>
      <td><html:text property="txtNombreC" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"></html:text></td>
      <td class="datos"><bean:message key="consultaComisiones.paterno"/></td>
      <td><html:text property="txtPaternoC" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"></html:text></td>
      <td class="datos"><bean:message key="consultaComisiones.materno"/></td>
      <td><html:text property="txtMaternoC" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"></html:text></td>
  	</tr>
  </table> 
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="consultaComisiones.prescriptor"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0" align="center">
  	<tr height="23">
  	  <td class="datos"><bean:message key="consultaComisiones.rfc"/></td>
      <td><html:text property="txtRfcP" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(1);" size="20"></html:text></td>
  	  <td class="datos"><bean:message key="consultaComisiones.nombre"/></td>
      <td><html:text property="txtNombreP" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"></html:text></td>
      <td class="datos"><bean:message key="consultaComisiones.paterno"/></td>
      <td><html:text property="txtPaternoP" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"></html:text></td>
      <td class="datos"><bean:message key="consultaComisiones.materno"/></td>
      <td><html:text property="txtMaternoP" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"></html:text></td>
  	</tr>
  </table>  
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr height="23">
      <td>
        <a href="#" type="button" class="boton" id="btnConsultar" onclick="jsSubmit('consultar')" >
        	<bean:message key="boton.consultar"/>
		</a>&nbsp;
		<a href="#" type="button" class="boton" id="btnLimpiar" onclick="jsSubmit('limpiar')" ><bean:message key="boton.limpiar"/></a>
		<a href="#" type="button" class="boton" id="btnLimpiar" onclick="jsSubmit('xlsFComCed')" ><bean:message key="expExcel"/></a>
      </td>
    </tr>       
  </table>
  <table width="98%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr>
      <td align="center">
	    
	    
	    <display:table id="row" class="EstiloFM" style="datosConFondo"
	    	name="frmConsultaComisiones.attPagOperaciones.elementList"  partialList="true"
			size="${frmConsultaComisiones.attPagOperaciones.maxRows}" 
			pagesize="${frmConsultaComisiones.attPagOperaciones.pageSize}"
		  	requestURI="/comision/ConsultaComisiones.do?op=consultar" style="Width:95%; text-align: center;">
			  <display:column property="numeroContrato" title="Contrato" style="Width:90px; text-align: center;" />
			  <display:column property="fechaActivacion" title="Fecha Activacion" style="Width:100px; text-align: center;"
			   decorator="finanmadrid.comun.dominio.decora.FechaColDeco" />
			   <display:column property="estatus" title="Estatus" style="Width:100px; text-align: center;" />
			  <display:column property="cliente" title="Nombre de Cliente" style="Width:200px; text-align: left;" 
			   decorator="finanmadrid.comun.dominio.decora.FullNameDeco"/>
			  <display:column property="asesor" title="Asesor" style="Width:195px; text-align: left;"
			   decorator="finanmadrid.comun.dominio.decora.FullNameDeco"/>
			  <display:column property="prescriptor" title="Prescriptor" style="Width:195px; text-align: left;"
			   decorator="finanmadrid.comun.dominio.decora.FullNameDeco"/>
			  <display:column property="importeFinanciado" title="Importe Financiado" style="Width:100px; text-align: center;" 
			   decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator"/>
			  <display:column property="comisionInicial" title="Comisión Inicial" style="Width:90px; text-align: center;"
			   decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator"/>
			  <display:column property="comisionActual" title="Comision Actual" style="Width:90px; text-align: center;"
			   decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator"/>
		      <display:column property="importePagado" title="Importe Pagado" style="Width:90px; text-align: center;"
			   decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" />
		      <display:column title="Asignar" style="Width:50px; text-align: rigth;"  >
		      	<logic:equal name="row" property="editable" value="true">
					<a href="javaScript:jsAbrirComisiones('${row.idOper}')"><bean:message key="consultaComisiones.comisiones"/></a>
				</logic:equal>
			  </display:column>
		</display:table>
	  </td>
    </tr>       
  </table>
  <html:hidden property="txtFechaActual" value="" styleId="txtFechaActual"/>
  <html:hidden name="frmConsultaComisiones" property="op" styleId="op"/>
  <html:hidden name="frmConsultaComisiones" property="actualiza" styleId="actualiza"/>
  <html:hidden name="frmConsultaComisiones" property="idNivel1" styleId="actualiza"/>
</html:form>
</body>
</html>
