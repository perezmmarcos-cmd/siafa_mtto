<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<script type="text/javascript">

	var windNuevo;

	function jsCloseNuevo() {
		windNuevo.hide();	
	}
	
	function generateNuevo(url,width,height) {
    	return new Ext.Window({
                applyTo     : 'divEdicion',
                layout      : 'fit',
                width       : width,
                height      : height,
                y			: 10,
                closable	: true,
                closeAction: 'hide',
                plain       : true,
                modal		: true,
                draggable	: false,
                expandOnShow  : true,
                html: '<iFrame src="'+url+'" name="windNuevo" id="windNuevo"   style="width: '+width+'px; height: '+height+'px;" frameborder="0"></iFrame>'
            });
    }
    
	function linkNuevo(uri,width,height){
		if(!windNuevo){
			windNuevo=generateNuevo(uri,width,height);
		}
		else if(windNuevo){
			var iframe = Ext.get('windNuevo');				  		 	
	            iframe.dom.src =uri;
		}
	}
	
	function jsNuevo(){
		var uri='<%=request.getContextPath()%>/cobranza/carteras.do?op=' + 'initNuevo';
		linkNuevo(uri,800,210);
		windNuevo.show();
	}
	
	function jsEditar(idCartera){
		var uri='<%=request.getContextPath()%>/cobranza/carteras.do?op=initEdicion&cartera.idCartera='+idCartera;
		linkNuevo(uri,800,210);
		windNuevo.show();
	}

	function jsConsultar() {
		frmCarteras.op.value = 'consultar';
		frmCarteras.submit();
	}
	
	function jsLimpiar() {
		frmCarteras.op.value = '';
		document.getElementById('carteraDescripcion').value = '';
		document.getElementById('tipoCartera.IdTipoCartera').value = null;
	}
	
	function jsEliminar(idCartera) {
		var continuar = confirm("¿Está seguro que desea Eliminar el regsitro?");
		if(continuar){
			document.getElementById('carteraIdCartera').value = idCartera;
			frmCarteras.op.value = 'eliminar';
			frmCarteras.submit();
		}
	}
		
	function jsCarga(){}
	
	
</script>
<html:form method="POST" action="/cobranza/carteras">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td>
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="SubTit">
							<bean:message key="cobranza.catCarteras.lbl.subTitulo" />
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
							<bean:message key="cobranza.catCarteras.lbl.descripcion" />
						</td>
						<td>
							<nested:text name="frmCarteras" property="cartera.descripcion"  styleId="carteraDescripcion" size="40" maxlength="40" styleClass="datosTxtEntrada"
								onkeypress="keyMayus(this);" />
						</td>
						<td width="50px">
						</td>
						<td class="datos">
							<bean:message key="cobranza.catCarteras.lbl.tipoCartera" />
						</td>
						<td>
							<nested:select name="frmCarteras" property="tipoCartera.idTipoCartera" styleId="tipoCartera.IdTipoCartera">
								<html:option key="seleccionar" value="null"></html:option>
								<nested:optionsCollection name="frmCarteras" property="tipoCarteraList" value="idTipoCartera" label="descripcion" />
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
							<display:table uid="catCarteras" id="cartera"
								name="frmCarteras.attPagCarteras.elementList"
								partialList="true"
								size="frmCarteras.attPagCarteras.maxRows"
								pagesize="${frmCarteras.attPagCarteras.pageSize}"
								class="EstiloFM" style="Width: 80%;" excludedParams="*"
								requestURI="/cobranza/carteras.do?op=consultar">
								<display:column title="Cartera" headerClass="hd11" style="text-align: left; Width:45%">
									<nested:write name="cartera" property="descripcion" />
								</display:column>
								<display:column title="Tipo" headerClass="hd11" style="text-align: left; Width:45%">
									<nested:write name="cartera" property="catCartera.descripcion" />
								</display:column>
								<display:column title="Editar"  headerClass="hd11" style="Width:5%; text-align: center;">
										<html:link
											href="javaScript:jsEditar('${cartera.idCartera}');">
											<img src="<%=request.getContextPath()%>/media/images/modificar.gif" alt="Editar"
												width="18px" height="12px" border="0" hspace="0" vspace="0" />
										</html:link>
								</display:column>
								<display:column title="Eliminar" headerClass="hd11" style="Width:5%; text-align:center;">
									
										<html:link
											href="javaScript:jsEliminar('${cartera.idCartera}');">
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
	</table>
	<nested:hidden name="frmCarteras" property="op" styleId="op"/>
	<nested:hidden name="frmCarteras" property="cartera.idCartera" styleId="carteraIdCartera"/>
</html:form>
