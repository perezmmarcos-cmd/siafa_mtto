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


function jsLimpiar(){
	document.getElementById("archivoCobranza").value="";
	document.getElementById("op").value="";
	mostrarMascara();
	document.forms[0].submit();

}


function jsValidador(){
	if(document.getElementById("archivoCobranza").value == ""){
		alert("No se ha seleccionado el archivo de carga");
		return;
	}
	
	document.getElementById("op").value="CargaTestCobranza";
	mostrarMascara();
	document.forms[0].submit();
}


function jsGuardar(){
	if(document.getElementById("archivoCobranza").value == ""){
		alert("No se ha seleccionado el archivo de carga");
		return;
	}
	
	if(!confirm("Desea guardar gestiones de cobranza de forma definitiva ")){
		return;
	}
	document.getElementById("op").value="CargaCobranza";
	mostrarMascara();
	document.forms[0].submit();
}

function jsVerificarF5(){
	var tecla=window.event.keyCode;
	if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
	}
}


function jsLimpiarBitacora(){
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
  	window.open(url,"", "directories=no, location=no, menubar=no, scrollbars=yes, statusbar=no, tittlebar=no, width=1000, height=900");
	
}



function jsConsultaXls(idCargaArchivo, nombreArchivo){
	document.getElementById("idCargaArchivo").value=idCargaArchivo;
	document.getElementById("nombreArchivo").value=nombreArchivo;
	document.getElementById("op").value="exportar";
	document.forms[0].submit();

}


function jsConsultaCatalogoXls(idCargaArchivo, nombreArchivo){
	document.getElementById("idCargaArchivo").value=idCargaArchivo;
	document.getElementById("nombreArchivo").value=nombreArchivo;
	document.getElementById("op").value="exportarCatalogo";
	document.forms[0].submit();

}





</script>
</head>
<body onLoad="iniciaMascara();"  onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">

<html:form method="POST" action="/MasivoGestionesCobranzaAction" enctype="multipart/form-data">
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
  	<tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center">Carga Cobranza</td>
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
  	  </td>
  	</tr>
  </table>
  <br>
  
  
    <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td class="SubTit" align="left">Carga Masiva Cobranza</td>
		    </tr>
		    <tr>
				<td height="20px">
				</td>
			</tr>
	</table>
  
  
   <table width="100%" border="0">
		<tr>
			<td align="left">
				<table width="800px" border="0">
					<tr>
						<td class="datos" align="left" width="150px">
							1.- Archivo
						</td>
						<td align="left" width="500px" colspan="3">
							<html:file property="archivoCobranza" styleId="archivoCobranza" size="83" styleClass="datosTxtEntrada" /> 
						</td>
						<td>
						<html:link href="javaScript:jsLimpiar()" styleClass="boton"
							styleId="Agregar">
							Limpiar
						</html:link>						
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
			<td height="20" align="left"> 
				<table align="left" width="800px">
					<tr>
						<td>
						<html:link href="javaScript:jsValidador()" styleClass="boton"
							styleId="Agregar">
							2.- Validador Gestiones
						</html:link>
						</td>
					</tr>
				</table>
			</td>
	   </tr>
		
<tr>
<td>


<table width="980" align="center" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td width="50" align="center"></td>
            <td width="1200" class="datos" align="center">
            
                  <display:table
							    name="cobranzaArchivoListTest"
							    pagesize="5" 
							    id="identificador"
							    class="EstiloFM"
							    style="Width: 100%;"
							    requestURI="/comision/CargaMasivaComisionistasAction.do"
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

							    <display:column title="EXCEL" headerClass="hd11" style="text-align: center; Width:5%">
								    <html:link
										href="javaScript:jsConsultaXls('${identificador.idCargaArchivo}','${identificador.nombreArchivo}')">
										XLS
									</html:link>
								</display:column>

 					</display:table>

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
					<bean:write name="siafaForm" property="mensajeExitoCarga"/>
			   		</td>    
					</tr>
				</table>
			</td>
		</tr>
		
	</table> 
	
	 
	 
	 
	 
	 
	 
	 <table>
	 	   <tr>
			<td height="20" align="left"> 
				<table align="left" width="800px">
					<tr>
						<td>
						<html:link href="javaScript:jsGuardar()" styleClass="boton"
							styleId="Agregar">
							3.- Guardar Gestiones
						</html:link>
						</td>

						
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
							    name="cobranzaArchivoList"
							    pagesize="5" 
							    id="identificador"
							    class="EstiloFM"
							    style="Width: 100%;"
							    requestURI="/MasivoGestionesCobranzaAction.do"
							  	>	
							    <display:column title="NOMBRE DE ARCHIVO GUARDADO" headerClass="hd11" style="text-align: center; Width:20%">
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
 
							    <display:column title="EXCEL" headerClass="hd11" style="text-align: center; Width:5%">
								    <html:link
										href="javaScript:jsConsultaXls('${identificador.idCargaArchivo}','${identificador.nombreArchivo}')">
										XLS
									</html:link>
								</display:column>

 					</display:table>

                </td>
              </tr>
      </table>
	 

  <html:hidden name="siafaForm" property="op" styleId="op"/>
  <html:hidden name="siafaForm" property="idCargaArchivo" styleId="idCargaArchivo"/>
  <html:hidden name="siafaForm" property="nombreArchivo" styleId="nombreArchivo"/>
  
  
</html:form>
</div>

</body>
</html>
