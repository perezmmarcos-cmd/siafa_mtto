<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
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

function jsGuardar(){
	if(!confirm("Desea Cambiar estatus de la solicitud ? ")){
		return;
	}
	if(document.getElementById("usuario").value == "" || document.getElementById("password").value == ""  || document.getElementById("comboEstatus").value == "---- Seleccionar ----" ){
		alert("Ingresar usuario, password y estatus");
	}else{
		
		if(document.getElementById("comboEstatus").value == "4"){
			document.getElementById("op").value="guardarEstatus";
			mostrarMascara();
			document.forms[0].submit();
		}else if(document.getElementById("comboEstatus").value == "16"){
			document.getElementById("op").value="eliminarVinculo";
			mostrarMascara();
			document.forms[0].submit();
		}
		
	}

}


</script>
</head>
<body onLoad="iniciaMascara();"  onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">

<html:form method="POST" action="/CobranzaAutorizacionAction" enctype="multipart/form-data">
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
  	<tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center">Autorización Reestructura</td>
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
			<tr>
				<td class="mensaje" align="left">
							<bean:write name="siafaForm" property="mensajeAutorizacion" />
				</td>
			</tr>
			<tr>
				<td class="mensaje" align="left">
							<bean:write name="siafaForm" property="estatus" />
				</td>
			</tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <br>
  
  
   <table width="100%" border="0">
				<tr>
				<td align="left">
				  <table border="0">
				  
					
					
						<tr>
						<td>
						<table border="0" cellspacing="0" cellpadding="0"> 
						<tr>
							<td align="right" width="100px" class="datosNumero">
														<html:select property="comboEstatus" styleId="comboEstatus">
														<html:option value="---- Seleccionar ----"></html:option>
														<html:optionsCollection property="listaEstatus" label="descripcion" value="clave"  />
														</html:select>
							</td>
						</tr>
						
						</table>
						</td>
					    </tr>
					    
	    				<tr>
						<td>
						<table>
							<tr>
							<td  class="datos3"> Usuario: </td>
							<td class="input-upper">
								<nested:text name="siafaForm" property="usuario" styleId="usuario"/><span class="Estilo3">*</span>
							</td>
							</tr>
							
							<tr>
							<td  class="datos3">  Password:</td>
							<td class="input-upper-a">
								<nested:password name="siafaForm" property="password" styleId="password"/><span class="Estilo3">*</span>
							</td>
							</tr>
							
							<tr>
							<td>
								<a href="#" type="button" class="boton" id="btnAceptar" onclick="javaScript:jsGuardar();">aceptar</a>
							</td>
							</tr>
						</table>
						</td>
						</tr>
					    
					    
					    
				<tr>

				</tr>
					
					<tr>
					<td>				

					</td>
					</tr>
					
					
					
					
					
					
					
				</table>
			</td>
		</tr>
	</table> 
	
	 
	 

  <html:hidden name="siafaForm" property="op" styleId="op"/>
  <html:hidden name="siafaForm" property="idProsOper" styleId="idProsOper"/>
  <html:hidden name="siafaForm" property="solicitudNuevo" styleId="solicitudNuevo"/>
  
  <html:hidden name="siafaForm" property="usuario" styleId="usuario"/>
  <html:hidden name="siafaForm" property="password" styleId="password"/>
  <html:hidden name="siafaForm" property="comboEstatus" styleId="comboEstatus"/>
  
  
</html:form>
</div>

</body>
</html>
