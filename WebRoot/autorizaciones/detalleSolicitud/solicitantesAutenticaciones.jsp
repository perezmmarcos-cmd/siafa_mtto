<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="http://java.sun.com/jstl/core" prefix="c"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script language="javascript">
	var EstudioPDF;	
	function jsEstudioPDF(){
		var idSolicitud = document.getElementById("solicitud.cliente.idProsOper").value;
		var uri='EstudioCreditoPDF.do?op=init&idProsOper='+idSolicitud;
		linkTreeEstudioPDF(uri);
		EstudioPDF.show().focus();
	}
	
	function linkTreeEstudioPDF(uri){
		if(!EstudioPDF){
			EstudioPDF=generateWinEstudioPDF(uri);
		}
		else if(EstudioPDF){
			var iframe = Ext.get('windEstudioPDF');				  		 	
	            iframe.dom.src =uri;
		}
	}
	
	function generateWinEstudioPDF(url){
    	return new Ext.Window({
               applyTo     : 'ventanaEstudioPDF',
                layout      : 'fit',
                width       : 1010,
                height      : 500,
                y			: 10,
                closable	: true,
                closeAction: 'hide',
                plain       : true,
                modal		: true,
                draggable	: false,
                expandOnShow  : true,
                html: '<iFrame src="'+url+'" name="windEstudioPDF" id="windEstudioPDF"   style="width: 1000px; height: 465px;" frameborder="10"></iFrame>',
                buttons: [{
                   text     : 'Cerrar',
                   handler  : function(){
                   EstudioPDF.hide();
                   
                    }
                }
                ]
    	});
    }
	
	function jsBuroGenericoPDF(rol, idPersona,idAutenticacion){
		var idSolicitud = document.getElementById("solicitud.cliente.idProsOper").value;
		
		if(document.getElementById("solicitante.tipoPersona").value == 1){
			  var url = "<%=request.getContextPath()%>/BuroPDF.do?";
				url += "op=" + "init";
				url += "&titularOaval=" + rol;
				url += "&idProsOper=" + idSolicitud;
				url += "&isFisico=" + "1";
				url += "&idPersona=" + idPersona;
				url += "&idAutenticacion=" + idAutenticacion;
				window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
				
			}else if(document.getElementById("solicitante.tipoPersona").value == 2){
				//var uri='BuroMoralPDF.do?op=init&titularOaval=1&idProsOper='+idSolicitud;
			    var url = "<%=request.getContextPath()%>/BuroMoralPDF.do?";
				url += "op=" + "init";
				url += "&titularOaval=" + "1";
				url += "&idProsOper=" + idSolicitud;
				window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
			}

		
	}	

	function jsBuroPDF(){
		var idSolicitud = document.getElementById("solicitud.cliente.idProsOper").value; 
		if(document.getElementById("cliente.tipoPersona").value == 2){
	    	var url = "<%=request.getContextPath()%>/BuroMoralPDF.do?";
			url += "op=" + "init";
			url += "&titularOaval=" + "1";
			url += "&idProsOper=" + idSolicitud;
			window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
		}
	}
	
	//-----------------------------------------------------------------BURO AVAL

		function jsBuroPDfAval(){
		var idSolicitud = document.getElementById("solicitud.cliente.idProsOper").value;
		
		var url = "<%=request.getContextPath()%>/BuroMoralPDF.do?";
		url += "op=" + "init";
		url += "&isFisico=" + "2";
		url += "&titularOaval=" + "2";
		url += "&idProsOper=" + idSolicitud;
		window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
		
		//DETERMINA SI SE PINTA FISICA O MORAL EN EL PDF DE AVAL
// 		if(document.getElementsByName("isFisico")[0].checked != false 
// 				|| document.getElementsByName("isFisico")[1].checked != false){
			
// 		var isFisicoDato = document.getElementById("isFisico").value;
// 		if(document.getElementsByName("isFisico")[0].checked){
				var uri='BuroPDF.do?op=init&isFisico=1&titularOaval=2&idProsOper='+idSolicitud;
// 				    var url = "<%=request.getContextPath()%>/BuroPDF.do?";
// 					url += "op=" + "init";
// 					url += "&isFisico=" + "1";
// 					url += "&titularOaval=" + "2";
// 					url += "&idProsOper=" + idSolicitud;
// 					window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
// 		}
		
// 		if(document.getElementsByName("isFisico")[1].checked){
				var uri='BuroMoralPDF.do?op=init&isFisico=2&titularOaval=2&idProsOper='+idSolicitud;
// 					var url = "<%=request.getContextPath()%>/BuroMoralPDF.do?";
// 					url += "op=" + "init";
// 					url += "&isFisico=" + "2";
// 					url += "&titularOaval=" + "2";
// 					url += "&idProsOper=" + idSolicitud;
// 					window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
// 		}
			
// 		}else{
// 			alert("Elije si la solicitud del aval sera fisica o moral...");
// 		}
		
	}
	//-----------------------------------------------------------------RPT BURO

	var winds3;
	function jsReporteBuro(idSolicitud){
		var uri='reporteBuroDeCredito.do?idSolicitud=' + idSolicitud;
		linkTree(uri);
		winds3.show().focus();
	}
	
	function ventanaReporte(url){
    	return new Ext.Window({
                 applyTo     : 'ventana',
                layout      : 'fit',
                width       : 1000,
                autoScroll	: true,
                closable: false,
                closeAction: 'hide',                
                height      : 550,                             	
                 y			: 10,              
                modal		: true,             
                draggable	: true,
                expandOnShow  : true ,              
           		html: '<iFrame src="'+url+'" name="treeWind" id="treeWind"   style="width: 965px; height: 700px;" frameborder="0"></iFrame>' ,  
                buttons: [{
                    text     : 'Cerrar',
                   handler  : function(){
                        winds3.hide();
                    }
                },{
                    text     : 'Export PDF',
                   handler  : function(){
                 					treeWind.setContentAsParam('Exportar pdf');
                   			}
                }]  
            });
    }
	
	function linkTree(uri){
		if(!winds3){
			winds3=ventanaReporte(uri);
		}
		else if(winds3){
			var iframe = Ext.get('treeWind');				  		 	
	            iframe.dom.src =uri;
		}
	}
	
	function jsAccionAutenticacion(opcion,idPersona,rfc,tipoPersona,tipoSolicitante,idAutenticacion,estatus) {
			autorizacionesHomeForm.op.value = opcion;
			document.getElementById("solicitante.idPersona").value = idPersona;
			document.getElementById("solicitante.id.rfc").value = rfc;
			document.getElementById("solicitante.tipoPersona").value = tipoPersona;
			document.getElementById("solicitante.id.tipoSolicitante").value = tipoSolicitante;
			document.getElementById("idAutorizacionSelected").value = idAutenticacion;
			document.getElementById("solicitante.estatus").value = estatus;
			
			mostrarMascara();
			autorizacionesHomeForm.submit();
	}
	
	function asignarAutenticacion(idAutenticacion) {
		if(document.getElementById("solicitante.estatus").value =='N'){
			alert('No se puede asignar el buro de un solicitante inactivo');
			return;
		}
			
		autorizacionesHomeForm.op.value = "AsignarAutenticacion";
		document.getElementById("idAutorizacionSelected").value = idAutenticacion;
		autorizacionesHomeForm.target="";
		mostrarMascara();
		autorizacionesHomeForm.submit();
	}
	
	function muestraConfirmacion(){
		confirmar= confirm('Para realizar la consulta a buró, ¿Confirma que CUENTA CON LA AUTORIZACION EN ORIGINAL?');
		if(confirmar){
			autorizacionesHomeForm.op.value = 'ConsultarBuro';
			mostrarMascara();
			autorizacionesHomeForm.submit();
		}
	}
	
	function jsBuroFormalizador(){
		window.open("<%=request.getContextPath()%>/BuroFormalizadorAction.do?idProsOper="+document.getElementById("solicitud.cliente.idProsOper").value,"", "width=650,height=300,scrollbars=YES,modal=yes");
	}
	
	
</script>
<div style="visibility:hidden;" id="ventanaEstudioPDF"></div>
<div style="visibility:hidden;" id="ventanaBuroPDF"></div>
<div style="visibility:hidden;" id="ventanaBuroAvalPDF"></div>

<table width="100%" border="0" align="left" cellpadding="0"	cellspacing="0">
	<tr>
		<td valign="top" width="100%">
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="SubTit">
						Estatus de autenticaciones
					</td>
				</tr>
				<tr>
					<td>
						<div id="ventana" style="visibility: false;">
						</div>
					</td>
				</tr>
				<tr>
					<td>
						<table width="100%" border="0" align="left">
							<tr>
								<td width="10px"></td>
								<td>
									<table width="100%" border="0" align="center">
										<tr>
											<td>
												<table border="0" align="center">
													<tr align="center">
														<td width="150px" align="left"><botonTag:imageLink
																img="acrobat.png" action="Estudio de Credito" id="PDF"
																call="JavaScript:jsEstudioPDF();"
																page="pgAutorizacionesScoring"
																key="btnAutorizacionesScoringCalcular" /></td>
														
														<logic:equal name="autorizacionesHomeForm" property="buroFormalizador" value="ACTIVO">	
															<td class="datos">
																<a href="javaScript: jsBuroFormalizador()">
		                        									<img src="<%=request.getContextPath()%>/images/query.png" >
		                    									</a>
															</td>
														</logic:equal>
													</tr>
													<tr align="center">
								<td width="150px" align="left">
								<logic:equal value="2" name="autorizacionesHomeForm" property="cliente.tipoPersona">
									<botonTag:imageLink img="acrobat.png" action="Hoja B.C TITULAR" id="PDF" call="JavaScript:jsBuroPDF();" page="pgAutorizacionesScoring" key="btnAutorizacionesScoringCalcular"  />
								</logic:equal>
									
								</td>
							</tr>
							<tr>
								<td width="150px" align="left">
								<logic:equal value="true" name="autorizacionesHomeForm" property="tieneAvalesMorales">
									<botonTag:imageLink img="acrobat.png" action="Hoja B.C AVAL" id="PDF" call="JavaScript:jsBuroPDfAval();" page="pgAutorizacionesScoring" key="btnAutorizacionesScoringCalcular"  />
								</logic:equal>
									
								</td>
							<tr>
							

												</table>
											</td>
										
											<td>		
												<display:table name="autorizacionesHomeForm.solicitantesBuroCredito" id="solicitanteAutenticacion"
												class="EstiloFM"  style="Width: 100%;" >
													<display:column title="RFC" headerClass="hd11"
																	style="Width:10%; text-align: center;">
														<logic:notEqual value="2" name="solicitanteAutenticacion" property="solicitante.tipoPersona">
															<logic:equal value="1" name="solicitanteAutenticacion" property="autenticacion.catEstatusAutenticacion.idEstatusAutenticacion">
<html:link href="javascript:jsAccionAutenticacion('AutenticarPorOriginal','${solicitanteAutenticacion.solicitante.idPersona}','${solicitanteAutenticacion.solicitante.id.rfc}','${solicitanteAutenticacion.solicitante.tipoPersona}','${solicitanteAutenticacion.solicitante.id.tipoSolicitante}','${solicitanteAutenticacion.autenticacion.idAutenticacion}','${solicitanteAutenticacion.solicitante.estatus}');">
																${solicitanteAutenticacion.solicitante.id.rfc}
															</html:link>		
															</logic:equal>
															<logic:notEqual value="1" name="solicitanteAutenticacion" property="autenticacion.catEstatusAutenticacion.idEstatusAutenticacion">
<html:link href="javascript:jsAccionAutenticacion('AutenticarPorOriginal','${solicitanteAutenticacion.solicitante.idPersona}','${solicitanteAutenticacion.solicitante.id.rfc}','${solicitanteAutenticacion.solicitante.tipoPersona}','${solicitanteAutenticacion.solicitante.id.tipoSolicitante}','','${solicitanteAutenticacion.solicitante.estatus}');">
																	${solicitanteAutenticacion.solicitante.id.rfc}
																</html:link>								
															</logic:notEqual>
														</logic:notEqual>
														<logic:equal value="2" name="solicitanteAutenticacion" property="solicitante.tipoPersona">
															${solicitanteAutenticacion.solicitante.id.rfc}
														</logic:equal>
													</display:column>
													<display:column title="Nombre" headerClass="hd11"
																		style="Width:60%; text-align: left;">
														<logic:notEqual value="2" name="solicitanteAutenticacion" property="solicitante.tipoPersona">
															<logic:equal value="1" name="solicitanteAutenticacion" property="autenticacion.catEstatusAutenticacion.idEstatusAutenticacion">
<html:link href="javascript:jsAccionAutenticacion( 'AutenticarPorOriginal','${solicitanteAutenticacion.solicitante.idPersona}','${solicitanteAutenticacion.solicitante.id.rfc}','${solicitanteAutenticacion.solicitante.tipoPersona}','${solicitanteAutenticacion.solicitante.id.tipoSolicitante}','${solicitanteAutenticacion.autenticacion.idAutenticacion}','${solicitanteAutenticacion.solicitante.estatus}');"> 
																	${solicitanteAutenticacion.solicitante.nombreCompletoN}
																</html:link>								
															</logic:equal>
															<logic:notEqual value="1" name="solicitanteAutenticacion" property="autenticacion.catEstatusAutenticacion.idEstatusAutenticacion">
<html:link href="javascript:jsAccionAutenticacion( 'AutenticarPorOriginal','${solicitanteAutenticacion.solicitante.idPersona}','${solicitanteAutenticacion.solicitante.id.rfc}','${solicitanteAutenticacion.solicitante.tipoPersona}','${solicitanteAutenticacion.solicitante.id.tipoSolicitante}','','${solicitanteAutenticacion.solicitante.estatus}');">
																	${solicitanteAutenticacion.solicitante.nombreCompletoN}
																</html:link>								
															</logic:notEqual>
														</logic:notEqual>
														<logic:equal value="2" name="solicitanteAutenticacion" property="solicitante.tipoPersona">
															${solicitanteAutenticacion.solicitante.nombreCompletoN}
														</logic:equal>
													</display:column>
													<display:column title="Tipo"  headerClass="hd11"
																		style="Width:10%; text-align: center;">
														<logic:notEqual value="2" name="solicitanteAutenticacion" property="solicitante.tipoPersona">
															<logic:equal value="1" name="solicitanteAutenticacion" property="autenticacion.catEstatusAutenticacion.idEstatusAutenticacion">
<html:link href="javascript:jsAccionAutenticacion( 'AutenticarPorOriginal','${solicitanteAutenticacion.solicitante.idPersona}','${solicitanteAutenticacion.solicitante.id.rfc}','${solicitanteAutenticacion.solicitante.tipoPersona}','${solicitanteAutenticacion.solicitante.id.tipoSolicitante}','${solicitanteAutenticacion.autenticacion.idAutenticacion}','${solicitanteAutenticacion.solicitante.estatus}');"> 
																	${solicitanteAutenticacion.solicitante.id.tipoSolicitante}
																</html:link>								
															</logic:equal>
															<logic:notEqual value="1" name="solicitanteAutenticacion" property="autenticacion.catEstatusAutenticacion.idEstatusAutenticacion">
<html:link href="javascript:jsAccionAutenticacion( 'AutenticarPorOriginal','${solicitanteAutenticacion.solicitante.idPersona}','${solicitanteAutenticacion.solicitante.id.rfc}','${solicitanteAutenticacion.solicitante.tipoPersona}','${solicitanteAutenticacion.solicitante.id.tipoSolicitante}','','${solicitanteAutenticacion.solicitante.estatus}');">
																	${solicitanteAutenticacion.solicitante.id.tipoSolicitante}
																</html:link>								
															</logic:notEqual>
														</logic:notEqual>
														<logic:equal value="2" name="solicitanteAutenticacion" property="solicitante.tipoPersona">
															${solicitanteAutenticacion.solicitante.id.tipoSolicitante}
														</logic:equal>
													</display:column>
													<display:column title="Status Autenticacion" headerClass="hd11"
																		style="Width:10%; text-align: center;">
														<logic:notEqual value="2" name="solicitanteAutenticacion" property="solicitante.tipoPersona">
															<logic:equal value="1" name="solicitanteAutenticacion" property="autenticacion.catEstatusAutenticacion.idEstatusAutenticacion">
<html:link href="javascript:jsAccionAutenticacion( 'AutenticarPorOriginal','${solicitanteAutenticacion.solicitante.idPersona}','${solicitanteAutenticacion.solicitante.id.rfc}','${solicitanteAutenticacion.solicitante.tipoPersona}','${solicitanteAutenticacion.solicitante.id.tipoSolicitante}','${solicitanteAutenticacion.autenticacion.idAutenticacion}','${solicitanteAutenticacion.solicitante.estatus}');"> 
																	${solicitanteAutenticacion.autenticacion.catEstatusAutenticacion.descripcion}
																</html:link>								
															</logic:equal>
															<logic:notEqual value="1" name="solicitanteAutenticacion" property="autenticacion.catEstatusAutenticacion.idEstatusAutenticacion">
<html:link href="javascript:jsAccionAutenticacion( 'AutenticarPorOriginal','${solicitanteAutenticacion.solicitante.idPersona}','${solicitanteAutenticacion.solicitante.id.rfc}','${solicitanteAutenticacion.solicitante.tipoPersona}','${solicitanteAutenticacion.solicitante.id.tipoSolicitante}','','${solicitanteAutenticacion.solicitante.estatus}');">
																	${solicitanteAutenticacion.autenticacion.catEstatusAutenticacion.descripcion}
																</html:link>								
															</logic:notEqual>
														</logic:notEqual>
														<logic:equal value="2" name="solicitanteAutenticacion" property="solicitante.tipoPersona">
															NA
														</logic:equal>
														
													</display:column>
													<display:column title="Forma Autenticacion" headerClass="hd11"
																		style="Width:10%; text-align: center;">
														<logic:notEqual value="2" name="solicitanteAutenticacion" property="solicitante.tipoPersona">
															<logic:equal value="1" name="solicitanteAutenticacion" property="autenticacion.catEstatusAutenticacion.idEstatusAutenticacion">
<html:link href="javascript:jsAccionAutenticacion( 'AutenticarPorOriginal','${solicitanteAutenticacion.solicitante.idPersona}','${solicitanteAutenticacion.solicitante.id.rfc}','${solicitanteAutenticacion.solicitante.tipoPersona}','${solicitanteAutenticacion.solicitante.id.tipoSolicitante}','${solicitanteAutenticacion.autenticacion.idAutenticacion}','${solicitanteAutenticacion.solicitante.estatus}');"> 
																	${solicitanteAutenticacion.autenticacion.catFormaAutenticacion.descripcion}
																</html:link>								
															</logic:equal>
															<logic:notEqual value="1" name="solicitanteAutenticacion" property="autenticacion.catEstatusAutenticacion.idEstatusAutenticacion">
<html:link href="javascript:jsAccionAutenticacion( 'AutenticarPorOriginal','${solicitanteAutenticacion.solicitante.idPersona}','${solicitanteAutenticacion.solicitante.id.rfc}','${solicitanteAutenticacion.solicitante.tipoPersona}','${solicitanteAutenticacion.solicitante.id.tipoSolicitante}','');">
																	${solicitanteAutenticacion.autenticacion.catFormaAutenticacion.descripcion}
																</html:link>								
															</logic:notEqual>
														</logic:notEqual>
														<logic:equal value="2" name="solicitanteAutenticacion" property="solicitante.tipoPersona">
															NA
														</logic:equal>
													</display:column>
													<display:column title="Activo" headerClass="hd11"
																	style="Width:10%; text-align: center;">
																	${solicitanteAutenticacion.solicitante.estatus}
													</display:column>
												</display:table>
											</td>
										</tr>
										<tr><td height="30px"></td></tr>
										<tr>
												<td width="30px">
													<table>
													
													<tr>
													<td>
													<table border="2">
														<tr>
														<td class="datos">TUM</td>
														<td class="LabelRed"><nested:write name="autorizacionesHomeForm" property="tum"/></td>
														</tr>
														<tr>
														<td class="datos">DUN</td>
														<td class="LabelRed"><nested:write name="autorizacionesHomeForm" property="dun"/></td>
														</tr>
														<tr>
														<td class="datos">CC</td>
														<td class="LabelRed"><nested:write name="autorizacionesHomeForm" property="cc"/></td>
														</tr>
													</table>
													</td>
													<td>
													<table border="2">
															<tr>
															<logic:equal name="autorizacionesHomeForm" property="ocultarAval" value="S">
														    <td>
															<table border="1">
															<tr>
															<td class="datos">TUM AVAL</td>
															<td class="LabelRed"><nested:write name="autorizacionesHomeForm" property="tumAval"/></td>
															</tr>
															<tr>
															<td class="datos">DUN AVAL</td>
															<td class="LabelRed"><nested:write name="autorizacionesHomeForm" property="dunAval"/></td>
															</tr>
															<tr>
															<td class="datos">CC AVAL</td>
															<td class="LabelRed"><nested:write name="autorizacionesHomeForm" property="ccAval"/></td>
															</tr>
															</table>
														    </td>
														    </logic:equal>	
														    </tr>
													</table>
													</td>
													</tr>
													
													</table>
												</td>
										</tr>
										
										<tr><td>NA= No aplica en personas morales</td></tr>
									</table>
								</td>
							</tr>
							
							
						</table>
					</td>
				</tr>
			</table>
		</td>
	</tr>
 	<logic:equal value="false" name="autorizacionesHomeForm" property="selectedAutenticado"> 
		<tr><td height="10px"></td></tr>
		<tr>
			<td>
				<table>
					<tr>
						<td></td>
						<td class="SubTit">
							Consultas anteriores a buró de crédito
						</td>
					</tr>
					<tr>
						<td></td>
						<td>
							<table>
								<tr>
									<td></td>
									<td>
										<table>
											<tr>
												<td>
													<display:table name="autorizacionesHomeForm.buroSolicitudesAnteriores" id="anteriores" class="EstiloFM"
														 requestURI="submenuDetalleAction.do">
														<display:column title="Num. Control" headerClass="hd8" style="Width:90px; text-align: left;">
															<html:link href="javascript:jsReporteBuro('${anteriores.idConsulta}');">
																${anteriores.numControlBuro}
															</html:link>
														</display:column>
														<display:column title="Num. Solicitud" headerClass="hd8" style="Width:90px; text-align: left;">
															<html:link href="javascript:jsReporteBuro('${anteriores.idConsulta}');">
																${anteriores.solicitud}
															</html:link>
														</display:column>
														<display:column title="Tipo" headerClass="hd2" style="Width:50px; text-align: left;">
															<html:link href="javascript:jsReporteBuro('${anteriores.idConsulta}');">
																${anteriores.tipo}
															</html:link>
														</display:column>
														<display:column title="RFC" headerClass="hd8" style="Width:100px; text-align: left;">
															<html:link href="javascript:jsReporteBuro('${anteriores.idConsulta}');">
																${anteriores.rfc}
															</html:link>
														</display:column>
														<display:column title="Fecha de Consulta" style="Width:150px; text-align: left;" headerClass="hd8">
															<html:link href="javascript:jsReporteBuro('${anteriores.idConsulta}');">
																${anteriores.fechaConsulta}
															</html:link>
														</display:column>
														<display:column title="Usuario" style="Width:100px; text-align: left;" headerClass="hd8">
															<html:link href="javascript:jsReporteBuro('${anteriores.idConsulta}');">
																${anteriores.usuario}
															</html:link>
														</display:column>
														<display:column title="Estatus Autenticacion" style="Width:100px; text-align: left;" headerClass="hd8">
															<html:link href="javascript:jsReporteBuro('${anteriores.idConsulta}');">
																${anteriores.estatusAutenticacion}
															</html:link>
														</display:column>
														<display:column title="Forma Autenticacion" style="Width:100px; text-align: left;" headerClass="hd8">
															<html:link href="javascript:jsReporteBuro('${anteriores.idConsulta}');">
																${anteriores.formaAutenticacion}
															</html:link>
														</display:column>
														<display:column title="Activo" style="Width:100px; text-align: left;" headerClass="hd8">
															<html:link href="javascript:jsReporteBuro('${anteriores.idConsulta}');">
																${anteriores.activo}
															</html:link>
														</display:column>
														<display:column title="Asignar Consulta a Persona"
															style="Width:200px; text-align: center;" headerClass="hd8">
															<ul id="secondary">
																<html:link href="JavaScript: javascript:asignarAutenticacion('${anteriores.idConsulta}');" styleClass="boton"
																styleId="Consultar">Asignar</html:link>
															</ul>
														</display:column>
														<display:column title="Consulta de Reporte"
															style="Width:200px; text-align: center;" headerClass="hd8">
															<ul id="secondary">
																<html:link href="JavaScript: javascript:jsReporteBuro('${anteriores.idConsulta}');" styleClass="boton"
																styleId="Pdf">Pdf</html:link>
															</ul>
														</display:column>
														<display:column title="Hoja Buro de Credito"
															style="Width:200px; text-align: center;" headerClass="hd8">
															<ul id="secondary">
																<html:link href="JavaScript: javascript:jsBuroGenericoPDF('${anteriores.rol}','${anteriores.idPersona}','${anteriores.idConsulta}');" styleClass="boton"
																styleId="Pdf">Hoja B.C.</html:link>
															</ul>
														</display:column>
													</display:table>
												</td>
											</tr>
										</table>
									</td>
								</tr>
								<tr><td height="10px"></td></tr>
								<tr>
									<td width="10px"></td>
									<td>
										<table border="0" align="left" cellpadding="0"
											cellspacing="0">
											<tr>
											
											
												<td align="left" width="40px">
													<botonTag:imageLink img="save.png" action="Nueva Consulta a Buró" id="guardar" call="JavaScript:muestraConfirmacion();" page="pgAutorizacionesBuroDeCredito" key="btnAutorizacionesBuroDeCreditoConsultar"  />
													
													<!-- div id="menuAutorizaciones">
														<ul id="secondary">
															<li>
																<html:link href="JavaScript: muestraConfirmacion();"> <span> Consultar Buró </span> </html:link>
															</li>
														</ul>
													</div-->
												</td>
												
											</tr>
											
											<tr><td height="1px" bgcolor="#8D0B0B" width="100%" align="left"></td></tr>
											<tr>
												<td width="100%">
													<b><font color="#8D0B0B">N O T A:</font></b> Sólo se podrá realizar consulta a buró de crédito <font color="#8D0B0B">SÍ SE CUENTA CON LA AUTORIZACION EN ORIGINAL</font> por parte del solicitante, es muy importante tomarlo en cuenta, ya que en caso contrario habrá sanciones por parte de Buró de crédito.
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
		
 	</logic:equal> 
</table>
<nested:hidden name="autorizacionesHomeForm" property="idAutorizacionSelected" />
<nested:hidden name="autorizacionesHomeForm" property="solicitante.id.rfc"/>
<nested:hidden name="autorizacionesHomeForm" property="solicitante.id.tipoSolicitante" />
<nested:hidden name="autorizacionesHomeForm" property="solicitante.tipoPersona" />
<nested:hidden name="autorizacionesHomeForm" property="solicitante.idPersona" />
<nested:hidden name="autorizacionesHomeForm" property="solicitante.estatus" />
<nested:hidden name="autorizacionesHomeForm" property="burosAutenticados.cadEnviada" />
