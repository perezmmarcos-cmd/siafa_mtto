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

function jsEditar(idCp) {
	var uri='<%=request.getContextPath()%>/catalogos/codigoPostalEdicion.do?';
	uri= uri + 'op=init';
	uri= uri + '&idCp=' + idCp;
	linkNuevo(uri);
	windNuevo.show();	
}

function jsEliminar(idCp) {
	document.getElementById('op').value = 'eliminar';
	document.getElementById('idCp').value = idCp;
	mostrarMascara();
	document.siafaForm.submit();
}

function jsConsultar() {
	document.getElementById('op').value = 'consultar';
	mostrarMascara();
	document.siafaForm.submit();
}

function jsValidarAlmenosUno(){
	
}

function jsGenerar() {
	if (jsValidarRequeridosUno('codigoPostal,idEstado,idCiudad,municipio,tipoAsentamiento,asentamiento',document.siafaForm)) {
		document.getElementById('op').value = 'generarArchivo';
		document.siafaForm.submit();
	}
}

function jsCdByEdo(option) {
	if(option.value == "" || option.value == "-1") {
			return;
	}
	catalogos.mkCiudad(option.value, function(dwrs){fillClaveDescripcionSelect(dwrs,'idCiudad');});
}

function jsLimpiar() {
	document.getElementById('codigoPostal').value = '';
	document.getElementById('idEstado').value = '';
	document.getElementById('idCiudad').value = '';
	document.getElementById('municipio').value = '';
	document.getElementById('tipoAsentamiento').value = '';
	document.getElementById('asentamiento').value = '';
	dwr.util.removeAllOptions("idCiudad");
	dwr.util.addOptions( "idCiudad", ['----Seleccionar----']) 
}
</script>

</head>
<html:form method="POST" action="/catalogos/codigoPostal" enctype="multipart/form-data">
<table width="100%" align="right" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td class="SubTit" align="left">
				Colonias y Códigos Postales
		</td>
	</tr>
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
								<td align="right" width="100px">
									Código Postal
								</td>
								<td align="left" width="150px">
									<html:text name="siafaForm" property="codigoPostal" styleId="codigoPostal" styleClass="input-upper" onkeypress="return jsSoloNumeros(5,this);"/>
								</td>
								<td align="right" width="100px">
									Estados
								</td>
								<td align="left" width="150px">
									<html:select name="siafaForm" property="idEstado" styleId="idEstado" styleClass="input-upper" onchange="jsCdByEdo(this)" >
										<html:option key="seleccionar" value=""></html:option>
										<html:optionsCollection name="siafaForm" property="estadosList" label="descripcion" value="clave"/>
									</html:select>
								</td>
								<td align="right" width="100px">
									Ciudades
								</td>
								<td align="left">
									<html:select name="siafaForm" property="idCiudad" styleId="idCiudad" styleClass="input-upper">
										<html:option key="seleccionar" value=""></html:option>
										<html:optionsCollection name="siafaForm" property="ciudadesList" label="descripcion" value="clave" />
									</html:select>
								</td>
							</tr>
							<tr><td height="10px" colspan="6"></td></tr>
							<tr>
								<td align="right" width="100px">
									Municipio
								</td>
								<td align="left">
									<html:text name="siafaForm" property="municipio" styleId="municipio" styleClass="input-upper" onkeypress="keyPressStr3(1)"/>
								</td>
								<td align="right" width="100px">
									Tipo Asentamiento
								</td>
								<td align="left">
									<html:text name="siafaForm" property="tipoAsentamiento" styleId="tipoAsentamiento" styleClass="input-upper" onkeypress="keyPressStr3(0)" />
								</td>
								<td align="right" width="100px">
									Asentamiento
								</td>
								<td align="left">
									<html:text name="siafaForm" property="asentamiento" styleId="	" styleClass="input-upper" onkeypress="keyPressStr3(1)"/>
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
							<html:link href="javaScript:jsGenerar()" styleClass="boton"
								styleId="GenerarLnk">
								<bean:message key="boton.reporte" />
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
					<td  align="center">
						<display:table uid="codigopostalList" id="cp"  
							name="siafaForm.coloniasList" 
							partialList="true" size="siafaForm.pagColonias.maxRows"
							pagesize="${siafaForm.pagColonias.pageSize}" 
							class="EstiloFM"  
							requestURI="/catalogos/codigoPostal.do">			
		
						    <display:column title="Codigo Postal" headerClass="hd11" style="text-align: center; Width:120px">
						    	<nested:write name="cp" property="codigoPostal" />
						    </display:column>
						    <display:column title="Estado" headerClass="hd11" style="Width:120px; text-align: left;">
						    	<nested:write name="cp" property="estado" />
						    </display:column>
						    <display:column title="Ciudad" headerClass="hd11" style="text-align: left; Width:200px">
						    	<nested:write name="cp" property="ciudad" />
						    </display:column>
						     <display:column title="Municipio" headerClass="hd11" style="text-align: left; Width:150px">
						    	<nested:write name="cp" property="municipio" />
						    </display:column>						    
						    <display:column title="Asentamiento" headerClass="hd11" style="text-align: left; Width:150px">
						    	<nested:write name="cp" property="asentamiento" />
						    </display:column>
						    <display:column title="Tipo Asentamiento" headerClass="hd11" style="text-align: left; Width:120px">
						    	<nested:write name="cp" property="tipoAsentamiento" />
						    </display:column>
						    <display:column title="Num Domicilios" headerClass="hd11" style="text-align: center; Width:100px">
						    	<nested:write name="cp" property="conteo" />
						    </display:column>
						    <display:column title="Id Colonia" headerClass="hd11" style="text-align: center; Width:100px">
						    	<nested:write name="cp" property="idAsentaCpcons" />
						    </display:column>
						    <display:column title="Municipio Cnbv" headerClass="hd11" style="text-align: center; Width:100px">
						    	<nested:write name="cp" property="municipioCnbv" />
						    </display:column>
						     <display:column title="Editar" headerClass="hd1IAction" style="Width:10% text-align: center;">
						    	<html:link href="javaScript:jsEditar('${cp.idCp}')">
						    		<img src="../media/images/modificar.gif" alt="Editar" width="18px" height="12px" border="0" hspace="0" vspace="0"/>							    		
						    	</html:link>
						    </display:column>
						    <display:column title="Eliminar" headerClass="hd1IAction" style="Width:10% text-align: center;">
						    	<html:link href="javaScript:jsEliminar('${cp.idCp}')">
						    		<img src="../media/images/delete.gif" alt="Eliminar" width="18px" height="12px" border="0" hspace="0" vspace="0"/>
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
	<nested:hidden name="siafaForm" property="idCp" styleId="idCp" />	
</html:form>
