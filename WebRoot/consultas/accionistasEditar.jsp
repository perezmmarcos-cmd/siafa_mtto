<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html:html>
<head>

<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/grid.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/RowEditor.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/PagingStore.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/utilerias.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Format.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Date.js"></script>

<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/scoring.js'></script>



<script>

function jsVerificarF5(){
	var tecla=window.event.keyCode;
	if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
	}
}


function jsEditarRfcAccionistaFisica(idPersona){
	
	if(!confirm("Desea cambiar RFC de Accionista Fisico ? ")){
		return;
	}
	
	if(document.getElementById("rfc").value == ""  ){
		alert("favor de ingresar Rfc ");
	}else{
		document.getElementById("idPersona").value=idPersona;
		document.getElementById("rfc").value;
		document.getElementById("op").value="editarRfcAccionistaFisica";
		mostrarMascara();
		document.forms[0].submit();
	}
	
}


function jsEditarRfcAccionistaMoral(idPersona){
	
	if(!confirm("Desea cambiar RFC de Accionista Moral ? ")){
		return;
	}
	
	if(document.getElementById("rfc").value == ""  ){
		alert("favor de ingresar Rfc ");
	}else{
		document.getElementById("idPersona").value=idPersona;
		document.getElementById("rfc").value;
		document.getElementById("op").value="editarRfcAccionistaMoral";
		mostrarMascara();
		document.forms[0].submit();
	}
	
}



function jsEditarFormulario(idPersona){
	document.getElementById("idPersona").value=idPersona;
	window.open("<%=request.getContextPath()%>/FormatoUnicoMoralesAction.do?idProsOper="+document.getElementById("idProsOper").value+"&idPersona="+document.getElementById("idPersona").value  ,"", "width=1200,height=800,scrollbars=YES,modal=yes");
}

function jsRegimen(idAccionista) {
	var url = "<%=request.getContextPath()%>/RegimenMoralesAction.do?";
    url += "idProsOper=" + document.getElementById("idProsOper").value+"&idPersona="+ idAccionista;
	window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO,width=450,height=300");
}

</script>
</head>
<body onKeyDown="jsVerificarF5();" onload="iniciaMascara();" >
<botonTag:maskDiv />
<div id="divBody">

<html:form method = "POST" action = "/AccionistasEditarAction">


  <table>
  	<tr>
  	  <td>
  	    <table>
          <tr>
            <td class="TitPrinc">Edicion de Accionistas...........................................................................................................................</td>
          </tr>
          <tr>
				<td class="Estilo3">
					<logic:messagesPresent>
						<html:messages id="message">
							<bean:write name="message" />
						</html:messages>
					</logic:messagesPresent>
				</td>
			</tr>
			<tr>
				<td class="mensaje">
					<logic:messagesPresent message="true">
						<html:messages id="message" message="true">
							<bean:write name="message" />
						</html:messages>
					</logic:messagesPresent>
				</td>
	    </table>
  	  </td>
  	</tr>
  </table>
  <br>
  
  
  
  <table>
  
	  <tr>
	  <td class="LabelRed">
	  <nested:write name="siafaForm"  property="mensaje"  />
	  </td>
	  </tr>
							  
  </table>
  
  

    <table>
		      <tr>
		              <td class="LabelAzul">* Captura el RFC y oprime en la tabla la columna de Rfc que deseas cambiar </td>
			  </tr>    
    </table>
  
    <table>
		      <tr>
		              <td class="datos">
		              	Captura de RFC: <html:text property="rfc" size="25" title="rfc" maxlength="13" styleId="rfc" onblur="trimEspacios(this);" onkeypress="keyPressStr2(1);"/>
		              </td>
			  </tr>   
    </table>
    
    <table>
		      <tr>
		              <td class="LabelAzul">* Si lo que deseas es editar el formulario del anexo unico, selecciona el lapiz que corresponda </td>
		      </tr>    
    </table>
    <table>
		      <tr>
		              <td class="LabelAzul">* nota.- no edites los formularios vacios, NO SON NECESARIOS </td>
		      </tr>    
    </table>


  <table>
    <tr>
	<td>
          <display:table name="siafaForm.listaAccionistasFisicas" pagesize="10" id="row" class="EstiloFM"  requestURI="/AccionistasEditarAction.do" >

					   <display:column title="Nombre" headerClass="hd11" style="text-align: center; Width:10%">
								<nested:write name="row" property="nombre" />
					    </display:column>
					    <display:column title="Paterno" headerClass="hd11" style="text-align: center; Width:10%">
								<nested:write name="row" property="paterno" />
					    </display:column>
					    <display:column title="Materno" headerClass="hd11" style="text-align: center; Width:10%">
								<nested:write name="row" property="materno" />
					    </display:column>							    
					    <display:column title="Fecha Nacimiento" headerClass="hd11" style="text-align: center; Width:10%">
								<nested:write name="row" property="fechaNacimiento" formatKey="formato.fecha_tiempo" />
					    </display:column>							    

					    <display:column title="Rfc" headerClass="hd11" style="text-align: center; Width:10%">
					     <html:link href="javaScript:jsEditarRfcAccionistaFisica('${row.idPersona}')" >
								<nested:write name="row" property="rfc" />
						 </html:link>		
					    </display:column>		
					    
					    <display:column title="Formulario" headerClass="hd11" style="text-align: center; Width:10%">
					     <html:link href="javaScript:jsEditarFormulario('${row.idPersona}')" >
								<img src="<%=request.getContextPath()%>/media/images/asignar.png" width="20" height="18">
						 </html:link>		
					    </display:column>						    
					       
	     </display:table>
    </td>
    </tr>
 </table>
 
 
   <table>
    <tr>
	<td>
          <display:table name="siafaForm.listaAccionistasMorales" pagesize="10" id="row" class="EstiloFM"  requestURI="/AccionistasEditarAction.do" >

					   <display:column title="Razon Social" headerClass="hd11" style="text-align: center; Width:10%">
								<nested:write name="row" property="razonSocial" />
					    </display:column>					    

					    <display:column title="Rfc" headerClass="hd11" style="text-align: center; Width:10%">
					     <html:link href="javaScript:jsEditarRfcAccionistaMoral('${row.idPersona}')" >
								<nested:write name="row" property="rfc" />
						 </html:link>		
					    </display:column>		
	     </display:table>
    </td>
    </tr>
 </table>
 
 
  <table>
		      <tr>
		              <td class="LabelAzul">* En caso de necesitar cambiar el tipo de regimen selecciona la columna de regimen </td>
		      </tr>    
  </table>
 
 
 
  <table>
    <tr>
	<td>
          <display:table name="siafaForm.accionistasList" pagesize="10" id="row" class="EstiloFM"  requestURI="/AccionistasEditarAction.do" >

					   <display:column title="Porcentaje" headerClass="hd11" style="text-align: center; Width:10%">
								<nested:write name="row" property="participacionPorcentaje" />
					    </display:column>
				
	 					<display:column title="Regimen" headerClass="hd1" style="text-align: center; Width:10%">
								<a href="javaScript:jsRegimen(${row.fmatfTRegimenAccionista.idRegimenAccionista});">
									${row.fmatfTRegimenAccionista.idRegimenAccionista}
								</a>
						</display:column>	
					       
	     </display:table>
    </td>
    </tr>
 </table>
 
 


  <html:hidden name="siafaForm" property="op" styleId="op"/>
  <html:hidden name="siafaForm" property="idProsOper" styleId="idProsOper"/>
  <html:hidden name="siafaForm" property="idPersona" styleId="idPersona"/>
  
</html:form>
</div>
</body>
</html:html>
