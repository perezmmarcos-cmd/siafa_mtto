<%@ page contentType="text/html; charset=iso-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-html.tld"  prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld"  prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
 %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
<title>:: FINANMADRID :: Apertura - Observaciones </title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
</head>
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsGuardar(){
  if (frmObservaciones.txtObservacion.value.length > 0){
	  jsSubmit('Alta');
  }
  else {
    alert('Debe Ingresar una Observación');
    return false;
  }
}
function jsSubmit(op) {	
	
	frmObservaciones.op.value = op;
	mostrarMascara();
	frmObservaciones.submit();
	
}

</script>
<body leftmargin="0" marginwidth="" class="GridItem" onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
		<html:form method="POST" action="/Observaciones">
		  <table width="95%" border="0" cellpadding="0" cellspacing="0" align="center">
		    <tr class="pestana" align="center">
				<td>
					<table width="100%">
						<tr>
							<td align="center" class="TitPrinc">
								Apertura de Credito
							</td>
						</tr>
					</table>
				</td>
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
			<tr><td height="10px"></td></tr>
		    <tr>
		      <td width="100%" class="SubTit" align="center">Listado de Observaciones</td>
		    </tr>
		    <tr>
		      <td width="100%" align="center">
		        <table width="70%"  border="0" align="center">
		          <tr>
		            <td width="25%" align="right" class="datos">Num. Solicitud:</td>
		            <td width="5%">&nbsp;</td>
		            <td width="70%" align="left" height="19">
		              <nested:text name="frmObservaciones" property="solicitud.idProsOper" styleId="solicitud.idProsOper" readonly="true"/>
		            </td>
		      	  </tr>
		          <tr>
		            <td width="25%" align="right" class="datos">Cliente:</td>
		            <td width="5%">&nbsp;</td>
		        	<td width="70%" align="left" height="19">
		        	  <nested:text name="frmObservaciones" property="cliente.nombreCompletoN" styleId="cliente.nombreCompletoN" size="70" readonly="true"/>
		        	</td>
		      	  </tr>
		      	  <tr>
		            <td width="25%" align="right" class="datos">Ingresar Observacion: </td>
		            <td width="5%">&nbsp;</td>
		            <td width="70%" align="left">
		              <html:textarea name="frmObservaciones" property="txtObservacion" styleId="txtObservacion" rows="5" cols="80" onkeypress="keyPressStr2(1);"></html:textarea>
		            </td>
		      	  </tr>
		        </table>
		      </td>
		    </tr>
		    <tr>
		      <td width="100%" align="center">
		        <table width="100%">
		          <tr>
		            <td width="88%" align="right">
		              <a href="#" type="button" class="boton" id="btnGuardar" onclick="jsGuardar()">Guardar</a>
		            </td>
		            <td width="11%" align="right">
		              <a href="#" type="button" class="boton" id="btnRegresar" onclick="jsSubmit('Limpiar')">Regresar</a>
		            </td>
		          </tr>
		        </table>
		      </td>
		    </tr>
		    <tr>
		      <td width="100%" align="center">&nbsp;</td>
		    </tr>
		    <tr>
		      <td width="100%" align="center">
		      	<display:table name="frmObservaciones.observacionesList"  id="row" pagesize="10" class="EstiloFM"
								requestURI="Observaciones.do" >
						<display:column title="Fecha" headerClass="hd1" style="width:130px;" >
								<nested:write name="row" property="fechaObservacion" formatKey="formato.fecha_tiempo"/> 
						</display:column>		
						<display:column title="Observación" headerClass="hd1" style="width:600px;">
								<nested:write name="row" property="observacion" /> 
						</display:column>	
						<display:column title="Usuario" headerClass="hd1" style="width:150px;">
								<nested:write name="row" property="usuario" /> 
						</display:column>
						
				</display:table>
		      </td>
		    </tr>
		    
		    
		    <tr>
		      <td width="100%" align="center">
		      	<display:table name="frmObservaciones.observacionesPendientesList"  id="row" pagesize="10" class="EstiloFM"
								requestURI="Observaciones.do" >
						<display:column title="Fecha" headerClass="hd1" style="width:130px;" >
								<nested:write name="row" property="fechaObservacion" formatKey="formato.fecha_tiempo"/> 
						</display:column>		
						<display:column title="Para Pago Cumplir con:" headerClass="hd1" style="width:600px;">
								<nested:write name="row" property="observacion" /> 
						</display:column>	
						<display:column title="Usuario" headerClass="hd1" style="width:150px;">
								<nested:write name="row" property="usuario" /> 
						</display:column>
						
				</display:table>
		      </td>
		    </tr>
		    
		  </table>
		  <nested:hidden name="frmObservaciones" property="op" styleId="op"/>
		  <nested:hidden name="frmObservaciones" property="solicitud.estatusId" styleId="solicitud.estatusId"/>
		  <nested:hidden name="frmObservaciones" property="cliente.idPersona" styleId="cliente.idPersona"/>
		  <nested:hidden name="frmObservaciones" property="cliente.tipoPersona" styleId="cliente.tipoPersona"/>
		  <nested:hidden name="frmObservaciones" property="cliente.nombre" styleId="cliente.nombre"/>
		  <nested:hidden name="frmObservaciones" property="cliente.paterno" styleId="cliente.paterno"/>
		  <nested:hidden name="frmObservaciones" property="cliente.materno" styleId="cliente.materno"/>
		</html:form>
	</div>
</body>
</html:html>
