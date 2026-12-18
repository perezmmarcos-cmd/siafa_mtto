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

function jsLimpiar(){
	document.getElementById("fechaCreacionInicio").value= "";
	document.getElementById("fechaCreacionFinal").value= "";
	document.getElementById("nombreArchivoEntrada").value= "";
	document.getElementById("mensajeExitoCarga").value= "";
	
}
function jsMuestraError(idCargaArchivo, nombreArchivo){
	var url = "<%=request.getContextPath()%>/consultaErroresCargaArchivos.do?";
		url += "op=Listar";
        url += "&idCargaArchivo=" + idCargaArchivo;
        url +="&nombreArchivoEntrada=" + nombreArchivo;
  	window.open(url,"", "menubar=NO,resizable=NO,toolbar=NO,location=NO,width=600,height=550");
	
}

function jsGuardar(){
	document.getElementById("op").value="bitacoraArchivo";
	var res= "";
	res = document.getElementById("validaPeriodo").value+"";
	
	document.forms[0].submit();
			
	if(res=="true"){
		mostrarMascara();
		document.forms[0].submit();
	}else{
		alert("En perido de cierre no se pueden realizar renovaciones de seguros");
		return;
	}
}

function jsGuardarRetro(){
	document.getElementById("op").value="bitacoraArchivoRetro";
	document.forms[0].submit();
}

function jsConsultar(){
	document.getElementById("op").value="consultarArchivo";
	mostrarMascara();
	document.forms[0].submit();
}

function jsEnvioConsultas(nombreArchivo){
	document.getElementById("nombreArchivoEntrada").value = nombreArchivo;
	document.getElementById("op").value="enviarAccion";
	mostrarMascara();
	document.forms[0].submit();
}



</script>

</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">

<html:form method="POST" action="/RenovacionesSeguros" enctype="multipart/form-data">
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

			<table width="100%" align="center" border="0" cellspacing="0"
				cellpadding="0">
				<tr>
					<td class="TitPrinc"><CENTER>RENOVACIÓN SEGUROS</CENTER></td>
				</tr>
				<tr>
					<td height="15px">
					</td>
				</tr>
			</table>


			<table width="100%" border="0">
				<tr>
					<td>
						<table width="100%">
							<tr>
								<td class="SubTit" colspan="10" align="center">Cliente</td>
							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<td height="15px">
					</td>
				</tr>
			</table>


			<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
				<table width="650px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="datos" align="left" width="150px">
							Archivo:
						</td>
						<td align="left" width="500px" colspan="3">
							<html:file property="archivoRenovaciones" styleId="archivoRenovaciones" size="83" styleClass="datosTxtEntrada" /> 
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				<br/>
			</td>
		</tr>
		<tr>
			<td height="10" align="left" colspan="5"> 
				<table align="left" width="180px">
					<tr>
						<td>
						<html:link href="javaScript:jsGuardar()" styleClass="boton"
							styleId="Agregar">
							<bean:message key="boton.guardar" />
						</html:link>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		
		
		<tr>
			<td height="50" align="left" colspan="5"> 
				<table align="left" width="180px">
					<tr>
					<td class="datos">
					<bean:write name="frmRenovacionesSeguros" property="mensajeExitoCarga"/>
			   		</td>    
					</tr>
				</table>
			</td>
		</tr>
		
		
		
		
	</table> 
     
    <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td class="SubTit" align="center">Bitacora Archivos Renovación Seguros</td>
		    </tr>
		    <tr>
				<td height="20px">
				</td>
			</tr>
	</table>
     
     
    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
				<table width="75%" border="0" cellspacing="0" cellpadding="0">
					<tr>
					<td class="datos" width="10%">
						Nombre:
					</td>
					<td align="left" width="30%">
   						<nested:text name="frmRenovacionesSeguros" property="nombreArchivoEntrada" styleId="nombreArchivoEntrada" styleClass="input-upper" size="50" maxlength="50"/>
					</td>
					<td width="10%" class="datos">Fecha Inicial:</td>
		            <td width="20%">
		              <html:text name="frmRenovacionesSeguros" property="fechaCreacionInicio" styleId="fechaCreacionInicio" readonly="true" styleClass="datosTxtEntrada" />
		              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
		                <script type="text/javascript">
		                  Calendar.setup({
		                  inputField     :    "fechaCreacionInicio",
		                  ifFormat       :    "%d/%m/%Y",
		                  button         :    "imgCalendario1"});
		                </script>
		            </td>
					
					<td width="10%" class="datos">Fecha Final:</td>
		            <td width="20%">
		              <html:text name="frmRenovacionesSeguros" property="fechaCreacionFinal" styleId="fechaCreacionFinal" readonly="true" styleClass="datosTxtEntrada" />
		              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
		                <script type="text/javascript">
		                  Calendar.setup({
		                  inputField     :    "fechaCreacionFinal",
		                  ifFormat       :    "%d/%m/%Y",
		                  button         :    "imgCalendario2"});
		                </script>
		            </td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				<br/>
			</td>
		</tr>
		<tr>
			<td height="50" align="left" colspan="5"> 
				<table align="left" width="180px">
					<tr>
						<td>
						<html:link href="javaScript:jsConsultar()" styleClass="boton"
							styleId="Agregar">
							consultar
						</html:link>
						</td>
						<td>
						<html:link href="javaScript:jsLimpiar()" styleClass="boton"
							styleId="Agregar">
							limpiar
						</html:link>
						</td>
<%--						<td>--%>
<%--						<html:link href="javaScript:jsMuestraError('15')" styleClass="boton"--%>
<%--							styleId="Agregar">--%>
<%--							error--%>
<%--						</html:link>--%>
<%--						</td>--%>
					</tr>
				</table>
			</td>
		</tr>
	</table>  
     
     
     
    <table width="980" align="center" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td width="50" align="center"></td>
            <td width="1200" class="datos" align="center">
            
                  <display:table
							    name="cargaArchivoList"
							    pagesize="10" 
							    id="identificador"
							    class="EstiloFM"
							    style="Width: 100%;"
							    requestURI="/RenovacionesSeguros.do"
							  	>	
							    <display:column title="Nombre Archivo" headerClass="hd11" style="text-align: center; Width:20%">
								    <a href="javaScript:jsEnvioConsultas('${identificador.nombreArchivo}')" >
									   		<nested:write name="identificador" property="nombreArchivo" />
								    </a>
							    </display:column>

								<display:column title="Registros Correctos" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="registrosCorrectos" />
							    </display:column>
							    <display:column title="Registros Incorrectos" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="registrosIncorrectos" />
							    </display:column>
							    <display:column title="Fecha Creacion" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="fechaCreacion" />
							    </display:column>
							    <display:column title="Id" headerClass="hd11" style="text-align: center; Width:5%">							    	
							    	<a href="javaScript:jsMuestraError('${identificador.idCargaArchivo}','${identificador.nombreArchivo}')" >
									   		<nested:write name="identificador" property="idCargaArchivo"/>
								    </a>
							    </display:column>
							    <display:column title="Detalle" headerClass="hd11" style="text-align: center; Width:5%">
								    <html:link
										href="javaScript:jsMuestraError('${identificador.idCargaArchivo}','${identificador.nombreArchivo}')">
										<img src="./images/verde.gif" alt="Detalle"
											width="12px" height="12px" border="0" hspace="0"
											vspace="0" />
									</html:link>
								</display:column>
					</display:table>
                </td>
              </tr>
      </table>


	<table width="100%" border="0">
		<tr>
			<td>
				<table width="100%">
					<tr>
						<td class="SubTit" colspan="10" align="center">Carga Batch Retroactivo</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td height="15px">
			</td>
		</tr>
	</table>

	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
				<table width="650px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="datos" align="left" width="150px">
							Archivo:
						</td>
						<td align="left" width="500px" colspan="3">
							<html:file property="archivoRenovacionesRetro" styleId="archivoRenovacionesRetro" size="83" styleClass="datosTxtEntrada" /> 
						</td>
						<td width="10%" class="datos">Fecha Retroactiva:</td>
			            <td width="20%">
			            	<html:text name="frmRenovacionesSeguros" property="fechaCreacionRetro" styleId="fechaCreacionRetro" readonly="true" styleClass="datosTxtEntrada" />
			              		<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario3" border="0"/>             
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fechaCreacionRetro",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario3"});
				                </script>
			            </td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				<br/>
			</td>
		</tr>
		<tr>
			<td height="10" align="left" colspan="5"> 
				<table align="left" width="180px">
					<tr>
						<td>
						<html:link href="javaScript:jsGuardarRetro()" styleClass="boton"
							styleId="Agregar">
							<bean:message key="boton.guardar" />
						</html:link>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td height="50" align="left" colspan="5"> 
				<table align="left" width="180px">
					<tr>
					<td class="datos">
					<bean:write name="frmRenovacionesSeguros" property="mensajeExitoCarga"/>
			   		</td>    
					</tr>
				</table>
			</td>
		</tr>
	</table>
     

   <html:hidden property="op" styleId="op"/>
   <html:hidden property="validaPeriodo" styleId="validaPeriodo"/>
   
   
</html:form>
</div>
</body>
</html>
