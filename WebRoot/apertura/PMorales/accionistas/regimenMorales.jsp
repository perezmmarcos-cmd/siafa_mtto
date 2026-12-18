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


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 

<script type='text/javascript' src='<%=request.getContextPath()%>/scripts/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
  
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

function jsGuardarRegimen(){
			document.getElementById("op").value="regimenActualiza";
			document.getElementById("idProsOper").value;
			document.getElementById("idPersona").value;
			mostrarMascara();
			document.forms[0].submit();
}

function jsGuardarCargoPuesto(){
			document.getElementById("op").value="puestoActualiza";
			document.getElementById("idProsOper").value;
			document.getElementById("idPersona").value;
			mostrarMascara();
			document.forms[0].submit();
}


	function jsMuestrarCargoPuesto(){
		var elem = document.getElementById('dvPuestoCargo');
		if(document.getElementById('comboRegimen').value=='4'){
			elem.style.display="block";
		}else{
			elem.style.display="none";
		}
	}

</script>

</head>
<body onKeyDown="javascript:jsVerificarF5()" onLoad="iniciaMascara();jsMuestrarCargoPuesto();">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/RegimenMoralesAction">
		  <table width="100%" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td>
		        <table width="100%" height="30" border="0" cellspacing="0" cellpadding="0">
				<logic:messagesPresent>
					<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
				</logic:messagesPresent>
				<html:messages id="msg" message="true">
					<tr class="datos"><td><bean:write name="msg"/></td></tr>
				</html:messages>
		        </table>
		      </td>
		    </tr>
		   </table>
   
    <table align="center" width="100%" cellspacing="0" cellpadding="0" border="0">
	
		<tr>
			<td align="center" class="LabelRed" colspan="2">
				<nested:write name="frmRegimenMoralesForm" property="mensajeSalida"  />
			</td>
		</tr>
	
	
		<tr>
			<td align="center" class="SubTit" colspan="2">
				Regimen de Accionistas
			</td>
		</tr>
		
			<tr class="pestana" align="center">
			
            <td width="75" class="datos">Elejir Regimen: <br></td>
			<td>
				<html:select property="comboRegimen" styleId="comboRegimen">
				<html:option value="---- Selecionar ----"></html:option>
					<html:optionsCollection property="listaRegimen" label="descripcion" value="clave"  />
				</html:select>
			</td>
			</tr>
			
		   <tr>
		   <td>
		    <a href="#" type="button" class="boton" id="btnPrint" onclick="jsGuardarRegimen()" >Guardar</a>
			</td>  
 			</tr>			
			
	</table>			 

	<div id="dvPuestoCargo" style="display: none;">
    <table align="center" width="100%" cellspacing="0" cellpadding="0" border="0">
	
		<tr>
			<td align="center" class="SubTit" colspan="2">
				PROPIETARIO REAL POR CARGO O PUESTO
			</td>
		</tr>
		
			<tr class="pestana" align="center">
			
            <td width="75" class="datos">Elejir: <br></td>
			<td>
				<html:select property="comboCargoPuestoReal" styleId="comboCargoPuestoReal">
				<html:option value="---- Selecionar ----"></html:option>
					<html:optionsCollection property="listaCargoPuestoReal" label="descripcion" value="clave"  />
				</html:select>
			</td>
			</tr>
			
		   <tr>
		   <td>
		    <a href="#" type="button" class="boton" id="btnPrint" onclick="jsGuardarCargoPuesto()" >Guardar</a>
			</td>  
 			</tr>			
			
	</table>	
	</div>

	<nested:hidden name="frmRegimenMoralesForm" property="op" styleId="op" />
	<nested:hidden name="frmRegimenMoralesForm" property="idProsOper" styleId="idProsOper"/>
	<nested:hidden name="frmRegimenMoralesForm" property="idPersona" styleId="idPersona"/>
   
</html:form>
</div>
</body>
</html>
