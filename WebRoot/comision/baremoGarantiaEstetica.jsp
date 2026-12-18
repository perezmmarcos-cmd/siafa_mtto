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
		document.getElementById("asesores").value == "" ||
		document.getElementById("coordinadores").value == ""
		
	){
		alert("No se guardará la información, hasta que complete los campos");
	}else{
		
		document.getElementById("asesores").value;
		document.getElementById("coordinadores").value;
		
		document.getElementById("op").value="guardar";
		document.forms[0].submit();
	}
	  
  }
  
  
  
  
  
  </script>

<body> 
<html:form method="REQUEST" action="/comision/BaremoGarantiaEstetica">
  <table align="center" border="0" cellspacing="0" cellpadding="0">
  
  	<tr>
      <td align="center" class="TitPrinc">Incentivos de Comisiones por Garantia Estetica</td>
  	</tr>
  
  <tr>
		<td>
				<table align="center" >
					<tr>
					<td>
					
					<display:table name="listaBaremoGarantia" pagesize="10" id="row" class="EstiloFM" style="datosConFondo" 
            			   requestURI="/BaremoGarantiaEstetica.do?op=init" >
				    
					    <display:column title="Asesores" headerClass="hd11" style="text-align: center; Width:10%">
								<nested:write name="row" property="asesores" format="$ ###,##0.00"/>
					    </display:column>
					    <display:column title="Coordiandores" headerClass="hd11" style="text-align: center; Width:10%">
							   	<nested:write name="row" property="coordinadores" format="$ ###,##0.00"/>
					    </display:column>
					    <display:column title="Periodo" headerClass="hd11" style="text-align: center; Width:10%">
							   	<nested:write name="row" property="periodo" />
					    </display:column>
					</display:table>
					
					</td>
					</tr>
					
					
			<tr>
					<td align="center">
   							<html:button property="consultar" value="regresar" styleClass="boton"  onclick="jsRegresarPrincipal();"/>
					</td>
			</tr>
  		  	<tr>
						<td align="center" class="SubTit" >
							Edición de Baremo 
						</td>
			</tr>
			
			<tr>
					<td>
					<table align="center" border="0">
					<tr>
							<td align="center" >
     							Asesores
							</td>
					</tr>
					
					<tr>
							<td align="center" >
     						1.-<nested:text name="siafaForm" property="asesores" styleId="asesores" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
					</table>
					</td>
					
					
					
					<td>
					<table align="center" border="0">
					<tr>
							<td align="center" >
     							Coordinadores
							</td>
					</tr>
					
					<tr>
							<td align="center" >
     						2.-<nested:text name="siafaForm" property="coordinadores" styleId="coordinadores" styleClass="input-upper" size="10" maxlength="10" onkeypress="return KeyPressNum2(12,2,this)"/>
							</td>
					</tr>
		
					</table>
					</td>
					
					<td>
					<table align="left" border="2">
					<tr>
							<td class="datos" align="center" >
     							Credenciales de Autorización
							</td>
					</tr>
					
					
					<tr>
							<td class="datos" align="center" >
     							USUARIO  :<nested:text name="siafaForm" property="usuario" styleId="usuario" size="20" maxlength="20" styleClass="datosTxtEntrada"/>
							</td>
					</tr>
					<tr>
							<td class="datos" align="center" >
     							PASSWORD:<nested:password name="siafaForm" property="password" styleId="password" size="20" maxlength="20" styleClass="datosTxtEntrada"/>
							</td>
					</tr>
					<tr>
						<td align="center" >
	   							<html:button property="consultar" value="Guardar" styleClass="boton"  onclick="jsGuardar();"/>
						</td>
						 
						<td class="LabelRed" align="center" >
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
