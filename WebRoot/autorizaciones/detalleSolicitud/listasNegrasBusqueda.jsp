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
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>



<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html>
<head>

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

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/scoring.js'></script>



<script>

function jsVerificarF5(){
	var tecla=window.event.keyCode;
	
	if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
	}
}

function jsConsultar() {
	
	document.getElementById("op").value = "consultarListasNegras";
	mostrarMascara();
	document.forms[0].submit();
}

function jsGuardar() {
	
	if(document.getElementById("comboPresuntamente").value == "---- Selecionar ----"){
		alert("ingrese dato de documento presuntamente alterado");
	}else{
		document.getElementById("op").value = "guardarIncidencias";
		mostrarMascara();
		document.forms[0].submit();
	}
	
}

function jsEliminarDeListasNegras(idListas) {
		document.getElementById("op").value = "eliminar";
		document.getElementById("idListasNegras").value = idListas;
		mostrarMascara();
		document.forms[0].submit();
}


</script>

</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/ListasNegrasBusquedaAction">
		 
		  <table >
		    <tr>
		      <td>
		        <table >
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

		  <table  >
		    <tr>
		      <td class="LabelRed">
		        <bean:write name="siafaForm" property="mensaje"  />
		      </td>
		    </tr>
		   </table>
		
	 <table>
				<tr>
				<td>
					
					<table >   
					<tr>
					<td class="SubTit" >
					...........................................................
					Busqueda de Listas Negras
					...........................................................
					</td>
					</tr>
					</table>
					
				</td>
				</tr>
	</table>

	<table>
				<tr>
				<td>
					
					<table >   
					<tr>
					<td class="LabelAzul" >
					* Consulta las coincidencias por RFC y NOMBRE de la solicitud contra la base de LISTAS NEGRAS
					</td>
					</tr>
					</table>
					
				</td>
				</tr>
	
	
			<tr>
			<td class= "datos">
				Consultar Coincidencias:
		    </td>
			<td>
			<table>
			<tr>
			<td>
			<botonTag:boton action="ListasNegras" id="btnEstudioSocio" call='JavaScript:jsConsultar();' page="pgDetalleOpera" key="btnPld" name="autorizacionesHomeForm" />
			</td>
			</tr>
			</table>
			</td>
			</tr>
	</table>
	
	<table>
			<tr>
			<td>
			<table>
			<tr>
			<td>
            <display:table name="siafaForm.listasNegrasCoincidencias" pagesize="1000" id="row" class="EstiloFM" requestURI="/ListasNegrasBusquedaAction.do?op=init" >

							   <display:column title="Solicitud" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="idProsOper" />
							    </display:column>
							    <display:column title="Estatus" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="estatus" />
							    </display:column>
							    <display:column title="Rfc" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="rfc" />
							    </display:column>							    
							    <display:column title="Nombre" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="nombre" />
							    </display:column>							    
							    <display:column title="Paterno" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="paterno" />
							    </display:column>	
							    <display:column title="Materno" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="materno" />
							    </display:column>
							    <display:column title="Busqueda" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="tipoBusqueda" />
							    </display:column>
							    <display:column title="Rol" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="rol" />
							    </display:column>							    
							       
			</display:table>
            </td>
			</tr>
			</table>
			</td>
			</tr>
	</table>
	
	
	
	<table>
			<tr>
			<td>
				
				<table >   
				<tr>
				<td class="SubTit" >
				......................................
				Ingresar Cancelados o Rechazados en LISTAS NEGRAS
				......................................
				</td>
				</tr>
				</table>
			</td>
			</tr>
			
			<tr>
				<td>
					<table>   
					<tr>
					<td class="LabelAzul" >
					* Se podra ingresar a listas negras cuando se muestre la confirmacion en color VERDE
					</td>
					</tr>
					</table>
					
				</td>
			</tr>
			
			
			
			<tr>
			<td>
				
				<table>   
				<tr>
				<td class="LabelVerde" >
				<nested:write name="siafaForm" property="mensajeDetermina"  />
				</td>
				</tr>
				</table>
				
			</td>
			</tr>
			<tr>
			<td>
				
				<table>   
				<tr>
				<td class="LabelRed" >
				<nested:write name="siafaForm" property="mensajeListasNegras"  />
				</td>
				</tr>
				</table>
				
			</td>
			</tr>
			
	</table>
	
	<table >
		<tr>
			<td class= "datos">
				Rol:
		   </td>
			<td class="datos">
				<nested:select name="siafaForm" property="comboRol" > 
								<html:option value="1">TITULAR</html:option>
								<html:option value="2">AVAL</html:option>
				</nested:select></td></tr>
			
		
		<tr>
			<td class= "datos">
				Documento Presuntamente alterado:
		   </td>
		   <td>
				<nested:select name="siafaForm" property="comboPresuntamente" >
					<html:option value="---- Selecionar ----"></html:option>
					<html:optionsCollection property="listaPresuntamente" label="descripcion" value="clave" />
				</nested:select>
		   </td>
 		</tr>
		<tr>
			<td class= "datos">
				Institucion bancaria:
		   </td>
		   <td>
				<nested:textarea name="siafaForm" property="institucionBancaria" styleId="institucionBancaria" cols="70" rows="3" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
		   </td>
 		</tr>
		<tr>
			<td class= "datos">
				Identificacion:
		   </td>
		   <td>
				<nested:textarea name="siafaForm" property="identificacion"  cols="70" rows="3" styleId="identificacion" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);"  />
		   </td>
 		</tr>
		<tr>
			<td class= "datos">
				Comprobante de ingresos nomina:
		   </td>
		   <td>
				<nested:textarea name="siafaForm" property="comprobanteIngresos"  cols="70" rows="3" styleId="comprobanteIngresos" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
		   </td>
 		</tr>				
		<tr>
			<td class= "datos">
				Comprobante de domicilio:
		   </td>
		   <td>
				<nested:textarea name="siafaForm" property="comprobanteDomicilio"  cols="70" rows="3" styleId="comprobanteDomicilio" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
		   </td>
 		</tr>	
		<tr>
		   <td class= "datos">
				Estudio o visita inconsistencia de documentos:
		   </td>
		   <td>
				<nested:textarea name="siafaForm" property="estudioVisita"  cols="70" rows="3" styleId="estudioVisita" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
		   </td>
 		</tr>	
 		<tr>
		   <td class= "datos">
				Comentarios relevantes de inconsistencias:
		   </td>
		   <td>
				<nested:textarea name="siafaForm" property="comentariosRelevantes"  cols="70" rows="3" styleId="comentariosRelevantes" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
		   </td>
 		</tr>	
		<tr>
			<td>
				<botonTag:boton action="Guardar" id="btnEstudioSocio" call='JavaScript:jsGuardar();' page="pgDetalleOpera" key="btnPld" name="autorizacionesHomeForm" />
			</td>
		</tr>
	</table>
	
	<table>
			<tr>
			<td>
            <display:table name="siafaForm.listasNegrasEdicion" pagesize="1000" id="row" class="EstiloFM" requestURI="/ListasNegrasBusquedaAction.do?op=init" >

							   <display:column title="Solicitud" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="prospectoOperaciones.idProsOper" />
							    </display:column>
							    
							    <display:column title="Tipo Carga" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="fmafCatCargaListasNegras.descripcion" />
							    </display:column>
							    
							    <display:column title="Rfc" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="rfc" />
							    </display:column>	
							    <display:column title="Nombre" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="nombre" />
							    </display:column>	
							    <display:column title="Paterno" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="paterno" />
							    </display:column>	
							    <display:column title="Materno" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="materno" />
							    </display:column>	
							     
							    <display:column title="Rol" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="catRoles.descripcion" />
							    </display:column>
							    <display:column title="Remover" headerClass="hd11" style="text-align: center; Width:10%">
							    	<a href="javaScript:jsEliminarDeListasNegras(${row.idListasNegras})">
										<img src="<%=request.getContextPath()%>/media/images/eliminar.png" width="18" height="17">
									</a>
							    </display:column>						    
							       
			</display:table>
            </td>
			</tr>
	
	</table>
	
   <html:hidden name="siafaForm" property="op" styleId="op" />
   <html:hidden name="siafaForm" property="idProsOper" styleId="idProsOper" />
   <html:hidden name="siafaForm" property="idListasNegras" styleId="idListasNegras" />
   
</html:form>
</div>
</body>
</html>
