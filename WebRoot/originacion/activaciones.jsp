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
	
	function generateNuevo(url) {
		return new Ext.Window({
	            applyTo     : 'divEdicion',
	            layout      : 'fit',
	            width       : 800,
	            height      : 400,
	            y			: 10,
	            closable	: true,
	            closeAction: 'hide',
	            plain       : true,
	            modal		: true,
	            draggable	: false,
	            expandOnShow  : true,
	            html: '<iFrame src="'+url+'" name="windNuevo" id="windNuevo" style="width: 800px; height: 400px;" frameborder="0"></iFrame>'
	        });
	}
	
	function jsRegresarSolicitud(idProsOper, contrato, cliente, oficina) {
		
		if(!confirm('El pago será eliminado y el contrato '+contrato+' regresara a estatus anterior. ¿Desea proceder?' )) {
			return;
		}
		
		var uri='<%=request.getContextPath()%>/originacion/regresoOperacion.do?';
		uri= uri + 'op=init'
		uri= uri + '&idProsOper=' + idProsOper;
		uri= uri + '&contrato=' + contrato;
		uri= uri + '&cliente=' + cliente;
		uri= uri + '&oficina=' + oficina;
		ventanaEmergente(uri, 700, 350, 'Regresar');			
	}

	
	function jsActivacionMasiva() {
		if(checkSeleccionados(siafaForm,"seleccionada")) {
			var uri='<%=request.getContextPath()%>/regulatorios/eprcCarga.do?';
			uri= uri + 'op=init'
			uri= uri + '&tipoCartera=' + 1;
			uri= uri + '&periodo=' + 127;
			linkNuevo(uri);
			windNuevo.show();
		} else {
			alert('Debe seleccionar al menos un contrato');
		}
	}
	
	function jsActivar(idProsOper, contrato, idOper) {
		
		if(!confirm('¿Desea activar contrato '+contrato+'?' )) {
			return;
		}
		siafaForm.idProsOper.value = idProsOper;		
		siafaForm.idOper.value = idOper;
		siafaForm.op.value = 'guardar';
		mostrarMascara();
		siafaForm.submit(); 
	}
	
	function jsConsultar() {
		mostrarMascara();
	  	siafaForm.op.value = 'consultar';
		siafaForm.submit();  
	}
	
	function jsExportar() {
		siafaForm.op.value = 'generarArchivo';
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

<html:form method="REQUEST" action="/originacion/activaciones" >
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
  	<tr><td height="30px" /> </tr>
  	<tr>
  		<td align="center">
  			<table border="0" cellspacing="10px" cellpadding="10px">
			  	<tr>
			  		<td class="datos" align="left">
			  			Contrato
			  		</td>
			  		<td>
			  			<html:text name="siafaForm" property="contrato" />
			  		</td>  	
			  		<td class="datos" align="left">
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
			  		<td class="datos" align="left">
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
		  		   		<html:link href="javaScript:jsConsultar()" styleClass="boton" styleId="ConsultarLnk">
							<bean:message key="boton.consultar" />
						</html:link>
            		</td>
		  		 	<td align="center">
            			<a href="#" type="button" class="boton" id="exportar" onclick="javaScript:jsExportar()" >Exportar</a>
            		</td>
		  		 	<td width="40px">
            		</td>
            		<td align="center">
            			<a href="#" type="button" class="boton" id="activar" onclick="jsActivacionMasiva()" >Activar</a>
            		</td>            		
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
		      <display:table name="siafaForm.operacionesPagadasList" id="row" pagesize="10" class="EstiloFM" style="text-align: center;"
		       requestURI="/originacion/activaciones.do">
		       
		       <display:column title="<input type='checkbox' name='seleccionada' id='chkBxTodasSel' onclick='jsAlternarConfirmacionSolicitudes(this.checked);'/>" headerClass="hd1IAction">
					<html:checkbox name="row" property="seleccionada" value="${row.idProsOper}" onclick="jsConfirmarSolicitud(this);" />
				</display:column>
			    <display:column title="Solicitud" style="Width:80px; text-align: center;"  >
					<html:link href="javaScript:jsActivar(${row.idProsOper}, ${row.contrato}, ${row.idOper})" >
						<bean:write name="row" property="idProsOper" />
					</html:link>
			    </display:column>
			    <display:column title="Contrato" style="Width:100px; text-align: center;"  >
					<html:link href="javaScript:jsActivar(${row.idProsOper}, ${row.contrato}, ${row.idOper})" >
						<bean:write name="row" property="contrato" />	
					</html:link>
			    </display:column>
			    <display:column title="Fecha Firma" style="Width:100px; text-align: center;"  >
					<html:link href="javaScript:jsActivar(${row.idProsOper}, ${row.contrato}, ${row.idOper})" >
						<bean:write name="row" property="fechaFirma" />	
					</html:link>
			    </display:column>
			    <display:column title="Estatus" style="Width:100px; text-align: center;"  >
				    <html:link href="javaScript:jsActivar(${row.idProsOper}, ${row.contrato}, ${row.idOper})" >
						<bean:write name="row" property="estatusFormatoPago" />
					</html:link>
			    </display:column>
			    <display:column title="Cliente" style="Width:220px; text-align: left;"  >
					<html:link href="javaScript:jsActivar(${row.idProsOper}, ${row.contrato}, ${row.idOper})" >
						<bean:write name="row" property="nombreCliente" />
					</html:link>
			    </display:column>
			     <display:column title="Total A Financiar" style="Width:100px; text-align: center;" format="$ {0,number,###,###,##0.00}" >
					<html:link href="javaScript:jsActivar(${row.idProsOper}, ${row.contrato})" >
						<bean:write name="row" property="totalFinanciar" format="$###,##0.00" />
					</html:link>
			    </display:column>
			    <display:column title="Poliza Auto" style="Width:100px; text-align: center;"  >
					<html:link href="javaScript:jsActivar(${row.idProsOper}, ${row.contrato}, ${row.idOper})" >
						<bean:write name="row" property="polizaAuto" />
					</html:link>
			    </display:column>
			   
			    <display:column title="Oficina" style="Width:100px; text-align: center;"  >
					<html:link href="javaScript:jsActivar(${row.idProsOper}, ${row.contrato}, ${row.idOper})" >
						<bean:write name="row" property="oficina" />
					</html:link>
			    </display:column>
			     <display:column style="Width:10px; text-align: center;"  >
					<img src="<%=request.getContextPath()%>/images/arrowDown.png" onclick="jsRegresarSolicitud(${row.idProsOper}, '${row.contrato}', '${row.nombreCliente}', '${row.oficina}' )">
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
		   	<html:optionsCollection label="idProsOper" value="idProsOper" property="operacionesPagadasList"/>
		</html:select>
	</div>  
  <html:hidden name="siafaForm" property="op" styleId="op"/>
  <html:hidden name="siafaForm" property="subOp" styleId="subOp"/>
  <html:hidden name="siafaForm" property="idProsOper" styleId="idProsOper" /> 
  <html:hidden name="siafaForm" property="idOper" styleId="idOper" />
</html:form>
