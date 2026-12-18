<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

 	
<script type="text/javascript">


function jsEliminar(id) {
	document.getElementById('op').value = 'eliminar';
	document.getElementById('id').value = id;
	mostrarMascara();
	document.siafaForm.submit();
}

function jsConsultar() {
	document.getElementById('op').value = 'consultar';
	mostrarMascara();
	document.siafaForm.submit();
}


function jsLimpiar() {
	document.getElementById('idProceso').value = '';
	document.getElementById('activo').value = '';
	document.getElementById('descripcion').value = '';
}
</script>

</head>
<html:form method="POST" action="/catalogos/procesosActivos" >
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
									Id Proceso
								</td>
								<td align="left" width="80px">
									<html:select name="siafaForm" property="idProceso" styleId="idProceso" styleClass="input-upper">
										<html:option key="seleccionar" value=""></html:option>
										<html:optionsCollection name="siafaForm" property="catProcesosList" label="descripcion" value="clave"/>
									</html:select>
										
								</td>
								<td align="right" width="80px" class="datosEtiqueta">
									Activo
								</td>
								<td align="left" width="150px">
									<html:select name="siafaForm" property="activo" styleId="activo" styleClass="input-upper">
										<html:option key="seleccionar" value=""></html:option>
										<html:optionsCollection name="siafaForm" property="catActivoList" label="nombre" value="valor"/>
									</html:select>
								</td>
								<td align="right" width="100px" class="datosEtiqueta" >
									Descripción
								</td>
								<td align="left">
									<html:text name="siafaForm" property="descripcion" 
										styleId="descripcion" styleClass="input-upper"/>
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
						<display:table  uid="procesosList" id="prm"  
							name="siafaForm.procesosList" 
							pagesize="20"
							partialList="true" 
							size="${siafaForm.pagProcesos.maxRows}" 
							class="EstiloFM"
							requestURI="/catalogos/procesosActivos.do">			
		
						    <display:column title="Id" headerClass="hd11" style="text-align: center; Width:100px">
						    	<nested:write name="prm" property="id" />
						    </display:column>
						    <display:column title="Proceso" headerClass="hd11" style="text-align: center; Width:250px">
						    	<nested:write name="prm" property="proceso" />
						    </display:column>
						    <display:column title="Inicio" headerClass="hd11" style="text-align: center; Width:120px">
						    	<nested:write name="prm" property="inicio" />
						    </display:column>
						    <display:column title="Fin" headerClass="hd11" style="text-align: center; Width:120px">
						    	<nested:write name="prm" property="fin" />
						    </display:column>
						    <display:column title="Activo" headerClass="hd11" maxLength="70" style="Width:70px; text-align: center;">
						    	<nested:write name="prm" property="activo" />
						    </display:column>
						    <display:column title="Usuario" headerClass="hd11" maxLength="70" style="Width:90px; text-align: center;">
						    	<nested:write name="prm" property="usuario" />
						    </display:column>
						    <display:column title="Descripción" headerClass="hd11" maxLength="60"  style="text-align: left; Width:200px">
						    	<nested:write name="prm" property="descripcion" />
						    </display:column>
						    <display:column title="Desactivar" headerClass="hd1IAction" style="Width:10% text-align: center;">
						    	<logic:equal name="prm" property="activo" value="S">
							    	<html:link href="javaScript:jsEliminar('${prm.id}')">
							    		<img src="../media/images/eliminar.png" alt="Eliminar" width="18px" height="12px" border="0" hspace="0" vspace="0"/>
							    	</html:link>
						    	</logic:equal>
							</display:column>
		               	</display:table>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>	 
	<nested:hidden name="siafaForm" property="op" styleId="op" />
	<nested:hidden name="siafaForm" property="id" styleId="id" />	
</html:form>
