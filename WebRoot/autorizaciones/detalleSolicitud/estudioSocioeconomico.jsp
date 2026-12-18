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


function guardarSocioeconomico() {
	

if( document.getElementById("comboClasificacionEstudio").value != '---- Seleccionar ----' 
		&& (document.getElementById("comboCasaOpcion").value != 0|| document.getElementById("comboEmpleoOpcion").value != 0)  ){
	
	
	
	if(document.getElementById("comboCasaOpcion").value == 1 ){
		
		if(document.getElementById("comboClasificacionEstudio").value != '---- Seleccionar ----' 
				&& document.getElementById("comboCasaFinanmadrid").value != 0 
				&& document.getElementById("comboCasaProspecto").value != 0 ){
							 document.getElementById("op").value = "Guardar";	
							 mostrarMascara();
						  	 document.forms[0].submit();
		}else{
				alert('Favor de ingresar la informacion de todos los combos de casa ..')
		}
		
	}else if (document.getElementById("comboEmpleoOpcion").value == 1 ){
		
		 if(document.getElementById("comboClasificacionEstudio").value != '---- Seleccionar ----' 
				&& document.getElementById("comboEmpleoFinanmadrid").value != 0 
				&& document.getElementById("comboEmpleoProspecto").value != 0 ){
							 document.getElementById("op").value = "Guardar";	
							 mostrarMascara();
						  	 document.forms[0].submit();
		}else{
				alert('Favor de ingresar la informacion de todos los combos de empleo..')
		}
		
	}
	
	
	
	
	
}else{
	alert("Favor de seleccionar Estudio y Lugar de Estudio..");
	
}
	
	
}



</script>

</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/EstudioSocioeconomicoAction">
		 
		  <table width="100%" border="0" >
		    <tr>
		      <td>
		        <table width="100%" height="30" border="0" >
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

		  <table width="100%" border="0" >
		    <tr>
		      <td class="LabelRed">
		        <nested:write name="estudioSocioeconomicoForm" property="mensajeEstudio"  />
		      </td>
		    </tr>
		   </table>
		
		 <table width="100%" border="0" align="center" >
				    <tr>
				    <td>
				    	
					    <table width="100%" align="center" >   
					 	<tr>
					 	<td class="SubTit" >
					 	Estudio de Credito
					 	</td>
					 	</tr>
						</table>
						
				 	</td>
				 	</tr>
		</table>


	<table width="100%" border="0" align="center">
	
				<tr>
				<td class="datos" align="left" >
					Prospecto:
				</td>
				<td class="datos" align="left" >
							<nested:write name="estudioSocioeconomicoForm" property="nombreCliente"  />
				</td>
				<td class="datos" align="left" >
					Solicitud:
				</td>
				<td class="datos" align="left" >
							<nested:write name="estudioSocioeconomicoForm" property="idProsOper"  />
				</td>
				</tr>
	

		   <tr>
				<td class="datos" align="left" >
					Estudio:
				</td>
				<td align="left" width="15%">
							<html:select property="comboClasificacionEstudio" styleId="comboClasificacionEstudio">
							<html:option value="---- Seleccionar ----"></html:option>
							<html:optionsCollection property="listaClasificacion" label="descripcion" value="clave"  />
							</html:select>
				</td>
			</tr>
	
	
	
			<tr>
				<td class="datos" align="left" >
					Lugar de Estudio Casa:
				</td>
				<td align="left" width="15%">
				<nested:select property="comboCasaOpcion" styleId="comboCasaOpcion">                                                     
								<html:option value="0">Seleccione</html:option>
								<html:option value="1">SI</html:option>
								<html:option value="2">NO</html:option>
				</nested:select>
				</td>
				<td class="datos" align="left"  >
					Estudio con cargo a FMM:
				</td>
				<td align="left" >
				<nested:select property="comboCasaFinanmadrid" styleId="comboCasaFinanmadrid">                                                     
								<html:option value="0">Seleccione</html:option>
								<html:option value="1">SI</html:option>
								<html:option value="2">NO</html:option>
				</nested:select>
				</td>
				<td class="datos" align="left"  >
					Estudio con cargo a Prospecto:
				</td>
				<td  class="datos" align="left" >
				<nested:select property="comboCasaProspecto" styleId="comboCasaProspecto">                                                     
								<html:option value="0">Seleccione</html:option>
								<html:option value="1">SI</html:option>
								<html:option value="2">NO</html:option>
				</nested:select>
				</td>
			
			</tr>
			
			<tr>
				<td class="datos" align="left" >
					Lugar de Estudio Empleo:
				</td>
				<td align="left" width="15%">
				<nested:select property="comboEmpleoOpcion" styleId="comboEmpleoOpcion">                                                     
								<html:option value="0">Seleccione</html:option>
								<html:option value="1">SI</html:option>
								<html:option value="2">NO</html:option>
				</nested:select>
				</td>
				<td class="datos" align="left"  >
					Estudio con cargo a FMM:
				</td>
				<td align="left" >
				<nested:select property="comboEmpleoFinanmadrid" styleId="comboEmpleoFinanmadrid">                                                     
								<html:option value="0">Seleccione</html:option>
								<html:option value="1">SI</html:option>
								<html:option value="2">NO</html:option>
				</nested:select>
				</td>
				<td class="datos" align="left"  >
					Estudio con cargo a Prospecto:
				</td>
				<td  class="datos" align="left" >
				<nested:select property="comboEmpleoProspecto" styleId="comboEmpleoProspecto">                                                     
								<html:option value="0">Seleccione</html:option>
								<html:option value="1">SI</html:option>
								<html:option value="2">NO</html:option>
				</nested:select>
				</td>
			
			</tr>
			
			
			<tr>
				<td class="datos" align="left" width="10%">
					Observaciones Analisis
				</td>
				<td align="left" width="20%">
  					<nested:textarea name="estudioSocioeconomicoForm" property="observacionesAnalisis"  styleId="observacionesAnalisis"  cols="100" rows="10"/>
				</td>
			</tr>
			
			<tr>
				<td align="left" >
						<html:button property="guardar" value="Guardar" styleClass="boton"  onclick="guardarSocioeconomico();"/>
				</td>
			</tr>			
			
			
	</table>



 		<table border="0" align="center" >
			<tr>
			<td align="left" >
			  	<table align="center" >
						<display:table 
						
						name="estudioSocioeconomicoForm.listaEstudioSocioeconomico" 
						pagesize="20" 
						id="row" 
						class="EstiloFM" 
						style="datosConFondo" 
				      	requestURI="/EstudioSocioeconomicoAction.do" >
			
				    
  			    <display:column title="Estudio" class="EstiloFM"  style="datosConFondo" >
						<nested:write name="row" property="fmatfCatClasificaSocioeconomico.descripcion" />
			    </display:column>
		        
		        
		        <c:if test="${row.casaOpcion == null }" >
		        <display:column title="Casa Opcion" class="EstiloFM"  style="datosConFondo" >
						
			    </display:column>
		        </c:if>		        
		        <c:if test="${row.casaOpcion == 0 }" >
		        <display:column title="Casa Opcion" class="EstiloFM"  style="datosConFondo" >
						
			    </display:column>
		        </c:if>
		        <c:if test="${row.casaOpcion == 1 }" >
		        <display:column title="Casa Opcion" class="EstiloFM"  style="datosConFondo" >
						SI
			    </display:column>
		        </c:if>
		        <c:if test="${row.casaOpcion == 2 }" >
		        <display:column title="Casa Opcion" class="EstiloFM"  style="datosConFondo" >
						NO
			    </display:column>
		        </c:if>
		        
		        
		        <c:if test="${row.casaFinanmadrid == null }" >
		        <display:column title="Casa Finanmadrid" class="EstiloFM"  style="datosConFondo" >
						
			    </display:column>
		        </c:if>
		        <c:if test="${row.casaFinanmadrid == 0 }" >
		        <display:column title="Casa Finanmadrid" class="EstiloFM"  style="datosConFondo" >
						
			    </display:column>
		        </c:if>
		        <c:if test="${row.casaFinanmadrid == 1 }" >
		        <display:column title="Casa Finanmadrid" class="EstiloFM"  style="datosConFondo" >
						SI
			    </display:column>
		        </c:if>
		        <c:if test="${row.casaFinanmadrid == 2 }" >
		        <display:column title="Casa Finanmadrid" class="EstiloFM"  style="datosConFondo" >
						NO
			    </display:column>
		        </c:if>
		        
		        
		        <c:if test="${row.casaProspecto == null }" >
		        <display:column title="Casa Prospecto" class="EstiloFM"  style="datosConFondo" >
						
			    </display:column>
		        </c:if>		        
		        <c:if test="${row.casaProspecto == 0 }" >
		        <display:column title="Casa Prospecto" class="EstiloFM"  style="datosConFondo" >
						
			    </display:column>
		        </c:if>
		        <c:if test="${row.casaProspecto == 1 }" >
		        <display:column title="Casa Prospecto" class="EstiloFM"  style="datosConFondo" >
						SI
			    </display:column>
		        </c:if>
		        <c:if test="${row.casaProspecto == 2 }" >
		        <display:column title="Casa Prospecto" class="EstiloFM"  style="datosConFondo" >
						NO
			    </display:column>
		        </c:if>
		        
		        
		        <c:if test="${row.empleoOpcion == null }" >
		        <display:column title="Empleo Opcion" class="EstiloFM"  style="datosConFondo" >
						
			    </display:column>
		        </c:if>
		        <c:if test="${row.empleoOpcion == 0 }" >
		        <display:column title="Empleo Opcion" class="EstiloFM"  style="datosConFondo" >
						
			    </display:column>
		        </c:if>
		        <c:if test="${row.empleoOpcion == 1 }" >
		        <display:column title="Empleo Opcion" class="EstiloFM"  style="datosConFondo" >
						SI
			    </display:column>
		        </c:if>
		        <c:if test="${row.empleoOpcion == 2 }" >
		        <display:column title="Empleo Opcion" class="EstiloFM"  style="datosConFondo" >
						NO
			    </display:column>
		        </c:if>
		        
		        
		        <c:if test="${row.empleoFinanmadrid == null }" >
		        <display:column title="Empleo Finanmadrid" class="EstiloFM"  style="datosConFondo" >
						
			    </display:column>
		        </c:if>
		        <c:if test="${row.empleoFinanmadrid == 0 }" >
		        <display:column title="Empleo Finanmadrid" class="EstiloFM"  style="datosConFondo" >
						
			    </display:column>
		        </c:if>
		        <c:if test="${row.empleoFinanmadrid == 1 }" >
		        <display:column title="Empleo Finanmadrid" class="EstiloFM"  style="datosConFondo" >
						SI
			    </display:column>
		        </c:if>
		        <c:if test="${row.empleoFinanmadrid == 2 }" >
		        <display:column title="Empleo Finanmadrid" class="EstiloFM"  style="datosConFondo" >
						NO
			    </display:column>
		        </c:if>
		        
		        
		        <c:if test="${row.empleoProspecto == null }" >
		        <display:column title="Empleo Prospecto" class="EstiloFM"  style="datosConFondo" >
						
			    </display:column>
		        </c:if>		        
		        <c:if test="${row.empleoProspecto == 0 }" >
		        <display:column title="Empleo Prospecto" class="EstiloFM"  style="datosConFondo" >
						
			    </display:column>
		        </c:if>
		        <c:if test="${row.empleoProspecto == 1 }" >
		        <display:column title="Empleo Prospecto" class="EstiloFM"  style="datosConFondo" >
						SI
			    </display:column>
		        </c:if>
		        <c:if test="${row.empleoProspecto == 2 }" >
		        <display:column title="Empleo Prospecto" class="EstiloFM"  style="datosConFondo" >
						NO
			    </display:column>
		        </c:if>	        
		        
		        
		        
		        <display:column title="Observaciones" class="EstiloFM"  style="datosConFondo" >
						<nested:write name="row" property="observacionesAnalisis" />
			    </display:column>
		        
		        
		        <display:column title="Usuario" class="EstiloFM"  style="datosConFondo" >
						<nested:write name="row" property="catUsuarios.usuario" />
			    </display:column>
		        <display:column title="Fecha" class="EstiloFM"  style="datosConFondo" >
						<nested:write name="row" property="fecha" />
			    </display:column>
					    
			</display:table>
			</table>
			</td>
			</tr>
		</table>


   <html:hidden property="op" styleId="op" />
   <html:hidden property="idProsOper" styleId="idProsOper" />
   
</html:form>
</div>
</body>
</html>
