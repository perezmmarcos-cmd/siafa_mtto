<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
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
<title>:: FINANMADRID :: Factura</title>

<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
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
<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/procesos/factura.js"></script>

<script>
function jsDescargas(){
    document.location="mdoProcesos/cobros/download.jsp?path="+"C:\\ArchivoSIAFA\\Facturacion\\"+"&file="+"Errores.txt";  
}
</script>

</head>

<body leftmargin="0" marginwidth="" class="GridItem" onload="iniciaMascara();load();init();">
<botonTag:maskCobran/>

  		
<div id="divBody">
<html:form method="POST" action="factura" >
  <table align="center" width="95%" >  			
    <tr class="pestana" align="center" style="visibility: hidden;display:  none;">
      <td width="100%" colspan="5">
        <table width="100%" >
          <tr>
		  	<td colspan="5" align="center" class="TitPrinc" ><bean:message key="titulo.efacura"/></td>
          </tr>
        </table>
      </td>
    </tr>
    <tr>
    	<td>
    			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
    				<tr>
	    				<td align="center" class="TitPrinc"><bean:message key="factura.factura"/></td>
					</tr>
					<tr><td >&nbsp;</td></tr> 
					<tr>
						<td class="Estilo3" align="left" id="error">
							<logic:messagesPresent>
								<html:messages id="error">
									<bean:write name="error" />
								</html:messages>
								<br/>
								<center>
								<html:button property="btnGuardar" value="Descargar" styleClass="boton" onclick="jsDescargas()"/>
								</center>
							</logic:messagesPresent>
						</td>
					</tr>
					<tr>
						<td class="mensaje" align="left" id="mesaje">
							<logic:messagesPresent message="true">
								<html:messages id="message" message="true">
									<bean:write name="message" />
								</html:messages>
							</logic:messagesPresent>
						</td>
					</tr>			 	  				
  				</table>
    	</td>
    </tr>
	<tr style="visibility: hidden;display:  none;">
		<td width="5%" class="datos" colspan="1"><bean:message key="stitulo.modulo"/></td>
		<td width="20%" valign="bottom" colspan="4"> 
			<html:select  property="modulo" onchange="muestraOcultaEMISCANCCORREO()">
				<html:option value=""><bean:message key="msg.seleccione"/></html:option>
				<html:option value="1"><bean:message key="factura.emisiones.cancelaciones"/></html:option>
				<html:option value="2"><bean:message key="factura.correos.electronicos"/></html:option>
			</html:select> 
		</td>
		
	</tr>
	<tr>
		<td colspan="4" width="90%">
			<div id="EMISCANCCORREO"  style="overflow:  auto;display:none;visibility :hidden">
				<table width="100%">
					<tr>
						<td width="100%" colspan="4" >
							<table width="95%" border="0"  cellpadding="0" cellspacing="0">
						  		<tr> 
						    	   <td bgcolor="#990000" colspan="4">
						    	   			<div align="left">
						    	   				<strong><font color="#FFFFFF" size="-1"><bean:message key="msg.tipo"/></font></strong>
						    	   				</div>
						    	   	</td>
						  		</tr>						 	
							</table>
						</td>	
					</tr>
					<tr>
						<td width="100%">
								<br>
							<table width="61%" border="1" cellpadding="2" cellspacing="0">
			  					<tr> 
			    					<td width="9%" valign="bottom">
			    						<div align="left"><strong><font color="#666666" size="-1" face="Arial, Helvetica, sans-serif"><bean:message key="msg.tipo"/></font></strong></div>
			    					</td>
			    					<td width="42%" valign="bottom"> 
			    						<logic:present name="tiposClase">
			    						<html:select property="clase" styleId="clase" onchange="limpia();visible();">
			        						<html:optionsCollection name="tiposClase" value="idClaseFactura" label="claseFactura"/>
			      						</html:select>
			      						</logic:present>
			      					 </td>
			    					<td width="11%" valign="bottom">
			    						<div align="left">
			    						<strong><font color="#666666" size="-1" face="Arial, Helvetica, sans-serif"><bean:message key="factura.accion"/></font></strong>
			    						</div>
			    					</td>
			    					<td width="38%" valign="bottom">
			    					<div align="left"> 
			        						<html:select property="accion"  onchange="muestraPrueba();visible()">
			        							<html:option value=""><bean:message key="msg.seleccione"/></html:option>
			          							<html:option value="1"><bean:message key="factura.cancelacion"/></html:option>
			          							<html:option value="2" ><bean:message key="factura.emision"/></html:option>
			        						</html:select>
			      					</div>
			      				</td>
			  				</tr>
						</table>
						</td>
					</tr>
					<tr>
						<td  width="100%">
								<p>&nbsp;</p>
									<div id="CANCELACION"  style="overflow:  auto;display:none;visibility :hidden">
										<table width="95%" border="1"  cellpadding="1" cellspacing="0">
									  	<tr> 
											<td bgcolor="#990000" colspan="4"><div align="left"><strong><font color="#FFFFFF" size="-1"><bean:message key="factura.cancelacion"/></font></strong></div></td>
									  	</tr>
										</table>
									
										<table width="61%" border="1" cellpadding="2" cellspacing="0">
								  		<tr> 
								    		<td width="29%" valign="bottom"><div align="left"><strong><font color="#666666" size="-1" face="Arial, Helvetica, sans-serif">CONTRATOS 
								        		A CANCELAR SEPARADOS POR COMAS</font></strong></div>
								      	</td>
								    	<td width="71%" valign="bottom">
								    		<div align="left"> 
								        		<input type="text" name="textfield">
								      		</div>
								      	</td>
								  		</tr>
								  		<tr> 
								    		<td colspan="2"> <p align="center"><input name="" type="button" value="CANCELAR"></p></td>
								  		</tr>
										</table>	
									</div>
							</td>
						</tr>
						<tr>
							<td>
									<div id="AGRUPACION" style="overflow:  auto;display:none;visibility :hidden">
											<table width="95%" border="1"  cellpadding="1" cellspacing="0">
												<tr> 
				    								<td bgcolor="#990000">
				    								<div align="left"><strong><font color="#FFFFFF" size="-1"><bean:message key="factura.emision.todas"/> </font></strong>
				        							</div>
				        						</td>
				  					</tr>
									</table>
									<table width="61%" border="1" cellpadding="2" cellspacing="0">
							  			<tr> 
							   				 <td width="9%" valign="bottom">
							   				 		<div align="left">
							   				 			<strong><font color="#666666" size="-1" face="Arial, Helvetica, sans-serif"><bean:message key="factura.zona"/></font></strong>
							   				 		</div>
							   				 </td>
							    	
							      			 <td>
							      			 	
							      			 	 	<div align="left"  id="divSearch"  style="visibility: hidden ;">
							      			 	 		<table>
							      			 	 			<tr>
							      			 	 				<td>
							      			 	 					<div align="left">
							   				 							<strong><font color="#666666" size="-1" face="Arial, Helvetica, sans-serif">search</font></strong>
							   				 							</div>
							      			 	 				</td>
							      			 	 				<td>
							      			 	 					<html:text property="search" styleId="search"></html:text>
							      			 	 					<botonTag:boton name="Buscar" action="Buscar" id="buscar" call="javascript:generarGridFactura('');"/>
							      			 	 				</td>
							      			 	 			</tr>
							      			 	 		</table>
							   				 		
							   				 		</div>
							      			 </td>
							    		
							  			</tr>
							  			<tr>							  				
							  				<td colspan="5">
				  									<div  id="panelFactura" style="visibility: hidden ;"></div>
										
							  				</td>
							  			</tr>
							  			<tr> 
							    			<td colspan="4" valign="bottom">
							    				<div align="center">
							        				<input name="Input" type="button" value="EMITIR">
							      				</div>
							      			</td>
							  			</tr>
									</table>
											<BR>
									</div>
							</td>
						</tr>
						<tr>
							<td  width="100%">
								<div id="zonaNaturaleza"   style="overflow:  auto;display:none;visibility :hidden">
									
								</div>
							</td>
						</tr>
						<tr>
							<td  width="100%" >
									<div id="emisionVarias"  style="overflow:  auto;display:none;visibility :hidden">
										<table width="95%" border="1"  cellpadding="1" cellspacing="0">
					  					<tr> 
					    					<td bgcolor="#990000">
					    						<div align="left"><strong><font color="#FFFFFF" size="-1"><bean:message key="factura.emision.varias"/></font></strong>
					        					</div>
					        				</td>
					  					</tr>
										</table>
										<BR>
										<table width="61%" border="1" cellpadding="2" cellspacing="0">
					  							<tr> 
					    							<td width="29%" valign="bottom">
					    								<div align="left"><strong><font color="#666666" size="-1" face="Arial, Helvetica, sans-serif">CONTRATOS 
					        									A EMITIR SEPARADOS POR COMAS</font></strong>
					        							</div>
					        						</td>
					   								<td width="71%" valign="bottom">
					   									<div align="left"> 
					        								<input type="text" name="textfield2">
					      								</div>
					      							</td>
					  							</tr>
					  							<tr> 
					  							
					    							<td colspan="2"> <p align="center"> 
					        						<input name="Input2" type="button" value="EMITIR">
					      								</p></td>
					  							</tr>
											</table>
									</div>
							</td>													
						</tr>
					</table>
			</div>
		</td>
	</tr>
	<tr>
		<td  width="100%">
			<div id="CORREO">
				<table width="100%" border="0"  cellpadding="0" cellspacing="0">
			
			  		<tr> 
			    		<td bgcolor="#990000" colspan="2"><div align="left"><strong><font color="#FFFFFF" size="-1"><bean:message key="factura.correos.electronicos"/></font></strong></div></td>
			  		</tr>
			  				 		
		          <tr>
		           		            
		    		<td width="970" > 
		   			   <table width="871"  id="row" >
				          
					            <tbody>
					             <tr>
					            			<td><div>Cobros&nbsp;&nbsp;&nbsp;&nbsp;</div></td >
					            				<td><div>Fecha Inicial</div></td>
			  								<td><div id="fechaInicialCobros"></div></td>
			  		    					<td><div>Fecha Final</div></td>
											<td><div id="fechaFinalCobros"></div></td>
					            </tr>
					            	<tr>
					            		<td><div>Emision&nbsp;&nbsp;&nbsp;&nbsp;</div></td>
  											<td><div>Fecha Inicial</div></td>
			  								<td><div id="fechaInicial"></div></td>
			  		    					<td><div>Fecha Final</div></td>
											<td><div id="fechaFinal"></div></td>
										
			  						</tr>						            					            
					             	<tr  >
					             		<td >Correos enviados</td>
					             		<td>
					             			<table>
					             				<tr>
					             					<td><html:radio property="envioFactura" value="0" styleId="todos" onclick="ocultaCorreo();">Todos &nbsp;&nbsp;</html:radio></td>
					             				</tr>
					             				<tr>
					             					<td>
					             					<html:radio property="envioFactura" value="1" styleId="enviados" onclick="ocultaCorreo();">Enviados &nbsp;&nbsp;</html:radio>
					             					</td>
					             				</tr>
					             				<tr>
					             					<td>
					             					<html:radio property="envioFactura" value="2" styleId="noEnviados" onclick="ocultaCorreo();">No enviados &nbsp;&nbsp;</html:radio>
					             					</td>
					             				</tr>
					             			</table>
					             		</td>
					             		<td>
					             		<table>
					             			<tr>
					             				
					             					<td><div>TipoFactura</div></td>
											 <td width="42%" valign="bottom">
							    			 <logic:present name="tiposFactura">
							    			  <html:select property="tipo" styleId="tipo" onclick="visible();">
							    			  	<html:option value="0"><bean:message key="msg.seleccione"/></html:option>
							    			  	<html:optionsCollection name="tiposFactura" label="tipoFactura" value="idTipoFactura"/>
							      				</html:select>
							      				</logic:present>
							      			 </td>
					             				
					             			</tr>
					             		</table>
					             		</td>
					             	</tr>
									<tr>
										<td>Contrato&nbsp;&nbsp;&nbsp;&nbsp;</td>
										<td ><input type="text" id="serachConCorr">	 
							      		</td>
							      		<td ><botonTag:boton name="Buscar" action="Buscar" id="buscar" call="javascript:buscaCorreoContrato();"/><botonTag:boton name="Limpiar" action="Limpiar" id="Limpiar" call="javascript:limpiar();"/></td>
							      		<td colspan="2"><botonTag:boton name="EnviarCorreos" action="Enviar Facturas" id="EnviarCorreo" call="javascript:enviaCorreoNoEnviadas();"/><botonTag:boton name="EmisionFacturas" action="Emision Facturas" id="EmisionFacturas" call="javascript:emisionFacturas();"/></td>							      									      	
									</tr>
									<tr>
										<td colspan="4">
										<div id="item"   style="visibility: hidden;">
										<table>
											<tr>
												<td>Seleccionar Registros (Contrato)</td>
												<td align="left"><input type="text" id="serachGridItem"></td>
												<td colspan="3"><botonTag:boton name="BuscarItem" action="Buscar Registros" id="buscarItem" call="javascript:buscaCorreo();"/>	</td>
											</tr>
										</table>
										</div>
										</td>
									</tr>	
							
											
									<tr id="busqReg" >
										
									</tr>													
					            </tbody>
		          			</table>
		          		</td>
		          	</tr> 
		          	<tr>
		          		<td>
		          			<table>
		          				<tr>
		          					<td colspan="5" >
		          								<div  id="panelCorreo" ></div>
		          					</td>
		          				</tr>		          		
		          				<tr>
		          					<td colspan="4">
		          						<div id="accionesGrid" style="visibility: hidden;">
		          							<botonTag:boton name="Enviar" action="Enviar" id="Enviar" call="javascript:enviaCorreoFactura();"/>		          							          					
		          							<botonTag:boton name="MostrarPDF" action="MostrarPDF" id="MostrarPDF" call="javascript:mostrarFactura();"/>		          					
		          						</div>
		          								
		          					</td>	
		          					
		          				</tr>	
		          				<tr>
		          					<td>
		          							
		          					</td>
		          				</tr>		
		          			</table>
		          		</td>
		          	</tr>
					</table>												
				</div>			
		</td>
	</tr>
	<tr>
      <td width="100%">
        <table width="100%" >
			<tr> 
				<td bgcolor="#990000" colspan="2">
					<div align="left">
						<strong>
							<font color="#FFFFFF" size="-1">
								<bean:message key="factura.stitulo.informes"/>
							</font>
						</strong>
					</div>
				</td>
			</tr>
			<tr>
				<td>
					<table>
						<tr>
							<td>
								<html:radio property="tipoInforme" value="1" styleId="infDetalle" onclick="muestraCancela(document.getElementById('informeDetalleFactura'));oculta(document.getElementById('facturasEnviadas'))"></html:radio>
								Detalle de facturación
							<td>
							<td width="10"></td>
							<td>
								<div id="informeDetalleFactura" style="visibility:hidden;">
									Tipo factura:&nbsp;<html:select property="tipoFacturacion" styleId="tipoFacturacion">
										<html:option value="0"><bean:message key="msg.seleccione"/></html:option>
										<html:optionsCollection name="tiposFactura" label="tipoFactura" value="idTipoFactura"/>
									</html:select>
									<logic:present name="periodosContables">
					    			Periodo:&nbsp;<html:select property="idPeriodoFacturacion" styleId="idPeriodoFacturacion">
						    			  	<html:option value="0"><bean:message key="msg.seleccione"/></html:option>
						    			  	<html:optionsCollection name="periodosContables" label="periodo" value="idPeriodo"/>
					      				</html:select>
					      			</logic:present>
									<botonTag:boton action="Generar informe" id="btnInformeFacturacion" call="javascript:generarInforme();"/>
								</div>
							</td>
						</tr>
						<tr>
							<td>
								<html:radio property="tipoInforme" value="2" styleId="infEnvios" onclick="oculta(document.getElementById('informeDetalleFactura'));muestraCancela(document.getElementById('facturasEnviadas'))"></html:radio>
								Facturas enviadas
							<td>
							<td width="10"></td>
							<td>
								<div id="facturasEnviadas" style="visibility:hidden;">
									Cliente:&nbsp;<html:text property="clienteEnviadas" styleId="search" onkeypress="keyPressStr2(0)" maxlength="242"></html:text>
									Contrato:&nbsp;<html:text property="contratoEnviadas" styleId="search" onkeypress="return KeyPressNum(13,0,this)"></html:text>
									<botonTag:boton action="Generar informe" id="btnInformeFacturacion" call="javascript:generarInforme();"/>
								</div>
							</td>
						</tr>
					</table>
	      		</td>
			</tr>
        </table>
      </td>
	</tr>    
</table>

<div id="ventana1"></div>
<script language="javascript">
var dateFactura; 
Ext.onReady(function(){
	Ext.BLANK_IMAGE_URL="<%=request.getContextPath()%>/ext-3.2.1/resources/images/default/s.gif";
}
);	 
</script>
<html:hidden property="op" styleId="op"/>
<html:hidden property="selected" styleId="selected"/>
<html:hidden property="fechaIni" styleId="fechaIni"/>
<html:hidden property="fechaFin" styleId="fechaFin"/>
<html:hidden property="fechaIniCobros" styleId="fechaIniCobros"/>
<html:hidden property="fechaFinCobros" styleId="fechaFinCobros"/>
<html:hidden property="count" styleId="count"/>

</html:form>
</div>

</body>
</html>
