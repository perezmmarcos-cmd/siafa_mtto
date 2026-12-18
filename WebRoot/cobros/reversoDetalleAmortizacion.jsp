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
	
	function jsGuardar(){
		document.getElementById("op").value="consultar";
		document.getElementById("subOp").value="batchReversos";
		document.forms[0].submit();
	}
	
	function jsConsultarBitacora(){
		document.getElementById("op").value="consultar";
		document.getElementById("subOp").value="consultarBitacora";
		document.forms[0].submit();
	}	
	
	function jsMuestraError(idCargaArchivo, nombreArchivo){
		var url = "<%=request.getContextPath()%>/consultaErroresCargaArchivos.do?";
			url += "op=Listar";
        	url += "&idCargaArchivo=" + idCargaArchivo;
        	url +="&nombreArchivoEntrada=" + nombreArchivo;
  		window.open(url,"", "menubar=NO,resizable=NO,toolbar=NO,location=NO,width=600,height=550");
	
}	
	
</script>
<html:form method="POST" action="/ReversosDetalleAmortizacion" enctype="multipart/form-data">

	<table width="100%"> 
		<tr>
			<td align="center" class="TitPrinc" >
				Reverso Detalle Amortizacion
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
				Paso 3.- Guardar Reverso
			</td>
			<td align="left" width="10%">
		 		<html:button property="consultar" value="Reversar" styleClass="boton"  onclick="jsReversar();"/>
			</td>
		</tr>
	</table>
	
	
	<table  width="100%" border="0">
	<tr>
	
	<td align="left" width="55%">
	<display:table 
				   name="tablaAmortizacionActualList" 
				   pagesize="30" 
				   id="row" 
				   class="EstiloFM" 
				   style="datosConFondo" 
            	   requestURI="/ReversosDetalleAmortizacion.do" >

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
	<display:table 
				   name="simuladaList" 
				   pagesize="30" 
				   id="iter" 
				   class="EstiloFM" 
				   style="datosConFondo" 
            	   requestURI="/ReversosDetalleAmortizacion.do" >

				    <display:column title="Recibo" headerClass="hd11" style="text-align: center; Width:5%">
						   	<nested:write name="iter" property="id.numeroRecibo" />
				    </display:column>
				    
				    <display:column title="Insoluto" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="iter" property="insoluto" format="$###,##0.00"/>
				    </display:column>
				    
				    <display:column title="Amortizacion" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="iter" property="amortizacion" format="$###,##0.00"/>
				    </display:column>

				    <display:column title="Interes" headerClass="hd11" style="text-align: center; Width:10%">
							<nested:write name="iter" property="interes" format="$###,##0.00"/>
				    </display:column>

				    <display:column title="Iva" headerClass="hd11" style="text-align: center; Width:10%">
							<nested:write name="iter" property="iva" format="$###,##0.00"/>
				    </display:column>

				    <display:column title="Mensualidad" headerClass="hd11" style="text-align: center; Width:10%">
		              ${iter.amortizacion+iter.interes+iter.iva+iter.extra}
				    </display:column>	
				    
				    
	</display:table>	
	</td>	
	</tr>
	<tr>
	<td class="LabelRed">
		<nested:write name="siafaForm" property="mensajeExitoProceso"  />
	</td>
	</tr>
	</table>
	
	<table  width="100%">
		<tr>
			<td align="left" class="SubTit" >
				Carga Batch Reversos de Renovaciones de Seguros
			</td>
		</tr>	
	</table>
	
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
				<table width="650px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="datos" align="left" width="150px">
							Archivo:
						</td>
						<td align="left" width="500px" colspan="3">
							<html:file property="archivoReversos" styleId="archivoReversos" size="83" styleClass="datosTxtEntrada" /> 
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				<br/>
			</td>
		</tr>
		<tr>
			<td height="10" align="left" colspan="5"> 
				<table align="left" width="180px">
					<tr>
						<td>
							<html:link href="javaScript:jsGuardar()" styleClass="boton"	styleId="Agregar">
								<bean:message key="boton.procesar" />
							</html:link>
						</td>
						<td>
							<html:link href="javaScript:jsConsultarBitacora()" styleClass="boton"	styleId="Agregar">
								<bean:message key="boton.consultar" />
							</html:link>
						</td>
					</tr>
					
				</table>
			</td>
		</tr>
		
		
		<tr>
			<td height="50" align="left" colspan="5"> 
				<table align="left" width="180px">
					<tr>
					<td class="LabelRed">
						<nested:write name="siafaForm" property="mensajeExitoCarga"  />
			   		</td>    
					</tr>
				</table>
			</td>
		</tr>
		
		<tr>
		    <table width="980" align="center" border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td width="50" align="center"></td>
		            <td width="1200" class="datos" align="center">
		            
		                  <display:table
									    name="cargaArchivoList"
									    pagesize="10" 
									    id="identificador"
									    class="EstiloFM"
									    style="Width: 100%;"
									    requestURI="/ReversosDetalleAmortizacion.do"
									  	>	
									    <display:column title="Nombre Archivo" headerClass="hd11" style="text-align: center; Width:20%">
									    	<nested:write name="identificador" property="nombreArchivo" />
									    </display:column>
		
										<display:column title="Registros Correctos" headerClass="hd11" style="text-align: center; Width:10%">
									    	<nested:write name="identificador" property="registrosCorrectos" />
									    </display:column>
									    <display:column title="Registros Incorrectos" headerClass="hd11" style="text-align: center; Width:10%">
									    	<nested:write name="identificador" property="registrosIncorrectos" />
									    </display:column>
									    <display:column title="Fecha Creacion" headerClass="hd11" style="text-align: center; Width:10%">
									    	<nested:write name="identificador" property="fechaCreacion" />
									    </display:column>
									    <display:column title="Id" headerClass="hd11" style="text-align: center; Width:5%">							    	
									    	<a href="javaScript:jsMuestraError('${identificador.idCargaArchivo}','${identificador.nombreArchivo}')" >
											   		<nested:write name="identificador" property="idCargaArchivo"/>
										    </a>
									    </display:column>
									    <display:column title="Detalle" headerClass="hd11" style="text-align: center; Width:5%">
										    <html:link
												href="javaScript:jsMuestraError('${identificador.idCargaArchivo}','${identificador.nombreArchivo}')">
												<img src="./images/verde.gif" alt="Detalle"
													width="12px" height="12px" border="0" hspace="0"
													vspace="0" />
											</html:link>
										</display:column>
							</display:table>
		                </td>
		              </tr>
		      </table>		
		</tr>
			
	</table>	
	
	<html:hidden   name="siafaForm" property="idProsOper"  styleId="idProsOper" />
	<html:hidden   name="siafaForm" property="subOp"       styleId="subOp" />
	<nested:hidden name="siafaForm" property="txtContrato" styleId="txtContrato"/>
	<nested:hidden name="siafaForm" property="contrato" styleId="contrato"/>
	
	<nested:hidden name="siafaForm" property="op"          styleId="op"/>
	
	
</html:form>
