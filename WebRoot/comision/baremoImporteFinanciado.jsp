<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
  
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>  
  
  <script>
  
  
  function jsRegresarPrincipal(){
	   document.location.href ='<%=request.getContextPath()%>/comision/BaremoPrincipal.do?op=init';
  }
  
  
  function jsGuardar(){
	if(
		document.getElementById("desde1").value == "" ||
		document.getElementById("desde2").value == "" ||
		document.getElementById("desde3").value == "" ||
		document.getElementById("desde4").value == "" ||
		document.getElementById("desde5").value == "" ||
		document.getElementById("desde6").value == "" ||
		document.getElementById("desde7").value == "" ||
		document.getElementById("desde8").value == "" ||
		document.getElementById("desde9").value == "" ||
		
		document.getElementById("hasta1").value == "" ||
		document.getElementById("hasta2").value == "" ||
		document.getElementById("hasta3").value == "" ||
		document.getElementById("hasta4").value == "" ||
		document.getElementById("hasta5").value == "" ||
		document.getElementById("hasta6").value == "" ||
		document.getElementById("hasta7").value == "" ||
		document.getElementById("hasta8").value == "" ||
		document.getElementById("hasta9").value == "" ||
		
		document.getElementById("porcentaje1").value == "" ||
		document.getElementById("porcentaje2").value == "" ||
		document.getElementById("porcentaje3").value == "" ||
		document.getElementById("porcentaje4").value == "" ||
		document.getElementById("porcentaje5").value == "" ||
		document.getElementById("porcentaje6").value == "" ||
		document.getElementById("porcentaje7").value == "" ||
		document.getElementById("porcentaje8").value == "" ||
		document.getElementById("porcentaje9").value == "" ||
		
		document.getElementById("sueldoFijoA1").value == "" ||
		document.getElementById("sueldoFijoA2").value == "" ||
		document.getElementById("sueldoFijoA3").value == "" ||
		document.getElementById("sueldoFijoA4").value == "" ||
		document.getElementById("sueldoFijoA5").value == "" ||
		document.getElementById("sueldoFijoA6").value == "" ||
		document.getElementById("sueldoFijoA7").value == "" ||
		document.getElementById("sueldoFijoA8").value == "" ||
		document.getElementById("sueldoFijoA9").value == "" ||
		
		document.getElementById("sueldoFijoB1").value == "" ||
		document.getElementById("sueldoFijoB2").value == "" ||
		document.getElementById("sueldoFijoB3").value == "" ||
		document.getElementById("sueldoFijoB4").value == "" ||
		document.getElementById("sueldoFijoB5").value == "" ||
		document.getElementById("sueldoFijoB6").value == "" ||
		document.getElementById("sueldoFijoB7").value == "" ||
		document.getElementById("sueldoFijoB8").value == "" ||
		document.getElementById("sueldoFijoB9").value == "" ||
		
		document.getElementById("complemento1").value == "" ||
		document.getElementById("complemento2").value == "" ||
		document.getElementById("complemento3").value == "" ||
		document.getElementById("complemento4").value == "" ||
		document.getElementById("complemento5").value == "" ||
		document.getElementById("complemento6").value == "" ||
		document.getElementById("complemento7").value == "" ||
		document.getElementById("complemento8").value == "" ||
		document.getElementById("complemento9").value == "" ||
		
		document.getElementById("gasolina1").value == "" ||
		document.getElementById("gasolina2").value == "" ||
		document.getElementById("gasolina3").value == "" ||
		document.getElementById("gasolina4").value == "" ||
		document.getElementById("gasolina5").value == "" ||
		document.getElementById("gasolina6").value == "" ||
		document.getElementById("gasolina7").value == "" ||
		document.getElementById("gasolina8").value == "" ||
		document.getElementById("gasolina9").value == "" ||
		
		document.getElementById("usuario").value == "" ||
		document.getElementById("password").value == ""

		
		
	){
		alert("No se guardará la información, hasta que complete los campos");
	}else{
		
		document.getElementById("desde1").value;
		document.getElementById("desde2").value;
		document.getElementById("desde3").value;
		document.getElementById("desde4").value;
		document.getElementById("desde5").value;
		document.getElementById("desde6").value;
		document.getElementById("desde7").value;
		document.getElementById("desde8").value;
		document.getElementById("desde9").value;
		
		document.getElementById("hasta1").value;
		document.getElementById("hasta2").value;
		document.getElementById("hasta3").value;
		document.getElementById("hasta4").value;
		document.getElementById("hasta5").value;
		document.getElementById("hasta6").value;
		document.getElementById("hasta7").value;
		document.getElementById("hasta8").value;
		document.getElementById("hasta9").value;
		
		document.getElementById("porcentaje1").value;
		document.getElementById("porcentaje2").value;
		document.getElementById("porcentaje3").value;
		document.getElementById("porcentaje4").value;
		document.getElementById("porcentaje5").value;
		document.getElementById("porcentaje6").value;
		document.getElementById("porcentaje7").value;
		document.getElementById("porcentaje8").value;
		document.getElementById("porcentaje9").value;
		
		document.getElementById("sueldoFijoA1").value;
		document.getElementById("sueldoFijoA2").value;
		document.getElementById("sueldoFijoA3").value;
		document.getElementById("sueldoFijoA4").value;
		document.getElementById("sueldoFijoA5").value;
		document.getElementById("sueldoFijoA6").value;
		document.getElementById("sueldoFijoA7").value;
		document.getElementById("sueldoFijoA8").value;
		document.getElementById("sueldoFijoA9").value;
		
		document.getElementById("sueldoFijoB1").value;
		document.getElementById("sueldoFijoB2").value;
		document.getElementById("sueldoFijoB3").value;
		document.getElementById("sueldoFijoB4").value;
		document.getElementById("sueldoFijoB5").value;
		document.getElementById("sueldoFijoB6").value;
		document.getElementById("sueldoFijoB7").value;
		document.getElementById("sueldoFijoB8").value;
		document.getElementById("sueldoFijoB9").value;
		
		document.getElementById("complemento1").value;
		document.getElementById("complemento2").value;
		document.getElementById("complemento3").value;
		document.getElementById("complemento4").value;
		document.getElementById("complemento5").value;
		document.getElementById("complemento6").value;
		document.getElementById("complemento7").value;
		document.getElementById("complemento8").value;
		document.getElementById("complemento9").value;
		
		document.getElementById("gasolina1").value;
		document.getElementById("gasolina2").value;
		document.getElementById("gasolina3").value;
		document.getElementById("gasolina4").value;
		document.getElementById("gasolina5").value;
		document.getElementById("gasolina6").value;
		document.getElementById("gasolina7").value;
		document.getElementById("gasolina8").value;
		document.getElementById("gasolina9").value;
		
		document.getElementById("op").value="guardar";
		document.forms[0].submit();
	}
	  
  }
  
  
  function jsRefrescar(){
	  	document.getElementById("op").value="obtenerDatosInicilizacionPantalla";
		document.forms[0].submit();
  }
  
  
   function jsVerificarF5(){
	 var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}
  
  </script>

<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="REQUEST" action="/comision/BaremoImporteFinanciado">
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
 	
  	<tr>
      <td align="center" class="TitPrinc">Incentivos de Comisiones por Importe Financiado</td>
  	</tr>

	<tr>
	<td>
		<table align="center" border="0">
			<tr>
			<td>
				
			<display:table name="listaBaremoImporteFinanciado" pagesize="10" id="row" class="EstiloFM" style="datosConFondo" 
            			   requestURI="/comision/BaremoImporteFinanciado.do?op=init" >
				    <display:column title="Desde" headerClass="hd11" style="text-align: center; Width:10%">
							<nested:write name="row" property="desde" format="$ ###,##0.00"/>
				    </display:column>
				    <display:column title="Hasta" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="row" property="hasta" format="$ ###,##0.00"/>
				    </display:column>
				    <display:column title="Porcentaje" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="row" property="porcentaje" />%
				    </display:column>
				    <display:column title="Sueldo Fijo Finanmadrid" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="row" property="sueldoFijoA" format="$ ###,##0.00"/>
				    </display:column>
				    <display:column title="Sueldo Fijo Outsourcing" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="row" property="sueldoFijoB" format="$ ###,##0.00"/>
				    </display:column>
				    <display:column title="Complemento Final" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="row" property="hasta" format="$ ###,##0.00"/>
				    </display:column>
				    <display:column title="Gasolina" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="row" property="gasolina" format="$ ###,##0.00" />
				    </display:column>
				    <display:column title="Periodo" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="row" property="periodo" />
				    </display:column>
				    
			</display:table>
				
			
			</td>
			</tr>
			<tr>
					<td align="center" width="20%">
   							<html:button property="consultar" value="Regresar" styleClass="boton"  onclick="jsRegresarPrincipal();"/>
					</td>
			</tr>
			
		</table>
	</td>
	</tr>


	<tr>
			<td align="center" class="SubTit" colspan="2">
				Edición de Baremo 
			</td>
	</tr>


	<tr>
		<td>
				<table align="center" border="0">
					
					<tr>
					<td>
					<table align="center" border="0">
					<tr>
							<td align="center" width="20%">
     							Desde
							</td>
					</tr>
					
					<tr>
							<td align="center" width="20%">
     						1.-<nested:text name="siafaForm" property="desde1" styleId="desde1" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     						2.-<nested:text name="siafaForm" property="desde2" styleId="desde2" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     						3.-<nested:text name="siafaForm" property="desde3" styleId="desde3" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     						4.-<nested:text name="siafaForm" property="desde4" styleId="desde4" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     						5.-<nested:text name="siafaForm" property="desde5" styleId="desde5" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     						6.-<nested:text name="siafaForm" property="desde6" styleId="desde6" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     						7.-<nested:text name="siafaForm" property="desde7" styleId="desde7" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     						8.-<nested:text name="siafaForm" property="desde8" styleId="desde8" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     						9.-<nested:text name="siafaForm" property="desde9" styleId="desde9" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					</table>
					</td>
					
					
					<td>
					<table align="center" border="0">
					<tr>
							<td align="center" width="20%">
     							Hasta
							</td>
					</tr>
					
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="hasta1" styleId="hasta1" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="hasta2" styleId="hasta2" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="hasta3" styleId="hasta3" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="hasta4" styleId="hasta4" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="hasta5" styleId="hasta5" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="hasta6" styleId="hasta6" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="hasta7" styleId="hasta7" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="hasta8" styleId="hasta8" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="hasta9" styleId="hasta9" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					</table>
					</td>
					
					
					<td>
					<table align="center" border="0">
					<tr>
							<td align="center" width="20%">
     							Porcentaje
							</td>
					</tr>
					
					
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="porcentaje1" styleId="porcentaje1" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="porcentaje2" styleId="porcentaje2" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="porcentaje3" styleId="porcentaje3" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="porcentaje4" styleId="porcentaje4" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="porcentaje5" styleId="porcentaje5" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="porcentaje6" styleId="porcentaje6" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="porcentaje7" styleId="porcentaje7" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="porcentaje8" styleId="porcentaje8" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="porcentaje9" styleId="porcentaje9" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					</table>
					</td>
					
					
					<td>
					<table align="center" border="0">
					<tr>
							<td align="center" width="20%">
     							SF Finanmadrid
							</td>
					</tr>
					
					
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoA1" styleId="sueldoFijoA1" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoA2" styleId="sueldoFijoA2" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoA3" styleId="sueldoFijoA3" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoA4" styleId="sueldoFijoA4" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoA5" styleId="sueldoFijoA5" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoA6" styleId="sueldoFijoA6" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoA7" styleId="sueldoFijoA7" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoA8" styleId="sueldoFijoA8" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoA9" styleId="sueldoFijoA9" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					</table>
					</td>
					
					
					<td>
					<table align="center" border="0">
					<tr>
							<td align="center" width="20%">
     							SF Outsourcing
							</td>
					</tr>
					
					
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoB1" styleId="sueldoFijoB1" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoB2" styleId="sueldoFijoB2" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoB3" styleId="sueldoFijoB3" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoB4" styleId="sueldoFijoB4" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoB5" styleId="sueldoFijoB5" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoB6" styleId="sueldoFijoB6" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoB7" styleId="sueldoFijoB7" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoB8" styleId="sueldoFijoB8" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="sueldoFijoB9" styleId="sueldoFijoB9" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					</table>
					</td>
					
					
					<td>
					<table align="center" border="0">
					<tr>
							<td align="center" width="20%">
     							Complemento
							</td>
					</tr>
					
					
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="complemento1" styleId="complemento1" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="complemento2" styleId="complemento2" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="complemento3" styleId="complemento3" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="complemento4" styleId="complemento4" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="complemento5" styleId="complemento5" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="complemento6" styleId="complemento6" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="complemento7" styleId="complemento7" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="complemento8" styleId="complemento8" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="complemento9" styleId="complemento9" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					</table>
					</td>
					
					<td>
					<table align="center" border="0">
					<tr>
							<td align="center" width="20%">
     							Gasolina
							</td>
					</tr>
					
					
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="gasolina1" styleId="gasolina1" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="gasolina2" styleId="gasolina2" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="gasolina3" styleId="gasolina3" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="gasolina4" styleId="gasolina4" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="gasolina5" styleId="gasolina5" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="gasolina6" styleId="gasolina6" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="gasolina7" styleId="gasolina7" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="gasolina8" styleId="gasolina8" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="center" width="20%">
     							<nested:text name="siafaForm" property="gasolina9" styleId="gasolina9" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					</table>
					</td>
					
					
								<td>
									<table align="left" border="2">
									<tr>
											<td class="datos" align="center" width="20%">
				     							Credenciales de Autorización
											</td>
									</tr>
									
									
									<tr>
											<td class="datos" align="center" width="20%">
				     							USUARIO  :<nested:text name="siafaForm" property="usuario" styleId="usuario" size="20" maxlength="20" styleClass="datosTxtEntrada"/>
											</td>
									</tr>
									<tr>
											<td class="datos" align="center" width="20%">
				     							PASSWORD:<nested:password name="siafaForm" property="password" styleId="password" size="20" maxlength="20" styleClass="datosTxtEntrada"/>
											</td>
									</tr>
									<tr>
										<td align="center" width="20%">
					   							<html:button property="consultar" value="Guardar" styleClass="boton"  onclick="jsGuardar();"/>
										</td>
										 
										 
										<td class="LabelRed" align="center" width="20%">
												<nested:write name="siafaForm" property="mensajeExitoPantalla" />
										</td>
										
									</tr>
									
									</table>
								</td>
					
					
					</tr>
					
				</table>
				
		</td>
  	</tr>





  </table>
 <html:hidden property="op" styleId="op"/> 
</html:form>

</body>
