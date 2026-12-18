<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">

<script type='text/javascript' src='<%=request.getContextPath()%>/scripts/util.js'></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Format.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>



<script>
	
	function jsConsultar(){
		document.getElementById("txtContrato").value;
		document.getElementById("op").value="consultar";
		document.getElementById("subOp").value="consultarSubOp";
		document.forms[0].submit();
	}

	function jsSimular(){
		document.getElementById("idProsOper").value;
		document.getElementById("op").value="consultar";
		document.getElementById("subOp").value="simularSubOp";
		document.forms[0].submit();
	}
	
	function jsIncrementar(){
		document.getElementById("idProsOper").value;
		document.getElementById("op").value="consultar";
		document.getElementById("subOp").value="incrementarSubOp";
		document.forms[0].submit();
	}
	
	function jsBitacora(){
		document.getElementById("idProsOper").value;
		document.getElementById("op").value="consultar";
		document.getElementById("subOp").value="bitacoraSubOp";
		document.forms[0].submit();
	}
	
	function jsActBitacora(){
		document.getElementById("idProsOper").value;
		document.getElementById("op").value="consultar";
		document.getElementById("subOp").value="actBitacoraSubOp";
		document.forms[0].submit();
	}	
	
	function jsUpdatePolizaSeguros(){
		document.getElementById("idProsOper").value;
		document.getElementById("op").value="consultar";
		document.getElementById("subOp").value="polizaSegurosSubOp";
		document.forms[0].submit();
	}
	
	function jsInsertaPolizaRecibo(){
		document.getElementById("idProsOper").value;
		document.getElementById("op").value="consultar";
		document.getElementById("subOp").value="polizaReciboSubOp";
		document.forms[0].submit();
	}
	
	function jsConBit(){
		document.getElementById("idProsOper").value;
		document.getElementById("op").value="consultar";
		document.getElementById("subOp").value="bitacoraConsultaSubOp";
		document.forms[0].submit();
	}	
	
	function jsEliminaBit(){
		document.getElementById("idProsOper").value;
		document.getElementById("op").value="consultar";
		document.getElementById("subOp").value="bitacoraEliminaSubOp";
		document.forms[0].submit();
	}
	
	
	function jsReversar(){
				cobranza.getPolizaPagada(document.getElementById("contrato").value,function(result){
					if(confirm(""+result+"")){
						document.getElementById("idProsOper").value;
						document.getElementById("op").value="consultar";
						document.getElementById("subOp").value="reversarSubOp";
						document.forms[0].submit();
					}
				});
	}
	
	function jsLimpiar(){
		document.getElementById("txtContrato").value = "";
		document.getElementById("op").value="init";
		document.forms[0].submit();
	}
	
</script>
<html:form method="POST" action="/ReamortizacionDetalle">

	<table width="100%"> 
		<tr>
			<td align="center" class="TitPrinc" >
				Incrementos Retroactivos de Seguros 
			</td>
		</tr>	
	</table>

	<table width="100%">
		<tr>
			<td>
				<table  width="100%">
					<tr>
						<td align="left" class="SubTit" >
							Paso 1.- Consulta del contrato
						</td>
					</tr>	
				</table>
			</td>
		</tr>
	
		<tr>
			<td>
				<table border="0">
					<tr>
						<td align="left" width="10%">
			 				<html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsConsultar();"/>
						</td>
		                <td>
		                    <html:text property="txtContrato" styleId="txtContrato" maxlength="15" title="Contrato" onblur="trimTextBox(this);" onkeypress="return KeyPressNum(0,0,this);" />
		                </td>
		                <td align="left" width="10%">
			 				<html:button property="consultar" value="Limpiar" styleClass="boton"  onclick="jsLimpiar();"/>
						</td>
					</tr>
					<tr>
						<td class="datos">
							Contrato:											
						</td>
						<td class="datosDinamicos3">
							<nested:write name="siafaForm" property="contrato" />
						</td>
				
						<td class="datos">
							Cliente:											
						</td>
						<td class="datosDinamicos3"> 
							<nested:write name="siafaForm" property="cliente"  />
						</td>
			
						<td class="datos">
							Propietario:											
						</td>
						<td class="datosDinamicos3">
							<nested:write name="siafaForm" property="propietario"  />
						</td>
		    		</tr>
				</table>
			</td>
		</tr>
	
		<tr>
			<td>
				<table border="0">
					<tr>
						<td class="datos">
							Poliza Vigente:   											
						</td>
						<td class="datosDinamicos3">
							<nested:write name="siafaForm" property="polizaAutoActual"  />
						</td>
				   	</tr>
				</table>
			</td>
		</tr>
		
		<tr>
			<td>
				<table border="0">
					<tr>
						<td class="LabelRed">
							<nested:write name="siafaForm" property="mensajeReciboIncremento"  />
				    	</td>
				    	<td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
				    	<td class="LabelRed">
							<nested:write name="siafaForm" property="mensajeExistenPagosAReversar"  />
				    	</td>		   
				    </tr>
			    </table>
			</td>
		</tr>
	</table>

	<table  width="100%">
		<tr>

			<td align="left" class="SubTit" >
				Paso 2.- Tabla de Amortización Actual
			</td>
			<td align="left" width="10%">
			 	<html:button property="consultar" value="Amortiza" styleClass="boton"  onclick="jsSimular();"/>
			</td>
	
			<td align="left" class="SubTit" >
				Paso 3.- Incremento Retroactivo
			</td>
			<td align="left" width="10%">
			 	<html:button property="consultar" value="Incrementar" styleClass="boton"  onclick="jsIncrementar();"/>
			</td>

		</tr>
	</table>
	
	
	<table  width="100%" border="0">

		<tr>
			<td class="LabelRed">
				<nested:write name="siafaForm" property="mensajeExitoProceso"  />
			</td>	
		</tr>

	</table>

	<table  width="100%" border="0">
		<tr>
		
			<td align="left" width="50%">
				<display:table 
						   name="tablaAmortizacionActualList" 
						   pagesize="30" 
						   id="row" 
						   class="EstiloFM" 
						   style="datosConFondo" 
		            	   requestURI="/ReamortizacionDetalle.do" >
		
							<c:if test="${row.provision == 'N'}">
						    <display:column title="Recibo" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="id.numeroRecibo" />
						    </display:column>
						    </c:if>
						    <c:if test="${row.provision == 'S'}">
						    <display:column title="Recibo" headerClass="background-color: #CC2B08;font-family: Arial, Helvetica, sans-serif;font-size: 10px;text-align: center; Width:5%;">
								   	<nested:write name="row" property="id.numeroRecibo" />
						    </display:column>
						    </c:if>
						    
						    
						    <c:if test="${row.provision == 'N'}">
						    <display:column title="Fecha Vencimiento" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="fechaFin" formatKey="formato.fechas"/>
						    </display:column>
						    </c:if>
						    <c:if test="${row.provision == 'S'}">
						    <display:column title="Fecha Vencimiento" headerClass="hd11" style="background-color: #CC2B08;font-family: Arial, Helvetica, sans-serif;font-size: 10px;text-align: center; Width:5%;">
									<nested:write name="row" property="fechaFin" formatKey="formato.fechas"/>
						    </display:column>
						    </c:if>
						    
						    
						    
						    <c:if test="${row.provision == 'N'}">
						    <display:column title="Insoluto" headerClass="hd11" style="text-align: center; Width:10%">
								   	<nested:write name="row" property="insoluto" format="$###,##0.00"/>
						    </display:column>
						    </c:if>
						    <c:if test="${row.provision == 'S'}">
						    <display:column title="Insoluto" headerClass="hd11" style="background-color: #CC2B08;font-family: Arial, Helvetica, sans-serif;font-size: 10px;text-align: center; Width:5%;">
								   	<nested:write name="row" property="insoluto" format="$###,##0.00" />
						    </display:column>
						    </c:if>
						    
						    
						    
						    <c:if test="${row.provision == 'N'}">
						    <display:column title="Amortizacion" headerClass="hd11" style="text-align: center; Width:10%">
								   	<nested:write name="row" property="amortizacion" format="$###,##0.00"/>
						    </display:column>
							</c:if>
							<c:if test="${row.provision == 'S'}">
						    <display:column title="Amortizacion" headerClass="hd11" style="background-color: #CC2B08;font-family: Arial, Helvetica, sans-serif;font-size: 10px;text-align: center; Width:5%;">
								   	<nested:write name="row" property="amortizacion" format="$###,##0.00" />
						    </display:column>
							</c:if>
							
							
							<c:if test="${row.provision == 'N'}">
						    <display:column title="Interes" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="interes" format="$###,##0.00"/>
						    </display:column>
							</c:if>
							<c:if test="${row.provision == 'S'}">
						    <display:column title="Interes" headerClass="hd11" style="background-color: #CC2B08;font-family: Arial, Helvetica, sans-serif;font-size: 10px;text-align: center; Width:5%;">
									<nested:write name="row" property="interes" format="$###,##0.00"/>
						    </display:column>
							</c:if>
							
							
							<c:if test="${row.provision == 'N'}">
						    <display:column title="Iva" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="iva" format="$###,##0.00"/>
						    </display:column>
						    </c:if>
						    <c:if test="${row.provision == 'S'}">
						    <display:column title="Iva" headerClass="hd11" style="background-color: #CC2B08;font-family: Arial, Helvetica, sans-serif;font-size: 10px;text-align: center; Width:5%;">
									<nested:write name="row" property="iva" format="$###,##0.00"/>
						    </display:column>
						    </c:if>
						    
						    
							<c:if test="${row.provision == 'N'}">
						    <display:column title="Mensualidad" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="comisionApertura" format="$###,##0.00"/>
						    </display:column>
						    </c:if>
						    <c:if test="${row.provision == 'S'}">
						    <display:column title="Mensualidad" headerClass="hd11" style="background-color: #CC2B08;font-family: Arial, Helvetica, sans-serif;font-size: 10px;text-align: center; Width:5%;">
									<nested:write name="row" property="comisionApertura" format="$###,##0.00"/>
						    </display:column>
						    </c:if>
						    
				</display:table>	
			</td>
			
			<td align="left" width="100%">
			
				<table width="100%">
				
					<tr>
						<td align="left" class="SubTit" >
							Archivo de renovación de seguros retroactivo
						</td>
					</tr>
					
					<tr>
						<td class="datos" align="left" width="150px">
							Nombre archivo:
						</td>
						<td>
							<html:text name="siafaForm" property="txtArchivo" styleId="txtArchivo" maxlength="200" title="Nombre Archivo" onblur="trimTextBox(this);" />
						</td>
					</tr>
					
					<tr>
						<td align="left" class="SubTit" >
							Datos de la Poliza
						</td>
					</tr>					
					
					<tr>
						<td class="datos" align="left" width="150px">
							Poliza:
						</td>
				        <td align = "left">
					        <html:text name="siafaForm" property="txtPoliza" styleId="txtPoliza" maxlength="50" title="Poliza" onblur="trimTextBox(this);" />
				        </td>
					</tr>
				
					<tr>
						<td class="datos" align="left" width="150px">
							Tipo Poliza:
						</td>
						<td align = "left">
							<html:select name="siafaForm" property="tipoPoliza">
								<html:option value="0">Seleccione Tipo Poliza</html:option>
								<html:option value="1">Seguro de Daños</html:option>
								<html:option value="2">Seguro de Vida</html:option>
							</html:select>
						</td>
					</tr>

					<tr>
						<td class="datos" align="left" width="150px">
							Prima Neta:
						</td>
				        <td align = "left">
					        <html:text name="siafaForm" property="txtPrimaNeta" styleId="txtPrimaNeta" maxlength="15" title="Prima Neta" onblur="trimTextBox(this);" />
				        </td>
					</tr>
					
					<tr>
						<td class="datos" align="left" width="150px">
							Derecho Poliza:
						</td>
				        <td align = "left">
					        <html:text name="siafaForm" property="txtDerecho" styleId="txtDerecho" maxlength="15" title="Derecho Poliza" onblur="trimTextBox(this);" />
				        </td>
					</tr>
					
					<tr>
						<td class="datos" align="left" width="150px">
							IVA:
						</td>
						<td align = "left">
							<html:text name="siafaForm" property="txtIva" styleId="txtIva" maxlength="15" title="IVA" onblur="trimTextBox(this);" />
						</td>
					</tr>
					
					<tr>
						<td class="datos" align="left" width="150px">
							Monto Total Prima:
						</td>
						<td align = "left">
							<html:text name="siafaForm" property="txtMontoPrima" styleId="txtMontoPrima" maxlength="15" title="Monto Total Prima" onblur="trimTextBox(this);" />
						</td>
					</tr>
					
					<tr>
						<td class="datos" align="left" width="150px">
							Aseguradora:
						</td>
						<td align = "left">
							<html:text name="siafaForm" property="txtAseguradora" styleId="txtAseguradora" maxlength="100" title="Aseguradora" onblur="trimTextBox(this);" />
						</td>
					</tr>
					
					<tr>
						<td class="datos" align="left" width="150px">
							Vigencia Inicial:
						</td>
				        <td align = "left">
				        	<html:text name="siafaForm" property="txtFechaInicial" styleId="txtFechaInicial" size="13" />
						</td>
					</tr>
					
					<tr>
						<td class="datos" align="left" width="150px">
							Vigencia Final:
						</td>
				        <td align = "left">
				        	<html:text name="siafaForm" property="txtFechaFinal" styleId="txtFechaFinal" size="13" />
						</td>
					</tr>		
					
					<tr>
						<td class="datos" width = "30%" align="center">
							Número de Recibo:
						</td>
					    <td align="left">
							<html:text name="siafaForm" property="txtRecibo" styleId="txtRecibo" size="3" maxlength="3" title="Recibo" onblur="trimTextBox(this);" onkeypress="return KeyPressNum(0,0,this);" />					    	
					    </td>
					</tr>
					
					<tr>
						<td class="datos" width = "30%" align="center">
							Fecha Aplicación:
						</td>
					    <td align="left">
							<html:text name="siafaForm" property="txtFechaAplicacion" styleId="txtFechaAplicacion" size="13" title="Fecha Aplicacion" onblur="trimTextBox(this);" />					    	
					    </td>
					</tr>					
									
				</table>
				
			</td>
		
		</tr>
	</table>
	
	<table width="100%">
				
		<tr>
			<td align="left" class="SubTit" >
				Datos Bitacora Poliza
			</td>
		</tr>					
	
			<tr>
			<td class="datos" align="left" width="150px">
				Id Bitacora:
			</td>
		    <td align = "left">
		        <html:text name="siafaForm" property="txtIdBit" styleId="txtIdBit" maxlength="50" title="IdBit" onblur="trimTextBox(this);" />
		    </td>
		</tr>
					
		<tr>
			<td class="datos" align="left" width="150px">
				Mensualidad Anterior:
			</td>
		    <td align = "left">
		        <html:text name="siafaForm" property="txtMensAnt" styleId="txtMensAnt" maxlength="50" title="MensAnt" onblur="trimTextBox(this);" />
		    </td>
		</tr>
				
		<tr>
			<td class="datos" align="left" width="150px">
				Plazo Anterior:
			</td>
			<td align = "left">
				<html:text name="siafaForm" property="txtPlazoAnt" styleId="txtPlazoAnt" maxlength="50" title="PlazoAnt" onblur="trimTextBox(this);" />
			</td>
		</tr>

		<tr>
			<td class="datos" align="left" width="150px">
				Mensualidad Actual:
			</td>
			<td align = "left">
		    	<html:text name="siafaForm" property="txtMensAct" styleId="txtMensAct" maxlength="15" title="MensAct" onblur="trimTextBox(this);" />
	        </td>
		</tr>
					
		<tr>
			<td class="datos" align="left" width="150px">
				Plazo Actual:
			</td>
	        <td align = "left">
		        <html:text name="siafaForm" property="txtPlazoAct" styleId="txtPlazoAct" maxlength="15" title="PlazoAct" onblur="trimTextBox(this);" />
	        </td>
		</tr>

		<tr>
			<td align="left" width="10%">
			 	<html:button property="consultar" value="Insertar Bitacora" styleClass="boton"  onclick="jsBitacora();"/>
			</td>
			<td align="left" width="10%">
			 	<html:button property="consultar" value="Actualizar Bitacora" styleClass="boton"  onclick="jsActBitacora();"/>
			</td>			
			<td align="left" width="10%">
			 	<html:button property="consultar" value="Consulta Bitacora" styleClass="boton"  onclick="jsConBit();"/>
			</td>
			<td align="left" width="10%">
			 	<html:button property="consultar" value="Eliminar Bitacora" styleClass="boton"  onclick="jsEliminaBit();"/>
			</td>
		</tr>
		
		<tr>
		
			<td align="left" width="5%">
				<display:table 
						   name="tablaBitacoraList" 
						   pagesize="30" 
						   id="row" 
						   class="EstiloFM" 
						   
						   sort="list" 
		            	   requestURI="/ReamortizacionDetalle.do" >

						    <display:column title="Id Bitacora" headerClass="hd11" style="text-align: center; Width:5%" sortable="true">
								   	<nested:write name="row" property="idBitacora" />
						    </display:column>
						    
						    <display:column title="Id Usuario" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="catUsuarios.idUsuario" />
						    </display:column>
						    
						    <display:column title="Numero Recibo" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="amortizaciones.id.numeroRecibo" />
						    </display:column>
						    
						    <display:column title="IdOper" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="amortizaciones.id.operaciones.idOper" />
						    </display:column>
						    
						    <display:column title="Mensualidad Anterior" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="mensualidadAnt" format="$###,##0.00"/>
						    </display:column>
						    
						    <display:column title="Plazo Anterior" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="plazoAnt" />
						    </display:column>
						    
						    <display:column title="Mensualidad Actual" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="mensualidad" format="$###,##0.00"/>
						    </display:column>
						    
						    <display:column title="Plazo Actual" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="plazo" />
						    </display:column>
						    
						    <display:column title="Fecha Creación" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="fechaCreacion" />
						    </display:column>
		


		
				</display:table>	
			</td>		
		
		</tr>
	
	</table>	
	
<!-- Poliza Seguros -->
<br/><br/>
	<table width="100%">
	
		<tr>
			<td align="left" class="SubTit" >
				Datos Poliza Seguros
			</td>
			<td><br/></td>
			<td align="left" class="SubTit" >
				Datos Relación Poliza Recibo
			</td>			
		</tr>					

		<tr>
			<td class="datos" align="left" width="150px">
				Id Poliza Seguros:
			</td>
		    <td align = "left">
		        <html:text name="siafaForm" property="txtIdPolizaSeguros" styleId="txtIdPolizaSeguros" maxlength="50" title="IdPolizaSeguros" onblur="trimTextBox(this);" />
		    </td>
		    
			<td class="datos" align="left" width="150px">
				Id Oper:
			</td>
		    <td align = "left">
		        <html:text name="siafaForm" property="txtIdOper" styleId="txtIdOper" maxlength="50" title="IdOper" onblur="trimTextBox(this);" />
		    </td>		    
		</tr>
				
		<tr>
			<td class="datos" align="left" width="150px">
				Id Cat Estatus Poliza:
			</td>
			<td align = "left">
				<html:text name="siafaForm" property="txtIdCatEstatusPoliza" styleId="txtIdCatEstatusPoliza" maxlength="50" title="IdCatEstatusPoliza" onblur="trimTextBox(this);" />
			</td>
			
			<td class="datos" align="left" width="150px">
				Número Recibo:
			</td>
		    <td align = "left">
		        <html:text name="siafaForm" property="txtNumeroReciboRel" styleId="txtNumeroReciboRel" maxlength="50" title="NumeroRecibo" onblur="trimTextBox(this);" />
		    </td>			
		</tr>

		<tr>
			<td><br/></td>
			<td><br/></td>
			<td class="datos" align="left" width="150px">
				Id Poliza Seguros:
			</td>
		    <td align = "left">
		        <html:text name="siafaForm" property="txtIdPolizaSegurosRel" styleId="txtIdPolizaSegurosRel" maxlength="50" title="IdPolizaSegurosRel" onblur="trimTextBox(this);" />
		    </td>			
		</tr>

		<tr>
			<td align="left" width="10%">
			 	<html:button property="consultar" value="Poliza Seguros" styleClass="boton"  onclick="jsUpdatePolizaSeguros();"/>
			</td>
			<td><br/></td>
			<td align="left" width="10%">
			 	<html:button property="consultar" value="Relacion Poliza Recibo" styleClass="boton"  onclick="jsInsertaPolizaRecibo();"/>
			</td>
			<td><br/></td>
		</tr>

		<tr>
		
			<td align="left" width="5%">
				<display:table 
						   name="tablaPolizaSegurosList" 
						   pagesize="30" 
						   id="row" 
						   class="EstiloFM" 
						   style="datosConFondo"
						   sort="list" 
		            	   requestURI="/ReamortizacionDetalle.do" >
		
						    <display:column title="Id Poliza Seguros" headerClass="hd11" style="text-align: center; Width:5%" sortable="true">
								   	<nested:write name="row" property="idPolizaSeguros" />
						    </display:column>
						    
						    <display:column title="Id Estatus Poliza" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="fmatfTCatEstatusPoliza.idEstatusPoliza" />
						    </display:column>
						    
						    <display:column title="Id Oper" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="operaciones.idOper" />
						    </display:column>
						    
						    <display:column title="Id Cotizacion Seguro" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="fmatfTCotizacionSeguro.idCotizacionSeguro" />
						    </display:column>
						    
						    <display:column title="Cat Tipo Seguro" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="fmatfTCatTipoSeguro.idTipoSeguro" />
						    </display:column>
						    
						    <display:column title="Cat Tipo Broker" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="fmatfTCatTipoBroker.idTipoBroker" />
						    </display:column>
						    
						    <display:column title="Poliza" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="poliza" />
						    </display:column>
						    
						    <display:column title="Fecha Aplicación" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="fechaAplicacion" />
						    </display:column>
						    
						    <display:column title="Fecha Creación" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="fechaCreacion" />
						    </display:column>
		
				</display:table>	
			</td>		
			<td><br/></td>
		
			<td align="left" width="5%">
				<display:table 
						   name="tablaRelReciboSeguroList" 
						   pagesize="30" 
						   id="row" 
						   class="EstiloFM" 
						   style="datosConFondo"
						   sort="list" 
		            	   requestURI="/ReamortizacionDetalle.do" >
		
						    <display:column title="Id Oper" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="id.idOper" />
						    </display:column>
						    
						    <display:column title="Numero Recibo" headerClass="hd11" style="text-align: center; Width:5%">
								   	<nested:write name="row" property="id.numeroRecibo" />
						    </display:column>
						    
						   	<display:column title="Id Poliza Seguros" headerClass="hd11" style="text-align: center; Width:5%" sortable="true">
								   	<nested:write name="row" property="id.idPolizaSeguros" />
						    </display:column>
						    
				</display:table>	
			</td>
		
			<td><br/></td>
		</tr>
	
	</table>


	<html:hidden   name="siafaForm" property="idProsOper"  styleId="idProsOper" />
	<html:hidden   name="siafaForm" property="subOp"       styleId="subOp" />
	<nested:hidden name="siafaForm" property="txtContrato" styleId="txtContrato"/>
	<nested:hidden name="siafaForm" property="txtRecibo" styleId="txtRecibo"/>
	<nested:hidden name="siafaForm" property="contrato" styleId="contrato"/>
	
	<nested:hidden name="siafaForm" property="op"          styleId="op"/>
	
	
</html:form>
