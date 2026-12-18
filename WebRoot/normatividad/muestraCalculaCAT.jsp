<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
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
  		<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
  		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
  		<script type="text/javascript">
  
		function jsVerificarF5(){
		var tecla=window.event.keyCode;
		if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
		}
		}
		  
		function jsSubmit(){
			
			if(document.getElementById("txtMonto").value == "" || document.getElementById("txtTasa").value == "" || document.getElementById("txtMeses").value == ""){
				alert("Es necesario llenar los campos con (*)");
				return false;
			}
			else{
				document.getElementById("op").value="calcular";
				mostrarMascara();
				document.forms[0].submit();
			}
		}
		
		function jsSubmitTasa() {
			document.getElementById("op").value="calcularPromedio";
			mostrarMascara();
			document.forms[0].submit();	
		}
		function jsSubmitGuardar() {
			document.getElementById("op").value="guardar";
			mostrarMascara();
			document.forms[0].submit();	
		}
		
		function jsSubmitExcel(){
			document.getElementById("op").value="generaExcel";			
			document.forms[0].submit();	
		}
		
		function checkIt(evt) {
		    evt = (evt) ? evt : window.event
		    var charCode = (evt.which) ? evt.which : evt.keyCode
		    if (charCode > 31 && (charCode < 48 || charCode > 57)) {
		        return false
		    }
		    return true
		}
		
		function validarTasa() { 
		  var m = document.getElementById("txtTasa").value;
		  var expreg = /^(\d{1}\.)?(\d+\.?)+(,\d{2})?$/;
		  
		  if(expreg.test(m)){
		  }
			//alert("La tasa es correcta"); 
		  else {
		    alert("La tasa es incorrecta");
		    document.getElementById("txtTasa").value = "";
		  }
		}
		  
		function validarMonto() { 
		  var m = document.getElementById("txtMonto").value;
		  var expreg = /^(\d{1}\.)?(\d+\.?)+(,\d{2})?$/;
		  
		  if(expreg.test(m)){
		  }
			//alert("La tasa es correcta"); 
		  else {
		    alert("El monto es incorrecto");
		    document.getElementById("txtMonto").value = "";
		  }  
		} 

  		</script>
	</head>
	<body onKeyDown="javascript:jsVerificarF5()" onload="javascript:iniciaMascara();"> 
		<div id="divMascara" style="width:100%; height:100%;position: absolute; top:0; left:0;text-align:center;opacity:0.5;filter:alpha(opacity=50); background-color: #000000;">
			<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<td valign="middle" align="center">
						<table border="0" cellpadding="0" cellspacing="0">
							<tr><td><img src="<%=request.getContextPath()%>/images/Ventana_procesando.gif"></td></tr>
							<tr><td align="left"><font class="textSub">Cargando página...</font></td></tr>
						</table>
					</td>
				</tr>
			</table>
		</div>
  		<html:form method="POST" action="/MuestraCalculoCat">
    		<table width="100%"   height="50% "border="0" align="center" cellpadding="0" cellspacing="0">
      			<tr class="pestana" align="center">
      				<td width="100%">
        				<table width="100%">
          					<tr>
            					<td colspan="4" align="center" class="TitPrinc">Cálculo CAT<br></td>
          					</tr>          
        				</table>
      				</td>
    			</tr>
    			<tr>
					<td class="Estilo3">
						<logic:messagesPresent>
							<html:messages id="error">
								<bean:write name="error" />
							</html:messages>
						</logic:messagesPresent>
					</td>
				</tr>
				<tr>
					<td class="mensaje">
						<logic:messagesPresent message="true">
							<html:messages id="message" message="true">
								<bean:write name="message" />
							</html:messages>
						</logic:messagesPresent>
					</td>
				</tr>
      			<tr>
        			<td>
          				<table width="90%" border="0" class="GridItem" align="center">
            				<tr>
              					<td width="80%">&nbsp;</td>
            				</tr>
            				<tr>
      		  					<td width="80%" colspan="2" class="SubTit">Calculadora de CAT</td>
    						</tr>
            				<tr>
              					<td width="50%">
                					<table width="50%"  border="0" align="center" cellpadding="0" cellspacing="0">      		      
                  						<tr>
        		    						<td width="50%" class="datos" align="right">
												Monto a Financiar*
        		    						</td>
        		    						<td width="50%" class="datos">
												<html:text property="txtMonto" size="20" maxlength="20" onblur="validarMonto(event)" styleClass="datosTxtEntrada" />
        		    						</td>
      			  						</tr>
      			  						<tr>
        		    						<td width="50%" class="datos" align="right">
												Tasa Promedio*
        		    						</td>
        		    						<td width="50%" class="datos">
												<html:text property="txtTasa" size="5" maxlength="5" onblur="validarTasa(event)" styleClass="datosTxtEntrada" />
        		    						</td>
      			  						</tr>
      			  						<tr>
        		    						<td width="50%" class="datos" align="right">
												Total de meses*
        		    						</td>
        		    						<td width="50%" class="datos">
												<html:text property="txtMeses" size="5" maxlength="3" onkeypress="return checkIt(event)" styleClass="datosTxtEntrada" />
        		    						</td>
      			  						</tr>
                  						<tr>
        		    						<td width="50%" class="datos" align="right">
												Mensualidad
        		    						</td>
        		    						<td width="50%" class="datos">
												<html:text property="txtMensualidad" size="20" maxlength="20" styleClass="datosTxtEntrada" readonly="true" />
        		    						</td>
      			  						</tr>
                  						<tr>
        		    						<td width="50%" class="datos" align="right">
												CAT
        		    						</td>
        		    						<td width="50%" class="datos">
												<html:text property="txtCat" size="20" maxlength="13" styleClass="datosTxtEntrada" readonly="true" />
        		    						</td>
      			  						</tr>
    								</table>
              					</td>
              					<td align="center">
  	  								<a href="#" type="button" class="boton" id="btnConsultar" onclick="jsSubmit()" >Calcular</a>&nbsp;
  	  							</td>
            				</tr>       
          				</table>
        			</td>
				</tr>
				<tr height="20px"><td></td></tr>
				<tr>
					<td align="center">
						<table width="90%" align="center" cellpadding="2px">
							<tr>
								<td width="49%" class="SubTit" colspan="2">Calculo CAT Promedio Ponderado</td>
								<td width="2%" > </td>
	  							<td width="49%" class="SubTit">Historico</td>
							</tr>
						</table>
					</td>
				</tr>
				<tr height="10px"><td></td></tr>
				<tr>
					<td align="center">
						<table width="90%" align="center" >
							<tr>
						    	<td align="center" width="50%">
									<table width="90%">
									<!-- 
    									<tr>    	
    										<td align="center">
												<table width="100%">
													<tr>
														<td align="right" width="50%" class="datos3a">
			    											Cat Promedio:
			    										</td>
			    										<td align="left" width="50%" class="datos">
			    											<bean:write name="frmCalculaCat" property="catPromedio"/>
			    										</td>
													</tr>
													<tr>
														<td align="right" width="50%" class="datos3a">
			    											Tasa Promedio:
			    										</td>
			    										<td align="left" width="50%" class="datos">
			    											<bean:write name="frmCalculaCat" property="tasaPromedio"/>
			    										</td>
													</tr> 
												</table>    											
    										</td>								
    									</tr>
    									-->
    									<tr>    	
    										<td align="center">
												<table width="100%">
													<tr>
														<td align="right" width="50%" class="datos3a">
			    											Cat Promedio Consumo:
			    										</td>
			    										<td align="left" width="50%" class="datos">
			    											<bean:write name="frmCalculaCat" property="catPromedioConsumo"/>
			    										</td>
													</tr>
													<tr>
														<td align="right" width="50%" class="datos3a">
			    											Cat Promedio Comercial:
			    										</td>
			    										<td align="left" width="50%" class="datos">
			    											<bean:write name="frmCalculaCat" property="catPromedioComercial"/>
			    										</td>
													</tr> 
												</table>    											
    										</td>								
    									</tr>
    									
    									<tr>    	
    										<td align="center">
												<table width="100%">
													<tr>
														<td align="right" width="50%" class="datos3a">
			    											Tasa Promedio Consumo:
			    										</td>
			    										<td align="left" width="50%" class="datos">
			    											<bean:write name="frmCalculaCat" property="tasaPromedioConsumo"/>
			    										</td>
													</tr>
													<tr>
														<td align="right" width="50%" class="datos3a">
			    											Tasa Promedio Comercial:
			    										</td>
			    										<td align="left" width="50%" class="datos">
			    											<bean:write name="frmCalculaCat" property="tasaPromedioComercial"/>
			    										</td>
													</tr> 
												</table>    											
    										</td>								
    									</tr>
    									
    									<tr>    	
    										<td align="center">
												<table width="100%">
													<tr>
														<td align="right" width="50%" class="datos3a">
			    											Numero Contratos Consumo:
			    										</td>
			    										<td align="left" width="50%" class="datos">
			    											<bean:write name="frmCalculaCat" property="numeroContratosConsumo"/>
			    										</td>
													</tr>
													<tr>
														<td align="right" width="50%" class="datos3a">
			    											Numero Contratos Comercial:
			    										</td>
			    										<td align="left" width="50%" class="datos">
			    											<bean:write name="frmCalculaCat" property="numeroContratosComercial"/>
			    										</td>
													</tr> 
												</table>    											
    										</td>								
    									</tr>
    									
    									
    								  <tr>    	
    										<td align="center">
												<table width="100%">
													<tr>
														<td align="right" width="50%" class="datos3a">
			    											Cat Ponderado Consumo:
			    										</td>
			    										<td align="left" width="50%" class="datos">
			    											<bean:write name="frmCalculaCat" property="catPonderadoConsumo"/>
			    										</td>
													</tr>
													<tr>
														<td align="right" width="50%" class="datos3a">
			    											Cat Ponderado Comercial:
			    										</td>
			    										<td align="left" width="50%" class="datos">
			    											<bean:write name="frmCalculaCat" property="catPonderadoComercial"/>
			    										</td>
													</tr> 
												</table>    											
    										</td>								
    									</tr>
    									
    									
    									
    									<tr height="20px"><td /></tr>
										<tr>										
									      <td align="center" >
									      		<table width="100%">
													<tr>
														<td align="right">
			    											<html:button property="btnSearch" value="Calcular" styleClass="boton" onclick="jsSubmitTasa();"/>
			    										</td>
			    										<td align="center">
			    											<html:button property="btnSearch" value="Guardar" styleClass="boton" onclick="jsSubmitGuardar();"/>
			    										</td>
			    										<td align="left">
			    											<html:button property="btnEnviar" value="Exportar" styleClass="boton" onclick="jsSubmitExcel()"/>
			    										</td>
													</tr>
												</table>    
									      </td>
									    </tr>
									</table>							
								</td>
								<!-- 
								<td align="center" width="40%">
								  		<display:table name="frmCalculaCat.lstTasas" pagesize="5" id="row" class="EstiloFM" style="datosConFondo"
											requestURI="MuestraCalculoCat.do" style="Width:400px; text-align: center;">
											<display:column property="mes"  title="Mes" style="Width:30px; text-align: center;"/>
											<display:column property="anio" title="Año" style="Width:30px; text-align: center;"/>
										    <display:column property="catPromedio" title="CAT Promedio" style="Width:30px; text-align: center;" >%</display:column>
										    <display:column property="tasa" title="Tasa Promedio" style="Width:30px; text-align: center;" >%</display:column>
										</display:table>
								</td>	
								-->
							</tr>							
						</table>
					</td>
				</tr>
				
				<tr>
				<td align="center" width="90%" class="LabelRed">
					<bean:write name="frmCalculaCat" property="mensajePeriodoNoValido"/>
				</td>
				</tr>
				<tr>
								<td align="center" width="90%">
								  		<display:table name="frmCalculaCat.fmatfTControlCatPonderadoList" pagesize="5" id="row" class="EstiloFM" style="datosConFondo"
											requestURI="MuestraCalculoCat.do" style="Width:900px; text-align: center;">
											<display:column property="idControlCatPonderado"     title="ID" 			    style="Width:20px; text-align: center;"/>

											<display:column property="catPromedioConsumo"        title="Cat Prom Consumo"     style="Width:20px; text-align: center;">%</display:column>
											<display:column property="catPromedioComercial"      title="Cat Prom Comercial"   style="Width:20px; text-align: center;">%</display:column>

										    <display:column property="tasaPromedioConsumo"       title="Tasa Prom Consumo"    style="Width:20px; text-align: center;" >%</display:column>
										    <display:column property="tasaPromedioComercial"     title="Tasa Prom Comercial"  style="Width:20px; text-align: center;" >%</display:column>

										    <display:column property="numeroContratosConsumo"    title="Num Contratos Consumo"   style="Width:20px; text-align: center;" ></display:column>
										    <display:column property="numeroContratosComercial"  title="Num Contratos Comercial" style="Width:20px; text-align: center;"></display:column>

											<display:column property="catPonderadoConsumo"       title="Cat Pond Consumo"   style="Width:20px; text-align: center;">%</display:column>
										    <display:column property="catPonderadoComercial"     title="Cat Pond Comercial" style="Width:20px; text-align: center;" >%</display:column>

											<display:column property="fecha"                     title="fecha"           	  style="Width:50px; text-align: center;"  />
											<display:column property="periodo"                   title="Periodo"           	  style="Width:50px; text-align: center;"  />
										</display:table>
								</td>					
				</tr>
						
			</table>   
			<nested:hidden name="frmCalculaCat" property="op" styleId="op" />
			<nested:hidden name="frmCalculaCat" property="tasaPromedio" styleId="tasaPromedio" />
			<nested:hidden name="frmCalculaCat" property="catPromedio" styleId="catPromedio" />
			
			<nested:hidden name="frmCalculaCat" property="catPromedioConsumo"       styleId="catPromedioConsumo" />
			<nested:hidden name="frmCalculaCat" property="catPromedioComercial"     styleId="catPromedioComercial" />
			<nested:hidden name="frmCalculaCat" property="tasaPromedioConsumo"      styleId="tasaPromedioConsumo" />
			<nested:hidden name="frmCalculaCat" property="tasaPromedioComercial"    styleId="tasaPromedioComercial" />
			<nested:hidden name="frmCalculaCat" property="numeroContratosConsumo"   styleId="numeroContratosConsumo" />
			<nested:hidden name="frmCalculaCat" property="numeroContratosComercial" styleId="numeroContratosComercial" />
			<nested:hidden name="frmCalculaCat" property="catPonderadoConsumo"      styleId="catPonderadoConsumo" />
			<nested:hidden name="frmCalculaCat" property="catPonderadoComercial"    styleId="catPonderadoComercial" />
			
			
		</html:form>
	</body>
</html:html>