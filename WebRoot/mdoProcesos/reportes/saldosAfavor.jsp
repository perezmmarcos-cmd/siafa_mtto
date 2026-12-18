<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<head>
<title><bean:message key="general.titulo"/></title>

<script>

  function jsVerificaTipo(){
    jsHabilita(true);
    if (document.siafaForm.tipoCuenta.value == '2'){
      posicionaCombo(document.siafaForm.bancos,2);
      Habilitacombo(document.siafaForm.bancos,false);
      jsCuenta(true);
      Habilitatexto(document.siafaForm.txtCuenta17,false);
      Habilitatexto(document.siafaForm.txtCuenta18,false);
      Habilitatexto(document.siafaForm.txtValCuenta17,false);
      Habilitatexto(document.siafaForm.txtValCuenta18,false);
    }
    else {
      jsCuenta(true);
      document.siafaForm.bancos.value = "";
      Habilitacombo(document.siafaForm.bancos,true);
      Habilitatexto(document.siafaForm.txtCuenta1,false);
      Habilitatexto(document.siafaForm.txtCuenta2,false);
      Habilitatexto(document.siafaForm.txtCuenta3,false);
      Habilitatexto(document.siafaForm.txtValCuenta1,false);
      Habilitatexto(document.siafaForm.txtValCuenta2,false);
      Habilitatexto(document.siafaForm.txtValCuenta3,false);
    }
  }


  function jsIdeBco(banco){
  	if(banco.options[banco.selectedIndex].value == "")
  		return;
  	 document.getElementById("subOp").value="preBan";
  	 document.getElementById("op").value="consultar";
  	 document.forms[0].submit();
  }
  

function jsVerificarF5(){
	var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
	}
}


 function jsDocumentum(idProsOper){
	document.getElementById('idProsOper').value=idProsOper;
	
	var surl = "<%=request.getContextPath()%>";
	surl += "/consultas/ConsultaDocum.do";
	window.open(surl+"?idProsOper="+document.getElementById('idProsOper').value,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=1300,height=700");
 }

 	
 
	function jsConsultar(){
		
		if(
		document.getElementById("txtContrato").value=="" &&
		document.getElementById("txtNombre").value=="" &&
		document.getElementById("txtPaterno").value=="" &&
		document.getElementById("txtMaterno").value=="" &&
		document.getElementById("comboPropietario").value=="" &&
		document.getElementById("comboEstatus").value=="" &&
		document.getElementById("comboPeriodoLiquidacion").value=="" &&
		document.getElementById("fechaInicio").value=="" &&
		document.getElementById("fechaFinal").value==""
		){
			alert("Tienes que seleccionar algun opción");
		}else{
			document.getElementById("op").value="consultar";
			document.getElementById("subOp").value="cargarSaldosFavor";
			document.getElementById("txtContrato").value;
			document.getElementById("txtNombre").value;
			document.getElementById("txtPaterno").value;
			document.getElementById("txtMaterno").value;
			document.getElementById("comboPropietario").value;
			document.getElementById("comboEstatus").value;
			document.getElementById("comboPeriodoLiquidacion").value;
			document.getElementById("fechaInicio").value;
			document.getElementById("fechaFinal").value;
			mostrarMascara();
			document.forms[0].submit();
		}
		
		
	}

	function jsGenerarXLS(){
		document.getElementById("op").value="generarArchivo";
		document.getElementById("subOp").value="generarXls";
		document.getElementById("txtContrato").value;
		document.getElementById("txtNombre").value;
		document.getElementById("txtPaterno").value;
		document.getElementById("txtMaterno").value;
		document.getElementById("comboPropietario").value;
		document.getElementById("comboEstatus").value;
		document.getElementById("comboPeriodoLiquidacion").value;
		document.getElementById("fechaInicio").value;
		document.getElementById("fechaFinal").value;
		
		document.forms[0].submit();

	}

	function jsLimpiar(){
		document.getElementById("txtContrato").value = "";
		document.getElementById("txtNombre").value = "";
		document.getElementById("txtPaterno").value = "";
		document.getElementById("txtMaterno").value = "";
		document.getElementById("comboPropietario").value = "";
		document.getElementById("comboEstatus").value = "";
		document.getElementById("comboPeriodoLiquidacion").value = "";
		document.getElementById("fechaInicio").value = "";
		document.getElementById("fechaFinal").value = "";
		document.getElementById("op").value="obtenerDatosInicilizacionPantalla";
		mostrarMascara();
		document.forms[0].submit();

	}

	
	function jsLimpiarPago(){
		document.getElementById("txtContratoPago").value = "";
		document.getElementById("txtNombrePago").value = "";
		document.getElementById("txtPaternoPago").value = "";
		document.getElementById("txtMaternoPago").value = "";
		document.getElementById("comboPropietarioPago").value = "";
		document.getElementById("comboPeriodoLiquidacionPago").value = "";
		document.getElementById("fechaInicioPago").value = "";
		document.getElementById("fechaFinalPago").value = "";
		
		document.getElementById("cboHoraIni").value = "";
		document.getElementById("cboMinIni").value = "";
		document.getElementById("cboHoraFin").value = "";
		document.getElementById("cboMinFin").value = "";
		document.getElementById("comboEstatus").value = "";
		document.getElementById("op").value="obtenerDatosInicilizacionPantalla";
		mostrarMascara();
		document.forms[0].submit();
	}
	
	
function jsCargar(idSaldosDevolucion){
	document.getElementById("op").value="consultar";
	document.getElementById("subOp").value="cargarCatalogo";
	document.getElementById("idSaldosDevolucion").value=idSaldosDevolucion;
	mostrarMascara();
	document.forms[0].submit();
	
}	
	
	function jsCatalogo(){
		var parametrosBanco='<%=request.getContextPath()%>/saldosAfavorCatalogoAction.do?op=consultar';
	    window.open(parametrosBanco,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=1200,height=500");
	}


	function jsConsultarPago(){
	
		if(
		document.getElementById("txtContratoPago").value == "" &&
		document.getElementById("txtNombrePago").value == "" &&
		document.getElementById("txtPaternoPago").value == "" &&
		document.getElementById("txtMaternoPago").value == "" &&
		document.getElementById("comboPropietarioPago").value == "" &&
		document.getElementById("comboPeriodoLiquidacionPago").value == "" &&
		document.getElementById("fechaInicioPago").value == "" &&
		document.getElementById("fechaFinalPago").value == ""
		){
			alert("Ingresa Información en los campos de texto");		
		}else{
			document.getElementById("op").value="consultar";
			document.getElementById("subOp").value="consultarPago";
			document.getElementById("txtContratoPago").value;
			document.getElementById("txtNombrePago").value;
			document.getElementById("txtPaternoPago").value;
			document.getElementById("txtMaternoPago").value;
			document.getElementById("comboPropietarioPago").value;
			document.getElementById("comboPeriodoLiquidacionPago").value;
			document.getElementById("fechaInicioPago").value;
			document.getElementById("fechaFinalPago").value;
			mostrarMascara();
			document.forms[0].submit();
		}
	
	}
	
	function jsGenerarXlsPago(){
		document.getElementById("op").value="generarArchivo";
		document.getElementById("subOp").value="generarXlsPago";
		document.getElementById("txtContratoPago").value;
		document.getElementById("txtNombrePago").value;
		document.getElementById("txtPaternoPago").value;
		document.getElementById("txtMaternoPago").value;
		document.getElementById("comboPropietarioPago").value;
		document.getElementById("comboPeriodoLiquidacionPago").value;
		document.getElementById("fechaInicioPago").value;
		document.getElementById("fechaFinalPago").value;
		document.forms[0].submit();
	
	}

	function jsGenerarTxtLayout(){
		document.getElementById("op").value="generarArchivo";
		document.getElementById("subOp").value="generarTxtLayout";
		document.getElementById("txtContratoPago").value;
		document.getElementById("txtNombrePago").value;
		document.getElementById("txtPaternoPago").value;
		document.getElementById("txtMaternoPago").value;
		document.getElementById("comboPropietarioPago").value;
		document.getElementById("comboPeriodoLiquidacionPago").value;
		document.getElementById("fechaInicioPago").value;
		document.getElementById("fechaFinalPago").value;
		document.getElementById("cboHoraIni").value;
		document.getElementById("cboMinIni").value;
		document.getElementById("cboHoraFin").value;
		document.getElementById("cboMinFin").value;
		mostrarMascara();
		document.forms[0].submit();
	}
	

	
		
	function jsEditarCuenta(idSaldosDevolucion,idProsOper){
		var surl = "<%=request.getContextPath()%>";
		surl += "/saldosAfavorCatalogoAction.do";
		window.open(surl+"?op="+"consultar&subOp=cargarCatalogo&idSaldosDevolucion="+idSaldosDevolucion+"&idProsOper="+idProsOper,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=1400,height=400");
	}	
	
	
  function jsCambioEstatus(idSaldosDevolucion,idProsOper){
	  if(!confirm("confirma el cambio de estatus?" )){
				return;
			}
	document.getElementById("op").value="guardar";
	document.getElementById("subOp").value="cambioEstatus";
	document.getElementById("idProsOper").value=idProsOper;
	document.getElementById("idSaldosDevolucion").value=idSaldosDevolucion;
	
	mostrarMascara();
	document.forms[0].submit();
 }
	
  function jsCambioEstatusRevision(idSaldosDevolucion,idProsOper){
	  if(!confirm("confirma el cambio de estatus?" )){
				return;
			}
	document.getElementById("op").value="guardar";
	document.getElementById("subOp").value="cambioEstatusRevision";
	document.getElementById("idProsOper").value=idProsOper;
	document.getElementById("idSaldosDevolucion").value=idSaldosDevolucion;
	mostrarMascara();
	document.forms[0].submit();
 }

  
    var windSaldosAFavor;
	var uri;
  
  function jsObservacion(idSaldosDevolucion,idProsOper){
	  	
	    uri='saldosAfavorObservacionAction.do?op=obtenerDatosInicilizacionPantalla&idSaldosDevolucion='+idSaldosDevolucion;
    	linkTreeSaldosAFavor(uri);
		windSaldosAFavor.show().focus();

  }
  
  
  	function linkTreeSaldosAFavor(uri){
		if(!windSaldosAFavor){
			windSaldosAFavor=generateWinSaldosAFavor(uri);
		}
		else if(windSaldosAFavor){
			var iframe = Ext.get('windPreguntasSesionVentanaAdmin');				  		 	
	            iframe.dom.src =uri;
		}
	}
  
  
  	function generateWinSaldosAFavor(url){
    	return new Ext.Window({
               applyTo     : 'ventanaSaldos',
                layout      : 'fit',
                width       : 900,
                height      : 350,
                y			: 10,
                closable	: true,
                closeAction: 'hide',
                plain       : true,
                modal		: true,
                draggable	: false,
                expandOnShow  : true,
                html: '<iFrame src="'+url+'" name="windSaldosAFavor" id="windSaldosAFavor"   style="width: 900px; height: 350px;" frameborder="10"></iFrame>',
                buttons: [{
                   text     : 'Cerrar',
                   handler  : function(){
                   windSaldosAFavor.hide();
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
  	
  	
	function jsEliminar(idSaldosDevolucion, idProsOper){
	  	document.getElementById("op").value="eliminar";
		document.getElementById("idProsOper").value=idProsOper;
		document.getElementById("idSaldosDevolucion").value=idSaldosDevolucion;
		mostrarMascara();
		document.forms[0].submit();
	}
	
	
</script>
</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/saldosAfavorAction">
<div style="visibility:hidden;" id="ventanaSaldos"></div>
		
<table align="center" border="0">


	<logic:equal name="siafaForm" property="tesoreriaAdmin" value="ADMIN">
	<tr>
		<td class="SubTit" align="left" >Consultar Saldos a Favor</td>
	</tr>
	</logic:equal>
	
	<logic:equal name="siafaForm" property="tesoreriaAdmin" value="SOPORTEPRO">
	<tr>
		<td class="SubTit" align="left" >Consultar Saldos a Favor</td>
	</tr>
	</logic:equal>

	
	<logic:equal name="siafaForm" property="tesoreriaAdmin" value="TESORERIA">
	<tr>
		<td class="SubTit" align="left" >Pagos Saldos a Favor</td>
	</tr>
	<tr>
	<td class="LabelRed">
		<nested:write name="siafaForm" property="mensajeGuardarCatalogo" />
	</td> 
	</tr>
	</logic:equal>
	
	<logic:equal name="siafaForm" property="tesoreriaAdmin" value="SOPORTEPRO">
	<tr>
		<td class="SubTit" align="left" >Pagos Saldos a Favor</td>
	</tr>
	<tr>
	<td class="LabelRed">
		<nested:write name="siafaForm" property="mensajeGuardarCatalogo" />
	</td> 
	</tr>
	</logic:equal>
	
	

	<logic:equal name="siafaForm" property="tesoreriaAdmin" value="ADMIN">
	
	<tr>
	<td>
		<table align="center" border="0">
		<tr>
				<td class="datos">
					Contrato:
				</td>
				<td>
					<nested:text name="siafaForm" property="txtContrato" styleClass="input-upper" size="20" maxlength="80" onkeypress="return KeyPressNum(0,0,this)" />
				</td>
		
				<td class="datos">
					Nombre:
				</td>
				<td>
					<nested:text name="siafaForm" property="txtNombre" styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);"/>
				</td>
		
				<td class="datos">
					Paterno:
				</td>
				<td>
					<nested:text name="siafaForm" property="txtPaterno"  styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);" />
				</td>
				
		
				<td class="datos">
					Materno:
				</td>
				<td>
					<nested:text name="siafaForm" property="txtMaterno"  styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);" />
				</td>
		</tr>
		</table>
	</td>
	</tr>
	
	<tr>
	<td>
	<table align="center" border="0">
	<tr>
		<td class="datos">
			Propietario:
		</td>
		<td>
			<nested:select name="siafaForm" property="comboPropietario" styleId="comboPropietario" 
				style="Width:100px;" styleClass="datosTxtEntrada">
				<html:option key="seleccionar" value=""></html:option>
				<html:optionsCollection property="listaPropietario" label="descripcion" value="clave" />
			</nested:select>
		</td>

		
		<td class="datos">
			Estatus:
		</td>
		<td>
			<nested:select name="siafaForm" property="comboEstatus" styleId="comboEstatus" 
				style="Width:100px;" styleClass="datosTxtEntrada">
				<html:option key="seleccionar" value=""></html:option>
				<html:optionsCollection property="listaEstatus" label="descripcion" value="clave" />
			</nested:select>
		</td>
	</tr>
	
	</table>
	</td>
	</tr>

	<tr>
	<td>
	<table align="center" border="0">
		<tr>
		<td class="datos">
			Periodo de Liquidación:
		</td>
		<td>
			<nested:select name="siafaForm" property="comboPeriodoLiquidacion" styleId="comboPeriodoLiquidacion" 
				style="Width:100px;" styleClass="datosTxtEntrada" >
				<html:option key="seleccionar" value=""></html:option>
				<html:optionsCollection property="listaPeriodoLiquidacion" label="descripcion" value="clave" />
			</nested:select>
		</td>
		
		<td class="datos">
			Fecha de Inicio:
		</td>

	    <td>
             <html:text name="siafaForm" property="fechaInicio" styleId="fechaInicio" readonly="true" styleClass="datosTxtEntrada" />
             <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario9" border="0"/>             
               <script type="text/javascript">
                 Calendar.setup({
                 inputField     :    "fechaInicio",
                 ifFormat       :    "%d/%m/%Y",
                 button         :    "imgCalendario9"});
               </script>
        </td>
		
		<td class="datos">
			Fecha de Fin:
		</td>
		
		<td>
             <html:text name="siafaForm" property="fechaFinal" styleId="fechaInicio" readonly="true" styleClass="datosTxtEntrada" />
             <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario10" border="0"/>             
               <script type="text/javascript">
                 Calendar.setup({
                 inputField     :    "fechaFinal",
                 ifFormat       :    "%d/%m/%Y",
                 button         :    "imgCalendario10"});
               </script>
        </td>
	
	</tr>
	</table>
	</td>
	</tr>
	
	<tr>
	<td>
	<table align="center" border="0">
	<tr>
	        <td>
           <html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsConsultar()"/>
           </td>
           <td>
           <html:button property="generar" value="Extraer" styleClass="boton"  onclick="jsGenerarXLS()"/>
           </td>
		   <td>
           <html:button property="limpiar" value="Limpiar" styleClass="boton"  onclick="jsLimpiar()"/>
           </td>
		   <td>
	           <html:button property="catalogo" value="Cta Clabe" styleClass="boton"  onclick="jsCatalogo()"/>
	  	  </td>
	</tr>
	</table>
	</td>
	</tr>
	
	<tr>
		<td>
         
             <display:table name="listaSaldosAfavor" pagesize="10" id="row" class="EstiloFM"  
           			   requestURI="saldosAfavorAction.do" >
						    <display:column title="Propietario" headerClass="hd11" style="text-align: center; Width:10%">
								   	<nested:write name="row" property="propietario" />
						    </display:column>
						    <display:column title="Numero de Contrato" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="numeroContrato" />
						    </display:column>
						     <display:column title="Nombre del Titular" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="nombreCompletoCliente" />
						    </display:column>

						    <display:column title="Saldo a Favor" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="saldosAfavor" format="$ ###,##0.00"/>
						    </display:column>
						    
						    <display:column title="Saldo Pagado" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="saldoPagado" format="$ ###,##0.00"/>
						    </display:column>
						    
						    <display:column title="Fecha de Liquidacion" headerClass="hd11" style="text-align: center; Width:10%">
								   	<nested:write name="row" property="fechaCobro" />
						    </display:column>
						    
					
						    <display:column title="Editar Cuenta Clabe" headerClass="hd11" style="text-align: center; Width:10%">
								   	<html:hidden property="idProsOper" styleId="idProsOper" />
						    		<a href="javaScript:jsEditarCuenta(${row.idSaldosDevolucion},${row.idProsOper});" >EDITAR</a>
						    </display:column>
						    
						    <display:column title="Expediente" headerClass="hd11" style="text-align: center; Width:10%">
								   	<html:hidden property="idProsOper" styleId="idProsOper" />
						    		<a href="javaScript:jsDocumentum(${row.idProsOper});" >VER</a>
						    </display:column>
						    
						    <display:column title="Pendiente/Revision" headerClass="hd11" style="text-align: center; Width:10%">
						    <nested:hidden name="siafaForm" property="comboEstatus" styleId="comboEstatus" />
						    	  <a href="javaScript:jsCambioEstatusRevision(${row.idSaldosDevolucion},${row.idProsOper});" >
						    			<nested:write name="row" property="estatusNotificacion" />
						    	  </a>
						    </display:column>
						    
						    <display:column title="Cambio Estatus" headerClass="hd11" style="text-align: center; Width:10%">
						    <nested:hidden name="siafaForm" property="comboEstatus" styleId="comboEstatus" />
						    	  <a href="javaScript:jsCambioEstatus(${row.idSaldosDevolucion},${row.idProsOper});" >
						    			<nested:write name="row" property="estatusNotificacion" />
						    	  </a>
						    </display:column>
						    
						   <display:column title="Observaciones" headerClass="hd11" style="text-align: center; Width:10%">
						    	  <a href="javaScript:jsObservacion(${row.idSaldosDevolucion},${row.idProsOper});" >
						    			OBS
						    	  </a>
						    </display:column>
						    
						  <display:column title="Eliminar" headerClass="hd11" style="text-align: center; Width:10%">
						    		<c:if test="${row.estatusNotificacion == 'NOTIFICADO' }" >						    
									    	  <a href="javaScript:jsEliminar(${row.idSaldosDevolucion},${row.idProsOper});" >
									    			ELIMINAR
									    	  </a>
									</c:if>
						   </display:column>
							
						    
			</display:table>
         
         
        </td>
        
	</tr>
	<td class="LabelRed">
		<nested:write name="siafaForm" property="mensajeGuardarCatalogo" />
	</td> 
	<tr>
	
	</logic:equal>


	<logic:equal name="siafaForm" property="tesoreriaAdmin" value="SOPORTEPRO">
	
	<tr>
	<td>
		<table align="center" border="0">
		<tr>
				<td class="datos">
					Contrato:
				</td>
				<td>
					<nested:text name="siafaForm" property="txtContrato" styleClass="input-upper" size="20" maxlength="80" onkeypress="return KeyPressNum(0,0,this)" />
				</td>
		
				<td class="datos">
					Nombre:
				</td>
				<td>
					<nested:text name="siafaForm" property="txtNombre" styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);"/>
				</td>
		
				<td class="datos">
					Paterno:
				</td>
				<td>
					<nested:text name="siafaForm" property="txtPaterno"  styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);" />
				</td>
				
		
				<td class="datos">
					Materno:
				</td>
				<td>
					<nested:text name="siafaForm" property="txtMaterno"  styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);" />
				</td>
		</tr>
		</table>
	</td>
	</tr>
	
	<tr>
	<td>
	<table align="center" border="0">
	<tr>
		<td class="datos">
			Propietario:
		</td>
		<td>
			<nested:select name="siafaForm" property="comboPropietario" styleId="comboPropietario" 
				style="Width:100px;" styleClass="datosTxtEntrada">
				<html:option key="seleccionar" value=""></html:option>
				<html:optionsCollection property="listaPropietario" label="descripcion" value="clave" />
			</nested:select>
		</td>

		
		<td class="datos">
			Estatus:
		</td>
		<td>
			<nested:select name="siafaForm" property="comboEstatus" styleId="comboEstatus" 
				style="Width:100px;" styleClass="datosTxtEntrada">
				<html:option key="seleccionar" value=""></html:option>
				<html:optionsCollection property="listaEstatus" label="descripcion" value="clave" />
			</nested:select>
		</td>
	</tr>
	
	</table>
	</td>
	</tr>

	<tr>
	<td>
	<table align="center" border="0">
		<tr>
		<td class="datos">
			Periodo de Liquidación:
		</td>
		<td>
			<nested:select name="siafaForm" property="comboPeriodoLiquidacion" styleId="comboPeriodoLiquidacion" 
				style="Width:100px;" styleClass="datosTxtEntrada" >
				<html:option key="seleccionar" value=""></html:option>
				<html:optionsCollection property="listaPeriodoLiquidacion" label="descripcion" value="clave" />
			</nested:select>
		</td>
		
		<td class="datos">
			Fecha de Inicio:
		</td>

	    <td>
             <html:text name="siafaForm" property="fechaInicio" styleId="fechaInicio" readonly="true" styleClass="datosTxtEntrada" />
             <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario11" border="0"/>             
               <script type="text/javascript">
                 Calendar.setup({
                 inputField     :    "fechaInicio",
                 ifFormat       :    "%d/%m/%Y",
                 button         :    "imgCalendario11"});
               </script>
        </td>
		
		<td class="datos">
			Fecha de Fin:
		</td>
		
		<td>
             <html:text name="siafaForm" property="fechaFinal" styleId="fechaInicio" readonly="true" styleClass="datosTxtEntrada" />
             <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario12" border="0"/>             
               <script type="text/javascript">
                 Calendar.setup({
                 inputField     :    "fechaFinal",
                 ifFormat       :    "%d/%m/%Y",
                 button         :    "imgCalendario12"});
               </script>
        </td>
	
	</tr>
	</table>
	</td>
	</tr>
	
	<tr>
	<td>
	<table align="center" border="0">
	<tr>
	        <td>
           <html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsConsultar()"/>
           </td>
           <td>
           <html:button property="generar" value="Extraer" styleClass="boton"  onclick="jsGenerarXLS()"/>
           </td>
		   <td>
           <html:button property="limpiar" value="Limpiar" styleClass="boton"  onclick="jsLimpiar()"/>
           </td>
		   <td>
	           <html:button property="catalogo" value="Cta Clabe" styleClass="boton"  onclick="jsCatalogo()"/>
	  	  </td>
	</tr>
	</table>
	</td>
	</tr>
	
	<tr>
		<td>
          
          <display:table name="listaSaldosAfavor" pagesize="10" id="row" class="EstiloFM"
           			   requestURI="saldosAfavorAction.do" >
						    <display:column title="Propietario" headerClass="hd11" style="text-align: center; Width:10%">
								   	<nested:write name="row" property="propietario" />
						    </display:column>
						    <display:column title="Numero de Contrato" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="numeroContrato" />
						    </display:column>
						     <display:column title="Nombre del Titular" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="nombreCompletoCliente" />
						    </display:column>

						    <display:column title="Saldo a Favor" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="saldosAfavor" format="$ ###,##0.00"/>
						    </display:column>
						    
						    <display:column title="Saldo Pagado" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="saldoPagado" format="$ ###,##0.00"/>
						    </display:column>
						    
						    <display:column title="Fecha de Liquidacion" headerClass="hd11" style="text-align: center; Width:10%">
								   	<nested:write name="row" property="fechaCobro" />
						    </display:column>
						    
					
						    <display:column title="Editar Cuenta Clabe" headerClass="hd11" style="text-align: center; Width:10%">
								   	<html:hidden property="idProsOper" styleId="idProsOper" />
						    		<a href="javaScript:jsEditarCuenta(${row.idSaldosDevolucion},${row.idProsOper});" >EDITAR</a>
						    </display:column>
						    
						    <display:column title="Expediente" headerClass="hd11" style="text-align: center; Width:10%">
								   	<html:hidden property="idProsOper" styleId="idProsOper" />
						    		<a href="javaScript:jsDocumentum(${row.idProsOper});" >VER</a>
						    </display:column>
						    
						    <display:column title="Pendiente/Revision" headerClass="hd11" style="text-align: center; Width:10%">
						    <nested:hidden name="siafaForm" property="comboEstatus" styleId="comboEstatus" />
						    	  <a href="javaScript:jsCambioEstatusRevision(${row.idSaldosDevolucion},${row.idProsOper});" >
						    			<nested:write name="row" property="estatusNotificacion" />
						    	  </a>
						    </display:column>
						    
						    <display:column title="Cambio Estatus" headerClass="hd11" style="text-align: center; Width:10%">
						    <nested:hidden name="siafaForm" property="comboEstatus" styleId="comboEstatus" />
						    	  <a href="javaScript:jsCambioEstatus(${row.idSaldosDevolucion},${row.idProsOper});" >
						    			<nested:write name="row" property="estatusNotificacion" />
						    	  </a>
						    </display:column>
						    
						   <display:column title="Observaciones" headerClass="hd11" style="text-align: center; Width:10%">
						    	  <a href="javaScript:jsObservacion(${row.idSaldosDevolucion},${row.idProsOper});" >
						    			OBS
						    	  </a>
						    </display:column>
						    
						  <display:column title="Eliminar" headerClass="hd11" style="text-align: center; Width:10%">
						    		<c:if test="${row.estatusNotificacion == 'NOTIFICADO' }" >						    
									    	  <a href="javaScript:jsEliminar(${row.idSaldosDevolucion},${row.idProsOper});" >
									    			ELIMINAR
									    	  </a>
									</c:if>
						   </display:column>
						
						    
						   
						   
						    
			</display:table>
          
        </td>
        
	</tr>
	<td class="LabelRed">
		<nested:write name="siafaForm" property="mensajeGuardarCatalogo" />
	</td> 
	<tr>
	
	</logic:equal>









	<logic:equal name="siafaForm" property="tesoreriaAdmin" value="TESORERIA">
		
	<tr>
	<td>
	<table align="center" border="0">
	<tr>
		<td class="datos">
			Contrato:
		</td>
		<td>
			<nested:text name="siafaForm" property="txtContratoPago" styleId="txtContratoPago" styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);" />
		</td>

		<td class="datos">
			Nombre:
		</td>
		<td>
			<nested:text name="siafaForm" property="txtNombrePago" styleId="txtRfcBitacora" styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);" />
		</td>

		<td class="datos">
			Paterno:
		</td>
		<td>
			<nested:text name="siafaForm" property="txtPaternoPago" styleId="txtPaternoPago" styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);" />
		</td>
		
		<td class="datos">
			Materno:
		</td>
		<td>
			<nested:text name="siafaForm" property="txtMaternoPago" styleId="txtMaternoPago" styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);" />
		</td>
		<td class="datos">
			Propietario:
		</td>
		<td>
			<nested:select name="siafaForm" property="comboPropietarioPago" styleId="comboPropietarioPago" 
				style="Width:100px;" styleClass="datosTxtEntrada">
				<html:option key="seleccionar" value=""></html:option>
				<html:optionsCollection property="listaPropietarioPago" label="descripcion" value="clave" />
			</nested:select>
		</td>
		<td class="datos">
			Periodo:
		</td>
		<td>
			<nested:select name="siafaForm" property="comboPeriodoLiquidacionPago" styleId="comboPeriodoLiquidacionPago" 
				style="Width:100px;" styleClass="datosTxtEntrada" >
				<html:option key="seleccionar" value=""></html:option>
				<html:optionsCollection property="listaPeriodoLiquidacionPago" label="descripcion" value="clave" />
			</nested:select>
		</td>
	</tr>
	</table>
	</td>
	</tr>
	
	
	<tr>
	<td>
	<table align="center" border="0">
		<tr>
		<td class="datos">
			Fecha de Inicio:
		</td>

	    <td>
             <html:text name="siafaForm" property="fechaInicioPago" styleId="fechaInicioPago" readonly="true" styleClass="datosTxtEntrada" />
             <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario13" border="0"/>             
               <script type="text/javascript">
                 Calendar.setup({
                 inputField     :    "fechaInicioPago",
                 ifFormat       :    "%d/%m/%Y",
                 button         :    "imgCalendario13"});
               </script>
        </td>
		
		
		<td class="datos">Hora:</td>
        <td>
          <html:select property="cboHoraIni" style="Width:40px;" styleClass="datos">
            <html:optionsCollection property="lstHoraIni" label="nombre" value="valor"/>
          </html:select>
          &nbsp;:&nbsp;
          <html:select property="cboMinIni" style="Width:40px;" styleClass="datos">
            <html:optionsCollection property="lstMinIni" label="nombre" value="valor"/>
          </html:select>
        </td>
		
		
		<td class="datos">
			Fecha de Fin:
		</td>
		
		<td>
             <html:text name="siafaForm" property="fechaFinalPago" styleId="fechaFinalPago" readonly="true" styleClass="datosTxtEntrada" />
             <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario14" border="0"/>             
               <script type="text/javascript">
                 Calendar.setup({
                 inputField     :    "fechaFinalPago",
                 ifFormat       :    "%d/%m/%Y",
                 button         :    "imgCalendario14"});
               </script>
        </td>

        <td class="datos">Hora:</td>
        <td>
          <html:select property="cboHoraFin" style="Width:40px;" styleClass="datos">
            <html:optionsCollection property="lstHoraFin" label="nombre" value="valor"/>
          </html:select>
          &nbsp;:&nbsp;
          <html:select property="cboMinFin" style="Width:40px;" styleClass="datos">
            <html:optionsCollection property="lstMinFin" label="nombre" value="valor"/>
          </html:select>
        </td>
        
        				<td >
							<nested:select name="siafaForm" property="comboEstatus" styleId="comboEstatus" 
								style="Width:100px;" styleClass="datosTxtEntrada" onchange="jsVerificaTipo();">
								<html:option key="seleccionar" value=""></html:option>
								<html:optionsCollection property="listaEstatus" label="descripcion" value="clave" />
							</nested:select>
						</td>
		
        
	</tr>
		
	</table>
	</td>
	</tr>
	
	
	<tr>
	<td>
	<table align="center">
	<tr>
	        <td>
           <html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsConsultarPago()"/>
           </td>
           <td>
           <html:button property="generar" value="Extraer" styleClass="boton"  onclick="jsGenerarXlsPago()"/>
           </td>
		   <td>
           <html:button property="limpiar" value="Limpiar" styleClass="boton"  onclick="jsLimpiarPago()"/>
           </td>
           
		   
           <td>
           <html:button property="layout" value="Layout" styleClass="boton"  onclick="jsGenerarTxtLayout()"/>
           </td>	
	</tr>
	</table>
	</td>
	</tr>
	
	
	<tr>
	<td>
	<table align="center">
	<tr>
		<td>
           <display:table name="listaPagosSaldosAfavor" pagesize="10" id="row" class="EstiloFM" 
           			   requestURI="saldosAfavorAction.do">
           			   
						    <display:column title="Numero de Contrato" headerClass="hd11" style="text-align: center; Width:10%">
								   	<nested:write name="row" property="numeroContrato" />
						    </display:column>
           			   
						    <display:column title="Propietario" headerClass="hd11" style="text-align: center; Width:10%">
								   	<nested:write name="row" property="propietario" />
						    </display:column>
						    <display:column title="Estatus Contrato" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="estatusContrato" />
						    </display:column>

						     <display:column title="Nombre" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="nombreCompletoTitular" />
						    </display:column>
						    <display:column title="Banco" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="banco" />
						    </display:column>						     
						    <display:column title="Cuenta" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="cuenta" />
						    </display:column>						     
						    <display:column title="Monto" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="saldosAfavor" format="$ ###,##0.00"/>
						    </display:column>			
						    
						    <display:column title="Estatus" headerClass="hd11" style="text-align: center; Width:10%">
								   <nested:write name="row" property="estatusNotificacion" />
						    </display:column>
						    	
						    <display:column title="Fecha Liquidacion" headerClass="hd11" style="text-align: center; Width:10%">
								   <nested:write name="row" property="fechaLiquidacion" />
						    </display:column>
						    <display:column title="Fecha Validar X Pagar" headerClass="hd11" style="text-align: center; Width:10%">
								   <nested:write name="row" property="fecha_validar_por_pagar" />
						    </display:column>	
						    	
						    	
						    <display:column title="Expediente" headerClass="hd11" style="text-align: center; Width:10%">
								   	<html:hidden property="idProsOper" styleId="idProsOper" />
						    		<a href="javaScript:jsDocumentum(${row.idProsOper});" >VER</a>
						    </display:column>
						    		    
			</display:table>
       		</td>
			</tr>	
	</table>
	</td>
	</tr>
	</logic:equal>
	
	
	<logic:equal name="siafaForm" property="tesoreriaAdmin" value="SOPORTEPRO">
		
	<tr>
	<td>
	<table align="center" border="0">
	<tr>
		<td class="datos">
			Contrato:
		</td>
		<td>
			<nested:text name="siafaForm" property="txtContratoPago" styleId="txtContratoPago" styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);" />
		</td>

		<td class="datos">
			Nombre:
		</td>
		<td>
			<nested:text name="siafaForm" property="txtNombrePago" styleId="txtRfcBitacora" styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);" />
		</td>

		<td class="datos">
			Paterno:
		</td>
		<td>
			<nested:text name="siafaForm" property="txtPaternoPago" styleId="txtPaternoPago" styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);" />
		</td>
		
		<td class="datos">
			Materno:
		</td>
		<td>
			<nested:text name="siafaForm" property="txtMaternoPago" styleId="txtMaternoPago" styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);" />
		</td>
		<td class="datos">
			Propietario:
		</td>
		<td>
			<nested:select name="siafaForm" property="comboPropietarioPago" styleId="comboPropietarioPago" 
				style="Width:100px;" styleClass="datosTxtEntrada">
				<html:option key="seleccionar" value=""></html:option>
				<html:optionsCollection property="listaPropietarioPago" label="descripcion" value="clave" />
			</nested:select>
		</td>
		<td class="datos">
			Periodo:
		</td>
		<td>
			<nested:select name="siafaForm" property="comboPeriodoLiquidacionPago" styleId="comboPeriodoLiquidacionPago" 
				style="Width:100px;" styleClass="datosTxtEntrada" >
				<html:option key="seleccionar" value=""></html:option>
				<html:optionsCollection property="listaPeriodoLiquidacionPago" label="descripcion" value="clave" />
			</nested:select>
		</td>
	</tr>
	</table>
	</td>
	</tr>
	
	
	<tr>
	<td>
	<table align="center" border="0">
		<tr>
		<td class="datos">
			Fecha de Inicio:
		</td>

	    <td>
             <html:text name="siafaForm" property="fechaInicioPago" styleId="fechaInicioPago" readonly="true" styleClass="datosTxtEntrada" />
             <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario15" border="0"/>             
               <script type="text/javascript">
                 Calendar.setup({
                 inputField     :    "fechaInicioPago",
                 ifFormat       :    "%d/%m/%Y",
                 button         :    "imgCalendario15"});
               </script>
        </td>
		
		
		<td class="datos">Hora:</td>
        <td>
          <html:select property="cboHoraIni" style="Width:40px;" styleClass="datos">
            <html:optionsCollection property="lstHoraIni" label="nombre" value="valor"/>
          </html:select>
          &nbsp;:&nbsp;
          <html:select property="cboMinIni" style="Width:40px;" styleClass="datos">
            <html:optionsCollection property="lstMinIni" label="nombre" value="valor"/>
          </html:select>
        </td>
		
		
		<td class="datos">
			Fecha de Fin:
		</td>
		
		<td>
             <html:text name="siafaForm" property="fechaFinalPago" styleId="fechaFinalPago" readonly="true" styleClass="datosTxtEntrada" />
             <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario16" border="0"/>             
               <script type="text/javascript">
                 Calendar.setup({
                 inputField     :    "fechaFinalPago",
                 ifFormat       :    "%d/%m/%Y",
                 button         :    "imgCalendario16"});
               </script>
        </td>

        <td class="datos">Hora:</td>
        <td>
          <html:select property="cboHoraFin" style="Width:40px;" styleClass="datos">
            <html:optionsCollection property="lstHoraFin" label="nombre" value="valor"/>
          </html:select>
          &nbsp;:&nbsp;
          <html:select property="cboMinFin" style="Width:40px;" styleClass="datos">
            <html:optionsCollection property="lstMinFin" label="nombre" value="valor"/>
          </html:select>
        </td>
	</tr>
	</table>
	</td>
	</tr>
	
	
	<tr>
	<td>
	<table align="center">
	<tr>
	        <td>
           <html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsConsultarPago()"/>
           </td>
           <td>
           <html:button property="generar" value="Extraer" styleClass="boton"  onclick="jsGenerarXlsPago()"/>
           </td>
		   <td>
           <html:button property="limpiar" value="Limpiar" styleClass="boton"  onclick="jsLimpiarPago()"/>
           </td>
           
		   
           <td>
           <html:button property="layout" value="Layout" styleClass="boton"  onclick="jsGenerarTxtLayout()"/>
           </td>	
	</tr>
	</table>
	</td>
	</tr>
	
	
	<tr>
	<td>
	<table align="center">
	<tr>
		<td>
           <display:table name="listaPagosSaldosAfavor" pagesize="10" id="row" class="EstiloFM"
           			   requestURI="saldosAfavorAction.do">
           			   
						    <display:column title="Numero de Contrato" headerClass="hd11" style="text-align: center; Width:10%">
								   	<nested:write name="row" property="numeroContrato" />
						    </display:column>
           			   
						    <display:column title="Propietario" headerClass="hd11" style="text-align: center; Width:10%">
								   	<nested:write name="row" property="propietario" />
						    </display:column>
						    <display:column title="Estatus Contrato" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="estatusContrato" />
						    </display:column>

						     <display:column title="Nombre" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="nombreCompletoTitular" />
						    </display:column>
						    <display:column title="Banco" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="banco" />
						    </display:column>					     
						    <display:column title="Cuenta" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="cuenta" />
						    </display:column>						     
						    <display:column title="Monto" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="saldosAfavor" format="$ ###,##0.00"/>
						    </display:column>			
						    
						    <display:column title="Estatus" headerClass="hd11" style="text-align: center; Width:10%">
								   <nested:write name="row" property="estatusNotificacion" />
						    </display:column>
						    	
						    <display:column title="Fecha Liquidacion" headerClass="hd11" style="text-align: center; Width:10%">
								   <nested:write name="row" property="fechaLiquidacion" />
						    </display:column>
						    <display:column title="Fecha Validar X Pagar" headerClass="hd11" style="text-align: center; Width:10%">
								   <nested:write name="row" property="fecha_validar_por_pagar" />
						    </display:column>	
						    	
						    	
						    	
						    <display:column title="Expediente" headerClass="hd11" style="text-align: center; Width:10%">
								   	<html:hidden property="idProsOper" styleId="idProsOper" />
						    		<a href="javaScript:jsDocumentum(${row.idProsOper});" >VER</a>
						    </display:column>
						    		    
			</display:table>
       		</td>
			</tr>	
	</table>
	</td>
	</tr>
	</logic:equal>
	
	
	
</table>



<nested:hidden name="siafaForm" property="idProsOper" styleId="idProsOper" />
<nested:hidden name="siafaForm" property="op" styleId="op" />
<nested:hidden name="siafaForm" property="subOp" styleId="subOp" />
<nested:hidden name="siafaForm" property="idSaldosDevolucion" styleId="idSaldosDevolucion" />
</html:form>
</body>