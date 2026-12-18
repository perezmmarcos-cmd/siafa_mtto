<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
 
<script>

 function jsImporteFinanciado(){
	    document.location.href ='<%=request.getContextPath()%>/comision/BaremoImporteFinanciado.do?op=init';
 }

 function jsOperaciones(){
	    document.location.href ='<%=request.getContextPath()%>/comision/BaremoOperaciones.do?op=init';
 }

 function jsLocalizadores(){
	    document.location.href ='<%=request.getContextPath()%>/comision/BaremoLocalizadores.do?op=init';
 }

 function jsGarantiaEstetica(){
	    document.location.href ='<%=request.getContextPath()%>/comision/BaremoGarantiaEstetica.do?op=init';
 }
 
 function jsBeneficia(){
	    document.location.href ='<%=request.getContextPath()%>/comision/BaremoBeneficia.do?op=init';
 }
 
 
 
 function jsCalculo(){

		if(document.getElementById("fechaInicial").value == "" || document.getElementById("fechaFinal").value == ""){
			alert("necesitas seleccionar ambas fechas..");			
		}else{
		 	document.getElementById("op").value="generarArchivo";
		 	document.getElementById("subOp").value="calculo";
			document.forms[0].submit();
		} 
		 
 
 }

 function jsCalculoCoordinador(){
	 	if(document.getElementById("fechaInicial").value == "" || document.getElementById("fechaFinal").value == "" || 
	 			document.getElementById("presupuestoVariable").value == ""){
			alert("necesitas seleccionar ambas fechas y presupuesto variable..");			
		}else{
	 	 	document.getElementById("op").value="generarArchivo";
		 	document.getElementById("subOp").value="calculoCoordinador";
			document.forms[0].submit();
		}
 }

 function jsCalculoDirector(){
	 	if(document.getElementById("fechaInicial").value == "" || document.getElementById("fechaFinal").value == "" || 
	 			document.getElementById("presupuestoVariable").value == ""){
			alert("necesitas seleccionar ambas fechas y presupuesto variable..");			
		}else{
		 	document.getElementById("op").value="generarArchivo";
		 	document.getElementById("subOp").value="calculoDirector";
			document.forms[0].submit();
		}
 }
 
 
 function jsActivos(){
	 	document.getElementById("op").value="generarArchivo";
	 	document.getElementById("subOp").value="activos";
	 	document.forms[0].submit();
 }
 	
 
 function jsTrimestral(){
	 	if(document.getElementById("fechaInicial").value == "" || document.getElementById("fechaFinal").value == "" || 
	 			document.getElementById("presupuestoVariable").value == ""){
			alert("necesitas seleccionar ambas fechas y presupuesto variable..");			
		}else{
		 	document.getElementById("op").value="generarArchivo";
	 		document.getElementById("subOp").value="trimestralCoordinador";
	 		document.forms[0].submit();
 		}
 } 
 
 function jsTrimestralDirector(){
	 	if(document.getElementById("fechaInicial").value == "" || document.getElementById("fechaFinal").value == "" || 
	 			document.getElementById("presupuestoVariable").value == ""){
			alert("necesitas seleccionar ambas fechas y presupuesto variable..");			
		}else{
		 	document.getElementById("op").value="generarArchivo";
		 	document.getElementById("subOp").value="trimestralDirector";
		 	document.forms[0].submit();
	 	}
 } 
 
 
function jsPorcentaje(){
	 	document.location.href ='<%=request.getContextPath()%>/comision/BaremoPorcentaje.do?op=init';
 }

function jsCoordina(){
	 	document.location.href ='<%=request.getContextPath()%>/comision/BaremoCoordina.do?op=init';

 }

function jsDirect(){
	 	document.location.href ='<%=request.getContextPath()%>/comision/BaremoDirect.do?op=init';

 }

 
 
</script>

<body>
<html:form method="REQUEST" action="/comision/BaremoPrincipal">
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
  	<tr>
      <td align="center" class="TitPrinc">Incentivos de Comisiones</td>
  	</tr>
  
  	<tr>
		<td>
				<table align="center" border="0">
					
					<tr>
						<td align="center" width="10%">
	   						<html:button property="consultar" value="Imp Finan" styleClass="boton"  onclick="jsImporteFinanciado();"/>
						</td>
						<td align="center" width="10%">
	   						<html:button property="consultar" value="Num Oper" styleClass="boton"  onclick="jsOperaciones();"/>
						</td>
						<td align="center" width="10%">
	   						<html:button property="consultar" value="Localiza" styleClass="boton"  onclick="jsLocalizadores();"/>
						</td>
						<td align="center" width="10%">
	   						<html:button property="consultar" value="Gar Este" styleClass="boton"  onclick="jsGarantiaEstetica();"/>
						</td>
						<td align="center" width="10%">
	   						<html:button property="consultar" value="Benefici" styleClass="boton"  onclick="jsBeneficia();"/>
						</td>
					</tr>
					
					<tr>
						<td align="center" width="10%" class="LabelRed">
	   						<nested:write name="siafaForm" property="periodoActivoImporteFinanciado" />
						</td>
						<td align="center" width="10%" class="LabelRed">
	   						<nested:write name="siafaForm" property="periodoActivoOperaciones" />
						</td>
						<td align="center" width="10%" class="LabelRed">
	   						<nested:write name="siafaForm" property="periodoActivoLocalizadores" />
						</td>
						<td align="center" width="10%" class="LabelRed">
	   						<nested:write name="siafaForm" property="periodoActivoGarantiaEstetica" />
						</td>
						<td align="center" width="10%" class="LabelRed">
	   						<nested:write name="siafaForm" property="periodoActivoBeneficia" />
						</td>
					</tr>
					
				</table>
		</td>
  	</tr>
  	
  	<tr>
  	<td>
  	
  </br>
  </br>
  </br>
  </br>
  	
  	<table align="center" border="0">
  					<tr>
						<td align="center" width="10%">
	   						<html:button property="consultar" value="Porcentaje" styleClass="boton"  onclick="jsPorcentaje();"/>
						</td>
						<td align="center" width="10%">
	   						<html:button property="consultar" value="Coordina" styleClass="boton"  onclick="jsCoordina();"/>
						</td>
						<td align="center" width="10%">
	   						<html:button property="consultar" value="Direct" styleClass="boton"  onclick="jsDirect();"/>
						</td>
					</tr>
					
					<tr>
						<td align="center" width="10%" class="LabelRed">
	   						<nested:write name="siafaForm" property="porcentajePeriodo" />
						</td>
						<td align="center" width="10%" class="LabelRed">
	   						<nested:write name="siafaForm" property="coordinaPeriodo" />
						</td>
						<td align="center" width="10%" class="LabelRed">
	   						<nested:write name="siafaForm" property="directPeriodo" />
						</td>
					</tr>
					
  	</table>	
  	</td>
  	</tr>
  
  
  	
  
  </table>
  
  
  </br>
  </br>
  </br>
  </br>
  </br>
  </br>
  
	<table  width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	  	<tr>
      		<td align="center" class="TitPrinc">Reportes</td>
  	    </tr>
	</table>

	<table  width="95%" align="center" border="0" cellspacing="0" cellpadding="0">

	
	  	<tr>
		
		<td width="10%" class="datos">Fecha Inicio</td>
  		<td width="20%">
					<html:text name="siafaForm" property="fechaInicial" styleId="fechaInicial" readonly="true" styleClass="datosTxtEntrada" size="15"/>
				<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario0" border="0"/>             
					<script type="text/javascript">
					  Calendar.setup({
					  inputField     :    "fechaInicial",
					  ifFormat       :    "%d/%m/%Y",
					  button         :    "imgCalendario0"});
					</script>
		</td>
		<td width="10%" class="datos">Fecha Final</td>
        <td width="20%">
					<html:text name="siafaForm" property="fechaFinal" styleId="fechaFinal" readonly="true" styleClass="datosTxtEntrada" size="15"/>
				<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
					<script type="text/javascript">
					  Calendar.setup({
					  inputField     :    "fechaFinal",
					  ifFormat       :    "%d/%m/%Y",
					  button         :    "imgCalendario1"});
					</script>
		</td>
		
		<td class="datos">
				Presupuesto Variable:
		</td>
		
		<td align="center" >
		          		<nested:text name="siafaForm" property="presupuestoVariable" styleId="presupuestoVariable" styleClass="input-upper" size="15" maxlength="15" onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
		</td>
		
     	</tr>
  	
  		<tr>
	  		<td align="center" >
			   			<html:button property="consultar" value="Asesor" styleClass="boton"  onclick="jsCalculo();"/>
			</td>
		</tr>
		
		<tr>
			<td align="center" >
			   			<html:button property="consultar" value="Coordina" styleClass="boton"  onclick="jsCalculoCoordinador();"/>
			</td>
		</tr>
		
		<tr>
			<td align="center" >
			   			<html:button property="consultar" value="Director" styleClass="boton"  onclick="jsCalculoDirector();"/>
			</td>
  		</tr>

  		<tr>
	  		<td align="center" >
			   			<html:button property="consultar" value="Trim C" styleClass="boton"  onclick="jsTrimestral();"/>
			</td>
  		</tr>

  		<tr>
	  		<td align="center" >
			   			<html:button property="consultar" value="Trim D" styleClass="boton"  onclick="jsTrimestralDirector();"/>
			</td>
  		</tr>
  		
  		<tr>
	  		<td align="center" >
			   			<html:button property="consultar" value="Activos" styleClass="boton"  onclick="jsActivos();"/>
			</td>
  		</tr>
  	
	</table>


  
  
 <html:hidden property="op" styleId="op"/> 
 <html:hidden property="subOp" styleId="subOp"/> 
 
</html:form>
</body>