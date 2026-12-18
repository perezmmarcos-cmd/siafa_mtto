<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo" /></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css"
	rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css"
	href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" />
<link rel="stylesheet" type="text/css"
	href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />
<script language="javascript"
	src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type='text/javascript'
	src='<%=request.getContextPath()%>/engine.js'></script>
<script type='text/javascript'
	src='<%=request.getContextPath()%>/util.js'></script>
<script type='text/javascript'
	src='<%=request.getContextPath()%>/interface/autorizaciones.js'></script>
<script type='text/javascript'
	src='<%=request.getContextPath()%>/interface/catalogos.js'></script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<script src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

<script>
function jsVerificarF5(){
	var tecla=window.event.keyCode;
	if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
	}
}
function verificaGuardo(){
	var motivosSeleccionados=obtieneMotivosSeleccionados();
	alert(motivosSeleccionados);
}
function jsCancelar(){						
		window.parent.jsCloseExcepcion(); 			
}		

function jsEnviar(op) {
	var motivosSeleccionados='';
	if(op=='Guardar'){
		motivosSeleccionados=obtieneMotivosSeleccionados();
		if(motivosSeleccionados==""){
			alert('No ha seleccionado algun motivo de excepcion' );
	        return;
		}
			
		var sel = document.getElementById("catPerfilExcepcion");
			
		for (var i=0, len=sel.options.length; i<len; i++) {
	        opt = sel.options[i];
 	        if ( opt.selected && opt.value=='0' ) {
 	        	alert('Debe seleccionar un perfil' );
 	        	return;
 	        }	
		}	
			
	}
	
	autorizacionesHomeForm.hayExcepcion.value = op;
	
	mostrarMascara();
	autorizacionesHomeForm.submit();
}

	function obtieneMotivosSeleccionados() {
		var sel = document.getElementById("catMotivoExcepcionSel");
		var seleccionados  = document.getElementById("motivosSeleccionados");
		
	    var opts = [], opt;
	    var seleccionadosValues  ="";
	    var count=0;

	    for (var i=0, len=sel.options.length; i<len; i++) {
	        opt = sel.options[i];
	        
	        
	        	if(count ==0)
	        		seleccionadosValues = opt.value;
	        	else
	        		seleccionadosValues = seleccionadosValues+',' +opt.value;
	            count++;

	    }
	    // return array containing references to selected option elements
	    seleccionados.value =  seleccionadosValues;
	    return seleccionadosValues;
	}
	function validaDatosExcepciones(){ 
		var divExce		= document.getElementById('dvExcepciones');
		var divMotivos		= document.getElementById('dvMotivos');
		
		var cboEstatus = document.getElementById('catStatusOperacion.cveStatus');
		var seleccionados  			= document.getElementById("motivosSeleccionados");
		
		var sel = document.getElementById("catMotivoExcepcion.idExcepcion");
		
		if(cboEstatus.value == 4){//aprobado
			divExce.style.display="block";
			divMotivos.style.display="block";
		}
		if(seleccionados.value!=""){
			divExce.style.display="block";
			divMotivos.style.display="block";
		}else{
			divExce.style.display="none";
			divMotivos.style.display="none";
		}
		
	}
		
function insertarMotivo() {
    obj=document.getElementById('catMotivoExcepcion');
    if (obj.selectedIndex==-1) return;
    valor=obj.value;
    txt=obj.options[obj.selectedIndex].text;
    obj.options[obj.selectedIndex]=null;
    obj2=document.getElementById('catMotivoExcepcionSel');
    opc = new Option(txt,valor);
    eval(obj2.options[obj2.options.length]=opc);
}

function eliminarMotivo(){
    obj2=document.getElementById('catMotivoExcepcionSel');
    if (obj2.selectedIndex==-1) return;
    valor=obj2.value;
    txt=obj2.options[obj2.selectedIndex].text;
    obj2.options[obj2.selectedIndex]=null;
    obj1=document.getElementById('catMotivoExcepcion');
    opc = new Option(txt,valor);
    eval(obj1.options[obj1.options.length]=opc);
}

function cargaDatos(){
	if (autorizacionesHomeForm.mensajeExito.value == 'El estatus ha sido modificado correctamente!'){
		alert(autorizacionesHomeForm.mensajeExito.value);
		autorizacionesHomeForm.motivosSeleccionados.value='asadad';
		window.parent.jsCloseExcepcion();
	}
}
</script>
</head>
<body onload="iniciaMascara();cargaDatos();"
	onKeyDown="javascript:jsVerificarF5()">
	<html:form method="POST" action="/excepciones">
		<div id="divMascara"
			style="width:100%; height:100%;position: absolute; top:0; left:0;text-align:center;opacity:0.5;filter:alpha(opacity=50); background-color: #000000;">
			<table width="100%" height="100%" border="0" cellpadding="0"
				cellspacing="0">
				<tr>
					<td valign="middle" align="center">
						<table border="0" cellpadding="0" cellspacing="0">
							<tr>
								<td><img
									src="<%=request.getContextPath()%>/images/Ventana_procesando.gif"></td>
							</tr>
							<tr>
								<td align="left"><font class="textSub">Cargando
										página...</font></td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</div>
		<div id="divBody">
			<table width="100%" border="0" cellspacing="0" cellpadding="0"
				align="center">
				<tr>
					<td class="SubTit" align="center"><bean:message
							key="Autorizaciones.DetalleSolicitud.excepciones" /></td>
				</tr>
				<tr>
					<td class="mensaje"><logic:messagesPresent message="true">
							<html:messages id="message" message="true">
								<bean:write name="message" />
							</html:messages>
						</logic:messagesPresent></td>
				</tr>

				<tr>
					<td class="Estilo3" align="center"><logic:messagesPresent>
							<html:messages id="error">
								<bean:write name="error" />
							</html:messages>
						</logic:messagesPresent></td>
				</tr>

				<tr>
					<td align="left">
						<table width="100%" align="left">
							<tr>
								<td  valign="top" colspan="2">
									<table width="100%" border="0"
										style="width: 100%; border-style:ridge ; border-top-width: 3px; border-bottom: 3px; border-right: 3px; border-left: 3px;">
										<tr>
											<td >
												<table width="100%" border="0">
													<tr>
														<td class="datos3" style="Width:110px;">
															Agregue Motivo(s) de excepcion:
														</td>
														<td>
															<nested:select property="catMotivoExcepcion" style="Width:180px;"
																styleId="catMotivoExcepcion" size="10"
																multiple="true"
																alt="Para seleccion multiple hacer ctrl+click">
																<nested:optionsCollection label="descripcion"
																	value="idExcepcion" property="excepcionList" />
															</nested:select></td>
														<td align="left" >
															<div align="center">
																<html:button property="btnConsultar" 
																	value="Agregar >>" styleClass="boton"
																	onclick="insertarMotivo()" />
																<br>
																<html:button property="btnConsultar" value="<< Quitar"
																	styleClass="boton" onclick="eliminarMotivo()" />
																<br>
															</div>
														</td>
														<td >
															<nested:select   style="Width:180px;"
																property="catMotivoExcepcionSel"
																styleId="catMotivoExcepcionSel" size="10"
																multiple="true"
																alt="Para seleccion multiple hacer ctrl+click">
																<nested:optionsCollection label="descripcion"
																	value="idExcepcion" property="excepcionListSel" />
															</nested:select>
														</td>
													</tr>
													
												</table>
											</td>
										</tr>
										<tr>
											<td>
											<table  width="100%" border="0">
											<tr >
													<td class="datos3">Perfil  :</td>
													<td><nested:select
																	property="catPerfilExcepcion.idPerfExcepcion"
																	styleId="catPerfilExcepcion">
																	<nested:optionsCollection label="perfilExcepcion"
																		value="idPerfExcepcion" property="perfilExcepcionList" />
																</nested:select>
													</td>
													
														
													</tr>
											</table>
											</td>
										</tr>
										
										<logic:equal name="autorizacionesHomeForm" property="visorCatalogoClasificacion" value="VISIBLE">
										<tr>
											<td>
											<table  width="100%" border="0">
											<tr >
													<td class="datos3">Clasif:</td>
													<td>
													<nested:select property="catalogoClasificacion" styleId="catalogoClasificacion">                                                     
																	<html:option value="0">Seleccione</html:option>
																	<html:option value="1">ALTO</html:option>
																	<html:option value="2">MEDIO</html:option>
																	<html:option value="3">BAJO</html:option>
													</nested:select>
													</td>
													
														
													</tr>
											</table>
											</td>
										</tr>
										</logic:equal>
									</table>
								</td>
							</tr>
						</table>

					</td>
				</tr>

			</table>
		</div>
		<html:hidden name="autorizacionesHomeForm" property="op" />
		<html:hidden name="autorizacionesHomeForm" property="idProsOper" />
		<html:hidden name="autorizacionesHomeForm" property="idPersona" />
		<html:hidden name="autorizacionesHomeForm" property="prescriptor" />
		<html:hidden name="autorizacionesHomeForm" property="mensajeExito" />
		<html:hidden name="autorizacionesHomeForm"	property="motivosSeleccionados" />
		<html:hidden name="autorizacionesHomeForm" property="catStatusOperacion.cveStatus" />
		<html:hidden name="autorizacionesHomeForm" property="hayExcepcion" />
		<html:hidden name="autorizacionesHomeForm" property="origen" />
	</html:form>
</body>
</html>
