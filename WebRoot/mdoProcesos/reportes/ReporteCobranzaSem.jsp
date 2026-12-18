<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<script>
	function jsGenerarReporte(){
		document.getElementById("op").value="generarArchivo";
		document.getElementById("subOp").value="CobranzaSemanal";
		document.forms[0].submit();	
	}

	function jsLimpiar() {
	}
	
	function jsCarga() {
	}
</script>

<html:form method="POST" action="/ReporteCobranzaSem">
<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr height="30px"><td>&nbsp;</td></tr>
	<tr>
		<td align="center">
			<fieldset
				style="width: 700px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
				<legend>
					Resumen Cobranza
				</legend>
				<table width="60%" border="0" align="center">	
			  		<tr>
				      <td class="datos" align="left" valign="center">
						<display:table id="identificador" class="EstiloFM" style="datosConFondo" name="siafaForm.elementList">
						    <display:column title="PROPIETARIO" headerClass="hd11" style="text-align: center; Width:15%">
						   		<nested:write name="identificador" property="descripcion" />
						    </display:column>
						    <display:column title=" N° CONTRATOS" headerClass="hd11" style="text-align: center; Width:10%">
						   		<nested:write name="identificador" property="contratos" />
						    </display:column>
						    <display:column title="EXIGIBLE" headerClass="hd11" style="text-align: center; Width:20%">
						   		<nested:write name="identificador" format="$ #,##0.00" property="exigible" />
						    </display:column>
						    <display:column title="COBROS" headerClass="hd11" style="text-align: center; Width:20%">
						   		<nested:write name="identificador" format="$ #,##0.00" property="cobros" />
						    </display:column>
						 </display:table>
				      </td>
		          	</tr>
			    </table>
			</fieldset>
		</td>
	</tr>
	<tr height="30px"><td>&nbsp;</td></tr>
		<tr>
			<td width="100%" align="center">
				<table>
		             <tr>	
		           		<td align="left">
	  	    				<table width="340px" border="0" cellspacing="0" cellpadding="0">
								<tr>
									<td>
										<botonTag:boton action="Generar Reporte" id="btnGenerarRpt" call="jsGenerarReporte();" proceso="3" name="siafaForm" />	
									</td>
									<td>
									</td>
								</tr>
							</table>
						</td>
						<td width="70px"></td>
		           		<td width="80px" align="right">
	  	    				
						</td>
	       			</tr>
				</table>
			</td>
		</tr>
 </table>
 
 		<html:hidden name="siafaForm" property="op" styleId="op" />
 		<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
