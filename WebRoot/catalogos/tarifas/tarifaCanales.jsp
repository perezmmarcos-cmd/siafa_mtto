<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>

<script type="text/javascript">
	
	function jsCancelar() {
		siafaForm.op.value = 'cancelar';
		siafaForm.submit();  			
	}
	
	function jsGuardar() {
		
		if (jsValidarRequeridosUno("canalesAsignadas,canalesDisponibles",siafaForm)) {
			jsDatosArreglo(document.getElementById('canalesAsignadas'));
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
		jsValidarBotonesMultiSelector(document.getElementById('canalesDisponibles'), document.getElementById('canalesAsignadas'), document.getElementById('btnInsertarTodos'), document.getElementById('btnInsertarSel'), document.getElementById('btnEliminarSel'), document.getElementById('btnEliminarTodos'));
	}
</script>

<html:form method="REQUEST" action="/catalogos/tarifaCanales">
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
  	<tr>
		<td height="43px"></td>
	</tr>
	<tr>
		<td align="center">
			<table>
				<tr>
					<td>
						<div align="right">
					   <html:select name="siafaForm" property="canalesDisponibles" styleId="canalesDisponibles" style="Width:400px; height :155px;" multiple="true">
					     	<html:optionsCollection name="siafaForm" property="canalesDisponiblesList" label="descripcion" value="clave"/>
					   </html:select>
					  </div>
					</td>
					<td>
						<div align="center" >
							<html:button property="btnInsertarTodos" styleId="btnInsertarTodos" 
								onclick="javaScript:jsInsertarTodos(document.getElementById('canalesDisponibles'),document.getElementById('canalesAsignadas'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" >
								<bean:message key="boton.asignar.todos" />
							</html:button>	
							<br>
							<html:button property="btnInsertarSel" styleId="btnInsertarSel" 
								onclick="jsInsertar(document.getElementById('canalesDisponibles'),document.getElementById('canalesAsignadas'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" >
								<bean:message key="boton.asignar" />&nbsp
							</html:button>	
							<br>
							<html:button property="btnEliminarSel" styleId="btnEliminarSel"  
								onclick="jsEliminar(document.getElementById('canalesDisponibles'),document.getElementById('canalesAsignadas'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" >
								<bean:message key="boton.desasignar" />&nbsp
							</html:button>
								
							<br>
							<html:button property="btnEliminarTodos" styleId="btnEliminarTodos" 
								 onclick="jsVaciar(document.getElementById('canalesDisponibles'),document.getElementById('canalesAsignadas'),document.getElementById('btnInsertarTodos'),document.getElementById('btnInsertarSel'),document.getElementById('btnEliminarSel'),document.getElementById('btnEliminarTodos'))" >
								<bean:message key="boton.desasignar.todos" />
							</html:button>							
						</div>
					</td>
					<td align="left">
						<html:select name="siafaForm" property="canalesAsignadas" styleId="canalesAsignadas" style="Width:400px; height :155px;" styleClass="datosTxtEntrada" multiple="true">
					    	<html:optionsCollection name="siafaForm" property="canalesAsignadasList" label="descripcion" value="clave"/>
						</html:select>
					</td>
				</tr>
			</table>	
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
						<html:link href="javaScript:jsGuardar()" styleClass="boton"
							styleId="GuardarBtn">
							<bean:message key="boton.guardar" />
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
    <html:hidden name="siafaForm" property="op" styleId="op"/>
	<html:hidden name="siafaForm" property="idEntidad" styleId="idEntidad" />	
</html:form>
