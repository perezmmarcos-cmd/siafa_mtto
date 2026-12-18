
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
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
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
		function jsSubmit(op){
			frmComision.op.value = op;
			fnMensajeProcesandoNew('<%=request.getContextPath()%>'); 
			frmComision.submit();
		}
		
		function jsCancelar(op,id){
		  if (!confirm("¿Estás Seguro(a) de Eliminar el Pago? "))
		    return;
		  else {
			frmComision.idPagoCom.value = id;
			jsSubmit(op);
		  }
		}
		
		function jsMuestraCmta(op,mtra){
		  frmComision.muestraCmta.value = mtra;
		  jsSubmit(op);
		}
		
		function jsMuestraPagos(op,mtra){
		  frmComision.muestraPagos.value = mtra;
		  frmComision.idComisionista.value = '';
		  jsSubmit(op);
		}
		
		function jsAsignar(op,idCmta)
		{
		  	frmComision.idComisionista.value = idCmta;
			jsSubmit(op);
		}
		function jsMaxComision(vo)
		{
			frmComision.txtComisionIni.value = strQuitaComas(frmComision.txtComisionIni.value);
			if(!jsSuperCom())
		  		vo.value = strPonComas("0");
		  	frmComision.txtComisionIni.value = strPonComas(frmComision.txtComisionIni.value);
		}
		
		function jsSuperCom()
		{
			var impPagar = jsGetAsignada();
			if(frmComision.txtComisionIni.value * 1 < impPagar )//&& 
// 				!confirm("Comision inicial " + strPonComas(frmComision.txtComisionIni.value) + " asignar comision excedida " + strPonComas(impPagar + "")))
		  	{	
				alert("El total de la comision asignada es mayor a la comision inicial: "+strPonComas(frmComision.txtComisionIni.value)  );
		  		return false;
		  	}else{
		  		return true;
		  	}
		}
		
		function jsAsignarCom(op,idLst,idCmta,tipo)
		{
			frmComision.txtComisionIni.value = strQuitaComas(frmComision.txtComisionIni.value);
// 			var veo = jsGetVoFTableDesc('comis', 'comisionBean['+idLst+'].asignada', 1);
			var vo = jsGetVoFTable('comis', 'comisionBean['+idLst+'].asignada', 3);
			var impPagar = strQuitaComas(vo.value);
// 			var desc= veo.data;
		  	if(impPagar <= 0)
		  	{
				frmComision.txtComisionIni.value = strPonComas(frmComision.txtComisionIni.value);
		    	vo.focus();
		    	alert("Debe Incluir Un Importe a Asignar Mayor a 0");
		    	return;
		  	}
		  	if(tipo == 'Comisionista' || tipo == 'Asimilados' || tipo == 'R. Simplificado' ){
		  		//alert(impPagar+' - '+frmComision.finalComision.value)
		  		if(parseFloat(impPagar) > parseFloat(frmComision.finalComision.value)){
		  			alert('El importe a asignar es mayor a la comisión.');
		  			return;
		  		}
		  		if(parseFloat(frmComision.finalComision.value) == parseFloat(frmComision.pagadaComision.value)){
		  			alert('Ya no es posible asignar pago a comisionistas.');
		  			return;
		  		}
		  	}
		  	if(!jsSuperCom())
		  	{
		  		frmComision.txtComisionIni.value = strPonComas(frmComision.txtComisionIni.value);
				vo.value = strPonComas("0");
		  		return;
		  	}
		  	frmComision.idLst.value = idLst;
		  	jsAsignar(op,idCmta);
		}
		
		function jsGetAsignada()
		{
			var asignada = 0;
			for(xir=0; xir<comis.rows.length; xir++)
			{
				//var vo = jsGetVoFTable('comis', 'comisionBean['+ xir +'].asignada', 3);
				var vo = jsGetVoFTable('comis', 'comisionBean['+ xir +'].asignada', 3);
				var voDesc = jsGetVoFTable('comis', 'comisionBean['+ xir +'].tipoCmta', 9);
					//jsGetVoFTableDesc('comis', 'comisionBean['+ xir +'].asignada', 3);
				if(vo != undefined)
				{
					var desc= "";
					if(voDesc != undefined)
					{
						desc= voDesc.value;
					}

					if(desc=="Comisionista" ||  desc=="Asimilados" || desc=="R. Simplificado"){
						asignada += strQuitaComas(vo.value) * 1;
					}
				}
			}
			return asignada;
		}
		
		function jsGetVoFTable(table, voName, col)
		{
		  	var comis = document.getElementById(table);
			if(comis == undefined)
				return undefined;
			for(ir=0; ir<comis.rows.length; ir++)
			{
				for(ie =0; ie<comis.rows[ir].cells[col].childNodes.length; ie++)
				{
					if(comis.rows[ir].cells[col].childNodes[ie].name != undefined && comis.rows[ir].cells[col].childNodes[ie].name == voName)
					{
						return comis.rows[ir].cells[col].childNodes[ie];
					}
				}
			}
		}
// 		function jsGetVoFTableDesc(table, voName, col)//col 1
// 		{
// 		  	var comis = document.getElementById(table);
// 			if(comis == undefined)
// 				return undefined;
// 			for(ir=0; ir<comis.rows.length; ir++)
// 			{
// 				for(ie =0; ie<comis.rows[ir].cells[col].childNodes.length; ie++)
// 				{
// 					if(comis.rows[ir].cells[col].childNodes[ie].name != undefined && comis.rows[ir].cells[col].childNodes[ie].name == voName)
// 					{
// 						if(comis.rows[ir].cells[1].childNodes[ie].data != undefined){
// 							return comis.rows[ir].cells[1].childNodes[ie];	
// 						}
						
// 					}
					
// 				}
// 			}
// 		}
		
		function jsCalculaImporte(porc,idLst)
		{
		  	var impComIni = strQuitaComas(frmComision.txtComisionIni.value);
		  	//var vo = jsGetVoFTable('comis', 'comisionBean['+idLst+'].asignada', 3);
		  	var vo = jsGetVoFTable('comis', 'comisionBean['+idLst+'].asignada', 4);
		  	vo.value = redondear((impComIni * (porc*.01)),2);
		  	vo.value = strPonComas(vo.value);
		}
		
		function jsCalculaPorcentaje(importe,idLst)
		{
		  	var impComIni = strQuitaComas(frmComision.txtComisionIni.value);
			//var vo = jsGetVoFTable('comis', 'comisionBean['+idLst+'].porcentaje', 2);
		  	var vo = jsGetVoFTable('comis', 'comisionBean['+idLst+'].porcentaje', 3);
		  	if(vo == undefined)
		  		return;
		  	vo.value = redondear((importe*100)/impComIni,2);
		  	//vo = jsGetVoFTable('comis', 'comisionBean['+idLst+'].asignada', 3);
		  	vo = jsGetVoFTable('comis', 'comisionBean['+idLst+'].asignada', 4);
		  	if(vo == undefined)
		  		return;
		  	vo.value =strPonComas(vo.value);  
		}
		
		function jsValidaPago(saldo,pago,idLst)
		{ 
		  	var impSaldo = parseFloat(strQuitaComas(saldo));
		  	var impPago = parseFloat(strQuitaComas(pago));
			//var vo = jsGetVoFTable('comis', 'comisionBean['+idLst+'].pagar', 5);
		  	var vo = jsGetVoFTable('comis', 'comisionBean['+idLst+'].pagar', 6);
		  	if (impSaldo < impPago) 
		  	{
		    	vo.value = 0;
		    	vo.focus();
		    	alert("El Pago No puede Ser Mayor al Saldo");    
		  	} else {
		    	vo.value = strPonComas(vo.value);
		  	}
		}
		
		function jsPagarCom(op,idLst,idCmta,tipo,montoPagado)
		{
			//var vo = jsGetVoFTable('comis', 'comisionBean['+idLst+'].pagar', 5);
			var vo = jsGetVoFTable('comis', 'comisionBean['+idLst+'].pagar', 6);
// 			var vo = jsGetVoFTable('comis', 'comisionBean['+idLst+'].pagado', 4);
			
			if(tipo == 'Costos Originacion(CO)' || tipo == 'Costos Orig. Operacion(RH)' ){
				alert('Para este tipode comisionista no aplica pago');
  				return;
			}
			var pagado = strQuitaComas(montoPagado)*1;
		  	var impPagar = strQuitaComas(vo.value);
		  	if(impPagar <= 0)
		  	{
		    	vo.focus();
		    	alert("Debe Incluir Un Importe a Pagar Mayor a 0");
		    	return;
		  	}
		  	if(0 <  pagado){
		  		alert("No puede modificar el pago, debe asignar nuevamente el comisionista");
		    	return;
		  	}
			if(tipo == 'Comisionista' || tipo == 'Asimilados' || tipo == 'R. Simplificado' ){
				if(parseFloat(frmComision.pagadaComision.value) == 0.00){
					var cantidadPagar = parseFloat(impPagar);
					//alert(cantidadPagar);
					//alert(frmComision.finalComision.value);
		  			if(parseFloat(cantidadPagar) > parseFloat(frmComision.finalComision.value)){
		  				alert('El pago excede el total asignado a pago de comisionistas.');
		  				return;
			  		}
				}else{
					var cantidadPagar = parseFloat(impPagar)+parseFloat(frmComision.pagadaComision.value);
					cantidadPagar = parseFloat(cantidadPagar).toFixed(2);
					//alert(cantidadPagar);
					//alert(frmComision.finalComision.value);
		  			if(parseFloat(cantidadPagar) > parseFloat(frmComision.finalComision.value)){
		  				alert('El pago excede el total asignado a pago de comisionistas.');
		  				return;
			  		}
				}
		  		//if(impPagar+frmComision.pagadaComision.value > frmComision.finalComision.value){
		  		//	alert('El pago excede el total asignado a pago de comisionistas.');
		  		//	return;
			  	//}
				
			}
		  	frmComision.idLst.value = idLst;
		  	jsAsignar(op,idCmta);
		}
		
		function jsEliminarCmta(op,idCmta)
		{
		  if (!confirm("¿Estás Seguro(a) de Eliminar el Comisionista?"))
		    return;
		  frmComision.idComisionista.value = idCmta;
		  jsSubmit(op);
		}
		
		function jsAbrirPagos(op,mtra,idCmta){
		  frmComision.idComisionista.value = idCmta;
		  frmComision.muestraPagos.value = mtra;
		  jsSubmit(op);
		}
		
		function jsSetUForma()
		{
			frmComision.txtComisionIni.value = strQuitaComas(frmComision.txtComisionIni.value);
			frmComision.txtComisionIni.value = strPonComas(frmComision.txtComisionIni.value);
			var comis = document.getElementById('comis');
			if(comis == undefined)
				return;
			for(ir=0; ir<comis.rows.length; ir++)
			{
				for(ie =0; ie<comis.rows[ir].cells[7].childNodes.length; ie++)
				{
					if(comis.rows[ir].cells[7].childNodes[ie].name != undefined && 
						comis.rows[ir].cells[7].childNodes[ie].name.indexOf("cboFormaPago")>-1 && 
						comis.rows[ir].cells[7].childNodes[ie].options.length == 2)
					{
						for(io = 0; io<comis.rows[ir].cells[7].childNodes[ie].options.length; io++)
						{
							if(comis.rows[ir].cells[7].childNodes[ie].options[io].value != "")
							{
								comis.rows[ir].cells[7].childNodes[ie].value = comis.rows[ir].cells[7].childNodes[ie].options[io].value;
								break;
							}
						}
					}
				}
			}	
		}
		
		function jsReciboPDF(idPagoComision, idTipoComisionista, idComisionista) {
			if(idTipoComisionista == 1 || idTipoComisionista == 2){
				window.open("<%=request.getContextPath()%>/comision/ReciboPagoComision.do?op=init&idPagoComision="+idPagoComision,"","menubar=NO,resizable=YES,toolbar=YES,location=NO");
			}else if(idTipoComisionista == 3){
	
				var fechaInicio = document.getElementById('fechaInicio').value;
				var fechaFin = document.getElementById('fechaFin').value;
				var cboHoraIni = document.getElementById('cboHoraIni').value;
				var cboMinIni = document.getElementById('cboMinIni').value;
				var cboHoraFin = document.getElementById('cboHoraFin').value;
				var cboMinFin = document.getElementById('cboMinFin').value;
			
				window.open(
					"<%=request.getContextPath()%>/comision/ReciboPagoAsimilado.do?op=init&idComisionista="+idComisionista+"&fechaInicio="+fechaInicio+
					"&fechaFin="+fechaFin+"&cboHoraIni="+cboHoraIni+
					"&cboMinIni="+cboMinIni+"&cboHoraFin="+cboHoraFin+"&cboMinFin="+cboMinFin
					,"","menubar=NO,resizable=YES,toolbar=YES,location=NO");
					
			}	
		}			          
	</script>
</head>
<body onload="jsSetUForma()" onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/comision/Comision">
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr>
      <td>
        <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center"><bean:message key="comision.tituloprincipal"/></td>
          </tr>
        </table>
      </td>      
    </tr>
    <tr>
      <td>
		<table width="90%" border="0" cellpadding="0" cellspacing="0">
		<logic:messagesPresent>
			<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
		</logic:messagesPresent>
		<html:messages id="msg" message="true"><tr class="datos"><td><bean:write name="msg"/></td></tr></html:messages>
		</table>
      </td>      
    </tr>
  </table>
  <table width="95%" border="0"  cellspacing="0" cellpadding="0" align="center">
  <tr>
      <td>
	      <table border="0"  cellspacing="0" cellpadding="0" width="100%">		    
		    <tr>
		      <td class="datos" width="110px" align="left"><bean:message key="comision.contrato" /></td>   
		      <td class="datosDinamicos4" width="110px" align="left"><bean:write name="frmComision" property="txtContrato"/></td>
		      <td class="datos" width="110px" align="left"><bean:message key="comision.cliente"/></td>
		      <td class="datosDinamicos4" align="left" colspan="3"><bean:write name="frmComision" property="txtNombre"/></td>
		      <td class="datos" width="120px" align="left"><bean:message key="comision.tarifa"/></td>
		      <td class="datosDinamicos4" align="left" colspan="3"><bean:write name="frmComision" property="txtTarifa"/></td>
		    </tr>
		    <tr>
		      <td class="datos" width="110px" align="left"><bean:message key="comision.comisionIni"/></td>    
		      <td class="datosDinamicos4" width="110px" align="left"><bean:write name="frmComision" property="txtComisionIni" /></td>
		      <td class="datos" width="110px" align="left"><bean:message key="comision.comisionAct"/></td>            
		      <td class="datosDinamicos4" width="110px" align="left"><bean:write name="frmComision" property="txtComisionAct"/></td>
		      <td class="datos" width="120px" align="left"><bean:message key="comision.comisionPagada"/></td>            
		      <td class="datosDinamicos4" width="110px" align="left"><bean:write name="frmComision" property="txtComisionPagada"/></td>
		       <td class="datos" width="90px" align="left"><bean:message key="comision.tasa"/></td>
		      <td class="datosDinamicos4" align="left"><bean:write name="frmComision" property="tasa"/></td>
		      
		      <td class="datos" width="90px" align="left"><bean:message key="comision.cedida"/></td>
		      <td class="datosDinamicos4" align="left"><bean:write name="frmComision" property="valorTarifa"/></td>
		    </tr>
      		<tr>
				<logic:iterate id="financiados" name="frmComision" property="financiamientos">
					<logic:equal value="1" name="financiados" property="catFormaLiquidacion.idFormaLiquidacion">
							<td class="datos" align="left">
								<bean:write name="financiados" property="id.catOpcionesAccesorios.catAccesoriosFinanciados.descripcion" />:
							</td>
							<td class="datosDinamicos4" width="110px" align="left">
								<bean:write name="financiados" property="monto" format="$ #,##0.00" />
							</td>
					</logic:equal>
				</logic:iterate>
				<td class="datos" width="110px" align="left">
					<b><bean:message key="comisiones.totalFinanciado" />:
					</b>
				</td>
				<td class="datosDinamicos4" width="110px" align="left">
					<bean:write name="frmComision" property="totalFinanciado" format="$ #,##0.00" />
				</td>
			</tr>
			<tr>
				<td class="datos" width="110px" align="left">
					<b><bean:message key="comisiones.totalComision" />:
					</b>
				</td>
				<td class="datosDinamicos4" width="110px" align="left">
					<bean:write name="frmComision" property="totalComision" format="$ #,##0.00" />
				</td>
				<td class="datos" width="110px" align="left">
					<b><bean:message key="comisiones.finalComision" />:
					</b>
				</td>
				<td class="datosDinamicos4" width="110px" align="left">
					<bean:write name="frmComision" property="finalComision" format="$ #,##0.00" />
				</td>
				<td class="datos" width="110px" align="left">
					<b><bean:message key="comisiones.pagadaComision" />:
					</b>
				</td>
				<td class="datosDinamicos4" width="110px" align="left">
					<bean:write name="frmComision" property="pagadaComision" format="$ #,##0.00" />
				</td>
			</tr>			
		</table>
      </td>         
    </tr>
  </table>
  <logic:equal name="frmComision" property="muestraCmta" value="S">
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="comision.asigna"/>
            <a title="Ocultar Pagos" href="javaScript:jsMuestraCmta('muestraCmta','N')">
              <img src="<%=request.getContextPath()%>/media/images/uparrow-1.png"  border="0">
            </a>
          </td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0" align="center">
  	<tr height="23">
  	  <td class="datos"><bean:message key="comision.rfcCmta"/></td>
      <td><html:text property="txtRfcCmta" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(1);" size="20"></html:text></td>
  	  <td>&nbsp;</td>
      <td>&nbsp;</td>
      <td>&nbsp;</td>
      <td>&nbsp;</td>
  	</tr>
  	<tr height="23">
  	  <td class="datos"><bean:message key="comision.nombreCmta"/></td>
      <td><html:text property="txtNombreCmta" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"></html:text></td>
      <td class="datos"><bean:message key="comision.paternoCmta"/></td>
      <td><html:text property="txtPaternoCmta" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"></html:text></td>
      <td class="datos"><bean:message key="comision.maternoCmta"/></td>
      <td><html:text property="txtMaternoCmta" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"></html:text></td>
  	</tr>
  </table>
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr height="23">
      <td>
        <a href="#" type="button" class="boton" id="btnConsultar" onclick="jsSubmit('consultarCom')" >
		  <bean:message key="boton.consultar"/>
		</a>&nbsp;
		<a href="#" type="button" class="boton" id="btnLimpiar" onclick="jsSubmit('limpiarCom')" >
		  <bean:message key="boton.limpiar"/>
		</a>
      </td>
    </tr>       
  </table> 
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr>
      <td align="center">
        <display:table name="frmComision.lsComisionistas"  pagesize="5" id="row" class="EstiloFM"
		  requestURI="/comision/Comision.do" style="Width:580px; text-align: center;">		  
		  <display:column title="RFC" style="Width:150px; text-align: center;"  ><a>${row.comRfc}</a></display:column>
		  <display:column title="Nombre del Comisionista" style="Width:350px; text-align: left;"  >
			<a>${row.nombre}&nbsp;${row.paterno}&nbsp;${row.materno}</a>
		  </display:column>
		  <display:column title="Tipo" style="Width:350px; text-align: left;"  >
			<a>${row.fmatfTCatTipoComisionista.descripcion}</a>
		  </display:column>
		  <display:column title="Cuenta" style="Width:350px; text-align: left;"  >
			<a>${row.numCuenta}</a>
		  </display:column>
		  <display:column title="" style="Width:80px; text-align: center;"  >
			<a href="javaScript:jsAsignar('asignar','${row.idComisionista}')"><bean:message key="comision.asignar"/></a>
		  </display:column>
		</display:table>
	  </td>
    </tr>       
  </table>
  
  </logic:equal>
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit">Asignación y Pago de Comisiones</td>            
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <table id="comis" width="1190" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr class="datosConFondo">
      <td width="250" align="center"><bean:message key="comision.nombreComisionista"/></td>
      <td width="100" align="center"><bean:message key="comision.tipoComisionista"/></td>
      <td width="100" align="center"><bean:message key="comision.fechaAsignacon"/></td>
      <td width="110" align="center"><bean:message key="comision.asignada"/></td>
      <td width="110" align="center"><bean:message key="comision.pagada"/></td>
      <td width="110" align="center"><bean:message key="comision.saldo"/></td>
      <td width="110" align="center"><bean:message key="comision.pagar"/></td>
      <td width="120" align="center"><bean:message key="comision.forma"/></td>
      <td width="150" align="center">
	      <a title="Mostrar Pagos" href="javaScript:jsMuestraPagos('muestraPagos','S')">
	        <img src="<%=request.getContextPath()%>/media/images/query.png" width="24" height="24" border="0">
	      </a>
	      <a title="Agregar Comisionistas" href="javaScript:jsMuestraCmta('muestraCmta','S')">
	        <img src="<%=request.getContextPath()%>/media/images/addusers.png" width="24" height="24" border="0">
	      </a>
	      <bean:message key="comision.comisionista"/>
	  </td>
	  <td width="0" align="center">&nbsp;</td>
	  
    </tr>
    
    <logic:notEmpty name="frmComision" property="orderList">
	  <logic:iterate id="comisionBean" name="frmComision" property="orderList" type="finanmadrid.beans.comision.ComisionBean" indexId="inx">
	  	<tr class="datos<bean:write name="comisionBean" property="registroPar"/>">
	  	  <td align="left"><bean:write name="comisionBean" property="nombreCmta"/></td>
	  	  <td align="center"><bean:write name="comisionBean" property="tipoCmta"/></td>
	      <td align="center"><bean:write name="comisionBean" property="fechaAsignacion"/></td>
          <td align="center">
			 <html:text name="comisionBean" property="asignada" size="10" maxlength="10" styleClass="datosTxtEntrada" onkeypress="return KeyPressNum2(10,2,this)"
			 onfocus="this.value=strQuitaComas(this.value)" onblur="jsMaxComision(this,'${comisionBean.tipoCmta}');" indexed="true"/>
          </td>
          <td align="center"><bean:write name="comisionBean" property="pagada"/></td>
          <td align="center"><bean:write name="comisionBean" property="pendiente"/></td>
          <td align="center">
            <html:text name="comisionBean" property="pagar" size="10" maxlength="10" styleClass="datosTxtEntrada" onkeypress="return KeyPressNum2(10,2,this)"
			 onfocus="this.value=strQuitaComas(this.value)" onblur="jsValidaPago('${comisionBean.pendiente}',this.value,'${inx}');" indexed="true"/>
          </td>
          <td align="center">
          	<bean:write name="comisionBean" property="formaPago"/>
          </td>
          <td align="center">
            <a title="Detalle de Pagos" href="javaScript:jsAbrirPagos('muestraPagos','S','${comisionBean.idComisionista}')">
              <img src="<%=request.getContextPath()%>/media/images/consultar.png" width="20" height="18" border="0">
            </a>&nbsp;
            <a title="Asignar Comisión" href="javaScript:jsAsignarCom('asignarComision','${inx}','${comisionBean.idComisionista}','${comisionBean.tipoCmta}')">
              <img src="<%=request.getContextPath()%>/media/images/asignar.png" width="20" height="18" border="0">
            </a>&nbsp;
            <a title="Pagar Comisión" href="javaScript:jsPagarCom('pagarComision','${inx}','${comisionBean.idComisionista}','${comisionBean.tipoCmta}','${comisionBean.pagada}')">
              <img src="<%=request.getContextPath()%>/media/images/pagar.png" width="20" height="18"  border="0">
            </a>&nbsp;
            <a title="Eliminar Comisionista" href="javaScript:jsEliminarCmta('eliminarCmta','${comisionBean.idComisionista}')">
              <img src="<%=request.getContextPath()%>/media/images/eliminar.png" width="20" height="18" border="0">
            </a>
          </td>
          <td align="center">
			 <html:hidden name="comisionBean" property="tipoCmta" styleClass="datosTxtEntrada" indexed="true"/>
          </td>
        </tr>
	  </logic:iterate>
    </logic:notEmpty>
  </table>  
  <logic:equal name="frmComision" property="muestraPagos" value="S">
  
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="comision.consultaPagos"/>
              <a title="Ocultar Pagos" href="javaScript:jsMuestraPagos('muestraPagos','N')">
                <img src="<%=request.getContextPath()%>/media/images/uparrow-1.png"  border="0">
              </a>
            </td>            
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr>
      <td align="center">
	    <display:table name="frmComision.lstConsultaPago" pagesize="5" id="row" class="EstiloFM"
	      	requestURI="/comision/Comision.do" style="Width:740px; text-align: center;">
	      <display:column property="fechaPago" title="Fecha de Pago" style="Width:120px; text-align: center;" format="{0,date,dd/MM/yyyy}"/>
		  <display:column title="Comisionista"  style="Width:250px; text-align: left;" >		
		    <a>${row.relComisionistaOperaciones.id.catComisionistas.nombre} ${row.relComisionistaOperaciones.id.catComisionistas.paterno} ${row.relComisionistaOperaciones.id.catComisionistas.materno}</a>
		  </display:column>
		  <display:column property="importePago" title="Importe de Pago" style="Width:120px; text-align: center;" format="$ {0,number,###,###,##0.00}"/>
		  <display:column title="Forma de Pago" style="Width:120px; text-align: center;">
		    <a>${row.catFormasPago.descripcion}</a>
		  </display:column>  
		  <display:column title=""  style="Width:70px; text-align: center;" >
		    <a title="Recibo PDF" href="javaScript:jsReciboPDF('${row.idPagoComision}','${row.relComisionistaOperaciones.id.catComisionistas.fmatfTCatTipoComisionista.idTipoComisionista}','${row.relComisionistaOperaciones.id.catComisionistas.idComisionista}')">
		      <img src="<%=request.getContextPath()%>/media/images/acrobat.png" width="20" height="20" border="0">
            </a>&nbsp;
		    <a title="Cancelar Pago" href="javaScript:jsCancelar('CancelarPago','${row.idPagoComision}')">
		      <img src="<%=request.getContextPath()%>/media/images/eliminar.png" width="18" height="17" border="0">
            </a>
		  </display:column>
	    </display:table>
	  </td>
    </tr>       
  </table>
  
  
  </logic:equal>
  <html:hidden name="frmComision"  property="op"/>
  <html:hidden name="frmComision" property="idOper"/>
  <html:hidden name="frmComision" property="idComisionista"/>
  <html:hidden name="frmComision" property="idLst"/>
  <html:hidden name="frmComision" property="muestraCmta"/>
  <html:hidden name="frmComision" property="muestraPagos"/>
  <html:hidden name="frmComision" property="idPagoCom"/>
  <html:hidden name="frmComision" property="txtComisionPagada"/>
  <html:hidden name="frmComision" property="txtComisionIni"/>
  <html:hidden name="frmComision" property="finalComision"/>
  <html:hidden name="frmComision" property="pagadaComision"/>

  <html:hidden name="frmComision" property="fechaInicio" styleId="fechaInicio"/>
  <html:hidden name="frmComision" property="fechaFin" styleId="fechaFin" />
  <html:hidden name="frmComision" property="cboHoraIni" styleId="cboHoraIni" />
  <html:hidden name="frmComision" property="cboMinIni" styleId="cboMinIni"/>
  <html:hidden name="frmComision" property="cboHoraFin" styleId="cboHoraFin" />
  <html:hidden name="frmComision" property="cboMinFin" styleId="cboMinFin"/>
  
</html:form>
</body>
</html>
