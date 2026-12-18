<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<%
	response.setHeader("Cache-Control", "no-cache");
	response.setHeader("Cache-Control", "no-store");
	response.setHeader("Pragma", "no-cache");
	response.setDateHeader("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo" /></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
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

<link rel="stylesheet" type="text/css" media="all"
	href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css"
	title="Aqua" />
<script type="text/javascript"
	src="<%=request.getContextPath()%>/media/calendar/calendar.js">
</script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js">
</script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js">
</script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/scripts/util.js">
</script>
<script>
function jsVerificarF5() {
	var tecla = window.event.keyCode;
	if (tecla == 116) {
		event.keyCode = 0;
		event.returnValue = false;
	}
}

function jsPreguntaSesion(idPregunta){
	 document.getElementById("op").value = "guardarIngreso";	
     document.getElementById("idPregunta").value = idPregunta;
  	 document.forms[0].submit();
}

function jsMostrarRespuestas(){
		var elem = document.getElementById('dvRespuestas');
		elem.style.display="block";		
}



function jsEliminarPreguntas(idBitacPreguntas){
	 document.getElementById("op").value = "eliminarPreguntas";	
	 document.getElementById("idBitacPreguntas").value = idBitacPreguntas;	
  	 document.forms[0].submit();
}

function jsContinuarLogin(){
	    document.location.href ='<%=request.getContextPath()%>/Index.do';
}




	var windPreguntasSesion;
	var uri;
	
	function jsEnviarRespuesta(idBitacPreguntasDato){
	    uri='cuestionarioSesionesPopUpAction.do?op=init&idBitacPreguntas='+idBitacPreguntasDato;
    	linkTreePreguntasSesion(uri);
		windPreguntasSesion.show().focus();
	}
	
	
	function linkTreePreguntasSesion(uri){
		if(!windPreguntasSesion){
			windPreguntasSesion=generateWinPreguntasSesion(uri);
		}
		else if(windPreguntasSesion){
			var iframe = Ext.get('windPreguntasSesionVentana');				  		 	
	            iframe.dom.src =uri;
		}
	}
	
	
	function generateWinPreguntasSesion(url){
    	return new Ext.Window({
               applyTo     : 'ventana',
                layout      : 'fit',
                width       : 1000,
                height      : 300,
                y			: 10,
                closable	: true,
                closeAction: 'hide',
                plain       : true,
                modal		: true,
                draggable	: false,
                expandOnShow  : true,
                html: '<iFrame src="'+url+'" name="windPreguntasSesionVentana" id="windPreguntasSesionVentana"   style="width: 1000px; height: 465px;" frameborder="10"></iFrame>',
                buttons: [{
                   text     : 'Cerrar',
                   handler  : function(){
                   windPreguntasSesion.hide();
                   jsReFresh();
                    }
                }
                ]
    	});
    }
	
	function jsReFresh(){ 
		document.getElementById("op").value="init";
		document.forms[0].submit();
	}




</script>
	</head>
	<body onKeyDown="javascript:jsVerificarF5()" >
		<html:form method="POST" action="/cuestionarioSesionesAction">
		<div style="visibility:hidden;" id="ventana"></div>
		
		<table width="80%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
				<td align="center" class="TitPrinc">
					Elección de Preguntas y Respuestas Para Desbloqueo en Sistema
				</td>
			</tr>
		</table>
		</br>
		<table width="80%" border="0" cellspacing="0" cellpadding="0" align="right" border="1"> 
			<tr>
			<td class="LabelRed" >
				ESTIMADO USUARIO: DEBE ELEGIR DOS PREGUNTAS Y RESPUESTAS CON LA FINALIDAD DE PODER ACCEDER CON MEJOR SEGURIDAD EN EL SISTEMA
			</td>
			</tr>
		</table>
		</br>
		</br>
		<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<td align="center" class="SubTit" colspan="2">
				Seleccionar (2) Preguntas
			</td>
		</tr>
		<tr>
		<td>
						<table align="center" width="50%">
				<display:table name="listaCuestionarioActivo" pagesize="20" id="row" class="EstiloFM" style="datosConFondo" 
        			   					   requestURI="/cuestionarioSesionesAction.do?op=init" >
						<display:column title="Preguntas" headerClass="hd11" style="text-align: center; Width:10%">
								  	<nested:write name="row" property="descripcion" />
						</display:column>

					    <display:column title="Seleccionar Preguntas" headerClass="hd11" style="text-align: center; Width:10%">
								 <a href="javaScript:jsPreguntaSesion(${row.idPreguntas})" >Seleccionar</a>
						</display:column>
					    
				</display:table>
			    </table>
		</td>
		</tr>
		</table>

	
		
				<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr>
					<td align="center" class="SubTit" colspan="2">
						Capturar (2) Respuestas:
					</td>
				</tr>
				
				<tr>
				<td>
				<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center">
				<display:table name="listaFmatfTBitacPreguntasSesionActivo" pagesize="20" id="row" class="EstiloFM" style="datosConFondo" 
        			   					   requestURI="/cuestionarioSesionesAction.do?op=init" >
						<display:column title="Preguntas" headerClass="hd11" style="text-align: center; Width:10%">
								  	<nested:write name="row" property="pregunta" />
						</display:column>

					    <display:column title="Capturar Respuestas" headerClass="hd11" style="text-align: center; Width:10%">
								 <a href="javaScript:jsEnviarRespuesta(${row.idBitacPreguntas})" >
								 	<nested:write name="row" property="respuesta" />---
								 </a>
					    </display:column>
					    
					    <display:column title="Eliminar Preguntas" headerClass="hd11" style="text-align: center; Width:10%">
								 <a href="javaScript:jsEliminarPreguntas(${row.idBitacPreguntas})" >ELIMINAR</a>
						</display:column>
					    
					    
				</display:table>
			    </table>	
				</td>
				</tr>
				
				
				</table>
	
				</br>
				</br>
				</br>
				</br>	
				<table border="0" align="center" width="50%" class="LabelRed">
					<tr>
					<td class="LabelRed">
						<nested:write name="siafaForm" property="mensajeValidado" />
					</td>
					</tr>
				</table>		
	
	    <html:hidden property="op" styleId="op"/>
	    <html:hidden property="idPregunta" styleId="idPregunta"/>
	    <html:hidden property="idBitacPreguntas" styleId="idBitacPreguntas"/>
	    <html:hidden property="respuesta1" styleId="respuesta1"/>
	    <html:hidden property="respuesta2" styleId="respuesta2"/>
	    <html:hidden property="idBitacoraPregunta1" styleId="idBitacoraPregunta1"/>
	    <html:hidden property="idBitacoraPregunta2" styleId="idBitacoraPregunta2"/>
	    <html:hidden property="mensajeValidado" styleId="mensajeValidado"/>
	    
	    
	  </html:form>
	</body>
</html>
