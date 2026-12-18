<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
 <script type="text/javascript">
  
  
 		var claveEstatus;
 		
 		function jsActualizarClave(){
 			claveEstatus = document.getElementById('statusOperacion.cveStatus').value;
 		}
 		
		function jsGuardar() {
			
			frmTraspasosManuales.op.value = 'guardar';
			frmTraspasosManuales.submit();
		}
		function jsConsultar() {
			if (jsValidarRequeridos("statusOperacion.cveStatus",frmTraspasosManuales)){
				frmTraspasosManuales.op.value = 'consultar';
				frmTraspasosManuales.submit();
			}
		}
		
		function jsLimpiar(){
			document.getElementById('statusOperacion.cveStatus').value = null;
		}
		
		function jsCarga(){}
	</script>
<html:form styleId="frmTraspasosManuales" action="/procesos/contables/traspasosManuales">
  <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<td align="center" width="15px">
			</td>
			<td>
				<table width="100%">
					<tr>
						<td>
							<table align="left" width="100%" border="0" cellspacing="0" cellpadding="0">
							 	<tr>
									<td align="left" class="SubTit">
										Estatus Operación
									</td>
								</tr>
								<tr>
									<td>
										<table width="100%" border="0">
											<tr>
												<td width="60px" class="datos">
													Estatus
												</td>
												<td align="left">
													<nested:select styleClass="datosTxtEntrada"
														property="statusOperacion.cveStatus"
														onchange="jsActualizarClave()"
														styleId="statusOperacion.cveStatus">
														<html:option value="---- Selecionar ----"></html:option>
														<html:optionsCollection property="statusOperacionList" label="descripcion" value="cveStatus" />
													</nested:select>
												</td>
											</tr>
										</table>
									</td>
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td height="20px" ></td>
					</tr>
					<tr>
						<td align="left" >
							<html:link href="javaScript:jsConsultar()" styleClass="boton"
								styleId="btnBuscar">Consultar</html:link>
						</td>
					</tr>
					<tr>
						<td class="datos">
							<table width="100%" align="center" border="0" cellspacing="0"
								cellpadding="0">
								<tr>
									<td width="100%" class="datos" align="center">
										<display:table id="operacion"
											name="frmTraspasosManuales.cuentasContabilidadList" pagesize="15"
											class="EstiloFM" style="datosConFondo"
											style="Width:100%;"											
											requestURI="/procesos/contables/traspasosManuales.do?op=consultar">
											<display:column title="Contrato" headerClass="hd6"
												style="Width:60px; text-align: center;">
				        						${operacion.numeroContrato}
				    						</display:column>
				    						<display:column title="Estatus" headerClass="hd6"
												style="Width:60px; text-align: center;">
				        						<bean:write name="operacion"
														property="estatus" />
				    						</display:column>
				    						
				    						<display:column title="Capital Vigente No Exigible" headerClass="hd6"
												style="Width:60px; text-align: right;">
				        						<bean:write name="operacion"
														property="capVigNoEx"
														format="$ #,##0.00" />
				    						</display:column>
				    						<display:column title="Capital Vigente Exigible" headerClass="hd6"
												style="Width:60px; text-align: right;">
				        						<bean:write name="operacion"
														property="capVigEx"
														format="$ #,##0.00" />
				    						</display:column>
				    						<display:column title="Capital Vencido No Exigible" headerClass="hd6"
												style="Width:60px; text-align: right;">
				        						<bean:write name="operacion"
														property="capVenNoEx"
														format="$ #,##0.00" />
				    						</display:column>
				    						<display:column title="Capital Vencido Exigible" headerClass="hd6"
												style="Width:60px; text-align: right;">
				        						<bean:write name="operacion"
														property="capVenEx"
														format="$ #,##0.00" />
				    						</display:column>
				    						
				    						<display:column title="Interes Vigente No Exigible" headerClass="hd6"
												style="Width:60px; text-align: right;">
				        						<bean:write name="operacion"
														property="intVigNoEx"
														format="$ #,##0.00" />
				    						</display:column>
				    						<display:column title="Interes Vigente Exigible" headerClass="hd6"
												style="Width:60px; text-align: right;">
				        						<bean:write name="operacion"
														property="intVigEx"
														format="$ #,##0.00" />
				    						</display:column>
				    						<display:column title="Interes Vencido Exigible" headerClass="hd6"
												style="Width:60px; text-align: right;">
				        						<bean:write name="operacion"
														property="intVenEx"
														format="$ #,##0.00" />
				    						</display:column>
				    						
				    						
				    						<display:column title="IVA Vigente No Exigible" headerClass="hd6"
												style="Width:60px; text-align: right;">
				        						<bean:write name="operacion"
														property="ivaVigNoEx"
														format="$ #,##0.00" />
				    						</display:column>
				    						<display:column title="IVA Vigente Exigible" headerClass="hd6"
												style="Width:60px; text-align: right;">
				        						<bean:write name="operacion"
														property="ivaVigEx"
														format="$ #,##0.00" />
				    						</display:column>
				    						<display:column title="IVA Vencido Exigible" headerClass="hd6"
												style="Width:60px; text-align: right;">
				        						<bean:write name="operacion"
														property="ivaVenEx"
														format="$ #,##0.00" />
				    						</display:column>
				    						
				    						<logic:equal name="frmTraspasosManuales" property="statusOperacion.cveStatus" value="58">
				    							<display:column title="Provisión Especifica" headerClass="hd6"
													style="Width:60px; text-align: right;">
				        							<bean:write name="operacion"
														property="provEsp"
														format="$ #,##0.00" />
				    							</display:column>
				    							<display:column title="Fondo Provisión Especifica" headerClass="hd6"
													style="Width:60px; text-align: right;">
				        							<bean:write name="operacion"
														property="fondProvEsp"
														formatKey="$ #,##0.00" />
				    							</display:column>
				    							<display:column title="Orden 78000305" headerClass="hd6"
													style="Width:60px; text-align: right;">
				        							<bean:write name="operacion"
														property="cerditoIncobrable1"
														format="$ #,##0.00" />
				    							</display:column>
				    							<display:column title="Orden 78000306" headerClass="hd6"
													style="Width:60px; text-align: right;">
													<bean:write name="operacion"
														property="creditoIncobrable2"
														format="$ #,##0.00" />
				    							</display:column>
				    						</logic:equal>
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
  <html:hidden property="idOper" styleId="idOper"/>
  <html:hidden property="op" styleId="op"/>
</html:form>