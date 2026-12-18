
<%@ page contentType="text/html; charset=iso-8859-1" language="java" errorPage="" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<html:html>
	<head>
		<title>:: FINANMADRID :: Apertura</title>
		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">  
		<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
		<logic:notEmpty name="frmCuestionarioBuro" property="message">
			<script language="javascript">
				alert('<bean:write name="frmCuestionarioBuro" property="message"/>');
			</script>
		</logic:notEmpty>
	<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/procesosActivos.js"></script>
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
		
		function js_onLoad()
			{	
				if('<bean:write name="frmCuestionarioBuro" property="intentoAutenticacion"/>'=='false'){
					jsUpdTar(frmCuestionarioBuro.radTarjCredito[0].checked,2);
				}
			}
			
			function jsValDigs()
			{
			  if(frmCuestionarioBuro.radTarjCredito[0].checked && frmCuestionarioBuro.txtTarjCredito.value=='')
			  {
			    alert("Verificar dígitos de tarjeta de crédito.");
			    frmCuestionarioBuro.txtTarjCredito.focus();
			    return false;
			  }
			  return true;
			}
			
			function jsGuardar()
			{
			  if(!jsValDigs())
			  	return;
			  frmCuestionarioBuro.op.value = "Alta";
			  mostrarMascara();
			  frmCuestionarioBuro.submit();
			}
			
			function jsValidarBuro(action)
			{
				mostrarMascara();
				if(action=='AutenBuro'){
					if(!jsValDigs())
					  	return;
					
					if(frmCuestionarioBuro.radTarjCredito[2].checked == true||
							frmCuestionarioBuro.radCreditoHipo[2].checked == true||
							frmCuestionarioBuro.radCreditoAuto[2].checked == true	)
						action = 'ConsultaBuroNA';
				}
				
				
			  if(frmCuestionarioBuro.target=='_blank')
					frmCuestionarioBuro.target='';
		 	
			  frmCuestionarioBuro.op.value = action;
			  frmCuestionarioBuro.submit();
			 }
			
			  function jsVLong(txtTar)
			  {
			    if(txtTar.value == "" || txtTar.value.length == 4)
			    	return;
			    alert("Numero invalido");
			    txtTar.focus();
			  }
			
			function jsUpdTar(bCheck,tar)
			  	{
					if(tar<2)
				     	frmCuestionarioBuro.txtTarjCredito.value = '';
			     	if(bCheck == 0)
			     		document.getElementById("dvCred").style.display='none';
			     	else
			       		document.getElementById("dvCred").style.display='block';
			  	}
			     
			 function jsImpDoc(){
			 	frmCuestionarioBuro.op.value = 'Documento';
			 	frmCuestionarioBuro.target='_blank';
			 	frmCuestionarioBuro.submit();
			 }
			
			window.name="cuestionarioBuro";
			
			
			
		function jsBuroPDfAval(){
		var idSolicitud = document.getElementById("idProsOper").value;
		
		//DETERMINA SI SE PINTA FISICA O MORAL EN EL PDF DE AVAL
		if(document.getElementsByName("isFisico")[0].checked != false 
				|| document.getElementsByName("isFisico")[1].checked != false){
			
		var isFisicoDato = document.getElementById("isFisico").value;
		if(document.getElementsByName("isFisico")[0].checked){
				    var url = "<%=request.getContextPath()%>/BuroPDF.do?";
					url += "op=" + "init";
					url += "&isFisico=" + "1";
					url += "&titularOaval=" + "2";
					url += "&idProsOper=" + idSolicitud;
					window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
		}
		
		if(document.getElementsByName("isFisico")[1].checked){
					var url = "<%=request.getContextPath()%>/BuroMoralPDF.do?";
					url += "op=" + "init";
					url += "&isFisico=" + "2";
					url += "&titularOaval=" + "2";
					url += "&idProsOper=" + idSolicitud;
					window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
		}
			
		}else{
			alert("Elije si la solicitud del aval sera fisica o moral...");
		}
		
	}
		
		
    		
	function jsBuroPDF(){
		var idSolicitud = document.getElementById("idProsOper").value;
		if(document.getElementById("tipoPersona").value == 1){
		  var url = "<%=request.getContextPath()%>/BuroPDF.do?";
			url += "op=" + "init";
			url += "&titularOaval=" + "1";
			url += "&idProsOper=" + idSolicitud;
			window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
			
		}else if(document.getElementById("tipoPersona").value == 2){
		    var url = "<%=request.getContextPath()%>/BuroMoralPDF.do?";
			url += "op=" + "init";
			url += "&titularOaval=" + "1";
			url += "&idProsOper=" + idSolicitud;
			window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
		}
		
	}
	function jsBuroGenericoPDF(rol, idPersona,idAutenticacion, idprosOper){
		var idSolicitud = idprosOper;
		
	  var url = "<%=request.getContextPath()%>/BuroPDF.do?";
		url += "op=" + "init";
		url += "&titularOaval=" + rol;
		url += "&idProsOper=" + idSolicitud;
		url += "&isFisico=" + "1";
		url += "&idPersona=" + idPersona;
		url += "&idAutenticacion=" + idAutenticacion;
		window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");

	}
	
	function jsPrescoring(){
		frmCuestionarioBuro.op.value = 'PreScoring';
		mostrarMascara();
		frmCuestionarioBuro.submit();
	}
	function mostrarSeccScoring(){
		var prescoring = document.getElementById("validacion");
		var tbl1 = document.getElementById('tblPrescoring1');
		var tbl2 = document.getElementById('tblPrescoring2');
		
		document.getElementById('validaScore').style.display = 'none';
		
		if(prescoring!=null){
			if(tbl1)
				tbl1.style.display = 'block';
			if(tbl2)
				tbl2.style.display = 'block';
			
		}else{
			if(tbl1)
				tbl1.style.display = 'none';
			if(tbl2)
				tbl2.style.display = 'none';
		}
	}
	function mostrarBoton(){
		var objAutentica = document.getElementById("Autenticar_Buro");
		if(objAutentica==null){//solo puede autenticar con firma
			
			if(document.getElementById('divAutenticaFirma'))
				document.getElementById('divAutenticaFirma').style.display = 'block';
		
			if(document.getElementById('divAutentica'))
				document.getElementById('divAutentica').style.display = 'none';
			
			if(document.getElementById('divRadNosabeCredAuto'))
				document.getElementById('divRadNosabeCredAuto').style.display = 'none';
			if(document.getElementById('divRadNosabeCredHipo'))
				document.getElementById('divRadNosabeCredHipo').style.display = 'none';
			if(document.getElementById('divRadNosabeTDC'))
				document.getElementById('divRadNosabeTDC').style.display = 'none';
			
			jsActSelRadio(frmCuestionarioBuro.radCreditoAuto);
			jsActSelRadio(frmCuestionarioBuro.radTarjCredito);
			jsActSelRadio(frmCuestionarioBuro.radCreditoHipo);
		}
		else{
			document.getElementById('divAutenticaFirma').style.display = 'none';
			document.getElementById('divAutentica').style.display = 'block';
			document.getElementById('divRadNosabeCredAuto').style.display = 'block';
			document.getElementById('divRadNosabeCredHipo').style.display = 'block';
			document.getElementById('divRadNosabeTDC').style.display = 'block';
		}
	}		
	function jsActSelRadio(check){
		/*frmCuestionarioBuro.radTarjCredito[2].checked
		frmCuestionarioBuro.radCreditoHipo[2].checked*/
// 		alert(check[2].checked);
		if(check[2].checked= true)
			check[1].checked = true;
				     		
	}
		</script>

		<STYLE type="text/css">
		  A:link {COLOR: red; TEXT-DECORATION: none}
		  A:visited {COLOR: red; TEXT-DECORATION: none}
		  A:active {TEXT-DECORATION: none}
		  A:hover {COLOR: blue; TEXT-DECORATION: underline}
		</STYLE>
	</head>
	<body leftmargin="0" marginwidth="" class="GridItem" onload="iniciaMascara();js_onLoad();mostrarSeccScoring();mostrarBoton();" onKeyDown="javascript:jsVerificarF5()" >
	<botonTag:maskDiv/>
	<div id="divBody">
		<html:form method="POST" action="${frmCuestionarioBuro.action}" > 
			<table align="center" width="95%" border="0">
				<tr class="pestana" align="center">
					<td>
						<table width="100%">
							<tr>
								<td align="center" class="TitPrinc">
									Apertura de Cr&eacute;ditos 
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
				<tr>
					<td>
						<table width="100%"  border="0" align="center" cellpadding="0" cellspacing="0">
							<tr><td><%%><%@include file="../menu.jsp"%></td></tr>
						</table>
					</td>
				</tr>
				<tr>
					<td>
						<table width="100%">
							<tr><td class="SubTit" width="100%">Cuestionario Bur&oacute; de Cr&eacute;dito </td></tr>
						</table>
					</td>
				</tr>
				
				
								<tr>
								<td align="center" width="100%">
								<table border="2" class="LabelVerde">
								<tr>
									<td class="LabelBrown">
										<bean:write name="frmCuestionarioBuro" property="semaforoPerfilTitular" />								
									</td>
								</tr>
								</table>
								</td>
								</tr>
								
								<tr>
								<td align="center" width="100%">
								<table border="2" class="LabelBrown">
								<tr>
									<td class="LabelBrown">
										<bean:write name="frmCuestionarioBuro" property="semaforoPerfilAval" />								
									</td>
								</tr>
								</table>
								</td>
								</tr>
								
								
								<tr>
								<td align="center" width="100%">
								<logic:equal name="frmCuestionarioBuro" property="mostrarCalculadoraSubprime" value="ACTIVO">
								<table border="2" class="LabelVerde">
									<tr class="LabelBrown">
									<td align="center" width="100%">
									<bean:write name="frmCuestionarioBuro" property="calificaViabilidadSubprime"  />
									</td>
									</tr>
									<tr class="LabelBrown">
									<td align="center" width="100%">
									<bean:write name="frmCuestionarioBuro" property="calificaPlanSubprime"  />
									</td>
									</tr>	
									<tr class="LabelBrown">
									<td>
									<bean:write name="frmCuestionarioBuro" property="engancheMinimoSubprime"  />
									</td>
									</tr>
									<tr class="LabelBrown">
									<td>
									<bean:write name="frmCuestionarioBuro" property="montoMaximoFinanciar"  />
									</td>
									</tr>
									<tr class="datos">
									<td>
									<bean:write name="frmCuestionarioBuro" property="calificaReglasSubprime"  />
									</td>
									</tr>	
									
								</table>
								</logic:equal>
								</td>
								</tr>
								
				
				<tr>
					<td>
						<table width="100%" border="0" align="center">
							<tr>
								<td width="100%">
									<table border="0" cellpadding="0" cellspacing="0">
										<tr>
											<td class="datos">Persona que Autoriza ser
												Consultada:&nbsp;</td>
											<td class="input-upper"><bean:write
													name="frmCuestionarioBuro" property="personaFisica.nombre" />
												<bean:write name="frmCuestionarioBuro"
													property="personaFisica.paterno" /> <bean:write
													name="frmCuestionarioBuro" property="personaFisica.materno" />
											</td>
											<td width="15px"></td>
											<td class="datos">R.F.C.:&nbsp;</td>
											<td class="input-upper"><bean:write
													name="frmCuestionarioBuro" property="personaFisica.rfc" /></td>
											<td width="15px"></td>
											<td class="datos">Fecha Nacimiento:&nbsp;</td>
											<td class="input-upper"><bean:write
													name="frmCuestionarioBuro"
													property="personaFisica.fechaNacimiento"
													formatKey="formato.fechas" /></td>
										</tr>
									</table> 
									<logic:equal value="false" name="frmCuestionarioBuro"
										property="intentoAutenticacion">
										<table width="90%" border="0" cellpadding="0" cellspacing="0">
											<tr>
												<td height="10px" colspan="3"></td>
											</tr>
											<tr>
												<td width="70%">&iquest; Es usted titular de alguna
													tarjeta de cr&eacute;dito vigente (Bancaria, Departamental
													o American Express)?</td>
												<td width="10%">SI <html:radio
														property="radTarjCredito" title="SI"
														style="vertical-align:middle" value="S"
														onclick="jsUpdTar(1,0);" />
												</td>
												<td width="10%">NO <html:radio
														property="radTarjCredito" title="NO"
														style="vertical-align:middle" value="N"
														onclick="jsUpdTar(0,0);" />
												</td> 
												<td width="10%">
													<div id='divRadNosabeTDC' style='display:block;'>
														NO SABE<html:radio
															property="radTarjCredito" title="NO SABE"
															style="vertical-align:middle" value="NS"
															onclick="jsUpdTar(0,0);" />
													</div>
												</td>
											</tr>
											<tr id="dvCred" style="display:none;">
												<td class="datos">Indique los ultimos 4 digitos de
													alguna de sus tarjetas de cr&eacute;dito:</td>
												<td colspan="2"><html:text property="txtTarjCredito"
														size="4" maxlength="4"
														onkeypress="return KeyPressNum(0,0,this)"
														onblur="jsVLong(this);" styleClass="input-upper" /> <span
													class="Estilo3">*</span></td>
											<tr>
												<td>&iquest;Es o ha sido usted titular de alg&uacute;n
													cr&eacute;dito hipotecario vigente?</td>
												<td>SI <html:radio property="radCreditoHipo" title="SI"
														style="vertical-align:middle" value="S" />
												</td>
												<td>NO <html:radio property="radCreditoHipo" title="NO"
														style="vertical-align:middle" value="N" />
												</td>												
												<td>
												<div id='divRadNosabeCredHipo' style='display:block;'>
													NO SABE<html:radio property="radCreditoHipo" title="NO SABE" 
															style="vertical-align:middle" value="NS" />
												</div>
												</td>
											</tr>
											<tr>
												<td>&iquest;Ha adquirido alg&uacute;n autom&oacute;vil
													con alg&uacute;n cr&eacute;dito automotriz?</td>
												<td>SI <html:radio property="radCreditoAuto" title="SI"
														style="vertical-align:middle" value="S" />
												</td>
												<td width="10%">NO <html:radio
														property="radCreditoAuto" title="NO"
														style="vertical-align:middle" value="N" />
												</td>
												
													<td width="10%">
													<div id='divRadNosabeCredAuto' style='display:block;'>
													NO SABE<html:radio
															property="radCreditoAuto" title="NO SABE"
															style="vertical-align:middle" value="NS" />
													</div>
													</td>
												
											</tr>
										</table>

										<table width="100%">
											<tr>
												<td height="10px"></td>
											</tr>
											<tr>
												<td>Autorizo a FINANMADRID MÉXICO S.A. DE C.V. a
													consultar mis antecedentes crediticios por única ocasion
													ante las Sociedades de Información Crediticia que estime
													conveniente, declarando que conozco la naturaleza, alcance
													y uso que FINANMADRID MÉXICO S.A. DE C.V. hará de tal
													información.</td>
											</tr>
										</table>
									</logic:equal>
								</td>
							</tr>
							<tr>
								<td align="center">
									<table cellpadding="0" cellspacing="0" border="0"
										align="center" width="100%">
										<tr>
											<td height="10px">&nbsp;</td>
											<td >&nbsp;</td>
										</tr>
										<logic:empty name="frmCuestionarioBuro"
											property="buroAutenticado">
											<!-- Si aun no se encuentra autenticada -->
<!-- 											<logic:equal value="false" name="frmCuestionarioBuro"property="intentoAutenticacion"> -->
												<tr>
													<td>
														<div id='divAutentica' style='display:block;'>
															<botonTag:boton   action="Autenticar Buro" 
																		id="Autenticar_Buro" 
																		call="jsValidarBuro('AutenBuro');" 
																		page="" proceso="4"
																		key="btnAutenticar_Buro"  />
														</div>
														<div id='divAutenticaFirma' style='display:block;'>
															<botonTag:boton   action="Autenticar Buro" 
																		id="Autenticar_con_firma" 
																		call="jsValidarBuro('AutenBuro');" 
																		page=""  proceso="4"
																		key="btnAutenticacion_con_Firma"  />
														</div>
														
<!-- 													<a href="#" type="button" class="boton" -->
<!-- 														onclick="jsValidarBuro('AutenBuro');">Autenticar Buro</a> -->
													</td>
													
													<td><a href="#" type="button" class="boton"
														onclick="jsImpDoc();">Carta de Autorizacion</a></td>
	
												</tr>
<!-- 											</logic:equal> -->
										</logic:empty>
										

										<logic:notEmpty name="frmCuestionarioBuro"
											property="buroAutenticado">
											<!-- Si ya se encuentra autenticada -->
											<tr>
												<td colspan="2" align="left">
													<table border="0" width="100%">
														<tr>
															<td width="15%" class="datos" >Estatus de la autenticación:&nbsp;</td>
															<td width="85%" class="input-upper">
																<bean:write name="frmCuestionarioBuro" property="buroAutenticado.catEstatusAutenticacion.descripcion"/>(
																<bean:write	name="frmCuestionarioBuro" property="buroAutenticado.catFormaAutenticacion.descripcion" />)
															</td>
														</tr>
													</table>
												</td>
											</tr>
														
											<logic:equal name="frmCuestionarioBuro"
												property="buroAutenticado.catEstatusAutenticacion.idEstatusAutenticacion"
												value="1">
												<logic:notEqual name="frmCuestionarioBuro" property="scoringTit" value="true">
													<tr>
														<td colspan="2" align="center">
<!-- 														<a href="#" -->
<!-- 															type="button" class="boton" onclick="jsPrescoring();">Pre-Dictamen</a> -->
															<botonTag:boton   action="Pre-Dictamen" 
																	id="Pre-Dictamen" 
																	call="JavaScript:jsPrescoring();" 
																	page="" 
																	key="btnPreScoring"  />
														</td>
													</tr>
													<logic:equal value="true" name="frmCuestionarioBuro" property="autenticado">
														<script language="javascript">alert('Cliente autenticado correctamente');</script>
													</logic:equal>
												</logic:notEqual>
											</logic:equal>
											<logic:equal name="frmCuestionarioBuro"
												property="buroAutenticado.catEstatusAutenticacion.idEstatusAutenticacion"
												value="2">													
													<tr>
														<td>
<!-- 														<a href="#" type="button" class="boton" -->
<!-- 															onclick="jsValidarBuro('ConsultaBuroNA');">Autenticar BuroXX</a> -->
														<div id='divAutentica' style='display:block;'>
															<botonTag:boton   action="Autenticar Buro" 
																		id="Autenticar_Buro" 
																		call="jsValidarBuro('AutenBuro');" 
																		page=""  proceso="4"
																		key="btnAutenticar_Buro"  />
														</div>
															<div id='divAutenticaFirma' style='display:block;'>
																<botonTag:boton   action="Autenticar Buro" 
																		id="Autenticar_con_firma" 
																		call="jsValidarBuro('AutenBuro');" 
																		page="" proceso="4"
																		key="btnAutenticacion_con_Firma"  />
															</div>
															
														</td>
														<td><a href="#" type="button" class="boton"
															onclick="jsImpDoc();">Carta de Autorizacion</a></td>
													</tr>
												<tr>
													<td>&nbsp;</td>
													<td>&nbsp;</td>
												</tr>
												<tr>
													<td height="1px" bgcolor="#8D0B0B" colspan="2"
														align="left">&nbsp;</td>
												</tr>
												<tr>
													<td colspan="2" align="left"><b><font
															color="#8D0B0B">N O T A:</font></b> &nbsp;No se ha conseguido
														autenticar al prospecto por error en los datos enviados.
														Recuerde que debe imprimir el formato de autorización de
														consulta a buró de crédito y entregarlo a finanmadrid con
														su firma original para poder continuar con el trámite.</td>
													<td>&nbsp;</td>
												</tr>
												<script language="javascript">alert('Estatus de autenticación: <bean:write name="frmCuestionarioBuro" property="buroAutenticado.catFormaAutenticacion.descripcion"/>; no se ha autentico al prospecto por error en los datos enviados. Recuerde que debe imprimir el formato de autorización de consulta a buró de crédito y entregarlo a finanmadrid con su firma original para poder continuar con el trámite. ');</script>
											</logic:equal>
										</logic:notEmpty>
									</table>
								</td>
							</tr>
							
							
								<logic:notEqual name="frmCuestionarioBuro" property="scoringTit" value="false">
								
									<tr>
										<td>
											<table border="0" width="100%" id="tblPrescoring1">
												<tr><td class="SubTit" width="100%" colspan="6">Titular</td></tr>
												<tr>
													
													
													<logic:equal name="frmCuestionarioBuro" property="encenderTripartitoVista"	value="INACTIVO">		
													<td class="etiquetaprinc" width="170px" align="right">
														PREDICTAMEN:&nbsp;</td>
													<td class="etiquetaprinc" width="170px" align="left"
														style="<bean:write name="frmCuestionarioBuro" property="titular.attrColor" />">
														<bean:write name="frmCuestionarioBuro"
															property="titular.dictamen.descripcion" />&nbsp;
													</td>
													</logic:equal>
													<logic:equal name="frmCuestionarioBuro" property="encenderTripartitoVista"	value="ACTIVO">		
													<td class="etiquetaprinc" width="170px" align="right">
														&nbsp;</td>
													<td class="etiquetaprinc" />&nbsp;
													</td>
													</logic:equal>
													
													
													<td width="170px"></td>
													<td width="170px"></td>
													<td width="170px"></td>
													<td width="170px"></td>
												</tr>
												<tr>
													<td colspan="3"><logic:notEqual
															name="frmCuestionarioBuro"
															property="titular.dictamen.idDictamen" value="1">
															<table border="0" width="100%" align="center">
																<tr>
																	<td class="datos3" width="200px" style="text-align:center;">
																		TIPO DE CUENTA</td>
																	<td class="datos3" width="200px" style="text-align:center;">
																		TIEMPO DE ATRASO</td>
																	<td class="datos3" width="200px" style="text-align:center;">
																		SALDO VENCIDO</td>
																</tr>
																<logic:iterate id="iterador" name="frmCuestionarioBuro"
																	property="titular.listCtasVenc"
																	type="finanmadrid.beans.apertura.CtasScoringBean"
																	indexId="inx">
																	<tr>
																		<td class="input-upper" style="text-align:center;" width="200px" >
																			<bean:write name="iterador" property="tipoCuenta" /></td>
																		<td class="input-upper" style="text-align:center;" width="200px" >
																			<bean:write name="iterador" property="mop" /></td>
																		<td class="input-upper" style="text-align:right;" width="200px" >
																			<bean:write	name="iterador" property="saldoVencido" format="$ ###,##0.00" /></td>
																	</tr>
																</logic:iterate>
																<tr>
																	<td class="datos3" width="80px">&nbsp;</td>
																	<td class="datos3" width="170px" align="center">
																		TOTAL SALDO VENCIDO</td>
																	<td class="input-upper" style="text-align:right;" width="200px" >
																		<bean:write	name="frmCuestionarioBuro"
																			property="titular.totalSaldoVencido" format="$ ###,##0.00" /></td>
																</tr>
															</table>
														</logic:notEqual> 
															<logic:equal name="frmCuestionarioBuro"
																property="titular.dictamen.idDictamen" value="1">
															<table border="0" width="510 px" align="right">
																<tr>
																	<td class="datos" width="170px">&nbsp;</td>
																	<td class="datos" width="170px">&nbsp;</td>
																	<td class="datos" width="170px">&nbsp;</td>
																</tr>
															</table>
														</logic:equal>
													</td>
													<td valign="top" colspan="3">
														<table border="0" width="80%" >
															<tr>
																<td class="datos3" width="170px" style="text-align:center;">CAPACIDAD DE PAGO</td>
																<td class="datos3" width="170px" style="text-align:center;">ARRAIGO EN DOMICILIO</td>
																<td class="datos3" width="170px" style="text-align:center;">ARRAIGO EN EL EMPLEO</td>
															</tr>
															<tr>
															<logic:lessThan name="frmCuestionarioBuro" property="titular.capacidadPago" value="0.0">
																<td align="center" class="input-upper"style="text-align:center;color:red;" >0.0</td>
															</logic:lessThan>
															<logic:greaterEqual name="frmCuestionarioBuro" property="titular.capacidadPago" value="0.0">
																<td width="170px" align="center" class="input-upper"style="text-align:center;
																				<bean:write name="frmCuestionarioBuro" property="titular.attrColorCP"/>" >
																				<bean:write name="frmCuestionarioBuro" property="titular.capacidadPago"/></td>
															</logic:greaterEqual>
																		
																<td class="input-upper" style="text-align:center;" width="170px" >
																		<bean:write	name="frmCuestionarioBuro" property="titular.arraigoDomicilio" /></td>
																<td class="input-upper" style="text-align:center;" width="170px" >
																		<bean:write	name="frmCuestionarioBuro" property="titular.arraigoEmpleo" /></td>
															</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<logic:equal name="frmCuestionarioBuro" property="revisaNivelFacultado"  value="true">
									<script language="javascript">alert('La operacion tiene que ser revisada por Nivel Facultado ');</script>
									</logic:equal>
								</logic:notEqual>
								<logic:notEqual name="frmCuestionarioBuro" property="scoringMAval" value="false">
									<tr>
										<td>
											<table border="0" width="100%" id="tblPrescoring2">
												<tr><td class="SubTit" width="100%" colspan="6">Aval</td></tr>
												<tr>
													
													<logic:equal name="frmCuestionarioBuro" property="encenderTripartitoVista"	value="INACTIVO">	
													<td class="etiquetaprinc" width="170px" align="right">
														PREDICTAMEN:&nbsp;</td>
													<td class="etiquetaprinc" width="170px" align="left"
														style="<bean:write name="frmCuestionarioBuro" property="mejorAval.attrColor" />">
														<bean:write name="frmCuestionarioBuro"
															property="mejorAval.dictamen.descripcion" />&nbsp;
													</td>
													</logic:equal>
													<logic:equal name="frmCuestionarioBuro" property="encenderTripartitoVista"	value="ACTIVO">	
													<td class="etiquetaprinc" width="170px" align="right">
														&nbsp;</td>
													<td class="etiquetaprinc" width="170px" />&nbsp;
													</td>
													</logic:equal>
													
													<td width="170px"></td>
													<td width="170px"></td>
													<td width="170px"></td>
													<td width="170px"></td>
												</tr>
												<tr>
													<td colspan="3"><logic:notEqual
															name="frmCuestionarioBuro"
															property="mejorAval.dictamen.idDictamen" value="1">
															<table border="0" width="100%" align="right">
																<tr>
																	<td class="datos3" width="200px" style="text-align:center;">
																		TIPO DE CUENTA</td>
																	<td class="datos3" width="200px" style="text-align:center;">
																		TIEMPO DE ATRASO</td>
																	<td class="datos3" width="200px" style="text-align:center;">
																		SALDO VENCIDO</td>
																</tr>
																<logic:iterate id="iterador" name="frmCuestionarioBuro"
																	property="mejorAval.listCtasVenc"
																	type="finanmadrid.beans.apertura.CtasScoringBean"
																	indexId="inx">
																	<tr>
																		<td class="input-upper" style="text-align:center;" width="200px" >
																			<bean:write name="iterador" property="tipoCuenta" /></td>
																		<td class="input-upper" style="text-align:center;" width="200px" >
																			<bean:write name="iterador" property="mop" /></td>
																		<td class="input-upper" style="text-align:right;" width="200px" >
																			<bean:write	name="iterador" property="saldoVencido"
																				format="$ ###,##0.00" /></td>
																	</tr>
																</logic:iterate>
																<tr>
																	<td class="datos" width="80px">&nbsp;</td>
																	<td class="datos3" width="170px" align="center">
																		TOTAL SALDO VENCIDO</td>
																	<td class="input-upper" style="text-align:right;" width="200px" >
																		<bean:write	name="frmCuestionarioBuro"
																			property="mejorAval.totalSaldoVencido"
																			format="$ ###,##0.00" /></td>
																</tr>
															</table>
														</logic:notEqual> 
															<logic:equal name="frmCuestionarioBuro"
																property="mejorAval.dictamen.idDictamen" value="1">
															<table border="0" width="510 px" align="right">
																<tr>
																	<td class="datos" width="170px">&nbsp;</td>
																	<td class="datos" width="170px">&nbsp;</td>
																	<td class="datos" width="170px">&nbsp;</td>
																</tr>
															</table>
														</logic:equal>
													</td>
													<td valign="top" colspan="3">
														<table border="0" width="510 px" >
															<tr>
																<td class="datos3" width="170px" style="text-align:center;">CAPACIDAD DE PAGO</td>
																<td class="datos3" width="170px" style="text-align:center;">ARRAIGO EN DOMICILIO</td>
																<td class="datos3" width="170px" style="text-align:center;">ARRAIGO EN EL EMPLEO</td>
															</tr>
															<tr>
																<logic:lessThan name="frmCuestionarioBuro" property="mejorAval.capacidadPago" value="0.0">
																	<td width="170px" align="center" class="input-upper"style="text-align:center;color:red;" >0.0</td>
																</logic:lessThan>
																<logic:greaterEqual name="frmCuestionarioBuro" property="mejorAval.capacidadPago" value="0.0">
																	<td align="center" class="input-upper"style="text-align:center;
																			<bean:write name="frmCuestionarioBuro" property="mejorAval.attrColorCP"/>" >
																		<bean:write name="frmCuestionarioBuro" property="mejorAval.capacidadPago"/></td>
																</logic:greaterEqual>
	
																<td class="datos" style="text-align:center;" width="170px" >
																		<bean:write	name="frmCuestionarioBuro"
																			property="mejorAval.arraigoDomicilio" /></td>
																<td class="datos" style="text-align:center;" width="170px" >
																		<bean:write	name="frmCuestionarioBuro"
																			property="mejorAval.arraigoEmpleo" /></td>
															</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
								
								</logic:notEqual>
							
							<tr><td class="datos" width="100%" colspan="6" align="right">SUJETA A REVISIÓN DE DOCUMENTACION</td></tr>	
						</table>
			     	</td>
				</tr>
				<tr>
					<td>
						<table border="0" cellspacing="0" cellpadding="0">
							<tr>
								<td width="20px"></td>
								<td class="SubTit">
									Consultas anteriores a buró de crédito
								</td>
							</tr>
							<tr>
								<td></td>
								<td>
									<table border="0">
										<tr>
											<td width="10px"></td>
											<td>
												<table border="0">
													<tr>
														<td>
															<display:table  name="frmCuestionarioBuro.buroSolicitudesAnteriores"  id="idTabla" class="EstiloFM"
																style="datosConFondo" requestURI="CuestionarioBuro.do">
																
																<display:column title="Num. Control" headerClass="hd8" style="Width:90px; text-align: left; no-wrap;">
																	${idTabla.numControlBuro}
																</display:column>
																<display:column title="Num. Solicitud" headerClass="hd8" style="Width:90px; text-align: left; no-wrap;">
																	${idTabla.solicitud}
																</display:column>
																<display:column title="Tipo" headerClass="hd2" style="Width:50px; text-align: left; no-wrap;">
																	${idTabla.tipo}
																</display:column>
																<display:column title="RFC" headerClass="hd8" style="Width:100px; text-align: left; no-wrap;">
																	${idTabla.rfc}
																</display:column>
																<display:column title="Fecha de Consulta" style="Width:150px; text-align: left; no-wrap;" headerClass="hd8">
																	${idTabla.fechaConsulta}
																</display:column>
																<display:column title="Usuario" style="Width:100px; text-align: left; no-wrap;" headerClass="hd8">
																	${idTabla.usuario}
																</display:column>
																<display:column title="Estatus Autenticacion" style="Width:100px; text-align: left; no-wrap;" headerClass="hd8">
																	${idTabla.estatusAutenticacion}
																</display:column>
																<display:column title="Forma Autenticacion" style="Width:100px; text-align: left; no-wrap;" headerClass="hd8">
																	${idTabla.formaAutenticacion}
																</display:column>
																<display:column title="Activo" style="Width:100px; text-align: left; no-wrap;" headerClass="hd8">
																	${idTabla.activo}
																</display:column>
		
																<display:column title="Hoja Buro de Credito"
																	style="Width:200px; text-align: center; no-wrap;" headerClass="hd8">
																	<ul id="secondary">
																		<html:link href="JavaScript: javascript:jsBuroGenericoPDF('${idTabla.rol}','${idTabla.idPersona}','${idTabla.idConsulta}','${idTabla.solicitud}');" styleClass="boton"
																		styleId="Pdf">Hoja B.C.</html:link>
																	</ul>
																</display:column>
															</display:table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
									</table>
								</td>
							</tr>
						</table>
					</td>
				</tr>
		  	</table>
			<table border="2" id="validaScore" >
				<tr>
					<td>&nbsp;
						<botonTag:boton   action="validaScoring" 
											id="validacion" 
											call="" 
											page="" 
											key="btnPreScoring"  />
					</td>
				</tr>
			</table>			
			<html:hidden property="op" styleId="op"/>
			<html:hidden property="subOp" styleId="subOp" />
			<html:hidden property="idProsOper" styleId="idProsOper"/>
			<html:hidden property="tipoPersona" styleId="tipoPersona"/>
		</html:form>
		</div>
	</body>
</html:html>