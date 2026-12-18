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
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css"	rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css"title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript"src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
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
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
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


function jsConfirmarRespuestas(){
		if(document.getElementById("respuesta1").value == "" && document.getElementById("respuesta2").value == ""){
			alert("Ingresa ambas respuestas");
		}else{
			 document.getElementById("op").value = "enviarRespuestas";	
		     document.getElementById("respuesta1").value;
		     document.getElementById("respuesta2").value;
		     document.getElementById("idBitacoraPregunta1").value;
		     document.getElementById("idBitacoraPregunta2").value;
		  	 document.forms[0].submit();
		}
}

function jsEliminarPreguntas(idBitacPreguntas){
	 document.getElementById("op").value = "eliminarPreguntas";	
	 document.getElementById("idBitacPreguntas").value = idBitacPreguntas;	
  	 document.forms[0].submit();
}

function jsContinuarLogin(){
	    document.location.href ='<%=request.getContextPath()%>/Index.do';
}

	var windPreguntasSesionLogeo;
	var uri;
	
	function jsRespuestaSesion(idBitacPreguntasDato){
	    uri='cuestionarioSesionesXlogeoPouUpAction.do?op=init&idBitacPreguntas='+idBitacPreguntasDato;
    	linkTreePreguntasSesionLogeo(uri);
		windPreguntasSesionLogeo.show().focus();
	}
	
	function linkTreePreguntasSesionLogeo(uri){
		if(!windPreguntasSesionLogeo){
			windPreguntasSesionLogeo=generateWinPreguntasSesionLogeo(uri);
		}
		else if(windPreguntasSesionLogeo){
			var iframe = Ext.get('windPreguntasSesionVentanaLogeo');				  		 	
	            iframe.dom.src =uri;
		}
	}
	
	
	function generateWinPreguntasSesionLogeo(url){
    	return new Ext.Window({
               applyTo     : 'ventana',
                layout      : 'fit',
                width       : 800,
                height      : 300,
                y			: 10,
                closable	: true,
                closeAction: 'hide',
                plain       : true,
                modal		: true,
                draggable	: false,
                expandOnShow  : true,
                html: '<iFrame src="'+url+'" name="windPreguntasSesionVentanaLogeo" id="windPreguntasSesionVentanaLogeo"   style="width: 800px; height: 300px;" frameborder="10"></iFrame>',
                buttons: [{
                   text     : 'Cerrar',
                   handler  : function(){
                   windPreguntasSesionLogeo.hide();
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
		<html:form method="POST" action="/cuestionarioSesionesXlogeoAction">
		<div style="visibility:hidden;" id="ventana"></div>
		
		<table width="80%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
				<td align="center" class="TitPrinc">
					Elección de Preguntas y Respuestas Para Desbloqueo en Logeo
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
			<td align="center" class="SubTit">
				Seleccionar (2) Preguntas
			</td>
		</tr>
		<tr>
		<td>
				<table align="center">
				<display:table name="listaCuestionarioActivo" pagesize="100" id="row" class="EstiloFM" style="datosConFondo" 
        			   					   requestURI="/cuestionarioSesionesAction.do?op=init" >
						<display:column title="Preguntas" headerClass="hd11" style="text-align: center; Width:10%">
								  	<nested:write name="row" property="descripcion" />
						</display:column>

					    <display:column title="Seleccionar" headerClass="hd11" style="text-align: center; Width:10%">
								 <a href="javaScript:jsPreguntaSesion(${row.idPreguntas})" >SELECCIONAR</a>
						</display:column>
					    
				</display:table>
			    </table>
		</td>
		</tr>
		</table>
		
		<table width="50%" border="0" align="center">
				<tr>
					<td align="center" class="SubTit" colspan="2">
						Capturar (2) Respuestas: 
					</td>
				</tr>
				<tr>
				<td>
						<display:table name="listaFmatfTBitacPreguntasSesionActivo" pagesize="20" id="row" class="EstiloFM" style="datosConFondo" 
        			   					   requestURI="/cuestionarioSesionesAction.do?op=init" >
						<display:column title="Preguntas" headerClass="hd11" style="text-align: center; Width:10%">
								  	<nested:write name="row" property="pregunta" />
						</display:column>

					    <display:column title="Respuesta" headerClass="hd11" style="text-align: center; Width:10%">
								 <a href="javaScript:jsRespuestaSesion(${row.idBitacPreguntas})" >
								 	<nested:write name="row" property="respuesta" />
								 	---
								 </a>
						</display:column>
				</display:table>
				</td>
				</tr>
				
				<tr>
				<td>
				<table border="0" align="center"class="LabelRed">
					<tr>
					<td class="LabelRed">
						<a href="#" type="button" class="boton"	id="btnModificar" onclick="jsContinuarLogin()">Continuar a Login</a>
					</td>
					</tr>
				</table>	
				</td>
				</tr>
				<tr>
				<td>
				 <table border="0" align="center" width="40%" class="LabelRed">
					<tr>
					<td class="LabelRed">
						<nested:write name="siafaForm" property="mensajeValidado" />
					</td>
					</tr>
				</table>	
				</td>
				</tr>
				
		</table>
	
				</br>
				</br>	
	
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
