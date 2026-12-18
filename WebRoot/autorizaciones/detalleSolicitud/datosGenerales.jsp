<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<script language="javascript">

	var winds2;

	function jsCalificar(){		
		var idProsOper =document.getElementById('solicitud.idProsOper').value;
		var uri='calificacion.do?idProsOper=' + idProsOper + '&idPersona=' + autorizacionesHomeForm.idPersona.value + '&prescriptor=' + autorizacionesHomeForm.prescriptor.value;
		linkTree1(uri);
		winds2.show();
	}
	
	function jsCloseCalificar(){
		winds2.hide();	
	}
	
	function consultaPorCriterio(){
		winds2.hide();
		document.forms[0].target = '_self';
		document.forms[0].op.value = 'Redireccionar';
		document.forms[0].submit();	
	}

	function generateWin1(url){
    	return new Ext.Window({
                applyTo     : 'ventana1',
                layout      : 'fit',
                width       : 1000,
                height      : 465,
                y			: 10,
                closable	: false,
                plain       : true,
                modal		: true,
                draggable	: false,
                expandOnShow  : true,
                html: '<iFrame src="'+url+'" name="treeWind1" id="treeWind1"   style="width: 1000px; height: 465px;" frameborder="0"></iFrame>'
            });
    }
	
	function linkTree1(uri){
		
		if(!winds2){
			winds2=generateWin1(uri);
		}
		else if(winds2){
			var iframe = Ext.get('treeWind1');				  		 	
	            iframe.dom.src =uri;
		}
	}
</script>
<tr>
	<td align="center" class="SubTit" width="100%">
		<bean:message key="Autorizaciones.DetalleSolicitud.Titulo" />
	</td>
</tr>
<tr>
	<td height="8px"></td>
</tr>
<tr>
	<td width="100%">
		<table width="100%" border="0">
			<tr>
				<td width="10px"></td>
				<td>
					<table width="100%" border="0">
						
						<tr>
							<td class="datos3" valign="top" width="5%">
								<bean:message key="autorizaciones.encabezado.prescriptor" />
								:&nbsp;
							</td>
							<td class="input-upper" valign="top" width="25%">
								<bean:write name="autorizacionesHomeForm" property="prescriptor" />
							</td>
							<td class="datos3" valign="top" width="5%">
								<bean:message key="autorizaciones.encabezado.oficina" />
								:
							</td>
							<td class="input-upper" valign="top" width="10%">
								<bean:write name="autorizacionesHomeForm" property="oficina" />
							</td>
							<td class="datos3" valign="top" width="5%">
								<bean:message key="autorizaciones.encabezado.asesor" />
								:
							</td>
							<td class="input-upper" valign="top" colspan="2">
								<bean:write name="autorizacionesHomeForm" property="asesor" />
							</td>
							<td align="right" width="20%">
								<logic:equal value="true" name="autorizacionesHomeForm" property="mostrarCalificar">
									<html:link href="javaScript:jsCalificar()" styleClass="boton"
										styleId="Consultar">Calificar</html:link>
								</logic:equal>
							</td>
						</tr>

						<tr>
							<td class="datos3" valign="top">
								<bean:message key="autorizaciones.encabezado.cliente" />
								:
							</td>
							<td class="input-upper" valign="top">
								<logic:present name="autorizacionesHomeForm" property="solicitud.cliente">
									<bean:write name="autorizacionesHomeForm" property="solicitud.cliente.nombreCompletoN" />
								</logic:present>	
							</td>
							<td class="datos3" valign="top">
								<bean:message key="autorizaciones.encabezado.solicitud" />
								:
							</td>
							<td class="input-upper" valign="top">
								<bean:write name="autorizacionesHomeForm" property="solicitud.idProsOper" />
							</td>
							<td class="datos3" valign="top">
								<bean:message key="autorizaciones.encabezado.estatus" />
								:
							</td>
							<td class="input-upper" valign="top">
								<logic:present name="autorizacionesHomeForm" property="solicitud.cliente">
									<bean:write name="autorizacionesHomeForm" property="solicitud.cliente.prospectoOperaciones.catStatusOperacion.descripcion" />
								</logic:present>
							</td>
							<td valign="top" colspan="2">
								<table cellpadding="0" cellspacing="0" border="0" width="100%">
									<tr>
										<td class="datos3" valign="top" width="35%">
											<bean:message
												key="autorizaciones.encabezado.fechadeSolicitud" />
											:
										</td>
										<td class="input-upper" valign="top">
											<logic:present name="autorizacionesHomeForm" property="solicitud.cliente">
												<bean:write name="autorizacionesHomeForm" property="solicitud.cliente.prospectoOperaciones.fechaEntrada" formatKey="formato.fechas" />
											</logic:present>
										</td>
									</tr>
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<table width="100%" cellpadding="0" cellspacing="0">
									<tr>
										<td class="datos3" valign="top" width="50%">
											<bean:message
												key="autorizaciones.encabezado.saldoInsolutoVigentes" />
											:
										</td>
										<td class="input-upper" valign="top" width="50%">
											<bean:write name="autorizacionesHomeForm"
												property="importeInsolutoOperacionesVigentes"
												format="$ ###,##0.00" />
										</td>
									</tr>
								</table>
							</td>

							<td colspan="2">
								<table width="100%" cellpadding="0" cellspacing="0">
									<tr>
										<td class="datos3" valign="top" width="67%">
											<bean:message key="autorizaciones.encabezado.saldoAprobadas" />
											:
										</td>
										<td class="input-upper" valign="top" width="33%">
											<bean:write name="autorizacionesHomeForm"
												property="importeSolicitudesAprobadas" format="$ ###,##0.00" />
										</td>
									</tr>
								</table>
							</td>
							<td colspan="2">
								<table width="100%" cellpadding="0" cellspacing="0">
									<tr>
										<td class="datos3" valign="top" width="67%">
											<bean:message
												key="autorizaciones.encabezado.impagadosTitular" />
											:
										</td>
										<td class="input-upper" valign="top" width="33%">
											<bean:write name="autorizacionesHomeForm"
												property="importeImpagadosTitular" format="$ ###,##0.00" />
										</td>
									</tr>
								</table>
							</td>
							<td colspan="2">
								<table width="100%" cellpadding="0" cellspacing="0">
									<tr>
										<td class="datos3" valign="top" width="35%">
											<bean:message key="autorizaciones.encabezado.impagadosAvales" />
											:
										</td>
										<td class="input-upper" valign="top">
											<bean:write name="autorizacionesHomeForm"
												property="importeImpagadosAvales" format="$ ###,##0.00" />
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
	<td height="8px"></td>
</tr>
<html:hidden name="autorizacionesHomeForm" property="solicitud.idProsOper"/>
<html:hidden name="autorizacionesHomeForm" property="idPersona"/>
<html:hidden name="autorizacionesHomeForm" property="prescriptor"/>
