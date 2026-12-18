<%@ page import="finanmadrid.comun.dominio.Mensajes"%> 
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>
var pago1;
var pago2;

function jsSubmit(op){
	frmPagoProveedores.op.value = op;
  	if(op=='consulta' || op=='reporte'){
		  if(frmPagoProveedores.cboTipoReporte.value ==''){
			//SI ESTA VACIO, REGRESA
			  alert('Debe seleccionar un tipo de reporte');
			  return;
		  }
		  if(frmPagoProveedores.cboTipoReporte.value =='1'){
			//CONSULTA TRADICIONAL
			  frmPagoProveedores.op.value = 'consultaProveedor';
// 		  }
// 		  if(frmPagoProveedores.cboTipoReporte.value =='2' ||
// 				  frmPagoProveedores.cboTipoReporte.value =='11'||
// 					  frmPagoProveedores.cboTipoReporte.value =='12'||
// 					  frmPagoProveedores.cboTipoReporte.value =='13'||
// 					  frmPagoProveedores.cboTipoReporte.value =='14'){
		  }else{
			  //CONSULTA PARA ACCESORIOS
			  if(frmPagoProveedores.cboPeriodos != undefined)		  
				  if(frmPagoProveedores.cboPeriodos.value ==''){
					  //SI NO SELECCIONO PERIODO, NOTIFICA Y REGRESA
					  alert('Debe seleccionar un periodo');
					  return;
				  }else{//si selecciono un periodo, consulta para accesorios
					  if(op=='consulta')
					  	frmPagoProveedores.op.value = 'consultaAcc';  
				  }
		}
		if(op=='consulta'  ){
			mostrarMascara();
	  	}
		  
	}
	  

	
	  frmPagoProveedores.submit();
}

function jsEnviar(){
  	if(frmPagoProveedores.cboTipoReporte.value =='5'){
	  alert('Enviar no opera para localizador');
	  return;
 	}
	
	if(frmPagoProveedores.cboTipoReporte.value =='1'){
		if (frmPagoProveedores.radBanco[0].checked== true){
			pago3 = window.open("<%=request.getContextPath()%>/PagoProveedorCIBInterCsv.do","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
				
		}else{
			pago1 = window.open("<%=request.getContextPath()%>/PagoProveedorText.do","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
			pago2 = window.open("<%=request.getContextPath()%>/PagoProveedorInterText.do","","menubar=NO,resizable=YES,toolbar=YES,location=NO");			
		}

	}else{
		//pago1 = window.open("<%=request.getContextPath()%>/PagoProveedorText.do","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
		  pago2 = window.open("<%=request.getContextPath()%>/PagoProveedorInterText.do","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
	}
}

function jsCerrar(op1, op2){
	alert('Archivo BBVA generado correctamente');
	op1.close();
	alert('Archivo Interbancarios generado correctamente');
	op2.close();
}

function jsRptLocalizador(){

  if(frmPagoProveedores.cboTipoReporte.value !='5'){
	  alert('Debe seleccionar localizador');
	  return;

  }
  
  if(frmPagoProveedores.cboPeriodos.value == '' || frmPagoProveedores.cboPeriodos == null){
	  alert('Debe seleccionar un periodo');
	  return;
  }
	
  frmPagoProveedores.op.value = 'reporteLocalizador';
  frmPagoProveedores.submit();
}


</script>
</head>
<body  onload="iniciaMascara();" >
<html:form method="POST" action="/procesos/pagos/PagoProveedores">
		<div id="divMascara" style="width:100%; height:100%;position: absolute; top:0; left:0;text-align:center;opacity:0.5;filter:alpha(opacity=50); background-color: #000000;">
			<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<td valign="middle" align="center">
						<table border="0" cellpadding="0" cellspacing="0">
							<tr><td><img src="<%=request.getContextPath()%>/images/Ventana_procesando.gif"></td></tr>
							<tr><td align="left"><font class="textSub">Cargando página...</font></td></tr>
						</table>
					</td>
				</tr>
			</table>
		</div>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
  	<tr>
      <td align="center" class="TitPrinc"><bean:message key="PagoProv.tituloPrincipal"/></td>
  	</tr>
    <tr><td>&nbsp;</td></tr>
  	<tr>
  	<td>
  	<table width="100%" border="0" cellspacing="0"cellpadding="0" align="left">
			<tr>
				<td width="30%" >
					<table width="100%" border="0" cellspacing="0">
						<tr>
							<td class="datos" width="13%">tipo reportee</td>
							<td width="17%">
								<html:select property="cboTipoReporte"
									style="Width:180px;" onchange="jsSubmit('btnComision')"
									styleClass="datosTxtEntrada">
									<html:optionsCollection property="lstTipoReporte"
										label="nombre" value="valor" />
								</html:select>
							</td>
						</tr>
					</table>
				</td>
				

				<td width="70%">
					<logic:equal name="frmPagoProveedores" property="muestraProv" value="ACCES">
						<table width="100%" border="0" cellspacing="0"
							cellpadding="0" align="left">
							<tr>
								<td width="30%"> 
									<html:select property="cboPeriodos"
										style="Width:180px;" styleClass="datosTxtEntrada">
										<html:optionsCollection property="lstPeriodos"
											label="nombre" value="valor" />
									</html:select>
								</td>
								<td width="70%">
									<html:button property="btnReporte" value="Reporte" styleClass="boton" onclick="jsSubmit('reporte')"/>
									<logic:equal name="frmPagoProveedores" property="funcionalidadLocalizadorIndiv" value="true">
										<html:button property="btnReporte" value="Localizador" styleClass="boton" onclick="jsRptLocalizador()"/>
									</logic:equal>
								</td>
							</tr>
						</table>
					</logic:equal>
					<logic:equal name="frmPagoProveedores" property="muestraProv" value="PROV">
						<table width="100%" border="0" cellspacing="0"
							cellpadding="0" align="left">
							<tr>
	
								<td class="datos"><bean:message
										key="PagoProv.fecha_inicio" /></td>
								<td><html:text property="txtFechaInicio" size="13"
										readonly="true" styleClass="datosTxtEntrada" />&nbsp; <img
									src="<%=request.getContextPath()%>/media/images/calendar.gif"
									id="imgCalendarioInicio" border="0" /> <script
										type="text/javascript">
										Calendar
												.setup({
													inputField : "txtFechaInicio",
													ifFormat : "%d/%m/%Y",
													button : "imgCalendarioInicio"
												});
									</script></td>
	
								<td class="datos"><bean:message
										key="PagoProv.hora_inicio" /></td>
								<td><html:select property="cboHoraIni"
										style="Width:40px;" styleClass="datos">
										<html:optionsCollection property="lstHoraIni" label="nombre"
											value="valor" />
									</html:select> &nbsp;:&nbsp; <html:select property="cboMinIni"
										style="Width:40px;" styleClass="datos">
										<html:optionsCollection property="lstMinIni" label="nombre"
											value="valor" />
									</html:select></td>
	
								<td class="datos"><bean:message key="PagoProv.fecha_fin" /></td>
								<td><html:text property="txtFechaFin" size="13"
										readonly="true" styleClass="datosTxtEntrada" />&nbsp; <img
									src="<%=request.getContextPath()%>/media/images/calendar.gif"
									id="imgCalendarioFin" border="0" /> <script
										type="text/javascript">
										Calendar.setup({
											inputField : "txtFechaFin",
											ifFormat : "%d/%m/%Y",
											button : "imgCalendarioFin"
										});
									</script></td>
	
								<td class="datos"><bean:message key="PagoProv.hora_fin" /></td>
								<td><html:select property="cboHoraFin"
										style="Width:40px;" styleClass="datos">
										<html:optionsCollection property="lstHoraFin" label="nombre"
											value="valor" />
									</html:select> &nbsp;:&nbsp; <html:select property="cboMinFin"
										style="Width:40px;" styleClass="datos">
										<html:optionsCollection property="lstMinFin" label="nombre"
											value="valor" />
									</html:select></td>
							</tr>
						</table>
					</logic:equal>

					<logic:equal name="frmPagoProveedores" property="muestraProv" value="">
						<table width="100%" border="0" cellspacing="0"
							cellpadding="0" align="left">
							<tr>
								<td colspan="8"> &nbsp;
								</td>
							</tr>
						</table>
					</logic:equal>
				</td>
			</tr>
		</table></tr>
  	</td>
  	<tr>
  	<td>
	
  	</td>  	
  	</tr>
  <tr><td>&nbsp;</td></tr>
    <tr>
      <td>
	      <table width="50%" border="0" cellspacing="0"cellpadding="0" align="left">
		      <tr>
		      <td align="left">
		    	<html:button property="btnLimpiar" styleClass="boton" onclick="jsSubmit('limpiar')">
							<bean:message key="boton.limpiar"/>	
						</html:button>
		      </td>
		 	  <td align="left">
		      	<html:button property="btnConsultar" value="consultar" styleClass="boton"
	        	 onclick="jsSubmit('consulta')"/>
		      </td>
		       <td align="left">
		      	<html:button property="btnEnviar" value="enviar" styleClass="boton" onclick="jsEnviar()"/>
		      </td>
		      <td class="datos" align="left">
		      	Layout Cibanco 
				<html:radio property="radBanco" styleId="radBanco" 
					value="1" />
			  </td>
			  <td class="datos"  align="left">
				Layout Anterior
				<html:radio  property="radBanco" styleId="radBanco" 
					value="2"  />
			  </td> 		      
		 	  </tr>
	      </table>
      </td>

      
    </tr>
    <tr><td>&nbsp;</td></tr>  
    <tr>
      <td align="center">
        <table width="100%" border="0" cellspacing="0" cellpadding="0" >    			   
    	  <tr>
    	    <td>
    	     <display:table name="lstPagosResul" pagesize="10" id="row" class="EstiloFM"
			   requestURI="PagoProveedores.do" style="Width:960px; text-align: center;">
			    <display:column property="id.numeroContrato" title="No. Contrato"  style="Width:100px; text-align: center;"/>
				<display:column property="fechaActivacion" format="{0,date,dd/MM/yyyy}" title="Fecha"
				 style="Width:80px; text-align: center;" />
				<display:column property="proveedor" title="Proveedor"  style="Width:300px; text-align: left;"/>
				<display:column property="cliente" title="Cliente"  style="Width:300px; text-align: left;"/>
				<display:column property="destino" title="Destino"  style="Width:100px; text-align: center;"/>				
				<display:column property="monto" decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" title="Monto"
				 style="Width:80px; text-align: right;" />				
			  </display:table>
    		</td>
    	  </tr>

    	</table>
      </td>
    </tr>  
  </table>
  <html:hidden property="op"/>  
  <html:hidden property="contrato"/>
  <html:hidden property="muestraProv"/> 

</html:form>
</body>
</html>
