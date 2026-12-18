<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@page import="java.util.Locale"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
	int i=1;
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
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>

	function jsVerificarF5(){
		var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}

	function jsEjecutaReparto(){
		document.getElementById("op").value="repartoCobranza";
		mostrarMascara();
		document.forms[0].submit();
	}

	var menor=0;
	function validarMenorIgualFecha(){
		var ingresada=siafaForm.fechaSalidaCartera.value;
		var today;
		cobranza.getFechaServidor(function(data){
			today= data;
			/////////////////////////////////////inicio condición	
			if(today == ingresada)
			{
			alert("Fecha Cierre es igual a la fecha actual, Ingrese una fecha mayor");
			siafaForm.fechaSalidaCartera.value = "";
			}
			if (compare_dates(today, ingresada	))
			{
			 alert("Fecha Cierre es menor a la fecha actual, Ingrese una fecha mayor ");
			 siafaForm.fechaSalidaCartera.value;
			 menor++;
			}
			if (compare_dates(ingresada, today	))
			{ 
		 		var nulos=false;//en caso de regresar valores nulos
				var fechabase;//fecha de la base
				cobranza.getFechaCierre(function(data){
					fechabase= data;  
					if(fechabase == "")
					{
						//alert("Se colocara fecha de salida")
					} else {
						
						if(fechabase == ingresada )
						{
							siafaForm.fechaSalidaCartera.value = "";
						}
						if (compare_dates(fechabase, ingresada	) )
						{
							 var si=confirm("Fecha Cierre es menor a la fecha de salida, se cambiara del "+fechabase+" a "+ingresada+"."); 	
							 if(!si)
							 {
								 siafaForm.fechaSalidaCartera.value = "";
							 }
						} else {
							 var si=confirm("Fecha Cierre es mayor a la fecha de salida, se cambiara del "+fechabase+" a "+ingresada+".");	
							 if(!si)
							 {
								 siafaForm.fechaSalidaCartera.value = "";
							 }
						}
					}	
				});
			}
	    
		});

	}
	
	
	
	function compare_dates(fecha, fecha2)
    {
        var xMonth=fecha.substring(3, 5);
        var xDay=fecha.substring(0, 2);
        var xYear=fecha.substring(6,10);
        var yMonth=fecha2.substring(3, 5);
        var yDay=fecha2.substring(0, 2);
        var yYear=fecha2.substring(6,10);
        if (xYear> yYear)
        {
            return(true)
        } else {
          if (xYear == yYear)
          { 
            if (xMonth> yMonth)
            {
                return(true)
            } else { 
              if (xMonth == yMonth)
              {
                if (xDay> yDay)
                  return(true);
                else
                  return(false);
              } else
                return(false);
            }
          } else
            return(false);
        }
    }
	
	function jsSubmitAsignaCartera(op){
		if(op == 'repartoCobranza' && document.getElementById("fechaSalidaCartera").value != ""){
			document.getElementById("fechaSalidaCartera").value;
			document.getElementById("op").value=op;
			mostrarMascara();
			document.forms[0].submit();
		}else{
			alert("Antes de realizar la Operación, ingresa 'Fecha Cierre'")
		}
	}
	
	
	 function jsSubmitCurrent(op){
			document.getElementById("op").value=op;
			mostrarMascara();
			document.forms[0].submit();
	 }
	
</script>
<title>Cobranza</title>
</head>
<body onload="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
	
	<html:form method="POST" action="/RepartoCarteraCobranzaAction">

		<table align="center" width="80%" border="1">
		<tr>
			<td align="center" class="SubTit" >
				Reparto de Cobranza
			</td>
		</tr>
		
		</table>		

		<table align="center" width="80%" border="1">
		
		<tr>
		  	<td class="datos">Nueva Fecha de Cierre:</td>
		  		<td>
		  			<html:text name="siafaForm" property="fechaSalidaCartera" styleId="fechaSalidaCartera" size="13" readonly="true"  onchange="validarMenorIgualFecha();" />&nbsp;
					<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario" border="0"/>              
                	<script type="text/javascript">
	                  Calendar.setup({
	                  inputField : "fechaSalidaCartera",
	                  ifFormat   : "%d/%m/%Y",
	                  button     : "imgCalendario"});
                	</script>
		  		</td>
		  		
			  	<td>	
 						<botonTag:boton
 							action="Asignar Cartera" 
 							id="idAutoAsigna" 
 							call="JavaScript:jsSubmitAsignaCartera('repartoCobranza');"
 							page="pgCarteraCobranza" 
 							key="btnAsignarCartera" />
 				</td>			  		
		  		
		  		
		  		<td>	
 						<botonTag:boton
 							action="Current" 
 							id="idAutoAsigna" 
 							call="JavaScript:jsSubmitCurrent('repartoWelcome');"
 							page="pgCarteraCobranza" 
 							key="btnAsignarCartera" />
 				</td>	
		  		
		  		
		  		
		  		
		</tr>
		<tr>
				<td class="LabelRed">
						<nested:write name="siafaForm" property="mensajeRepartoCobranza"  />
				
				</td>
		</tr>
		</table>
		
  		<html:hidden property="op" styleId="op"/>
	</html:form>
	</div>
</body>
</html>