<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script>

		function jsSubmit(op){   
		  siafaForm.op.value = op;
		  mostrarMascara();
		  siafaForm.submit();  
		}
		
		
		function jsNuevo() {
			siafaForm.idDatosPerNivel.value = ''; 
			siafaForm.idUsuario.value = '';
			siafaForm.op.value = 'guardar';
			siafaForm.subOp.value = 'nuevo';
				  
			  mostrarMascara();  
			  siafaForm.submit();  
		}
		
		function jsModificar(op,idUsr,idPer){
		  siafaForm.idDatosPerNivel.value = idPer; 
		  siafaForm.idUsuario.value = idUsr;
		  siafaForm.op.value = 'guardar';
		  siafaForm.subOp.value = 'modificar';
		  mostrarMascara();  
		  siafaForm.submit();  
		}
		
		function jsLimpiar() {			
			siafaForm.nombreUsuario.value = '';
			siafaForm.cvePerfil.value = '';
			siafaForm.cveStatusUsuario.value = '';
			siafaForm.nombre.value = '';
			siafaForm.paterno.value = '';
			siafaForm.materno.value = '';
			siafaForm.subOp.value = '';
			siafaForm.op.value = 'init';
		}
		
		function jsGenerarReporte() {
			
			document.getElementById("subOp").value = "catalogoUsuarios";
			document.getElementById("op").value = "generarArchivo";
			document.siafaForm.submit();
			
		}
		
</script>

<html:form method="POST" action="/seguridad/consultaUsuarios" >
	<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td height="5px" colspan="2">
		</td>
	  </tr>		
 		<tr>
			<td>
	    		<table width="100%" border="0" cellspacing="0" cellpadding="0">

					<tr height="25">
						<td class="datos"><bean:message key="catusuario.nombreusuario" /></td>
						<td>
							<html:text name="siafaForm" property="nombreUsuario" styleId="nombreUsuario" size="25" maxlength="45" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(1);" />
						</td>
						<td class="datos"><bean:message key="catusuario.perfil" /></td>
						<td>
							<html:select name="siafaForm" property="cvePerfil" style="Width:160px;">
								 <html:option value="" key="seleccionar" />
								<html:optionsCollection property="perfilesList" label="descripcion" value="clave" />
							</html:select>
						</td>
						<td class="datos"><bean:message key="catusuario.statususuario" /></td>
						<td colspan="3">
							<html:select name="siafaForm" property="cveStatusUsuario" style="Width:160px;">
								<html:option value="" key="seleccionar" />
								<html:optionsCollection property="estatusUsuarioList" label="descripcion" value="clave" />
							</html:select>
						</td>
					</tr>
					<tr height="25">
			            <td class="datos"><bean:message key="catusuario.nombrecanal"/></td>
			            <td>
			            	<html:text name="siafaForm" property="nombre" styleId="nombre" size="30" maxlength="45" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0);"/>
			            </td>
			            <td class="datos"><bean:message key="catusuario.paternocanal"/></td>
			            <td>
			            	<html:text name="siafaForm" property="paterno" styleId="paterno" size="30" maxlength="45" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0);"/>
			            </td>
			            <td class="datos"><bean:message key="catusuario.maternocanal"/></td>
			            <td>
			            	<html:text name="siafaForm" property="materno" styleId="materno" size="30" maxlength="45" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0);"/>
			            </td>
          			</tr>
          			<tr>
						<td height="15px" colspan="2">
						</td>
					  </tr>	
			          <tr height="25">
			            <td colspan="6">
			              <table>
			              	<tr>
			              		<td>
			              			<html:button property="btnNuevo" value="Nuevo" styleClass="boton" onclick="javaScript:jsNuevo()"/>
			              		</td>
			              		<td width="100px">
			              		</td>
			              		<td>
			              			<html:button property="btnConsultar" value="Consultar" styleClass="boton" onclick="jsSubmit('consultar')"/>
			              		</td>
			              		<td>
			              			<botonTag:boton action="Generar&nbsp;Reporte" id="btnGenerarRptConsumo" call="jsGenerarReporte();" proceso="3" name="siafaForm" />
			              		</td>
			              		<td>
			              			<html:button property="btnLimpiar" value="Limpiar" styleClass="boton" onclick="jsLimpiar()"/>
			              		</td>
			              	</tr>
			              </table>
			            </td>
					  </tr>
		  			<tr height="25"><td colspan="6"></td></tr>            
		  			<tr height="25">
			            <td colspan="6" align="center">
					     
					      <display:table id="row"
					      	name="siafaForm.usuariosList"  
					      	pagesize="15" class="EstiloFM" style="Width:950px; text-align: center;"
					       	requestURI="/seguridad/consultaUsuarios.do?op=consultar">
						   
						    <display:column title="Usuario" style="Width:150px; text-align: center;"  >
						      <a href="javaScript:jsModificar('guardar',${row.idUsuario},${row.idDatosPerNivel})">
						      	${row.usuario}</a>
						    </display:column>
						    						<display:column title="Nombre Usuario" style="Width:300px; text-align: center;"  >
						      <a href="javaScript:jsModificar('guardar',${row.idUsuario},${row.idDatosPerNivel})">
			                    ${row.nombre}&nbsp;${row.paterno}&nbsp;${row.materno}
			                  </a>
						    </display:column>
						    <display:column title="Perfil" style="Width:150px; text-align: center;"  >
						      <a href="javaScript:jsModificar('guardar',${row.idUsuario},${row.idDatosPerNivel})">
			                    ${row.perfNombre}
			                  </a>
						    </display:column>
						    <display:column title="Estatus" style="Width:150px; text-align: center;"  >
						      <a href="javaScript:jsModificar('guardar',${row.idUsuario},${row.idDatosPerNivel})">
			                    ${row.statusDescripcion}
			                  </a>
						    </display:column>
						    <display:column title="Estatus Bloqueo" style="Width:150px; text-align: center;"  >
						      <a href="javaScript:jsModificar('guardar',${row.idUsuario},${row.idDatosPerNivel})">
						        ${row.statusBloqueo}
						      </a>
						    </display:column>
						    <display:column title="Fecha Ultima Modificación" style="Width:150px; text-align: center;"  >
						      <a href="javaScript:jsModificar('guardar',${row.idUsuario},${row.idDatosPerNivel})">
						        ${row.fechaUltimaModificacion}
						      </a>
						    </display:column>
						    <display:column title="Usuario Ultima Modificación" style="Width:150px; text-align: center;"  >
						      <a href="javaScript:jsModificar('guardar',${row.idUsuario},${row.idDatosPerNivel})">
						        ${row.usuarioUltimaModificacion}
						      </a>
						    </display:column>
			              </display:table>
			            
			            </td>
					</tr>
        		</table>        
      		</td>
		</tr>
	</table>
	<html:hidden property="op" styleId="op"/>
	<html:hidden property="subOp" styleId="subOp"/>  
	<html:hidden property="idDatosPerNivel" styleId="idDatosPerNivel"/>
	<html:hidden property="idUsuario" styleId="idUsuario"/>
  
</html:form>
