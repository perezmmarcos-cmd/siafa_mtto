<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>


<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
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

function jsVerificarF5(){
	var tecla=window.event.keyCode;
	if (tecla==116) {
	event.keyCode=0;
	event.returnValue=false;
	}
}

function jsSubmit(op){  
  	siafaForm.op.value = op;
  	//mostrarMascara();
  	siafaForm.submit();  
}

function jsFinalizar(idProsOper,idBitSeg){
	siafaForm.idProsOper.value = idProsOper;
	siafaForm.idBitSeg.value = idBitSeg;
	//if(op == "Finalizar"){
		if(confirm("¿Estás seguro que desea finalizar revision?") == true){
			jsSubmit('Finalizar');
		}else{
			return false;
		}
	/*}
	else{
		jsSubmit(op);
	}*/
}
function jsEnviarAMesa(idProsOper,idBitSeg){
	siafaForm.idProsOper.value = idProsOper;
	siafaForm.idBitSeg.value = idBitSeg;
	//if(op == "Finalizar"){
		if(confirm("¿Estás seguro que devolver la operacion?") == true){
			jsSubmit('EnviarAMesa');
		}else{
			return false;
		}
	/*}
	else{
		jsSubmit(op);
	}*/
}
function jsLoadXls(op){
  	jsSubmit(op);
}

function jsConsultar(op){
	var cboOffice	= siafaForm.cboOficina.value;
	var msg = "ATENCIÓN verifique los siguentes datos: \n";
	var ok = true;
	
	//alert(cboOffice);
	
	if(op != null){
		if (cboOffice == 0) { 
	  		msg += "\n\tSeleccione una Oficina";
	  		ok = false; 
	  	}
	  	if (ok)
	  		jsSubmit(op);   	
	  	else
	  		alert(msg);
	}
	return ok;
}

var uri;
var windRegresar;
var windMostrar;

function jsObservaciones(idProsOper,idBitSeg){
	siafaForm.op.value = "Regresar";
	siafaForm.idProsOper.value = idProsOper;
	uri = '<%=request.getContextPath()%>/seguimiento/seguimientoOperaciones.do?op=' + 'Observaciones' + '&idProsOper=' + idProsOper + '&idBitSeg=' + idBitSeg;
	linkTreeRegresar(uri);
	windRegresar.show().focus();
}

function jsMostrarHistoria(idProsOper){
	siafaForm.op.value = "MostrarHistoria";
	siafaForm.idProsOper.value = idProsOper;
	uri = '<%=request.getContextPath()%>/seguimiento/seguimientoOperaciones.do?op=' + 'MostrarHistoria' + '&idProsOper=' + idProsOper;
	linkTreeMostrar(uri);
	windMostrar.show().focus();	
}
function linkTreeRegresar(uri){
	if(!windRegresar){
		windRegresar = generateWinRegresar(uri);
	}
	else if(windRegresar){
		var iframe = Ext.get('windRegresar');				  		 	
            iframe.dom.src = uri;
	}
}

function linkTreeMostrar(uri){
	if(!windMostrar){
		windMostrar = generateWinMostrar(uri);
	}
	else if(windMostrar){
		var iframe = Ext.get('windMostrar');				  		 	
            iframe.dom.src = uri;
	}
}

function generateWinRegresar(url){
	return new Ext.Window({
           applyTo     : 'ventana',
            layout      : 'fit',
            width       : 500,
            height      : 300,
            y			: 10,
            closable	: true,
            closeAction: 'hide',
            plain       : true,
            modal		: true,
            draggable	: false,
            expandOnShow  : true,
            html: '<iFrame src="'+url+'" name="windRegresar" id="windRegresar"   style="width: 500px; height: 300px;" frameborder="10"></iFrame>',
            buttons: [{
               text     : 'Cerrar',
               handler  : function(){
               windRegresar.hide();
               jsReFresh();
                }
            }
            ]
	});
}

function generateWinMostrar(url){
	return new Ext.Window({
           applyTo     : 'ventana',
            layout      : 'fit',
            width       : 500,
            height      : 300,
            y			: 10,
            closable	: true,
            closeAction: 'hide',
            plain       : true,
            modal		: true,
            draggable	: false,
            expandOnShow  : true,
            html: '<iFrame src="'+url+'" name="windMostrar" id="windMostrar"   style="width: 500px; height: 300px;" frameborder="10"></iFrame>',
            buttons: [{
               text     : 'Cerrar',
               handler  : function(){
<%--               windMostrar.hide();--%>
               jsReFresh();
                }
            }
            ]
	});
}

function jsReFresh(){
	siafaForm.op.value = "Seguimiento";
	siafaForm.submit();
	//document.getElementById("").value = "";
	//location.reload(true);alert("refresh");
}
/*
function jsDescarga(){    	
    document.location="<%=request.getContextPath()%>/mdoProcesos/cobros/download.jsp?path=" +
     document.getElementById("pathReporte").value+
    "&file=" +
    document.getElementById("nombreArchivoRepo").value;  
}
*/
function jsMuestraExp(idProsOper){
	//var idProsOper = document.getElementById('idProsOper').value;
	var surl = "/siafa";
	surl += "/consultas/ConsultaDocum.do";
	window.open(surl+"?idProsOper="+idProsOper,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=900,height=600");
}
</script>
</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
<%--	<logic:equal name="siafaForm" property="generaArchivo"  value="false">--%>
<%--		<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">--%>
<%--	</logic:equal>--%>
<%--											--%>
<%--	<logic:equal name="siafaForm" property="generaArchivo"  value="true">--%>
<%--		<body onLoad='iniciaMascara();jsDescarga();' onKeyDown="javascript:jsVerificarF5()">--%>
<%--	</logic:equal>--%>
<botonTag:maskDiv/>

<div id="divBody">
<html:form method="POST" action="/seguimiento/seguimientoOperaciones" enctype="multipart/form-data">
<div style="visibility:hidden;" id="ventana"></div>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
            <td class="TitPrinc" align="center"><bean:message key="seguimiento.operaciones.titulo"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <br>
<%--  <table width="25%" align="center" border="0" cellspacing="0" cellpadding="0">--%>
<%--  	<tr height="25">--%>
<%--		<td class="datos" align="right">Oficina: </td>--%>
<%--		<td>--%>
<%--			<html:select property="cboOficina" styleId="cboOficina" styleClass="input-upper">--%>
<%--				<html:optionsCollection property="lstOficina" label="descripcion" value="id.idNivel1"  />--%>
<%--			</html:select>--%>
<%--		</td>--%>
<%--		<td align="center">--%>
<%--			<center><a href="#" type="button" class="boton" id="controlador" onclick="jsConsultar('Oficina')" >Consultar</a></center>--%>
<%--		</td>--%>
<%--	</tr>--%>
<%--  </table>  --%>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
	  <td>
	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr height="25"><td colspan="6"></td></tr>
		  <tr height="25">
          <td colspan="6" align="center">
          	<display:table name="siafaForm.lstSeguimiento" id="row" pagesize="100" class="EstiloFM" style="Width:750px; text-align: center;"
		       requestURI="seguimientoOperaciones.do">
			    <display:column title="Contrato" style="Width:100px; text-align: center;"  >
			    
			    <logic:equal name="siafaForm" property="mostrarCompleto" value='true'>
			    	<html:link href="/siafa/seguimiento/seguimientoOperaciones.do?op=consultaExp&idBitSeg=${row.idBitacoraSeguimiento}&idProsOper=${row.idProsOper}" >
						${row.numeroContrato}
					</html:link>
			    </logic:equal>
			    <logic:equal name="siafaForm" property="mostrarCompleto" value='false'>
			    	<html:link href="javascript:jsMuestraExp(${row.idProsOper});" >
						${row.numeroContrato}
					</html:link>
			    </logic:equal>
					
			    </display:column>
			    <display:column title="Nombre Cliente" style="Width:250px; text-align: center;"  >
			    
			    <logic:equal name="siafaForm" property="mostrarCompleto" value='true'>
			    	<html:link href="/siafa/seguimiento/seguimientoOperaciones.do?op=consultaExp&idBitSeg=${row.idBitacoraSeguimiento}&idProsOper=${row.idProsOper}" >
						${row.cliente}
					</html:link>
			    </logic:equal>
			    <logic:equal name="siafaForm" property="mostrarCompleto" value='false'>
			    	<html:link href="javascript:jsMuestraExp(${row.idProsOper});" >
						${row.cliente}
					</html:link>
			    </logic:equal>
			
			    </display:column>
			    <display:column title="Oficina" style="Width:100px; text-align: center;" >
						${row.oficina}
			    </display:column>
			    <display:column title="Estatus" style="Width:100px; text-align: center;"  >
			    	<a href="#" type="button" onclick="jsMostrarHistoria(${row.idProsOper})">${row.statusSeguimiento}</a>
			    </display:column>
			    <display:column title="Usuario" style="Width:250px; text-align: center;"  >
						${row.usuario}
			    </display:column>
			    <display:column property="fechaEstatus" title="Fecha Envio Correccion" style="Width:150px; text-align: center;"  format="{0,date,MM/dd/yyyy HH:mm:ss}"  >
					${row.fechaEstatus}
			    </display:column>
			    <logic:equal name="siafaForm" property="mostrarCompleto" value='true'>
				    <display:column title="Observaciones" style="Width:75px; text-align:center;"  >
						<img src="<%=request.getContextPath()%>/images/rojo.gif" onclick="jsObservaciones('${row.idProsOper}', '${row.idBitacoraSeguimiento}')">
				    </display:column>			    
			    </logic:equal>
			    
			    <logic:equal name="siafaForm" property="mostrarCompleto" value='true'>
				    <display:column title="Cerrar revision" style="Width:75px; text-align:center;"  >
						<img src="<%=request.getContextPath()%>/images/paloma.gif" onclick="jsFinalizar('${row.idProsOper}', '${row.idBitacoraSeguimiento}')">
				    </display:column>			    
			    </logic:equal>
			    <logic:notEqual name="siafaForm" property="mostrarCompleto" value='true'>
			    <display:column title="Enviar a Mesa" style="Width:75px; text-align:center;"  >
				    <html:radio property="radDevuelveOp" styleId="radDevuelveOp" value="0" 
				    onclick="jsEnviarAMesa('${row.idProsOper}', '${row.idBitacoraSeguimiento}')" />
			    </display:column>
			    
			    </logic:notEqual>
			</display:table>
          </td>
          </tr>
        </table>        
      </td>
    </tr>
    
    <tr>
    <td>
	    <table border="0" align="center">
	     <tr>
	     	<td class="datos">
	     		&nbsp;
	     	</td>
		   <td class=resalta>
		   <nested:write name="siafaForm" property="conteoOperaciones" />
		   </td>
	    </tr>
	    </table>
    </td>
    </tr>
    
    <tr>
    	<td>
    		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  		<tr height="25"><td colspan="1"></td></tr>            
		  		<tr height="25">
		  		<logic:equal name="siafaForm" property="mostrarCompleto" value='true'>
			  		<table width="700px" border="0" cellspacing="0" cellpadding="0" align="center">
						<tr>
							<td class="datos" align="left" width="150px">
								Archivo:
							</td>
							  
							<td align="left" width="500px" >
								<html:file property="archivoSeguimiento" styleId="archivoSeguimiento" size="50" styleClass="datosTxtEntrada" /> 
							</td>
							<td colspan="1" align="center" width="200px">
		            			<a href="#" type="button" class="boton" id="controlador" onclick="jsLoadXls('CargaXls')" >Cargar Archivo</a>
		            		</td>		
						</tr>
					</table>
		  		</logic:equal>
				<logic:equal name="siafaForm" property="mostrarCompleto" value='true'>
		  			<td colspan="1" align="center">
            			&nbsp;
            		</td>
		  		</logic:equal>            		
            	</tr>
            </table>
    	</td>
    </tr>
  </table>
  <html:hidden property="op" styleId="op"/>
  <html:hidden property="idProsOper" styleId="idProsOper"/>
  <html:hidden property="idBitSeg" styleId="idBitSeg"/>
  
<%--  <html:hidden property="pathReporte" styleId="pathReporte"/>--%>
<%--  <html:hidden property="nombreArchivoRepo" styleId="nombreArchivoRepo"/>--%>
</html:form>
</div>
</body>
</html>
