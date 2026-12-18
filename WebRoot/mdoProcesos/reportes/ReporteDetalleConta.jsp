<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<script>
	function jsGeneraXLS(){
		//mostrarMascara();
		document.getElementById("Msjs").innerHTML = " ";
		document.getElementById("op").value="generarArchivo";
		document.forms[0].submit();	
	}
</script>

<html:form method="POST" action="/ReporteDetalleConta">
<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td class="SubTit" align="left">Detalle Contabilidad</td>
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
		      <td class="datos" align="left" valign="center">
		      	 &nbsp; &nbsp; Operaciones: &nbsp; &nbsp;
		      </td>
		      <td class="datos" align="left" valign="top">
		      	<i><font color="brown">* Ingresar los folios de las operaciones delimitados por coma(,)</font></i>
				<html:textarea  name="siafaForm" property="idOperaciones" style="border:0px;text:center" cols="60" rows="2"></html:textarea>		      
		      </td>
		    </tr>
		    <tr>
		       <td class="datos" align="right" valign="center">
          		Periodo:  
          		(YYYYMM)
		      </td>
		      <td class="datos" align="left" valign="top">
			      <html:select name="siafaForm" property="periodo" styleId="periodo" size="30px">
						<html:optionsCollection property="cmbPeriodo" label="descripcion" value="clave" />
				  </html:select>
			 </td>
          	</tr>
	    </table>
	    </td>
	</tr>
    <tr>
   		<td>	  		
		<table width="60%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr class="datos" align="left">
				<td><br> &nbsp; <html:button property="btnXLS" value="Genera XLS" styleClass="boton" onclick="jsGeneraXLS()"/></td>  
   			</tr>
       	</table>
       	</td>
   	</tr>
 </table>
 		<nested:hidden name="siafaForm" property="op" styleId="op" />
</html:form>
