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
	
	function jsGenerarReporte(subOp) {
		
		if(document.getElementById("fechaEntrada").value == "" || document.getElementById("comboCondonado").value == "" ){
						alert("Ingrese Fecha y Bucket..");	
		}else{
				document.getElementById('op').value = 'consultar';
				document.getElementById('subOp').value ='consultarCsv'
				document.forms[0].submit();
		}
	}	
	
	
</script>
<html:form method="POST" action="/ReporteCondonacionMoratoriosAction" >
	
	<fieldset
	style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
	<legend>
		Reporte de Condonacion de Moratorios
	</legend>
	<table>
		<tr>
			<td align="center" >
				<br></br>
			</td>
		</tr>	
	</table>
	</fieldset>
	
	<table border="1">
	<tr>
			<td width="20%" class="datos">Fecha:</td>
            <td width="30%">
              <html:text name="siafaForm" property="fechaEntrada" styleId="fechaEntrada" readonly="true" styleClass="datosTxtEntrada" />
              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
                <script type="text/javascript">
                  Calendar.setup({
                  inputField     :    "fechaEntrada",
                  ifFormat       :    "%d/%m/%Y",
                  button         :    "imgCalendario1"});
                </script>
            </td>
			<td class="datos" width="15%">
				Bucket:
			</td>
			<td align="left">
				<html:select property="comboCondonado" styleId="comboCondonado">
				<html:option value="" key="seleccionar" />
				<html:optionsCollection property="listaCarterasCondona" label="descripcion" value="clave"  />
				</html:select>
				<span class="Estilo3">*</span>
			</td>
			
			<td align="left" width="15%">
				<html:button property="generar" value="generar" styleClass="boton"  onclick="jsGenerarReporte();"/>
			</td>
		</tr>
		<tr>
			<td class="LabelRed" colspan="2">
					<nested:write name="siafaForm" property="mensajeExitoProceso"  />
			</td>
		</tr>
	</table>
	
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
	
</html:form>
