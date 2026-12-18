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


	function jsgenerarToken() {
		if(document.getElementById('txtSolicitud').value == null || document.getElementById('txtSolicitud').value == "" ){
				alert("Ingresar numero de solicitud");
		}else{
				document.getElementById('op').value = 'consultar';
				document.forms[0].submit();
		}
	
	}	
	
	function jsConsultarFisicas() {
		if(document.getElementById('txtSolicitud').value == null || document.getElementById('txtSolicitud').value == "" ){
				alert("Ingresar numero de solicitud");
		}else{
				document.getElementById('op').value = 'guardar';
				document.getElementById('subOp').value = 'ConsultarPersona';
				document.forms[0].submit();
		}
	}	

	function jsEditarFisicas() {
		if(document.getElementById('txtSolicitud').value == null || document.getElementById('txtSolicitud').value == "" ){
				alert("Ingresar numero de solicitud");
		}else{
				document.getElementById('op').value = 'guardar';
				document.getElementById('subOp').value = 'GuardarPersona';
				document.forms[0].submit();
		}
	}	

	
</script>
<html:form method="POST" action="/AplicacionesIndividualesPucBucAction" >

	<table>
		<tr>
			<td align="center" class="SubTit" >
				Aplicaciones Individuales PucBuc para realizar ejecuciones y soportes fuera de calidad de datos y bandeja de entrada de formalizacion............................................................... 
			</td>
		</tr>	
	</table>
	<table border="1">

		<tr>
			<td class="datos" width="15%">
				Ingresar numero de solicitud:
			</td>
			<td align="left" width="15%" >
				<html:text property="txtSolicitud"  ></html:text>
			</td>
			<td align="left" width="70%" colspan="2">
				<html:radio property="operacion" title="Token" style="vertical-align:bottom" value="Token"   />Token
				<html:radio property="operacion" title="ConsultaDocs" style="vertical-align:bottom" value="ConsultaDocs"   />Consulta Docs
				<html:radio property="operacion" title="RecuperaDoc" style="vertical-align:bottom" value="RecuperaDoc"   />RecuperaDoc
				<html:radio property="operacion" title="Consulta" style="vertical-align:bottom" value="Consulta"   />Consulta
				<html:radio property="operacion" title="RecuperaPersona" style="vertical-align:bottom" value="RecuperaPersona"   />RecuperaP
				<html:radio property="operacion" title="Alta" style="vertical-align:bottom" value="Alta"   />Alta
				<html:radio property="operacion" title="Alta" style="vertical-align:bottom" value="Actualizar"   />Actualizar
				<html:radio property="operacion" title="Alta" style="vertical-align:bottom" value="Cliente"   />Cliente
			</td>
			<td align="left" width="15%">
				<html:button property="ejecutar" value="ejecutar" styleClass="boton"  onclick="jsgenerarToken();"/>
			</td>
		</tr>
		<tr>
			<td class="datos" colspan="4" width="100%">
				<html:textarea name="siafaForm" property="txtRespuesta" styleId="txtRespuesta" rows="10" cols="120" 
				></html:textarea>
			</td>
			
		</tr>
		</table>
	<table border="1">

		<tr>
			<td class="datos" width="15%">
				id actividad:
			</td>
			<td align="left" width="15%" >
				<html:text property="idActividad"  ></html:text>
			</td>
			<td class="datos" width="15%">
				id puc buc:
			</td>
			<td align="left" width="15%" >
				<html:text property="idPucBuc"  ></html:text>
			</td>

			<td align="left" width="15%">
				<html:button property="consultar" value="consultar" styleClass="boton"  onclick="jsConsultarFisicas();"/>
			</td>
			<td align="left" width="15%">
				<html:button property="ejecutar" value="ejecutar" styleClass="boton"  onclick="jsEditarFisicas();"/>
			</td>
		</tr>

		<tr>
			<td class="LabelRed" colspan="2">
					<nested:write name="siafaForm" property="mensajeExitoProceso"  />
			</td>
		</tr>
		
		<tr>
										<td>
										<table align="center" width="50%">
											<display:table name="siafaForm.listaPersona" pagesize="10" id="row" class="EstiloFM" style="datosConFondo" 
									      			   					   requestURI="/AplicacionesIndividualesPucBucAction.do" >

											    <display:column title="IdPersona" headerClass="hd11" style="text-align: left; Width:20%">
														<nested:write name="row" property="idPersona" />
											    </display:column>
											    <display:column title="Nombre" headerClass="hd11" style="text-align: center; Width:10%" >
														<nested:write name="row" property="nombre" />
											    </display:column>	
											    <display:column title="Paterno" headerClass="hd11" style="text-align: center; Width:10%" >
														<nested:write name="row" property="paterno" />
											    </display:column>									
											    <display:column title="Materno" headerClass="hd11" style="text-align: center; Width:10%" >
														<nested:write name="row" property="materno" />
											    </display:column>									
											    <display:column title="FechaNacimiento" headerClass="hd11" style="text-align: center; Width:10%" >
														<nested:write name="row" property="fechaNacimiento" />
											    </display:column>	
											    <display:column title="Rfc" headerClass="hd11" style="text-align: center; Width:10%" >
														<nested:write name="row" property="rfc" />
											    </display:column>	
											    <display:column title="Actividad" headerClass="hd11" style="text-align: center; Width:10%" >
														<nested:write name="row" property="actividad" />
											    </display:column>	
											    <display:column title="IdPuc" headerClass="hd11" style="text-align: center; Width:10%" >
														<nested:write name="row" property="idPuc" />
											    </display:column>	
											    								
											</display:table>
								       </table>
   									   </td>
		</tr>
		
		
		
	</table>
	
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
	
</html:form>
