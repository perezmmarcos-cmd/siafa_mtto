<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>

<script type="text/javascript">
	
	function jsCancelar() {
		window.parent.jsCloseCanales(); 			
	}
	
	function jsGuardar() {
		
		if (jsValidarRequeridosUno("tarifasAsignadas,tarifasDisponibles",siafaForm)) {
			jsDatosArreglo(document.getElementById('tarifasAsignadas'));
			siafaForm.op.value = 'guardar';
			mostrarMascara();
			siafaForm.submit();
		} 	
	}
	
	function jsConsultar() {
			siafaForm.op.value = 'consultar';
			mostrarMascara();
			siafaForm.submit();
	}
	
	function jsCarga() {
		jsValidarBotonesMultiSelector(document.getElementById('tarifasDisponibles'), document.getElementById('tarifasAsignadas'), document.getElementById('btnInsertarTodos'), document.getElementById('btnInsertarSel'), document.getElementById('btnEliminarSel'), document.getElementById('btnEliminarTodos'));
	}
</script>

<html:form method="POST" action="/catalogos/canalTarifas">
	<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	  	<tr >
	 		<td align="center" colspan="3">
				<table border="0" cellpadding="0" cellspacing="0" align="center">	
				  	<tr class="datos">
				  		<td width="100px">
				  			<bean:message key="catcanales.etiqueta" />
				  		</td>
				  		<td width="200px" align="left">
				  			  <html:select property="cboCanal" onchange="javaScript:jsConsultar()" styleClass="datosTxtEntrada" >
				  			  		<html:option key="seleccionar" value="" />	
						        	<html:optionsCollection property="canalesList" label="nombre" value="valor" />
						      </html:select>
				  		</td>
				  	</tr>
				</table>
			</td>
		</tr>		 
		<tr>
			<td height="18px" colspan="3"></td>
		</tr>
		<tr>
			<td align="right">
			   <html:select name="siafaForm" property="tarifasDisponibles" styleId="tarifasDisponibles" style="Width:350px; height:155px;" multiple="true">
			     	<html:optionsCollection name="siafaForm" property="tarifasDisponiblesList" label="descripcion" value="clave"/>
			   </html:select>
			</td>
			<td width="40px">
				<div align="center" >
					<html:button property="btnInsertarTodos" styleId="btnInsertarTodos" 
						onclick="javaScript:jsInsertarTodos(document.getElementById('tarifasDisponibles'),document.getElementById('tarifasAsignadas'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" >
						<bean:message key="boton.asignar.todos" />
					</html:button>	
					<br>
					<html:button property="btnInsertarSel" styleId="btnInsertarSel" 
						onclick="jsInsertar(document.getElementById('tarifasDisponibles'),document.getElementById('tarifasAsignadas'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" >
						<bean:message key="boton.asignar" />&nbsp
					</html:button>	
					<br>
					<html:button property="btnEliminarSel" styleId="btnEliminarSel"  
						onclick="jsEliminar(document.getElementById('tarifasDisponibles'),document.getElementById('tarifasAsignadas'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" >
						<bean:message key="boton.desasignar" />&nbsp
					</html:button>
						
					<br>
					<html:button property="btnEliminarTodos" styleId="btnEliminarTodos" 
						 onclick="jsVaciar(document.getElementById('tarifasDisponibles'),document.getElementById('tarifasAsignadas'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" >
						<bean:message key="boton.desasignar.todos" />
					</html:button>							
				</div>
			</td>
			<td align="left" nowrap="nowrap">
				<html:select name="siafaForm" property="tarifasAsignadas" styleId="tarifasAsignadas" style="Width:350px; height:159px;" styleClass="datosTxtEntrada" multiple="true">
			    	<html:optionsCollection name="siafaForm" property="taifasAsignadasList" label="descripcion" value="clave"/>
				</html:select>
			</td>
	    </tr>
	    <tr>
			<td height="18px" colspan="3"></td>
		</tr>
	    <tr>
	    	<td colspan="3">
	    		* Solo tarifas activas disponibles para configuración
	    	</td>
	    </tr>    
  </table>
  <br>
  <table width=990>
        <tr>
			<td height="50" align="right" colspan="5"> 
				<table align="right" width="180px">
					<tr>
						<td>
						<html:link href="javaScript:jsGuardar()" styleClass="boton" styleId="GuardarBtn">
							<bean:message key="boton.guardar" />
						</html:link>
						</td>
						<td>
						<html:link href="javaScript:jsCancelar()" styleClass="boton" styleId="CancelarBtn">
							<bean:message key="boton.cancelar" />
						</html:link>
						</td>
					</tr>
				</table>
			</td>
		</tr>
  </table>        
           
    <html:hidden name="siafaForm" property="op" styleId="op"/>
	<html:hidden name="siafaForm" property="guardarExito" styleId="guardarExito"/>
</html:form>
