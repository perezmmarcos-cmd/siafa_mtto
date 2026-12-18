<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<%
   response.setHeader("Cache-Control", "no-cache");
   response.setHeader("Cache-Control", "no-store");
   response.setHeader("Pragma", "no-cache");
   response.setDateHeader("Expires", 0);
   int i = 1;
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>
	function jsVerificarF5(){
		var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}
	
	function jsClean(){
        document.getElementById("cboActCobra").value = "";
        document.getElementById("cboResCobra").value = "";
        document.getElementById("cboSegCobra").value = "";
        document.getElementById("txtComent").value = "";
        document.getElementById("fechaPromesa").value = "";
        document.getElementById("montoPromesa").value = "";
   }
   
   function jsSubmit(op){
	   
	   if (!jsRequeridosTodos("cboActCobra,cboResCobra,cboSegCobra,txtComent", document.frmAccCobra)) {
			alert('Acción, Respuesta,  Seguimiento y Comentario son requeridos hacer el registro');
			return;
		} 
         
         
          frmAccCobra.op.value = op;
          mostrarMascara();
          frmAccCobra.submit();
   }
   
   
  function jsMoratorios(){
	  window.open( "<%=request.getContextPath()%>/Moratorios.do?op=&idProsOper="+document.getElementById("idProsOper").value+"&idOper="+document.getElementById("idOper").value, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
  }
   
   
   
  function jsPopup(op){
	              var surl = "<%=request.getContextPath()%>";
                  if(op == "det")
                                  surl += "/consultas/ConsultaD.do";
                  if(op == "amor")
                                  surl += "/Amortizacion.do";
                  if(op == "obs")
                                  surl += "/consultas/ConsultaObserv.do";
                  if(op == "sol")
                                  surl += "/SolicitudOpera.do";
                  if(op == "sim")
                                  surl += "/Moratorios.do";
                  if(op == "ref")
                                  surl += "/RefCobranza.do";
                  window.open(surl+"?idProsOper="+<nested:write name="frmAccCobra" property="idProsOper"/>,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=1300,height=700"); //width=1000,height=677
   }
   
   function jsBack(){
          document.location.href = '<%=request.getContextPath()%>/SegCobra.do';
   }
        
      
  function jsSolicitud(){
	   
        cobranza.getTipoPersona(<nested:write name="frmAccCobra" property="idProsOper"/>,function(result){
             if(result == 4){
				window.open("<%=request.getContextPath()%>/SolOperaFisicaPDF.do?op=init&idProsOper="+<nested:write name="frmAccCobra" property="idProsOper"/>,"",
			  	"menubar=NO,resizable=YES,toolbar=YES,location=NO");
			  }else if(result == 9){
				window.open("<%=request.getContextPath()%>/SolOperaMoralPDF.do?op=init&idProsOper="+<nested:write name="frmAccCobra" property="idProsOper"/>,"",
				"menubar=NO,resizable=YES,toolbar=YES,location=NO");
			  }
                     
       });
                     
   }
  
   
   function jsPromesa(idOper) {
	   if (!jsRequeridosTodos("txtComent,fechaPromesa,montoPromesa", document.frmAccCobra)) {
			alert('Comentario, Fecha Promesa y Monto Promesa son requeridos hacer el registro');
			return;
		} 
	   
	   
	       	document.getElementById("idOper").value=idOper;
			document.getElementById("op").value="guardarPromesa";
			mostrarMascara();
			document.forms[0].submit();
   }
   
   function jsVisualizarPromesa() {
	   
	   var elemPromesa = document.getElementById('hidePromesa');
	   
	   if(document.getElementById("cboResCobra").value == 7) {
		   elemPromesa.style.display="block";
	   } else {
		   elemPromesa.style.display="none";
	   }
   }
   
   
   function jsReestructura(){
	   cobranza.getTipoReestructura(<nested:write name="frmAccCobra" property="idProsOper"/>,function(result){
	   if(result != 'VALIDACION_CORRECTA'){
	   				alert("No se reestructura debido a: "+result);
	   }else if(result == 'VALIDACION_CORRECTA'){
	   		   			  var surl = "<%=request.getContextPath()%>";
		                
		                                  surl += "/ReestructuraCobranzaAction.do";
		                  window.open(surl+"?idProsOper="+<nested:write 
		                  name="frmAccCobra" property="idProsOper"/>,"",
		                  "menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=1300,height=700"); 
	   }
		                  
		});
   }
   
   
      
</script>
<title><bean:message key="titulo.cobranza" /></title>
</head>
<body onload="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
		<html:form method="POST" action="AccCobra">
			<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
            	<tr>
                	<td class="TitPrinc" align="center"><bean:message key="titulo.segCobranza" /></td>
                </tr>
				<tr>
					<td>
						<table width="90%" border="0" cellpadding="0" cellspacing="0">
							<logic:messagesPresent>
								<html:messages id="error">
									<tr>
										<td class="Estilo3"><bean:write name="error" /></td>
									</tr>
								</html:messages>
							</logic:messagesPresent>
							<html:messages id="msg" message="true">
								<tr class="Estilo3">
									<td><bean:write name="msg" /></td>
								</tr>
							</html:messages>
						</table>
					</td>
				</tr>
				<tr>
                        <td align="center">
                                  <table align="center">
                                                 
                                                 
                                                 

		<tr>
                                                                 <td class="datos"><bean:message key="contratoLabel" /></td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="numeroContrato" /></td>
                                                                 <td class="datosDinamicos3" colspan="3"><nested:write name="frmAccCobra" property="cliente"/></td>
                                                                 <td class="datos"><bean:message key="telefonos.titulo" /></td>                                                                           
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="telefonos"/></td>
                                                                 <td class="datos"><bean:message key="prescriptorLabel" /></td>
                                                                 <td class="datosDinamicos3" colspan="2"><nested:write name="frmAccCobra" property="prescriptor"/></td>
                                                                 <td class="datos"><bean:message key="fechaFirmaLabel" /></td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="fechaFirma"/> </td>
                                                 </tr>
                                                 <tr>
                                                                 <td class="datos"><bean:message key="menuCriteriosConsulta.proveedor" /></td>
                                                                 <td class="datosDinamicos3" colspan="2"><nested:write name="frmAccCobra" property="proveedor"/></td>
                                                                 <td class="datos"><bean:message key="vehiculo.title" /></td>
                                                                 <td class="datosDinamicos3" colspan="3"><nested:write name="frmAccCobra" property="vehiculo"/></td>
                                                                 <td class="datosDinamicos3" colspan="3"><nested:write name="frmAccCobra" property="domiciliado"/></td>
                                                                 <td class="datos"><bean:message key="cargaCobros.referencia" /></td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="referenciaUnica"/></td>
                                                                                                                   
                                                 </tr>
                                                 <tr>
                                                                 <td class="datos"><bean:message key="ConsultaD.totFinan" /></td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="totalFinanciar"/></td>
                                                                 <td class="datos"><bean:message key="ConsultaD.insoluto" /></td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="insoluto"/></td>
                                                                 <td class="datos"><bean:message key="ConsultaD.plazo" /></td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="plazo"/></td>
                                                                 <td class="datos"><bean:message key="ConsultaD.terminoc" /></td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="fechaTerminoContrato"/></td>
                                                                 <td class="datos">Numero de Impagados</td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="numeroImpagados"/></td>
                                                                 <td class="datos"><bean:message key="cargaCobros.impagados" /></td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="saldosImpagados"/></td>
                                                                 </tr>
                                                 <tr>
                                                                 <td class="datos">fecha impagado</td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="fechaImpagado"/></td>
                                                                 <td class="datos"><bean:message key="operacion.ultimoPago" /></td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="fechaUltimoPago"/></td>
                                                                 <td class="datos">pago</td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="pago"/></td>
                                                                 
                                                                 <td class="datos"><bean:message key="ConsultaD.campana" /></td>
																 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="campania"/></td>
																	
																 <td class="datos"><bean:message key="ReversoCobros.reverso" /></td>
																 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="reverso"/></td>
                                                                 
                                                                 

                                                </tr>
                                                <tr>
                                                                 <td class="datos">Propietario</td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="propietarioDato"/></td>
                                                                 <td class="datos">Comi.Interes Impago</td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="comisionInteresDeuda"/></td>
                                                                 <td class="datos">Comi.Iva Impago</td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="comisionIvaDeuda"/></td>
                                                                 <td class="datos">Impago Total</td>
                                                                 <td class="datosDinamicos3"><nested:write name="frmAccCobra" property="deudaUnificadaCovidNormal"/></td>
                                                </tr>
                                                
                                  </table>
                        </td>
                                  </tr>
                                  <tr>
                        <td>
                                  <table>
                                        <tr>
                                    				<td>
                                                                   <html:button property="btnDet" style="width:150px" styleClass="boton" onclick="jsPopup('det')">
                                                                   		<bean:message key="criterios.detalle" />
                                                                   </html:button>
                                                    </td>
                                                    <td>
                                                                   <html:button property="btnAmor" style="width:120px" styleClass="boton" onclick="jsPopup('amor')">
                                                                   		<bean:message key="amortizacion.amortizacion" />
                                                                   </html:button>
                                                    </td>
                                                    <td>
                                                                   <html:button property="btnObs"  style="width:145px" styleClass="boton" onclick="jsPopup('obs')">
                                                                   		<bean:message key="observ.title" />
                                                                   </html:button>
                                                    </td>
                                                    <td>
                                                                   <html:button property="btnSol"  styleClass="boton" onclick="jsSolicitud()">
                                                                   		<bean:message key="boton.solicitud" />
                                                                   </html:button>
                                                    </td>
                                                    <td>
                                                                   <logic:equal name="frmAccCobra"  property="tipoCartera" value="true">
	                                                                   <html:button property="btnSim" value="Moratorios" style="width:120px" styleClass="boton" onclick="jsMoratorios()">
	                                                                   		
	                                                                   </html:button>
                                                                   </logic:equal>
                                                    </td>
                                                    <td>
                                                                    <logic:equal name="frmAccCobra"  property="tipoCartera" value="true">
                                                                       <html:button property="btnSim"  style="width:180px" styleClass="boton" onclick="jsPopup('ref')">
																	   		<bean:message key="cobranza.referencias" />
	                                                                   </html:button>
                                                                   </logic:equal>
                                                                   
                                                    </td>
                                                    <td>
                                                                    <html:button property="btnBack"  styleClass="boton" onclick="jsBack()">
                                                                   		<bean:message key="boton.back" />
                                                                   </html:button>
                                                    </td>
                                                    <td>
                                                    				<logic:equal name="frmAccCobra"  property="banderaActivo" value="ACTIVO">
                                                                    <html:button property="btnBack"  style="width:120px" styleClass="boton" onclick="jsReestructura()">
                                                                   		Reestructura
                                                                   </html:button>
                                                                    </logic:equal>
                                                    </td>
                                                    
                                                    
                                            </tr>
                                  </table>
                        </td>
                                  </tr>
                                  <!-- si el tipo de cartera es activa se podra ingresar  gestiones  -->
                                  <logic:equal name="frmAccCobra"  property="tipoCartera" value="true">
                                  <tr>
                                   <td>
								<table> 
									<tr>
				                       <td class="datos"><bean:message key="segCobra.accion" />
				                           <html:select property="cboActCobra" styleId="cboActCobra" >
				                                <logic:present  name="frmAccCobra" property="lstActCobra">
				                                    <html:option key="msg.seleccione" value=""></html:option>
				                                	<html:optionsCollection property="lstActCobra" label="nombre" value="valor"/>
				                            	</logic:present>
				                        	</html:select>
										</td>
										<td class="datos"><bean:message key="segCobra.resp" /></td>
				                       <td>
	                                       <html:select property="cboResCobra" styleId="cboResCobra" onchange="jsVisualizarPromesa()" >
	                                           <logic:present  name="frmAccCobra" property="lstResCobra">
	                                           		<html:optionsCollection property="lstResCobra" label="nombre" value="valor"/>
	                                           </logic:present>
	                                       </html:select>
				                       </td>
				                       <td class="datos"><bean:message key="segCobra.seg" /></td>
				                       <td>
				                            <html:select property="cboSegCobra" styleId="cboSegCobra" >
                                       			<logic:present  name="frmAccCobra" property="lstSegCobra">
                 	                            	<html:optionsCollection property="lstSegCobra" label="nombre" value="valor"/>
                                            	</logic:present>
                                        	</html:select>
				                        </td>
				                    </tr>
								<tr>
									<td class="datos">
		                            	<bean:message key="segCobra.coment" />
										<html:textarea property="txtComent" styleId="txtComent" rows="5" styleClass="datosTxtEntrada" cols="80" onkeypress="keyPressStr2(1);"  />
									</td>
					   			</tr>
						   </table>
						</td>
		                    </tr>
                            <tr>
                            <td>
                             <div id="hidePromesa" style="display:none;">
				                              <table>
				                              <tr>
				                              <td class="datos">Fecha de Promesa
				                                     <html:text property="fechaPromesa" styleId="fechaPromesa" size="13" readonly="true"
				                                      styleClass="datosTxtEntrada"/>&nbsp;
				                                     <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>              
				                                       <script type="text/javascript">
				                                         Calendar.setup({
				                                         inputField : "fechaPromesa",
				                                         ifFormat   : "%d/%m/%Y",
				                                         button     : "imgCalendario2"});
				                                       </script>
				                              </td>
				                              <td class="datos">Monto de Promesa
												   <html:text property="montoPromesa" styleId="montoPromesa" size="13" styleClass="datosTxtEntrada"/>
				                              </td>
				                              <td>
				                                   <html:button property="btnSol" value="Promesa" styleClass="boton" onclick="jsPromesa('${oper.opera.operDB.idOper}')"/>
				                              </td>
				                              </tr>
											  </table>	
   											  </div>
   								</td>		
   								
                            </tr>      
                                  
                                  <tr>
                                      <td>
                                          <table>
                                                  <tr>
                                                      <td>
                                                            <html:button property="btnAdd" styleClass="boton" onclick="jsSubmit('addAction')">
                                                            		<bean:message key="boton.guardar" />
                                                            </html:button>
                                                      </td>
                                                      <td>
                                                            <html:button property="btnPend" styleClass="boton" onclick="jsClean()">
                                                            		<bean:message key="boton.limpiar" />
                                                            </html:button>
                                                      </td>
                                                  </tr>
                                          </table>
                                      </td>
                                  </tr>
                                  </logic:equal>
				<tr>
					<td>
						<table>
							<tr>
								<logic:equal name="frmAccCobra" property="condonacionUsuario" value="usuarioGerencial">
									<td class="datos">Monto de Condonación</td>
									<td>
										<html:text property="montoCondonacion" styleId="montoCondonacion" size="13" styleClass="datosTxtEntrada" />
									</td>
									<td class="datos">Recibo de Condonación</td>
									<td>
										<html:text property="reciboCondonacion" styleId="reciboCondonacion" size="13" styleClass="datosTxtEntrada" />
									</td>
								</logic:equal>
							</tr>
						</table>
					</td>
				</tr>
				<tr><td height="10px"></td></tr>
				<tr>
					<td align="center">
						<fieldset style="width: 85%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
							<legend>
								Welcome
							</legend>
							<table>
								<tr><td height="5px"></td></tr>
								<tr>
									<td>
										<display:table uid="grdAciones"
										name="frmAccCobra.lstGestAutoWelcome" id="welcomeee" 
										class="EstiloFM"
										partialList="true" size="${frmAccCobra.paginadorAcciones.maxRows}" 
						  				pagesize="${frmAccCobra.paginadorAcciones.pageSize}" 
										requestURI="/AccCobra.do">
										<display:column title="Usuario" headerClass="hd11" style="Width:100px; text-align: center;">
											<bean:write name="welcomeee" property="usuario" />
										</display:column>
										<display:column title="Fecha Gestión" headerClass="hd11" style="Width:120px; text-align: center;">
											<bean:write name="welcomeee" property="fechaGestion" format="dd/MM/yyyy HH:mm" />
										</display:column>
										<display:column title="Acción" headerClass="hd11" style="Width:220px; text-align: left;">
											<bean:write name="welcomeee" property="accion" />
										</display:column> 
										<display:column title="Respuesta" headerClass="hd11" style="Width:150px; text-align: center;">
											<bean:write name="welcomeee" property="respuesta" />
										</display:column>
										<display:column title="Seguimiento" headerClass="hd11" style="Width:150px; text-align: center;">
											<bean:write name="welcomeee" property="seguimiento" />
										</display:column>
										<display:column title="Comentario" headerClass="hd11" style="Width:400px; text-align: left;">
											<bean:write name="welcomeee" property="observacion" />
										</display:column>
									</display:table>
									</td>
								</tr>
							</table>
						</fieldset>
					</td>
				</tr>


				<tr><td height="10px"></td></tr>
				<tr>
					<td align="center">
						<fieldset style="width: 85%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
							<legend>
								Promesas
							</legend>
							<table>
								<tr><td height="5px"></td></tr>
								<tr>
									<td>
										<display:table uid="grdPromesas" 
											name="frmAccCobra.listaPromesas" id="iterador" 
											pagesize="5" 
											class="EstiloFM" requestURI="/AccCobra.do">
											
											<display:column title="Cobrador" headerClass="hd11" style="Width:100px; text-align: center;">
												${iterador.cobrador}								
											</display:column>
											<display:column title="Fecha Gestion Promesa" headerClass="hd11" style="Width:120px; text-align: center;">
												<nested:write name="iterador" property="fechaCaptura" format="dd/MM/yyyy HH:mm" />
											</display:column>
											
											<display:column title="Monto Cobro" headerClass="hd11" style="Width:80px; text-align: center;">
												<nested:write name="iterador" property="montoPromesa" format="$###,##0.00" />
											</display:column>
											<display:column title="Fecha Promesa" headerClass="hd11" style="Width:120px; text-align: center;">
												<nested:write name="iterador" property="fechaIngresoPromesa" format="dd/MM/yyyy HH:mm" />
											</display:column>
											<display:column title="Seguimiento" headerClass="hd11" style="Width:150px; text-align: center;">
												${iterador.seguimiento}
											</display:column>
											<display:column title="Comentario" headerClass="hd11" style="Width:400px; text-align: center;">
												${iterador.comentario}								
											</display:column>
										</display:table>
									</td>
								</tr>
							</table>
						</fieldset>
					</td>
				</tr>
				<tr><td height="10px"></td></tr>
				<tr>
					<td align="center">
						<fieldset style="width: 85%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
						<legend>
							Acciones
						</legend>
							<table>
								<tr><td height="5px"></td></tr>
								<tr>
									<td>
										<display:table uid="grdAciones"
										name="frmAccCobra.lstGestAuto" id="gestion" 
										class="EstiloFM"
										partialList="true" size="${frmAccCobra.paginadorAcciones.maxRows}" 
						  				pagesize="${frmAccCobra.paginadorAcciones.pageSize}" 
										requestURI="/AccCobra.do">
										<display:column title="Usuario" headerClass="hd11" style="Width:100px; text-align: center;">
											<bean:write name="gestion" property="usuario" />
										</display:column>
										<display:column title="Fecha Gestión" headerClass="hd11" style="Width:120px; text-align: center;">
											<bean:write name="gestion" property="fechaGestion" format="dd/MM/yyyy HH:mm" />
										</display:column>
										<display:column title="Acción" headerClass="hd11" style="Width:220px; text-align: left;">
											<bean:write name="gestion" property="accion" />
										</display:column> 
										<display:column title="Respuesta" headerClass="hd11" style="Width:150px; text-align: center;">
											<bean:write name="gestion" property="respuesta" />
										</display:column>
										<display:column title="Seguimiento" headerClass="hd11" style="Width:150px; text-align: center;">
											<bean:write name="gestion" property="seguimiento" />
										</display:column>
										<display:column title="Comentario" headerClass="hd11" style="Width:400px; text-align: left;">
											<bean:write name="gestion" property="observacion" />
										</display:column>
									</display:table>
									</td>
								</tr>
							</table>
						</fieldset>
					</td>
				</tr>
			</table>
                  <html:hidden property="op" styleId="op"/>
                  <html:hidden property="idRdc" styleId="idRdc"/>
                  <html:hidden property="tipoCartera" styleId="tipoCartera"/>
                  <html:hidden property="idOper" styleId="idOper"/>
                  <html:hidden property="idProsOper" styleId="idProsOper"/>
                  <html:hidden property="condonacionUsuario" styleId="condonacionUsuario"/>
                  <html:hidden property="idLlamada"  styleId="idLlamada"/>
   </html:form>
</div>   
</body>
<botonTag:mask/>
</html>
