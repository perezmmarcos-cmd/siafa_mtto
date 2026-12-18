<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

 	
<script type="text/javascript">

var windNuevo;

function jsCloseNuevo(){
	windNuevo.hide();	
}	

function linkNuevo(uri) {
	
	if(!windNuevo){
		windNuevo=generateNuevo(uri);
	}
	else if(windNuevo) { 
		var iframe = Ext.get('windNuevo');				  		 	
            iframe.dom.src =uri;
	}
}

function generateNuevo(url) {
	return new Ext.Window({
            applyTo     : 'divEdicion',
            layout      : 'fit',
            width       : 800,
            height      : 400,
            y			: 10,
            closable	: true,
            closeAction: 'hide',
            plain       : true,
            modal		: true,
            draggable	: false,
            expandOnShow  : true,
            html: '<iFrame src="'+url+'" name="windNuevo" id="windNuevo" style="width: 800px; height: 400px;" frameborder="0"></iFrame>'
        });
}

function jsInitCarga() {
	if (!manipulaObj("idPropietario,periodo",document.siafaForm, "V")) {
		
		 var periodo = document.getElementById('periodo').value; 
		 var idPropietario = document.getElementById('idPropietario').value;
		 
		 credito.existeCobranzaEnPeriodo(idPropietario, periodo,
    		function(data) {
    			if (data) { 
					if(!confirm('La separación de la cobranza ya se encuentra registrada, ¿desea reemplazarlo?.' )) {
						return;
					}
    			} 
    			var uri='<%=request.getContextPath()%>/credito/separacionCobranzaCarga.do?';
    			uri= uri + 'op=init'
    			uri= uri + '&idPropietario=' + idPropietario;
    			uri= uri + '&periodo=' + periodo;
    			linkNuevo(uri);
    			windNuevo.show();	
 			}
		 );
	}
}
function CalcularCobranza() {
	if (!manipulaObj("idPropietario,periodo",document.siafaForm, "V")) {
		
		 var periodo = document.getElementById('periodo').value; 
		 var idPropietario = document.getElementById('idPropietario').value;
		 
		 credito.existeCobranzaEnPeriodoNvo(idPropietario, periodo,'REPORTE_COBRANZA_NUEVO',
   		function(data) {
   			if (data) { 
					if(!confirm('La separación de la cobranza ya se genero, ¿desea reemplazarlo?.' )) {
						return;
					}
   			} 
   			document.getElementById('op').value = 'guardar';
   			document.getElementById('subOp').value = 'CalcularCobranza';
   			document.siafaForm.submit();
   			iniciaMascara();
			}
		 );
	}
}
function jsActRPTCobranza(subOp) {
	if (!manipulaObj("idPropietario,periodo",document.siafaForm, "V")) {
		
		 var periodo = document.getElementById('periodo').value; 
		 var idPropietario = document.getElementById('idPropietario').value;
		 
		 credito.existeCobranzaEnPeriodoNvo(idPropietario, periodo,'REPORTE_COBRANZA_ANT',
   		function(data) {
   			if (data) { 
					if(!confirm('La separación de la cobranza ya se genero, ¿desea reemplazarlo?.' )) {
						return;
					}
   			} 
   			document.getElementById('op').value = 'guardar';
   			document.getElementById('subOp').value = 'actualizaCobranza';
   			document.siafaForm.submit();
   			iniciaMascara();
			}
		 );
	}
}
function jsConsultar() {
	document.getElementById('op').value = 'consultar';
	document.getElementById('subOp').value = '';
	document.siafaForm.submit();
	iniciaMascara();
}
function jsCalcular() {
	if (!manipulaObj("idPropietario,periodo",document.siafaForm, "V")) {
		document.getElementById('op').value = 'consultar';
		document.getElementById('subOp').value = 'calcular';
		document.siafaForm.submit();
		iniciaMascara();
	}
}
// function jsGeneraRep() {
// 	if (!manipulaObj("idPropietario,periodo",document.siafaForm, "V")) {
// 		document.getElementById('op').value = 'generarArchivo';
// 		document.getElementById('subOp').value = 'repCobranza';
// 		document.siafaForm.submit();
// 		iniciaMascara();	
// 	}
	
// }

function jsReporte(subOp) {
	if (!manipulaObj("idPropietario,periodo",document.siafaForm, "V")) {
		document.getElementById('op').value = 'generarArchivo';
		document.getElementById('subOp').value = subOp;
		document.siafaForm.submit();
	}
}

function jsLimpiar() {
	
	document.getElementById('idPropietario').value = null;
	document.getElementById('tipoCartera').value = null;
	document.getElementById('periodo').value = null;
}
</script>

</head>
<html:form method="POST" action="/credito/separacionCobranza" enctype="multipart/form-data">
<table width="100%" align="right" border="0" cellspacing="0" cellpadding="0">
<tr>
<td>
	<table width="98%" align="right" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td class="SubTit" align="left">
					Separación Cobranza
			</td>
		</tr>
		<tr>
			<td height="20px">
			</td>
		</tr>
	</table>
</td>
</tr>
<tr>
<td>
	<table width="98%" align="right" border="0" cellspacing="0" cellpadding="0">		
		<tr>
			<td align="center">
				<table width="60%" border="0" align="center">	
					<tr>
						<td height="25px" colspan="2">
						</td>
					  </tr>		
					 <tr>
						<td align="left" colspan="3">
							<table border="0" align="center" cellspacing="5" cellpadding="5">
								<tr>
									<td align="right" width="100px">
										Propietario:
									</td>
									<td align="left">
										<html:select name="siafaForm" property="idPropietario" styleId="idPropietario" size="30px" styleClass="input-upper">
											<html:option value="" key="seleccionar" />
											<html:optionsCollection property="propietariosList" label="descripcion" value="clave" />
										</html:select>
									</td>
									<td align="right" width="100px">
										Periodo:
									</td>
									<td align="left">
										<html:select name="siafaForm" property="periodo" styleId="periodo" styleClass="input-upper">
											<html:option key="seleccionar" value=""></html:option>
											<html:optionsCollection name="siafaForm" property="periodosList" label="descripcion" value="clave" />
										</html:select>
									</td>
									<td width="10%" align="right">Completo?
										<html:checkbox  property="chkCompleto" styleId="chkCompleto" value="S" ></html:checkbox>
									</td>
								</tr>
							</table>
						</td>
				      </tr>	
					  <tr>
						<td height="25px" colspan="2">
						</td>
					  </tr>		
					  <tr>
						<td align="center">
					  		<html:link  href="javaScript:CalcularCobranza()" styleClass="boton" 
								styleId="CargarLnk">
								<bean:message key="boton.calcular" />
							</html:link>
					  	</td>
					  	<td align="center">
					  		<html:link  href="javaScript:jsReporte('repCobranza')" styleClass="boton" 
								styleId="CargarLnk">
								<bean:message key="boton.reporte.nvoCob" />
							</html:link>
					  	</td>
					  	 <td align="center">
						  	<html:link href="javaScript:jsReporte('SeparacionCoranzaBase')" styleClass="boton"
								styleId="ReporteBtn">
								<bean:message key="boton.reporteBase" />
							</html:link>
						  </td>
					  </tr>			      				      
					  <tr>
					  <td align="center">
					  		<html:link  href="javaScript:jsActRPTCobranza()" styleClass="boton" 
 								styleId="CargarLnk">Act. Cobranza 
 							</html:link> 
					  	</td>
<!-- 					  	<td align="center"> -->
<%-- 					  		<html:link  href="javaScript:jsInitCarga()" styleClass="boton"  --%>
<%--  								styleId="CargarLnk">  --%>
<%--  								<bean:message key="boton.cargaArchivo" /> --%>
<%--  							</html:link>  --%>
<!-- 					  	</td> -->
						 <td align="center">
						<html:link href="javaScript:jsReporte('SeparacionCoranza')" styleClass="boton"
								styleId="ReporteBaseBtn">
								<bean:message key="boton.reporte2" />
							</html:link>
<%-- 						  	<html:button property="btnCrg" value="Reporte" styleClass="boton" onclick="jsCargaEstimativa()"/>   --%>
						  </td>
						  <td align="center">
					  		<html:link  href="javaScript:jsReporte('GeneracionPolizas')" styleClass="boton" 
  								styleId="CargarLnk">Gen. Polizas  
  							</html:link> 
					  		</td>
						 
					  </tr>
<!-- 					  <tr> -->
<!-- 					   <td align="center"></td> -->
<!-- 					    <td align="center"> -->
<%-- 					    <html:link href="javaScript:jsConsultar()" styleClass="boton" --%>
<%-- 								styleId="ConsultarLnk"> --%>
<%-- 								<bean:message key="boton.consultar" /> --%>
<%-- 							</html:link> --%>
							
							
<%-- 							<html:link href="javaScript:jsLimpiar()" styleClass="boton" --%>
<%-- 								styleId="limpiarBtn"> --%>
<%-- 								<bean:message key="boton.limpiar" /> --%>
<%-- 							</html:link> --%>
<!-- 					    </td> -->
<!-- 					     <td align="center"></td> -->
<!-- 					  </tr> -->
					  
				</table>
			</td>
		</tr>
		<tr>
			<td height="25px">
			</td>
		</tr>
		<tr>
			<td  align="center">
					<display:table uid="cargaCobranza" id="periodo"  
								name="siafaForm.resumenCobranzaList"    
								length="15" 								
								class="EstiloFM"  style="Width: 600px;"
								excludedParams="*" 
								requestURI="/credito/separacionCobranza.do">			
							    <display:column title="Periodo" headerClass="hd11" style="Width:75px; text-align: center;">
							    	<nested:write name="periodo" property="id.periodo" />
							    </display:column>
							    <display:column title="Propietario" headerClass="hd11" style="text-align: center; Width:110px">
							    	<nested:write name="periodo" property="id.propietario" />
							    </display:column>							    
							    <display:column title="Tipo Cartera" headerClass="hd11" style="text-align: center; Width:110px">
							    	<nested:write name="periodo" property="id.tipoCartera" />
							    </display:column>
							    <display:column title="Número de Creditos" headerClass="hd11" style="text-align: center; Width:90px">
							    	<logic:present name="periodo" property="numContratos">
							    		<nested:write name="periodo" property="numContratos" format="###,##0" />
							    	</logic:present>
							    	<logic:notPresent name="periodo" property="numContratos">
							    		0
							    	</logic:notPresent>
							    </display:column>
							    <display:column title="Capital" headerClass="hd11" style="text-align: right; Width:110px">
							    	<logic:present name="periodo" property="capital">
							    		<nested:write name="periodo" property="capital" format="$###,##0.00" />
							    	</logic:present>
							    	<logic:notPresent name="periodo" property="capital">
							    		$ 0.00
							    	</logic:notPresent>
							    </display:column>
							    <display:column title="Interes" headerClass="hd11" style="text-align: right; Width:110px">
							    	<logic:present name="periodo" property="interes">
							    		<nested:write name="periodo" property="interes" format="$###,##0.00" />
							    	</logic:present>
							    	<logic:notPresent name="periodo" property="interes">
							    		$ 0.00
							    	</logic:notPresent>
							    </display:column>
							    <display:column title="Cartera" headerClass="hd11" style="text-align: right; Width:110px">
							    	<logic:present name="periodo" property="cartera">
							    		<nested:write name="periodo" property="cartera" format="$###,##0.00" />
							    	</logic:present>
							    	<logic:notPresent name="periodo" property="cartera">
							    		$ 0.00
							    	</logic:notPresent>
							    </display:column>							    
                  			</display:table>
			</td>
		</tr>
	 </table>
</td>
</tr>	 
	<nested:hidden name="siafaForm" property="op" styleId="op" />
	<nested:hidden name="siafaForm" property="subOp" styleId="subOp" />	
</html:form>
