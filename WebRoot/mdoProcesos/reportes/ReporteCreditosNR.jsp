<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<script>
	function jsGeneraXLS(){
		//mostrarMascara();
		document.getElementById("subOp").value="generaReporteXLS";
		document.getElementById("op").value="generarArchivo";
		document.forms[0].submit();	
	}
	
	function jsGeneraTXT(){
		//mostrarMascara();
		document.getElementById("subOp").value="generaReporteTXT";
		document.getElementById("op").value="generarArchivo";
		document.forms[0].submit();
	}
</script>

<html:form method="POST" action="/ReporteCreditosNR">
<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td class="SubTit" align="left">Generación de Reporte de Créditos No Revolventes </td>
	</tr>
	<tr>
</tr>
</table>
<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr><td>
		<table width="60%" border="0" align="center">
		<tr>
	  	 	<td class="datos" height="20"><DIV id="Msjs"><bean:write name="siafaForm" property="msj"/></DIV></td>
	  	</tr>
		</table>
	</td></tr>
		<tr><td>
		<table width="60%" border="0" align="center">	
	  		<tr>
	          <td class="datos" align="left">
	          		Año: &nbsp;
	          	  <html:select name="siafaForm" property="cboAnio" >
		          	  <html:option value="-1">Seleccionar una opción</html:option>
		          	  <html:optionsCollection name="siafaForm" property="anio" label="nombre" value="valor"/>
		          </html:select>
		      </td>
	          <td class="datos">	
					Bimestre: &nbsp;
	        	<html:select name="siafaForm" property="cboBimestre" >
		        	  <html:option value="-1">Seleccionar una opción</html:option>
		        	  <html:optionsCollection name="siafaForm" property="bimestre" label="nombre" value="valor"/>
		        </html:select>
			  </td>
			  <td class="datos">
			  		Tipo Reporte
			  	  <html:select name="siafaForm" property="cboTipoRep">
			  		  <html:option value="-1">Seleccionar una opción</html:option>
			  		  <html:optionsCollection name="siafaForm" property="tipoReporte" label="nombre" value="valor"/>
           		  </html:select>
			  </td>                  
          	</tr>
	    </table>
	    </td>
	</tr>
    <tr>
   		<td>	  		
		<table width="60%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
				<td> <br> &nbsp; <html:button property="btnXLS" value="Genera XLS" styleClass="boton" onclick="jsGeneraXLS()"/>  
				<html:button property="btnTXT" value="Genera TXT" styleClass="boton" onclick="jsGeneraTXT()"/></td>
   			</tr>
       	</table>
       	</td>
   	</tr>
 </table>
 		<nested:hidden name="siafaForm" property="subOp" styleId="subOp" />
 		<nested:hidden name="siafaForm" property="op" styleId="op" />
 		<nested:hidden name="siafaForm" property="ext" styleId="ext" />
</html:form>
