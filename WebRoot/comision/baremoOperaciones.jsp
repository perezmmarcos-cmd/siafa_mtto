<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
  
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
		document.getElementById("desde10").value == "" ||
		
		document.getElementById("hasta1").value == "" ||
		document.getElementById("hasta2").value == "" ||
		document.getElementById("hasta3").value == "" ||
		document.getElementById("hasta4").value == "" ||
		document.getElementById("hasta5").value == "" ||
		document.getElementById("hasta6").value == "" ||
		document.getElementById("hasta7").value == "" ||
		document.getElementById("hasta8").value == "" ||
		document.getElementById("hasta9").value == "" ||
		document.getElementById("hasta10").value == "" ||
		
		document.getElementById("porcentaje1").value == "" ||
		document.getElementById("porcentaje2").value == "" ||
		document.getElementById("porcentaje3").value == "" ||
		document.getElementById("porcentaje4").value == "" ||
		document.getElementById("porcentaje5").value == "" ||
		document.getElementById("porcentaje6").value == "" ||
		document.getElementById("porcentaje7").value == "" ||
		document.getElementById("porcentaje8").value == "" ||
		document.getElementById("porcentaje9").value == "" ||
		document.getElementById("porcentaje10").value == ""
		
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
		document.getElementById("desde10").value;
		
		document.getElementById("hasta1").value;
		document.getElementById("hasta2").value;
		document.getElementById("hasta3").value;
		document.getElementById("hasta4").value;
		document.getElementById("hasta5").value;
		document.getElementById("hasta6").value;
		document.getElementById("hasta7").value;
		document.getElementById("hasta8").value;
		document.getElementById("hasta9").value;
		document.getElementById("hasta10").value;
		
		document.getElementById("porcentaje1").value;
		document.getElementById("porcentaje2").value;
		document.getElementById("porcentaje3").value;
		document.getElementById("porcentaje4").value;
		document.getElementById("porcentaje5").value;
		document.getElementById("porcentaje6").value;
		document.getElementById("porcentaje7").value;
		document.getElementById("porcentaje8").value;
		document.getElementById("porcentaje9").value;
		document.getElementById("porcentaje10").value;
		
		document.getElementById("op").value="guardar";
		document.forms[0].submit();
	}
	  
  }
  
  
  
  function jsRefrescar(){
	  	document.getElementById("op").value="obtenerDatosInicilizacionPantalla";
		document.forms[0].submit();
  }
  
  
  

</script>


<body>
<html:form method="REQUEST" action="/comision/BaremoOperaciones">
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
  	<tr>
      <td align="center" class="TitPrinc">Incentivos de Comisiones por Operaciones</td>
  	</tr>
  	
  	
  <tr  align="center" >
   	 		<td>
			<display:table name="listaBaremoOperaciones" pagesize="10" id="row" class="EstiloFM" style="datosConFondo" 
            			   requestURI="/comision/BaremoOperaciones.do?op=init" >
				    <display:column title="Desde" headerClass="hd11" style="text-align: center; Width:10%">
							<nested:write name="row" property="desde" format="$ ###,##0.00"/>
				    </display:column>
				    <display:column title="Hasta" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="row" property="hasta" format="$ ###,##0.00"/>
				    </display:column>
				    <display:column title="Porcentaje" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="row" property="porcentaje" />%
				    </display:column>
				    <display:column title="Periodo" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="row" property="periodo" />
				    </display:column>
				    			 
				    			 
				    			    
			</display:table>
			</td>
  </tr>
  
  
  			<tr>
					<td align="center" width="20%">
   							<html:button property="consultar" value="regresar" styleClass="boton"  onclick="jsRegresarPrincipal();"/>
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
							<td align="left" width="20%">
     							Desde
							</td>
					</tr>
					
					<tr>
							<td align="left" width="20%">
     							1.-<nested:text name="siafaForm" property="desde1" styleId="desde1" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							2.-<nested:text name="siafaForm" property="desde2" styleId="desde2" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							3.-<nested:text name="siafaForm" property="desde3" styleId="desde3" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							4.-<nested:text name="siafaForm" property="desde4" styleId="desde4" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							5.-<nested:text name="siafaForm" property="desde5" styleId="desde5" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							6.-<nested:text name="siafaForm" property="desde6" styleId="desde6" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							7.-<nested:text name="siafaForm" property="desde7" styleId="desde7" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							8.-<nested:text name="siafaForm" property="desde8" styleId="desde8" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							9.-<nested:text name="siafaForm" property="desde9" styleId="desde9" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     						10.-<nested:text name="siafaForm" property="desde10" styleId="desde10" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					
					</table>
					</td>
					
					
					<td>
					<table align="center" border="0">
					<tr>
							<td align="left" width="20%">
     							Hasta
							</td>
					</tr>
					
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="hasta1" styleId="hasta1" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="hasta2" styleId="hasta2" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="hasta3" styleId="hasta3" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="hasta4" styleId="hasta4" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="hasta5" styleId="hasta5" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="hasta6" styleId="hasta6" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="hasta7" styleId="hasta7" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="hasta8" styleId="hasta8" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="hasta9" styleId="hasta9" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="hasta10" styleId="hasta10" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					
					</table>
					</td>
					
					
					<td>
					<table align="center" border="0">
					<tr>
							<td align="left" width="20%">
     							Porcentaje
							</td>
					</tr>
					
					
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentaje1" styleId="porcentaje1" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentaje2" styleId="porcentaje2" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentaje3" styleId="porcentaje3" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentaje4" styleId="porcentaje4" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentaje5" styleId="porcentaje5" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentaje6" styleId="porcentaje6" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentaje7" styleId="porcentaje7" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentaje8" styleId="porcentaje8" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentaje9" styleId="porcentaje9" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentaje10" styleId="porcentaje10" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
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