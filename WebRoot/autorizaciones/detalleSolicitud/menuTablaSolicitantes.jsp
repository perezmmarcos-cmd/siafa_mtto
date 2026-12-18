<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="http://java.sun.com/jstl/core" prefix="c"%>

<script language="javascript">

	function jsAccion(opcion,idPersona,rfc,tipoPersona,tipoSolicitante) {
		autorizacionesHomeForm.op.value = opcion;
		document.getElementById("solicitante.idPersona").value = idPersona;
		document.getElementById("solicitante.id.rfc").value = rfc;
		document.getElementById("solicitante.tipoPersona").value = tipoPersona;
		document.getElementById("solicitante.id.tipoSolicitante").value = tipoSolicitante;
		autorizacionesHomeForm.submit();
	}
	
</script>
<table width="100%" border="0" align="left" cellpadding="0"
	cellspacing="0">
	<tr><td height="5px"></td></tr>	
	<tr>
		<td align="left">
			<table width="100%" border="0">
				<tr><td>
						<display:table name="solicitantesList" id="solicitante" 
						    class="EstiloFM"  style="Width: 100%;" 
							requestURI="submenuDetalleAction.do">
							
							<display:column title="RFC" headerClass="hd11"  
								style="Width:10%; text-align: center;">
								<html:link href="javascript:jsAccion('Consultar_${solicitante.id.tipoSolicitante}','${solicitante.idPersona}','${solicitante.id.rfc}','${solicitante.tipoPersona}','${solicitante.id.tipoSolicitante}');">
									${solicitante.id.rfc}
								</html:link>
							</display:column>
							<display:column title="Nombre" headerClass="hd11"
								style="Width:30%; text-align: left;">
								<html:link href="javascript:jsAccion('Consultar_${solicitante.id.tipoSolicitante}','${solicitante.idPersona}','${solicitante.id.rfc}','${solicitante.tipoPersona}','${solicitante.id.tipoSolicitante}');">
									${solicitante.nombreCompletoN}
								</html:link>
							</display:column>
							<display:column title="Tipo" headerClass="hd11"
								style="Width:10%; text-align: center;">
								<html:link href="javascript:jsAccion('Consultar_${solicitante.id.tipoSolicitante}','${solicitante.idPersona}','${solicitante.id.rfc}','${solicitante.tipoPersona}','${solicitante.id.tipoSolicitante}');">
									${solicitante.id.tipoSolicitante}
								</html:link>	
							</display:column>
							<display:column 
							    title="Relacion"
								headerClass="hd11" style="Width:25%; text-align: center;">
								<html:link href="javascript:jsAccion('Consultar_${solicitante.id.tipoSolicitante}','${solicitante.idPersona}','${solicitante.id.rfc}','${solicitante.tipoPersona}','${solicitante.id.tipoSolicitante}');">
								${solicitante.relacionConTitular==null?'-':solicitante.relacionConTitular}
								</html:link>
							</display:column>
							<display:column 
							    title="Cargo Publico"
								style="Width:25%; text-align: center;" headerClass="hd11">
								<html:link href="javascript:jsAccion('Consultar_${solicitante.id.tipoSolicitante}','${solicitante.idPersona}','${solicitante.id.rfc}','${solicitante.tipoPersona}','${solicitante.id.tipoSolicitante}','${solicitante.idAccesorio}');">
								${(solicitante.paterno == null and solicitante.materno == null)?'-':(solicitante.cargoPublico==null?'N':solicitante.cargoPublico)}								
								</html:link>
							</display:column>
						</display:table>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
<nested:hidden name="autorizacionesHomeForm" property="solicitante.id.rfc"/>
<nested:hidden name="autorizacionesHomeForm" property="solicitante.id.tipoSolicitante" />
<nested:hidden name="autorizacionesHomeForm" property="solicitante.tipoPersona" />
<nested:hidden name="autorizacionesHomeForm" property="solicitante.idPersona" />