<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>


<script>
	
	function jsLimpiar(){
		document.getElementById("periodoAnio").value = "0";
		document.getElementById("periodoMes").value = "0";
	}


	function jsConsultar(){
		
		var datoSelect = document.getElementById("periodoAnio").value;
		if(datoSelect == 0){
			alert("Seleccione año..");
			return false;
	 	}
		var datoSelect0 = document.getElementById("periodoMes").value;
		if(datoSelect0 == 0){
			alert("Seleccione mes o periodo..");
			return false;
	 	}
		
		
		document.getElementById("op").value= "consultar";
		document.getElementById("subOp").value= "OperacionComercial";
		document.getElementById("periodoAnio").value;
		document.getElementById("PeriodoMes").value;
		mostrarMascara();
		document.forms[0].submit();
	}

	function jsExportar(){
		
		var datoSelect = document.getElementById("periodoAnio").value;
		if(datoSelect == 0){
			alert("Seleccione año..");
			return false;
	 	}
		var datoSelect0 = document.getElementById("periodoMes").value;
		if(datoSelect0 == 0){
			alert("Seleccione mes o periodo..");
			return false;
	 	}
		
		document.getElementById("op").value= "generarArchivo";
		document.getElementById("periodoAnio").value;
		document.getElementById("PeriodoMes").value;
		document.forms[0].submit();
	}
	
	
	window.onload = function(){ 	
		iniciaMascara();
 	}
	
	
	
</script>



<html:form method="post" action="/OperacionComercialesAction.do">

<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr> 
  		<td height="30px"></td> 
	</tr>
	<tr>
		<td align="center">
					<table width="600px" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<td class="datos" align="right" >
								Año:
							</td>
							<td align="left" >
								<html:select  name="siafaForm"  property="periodoAnio" styleId="periodoAnio">
									<html:option value="" key="seleccionar" />
									<html:option value="1" >2015</html:option>
		   							<html:option value="2">2016</html:option>
		   							<html:option value="3">2017</html:option>
		   							<html:option value="4">2018</html:option>
		   							<html:option value="5">2019</html:option>
		   							
		   							<html:option value="6">2020</html:option>
		   							<html:option value="7">2021</html:option>
		   							<html:option value="8">2022</html:option>
		   							<html:option value="9">2023</html:option>
		   							
		   							<html:option value="10">2024</html:option>
		   							<html:option value="11">2025</html:option>
		   							<html:option value="12">2026</html:option>
		   							<html:option value="13">2027</html:option>
		   							
		   							<html:option value="14">2028</html:option>
		   							<html:option value="15">2029</html:option>
		   							<html:option value="16">2030</html:option>
		   					</html:select>
						</td>
						<td class="datos" align="right" >
								Periodo:
						</td>
						<td align="left" >
							<html:select name="siafaForm" property="periodoMes" styleId="periodoMes" >
									<html:option value="" key="seleccionar" />
		   							<html:option value="1">ENERO</html:option>
		   							<html:option value="2">FEBRERO</html:option>
		   							<html:option value="3">MARZO</html:option>
		   							<html:option value="4">1_TRIMESTRE</html:option>
		   							
		   							<html:option value="5">ABRIL</html:option>
		   							<html:option value="6">MAYO</html:option>
		   							<html:option value="7">JUNIO</html:option>
		   							<html:option value="8">2_TRIMESTRE</html:option>
		   							
		   							<html:option value="9">JULIO</html:option>
		   							<html:option value="10">AGOSTO</html:option>
		   							<html:option value="11">SEPTIEMBRE</html:option>
		   							<html:option value="12">3_TRIMESTRE</html:option>
		   							
		   							<html:option value="13">OCTUBRE</html:option>
		   							<html:option value="14">NOVIEMBRE</html:option>
		   							<html:option value="15">DICIEMBRE</html:option>
		   							<html:option value="16">4_TRIMESTRE</html:option>
		   					</html:select>
						</td>			
						</tr>
					</table>
				</td>	
				</tr>
				<tr> 
			  		<td height="20px"></td> 
				</tr>
				<tr>
					<td align="center" colspan="4">
					 	<table width="200px">
					 		<tr>
								<td align="left">
									<html:button property="" value="Consultar" title="Consultar"
										styleClass="boton" onclick="jsConsultar();">
									</html:button>
								</td>
								
								<td align="left">
									<botonTag:boton action="Exportar" id="btnExportar" call="jsExportar();" proceso="3" name="siafaForm" />
								</td>
								<!--
								<td align="left">
									<html:button property="" value="Limpiar" title="Limpiar"
										styleClass="boton" onclick="jsLimpiar();">
									</html:button>
								</td>
								-->
							</tr>
						</table>
					</td>
				</tr>
	<tr> 
  		<td height="30px"></td> 
	</tr>
	<tr>

		<td align="center">
			<display:table name="operaconesComercialesList" pagesize="15" id="row" class="EstiloFM" style="datosConFondo" requestURI="OperacionComercialesAction.do" >
			    <display:column title="Oficina" headerClass="hd11" style="text-align: center; Width:120px;">
					   	<nested:write name="row" property="oficina" />
			    </display:column>
			    <display:column title="Usuario" headerClass="hd11" style="text-align: center; Width:120px;">
						<nested:write name="row" property="usuario" format="dd/MM/yyyy" />
			    </display:column>
			    <display:column title="Nombre Asesor" headerClass="hd11" style="text-align: center; Width:350px;">
					   	<nested:write name="row" property="nombreAsesor" />
			    </display:column>
			    <display:column title="Monto Financiado" headerClass="hd11" style="text-align: center; Width:120px;">
					   	<nested:write name="row" property="montoFinanciado" format="$###,##0.00"  />
			    </display:column>
			    <display:column title="Operaciones" headerClass="hd11" style="text-align: center; Width:80px;">
						   	<nested:write name="row" property="conteoOperaciones" />
				</display:column>
			    <display:column title="Localizador" headerClass="hd11" style="text-align: center; Width:80px;">
						   	<nested:write name="row" property="conteoLocalizador" />
			    </display:column>
			    <display:column title="Garantia Estetica" headerClass="hd11" style="text-align: center; Width:80px;">
					  		<nested:write name="row" property="conteoGarantiaEstetica" />
			    </display:column>
			    <display:column title="Beneficia" headerClass="hd11" style="text-align: center; Width:80px;">
					  		<nested:write name="row" property="conteoBeneficia" />
			    </display:column>
			</display:table>
		</td>
	</tr>
</table>
<html:hidden name="siafaForm" property="op" styleId="op"/>
<html:hidden name="siafaForm" property="subOp" styleId="subOp"/>
</html:form>
