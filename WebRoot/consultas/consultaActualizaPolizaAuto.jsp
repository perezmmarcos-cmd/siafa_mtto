<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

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
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsActualizaPolizaAuto(){
	
	if(document.getElementById("fechaPolizaAuto").value == "" || document.getElementById("fechaPolizaAuto").value == null ){
		alert("Ingrese una fecha...");
	}else{
		document.getElementById("idProsOper");
		document.getElementById("fechaPolizaAuto");
		document.getElementById("op").value="actualizar";
		mostrarMascara();
		document.forms[0].submit();
	}
}

function jsActualizaPoliza(){
	if(document.getElementById("poliza").value == "" || document.getElementById("poliza").value == null ){
		alert("Ingrese una poliza...");
	}else{
		document.getElementById("idProsOper");
		document.getElementById("poliza");
		document.getElementById("op").value="actualizarPoliza";
		mostrarMascara();
		document.forms[0].submit();
	}
}


function jsActualizaAseguradora(){
		document.getElementById("idProsOper");
		document.getElementById("comboAseguradoras");
		document.getElementById("op").value="actualizarAseguradora";
		mostrarMascara();
		document.forms[0].submit();
}

function jsActualizaPrimasAuto (){
	document.getElementById("op").value="actualizarPrimasAuto";
	mostrarMascara();
	document.forms[0].submit();
}

function jsActualizaBroker(){
		document.getElementById("idProsOper");
		document.getElementById("comboBrokerExterno");
		document.getElementById("op").value="actualizarBroker";
		mostrarMascara();
		document.forms[0].submit();
}


function jsActualizaOrigen(){
		document.getElementById("idProsOper");
		document.getElementById("comboOrigenExterno");
		document.getElementById("op").value="actualizarOrigen";
		mostrarMascara();
		document.forms[0].submit();
}



</script >
</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">

<html:form method="POST" action="/ConsultaActualizaPolizaAutoAction" >
  		<table width="100%">
		    <tr>
		      <td>
		        <table width="100%">
		          <tr>
		            <td class="TitPrinc">Actualizacion Vigencia Poliza Seguro Auto</td>
		          </tr>
		        </table>
		      </td>      
		    </tr>
  	   </table>
  	   
  	   <table width="100%">
		    <tr>
		      <td>
		        <table width="100%" border="0">
		          <tr>
		            <td class="datos">Fecha para Vigencia Seguro Auto:</td>
		            
		            		<td>
				              <html:text name="frmConsultaActualizaPolizaAutoForm" property="fechaPolizaAuto" styleId="fechaPolizaAuto" readonly="true" styleClass="datosTxtEntrada" />
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaPolizaAuto",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario1"});
				                </script>
				            </td>
		            
		            <td><html:button property="" value="Actualizar" title="Actualizar"  styleClass="boton" onclick="jsActualizaPolizaAuto();"></html:button></td>
		          </tr>
		          <tr>
		          <td class="datos">
		          <bean:write name="frmConsultaActualizaPolizaAutoForm" property="mensajeActualizaPolizaAuto"/>
		          </td>
		          </tr>
		        </table>
		      </td>      
		    </tr>
  	   </table>
  	   
  	  <table width="100%">
		    <tr>
		      <td>
		        <table width="100%">
		          <tr>
		            <td class="TitPrinc">Actualizacion Poliza Auto</td>
		          </tr>
		        </table>
		      </td>      
		    </tr>
  	   </table>
  	   
  	   
  	  <table width="100%">
		    <tr>
		      <td>
		        <table width="100%" border="0">
		          <tr>
		            <td class="datos">Poliza Auto:</td>
		            		<td>
		            		  <nested:text property="poliza" styleId="poliza" size="20" maxlength="20"></nested:text>
				            </td>
		            <td><html:button property="" value="Actualizar" title="Actualizar"  styleClass="boton" onclick="jsActualizaPoliza();"></html:button></td>
		          </tr>
		          <tr>
		          <td class="datos">
		          <bean:write name="frmConsultaActualizaPolizaAutoForm" property="mensajeActualizaPolizaAuto"/>
		          </td>
		          </tr>
		        </table>
		      </td>      
		    </tr>
  	   </table>
  	   
  	   <logic:equal name="frmConsultaActualizaPolizaAutoForm" property="activaMensajeInternos" value="true">
  	    <table width="100%" align="center">
		    <tr>
		      <td>
		        <table width="100%">
		          <tr>
		           <td class="datos">
		           <html:textarea readonly="true" property="origenBrokerAseguradoraParaInternos" rows="5" cols="80" style="background-color: lightgray;"/>
		          </td>
		          </tr>
		        </table>
		      </td>      
		    </tr>
  	   </table>
  	   </logic:equal>
  	   
  	 <table width="100%">
		    <tr>
		      <td>
		        <table width="100%">
		          <tr>
		            <td class="TitPrinc">Origen Externo</td>
		          </tr>
		        </table>
		      </td>      
		    </tr>
  	   </table>
  	   
  	   
  	  <table width="100%">
		    <tr>
		      <td>
		        <table width="100%" border="0">
		          <tr>
		                            <td width="75" class="datos">Origen: <br></td>
									<td>
										<html:select property="comboOrigenExterno" styleId="comboOrigenExterno">
										<html:option key="seleccionar" value="0"></html:option>
										<html:optionsCollection property="listaOrigenExterno" label="descripcion" value="clave"  />
										</html:select>
									</td>
		          <td><html:button property="" value="Actualizar" title="Actualizar"  styleClass="boton" onclick="jsActualizaOrigen();"></html:button></td>
		          </tr>
		          <tr>
		          <td class="datos">
		          <bean:write name="frmConsultaActualizaPolizaAutoForm" property="mensajeActualizaOrigen"/>
		          </td>
		          </tr>
		        </table>
		      </td>      
		    </tr>
  	   </table>
  	   
  	   
  	   <table width="100%">
		    <tr>
		      <td>
		        <table width="100%">
		          <tr>
		            <td class="TitPrinc">Broker Externo</td>
		          </tr>
		        </table>
		      </td>      
		    </tr>
  	   </table>
  	   
  	   
  	  <table width="100%">
		    <tr>
		      <td>
		        <table width="100%" border="0">
		          <tr>
		                            <td width="75" class="datos">Broker: <br></td>
									<td>
										<html:select property="comboBrokerExterno" styleId="comboBrokerExterno">
										<html:option key="seleccionar" value="0"></html:option>
										<html:optionsCollection property="listaBrokerExterno" label="descripcion" value="clave"  />
										</html:select>
									</td>
				  <td><html:button property="" value="Actualizar" title="Actualizar"  styleClass="boton" onclick="jsActualizaBroker();"></html:button></td>
				  </tr>
		          <tr>
		          <td class="datos">
		          <bean:write name="frmConsultaActualizaPolizaAutoForm" property="mensajeActualizaBroker"/>
		          </td>
		          </tr>
		        </table>
		      </td>      
		    </tr>
  	   </table>
  	   
  	   <table width="100%">
		    <tr>
		      <td>
		        <table width="100%">
		          <tr>
		            <td class="TitPrinc">Aseguradora Externo</td>
		          </tr>
		        </table>
		      </td>      
		    </tr>
  	   </table>
  	   
  	   
  	  <table width="100%">
		    <tr>
		      <td>
		        <table width="100%" border="0">
		          <tr>
		                            <td width="75" class="datos">Aseguradora: <br></td>
									<td>
										<html:select property="comboAseguradoras" styleId="comboAseguradoras">
										<html:option key="seleccionar" value="0"></html:option>
										<html:optionsCollection property="listaAseguradoras" label="descripcion" value="clave"  />
										</html:select>
									</td>
				  <td><html:button property="" value="Actualizar" title="Actualizar"  styleClass="boton" onclick="jsActualizaAseguradora();"></html:button></td>
				  </tr>
		          <tr>
		          <td class="datos">
		          <bean:write name="frmConsultaActualizaPolizaAutoForm" property="mensajeActualizaAseguradora"/>
		          </td>
		          </tr>
		        </table>
		      </td>      
		    </tr>
  	   </table>
  	   
  	   
  	   <table width="100%">
		    <tr>
		      <td>
		        <table width="100%">
		          <tr>
		            <td class="TitPrinc">Desglose primas seguro externo</td>
		          </tr>
		        </table>
		      </td>      
		    </tr>
  	   </table>


			<table width="100%">
				<tr>
					<td>
						<table width="100%" border="0">
							<tr>
								<td width="30%" class="datos">Prima Neta:</td>
								<td width="30%"><html:text property="primaNetaExterno"
										onkeypress="return KeyPressNum2(9,2,this)" /></td>
								<td width="40%" class="datos"><br></td>
							</tr>
							<tr>
								<td width="30%" class="datos">IVA Prima Neta:</td>
								<td width="30%"><html:text property="ivaPrimaExterno"
									onkeypress="return KeyPressNum2(9,2,this)" /></td>
								<td width="40%" class="datos"><br></td>
							</tr>
							<tr>
								<td width="30%" class="datos">Derecho de Poliza:</td>
								<td width="30%"><html:text property="derechoPolExterno"
										onkeypress="return KeyPressNum2(9,2,this)" /></td>
								<td width="40%" class="datos">
									<html:button property="" value="Actualizar" title="Actualizar"  styleClass="boton" onclick="jsActualizaPrimasAuto();"></html:button>
									</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>




			<nested:hidden name="frmConsultaActualizaPolizaAutoForm" property="idProsOper" styleId="idProsOper" />
  	   <nested:hidden name="frmConsultaActualizaPolizaAutoForm" property="op" styleId="op" />
</html:form>
</div>
</body>
</html>