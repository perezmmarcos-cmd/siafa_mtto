<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>
function jsSubmit(op){
	if(op == 'Aplicar'){
		frmConsultaCobros.op.value = op;
		mostrarMascara();
		frmConsultaCobros.submit();
	}else{
		frmConsultaCobros.op.value = op;
		mostrarMascara(); 
		frmConsultaCobros.submit();
	}
}

function jsConsultar(op){

frmConsultaCobros.op.value = op;
//alert(frmConsultaCobros.txtFechaPago.value);
//alert(frmConsultaCobros.txtFechaPagoFinal.value);

	if(frmConsultaCobros.txtFechaPago.value != "" && frmConsultaCobros.txtFechaPagoFinal.value != "") {
    	if (comparaFecha(frmConsultaCobros.txtFechaPago, frmConsultaCobros.txtFechaPagoFinal,"Fecha Final Pago menor a Fecha Inicial Pago")){
  			mostrarMascara(); 
  			frmConsultaCobros.submit();
    	} else return;
  	}else if (frmConsultaCobros.txtFechaPago.value != "" && frmConsultaCobros.txtFechaPagoFinal.value == ""){
  		alert('Fecha Pago Final requerida');
  		return;
  	}else if (frmConsultaCobros.txtFechaPago.value == "" && frmConsultaCobros.txtFechaPagoFinal.value != ""){
		alert('Fecha Pago Inicial requerida');
  		return;
  	}

mostrarMascara(); 
frmConsultaCobros.submit();
}

function jsAplicar(op){  
  if(!confirm("Confirma Ejecución de Aplicación de Pagos: ")){
	return;
  }
  jsSubmit(op)
}

function jsTerminar(){  
  if(!confirm("Confirma que la Aplicacion de Cobros del dia ha concluido ? ")){
	return;
  }
  jsSubmit('terminar')
}

function jsCierreContableActivo(){  
	  if(!confirm("Confirma que desea cambiar el estatus del cierre contable ? ")){
		return;
	  }
	  jsSubmit('cierreActivo')
}

function jsVer(idProsOper){
	window.open("<%=request.getContextPath()%>/Moratorios.do?idProsOper="+idProsOper,"",
		"menubar=NO,status=yes,resizable=YES,toolbar=YES,location=NO");
}

function jsVerAmortiza(idOper)
{
	window.open("<%=request.getContextPath()%>/consultas/Tabla.do?idOper="+idOper,"",
		"menubar=NO,status=yes,resizable=YES,toolbar=YES,location=NO");
}

function jsVerDetalle(idProsOper)
{
	window.open("<%=request.getContextPath()%>/consultas/ConsultaD.do?idProsOper="+idProsOper,"",
		"menubar=NO,status=yes,resizable=YES,toolbar=YES,location=NO");
}

function markChangedValidar(chkbox)
{	
	mostrarMascara();//fnMensajeProcesandoNew('<%=request.getContextPath()%>');
  	if (chkbox.checked)
  	{
    	for (var i=0;i < document.frmConsultaCobros.numReg.value ;i++) 
    	{
      		var pTag1 = document.getElementById('cobrosBean['+i+'].validar');
      		if (pTag1.disabled!=true)
        		pTag1.checked = true;
    	}
  	} else {
    	for (var i=0;i < document.frmConsultaCobros.numReg.value ;i++) 
    	{
      		var pTag1 = document.getElementById('cobrosBean['+i+'].validar');
      		if (pTag1.disabled!=true)
        		pTag1.checked = false;
    	}
  	}
  	iniciaMascara();//MM_terminaProcesandoInfo();
} 

function markChanged(chkbox)
{	
	mostrarMascara();//fnMensajeProcesandoNew('<%=request.getContextPath()%>');
  	if (chkbox.checked)
  	{
    	for (var i=0;i < document.frmConsultaCobros.numReg.value ;i++) 
    	{
      		var pTag1 = document.getElementById('cobrosBean['+i+'].aplicar');
      		if (pTag1.disabled!=true)
        		pTag1.checked = true;
    	}
  	} else {
    	for (var i=0;i < document.frmConsultaCobros.numReg.value ;i++) 
    	{
      		var pTag1 = document.getElementById('idACh'+i); 
      		if (pTag1.disabled!=true)
        		pTag1.checked = false;
    	}
  	}
  	iniciaMascara();//MM_terminaProcesandoInfo();
} 

function verificaTipo(tipo, idProsOper, idx, idDetCobro){
  var pTag1 = document.getElementById('cobrosBean['+idx+'].aplicar');  
  if (tipo.value == 9 || tipo.value == 10 || tipo.value == 0) {    
    pTag1.checked = false;
    Habilitacombo(pTag1,false);
  } else {
    pTag1.checked = true;
    Habilitacombo(pTag1,true);    
  }
  if (tipo.value == 4 || tipo.value == 5 || tipo.value == 6) {
    document.getElementById('liquida'+idx).style.display='block';   
  } else {
    document.getElementById('liquida'+idx).style.display='none';
  }
}

function jsVerLiquida(idProsOper,idDetCobro) 
{
	if(idProsOper == "" || idDetCobro == "")
	{
		alert("<%=Mensajes.messages.getMessage("msg.noOperaDatos")%>");
		return;
	}
  	window.open("<%=request.getContextPath()%>/mdoProcesos/cobros/CalculaLiquidacion.do?idProsOper="+idProsOper+"&idDetCobro="+idDetCobro,"","menubar=NO,status=yes,resizable=YES,toolbar=YES,location=NO");
}

</script>
</head>
<body onLoad="iniciaMascara();">
	
	
		<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0">
			<tr>
				<td class="LabelRed" align="center"><bean:write name="frmConsultaCobros" property="mensajeProcesoTerminado"/></td>
			</tr>
		</table>	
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
	<div id="divBody">
		<html:form method="POST" action="/mdoProcesos/cobros/ConsultaCobros">
		  <table width="1200" border="0" cellspacing="0" cellpadding="0" align="center">
		    <tr>
		      <td>
		        <table width="100%" border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td class="TitPrinc" align="center">Aplicar Cobros</td>
		          </tr>
		        </table>
		      </td>      
		    </tr>
		    <tr>
				<td class="Estilo3" align="left">
					<logic:messagesPresent>
						<html:messages id="error">
							<bean:write name="error" />
						</html:messages>
					</logic:messagesPresent>
				</td>
			</tr>
			<tr>
				<td class="mensaje" align="left">
					<logic:messagesPresent message="true">
						<html:messages id="message" message="true">
							<bean:write name="message" />
						</html:messages>
					</logic:messagesPresent>
				</td>
			</tr>	
		    <tr>
		      <td>
		        <table width="1170" border="0" cellspacing="0" cellpadding="0" align="center">
		          <tr height="30">
		            <td width="110" class="datos">Inicial</td>
		            <td width="135">
		              <html:text property="txtFechaPago" styleId="idFechaPago" size="13" readonly="true" styleClass="datosTxtEntrada"/>&nbsp;
		              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario" border="0"/>              
		                <script type="text/javascript">
		                  Calendar.setup({
		                  inputField : "idFechaPago",
		                  ifFormat   : "%d/%m/%Y",
		                  button     : "imgCalendario"});
		                </script>
		            </td> 
		            <td width="20">&nbsp;</td>
		            
		            <td width="110" class="datos">Final</td>
		            <td width="135">
		              <html:text property="txtFechaPagoFinal" styleId="idFechaPagoFinal" size="13" readonly="true" styleClass="datosTxtEntrada"/>&nbsp;
		              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendarioFinal" border="0"/>              
		                <script type="text/javascript">
		                  Calendar.setup({
		                  inputField : "idFechaPagoFinal",
		                  ifFormat   : "%d/%m/%Y",
		                  button     : "imgCalendarioFinal"});
		                </script>
		            </td> 
		            <td width="20">&nbsp;</td>		            
		            
		            <td width="100" class="datos" align="left" >Contrato</td>
		            <td width="100"><html:text property="txtReferencia" size="20" styleClass="datosTxtEntrada"/></td>      
		            <td width="20">&nbsp;</td>
		            <td width="100" class="datos">Banco</td>            
		            <td width="130">
		              <html:select property="cboBancos" style="Width:170px;" onchange="jsSubmit('Banco')">
		                <html:option key="seleccionar" value=""></html:option>
		                <html:optionsCollection property="lstBancos" label="nombre" value="valor"/>
		              </html:select>
		            </td>             
		            <td width="20">&nbsp;</td>
		            <td width="100" class="datos">
		              
		                Tipo Archivo
		              
		            </td>
		            <td width="100">
		              
		                <html:select property="cboTipoArchivo" style="Width:110px;" >
		                   <html:option key="seleccionar" value=""></html:option>
		                  <html:optionsCollection property="lstTipoArchivo" label="nombre" value="valor"/>
		                </html:select>
		              
		            </td>                                          
		          </tr>
		          <tr>
		            <td width="110" class="datos">Tipo Aplicacion</td>            
		            <td width="135">
		              <html:select property="cboTipoAplicacion" style="Width:170px;" >
		                <html:option key="seleccionar" value=""></html:option>
		                <html:optionsCollection property="lstTipoAplicacionF" label="nombre" value="valor"/>
		              </html:select>
		            </td>
		            <td width="20">&nbsp;</td>
		            <td width="100" class="datos">Aplicar</td>            
		            <td width="100">
		              <html:select property="cboAplicar" style="Width:50px;" >
		                <html:optionsCollection property="lstAplicar" label="nombre" value="valor"/>
		              </html:select>
		            </td>
		            <td width="20">&nbsp;</td>
		            <td width="100" class="datos">Nombre Archivo</td>            
		            <td colspan="3"><html:text property="txtArchivo" size="53" styleClass="datosTxtEntrada"/></td>
		            <td colspan="4"><html:textarea readonly="true" property="leyendaCandado" rows="3" cols="43"></html:textarea>            
		          </tr>
		          <tr>
		            <td colspan="8" class="datos"><bean:write name="frmConsultaCobros" property="msg"/></td>
		          </tr>  
		        </table>
		      </td>      
		    </tr>
		    <tr>
		      <td>
		        <table width="1170" border="0" cellspacing="0" cellpadding="0" align="center">
		          <tr>
		            <td>
		              <botonTag:boton   action="Consultar" id="Consultar" call="JavaScript:jsConsultar('Consultar');" page="pgConsulta_cobro_Archivos_Bancos" key="btnConsultarArchivoBancos"  />
					  <!-- Botón Consultar -->
					  <botonTag:boton   action="Limpiar" id="Limpiar" call="JavaScript:jsSubmit('Limpiar');" page="pgConsulta_cobro_Archivos_Bancos" key="btnLimpiarArchivoBancos"  />
					  <!-- Botón Consultar -->
		              <logic:equal name="frmConsultaCobros" property="muestraGuardar" value="S">
		                <html:button property="btnGuardar" value="Guardar" styleClass="boton" onclick="jsSubmit('Guardar')"/>
		              </logic:equal>
		              <html:button property="btnAplicar" value="Aplicar" styleClass="boton" onclick="jsAplicar('Aplicar')"/>
		    		</td>
					<td class="datos" align="right">
			          <html:button property="btnAplicar" value="Terminar" styleClass="boton" onclick="jsTerminar()"/>
			          <html:text name="frmConsultaCobros"  property="mensajeTerminoAplicacionDelDia"  />
					</td>
					<td class="datos" align="right">
			          <html:button property="btnAplicar" value="Cierre" styleClass="boton" onclick="jsCierreContableActivo()"/>
			          <html:text name="frmConsultaCobros"  property="leyendaCierreActivoParaRenovaciones"  />
					</td>
		          </tr>
		        </table>
		      </td>      
		    </tr>
		    <tr height="15">
		      <td></td>      
		    </tr>
		    
    	   <tr align="center">
            <td colspan="4"><html:textarea readonly="true" property="mensajesProcesosCobros" rows="3" cols="60" style="background-color: lightgray;"></html:textarea>
           </tr>  
		    
		    <tr>
		      <td>
		       <table width="1250" align="center" border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td width="50"></td>
		            <td width="1200">
		              <table width="1200" align="left" border="0" cellspacing="0" cellpadding="0">
		                <tr class="datosConFondo">
		                  <td width="120" align="center">Contrato</td>
		                  <td width="120" align="center"><bean:message key="cargaCobros.referencia"/></td>
		                  <td width="80" align="center"><bean:message key="cargaCobros.fecha_pago"/></td>
		                  <td width="100" align="center"><bean:message key="cargaCobros.pago"/></td>
		                  <td width="100" align="center"><bean:message key="cargaCobros.mensualidad"/></td> 
		                  <td width="140" align="center"><bean:message key="cargaCobros.tipoAplicacion"/></td>
		                  <td width="60" align="center"><bean:message key="cargaCobros.liquidar"/></td>
		                  <td width="80" align="center"><bean:message key="cargaCobros.impagados"/></td>
		                  <td width="90" align="center"><bean:message key="amortizacion.amortizacion"/></td>
		                  <td width="70" align="center"><bean:message key="cargaCobros.consulta"/></td>
		                  <td width="90" align="center"><bean:message key="cargaCobros.status"/></td>
		                  <td width="80" align="center"><bean:message key="cargaCobros.validar"/>
		                  	<html:checkbox property="checkbox" styleClass="datosConFondo" onclick="markChangedValidar(this);" value="N"/>
		                  </td>
		                  <td width="70" align="center"><bean:message key="cargaCobros.aplicar"/>
		                    <html:checkbox property="checkbox" styleClass="datosConFondo" onclick="markChanged(this);" value="S"/>
		                  </td>
		                  <td width="30">&nbsp;</td>
		                </tr> 
		              </table>
		            </td>
		          </tr>
		          <tr>
		            <td></td>
		            <td>
		              <div style="width:1218px; height:236px; overflow: auto;">
		                <table width="1200" align="left" border="0" cellspacing="0" cellpadding="0">
			            
			              <logic:notEmpty name="frmConsultaCobros" property="orderList">
				                <logic:iterate id="cobrosBean" name="frmConsultaCobros" property="orderList" 
				                  type="finanmadrid.beans.procesos.cobros.CobrosBean" indexId="inx">
				                  <tr class="datos<bean:write name='cobrosBean' property='registroPar'/>">
			                        <td width="120" align="center"><bean:write name="cobrosBean" property="contrato"/></td>
			                        <td width="120" align="center">
			                        	<html:text name="cobrosBean" property="referencia" size="13" maxlength="14" styleClass="datosTxtEntrada"
			                        	 indexed="true"/>
			                        </td>
			                        <td width="80" align="center"><bean:write name="cobrosBean" property="fechaPago"/></td>
			                        <td width="100" align="center"><bean:write name="cobrosBean" property="impPagoF"/></td>
			                        <td width="100" align="center"><bean:write name="cobrosBean" property="impMesualidadF"/></td>
			                        
			                        <td width="140" align="center">
			                          <html:select name="cobrosBean" property="tipoA" style="Width:120px;" indexed="true" onchange="verificaTipo(this, '${cobrosBean.idProsOper}' ,'${inx}', '${cobrosBean.idDetCobro}')">
			                            <html:optionsCollection property="lstTipoAplicacion" label="nombre" value="valor"/>
			                          </html:select>
			                        </td>
			                        <td width="60" align="center">
			                          <div id="liquida${inx}" style="${cobrosBean.liquidaAplica}" >
			                            <a href="javaScript: jsVerLiquida('${cobrosBean.idProsOper}','${cobrosBean.idDetCobro}')">
			                              <bean:message key="cargaCobros.calcula"/>
			                            </a>
			                          </div>
			                        </td>
			                        <td width="80" align="center">${cobrosBean.lnkImpas}</td>
			                        <td width="90" align="center">
			                          <logic:notEmpty name="cobrosBean" property="idOper">
			                            <a href="javaScript: jsVerAmortiza('<bean:write name="cobrosBean" property="idOper"/>')">
			                            	<bean:message key="cargaCobros.ver"/>
			                            </a>
			                          </logic:notEmpty>
			                        </td>                        
			                        <td width="70" align="center">
			                            <a href="javaScript: jsVerDetalle('<bean:write name="cobrosBean" property="idProsOper"/>');">
			                            	<bean:write name="cobrosBean" property="detalleCobros"/>
			                            </a>
			                        </td>
			                        <td width="90" align="center"><bean:write name="cobrosBean" property="status"/></td>  
			                        <td width="70" align="center">
			                          <html:checkbox name="cobrosBean" styleId="idVCh${inx}" property="validar" value="S" indexed="true"/>                          
			                        </td>
			                        <td width="80" align="center">
			                          <html:checkbox name="cobrosBean" styleId="idACh${inx}" property="aplicar" value="S" indexed="true"/>                          
			                        </td>
			                        <td width="30" align="center">
			                          <logic:equal name="cobrosBean" property="modifico" value="S">
			                            <html:img page="/media/images/cuadro_verde.gif" height="10" width="10" />                    
			                          </logic:equal>
			                          <logic:equal name="cobrosBean" property="modifico" value="N">
			                            <html:img page="/media/images/cuadroRojo.gif" height="10" width="10" />                    
			                          </logic:equal>
			                          <html:hidden name="cobrosBean" property="idDetCobro" indexed="true"/>
			                          <html:hidden name="cobrosBean" property="contrato" indexed="true"/>
			                          <html:hidden name="cobrosBean" property="registroPar" indexed="true"/>
			                          <html:hidden name="cobrosBean" property="fechaPago" indexed="true"/>
			                          <html:hidden name="cobrosBean" property="impPagoF" indexed="true"/>
			                          <html:hidden name="cobrosBean" property="impMesualidadF" indexed="true"/>
			                          <html:hidden name="cobrosBean" property="impagados" indexed="true"/>
			                          <html:hidden name="cobrosBean" property="idOper" indexed="true"/>
			                          <html:hidden name="cobrosBean" property="idProsOper" indexed="true"/>
			                        </td>                    
			                      </tr>
			                    </logic:iterate>
		                  </logic:notEmpty>
		                  
		                  
		                </table>
		              </div>
		            </td>
		          </tr>
		        </table>
		      </td> 
		    </tr>
		  </table>  
		  <html:hidden property="op"/>
		  <html:hidden property="muestraTipo"/>
		  <html:hidden property="muestraGuardar"/>
		  <html:hidden property="numReg"/>
		  <html:hidden property="mensajeProcesoTerminado" styleId="mensajeProcesoTerminado"/>
		  
		</html:form>
	</div>
</body>
</html>
