<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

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
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

	function jsExportar(){
		if(document.getElementById("periodoTxt").value != "" 
				&& document.getElementById("comboCartera").value != ""){

			document.getElementById("op").value="exportar";
			
			document.forms[0].submit();
		}else{
			alert("Asigne Periodo y Cartera");
		}
		
	}
	
	function jsIdCobranza(periodoTxt){
		document.getElementById("periodoTxt").value =periodoTxt; 
	}

</script>
<title><bean:message key="titulo.cobranza" /></title>
</head>
<body onload="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<html:form method="POST" action="/HistoricoCobranza">
		
	<table width="50%" align="center" border="0" cellspacing="0" cellpadding="0">
		<tr>
    	<td>
    			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td class="Estilo3" align="left" id="error">
							<logic:messagesPresent>
								<html:messages id="error">
									<bean:write name="error" />
								</html:messages>
							</logic:messagesPresent>
						</td>
					</tr>
					<tr>
						<td class="mensaje" align="left" id="mesaje">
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
		
	<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	    <tr>
	      <td class="TitPrinc" align="center">Historico de Cierres en Cobranza</td>
	  	</tr>
 	</table>	
 	
 	<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
		<td width="9%" class="datos">
 				Periodo Cobranza:
 		</td>	
		<td class="datos">
          		<nested:text property="periodoTxt" size="5" readonly="true" styleId="periodoTxt" />
        </td>    
	    <td class="datos">
 				Cartera:
 		</td>
		<td> 					
		    <html:select property="comboCartera" styleId="comboCartera" > 
			<html:option value="---- Selecionar ----"></html:option>
			<html:optionsCollection property="carteraList" label="descripcion" value="idCartera"  />
			</html:select>
   		</td>
   		<td>
             <html:button property="btnSearch" value="exportar" styleClass="boton"  onclick="jsExportar();"/>
		</td>
 	</table>
 	
		<br/>
		<br/>
		
	  <center>
	  <table align="center" width="50%">
			
				<display:table name="historicoCarteraList" pagesize="10" id="row" class="EstiloFM" style="datosConFondo" 
        			   					   requestURI="/HistoricoCobranza.do" >

			    <display:column title="ID COBRANZA" headerClass="hd11" style="text-align: center; Width:10%">
			    <a href="javaScript:jsIdCobranza(${row.idCobranza})" ><nested:write name="row" property="idCobranza" /></a>
						
			    </display:column>

			    <display:column title="FECHA ENTRADA" headerClass="hd11" style="text-align: center; Width:10%">
						<nested:write name="row" property="fechaEntrada" />
			    </display:column>

			    <display:column title="FECHA SALIDA" headerClass="hd11" style="text-align: center; Width:10%">
						<nested:write name="row" property="fechaSalida" />
			    </display:column>

			    <display:column title="ESTATUS" headerClass="hd11" style="text-align: center; Width:10%">
						<nested:write name="row" property="activa" />
			    </display:column>
			    
				</display:table>
			
	  </table>
	  </center>

  		<nested:hidden property="op" styleId="op" />
  		
  </html:form>
</body>
</html>