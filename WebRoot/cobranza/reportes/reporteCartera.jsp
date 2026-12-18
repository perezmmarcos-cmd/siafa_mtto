<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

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
<title>:: FINANMADRID :: Factura</title>

<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/procesosActivos.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>


<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function generarReporte(){
	if(document.getElementById('tipoReporte').checked == true && document.getElementById('infoReporte').checked == true) {
		alert("Selecciona solo una opcion del Reporte a Generar");
		
	} else if(document.getElementById('tipoReporte').checked == false && document.getElementById('infoReporte').checked == false) {
		alert("Selecciona alguna opcion del Reporte a Generar");
		
	} else if(document.getElementById("periodo").value == "") {
		alert("Ingrese el periodo  correspondiente");
		
	} else {
		document.getElementById("op").value="generarArchivo";
		document.getElementById("subOp").value="reporteCobranza";
		document.getElementById("periodo").value=document.getElementById("periodo").value;
		document.forms[0].submit();
	}
}

function onClickCartera(){
	var idCartera =document.getElementById("idCartera").value;
	cobranza.getEmpsCarte(idCartera,fillEmpresa);
}

function onClickEmpres(){
	var idEmpresa =document.getElementById("idEmpresa").value;
	cobranza.getCobraEmp(idEmpresa,fillCobrador);
}

function fillEmpresa(list){
		dwr.util.removeAllOptions("idEmpresa", list);
		dwr.util.removeAllOptions("idCobrador", list);
		dwr.util.addOptions("idEmpresa",list,"valor","nombre");
}

function fillCobrador(list){
		dwr.util.removeAllOptions("idCobrador", list);
		dwr.util.addOptions("idCobrador",list,"valor","nombre");
}		
function jsIdCobranza(idCobranza){
	document.getElementById("periodo").value =idCobranza; 
}
</script>
</head>

<body leftmargin="0" marginwidth="" class="GridItem" onload="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
<botonTag:maskCobran/>

  		
<div id="divBody">
<html:form method="POST" action="CobranzaDataXLS" >
  <table align="center" width="95%" >  			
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

	<tr>
		<td colspan="2 width="100%">
			<div id="" >
				<table width="100%">
		    <tr>
		      <td class="TitPrinc" align="center"><bean:message key="titulo.ReportesCobranza" /></td>
		  	</tr>
					<tr>
						<td width="100%">
								<br>
							<table width="61%" border="0" cellpadding="0" cellspacing="0">
			  					<tr> 
			  			<td width="9%" nowrap="nowrap">
			    				Periodo:
			    		</td>		
 						<td>
						<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
				 	  		   <tr>
				            	<td width="91%">
				            		<html:text property="periodo" size="5" readonly="true" styleId="txtPeriodo" />
				               </td>                        
					           </tr>
				        
					    </table>
					    </td>
			    					<td width="9%" nowrap="nowrap">
			    						Cartera:
			    					</td>
			    					<td width="42%" nowrap="nowrap"> 
			    						
			    							<html:select property="tipoCartera"   styleId="idCartera" onchange="onClickCartera();">			    							
			    								<html:option value="0"><bean:message key="msg.seleccione"/></html:option>
			    								<logic:present name="carteras">
			        							<html:optionsCollection name="carteras" value="idCartera" label="descripcion"/>
			        							</logic:present>
			      							</html:select>
			      						
			      					 </td>
			      					 <td width="9%" nowrap="nowrap">Empresa Cobranza:</td>
		  								<td nowrap="nowrap">
		  									<html:select property="idEmpresa" styleId="idEmpresa" onchange="onClickEmpres();">		  									
		  									</html:select>
		  							</td>
		  							<td width="9%" nowrap="nowrap">Cobrador:</td>
		  							<td nowrap="nowrap">
		  								<html:select property="idCobrador" styleId="idCobrador" >		  									
		  								</html:select>
		  							</td>

							
								<td  nowrap="nowrap">Reporte a Generar:</td>
					             	
					             			
					             					<td nowrap="nowrap">
					             						<html:checkbox property="tipoReporte"  styleId="todos" >Concentrado &nbsp;&nbsp;</html:checkbox>
					             					</td>					             					
					             			
					             		
					             		<td nowrap="nowrap">
					             						<html:checkbox property="infoReporte"  styleId="todos" >Datos &nbsp;&nbsp;</html:checkbox>
					             					</td>
					             					<td width="10"> 	
					             						<botonTag:boton action="Generar" id="btnClasificacion" call="generarReporte();" proceso="3" name="frmBase" />								
					             					</td>
					             	</tr>
						</table>
						</td>
					</tr>
					
						
</table>

		<table width="50%" align="center">
						             	<tr>
							            <td>
			     <display:table
									    id="identificador"
									    pagesize="10" 
										name="frmCobranzaReporte.listaHistorico" 
										requestURI="/CobranzaDataXLS.do?op=init"
										style="Width: 100%;"
										>	
									    <display:column title="Periodo"  style="text-align: center; Width:10%">
									    
									    <a href="javaScript:jsIdCobranza(${identificador.idCobranza})" ><nested:write name="identificador" property="idCobranza" /></a>
									   	
									    </display:column>
										<display:column title="Fecha Entrada"  style="text-align: center; Width:50%">
									    	<nested:write name="identificador" property="fechaEntrada" format="dd/MM/yyyy"/>
									    </display:column>
									    <display:column title="Fecha Salida" style="text-align: center; Width:50%">
									    	<nested:write name="identificador" property="fechaSalida" format="dd/MM/yyyy"/>
									    </display:column>
										<display:column title="Activa" style="text-align: center; Width:35%">
									    	<nested:write name="identificador" property="activa" />
									    </display:column>
				 </display:table>
							             	</td>
							             	</tr>
		</table>


<div id="ventana1"></div>

<html:hidden property="periodo" styleId="periodo"/>
<html:hidden property="op" styleId="op"/>
<html:hidden property="subOp" styleId="subOp"/>
</html:form>
</div>
</body>
</html>

