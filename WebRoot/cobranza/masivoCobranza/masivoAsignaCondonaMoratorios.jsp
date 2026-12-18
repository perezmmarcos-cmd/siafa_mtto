<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>

<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>	
<script>
	
	function jsMasivoCalculado() {
		
		if(!confirm("¿Confirmas la ejecucion del MASIVO calculado para moratorios?")){
				return;
  		}else{
  				if(document.getElementById("fechaEntrada").value == "" || document.getElementById('comboCartera').value == ""){
  					alert("Favor de seleccionar algun BUCKET y fecha de entrada");
  				}else{
					document.getElementById('op').value = 'consultar';
					document.getElementById('subOp').value ='masivoCalculado'
					document.forms[0].submit();
  				}
  		}
		
	}	
	
	function jsMasivoCondonado() {
		
		if(!confirm("¿Confirmas la ejecucion del MASIVO condonado para moratorios?")){
				return;
  		}else{
  			  	if(document.getElementById('comboCondonado').value == ""){
  					alert("Favor de seleccionar alguna opcion BUCKET o Domiciliado ");
  				}else{
					document.getElementById('op').value = 'consultar';
					document.getElementById('subOp').value ='masivoCondonado'
					document.forms[0].submit();
  				}
  			
  		}
		
	}	
	
	
</script>
<html:form method="POST" action="/MasivoAsignaCondonaMoratoriosAction" >
	
	<table>
	  <tr>
		<td align="center" class=SubTit>Masivo Asignador Moratorios.............................................................</td>
		
	  </tr>
	</table>
	
	<table>
	  <tr>
		<td>
		<br></br>
		</td>
	  </tr>
	</table>
	
	
	<fieldset
	style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
	<legend>
		Asignacion Masiva de Moratorios Calculados
	</legend>
	<table>
		<tr>
			<td align="center" class="datos" >
				<BR></BR>
			</td>
		</tr>	
	</table>
	<table border="0">
		<tr>
			<td width="20%" class="datos">Capturar Bucket:</td>
			<td>
				<html:select property="comboCartera" styleId="comboCartera">
				<html:option value="" key="seleccionar" />
				<html:optionsCollection property="listaCarteras" label="descripcion" value="clave"  />
				</html:select>
				<span class="Estilo3">*</span>
			</td>
			<td class="datos">Fecha:</td>
            <td width="30%">
              <html:text name="siafaForm" property="fechaEntrada" styleId="fechaEntrada" readonly="true" styleClass="datosTxtEntrada" />
              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
                <script type="text/javascript">
                  Calendar.setup({
                  inputField     :    "fechaEntrada",
                  ifFormat       :    "%d/%m/%Y",
                  button         :    "imgCalendario1"});
                </script>
            <span class="Estilo3">*</span>
            </td>
            <td align="left" width="15%">
				<html:button property="ejecutar" value="ejecutar" styleClass="boton"  onclick="jsMasivoCalculado();"/>
			</td>
		</tr>
	</table>
	</fieldset>
	
	<table>
		<tr>
			<td align="center" class="datos" >
				<BR></BR>
				<BR></BR>
				<BR></BR>
			</td>
		</tr>	
	</table>
	
	<fieldset
	style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
	<legend>
		Asignacion Masiva de Moratorios Condonados
	</legend>
	<table>
		<tr>
			<td align="center" class="datos" >
				<BR></BR>
			</td>
		</tr>	
	</table>
	<table border="0">
		<tr>
			<td width="20%" class="datos">Capturar Bucket:</td>
			<td>
				<html:select property="comboCondonado" styleId="comboCondonado">
				<html:option value="" key="seleccionar" />
				<html:optionsCollection property="listaCarterasCondona" label="descripcion" value="clave"  />
				</html:select>
				<span class="Estilo3">*</span>
			</td>
			<td align="left" width="15%">
				<html:button property="ejecutar" value="ejecutar" styleClass="boton"  onclick="jsMasivoCondonado();"/>
			</td>
		</tr>	
	</table>
	</fieldset>
	
	<table border="1">
		<tr>
			<td class="LabelRed" colspan="2">
					<nested:write name="siafaForm" property="mensajeExitoProceso"  />
			</td>
		</tr>
	</table>
	
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
	
</html:form>
