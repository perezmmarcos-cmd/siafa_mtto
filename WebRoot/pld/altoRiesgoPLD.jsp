<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
<title>:: FINANMADRID :: PLD</title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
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


<script>

var uri;
var windMostrar;

	function jsVerificarF5(){
		var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}

	function jsLimpiar() {
		
		document.getElementById('idProsOper').value = "";
		document.getElementById('fechaInicial').value = "";
		document.getElementById('contrato').value = "";
		document.getElementById('tipoPersona').value = ""
		comboEstatus = document.getElementById('estatusId').value = "";
		comboEstatus.selectedIndex ="";
		document.getElementById('paternoCliente').value = "";
		document.getElementById('maternoCliente').value = "";
		document.getElementById('nombreCliente').value = "";
		document.getElementById('op').value="init";
		document.forms[0].submit();
	}
	
	function jsConsultarPLD() {
		    document.getElementById('op').value="consultar";
			document.getElementById("idProsOper").value;
			document.getElementById("contrato").value;
			document.forms[0].submit();	
	}
	
	function jsMostrar(dictamen){
		document.getElementById('op').value = "Mostrar";
		document.getElementById('dictamen').value = dictamen;
		uri = '<%=request.getContextPath()%>/ClientesAltoRiesgoPldAction.do?op=' + 'mostrar' + '&dictamen=' + dictamen;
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
	               windMostrar.hide();
	               jsReFresh();
	                }
	            }
	            ]
		});
	}
	
	function jsReFresh(){
		document.getElementById('op').value = "consultar";
		location.reload(true);
	}
	
</script>
</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/ClientesAltoRiesgoPldAction">
<div style="visibility:hidden;" id="ventana"></div>
	<table align="left" width="100%"  border="0">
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
	
		<tr>
			<td align="center" class="SubTit" >
				Clientes Alto Riesgo
			</td>
		</tr>

		<tr class="pestana" align="left">
			<td>
				<table width="100%">
					<tr>
						<td align="left">
							<table width="100%" cellspacing="0" cellpadding="0" border="0">
								<tr>
									<td align="left" class="SubTit" width="100%">
										Busqueda
									</td>
								</tr>
								<tr>
									<td height="8px">
									</td>
								</tr>
								<tr>
									<td>
										<table align="left" border="0">
								<tr>
									<td class="datos" align="left" width="10%">
										Num. Solicitud
										:
									</td>
									<td align="left" width="20%">
										<nested:text
											property="idProsOper"  styleClass="input-upper" size="7"
											maxlength="6"
											onblur="trimTextBox(this);eliminarDobleEspacio(this);jsValidarSolicitud();" />
									</td>
									<td class="datos" align="right" width="10%">
										Estatus
										:
									</td>
									<td align="left" width="30%">
										<nested:select property="estatusId">
											<nested:optionsCollection label="descripcion" value="cveStatus" property="estatusList" />
										</nested:select>
									</td>
									
								</tr>
								<tr>
									<td class="datos" align="left" width="10%">
										Contrato
										:
									</td>
									<td align="left" width="20%">
										<nested:text name="frmAltoRiesgoPld" property="contrato"  styleClass="input-upper" size="20" maxlength="80" onkeypress="return KeyPressNum(0,0,this)" onblur="jsValidarContrato();" />
									</td>
									<td class="datos" align="right" width="10%">
										Fecha Activación:
										:
									</td>
			
									<td width="30%">
						                <html:text name="frmAltoRiesgoPld" property="fechaInicial" styleId="fechaInicial" readonly="true" styleClass="datosTxtEntrada" />
				                		<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario" border="0"/>             
					                	<script type="text/javascript">
					                  		Calendar.setup({
					                  		inputField     :    "fechaInicial",
					                  		ifFormat       :    "%d/%m/%Y",
					                  		button         :    "imgCalendario"});
					                	</script>
				                	</td>
							
								</tr>
							</table>
						</td>
					</table>
				</td>
			</tr>

			<tr>
				<td align="left" class="SubTit" >
					Búsqueda por Cliente 
				</td>
			</tr>

			<tr>
				<td class="titulo-detalle" align="left" >
					<table border="0">
						<tr>
							<td class="datos" align="left">
								Nombre o Raz&oacute;n Social
								:
							</td>
							<td>
								<nested:text
														property="nombreCliente"
														 size="50" maxlength="50" title="Nombre"
														styleClass="input-upper"
														onkeypress="return keyPressStr2(0)"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
												</td>
												<td class="datos" align="left">
													Paterno (Físicas)
													:
												</td>
												<td>
													<nested:text
														property="paternoCliente"
														 size="15" maxlength="15" title="Paterno"
														styleClass="input-upper"
														onkeypress="return keyPressStr2(0)"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>
												<td class="datos" align="left">
													Materno (Físicas)
													:
												</td>
												<td>
													<nested:text
														property="maternoCliente"
														size="15" maxlength="15" title="Materno"
														styleClass="input-upper"
														onkeypress="return keyPressStr2(0)"
														onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
												</td>

											</tr>
										</table>
									</td>
								</tr>

								<tr>
									<td>
										<table width="20%">
											<tr>
												<td align="left">
			                  						<html:button property="btnSearch" value="Consultar" styleClass="boton"  onclick="jsConsultarPLD();"/>
												</td>
												<td align="left">
								                  	<html:button property="btnClean" value="Limpiar" styleClass="boton"  onclick="jsLimpiar();"/>
												</td>
											</tr>
										</table>
									</td>
								</tr>

							</table>
						</td>
					</tr>
					<tr>
						<td align="left">
							<display:table 
							  name="frmAltoRiesgoPld.listaGrid"
							  id="iterador" 
							  pagesize="10"
							  class="EstiloFM" 
							  style="Width: 100%;"
							  requestURI="/ClientesAltoRiesgoPldAction.do?op=init"
							  >
								<display:column title="Número Contrato" headerClass="hd11" style="Width:10%;">
									${iterador.contrato}
								</display:column>
								<display:column title="Número Solicitud" headerClass="hd11" style="Width:10%;" >
									${iterador.idProsOper}
							    </display:column>
								<display:column title="Estatus Solicitud" headerClass="hd6" style="Width:10%; text-align: center;">
									${iterador.estatus}
								</display:column>
								<display:column title="Nombre del Titular" headerClass="hd11" style="Width:30%; text-align: left;">
									${iterador.nombreCompleto}
								</display:column>
								<display:column title="Fecha Activacion"  headerClass="hd11" style="Width:15%; text-align: center;">
									${iterador.fechaActivacionFormat}
								</display:column>
								<display:column title="Proximo Vencimiento" headerClass="hd11" style="Width:15%; text-align: center;">
									${iterador.fechaVencimientoFormat}
								</display:column>
						     	<display:column title="Dictamen" headerClass="hd11"  style="Width:10%;">
									<html:link href="javaScript:jsMostrar('${iterador.dictamen}')">
										<img src="<%=request.getContextPath()%>/media/images/modificar.gif" alt="Ver dictamen" width="18px" height="12px" border="0" hspace="0" vspace="0" />
									</html:link>
								</display:column>	
								
							</display:table>
						</td>
					</tr>
	</table>

	<nested:hidden name="frmAltoRiesgoPld" property="op" styleId="op" />
	<nested:hidden name="frmAltoRiesgoPld" property="contrato" styleId="contrato"/>
	<nested:hidden name="frmAltoRiesgoPld" property="tipoPersona" styleId="tipoPersona"/>
	<nested:hidden name="frmAltoRiesgoPld" property="idAsignacionSolPres" styleId="idAsignacionSolPres"/>
	<nested:hidden name="frmAltoRiesgoPld" property="idDatosPerNivel" styleId="idDatosPerNivel"/>
	<nested:hidden name="frmAltoRiesgoPld" property="cvePerfil" styleId="cvePerfil"/>
	<nested:hidden name="frmAltoRiesgoPld" property="estatusId" styleId="estatusId"/>
	<nested:hidden name="frmAltoRiesgoPld" property="paternoCliente" styleId="paternoCliente"/>
	<nested:hidden name="frmAltoRiesgoPld" property="maternoCliente" styleId="maternoCliente"/>
	<nested:hidden name="frmAltoRiesgoPld" property="nombreCliente" styleId="nombreCliente"/>
	<nested:hidden name="frmAltoRiesgoPld" property="paternoPrescriptor" styleId="paternoPrescriptor"/>
	<nested:hidden name="frmAltoRiesgoPld" property="maternoPrescriptor" styleId="maternoPrescriptor"/>
	<nested:hidden name="frmAltoRiesgoPld" property="nombrePrescriptor" styleId="nombrePrescriptor"/>
	<nested:hidden name="frmAltoRiesgoPld" property="rfcPrescriptor" styleId="rfcPrescriptor"/>
	<nested:hidden name="frmAltoRiesgoPld" property="idPersona" styleId="idPersona"/>
	<nested:hidden name="frmAltoRiesgoPld" property="rfc" styleId="rfc"/>
	<nested:hidden name="frmAltoRiesgoPld" property="dictamen" styleId="dictamen"/>
	<nested:hidden name="frmAltoRiesgoPld" property="idProsOper" styleId="idProsOper"/>
	
</html:form>
</div>
</body>
</html>