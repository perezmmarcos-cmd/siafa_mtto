<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script>
	function jsGenerarReporte(){

    	var todayTime = new Date();
    	var month = todayTime.getMonth() + 1;
    	if(month.value != 10 || month.value != 11 || month.value != 12){
    		month = '0' + month;
    	}
    	var day = todayTime.getDate();
    	var year = todayTime .getFullYear();
    	var fechaActual = day + "/" + month + "/" + year;

 		if(document.getElementById("fechaInicial").value == ""){
 			alert("Ingresa una fecha...");
 	    }else if(document.getElementById("fechaInicial").value == fechaActual){
 	    	alert("No se puede usar la fecha actual");
 	    }else{
	    	siafaForm.op.value = 'generarArchivo';
	    	siafaForm.subOp.value = 'ComercialDiario';
	  		siafaForm.submit();
 	    }
	} 
	
	function jsLimpiar() {
		document.getElementById("fechaInicial").value= "";
	}
	
	function jsCarga() {}
	
</script>
</head>

<div id="divBody">
<html:form method="REQUEST" action="/ReportesDiario">
<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td height="30px">&nbsp;</td>
	</tr>
	<tr>
		<td  align="center">
			<fieldset style="width: 700px; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 1px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					<legend>
						Fecha Activación Contrato
					</legend>
					<table >	
						<tr><td height="5px" /></tr>
						<tr>
							<td class="datosEtiqueta">Fin:</td>
			        		<td width="120px">
								<html:text name="siafaForm" property="fechaInicial" styleId="fechaInicial" readonly="true" styleClass="datosTxtEntrada" size="15"/>
							</td>
							<td width="20px">
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
									<script type="text/javascript">
									  Calendar.setup({
									  inputField     :    "fechaInicial",
									  ifFormat       :    "%d/%m/%Y",
									  button         :    "imgCalendario1",
										disableFunc: function(date) {
			          						var now= new Date();
			        						return (date.getTime() >= now.getTime());
			    						}
										});
									</script>
							</td>
							<td width="20px">&nbsp;</td>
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
	  	    				<html:button property="btnLimpiar" value="Limpiar" styleClass="boton" onclick="jsLimpiar()"/>
						</td>
	       			</tr>
				</table>
			</td>
		</tr>
</table>
	<html:hidden name="siafaForm" property="op" styleId="op"/>
	<html:hidden name="siafaForm" property="subOp" styleId="subOp"/>
</html:form>
</div>
