<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>	
<script>

	var windNuevo;
	
	function jsCloseNuevo() {
		windNuevo.hide();	
	}
	
	function generateNuevo(url) {
		return new Ext.Window({
	            layout      : 'fit',
	            width       : 800,
	            height      : 200,
	            y			: 10,
	            closable	: true,
	            closeAction: 'hide',
	            plain       : true,
	            modal		: true,
	            draggable	: false,
	            expandOnShow  : true,
	            html: '<iFrame src="'+url+'" name="windNuevo" id="windNuevo"   style="width: 800px; height: 200px;" frameborder="0"></iFrame>'
	        });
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
	

	
	function jsPaquetes(idPaquete) {
		
		var uri='<%=request.getContextPath()%>/catalogos/logger/paquetes.do?op=' +'init' +  '&idPaquete='+ idPaquete ;
		linkNuevo(uri);
		windNuevo.show();
		
	}
	
	function jsProcesos(idProceso) {
		
		var uri='<%=request.getContextPath()%>/catalogos/logger/procesos.do?op=' +'init' +  '&idProceso='+ idProceso ;
		linkNuevo(uri);
		windNuevo.show();
		
	}
	
	function jsConsultar(subOp) {
		document.getElementById("subOp").value = subOp;
		document.getElementById("op").value = "consultar";		
		document.forms[0].submit();
	}
	
	
	
	function jsEliminarPaquete(id){		
		document.getElementById('idPaquete').value = id;
		jsEliminar(id,'paquete');
	}
	
	function jsEliminar(id,subOp) {
		var continuar = confirm("¿Está seguro que desea Eliminar el regsitro?");
		if(continuar){			
			document.getElementById('subOp').value = subOp;
			document.getElementById('op').value = 'eliminar';
			document.forms[0].submit();
		}
	}
	
	function jsActivar() {
		var continuar = confirm("¿Está seguro que desea modificar el nivel de Log?");
		if(continuar){			
			document.getElementById('subOp').value = 'activar';
			document.getElementById('op').value = 'guardar';
			document.forms[0].submit();
		}
	}
	
	function jsAgregarNivel() {
		document.getElementById('subOp').value = 'agregarNivel';
		document.getElementById('op').value = 'guardar';
		document.forms[0].submit();

	}
	
	function jsEliminarNivel() {
		var continuar = confirm("¿Está seguro que desea eliminar el nivel "+document.getElementById('ultimoNivel').value+" ?");
		if(continuar) {			
			document.getElementById('subOp').value = 'eliminarNivel';
			document.getElementById('op').value = 'eliminar';
			document.forms[0].submit();
		}
	}
	
</script>

<html:form method="POST" action="/catalogos/logger">


<table width="99%" align="right" border="0" cellspacing="0" cellpadding="0" >
	<tr>
		<td class="SubTit" align="left">Logger</td>
	</tr>
</table>
<br/>
<br/>
<br/>
<br/>
<br/>
<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td colspan="3" align="center" >
			<table border="0">
				<tr>
					<td width="75px">
						Nivel:
					</td>
					<td width="75px" align="left">
						<html:select name="siafaForm" property="idNivel" styleId="idNivel" style="width:60px"  >
							<nested:optionsCollection label="idNivel" value="idNivel" property="nivelesList" />
						</html:select>
					</td>
					<td>
						<html:link href="javaScript:jsActivar()" styleClass="boton" styleId="btnActivar">Activar</html:link>
					</td>
					<td width="180px" align="right">
						<html:link href="javaScript:jsAgregarNivel()" styleClass="boton" styleId="btnAgregarNivel">Agregar&nbsp;Nivel</html:link>
					</td>
					<td>
						<html:link href="javaScript:jsEliminarNivel()" styleClass="boton" styleId="btnEliminarNivel">Eliminar&nbsp;Nivel</html:link>
					</td>
				</tr>
			</table>
		</td>
	</tr>
	<tr height="35px"><td colspan="3"></td></tr>
	<tr height="30px">
		<td width="49%">
		<fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
				<legend style="color: #383838">
					Paquetes
				</legend>
			</fieldset>
		</td>
		<td width="2%"></td>
		<td width="49%">
			<fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
				<legend style="color: #383838">
					Procesos
				</legend>
			</fieldset>
		</td>
	</tr>
	<tr>
		<td align="center" width="49%" style="vertical-align:top">				
			<table align="center" border="0">
				<tr height="30px">
					<td align="center" style="vertical-align:top">
						<table width="400px">
							<tr>
								<td>
									<html:text name="siafaForm" property="nombrePaquete" styleId="nombrePaquete" size="25"/>
								</td>
								<td>
									<html:link href="javaScript:jsConsultar('paquete')" styleClass="boton" styleId="btnConsultarPaq">Consultar</html:link>
								</td>
							
								<td width="180px" align="right">
									<html:link href="javaScript:jsPaquetes()" styleClass="boton" styleId="btnNuevoPaq">Nuevo</html:link>
								</td>
							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<td  width="90%" align="left" >
						<display:table uid="loggerPaquetes" id="paquete"	
							name="siafaForm.paquetesList"
							pagesize="15"
							class="EstiloFM" style="Width: 100%;" 
							requestURI="/catalogos/logger.do?op=consultar&subOp=paquetes">
							<display:column title="Paquete" headerClass="hd11" style="text-align: left; Width:200px;">
								<html:link href="javaScript:jsPaquetes('${paquete.idPaquete}');" >
									<nested:write name="paquete" property="nombreCanonico" />
								</html:link>
							</display:column>
							<display:column title="Descripcion" headerClass="hd11" style="text-align: left; Width:200px;">
								<html:link href="javaScript:jsPaquetes('${paquete.idPaquete}');" >
									<nested:write name="paquete" property="descripcion" />
								</html:link>
							</display:column>
							<display:column title="Nivel" headerClass="hd11" style="text-align: center; Width:50px;">
								<html:link href="javaScript:jsPaquetes('${paquete.idPaquete}');" >
									<nested:write name="paquete" property="idNivel" />
								</html:link>
							</display:column>
							<display:column title="Eliminar" headerClass="hd11" style="Width:5%; text-align:center;">
								<html:link
									href="javaScript:jsEliminarPaquete('${paquete.idPaquete}');">
									<img src="<%=request.getContextPath()%>/media/images/eliminar.png" alt="Eliminar"
										width="18px" height="12px" border="0" hspace="0" vspace="0" />
								</html:link>
							</display:column>
						</display:table>
					</td>
				</tr>
			</table>  
		</td>
		<td width="2%"></td>
		<td align="center" width="49%" style="vertical-align:top">
			<table align="center" border="0">
				<tr height="30px">
					<td align="center" style="vertical-align:top">
						<table width="400px">
							<tr>
								<td>
									<html:text name="siafaForm" property="nombreProceso" styleId="nombreProceso" size="25"/>
								</td>
								<td>
									<html:link href="javaScript:jsConsultar('proceso')" styleClass="boton" styleId="btnConsultarPcs">Consultar</html:link>
								</td>
							
								<td width="180px" align="right">
									<html:link href="javaScript:jsProcesos()" styleClass="boton" styleId="btnNuevoPcs">Nuevo</html:link>
								</td>
							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<td width="100%" align="left">
						<display:table uid="loggerProcesos" id="proceso"
							name="siafaForm.procesosList"
							pagesize="15"
							class="EstiloFM" style="Width: 100%;" 
							requestURI="/catalogos/logger.do?op=consultar&subOp=procesos">
							<display:column title="Proceso" headerClass="hd11" style="text-align: left; Width:150px">
								<html:link href="javaScript:jsProcesos('${proceso.idProceso}');">
									<nested:write name="proceso" property="proceso" />
								</html:link>
							</display:column>
							<display:column title="Descripcion" headerClass="hd11" style="text-align: left; Width:250px">
								<html:link href="javaScript:jsProcesos('${proceso.idProceso}');">
									<nested:write name="proceso" property="descripcion" />
								</html:link>
							</display:column>
							<display:column title="Nivel" headerClass="hd11" style="text-align: center; Width:50px">
								<html:link href="javaScript:jsProcesos('${proceso.idProceso}');">
									<nested:write name="proceso" property="idNivel" />
								</html:link>
							</display:column>
							<display:column title="Prefijo" headerClass="hd11" style="text-align: center; Width:100px">
								<html:link href="javaScript:jsProcesos('${proceso.idProceso}');">
									<nested:write name="proceso" property="prefijo" />
								</html:link>
							</display:column>
						</display:table>
					</td>
				</tr>
			</table>  
		</td>
	</tr>
	
</table>			
	<html:hidden name="siafaForm" property="idPaquete" styleId="idPaquete" />
	<html:hidden name="siafaForm" property="idProceso" styleId="idProceso" />
	<html:hidden name="siafaForm" property="ultimoNivel" styleId="ultimoNivel" />
	
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
	<html:hidden name="siafaForm" property="op" styleId="op" />
</html:form>
