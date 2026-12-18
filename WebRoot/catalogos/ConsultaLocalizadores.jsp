<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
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

function jsSubmit(op){
	var conPrametros= false;
  	siafaForm.op.value = op;
  	
  	if(siafaForm.contrato.value == ""&& siafaForm.rfc.value == "" &&siafaForm.nombre.value == "" && 
  			siafaForm.paterno.value =="" && siafaForm.materno.value == ""&&	siafaForm.fechaInicioCons.value == "" && 
  			siafaForm.fechaFinCons.value == ""){
			  	if(siafaForm.showOficina){
			  		if(siafaForm.cboOficina.value=="0"){
			  			alert("Debe seleccionar la oficina");
			  			return;
			  		}
			  	}
  			}  	
 		if(!validaRangoFechas(document.getElementById('fechaInicioCons'), 
					 document.getElementById('fechaFinCons'), 
					 document.getElementById('fecha_generacion')) )
	{
		return ;
	}
  	siafaForm.submit();  
}
function jsLimpiar(){

	siafaForm.contrato.value = '';
	siafaForm.rfc.value = '';
	siafaForm.nombre.value = '';
	siafaForm.paterno.value = '';
	siafaForm.materno.value = '';
	siafaForm.fechaInicioCons.value = '';
	siafaForm.fechaFinCons.value = '';
	siafaForm.cboOficina.value = null;
	
	siafaForm.op.value = 'init';	
	siafaForm.submit();  
}

var uri;
var windRegresar;
var windMostrar;

function jsMostrar(idProsOper,
					titular,
					contrato,
					fechaInstala,
					email,
					horaInstala,
					marca,
					modelo,
					motor,
					serie,
					contacto,
					tipoDom,
					idDomicilioAgencia,
					idDomicilioOtros,
					idDomicilio,
					anio){
	siafaForm.op.value = "Editar";
	siafaForm.idProsOper.value = idProsOper;
	
	if(modelo != null){
	  	modelo = modelo.replace(/"/gi,'');
  	}
	
	uri = '<%=request.getContextPath()%>/catalogos/consultaLocalizadores.do?op=' + 'Editar' + 
			'&idProsOper=' + idProsOper+
			'&detCliente=' +  titular+
			'&detContrato=' + contrato+
			'&detFechaInstala=' +  fechaInstala+
			'&detEmail=' + email+
			'&detHoraInstala=' + horaInstala+
			'&detMarca=' + marca+
			'&detModelo=' + modelo+
			'&detMotor=' + motor+
			'&detSerie=' + serie+
			'&detContacto=' + contacto+
			'&rbTipoDomicilio='+tipoDom+
			'&idDomAgencia=' +idDomicilioAgencia+
			'&idDomAlterno=' + idDomicilioOtros +
			'&idDomicilio='+idDomicilio+
			'&cboOficina='+siafaForm.cboOficina.value+
			'&detAnio=' + anio;

	linkTreeMostrar(uri);
	windMostrar.show().focus();	
}

function linkTreeMostrar(uri){
	if(!windMostrar){
		windMostrar = generateWinMostrar(uri);
	}
	else if(windMostrar){
		var iframe = Ext.get('windMostrar');				  		 	
            iframe.dom.src = uri;
	}
}

function generateWinMostrar(url){
	return new Ext.Window({
           applyTo     : 'ventana',
            layout      : 'fit',
            width       : 1000,
            height      : 410,
            y			: 10,
            closable	: false,
            closeAction: 'hide',
            plain       : true,
            modal		: true,
            draggable	: false,
            expandOnShow  : true,
            html: '<iFrame src="'+url+'" name="windMostrar" id="windMostrar"   style="width: 1000px; height: 400px;" frameborder="10"></iFrame>',
            buttons: [{
               text     : 'Cerrar',
               handler  : function(){
               //windMostrar.hide();
               //jsReFresh();
               jsCerrar();
                }
            }
            ]
	});
}
function jsCerrar(){
	siafaForm.op.value = "Consultar";
	siafaForm.submit();
}
function jsReFresh(){
	siafaForm.op.value = "Consultar";
	location.reload(true);
}

function jsValidador(){
	if(document.getElementById('archivoLocalizadores').value == ""){
		alert("No se ha seleccionado el archivo de carga");
		return;
	}
	siafaForm.op.value = "cargarDatosProveedor";
  	siafaForm.submit();  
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


</script>
</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">


<html:form method="POST" action="/catalogos/consultaLocalizadores" enctype="multipart/form-data">
<div style="visibility:hidden;" id="ventana"></div>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
            <td class="TitPrinc" align="center">
             Gestion para colocar fecha de Instalacion de Localizadores
            </td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <br>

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
				<tr height="25">
					<td colspan="6"></td>
				</tr>
			</table>
		</td>
	</tr>
    <tr>
    	<td>
			<table align="center" width="80%" border="0" cellspacing="0"
				cellpadding="0">
				<tr>
					<td width="10%" class="datosEtiqueta" align="right">
						<bean:message key="menuCriteriosConsulta.contrato" />:&nbsp;&nbsp;
					</td>
					<td  width="15%" >
						<html:text name="siafaForm" property="contrato"
							styleId="contrato" styleClass="datosTxtEntrada" />
					</td>
					<td width="10%" class="datosEtiqueta">
						<bean:message key="menuCriteriosConsulta.rfc" />:&nbsp;&nbsp;
					</td>
					<td width="20%" >
						<html:text name="siafaForm" property="rfc" styleId="rfc"
							onkeypress="keyPressStr2(1);" styleClass="datosTxtEntrada" />
					</td>
					<td width="12%"> &nbsp; </td>
					<td width="20%"> &nbsp; </td>
				</tr>
				<tr>
					<td width="10%" class="datosEtiqueta">
						<bean:message key="menuCriteriosConsulta.nombre" />:&nbsp;&nbsp;
					</td>
					<td width="10%" >
						<html:text name="siafaForm" property="nombre" styleId="nombre"
							styleClass="datosTxtEntrada" />
					</td>
	
					<td width="10%" class="datosEtiqueta">
						<bean:message key="menuCriteriosConsulta.paterno" />:&nbsp;&nbsp;
					</td>
					<td width="10%" >
						<html:text name="siafaForm" property="paterno"
							styleId="paterno" styleClass="datosTxtEntrada" />
					</td>
					<td width="12%" class="datosEtiqueta">
						<bean:message key="menuCriteriosConsulta.materno" />:&nbsp;&nbsp;
					</td>
					<td width="10%" >
						<html:text name="siafaForm" property="materno"
							styleId="materno" styleClass="datosTxtEntrada" />
					</td>
				</tr>
				<tr>
					<td width="10%" class="datosEtiqueta">Fecha Inicial:&nbsp;&nbsp;
					</td>
					<td width="10%" >
						<input type="text" name="fechaInicioCons" 
							value="<bean:write name="siafaForm"	property="fechaInicioCons"/>"
								readonly="readonly" id="fechaInicioCons" class="datosTxtEntrada">
						<img src="/siafa/media/images/calendar.gif" id="imgCalendario1"
												border="0" />
											<script type="text/javascript">
												Calendar.setup( {
													inputField : "fechaInicioCons",
													ifFormat : "%d/%m/%Y",
													button : "imgCalendario1"
												});
											</script>
					</td>
					<td width="10%" class="datosEtiqueta">Fecha Final:&nbsp;&nbsp;
					</td>
					<td width="10%" >
						<input type="text" name="fechaFinCons" 
							value="<bean:write name="siafaForm"	property="fechaFinCons"/>"
								readonly="readonly" id="fechaFinCons" class="datosTxtEntrada">
						<img src="/siafa/media/images/calendar.gif" id="imgCalendario2"
												border="0" />
											<script type="text/javascript">
												Calendar.setup( {
													inputField : "fechaFinCons",
													ifFormat : "%d/%m/%Y",
													button : "imgCalendario2"
												});
											</script>
					</td>
					<td width="12%" class="datosEtiqueta" colspan="2">
						<logic:equal value="true" property="showOficina" name="siafaForm">
							<div style="visibility:block;" id="dvOficina">
						</logic:equal>
						<logic:equal value="false" property="showOficina" name="siafaForm">
							<div style="visibility:hidden;" id="dvOficina">
						</logic:equal>
						<table border="0" width="100%"> 
						<tr>
						<td width="35%">Oficina: &nbsp;
						</td>
						<td width="65%" align="left">
						<html:select name="siafaForm" size="25px"
									property="cboOficina" styleId="cboOficina">
									<html:optionsCollection property="lstOficinas"
										label="descripcion" value="clave" />
							</html:select>
						</td>
						</tr>
						</table>					
						</div>
					</td>
					
						
					
				</tr>
				<tr>
					<td colspan="6">&nbsp;</td>
				</tr>
				<tr>
					<td align="center" width="10%" >
						<a href="#" type="button" class="boton" id="btnBuscar"
							onclick="javascript:jsSubmit('Consultar')">Consultar</a>&nbsp;
					</td>
					<td align="center" width="10%" >
						<a href="#" type="button" class="boton" id="btnBuscar"
							onclick="javascript:jsLimpiar()">Limpiar</a>&nbsp;
					</td>
				</tr>
			</table>
		</td>
	</tr>
  	  	 
</table>
<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
	  <td>
	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr height="25"><td colspan="6"></td></tr>            
		  <tr height="25">
            <td colspan="6" align="center">
		      <display:table name="siafaForm.lstClientesLocalizador"  id="row" pagesize="15" class="EstiloFM" style="Width:900px; text-align: center;"
		       requestURI="consultaLocalizadores.do">
	       		<display:column title="Editar" style="Width:75px; text-align:center;"  >
					<img src="<%=request.getContextPath()%>/images/ok.gif" onclick="jsMostrar(${row.idProsOper},
																			'${row.titular}',
								'${row.contrato}',
								'${row.fechaInstala}',
								'${row.email}',
								'${row.horaInstala}',
								'${row.marca}',
								'${row.modelo}',
								'${row.motor}',
								'${row.serie}',
								'${row.contactoInstalacion}',
								'${row.tipoDomicilio}',
								${row.idDomicilioAgencia},
								${row.idDomicilioOtros},
								${row.idDomicilio},
								${row.anio}
								)">
			    </display:column>
			    <display:column title="Número de Contrato" style="Width:100px; text-align: center;"  >
					${row.contrato}
			    </display:column>
			    <display:column title="Nombre Cliente" style="Width:350px; text-align: center;"  >
					${row.titular}
			    </display:column>
			    <display:column title="Fecha Firma" style="Width:65px; text-align: center;"  >
					${row.fechaFirma}
			    </display:column>
			    <display:column title="Marca" style="Width:80px; text-align: center;"  >
					${row.marca}
			    </display:column>			 
			    <display:column title="Modelo" style="Width:250px; text-align: center;"  >
					${row.modelo}
			    </display:column>			 
			    <display:column title="Fecha de Instalacion" style="Width:65px; text-align: center;"  >
					${row.fechaInstala}
			    </display:column>			 			    
              </display:table>
            </td>
          </tr>
        </table>        
      </td>
    </tr>
    <tr>
    	<td>&nbsp;
    	</td>
    </tr>
  </table>
  
  <logic:equal name="siafaForm" property="perfilesCarganLayout" value="true">
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
  	<tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center">
            	Cargar el layout del proveedor de localizador para cerrar informe de instalacion 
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
  	  </td>
  	</tr>
  </table>
  
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr>
	<td align="left">
			<table width="100%" height="10%">
				<tr>
				<td class="LabelAzul">
					<b>Paso 1.- El Layout debe ser un archivo EXCEL 97 </b>
				</td>
				</tr>
				<tr>
				<td class="LabelAzul">
					<b>Paso 2.- El Layout debe tener celdas tipo TEXTO </b>
				</td>
				</tr>
				<tr>
				<td class="LabelAzul">
					<b>Paso 3.- El Layout tiene en el renglon 1 titulos llamados CONTRATO y ESTATUS </b>
				</td>
				</tr>
				<tr>
				<td class="LabelAzul">
					<b>Paso 4.- El Layout a partir del renglon 2 debe tener los datos que deaseas guardar </b>
				</td>
				</tr>
			</table>
		</td>
  </tr>
  </table>
  </logic:equal>
  
  <logic:equal name="siafaForm" property="perfilesCarganLayout" value="true">
  <table>
		<tr>
			<td align="left">
				<table width="800px" border="0">
					<tr>
						<td class="datos" align="left" width="150px">
							1.- Archivo
						</td>
						<td align="left" width="500px" colspan="3">
							<html:file property="archivoLocalizadores" styleId="archivoLocalizadores" size="83" styleClass="datosTxtEntrada" /> 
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
						<html:link href="javaScript:jsValidador()" styleClass="boton" styleId="Agregar">
							Carga Archivo Localizador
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
									    name="localizadoresList"
									    pagesize="5" 
									    id="identificador"
									    class="EstiloFM"
									    style="Width: 100%;"
									    requestURI="/catalogos/consultaLocalizadores.do"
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
</logic:equal>
  
  
    <html:hidden property="fecha_generacion" />
    <html:hidden property="op" styleId="op"/>
  	<html:hidden property="idProsOper" styleId="idProsOper"/>
  	<html:hidden property="detCliente" styleId="detCliente"/>
  	<html:hidden property="showOficina" styleId="showOficina"/>
  	<html:hidden name="siafaForm" property="idCargaArchivo" styleId="idCargaArchivo"/>
    <html:hidden name="siafaForm" property="nombreArchivo" styleId="nombreArchivo"/>
  	
</html:form>
</body>
</html:html>
