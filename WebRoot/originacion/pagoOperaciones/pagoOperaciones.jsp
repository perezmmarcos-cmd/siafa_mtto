<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>

<script>
	
	function jsClose(id_p) {
		var wind = Ext.getCmp('wind'+id_p);
		if (wind) {
			wind.hide();
		}
	}
	
	function ventanaEmergente(uri, width_p, height_p, id_p) {
		var wind = Ext.getCmp('wind'+id_p);
		if (!wind) {
			wind = generateNuevo(uri, width_p, height_p, id_p);
		}
		wind.show();
	}
	
	function generateNuevo(url, width_p, height_p, id_p) {
		return new Ext.Window({
				id: 'wind' + id_p,
	            layout      : 'fit',
	            width       : width_p,
	            height      : height_p,
	            y			: 10,
	            closable	: true,
	            closeAction: 'hide',
	            plain       : true,
	            modal		: true,
	            draggable	: false,
	            expandOnShow  : true,
	            html: '<iFrame src="' + url + '" name=frame'+id_p+' id=frame'+id_p+' style="width: ' + width_p + ' px; height: ' + height_p + ' px;" frameborder="0"></iFrame>'
	        });
	}
	
	function jsRegresarSolicitud(idOper) {
		var uri='<%=request.getContextPath()%>/originacion/regresoOperacion.do?';
		uri= uri + 'op=init'
		uri= uri + '&idOper=' + idOper;
		ventanaEmergente(uri, 700, 325, 'Regresar');
	}
	
	
	function jsCargarComprobante(idOper) {
		var uri='<%=request.getContextPath()%>/originacion/cargaComprobante.do?';
		uri= uri + 'op=init'
		uri= uri + '&idOper=' + idOper;
		ventanaEmergente(uri, 700, 330,'CargaComprobante');
	}
	
	
	function jsCargarComprobanteLote() {
		var uri='<%=request.getContextPath()%>/originacion/cargaComprobanteLote.do?';
		uri= uri + 'op=init'
		ventanaEmergente(uri, 900, 450,'CargaComprobanteLote');
	}
	
	
	function jsGenerarLayout() {
		
		if(checkSeleccionados(siafaForm,"seleccionada")) {
			siafaForm.op.value = 'generarArchivo';
			siafaForm.subOp.value = 'Enviar';
			siafaForm.submit();  
		} else {
			alert('Debe seleccionar al menos un contrato');
		}
	}
	
	function jsConsultar() {
		mostrarMascara();
	  	siafaForm.op.value = 'consultar';
		siafaForm.submit();  
	}
	
	function jsExportar() {
		siafaForm.op.value = 'generarArchivo';
		siafaForm.subOp.value = 'Exportar';
		siafaForm.submit();  
	}
	
	function jsConfirmarSolicitud(cajaConfirmacion) {
		
		if(!cajaConfirmacion.checked) 
			document.getElementById('chkBxTodasSel').checked = false;
		// Seleccionamos o Deseleccionamos la opcion equivalente del selector oculto
		// segun si la solicitud esta confirmada o no en la tabla		
		var solicitudes = document.getElementById("selSolicitudes");				  
		for (var i = 0; i < solicitudes.length; i++) {
			var solicitud = solicitudes.options[i];
			if(solicitud.text == cajaConfirmacion.value) {
				solicitud.selected = cajaConfirmacion.checked;
				return;
			}
		}
	}
	
	function jsAlternarConfirmacionSolicitudes(confirmacion) {
		// Se alternan las confirmaciones de todas las cajas de confirmacion de las solicitudes
		for(var i = 0; i < siafaForm.length; i++)		
			if(siafaForm.elements[i].name == "seleccionada")
				siafaForm.elements[i].checked = confirmacion;
		// Se alternan tambien si estan o no seleccionadas todas las opciones del selector oculto 
		var solicitudes = document.getElementById("selSolicitudes");		  
		for (i = 0; i < solicitudes.length; i++)
			solicitudes.options[i].selected = confirmacion;		
	}
	
</script>

<html:form method="REQUEST" action="/originacion/pagoOperaciones" >
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
  	<tr><td height="30px" /> </tr>
  	<tr>
  		<td align="center">
  			 <table border="0" cellspacing="10px" cellpadding="10px">
			  	<tr>
			  		<td class="datos">
			  			Contrato
			  		</td>
			  		<td align="left">
			  			<html:text name="siafaForm" property="contrato" />
			  		</td>
			  		<td width="15px" />
			  		<td class="datos">
			  			Oficina
			  		</td>
			  		<td align="left">
			  			<html:select  name="siafaForm" property="idOficina" styleId="idOficina" title="Oficina" style="Width:165px;">				
							<html:option key="seleccionar" value=""/>
							<html:optionsCollection property="oficinasList" label="descripcion" value="clave" />
						</html:select>	
			  		</td>
			  	</tr>	  	
			  	<tr>	
			  		<td class="datos">
			  			Cliente
			  		</td>
			  		<td align="left" colspan="4">
			  			<html:text name="siafaForm" property="cliente" size="64"></html:text>
			  		</td>
			  	</tr>
			  </table>
  		</td>
  	</tr>
  	<tr><td height="30px" /> </tr>
  	<tr>
    	<td align="center">
    		<table border="0" cellspacing="0" cellpadding="0">
		  		<tr height="25">
		  		   <td align="center">
            			<a href="#" type="button" class="boton" id="consutlar" onclick="jsConsultar()" >Consultar</a>
            		</td>
		  		 	<td align="center">
            			<a href="#" type="button" class="boton" id="exportar" onclick="jsExportar()" >Exportar</a>
            		</td>
		  		 	<td width="40px">
            		</td>
            		<td align="center">
            			<a href="#" type="button" class="boton" id="layoutPago" onclick="jsGenerarLayout()" >Enviar Layout Pago</a>
            		</td>
            		<td class="datos" align="left">
				      	Layout Cibanco 
						<html:radio property="radBanco" styleId="radBanco" 
							value="1" />
				<!-- 			 onclick="jsMuestraUSo(this)" -->
					  </td>
					  <td class="datos"  align="left">
						Layout Anterior
						<html:radio  property="radBanco" styleId="radBanco" 
							value="2"  />
					  </td> 
            		<!-- 
            		<td align="center">
            			<a href="#" type="button" class="boton" id="layoutPago" onclick="jsCargarComprobanteLote()" >Carga Masiva</a>
            		</td>
            		 -->
            	</tr>
            </table>
    	</td>
    </tr>
  </table>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">	
    <tr>
	  <td>
	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr height="25"><td colspan="6"></td></tr>            
		  <tr height="25">
            <td colspan="6" align="center">
            
		      <display:table name="siafaForm.operacionesPendientesList" id="row" 
		      pagesize="20" 
		      class="EstiloFM" style="Width:1300px; text-align: center;" 
		      requestURI="/originacion/pagoOperaciones.do">
		       
		       <display:column title="<input type='checkbox' name='seleccionada' id='chkBxTodasSel' onclick='jsAlternarConfirmacionSolicitudes(this.checked);'/>" headerClass="hd1IAction">
					<html:checkbox name="row" property="seleccionada" value="${row.idOper}" onclick="jsConfirmarSolicitud(this);" />
				</display:column>
			    <display:column title="Solicitud" headerClass="hd11" style="Width:100px; text-align: center;"  >
					<html:link href="javaScript:jsCargarComprobante(${row.idOper} )" >
						<bean:write name="row" property="idProsOper" />
					</html:link>
			    </display:column>
			    <display:column title="Contrato" headerClass="hd11" style="Width:100px; text-align: center;"  >
					<html:link href="javaScript:jsCargarComprobante(${row.idOper} )" >
						<bean:write name="row" property="contrato" />
					</html:link>
			    </display:column>
			    <display:column title="Estatus" headerClass="hd11" style="Width:100px; text-align: center;"  >
				    <html:link href="javaScript:jsCargarComprobante(${row.idOper} )" >
				    	<bean:write name="row" property="estatusFormatoPago" />
					</html:link>
			    </display:column>
			    <display:column title="Cliente" headerClass="hd11" style="Width:250px; text-align: left;"  >
					<html:link href="javaScript:jsCargarComprobante(${row.idOper} )" >
						<bean:write name="row" property="nombreCliente" />
					</html:link>
			    </display:column>
			    <display:column title="Nombre de Agencia" headerClass="hd11" style="Width:250px; text-align: left;"  >
					<html:link href="javaScript:jsCargarComprobante(${row.idOper} )" >
						<bean:write name="row" property="proveedor" />
					</html:link>
			    </display:column>
			    <display:column title="Pago Agencia" headerClass="hd11" style="Width:100px; text-align: right;">
					<html:link href="javaScript:jsCargarComprobante(${row.idOper} )" >
						<bean:write name="row" property="totalPagar" format="$###,##0.00" />
					</html:link>
			    </display:column>
			    <display:column title="Accesorios" headerClass="hd11" style="Width:100px; text-align: right;">
					<html:link href="javaScript:jsCargarComprobante(${row.idOper} )" >
						<bean:write name="row" property="accesorios" format="$###,##0.00" />
					</html:link>
			    </display:column>
			    <display:column title="Garantia" headerClass="hd11" style="Width:100px; text-align: right;">
					<html:link href="javaScript:jsCargarComprobante(${row.idOper} )" >
						<bean:write name="row" property="garantiaExt" />
					</html:link>
			    </display:column>
			    <display:column title="Localizador" headerClass="hd11" style="Width:100px; text-align: right;">
					<html:link href="javaScript:jsCargarComprobante(${row.idOper} )" >
						<bean:write name="row" property="localizador" />
					</html:link>
			    </display:column>
			    <display:column title="Total A Financiar" headerClass="hd11" style="Width:100px; text-align: right;">
					<html:link href="javaScript:jsCargarComprobante(${row.idOper} )" >
						<bean:write name="row" property="totalFinanciar" />
					</html:link>
			    </display:column>
			    <display:column title="Poliza Auto" headerClass="hd11" style="Width:100px; text-align: center;"  >
					<html:link href="javaScript:jsCargarComprobante(${row.idOper} )" >
						<bean:write name="row" property="polizaAuto" />
					</html:link>
			    </display:column>
			    <display:column title="Oficina" headerClass="hd11" style="Width:100px; text-align: center;"  >
					<html:link href="javaScript:jsCargarComprobante(${row.idOper} )" >
						<bean:write name="row" property="oficina" />
					</html:link>
			    </display:column>
			    <display:column title="Fecha Envío Formalización" headerClass="hd11" style="Width:100px; text-align: center;"  >
					<html:link href="javaScript:jsCargarComprobante(${row.idOper} )" >
						<bean:write name="row" property="fechaTesoreria" />
					</html:link>
			    </display:column>
              </display:table>
            </td>
          </tr>
        </table>        
      </td>
    </tr>
  </table>
	<div style="display:none;">
		<html:select property="solicitudesArray" styleId="selSolicitudes" multiple="true">
		   	<html:optionsCollection label="idProsOper" value="idProsOper" property="operacionesPendientesList"/>
		</html:select>
	</div>
  
  <html:hidden name="siafaForm" property="op"/>
  <html:hidden name="siafaForm" property="subOp"/>
  <html:hidden name="siafaForm" property="idProsOper"/> 
</html:form>
