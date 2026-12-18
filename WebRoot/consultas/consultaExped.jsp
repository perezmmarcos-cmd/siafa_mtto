<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ page language="java" import="finanmadrid.beans.consulta.DocumentumBean" %>

<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>



<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>

<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">	 
<script type="text/javascript">

	function jsVerificarF5(){
	var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}

function jsPrintTable()
{
  	window.open("<%=request.getContextPath()%>/AmortizaVigentePDF","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
}

function jsRegresar(){
	
	var dato = document.getElementById("muestraBotonRegresar").value;
	if(dato == 'true' ){
			document.location.href ='<%=request.getContextPath()%>/seguimiento/seguimientoOperaciones.do?op=Seguimiento&idProsOper=<bean:write name="frmConsultaDocumForm" property="idProsOper"/>';
			
<%--<html:link href="/siafa/seguimiento/seguimientoOperaciones.do?op=consultaExp&idProsOper=${row.idProsOper}" >--%>
<%--						${row.numeroContrato}--%>
<%--					</html:link>--%>
	}else if(dato == 'false'){
		window.close();
	}

}

function consultar(idDoc, nombreArchivo, contrato){
	var idProsOper = document.getElementById("idProsOper").value;
	var checkSel = document.getElementById("chk_" +idDoc );
		checkSel.checked=1; 
	document.location.href = "<%=request.getContextPath()%>/consultas/ConsultaExped.do?op=consulta&idDoc="+idDoc+"&nombreArchivo="+nombreArchivo+"&idProsOper="+idProsOper;
}

function jsEnviarMesaControl(){
	document.getElementById("idProsOper");
	document.getElementById("op").value="cambioEstatus";
	document.forms[0].submit();
}

function jsImportar(){
	document.getElementById("idProsOper");
	document.getElementById("op").value="Importar";
	mostrarMascara();
	document.forms[0].submit();
}


	function jsOcultarSubidaArchivos(){
		var elemUp = document.getElementById('hideSubida');
		cobranza.getPerfilUpExpediente(<bean:write name="frmConsultaDocumForm" property="idProsOper"/>,function(result){
		    if(result == true){
			elemUp.style.display="block";
		    }        
			
		});
		
	}	


</script>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Reportes</title>
    </head>
    <body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()" >
    
    <botonTag:maskDiv/>
	<div id="divBody">
    
    <html:form styleId="frmConsultaDocumForm" action="/consultas/ConsultaExped.do" method="post" enctype="multipart/form-data">
       <table width="100%" border="0" cellspacing="0" cellpadding="0">
       		<tr>
				<td class="Estilo3" align="left">
					<logic:messagesPresent>
						<html:messages id="error">
							<bean:write name="error" filter="false"/>
						</html:messages>
					</logic:messagesPresent>
				</td>
			</tr>
			<tr>
				<td class="mensaje" align="left">
					<logic:messagesPresent message="true">
						<html:messages id="message" message="true">
							<bean:write name="message" filter="false"/>
						</html:messages>
					</logic:messagesPresent>
				</td>
			</tr>
          <tr>
            <td class="TitPrinc"><bean:message key="tablaDoc.tituloprincipal"/></td>
          </tr>
        </table>
       <table>
         <tr>
         <td width="50" class="datos">Solicitud </td>
         <td width="100" class="datosDinamicos3"><%=request.getAttribute("CONTRATO")%></td>            	
          <td width="50" class="datos">Nombre </td>
         <td width="300" class="datosDinamicos3"><%=request.getAttribute("NOMBRE")%></td>
         <td width="30" class="datos">Contrato </td>
         <td width="30" class="datosDinamicos3"><nested:write name="frmConsultaDocumForm" property="numeroContrato"  /></td>
                     	
        </tr>
       </table>       
       
		<table width="50%" height="10%" border="0" cellspacing="0" cellpadding="0"> 
          <tr>
            <td class="SubTit"><nested:write name="frmConsultaDocumForm" property="mensajeBloqueoExpediente"  /></td>
          </tr>
        </table>
		

        <table border="1" width="303">
           					<display:table
							    id="identificador"
								name="frmConsultaDocumForm.listFormateado" 
								class="EstiloFM"  
								style="Width: 50%;"
								requestURI="/consultas/ConsultaExped.do"
								>	
           							<display:column title="Categoria" headerClass="hd11" style="text-align: center; Width:10%">
								   		<nested:write name="identificador" property="nombreCategoria" />
								    </display:column>
									
									<display:column title="Documento" headerClass="hd11" style="text-align: center; Width:10%">
									<a href="javaScript:consultar('${identificador.id}','${identificador.nombredocumento}','${identificador.contrato}')" >	
								   		<nested:write name="identificador" property="nombredocumento" />
								   	</a>	
								    </display:column>
								    	<c:if test="${identificador.leido == true}" >
											<display:column title="Leido" headerClass="hd11" style="text-align: center; Width:10%">
								    			<input type="checkBox" onclick="javascript: return false;" readonly="readonly" name="leido" id="chk_${identificador.id}" checked="checked" />
								    		</display:column>
										</c:if>
								    	<c:if test="${identificador.leido == false}" >
											<display:column title="Leido" headerClass="hd11" style="text-align: center; Width:10%">
	    										<input type="checkBox" onclick="javascript: return false;" readonly="readonly" name="leido" id="chk_${identificador.id}"  />
	    									</display:column>
										</c:if>								     
							       
								    
							</display:table>
        </table>
        
<%--		<logic:equal name="frmConsultaDocumForm" property="controlValidaExpedientes" value="EXPEDIENTE_COMPLETO">--%>
<%--			<logic:equal name="frmConsultaDocumForm" property="controlCambioEstatus" value="ESTATUS_SIN_ASIGNAR">--%>
<%--			    	<table>--%>
<%--			    		<tr>--%>
<%--							<td align="left" colspan="2">--%>
<%--								<b>Enviar formato de pago a Mesa de Control:</b>--%>
<%--							</td>--%>
<%--							<td>--%>
<%--		        				<botonTag:boton action="Enviar Formato de Pago" id="btnFtoPago" call="JavaScript:jsEnviarMesaControl();" page="pgDocumentum" key="btnFtoPagoDocumentos" name="frmConsultaDocumForm" />--%>
<%--		        			</td>--%>
<%--							<td align="left">--%>
<%--								<font color="red"><b><bean:write name="frmConsultaDocumForm" property="mensajeValidacionPld"></bean:write></b></font>--%>
<%--							</td>--%>
<%--					  	</tr>	--%>
<%--					</table>--%>
<%--			</logic:equal>--%>
<%--		</logic:equal>--%>
<%--        <logic:equal name="frmConsultaDocumForm" property="controlValidaExpedientes" value="EXPEDIENTE_COMPLETO">--%>
<%--			<logic:equal name="frmConsultaDocumForm" property="controlCambioEstatus" value="ESTATUS_ASIGNADO">--%>
<%--			    	<table>--%>
<%--			    		<tr>--%>
<%--							<td align="left">--%>
<%--								<font color="red"><b><bean:write name="frmConsultaDocumForm" property="mensajeCambioEstatus"></bean:write></b></font>--%>
<%--							</td>--%>
<%--					  	</tr>	--%>
<%--					</table>--%>
<%--			</logic:equal>--%>
<%--		</logic:equal>--%>
        <br>
          <%=request.getAttribute("MSG")%>
        <br>
        <br>
        
        
<%--        <table width="100%" height="10%" border="0" cellspacing="0" cellpadding="0"> --%>
<%--          <tr>--%>
<%--            <td class="SubTit"><bean:message key="tablaDoc.subtituloprincipal"/></td>--%>
<%--          </tr>--%>
<%--        </table>--%>
        	<a href="#" type="button" class="boton" id="btnRegresar" onclick="jsRegresar();" > Regresar </a>
        <br/>
        <br/>        
        
        <html:hidden property="idProsOper" styleId="idProsOper"/>
        <html:hidden property="idDocumento" styleId="idDocumento" />
        <html:hidden property="idDocu" styleId="idDocu"/>
        <html:hidden property="op" styleId="op"/>
        <html:hidden property="muestraBotonRegresar" styleId="muestraBotonRegresar"/>
        
        
      </html:form>
      </div>
    </body>
</html>