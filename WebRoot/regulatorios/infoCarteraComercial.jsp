<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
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
	
	function jsInitEdicion(idCalificacion) {
		var uri='<%=request.getContextPath()%>/infoCarteraComercialEdicion.do?op=' +'init' +  '&idCalificacion='+ idCalificacion ;
		linkNuevo(uri);
		windNuevo.show();
	}
	
	function jsInitCarga() {
		if(document.getElementById('cboPeriodo').value == "" || document.getElementById('comboArchivos').value == ""){
			alert('El campo es requerido');
		}else{
			
			var idPeriodo = document.getElementById('cboPeriodo').value
			var archivo = document.getElementById('comboArchivos').value
			
			if (!manipulaObj("tipoCartera,periodo",document.siafaForm, "V")) {
			
			credito.existeInfoCarteraComercialEnPeriodo(archivo, idPeriodo,
	    		function(data) {
	    			if (data) { 
						if(!confirm('Los datos para este periodo ya se encuentran registrados, ¿desea reemplazarlos?.' )) {
							return;
						}
	    			} 
				
				var uri='<%=request.getContextPath()%>/infoCarteraComercialCarga.do?op=' +'init' + '&cboPeriodo=' + idPeriodo + '&comboArchivos=' + archivo;
				linkNuevo(uri);
				windNuevo.show();
				}
			);
			
			}
		}
	}
	
	function jsGeneraArchivo() {
			
		var idPeriodo = document.getElementById('cboPeriodo').value
		var archivo = document.getElementById('comboArchivos').value
		
		document.getElementById('op').value = 'generarArchivo';
		document.forms[0].submit();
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
	
	function jsVerificarF5() {
		var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}
	
	function jsLimpiar() {
		document.getElementById('cboPeriodo').value = '';
		document.getElementById('comboArchivos').value = '';
	}

</script>
<html:form method="REQUEST" action="/regulatorios/infoCarteraComercial">
	<table width="100%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="left">
							Información Cartera Comercial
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
										Datos Información Cartera Comercial
									</legend>
									<table border="0" cellspacing="10">
										<tr height="30px">
											<td class="datosEtiqueta" width="50px">
												Periodo:
											</td>
											<td align="left">
												<nested:select property="cboPeriodo" styleId="cboPeriodo">
													<html:option value="" key="seleccionar" />
													<html:optionsCollection property="periodosContables" label="periodo" value="idPeriodo" />
												</nested:select>
											</td>
											<td class=datosEtiqueta width="75px">
												Cartera:
											</td>
											<td align="left">
												COMERCIAL
											</td>
											<td class=datosEtiqueta width="75px">
												Archivos:
											</td>
											<td align="left">
												<html:select property="comboArchivos" styleId="comboArchivos" >	
													<html:option value="" key="seleccionar" />
													<html:option value="1" >Buro Califica</html:option>
													<html:option value="2" >Informacion Cualitativa</html:option>
													<html:option value="3" >Estados Financieros</html:option>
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
										<html:link  href="javaScript:jsInitCarga()" styleClass="boton" 
											styleId="CargarLnk">
											<bean:message key="boton.cargaArchivo" />
										</html:link>
										<html:link  href="javaScript:jsGeneraArchivo()" styleClass="boton" 
											styleId="GenerarLnk">
											<bean:message key="boton.file" />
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
				<display:table uid="calificacionCartera" id="infoCarteraComercial" 
					name="siafaForm.infoCarteraComercialList"
					pagesize="30"					
					class="EstiloFM" style="datosConFondo"
					excludedParams="*"
					requestURI="/infoCarteraComercial.do?op=cosultar">
					<display:column title="PERIODO" headerClass="hd11" style="text-align: center; Width:17	0px">
						<nested:write name="infoCarteraComercial" property="id.idPeriodo" />
					</display:column>
					<display:column title="TIPO" headerClass="hd11" style="text-align: center; Width:65%">
						<nested:write name="infoCarteraComercial" property="tipo" />
					</display:column>
					<display:column title="CARTERA" headerClass="hd1IAction" style="Width:50px; text-align: center;">
						<nested:write name="infoCarteraComercial" property="cartera" />
				    </display:column>
				    <display:column title="OPERACIONES" headerClass="hd1IAction" style="Width:50px; text-align: center;">
						<nested:write name="infoCarteraComercial" property="operaciones" />
				    </display:column>
				</display:table>
			</td>
		</tr>
	</table> 

<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
<html:hidden name="siafaForm" property="op" styleId="op" />


</html:form>
