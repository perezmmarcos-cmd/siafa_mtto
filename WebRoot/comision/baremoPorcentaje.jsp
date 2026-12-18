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
  
  function jsGuardarBaremo(){
	if(
		document.getElementById("oficina1").value == "" ||
		document.getElementById("oficina2").value == "" ||
		document.getElementById("oficina3").value == "" ||
		document.getElementById("oficina4").value == "" ||
		document.getElementById("oficina5").value == "" ||
		document.getElementById("oficina6").value == "" ||
		
		document.getElementById("porcentaje1").value == "" ||
		document.getElementById("porcentaje2").value == "" ||
		document.getElementById("porcentaje3").value == "" ||
		document.getElementById("porcentaje4").value == "" ||
		document.getElementById("porcentaje5").value == "" ||
		document.getElementById("porcentaje6").value == ""

	){
		alert("No se guardará la información, hasta que complete los campos");
	}else{
		
		document.getElementById("oficina1").value;
		document.getElementById("oficina2").value;
		document.getElementById("oficina3").value;
		document.getElementById("oficina4").value;
		document.getElementById("oficina5").value;
		document.getElementById("oficina6").value;
		document.getElementById("oficina7").value;
		
		document.getElementById("porcentaje1").value;
		document.getElementById("porcentaje2").value;
		document.getElementById("porcentaje3").value;
		document.getElementById("porcentaje4").value;
		document.getElementById("porcentaje5").value;
		document.getElementById("porcentaje6").value;
		document.getElementById("porcentaje7").value;

		document.getElementById("op").value="guardar";
		document.forms[0].submit();
	}
	  
  }
  
  
  function jsSetear(oficina){
	  if(oficina == "DF CENTRO"){
		   document.getElementById("oficina1").value ="DF CENTRO";
	  }else if(oficina == "DF NORTE"){
		   document.getElementById("oficina2").value ="DF NORTE";
	  }else if(oficina == "DF SUR"){
		   document.getElementById("oficina3").value  ="DF SUR";
	  }else if(oficina == "GUADALAJARA"){
		   document.getElementById("oficina4").value ="GUADALAJARA";
	  }else if(oficina == "PUEBLA"){
		   document.getElementById("oficina5").value ="PUEBLA";
	  }else if(oficina == "CANCUN"){
		   document.getElementById("oficina6").value ="CANCUN";
	  }
  }
  
  
  
  
  
  </script>


<body>
<html:form method="REQUEST" action="/comision/BaremoPorcentaje.do">
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
  	<tr>
      <td align="center" class="TitPrinc">Incentivos de Comisiones por Porcentaje</td>
  	</tr>

  <tr  align="center">
   	 		<td>
			<display:table name="listaBaremoPorcentaje" pagesize="10" id="row" class="EstiloFM" style="datosConFondo" 
            			   requestURI="/comision/BaremoPorcentaje.do?op=init" id="identificador">
				    
				    
					    <display:column title="Oficina" headerClass="hd11" style="text-align: center; Width:10%">
						<a href="javaScript:jsSetear('${identificador.oficina}')" >
							<nested:write name="identificador" property="oficina"/>
						</a>
					    </display:column>
				    
				    
				    <display:column title="Porcentaje" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="identificador" property="porcentaje" format="###,##0.0000"/>
				    </display:column>
				    
				    
				    <display:column title="Periodo" headerClass="hd11" style="text-align: center; Width:10%">
						   	<nested:write name="identificador" property="periodo" />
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
     							Oficina
							</td>
					</tr>
					
					
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="oficina1" styleId="oficina1" styleClass="input-upper" size="20" maxlength="20" onkeypress="return keyPressStr2(0)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="oficina2" styleId="oficina2" styleClass="input-upper" size="20" maxlength="20" onkeypress="return keyPressStr2(0)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="oficina3" styleId="oficina3" styleClass="input-upper" size="20" maxlength="20" onkeypress="return keyPressStr2(0)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="oficina4" styleId="oficina4" styleClass="input-upper" size="20" maxlength="20" onkeypress="return keyPressStr2(0)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="oficina5" styleId="oficina5" styleClass="input-upper" size="20" maxlength="20" onkeypress="return keyPressStr2(0)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="oficina6" styleId="oficina6" styleClass="input-upper" size="20" maxlength="20" onkeypress="return keyPressStr2(0)"/>
							</td>
					</tr>
					<tr>
							<td align="left" width="20%">
     							<nested:text name="siafaForm" property="oficina7" styleId="oficina7" styleClass="input-upper" size="20" maxlength="20" onkeypress="return keyPressStr2(0)" />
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
	   							<html:button property="consultar" value="Guardar" styleClass="boton"  onclick="jsGuardarBaremo();"/>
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
