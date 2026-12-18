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


<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html>
<head>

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

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/scoring.js'></script>


<script type="text/javascript">

	function jsConsultarTraza(){
		
		if(document.getElementById("idProsOper").value != ""){
				document.getElementById("comboTipoTraza").value;
				document.getElementById("op").value="consultarTraza";
				mostrarMascara();
				document.forms[0].submit();
		}else{
			alert("Ingresa numero de solicitud");
		}
	}
	
	
	
	function jsLimpiar(){
		document.getElementById("idProsOper").value="";
		document.getElementById("trazaEntrada").value="";
		document.getElementById("trazaSalida").value="";
		document.getElementById("trazaSalidaComplemento").value="";
	
	}
	
	function jsVerificarF5(){
		var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}
	
	
</script>
</head>
<body onLoad="iniciaMascara()"  onKeyDown="javascript:jsVerificarF5()">
<botonTag:maskDiv/>
<div id="divCarga">

<html:form method="POST" action="/ConsultarTrazasSegurosAction">
  

  	    <table>
          <tr>
            <td class="TitPrinc"  >Consulta de trazas de seguros............................................................................................................................................................................................................................................................</td>
          </tr>
        </table>
	
		 <table>
          <tr>
            <td class="LabelRed"><nested:write name="siafaForm" property="mensajeExito" /></td>
          </tr>
        </table>
	  	 
			
 			<table>
 			 <tr>
 			 <td class = "datos">
 			 				Ingresa solicitud:
					 		<html:text property="idProsOper" onkeypress="return KeyPressNum(0,0,this)" onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
			</td>
			<td class="datos">
				Tipo Traza: 
				<nested:select property="comboTipoTraza" styleId="comboTipoTraza"> 
								<html:option value="1">traza cotizacion</html:option>
								<html:option value="2">traza emision</html:option>
				</nested:select>
				<span class="Estilo3">*</span>
			</td>
			
			<td class="datos">
		     <a href="#" type="button" class="boton" onclick="jsConsultarTraza()" >
			   consultar
			 </a>
	  		</td>
	  		<td class="datos">
		     <a href="#" type="button" class="boton" onclick="jsLimpiar()" >
			   limpiar
			 </a>
	  		</td>
		    </tr>
		    
		    
		    <tr>
		     <td class = "datos">
 			 	traza de entrada:
			</td>
			<td class = "datos">
 				<nested:textarea name="siafaForm" property="trazaEntrada"  cols="100" rows="3"/>			
			</td>
		    </tr>
		    
		    <tr>
		     <td class = "datos">
 			 	traza de salida:
			</td>
 			<td class = "datos">
				<nested:textarea name="siafaForm" property="trazaSalida"  cols="100" rows="3"/>			
			</td>
		    </tr>

		    <tr>
		     <td class = "datos">
 			 	traza de salida complemento:
			</td>
 			<td class = "datos">
				<nested:textarea name="siafaForm" property="trazaSalidaComplemento" cols="100" rows="3"/>			
			</td>
		    </tr>
		    
 			</table>
 			


  
  <html:hidden name="siafaForm" property="op" styleId="op"/>   
  <html:hidden name="siafaForm" property="mensajeExito" styleId="mensajeExito"/> 
  <html:hidden name="siafaForm" property="idProsOper" styleId="idProsOper"/> 
  <html:hidden name="siafaForm" property="trazaEntrada" styleId="trazaEntrada"/> 
  <html:hidden name="siafaForm" property="trazaSalida" styleId="trazaSalida"/> 
  <html:hidden name="siafaForm" property="trazaSalidaComplemento" styleId="trazaSalidaComplemento"/> 
  
  
</html:form>
</div>
</body>
</html>