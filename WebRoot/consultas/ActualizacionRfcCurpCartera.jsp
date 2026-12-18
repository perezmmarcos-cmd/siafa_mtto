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


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 

<script type='text/javascript' src='<%=request.getContextPath()%>/scripts/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
  
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsModificarTipoCartera(){
	  if(!document.getElementsByName("isConsumoComercial")[0].checked == false && !document.getElementsByName("isConsumoComercial")[1].checked == false){
		  alert("Elije un Tipo de Cartera");
	  }else{
		     document.getElementById("op").value = "tipoCartera";	
		     document.getElementById("isConsumoComercial").value;
		  	 document.forms[0].submit();
	  }
}

function jsModificarCurp(){
var idProsOper = document.getElementById("idProsOper").value; 

cobranza.getFisico(idProsOper,function(result){
			if(result==4){
				if(document.getElementById("curp").value == "" ){
					alert("Ingrese curp");	
				}else{
					
					document.getElementById("op").value="ModificaCurp";
					document.getElementById("curp").value;
					document.getElementById("idProsOper").value;
					document.forms[0].submit();
				}
		}else{
				document.getElementById("curp").value = "";
				alert("El curp solo se actualizar para personas fisicas");
		}
	});
}
	
	
function jsModificarRfc(){
		if(document.getElementById("rfc").value == "" ){
			alert("Ingrese rfc");	
		}else{
			document.getElementById("op").value="ModificaRfc";
			document.getElementById("rfc").value;
			document.getElementById("idProsOper").value;
			document.forms[0].submit();
		}
}

function jsModificarRfcAval(idPersona,idProsOper){
	if(document.getElementById("rfcAval").value == "" ){
			alert("Ingrese rfc del Obligado Solidario");
			
		}else{
			document.getElementById("op").value="ModificaRfcAval";
			document.getElementById("rfcAval").value;
			document.getElementById("idProsOper").value = idProsOper;
			document.getElementById("idPersona").value = idPersona;
			
			document.forms[0].submit();
		}
}


function jsModificarRfcBen(idPersona,idProsOper){
	if(document.getElementById("rfcBeneficiario").value == "" ){
			alert("Ingrese rfc del Beneficiario");	
		}else{
			document.getElementById("op").value="ModificaRfcBeneficiario";
			document.getElementById("rfcBeneficiario").value;
			document.getElementById("idProsOper").value =idProsOper;
			document.getElementById("idPersona").value =idPersona;
			
			document.forms[0].submit();
		}
}



function jsModificarRfcRepresentante(idPersona,idProsOper){
	if(document.getElementById("rfcRepresentanteLegal").value == "" ){
			alert("Ingrese rfc del Representante legal");	
		}else{
			document.getElementById("op").value="ModificaRfcReprLegal";
			document.getElementById("rfcRepresentanteLegal").value;
			document.getElementById("idProsOper").value =idProsOper;
			document.getElementById("idPersona").value =idPersona;
			
			document.forms[0].submit();
		}
}


function jsModificarCurpAval(idPersona,idProsOper){
	if(document.getElementById("curpAval").value == "" ){
			alert("Ingrese rfc del Obligado Solidario");
			
		}else{
			document.getElementById("op").value="ModificaCurpAvales";
			document.getElementById("curpAval").value;
			document.getElementById("idProsOper").value = idProsOper;
			document.getElementById("idPersona").value = idPersona;
			
			document.forms[0].submit();
		}
}
	


</script>

</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/consultas/ActualizacionRfcCurpCartera">
		  <table width="100%" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td>
		        <table>
				<logic:messagesPresent>
					<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
				</logic:messagesPresent>
				<html:messages id="msg" message="true">
					<tr class="datos"><td><bean:write name="msg"/></td></tr>
				</html:messages>
		        </table>
		      </td>
		    </tr>
		   </table>
   
    <table width="100%" border="0">
		    <tr>
		    <td>
		    	
			    <table width="100%">   
			 	<tr>
			 	<td class="SubTit" colspan="10">
			 	Actualizacion de RFC y CURP PERSONA TITULAR
			 	</td>
			 	</tr>
				</table>
				
		 	</td>
		 	</tr>

			<tr>
			<td>
			   
			   <table width="100%">       
			   <tr>
			   <td width="10%" class="datos">CURP</td>
			   <td>
					   <html:text property="curp" size="25" styleClass="datosTxtEntrada" title="curp" maxlength="18" styleId="curp" onkeypress="keyPressStr2(1);"/>
			   </td>  
			   <td>
			   
			   	   <table>
				   <tr>
				   <td>
				    <a href="#" type="button" class="boton" id="btnPrint" onclick="jsModificarCurp()" >Modificar</a>
					</td>  
		 			</tr>
					</table>
				 
					 
			   </td>  
			   <td class="datos">
					<bean:write name="frmActualizacionRfcCurpCartera" property="mensajeRfc"/>
			   </td>  
			   </tr>
			   <tr>
			   </tr>
			   <tr>
			   <td width="10%" class="datos">RFC</td>
			   <td>
					<html:text property="rfc" size="25" styleClass="datosTxtEntrada" title="rfc" maxlength="13" styleId="rfc" onkeypress="keyPressStr2(1);"/>
			   </td>
			   
			   <td>
			  
				   <table>
				   <tr>
				   <td>
				   		<a href="#" type="button" class="boton" id="btnPrint" onclick="jsModificarRfc()" >Modificar</a>
					</td>			 
				   <td class="datos">
						<bean:write name="frmActualizacionRfcCurpCartera" property="mensajeCurp"/>
				   </td>  
		 			</tr>
					</table>
			   	
				</table>
				
			</td>
			</tr>
			
			
			
			
			
			<tr>
		    <td>
		      <table width="100%">   
			 	<tr>
			 	<td class="SubTit" colspan="10">
			 	Actualizacion de CURP Avales
			 	</td>
			 	</tr>
				</table>
				
		 	</td>
		 	</tr>
			
			<tr>
			<td>
				
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			
			<tr>
			<td width="10%" class="datos">
				Ingresar Curp para actualizar Obligado Solidario: 
				<html:text property="curpAval" size="25" styleClass="datosTxtEntrada" title="curpAval" maxlength="18" styleId="curpAval" onkeypress="keyPressStr2(1);"/>

			</td>

			</tr>
			
			<tr>
			<td>
            <display:table name="avalesCurpList" pagesize="10" id="row" class="EstiloFM" 
            			   requestURI="consultas/ActualizacionRfcCurpCartera.do" >

							    <display:column title="Obligado Solidario" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="nombreCompleto" />
							    </display:column>

							    <display:column title="CURP Actual" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="rfc" />
							    </display:column>
							    
							    <display:column title="Guardar Cambio" headerClass="hd11" style="text-align: center; Width:10%">
									   	<html:hidden property="idPersona" styleId="idPersona" />
									   	<html:hidden property="idProsOper" styleId="idProsOper" />
							    		<a href="javaScript:jsModificarCurpAval(${row.idPersona},${row.idProsOper})" >CONFIRMAR CAMBIO</a>
							    </display:column>
							    
			</display:table>
            </td>
            </tr>
            </table>
            
			</td>
			</tr>
			
			
			
			
			
			
			<tr>
		    <td>
		      <table width="100%">   
			 	<tr>
			 	<td class="SubTit" colspan="10">
			 	Actualizacion de RFC OBLIGADO SOLIDARIO
			 	</td>
			 	</tr>
				</table>
				
		 	</td>
		 	</tr>
			
			<tr>
			<td>
				
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			
			<tr>
			<td width="10%" class="datos">
				Ingresar Rfc para actualizar Obligado Solidario: 
				<html:text property="rfcAval" size="25" styleClass="datosTxtEntrada" title="rfcAval" maxlength="14" styleId="rfcAval" onkeypress="keyPressStr2(1);"/>

			</td>

			</tr>
			
			<tr>
			<td>
            <display:table name="obligadoSolidarioList" pagesize="10" id="row" class="EstiloFM"  
            			   requestURI="consultas/ActualizacionRfcCurpCartera.do" >

							    <display:column title="Obligado Solidario" headerClass="hd11" style="text-align: center; Width:10%">
									   	<nested:write name="row" property="nombreCompleto" />
							    </display:column>

							    <display:column title="RFC Actual" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="rfc" />
							    </display:column>
							    
							    <display:column title="Guardar Cambio" headerClass="hd11" style="text-align: center; Width:10%">
									   	<html:hidden property="idPersona" styleId="idPersona" />
									   	<html:hidden property="idProsOper" styleId="idProsOper" />
							    		<a href="javaScript:jsModificarRfcAval(${row.idPersona},${row.idProsOper})" >CONFIRMAR CAMBIO</a>
							    </display:column>
							    
			</display:table>
            </td>
            </tr>
            </table>
            
			</td>
			</tr>
			
			
			<tr>
		    <td>
		      <table width="100%">   
			 	<tr>
			 	<td class="SubTit" colspan="10">
			 	Actualizacion de RFC BENEFICIARIO SEGURO DE VIDA
			 	</td>
			 	</tr>
				</table>
				
		 	</td>
		 	</tr>
			
			
			
			
			<tr>
			<td>
				
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
			<td width="10%" class="datos">
				Ingresar Rfc para actualizar Beneficiario: 
				<html:text property="rfcBeneficiario" size="25" styleClass="datosTxtEntrada" title="rfcBeneficiario" maxlength="14" styleId="rfcBeneficiario" onkeypress="keyPressStr2(1);"/>

			</td>

			</tr>

			<tr>
			<td>
            
            <display:table name="beneficiarioList" pagesize="10" id="row" class="EstiloFM" 
            			   requestURI="consultas/ActualizacionRfcCurpCartera.do" >

							    <display:column title="Beneficiario" headerClass="hd11" style="text-align: center; Width:10%">
							   			<nested:write name="row" property="nombreCompleto" />
							    </display:column>
		
							    <display:column title="RFC Actual" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="rfc" />
							    </display:column>
				 				
							    <display:column title="Guardar Cambio" headerClass="hd11" style="text-align: center; Width:10%">
									   	<html:hidden property="idPersona" styleId="idPersona" />
									   	<html:hidden property="idProsOper" styleId="idProsOper" />
							    		<a href="javaScript:jsModificarRfcBen(${row.idPersona},${row.idProsOper})" >CONFIRMAR CAMBIO</a>
							    </display:column>
			</display:table>
			
            </td>
            </tr>
            </table>
            
			</td>
			</tr>
			
			
			
			<tr>
		    <td>
		      <table width="100%">   
			 	<tr>
			 	<td class="SubTit" colspan="10">
			 	Actualizacion de RFC REPRESENTANTE LEGAL
			 	</td>
			 	</tr>
				</table>
				
		 	</td>
		 	</tr>
			
			
			
			<tr>
			<td>
				
			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
			<td width="10%" class="datos">
				Ingresar Rfc para actualizar Representante Legal: 
				<html:text property="rfcRepresentanteLegal" size="25" styleClass="datosTxtEntrada" title="rfcRepresentanteLegal" maxlength="14" styleId="rfcRepresentanteLegal" onkeypress="keyPressStr2(1);"/>
			</td>
			</tr>

			<tr>
			<td>
            
            <display:table name="representanteLegalList" pagesize="10" id="row" class="EstiloFM" 
            			   requestURI="consultas/ActualizacionRfcCurpCartera.do" >

							    <display:column title="Beneficiario" headerClass="hd11" style="text-align: center; Width:10%">
							   			<nested:write name="row" property="nombreCompleto" />
							    </display:column>
		
							    <display:column title="RFC Actual" headerClass="hd11" style="text-align: center; Width:10%">
										<nested:write name="row" property="rfc" />
							    </display:column>
				 				
							    <display:column title="Guardar Cambio" headerClass="hd11" style="text-align: center; Width:10%">
									   	<html:hidden property="idPersona" styleId="idPersona" />
									   	<html:hidden property="idProsOper" styleId="idProsOper" />
							    		<a href="javaScript:jsModificarRfcRepresentante(${row.idPersona},${row.idProsOper})" >CONFIRMAR CAMBIO</a>
							    </display:column>
			</display:table>
			
            </td>
            </tr>
            </table>
            
			</td>
			</tr>
			
			
			
			
			
			
			<tr>
			<td>
									
									<table width="100%" border="0">
											<tr>
											<td class="SubTit" colspan="10">
											Actualización de Tipo Cartera
											</td>
											</tr>
											   
											<tr>
											<td>
													<table width="100%" border="0">
														<tr>
															<td width="10%" class="datos">
																CONSUMO
															</td>
															<td>
																<html:radio property="isConsumoComercial"
																	styleId="isConsumoComercial"
																	title="IsConsumoComercial"
																	style="vertical-align:bottom" value="1"
																/>
															</td>
														</tr>
											
														<tr>
															<td width="10%" class="datos">
																COMERCIAL
															</td>
															<td>
																<html:radio property="isConsumoComercial"
																	styleId="isConsumoComercial"
																	title="IsConsumoComercial"
																	style="vertical-align:bottom" value="2"
																/>
															</td>
															<td>
															 <a href="#" type="button" class="boton" id="btnPrint" onclick="jsModificarTipoCartera()" >Modificar</a>
															</td>
															<td class="datos">
															<bean:write name="frmActualizacionRfcCurpCartera" property="mensajeCartera"/>
													   		</td>    
															
														</tr>
													</table>
												</td>
											</tr>
								</table>	
								
			</td>
			</tr>
			 
   </table>			 

   <html:hidden property="op" />
   <html:hidden property="idProsOper" styleId="idProsOper" />
   
</html:form>
</body>
</html>
