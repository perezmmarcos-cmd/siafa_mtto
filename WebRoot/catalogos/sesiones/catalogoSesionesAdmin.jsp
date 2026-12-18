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

function jsActivarDesactivar(idPregunta){
	 document.getElementById("op").value = "activarDesactivar";	
     document.getElementById("idPregunta").value = idPregunta;
  	 document.forms[0].submit();
}

function jsAgregarPregunta(){
	if(document.getElementById("preguntaTexto").value == ""){
		alert("Ingrese información para agregar Pregunta ");	
	}else{
		 document.getElementById("op").value = "agregarPregunta";	
	     document.getElementById("preguntaTexto").value;
	  	 document.forms[0].submit();
	}
}

function jsDesbloqueoLogeo(idBitacoraLogeoDato){
		 document.getElementById("op").value = "desbloquear";	
	     document.getElementById("idBitacoraLogeo").value = idBitacoraLogeoDato;
	  	 document.forms[0].submit();
}





	var windPreguntasSesionAdmin;
	var uri;
	
	function jsEditarPregunta(idPreguntaDato){

	    uri='cuestionarioSesionesAdminisEditarPreguntaAction.do?op=init&idPregunta='+idPreguntaDato;
    	linkTreePreguntasSesionAdmin(uri);
		windPreguntasSesionAdmin.show().focus();
		
	}
	
	
	function linkTreePreguntasSesionAdmin(uri){
		if(!windPreguntasSesionAdmin){
			windPreguntasSesionAdmin=generateWinPreguntasSesionAdmin(uri);
		}
		else if(windPreguntasSesionAdmin){
			var iframe = Ext.get('windPreguntasSesionVentanaAdmin');				  		 	
	            iframe.dom.src =uri;
		}
	}
	
	
	function generateWinPreguntasSesionAdmin(url){
    	return new Ext.Window({
               applyTo     : 'ventana',
                layout      : 'fit',
                width       : 900,
                height      : 300,
                y			: 10,
                closable	: true,
                closeAction: 'hide',
                plain       : true,
                modal		: true,
                draggable	: false,
                expandOnShow  : true,
                html: '<iFrame src="'+url+'" name="windPreguntasSesionVentanaAdmin" id="windPreguntasSesionVentanaAdmin"   style="width: 900px; height: 300px;" frameborder="10"></iFrame>',
                buttons: [{
                   text     : 'Cerrar',
                   handler  : function(){
                   windPreguntasSesionAdmin.hide();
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
		<html:form method="POST" action="/cuestionarioSesionesAdminisAction">
		<div style="visibility:hidden;" id="ventana"></div>
		
		<table width="70%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
				<td align="center" class="TitPrinc">
					Administración de Preguntas para Desbloquear Sesiones
				</td>
			</tr>
			
			<tr>
			<td>
				<table align="center" width="50%">
				<display:table name="listaCuestionarioActivo" pagesize="20" id="row" class="EstiloFM" style="datosConFondo" 
		      			   					   requestURI="/cuestionarioSesionesAdminisAction.do?op=init" >
						<display:column title="Preguntas" headerClass="hd11" style="text-align: center; Width:10%">
								  	<nested:write name="row" property="descripcion" />
						</display:column>
		
		
					    
					    <display:column title="Activar/Desactivar" headerClass="hd11" style="text-align: center; Width:10%">
								 <a href="javaScript:jsActivarDesactivar(${row.idPreguntas})" >
								 <nested:write name="row" property="estatus" />
								 </a>
						</display:column>
		
					    <display:column title="Editar Preguntas" headerClass="hd11" style="text-align: center; Width:10%">
								 <a href="javaScript:jsEditarPregunta(${row.idPreguntas})" >Editar</a>
						</display:column>
					    
				</display:table>
			    </table>
			</td>
			</tr>
			
		</table>
		
		<table class="datos" align="center" width="50%">
	    <tr>
		<td>
			Agregar nueva pregunta [ + ]:
		</td>
	   	<td>
	   		<nested:textarea name="frmCuestionarioSesionesAdmin" property="preguntaTexto"  styleId="preguntaTexto"  cols="50" rows="3"/>
	   	</td> 
	    <td>
	    	<a href="#" type="button" class="boton"	id="btnModificar" onclick="jsAgregarPregunta()">Agregar</a>
	    </td>
	    </tr>
	    </table>
	
	
		<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center">
		<tr>
			<td align="center" class="SubTit">
				Desbloqueador de usuarios por preguntas
			</td>
		</tr>
		</table>
	
	
			<table width="80%" align="center">
			<tr>
			<td>
            	
            	<display:table name="listaFmatfTBitacoraLogeo" id="row" class="EstiloFM" style="datosConFondo" requestURI="/SesionesUsuariosAction.do" >

				    <display:column title="Id Bitacora" headerClass="hd11" style="text-align: center; Width:10%">
						<nested:write name="row" property="idBitacoraLogeo" /> 
				    </display:column>

				    <display:column title="Usuario" headerClass="hd11" style="text-align: center; Width:20%">
						<nested:write name="row" property="catUsuarios.usuario" />
				    </display:column>
				    
				    <display:column title="Descripcion" headerClass="hd11" style="text-align: center; Width:20%">
				 		<nested:write name="row" property="fmatfTCatAccesoLogeo.descripcion" />
				    </display:column>
				    
				    <display:column title="Tipo de accion a realizar" headerClass="hd11" style="text-align: center; Width:10%">
						<a href="javaScript:jsDesbloqueoLogeo('${row.idBitacoraLogeo}')"> Desbloquear </a>
				    </display:column>
				    
				</display:table>
				
            </td>
            </tr>
          	<tr>
				<td colspan="10">
					<br>
				</td>
			</tr>					
			<tr class="LabelRed">
					<nested:write property="mensajeEditarPreguntas" />
			</tr>
            
            </table>
	
	
	   <html:hidden property="op" styleId="op"/>
	   <html:hidden property="idPregunta" styleId="idPregunta"/>
	   <html:hidden property="preguntaTexto" styleId="preguntaTexto"/>
	   <html:hidden property="idBitacoraLogeo" styleId="idBitacoraLogeo"/>
	  
	  
		</html:form>
	</body>
</html>
