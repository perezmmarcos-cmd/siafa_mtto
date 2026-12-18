<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>


<script type="text/javascript">
	
	var windCondicion;
	
	function jsCloseCondicion() {
		windCondicion.hide();	
		siafaForm.op.value = 'init';
		siafaForm.submit(); 
	}
	
	function linkVentana(url,strDiv,wind,strWind,pWidth,pHeight) {
		var iframe = Ext.get(strWind);		
		if(!iframe) {			
			if (strWind == 'windCondicion') {
				windCondicion = generarVentana(url,strDiv,strWind,pWidth,pHeight);
				windCondicion.show();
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
	
	function jsEditar(idCondicion) {
		
		var uri='<%=request.getContextPath()%>/catalogos/tarifaCondicionEdicion.do?';
		uri = uri + 'op=init';		
		uri = uri + '&idCondicion=' + idCondicion;
		uri = uri + '&idEntidad=' + siafaForm.idEntidad.value;
		linkVentana(uri, 'divCondiciones', windCondicion, 'windCondicion', 850, 250);
	}

	function jsNuevo() {
		var uri='<%=request.getContextPath()%>/catalogos/tarifaCondicionEdicion.do?';
		uri = uri + 'op=init';		
		uri = uri + '&idEntidad=' + siafaForm.idEntidad.value;
		linkVentana(uri, 'divCondiciones', windCondicion, 'windCondicion', 850, 250);
	}

	function jsCancelar() {
		siafaForm.op.value = 'cancelar';
		siafaForm.submit(); 	
	}
	
</script>

<html:form method="POST" action="/catalogos/tarifaCondiciones">
	
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td>
				<div id="divCondiciones" style="visibility: false;"/>
			</td>
		</tr>
		<tr>
			<td height="50px"></td>
		</tr>
		<tr>
			<td align="center" > 
				<display:table 
					name="siafaForm.condicionesList" id="row" 
					pagesize="5"
					class="EstiloFM" style="text-align: center;"
					requestURI="/catalogos/tarifaCondiciones.do">
					<display:column title="Plazo Minimo" style="Width:120px; text-align: center;" >
						<html:link href="javaScript:jsEditar('${row.idCondicion}')" >																
							<nested:write name="row" property="plazoInicial" />
						</html:link>
					</display:column>
					<display:column title="Plazo Máximo" style="Width:100px; text-align: center;" >
						<html:link href="javaScript:jsEditar('${row.idCondicion}')" >
							<nested:write name="row" property="plazoFinal" />
						</html:link>
					</display:column>
					<display:column title="Tasa Base" style="Width:100px; text-align: center;" >
						<html:link href="javaScript:jsEditar('${row.idCondicion}')" >
							<nested:write name="row" property="tasaBase" />
						</html:link>
					</display:column>
					
					<display:column title="Comisión Prescriptor" style="Width:100px; text-align: center;" >
						<html:link href="javaScript:jsEditar('${row.idCondicion}')" >
							<nested:write name="row" property="comisionPrescriptor" />
						</html:link>
					</display:column>
					<display:column title="Comisión Apertura" style="Width:100px; text-align: center;" >
						<html:link href="javaScript:jsEditar('${row.idCondicion}')" >
							<nested:write name="row" property="comisionApertura" />
						</html:link>
					</display:column>
					<display:column title="Enganche" style="Width:100px; text-align: center;" >
						<html:link href="javaScript:jsEditar('${row.idCondicion}')" >
							<nested:write name="row" property="enganche" />
						</html:link>
					</display:column>
					<display:column title="Comisión UDI" style="Width:100px; text-align: center;" >
						<html:link href="javaScript:jsEditar('${row.idCondicion}')" >
							<nested:write name="row" property="comisionUDI" />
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
							<html:link href="javaScript:jsNuevo()" styleClass="boton" styleId="GuardarBtn">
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
	</table>
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="idEntidad" styleId="idEntidad" />
	<html:hidden name="siafaForm" property="antiguedad" styleId="antiguedad" />
</html:form>
