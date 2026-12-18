<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>

<script type="text/javascript">
	
	function jsCancelar() {
		window.parent.jsCloseVigencia(); 			
	}
	
	function jsGuardar() {
		
		if (jsValidarRequeridosUno("fechaVigencia",siafaForm)) {			
			siafaForm.op.value = 'guardar';
			mostrarMascara();
			siafaForm.submit();
		} 	
	}
	
	
	function jsCarga() {
		
	}
</script>

<html:form method="POST" action="/catalogos/tarifaVigencia">
	<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td height="25px" colspan="3"></td>
		</tr>
	  	<tr >
	 		<td align="center" colspan="3">
				<table border="0" cellpadding="0" cellspacing="0" align="center">	
				  	<tr class="datos">
				  		<td width="100px">
				  			<bean:message key="cattarifas.vencimiento" />
				  		</td>
				  		<td width="200px" align="left">
				  				<html:text name="siafaForm" property="fechaVigencia" styleId="fechaVigencia" styleClass="datosTxtEntrada" maxlength="10" size="12" readonly="true"  />
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" />
								<script type="text/javascript"> 
									Calendar.setup( {
										inputField : "fechaVigencia",
										ifFormat : "%d/%m/%Y",
										button : "imgCalendario1"});
								</script>
				  			  
				  		</td>
				  	</tr>
				</table>
			</td>
		</tr>		 
		<tr>
			<td height="20px" colspan="3"></td>
		</tr>
  </table>
  <br>
  <table width=700>
        <tr>
			<td height="30" align="right" colspan="5"> 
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
    <html:hidden name="siafaForm" property="cveTarifa" styleId="cveTarifa"/>
	<html:hidden name="siafaForm" property="guardarExito" styleId="guardarExito"/>
</html:form>
