<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>


<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html:html>
	<head>
		<title><bean:message key="general.titulo" /></title>
		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
		<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
		<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />		
		<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/engine.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/util.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/interface/autorizaciones.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/interface/apertura.js'></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>	
		<script src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'></script>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

<script>

function jsConsultarDato(){
	document.getElementById("idProsOper").value;
	document.getElementById("op").value="consultar";
	mostrarMascara();
	document.forms[0].submit();
}

function jsLimpiar(){
	document.getElementById("idProsOper").value = "";
	document.getElementById("comboEstatusCalidad").value = "";
	document.getElementById("comboOficina").value = "";
	document.getElementById("fechaCapturaInicio").value = "";
	document.getElementById("fechaCapturaFinal").value = "";
}


function jsVentana(dato,idProsOper){
	if(dato == 'Estatus'){
		var url = "<%=request.getContextPath()%>/CalidadEstatusAction.do?";
        url += "idProsOper=" + idProsOper;
		window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO,width=400,height=200");
	}else if(dato == 'Expediente'){
		var url = "<%=request.getContextPath()%>/CalidadExpediennteAction.do?";
        url += "idProsOper=" + idProsOper;
		window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO,width=800,height=800");
	}else if(dato == 'Caja'){
		var url = "<%=request.getContextPath()%>/CalidadCajaAction.do?";
        url += "idProsOper=" + idProsOper;
		window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO,width=800,height=700");
	}else if(dato == 'Calendario'){
		var url = "<%=request.getContextPath()%>/CalidadCalendarioAction.do?";
        url += "idProsOper=" + idProsOper;
		window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO,width=800,height=400");
	}else if(dato == 'Ine'){
		var url = "<%=request.getContextPath()%>/CalidadIneAction.do?";
        url += "idProsOper=" + idProsOper;
		window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO,width=800,height=400");
	}else if(dato == 'Info'){
		var url = "<%=request.getContextPath()%>/CalidadInfoAction.do?";
        url += "idProsOper=" + idProsOper;
		window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO,width=1400,height=900");
	}else if(dato == 'Pld'){
		var url = "<%=request.getContextPath()%>/DictamenPldAction.do?op=init&";
        url += "idProsOper=" + idProsOper;
		window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO,width=1400,height=500");
	}
}

	function jsRefresh(){
			document.getElementById("op").value="consultar";
			mostrarMascara();
			document.forms[0].submit();
	}

</script>

</head>
<body onKeyDown="javascript:jsVerificarF5()" onLoad="iniciaMascara();" >
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/CalidadDatosAction">
		  
		  
	   	<table align="center" width="100%" cellspacing="0" cellpadding="0" border="0">
	    	<tr>
				<td align="center" class="SubTit" colspan="2">
					Calidad de Datos
				</td>
			</tr>
	    </table>
   
   
   	   	<table align="center" width="100%" cellspacing="0" cellpadding="0" border="0">
	    	<tr>
				<td class="datos" align="left" width="10%">
					Num. Solicitud
				</td>
				<td align="left" width="20%">
	 				<nested:text name="frmCalidadDatos" property="idProsOper" styleId="idProsOper" styleClass="input-upper" size="6" maxlength="6" onkeypress="return KeyPressNum(0,0,this)"  onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
				</td>
				<td class="datos" align="left" width="10%">
					Estatus
				</td>
				<td>
				<html:select property="comboEstatusCalidad" > 
				<html:option value="---- Selecionar ----"></html:option>
					<html:optionsCollection property="listaEstatusCalidad" label="descripcion" value="clave"  />
				</html:select>
				</td>
				
				<td class="datos" align="left" width="10%">
					Oficina
				</td>
				<td>
				<html:select property="comboOficina" > 
				<html:option value="---- Selecionar ----"></html:option>
					<html:optionsCollection property="listaOficina" label="descripcion" value="clave"  />
				</html:select>
				</td>
	
			</tr>
			
			<tr>
				<td class="datos" align="left" width="10%">
					Fecha Entrada Inicial
				</td>
				<td width="30%">
	              <html:text name="frmCalidadDatos" property="fechaCapturaInicio" styleId="fechaCapturaInicio" readonly="true" styleClass="datosTxtEntrada" />
	              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
	                <script type="text/javascript">
	                  Calendar.setup({
	                  inputField     :    "fechaCapturaInicio",
	                  ifFormat       :    "%d/%m/%Y",
	                  button         :    "imgCalendario1"});
	                </script>
	            </td>
							
				<td class="datos" align="left" width="10%">
					Fecha Entrada Final
				</td>
				<td width="30%">
	              <html:text name="frmCalidadDatos" property="fechaCapturaFinal" styleId="fechaCapturaFinal" readonly="true" styleClass="datosTxtEntrada" />
	              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
	                <script type="text/javascript">
	                  Calendar.setup({
	                  inputField     :    "fechaCapturaFinal",
	                  ifFormat       :    "%d/%m/%Y",
	                  button         :    "imgCalendario2"});
	                </script>
	            </td>
				
			</tr>
			<tr>
			<td>
				 <html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsConsultarDato();"/>
			</td>
			<td>
				 <html:button property="consultar" value="Limpiar" styleClass="boton"  onclick="jsLimpiar();"/>
			</td>
			<td>
				 <html:button property="consultar" value="Refresh" styleClass="boton"  onclick="jsRefresh();"/>
			</td>
			
			</tr>
			
	    </table>
   
   
   	<table align="center" width="100%">
			<display:table 
			
			name="calidadList" 
			pagesize="20" 
			id="row" 
			class="EstiloFM" 
			
	      	requestURI="/CalidadDatosAction.do" >

	    
  			<c:if test="${row.oficina == 'CANCUN'}">
			    <display:column title="Usuario" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;" >
						<nested:write name="row" property="usuario" />
			    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			    <display:column title="Usuario" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;" >
						<nested:write name="row" property="usuario" />
			    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			    <display:column title="Usuario" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;" >
						<nested:write name="row" property="usuario" />
			    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			    <display:column title="Usuario" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;" >
						<nested:write name="row" property="usuario" />
			    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			    <display:column title="Usuario" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;" >
						<nested:write name="row" property="usuario" />
			    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			    <display:column title="Usuario" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;" >
						<nested:write name="row" property="usuario" />
			    </display:column>
		    </c:if>			    
		    <c:if test="${row.oficina == 'PUEBLA'}">
			    <display:column title="Usuario" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;" >
						<nested:write name="row" property="usuario" />
			    </display:column>
		    </c:if>			    
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			    <display:column title="Usuario" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;" >
						<nested:write name="row" property="usuario" />
			    </display:column>
		    </c:if>
		    
		    
			
			
			<c:if test="${row.oficina == 'CANCUN'}">
			    <display:column title="Nombre" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;" >
						<nested:write name="row" property="cliente" />
			    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			    <display:column title="Nombre" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;" >
						<nested:write name="row" property="cliente" />
			    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			    <display:column title="Nombre" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;" >
						<nested:write name="row" property="cliente" />
			    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			    <display:column title="Nombre" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;" >
						<nested:write name="row" property="cliente" />
			    </display:column>
		    </c:if>		    
		     <c:if test="${row.oficina == 'GUADALAJARA'}">
			    <display:column title="Nombre" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;" >
						<nested:write name="row" property="cliente" />
			    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			    <display:column title="Nombre" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;" >
						<nested:write name="row" property="cliente" />
			    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'PUEBLA'}">
			    <display:column title="Nombre" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;" >
						<nested:write name="row" property="cliente" />
			    </display:column>
		    </c:if>		
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			    <display:column title="Nombre" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;"  >
						<nested:write name="row" property="cliente" />
			    </display:column>
		    </c:if>
			
			
			
			
			
			
		









  			<c:if test="${row.oficina == 'CANCUN'}">
			<display:column title="Ine" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Ine',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			<display:column title="Ine" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Ine',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			<display:column title="Ine" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Ine',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>		
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			<display:column title="Ine" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Ine',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>		
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			<display:column title="Ine" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Ine',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>		
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			<display:column title="Ine" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Ine',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>		
		    <c:if test="${row.oficina == 'PUEBLA'}">
			<display:column title="Ine" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Ine',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>		
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			<display:column title="Ine" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Ine',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>






  			<c:if test="${row.oficina == 'CANCUN'}">
			<display:column title="Info" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Info',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			<display:column title="Info" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Info',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			<display:column title="Info" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Info',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			<display:column title="Info" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Info',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			<display:column title="Info" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Info',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			<display:column title="Info" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Info',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'PUEBLA'}">
			<display:column title="Info" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Info',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>			    
		    
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			<display:column title="Info" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Info',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>






		      
  			<c:if test="${row.oficina == 'CANCUN'}">
			<display:column title="Estatus" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Estatus',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			<display:column title="Estatus" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Estatus',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			<display:column title="Estatus" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Estatus',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			<display:column title="Estatus" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Estatus',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			<display:column title="Estatus" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Estatus',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			<display:column title="Estatus" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Estatus',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'PUEBLA'}">
			<display:column title="Estatus" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Estatus',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			<display:column title="Estatus" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Estatus',${row.idProsOper});" >
						<nested:write name="row" property="estatusCalidad" />
			    </html:link>
		    </display:column>
		    </c:if>
		      
		      
		      
		      
		      
		      
  			<c:if test="${row.oficina == 'CANCUN'}">
			<display:column title="Expediente" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Expediente',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			<display:column title="Expediente" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Expediente',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			<display:column title="Expediente" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Expediente',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>		 
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			<display:column title="Expediente" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Expediente',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>		 
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			<display:column title="Expediente" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Expediente',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>		 
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			<display:column title="Expediente" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Expediente',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>		 
		    <c:if test="${row.oficina == 'PUEBLA'}">
			<display:column title="Expediente" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Expediente',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>		 
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			<display:column title="Expediente" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Expediente',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>
		    
		    
		    
		    
  			<c:if test="${row.oficina == 'CANCUN'}">
			<display:column title="Caja" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Caja',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			<display:column title="Caja" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Caja',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>
		    
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			<display:column title="Caja" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Caja',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			<display:column title="Caja" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Caja',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			<display:column title="Caja" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Caja',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			<display:column title="Caja" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Caja',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'PUEBLA'}">
			<display:column title="Caja" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Caja',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			<display:column title="Caja" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Caja',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>
		    
		    
		    
		    
		    
		    <c:if test="${row.oficina == 'CANCUN'}">
			<display:column title="Calendario" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Calendario',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			<display:column title="Calendario" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Calendario',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			<display:column title="Calendario" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Calendario',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			<display:column title="Calendario" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Calendario',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			<display:column title="Calendario" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Calendario',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			<display:column title="Calendario" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Calendario',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'PUEBLA'}">
			<display:column title="Calendario" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Calendario',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			<display:column title="Calendario" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
				<html:link href="javascript:jsVentana('Calendario',${row.idProsOper});" >
						<nested:write name="row" property="idProsOper" />
			    </html:link>
		    </display:column>
		    </c:if>
		    
		    
		    
		    
  			<c:if test="${row.oficina == 'CANCUN'}">
			<display:column title="Monto" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="monto" format="$ ###,##0.00"  />
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			<display:column title="Monto" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="monto" format="$ ###,##0.00"  />
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			<display:column title="Monto" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="monto" format="$ ###,##0.00"  />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			<display:column title="Monto" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="monto" format="$ ###,##0.00"  />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			<display:column title="Monto" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="monto" format="$ ###,##0.00"  />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			<display:column title="Monto" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="monto" format="$ ###,##0.00"  />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'PUEBLA'}">
			<display:column title="Monto" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="monto" format="$ ###,##0.00"  />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			<display:column title="Monto" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="monto" format="$ ###,##0.00"  />
		    </display:column>
		    </c:if>
		    
		    
		    
		    
		    		    
  			<c:if test="${row.oficina == 'CANCUN'}">
			<display:column title="Oficina" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="oficina"  />
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			<display:column title="Oficina" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="oficina"  />
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			<display:column title="Oficina" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="oficina"   />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			<display:column title="Oficina" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="oficina"   />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			<display:column title="Oficina" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="oficina"   />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			<display:column title="Oficina" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="oficina"   />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'PUEBLA'}">
			<display:column title="Oficina" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="oficina"   />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			<display:column title="Oficina" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="oficina"  />
		    </display:column>
		    </c:if>
		    
		    
		    
		    
		    
  			<c:if test="${row.oficina == 'CANCUN'}">
			<display:column title="Asesor" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="asesor"  />
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			<display:column title="Asesor" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="asesor"  />
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			<display:column title="Asesor" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="asesor" />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			<display:column title="Asesor" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="asesor" />
		    </display:column>
		    </c:if>		
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			<display:column title="Asesor" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="asesor" />
		    </display:column>
		    </c:if>		
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			<display:column title="Asesor" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="asesor" />
		    </display:column>
		    </c:if>		
		    <c:if test="${row.oficina == 'PUEBLA'}">
			<display:column title="Asesor" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="asesor" />
		    </display:column>
		    </c:if>		
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			<display:column title="Asesor" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="asesor"  />
		    </display:column>
		    </c:if>
		    
		      
			  
			  
  			<c:if test="${row.oficina == 'CANCUN'}">
			<display:column title="Fecha Entrada" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fecha" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			<display:column title="Fecha Entrada" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fecha" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			<display:column title="Fecha Entrada" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fecha" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			<display:column title="Fecha Entrada" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fecha" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>		
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			<display:column title="Fecha Entrada" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fecha" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>		
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			<display:column title="Fecha Entrada" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fecha" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>		
		    <c:if test="${row.oficina == 'PUEBLA'}">
			<display:column title="Fecha Entrada" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fecha" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>				    
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			<display:column title="Fecha Entrada" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fecha" formatKey="formato.fecha_tiempo"  />
		    </display:column>
		    </c:if>  
		      
			  
			  
		      
  			<c:if test="${row.oficina == 'CANCUN'}">
			<display:column title="Fecha Analsis" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaAnalisis" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			<display:column title="Fecha Analsis" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaAnalisis" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			<display:column title="Fecha Analsis" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaAnalisis" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			<display:column title="Fecha Analsis" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaAnalisis" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			<display:column title="Fecha Analsis" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaAnalisis" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			<display:column title="Fecha Analsis" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaAnalisis" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'PUEBLA'}">
			<display:column title="Fecha Analsis" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaAnalisis" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			<display:column title="Fecha Analsis" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaAnalisis" formatKey="formato.fecha_tiempo"  />
		    </display:column>
		    </c:if>  
		      
		      
		      
		      
  			<c:if test="${row.oficina == 'CANCUN'}">
			<display:column title="Fecha Programada" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaProgramacion" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			<display:column title="Fecha Programada" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaProgramacion" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			<display:column title="Fecha Programada" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaProgramacion" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			<display:column title="Fecha Programada" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaProgramacion" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			<display:column title="Fecha Programada" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaProgramacion" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			<display:column title="Fecha Programada" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaProgramacion" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'PUEBLA'}">
			<display:column title="Fecha Programada" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaProgramacion" formatKey="formato.fecha_tiempo" />
		    </display:column>
		    </c:if>	
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			<display:column title="Fecha Programada" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<nested:write name="row" property="fechaProgramacion" formatKey="formato.fecha_tiempo"  />
		    </display:column>
		    </c:if>   
		      
		    
		    
		    <c:if test="${row.oficina == 'CANCUN'}">
			<display:column title="Reestrctura" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.idReestructura != null}" >
						REESTRUCTURADA
					</c:if>		    
			</display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			<display:column title="Reestrctura" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.idReestructura != null}" >
						REESTRUCTURADA
					</c:if>		    
			</display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			<display:column title="Reestrctura" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.idReestructura != null}" >
						REESTRUCTURADA
					</c:if>		    
			</display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			<display:column title="Reestrctura" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.idReestructura != null}" >
						REESTRUCTURADA
					</c:if>		    
			</display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			<display:column title="Reestrctura" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.idReestructura != null}" >
						REESTRUCTURADA
					</c:if>		    
			</display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			<display:column title="Reestrctura" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.idReestructura != null}" >
						REESTRUCTURADA
					</c:if>		    
			</display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'PUEBLA'}">
			<display:column title="Reestrctura" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.idReestructura != null}" >
						REESTRUCTURADA
					</c:if>		    
			</display:column>
		    </c:if>	
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			<display:column title="Reestrctura" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.idReestructura != null}" >
						REESTRUCTURADA
					</c:if>
		    </display:column>
		    </c:if>  
		      
		      
		    <logic:equal name="frmCalidadDatos" property="mostrarRepetitivos"  value="ACTIVO">  
		      
		    <c:if test="${row.oficina == 'CANCUN'}">
			<display:column title="Repetitivo" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.repetitivo != null}" >
						SI
					</c:if>		    
			</display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			<display:column title="Repetitivo" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.repetitivo != null}" >
						SI
					</c:if>		    
			</display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			<display:column title="Repetitivo" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.repetitivo != null}" >
						SI
					</c:if>		    
			</display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			<display:column title="Repetitivo" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.repetitivo != null}" >
						SI
					</c:if>		    
			</display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			<display:column title="Repetitivo" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.repetitivo != null}" >
						SI
					</c:if>		    
			</display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			<display:column title="Repetitivo" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.repetitivo != null}" >
						SI
					</c:if>		    
			</display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'PUEBLA'}">
			<display:column title="Repetitivo" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.repetitivo != null}" >
						SI
					</c:if>		    
			</display:column>
		    </c:if>	
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			<display:column title="Repetitivo" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.repetitivo != null}" >
						SI
					</c:if>
		    </display:column>
		    </c:if>
		      
		      
		      
		      
		    <c:if test="${row.oficina == 'CANCUN'}">
			<display:column title="Buen Perfil" headerClass="hd11" style="background-color: #d98880;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.buenPerfil != null}" >
						SI
					</c:if>		    
			</display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. CENTRO'}">
			<display:column title="Buen Perfil" headerClass="hd11" style="background-color: #c39bd3;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.buenPerfil != null}" >
						SI
					</c:if>		    
			</display:column>
		    </c:if>
		    <c:if test="${row.oficina == 'D.F. NORTE'}">
			<display:column title="Buen Perfil" headerClass="hd11" style="background-color: #7fb3d5;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.buenPerfil != null}" >
						SI
					</c:if>		    
			</display:column>
		    </c:if>		    
		    <c:if test="${row.oficina == 'D.F. SUR'}">
			<display:column title="Buen Perfil" headerClass="hd11" style="background-color: #d1f2eb;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.buenPerfil != null}" >
						SI
					</c:if>		    
			</display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'GUADALAJARA'}">
			<display:column title="Buen Perfil" headerClass="hd11" style="background-color: #fcf3cf;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.buenPerfil != null}" >
						SI
					</c:if>		    
			</display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'OF MULTIMARCA'}">
			<display:column title="Buen Perfil" headerClass="hd11" style="background-color: #d5d8dc;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.buenPerfil != null}" >
						SI
					</c:if>		    
			</display:column>
		    </c:if>	
		    <c:if test="${row.oficina == 'PUEBLA'}">
			<display:column title="Buen Perfil" headerClass="hd11" style="background-color: #ffffffff;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.buenPerfil != null}" >
						SI
					</c:if>		    
			</display:column>
		    </c:if>	
		    <c:if test="${row.oficina != 'CANCUN' && row.oficina != 'D.F. CENTRO' && row.oficina != 'D.F. NORTE' && row.oficina != 'D.F. SUR' && row.oficina != 'GUADALAJARA' && row.oficina != 'OF MULTIMARCA' && row.oficina != 'PUEBLA'}">
			<display:column title="Buen Perfil" headerClass="hd11" style="background-color: #00000000;font-family: Arial, Helvetica, sans-serif;font-size: 12px;font-weight: bold;font-style: normal;text-align: center;">
					<c:if test="${row.buenPerfil != null}" >
						SI
					</c:if>
		    </display:column>
		    </c:if> 
		      
		    </logic:equal>
		      
		      
		      
		      
		      
		      
			</display:table>
    </table>
   
   
   
   
   
   
   <html:hidden property="op" styleId="op" />
   <html:hidden property="idProsOper" styleId="idProsOper" />
   <html:hidden property="subOp" styleId="subOp" />

</html:form>
</div>
</body>
</html:html>