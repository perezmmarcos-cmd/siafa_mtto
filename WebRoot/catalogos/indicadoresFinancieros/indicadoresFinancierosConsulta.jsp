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

	var windNuevo;
	
	function jsCloseNuevo(){
		windNuevo.hide();	
	}
	
	function generateNuevo(url) {
		return new Ext.Window({
	            applyTo     : 'divEdicion',
	            layout      : 'fit',
	            width       : 800,
	            height      : 200,
	            y			: 10,
	            closable	: true,
	            closeAction: 'hide',
	            plain       : true,
	            modal		: true,
	            draggable	: false,
	            expandOnShow  : true,
	            html: '<iFrame src="'+url+'" name="windNuevo" id="windNuevo"   style="width: 800px; height: 200px;" frameborder="0"></iFrame>'
	        });
	}
	
	function linkNuevo(uri) {
		
		if(!windNuevo){
			windNuevo=generateNuevo(uri);
		}
		else if(windNuevo){ 
			var iframe = Ext.get('windNuevo');				  		 	
	            iframe.dom.src =uri;
		}
	}
	
	function jsNuevo(){
		if (!jsRequeridosTodos("idIndicador", document.siafaForm)) {
			alert('Indicador Financiero es requerido');
			return;
		}
		var idIndicador = document.getElementById('idIndicador').value;
		var uri='<%=request.getContextPath()%>/catalogos/indicadoresFinancierosNuevo.do?op=' +'init' +  '&idIndicador='+ idIndicador ;
		linkNuevo(uri);
		windNuevo.show();
	}
	
	function jsConsultar() {
		document.getElementById("op").value = "consultar";
		document.forms[0].submit();
	}
	
	function jsVerificarF5() {
		var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}
	
	
	
</script>

<html:form method="POST" action="/catalogos/indicadoresFinancieros">


<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td class="SubTit" align="left">Indicadores Financieros</td>
	</tr>
	<tr>
</tr>
</table>
<br/>
<br/>
<br/>
<table width="80%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td>	
			<table width="450px" align="left" border="0">
				<tr>
					<td width="100px" class="datos" align="left">
						Indicador:
					</td>
					<td width="100px" align="left">
						<html:select name="siafaForm" property="idIndicador" styleId="idIndicador" size="30px">
	                		<html:option value="" key="seleccionar" />
							<html:optionsCollection property="indicadoresList" label="descripcion" value="clave" />
						</html:select>
					</td>
					<td width="250px" align="right">
						<table>
							<tr>
								<td height="50" align="left">
									<html:link href="javaScript:jsConsultar()" styleClass="boton"
										styleId="ConsultarLnk">
										<bean:message key="boton.consultar" />
									</html:link>
									<html:link  href="javaScript:jsNuevo()" styleClass="boton" 
										styleId="NuevoLnk">
										<bean:message key="boton.nuevo" />
									</html:link>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>  
		</td>
	</tr>
	<tr height="20px"/>
	<tr>
		<td align="center">
				<display:table uid="indicadoresFinancieros" id="indicador" name="siafaForm.cotizacionesList"
					pagesize="15"
					size="15"					
					class="EstiloFM" 
					requestURI="/catalogos/indicadoresFinancieros.do?op=consultar">
					<display:column title="Fecha Cotización" headerClass="hd11" style="text-align: center; Width:15%">
						<nested:write name="indicador" property="fechaCotizacion" format="dd/MM/yyyy"/>
					</display:column>
					<display:column title="Indicador" headerClass="hd11" style="text-align: center; Width:35%">
						<nested:write name="indicador" property="indicador" />
					</display:column>
					<display:column title="Valor" headerClass="hd11" style="text-align: center; Width:35%">
						<nested:write name="indicador" property="valor" />
					</display:column>
					<display:column title="Usuario" headerClass="hd11" style="text-align: center; Width:15%">
						<nested:write name="indicador" property="usuario" />
					</display:column>
				</display:table>
		</td>
	</tr>
</table>			
	<html:hidden name="siafaForm" property="op" styleId="op" /> 
</html:form>
