<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html>
	<head>
		<title>
			<bean:message key="general.titulo"/>
		</title>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
		<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/media/css/EstiloFM.css"/>		
		<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" />
		<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
		<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />
		<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" media="all" />
		
		<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js" ></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js" ></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js" ></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js" ></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/tools.js" ></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js" ></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js" ></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js" ></script>
		
		<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/calculos.js" ></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
		<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cotiza.js'></script>
		
		
		
		<script>
			var windCarga;
		
			function jsCloseCarga(){
				windCarga.hide();	
			}
			
			function generateCarga(url){
		    	return new Ext.Window({
		                applyTo     : 'divCarga',
		                layout      : 'fit',
		                width       : 805,
		                height      : 475,
		                y			: 10,
		                closable	: true,
		                closeAction: 'hide',
		                plain       : true,
		                modal		: true,
		                draggable	: false,
		                expandOnShow  : true,
		                html: '<iFrame src="'+url+'" name="frmCarga" id="frmCarga"   style="width: 800px; height: 470px;" frameborder="0"></iFrame>'
		            });
		    }
			
			function linkCarga(uri){
				
				if(!windCarga){
					windCarga=generateCarga(uri);
				}
				else if(windCarga){
					var iframe = Ext.get('windCarga');				  		 	
			            iframe.dom.src =uri;
				}
			}
			
			function jsCarga(){
				var uri='<%=request.getContextPath()%>/asientosContablesCierre.do?op=cargaContable';
				linkCarga(uri);
				windCarga.show();
			}
		
		
			function jsSubmit(op) {
			  frmProcesoCierre.op.value = op;
			  mostrarMascara(); //fnMensajeProcesandoNew('<=request.getContextPath()>');
			  frmProcesoCierre.submit();
			}
			
			function jsEjecutar(id,op,proceso,fecha) {
			  frmProcesoCierre.idProceso.value = id;
			  var idproc = id;
			  if (confirm("¿ESTÁS SEGURO/A DE EJECUTAR EL PROCESO: "+proceso+"?")) {
			  	jsSubmit(op)
			  	return;
			  }
			  alert('PROCESO '+proceso+' CANCELADO');
			}
			
			function jsEjecutarCierre(op) {
				if (confirm("¿ESTÁS SEGURO/A DE CERRAR EL PERIODO CONTABLE ?")) {
//					calculos.validarCalculoCATCierre(function(data) {
//						if (data) {							
					jsSubmit(op);
//						} else {
//							alert('El calculo de CAT no esta actualizado con respecto del ultimo cobro aplicado.');
//						}
//					});
				}
			}
			
			function jsEjecutarRptCobranza(op) {
				if (confirm("¿ESTÁS SEGURO/A DE EJECUTAR EL REPORTE DE COBRANZA?")) {
			  		jsSubmit(op);
			  		return;
				}
			}
			
			function jsEjecutarActualizacionCAT() {
				
				if (confirm("¿ESTÁS SEGURO/A DE ACTUALIZAR VALORES DE CAT?")) {
					calculos.validarPeriodoHistoricoCAT(function(data) {
							if (data) {
								if (confirm('El CAT ha sido calculado para el periodo contable activo, ¿Desea actualizarlo?.')) {
									jsSubmit('actualizarCAT');
								} 
							} else {
								jsSubmit('actualizarCAT');
							}
						});
				} 
			}
			
			function jsEjecutarCartera(archivo) {
				
				frmProcesoCierre.op.value = 'extraerCartera';
				frmProcesoCierre.submit();
				
			}
		
		</script>
		
	</head>
	<body onload="javascript:iniciaMascara();">
	<botonTag:maskDiv/>
	<div id="divCarga">
		
		<html:form method="POST" action="/procesos/procesoCierre">

			<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
				<tr>
			    	<td align="center" class="TitPrinc"><bean:message key="ProcesoCierre.tituloprincipal"/></td>
				</tr>		
				<tr><td>&nbsp;</td></tr>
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
		  	 		<td class="SubTit"><bean:message key="ProcesoCierre.subtitulo"/></td>
		  		</tr>
		  		
		  	</table>
		  	<table width="95%" align="center">
				<tr>
					<td class="datos" width="10%"><bean:message key="ProcesoCierre.perContable"/></td>
					<td class="pestana" width="90%"><bean:write name="frmProcesoCierre" property="lblPerCont"/></td>
				</tr> 
		  	</table> 
		  	<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
		    	<tr>
		     		<td align="center">
		        		<table width="100%" border="0" cellspacing="0" cellpadding="0" >    			   
		    	  			<tr>
		    	    			<td>
					  				<display:table name="lstProcesosResul" pagesize="10" id="row" class="EstiloFM" style="datosConFondo"
					  				 requestURI="procesoCierre.do" style="Width:650px; text-align: center;">
					    				<display:column property="idProceso" title="No. Proceso"  style="Width:90px; text-align: center;"/>
										<display:column property="descripcion" title="Procesos"  style="Width:200px; text-align: left;"/>
										<display:column property="ultimaEjecucion" format="{0,date,dd/MM/yyyy hh:mm:ss}"
										 title="Fecha Ultima Ejecución"  style="Width:130px; text-align: right;" />
										<display:column title="Ejecutar" style="Width:90px;">
											<a href="javaScript:jsEjecutar(${row.idProceso},'Ejecutar', '${row.descripcion}', '${row.ultimaEjecucion}')">
												${row.ejecutar}
											</a>
										</display:column>
					  				</display:table>    			
		    					</td>
		    	  			</tr>		
		    			</table>
		      		</td>
		    	</tr>
				<tr><td>&nbsp;</td></tr>
			</table> 
			<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td>	
						<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">	
							<tr>
		               			<td colspan="3" class="pestana"><bean:write name="frmProcesoCierre" property="msg" /></td> 
		            		</tr>
		            		<tr><td>&nbsp;</td></tr>
							<tr>
								<td align="center">
			    					<a href="#" type="button" class="boton" id="btnCierre" onclick="jsEjecutarCierre('Cierre')" > Cierre </a>&nbsp;
			    					<a href="#" type="button" class="boton" id="btnRptCobranza" onclick="jsEjecutarRptCobranza('RptCobranza')"> Reporte&nbsp;Cobranza </a>&nbsp;
			    					
			    					<!-- <a href="#" type="button" class="boton" id="btnCat" onclick="jsEjecutarActualizacionCAT()">Actualizar&nbsp;CAT</a>&nbsp;  -->
			    					
			    					<a href="<%=request.getContextPath()%>/asientosContablesCierre.do?op=init" type="button" class="boton" id="btnGeneraCierre"  > Cargar Contabilidad </a>&nbsp;
			    					<a href="#" type="button" class="boton" id="btnResumenCierre" onclick="jsCarga()"> Resumen </a>
									<a href="#" type="button" class="boton" id="btnCartera" onclick="jsEjecutarCartera()" > Extraer&nbsp;Cartera </a>&nbsp;
									<a href="#" type="button" class="boton" id="btnLimpiar" onclick="jsSubmit('Limpiar')" > Limpiar </a>
			  					</td>			 
							</tr>   
						</table>
					</td>		            
				</tr>
		  	</table> 
		<html:hidden property="op"/>
		<html:hidden property="idProceso"/>
		</html:form>
		</div>
	</body>
	
</html>