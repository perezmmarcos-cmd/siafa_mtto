<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>

<script type="text/javascript">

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
	
	function jsInitEdicion(idRechazado) {
		var uri='<%=request.getContextPath()%>/rechazadosSHCPEdicion.do?op=' +'init' +  '&idRechazado='+ idRechazado ;
		linkNuevo(uri);
		windNuevo.show();
	}
	
	function jsInitCarga() {
		var uri='<%=request.getContextPath()%>/rechazadosSHCPCarga.do?op=' +'init';
		linkNuevo(uri);
		windNuevo.show();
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
		document.getElementById('idRechazado').value = id;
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
		document.getElementById('rfcBuscar').value = '';
		document.getElementById('nombreBuscar').value = '';
	}
	
</script>

<html:form method="POST" action="/rechazadosSHCP">


<table width="98%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td class="SubTit" align="left">NO Autorizados SHCP</td>
	</tr>
	<tr><td height="40px"></td></tr>
	<tr>
		<td align="center">
			<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td align="center">	
						<table align="center" border="0" width="750px">
							<tr>
								<td align="center">
									<fieldset
											style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
											<legend>
												Datos Persona
											</legend>
											<table border="0" cellspacing="10">
												<tr height="30px">
													<td class="datosEtiqueta" width="50px">
														RFC:
													</td>
													<td align="left">
														<html:text name="siafaForm" property="rfcBuscar" styleId="rfcBuscar" size="25" maxlength="13"
																   styleClass="datosTxtEntrada" onkeypress="keyPressStr2(1);"/> 
													</td>
													<td class=datosEtiqueta width="75px">
														Nombre:
													</td>
													<td align="left">
														<html:text name="siafaForm" property="nombreBuscar" styleId="nombreBuscar" size="55" /> 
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
												<html:link href="javaScript:jsConsultar()" styleClass="boton"
													styleId="ConsultarLnk">
													<bean:message key="boton.consultar" />
												</html:link>
												<html:link href="javaScript:jsLimpiar()" styleClass="boton"
													styleId="limpiarBtn">
													<bean:message key="boton.limpiar" />
												</html:link>							
											</td>
											<td align="right">
												<html:link  href="javaScript:jsInitCarga()" styleClass="boton" 
													styleId="CargarLnk">
													<bean:message key="boton.cargaArchivo" />
												</html:link>
												<html:link  href="javaScript:jsInitEdicion()" styleClass="boton" 
													styleId="NuevoLnk">
													<bean:message key="boton.nuevo" />
												</html:link>
												<html:link  href="javaScript:jsEliminarTodos()" styleClass="boton" 
													styleId="EliminarLnk">
													<bean:message key="boton.eliminar.todos" />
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
							<display:table uid="rechazadosSHCP" id="rechazado" 
								name="siafaForm.rechazadosList"
								pagesize="30"					
								class="EstiloFM" style="datosConFondo"
								excludedParams="*"
								requestURI="/rechazadosSHCP.do?op=cosultarRechazados">
								<display:column title="RFC" headerClass="hd11" style="text-align: center; Width:17	0px">
									<nested:write name="rechazado" property="rfc" />
								</display:column>
								<display:column title="Nombre" headerClass="hd11" style="text-align: center; Width:65%">
									<nested:write name="rechazado" property="nombre" />
								</display:column>
								<display:column title="Editar" headerClass="hd1IAction" style="Width:50px; text-align: center;">
							    	<html:link href="javaScript:jsInitEdicion('${rechazado.idRechazados}')">
							    		<img src="<%=request.getContextPath()%>/media/images/modificar.gif" alt="Editar" width="18px" height="12px" border="0" hspace="0" vspace="0"/>							    		
							    	</html:link>
							    </display:column>
							    <display:column title="Eliminar" headerClass="hd1IAction" style="Width:50px; text-align: center;">
							    	<html:link href="javaScript:jsEliminar('${rechazado.idRechazados}');">
							    		<img src="<%=request.getContextPath()%>/media/images/delete.gif" alt="Eliminar" width="18px" height="12px" border="0" hspace="0" vspace="0"/>
							    	</html:link>
							    </display:column>
							</display:table>
					</td>
				</tr>
			</table>			
		</td>
	</tr>
</table>

<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
<html:hidden name="siafaForm" property="op" styleId="op" /> 
<html:hidden name="siafaForm" property="idRechazado" styleId="idRechazado" />
</html:form>
