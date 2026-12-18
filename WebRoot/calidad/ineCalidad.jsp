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
<script>

function jsGuardarDato(){
	document.getElementById("idProsOper").value;
	document.getElementById("op").value="guardar";
	document.forms[0].submit();
}

	window.onload = function(){ 	
		jsValidaNegativoFondo(frmCalidadIneForm.numeroIdentificacionF);
  	}
	
	
	function jsValidaNegativoFondo(obj){
	  var dato = document.getElementById('banderaColorCoincidenciasIdenti').value;
	  if(dato == "true"){
	      obj.style.backgroundColor = "#FFFF00";
	  }else if(dato == "false"){
		  obj.style.backgroundColor = "";
	  }
	  return;
	}
	
	
	 function jsConsultarDato(){
		document.getElementById("numeroIdentificacionF").value;
		document.getElementById("idProsOper").value;
		document.getElementById("op").value="consultar";
		document.forms[0].submit();
  	}
	


</script>

</head>
<body  onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/CalidadIneAction">
		  
		  
		  <table width="70%" border="0" cellspacing="0" cellpadding="0">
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
   
	   	<table align="center" width="70%" cellspacing="0" cellpadding="0" border="0">

	    	<tr>
				<td align="center" class="SubTit" colspan="2">
					Calidad de Datos
				</td>
			</tr>
	
		<tr>
											<td>
											<table>
											
											
											<tr>
											<td>
											<table>
											
												
											<tr>
												<td>
												- Tipo Identificación:
											      <html:select name="frmCalidadIneForm" property="comboDocumentos" styleId="comboDocumentos">
										            <html:option value="0">&nbsp;</html:option>
										            <html:optionsCollection name="frmCalidadIneForm" property="listaDocumentos" label="descripcion" value="clave"/>
										          </html:select>
										        <br>
										        </td>
											
											</tr>									
											<tr>
												<logic:equal name="frmCalidadIneForm" property="banderaColorCoincidenciasIdenti" value="true">	
													<td>
											         - Numero Identificacion Concidente: 
											         <html:text name="frmCalidadIneForm" property="numeroIdentificacionF" styleId="numeroIdentificacionF" maxlength="20" size="20" onkeypress="keyPressStr2(1);"/>
											        </td>	
										        </logic:equal>
										        <logic:equal name="frmCalidadIneForm" property="banderaColorCoincidenciasIdenti" value="false">	
													<td>
											         - Numero Identificacion: 
											         <html:text name="frmCalidadIneForm" property="numeroIdentificacionF" styleId="numeroIdentificacionF" maxlength="20" size="20" onkeypress="keyPressStr2(1);"/>
											        </td>	
												</logic:equal>
											</tr>
											
											<tr>
												<td>
										        	<html:button property="consultar" value="Buscar" styleClass="boton"  onclick="jsConsultarDato();"/>
										        </td>
											</tr>	
											
											<tr>
										        <td>
										        	<html:button property="consultar" value="Guardar" styleClass="boton"  onclick="jsGuardarDato();"/>
										        </td>
											</tr>		
											
											</table>
											</td>
											</tr>
											
											
											
											</table>
											</td>
											</tr>

	    </table>
   

   	<table align="center" width="50%">
			<display:table name="ListaIne" pagesize="10" id="row" class="EstiloFM" style="datosConFondo" 
	      			   					   requestURI="/CalidadDatosAction.do" >
		    <display:column title="Solicitud" headerClass="hd11" style="text-align: center; Width:10%" >
					<nested:write name="row" property="idProsOper" />
		    </display:column>
		    <display:column title="Estatus" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="estatus" />
		    </display:column>
		    		    <display:column title="Cliente" headerClass="hd11" style="text-align: center; Width:25%">
					<nested:write name="row" property="cliente" />
		    </display:column>  
		    <display:column title="Tipo" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="tipo" />
		    </display:column>  		      
		    <display:column title="Fecha" headerClass="hd11" style="text-align: center; Width:10%" >
					<nested:write name="row" property="fecha" formatKey="formato.fecha_tiempo" />
		    </display:column>   
		    <display:column title="Importe Operación" headerClass="hd11" style="text-align: center; Width:10%" >
					<nested:write name="row" property="montoFinanciado" format="$###,##0.00" />
		    </display:column>     
		    <display:column title="Importe Impagados" headerClass="hd11" style="text-align: center; Width:10%" >
					<nested:write name="row" property="saldosImpagados" format="$###,##0.00" />
		    </display:column>     		      
		    <display:column title="Numero Impagados" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="recibos" />
		    </display:column>     
		    <display:column title="Saldo Insoluto" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="insoluto" format="$###,##0.00" />
		    </display:column>     
		    <display:column title="Incidencias" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="incidencias" />
		    </display:column>   		
		    		
		    		      
			</display:table>
    </table>
   
   
   
   
   
   <nested:hidden   name="frmCalidadIneForm" property="op" />
   <nested:hidden   name="frmCalidadIneForm" property="idProsOper" styleId="idProsOper" />
   <nested:hidden   name="frmCalidadIneForm" property="banderaColorCoincidenciasIdenti" styleId="banderaColorCoincidenciasIdenti"/>
   
</html:form>
</body>
</html>
