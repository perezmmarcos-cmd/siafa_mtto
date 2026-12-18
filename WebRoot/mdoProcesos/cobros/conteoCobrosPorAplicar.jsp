<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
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
<title>:: FINANMADRID :: Pago Comisión</title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
		<script>
			function jsSubmit(op) {
			  	frmConteoCobrosPorAplicar.op.value = op;
			  	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
				frmConteoCobrosPorAplicar.submit();
			}
			
		   function jsAccion(thisfileName, op){		   		
		   		frmConteoCobrosPorAplicar.filename.value = thisfileName;
		   		frmConteoCobrosPorAplicar.op.value = op;
		   		frmConteoCobrosPorAplicar.submit();
		   		 
		   }
	
		function jsRemover(idCobro){
			  	frmConteoCobrosPorAplicar.op.value = 'removerArchivo';
			  	frmConteoCobrosPorAplicar.idCobro.value = idCobro;
			  	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
				frmConteoCobrosPorAplicar.submit();
		}	
		   
		</script>	
	</head>
	<body>
		<html:form method="POST"
			action="/mdoProcesos/cobros/ConteoCobrosPorAplicar">
			<table width="100%" border="0" cellspacing="0" cellpadding="0"
				align="center">
				
				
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
					<td class="TitPrinc" align="center" width="100%">
						Conteo de Cobros
					</td>
				</tr>
				<tr>
					<td height="15px" />
				</tr>
				<tr>
					<td class="SubTit" align="left">
						<bean:message key="accion.consultar.conteo_cobros_por_aplicar" />
					</td>
				</tr>
				<tr>
					<td height="10px" />
				</tr>
				<tr>
					<td align="left">
						<table align="left" width="300px" cellspacing="10">
							<tr>
								<td width="40px" />
								<td align="left" class="datos3">
									Cobros:
								</td>
								<td align="left">
									<bean:write name="frmConteoCobrosPorAplicar"
										property="cobrosPendientes" />
								</td>
								<td align="right">
									<html:link href="javaScript:jsSubmit('Cobros por Aplicar')"
										styleClass="boton">Actualizar</html:link>
								</td>
							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<td height="10px" />
				</tr>
				<tr>
					<td class="SubTit" align="left">
						<bean:message key="accion.consultar.conteo_cobros_aplicados" />
					</td>
				</tr>
				<tr>
					<td height="10px" />
				</tr>
				<tr>
					<td align="left">
						<table align="left" width="100%" cellspacing="10">
							<tr>
								<td width="40px" />
								<td>
									<table width="100%" align="left">
										<tr>

											<td width="180px">
												
												 <td width="10%" class="datos">Fecha de Aplicación:</td>
								  				<td width="20%">
													<html:text name="frmConteoCobrosPorAplicar" property="fechaCobrosAplicados" styleId="fechaCobrosAplicados" readonly="true" styleClass="datosTxtEntrada" size="15"/>
												<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario0" border="0"/>             
													<script type="text/javascript">
													  Calendar.setup({
													  inputField     :    "fechaCobrosAplicados",
													  ifFormat       :    "%d/%m/%Y",
													  button         :    "imgCalendario0"});
													</script>
												</td>
												
												
												 
											</td>
											<td width="100px"> 
												<html:link href="javaScript:jsSubmit('Cobros Aplicados')" styleClass="boton">Actualizar</html:link>
											</td>
											<td align="right">
												<html:link href="javaScript:jsSubmit('Cobros Acumulados')" styleClass="boton">Cobros Acumulados</html:link>
											</td>
										</tr>
									</table>
								</td>
							</tr>
							<tr>
								<td width="40px" />
								<td align="left">
									<display:table id="listaCobros" name="frmConteoCobrosPorAplicar.cobrosAplicadosList" class="EstiloFM" style="datosConFondo"
										requestURI="/mdoProcesos/cobros/ConteoCobrosPorAplicar.do">
										
										<display:column title="Fecha" headerClass="hd1" style="text-align: center;">
											<bean:write name="listaCobros" property="fechaAuditoria" formatKey="formato.fecha_tiempo" />
										</display:column>
										
										<display:column title="Nombre Archivo" headerClass="hd1" style="text-align: left;">
											<bean:write name="listaCobros" property="archivo" />
											<logic:equal name="listaCobros" property="idBanco" value="69">
												<logic:equal name="listaCobros" property="idTipoCobro" value="2">												
										    		<html:link href="javaScript:jsAccion('${listaCobros.archivo}','Exportar carga cobros');">Ver</html:link>
										   	</logic:equal>
									    	</logic:equal>
									    	<logic:equal name="listaCobros" property="idBanco" value="76">
												<logic:equal name="listaCobros" property="idTipoCobro" value="2">												
										    		<html:link href="javaScript:jsAccion('${listaCobros.archivo}','Exportar carga cobros CE');">Ver</html:link>
										    	</logic:equal>
									    	</logic:equal>
									    	<logic:equal name="listaCobros" property="idBanco" value="78">
												<logic:equal name="listaCobros" property="idTipoCobro" value="1">												
										    		<html:link href="javaScript:jsAccion('${listaCobros.archivo}','Exportar carga cobros STP');">Ver</html:link>
										    	</logic:equal>
									    	</logic:equal>
											<logic:equal name="listaCobros" property="idBanco" value="75">
												<logic:equal name="listaCobros" property="idTipoCobro" value="1">												
										    		<html:link href="javaScript:jsAccion('${listaCobros.archivo}','Exportar carga cobros BANCOPPEL');">Ver</html:link>
										    	</logic:equal>
									    	</logic:equal>
											<logic:equal name="listaCobros" property="idBanco" value="85">
												<logic:equal name="listaCobros" property="idTipoCobro" value="1">												
										    		<html:link href="javaScript:jsAccion('${listaCobros.archivo}','Exportar carga cobros FINSUS');">Ver</html:link>
										    	</logic:equal>
									    	</logic:equal>								    	
										</display:column>
										
										<display:column title="Cobros Cargados" headerClass="hd1" style="text-align: center;">
											<bean:write name="listaCobros" property="cobrosCargados" />
										</display:column>											
										
										<display:column title="Cobros Aplicados" headerClass="hd1" style="text-align: center;">
											<bean:write name="listaCobros" property="cobrosAplicados" />
										</display:column>	
										
										<display:column title="Importe Cargado" headerClass="hd1" style="text-align: right;">
											<bean:write name="listaCobros" property="saldoCargado" format="###,##0.00"/>
										</display:column>
										
										<display:column title="Importe Aplicado" headerClass="hd1" style="text-align: right;">
											<bean:write name="listaCobros" property="saldoAplicado" format="###,##0.00"/>
										</display:column>
										
										<display:column title="Importe Contabilidad" headerClass="hd1" style="text-align: right;">
											<bean:write name="listaCobros" property="saldoAplicadoEnConta" format="###,##0.00" />
										</display:column>																					                   								
									</display:table>
								</td>
							</tr>
						</table>
					</td>
				</tr>
				
				<tr>
					<td class="SubTit" align="left">
						Remover Archivos 
					</td>
				</tr>
				<tr align="center">
								<td align="center" />
									<display:table 
										id="listaArchivos" 
										name="frmConteoCobrosPorAplicar.listaArchivosCobros" 
										class="EstiloFM" 
										style="datosConFondo"
										requestURI="/mdoProcesos/cobros/ConteoCobrosPorAplicar.do"
										pagesize="5" 
										>
										
										<display:column title="Id Cobro" headerClass="hd1" style="text-align: center;">
											<bean:write name="listaArchivos" property="idCobro" />
										</display:column>
										
										<display:column title="Archivo" headerClass="hd1" style="text-align: center;">
											<bean:write name="listaArchivos" property="archivo" />
										</display:column>											
										
										<display:column title="Fecha Cobro" headerClass="hd1" style="text-align: center;">
											<bean:write name="listaArchivos" property="fechaCobro" formatKey="formato.fecha_tiempo"/>
										</display:column>	
										
										<display:column title="Fecha Carga" headerClass="hd1" style="text-align: center;">
											<bean:write name="listaArchivos" property="fechaCarga" formatKey="formato.fecha_tiempo"/>
										</display:column>
									
										<display:column title="Remover" headerClass="hd1" style="text-align: center;">
													<html:link href="javaScript:jsRemover('${listaArchivos.idCobro}');">---</html:link>
										</display:column>
								
																													                   								
									</display:table>
				</tr>
				
				
				
				
				
				
				
			</table>
			<html:hidden name="frmConteoCobrosPorAplicar" property="op" />
			<html:hidden name="frmConteoCobrosPorAplicar" property="filename" />
			<html:hidden name="frmConteoCobrosPorAplicar" property="cobrosPendientes" />
			<html:hidden name="frmConteoCobrosPorAplicar" property="idCobro" />
			
		</html:form>
	</body>
</html>
