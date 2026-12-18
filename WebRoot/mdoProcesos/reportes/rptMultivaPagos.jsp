<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>  

<script>
	function jsGeneraArchivo() {
		if (!jsRequeridosTodos("cboPeriodo,fechaInicio,fechaFin,cboFormato", document.siafaForm)) {
			alert('Periodo, fechas y formato son requeridos');
			return;
		}
		if(!comparaFecha(document.getElementById("fechaInicio"), document.getElementById("fechaFin"),"La Fecha Fin no puede ser menor")) {
			return;
		}
		
		var formato = document.getElementById("cboFormato");
		if (formato.value == 1) {
			if (!jsRequeridosTodos("cboTipoReporte", document.siafaForm)) {
				alert('Tipo reporte es requerido');
				return;
			}
		}
		
		document.getElementById("op").value="generarArchivo";
		if (formato.value == 1) {                		
  			document.getElementById("subOp").value="MultivaPagosTXT";
    	} else if (formato.value == 2){
    		document.getElementById("subOp").value="MultivaPagosXLS";
    	}    	  
		document.forms[0].submit();
	}

	function jsHabilitarReporte(formato) {
		if (formato.value == 1){
			Habilitacombo(document.getElementById("cboTipoReporte"),true);			
		} else if (formato.value == 0 ||  formato.value == 2){
			Habilitacombo(document.getElementById("cboTipoReporte"),false);
		}		
	}
	
	function jsCarga(){
		if (document.getElementById("cboFormato").value != 1) {
			Habilitacombo(document.getElementById("cboTipoReporte"),false);
		}
	}
</script>

<html:form method="POST" action="/ReporteMultivaPagos">
<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td class="SubTit" align="left">Multiva Pagos</td>
	</tr>
	<tr height="25px"><td></td></tr>
</table>
<table width="50%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td>
			<fieldset
				style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
				<legend>
					Fechas
				</legend>
			</fieldset>
			<table  width="100%" align="center" border="0" cellspacing="0" cellpadding="0">	
				<tr valing="center">
			              <td class="datos" align="right" valign="center">
			        			&nbsp; &nbsp; Periodo
			        			(YYYYMM):
			              </td>
			              <td class="datos" align="left" valign="center">
			              	<html:select name="siafaForm" property="periodo" styleId="cboPeriodo" size="100px">
			              		<html:option value="" key="seleccionar" />
								<html:optionsCollection property="cmbPeriodo" label="descripcion" value="clave" />
							</html:select>
			              </td> 
			              <td class="datos" align="right" valign="center">
			              	Fecha Inicio: &nbsp;&nbsp;
			              </td>
			              <td class="datos" align="left" valign="center">
			              	<html:text name="siafaForm" property="fechaInicio" styleId="fechaInicio" size="16" readonly="true" styleClass="datosTxtEntrada" />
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
			              <td class="datos" align="right" valign="center">
			              	Fecha Fin: &nbsp;&nbsp;
			              </td>
			              <td class="datos" align="left" valign="center">
			              	<html:text name="siafaForm" property="fechaFin" styleId="fechaFin"  size="16" readonly="true" styleClass="datosTxtEntrada" />
							<img
							src="<%=request.getContextPath()%>/media/images/calendar.gif"
							id="imgCalendario2" border="0" />
							<script type="text/javascript">
								Calendar.setup( {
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
	<tr height="20px"><td></td></tr>
	<tr>
		<td>
			<fieldset
				style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
				<legend>
					Tipo Reporte
				</legend>
			</fieldset>
			<table  width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="datos" align="right" valign="center" width="100px">
		              	Formato: 
		              </td>
		              <td class="datos" align="left" valign="center">
		              	<html:select name="siafaForm" property="cboFormato" styleId="cboFormato" size="30px" onchange="jsHabilitarReporte(this)">
		              		<html:option value="0" key="seleccionar" />
							<html:optionsCollection property="formatoList" label="descripcion" value="clave" />
						</html:select>              
		              </td>
		              <td class="datos" align="right" valign="center" width="100px">
		              	Reporte: 
		              </td>
		              <td class="datos" align="left" valign="center">
		              	<html:select name="siafaForm" property="cboTipoReporte" styleId="cboTipoReporte" size="30px">
		              		<html:option value="0" key="seleccionar" />
							<html:optionsCollection property="tipoRerpoteList" label="nombre" value="valor" />
						</html:select>              
              		</td>
    			</tr>
			</table>
		</td>
	</tr>				
</table>
              
<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr height="25px"><td></td></tr>
	<tr>
		<td aling="center">
			<botonTag:boton action="Generar&nbsp;Reporte" id="btnRptGenerar" call="jsGeneraArchivo();" proceso="3" name="siafaForm" />
		</td>  
	</tr>
</table>
 	
 		<nested:hidden name="siafaForm" property="op" styleId="op" />
 		<nested:hidden name="siafaForm" property="subOp" styleId="subOp" />
</html:form>
