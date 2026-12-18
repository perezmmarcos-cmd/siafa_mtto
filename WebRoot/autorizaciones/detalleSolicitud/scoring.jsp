<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/scoring.js'></script>
<script language="javascript">
// function jsActScore(score) {
	
// 	scoring.guardaScore( score.value, function(resp){
// 		if (resp) {
// 			alert('BCSCORE ACTUALIZADO')
// 		}
// 	});
// }
var uriCta;
var windCuentas;
var windMostrar;

function jsCuentas(parametro){
	if(parametro =='titular')//'&solicitud.cliente.idProsOper=' + idProsOper +
		uriCta = 'scoring.do?op=' + 'RecuperaCtas' + '&subOp=consTitular'+
			 	'&solicitud.cliente.idProsOper=' + document.getElementById("solicitud.cliente.idProsOper").value;
	else
		uriCta = 'scoring.do?op=' + 'RecuperaCtas' + '&subOp=consAval'+
	 	'&solicitud.cliente.idProsOper=' + document.getElementById("solicitud.cliente.idProsOper").value;
		
//  	alert(document.getElementById("solicitud.cliente.idProsOper").value);
	linkTreeCuentas(uriCta);
	windCuentas.show().focus();
}

function linkTreeCuentas(uriCta){
	if(!windCuentas){
		windCuentas = generateWinCuentas(uriCta);
	}
	else if(windCuentas){
		var iframe = Ext.get('windCuentas');				  		 	
            iframe.dom.src = uriCta;
	}
}

function generateWinCuentas(url){
	return new Ext.Window({ 
           applyTo     : 'ventanaCtas',
           layout      : 'fit',
           width       : 1010,
           height      : 500,
           y			: 40,
            closable	: true,
            closeAction: 'hide',
            plain       : true,
            modal		: true,
            draggable	: false,
            expandOnShow  : true,
            html: '<iFrame src="'+url+'" name="windCuentas" id="windCuentas"   style="width: 1000px; height: 400px;" frameborder="10"></iFrame>',
            buttons: [{
               text     : 'Regresar',
               handler  : function(){
                   jsCerrar();
                   windCuentas.hide();
                    }
            }
            ]
	});
}

function jsCerrar(){
	
	var iframe = document.getElementById('windCuentas');
	var innerDoc =  iframe.contentDocument || iframe.contentWindow.document;
	
	if(innerDoc.getElementById('recalcular').value == 'SI'){
		autorizacionesHomeForm.op.value = "Calcular";
		autorizacionesHomeForm.idScoringIndividual.value = innerDoc.getElementById('idScoringIndividual').value;
		
		alert("Se tiene que calcular de nuevo el scoring");
		
	}else
		autorizacionesHomeForm.op.value = "";
	
	
	autorizacionesHomeForm.submit();
	mostrarMascara();
}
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
                closable	: false,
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
function jsCalculaManc(){
	var obj = document.getElementById("pagosAval");
	if(obj==null){
		autorizacionesHomeForm.mancomunar.checked = false;
		alert('No tiene privilegios para mancomunar ingresos');
	}
	else{
		autorizacionesHomeForm.op.value = 'Calcular';
	 	mostrarMascara();
	 	autorizacionesHomeForm.submit();
	}
		
}
function jsCalcular(){
	autorizacionesHomeForm.op.value = 'Calcular';
	mostrarMascara();
	autorizacionesHomeForm.submit();
}

function simularEnganche(){
	if(document.getElementById("engancheVariable").value != "" || document.getElementById("engancheVariable").value ){
		autorizacionesHomeForm.op.value = 'Simulacion';
		mostrarMascara();
		autorizacionesHomeForm.submit();
	}else {
		alert("Favor de Ingresar la variable de enganche");
	}
}


	function cargar(){}
	
	var ventanaDictamen;
	var ventanaReglasElicitadas;
	
	function jsMostrarDictamenAutomatico(){		
		ventanaDictamen = abrirVentanaEstatica(ventanaDictamen,'ventanaAutomaticoInterveniente',150,500,190);		
	}
	
	function jsMostrarReglasElicitadas(idScoringPerfil){
		var uri='scoringReglasElicitadas.do?idScoringPerfil=' + idScoringPerfil;
		ventanaReglasElicitadas = abrirVentana(ventanaReglasElicitadas,'ventanaReglasElicitadas','iframeReglasElicitadas',uri,150,650,200);		
	}
	
	function generarVentanaExt(div,nombreIframe,url,y,ancho,alto){
    	return new Ext.Window({
                applyTo     : div,
                y			: y,
                width       : ancho,
                layout      : 'absolute',
                height      : alto,                
                closable    : true,
                closeAction : 'hide',                                 
                plain       : true,
                modal		: true,
                draggable	: false,
                maskDisabled : true,
                expandOnShow  : true,
                remote		: true,
                html: '<iFrame src="'+url+'" name="'+nombreIframe+'" id="'+nombreIframe+'"   style="width:'+(ancho+40)+'px; height: '+alto+'px;" frameborder="0"></iFrame>' 
            });
    }
    
	function generarVentanaEstaticaExt(div,y,ancho,alto){
    	return new Ext.Window({
                applyTo     : div,                
                y			: y,
                width       : ancho,
                height      : alto,
                closable    : true,
                closeAction : 'hide',
                border		: false, 
                plain       : true,
                modal		: true,
                draggable	: false,
                remote		: true,
                expandOnShow  : true 
            });
    }
    
	function abrirVentanaEstatica(ventana,div,y,ancho,alto){
		if(!ventana){
			ventana = generarVentanaEstaticaExt(div,y,ancho,alto);
		}  
		ventana.show();		
		return ventana;
	}
	
	function abrirVentana(ventana,div,nombreIframe,uri,y,ancho,alto){
		if(!ventana){
			ventana = generarVentanaExt(div,nombreIframe,uri,y,ancho,alto);
		} else if(ventana){
			var iframe = Ext.get(nombreIframe);
			iframe.dom.src = uri;
		}		
		ventana.show();
		return ventana;
	}
	
	
	function jsCotizador(){
		var idProsOper = document.getElementById("solicitud.cliente.idProsOper").value;
		window.open("<%=request.getContextPath()%>/Cotizador.do?idProsOper="+idProsOper+"&determinaMenuCotizador=activo","", "width=1200,height=700,scrollbars=YES,modal=yes");
	}
	
	
	function jsNotificacionCotizador(){
		var solicitud = document.getElementById("solicitud.cliente.idProsOper").value;
		autorizacionesHomeForm.op.value = 'Notificar';
		mostrarMascara();
		autorizacionesHomeForm.submit();
	}
	
	
	function jsFondoResultadoScoring(){
	  var dato = autorizacionesHomeForm.puntosScore;
	  dato.style.backgroundColor = "#FFFF00";
	  
	}
		
</script>
<div style="visibility:hidden;" id="ventanaEstudioPDF"></div>
<div style="visibility:hidden;" id="ventanaCtas"></div>
<table align="left" width="100%" cellspacing="0" cellpadding="0"
	border="0">
	<tr>
		<td width="100%">
			<div id="generales">
				<table width="100%">
					<tr>
						<td colspan="2">
							<table width="100%" border="0">
								<tr>
									<td colspan="5" align="left" class="SubTit">
										Modelo de Decision
									</td>
								</tr>
								
								<tr>
								<td>
								<nested:write name="autorizacionesHomeForm" property="fechaTripartito" />
								</td>
								</tr>
								
								<tr>
								<logic:equal name="autorizacionesHomeForm" property="visibleResultadoComercial"	value="VISIBLE_A_COMERCIAL">	
								<td align="left"  >
									<table align="left" width="100%" border="0">
									<tr>
									
									  <logic:notEmpty name="autorizacionesHomeForm" property="titular" >
										<td class="datos">Capacidad Titular:</td>
										<logic:lessThan name="autorizacionesHomeForm"
											property="titular.capacidadPago" value="0.0">
											<td align="left" class="input-upper"
												style="text-align:left;color:red;">0.0</td>
										</logic:lessThan>
										<logic:greaterEqual name="autorizacionesHomeForm"
											property="titular.capacidadPago" value="0.0">
											<td align="left" class="input-upper"
												style="text-align:left;
															<bean:write name="autorizacionesHomeForm" property="titular.attrColorCP"/>">
												<bean:write name="autorizacionesHomeForm"
													property="titular.capacidadPago" />
											</td>
										</logic:greaterEqual>
										</logic:notEmpty>
										
										<logic:notEmpty name="autorizacionesHomeForm" property="mejorAval" >
										<td class="datos" >Capacidad Aval:</td>
										<logic:lessThan name="autorizacionesHomeForm"
											property="mejorAval.capacidadPago" value="0.0">
											<td  align="left" class="input-upper"
												style="text-align:left;color:red;">0.0</td>
										</logic:lessThan>
										<logic:greaterEqual name="autorizacionesHomeForm"
											property="mejorAval.capacidadPago" value="0.0">
											<td align="left" class="input-upper"
												style="text-align:left;
																<bean:write name="autorizacionesHomeForm" property="mejorAval.attrColorCP"/>">
												<bean:write name="autorizacionesHomeForm"
													property="mejorAval.capacidadPago" />
											</td>
										</logic:greaterEqual>
										</logic:notEmpty>
										
										<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoNormal"	value="ACTIVO">
										<td class="datos" >Semaforo de Perfil:</td>
										<td class="LabelVerde">
										<bean:write name="autorizacionesHomeForm" property="semaforoPerfilTitular" />								
										</td>
										</logic:equal>
									</tr>
									</table>
								</td>
								</logic:equal>
								
								
								</tr>
								
								
							
								<tr>
								<td class="LabelRed">
									<nested:write name="autorizacionesHomeForm" property="avisoVisitaOcular" />
								</td>	
								</tr>
								
								<tr>
									<td>
										<div id="ventanaReglasElicitadas" style="visibility: hidden; display: none; ">
										</div>
										<div id="ventanaAutomaticoInterveniente" style="visibility: hidden; display: none; ">
											<table border="0" width="95%" align="center" bgcolor="#CCCCCC">
												<tr>
													<td align="center" bgcolor="#8a8a8a" width="150px">
														<strong> Dictamen <BR />Balance de Caja </strong>
													</td>
													<td align="center" colspan="3" bgcolor="#8a8a8a">
														<strong> Dictamen Perfil </strong>
													</td>
												</tr>
												<tr>
													<td></td>
													<td class="input-upper">
														Conceder
													</td>
													<td class="input-upper">
														Dudoso
													</td>
													<td class="input-upper">
														Rechazo
													</td>
												</tr>
												<tr>
													<td class="input-upper">
														Suficiente
													</td>
													<td class="datos">
														Conceder
													</td>
													<td class="datos">
														Dudoso
													</td>
													<td class="datos">
														Rechazo
													</td>
												</tr>
												<tr>
													<td class="input-upper">
														Justo
													</td>
													<td class="datos">
														Dudoso
													</td>
													<td class="datos">
														Dudoso
													</td>
													<td class="datos">
														Rechazo
													</td>
												</tr>
												<tr>
													<td class="input-upper">
														Insuficiente
													</td>
													<td class="datos">
														Rechazo
													</td>
													<td class="datos">
														Rechazo
													</td>
													<td class="datos">
														Rechazo
													</td>
												</tr>
											</table>
										</div>
									</td>
								</tr>
								
								<tr>
								<td>
								<table align="center">
								<tr>
									<logic:notEqual name="autorizacionesHomeForm" property="cveScoringNvo" value="2">
										<td width="200px" align="left">
											<botonTag:imageLink img="save.png" action="Calcular" id="guardar" call="JavaScript:jsCalcular();" page="pgAutorizacionesScoring" key="btnAutorizacionesScoringCalcular"  />
										</td>
									</logic:notEqual>
									
									<td>
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									</td>
									
									<td width="200px" align="left">
										<botonTag:imageLink img="addedit.png" action="Cotizador" id="PDF" call="JavaScript:jsCotizador();" page="pgAutorizacionesScoring" key="btnAutorizacionesScoringCalcular"  />
									</td>
								</tr>
								
								<tr>
									<td width="200px" align="left">
										<botonTag:imageLink img="acrobat.png" action="Estudio de Credito" id="PDF" call="JavaScript:jsEstudioPDF();" page="pgAutorizacionesScoring" key="btnAutorizacionesScoringCalcular"  />
									</td>
									
									<td>
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
									</td>
									
									
									<td width="200px" align="left">
										<botonTag:imageLink img="addedit.png" action="Correo" id="PDF" call="JavaScript:jsNotificacionCotizador();" page="pgAutorizacionesScoring" key="btnAutorizacionesScoringCalcular"  />
									</td>
								</tr>
								
								</table>
								</td>
								</tr>
								

							
							
<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">	

<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoNormal"	value="ACTIVO">	
						
<tr>
<td>
<table  align="center" width="100%">
<tr>



<logic:equal name="autorizacionesHomeForm" property="determinaTipoCiScore"	value="20240109">

<logic:equal name="autorizacionesHomeForm" property="determinaSofipo"	value="true">
<td>
<table  align="center" width="100%">
<tr>
								<td align="center" width="100%">
								<table border="2" class="LabelVerde" bordercolor="#ff00" >
								<tr>
									<td class="LabelNegro">
										INFORMACION CI SCORE. 			
									</td>
									<td class="LabelNegro">
										DATO							
									</td>
									<td class="LabelNegro">
										PUNTAJE								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										ARRAIGO HOGAR								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="arraigo_laboral" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="arraigo_laboral_puntos" />									
									</td>
								</tr>
								<tr>
									<td class="datos" >
										ENGANCHE								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="enganche" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="enganche_puntos" />									
									</td>
								</tr>
								<tr>
									<td class="datos" >
										BC SCORE								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="bc_score" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="bc_score_puntos" />									
									</td>
								</tr>
								<tr>
									<td class="datos" >
										REGIONAL								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="estado_domicilio" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="estado_domicilio_puntos" />									
									</td>
								</tr>	
								<tr>
									<td class="datos" >
										MONTO A FINANCIAR								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="montoFinanciar" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="montoFinanciarPuntos" />									
									</td>
								</tr>	
								<tr>
									<td class="datos" >
										OBLIGADO								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="avalPuntos" />									
									</td>
								</tr>	
								
									
								<tr>
									<td class="comunicadoBlack" >
										DICTAMEN CI SCORE								
									</td>
									<td class="comunicadoBlack"  >
										<bean:write name="autorizacionesHomeForm" property="dictamenCiScoreTitular" />									
									</td>
									<td class="comunicadoBlack" >
										<bean:write name="autorizacionesHomeForm" property="puntosScore" />									
									</td>
								</tr>														
								</table>
								</td>
								</tr>
								
								
							   <tr>
								<td align="center" width="100%">
								<table border="2" class="datos">
								<tr>
									<td class="datos" >
										Enganche Parametrizado 								
									</td>
									<td class="datos">
											Ingresa Enganche:<html:text 		property="engancheVariable" 
																				
																				onkeyup="jsVerificaTecla(17,this.value)"
																				maxlength="10"
																				styleId="engancheVariable" />			 							
									</td>
									<td class="datos">
													<html:button property="simulador" value="Simulador" styleClass="boton"  onclick="simularEnganche();"/>
									</td>
									<td>
																		
									</td>
									<td>
																	
									</td>
								</tr>
								</table>
								</td>
								</tr>
								
								
								
</table>
</td>
</logic:equal>


<logic:equal name="autorizacionesHomeForm" property="determinaSofipo"	value="false">
<td>
<table  align="center" width="100%">
<tr>
								<td align="center" width="100%">
								<table border="2" class="LabelVerde" bordercolor="#ff00" >
								<tr>
									<td class="LabelNegro">
										INFORMACION CI SCORE. 			
									</td>
									<td class="LabelNegro">
										DATO							
									</td>
									<td class="LabelNegro">
										PUNTAJE								
									</td>
								</tr>
								<!-- 
								<tr>
									<td class="datos" >
										TIPO EMPLEO								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="tipo_empleo" />								
									</td>									
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="tipo_empleo_puntos" />									
									</td>		
								</tr>
								-->
								<tr>
									<td class="datos" >
										ARRAIGO LABORAL								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="arraigo_laboral" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="arraigo_laboral_puntos" />									
									</td>
								</tr>
								<tr>
									<td class="datos" >
										ENGANCHE								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="enganche" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="enganche_puntos" />									
									</td>
								</tr>
								<tr>
									<td class="datos" >
										CAPACIDAD DE PAGO								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="capacidad_pago" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="capacidad_pago_puntos" />									
									</td>
								</tr>
								<tr>
									<td class="datos" >
										BC SCORE								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="bc_score" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="bc_score_puntos" />									
									</td>
								</tr>
								<tr>
									<td class="datos" >
										ESTADO DOMICILIO								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="estado_domicilio" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="estado_domicilio_puntos" />									
									</td>
								</tr>	
								<tr>
									<td class="datos" >
										EDAD								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="edad" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="edadPuntos" />									
									</td>
								</tr>	
								<tr>
									<td class="datos" >
										MONTO A FINANCIAR								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="montoFinanciar" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="montoFinanciarPuntos" />									
									</td>
								</tr>	
								<tr>
									<td class="datos" >
										CLIENTE REPETITIVO								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="clienteRepetitivo" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="clienteRepetitivoPuntos" />									
									</td>
								</tr>	
								
									
								<tr>
									<td class="comunicadoBlack" >
										DICTAMEN CI SCORE								
									</td>
									<td class="comunicadoBlack"  >
										<bean:write name="autorizacionesHomeForm" property="dictamenCiScoreTitular" />									
									</td>
									<td class="comunicadoBlack" >
										<bean:write name="autorizacionesHomeForm" property="puntosScore" />									
									</td>
								</tr>														
								</table>
								</td>
								</tr>
								
								
							   <tr>
								<td align="center" width="100%">
								<table border="2" class="datos">
								<tr>
									<td class="datos" >
										Enganche Parametrizado 								
									</td>
									<td class="datos">
											Ingresa Enganche:<html:text 		property="engancheVariable" 
																				
																				onkeyup="jsVerificaTecla(17,this.value)"
																				maxlength="10"
																				styleId="engancheVariable" />			 							
									</td>
									<td class="datos">
													<html:button property="simulador" value="Simulador" styleClass="boton"  onclick="simularEnganche();"/>
									</td>
									<td>
																		
									</td>
									<td>
																	
									</td>
								</tr>
								</table>
								</td>
								</tr>
								
								
								
</table>
</td>
</logic:equal>
</logic:equal>

<logic:equal name="autorizacionesHomeForm" property="determinaTipoCiScore"	value="20230101">
<td>
<table  align="center" width="100%">
<tr>
								<td align="center" width="100%">
								<table border="2" class="LabelVerde" bordercolor="#ff00" >
								<tr>
									<td class="LabelNegro">
										INFORMACION CI SCORE 			
									</td>
									<td class="LabelNegro">
										DATO							
									</td>
									<td class="LabelNegro">
										PUNTAJE								
									</td>
								</tr>
								
								<tr>
									<td class="datos" >
										TIPO EMPLEO								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="tipo_empleo" />								
									</td>									
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="tipo_empleo_puntos" />									
									</td>		
								</tr>
								
								<tr>
									<td class="datos" >
										ARRAIGO LABORAL								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="arraigo_laboral" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="arraigo_laboral_puntos" />									
									</td>
								</tr>
								<tr>
									<td class="datos" >
										ENGANCHE								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="enganche" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="enganche_puntos" />									
									</td>
								</tr>
								<tr>
									<td class="datos" >
										CAPACIDAD DE PAGO								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="capacidad_pago" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="capacidad_pago_puntos" />									
									</td>
								</tr>
								<tr>
									<td class="datos" >
										BC SCORE								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="bc_score" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="bc_score_puntos" />									
									</td>
								</tr>
								<tr>
									<td class="datos" >
										ESTADO DOMICILIO								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="estado_domicilio" />									
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="estado_domicilio_puntos" />									
									</td>
								</tr>	
								<tr>
									<td class="comunicadoBlack" >
										DICTAMEN CI SCORE								
									</td>
									<td class="comunicadoBlack"  >
										<bean:write name="autorizacionesHomeForm" property="dictamenCiScoreTitular" />									
									</td>
									<td class="comunicadoBlack" >
										<bean:write name="autorizacionesHomeForm" property="puntosScore" />									
									</td>
								</tr>														
								</table>
								</td>
								</tr>
								
								
							   <tr>
								<td align="center" width="100%">
								<table border="2" class="datos">
								<tr>
									<td class="datos" >
										Enganche Parametrizado 								
									</td>
									<td class="datos">
											Ingresa Enganche:<html:text 		property="engancheVariable" 
																				
																				onkeyup="jsVerificaTecla(17,this.value)"
																				maxlength="10"
																				styleId="engancheVariable" />			 							
									</td>
									<td class="datos">
													<html:button property="simulador" value="Simulador" styleClass="boton"  onclick="simularEnganche();"/>
									</td>
									<td>
																		
									</td>
									<td>
																	
									</td>
								</tr>
								</table>
								</td>
								</tr>
								
								
								
</table>
</td>
</logic:equal>


<td>
<table  align="center" width="100%">
							<tr>
								<td align="center" width="100%">
								<table border="2" class="LabelVerde" bordercolor="#ff00">
								<tr>
									<td class="LabelNegro">
										INFORMACION CREDITO 			
									</td>
									<td class="LabelNegro">
										DATO							
									</td>
									<td class="LabelNegro">
										PUNTAJE								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										CAPACIDAD DE PAGO							
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="credito_capacidad_pago" />								
									</td>									
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="credito_capacidad_pago_puntos" />								
									</td>		
								</tr>
								<tr>
									<td class="datos" >
										ARRAIGO VIVIENDA								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="credito_arraigo_vivienda" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="credito_arraigo_vivienda_puntos" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										ARRAIGO_EMPLEO								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="credito_arraigo_empleo" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="credito_arraigo_empleo_puntos" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										EDAD								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="credito_edad" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="credito_edad_puntos" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										COMPORTAMIENTO BC								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="credito_comportamiento_bc" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="credito_comportamiento_bc_puntos" />								
									</td>
								</tr>	
								<tr>
									<td class="comunicadoBlack" >
										DICTAMEN CREDITO								
									</td>
									<td class="comunicadoBlack" >
										<bean:write name="autorizacionesHomeForm" property="dictamenVariablesCreditoTitular" />					
									</td>
									<td class="comunicadoBlack" >
																	
									</td>
								</tr>														
								</table>
								</td>
								</tr>

</table>
</td>





<td>
<table  align="center" width="100%">
<tr>
								<td align="center" width="100%">
								<table border="2" class="LabelVerde" bordercolor="#0000">
								<tr>
									<td class="LabelNegro">
										INTERPRETADOR DE BURO		
									</td>
									<td class="LabelNegro">
										DATO							
									</td>
									<td class="LabelNegro">
										PUNTAJE								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										CONSULTAS 3 ULTIMOS MESES								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgo_consulta_3_ultimos_meses" />								
									</td>									
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgo_consulta_3_ultimos_meses_puntos" />								
									</td>		
								</tr>
								<tr>
									<td class="datos" >
										CONSUMIDOR FINAL 60 DIAS								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgo_consumidor_final_60_dias" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgo_consumidor_final_60_diasc_puntos" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										LINEAS REVOLVENTES								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgo_lineas_revolventes" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgo_lineas_revolventes_puntos" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										CUENTAS NUEVAS 3 MESES								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgo_cuentas_nuevas_3_meses" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgo_cuentas_nuevas_3_meses_puntos" />								
									</td>
								</tr>
								<tr>
									<td class="comunicadoBlack" >
										DICTAMEN INTERPRETADOR								
									</td>
									<td class="comunicadoBlack" >
										<bean:write name="autorizacionesHomeForm" property="dictamenVariablesRiesgoTitular" />								
									</td>
									<td class="comunicadoBlack" >
																		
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







							
								<tr>
								<td align="right" width="100%" >
								<table border="2" class="LabelVerde">
								<tr class="LabelVerde">
								
									<td class="LabelVerde">
										SEMAFORO DE PERFIL::								
									</td>
									<td class="LabelVerde">
										<bean:write name="autorizacionesHomeForm" property="semaforoPerfilTitular" />								
									</td>
								</tr>
								</table>
								</td>
								</tr>
								
								
								<tr>
								<logic:equal name="autorizacionesHomeForm" property="buroFormalizador" value="ACTIVO">
								<td align="center">
								<table>
								<tr>
								<td>
								<table  align="center" width="100%">
								<tr>
								<td align="center" width="100%">
								<table border="2" class="LabelVerde" bordercolor="#0000">
								<tr>
									<td class="LabelNegro">
										INTERPRETADOR DE BURO FORMALIZACION		
									</td>
									<td class="LabelNegro">
										DATO							
									</td>
									<td class="LabelNegro">
										PUNTAJE								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										CONSULTAS 3 ULTIMOS MESES								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoConsulta3UltimosMesesFormaliza" />								
									</td>									
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoConsulta3UltimosMesesFormalizaPuntos" />								
									</td>		
								</tr>
								<tr>
									<td class="datos" >
										CONSUMIDOR FINAL 60 DIAS								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoConsumidorFinal60DiasFormaliza" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoConsumidorFinal60DiasFormalizaPuntos" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										LINEAS REVOLVENTES								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoLineasRevolventesFormaliza" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoLineasRevolventesFormalizaPuntos" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										CUENTAS NUEVAS 3 MESES								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoCuentasNuevas3MesesFormaliza" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoCuentasNuevas3MesesFormalizaPuntos" />								
									</td>
								</tr>
								<tr>
									<td class="comunicadoBlack" >
										DICTAMEN INTERPRETADOR								
									</td>
									<td class="comunicadoBlack" >
										<bean:write name="autorizacionesHomeForm" property="dictamenVariablesRiesgoTitularFormaliza" />								
									</td>
									<td class="comunicadoBlack" >
																		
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
								</logic:equal>
								</tr>


								<tr>
								<td>
								<logic:equal name="autorizacionesHomeForm" property="mostrarCalculadoraSubprime" value="ACTIVO">
								<table>
									<tr class="datos">
									<td>
									<nested:write name="autorizacionesHomeForm" property="calificaViabilidadSubprime"  />
									</td>
									</tr>
									<tr class="datos">
									<td>
									<nested:write name="autorizacionesHomeForm" property="calificaPlanSubprime"  />
									</td>
									</tr>	
									<tr class="datos">
									<td>
									<nested:write name="autorizacionesHomeForm" property="engancheMinimoSubprime"  />
									</td>
									</tr>	
									<tr class="datos">
									<td>
									<nested:write name="autorizacionesHomeForm" property="montoMaximoFinanciar"  />
									</td>
									</tr>	
									<tr class="datos">
									<td>
									<nested:write name="autorizacionesHomeForm" property="calificaReglasSubprime"  />
									</td>
									</tr>		
								</table>
								</logic:equal>
								</td>
								</tr>


								<tr>
								<td>
								<table>
								<tr>
								<td>
								<br></br>
								<br></br>
								<br></br>
								<br></br>
								</td>
								</tr>
								</table>
								</td>
								</tr>



								<tr>
								<td align="center" width="100%">
								<table border="2" class="LabelVerde">
								<tr>
									<td class="LabelNegro">
										INFORMACION CREDITO AVAL			
									</td>
									<td class="LabelNegro">
										DATO							
									</td>
									<td class="LabelNegro">
										PUNTAJE								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										CAPACIDAD DE PAGO							
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval_credito_capacidad_pago" />								
									</td>									
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval_credito_capacidad_pago_puntos" />								
									</td>		
								</tr>
								<tr>
									<td class="datos" >
										ARRAIGO VIVIENDA								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval_credito_arraigo_vivienda" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval_credito_arraigo_vivienda_puntos" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										ARRAIGO_EMPLEO								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval_credito_arraigo_empleo" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval_credito_arraigo_empleo_puntos" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										EDAD								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval_credito_edad" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval_credito_edad_puntos" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										COMPORTAMIENTO BC								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval_credito_comportamiento_bc" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval_credito_comportamiento_bc_puntos" />								
									</td>
								</tr>	
								<tr>
									<td class="LabelNegro" >
										DICTAMEN CREDITO AVAL								
									</td>
									<td class="LabelRed" >
										<bean:write name="autorizacionesHomeForm" property="dictamenVariablesCreditoAvales" />					
									</td>
									<td class="LabelRed" >
																	
									</td>
								</tr>														
								</table>
								</td>
								</tr>
								

</logic:equal>

<logic:equal name="autorizacionesHomeForm" property="encenderSubPrime"	value="ACTIVO">	


<tr>
<td>
<table  align="center" width="100%">
<tr>




<td>
<table  align="center" width="100%">
<tr>
								<td align="center" width="100%">
								<table border="2" class="LabelVerde" bordercolor="#ff00" >
									<tr>
									<td class="LabelRed" >
									 Saldos Vencidos:
									</td>
									</tr>

									<tr>
									<td>
									<display:table name="autorizacionesHomeForm.listaSaldosVencidos" pagesize="1000" id="row" class="EstiloFM"
									requestURI="/scoring.do?op=init" >

													   <display:column title="Mop" headerClass="hd11" style="text-align: center; Width:10%">
																<nested:write name="row" property="id.mopActual" />
														</display:column>
														<display:column title="Saldo Vencido" headerClass="hd11" style="text-align: center; Width:10%">
																<nested:write name="row" property="id.montoPagar" format="###,##0.00" />
														</display:column>
														   
									</display:table>
									</td>
									</tr>
									<tr>
									<td class="LabelVerde" >
									 Total:
									</td>
									<td class="LabelVerde" >
									<bean:write name="autorizacionesHomeForm" property="totalMontoPagar" format="###,##0.00"/>	
									</td>
									</tr>
									<tr>
									<td class="LabelVerde" >
									 Total 6% Pago Minimo:
									</td>
									<td class="LabelVerde" >
									<bean:write name="autorizacionesHomeForm" property="totalMontoPagarPorcentaje" format="###,##0.00"/>	
									</td>
									</tr>								
								</table>
								</td>
								</tr>
								
</table>
</td>





<td>
<table  align="center" width="100%">
							<tr>
								<td align="center" width="100%">
								<table border="2" class="LabelVerde" bordercolor="#ff00">
								<tr>
									<td class="LabelNegro">
										INFORMACION CREDITO 			
									</td>
									<td class="LabelNegro">
										DATO							
									</td>
								</tr>
								<tr>
									<td class="datos" >
										CAPACIDAD DE PAGO							
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="credito_capacidad_pago" />								
									</td>									
								</tr>
								<tr>
									<td class="datos" >
										ARRAIGO VIVIENDA								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="credito_arraigo_vivienda" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										ARRAIGO_EMPLEO								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="credito_arraigo_empleo" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										EDAD								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="credito_edad" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										COMPORTAMIENTO BC								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="credito_comportamiento_bc" />								
									</td>
								</tr>	
								<tr>
									<td class="comunicadoBlack" >
										DICTAMEN CREDITO								
									</td>
									<td class="comunicadoBlack" >
										SUBPRIME				
									</td>
									<td class="comunicadoBlack" >
																	
									</td>
								</tr>														
								</table>
								</td>
								</tr>

</table>
</td>





<td>
<table  align="center" width="100%">
<tr>
								<td align="center" width="100%">
								<table border="2" class="LabelVerde" bordercolor="#0000">
								<tr>
									<td class="LabelNegro">
										INTERPRETADOR DE BURO 			
									</td>
									<td class="LabelNegro">
										DATO							
									</td>
								</tr>
								<tr>
									<td class="datos" >
										CONSULTAS 3 ULTIMOS MESES								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgo_consulta_3_ultimos_meses" />								
									</td>									
								</tr>
								<tr>
									<td class="datos" >
										CONSUMIDOR FINAL 60 DIAS								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgo_consumidor_final_60_dias" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										LINEAS REVOLVENTES								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgo_lineas_revolventes" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										CUENTAS NUEVAS 3 MESES								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgo_cuentas_nuevas_3_meses" />								
									</td>
								</tr>
								<tr>
									<td class="comunicadoBlack" >
										DICTAMEN INTERPRETADOR								
									</td>
									<td class="comunicadoBlack" >
										SUBPRIME							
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

<tr>
<td>
<logic:equal name="autorizacionesHomeForm" property="mostrarCalculadoraSubprime" value="ACTIVO">
<table>
	<tr class="datos">
	<td>
	<nested:write name="autorizacionesHomeForm" property="calificaViabilidadSubprime"  />
	</td>
	</tr>
	<tr class="datos">
	<td>
	<nested:write name="autorizacionesHomeForm" property="calificaPlanSubprime"  />
	</td>
	</tr>
	<tr class="datos">
	<td>
	<nested:write name="autorizacionesHomeForm" property="engancheMinimoSubprime"  />
	</td>
	</tr>
	<tr class="datos">
	<td>
	<nested:write name="autorizacionesHomeForm" property="montoMaximoFinanciar"  />
	</td>
	</tr>		
    <tr class="datos">
	<td>
	<nested:write name="autorizacionesHomeForm" property="calificaReglasSubprime"  />
	</td>
	</tr>	
		
</table>
</logic:equal>
</td>
</tr>





							
								<tr>
								<td align="right" width="100%" >
								<table border="2" class="LabelVerde">
								<tr class="LabelVerde">
									<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoNormal"	value="ACTIVO">
									<td class="LabelVerde">
										SEMAFORO DE PERFIL:::								
									</td>
									<td class="LabelVerde">
										<bean:write name="autorizacionesHomeForm" property="semaforoPerfilTitular" />								
									</td>
									</logic:equal>
								</tr>
								</table>
								</td>
								</tr>




								<tr>
								<logic:equal name="autorizacionesHomeForm" property="buroFormalizador" value="ACTIVO">
								<td align="center">
								<table>
								<tr>
								<td>
								<table  align="center" width="100%">
								<tr>
								<td align="center" width="100%">
								<table border="2" class="LabelVerde" bordercolor="#0000">
								<tr>
									<td class="LabelNegro">
										INTERPRETADOR DE BURO FORMALIZACION		
									</td>
									<td class="LabelNegro">
										DATO							
									</td>
									<td class="LabelNegro">
										PUNTAJE								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										CONSULTAS 3 ULTIMOS MESES								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoConsulta3UltimosMesesFormaliza" />								
									</td>									
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoConsulta3UltimosMesesFormalizaPuntos" />								
									</td>		
								</tr>
								<tr>
									<td class="datos" >
										CONSUMIDOR FINAL 60 DIAS								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoConsumidorFinal60DiasFormaliza" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoConsumidorFinal60DiasFormalizaPuntos" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										LINEAS REVOLVENTES								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoLineasRevolventesFormaliza" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoLineasRevolventesFormalizaPuntos" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										CUENTAS NUEVAS 3 MESES								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoCuentasNuevas3MesesFormaliza" />								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="riesgoCuentasNuevas3MesesFormalizaPuntos" />								
									</td>
								</tr>
								<tr>
									<td class="comunicadoBlack" >
										DICTAMEN INTERPRETADOR								
									</td>
									<td class="comunicadoBlack" >
										<bean:write name="autorizacionesHomeForm" property="dictamenVariablesRiesgoTitularFormaliza" />								
									</td>
									<td class="comunicadoBlack" >
																		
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
								</logic:equal>
								</tr>

								<tr>
								<td>
								<table>
								<tr>
								<td>
								<br></br>
								<br></br>
								<br></br>
								<br></br>
								</td>
								</tr>
								</table>
								</td>
								</tr>



								<tr>
								<td align="center" width="100%">
								<table border="2" class="LabelVerde">
								<tr>
									<td class="LabelNegro">
										INFORMACION CREDITO AVAL			
									</td>
									<td class="LabelNegro">
										DATO							
									</td>
								</tr>
								<tr>
									<td class="datos" >
										CAPACIDAD DE PAGO							
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval_credito_capacidad_pago" />								
									</td>									
								</tr>
								<tr>
									<td class="datos" >
										ARRAIGO VIVIENDA								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval_credito_arraigo_vivienda" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										ARRAIGO_EMPLEO								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval_credito_arraigo_empleo" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										EDAD								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval_credito_edad" />								
									</td>
								</tr>
								<tr>
									<td class="datos" >
										COMPORTAMIENTO BC								
									</td>
									<td class="datos" >
										<bean:write name="autorizacionesHomeForm" property="aval_credito_comportamiento_bc" />								
									</td>
								</tr>	
								<tr>
									<td class="LabelNegro" >
										DICTAMEN CREDITO AVAL								
									</td>
									<td class="LabelRed" >
										SUBPRIME					
									</td>
								</tr>														
								</table>
								</td>
								</tr>          


</logic:equal>	


</logic:equal>								 
								 
								
								<tr>
									<logic:equal name="autorizacionesHomeForm" property="cveScoringNvo"	value="0">
										<td align="center" width="100%" class="Estilo3">
												Los intervinientes de esta solicitud no han sido evaluados por
												el proceso de Scoring
										</td>
									</logic:equal>
									<logic:equal name="autorizacionesHomeForm" property="cveScoringNvo" value="2">
										<td align="center" width="100%">
											<table border="0">
												<tr>
													<td align="center">
														<table width="80%" border="0" cellpadding="1"
															cellspacing="0" class="tableDojo2">
															<thead>
																<tr>
																	<th class="datos">
																		<strong><bean:message
																				key="autorizaciones.scorign.rubro" /> </strong>
																	</th>
																	<logic:iterate id="perfil" name="autorizacionesHomeForm" property="perfilesList">
																		<th class="datos" align="center">
																			<strong>
																				<bean:write name="perfil" property="rol.descripcion" /><br/><bean:write name="perfil" property="solicitante.rfc" />
																			</strong>
																		</th>
																	</logic:iterate>
																</tr>
															</thead>
															<tbody>
																<tr>
																	<td colspan="5" align="center" bgcolor="#8a8a8a">
																		<strong> <bean:message key="autorizaciones.scorign.intervinientes" /> </strong>
																	</td>
																</tr>
																<tr>
																	<td align="left" class="datos" width="350px">
																		<bean:message key="autorizaciones.scorign.ingresos" />
																	</td>
																	<logic:iterate id="perfil" name="autorizacionesHomeForm" property="perfilesList">
																		<td align="right">
																			<strong>
																				<bean:write name="perfil" property="ingresos" format="$ ###,##0.00" />
																			</strong>
																		</td>
																	</logic:iterate>
																</tr>
																<tr>
																	<td align="left" class="datos" width="350px">
																		<bean:message
																			key="autorizaciones.scorign.compromisosTotalesBuro" />
																	</td>
																	<logic:iterate id="perfil" name="autorizacionesHomeForm" property="perfilesList">
																	<td align="right">
																		<strong>
																			<bean:write name="perfil" property="compromisosBuro" format="$ ###,##0.00" />
																		</strong>
																	</td>
																	</logic:iterate>
																</tr>
																<tr bgcolor="#FFD7CF">
																	<td align="left" class="datos" width="350px" bgcolor="#FFD7CF">
																		<bean:message key="autorizaciones.scorign.mensualidad" />
																	</td>
																	<logic:iterate id="perfil" name="autorizacionesHomeForm" property="perfilesList">
																		<td bgcolor="#FFD7CF" align="right">
																			<strong>
																				<bean:write name="perfil" property="scoringOperacion.mensualidad" format="$ ###,##0.00"/>
																			</strong>
																		</td>
																	</logic:iterate>
																</tr>
																<!--<tr>
																	<td align="left" class="datos" width="350px">
																		<bean:message key="autorizaciones.scorign.balance.caja" />
																	</td>
																	<logic:iterate id="perfil" name="autorizacionesHomeForm" property="perfilesList">
																		<td align="right">
																			<strong>
																				<bean:write name="perfil" property="balanceCaja" format="$ ###,##0.00" />
																			</strong>
																		</td>
																	</logic:iterate>
																</tr>-->
																<tr>
																	<td align="left" class="datos" width="350px">
																		<bean:message
																			key="autorizaciones.scorign.ratio.cobertura" />
																	</td>
																	<logic:iterate id="perfil" name="autorizacionesHomeForm" property="perfilesList">
																	<td align="right">
																		<strong>
																			<bean:write name="perfil" property="ratioCobertura" format="##0.00" />
																		</strong>
																	</td>
																	</logic:iterate>
																</tr> 
																<tr bgcolor="#FFD7CF">
																	<td align="left" class="datos" width="350px" bgcolor="#FFD7CF">
																		<bean:message key="autorizaciones.scorign.dictamen.balance.caja" />
																	</td>
																	<logic:iterate id="perfil" name="autorizacionesHomeForm" property="perfilesList">
																		<td bgcolor="#FFD7CF">
																			<strong>
																				<logic:present name="perfil" property="dictamenBalanceCaja">
																					<bean:write name="perfil" property="dictamenBalanceCaja.descripcion" />
																				</logic:present>
																			</strong>
																		</td>
																	</logic:iterate>
																</tr> 
																<tr>
																	<td align="left" class="datos" width="350px">
																		<bean:message
																			key="autorizaciones.scorign.probabilidad.mora" />
																	</td>
																	<logic:iterate id="perfil" name="autorizacionesHomeForm" property="perfilesList">
																		<td align="right">
																			<strong>
																				<bean:write name="perfil" property="probabilidadPerfil" format="##0.00" />%
																			</strong>
																		</td>
																	</logic:iterate>
																</tr>
																<!-- <tr bgcolor="#FFD7CF">
																	<td align="left" class="datos" width="350px">
																		<bean:message
																			key="autorizaciones.scorign.dictamen.perfil" />
																	</td>
																	<logic:iterate id="perfil" name="autorizacionesHomeForm" property="perfilesList">
																	<td>
																		<logic:present name="perfil" property="dictamenPerfil">
																			<strong>
																				<bean:write name="perfil" property="dictamenPerfil.descripcion" />
																			</strong>
																		</logic:present>
																	</td>
																	</logic:iterate>
																</tr> 
																<tr bgcolor="#FFD7CF">
																	<td align="left" class="datos" width="350px">
																		<bean:message
																			key="autorizaciones.scorign.capacidadDePago" />
																	</td>
																	<logic:iterate id="perfil" name="autorizacionesHomeForm" property="perfilesList">
																	<td>
																		<strong>
																			<bean:write name="perfil" property="capacidadPago" format="##0.00"/>
																		</strong>
																	</td>
																	</logic:iterate>
																</tr>-->
																<tr bgcolor="#DB726B">
																	<td align="left" class="datos" width="350px">
																		<bean:message key="autorizaciones.scorign.dictamen.automatico.interviniente" />
																	</td>
																	<logic:iterate id="perfil" name="autorizacionesHomeForm" property="perfilesList">
																		<td>

																			<logic:present name="perfil" property="dictamenAutomatico">
																				<html:link href="javaScript:jsMostrarDictamenAutomatico()">
																					<bean:write name="perfil" property="dictamenAutomatico.descripcion" />
																				</html:link>
																			</logic:present>
																			<logic:notPresent name="perfil" property="dictamenAutomatico">
																				---
																			</logic:notPresent>																			
																		</td>
																	</logic:iterate>
																</tr>
																<tr bgcolor="#DB726B">
																	<td align="left" class="datos" width="350px">
																		<bean:message
																			key="autorizaciones.scorign.dictamen.buro.interviniente" />
																	</td>
																	<logic:iterate id="perfil" name="autorizacionesHomeForm" property="perfilesList">
																	<td>
																		<strong>
																			<logic:present name="perfil" property="dictamenBuroCredito">
																				<bean:write name="perfil" property="dictamenBuroCredito.descripcion" />
																			</logic:present>
																			<logic:notPresent name="perfil" property="dictamenBuroCredito">
																				---
																			</logic:notPresent>
																		</strong>
																	</td>
																	</logic:iterate>
																</tr>
																<tr bgcolor="#DB726B">
																	<td align="left" class="datos" width="350px">
																		<bean:message
																			key="autorizaciones.scorign.dictamen.final.interviniente" />
																	</td>
																	<logic:iterate id="perfil" name="autorizacionesHomeForm" property="perfilesList">
																		<td>
																			<logic:present name="perfil" property="dictamenFinal">
																				<strong>
																					<html:hidden name="perfil" property="idScoringPerfil"/>
																					<html:link href="javaScript:jsMostrarReglasElicitadas('${perfil.idScoringPerfil}')">
																						<bean:write name="perfil" property="dictamenFinal.descripcion" />
																					</html:link>																					
																				</strong>
																			</logic:present>
																		</td>	
																	</logic:iterate>
																</tr>
																<tr>
																	<td colspan="5" align="center" bgcolor="#8a8a8a">
																		<strong> 
																			<bean:message key="autorizaciones.scorign.operacion" /> 
																		</strong>
																	</td>
																</tr>
																<!--  <tr align="center" bgcolor="#ff5b5b">
																	<td align="left" class="datos" width="350px" bgcolor="#ff5b5b">
																		<bean:message
																			key="autorizaciones.scorign.dictamen.operacion" />
																	</td>
																	<td colspan="4">
																		<logic:present name="autorizacionesHomeForm"
																				property="scoringOperacion.dictamenAntesDeBuro">
																		<strong> 
																				<bean:write name="autorizacionesHomeForm"
																				property="scoringOperacion.dictamenAntesDeBuro.descripcion" />
																		</strong>
																		</logic:present>
																	</td>
																</tr>
																<tr align="center"   bgcolor="#ff5b5b">
																	<td align="left" bgcolor="#ff5b5b" class="datos" width="350px">
																		<strong> <bean:message
																				key="autorizaciones.scorign.dictamen.buro.operacion" />
																		</strong>
																	</td>
																	<td colspan="4">
																		<strong> 
																			<logic:present name="autorizacionesHomeForm" property="scoringOperacion.dictamenBuroCredito">
																				<bean:write name="autorizacionesHomeForm" property="scoringOperacion.dictamenBuroCredito.descripcion" />
																			</logic:present>
																			<logic:notPresent name="autorizacionesHomeForm" property="scoringOperacion.dictamenBuroCredito">
																				DUDOSO
																			</logic:notPresent>
																			
																		</strong>
																	</td>
																</tr> -->
																<tr align="center" bgcolor="#FF2222">
																	<td align="left" bgcolor="#FF2222" class="datos" width="350px">
																		<strong>Dictamen Final</strong>
																	</td>
																	<td colspan="4">
																		<logic:present name="autorizacionesHomeForm"
																			property="scoringOperacion.dictamenFinal">
																			<strong>
																				<bean:write name="autorizacionesHomeForm"
																					property="scoringOperacion.dictamenFinal.descripcion" />
																			</strong>
																		</logic:present>
																	</td>
																</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>
									</logic:equal>

									<logic:equal name="autorizacionesHomeForm"
										property="cveScoringNvo" value="1">
										<td align="center" width="100%">
											<table border="0" width="80%">
												<logic:equal name="autorizacionesHomeForm"
													property="scoringTit" value="true">
													<logic:equal name="autorizacionesHomeForm"
														property="revisaNivelFacultado" value="true">
														<script language="javascript">
															alert('La operacion tiene que ser revisada por Nivel Facultado ');
														</script>
													</logic:equal>
							<!-------------------------------------------DATOS DEL TITULAR ------------------------------------------->
													<tr>
														<td align="left" class="SubTit" width="100%" colspan="5">Titular</td>
													</tr>
													<tr>
														<td align="center" class="datos3"
															style="text-align:center" >INGRESOS MENSUALES NETOS</td>
														<td align="center" class="datos3"
															style="text-align:center;" >COMPROMISOS TOTALES BC</td>
														<td align="center" class="datos3"
															style="text-align:center;" >MENSUALIDAD</td>
														
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td align="center" class="datos3"
															style="text-align:center;" >CAPACIDAD DE PAGO</td>
														</logic:equal>	
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td align="center" class="datos3"
															style="text-align:center;" ></td>
														</logic:equal>	
														
														
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">		
														<td align="center" class="datos" 
															style="text-align:center;color:#212e66" >PRE-DICTAMEN INICIAL</td>
														</logic:equal>
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">		
														<td align="center" class="datos" 
															style="text-align:center;color:#212e66" ></td>
														</logic:equal>
														
															
													</tr>
													<tr>
														<td align="center" class="input-upper"
															style="text-align:center;"><bean:write
																name="autorizacionesHomeForm"
																property="titular.ingresosNetos" format="$ ###,##0.00" /></td>
														<td align="center" class="input-upper"
															style="text-align:center;"><bean:write
																name="autorizacionesHomeForm"
																property="titular.compromisosMensuales"
																format="$ ###,##0.00" /></td>
														<td align="center" class="input-upper"
															style="text-align:center;"><bean:write
																name="autorizacionesHomeForm"
																property="scoringOperacionNvo.mensualidad"
																format="$ ###,##0.00" /></td>
	
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<logic:lessThan name="autorizacionesHomeForm"
															property="titular.capacidadPago" value="0.0">
															<td align="center" class="input-upper"
																style="text-align:center;color:red;">0.0</td>
														</logic:lessThan>
														</logic:equal>
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<logic:lessThan name="autorizacionesHomeForm"
															property="titular.capacidadPago" value="0.0">
															<td align="center" class="input-upper"
																style="text-align:center;color:red;"> </td>
														</logic:lessThan>
														</logic:equal>
														
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<logic:greaterEqual name="autorizacionesHomeForm"
															property="titular.capacidadPago" value="0.0">
															<td align="center" class="input-upper"
																style="text-align:center;
																			<bean:write name="autorizacionesHomeForm" property="titular.attrColorCP"/>">
																<bean:write name="autorizacionesHomeForm"
																	property="titular.capacidadPago" />
															</td>
														</logic:greaterEqual>
														</logic:equal>
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<logic:greaterEqual name="autorizacionesHomeForm"
															property="titular.capacidadPago" value="0.0">
															<td align="center" class="input-upper"></td>
														</logic:greaterEqual>
														</logic:equal>



														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td align="center" class="datos" style="text-align:center;
														<bean:write name="autorizacionesHomeForm" property="titular.attrColorDicIni" />">
															<bean:write name="autorizacionesHomeForm"
																property="titular.dictamenInicial.descripcion" />
														</td>
														</logic:equal>
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td align="center" class="datos">
														 </td>
														</logic:equal>
														
													</tr>
													<tr>
														<td colspan="5">&nbsp;</td>
													</tr>
													<tr>
														<td align="center" class="datos"
															style="text-align:center;"><botonTag:boton
																action="Pagos Minimos" id="pagos"
																call="javaScript:jsCuentas('titular');"
																page="pgAutorizacionesScoring"
																key="btnAutorizacionesScoringCalcular" /></td>
														<td align="center" class="datos3"
															style="text-align:center;">MENS. SUGERIDA</td>
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">		
														<td align="center" class="datos3"
															style="text-align:center;">ARRAIGO DOMICILIO</td>
														</logic:equal>	
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">		
														<td align="center" class="datos3"
															style="text-align:center;"></td>
														</logic:equal>		
															
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td align="center" class="datos3"
															style="text-align:center;">ARRAIGO EMPLEO</td>
													    </logic:equal>
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td align="center" class="datos3"
															style="text-align:center;"></td>
													     </logic:equal>			
															
														<td align="center" class="datos3"style="text-align:center;">BC SCORE</td>
													</tr>
													<tr>
														<td align="center" class="input-upper"
															style="text-align:center;">&nbsp;</td>
														<logic:lessEqual name="autorizacionesHomeForm"
															property="titular.mensSugerida" value="0.0">
															<td align="center" class="input-upper"
																style="text-align:center;color:red;">0.0 
														</logic:lessEqual>
														<logic:greaterEqual name="autorizacionesHomeForm"
															property="titular.mensSugerida" value="0.0">
															<td align="center" class="input-upper"
																style="text-align:center;"><bean:write
																	name="autorizacionesHomeForm"
																	property="titular.mensSugerida" format="$ ###,##0.00" /></td>
														</logic:greaterEqual>

														
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td align="center" class="input-upper"
															style="text-align:center;"><bean:write
																name="autorizacionesHomeForm"
																property="titular.arraigoDomicilio" /></td>
														</logic:equal>
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td align="center" class="input-upper"></td>
														</logic:equal>
														
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td align="center" class="input-upper"
															style="text-align:center;"><bean:write
																name="autorizacionesHomeForm"
																property="titular.arraigoEmpleo" /></td>
														</logic:equal>	
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td align="center" class="input-upper"></td>
														</logic:equal>		
																
														<logic:empty name="autorizacionesHomeForm"
															property="titular.bcScore">
															<td align="center" class="input-upper"
																style="text-align:center;">NO DISPONIBLE</td>
														</logic:empty>
														<logic:notEmpty name="autorizacionesHomeForm"
															property="titular.bcScore">
															<td align="center" class="input-upper"
																style="text-align:center;"><bean:write
																	name="autorizacionesHomeForm"
																	property="titular.bcScore" /></td>
														</logic:notEmpty>
													</tr>
													<tr>
														<td colspan="4">&nbsp;</td>
														
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td align="center" class="datos" 
															style="text-align:center;color:#212e66">PRE-DICTAMEN FINAL</td>
														</logic:equal>	
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td align="center" class="datos" 
															style="text-align:center;color:#212e66"></td>
														</logic:equal>															
													</tr>

													<tr>
														<td colspan="4">&nbsp;</td>
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td align="center" class="datos" style='text-align:center;
														
														<bean:write name="autorizacionesHomeForm" property="titular.attrColor" />'>
															<bean:write name="autorizacionesHomeForm"
																property="titular.dictamen.descripcion" />
														</td>
														</logic:equal>	
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td align="center" class="datos"/>
														</td>
														</logic:equal>
														
													</tr>

													<tr>
														<td colspan="5">&nbsp;</td>
													</tr>
												</logic:equal>
											</table>
											
											<table border="0" width="80%">
										<!-------------------------------------------DATOS DEL AVAL ------------------------------------------->
												<logic:equal name="autorizacionesHomeForm"
													property="scoringMAval" value="true">
													<tr>
														<td align="left" class="SubTit" width="100%" colspan="5">Aval</td>
													</tr>
													<tr>
														<td align="center" class="datos3"
															style="text-align:center;" >INGRESOS MENSUALES NETOS</td>
														<td align="center" class="datos3"
															style="text-align:center;" >COMPROMISOS TOTALES BC</td>
														<td align="center" class="datos3"
															style="text-align:center;" ">MENSUALIDAD</td>
														
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td align="center" class="datos3"
															style="text-align:center;" >CAPACIDAD DE PAGO</td>
														</logic:equal>	
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td align="center" class="datos3"
															style="text-align:center;" ></td>
														</logic:equal>	
														
															
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td align="center" class="datos"
															style="text-align:center;color:#212e66" ">PRE-DICTAMEN INICIAL</td>
														</logic:equal>	
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td align="center" class="datos"
															style="text-align:center;color:#212e66" "></td>
														</logic:equal>	
													</tr>
													<tr>
														<td align="center" class="input-upper"
															style="text-align:center;"><bean:write
																name="autorizacionesHomeForm"
																property="mejorAval.ingresosNetos" format="$ ###,##0.00" /></td>
														<td align="center" class="input-upper"
															style="text-align:center;"><bean:write
																name="autorizacionesHomeForm"
																property="mejorAval.compromisosMensuales"
																format="$ ###,##0.00" /></td>
														<td align="center" class="input-upper"
															style="text-align:center;"><bean:write
																name="autorizacionesHomeForm"
																property="scoringOperacionNvo.mensualidad"
																format="$ ###,##0.00" /></td>

														
														
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">	
														<logic:lessThan name="autorizacionesHomeForm"
															property="mejorAval.capacidadPago" value="0.0">
															<td align="center" class="input-upper"
																style="text-align:center;color:red;">0.0</td>
														</logic:lessThan>
														</logic:equal>	
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">	
														<logic:lessThan name="autorizacionesHomeForm"
															property="mejorAval.capacidadPago" value="0.0">
															<td align="center" class="input-upper"
																style="text-align:center;color:red;"> </td>
														</logic:lessThan>
														</logic:equal>															
														
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">	
														<logic:greaterEqual name="autorizacionesHomeForm"
															property="mejorAval.capacidadPago" value="0.0">
															<td align="center" class="input-upper"
																style="text-align:center;
																				<bean:write name="autorizacionesHomeForm" property="mejorAval.attrColorCP"/>">
																<bean:write name="autorizacionesHomeForm"
																	property="mejorAval.capacidadPago" />
															</td>
														</logic:greaterEqual>
														</logic:equal>	
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">	
														<logic:greaterEqual name="autorizacionesHomeForm"
															property="mejorAval.capacidadPago" value="0.0">
															<td align="center" class="input-upper"></td>
														</logic:greaterEqual>
														</logic:equal>															
														
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td align="center" class="datos"
															style="text-align:center;	
																		<bean:write name="autorizacionesHomeForm" property="mejorAval.attrColorDicIni" />">
															<bean:write name="autorizacionesHomeForm"
																property="mejorAval.dictamenInicial.descripcion" />
														</td>
														</logic:equal>
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td align="center" class="datos">
														</td>
														</logic:equal>
														
														
													</tr>
													<tr>
														<td colspan="5">&nbsp;</td>
													</tr>
													<tr>
														<td align="center" class="datos"
															style="text-align:center;"><botonTag:boton
																action="Pagos Minimos" id="pagosAval"
																call="javaScript:jsCuentas('aval');"
																page="pgAutorizacionesScoring"
																key="btnAutorizacionesScoringCalcular" /></td>
														<td align="center" class="datos3"
															style="text-align:center;">MENS. SUGERIDA</td>
														
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td align="center" class="datos3"
															style="text-align:center;">ARRAIGO DOMICILIO</td>
														</logic:equal>
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td align="center" class="datos3"
															style="text-align:center;"></td>
														</logic:equal>
														
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td align="center" class="datos3"
															style="text-align:center;">ARRAIGO EMPLEO</td>
														</logic:equal>
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td align="center" class="datos3"
															style="text-align:center;"></td>
														</logic:equal>
														
														<td align="center" class="datos3"
															style="text-align:center;">BC SCORE</td>
													
													</tr>
													<tr>
														<td align="center" class="input-upper"
															style="text-align:center;">&nbsp;</td>
														<logic:lessEqual name="autorizacionesHomeForm"
															property="mejorAval.mensSugerida" value="0.0">
															<td align="center" class="input-upper"
																style="text-align:center;color:red;">0.0 
														</logic:lessEqual>
														<logic:greaterEqual name="autorizacionesHomeForm"
															property="mejorAval.mensSugerida" value="0.0">
															<td align="center" class="input-upper"
																style="text-align:center;"><bean:write
																	name="autorizacionesHomeForm"
																	property="mejorAval.mensSugerida" format="$ ###,##0.00" /></td>
														</logic:greaterEqual>

														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td align="center" class="input-upper"
															style="text-align:center;"><bean:write
																name="autorizacionesHomeForm"
																property="mejorAval.arraigoDomicilio" /></td>
														</logic:equal>	
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td align="center" class="input-upper"></td>
														</logic:equal>	
														
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">		
														<td align="center" class="input-upper"
															style="text-align:center;"><bean:write
																name="autorizacionesHomeForm"
																property="mejorAval.arraigoEmpleo" /></td>
														</logic:equal>	
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">		
														<td align="center" class="input-upper"></td>
														</logic:equal>	
														
														
														<logic:empty name="autorizacionesHomeForm"
															property="mejorAval.bcScore">
															<td align="center" class="input-upper"
																style="text-align:center;">NO DISPONIBLE</td>
														</logic:empty>
														<logic:notEmpty name="autorizacionesHomeForm"
															property="mejorAval.bcScore">
															<td align="center" class="input-upper"
																style="text-align:center;"><bean:write
																	name="autorizacionesHomeForm"
																	property="mejorAval.bcScore" /></td>
														</logic:notEmpty>
													</tr>
													<tr>
														<td colspan="4">&nbsp;</td>
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td align="center" class="datos" 
															style="text-align:center;color:#212e66">PRE-DICTAMEN FINAL</td>
														</logic:equal>	
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td align="center" class="datos" 
															style="text-align:center;color:#212e66"></td>
														</logic:equal>															
													</tr>
													<tr>
														<td>&nbsp;</td>
														<td>&nbsp;</td>
														<td>&nbsp;</td>
														<td>&nbsp;</td>
														
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td align="center" class="datos"
															style="text-align:center;	
																			<bean:write name="autorizacionesHomeForm" property="mejorAval.attrColor" />">
															<bean:write name="autorizacionesHomeForm"
																property="mejorAval.dictamen.descripcion" />
														</td>
														</logic:equal>
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td align="center" class="datos"/>
														</td>
														</logic:equal>
														
													</tr>

													<tr>
														<td class="datosDinamicos3" style="text-align:left;"
															colspan="5"><html:checkbox
																name="autorizacionesHomeForm" property="mancomunar"
																value='N' onclick="jsCalculaManc();" /> Mancomunar
															Ingresos con Obligado Solidario</td>
													</tr>
													<tr>
														<td colspan="5">&nbsp;</td>
													</tr>
									<!-------------------------------------------DATOS DICTAMEN FINAL----------------------------------------->													
													<logic:equal name="autorizacionesHomeForm"
														property="scoringOperacionNvo.ingresos" value="0.0">
														<tr>
															<td align="left" class="SubTit" width="100%" colspan="6">Dictamen Final</td>
														</tr>
														<tr>
															<td align="center" class="datos3"
																style="text-align:center;" >&nbsp;</td>
															<td align="center" class="datos3"
																style="text-align:center;" >&nbsp;</td>
															<td align="center" class="datos3"
																style="text-align:center;" >&nbsp;</td>
															<td align="center" class="datos3"
																style="text-align:center;" >&nbsp;</td>
															
															<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
															<td align="center" class="datos"
																style="text-align:center;color:#212e66" ">DICTAMEN DE LA OPERACION</td>
															</logic:equal>	
															<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
															<td align="center" class="datos"
																style="text-align:center;color:#212e66" "></td>
															</logic:equal>
																															
														</tr>
														<tr>
															<td width="200px">&nbsp;</td>
															<td width="200px">&nbsp;</td>
															<td width="120px">&nbsp;</td>
															<td width="130px">&nbsp;</td>
														
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
														<td width="150px" align="center" class="datos" style="text-align:center;   
														<bean:write name="autorizacionesHomeForm" property="attrColorOp" />">
														<bean:write name="autorizacionesHomeForm" property="scoringOperacionNvo.dictamen.descripcion"/>
													    </td>
														</logic:equal>
														<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
														<td width="150px" align="center"/>
													    </td>
														</logic:equal>
														
														</tr>
													</logic:equal>
									<!-------------------------------------------DATOS INGRESOS MANCOMUNADOS---------------------------------->
													<logic:greaterThan name="autorizacionesHomeForm"
														property="scoringOperacionNvo.ingresos" value="0.0">
														<tr>
															<td align="left" class="SubTit" width="100%" colspan="6">Ingresos Mancomunados</td>
														</tr>
														<tr>
															<td align="center" class="datos"
																style="text-align:center;" >INGRESOS MANCOMUNADOS NETOS</td>
															<td align="center" class="datos"
																style="text-align:center;" >COMPROMISOS TOTALES BC</td>
															<td align="center" class="datos"
																style="text-align:center;" >MENSUALIDAD</td>
															
															<td align="center" class="datos"
																style="text-align:center;" >CAPACIDAD DE PAGO</td>
															
																
															<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
															<td align="center"  class="datos"
																style="text-align:center;color:#212e66" >DICTAMEN DE LA OPERACION</td>
															 </logic:equal>
															 <logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
															<td align="center"  class="datos"
																style="text-align:center;color:#212e66" ></td>
															 </logic:equal>
															 
														</tr>
														<tr>
															<td align="center" class="input-upper"
																style="text-align:center;"><bean:write
																	name="autorizacionesHomeForm"
																	property="scoringOperacionNvo.ingresos"
																	format="$ ###,##0.00" /></td>
															<td align="center" class="input-upper"
																style="text-align:center;"><bean:write
																	name="autorizacionesHomeForm"
																	property="scoringOperacionNvo.compromisosBuro"
																	format="$ ###,##0.00" /></td>
															<td align="center" class="input-upper"
																style="text-align:center;"><bean:write
																	name="autorizacionesHomeForm"
																	property="scoringOperacionNvo.mensualidad"
																	format="$ ###,##0.00" /></td>

															
															<logic:lessThan name="autorizacionesHomeForm"
																property="scoringOperacionNvo.capacidadPago" value="0.0">
																<td align="center" class="input-upper"
																	style="text-align:center;color:red;">0.0</td>
															</logic:lessThan>
															
																														
															
															<logic:greaterEqual name="autorizacionesHomeForm"
																property="scoringOperacionNvo.capacidadPago" value="0.0">
																<td align="center" class="input-upper"
																	style="text-align:center;
																<bean:write name="autorizacionesHomeForm" property="attrColorCP" />">
																	<bean:write name="autorizacionesHomeForm"
																		property="scoringOperacionNvo.capacidadPago" />
																</td>
															</logic:greaterEqual>
															
														
															
															<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="INACTIVO">
															<td align="center" class="datos"
																style="text-align:center;
														<bean:write name="autorizacionesHomeForm" property="attrColorOp" />">
																<bean:write name="autorizacionesHomeForm"
																	property="scoringOperacionNvo.dictamen.descripcion" />
															</td>
															</logic:equal>
															<logic:equal name="autorizacionesHomeForm" property="encenderTripartitoVista"	value="ACTIVO">
															<td align="center" class="datos"/>
															</td>
															</logic:equal>
															
															
														</tr>
													</logic:greaterThan>
												</logic:equal>
											</table>
										</td>
									</logic:equal>
								</tr>
								

								
								
							</table>
						</td>
					</tr>
				</table>
			</div>
		</td>
	</tr>
</table>

<html:text property="cveScoringNvo"></html:text>
<html:hidden property = "idScoringIndividual" />


