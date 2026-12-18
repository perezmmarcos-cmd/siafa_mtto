<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>

<script>

		function jsGenerarReporte() {
				if(document.getElementById("mostrarModoAuditoria").value){
	            	if(document.getElementById("contrato").value == null || document.getElementById("contrato").value == ""){
						alert('Coloca el numero de contrato');
					}
					
					document.getElementById("op").value = 'generarArchivo';
	            	document.getElementById("subOp").value = 'Accionistas';
					siafaForm.submit();
					
				}else{
				
					
					if (!jsRequeridosTodos("txtFechaInicio,txtFechaFin", document.siafaForm)) {
						alert('Ambas fechas son requeridas para generar el reporte');
						return;
					} 
					
					calculos.getValidacionRangoFechas(document.getElementById("txtFechaInicio").value,document.getElementById("txtFechaFin").value,
							function(result){
						if(result != '') {
				            alert(result);
				        } else {
	
			               	document.getElementById("op").value = 'generarArchivo';
			            	document.getElementById("subOp").value = 'Accionistas';
							siafaForm.submit();
		                }
					});	
					
					
				}
		}
		
		function jsLimpiar() {
			document.getElementById("txtFechaInicio").value= "";
			document.getElementById("cboHoraIni").value= "";
			document.getElementById("cboMinIni").value= "";
			
			document.getElementById("txtFechaFin").value= "";
			document.getElementById("cboHoraFin").value= "";
			document.getElementById("cboMinFin").value= "";
			
			
		}
		
		
		function jsExpediente(idProsOperParametro){
			var idProsOper = idProsOperParametro;
			var surl = "<%=request.getContextPath()%>";
			surl += "/consultas/ConsultaDocum.do";
			window.open(surl+"?idProsOper="+idProsOper,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=1300,height=700");
			
		}
		
		
</script>

<html:form method="REQUEST" action="/reportes/auditoria/ReporteAccionistas">
	<logic:equal name="siafaForm" property="mostrarModoAuditoria"	value="false">
	<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
		<tr><td height="50px"></td></tr>
		<tr>
			<td>
				<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
			  		<tr>
			  			<td class="datos"><bean:message key="PagoProv.fecha_inicio"/></td>

						<td width="20%">
							<html:text name="siafaForm" property="txtFechaInicio" styleId="fechaInicio" readonly="true" styleClass="datosTxtEntrada" size="15"/>
							<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
							<script type="text/javascript">
                            	Calendar.setup({
                                inputField     :    "txtFechaInicio",
                                ifFormat       :    "%d/%m/%Y",
                                button         :    "imgCalendario1",
								disableFunc: function(date) {
	          						var now= new Date();
	        						return (date.getTime() >= now.getTime());
	    						}
								});
							</script>
						</td>

			        	<td class="datos"><bean:message key="PagoProv.hora_inicio"/></td>
			        	<td>
			          		<html:select property="cboHoraIni" style="Width:40px;" styleClass="datos">
			            		<html:optionsCollection property="lstHoraIni" label="nombre" value="valor"/>
			          		</html:select>
			          		&nbsp;:&nbsp;
			          		<html:select property="cboMinIni" style="Width:40px;" styleClass="datos">
			            		<html:optionsCollection property="lstMinIni" label="nombre" value="valor"/>
			          		</html:select>
			        	</td>
			        	<td class="datos"><bean:message key="PagoProv.fecha_fin"/></td>
			        	
						<td width="20%">
							<html:text name="siafaForm" property="txtFechaFin" styleId="fechaFin" readonly="true" styleClass="datosTxtEntrada" size="15"/>
							<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
							<script type="text/javascript">
                            	Calendar.setup({
                                inputField     :    "txtFechaFin",
                                ifFormat       :    "%d/%m/%Y",
                                button         :    "imgCalendario2",
								disableFunc: function(date) {
	          						var now= new Date();
	        						return (date.getTime() >= now.getTime());
	    						}
								});
							</script>
						</td>
			        	
			        	<td class="datos"><bean:message key="PagoProv.hora_fin"/></td>
			        	<td>
			          		<html:select property="cboHoraFin" style="Width:40px;" styleClass="datos">
			            		<html:optionsCollection property="lstHoraFin" label="nombre" value="valor"/>
			          		</html:select>
			          		&nbsp;:&nbsp;
			          		<html:select property="cboMinFin" style="Width:40px;" styleClass="datos">
			            		<html:optionsCollection property="lstMinFin" label="nombre" value="valor"/>
			          		</html:select>
			        	</td>
			  	  	</tr>
				</table>
			</td>
		</tr>
		<tr height="30px"><td>&nbsp;</td></tr>
		<tr>
			<td width="100%" align="center">
				<table>
		             <tr>	
		           		<td align="left">
	  	    				<table width="340px" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td>
										<botonTag:boton action="Generar Reporte" id="btnGenerarRpt" call="jsGenerarReporte();" proceso="3" name="siafaForm" />	
									</td>
									<td>
									</td>
								</tr>
							</table>
						</td>
						<td width="70px"></td>
		           		<td width="80px" align="right">
	  	    				<html:button property="btnLimpiar" value="Limpiar" styleClass="boton" onclick="jsLimpiar()"/>
						</td>
	       			</tr>
				</table>
			</td>
		</tr>
	</table>
	</logic:equal>
	
	
	
	
	
	
	
	
	
	<logic:equal name="siafaForm" property="mostrarModoAuditoria"	value="true">
	<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
		<tr><td height="50px"></td></tr>

		<tr height="30px"><td>&nbsp;</td></tr>
		<tr>
			<td width="100%" align="center">
				<table>
		             <tr>	
		             
		           		<td align="left">
	  	    				<table width="340px" border="0" cellspacing="0" cellpadding="0">
								<tr>
				                <td class="datos">
				                      paso 1.- Ingresa Contrato: <nested:text name="siafaForm" property="contrato" styleId="contrato" styleClass="datosTxtEntrada" onkeypress="return KeyPressNum(0,0,this)" onblur="trimEspacios(this);"/>
				                </td>
								</tr>
							</table>
						</td>
						
						<td>
						<html:link href="javaScript:jsGenerarReporte()" styleClass="boton" styleId="Agregar">
							Paso 2.- Consultar contrato
						</html:link>
						</td>
	       			</tr>
	       			<tr>	
		            <td align="left">
	       			
					<display:table name="siafaForm.listaOperaciones" pagesize="1000" id="row" class="EstiloFM" requestURI="/reportes/auditoria/ReporteAccionistas.do" >

				   <display:column title="Contrato" headerClass="hd11" style="text-align: center; Width:10%">
							<nested:write name="row" property="numeroContrato" />
					</display:column>
					
					<display:column title="Solicitud" headerClass="hd11" style="text-align: center; Width:10%">
							<a href="javaScript:jsExpediente('${row.prospectoOperaciones.idProsOper}')"> paso 3.-expediente</a>
							<nested:write name="row" property="prospectoOperaciones.idProsOper" />
					</display:column>
										   
					</display:table>
	       			</td>
	       			</tr>
				</table>
			</td>
		</tr>
	</table>
	</logic:equal>
	
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
	<html:hidden name="siafaForm" property="mostrarModoAuditoria" styleId="mostrarModoAuditoria" />
	
</html:form>
