<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<script type="text/javascript">

	var windNuevo;

	function jsCloseNuevo(){
		windNuevo.hide();	
	}
	
	function generateNuevo(url){
    	return new Ext.Window({
                applyTo     : 'divEdicion',
                layout      : 'fit',
                width       : 800,
                height      : 170,
                y			: 10,
                closable	: true,
                closeAction: 'hide',
                plain       : true,
                modal		: true,
                draggable	: false,
                expandOnShow  : true,
                html: '<iFrame src="'+url+'" name="windNuevo" id="windNuevo"   style="width: 800px; height: 170px;" frameborder="0"></iFrame>'
            });
    }
	
	function linkNuevo(uri){
		
		if(!windNuevo){
			windNuevo=generateNuevo(uri);
		}
		else if(windNuevo){
			var iframe = Ext.get('windNuevo');				  		 	
	            iframe.dom.src =uri;
		}
	}
	
	function jsNuevo(){
		var uri='<%=request.getContextPath()%>/cobranza/empresasCobranza.do?op=' + 'initNuevo';
		linkNuevo(uri);
		windNuevo.show();
	}

	function jsConsultar() {
		frmEmpresasCobranza.op.value = 'consultar';
		frmEmpresasCobranza.submit();
	}
	
	function jsLimpiar() {
		frmEmpresasCobranza.op.value = '';
		document.getElementById('empresasCarteraNombre').value = '';
		document.getElementById('carteraCboIdCartera').value = '';
	}
	
	function jsEliminar(idEmpresa) {
		var continuar = confirm("¿Está seguro que desea Eliminar el regsitro?");
		if(continuar){
			document.getElementById('empresasCarteraIdEmpresaCartera').value = idEmpresa;
			frmEmpresasCobranza.op.value = 'eliminar';
			frmEmpresasCobranza.submit();
		}
	}
		
	function jsCarga(){}
</script>
<html:form method="POST" action="/cobranza/empresasCobranza">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td>
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="SubTit">
							<bean:message key="cobranza.catEmpresas.lbl.subTitulo" />
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td width="100%">
				<table>
					<tr>
						<td class="datos">
							<bean:message key="cobranza.catEmpresas.lbl.nombre" />
						</td>
						<td>
							<nested:text name="frmEmpresasCobranza" property="empresasCartera.nombre"  styleId="empresasCarteraNombre" size="40" maxlength="40" styleClass="datosTxtEntrada"
								onkeypress="keyMayus(this);" />
						</td>
						<td width="50px">
						</td>
						<td class="datos">
							<bean:message key="cobranza.catEmpresas.lbl.carteras" />:	
						</td>
						<td>
							<nested:select name="frmEmpresasCobranza" property="carteraCbo.idCartera" styleId="carteraCboIdCartera">
								<html:option key="seleccionar" value="null" ></html:option>
								<nested:optionsCollection name="frmEmpresasCobranza" property="carteraList" value="idCartera" label="descripcion" />
							</nested:select>
						</td>
					</tr>
				</table>
			</td>
		</tr>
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
				<html:link href="javaScript:jsLimpiar()" styleClass="boton"
					styleId="LimpiarLnk">
					<bean:message key="boton.limpiar" />
				</html:link>
			</td>
		</tr>
		<tr>
			<td>
				<table width="100%" align="left" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td align="left">
							<display:table uid="catEmpresasCobransa" id="empresa"
								name="frmEmpresasCobranza.attPagEmpresas.elementList"
								partialList="true"
								size="frmEmpresasCobranza.attPagEmpresas.maxRows"
								pagesize="${frmEmpresasCobranza.attPagEmpresas.pageSize}"
								class="EstiloFM" style="Width: 100%;" excludedParams="*"
								requestURI="/cobranza/empresasCobranza.do?op=consultar">
								<display:column title="Nombre Empresa" headerClass="hd11" style="text-align: left; Width:45%">
									<nested:write name="empresa" property="nombre" />
								</display:column>
								<display:column title="Cartera" headerClass="hd11" style="text-align: center; Width:45%">
									<nested:notEmpty name="empresa" property="relCarteraEmpresas">
										<nested:select name="frmEmpresasCobranza" property="carteraCbo.idCartera" styleId="carteraCboIdCartera" style="width:150px">
											<nested:optionsCollection name="empresa" property="relCarteraEmpresas" value="id.cartera.idCartera" label="id.cartera.descripcion" />
										</nested:select>
									</nested:notEmpty>
									<nested:empty name="empresa" property="relCarteraEmpresas">
										-----
									</nested:empty>
								</display:column>
								<display:column title="Editar"  headerClass="hd11" style="Width:5%; text-align: center;">
									<html:link page="/cobranza/empresasCobranzaEdicion.do?op=initEdicion&idEmpresaCartera=${empresa.idEmpresaCartera}">
										<img src="<%=request.getContextPath()%>/media/images/modificar.gif" alt="Editar" width="18px" height="12px" border="0" hspace="0" vspace="0" />
									</html:link>
								</display:column>
								<display:column title="Eliminar" headerClass="hd11" style="Width:5%; text-align:center;">
									<nested:notEmpty name="empresa" property="relCarteraEmpresas">
										<html:link
											href="javaScript:jsEliminar('${empresa.idEmpresaCartera}');">
											<img src="<%=request.getContextPath()%>/media/images/delete.gif" alt="Eliminar"
												width="18px" height="12px" border="0" hspace="0" vspace="0" />
										</html:link>
									</nested:notEmpty>
								</display:column>
							</display:table>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	<nested:hidden name="frmEmpresasCobranza" property="op" styleId="op"/>
	<nested:hidden name="frmEmpresasCobranza" property="empresasCartera.idEmpresaCartera" styleId="empresasCarteraIdEmpresaCartera"/>
</html:form>
