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
            width       : 850,
            height      : 350,
            y			: 10,
            closable	: true,
            closeAction: 'hide',
            plain       : true,
            modal		: true,
            draggable	: false,
            expandOnShow  : true,
            html: '<iFrame src="'+url+'" name="windNuevo" id="windNuevo" style="width: 850px; height: 350px;" frameborder="0"></iFrame>'
        });
}

function jsEditar(idServicio, idTipoServicio, idProveedor, idAmbiente) {
	var uri='<%=request.getContextPath()%>/catalogos/servicioRemotoEdicion.do?';
	uri= uri + 'op=init';
	uri= uri + '&idServicio=' + idServicio;
	uri= uri + '&idTipoServicio=' + idTipoServicio;
	uri= uri + '&idProveedor=' + idProveedor;
	uri= uri + '&idAmbiente=' + idAmbiente;
	linkNuevo(uri);
	windNuevo.show();	
}


function jsConsultar() {
	document.getElementById('op').value = 'consultar';
	mostrarMascara();
	document.siafaForm.submit();
}


function jsLimpiar() {
	document.getElementById('idServicio').value = '';
	document.getElementById('idTipoServicio').value = '';
	document.getElementById('idAmbiente').value = '';
	document.getElementById('idProveedor').value = '';
	document.getElementById('uri').value = '';
	document.getElementById('descripcion').value = '';
}
</script>

</head>
<html:form method="POST" action="/catalogos/serviciosRemotos" >
<table width="100%" align="right" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td>
			<table width="98%" border="0" align="center">	
				<tr>
					<td height="25px"/>
				</tr>		
				<tr>
					<td align="center" >
						<table border="0" align="center" cellspacing="5" cellpadding="5">
							<tr>
								<td align="right" width="100px" class="datosEtiqueta">
									Tipo Servicio
								</td>
								<td align="left" width="150px">
									<html:select name="siafaForm" property="idTipoServicio" styleId="idTipoServicio" styleClass="input-upper" >
										<html:option key="seleccionar" value=""></html:option>
										<html:optionsCollection name="siafaForm" property="tipoServicioList" label="descripcion" value="clave"/>
									</html:select>
								</td>
								<td align="right" width="100px" class="datosEtiqueta">
									Ambiente
								</td>
								<td align="left" width="150px">
									<html:select name="siafaForm" property="idAmbiente" styleId="idAmbiente" styleClass="input-upper"  >
										<html:option key="seleccionar" value=""></html:option>
										<html:optionsCollection name="siafaForm" property="ambienteList" label="descripcion" value="clave"/>
									</html:select>
								</td>
								<td align="right" width="100px" class="datosEtiqueta">
									Proveedor
								</td>
								<td align="left">
									<html:select name="siafaForm" property="idProveedor" styleId="idEstado" styleClass="input-upper"  >
										<html:option key="seleccionar" value=""></html:option>
										<html:optionsCollection name="siafaForm" property="provedoresList" label="descripcion" value="clave"/>
									</html:select>
								</td>
							</tr>
							<tr>
								<td align="right" width="100px" class="datosEtiqueta">
									URI
								</td>
								<td align="left" width="150px">
									<html:text name="siafaForm" property="uri" styleId="uri" styleClass="input-upper" />
								</td>
								<td align="right" width="100px" class="datosEtiqueta">
									Descripción
								</td>
								<td align="left" width="150px">
									<html:text name="siafaForm" property="descripcion" styleId="descripcion" styleClass="input-upper"/>
								</td>
								<td align="right" width="100px">
								</td>
								<td align="left">
								</td>
							</tr>
						</table>
					</td>
			  </tr>	
			  <tr>
				<td height="25px" />
			  </tr>				      				      
			  <tr>
			  	<td align="center">
				  	<table border="0" align="center" cellspacing="5" cellpadding="5">
						<tr>					  	
					  	<td align="left" width="400px">					  		
					  		<html:link  href="javaScript:jsEditar()" styleClass="boton" 
								styleId="CargarLnk">
								<bean:message key="boton.nuevo" />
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
				  <tr>
					<td height="25px">
					</td>
				</tr>
				<tr>
					<td align="center">
						<display:table uid="parametrosList" id="serv" 
							name="siafaForm.serviciosList" pagesize="15"
							class="EstiloFM"
							requestURI="/catalogos/serviciosRemotos.do">			
		
						    <display:column title="Id Servicio" headerClass="hd11" style="text-align: center; Width:120px">
						    	<nested:write name="serv" property="idServicio" />
						    </display:column>
						    <display:column title="Tipo Servicio" headerClass="hd11" style="Width:120px; text-align: left;">
						    	<nested:write name="serv" property="tipoServicio.descripcion" />
						    </display:column>
						    <display:column title="Proveedor Servicio" headerClass="hd11" style="Width:120px; text-align: left;">
						    	<nested:write name="serv" property="proveedorServicio.descripcion" />
						    </display:column>
						    <display:column title="Ambiente" headerClass="hd11" style="Width:120px; text-align: left;">
						    	<nested:write name="serv" property="ambiente.descripcion" />
						    </display:column>
						    
						    <display:column title="URI" headerClass="hd11" style="text-align: left; Width:200px">
						    	<nested:write name="serv" property="uri" />
						    </display:column>
						    
						    <display:column title="Port" headerClass="hd11" style="text-align: left; Width:80px">
						    	<nested:write name="serv" property="port" />
						    </display:column>
						    
						     <display:column title="Timeout Conexión" headerClass="hd11" style="text-align: left; Width:100px">
						    	<nested:write name="serv" property="timeoutConexion" />
						    </display:column>
						    
						    <display:column title="Descripción" headerClass="hd11" style="text-align: left; Width:100px">
						    	<nested:write name="serv" property="descripcion" />
						    </display:column>
						    
						     <display:column title="Editar" headerClass="hd1IAction" style="Width:10% text-align: center;">
						    	<html:link href="javaScript:jsEditar('${serv.idServicio}','${serv.tipoServicio.idTipoServicio}','${serv.proveedorServicio.idProveedor}','${serv.ambiente.idAmbiente}' )">
						    		<img src="../media/images/modificar.gif" alt="Editar" width="18px" height="12px" border="0" hspace="0" vspace="0"/>							    		
						    	</html:link>
						    </display:column>
		               	</display:table>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>	 
	<nested:hidden name="siafaForm" property="op" styleId="op" />
	<nested:hidden name="siafaForm" property="idServicio" styleId="idServicio" />
	<nested:hidden name="siafaForm" property="idAmbiente" styleId="idAmbiente" />
	<nested:hidden name="siafaForm" property="idProveedor" styleId="idProveedor" />
	<nested:hidden name="siafaForm" property="idTipoServicio" styleId="idTipoServicio" />	
</html:form>
