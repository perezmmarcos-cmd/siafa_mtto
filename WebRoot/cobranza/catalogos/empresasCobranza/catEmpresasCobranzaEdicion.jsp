<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<script type="text/javascript">
	
	var windAgregar;

	function jsCloseAgregar(){
		windAgregar.hide();	
	}
	
	function generateAgregar(url){
    	return new Ext.Window({
                applyTo     : 'divEdicion',
                layout      : 'fit',
                width       : 800,
                height      : 320,
                y			: 10,
                closable	: true,
                closeAction: 'hide',
                plain       : true,
                modal		: true,
                draggable	: false,
                expandOnShow  : true,
                html: '<iFrame src="'+url+'" name="windAgregar" id="windAgregar"   style="width: 800px; height: 300px;" frameborder="0"></iFrame>'
            });
    }
	
	function linkAgregar(uri){
		
		if(!windAgregar){
			windAgregar=generateAgregar(uri);
		}
		else if(windAgregar){
			var iframe = Ext.get('windAgregar');				  		 	
	            iframe.dom.src =uri;
		}
	}
	
	function jsAgregar(){
		var idEmpresasCartera = document.getElementById('idEmpresaCartera').value;
		
		var uri='<%=request.getContextPath()%>/cobranza/empresasCobranzaAgregar.do?op=' + 'initAgregar' + '&idEmpresaCartera='+ idEmpresasCartera;
		linkAgregar(uri);
		windAgregar.show();
	}
	
	function jsAgregarZona(idCartera){
		var idEmpresasCartera = document.getElementById('idEmpresaCartera').value;
		var uri='<%=request.getContextPath()%>/cobranza/empresasCobranzaAgregar.do?op=' + 'initAgregarZona'  + '&idEmpresaCartera='+ idEmpresasCartera + '&idCartera='+idCartera;
		linkAgregar(uri);
		windAgregar.show();
	}
	
	function jsAgregarSubzona(idCartera){
		var idEmpresasCartera = document.getElementById('idEmpresaCartera').value;
		var uri='<%=request.getContextPath()%>/cobranza/empresasCobranzaAgregarSubzona.do?op=' + 'init'  + '&idEmpresaCartera='+ idEmpresasCartera + '&idCartera='+idCartera;
		linkAgregar(uri);
		windAgregar.show();
	}
	
	function jsInit() {
		frmEmpresasCobranzaEdicion.op.value = 'initEdicion';
		frmEmpresasCobranzaEdicion.submit();
	}
	
	function jsEliminar(idCartera) {
		var continuar = confirm("¿Está seguro que desea Eliminar el regsitro?");
		if(continuar){
			document.getElementById('idCartera').value = idCartera;
			frmEmpresasCobranzaEdicion.op.value = 'eliminar';
			frmEmpresasCobranzaEdicion.submit();
		}
	}
 	
	function jsCarga(){}
</script>

<html:form method="POST" action="/cobranza/empresasCobranzaEdicion">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr	>
			<td>
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="datos" width="150px">
							<bean:message key="cobranza.catEmpresas.lbl.nombre" />
						</td>
						<td align="left" class="input-upper">
							<bean:write name="frmEmpresasCobranzaEdicion" property="empresasCartera.nombre"/>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td>
				<br/>
			</td>
		</tr>
		<tr>
			<td height="50" align="left">
				<html:link href="javaScript:jsAgregar()" styleClass="boton"
					styleId="Agregar" >
					<bean:message key="boton.add" />
				</html:link>
			</td>
		</tr>	
		<tr>
			<td>
				<table width="80%" align="center" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td align="left">
							<display:table uid="catEpresaCarteras" id="cartera"
								name="frmEmpresasCobranzaEdicion.attPagEmpresas.elementList"
								pagesize="${frmEmpresasCobranzaEdicion.attPagEmpresas.pageSize}"
								class="EstiloFM" style="Width: 100%;" excludedParams="*"
								requestURI="/cobranza/empresasCobranzaEdicion.do?op=initEdicion">
								<display:column title="Cartera" headerClass="hd11"
									style="text-align: left; Width:40%">
									<nested:write name="cartera" property="id.cartera.descripcion" />
								</display:column>
								<display:column title="Tipo Cartera" headerClass="hd11" style="text-align: center; Width:30%">
							    	<nested:write name="cartera" property="id.cartera.catCartera.descripcion" />
							    </display:column>
							    <display:column title="Zonas" headerClass="hd11" style="text-align: center; Width:20%">
									<nested:equal name="cartera" property="id.cartera.catCartera.idTipoCartera" value="2">
										N/A
									</nested:equal>
									<nested:notEqual name="cartera" property="id.cartera.catCartera.idTipoCartera" value="2">
										<nested:empty name="cartera" property="empresaCarteraZonas">
											-----
										</nested:empty>
										<nested:notEmpty name="cartera" property="empresaCarteraZonas">
											<nested:select name="frmEmpresasCobranzaEdicion" property="cveEstado" styleId="cveEstado">
												<nested:optionsCollection name="cartera" property="empresaCarteraZonas" value="id.catEstados.cveEstado" label="id.catEstados.descripcion" />
											</nested:select>
										</nested:notEmpty>
									</nested:notEqual>	
							    </display:column>
							    <display:column title="Editar Zona"  headerClass="hd11" style="Width:5%; text-align: center;">
							    	<nested:notEqual name="cartera" property="id.cartera.catCartera.idTipoCartera" value="2">
										<html:link href="javaScript:jsAgregarZona(${cartera.id.cartera.idCartera})">
											<img src="<%=request.getContextPath()%>/media/images/modificar.gif" alt="Editar" width="18px" height="12px" border="0" hspace="0" vspace="0" />
										</html:link>
									</nested:notEqual>
								</display:column>
								<display:column title="Editar Subzona"  headerClass="hd11" style="Width:5%; text-align: center;">
									<nested:notEmpty name="cartera" property="empresaCarteraZonas">
										<html:link href="javaScript:jsAgregarSubzona(${cartera.id.cartera.idCartera})">
											<img src="<%=request.getContextPath()%>/media/images/modificar.gif" alt="Editar" width="18px" height="12px" border="0" hspace="0" vspace="0" />
										</html:link>
									</nested:notEmpty>
									<nested:empty name="cartera" property="empresaCarteraZonas">
										<nested:equal name="cartera" property="id.cartera.catCartera.idTipoCartera" value="2">
											<html:link href="javaScript:jsAgregarSubzona(${cartera.id.cartera.idCartera})">
												<img src="<%=request.getContextPath()%>/media/images/modificar.gif" alt="Editar" width="18px" height="12px" border="0" hspace="0" vspace="0" />
											</html:link>
										</nested:equal>
									</nested:empty>
								</display:column>
								<display:column title="Eliminar" headerClass="hd11" style="Width:5%; text-align:center;">
									<html:link href="javaScript:jsEliminar(${cartera.id.cartera.idCartera});">
										<img src="<%=request.getContextPath()%>/media/images/delete.gif" alt="Eliminar"
											width="18px" height="12px" border="0" hspace="0" vspace="0" />
									</html:link>
								</display:column>
							</display:table>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td>
				<br/>
			</td>
		</tr>
		<tr>
			<td height="50" align="left">
				<table align="right" width="180px">
					<tr>
						<td>
							<html:link page="/cobranza/empresasCobranza.do?op=init" styleClass="boton" styleId="regresarLnk">
								<bean:message key="boton.back" />
							</html:link>
						</td>
					</tr>
				</table>
				
					
			</td>
		</tr>
	</table>
	<nested:hidden name="frmEmpresasCobranzaEdicion" property="op" styleId="op"/>
	<nested:hidden name="frmEmpresasCobranzaEdicion" property="empresasCartera.idEmpresaCartera" styleId="empresasCartera.idEmpresaCartera"/>
	<nested:hidden name="frmEmpresasCobranzaEdicion" property="idEmpresaCartera" styleId="idEmpresaCartera"/>
	<nested:hidden name="frmEmpresasCobranzaEdicion" property="idCartera" styleId="idCartera"/>
</html:form>
