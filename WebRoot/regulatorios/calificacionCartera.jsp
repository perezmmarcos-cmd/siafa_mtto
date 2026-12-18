<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>


<script>
	
var windNuevo;
	
	function jsCloseNuevo(){
		windNuevo.hide();	
	}	
	
	function linkNuevo(uri) {
		
		if(!windNuevo){
			windNuevo=generateNuevo(uri);
		}
		else if(windNuevo){ 
			var iframe = Ext.get('windNuevo');				  		 	
	            iframe.dom.src =uri;
		}
	}
	
	function generateNuevo(url) {
		return new Ext.Window({
	            applyTo     : 'divEdicion',
	            layout      : 'fit',
	            width       : 800,
	            height      : 350,
	            y			: 10,
	            closable	: true,
	            closeAction: 'hide',
	            plain       : true,
	            modal		: true,
	            draggable	: false,
	            expandOnShow  : true,
	            html: '<iFrame src="'+url+'" name="windNuevo" id="windNuevo" style="width: 800px; height: 350px;" frameborder="0"></iFrame>'
	        });
	}
	
	function jsInitCarga() {
		
		if (!manipulaObj("cboPeriodo,comboCartera",document.siafaForm, "V")) {
		
			var cboPeriodo = document.getElementById('cboPeriodo').value;
			var comboCartera = document.getElementById('comboCartera').value;
			var propietario = document.getElementById('propietario').value;
			
			credito.existeCalificacionEnPeriodo(comboCartera, cboPeriodo, propietario,
	    		function(data) {
	    			if (data) { 
						if(!confirm('La calificación ya se encuentra registrada, ¿desea reemplazarlo?.' )) {
							return;
						}
	    			} 
					var uri='<%=request.getContextPath()%>/calificacionCarteraCarga.do?';
					uri= uri + 'op=init'
					uri= uri + '&cboPeriodo=' + cboPeriodo;
					uri= uri + '&comboCartera=' + comboCartera;
					uri= uri + '&propietario=' + propietario;
					linkNuevo(uri);
					windNuevo.show();
				}
			 );
		}
	}
	
	function jsConsultar() {
		document.getElementById('op').value = 'consultar';
		document.forms[0].submit();
	}
	
	function jsEliminarTodos() {
		document.getElementById('op').value = 'eliminar';
		document.getElementById('subOp').value = 'eliminarTodos';
		document.forms[0].submit();
	}
	
	function jsEliminar(id) {
		document.getElementById('op').value = 'eliminar';
		document.getElementById('subOp').value = 'eliminar';
		document.getElementById('idCalificacion').value = id;
		document.forms[0].submit();
	}
	
	function jsCalculo(){
		var cboPeriodo = document.getElementById('cboPeriodo').value;
		var comboCartera = document.getElementById('comboCartera').value;
		var propietario = document.getElementById('propietario').value;
		
		if(cboPeriodo != "" && comboCartera != ""){
			credito.existeCalificacionEnPeriodo(comboCartera, cboPeriodo, propietario,
	    		function(data) {
	    			if (data) { 
						if(!confirm('La calificación ya se encuentra registrada, ¿desea reemplazarla?.' )) {
							return;
						}
	    			} 
					document.getElementById('op').value = 'guardar';
					document.forms[0].submit();
				}
			 );
		}else{
			alert('Campo requerido');
		}
	}
	
	function jsVerificarF5() {
		var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}
	
	function jsLimpiar() {
		document.getElementById('cboPeriodo').value = '';
		document.getElementById('comboCartera').value = '';
	}

</script>
<html:form method="REQUEST" action="/regulatorios/CalificacionCartera">
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="left">
				Calificación Cartera
			</td>
		</tr>
		<tr>
			<td height="50px">
			</td>
		</tr>
	</table>
	
	<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="center">	
				<table align="center" border="0" width="750px">
					<tr>
						<td align="center">
							<fieldset
									style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
									<legend>
										Datos Calificación Cartera
									</legend>
									<table border="0" cellspacing="10">
										<tr height="30px">
											<td class="datosEtiqueta" width="50px">
												Propietario:
											</td>
											<td align="left">
												<html:select name="siafaForm" property="propietario" styleId="propietario">
													<html:option key="seleccionar" value=""></html:option>
													<html:optionsCollection name="siafaForm" property="propietariosList" label="descripcion" value="clave"/>
												</html:select>
											</td>
											<td class="datosEtiqueta" width="50px">
												Periodo:
											</td>
											<td align="left">
												<html:select name="siafaForm" property="cboPeriodo" styleId="cboPeriodo">
													<html:option value="" key="seleccionar" />
													<html:optionsCollection property="periodosContables" label="periodo" value="idPeriodo" />
												</html:select>
											</td>
											<td class=datosEtiqueta width="75px">
												Cartera:
											</td>
											<td align="left">
												<html:select name="siafaForm" property="comboCartera" styleId="comboCartera" >	
													<html:option value="" key="seleccionar" />							
													<html:optionsCollection property="tipoCarteraList"  label="descripcion" value="idTipoCartera" />
												</html:select>
											</td>
										</tr>
									</table>
							</fieldset>
						</td>
					</tr>
					<tr><td height="20px"></td></tr>
					<tr>
						<td>
							<table width="100%">
								<tr>
									<td align="left">
										<html:link  href="javaScript:jsCalculo()" styleClass="boton" 
											styleId="CalculoLnk">
											<bean:message key="boton.calculo" />
										</html:link>
									</td>
									<td align="left">
										<html:link  href="javaScript:jsInitCarga()" styleClass="boton" 
											styleId="CargarLnk">
											<bean:message key="boton.cargaArchivo" />
										</html:link>
									</td>
									<td align="right">
										<html:link href="javaScript:jsConsultar()" styleClass="boton"
											styleId="ConsultarLnk">
											<bean:message key="boton.consultar" />
										</html:link>
										<html:link href="javaScript:jsLimpiar()" styleClass="boton"
											styleId="limpiarBtn">
											<bean:message key="boton.limpiar" />
										</html:link>
									</td>
								</tr>
							</table>
						</td>
					</tr>
				</table>  
			</td>
		</tr>
		<tr height="40px"/>
		<tr>
			<td align="center">
				<display:table uid="cargaCobranza" id="periodo"
								name="siafaForm.resumenCarteraList"
								size="10" 								
								class="EstiloFM"  style="Width: 600px;"
								requestURI="/regulatorios/CalificacionCartera.do" pagesize="10" >			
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
							    <display:column title="Reserva" headerClass="hd11" style="text-align: right; Width:110px">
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
	
<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
<html:hidden name="siafaForm" property="op" styleId="op" /> 
<html:hidden name="siafaForm" property="idCalificacion" styleId="idCalificacion" />

</html:form>
