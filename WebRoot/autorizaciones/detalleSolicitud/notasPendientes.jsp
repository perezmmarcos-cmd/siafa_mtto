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

function guardarNota() {
		if(document.getElementById("comboPendientes").value != ""){
			 document.getElementById("op").value = "Guardar";	
		  	 document.forms[0].submit();
			
		}else{
			alert('Favor de seleccionar una opcion.')
		}
	}



</script>

</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/NotasPendientesAction">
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

		
		 <table width="100%" border="0" align="center" >
				    <tr>
				    <td>
				    	
					    <table width="100%" align="center" >   
					 	<tr>
					 	<td class="SubTit" colspan="10">
					 	Notas Internas Pendientes
					 	</td>
					 	</tr>
						</table>
						
				 	</td>
				 	</tr>
		</table>


	<table width="100%" border="0" align="center">
			<tr>
			<td  class="input-upper-a" align="center">
				<nested:select property="comboPendientes" style="width:350px" styleId="comboPendientes" multiple="true" >
					<nested:optionsCollection property="fmatfCatNotasPendientesList"  label="descripcion" value="clave"/>
				</nested:select>
			</td>
			
			</tr>

			<tr>
			<td>
				OTROS:<textarea rows="2" cols="80" name="obs" onblur="trimTextBox(this);eliminarDobleEspacio(this);" ></textarea>
				
			</td>
				<td>
					<botonTag:imageLink img="save.png" action="Guardar" id="guardar" call="JavaScript:guardarNota();" page="pgAutorizacionesObservaciones" key="btnAutorizacionesObservacionesGuardar"  />
				</td>
			</tr>
			<tr>
				<td valign="top" align="center" colspan="2">
					<display:table name="observacionesForm.observacionesPerfilNotas"
						class="EstiloFM"  style="Width: 100%;"
						id="observ">
						<display:column title="Fecha" headerClass="hd11" style="Width:20s%; text-align: center;" >
							<nested:write property="fechaObservacion" name="observ" format="dd/MM/yyyy H:mm"/>
						</display:column>
						<display:column property="observacion" title="Notas" headerClass="hd11" style="Width:70%; text-align: center;" />
						<display:column property="usuario" title="Usuario" headerClass="hd11" style="Width:10%; text-align: center;"/>
						<display:column property="perfil" title="Perfil" headerClass="hd11" style="Width:10%; text-align: center;"/>
					</display:table>
				</td>
			</tr>
	
	</table>


   <html:hidden property="op" styleId="op" />
   <html:hidden property="idProsOper" styleId="idProsOper" />
   
</html:form>
</body>
</html>
