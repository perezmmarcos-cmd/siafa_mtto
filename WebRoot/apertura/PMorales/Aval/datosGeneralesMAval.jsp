
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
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
		<title>:: FINANMADRID :: Apertura</title>
		<meta http-equiv="Content-Type"
			content="text/html; charset=ISO-8859-1">
		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
		<script language="javascript" src="<%=request.getContextPath()%>/scripts/fm-1.0.0.js"></script>	
	<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css"
		rel="stylesheet" type="text/css">
		
		
	<script language="javascript"
		src="<%=request.getContextPath()%>/scripts/util.js"></script>		
		<script type="text/javascript">
		
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
			function jsGuardar() {
				var idProsOper = frmDatosGeneralesMAval.idProsOper.value;
				var idPersonaAval = frmDatosGeneralesMAval.idPersonaAval.value;
				var rfc = frmDatosGeneralesMAval.txtCliRfc.value;
				var msgValidacion = validarRequeridos('frmDatosGeneralesMAval');
				
				if (msgValidacion != '') {
					 alert(msgValidacion);
				 } else {
					 apertura.existeEnLaMismaOperacion(idProsOper, idPersonaAval, 'MORAL', rfc,
			    		function(data){
			    			if (data){    				
			    				alert('Imposible continuar con la operacion, el RFC ya ha sido registrado para esta operación');
					    	} else {
					    		apertura.existeEnOtraOperacion(idProsOper, 'MORAL', rfc,
						    		function(data){
						    			if (data){
											if (!confirm('El RFC está asociado a otra(s) operacion(es), ¿Desea continuar?')){
								   				document.frmDatosGeneralesMAval.txtPaterno.focus();
								   				return;
								   			} 
								    	}
								    	frmDatosGeneralesMAval.op.value	= 'Guardar';
								    	 mostrarMascara();
										frmDatosGeneralesMAval.submit();
						    		}
						    	);
					    	} 
			    		}
			    	);
				} 
			}
			
	        function jsCarga(){
		        Habilitacombo(document.frmDatosGeneralesMAval.cboEstado,false);
		        Habilitacombo(document.frmDatosGeneralesMAval.cboCiudad,false);
		        Habilitacombo(document.frmDatosGeneralesMAval.cboTipoTel1,false);
		        Habilitacombo(document.frmDatosGeneralesMAval.cboTipoTel2,false);
		        Habilitacombo(document.frmDatosGeneralesMAval.cboTipoTel3,false);
		        
		        posicionaCombo(document.frmDatosGeneralesMAval.cboTipoTel1,2);
		        posicionaCombo(document.frmDatosGeneralesMAval.cboTipoTel2,2);
		        posicionaCombo(document.frmDatosGeneralesMAval.cboTipoTel3,5);
		        
			}					
	
			function jsValidaLongitudTel(aux) {
				var digitos = 0;
				var lada;
				var telefono;
				if(aux == 1 ){
					lada =  document.frmDatosGeneralesMAval.txtLada1.value;
					telefono =  document.frmDatosGeneralesMAval.txtTelefono1.value;
				}
				if(aux == 2 ){
					lada =  document.frmDatosGeneralesMAval.txtLada2.value;
					telefono =  document.frmDatosGeneralesMAval.txtTelefono2.value;
				}
				if(aux == 3 ){
					lada =  document.frmDatosGeneralesMAval.txtLada3.value;
					telefono =  document.frmDatosGeneralesMAval.txtTelefono3.value;
				}
				lada = new String (lada);
				lada = trim(lada);
		
				telefono = new String (telefono);
				telefono = trim(telefono);
				if (lada.length > 0 || telefono.length > 0){
					digitos = Number(lada.length) + Number(telefono.length);
					if(digitos < 10 || digitos > 10){
						alert("Verifique: Lada y Telefono - Longitud Incorrecta");
						if(aux == 1 ){
							document.frmDatosGeneralesMAval.txtLada1.value = "";
							document.frmDatosGeneralesMAval.txtTelefono1.value = "";
							document.frmDatosGeneralesMAval.txtExtension1.value = "";
							document.frmDatosGeneralesMAval.txtLada1.focus();
						}
						if(aux == 2 ){
							document.frmDatosGeneralesMAval.txtLada2.value = "";
							document.frmDatosGeneralesMAval.txtTelefono2.value = "";
							document.frmDatosGeneralesMAval.txtExtension2.value = "";
							document.frmDatosGeneralesMAval.txtLada2.focus();
						}
						if(aux == 3 ){
							document.frmDatosGeneralesMAval.txtLada3.value = "";
							document.frmDatosGeneralesMAval.txtTelefono3.value = "";
							document.frmDatosGeneralesMAval.txtExtension3.value = "";
							document.frmDatosGeneralesMAval.txtLada3.focus();
						}
					}
				}
			}
		
			function jsFechaEscrituraPoderes() {
				MuestraCalendario(frmDatosGeneralesMAval.txtFechaEscrituraPod,'<%=request.getContextPath()%>/general/','false');
				if (validarFechaActual(frmDatosGeneralesMAval.txtFechaEscrituraPod)){
					if (!FechaMenor(frmDatosGeneralesMAval.txtFechaEscrituraPub,frmDatosGeneralesMAval.txtFechaEscrituraPod)) {
						frmDatosGeneralesMAval.txtFechaEscrituraPod = "";
						frmDatosGeneralesMAval.txtFechaEscrituraPod.focus();
						
					}
				}
			}
			
			function jsFechaEscrituraPublica() {
				MuestraCalendario(frmDatosGeneralesMAval.txtFechaEscrituraPub,'<%=request.getContextPath()%>/general/','false'); 
				if (!validarFechaActual(frmDatosGeneralesMAval.txtFechaEscrituraPub)){
					frmDatosGeneralesMAval.txtFechaEscrituraPub.value = "";
					frmDatosGeneralesMAval.txtFechaEscrituraPub.focus();
					
				}
			}
	
			function validaFechaActual(txtFec){
	        	var inicio = txtFec.value.substring(6,10) + "/" + txtFec.value.substring(3,5) + "/" + txtFec.value.substring(0,2);
			 	var dFechaHoy = new Date();
			  	var dFecha = new Date(inicio);
			  	if(dFecha > dFechaHoy) {
			    	alert("No puede ingresar una fecha mayor a la de hoy");
			  	  	txtFec.value="";
			  	}
			}
			window.name="datosGenerales";
			
		</script>
		<STYLE type="text/css">
			A:link {
				COLOR: red;
				TEXT-DECORATION: none
			}
			A:visited {
				COLOR: red;
				TEXT-DECORATION: none
			}
			A:active {
				TEXT-DECORATION: none
			}
			A:hover {
				COLOR: blue;
				TEXT-DECORATION: underline
			}
			.Estilo3 {
				color: #FF0000
			}
		</STYLE>
	</head>
	<body onload="iniciaMascara();jsCarga();" class="GridItem" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
		<html:form action="/DatosGeneralesMAval" method="POST"
			styleId="frmDatosGeneralesMAval">
			<table align="center" width="95%">
				<tr class="pestana" align="center">
					<td width="100%">
						<table width="100%">
							<tr>
								<td colspan="4" align="center" class="TitPrinc">
									Apertura de Cr&eacute;ditos
								</td>
							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<td>
						<%@include file="../../menu.jsp"%>
					</td>
				</tr>
				<tr>
					<td width="100%">
						<table width="95%" border="0" align="center" cellpadding="0"
							cellspacing="0">
							<tr>
								<td>
									<table width="95%" border="0" cellpadding="0" cellspacing="0"
										align="center">
										<tr>
											<td colspan="4">
												<table border="0" cellpadding="0" cellspacing="0">
													<tr>
														<td colspan="6" class="SubTit">
															&nbsp;Aval
														</td>
													</tr>
													<tr>
														<td class="datos">
															Raz&oacute;n&nbsp;Social
														</td>
														<td>
															<html:text property="txtRazonSocial" styleId=""
																maxlength="100" size="60"
																title="Raz&oacute;n&nbsp;Social"
																onkeypress="keyPressStr6()" />
															<span class="Estilo3">*</span>
														</td>
														<td class="datos">
															Fecha&nbsp;de&nbsp;Acta&nbsp;Constitutiva
														</td>
														<td>
															<html:text property="txtFechaEscrituraPub" styleId="txtFechaEscrituraPub"
																maxlength="10" size="10"
																title="Fecha&nbsp;de&nbsp;Acta&nbsp;Constitutiva"
																readonly="true" />
															<a
																href="javascript:MuestraCalendario(document.frmDatosGeneralesMAval.txtFechaEscrituraPub,'<%=request.getContextPath()%>/general/','false'); validaFechaActual(document.frmDatosGeneralesMAval.txtFechaEscrituraPub);">
																<img alt="Indicar la fecha" align="middle" border="0"
																	src="<%=request.getContextPath()%>/images/calendar.gif">
															</a>
															<span class="Estilo3">*</span>
														</td>
														<td class="datos">
															R.F.C.
															<br>
															<span class="Campo">XXXAAMMDDXXX</span>
														</td>
														<td>
															<html:text property="txtCliRfc" styleId="" maxlength="12"
																size="14" title="R.F.C." onkeypress="keyPressStr2(1);"
																onblur="" />
															<span class="Estilo3">*</span>
														</td>
													</tr>
													
					  <tr>
                   		            <td width="75" class="datos">Regimen Fiscal: <br></td>
									<td>
										<html:select property="comboRegimenFiscal" styleId="comboRegimenFiscal">
										<html:optionsCollection property="listaRegimenFiscal" label="nombre" value="valor" />
										</html:select>
									<span class="Estilo3">*</span>	
									</td>
		     					
				         
                       </tr>
													
													
													
													
													<tr>
														<td colspan="6" class="SubTit">
															&nbsp;Datos&nbsp;del&nbsp;Representante&nbsp;Legal
														</td>
													</tr>
													<tr>
														<td class="datos">
															Nombre
														</td>
														<td>
															<html:text property="txtNombreRepresentante" styleId="txtNombreRepresentante"
																maxlength="60" size="62"
																title="Nombre del Representante Legal"
																onkeypress="keyPressStr2(0)" onblur="" />
															<span class="Estilo3">*</span>
														</td>
														<td class="datos">
															R.F.C.
															<br>
															<span class="Campo">XXXXAAMMDDXXX</span>
														</td>
														<td>
															<html:text property="txtRFCRepresentante" styleId=""
																maxlength="13" size="15" title="R.F.C."
																onkeypress="keyPressStr2(1);" onblur="" />
															<span class="Estilo3">*</span>
														</td>
													</tr>
													<tr>
														<td colspan="6" class="SubTit">
															&nbsp;Escritura&nbsp;P&uacute;blica&nbsp;(Acta
															Constitutiva)
														</td>
													</tr>
													<tr>
														<td colspan="6">
															<table border="0" cellspacing="0" cellpadding="0">
																<tr>
																	<td class="datos">
																		N&ordm;&nbsp;Escritura&nbsp;P&uacute;blica
																	</td>
																	<td>
																		<html:text property="txtEscrituraPub" styleId=""
																			maxlength="20" size="21"
																			title="N&ordm;&nbsp;Escritura&nbsp;P&uacute;blica"
																			onkeypress="return KeyPressNum(0,0,this)" onblur="" />
																		<span class="Estilo3">*</span>
																	</td>
																	<td class="datos">
																		Folio&nbsp;Mercantil
																	</td>
																	<td>
																		<html:text property="txtFolioMercantilPub" styleId="txtFolioMercantilPub"
																			maxlength="15" size="16" title="Folio&nbsp;Mercantil"
																			onkeypress="keyPressStr5()" />
																		<span class="Estilo3">*</span>
																	</td>
																</tr>
															</table>
														</td>
													</tr>
													<tr>
														<td colspan="6">
															<table border="0" cellspacing="0" cellpadding="0">
																<tr>
																	<td class="datos">
																		Nombre&nbsp;de&nbsp;Notario
																	</td>
																	<td>
																		<html:text property="txtNombreNotarioPub" styleId=""
																			maxlength="100" size="64"
																			title="Nombre&nbsp;de&nbsp;Notario"
																			onkeypress="keyPressStr2(0)" onblur="" />
																		<span class="Estilo3">*</span>
																	</td>
																	<td class="datos">
																		N&ordm;&nbsp;de&nbsp;Notario
																	</td>
																	<td>
																		<html:text property="txtNumNotarioPub" styleId=""
																			maxlength="10" size="12"
																			title="N&ordm;&nbsp;de&nbsp;Notario"
																			onkeypress="return KeyPressNum(0,0,this)" onblur="" />
																		<span class="Estilo3">*</span>
																	</td>
																</tr>
															</table>
														</td>
													</tr>
													<tr>
														<td colspan="6" class="SubTit">
															&nbsp;Escritura&nbsp;P&uacute;blica&nbsp;de&nbsp;Poderes
														</td>
													</tr>
													<tr>
														<td colspan="6">
															<table width="100%" border="0" cellspacing="0"
																cellpadding="0">
																<tr>
																	<td class="datos">
																		N&ordm;&nbsp;Escritura&nbsp;P&uacute;blica
																	</td>
																	<td>
																		<html:text property="txtEscrituraPod" styleId=""
																			maxlength="20" size="21"
																			title="N&ordm;&nbsp;Escritura&nbsp;P&uacute;blica"
																			onkeypress="return KeyPressNum(0,0,this)" onblur="" />
																		<span class="Estilo3">*</span>
																	</td>
																	<td class="datos">
																		Fecha
																	</td>
																	<td>
																		<html:text property="txtFechaEscrituraPod" styleId=""
																			maxlength="10" size="10" title="Fecha" onkeypress=""
																			onblur="" readonly="true" />
																		<a
																			href="javascript:jsFechaEscrituraPoderes();"><img
																				alt="Indicar la fecha" align="middle" border="0"
																				src="<%=request.getContextPath()%>/images/calendar.gif">
																		</a>
																		<span class="Estilo3">*</span>
																	</td>
																	<td class="datos">
																		Folio&nbsp;Mercantil
																	</td>
																	<td>
																		<html:text property="txtFolioMercantilPod" styleId=""
																			maxlength="15" size="17" title="Folio&nbsp;Mercantil"
																			onkeypress="keyPressStr5()" onblur="" />
																		<span class="Estilo3">*</span>
																	</td>
																</tr>
															</table>
														</td>
													</tr>
													<tr>
														<td colspan="6">
															<table border="0" cellspacing="0" cellpadding="0">
																<tr>
																	<td class="datos">
																		Nombre&nbsp;de&nbsp;Notario
																	</td>
																	<td>
																		<html:text property="txtNombreNotarioPod" styleId=""
																			maxlength="100" size="64"
																			title="Nombre&nbsp;de&nbsp;Notario"
																			onkeypress="keyPressStr2(0)" onblur="" />
																		<span class="Estilo3">*</span>
																	</td>
																	<td class="datos">
																		N&ordm;&nbsp;de&nbsp;Notario
																	</td>
																	<td>
																		<html:text property="txtNumNotarioPod" styleId=""
																			maxlength="15" size="17"
																			title="N&ordm;&nbsp;de&nbsp;Notario"
																			onkeypress="return KeyPressNum(0,0,this)" onblur="" />
																		<span class="Estilo3">*</span>
																	</td>
																</tr>
															</table>
														</td>
													</tr>
													<tr>
														<td colspan="6" class="SubTit">
															Direcci&oacute;n
														</td>
													</tr>
													<tr>
														<td colspan="6">
															<table border="0" cellspacing="0" cellpadding="0">
																<tr>
																	<td class="datos">
																		Domicilio
																	</td>
																	<td>
																		<html:select property="cboCalle" styleId="cboCalle"
																			title="Opción de Calle">
																			<html:optionsCollection property="listaCalles"
																				label="nombre" value="valor" />
																		</html:select>
																		<span class="Estilo3">*</span>
																		<br />
																		<html:text property="txtCalle" styleId=""
																			maxlength="60" size="50" title="Calle"
																			onkeypress="keyPressStr2(1)" onblur="" />
																		<span class="Estilo3">*</span>
																	</td>
																	<td class="datos">
																		N&ordm; Ext.
																	</td>
																	<td>
																		<html:text property="txtNoExt" styleId=""
																			maxlength="30" size="5" title="N&ordm; Ext."
																			onkeypress="keyPressStr2(1)" onblur="" />
																		<span class="Estilo3">*</span>
																	</td>
																	<td class="datos">
																		N&ordm; Int.
																	</td>
																	<td>
																		<html:text property="txtNoInt" styleId=""
																			maxlength="30" size="5" title="N&ordm; Int."
																			onkeypress="keyPressStr2(1)" onblur="" />
																	</td>
																</tr>
																<tr>
																	<td class="datos">
																		CP
																	</td>
																	<td>
																		<html:text property="txtCP" size="6" maxlength="5"
																			onkeypress="return KeyPressNum(0,0,this)"
																			onblur="if (jsVerficaCeros(this)){ jsValidarCodigoPostal(this,frmDatosGeneralesMAval.cboEstado, frmDatosGeneralesMAval.cboCiudad, frmDatosGeneralesMAval.cboColonia); }"
																			title="Codigo Postal" />
																		<span class="Estilo3">*</span>
																	</td>
																	<td class="datos">
																		Estado
																	</td>
																	<td colspan="3">
																		<html:select property="cboEstado" disabled="true" 
																			styleId="cboEstado"
																			onchange="" style="Width:165px;">
																			<html:optionsCollection property="listEdo"
																				label="nombre" value="valor" />
																		</html:select>
																		<span class="Estilo3">*</span>
																	</td>
																</tr>
																<tr>
																	<td class="datos">
																		Ciudad
																	</td>
																	<td>
																		<html:select property="cboCiudad" styleId="cboCiudad"style="Width:165px;">
																			<html:optionsCollection property="listCd"
																				label="nombre" value="valor" />
																		</html:select>
																		<span class="Estilo3">*</span>
																	</td>
																	<td class="datos">
																		Colonia
																	</td>
																	<td colspan="3">
																		<html:select property="cboColonia"
																			styleId="cboColonia" style="Width:165px;">
																			<html:optionsCollection property="listCol"
																				label="nombre" value="valor" />
																		</html:select>
																		<span class="Estilo3">*</span>
																	</td>
																</tr>
																<tr>
																	<td class="datos">
																		Email
																	</td>
																	<td>
																		<html:text property="txtEmail" styleId=""
																			maxlength="100" size="40" title="Email"
																			onblur="isEmailAddress(txtEmail)" />
																	</td>
																	<td class="datos">
																		P&aacute;gina Web
																	</td>
																	<td valign="top" colspan="3">
																		<div align="left">
																			http://
																			<br>
																			<html:text property="txtWeb" styleId="txtWeb"
																				size="38" maxlength="100" title="Página Web"
																				onblur="jsInitWeb(txtWeb);" />
																		</div>
																	</td>
																</tr>
																<tr>
																	<td class="SubTit" colspan="6">
																		Tel&eacute;fono
																		<span class="Estilo3">*</span> (Incluir 1 como
																		m&iacute;nimo)
																	</td>
																</tr>
																<tr>
																	<td colspan="6">
																		<table width="70%" align="center">
																			<tr>
																				<td class="datos">
																					<div align="center">
																						Tipo:
																					</div>
																				</td>
																				<td align="center" class="datos">
																					Lada:
																				</td>
																				<td class="etiqueta">
																					&nbsp;
																				</td>
																				<td align="center" class="datos">
																					N&uacute;mero:
																				</td>
																				<td align="center">
																					&nbsp;
																				</td>
																				<td>
																					<div align="center" class="datos">
																						Ext:
																					</div>
																				</td>
																			</tr>
																			<tr>
																				<td align="center">
																					<html:select property="cboTipoTel1" disabled="true"
																						title="Opción de Telefono" style="Width:100px;">
																						<html:optionsCollection property="listaTelefonos"
																							label="nombre" value="valor" />
																					</html:select>
																				</td>
																				<td align="left">
																					<html:text property="txtLada1" title="Lada"
																						size="5" maxlength="3"
																						onkeypress="KeyPressNum(0,0,this);"
																						onblur="jsVerficaCeros(this);" />
																						<span class="Estilo3">*</span>
																				</td>
																				<td align="center">
																					-
																				</td>
																				<td align="left">
																					<html:text property="txtTelefono1" title="Telefono"
																						size="20" maxlength="8"
																						onkeypress="KeyPressNum(0,0,this);"
																						onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel(1);}" />
																					<span class="Estilo3">*</span>
																				</td>
																				<td align="center">
																					-
																				</td>
																				<td class="etiqueta" align="center">
																					<html:text property="txtExtension1" size="10"
																						title="Ext" maxlength="5"
																						onkeypress="KeyPressNum(0,0,this);"
																						onblur="jsVerficaCeros(this);" />
																				</td>
																			</tr>
																			<tr>
																				<td align="center">
																					<html:select property="cboTipoTel2" disabled="true"
																						title="Opción de Telefono" style="Width:100px;">
																						<html:optionsCollection property="listaTelefonos"
																							label="nombre" value="valor" />
																					</html:select>
																				</td>
																				<td align="left">
																					<html:text property="txtLada2" title="Lada"
																						size="5" maxlength="3"
																						onkeypress="KeyPressNum(0,0,this);"
																						onblur="jsVerficaCeros(this);" />
																				</td>
																				<td align="center">
																					-
																				</td>
																				<td align="left">
																					<html:text property="txtTelefono2" title="Telefono"
																						size="20" maxlength="8"
																						onkeypress="KeyPressNum(0,0,this);"
																						onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel(2);}" />
																				</td>
																				<td align="center">
																					-
																				</td>
																				<td class="etiqueta" align="center">
																					<html:text property="txtExtension2" size="10"
																						title="Ext" maxlength="5"
																						onkeypress="KeyPressNum(0,0,this);"
																						onblur="jsVerficaCeros(this);" />
																				</td>
																			</tr>
																			<tr>
																				<td align="center">
																					<html:select property="cboTipoTel3" disabled="true"
																						title="Opción de Telefono" style="Width:100px;">
																						<html:optionsCollection property="listaTelefonos"
																							label="nombre" value="valor" />
																					</html:select>
																				</td>
																				<td align="left">
																					<html:text property="txtLada3" title="Lada"
																						size="5" maxlength="3"
																						onkeypress="KeyPressNum(0,0,this);"
																						onblur="jsVerficaCeros(this);" />
																				</td>
																				<td align="center">
																					-
																				</td>
																				<td align="left">
																					<html:text property="txtTelefono3" title="Telefono"
																						size="20" maxlength="8"
																						onkeypress="KeyPressNum(0,0,this);"
																						onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel(3);}" />
																				</td>
																				<td align="center">
																					-
																				</td>
																				<td class="etiqueta" align="center"><br><html:text property="txtExtension3" size="10"
																						title="Ext" maxlength="5"
																						onkeypress="KeyPressNum(0,0,this);"
																						onblur="jsVerficaCeros(this);" />
																				<br></td>
																			</tr>
																		</table>
																	</td>
																</tr>
																<tr>
																	<td width="95%">
																		&nbsp;
																	</td>
																	<td width="5%">
																		<a href="JavaScript: jsGuardar()">
																			<div align="center">
																				<img
																					src="<%=request.getContextPath()%>/images/save.png"
																					width="24" height="24" border="0">
																			</div>
																			<div align="center">
																				GUARDAR DATOS
																			</div>
																		</a>
																	</td>
																</tr>
															</table>
														</td>
													</tr>
												</table>
												<html:hidden property="valor" value="" />
												<html:hidden property="valorAnt" value="" />
												<html:hidden property="dom" value="" />
												<html:hidden property="txtCPAnt" value="" />
												<html:hidden property="opCP" />
												<html:hidden property="op" />
												<html:hidden property="idProsOper" />
												<html:hidden property="idPersonaAval" />
											</td>
										</tr>
									</table>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</html:form>
		</div>
	</body>
	
</html>
