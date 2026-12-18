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
            layout      : 'fit',
            width       : 850,
            height      : 250,
            y			: 10,
            closable	: true,
            closeAction: 'hide',
            plain       : true,
            modal		: true,
            draggable	: false,
            expandOnShow  : true,
            html: '<iFrame src="'+url+'" name="windNuevo" id="windNuevo" style="width: 850px; height: 250px;" frameborder="0"></iFrame>'
        });
}

function jsEditar(id) {
	var uri='<%=request.getContextPath()%>/catalogos/parametroEdicion.do?';
	uri= uri + 'op=init';
	uri= uri + '&idParametro=' + id;
	linkNuevo(uri);
	windNuevo.show();	
}

function jsEliminar(id) {
	document.getElementById('op').value = 'eliminar';
	document.getElementById('idParametro').value = id;
	mostrarMascara();
	document.siafaForm.submit();
}

function jsConsultar() {
	document.getElementById('op').value = 'consultar';
	mostrarMascara();
	document.siafaForm.submit();
}


function jsLimpiar() {
	document.getElementById('idParametro').value = '';
	document.getElementById('valor').value = '';
	document.getElementById('descripcion').value = '';
}
</script>

</head>
<html:form method="POST" action="/catalogos/parametros" enctype="multipart/form-data">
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
									Id Parametro
								</td>
								<td align="left" width="80px">
									<html:text name="siafaForm" property="idParametro" size="10" onkeypress="return jsSoloNumeros(5,this);"
										styleId="idParametro" styleClass="input-upper" />
								</td>
								<td align="right" width="100px" class="datosEtiqueta" >
									Descripción
								</td>
								<td align="left">
									<html:text name="siafaForm" property="descripcion" 
										styleId="descripcion" styleClass="input-upper" />
								</td>
								<td align="right" width="80px" class="datosEtiqueta">
									Valor
								</td>
								<td align="left" width="150px">
									<html:text name="siafaForm" property="valor" size="30" 
										styleId="valor" styleClass="input-upper" />
									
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
					<td  align="center">
						<display:table  uid="parametrosList" id="prm"  
							name="siafaForm.parametrosList" pagesize="20"
							class="EstiloFM"
							
							requestURI="/catalogos/parametros.do">			
		
						    <display:column title="Id Parametro" headerClass="hd11" style="text-align: center; Width:120px">
						    	<nested:write name="prm" property="idParametro" />
						    </display:column>
						    <display:column title="Descripción" headerClass="hd11" maxLength="60"  style="text-align: left; Width:200px">
						    	<nested:write name="prm" property="descripcion" />
						    </display:column>
						    <display:column title="Valor" headerClass="hd11" maxLength="70" style="Width:120px; text-align: left;">
						    	<nested:write name="prm" property="valor" />
						    </display:column>
						     <display:column title="Editar" headerClass="hd1IAction" style="Width:10% text-align: center;">
						    	<html:link href="javaScript:jsEditar(${prm.idParametro})">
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
	<nested:hidden name="siafaForm" property="idParametro" styleId="idParametro" />	
</html:form>
