<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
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
<script type="text/javascript"  src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all"
	href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css"
	title="Aqua" />
<script type="text/javascript"
	src="<%=request.getContextPath()%>/media/calendar/calendar.js">
</script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js">
</script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js">
</script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/scripts/util.js">
</script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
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

function jsSubmit(op){  
  	siafaForm.op.value = op;
  	var fechaInstala ="";
  	if(siafaForm.detFechaInstala.value.length <=1 ){
  		alert('Debe capturar la fecha de instalacion');
  		return false;
  	}
  	
  	siafaForm.fechaCompara.value =siafaForm.detFechaInstala.value; 
  	
  	var fechaHoraInstala = siafaForm.fechaCompara.value.split(" ");
  	var fechaInstala = fechaHoraInstala[0];
  	var datosFecha = fechaInstala.split("/");
  	var fechaTemp = new Object();  
  		fechaTemp  = siafaForm.detFechaInstala;
  	
  	siafaForm.fechaCompara.value = datosFecha[2]+ '/'+ datosFecha[1]+'/'+datosFecha[0];;
  	
  	//siafaForm.fecha_generacion.value  = 
  	//alert(datosFecha[2]+ '/'+ datosFecha[1]+'/'+datosFecha[0]);
  	
  	siafaForm.fecha_generacion.value=getDate();
  	//alert(siafaForm.fechaCompara.value);
  	if (comparaFecha(siafaForm.fecha_generacion, siafaForm.fechaCompara  ,'La fecha de instalacion debe ser mayor a hoy')==false){
  		return;
  	}
  	
  	 //siafaForm.detFechaInstala.value=fechaTemp ;
  	
  	if (!siafaForm.rbTipoDomicilio[0].checked&&
  		!siafaForm.rbTipoDomicilio[1].checked&&
  		!siafaForm.rbTipoDomicilio[2].checked&&
  		!siafaForm.rbTipoDomicilio[3].checked){
  		alert('Debe indicar en que ubicacion se realiza la instalacion ');
  		return;
  	}
  	if (siafaForm.detContacto.value ==''){
  		alert('De indicar un contacto que se encuentre en el domicilio');
  		return;
  	}
  		
  	siafaForm.submit();  
}

var uri;
var windRegresar;
var windMostrar;


function jsMostrar(idProsOper){
	siafaForm.op.value = "Editar";
	siafaForm.idProsOper.value = idProsOper;
	uri = '<%=request.getContextPath()%>/catalogos/consultaLocalizadores.do?op=' + 'Editar' + '&idProsOper=' + idProsOper;
	linkTreeMostrar(uri);
	windMostrar.show().focus();	
}
function linkTreeRegresar(uri){
	if(!windRegresar){
		windRegresar = generateWinRegresar(uri);
	}
	else if(windRegresar){
		var iframe = Ext.get('windRegresar');				  		 	
            iframe.dom.src = uri;
	}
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

function generateWinRegresar(url){
	return new Ext.Window({
           applyTo     : 'ventana',
            layout      : 'fit',
            width       : 500,
            height      : 300,
            y			: 10,
            closable	: true,
            closeAction: 'hide',
            plain       : true,
            modal		: true,
            draggable	: false,
            expandOnShow  : true,
            html: '<iFrame src="'+url+'" name="windRegresar" id="windRegresar"   style="width: 500px; height: 300px;" frameborder="10"></iFrame>',
            buttons: [{
               text     : 'Cerrar',
               handler  : function(){
               windRegresar.hide();
               jsReFresh();
                }
            }
            ]
	});
}

function generateWinMostrar(url){
	return new Ext.Window({
           applyTo     : 'ventana',
            layout      : 'fit',
            width       : 500,
            height      : 300,
            y			: 10,
            closable	: true,
            closeAction: 'hide',
            plain       : true,
            modal		: true,
            draggable	: false,
            expandOnShow  : true,
            html: '<iFrame src="'+url+'" name="windMostrar" id="windMostrar"   style="width: 500px; height: 300px;" frameborder="10"></iFrame>',
            buttons: [{
               text     : 'Cerrar',
               handler  : function(){
               //windMostrar.hide();
               //jsReFresh();
               jsGuardar();
                }
            }
            ]
	});
}

function jsReFresh(){
	siafaForm.op.value = "Consultar";
	//document.getElementById("").value = "";
	location.reload(true);
}
function jsGuardar(){alert("Entro a guardar");
	siafaForm.op.value = "Guardar";
	siafaForm.submit();
}

function jsMuestraDomicilio(){
	var elem1 = document.getElementById('dvParticular');
	var elem2 = document.getElementById('dvLaboral');
	var elem3 = document.getElementById('dvAgencia');
	var elem4 = document.getElementById('dvOtros');
	if(siafaForm.rbTipoDomicilio[0].checked == true){//particular
		elem1.style.display="block";
		elem2.style.display="none";
		elem3.style.display="none";
		elem4.style.display="none";
	}
	else if(siafaForm.rbTipoDomicilio[1].checked == true){//laborar
		elem1.style.display="none";
		elem2.style.display="block";
		elem3.style.display="none";
		elem4.style.display="none";
	}else if(siafaForm.rbTipoDomicilio[2].checked == true){//agencia
		elem1.style.display="none";
		elem2.style.display="none";
		elem3.style.display="block";
		elem4.style.display="none";
	}else if(siafaForm.rbTipoDomicilio[3].checked == true){//otro
		elem1.style.display="none";
		elem2.style.display="none";
		elem3.style.display="none";
		elem4.style.display="block";
	}
}

</script>
</head>
<body onLoad="jsMuestraDomicilio();iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">


<div id="divBody">
<html:form method="POST" action="/catalogos/consultaLocalizadores" >
<div style="visibility:hidden;" id="ventana"></div>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
            <td class="TitPrinc" align="center"><bean:message key="consultalocalizadores.titulo"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  	<tr>
  	<td>
  		<table width="100%" border="0" align="center">
			<tr>
				<td class="LabelRed" align="center" height="20">
					<DIV id="Msjs">
						<bean:write name="siafaForm" property="msg" />
					</DIV>
				</td>
			</tr>
		</table>
  	</td>
  	</tr>
  	
  </table>
  <br>

  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
    	<td>
			<table align="left" width="100%" border="0" cellspacing="0"
				cellpadding="0">
				<tr>
					<td width="5%" class="datosEtiqueta" >
						<bean:message key="menuCriteriosConsulta.contrato" />:&nbsp;&nbsp;
					</td>
					<td width="20%">
						<bean:write name="siafaForm" property="detContrato"/>
					</td>
					<td width="5%" class="datosEtiqueta" align="right"> Cliente:&nbsp;&nbsp;
					</td>
					<td colspan="3" width="70%" >
						&nbsp;<bean:write name="siafaForm" property="detCliente"/>
					</td>
					<td class="datosEtiqueta" align="left"> 
					   Instalacion:
					</td>
					<td>
						<bean:write name="siafaForm" property="estatusInstalacion"/>
					</td>
				</tr>
				
				<tr>
					<td width="5%" class="datosEtiqueta" align="right">Email:&nbsp;&nbsp;
					</td>
					<td width="20%">
						&nbsp;<bean:write name="siafaForm" property="detEmail"/> &nbsp;
					</td>
	
					<td width="5%" class="datosEtiqueta"  align="right" >Marca:&nbsp;&nbsp;
					</td>
					<td width="20%">
						
						&nbsp;<bean:write name="siafaForm" property="detMarca"/> &nbsp;
					</td>
					<td width="5%" class="datosEtiqueta" align="right">Modelo:&nbsp;&nbsp;
					</td>
					<td width="45%">
						&nbsp;<bean:write name="siafaForm" property="detModelo"/> &nbsp;
					</td>
				</tr>
				
				<tr>
					<td width="5%" class="datosEtiqueta" align="right">Serie:&nbsp;&nbsp;
					</td>
					<td width="20%">
						&nbsp;<bean:write name="siafaForm" property="detSerie"/> &nbsp;
					</td>
	
					<td width="5%" class="datosEtiqueta" align="right">Motor:&nbsp;&nbsp;
					</td>
					<td width="20%">
						&nbsp;<bean:write name="siafaForm" property="detMotor"/> &nbsp;
					</td>
					<td  class="datosEtiqueta" width="5%" >Año: &nbsp;&nbsp; </td>
					<td   width="45%" styleClass="datosTxtEntrada">
						&nbsp;<bean:write name="siafaForm" property="detAnio"/> &nbsp;
					</td>
				</tr>				
				<tr>
					<td width="5%" class="datosEtiqueta" >Fecha-Hora &nbsp; instalacion:&nbsp;&nbsp;
					</td>
					<td width="20%">
						<input type="text" name="detFechaInstala"  size="15"
							value="<bean:write name="siafaForm"	property="detFechaInstala"/>"
								readonly="readonly" id="detFechaInstala" class="datosTxtEntrada">
								
						<img src="/siafa/media/images/calendar.gif" id="imgCalendario1"
									border="0" />
								<script type="text/javascript">
									Calendar.setup( {
										inputField : "detFechaInstala",
										ifFormat : "%Y/%m/%d %H:%M",
										button : "imgCalendario1",
										showsTime : true
									});
								</script>
					</td>
	
					<td width="5%" class="datosEtiqueta" >Contacto:&nbsp;&nbsp;	
					</td>
					<td colspan="2" width="25%">
						<html:text onkeypress="keyPressStr2(1);" name="siafaForm" property="detContacto" styleId="detContacto"  size="33" 
							styleClass="datosTxtEntrada" />
					</td>		
					
					<td width="45%">&nbsp;	
					</td>			
				</tr>
				<tr>
					<td colspan="6" >
						<table border="0">
							<tr>
							<td width="15%" class="datos" align="right">Tipo Domicilio:</td>
							<td width="10%" align="right">Particular:</td>
							<td width="5%"> <html:radio property="rbTipoDomicilio" onclick="jsMuestraDomicilio();" styleId="rbTipoDomicilio" value="1"/> <br>	</td>
							<td width="10%" align="right">Laboral:	</td>
							<td width="5%"><html:radio property="rbTipoDomicilio" onclick="jsMuestraDomicilio();" styleId="rbTipoDomicilio" value="2"/><br></td>
							<td width="10%" align="right">Agencia:</td>
							<td width="5%"><html:radio property="rbTipoDomicilio" onclick="jsMuestraDomicilio();" styleId="rbTipoDomicilio" value="3"/></td>										
							<td width="10%" align="right">Otro:</td>
							<td width="5%"><html:radio property="rbTipoDomicilio" onclick="jsMuestraDomicilio();" styleId="rbTipoDomicilio" value="4"/></td>
						</table>
					</td>
				</tr>
			</table>
		</td>
	</tr>
	<tr>
		<td>
			<table align="left" width="90%" border="0" cellspacing="0"
						cellpadding="0">
				<tr>					
					<td>
						<div id="dvParticular" style="display: none;">
							<table align="left" width="100%" border="0" cellspacing="0" cellpadding="0">
								<thead>
								  <tr>
								  	<th width="0%"></th>
								     <th width="35%">Calle</th>
								     <th width="35%">Colonia</th>
								     <th width="15%">Ciudad</th>
								     <th width="15%">Estado</th>
								  </tr>
								</thead>	
								<tr>
									<td>
										<html:hidden property="idDomParticular" styleId="idDomParticular"/>
									</td>
									<td>
										<bean:write name="siafaForm" property="domParticular.calle" />&nbsp;
										<bean:write name="siafaForm" property="domParticular.numeroExt" />
									</td>
									<td>
										<bean:write name="siafaForm" property="domParticular.colonia" />
									</td>
									<td>
										<bean:write name="siafaForm" property="domParticular.catCiudades.descripcion" />
									</td>
									<td>
										<bean:write name="siafaForm" property="domParticular.catEstados.descripcion" />	
									</td>
								</tr>
							</table>
						</div>
					</td>
				</tr>
				
				<tr>					
					<td>
						<div id="dvLaboral" style="display: none;">
							<table align="left" width="100%" border="0" cellspacing="0" cellpadding="0">
								<thead>
								  <tr>
								  	<th width="0%"></th>
								     <th width="35%">Calle</th>
								     <th width="35%">Colonia</th>
								     <th width="15%">Ciudad</th>
								     <th width="15%">Estado</th>
								  </tr>
								</thead>	
								<tr>
									<td>
										<html:hidden property="idDomEmpleo" styleId="idDomEmpleo"/>
									</td>
								<td>
									<bean:write name="siafaForm" property="domEmpleo.calle" />&nbsp;
									<bean:write name="siafaForm" property="domEmpleo.numeroExt" />
								</td>
								<td>
									<bean:write name="siafaForm" property="domEmpleo.colonia" />			
								</td>
								<td>
									<bean:write name="siafaForm" property="domEmpleo.catCiudades.descripcion" />			
								</td>
								<td>
									<bean:write name="siafaForm" property="domEmpleo.catEstados.descripcion" />				
								</td>
								</tr>
							</table>
						</div>
					</td>
				</tr>
				
				<tr>
					<td>
						<div id="dvAgencia" style="display: none;">
							<table align="left" width="100%" border="0" cellspacing="0" cellpadding="0">
								<thead>
								  <tr>
								  	<th width="0%"></th>
								     <th width="35%">Calle</th>
								     <th width="35%">Colonia</th>
								     <th width="15%">Ciudad</th>
								     <th width="15%">Estado</th>
								  </tr>
								</thead>	
								<tr>
									<td>
										<html:hidden property="idDomAgencia" styleId="idDomAgencia"/>					
									</td>
								<td>
									<bean:write name="siafaForm" property="domAgencia.calle" />&nbsp;
									<bean:write name="siafaForm" property="domAgencia.numeroExt" />
								</td>
								<td>
									<bean:write name="siafaForm" property="domAgencia.colonia" />			
								</td>
								<td>
									<bean:write name="siafaForm" property="domAgencia.catCiudades.descripcion" />			
								</td>
								<td>
									<bean:write name="siafaForm" property="domAgencia.catEstados.descripcion" />				
								</td>
								</tr>
							</table>
						</div>
					</td>
				</tr>
				<tr>
					<td>
						<div id="dvOtros" style="display: none;">
							<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center" id="tbDom">
								<tr>
									<td class="SubTit" colspan="9">
										<bean:message key="domicilio.titulo.actual"/>
									</td>
								</tr>
								<tr><td colspan="9">&nbsp;	</td></tr>
								
								<tr>
									<td class="datos">
										<bean:message key="Actualiza.calle"/>
									</td>
									<td>
										<html:select property="cboCalle" styleId="cboCalle" title="Opci&oacute;n de Calle">
											<html:option value="" key="seleccionar"/>
											<html:optionsCollection property="listaCalles" label="descripcion" value="clave" />
										</html:select>
										<br>
									</td>
									<td valign="middle" colspan="2" align="left">
										<html:text property="txtCalle" styleId="txtCalle"
											size="28" maxlength="60" onkeypress="keyPressStr2(1);" />
									</td>
									<td class="datos">
										<bean:message key="domicilio.noExt"/>
									</td>
									<td>
										<html:text property="txtNoExt" size="5"
											styleId="txtNoExt" maxlength="30"
											onkeypress="keyPressStr2(1);" />
									</td>
									<td class="datos">
										<bean:message key="domicilio.noInt"/>
									</td>
									<td>
										<html:text property="txtNoInt" size="5"
											styleId="txtNoInt" maxlength="30"
											onkeypress="keyPressStr2(1);" />
									</td>
								</tr>
							</table>	
							<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center" id="tbDom">	
								<tr>
									<td class="datos">Cod. Post.
									</td>
									<td>
										<html:text property="txtCP" size="6" maxlength="5"
											onkeypress="return KeyPressNum(0,0,this)"
											onblur="if (jsVerficaCeros(this)){ jsValidarCodigoPostal(this,siafaForm.cboEstado, siafaForm.cboCiudad, siafaForm.cboColonia); }" />
									</td>
									<td class="datos">
										<bean:message key="domicilio.estado"/>
									</td>
									<td>
										<html:select property="cboEstado" styleId="cboEstado"
											onchange="" style="Width:165px;">
											<html:optionsCollection property="listEdo"
												label="nombre" value="valor" />
										</html:select>																	
									</td>
								</tr>
								<tr>
									<td class="datos">
										<bean:message key="domicilio.ciudad"/>
									</td>
									<td>
										<html:select property="cboCiudad" styleId="cboCiudad"
											onchange="" style="Width:200px;">
											<html:optionsCollection property="listCd"
												label="nombre" value="valor" />
										</html:select>																	
									</td>
									<td class="datos">
										<bean:message key="domicilio.colonia"/>
									</td>
									<td>
										<html:select property="cboColonia" styleId="cboColonia"
											onchange="" style="Width:200px;">
											<html:optionsCollection property="listCol"
												label="nombre" value="valor" />
										</html:select>
									</td>
								</tr>
								<tr>
									<td colspan="4" height="4"></td>
								</tr>
							</table>
						</div>
					</td>
				</tr>
			</table>
		</td>
	</tr>
	
    <tr>
    	<td>
    		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  		<tr height="25"><td colspan="1"></td></tr>            
		  		<tr height="25">
            		<td colspan="1" align="center">
            			<a href="#" type="button" class="boton" id="controlador" onclick="jsSubmit('Guardar')" >Actualizar</a>
            		</td>
            	</tr>
            </table>
    	</td>
    </tr>
  	<html:hidden property="op" styleId="op"/>
  	<html:hidden property="idProsOper" styleId="idProsOper"/>
  	<html:hidden property="idDomAlterno" styleId="idDomAlterno"/>
	<html:hidden property="cboOficina" styleId="cboOficina"/>
	<html:hidden property="detContrato" styleId="detContrato"/>
	<html:hidden property="detCliente" styleId="detCliente"/>
	<html:hidden property="detEmail" styleId="detEmail"/>
	<html:hidden property="detMarca" styleId="detMarca"/>
	<html:hidden property="detModelo" styleId="detModelo"/>
	<html:hidden property="detSerie" styleId="detSerie"/>
	<html:hidden property="detMotor" styleId="detMotor"/>
	<html:hidden property="detAnio" styleId="detAnio"/>
	<html:hidden property="fecha_generacion" />
	<html:hidden property="fechaCompara" />
	  	
</table>
</html:form>
</div>
</body>
</html>
