<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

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
<title>:: FINANMADRID :: PLD</title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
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


<script>

var uri;
var windMostrar;

	function jsVerificarF5(){
		var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}

	function jsLimpiar() {
		
		document.getElementById('idProsOper').value = "";
		document.getElementById('fechaInicial').value = "";
		document.getElementById('contrato').value = "";
		document.getElementById('tipoPersona').value = ""
		comboEstatus = document.getElementById('estatusId').value = "";
		comboEstatus.selectedIndex ="";
		document.getElementById('paternoCliente').value = "";
		document.getElementById('maternoCliente').value = "";
		document.getElementById('nombreCliente').value = "";
		document.getElementById('op').value="init";
		document.forms[0].submit();
	}
	
	function jsConsultarPLD() {
		    document.getElementById('op').value="consultar";
			document.getElementById("idProsOper").value;
			document.getElementById("contrato").value;
			document.forms[0].submit();	
	}
	
	function jsReFresh(){
		document.getElementById('op').value = "consultar";
		location.reload(true);
	}
	
	function jsAceptar(op,idCuentaTercero, idCotizacion, idEstatusCuentaTercero){
		document.getElementById('idCuentaTercero').value = idCuentaTercero;
		document.getElementById('idCotizacion').value = idCotizacion;
		document.getElementById('idEstatusCuentaTercero').value = idEstatusCuentaTercero;
		//alert(document.getElementById('idCuentaTercero').value);
		if(op == "aceptar"){
			if(confirm("¿Estás seguro de aceptar la cuenta?") == true){
				jsSubmit(op);
			}else{
				return false;
			}
		}else{
			jsSubmit(op);
		}
	}
	
	function jsRechazar(op,idCuentaTercero, idCotizacion, idEstatusCuentaTercero){
		document.getElementById('idCuentaTercero').value = idCuentaTercero;
		document.getElementById('idCotizacion').value = idCotizacion;
		document.getElementById('idEstatusCuentaTercero').value = idEstatusCuentaTercero;
		//alert(document.getElementById('idCuentaTercero').value);
		if(op == "rechazar"){
			if(confirm("¿Estás seguro de rechazar la cuenta?") == true){
				jsSubmit(op);
			}else{
				return false;
			}
		}else{
			jsSubmit(op);
		}
	}
	
	function jsSubmit(op){  
	  	document.getElementById('op').value = op;
	  	document.forms[0].submit();	 
	}
	
</script>
</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/CuentaTerceroPldAction">
<div style="visibility:hidden;" id="ventana"></div>

<table align="center" width="100%"  border="0">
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
	
	<tr>
		<td align="center" class="SubTit" >
			Cuenta Tercero
		</td>
	</tr>

	<tr>
		<td align="center">
			<display:table 
				name="frmCuentaTerceroPld.listaGrid"
				id="iterador" 
				pagesize="10"
				class="EstiloFM" 
				style="Width: 50%;"
				requestURI="/CuentaTerceroPldAction.do?op=init">
				<display:column title="Id Cuenta Tercero" headerClass="hd11" style="Width:10%;">
					${iterador.idCuentaTercero}
				</display:column>
				<display:column title="Id Cotización" headerClass="hd11" style="Width:10%;" >
					${iterador.cotizaciones.idCotizacion}
			    </display:column>
				<display:column title="Estatus Cuenta Tercero" headerClass="hd6" style="Width:15%; text-align: center;">
					${iterador.fmatfTCatEstatusCtatercero.descripcion}
				</display:column>
				<display:column title="Nombre Tercero" headerClass="hd11" style="Width:30%; text-align: left;">
					${iterador.nombreTercero}
				</display:column>
				<display:column title="RFC Tercero" headerClass="hd11" style="Width:15%; text-align: center;">
					${iterador.rfcTercero}
				</display:column>
				<display:column title="Fecha Envío"  headerClass="hd11" style="Width:20%; text-align: center;">
					${iterador.fechaEnvio}
				</display:column>
				<logic:equal name="frmCuentaTerceroPld" property="verPerfil" value="MOSTRAR_COLUMNAS">
					<display:column title="Aceptar" headerClass="hd11" style="Width:75px; text-align:center;"  >
				    	<c:if test="${iterador.fmatfTCatEstatusCtatercero.idEstatusCtatercero == '1'}" >
							<img src="<%=request.getContextPath()%>/images/ok.gif" onclick="jsAceptar('aceptar',${iterador.idCuentaTercero},${iterador.cotizaciones.idCotizacion},${iterador.fmatfTCatEstatusCtatercero.idEstatusCtatercero})">
						</c:if>
					</display:column>
					<display:column title="Rechazar" headerClass="hd11" style="Width:75px; text-align:center;"  >
				    	<c:if test="${iterador.fmatfTCatEstatusCtatercero.idEstatusCtatercero == '1'}" >
							<img src="<%=request.getContextPath()%>/images/verde.gif" onclick="jsRechazar('rechazar',${iterador.idCuentaTercero},${iterador.cotizaciones.idCotizacion},${iterador.fmatfTCatEstatusCtatercero.idEstatusCtatercero})">
						</c:if>
					</display:column>
				</logic:equal>
								
			</display:table>
		</td>
	</tr>
</table>

<nested:hidden name="frmCuentaTerceroPld" property="idCuentaTercero" styleId="idCuentaTercero"/>
<nested:hidden name="frmCuentaTerceroPld" property="idCotizacion" styleId="idCotizacion"/>
<nested:hidden name="frmCuentaTerceroPld" property="idEstatusCuentaTercero" styleId="idEstatusCuentaTercero"/>
<nested:hidden name="frmCuentaTerceroPld" property="op" styleId="op"/>

</html:form>
</div>
</body>
</html>