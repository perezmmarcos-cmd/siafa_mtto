<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>

<html:html>
<head>

<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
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
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript"src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

<script>

function jsVerificarF5(){
	var tecla=window.event.keyCode;
	if (tecla==116) {
	event.keyCode=0;
	event.returnValue=false;
	}
}

function jsLimpiar(){
	siafaForm.op.value = '';	
	siafaForm.submit();  
}

function jsValidador(){
	if(document.getElementById('archivoVentaCartera').value == ""){
		alert("No se ha seleccionado el archivo de carga");
		return;
	}
	siafaForm.op.value = "ventaCarteraArchivo";
  	siafaForm.submit();  
}

function jsMuestraError(idCargaArchivo, nombreArchivo){
	var url = "<%=request.getContextPath()%>/consultaErroresCargaArchivos.do?";
		url += "op=Listar";
        url += "&idCargaArchivo=" + idCargaArchivo;
        url +="&nombreArchivoEntrada=" + nombreArchivo;
  	window.open(url,"", "directories=no, location=no, menubar=no, scrollbars=yes, statusbar=no, tittlebar=no, width=1000, height=900");
	
}

function jsGenerarPropietario(){
	if(document.getElementById('nombrePropietario').value == ""){
		alert("No se ha colocado el nombre de propietario");
		return;
	}
	siafaForm.op.value = "agregarPropietario";
  	siafaForm.submit();  
}

function jsConsultaXls(idCargaArchivo, nombreArchivo){
	document.getElementById("idCargaArchivo").value=idCargaArchivo;
	document.getElementById("nombreArchivo").value=nombreArchivo;
	document.getElementById("op").value="exportar";
	document.forms[0].submit();

}

function jsEditarNombreProp(idPropietario){
	if(document.getElementById("nombrePropietario").value == null || document.getElementById("nombrePropietario").value == ''){
		alert("debes colocar el nuevo nombre del propietario");	
		document.getElementById("nombrePropietario").focus();
	}else{
		document.getElementById("nombrePropietario").value;
		document.getElementById("idPropietario").value = idPropietario;
		document.getElementById("op").value="editarNombre";
		document.forms[0].submit();
	}
}

function jsActivarReverso(){
	if(!confirm("¿Desea cambiar el modo de aplicacion?")){
		return;
	}
	document.getElementById("op").value="activarReverso";
	document.forms[0].submit();
}

function jsCongelar(){
	if(!confirm("¿Desea congelar datos de reportes?")){
		return;
	}
	document.getElementById("op").value="congelar";
	document.forms[0].submit();
}

function jsConsultarIndiv(){
	
	if(document.getElementById("cboPeriodo").value == "---- Selecionar ----" ){
		alert("debes colocar el periodo");	
		document.getElementById("cboPeriodo").focus();
	}else{
		document.getElementById("op").value="consultarIndividual";
		document.forms[0].submit();
	}
}


function jsConsultarAgrupa(){
	
	if(document.getElementById("cboPeriodo").value == "---- Selecionar ----" ){
		alert("debes colocar el periodo y el sub estatus");	
		document.getElementById("cboPeriodo").focus();
	}else{
		document.getElementById("op").value="consultarAgrupado";
		document.forms[0].submit();
	}
}

function jsConsultarPolizaConsumo(){
	
	if(document.getElementById("cboPeriodo").value == "---- Selecionar ----" ){
		alert("debes colocar el periodo y el sub estatus");	
	}else{
		document.getElementById("op").value="consultarPolizaConsumo";
		document.forms[0].submit();
	}
}

function jsConsultarPolizaComercial(){
	
	if(document.getElementById("cboPeriodo").value == "---- Selecionar ----" ){
		alert("debes colocar el periodo y el sub estatus");	
	}else{
		document.getElementById("op").value="consultarPolizaComercial";
		document.forms[0].submit();
	}
}


function jsEliminar(idPropietario){
	document.getElementById("idPropietario").value = idPropietario;
	document.getElementById("op").value="eliminarPropietario";
	document.forms[0].submit();
	
}


function jsConsultarResumen(){
	
	if(document.getElementById("cboPeriodo").value == "---- Selecionar ----" ){
		alert("debes colocar el periodo y el sub estatus");	
	}else{
		document.getElementById("op").value="consultarResumen";
		document.forms[0].submit();
	}
}


</script>
</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
<botonTag:maskDiv/>
<div id="divCarga">

<html:form method="POST" action="/ventaCarteraAction" enctype="multipart/form-data">
  
  
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
            <td class="TitPrinc" align="center">
             0.- Congelar reportes de cartera y comision
            </td>
          </tr>
        </table>
  	  </td>
  	</tr>
  	<tr>
		<td class="Estilo3" align="left">
			<table>
				<tr height="25">
					<td class="datos">
					 	<bean:write name="siafaForm" property="mensajeExito"  />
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
    
  </table>
  
  
  <table class="datos" style="border: 1px solid blue;" align="center">
	<tr>
	  <td>
		<table>
		  <tr>
            <td >
                0.1.- congela montos por periodo [ <nested:write name="siafaForm" property="horarioCongelado"  /> ]
            </td>
            <td>
			<html:link href="javaScript:jsCongelar()" styleClass="boton" styleId="Agregar">
				congelar
			</html:link>
			</td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  
   <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
            <td class="TitPrinc" align="center">
             1.- Generar nuevo propietario
            </td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>

  
  <table align="center">
  	
  <tr>
		<td>
			<table>
				<tr>
					<td class="datos">
					 Ahora el sistema te muestra La lista de propietarios actuales:
					</td>
				</tr>
			</table>
		</td>
  </tr>
   
   <tr>
   <td>
   <display:table name="siafaForm.listaPropietario" pagesize="4" id="row" class="EstiloFM" requestURI="/ventaCarteraAction.do">
	    <display:column title="Id Propietario" headerClass="hd11" style="text-align: center; Width:10%">
				<nested:write name="row" property="idPropietario" />
	    </display:column>
	    <display:column title="Propietario" headerClass="hd11" style="text-align: center; Width:70%">
				<nested:write name="row" property="descripcion" />
	    </display:column>
	    <display:column title="Estatus" headerClass="hd11" style="text-align: center; Width:30%">
				<nested:write name="row" property="estatus" />
	    </display:column>
	    <display:column title="Fecha Inicio" headerClass="hd11" style="text-align: center; Width:30%">
				<nested:write name="row" property="fechaInicioCartera" format="dd/MM/yyyy" />
	    </display:column>
	    <display:column title="Fecha Venta" headerClass="hd11" style="text-align: center; Width:30%">
				<nested:write name="row" property="fechaVenta" format="dd/MM/yyyy" />
	    </display:column>
	    <display:column title="Editar Nombre" headerClass="hd11" style="text-align: center; Width:5%">
		    <html:link
				href="javaScript:jsEditarNombreProp('${row.idPropietario}')">
				NOMBRE
			</html:link>
		</display:column>
	    <display:column title="Eliminar" headerClass="hd11" style="text-align: center; Width:5%">
		    <html:link
				href="javaScript:jsEliminar('${row.idPropietario}')">
				ELIMINAR
			</html:link>
		</display:column>
	    
	</display:table>
	</td>
    </tr>
    
	<tr>
		<td>
			<table>
				<tr height="25">
					<td class="LabelAzul">
					 	1.2.- Coloca el nombre del nuevo propietario y generarPropietario-->
					 	<html:text name="siafaForm" property="nombrePropietario" styleId="nombrePropietario" maxlength="25" size="25" />
					</td>

					<td class="LabelAzul">
					 	<html:link href="javaScript:jsGenerarPropietario()" styleClass="boton" styleId="Agregar">
						 generarPropietario
						</html:link>
					</td>

				</tr>
			</table>
		</td>
	</tr>
	
  </table>
  
  
  
  
  
  
  
  
  
  
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
  
 	<tr>
		<td class="LabelRedGrande"> 
			<table>
				<tr>
				<td>
				<bean:write name="siafaForm" property="mensajeExitoCarga"/>
		   		</td>    
				</tr>
			</table>
		</td>
	</tr>

  
  	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
            <td class="TitPrinc" align="center">
             2.- Cargar el layout de venta de cartera
            </td>
          </tr>
        </table>
  	  </td>
  	</tr>
		  
		  
	<tr>
	  <td>
		<table>
		  <tr>
		   <td>
		   <table align="center">
           <tr>
           
            <td class="LabelAzul">
                2.1.- (OPCIONAL) En este paso se selecciona modo de accion, recomendado modo NORMAL--> 
            </td>
            <td class=LabelRed>
			<html:link href="javaScript:jsActivarReverso()" styleClass="boton" styleId="Agregar">
				activar/desactivar
			</html:link>
			<nested:write name="siafaForm" property="mensajeModoReverso" />
			</td>
          
          </tr>
          </table>
          </td>
          </tr>
        </table>
  	  </td>
  	</tr>
  
 		<tr>
		<td class="LabelAzul">
			<b>Paso A.- El Layout debe ser un archivo EXCEL 97 </b>
		</td>
		</tr>
		<tr>
		<td class="LabelAzul">
			<b>Paso B.- El Layout debe tener celdas tipo TEXTO </b>
		</td>
		</tr>
		<tr>
		<td class="LabelAzul">
			<b>Paso C.- El Layout tiene en el renglon 1 titulos llamados CONTRATO </b>
		</td>
		</tr>
		<tr>
		<td class="LabelAzul">
			<b>Paso D.- El Layout a partir del renglon 2 debe tener los datos que deaseas guardar </b>
		</td>
		</tr>


  <tr>
  <td>
  <table>
		<tr>
			<td align="left">
				<table>
					<tr>
						<td class="LabelAzul" align="left" width="150px">
							2.1.- Archivo
						</td>
						<td align="left" width="500px" colspan="3">
							<html:file property="archivoVentaCartera" styleId="archivoVentaCartera" size="83" styleClass="datosTxtEntrada" /> 
						</td>
						<td class="LabelAzul">
						<html:link href="javaScript:jsLimpiar()" styleClass="boton"
							styleId="Agregar">
							Limpiar
						</html:link>	
						</td>
					</tr>
				 </table>					
			</td>
		</tr>
	</table>
	</td>
	</tr>


	  <tr>
			<td width="95%" border="0" cellspacing="0" cellpadding="0" align="center"> 
				<table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td>
						<html:link href="javaScript:jsValidador()" styleClass="boton" styleId="Agregar">
							2.2 Carga
						</html:link>
						</td>
					</tr>
				</table>
			</td>
	   </tr>
		
	   <tr>
		<td>
			<table align="center" border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td align="center"></td>
		            <td align="center">
		            
		                  <display:table
									    name="ventaCarteraList"
									    pagesize="4" 
									    id="identificador"
									    class="EstiloFM"
									    style="Width: 100%;"
									    requestURI="/ventaCarteraAction.do"
									  	>	
									    <display:column title="NOMBRE DE ARCHIVO VALIDADO" headerClass="hd11" style="text-align: center; Width:20%">
										       		<nested:write name="identificador" property="nombreArchivo" />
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
									    <display:column title="CSV" headerClass="hd11" style="text-align: center; Width:5%">
										    <html:link
												href="javaScript:jsConsultaXls('${identificador.idCargaArchivo}','${identificador.nombreArchivo}')">
												CSV
											</html:link>
										</display:column>
		 					</display:table>
		
		                </td>
		              </tr>
		      </table>
		</td>
		</tr>
		
	</table> 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	<table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
            <td class="TitPrinc" align="center">
             3.- Reporteador venta de cartera
            </td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>


  <table>
    	<tr>
    	  
		   <td>
		   <display:table name="siafaForm.listaIndicador" pagesize="5" id="row" class="EstiloFM" requestURI="/ventaCarteraAction.do">
			    <display:column title="Id Propietario" headerClass="hd11" style="text-align: center; Width:10%">
						<nested:write name="row" property="idPropietario" />
			    </display:column>
			    <display:column title="Propietario vendido" headerClass="hd11" style="text-align: center; Width:10%">
						<nested:write name="row" property="propietario" />
			    </display:column>
			    <display:column title="Periodo vendido" headerClass="hd11" style="text-align: center; Width:10%">
						<nested:write name="row" property="periodo" />
			    </display:column>
			</display:table>
			</td>
		  
    		<td class="LabelAzul">
				3.1.- Seleccionar las opciones y elija rpt-->
			</td>
			<td class="datos">
				Periodo:
				<html:select property="cboPeriodo" styleId="cboPeriodo" > 
				<html:option value="---- Selecionar ----"></html:option>
					<html:optionsCollection property="lstPeriodos" label="descripcion" value="clave"  />
				</html:select>
			</td>
			<td>
				 <a href="#" type="button" class="boton" id="btnModificar" onclick="jsConsultarIndiv()">individual</a>
			</td>
			<td>
				 <a href="#" type="button" class="boton" id="btnModificar" onclick="jsConsultarAgrupa()">agrupado</a>
			</td>	
			
			
		    
			
			<td class="datos">
				<a href="#" type="button" class="boton" id="btnModificar" onclick="jsConsultarPolizaConsumo()">polizaConsumo</a>
			</td>
			<td class="datos">
				<a href="#" type="button" class="boton" id="btnModificar" onclick="jsConsultarPolizaComercial()">polizaComercial</a>
			</td>
			<td class="datos">
				<a href="#" type="button" class="boton" id="btnModificar" onclick="jsConsultarResumen()">resumen</a>
			</td>
		</tr>
		
		  <tr>
		  <td>
		  <table>
			<tr>
			  <td>
				<table>
				  <tr>
		            <td >
		            <BR/><BR/>
		            </td>
		          </tr>
		        </table>
		  	  </td>
		  	</tr>
		  </table>
		  </td>
		  </tr>
		
    </table>
  
    <html:hidden name="siafaForm" property="op" styleId="op"/>
    <html:hidden name="siafaForm" property="nombrePropietario" styleId="nombrePropietario"/>
    <html:hidden name="siafaForm" property="idPropietario" styleId="idPropietario"/>
    <html:hidden name="siafaForm" property="nombreArchivo" styleId="nombreArchivo"/>
    <html:hidden name="siafaForm" property="idCargaArchivo" styleId="idCargaArchivo"/>

</html:form>
</div>
</body>
</html:html>
