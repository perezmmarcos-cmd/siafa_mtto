<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script>
	function jsGenerarReporte(subOpe) {
		document.getElementById("subOp").value = subOpe;
		document.getElementById("op").value = "generarArchivo";
		document.forms[0].submit();	
	}
</script>

<html:form method="POST" action="/ReporteCifrasConta">
<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr><td height="30px" /></tr>
	<tr><td>
		<table width="50%" border="0" align="center">	
	  		<tr>
		      <td class="datosEtiqueta"  valign="center">
		      	Propietario: &nbsp;&nbsp;
		      </td>
		      <td class="datos" valign="center">
		      	<html:select name="siafaForm" property="propietario" styleId="propietario" size="3" style="Width:130px;" styleClass="datos" >
					<html:optionsCollection name="siafaForm" property="cmbPropietario" label="descripcion" value="clave" />
				</html:select>	
		      </td>
		      <td class="datosEtiqueta"  valign="center">
          		Periodo (YYYYMM):
          	  </td>
          	  <td class="datos" valign="center">
          		<html:select name="siafaForm" property="periodo" styleId="periodo" size="30px">
					<html:optionsCollection name="siafaForm" property="cmbPeriodo" label="descripcion" value="clave" />
				</html:select>
		      </td>
          	</tr>
	    </table>
	    </td>
	</tr>
	<tr><td height="30px" /></tr>
    <tr>
   		<td>	  		
		<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr class="datos" align="left">
				<td><botonTag:boton action="Conceptos" id="btnConceptos" call="jsGenerarReporte('CifrasXConcepto');" proceso="3" name="siafaForm" /></td>
				<td><botonTag:boton action="Cuentas Cartera" id="btnCuentas" call="jsGenerarReporte('CifrasXCuentas');" proceso="3" name="siafaForm" /></td>
				<td><botonTag:boton action="Fallidos" id="btnFallidos" call="jsGenerarReporte('CifrasXFallidos');" proceso="3" name="siafaForm" /></td>
				<td><botonTag:boton action="No Vendidos" id="btnNoVendidos" call="jsGenerarReporte('CifrasInteresNoVendido');" proceso="3" name="siafaForm" /></td>
				<td><botonTag:boton action="Cuentas Cartera Det" id="btnCuentasD" call="jsGenerarReporte('CifrasXCuentasDetalle');" proceso="3" name="siafaForm" /></td>
   			</tr>
       	</table>
       	</td>
   	</tr>
 </table>
 
 <html:hidden name="siafaForm" property="op" styleId="op" />
 <html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
