<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>


<script type="text/javascript">
	
	var windPlazos;
	
	function jsClosePlazos() {
		windPlazos.hide();	
		siafaForm.op.value = 'init';
		siafaForm.submit(); 
	}
	
	function linkVentana(url,strDiv,wind,strWind,pWidth,pHeight) {
		var iframe = Ext.get(strWind);		
		if(!iframe) {			
			if (strWind == 'windPlazos') {
				windPlazos = generarVentana(url,strDiv,strWind,pWidth,pHeight);
				windPlazos.show();
			}
		} else {
	        iframe.dom.src = url;
	        wind.show();
		}
	}
	
	function generarVentana(url,strDiv,strWind,pWidth,pHeight) {
		
		return new Ext.Window({
	            applyTo     : strDiv,
	            layout      : 'fit',
	            width       : pWidth,
	            height      : pHeight,
	            y			: 10,
	            closable	: true,
	            closeAction: 'hide',
	            plain       : true,
	            modal		: true,
	            draggable	: false,
	            expandOnShow  : true,
	            html: '<iFrame src="'+url+'" name="'+strWind+'" id="'+strWind+'" style="width: '+pWidth+'px; height: '+pHeight+'px;" frameborder="0"></iFrame>'
	        });
	}
	
	function jsEditar(cveTarifa, modelo) {
		var uri='<%=request.getContextPath()%>/catalogos/tarifaPlazosEdicion.do?';
		uri = uri + 'op=init';
		uri = uri + '&modelo=' + modelo;
		uri = uri + '&antiguedad=' + siafaForm.antiguedad.value;
		uri = uri + '&idEntidad=' + siafaForm.idEntidad.value;
		linkVentana(uri, 'divPlazos', windPlazos, 'windPlazos', 550, 220);
	}

	function jsNuevo(idEmpresa) {
		var uri='<%=request.getContextPath()%>/catalogos/tarifaPlazosEdicion.do?';
		uri = uri + 'op=init';
		uri = uri + '&antiguedad=' + siafaForm.antiguedad.value;
		uri = uri + '&idEntidad=' + siafaForm.idEntidad.value;
		linkVentana(uri, 'divPlazos', windPlazos, 'windPlazos', 550, 220);
	}

	function jsCancelar() {
		siafaForm.op.value = 'cancelar';
		siafaForm.submit(); 	
	}
	
</script>

<html:form method="POST" action="/catalogos/tarifaPlazos">
	
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td>
				<div id="divPlazos" style="visibility: false;"/>
			</td>
		</tr>
		<tr>
			<td height="15px"></td>
		</tr>
		<logic:equal name="siafaForm" property="idTipoAutoTarifa" value="1">
			<tr>
				<td align="center" width="100%" class="Estilo3">
						Solo tarifas aplicables a vehiculos seminuevos
				</td>
			</tr>
			<tr>
				<td height="35px"></td>
			</tr>
			<tr>
				<td align="right"> 
					<table align="right" width="180px">
						<tr>
							<td>
								<html:link href="javaScript:jsCancelar()" styleClass="boton" styleId="CancelarBtn">
									Regresar
								</html:link>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</logic:equal>
		<logic:notEqual name="siafaForm" property="idTipoAutoTarifa" value="1">
			<tr>
				<td align="center" > 
					<display:table 
						name="siafaForm.plazosList" id="row" 
						pagesize="12"
						class="EstiloFM" style="text-align: center;"
						requestURI="/catalogos/tarifas.do">
						<display:column title="Modelo" style="Width:120px; text-align: center;" >
							<html:link href="javaScript:jsEditar('${row.cveTarifa}','${row.modelo}')" >																
								<nested:write name="row" property="modelo" />
							</html:link>
						</display:column>
						<display:column title="Plazo Minimo" style="Width:100px; text-align: center;" >
							<html:link href="javaScript:jsEditar('${row.cveTarifa}','${row.modelo}')" >
								<nested:write name="row" property="plazoMin" />
							</html:link>
						</display:column>
						<display:column title="Plazo Máximo" style="Width:100px; text-align: center;" >
							<html:link href="javaScript:jsEditar('${row.cveTarifa}','${row.modelo}')" >
								<nested:write name="row" property="plazoMax" />
							</html:link>
						</display:column>
					</display:table>
				</td>
			</tr>
			<tr>
				<td height="20px">
				</td>
			</tr>
			<tr>
				<td align="right"> 
					<table align="right" width="180px">
						<tr>
							<td>
								<html:link href="javaScript:jsNuevo()" styleClass="boton"
									styleId="GuardarBtn">
									<bean:message key="boton.nuevo" />
								</html:link>
							</td>
							<td>
								<html:link href="javaScript:jsCancelar()" styleClass="boton" styleId="CancelarBtn">
									<bean:message key="boton.back" />
								</html:link>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</logic:notEqual>
	</table>
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="idEntidad" styleId="idEntidad" />
	<html:hidden name="siafaForm" property="antiguedad" styleId="antiguedad" />
</html:form>
