<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html:html>
<head>
<title><bean:message key="general.titulo"/></title>
  <link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
  <script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
  <link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
  <meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
  <script type="text/javascript">

//Previo Facturación
function jsSubmit(id){
	//alert("Si entre con idPropietario: "+id);
	document.getElementById("op").value = "previoFact";
	document.getElementById("propietario").value = id;
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	document.forms[0].submit();
}

//Generar Excel
function jsSubmitExcel(id){
	document.getElementById("op").value="generaExcel";
	//document.getElementById("propietario").value="FNM";
	document.getElementById("propietario").value = id;
	document.forms[0].submit();
}

//Borrar Inforamación Previo
function jsSubmitDel(id){
	document.getElementById("op").value="borraPrevio";
	document.getElementById("propietario").value = id;
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	document.forms[0].submit();
}

//OK Previo
function jsSubmitOk(id){
	document.getElementById("op").value="okPrevio";
	document.getElementById("propietario").value = id;
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	document.forms[0].submit();
}

//Genera CAT
function jsSubmitCAT(id){
	document.getElementById("op").value="catFactura";
	document.getElementById("propietario").value = id;
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	document.forms[0].submit();
}

//Genera Emision
function jsSubmitEmision(id){
	document.getElementById("op").value="emFactura";
	document.getElementById("propietario").value = id;
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	document.forms[0].submit();
}

//Genera Emision por Batch
function jsSubmitEmisionBatch(id){
	document.getElementById("op").value="batchEmision";
	document.getElementById("propietario").value = id;
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	document.forms[0].submit();
}

//Factura Pendiente
function jsSubmitAsignar(){
	document.getElementById("op").value = "pendFact";
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	document.forms[0].submit();
}

//Emisión Facturas Pendientes
function jsSubmitPendientes(bandera){
	document.getElementById("op").value = "pendFactEm";
	document.getElementById("subOp").value = bandera;
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	document.forms[0].submit();
}

//RBM
function jsSubmitRBM(){
	document.getElementById("op").value="rbm";
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	document.forms[0].submit();
}

//BatchFacturacion
function jsSubmitBatchFac(){
	document.getElementById("op").value="batchFacturacion";
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	document.forms[0].submit();
}

//BatchEmision
function jsSubmitBatchEmi(){
	document.getElementById("op").value="batchEmision";
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	document.forms[0].submit();
}

//Excluir Beneficiados COVID-19
function jsSubmitExcluir(){
	document.getElementById("op").value="excluirBeneficiados";
	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	document.forms[0].submit();
}

</script>

<body>
	<html:form method="POST" action="/PrevioFacturacion">
    	<table width="100%"   height="50% "border="0" align="center" cellpadding="0" cellspacing="0">
      		<tr class="pestana" align="center">
      			<td width="100%">
        			<table width="100%">
          				<tr>
            				<td colspan="4" align="center" class="TitPrinc">Facturacion FINANMADRID<br></td>
          				</tr>          
        			</table>
      			</td>
    		</tr>

      		<tr>
      			<td>
					<c:if test="${empty frmPrevioFactura.estatusPeriodo}">
        			<table width="100%">
          				<tr>
            				<td colspan="4" class="SubTit">Asignar periodo actual a Previo de Facturación</td>
            			</tr>
            			<tr>
            				<td colspan="4" align="center"><br>
								<a href="#" type="button" class="boton" id="btnPendientes" onclick="jsSubmitAsignar()" >Asignar</a>
            				</td>
          				</tr>          
        			</table>
					</c:if>
      			</td>
    		</tr> 

      		<tr>
        		<td>
          			<c:if test="${fn:length(frmPrevioFactura.estatusPeriodoFinal) != 0}">
          			<table width="100%" border="0" class="GridItem" align="center">
            			<tr>
              				<td width="80%">&nbsp;</td>
            			</tr>
            			<tr>
      		  				<td width="80%" class="SubTit">Exclusión Clientes COVID-19</td>
    					</tr>            			<tr>
            				<td colspan="4" align="center"><br>
								<a href="#" type="button" class="boton" id="btnExcCovid" onclick="jsSubmitExcluir()" >Excluir Clientes</a>
            				</td>	
          				</tr>
    					
    				</table>
    				</c:if>
    			</td>
    		</tr>

      		<tr>
        		<td>
          			<table width="100%" border="0" class="GridItem" align="center">
            			<tr>
              				<td width="80%">&nbsp;</td>
            			</tr>
            			<tr>
      		  				<td width="80%" class="SubTit">Proceso de Facturacion</td>
    					</tr>
            			<tr>
              				<td width="50%">
              					<table width="50%"  border="0" align="center" cellpadding="0" cellspacing="0">
              						<tr>
              							<td colspan="2" align="center">
              								
              								<display:table name="frmPrevioFactura.propietarioPeriodoFactura" id="row" class="EstiloFM" style="Width:600px; text-align: center;" requestURI="PrevioFacturacion.do" sort="external">

												<logic:notEmpty name="row" property="idEstatusFactura">
	          									
		          									<display:column title="Propietario" style="Width:100px; text-align: center;" >
		          										${row.descripcion}
	             									</display:column>
	              									<display:column title="Previo Facturación" style="Width:250px; text-align: center;"  >
														<logic:equal name="row" property="idEstatusFactura" value="1" >
														Previo Facturación Ejecutado
														<a href="#" type="button" id="btnExcelFNM" onclick="jsSubmitExcel(${row.idPropietario})" >
															<img src="images/xls.gif" name="generaExcel" alt="Generar Excel" border="0">
														</a>
														<a href="#" type="button" id="btnDelFNM" onclick="jsSubmitDel(${row.idPropietario})" >
															<img src="images/trash.gif" name="eliminaPrevio" alt="Eliminar Previo de Facturación" border="0">
														</a>
														<a href="#" type="button" id="btnExFNM" onclick="jsSubmitOk(${row.idPropietario})" >
															<img src="images/ok.gif" name="exitoPrevio" alt="OK Previo de Facturación" border="0">
														</a>
	              										</logic:equal>
														<logic:equal name="row" property="idEstatusFactura" value="4" >
															Previo Facturación Validado
															<a href="#" type="button" id="btnExcelFNM" onclick="jsSubmitExcel(${row.idPropietario})" >
																<img src="images/xls.gif" name="generaExcel" alt="Generar Excel" border="0">
															</a>
	              										</logic:equal>
														<logic:equal name="row" property="idEstatusFactura" value="5" >
															Previo Facturación Validado
															<a href="#" type="button" id="btnExcelFNM" onclick="jsSubmitExcel(${row.idPropietario})" >
																<img src="images/xls.gif" name="generaExcel" alt="Generar Excel" border="0">
															</a>
	              										</logic:equal>
														<logic:equal name="row" property="idEstatusFactura" value="6" >
															Previo Facturación Validado
															<a href="#" type="button" id="btnExcelFNM" onclick="jsSubmitExcel(${row.idPropietario})" >
																<img src="images/xls.gif" name="generaExcel" alt="Generar Excel" border="0">
															</a>
	              										</logic:equal>
														<logic:equal name="row" property="idEstatusFactura" value="9" >
															Previo Facturación Validado
															<a href="#" type="button" id="btnExcelFNM" onclick="jsSubmitExcel(${row.idPropietario})" >
																<img src="images/xls.gif" name="generaExcel" alt="Generar Excel" border="0">
															</a>
	              										</logic:equal>
														<logic:equal name="row" property="idEstatusFactura" value="10" >
															Previo Facturación Validado
															<a href="#" type="button" id="btnExcelFNM" onclick="jsSubmitExcel(${row.idPropietario})" >
																<img src="images/xls.gif" name="generaExcel" alt="Generar Excel" border="0">
															</a>
	              										</logic:equal>
	              									</display:column>
	              									<display:column title="Proceso Facturación" style="Width:250px; text-align: center;"  >
	              										<logic:equal name="row" property="idEstatusFactura" value="4" >
	              											Proceso Facturación CAT/XML
	              											<!-- <a href="#" type="button" id="btnCATFNM" onclick="jsSubmitCAT(${row.idPropietario})" >
																<img src="images/process.png" name="generaCAT" alt="Generar CAT" border="0">
															</a> -->
	              										</logic:equal>
	              										<logic:equal name="row" property="idEstatusFactura" value="5" >
	              											Proceso Facturación CAT/XML
	              											<!-- <a href="#" type="button" id="btnCATFNM" onclick="jsSubmitCAT(${row.idPropietario})" >
																<img src="images/process.png" name="generaCAT" alt="Generar CAT" border="0">
															</a> -->
	              										</logic:equal>
	              										<logic:equal name="row" property="idEstatusFactura" value="6" >
	              											Proceso Facturación Emisión
	              											<a href="#" type="button" id="btnEmFNM" onclick="jsSubmitEmisionBatch(${row.idPropietario})" >
																<img src="images/XML.png" name="generaEm" alt="Generar Emision" border="0">
															</a>
	              										</logic:equal>
	              										<logic:equal name="row" property="idEstatusFactura" value="9" >
	              											Proceso Facturación Finalizado
	              										</logic:equal>
	              									</display:column>
	              								</logic:notEmpty>	
              								</display:table>
              								
              								<logic:equal name="row" property="idEstatusFactura" value="0" >
              									<a href="#" type="button" class="boton" id="btnPrevio" onclick="jsSubmit(1)" >FINANMADRID</a>
              								</logic:equal>
              								<logic:equal name="row" property="idEstatusFactura" value="1" >
												<a href="#" type="button" class="boton" id="btnPrevio" onclick="jsSubmit(2)" >CI BANCO</a>
              								</logic:equal>              								              								
              							</td>
              						</tr>
              					</table>
							</td>
						</tr>
						<tr>
              				<td width="80%">&nbsp;</td>
            			</tr>



						<tr>
      		  				<td width="80%" class="SubTit">Generación de CAT/XML y Emisión Total de Facturas</td>
    					</tr>
    					
            			<tr>
              				<td width="50%">
                				<table width="50%"  border="0" align="center" cellpadding="0" cellspacing="0">
                					<!-- <tr>
                						<td colspan="2" align="center">
                						
											<a href="#" type="button" class="boton" id="btnFacturasPendientes" onclick="jsSubmitPendientes('1')" >Facturas_Masivas</a>

                						</td>
                					</tr> -->
                					
                					<!--<tr>
                						<td colspan="2" align="center">
                						
											<a href="#" type="button" class="boton" id="btnFacturasPendientes" onclick="jsSubmitPendientes('2')" >Facturas_Faltantes</a>

                						</td>
                					</tr>  --> 
                					
									<!-- <tr>
										<td td colspan="2" align="center">
						             		<a href="#" type="button" class="boton" id="btnRBM" onclick="jsSubmitRBM()" >BCM</a>				
										</td>
									</tr> -->                					
                					<c:if test="${frmPrevioFactura.banderaFacturacion == true}">
										<tr>
											<td td colspan="2" align="center">
							             		<a href="#" type="button" class="boton" id="btnBatchFac" onclick="jsSubmitBatchFac()" >Batch_Facturacion</a>				
											</td>
										</tr>
									</c:if>

									<c:if test="${frmPrevioFactura.banderaEmision == true}">
										<tr>
											<td td colspan="2" align="center">
							             		<a href="#" type="button" class="boton" id="btnBatchEmi" onclick="jsSubmitBatchEmi()" >Batch_Emision</a>				
											</td>
										</tr>
									</c:if>
                					
                				</table>
                			</td>
                		</tr>
    					
					</table>
				</td>
			</tr>
			
		</table>
		<nested:hidden name="frmPrevioFactura" property="op" styleId="op" />
		<nested:hidden name="frmPrevioFactura" property="subOp" styleId="op" />
		<nested:hidden name="frmPrevioFactura" property="propietario" styleId="op" />
	</html:form>
</body>
</html:html>