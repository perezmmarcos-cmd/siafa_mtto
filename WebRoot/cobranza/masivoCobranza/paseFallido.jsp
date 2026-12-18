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
	
	if(!confirm("Desea guardar pase a fallido de forma definitiva ")){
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


function jsLimpiar(){
	document.getElementById("txtNombre").value="";
	document.getElementById("txtPaterno").value="";
	document.getElementById("txtMaterno").value="";
	document.getElementById("numeroContrato").value="";
	document.getElementById("cboPeriodo").value="";
	document.getElementById("cboSubEstatus").value="";
	document.getElementById("op").value="";
	mostrarMascara();
	document.forms[0].submit();	

}

function jsConsultarDato(){
	
	if(document.getElementById("numeroContrato").value == "" && document.getElementById("cboSubEstatus").value == "---- Selecionar ----" && document.getElementById("cboPeriodo").value == "---- Selecionar ----"){
		alert("Ingresar contrato o subEstatus o periodo...");
	}else{
		document.getElementById("op").value="consultarDatos";
		mostrarMascara();
		document.forms[0].submit();	
	}
	
}

function jsCsvDato(){

	if(document.getElementById("numeroContrato").value == "" && document.getElementById("cboSubEstatus").value == "---- Selecionar ----" && document.getElementById("cboPeriodo").value == "---- Selecionar ----" ){
		alert("Ingresar contrato o subEstatus o periodo...");
	}else{
		document.getElementById("op").value="exportarCsv";
		document.forms[0].submit();	
	}
}


function jsConsultarDetalle(idProsOper){
		window.open("<%=request.getContextPath()%>/consultas/ConsultaD.do?op=init&idProsOper="+idProsOper,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
}




function jsReversarFallido(idFallidosSubEstatus){
	if(!confirm("Desea reversar pase a fallido de forma definitiva ")){
		return;
	}
	document.getElementById("idFallidosSubEstatus").value=idFallidosSubEstatus;
	document.getElementById("op").value="reversarPaseFallido";
	document.forms[0].submit();	
}

</script>
</head>
<body onLoad="iniciaMascara();"  onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">

<html:form method="POST" action="/PaseFallidoAction" enctype="multipart/form-data">
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
  	<tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center">Pase a Fallido</td>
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
		      <td class="SubTit" align="left">Carga Masiva de Fallidos</td>
		    </tr>
		    <tr>
				<td height="20px">
				</td>
			</tr>
	</table>
	
	
	<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
		    <tr>
				<td class="LabelAzul">
					 >>> Instrucciones para uso de EXCEL :
				</td>
			</tr>		    
			<tr>
				<td class="LabelAzul">
					 <br></br>
				</td>
			</tr>
		    <tr>
				<td class="LabelAzul">
					- Cada carga de la plantilla en Excel debe ser operada con la VERSION 97
				</td>
			</tr>
			<tr>
				<td class="LabelAzul">
					- Cada carga nueva del Archivo Excel debe cambiarse el nombre de Archivo 
				</td>
			</tr>
			<tr>
				<td class="LabelAzul">
					- Utilice las teclas (CTRL y -) para eliminar basura en memoria del Archivo 
				</td>
			</tr>			
			<tr>
				<td class="LabelAzul">
					 <br></br>
					 <br></br>
				</td>
			</tr>
			
			
		<tr>
			<td height="50" align="left" colspan="5"> 
				<table align="left" width="180px">
					<tr>
					<td class="LabelRed">
					<bean:write name="siafaForm" property="mensajeExitoCarga"/>
			   		</td>    
					</tr>
				</table>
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
							2.- Validador Pase a Fallidos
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
							    requestURI="/PaseFallidoAction.do"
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
	
	 
	 
	 
	 
	 
	 
	 <table>
	 	   <tr>
			<td height="20" align="left"> 
				<table align="left" width="800px">
					<tr>
						<td>
						<html:link href="javaScript:jsGuardar()" styleClass="boton"
							styleId="Agregar">
							3.- Guardar Pase a Fallidos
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
							    requestURI="/PaseFallidoAction.do"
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
	 
      <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td class="SubTit" align="left">Consulta de Contratos Fallidos</td>
		    </tr>
		    <tr>
				<td height="20px">
				</td>
			</tr>
	  </table>


   	   	<table align="center" width="100%" cellspacing="0" cellpadding="0" border="0">
 	   		<tr height="28">
              <td class="datos">Contrato<br><br></td>
              <td><nested:text property="numeroContrato" onkeypress="return KeyPressNum(0,0,this)" styleId="numeroContrato" onkeypress="return KeyPressNum(0,0,this)"/><br><br></td>
              <td class="datos">Nombre<br><br></td>
              <td><nested:text property="txtNombre" onkeypress="keyMayus(this);" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"/><br><br></td>
              <td class="datos">Paterno<br><br></td>
              <td><nested:text property="txtPaterno" onkeypress="keyMayus(this);" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"/><br><br></td>
              <td class="datos">Materno<br><br></td>
              <td><nested:text property="txtMaterno" onkeypress="keyMayus(this);" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"/><br><br></td>
            </tr>
	    	<tr>
				<td class="datos" align="left" width="10%">
					Sub Estatus
				</td>
				<td>
				<html:select property="cboSubEstatus" > 
				<html:option value="---- Selecionar ----"></html:option>
					<html:optionsCollection property="lstSubEstatus" label="descripcion" value="clave"  />
				</html:select>
				</td>
				
				<td class="datos" align="left" width="10%">
					Periodo
				</td>
				<td>
				<html:select property="cboPeriodo" > 
				<html:option value="---- Selecionar ----"></html:option>
					<html:optionsCollection property="lstPeriodos" label="descripcion" value="clave"  />
				</html:select>
				</td>
	
			</tr>
			
			<tr>
			<td>
				 <html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsConsultarDato();"/>
			</td>
			<td>
				 <html:button property="consultar" value="Limpiar" styleClass="boton"  onclick="jsLimpiar();"/>
			</td>
			<td>
				 <html:button property="consultar" value="Csv" styleClass="boton"  onclick="jsCsvDato();"/>
			</td>			
			
			</tr>
	    </table>


	        <table width="100%" align="center" >    			   
	    	  <tr>
	    	    <td>
				  <display:table name="siafaForm.listaConsultaFallidos" pagesize="10" id="row" class="EstiloFM" style="Width:1300px; text-align: center;" 
				    requestURI="/PaseFallidoAction.do" >
				    
					<display:column title="Numero Contrato" style="Width:110px; text-align: center;"  >
			          ${row.numeroContrato}
					</display:column>
	
					<display:column title="Cliente" style="Width:110px; text-align: center;"  >
			          ${row.nombre}
					</display:column>
	
				    <display:column title="Sub Estatus" style="Width:90px; text-align: center;"  >
			          ${row.subEstatus}
					</display:column>

				    <display:column title="Periodo" style="Width:90px; text-align: center;"  >
			          ${row.periodo}
					</display:column>
					
				    <display:column title="Capital Quebrantado" style="Width:90px; text-align: center;" >
			         	 <nested:write name="row" property="sumaTotalCapital" format="$ #,##0.00" />
			        </display:column>
			        
				    <display:column title="Interes Quebrantado" style="Width:90px; text-align: center;"  >
			         	 <nested:write name="row" property="sumaTotalInteres" format="$ #,##0.00" />
			    	</display:column>
				    
				    <display:column title="Importe Reserva" style="Width:90px; text-align: center;"  >
			         	 <nested:write name="row" property="montoReserva" format="$ #,##0.00" />
			   		</display:column>
					
	
				    <display:column title="Oficina" style="Width:180px; text-align: left;"  >
			          ${row.oficina}
					</display:column>					

				    <display:column title="Tipo Cartera" style="Width:180px; text-align: left;"  >
			          ${row.tipoCartera}
					</display:column>	

				    <display:column title="Propietario" style="Width:180px; text-align: left;"  >
			          ${row.propietario}
					</display:column>	
									  
					<display:column title="Etapa Anterior" style="Width:180px; text-align: left;"  >
			          ${row.subEstatusAnterior}
					</display:column>				



				    <display:column title="Total Comision Apertura" style="Width:90px; text-align: center;"  >
			         	 <nested:write name="row" property="totalComisionApertura" format="$ #,##0.00" />
			   		</display:column>

				    <display:column title="Total Iva Comision Apertura" style="Width:90px; text-align: center;"  >
			         	 <nested:write name="row" property="totalIvaComisionApertura" format="$ #,##0.00" />
			   		</display:column>

				    <display:column title="Iva Intereses" style="Width:90px; text-align: center;"  >
			         	 <nested:write name="row" property="ivaIntereses" format="$ #,##0.00" />
			   		</display:column>

				    <display:column title="Fecha" style="Width:90px; text-align: center;"  >
			         	 <nested:write name="row" property="fecha" format="dd/MM/yyyy H:mm" />
			   		</display:column>

					<display:column title="Detalle Operacion" style="Width:180px; text-align: left;"  >
					<html:link
						href="javaScript:jsConsultarDetalle('${row.idProsOper}')">
						Detalle
					</html:link>	  
					</display:column>		
					
					<display:column title="Reversar Operacion" style="Width:180px; text-align: left;"  >
					<html:link
						href="javaScript:jsReversarFallido('${row.idFallidosSubEstatus}')">
						Reversar
					</html:link>	  
					</display:column>				
									  
				  </display:table>    			
	    		</td>
	    	  </tr>		
	    	</table>




  <html:hidden name="siafaForm" property="op" styleId="op"/>
  <html:hidden name="siafaForm" property="idCargaArchivo" styleId="idCargaArchivo"/>
  <html:hidden name="siafaForm" property="nombreArchivo" styleId="nombreArchivo"/>
  <html:hidden name="siafaForm" property="idProsOper" styleId="idProsOper"/>
  <html:hidden name="siafaForm" property="idFallidosSubEstatus" styleId="idFallidosSubEstatus"/>
  
  
  
</html:form>
</div>

</body>
</html>
