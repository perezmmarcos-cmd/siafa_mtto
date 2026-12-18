<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script>
	function jsGeneraXLS(){
		if (!jsRequeridosTodos("cboPropietario,tipoCartera,periodo", document.siafaForm)) {
			alert('Todos los filtros son requeridos para generar el reporte');
			return;
		} 
		
		
		document.getElementById("op").value="generarArchivo";
		document.getElementById("subOp").value = "Cobranza";
		document.forms[0].submit();	
	}
	
	function jsLimpiar() {
		document.getElementById("cboPropietario").value= "";
		document.getElementById("cboCartera").value= "";
		document.getElementById("tipoCartera").value= "";
		document.getElementById("periodo").value= "";
		
		
		jsShowCartera();
	}
	
	function jsCarga() {
		jsShowCartera();
		
	}
	
	function jsShowCartera() {
		var cboPropietario = document.getElementById("cboPropietario");
		var cboCIBanco = document.getElementById("cboCartera");
		
		if(cboPropietario.value == 2) { //CIBANCO
			cboCIBanco.style.visibility = 'visible';
		} else {
			cboCIBanco.style.visibility = 'hidden';
			cboCIBanco.value = '';
		} 
	}
</script>

<html:form method="POST" action="/ReporteCobranza">
<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td height="30px">
		</td>
	</tr>
	<tr>
		<td>
			<table width="50%" border="0" align="center">	
		  		<tr>
					<td align="left" class="datos" width="70px">
						Propietario:
					</td>
					<td align="left" nowrap="nowrap" width="200px">
						<html:select name="siafaForm" property="cboPropietario" styleId="cboPropietario" size="3"  onchange="jsShowCartera()">
							<html:optionsCollection property="propietariosList" label="descripcion" value="clave" />
						</html:select>
					</td>
					<td align="left" class="datos" width="90px"><bean:message key="ProcesosContables.cartera"/></td>
					<td align="left" nowrap="nowrap">
						<html:select property="cboCartera" styleId="cboCartera" multiple="true">
         					<html:optionsCollection property="lstCartera" label="descripcion" value="clave"/>
         				</html:select>
					</td>
				</tr>
				<tr>
					<td height="10px">
					</td>
				</tr>
				<tr>
				 	<td class="datos">
				 		Tipo Cartera: &nbsp;
				 	</td>
				  	<td class="datos">
			  		    <html:select name="siafaForm" property="tipoCartera" styleId="tipoCartera">
			  		   	   <html:option value="" key="seleccionar" />
				  		   <html:optionsCollection name="siafaForm" property="cmbTipoCartera" label="nombre" value="valor"/>
			  			</html:select>
				  	</td> 
				  	<td class="datos" width="100px" align="left">
					Periodo&nbsp;(YYYYMM):&nbsp;
					</td>
					<td align="left">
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
		<td height="30px">
		</td>
	</tr>
	<tr>
		<td width="100%" align="center">
			<table>
	             <tr>	
	           		<td align="left">
  	    				<table width="340px" border="0" cellspacing="0" cellpadding="0">
							<tr>
								<td>
									<botonTag:boton action="Generar&nbsp;Reporte" id="btnRptGenerar" call="jsGeneraXLS();" proceso="3" name="siafaForm" />  
								</td>
								<td>
								</td>
							</tr>
						</table>
					</td>
					<td width="70px"></td>
	           		<td width="80px" align="right">
  	    				<html:button property="btnLimpiar" value="Limpiar" styleClass="boton" onclick="jsLimpiar()"/>
					</td>
       			</tr>
			</table>
		</td>
	</tr>  
 </table>
 <html:hidden name="siafaForm" property="op" styleId="op" />
 <html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
