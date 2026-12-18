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
	if (!manipulaObj("tipoCartera,periodo",document.siafaForm, "V")) {
		
		 var periodo = document.getElementById('periodo').value; 
		 var tipoCartera = document.getElementById('tipoCartera').value;
		 
		 credito.existeEprcEnPeriodo(tipoCartera, periodo,
    		function(data) {
    			if (data) { 
					if(!confirm('El calculo de la EPRC ya se encuentra registrado, ¿desea reemplazarlo?.' )) {
						return;
					}
    			} 
    			var uri='<%=request.getContextPath()%>/regulatorios/eprcCarga.do?';
    			uri= uri + 'op=init'
    			uri= uri + '&tipoCartera=' + tipoCartera;
    			uri= uri + '&periodo=' + periodo;
    			linkNuevo(uri);
    			windNuevo.show();	
 			}
		 );
	}
}

function jsInitCalculo() {
	if (!manipulaObj("tipoCartera,periodo",document.siafaForm, "V")) {
		
		 var tipoCartera = document.getElementById('tipoCartera').value;
		 credito.existeEprcEnPeriodoActivo(tipoCartera,
    		function(data) {
    			if (data) {
					if(!confirm('El calculo de la EPRC ya se encuentra registrado, ¿desea reemplazarlo?.' )) {
						return;
					}
    			}   
    			document.getElementById('op').value = 'guardar';
    			mostrarMascara();
				document.siafaForm.submit();
 			}
		 );
		 
	}
}

function jsConsultar() {
	document.getElementById('op').value = 'consultar';
	if(document.getElementById('propietario').value == 1){
		document.getElementById('subOp').value = 'ipafinan';
		mostrarMascara();
		document.siafaForm.submit();
	}else if(document.getElementById('propietario').value == 2){
		document.getElementById('subOp').value = 'ipacibco';
		mostrarMascara();
		document.siafaForm.submit();
	}else if(document.getElementById('propietario').value == 5){
		document.getElementById('subOp').value = 'cibcob';
		mostrarMascara();
		document.siafaForm.submit();
	}else if(document.getElementById('propietario').value == 6) {
		document.getElementById('subOp').value = 'finanb';
		mostrarMascara();
		document.siafaForm.submit();
	}else if(document.getElementById('propietario').value == 3) {
		document.getElementById('subOp').value = 'standard';
		mostrarMascara();
		document.siafaForm.submit();
	}else if(document.getElementById('propietario').value == 4) {
		document.getElementById('subOp').value = 'ipanema24';
		mostrarMascara();
		document.siafaForm.submit();
	}else{
		alert("Favor de seleccionar un propietario");
	}
	
}

function jsGenerar(){
	var periodo = document.getElementById('periodo').value; 
	var tipoCartera = document.getElementById('tipoCartera').value;
	
	if(periodo != "" && tipoCartera != ""){
		document.getElementById('op').value = 'generarArchivo';
		document.getElementById('subOp').value = 'eprc';
		document.siafaForm.submit();
	}else{
		alert("Campo requerido");
	}
}

function jsGenerarPrevio(){
	var periodo = document.getElementById('periodo').value; 
	var tipoCartera = document.getElementById('tipoCartera').value;
	
	if(periodo != "" && tipoCartera != ""){
		document.getElementById('op').value = 'generarArchivo';
		document.getElementById('subOp').value = 'previo';
		document.siafaForm.submit();
	}else{
		alert("Campo requerido");
	}
}

function jsLimpiar() {
	document.getElementById('tipoCartera').value = null;
	document.getElementById('periodo').value = null;
	document.getElementById('propietario').value = null;
}
</script>

</head>
<html:form method="POST" action="/regulatorios/eprc" enctype="multipart/form-data">
<table width="100%" align="right" border="0" cellspacing="0" cellpadding="0">
<tr>
	<td>
		<table width="98%" align="right" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td class="SubTit" align="left">
						Estimación Preventiva para Riesgo Crediticio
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
						<td align="left" colspan="2">
							<table border="0" align="center" cellspacing="5" cellpadding="5">
								<tr>
									<td align="right" width="100px">
										Propietario:
									</td>
									<td align="left" width="150px">
										<html:select name="siafaForm" property="propietario" styleId="propietario" styleClass="input-upper">
											<html:option key="seleccionar" value=""></html:option>
											<html:optionsCollection name="siafaForm" property="propietariosList" label="descripcion" value="clave"/>
										</html:select>
									</td>
									<td align="right" width="100px">
										Tipo Cartera:
									</td>
									<td align="left" width="150px">
										<html:select name="siafaForm" property="tipoCartera" styleId="tipoCartera" styleClass="input-upper">
											<html:option key="seleccionar" value=""></html:option>
											<html:optionsCollection name="siafaForm" property="carterasList" label="descripcion" value="clave"/>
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
					  		<html:link  href="javaScript:jsInitCalculo()" styleClass="boton" 
								styleId="CalcularLnk">
								<bean:message key="boton.calcular" />
							</html:link>
					  		<html:link  href="javaScript:jsInitCarga()" styleClass="boton" 
								styleId="CargarLnk">
								<bean:message key="boton.cargaArchivo" />
							</html:link>
					  	</td>
						 <td align="center">
							<html:link href="javaScript:jsConsultar()" styleClass="boton"
								styleId="ConsultarLnk">
								<bean:message key="boton.consultar" />
							</html:link>
							<html:link href="javaScript:jsGenerar()" styleClass="boton"
								styleId="GenerarLnk">
								<bean:message key="boton.reporte" />
							</html:link>
							<!-- 
							<html:link href="javaScript:jsGenerarPrevio()" styleClass="boton" styleId="GenerarLnk">
								Rpt previo
							</html:link>								
							 -->
							<html:link href="javaScript:jsLimpiar()" styleClass="boton"
								styleId="limpiarBtn">
								<bean:message key="boton.limpiar" />
							</html:link>
						  	  <!-- html:button property="btnCrg" value="Carga EPRC" styleClass="boton" onclick="jsCargaEstimativa()"/-->  
						  </td>
					  </tr>
				</table>
			</td>
		</tr>
		<tr>
			<td height="25px">
			</td>
		</tr>
		<tr>
			<td  align="center">
					<display:table uid="cargaEPRC" id="periodo"  
								name="siafaForm.resumenReservasList"    
								length="15" 								
								class="EstiloFM"  style="Width: 600px;"
								excludedParams="*" 
								requestURI="/CargaEPRC.do">			
							    <display:column title="Periodo" headerClass="hd11" style="Width:75px; text-align: center;">
							    	<nested:write name="periodo" property="id.idPeriodo" />
							    </display:column>
							    <display:column title="Tipo Cartera" headerClass="hd11" style="text-align: center; Width:90px">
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
							    <display:column title="Saldo Cartera" headerClass="hd11" style="text-align: right; Width:110px">
							    	<logic:present name="periodo" property="cartera">
							    		<nested:write name="periodo" property="cartera" format="$###,##0.00" />
							    	</logic:present>
							    	<logic:notPresent name="periodo" property="cartera">
							    		$ 0.00
							    	</logic:notPresent>
							    </display:column>
							    <display:column title="Reservas" headerClass="hd11" style="text-align: right; Width:110px">
							    	<logic:present name="periodo" property="reservas">
							    		<nested:write name="periodo" property="reservas" format="$###,##0.00" />
							    	</logic:present>
							    	<logic:notPresent name="periodo" property="reservas">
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
