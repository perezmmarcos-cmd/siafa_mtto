<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp"%>
<script type="text/javascript">

function jsCancelar() {
	window.parent.jsCloseNuevo();
}

function jsGuardar(idEmpresa) {
	if (jsRequeridos()) {
		habilitar(true);
		var selOrigen = document.getElementById('cartera.catCartera.idTipoCartera');
		for (i = 0; i < selOrigen.options.length; i++) {
			if (selOrigen.options[i].selected) {
				if (selOrigen.options[i].value == 1) {
					document.getElementById('cartera.parametro').value = document.getElementById('statusOperacion.cveStatus').value;
				} else if (selOrigen.options[i].value == 2) {
					document.getElementById('cartera.parametro').value = document.getElementById('estado.cveEstado').value;
				} else if (selOrigen.options[i].value == 3) {
					quitaFormatoNumerico(document.getElementById('monto'));
					document.getElementById('cartera.parametro').value = document.getElementById('monto').value;
				} else if (selOrigen.options[i].value == 4) {
					document.getElementById('cartera.parametro').value = document.getElementById('impagados').value;
				}
			}
		}
		frmCarteras.op.value = 'guardar';
		frmCarteras.submit();
	}
}

function jsRequeridos() {

	if (jsValidarRequeridos(
			"cartera.descripcion,cartera.catCartera.idTipoCartera", frmCarteras)) {
		var selOrigen = document
				.getElementById('cartera.catCartera.idTipoCartera');
		for (i = 0; i < selOrigen.options.length; i++) {
			if (selOrigen.options[i].selected) {
				if (selOrigen.options[i].value == 1) {
					return jsValidarRequeridos("statusOperacion.cveStatus",frmCarteras);
				} else if (selOrigen.options[i].value == 2) {
					return jsValidarRequeridos("estado.cveEstado", frmCarteras);
				} else if (selOrigen.options[i].value == 3) {
					return jsValidarRequeridos("monto", frmCarteras);
				} else if (selOrigen.options[i].value == 4) {
					return jsValidarRequeridos("impagados", frmCarteras);
				}
			}
		}
	} else {
		return false;
	}
	return true;
}function jsParametro(selOrigen){
	for (i=0; i<selOrigen.options.length; i++) {
	    if (selOrigen.options[i].selected) {
	    	if (esDecimal(document.getElementById('cartera.parametro').value)){
			 	quitaFormatoNumerico(document.getElementById('cartera.parametro'));
			 }
	      if (selOrigen.options[i].value == 1){
	    	 comboVisible(document.getElementById('div1'), 'visible');
	    	 comboVisible(document.getElementById('div2'), 'hidden');
			 comboVisible(document.getElementById('div3'), 'hidden');
			 comboVisible(document.getElementById('div4'), 'hidden');
			 if (cveTipoCartera == 1){
			 	document.getElementById('statusOperacion.cveStatus').value = document.getElementById('cartera.parametro').value;
			 }
	      } else if (selOrigen.options[i].value == 2){
	    	  comboVisible(document.getElementById('div2'), 'visible');
	  		  comboVisible(document.getElementById('div1'), 'hidden');
			  comboVisible(document.getElementById('div3'), 'hidden');
			  comboVisible(document.getElementById('div4'), 'hidden');
			  if (cveTipoCartera == 2){
			  	document.getElementById('estado.cveEstado').value = document.getElementById('cartera.parametro').value;
			  }
	      } else if (selOrigen.options[i].value == 3){
	    	  comboVisible(document.getElementById('div3'), 'visible');
	    	  comboVisible(document.getElementById('div2'), 'hidden');
			  comboVisible(document.getElementById('div1'), 'hidden');
			  comboVisible(document.getElementById('div4'), 'hidden');
			  if (cveTipoCartera == 3){
			  	document.getElementById('monto').value = document.getElementById('cartera.parametro').value;
			  	formatoNumerico(document.getElementById('monto'));
			  }
		  } else if (selOrigen.options[i].value == 4){
			  comboVisible(document.getElementById('div4'), 'visible');
	    	  comboVisible(document.getElementById('div3'), 'hidden');
	    	  comboVisible(document.getElementById('div2'), 'hidden');
			  comboVisible(document.getElementById('div1'), 'hidden');
			  if (cveTipoCartera == 4){
			  	document.getElementById('impagados').value = document.getElementById('cartera.parametro').value;
			  }
	      } else {
	    	comboVisible(document.getElementById('div2'), 'hidden');
			comboVisible(document.getElementById('div1'), 'hidden');
			comboVisible(document.getElementById('div3'), 'hidden');
			comboVisible(document.getElementById('div4'), 'hidden');
	      }
	    }
	  }
	}
	
	function habilitar(ban){
		document.getElementById('cartera.catCartera.idTipoCartera').disabled = !ban;
		document.getElementById('statusOperacion.cveStatus').disabled = !ban;
		document.getElementById('estado.cveEstado').disabled = !ban;
		document.getElementById('monto').disabled = !ban;
		document.getElementById('impagados').disabled = !ban;
	}
	
	function limpiarAuxiliares(){
		document.getElementById('statusOperacion.cveStatus').value = null;
		document.getElementById('estado.cveEstado').value = null;
		document.getElementById('monto').value = '';
		document.getElementById('impagados').value = '';
	}
	
	var idTipoCarteraSalvada;
	
	function jsCarga(){
		cveTipoCartera = document.getElementById('cartera.catCartera.idTipoCartera').value;
		limpiarAuxiliares();
		jsParametro(document.getElementById('cartera.catCartera.idTipoCartera'));
		if (document.getElementById('pantalla').value == 'edicion' && document.getElementById('editable').value == false){
			habilitar(false);
		}
	}
</script>

<html:form method="POST" action="/cobranza/carteras">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="datos" align="left" width="11%">
							<bean:message key="cobranza.catCarteras.lbl.descripcion" />
						</td>
						<td align="left" width="89%">
							<nested:text name="frmCarteras" property="cartera.descripcion"
								styleId="cartera.descripcion" size="70" />
							<span class="Estilo3">*</span>
						</td>
					</tr>
					<tr height="10px"></tr>
					<tr height="10px">
						<td colspan="2">
							<table width="100%" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td class="datos" align="left" width="15%">
										<bean:message key="cobranza.catCarteras.lbl.tipoCartera" />
									</td>
									<td align="left" width="25%">
										<nested:select name="frmCarteras"
											property="cartera.catCartera.idTipoCartera"
											styleId="cartera.catCartera.idTipoCartera"
											onchange="jsParametro(this)">
											<logic:equal name="frmCarteras" property="editable"
												value="true">
												<html:option key="seleccionar" value="null" ></html:option>
											</logic:equal>
											<nested:optionsCollection name="frmCarteras"
												property="tipoCarteraList" value="idTipoCartera"
												label="descripcion" />
										</nested:select>
										<logic:equal name="frmCarteras" property="editable"
											value="true">
											<span class="Estilo3">*</span>
										</logic:equal>
									</td>
									<td align="left" width="60%">
										<div id="div1" style="position: relative;" align="left">
											<table>
												<tr>
													<td align="left" width="30%">
														Estatus de la Solicitud:
													</td>
													<td align="left" width="70%" class="datos">
														<nested:select name="frmCarteras" property="statusOperacion.cveStatus" styleId="statusOperacion.cveStatus">
															<html:option key="seleccionar" value="null" ></html:option>
															<nested:optionsCollection name="frmCarteras" property="estatusOperacionesList" value="cveStatus" label="descripcion" />
														</nested:select>
														<logic:equal name="frmCarteras" property="editable"
															value="true">
															<span class="Estilo3">*</span>
														</logic:equal>
													</td>
												</tr>
											</table>
										</div>
										<div id="div2" style="position: static;" align="left">
											<table>
												<tr>
													<td align="left" width="30%">
														Zona (Estado):
													</td>
													<td align="left" width="70%" class="datos">
														<nested:select name="frmCarteras"
															property="estado.cveEstado" styleId="estado.cveEstado">
															<html:option key="seleccionar" value="null" ></html:option>
															<nested:optionsCollection name="frmCarteras"
																property="estadosList" value="cveEstado"
																label="descripcion" />
														</nested:select>
														<logic:equal name="frmCarteras" property="editable"
															value="true">
															<span class="Estilo3">*</span>
														</logic:equal>
													</td>
												</tr>
											</table>
										</div>
										<div id="div3" style="position: static;" align="left">
											<table>
												<tr>
													<td align="left" width="30%">
														Monto:
													</td>
													<td align="left" width="70%" class="datos">

														<nested:text name="frmCarteras" property="monto"
															styleId="monto" size="21"
															onkeypress="return jsSoloNumeros(20,this);"
															onfocus="quitaFormatoNumerico(this); if(this.value == 0) this.value='';"
															onblur="if(this.value != '') formatoNumerico(this);"
															styleClass="input-upper" style="text-align: right;" />
														<logic:equal name="frmCarteras" property="editable"
															value="true">
															<span class="Estilo3">*</span>
														</logic:equal>
													</td>
												</tr>
											</table>
										</div>
										<div id="div4" style="position: static;" align="left">
											<table>
												<tr>
													<td align="left" width="30%">
														Recibos Impagados
													</td>
													<td align="left" width="70%" class="datos">
														<nested:text name="frmCarteras" property="impagados"
															styleId="impagados" size="21"
															onkeypress="return jsSoloNumeros(20,this);"
															styleClass="input-upper" style="text-align: right;" />
														<logic:equal name="frmCarteras" property="editable"
															value="true">
															<span class="Estilo3">*</span>
														</logic:equal>
													</td>
												</tr>
											</table>
										</div>
									</td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				<br />
			</td>
		</tr>
		<tr>
			<td height="50" align="right" colspan="5">
				<table align="right" width="180px">
					<tr>
						<td>
							<html:link href="javaScript:jsGuardar()" styleClass="boton"
								styleId="Agregar">
								<bean:message key="boton.guardar" />
							</html:link>
						</td>
						<td>
							<html:link href="javaScript:jsCancelar()" styleClass="boton"
								styleId="Agregar">
								<bean:message key="boton.cancelar" />
							</html:link>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<nested:hidden name="frmCarteras" property="op" />
	<nested:hidden name="frmCarteras" property="pantalla" />
	<nested:hidden name="frmCarteras" property="cartera.idCartera"
		styleId="carteraIdCartera" />
	<nested:hidden name="frmCarteras" property="editable"
		styleId="editable" />
	<nested:hidden name="frmCarteras" property="cartera.parametro"
		styleId="cartera.parametro" />
</html:form>
