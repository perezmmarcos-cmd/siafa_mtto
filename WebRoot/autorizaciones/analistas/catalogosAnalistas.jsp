<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>

<script type="text/javascript">

	function jsConsultar() {
		autorizacionesHomeForm.op.value = 'Consultar';
		mostrarMascara();		 
		autorizacionesHomeForm.submit();
	}
	
	function jsAccion(idDatosPerNivel, opcion){
		var continuar = true;
		if(opcion == "Eliminar")
			var continuar = confirm("¿Esta seguro que desea Eliminar el regsitro?");
		if(continuar){			
			document.getElementById('operadorBean.idDatosPerNivel').value = idDatosPerNivel; 
			document.getElementById('idAnalista').value = idDatosPerNivel;
			autorizacionesHomeForm.op.value = opcion;
			mostrarMascara();
			autorizacionesHomeForm.submit();
		}
	}
	
	function jsCarga(){}
	
	function jsLimpiar()
	{
		var cajaDeTexto;
		cajaDeTexto = document.getElementById("operadorBean.usuario");
		cajaDeTexto.value = "";
		combo = document.getElementById("perfilesSelect");
		combo.selectedIndex = "";
		combo = document.getElementById("oficinasSelect");
		combo.selectedIndex = "";
		cajaDeTexto = document.getElementById("operadorBean.nombre");
		cajaDeTexto.value = "";
		cajaDeTexto = document.getElementById("operadorBean.paterno");
		cajaDeTexto.value = "";
		cajaDeTexto = document.getElementById("operadorBean.materno");
		cajaDeTexto.value = "";
		return false;
	}
</script>
<html:form method="POST" action="/catalogoOperadores">
	<table align="center" width="100%">
		<tr class="pestana" align="center">
			<td>
				<table width="100%">
					<tr>
						<td align="center" class="SubTit">
							<bean:message key="Autorizaciones.Titulo_CatalogoAnalistas"/>
						</td>
					</tr>
					<tr>
						<td  height="8px"></td>
					</tr>
					<tr>
						<td>  
							   <table border="0" cellspacing="0" width="100%" cellpadding="0">	        	
							   		<tr>
							   			<td class="SubTit" align="left">Busqueda de Operadores</td>
							   		</tr>
							   		<tr>
							   			<td height="8px"></td>
							   		</tr>
							        <tr>
							          <td align="left">
							          	<table> 
						                  	<tr>
						                          <td class="datos">
										            Usuario
										          </td>
										          <td align="left">
										          	<nested:text name="autorizacionesHomeForm" property="operadorBean.usuario" styleId="usuario" styleClass="input-upper" size="20" maxlength="80" onkeypress="jsValidaEnter('Consultar'); keyPressStr2(1);"/>
										          </td>
										          <td class="datos" align="left">
																Perfil
													</td>
													<td align="left">
														<nested:select property="operadorBean.cvePerfil" styleId="perfilesSelect">
															<nested:optionsCollection label="descripcion" value="cvePerfil" property="perfilesList" />
														</nested:select>
													</td>
										          <td class="datos" align="right" width="10%">
													Oficina
												</td>
												<td align="left" width="30%">
													<nested:select
														property="operadorBean.idOficina" styleId="oficinasSelect">
														<nested:optionsCollection label="nombre" value="valor" property="oficinasList" />
													</nested:select>
												</td>
									         </tr>
									         <tr>	
						                          <td class="datos" align="left"> 
										           Nombre
										          </td>
										          <td align="left" >
										            <nested:text name="autorizacionesHomeForm" property="operadorBean.nombre" styleId="nombre" styleClass="input-upper" size="20" maxlength="80" onkeypress="jsValidaEnter('Consultar'); keyPressStr2(0)"/>
										          </td>		          
										          <td class="datos" align="right">
										            Paterno
										          </td>
										          <td align="left" >
										            <nested:text name="autorizacionesHomeForm" property="operadorBean.paterno" styleId="paterno" styleClass="input-upper" size="20" maxlength="80" onkeypress="jsValidaEnter('Consultar'); keyPressStr2(0)"/>
										          </td>		          
										          <td class="datos" align="right">
										            Materno
										          </td>
										          <td align="left" >
										            <nested:text  name="autorizacionesHomeForm" property="operadorBean.materno" styleId="materno" styleClass="input-upper" size="20" maxlength="80" onkeypress="jsValidaEnter('Consultar'); keyPressStr2(0)"/>
										          </td>
									          </tr>
									          <tr>
										          	<td colspan="6" height="8px"/>
									          </tr>
									          <tr>
									          	<td colspan="6" >
									          		<table width="40%">
									          			<tr>											          				
												          	<td align="left">
												          		<html:link href="javaScript:jsConsultar()" styleClass="boton" styleId="Consultar">Consultar</html:link>														          		
												          	</td>
												          	<td align="left">
			                    								<html:link action="catalogoOperadores" onclick="return jsLimpiar();" styleClass="boton">Limpiar</html:link>
												          	</td>
												          	<td align="left">
			                    								<html:link action="edicionOperador" styleClass="boton">Nuevo</html:link>
												          	</td>						          	
												          </tr>
									          		</table>
									          	</td>
										      </tr>				          
						                  </table>
							           </td>
							        </tr>
							   </table>
						</td>
					</tr>
					<tr>
						<td align="left">
							<display:table uid="catAnalistasTabla" id="analista"  
								name="autorizacionesHomeForm.attPagCatAnalistas.elementList"  partialList="true"  
								size="${autorizacionesHomeForm.attPagCatAnalistas.maxRows}" 
								pagesize="${autorizacionesHomeForm.attPagCatAnalistas.pageSize}" 
								class="EstiloFM"  style="Width: 100%;"
								excludedParams="*" 
								requestURI="/catalogoOperadores.do">								
							    <display:column title="Usuario" headerClass="hd11" style="Width:10%; text-align: center;">
							    	<nested:write name="analista" property="usuario" />
							    </display:column>
							    <display:column title="Nombre" headerClass="hd11" style="text-align: left; Width:40%">
							    	<nested:write name="analista" property="nombreCompletoN" />
							    </display:column>
							    <display:column title="Limite Fisicas" headerClass="hd11" style="text-align: right; Width:10%">
							    	<logic:present name="analista" property="limiteFisicas">
							    		<nested:write name="analista" property="limiteFisicas" format="$###,##0.00" />
							    	</logic:present>
							    	<logic:notPresent name="analista" property="limiteFisicas">
							    		$ 0.00
							    	</logic:notPresent>
							    </display:column>
							    <display:column title="Limite Morales" headerClass="hd11" style="text-align: right; Width:10%">
							    	<logic:present name="analista" property="limiteMorales">
							    		<nested:write name="analista" property="limiteMorales" format="$###,##0.00" />
							    	</logic:present>
							    	<logic:notPresent name="analista" property="limiteMorales">
							    		$ 0.00
							    	</logic:notPresent>
							    </display:column>
							    <display:column title="Oficina" headerClass="hd11" style="Width:10% text-align: center;">
							        <logic:present name="analista" property="oficina">
							    		<nested:write name="analista" property="oficina" />
							    	</logic:present>
							    	<logic:notPresent name="analista" property="oficina">
							    		OFICINA CENTRAL
							    	</logic:notPresent>
							    </display:column>
							    <display:column title="Perfill" headerClass="hd11" style="Width:10% text-align: center;">
							    	<nested:write name="analista" property="perfil" />
							    </display:column>
							    <display:column title="Editar" headerClass="hd1IAction" style="Width:10% text-align: center;">
							    	<html:link href="javaScript:jsAccion('${analista.idDatosPerNivel}','Editar')">
							    		<img src="../media/images/modificar.gif" alt="Editar" width="18px" height="12px" border="0" hspace="0" vspace="0"/>							    		
							    	</html:link>
							    </display:column>
							    <display:column title="Eliminar" headerClass="hd1IAction" style="Width:10% text-align: center;">
							    	<logic:notEqual name="autorizacionesHomeForm" property="facultadHabilitada" value="false">
								    	<html:link href="javaScript:jsAccion('${analista.idDatosPerNivel}','Eliminar');">
								    		<img src="../media/images/delete.gif" alt="Eliminar" width="18px" height="12px" border="0" hspace="0" vspace="0"/>
								    	</html:link>
							    	</logic:notEqual>
							    </display:column>
                  			</display:table>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<nested:hidden name="autorizacionesHomeForm" property="op" styleId="op"/>
	<nested:hidden name="autorizacionesHomeForm" property="idAnalista" styleId="idAnalista"/>
	<nested:hidden property="operadorBean.idDatosPerNivel" styleId="idDatosPerNivel"/>	
	<nested:hidden property="operadorBean.limiteFisicas" styleId="limiteFisicas"/>
	<nested:hidden property="operadorBean.limiteMorales" styleId="limiteMorales"/>
	<nested:hidden property="operadorBean.perfil" styleId="perfil"/>
</html:form>