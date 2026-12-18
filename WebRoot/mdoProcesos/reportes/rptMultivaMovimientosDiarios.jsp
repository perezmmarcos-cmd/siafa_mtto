<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>  

<script>
	function jsGeneraXLS() {
		
		if (!jsRequeridosTodos("cboPeriodo,fechaInicio,fechaFin", document.siafaForm)) {
			alert('Periodo y fechas son requeridos');
			return;
		}
		
		if (!comparaFecha(document.getElementById("fechaInicio"), document.getElementById("fechaFin"),"La Fecha Fin no puede ser menor")) {
			return;
		}
				
		document.getElementById("op").value="generarArchivo";
		document.getElementById("subOp").value = "MultivaMovimientosDiarios";
		document.forms[0].submit();	
	}

</script>

<html:form method="POST" action="/rptMovimientosDiarios">
<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td class="SubTit" align="left">Multiva Movimientos Diarios</td>
	</tr>
	<tr>
</tr>
</table>
<br/>
<br/>
<br/>
<table width="60%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr><td>	
				<fieldset
					style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Fechas
					</legend>
				</fieldset>
				<table width="100%" border="0" align="center">	
			  		<tr>
		  				<td class="datos" align="left" valign="center">
		          			&nbsp; &nbsp; Periodo:  
		          			(YYYYMM) &nbsp;&nbsp;
		                </td>
		                <td class="datos" align="left" valign="center">
		                	<html:select name="siafaForm" property="periodo" styleId="periodo" size="30px">
		                		<html:option value="" key="seleccionar" />
								<html:optionsCollection property="cmbPeriodo" label="descripcion" value="clave" />
							</html:select>
		                </td>
		                <td class="datos" align="left" valign="center">
		                	Fecha Inicio: &nbsp;&nbsp;
		                </td>
		                <td class="datos" align="left" valign="center">
		                	<html:text name="siafaForm" property="fechaInicio" size="13" readonly="true" />&nbsp;
												<img
										src="<%=request.getContextPath()%>/media/images/calendar.gif"
										id="imgCalendario1" border="0" />
									<script type="text/javascript">
										Calendar.setup( {
											inputField : "fechaInicio",
											ifFormat : "%d/%m/%Y",
											button : "imgCalendario1"
										});
									</script>	                
		                </td>
		                <td class="datos" align="left" valign="center">
		                	Fecha Fin: &nbsp;&nbsp;
		                </td>
		                <td class="datos" align="left" valign="center">
		                	<html:text name="siafaForm" property="fechaFin" size="13" readonly="true" />&nbsp;
							<img
							src="<%=request.getContextPath()%>/media/images/calendar.gif"
							id="imgCalendario2" border="0" />
							<script type="text/javascript">
								Calendar.setup({
									inputField : "fechaFin",
									ifFormat : "%d/%m/%Y",
									button : "imgCalendario2"
								});
							</script>                  
		                </td>
		                
		          	</tr>
			    </table>
	    </td>
	</tr>
    <tr>
   		<td>	  		
		<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr class="datos" align="left">
				<td><br> &nbsp; 
					<botonTag:boton action="Generar&nbsp;Reporte" id="btnRptGenerar" call="jsGeneraXLS();" proceso="3" name="siafaForm" />
				</td>  
   			</tr>
       	</table>
       	</td>
   	</tr>
 </table>
 		<nested:hidden name="siafaForm" property="op" styleId="op" />
 		<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
