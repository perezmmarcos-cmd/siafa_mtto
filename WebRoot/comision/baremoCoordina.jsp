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
  
  function jsRefrescar(){
	  	document.getElementById("op").value="obtenerDatosInicilizacionPantalla";
		document.forms[0].submit();
  }
  
  function jsGuardar(){
	if(
		document.getElementById("porcentajePenetracion1").value == "" ||
		document.getElementById("porcentajePenetracion2").value == "" ||
		document.getElementById("porcentajePenetracion3").value == "" ||
		document.getElementById("porcentajePenetracion4").value == "" ||
		document.getElementById("porcentajePenetracion5").value == "" ||
		
		document.getElementById("porcentajePenetracionB1").value == "" ||
		document.getElementById("porcentajePenetracionB2").value == "" ||
		document.getElementById("porcentajePenetracionB3").value == "" ||
		document.getElementById("porcentajePenetracionB4").value == "" ||
		document.getElementById("porcentajePenetracionB5").value == "" ||

		document.getElementById("incentivoTrimestral1").value == "" ||
		document.getElementById("incentivoTrimestral2").value == "" ||
		document.getElementById("incentivoTrimestral3").value == "" ||
		document.getElementById("incentivoTrimestral4").value == "" ||
		document.getElementById("incentivoTrimestral5").value == "" ||
		
		
		document.getElementById("gasolinaMes1").value == "" ||
		document.getElementById("gasolinaMes2").value == "" ||
		document.getElementById("gasolinaMes3").value == "" ||
		document.getElementById("gasolinaMes4").value == "" ||
		document.getElementById("gasolinaMes5").value == ""
		
	){
		alert("No se guardará la información, hasta que complete los campos");
	}else{
		
		document.getElementById("porcentajePenetracion1").value;
		document.getElementById("porcentajePenetracion2").value;
		document.getElementById("porcentajePenetracion3").value;
		document.getElementById("porcentajePenetracion4").value;
		document.getElementById("porcentajePenetracion5").value;
		
		document.getElementById("porcentajePenetracionB1").value;
		document.getElementById("porcentajePenetracionB2").value;
		document.getElementById("porcentajePenetracionB3").value;
		document.getElementById("porcentajePenetracionB4").value;
		document.getElementById("porcentajePenetracionB5").value;
		
		document.getElementById("incentivoTrimestral1").value;
		document.getElementById("incentivoTrimestral2").value;
		document.getElementById("incentivoTrimestral3").value;
		document.getElementById("incentivoTrimestral4").value;
		document.getElementById("incentivoTrimestral5").value;
		
		document.getElementById("gasolinaMes1").value;
		document.getElementById("gasolinaMes2").value;
		document.getElementById("gasolinaMes3").value;
		document.getElementById("gasolinaMes4").value;
		document.getElementById("gasolinaMes5").value;
		
		document.getElementById("op").value="guardar";
		document.forms[0].submit();
	}
	  
  }
  
  
  
  
  
  
  
  
  </script>


<body>
<html:form method="REQUEST" action="/comision/BaremoCoordina.do">
  <table>
  	<tr>
      <td class="TitPrinc">Incentivos de Comisiones Coordinadores</td>
  	</tr>

  <tr>
   	 		<td>
			<display:table name="listaBaremoCoordina" pagesize="10" id="row" class="EstiloFM"
            			   requestURI="/comision/BaremoCoordina.do?op=init" >
				    <display:column title="Porcentaje Penetracion" headerClass="hd11" style="text-align: center; Width:10%">
							<nested:write name="row" property="porcentajePenetracion"/>
				    </display:column>
				    <display:column title="Porcentaje Penetracion 2" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="row" property="porcentajePenetracion2"/>
				    </display:column>
				    <display:column title="Incentivo Trimestral" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="row" property="incentivoTrimestral" format="$ ###,##0.00"/>
				    </display:column>
				    <display:column title="Gasolina Mes" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="row" property="gasolinaMes" format="$ ###,##0.00"/>
				    </display:column>
				    <display:column title="Periodo" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="row" property="periodo" />
				    </display:column>
				    			    
			</display:table>
			</td>
  </tr>	
  
  

    <tr>
			<td>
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
     							Porcentaje Penetracion A
							</td>
					</tr>
					
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentajePenetracion1" styleId="porcentajePenetracion1" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentajePenetracion2" styleId="porcentajePenetracion2" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentajePenetracion3" styleId="porcentajePenetracion3" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentajePenetracion4" styleId="porcentajePenetracion4" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentajePenetracion5" styleId="porcentajePenetracion5" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					
					</table>
					</td>
					
					
					<td>
					<table align="center" border="0">
					<tr>
							<td align="left" width="20%">
     							Porcentaje Penetracion B
							</td>
					</tr>
					
					
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentajePenetracionB1" styleId="porcentajePenetracionB1" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentajePenetracionB2" styleId="porcentajePenetracionB2" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentajePenetracionB3" styleId="porcentajePenetracionB3" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentajePenetracionB4" styleId="porcentajePenetracionB4" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="porcentajePenetracionB5" styleId="porcentajePenetracionB5" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					
					
					</table>
					</td>
					
					
					
					<td>
					<table align="center" border="0">
					<tr>
							<td align="left" width="20%">
     							Incentivo Trimestral
							</td>
					</tr>
					
					
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="incentivoTrimestral1" styleId="incentivoTrimestral1" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="incentivoTrimestral2" styleId="incentivoTrimestral2" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="incentivoTrimestral3" styleId="incentivoTrimestral3" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="incentivoTrimestral4" styleId="incentivoTrimestral4" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="incentivoTrimestral5" styleId="incentivoTrimestral5" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					
					
					</table>
					</td>
					
					
					<td>
					<table align="center" border="0">
					<tr>
							<td align="left" width="20%">
     							Gasolina Mes
							</td>
					</tr>
					
					
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="gasolinaMes1" styleId="gasolinaMes1" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="gasolinaMes2" styleId="gasolinaMes2" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="gasolinaMes3" styleId="gasolinaMes3" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="gasolinaMes4" styleId="gasolinaMes4" styleClass="input-upper"  size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="gasolinaMes5" styleId="gasolinaMes5" styleClass="input-upper"  size="10" maxlength="10"onkeypress="return KeyPressNum2(12,2,this)"/>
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
