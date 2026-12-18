<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>


<logic:equal name="siafaForm" property="op" value="diaXLS">
  <script>
  	window.open("<%=request.getContextPath()%>/ReporteBuroXLSDiario","","menubar=NO,resizable=NO,toolbar=NO,location=NO");
  </script>
</logic:equal>

<logic:equal name="siafaForm" property="op" value="diaINTF">
  <script>
  	window.open("<%=request.getContextPath()%>/ReporteBuroDiarioIntf","","menubar=NO,resizable=NO,toolbar=NO,location=NO");
  </script>
</logic:equal>

<logic:equal name="siafaForm" property="op" value="menXLS">
  <script>
  	window.open("<%=request.getContextPath()%>/ReporteBuroXLSMensual","","menubar=NO,resizable=NO,toolbar=NO,location=NO");
  </script>
</logic:equal>

<logic:equal name="siafaForm" property="op" value="menINTF">
  <script>
  	window.open("<%=request.getContextPath()%>/ReporteBuroMensualIntf","","menubar=NO,resizable=NO,toolbar=NO,location=NO");
  </script>
</logic:equal>


<script>
	function jsSubmit() {

		if (!manipulaObj("cboCartera,cboTipoPersona,txtFechaReporte,cboTipoArchivo",document.siafaForm, "V")) {
			
			var action = '';
					
			if (document.getElementById("cboTipoArchivo").value == 1) {
				action = action + 'reporteDiarioINTF';
			} else if (document.getElementById("cboTipoArchivo").value == 2) {
				action = action + 'reporteDiarioXLS';
			}
			 
			document.getElementById("op").value = action;	
		 	siafaForm.submit();
		}
	}

</script>


<html:form method="POST" action="/rptSiafa/buro/ReportesBuro">

	<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
	  	<tr>
	 	   <td align="left" class="SubTit">Reportes Buro de Crédito DIARIO</td>
	  	</tr>
		<tr>
			<td height="50px"></td>
		</tr>
	    <tr>
	    	<td align="center">
		  		<table width="750px" border="0" cellspacing="0" cellpadding="0" align="center">
		  	  		<tr>
		  	  			<td width="100px" class="datos"><bean:message key="ProcesosContables.cartera"/>:</td>
			            <td align="left">
			            	<html:select styleId="cboCartera" name="siafaForm" property="cboCartera" style="Width:160px;" styleClass="datos">
			            	<html:option key="seleccionar" value=""/>
			                	<html:optionsCollection property="lstCartera" label="nombre" value="valor"/>
			                </html:select>
			            </td>   
		  	    		<td width="100px" class="datos"><bean:message key="persona.tperson"/>:</td>
						<td align="left">
		          			<html:select styleId="cboTipoPersona" name="siafaForm"  property="cboTipoPersona" style="Width:160px;" styleClass="datos">
		          				<html:option key="seleccionar" value=""/>
		            			<html:optionsCollection property="lstTipoPersona" label="nombre" value="valor"/>
		          			</html:select>
		          			&nbsp;&nbsp;
		        		</td>  	  
		        		
		  	  		</tr>
		  	  		<tr>
						<td height="30px"></td>
					</tr>
		 	  		<tr>
		            	<td width="100px" class="datos"><bean:message key="reporteSiafa.repFechaRepDiario"/>:</td>            	
		            	<td align="left" colspan="3">
		            		<html:text styleId="txtFechaReporte" name="siafaForm" property="txtFechaReporte" size="13" readonly="true" styleClass="datosTxtEntrada" />&nbsp;
		            		<img id="imgCalendario" src="<%=request.getContextPath()%>/media/images/calendar.gif"  border="0" />              
		            			<script type="text/javascript">
		                  		Calendar.setup({
		                  		inputField     :    "txtFechaReporte",
		                  		ifFormat       :    "%d%m%Y",
		                  		button         :    "imgCalendario"});
		                		</script>
		            	</td>
			        </tr>
			        <tr>
						<td height="30px"></td>
					</tr>
		 	  		<tr>
		 	  			<td width="100px" class="datos">Formato:</td>
		        		<td align="left" colspan="3">
		       				<html:select styleId="cboTipoArchivo" name="siafaForm" property="cboTipoArchivo" styleClass="datos">
								<html:option key="seleccionar" value=""/>
								<html:option value="1">INTF</html:option>
								<html:option value="2">XLS</html:option>						
							</html:select>
		        		</td>		            	
			        </tr>
			        
			    </table>
		    </td>
		</tr>
		<tr>
			<td height="40px"></td>
		</tr>
		<tr>
			<td align="center">
	 	    	<html:link styleClass="boton" href="javaScript:jsSubmit()">
	 	    		Generar Reporte
	 	    	</html:link>
			</td>			
	    </tr>	
	 </table>


 <html:hidden property="op"/>
 <html:hidden property="tpersona"/> 
</html:form>
