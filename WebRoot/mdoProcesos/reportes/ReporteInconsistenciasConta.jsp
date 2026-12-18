<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<script>
	function jsGeneraXLS(){
		if (!jsRequeridosTodos("propietario,periodo", document.siafaForm)) {
			alert('Todos los filtros son requeridos para generar el reporte');
			return;
		} 
		document.getElementById("Msjs").innerHTML = " ";
		document.getElementById("op").value="generarArchivo";
		document.forms[0].submit();	
	}
</script>

<html:form method="POST" action="/ReporteInconsistenciasConta">
<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td class="SubTit" align="left">Inconsistencias Contabilidad</td>
	</tr>
	<tr>
</tr>
</table>
<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr><td>
		<table width="50%" border="0" align="center">
		<tr>
	  	 	<td class="datos" height="20"><DIV id="Msjs"><bean:write name="siafaForm" property="msj"/></DIV></td>
	  	</tr>
		</table>
	</td></tr>
		<tr><td>
		<table width="50%" border="0" align="center">	
	  		<tr>
		      <td class="datos" align="left" valign="center">
		      	Propietario: &nbsp;&nbsp;
		      	<html:select name="siafaForm" property="propietario" styleId="propietario" size="30px" multiple="true">
					<html:optionsCollection property="cmbPropietario" label="descripcion" value="clave" />
				</html:select>	
		      
          		&nbsp; &nbsp; Periodo:  
          		(YYYYMM) &nbsp;&nbsp;
          		<html:select name="siafaForm" property="periodo" styleId="periodo" size="30px">
          			<html:option value="" key="seleccionar" />
					<html:optionsCollection property="cmbPeriodo" label="descripcion" value="clave" />
				</html:select>
		      </td>
          	</tr>
	    </table>
	    </td>
	</tr>
    <tr>
   		<td>	  		
		<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr class="datos" align="left">
				<td><br> &nbsp; <html:button property="btnXLS" value="Genera XLS" styleClass="boton" onclick="jsGeneraXLS()"/></td>  
   			</tr>
       	</table>
       	</td>
   	</tr>
 </table>
 		<nested:hidden name="siafaForm" property="op" styleId="op" />
</html:form>
