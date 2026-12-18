<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>


</script>
		<script language="javascript"
			src="<%=request.getContextPath()%>/scripts/simula.js">
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'>
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/interface/vehiculos.js'>
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/interface/calculos.js'>
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/interface/cotiza.js'>
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'>
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/engine.js'>
</script>
		<script type='text/javascript'
			src='<%=request.getContextPath()%>/dwr/util.js'>
</script>


<script type="text/javascript">
	function guardar() {
		if(autorizacionesHomeForm.obs.value!=''){
			autorizacionesHomeForm.op.value = 'Guardar';
			autorizacionesHomeForm.nota.value = '';
			mostrarMascara();
			autorizacionesHomeForm.submit();
		}else{
			alert('Favor de ingresar alguna observación.')
		}
	}
	
	
	function jsInvocarNotas(){
		var idProsOper = document.getElementById("solicitud.cliente.idProsOper").value;
		window.open("<%=request.getContextPath()%>/NotasInternas.do?idProsOper="+idProsOper,"", "width=800,height=800,scrollbars=YES,modal=yes");
	}

	function jsInvocarNotasPendientes(){
		var idProsOper = document.getElementById("solicitud.cliente.idProsOper").value;
		window.open("<%=request.getContextPath()%>/NotasPendientesAction.do?idProsOper="+idProsOper,"", "width=800,height=800,scrollbars=YES,modal=yes");
	}
	
	function jsBotonNotas(){
		var idProsOper = document.getElementById("solicitud.cliente.idProsOper").value;
					    cobranza.getPerfilXusuario(idProsOper,function(resul){
					    	if(resul==102 || resul==103 ||resul==104 ||resul==131 ||resul==132 || resul==138 || resul==0 ){
					    		var elem = document.getElementById('dvObservaciones');
								elem.style.display="block";
					    	}
			   			});    
	}
	
	function jsBotonNotasPendientes(){
		var idProsOper = document.getElementById("solicitud.cliente.idProsOper").value;
					    cobranza.getPerfilXusuario(idProsOper,function(resul){
					    	if(resul==102 || resul==103 ||resul==104 ||resul==131 ||resul==132 || resul==138 || resul==0 ){
					    		var elem = document.getElementById('dvNotasPendientes');
								elem.style.display="block";
					    	}
			   			});    
	}
	
	window.onload = function(){
		jsBotonNotas();
		jsBotonNotasPendientes();
		iniciaMascara();
	};
	
</script>
<table width=100% border="0">
	<tr>
		<td>
			<table width="100%" border="0">
				<tr>
					<td align="left" class="SubTit">
						<bean:message
							key="autorizaciones.observaciones.listado.observaciones" />
					</td>
				</tr>

				<tr>
					<td>
						<table>
							<tr>
								<td class="datos3">
									<bean:message
										key="autorizaciones.observaciones.ingresar.observaciones" />
								</td>
							</tr>
							<tr>
								<td>
									<div id="dvObservaciones" style="display: none;">
									<table border="0" width="100%">
											<tr>
											<td>
													<a href="#" type="button" class="boton" id="btnPrint" onclick="jsInvocarNotas()" >Notas</a>
											</td>
											<tr>					
									</table>
									</div>
									
								</td>

								<td>
									<textarea rows="2" cols="80" name="obs" onblur="trimTextBox(this);eliminarDobleEspacio(this);" ></textarea>
								</td>
								<td>
									<botonTag:imageLink img="save.png" action="Guardar" id="guardar" call="JavaScript:guardar();" page="pgAutorizacionesObservaciones" key="btnAutorizacionesObservacionesGuardar"  />
								</td>
								
								
								<td>
									<div id="dvNotasPendientes" style="display: none;">
									<table border="0" width="100%">
											<tr>
											<td>
													<a href="#" type="button" class="boton" id="btnPrint" onclick="jsInvocarNotasPendientes()" >Notas Pendientes</a>
											</td>
											<tr>					
									</table>
									</div>
									
								</td>
								

							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<td class="mensaje">
						<logic:equal value="true" name="autorizacionesHomeForm" property="observacionRegistrada">
							La observación se registro correctamente.
						</logic:equal>
						<logic:equal value="false" name="autorizacionesHomeForm" property="observacionRegistrada">
							Error al registrar observación.
						</logic:equal>
						<logic:equal value="true" name="autorizacionesHomeForm" property="mensajeAutorizacionDenegada">
							La Autorización ha sido DENEGADA debido a EXPEDIENTE NO REVISADO .
						</logic:equal>
					</td>
				</tr>
			</table>
		</td>
	</tr>
	
	
	
	<tr>
		<td valign="top" align="left" colspan="2">
			<display:table name="autorizacionesHomeForm.observacionesPerfil"
				class="EstiloFM"  style="Width: 100%;"
				id="observ">
				<display:column title="Fecha" headerClass="hd11" style="Width:10%; text-align: center;" >
					<nested:write property="fechaObservacion" name="observ" format="dd/MM/yyyy H:mm"/>
				</display:column>
				<display:column property="observacion" title="Observaciones" headerClass="hd11" style="Width:70%; text-align: left;" />
				<display:column property="usuario" title="Usuario" headerClass="hd11" style="Width:10%; text-align: center;"/>
				<display:column property="perfil" title="Perfil" headerClass="hd11" style="Width:10%; text-align: center;"/>
			</display:table>
		</td>
	</tr>
	<nested:hidden name="autorizacionesHomeForm" property="nota" styleId="nota" />
	<nested:hidden name="autorizacionesHomeForm" property="idProsOper" styleId="idProsOper" />
	<nested:hidden name="autorizacionesHomeForm" property="solicitud.cliente.idProsOper" styleId="solicitud.cliente.idProsOper" />
</table>