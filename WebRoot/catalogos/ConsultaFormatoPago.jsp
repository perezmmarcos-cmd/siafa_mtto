<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>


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

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

<script>

function jsLinkPr(idProsOper){
	window.open("<%=request.getContextPath()%>/PrAutorizacionesAction.do?op=prConsulta&idProsOper="+idProsOper,"", "width=500, height=300, toolbar=no, scrollbars=yes");
	
}
function jsLinkReestructura(idProsOper){
		var surl = "<%=request.getContextPath()%>";
		surl += "/ReestructuraCobranzaAction.do";
		window.open(surl+"?solicitudNuevo="+idProsOper,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=800,height=700");

}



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

function jsCargar(op,idProsOper){
	siafaForm.idProsOper.value = idProsOper;
	if(op == "Enviar"){
		if(confirm("¿Estás seguro de enviar la solicitud a Tesorería?") == true){
			
			jsSubmit(op);
		
		}else{
			return false;
		}
	}else{
		jsSubmit(op);
	}
}

function jsActualizar(op){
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

function jsRegresar(idProsOper){
	siafaForm.op.value = "Regresar";
	siafaForm.idProsOper.value = idProsOper;
	uri = '<%=request.getContextPath()%>/catalogos/consultaFormatoPago.do?op=' + 'Regresar' + '&idProsOper=' + idProsOper;
	linkTreeRegresar(uri);
	windRegresar.show().focus();
}

function jsMostrar(idProsOper){
	siafaForm.op.value = "Mostrar";
	siafaForm.idProsOper.value = idProsOper;
	uri = '<%=request.getContextPath()%>/catalogos/consultaFormatoPago.do?op=' + 'Mostrar' + '&idProsOper=' + idProsOper;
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
               windMostrar.hide();
               jsReFresh();
                }
            }
            ]
	});
}

function jsReFresh(){
	siafaForm.op.value = "Consultar";
	//document.getElementById("").value = "";
	location.reload(true);
}

function jsDescarga(){
        /*alert(
    	"<%=request.getContextPath()%>/mdoProcesos/cobros/download.jsp?path=" +
      document.getElementById("pathReporte").value +
    "&file=" +
    document.getElementById("nombreArchivoRepo").value
    	);*/
    	
    document.location="<%=request.getContextPath()%>/mdoProcesos/cobros/download.jsp?path=" +
     document.getElementById("pathReporte").value+
    "&file=" +
    document.getElementById("nombreArchivoRepo").value;
    alert("descarga");
}
</script>
</head>

	<logic:equal name="siafaForm" property="generaArchivo"  value="false">
		<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	</logic:equal>
											
	<logic:equal name="siafaForm" property="generaArchivo"  value="true">
		<body onLoad='iniciaMascara();jsDescarga();' onKeyDown="javascript:jsVerificarF5()">
	</logic:equal>
<botonTag:maskDiv/>

<div id="divBody">
<html:form method="POST" action="/catalogos/consultaFormatoPago" >
<div style="visibility:hidden;" id="ventana"></div>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
            <td class="TitPrinc" align="center"><bean:message key="operacionespendientes.titulo"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
		  <tr>
		  <td class="LabelRed" align="center">
		  <nested:write name="siafaForm" property="mensajePr"  />
		  </td>
          </tr>
        </table>
  	  </td>
  	</tr>
  	
  </table>
  <br>
  <table width="25%" align="center" border="0" cellspacing="0" cellpadding="0">
  	<tr height="25">
		<td class="datos" align="right">Oficina: </td>
		<td>
			<html:select property="cboOficina" styleId="cboOficina" styleClass="input-upper">
				<html:optionsCollection property="lstOficina" label="descripcion" value="id.idNivel1"  />
			</html:select>
		</td>
		<td align="center">
			<center><a href="#" type="button" class="boton" id="controlador" onclick="jsConsultar('Oficina')" >Consultar</a></center>
		</td>
	</tr>
  </table>  
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
	  <td>
	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr height="25"><td colspan="6"></td></tr>
		  <tr height="25">
          <td colspan="6" align="center">
          	<display:table name="siafaForm.lstSeguimiento" id="row" pagesize="20" class="EstiloFM" style="Width:750px; text-align: center;"
		       requestURI="consultaFormatoPago.do">
			    <display:column title="Contrato" style="Width:100px; text-align: center;"  >
					<html:link href="/siafa/catalogos/consultaFormatoPago.do?op=DetalleOp&idProsOper=${row.idProsOper}" >
						${row.numeroContrato}
					</html:link>
			    </display:column>
			    <display:column title="Nombre Cliente" style="Width:250px; text-align: center;"  >
					<html:link href="/siafa/catalogos/consultaFormatoPago.do?op=DetalleOp&idProsOper=${row.idProsOper}" >
						${row.cliente}
					</html:link>
			    </display:column>
			    <display:column title="Oficina" style="Width:100px; text-align: center;" >
						${row.oficina}
			    </display:column>
			    <display:column title="Estatus" style="Width:100px; text-align: center;"  >
			    		${row.statusSeguimiento}
			    </display:column>
			    <display:column title="Usuario" style="Width:250px; text-align: center;"  >
						${row.usuario}
			    </display:column>
			    <display:column property="fechaEstatus" title="Fecha Envio Correccion" style="Width:150px; text-align: center;"  format="{0,date,MM/dd/yyyy HH:mm:ss}"  >
					${row.fechaEstatus}
			    </display:column>
			</display:table>
          </td>
          </tr>
		  <tr height="25">
            <td colspan="6" align="center">
		      <display:table name="siafaForm.lstConsultaUsuarios" id="row" pagesize="20" class="EstiloFM" style="Width:750px; text-align: center;"
		       requestURI="consultaFormatoPago.do">
			    <display:column title="Número de Contrato" style="Width:100px; text-align: center;"  >
					<html:link href="/siafa/catalogos/consultaFormatoPago.do?op=DetalleOp&idProsOper=${row.idProsOper}" >
						${row.contrato}
					</html:link>
			    </display:column>
			    <display:column title="Nombre Cliente" style="Width:250px; text-align: center;"  >
					<html:link href="/siafa/catalogos/consultaFormatoPago.do?op=DetalleOp&idProsOper=${row.idProsOper}" >
						${row.nombreCliente}
					</html:link>
			    </display:column>
			    <display:column title="Formato" style="Width:75px; text-align:center;"  >
					<img src="<%=request.getContextPath()%>/images/xls.gif" onclick="jsCargar('Excel',${row.idProsOper})">
			    </display:column>
			    <logic:equal name="siafaForm" property="verPerfil" value="MOSTRAR_COLUMNAS">
				    <display:column title="Enviar" style="Width:75px; text-align:center;"  >
						<img src="<%=request.getContextPath()%>/images/ok.gif" onclick="jsCargar('Enviar',${row.idProsOper})">
				    </display:column>
				    <display:column title="Regresar" style="Width:75px; text-align:center;"  >
						<img src="<%=request.getContextPath()%>/images/verde.gif" onclick="jsRegresar(${row.idProsOper})">
				    </display:column>
			    </logic:equal>
			    <display:column title="Usuario" style="Width:250px; text-align: center;"  >
						${row.usuario}
			    </display:column>
			    <display:column property="fechaFormatopago" title="Fecha Envío" style="Width:150px; text-align: center;"  format="{0,date,MM/dd/yyyy HH:mm:ss}"  >
					<html:link href="/siafa/consultas/ConsultaD.do?idProsOper=${row.idProsOper}" >
						${row.fechaFormatopago}
					</html:link>
			    </display:column>
			    <display:column title="Oficina" style="Width:100px; text-align: center;" >
						${row.oficina}
			    </display:column>
			    <logic:equal name="siafaForm" property="verPerfil" value="NO_MOSTRAR_COLUMNAS">
			    <display:column title="Estatus" style="Width:100px; text-align: center;"  >
					<a href="#" type="button" onclick="jsMostrar(${row.idProsOper})">${row.estatusFormatoPago}</a>
			    </display:column>
			    </logic:equal>
			    
			    <logic:equal name="siafaForm" property="mostrarAsesor" value="ACTIVO">
			    <display:column title="Seguimiento" style="Width:100px; text-align: center;"  >
			    	<c:if test="${row.rechazo == '1'}" >
						<img src="<%=request.getContextPath()%>/images/process.png" onclick="jsMostrar(${row.idProsOper})">
					</c:if>
			    </display:column>				    
			    </logic:equal>
			       
			    <logic:equal name="siafaForm" property="verPerfil" value="MOSTRAR_COLUMNAS">
			    </logic:equal>
			    <display:column title="Reestructura" style="Width:100px; text-align: center;">
			    		<c:if test="${row.idReestructura != null}" >
						<img src="<%=request.getContextPath()%>/images/process.png" onclick="jsLinkReestructura(${row.idProsOper})">
						 </c:if>
			    </display:column>			    
			    
			    <logic:equal name="siafaForm" property="verPerfil" value="MOSTRAR_COLUMNAS">
			    <display:column title="PR" style="Width:100px; text-align: center;"  >
						<img src="<%=request.getContextPath()%>/images/process.png" onclick="jsLinkPr(${row.idProsOper})">
			    </display:column>
			    </logic:equal>

			    <logic:equal name="siafaForm" property="verPerfil" value="MOSTRAR_COLUMNAS">
			    <display:column title="PucBuc" style="Width:100px; text-align: center;"  >
						${row.idPuc}
			    </display:column>
			    </logic:equal>
			    <logic:equal name="siafaForm" property="verPerfil" value="MOSTRAR_COLUMNAS">
			    <display:column title="Biometria" style="Width:100px; text-align: center;"  >
						${row.biometriaDato}
			    </display:column>
			    </logic:equal>
			    
			    <logic:equal name="siafaForm" property="mostrarRepetitivos"  value="ACTIVO">
			    
				    <logic:equal name="siafaForm" property="verPerfil" value="MOSTRAR_COLUMNAS">
				    <display:column title="Repetitivo" style="Width:100px; text-align: center;"  >
							${row.repetitivo}
				    </display:column>
				    </logic:equal>
				    <logic:equal name="siafaForm" property="verPerfil" value="MOSTRAR_COLUMNAS">
				    <display:column title="Buen Perfil" style="Width:100px; text-align: center;"  >
							${row.buenPerfil}
				    </display:column>
				    </logic:equal>
			    
			    </logic:equal>
			    
              </display:table>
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
            		<td colspan="1" align="center">
            			<a href="#" type="button" class="boton" id="controlador" onclick="jsActualizar('Actualizar')" >Actualizar</a>
            		</td>
            		
                <logic:equal name="siafaForm" property="mostrarBotonSeg" value='true'>
					<td colspan="1" align="center">
            			<a href="#" type="button" class="boton" id="controlador" onclick="jsActualizar('Seguimiento')" >Seguimiento</a>
            		</td>
			    </logic:equal>
                <logic:equal name="siafaForm" property="mostrarBotonSeg" value='false'>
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
  <html:hidden property="pathReporte" styleId="pathReporte"/>
  <html:hidden property="nombreArchivoRepo" styleId="nombreArchivoRepo"/>
</html:form>
</div>
</body>
</html>
