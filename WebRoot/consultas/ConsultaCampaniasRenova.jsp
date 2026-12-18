<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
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
  	frmConsultaCampania.op.value = op;
  	frmConsultaCampania.submit();  
}
function jsLimpiar(){
	frmConsultaCampania.op.value = 'Limpiar';	
	frmConsultaCampania.submit();  
}

var uri;
var windRegresar;
var windMostrar;
												 
function jsMostrar(detNombre,
                   detContrato,
                   detTipoPoliza,
                   detPolizaActual,
                   detPolizaAnterior,
                   detInicioVig,
                   detFinVig,
                   detMensualidadAnt,
                   detMensualidadNueva,
                   idContactado,
				   idTipoContacto,
				   idEstatusSeguimiento,
				   idMotivoRechazo,
				   detObservaciones,
				   detEmailOriginal,
				   detEmailSeguimiento,
				   idPoliza,
				   urlEmision,
				   idOper
					){
	frmConsultaCampania.op.value = "Editar";
	
	uri = '<%=request.getContextPath()%>/ConsultaCampaniaSeguros.do?op=' + 'Editar' + 
<%--			'&detPolizaNueva=' + poliza+--%>
			'&detNombre='+ detNombre+
			'&detContrato=' + detContrato + 
			'&detTipoPoliza=' + detTipoPoliza +
			'&detPolizaActual=' + detPolizaActual +
			'&detPolizaAnterior=' + detPolizaAnterior +
			'&detInicioVig=' + detInicioVig +
			'&detFinVig=' + detFinVig +
			'&detMensualidadAnt=' + detMensualidadAnt +
			'&detMensualidadNueva=' + detMensualidadNueva+
			'&idContactado=' + idContactado+
			'&idTipoContacto=' + idTipoContacto+
			'&idEstatusSeguimiento=' + idEstatusSeguimiento+
			'&idMotivoRechazo=' + idMotivoRechazo+
 		    '&detObservaciones=' + detObservaciones+
			'&detEmailOriginal=' + detEmailOriginal +
			'&detEmailSeguimiento=' + detEmailSeguimiento+ 
			'&idPoliza=' + idPoliza+
			'&urlPoliza=' + urlEmision+
			'&idOper=' + idOper;

	linkTreeMostrar(uri);
	windMostrar.show().focus();	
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

function generateWinMostrar(url){
	return new Ext.Window({
           applyTo     : 'ventana',
            layout      : 'fit',
            width       : 1100,
            height      : 450,
            y			: 10,
            closable	: false,
            closeAction: 'hide',
            plain       : true,
            modal		: true,
            draggable	: false,
            expandOnShow  : true,
            html: '<iFrame src="'+url+'" name="windMostrar" id="windMostrar"   style="width: 1100px; height: 450px;" frameborder="10"></iFrame>',
            buttons: [{
               text     : 'Cerrar',
               handler  : function(){
               windMostrar.hide();
               //jsReFresh();
               jsCerrar();
                }
            }
            ]
	});
}
function jsCerrar(){
	frmConsultaCampania.op.value = "init";
	frmConsultaCampania.submit();
}
function jsReFresh(){
	frmConsultaCampania.op.value = "Consultar";
	location.reload(true);
}
function jsLimpiaFisica(){
	frmConsultaCampania.materno.value = "";
	frmConsultaCampania.paterno.value = "";
	frmConsultaCampania.nombre.value = "";
}
function jsLimpiaMoral(){
	frmConsultaCampania.razonSocial.value="";
}
//function jsLoad(){
//	if(frmConsultaCampania.msg.value !=''){
//		alert(frmConsultaCampania.msg.value);	
//	}
//}
</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">


<div id="divBody">
<html:form method="POST" action="/ConsultaCampaniaSeguros" >
<div style="visibility:hidden;" id="ventana">
</div>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
            <td class="TitPrinc" align="center"><bean:message key="consultaCampania.titulo"/></td>
          </tr>
          <tr>
			<td class="LabelRed" align="center" height="20">
				<DIV id="Msjs">
					
				</DIV>
			</td>
		</tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <br>

  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td>
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr height="25">
					<td colspan="6">
						<bean:write name="frmConsultaCampania" property="msg" />
					</td>
				</tr>
			</table>
		</td>
	</tr>
    <tr>
    	<td>
			<table align="center" width="80%" border="0" cellspacing="0"
				cellpadding="0" >
				<tr>
					<td width="10%" class="datosEtiqueta" align="right">
						<bean:message key="menuCriteriosConsulta.contrato" />:&nbsp;&nbsp;
					</td>
					<td  width="15%" >
						<html:text name="frmConsultaCampania" property="contrato"
							styleId="contrato" styleClass="datosTxtEntrada" />
					</td>
					<td width="10%" class="datosEtiqueta" align="right">
						<bean:message key="menuCriteriosConsulta.rfc" />:&nbsp;&nbsp;
					</td>
					<td width="20%" >
						<html:text name="frmConsultaCampania" property="rfc" styleId="rfc"
							onkeypress="keyPressStr2(1);" styleClass="datosTxtEntrada" />
					</td>
					<td width="12%" class="datosEtiqueta" align="right"> 
						<bean:message key="label.razon.social" />:&nbsp;&nbsp;
					<td width="20%">
						<html:text size="35" name="frmConsultaCampania" property="razonSocial" styleId="razonSocial" onchange="jsLimpiaFisica()"
										onkeypress="keyPressStr2(1);" styleClass="datosTxtEntrada" /> 
					</td>
				</tr>
				<tr>
					<td width="10%" class="datosEtiqueta">
						<bean:message key="menuCriteriosConsulta.nombre" />:&nbsp;&nbsp;
					</td>
					<td width="10%" >
						<html:text name="frmConsultaCampania" property="nombre" styleId="nombre" onchange="jsLimpiaMoral()"
						onkeypress="keyPressStr2(1);" styleClass="datosTxtEntrada" />
					</td>
	
					<td width="10%" class="datosEtiqueta">
						<bean:message key="menuCriteriosConsulta.paterno" />:&nbsp;&nbsp;
					</td>
					<td width="10%" >
						<html:text name="frmConsultaCampania" property="paterno" 	styleId="paterno" onchange="jsLimpiaMoral()"
							onkeypress="keyPressStr2(1);" styleClass="datosTxtEntrada" />
					</td>
					<td width="12%" class="datosEtiqueta">
						<bean:message key="menuCriteriosConsulta.materno" />:&nbsp;&nbsp;
					</td>
					<td width="10%" >
						<html:text name="frmConsultaCampania" property="materno" styleId="materno" onchange="jsLimpiaMoral()"
							onkeypress="keyPressStr2(1);"	 styleClass="datosTxtEntrada" />
					</td>
				</tr>
				
				<tr>
					<td colspan="6">&nbsp;</td>
				</tr>
				<tr>
					<td align="center" width="10%" >
						<a href="#" type="button" class="boton" id="btnBuscar"
							onclick="javascript:jsSubmit('Consultar')">Consultar</a>&nbsp;
					</td>
					<td align="center" width="10%" >
						<a href="#" type="button" class="boton" id="btnBuscar"
							onclick="javascript:jsSubmit('Limpiar')">Limpiar</a>&nbsp;
					</td>
				</tr>
			</table>
		</td>
	</tr>
  	  	 
</table>
<table width="225%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
	  <td>
	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr height="25"><td colspan="6"></td></tr>            
		  <tr height="25">
            <td colspan="6" align="center">
		      <display:table name="frmConsultaCampania.lstRenovaciones"  id="row" pagesize="15" class="Width:10000px; font-size:8px;" style="text-align: center;"
		       requestURI="ConsultaCampaniaSeguros.do">
	       		
			    <display:column title="Número de Contrato" style=" Width:90px;text-align: center;"  >
					<a href="javaScript:jsMostrar('${row.nombreCompleto}',
												 '${row.contrato}',
												 '${row.tipoPoliza}',
												 '${row.numPolizaNueva}',
												 '${row.numPolizaAnt}',
												 '${row.fechaInicioVigencia}',
												 '${row.fechaFinVigencia}',
												 '${row.mensualidadAnterior}',
												 '${row.mensualidadNueva}',
												 '${row.idContactado}',
												 '${row.idTipoContacto}',
												 '${row.idEstatusSeguimiento}',
												 '${row.idMotivoRechazo}',	 
												 '${row.observaciones}',
				   								 '${row.correo}', 
				   								 '${row.correoSeguimiento}',
				   								 '${row.idPoliza}',
				   								 '${row.urlEmision}',
				   								 '${row.idOper}'
												 )"> ${row.contrato} </a>
			    </display:column>
			    <display:column title="Poliza Nueva" style="Width:90px; text-align: center;"  >
					${row.numPolizaNueva}
			    </display:column>
			    <display:column title="Prima Neta" style="Width:80px; text-align: center;"  >
					${row.primaNeta}
			    </display:column>
			    <display:column title="Derecho" style="Width:80px;  text-align: center;"  >
					${row.derechoPoliza}
			    </display:column>
			    <display:column title="Iva" style="Width:65px;  text-align: center;"  >
					${row.iva}
			    </display:column>
			    <display:column title="Prima Total" style="Width:80px;  text-align: center;"  >
					${row.primaTotal}
			    </display:column>
			    <display:column title="Aseguradora" style="Width:85px; text-align: center;"  >
					${row.aseguradora}
			    </display:column>
			    <display:column  title="Inicio Vigencia" style="Width:70px; text-align: center;"  >
					${row.fechaInicioVigencia}
			    </display:column>
			    <display:column title="Fin Vigencia" style="Width:70px; text-align: center;"  >
					${row.fechaFinVigencia}
			    </display:column>
			    <display:column title="Poliza Anterior" style="Width:70px;  text-align: center;"  >
					${row.numPolizaAnt}
			    </display:column>
			    <display:column title="Plazo Total" style="Width:40px; text-align: center;"  >
					${row.plazoTotal}
			    </display:column>
			    <display:column title="Plazo Remanente" style="Width:40px; text-align: center;"  >
					${row.plazoRemanente}
			    </display:column>
			    <display:column title="Fecha Inicial" style="Width:70px; text-align: center;"  >
					${row.fechaInicialCredito}
			    </display:column>
			    <display:column title="Fecha Final" style="Width:70px; text-align: center;"  >
					${row.fechaFinalCredito}
			    </display:column>
			    <display:column title="mensualidad Anterior" style="Width:85px; text-align: center;"  >
					${row.mensualidadAnterior}
			    </display:column>
			    <display:column title="mensualidad Nueva" style="Width:85px; text-align: center;"  >
					${row.mensualidadNueva}
			    </display:column>
			    <display:column title="Nombre Completo" style="Width:190px;text-align: center;"  >
					${row.nombreCompleto}
			    </display:column>
			    <display:column title="Calle" style="Width:150px;text-align: center;"  >
					${row.calle}
			    </display:column>
			    
			    <display:column title="Colonia" style="Width:100px; text-align: center;"  >
					${row.colonia}
			    </display:column>
			    <display:column title="cp" style="Width:40px;text-align: center;"  >
					${row.cp}
			    </display:column>
			    <display:column title="Poblacion" style="Width:120px;text-align: center;"  >
					${row.poblacion}
			    </display:column>
			    <display:column title="Estado" style="Width:180px;text-align: center;"  >
					${row.estado}
			    </display:column>
			    <display:column title="Marca" style=" Width:120px; text-align: center;"  >
					${row.marca}
			    </display:column>
			    <display:column title="Tipo" style="Width:90px;text-align: center;"  >
					${row.tipo}
			    </display:column>
			    <display:column title="Subtipo" style="Width:180px;text-align: center;"  >
					${row.subTipo}
			    </display:column>
			    <display:column title="Modelo" style="Width:50px;text-align: center;"  >
					${row.modelo}
			    </display:column>
			    <display:column title="Serie" style="Width:100px;text-align: center;"  >
					${row.serie}
			    </display:column>
			    
			    <display:column title="Telefono Casa" style="Width:80px;text-align: center;"  >
					${row.telCasa}
			    </display:column>			 
			    <display:column title="Telefono Oficina" style="Width:80px; text-align: center;"  >
					${row.telOficina}
			    </display:column>			 
			    <display:column title="Telefono Celular" style=" Width:80px;text-align: center;"  >
					${row.telCelular}
			    </display:column>	
			    <display:column title="correo" style="Width:100px; text-align: center;"  >
					${row.correo}
			    </display:column>				 			    
              </display:table>
            </td>
          </tr>
        </table>        
      </td>
    </tr>
    <tr>
    	<td>&nbsp;
    	</td>
    </tr>
  </table>
<%--  <html:hidden property="fecha_generacion" />--%>
  <html:hidden property="op" styleId="op"/>
  	<html:hidden property="detPolizaNueva" styleId="detPolizaNueva"/>
</html:form>
</div>
</body>
</html>
