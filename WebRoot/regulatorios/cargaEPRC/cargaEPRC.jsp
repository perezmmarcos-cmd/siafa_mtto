<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/fm-1.0.0.js"></script> 	
<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsCargaEstimativa(){
		document.getElementById("Msjs").innerHTML = " ";
		document.getElementById("op").value="cargaEPRC";
		
		var nFile = document.getElementById("theFileErp").value;
		var extension = (/[.]/.exec(nFile)) ? /[^.]+$/.exec(nFile) : undefined;
		
		document.getElementById("ext").value = extension;
		document.forms[0].submit();
	}
</script>
</head>
<body onload="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
<div id="divMascara" style="width:100%; height:100%;position: absolute; top:0; left:0;text-align:center;opacity:0.5;filter:alpha(opacity=50); background-color: #000000;">
	<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0">
		<tr>
			<td valign="middle" align="center">
				<table border="0" cellpadding="0" cellspacing="0">
					<tr><td><img src="<%=request.getContextPath()%>/images/Ventana_procesando.gif"></td></tr>
					<tr><td align="left"><font class="textSub">Cargando página...</font></td></tr>
				</table>
			</td>
		</tr>
	</table>
</div>
<div id="divBody">
<html:form method="POST" action="/CargaEPRC" enctype="multipart/form-data">
<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr> 
		<td> 
  		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
  	  		<tr>
  	    		<td class="TitPrinc"><CENTER>CARGA DE ESTIMACIÓN PREVENTIVA DE RIESGOS CREDITICIOS</CENTER></td>
	  		</tr>
	  	</table>
	  	</td>
	</tr>
	
	<tr><td>
		<table width="50%" border="0" align="center">
		<tr>
	  	 	<td class="datos" height="20"><DIV id="Msjs"><bean:write name="frmCargaEPRC" property="msj"/></DIV></td>
	  	</tr>
		</table>
	</td></tr>
	
	<tr><td>
		<table width="50%" border="0" align="center">
		<tr><td class="SubTit" colspan="4">Carga de Archivo</td></tr>
			 <tr>
				<td class="datos" align="center">
					&nbsp; Tipo Cartera: &nbsp; &nbsp;
					<html:select name="frmCargaEPRC" property="tipoCartera" >
						<html:optionsCollection name="frmCargaEPRC" property="cboTiposCartera" label="nombre" value="valor"/>
					</html:select>
					&nbsp; &nbsp; Periodo: &nbsp; &nbsp;
					<html:select name="frmCargaEPRC" property="periodo" styleId="periodo" styleClass="input-upper">
						<html:optionsCollection property="cmbPeriodo" label="descripcion" value="clave" />
					</html:select>
				  	&nbsp; &nbsp; Propietario: &nbsp; &nbsp;
				  	<html:select name="frmCargaEPRC" property="propietarioCarga">
						<html:optionsCollection name="frmCargaEPRC" property="cboPropietarioCarga" label="nombre" value="valor"/>
					</html:select>
				</td>
		      </tr>
		      <tr>   
		          <td class="datos" align="center" colspan="3">
					 &nbsp; <html:file property="theFileErp" styleId="theFileErp" size="83" styleClass="datosTxtEntrada" />
				  </td>
			  </tr>
			  <tr>
				 <td class="datos" align="center" colspan="3">
				  	  <html:button property="btnCrg" value="Carga EPRC" styleClass="boton" onclick="jsCargaEstimativa()"/>  
				  </td>
			  </tr>
		</table>
	</td></tr>
 </table>
 		<nested:hidden name="frmCargaEPRC" property="op" styleId="op" />
 		<nested:hidden name="frmCargaEPRC" property="ext" styleId="ext" />
</html:form>
</div>
</body>
</html>