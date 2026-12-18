<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@page import="java.util.Locale"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
	int i=1;
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
  <script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
  <script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
  <script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<logic:equal name="frmCobranza" property="op" value="expExcel">
  <script>
  	window.open("<%=request.getContextPath()%>/CobranzaXLS","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
  </script>
</logic:equal>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	function jsPopJuridicoPDF(id)
	{
		var surl = "<%=request.getContextPath()%>";
			surl += "/ActaTraspasoJuridicoPDF.do?op=init";
		window.open(surl+"&idProsOper="+id,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=1300,height=700"); 
	}

	function jsSubmit(op)
	{
		if(op == 'autoCarte' || op == 'autoPend')
		{
			if(!confirm('<%=Mensajes.messages.getMessage("msg.confirmXAct", Mensajes.messages.getMessage("proc.splitCollect"))%>'))
			{
				return;
			}
		}
		
		frmCobranza.minMonto.value = strQuitaComas(frmCobranza.minMonto.value);
		frmCobranza.maxMonto.value = strQuitaComas(frmCobranza.maxMonto.value);
	  	frmCobranza.op.value = op;
	  	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	  	frmCobranza.submit();
	}
	
	function jsClear()
	{
		frmCobranza.txtContrato.value = "";
		frmCobranza.txtCP.value = "";
		frmCobranza.cboEstado.value = "";
		frmCobranza.txtEmpCobra.value = "";
		frmCobranza.intImpagados.value = "";
		frmCobranza.minMonto.value = "";
		frmCobranza.maxMonto.value = "";
		frmCobranza.txtCliente.value = "";
		frmCobranza.txtPaterno.value = "";
		frmCobranza.txtMaterno.value = "";
		jsLoad();
	}
	
	function jsManualAsigna(id)
	{
		fnMensajeProcesandoNew('<%=request.getContextPath()%>');
		cobranza.operaCobranza(id, function(data){
			wncotizador.close();
			frmCobranza.txtContrato.value = data[0];
			frmCobranza.txtCP.value = data[1];
			frmCobranza.cboEstado.value = data[2];
			frmCobranza.txtEmpCobra.value = data[3];
			frmCobranza.intImpagados.value = data[4];
			frmCobranza.txtCliente.value = data[7];
			frmCobranza.txtPaterno.value = data[8];
			frmCobranza.txtMaterno.value = data[9];
	  	 	var vo = document.getElementById('breasigna');
			if(vo != undefined)
				vo.style.display='block';
	  	 	vo = document.getElementById('ilcobra');
			if(vo != undefined)
	  	 		vo.style.display='block';
			vo = document.getElementById('iccobra');
			if(vo != undefined)
	  	 		vo.style.display='block';
	  	 	jsCobrasEmp(frmCobranza.txtEmpCobra.value, data[6]);
		});
	}
	
	function jsLoad()
	{
		frmCobranza.minMonto.value = strPonComas(frmCobranza.minMonto.value);
		frmCobranza.maxMonto.value = strPonComas(frmCobranza.maxMonto.value);
		var vo = document.getElementById('breasigna');
		if(vo != undefined)
  	 		vo.style.display='none';
  	 	vo = document.getElementById('ilcobra');
		if(vo != undefined)
  	 		vo.style.display='none';
		vo = document.getElementById('iccobra');
		if(vo != undefined)
  	 		vo.style.display='none';
	}
	
	function jsCartera(idCartera, idCarte)
	{
		if(idCartera == "")
			return;
		var cboEmpre;
		if(idCarte != "lt")
		{
			cboEmpre = frmCobranza.txtEmpCobra;
		}else{
			cboEmpre = frmCobranza.txtEmpCobraLt;
		}
		dwr.util.removeAllOptions(cboEmpre);
		fnMensajeProcesandoNew('<%=request.getContextPath()%>');
		cobranza.getEmpsCarte(idCartera,function(data){
			wncotizador.close();
			jsFitCombo(cboEmpre,data);
		});
	}
	function jsFitCombo(cbo,data)
	{
		if (data != null && typeof data == 'object')
			{	
				dwr.util.addOptions(cbo, data, function(dwrs){
				  	var anOption = document.createElement("OPTION") 
					anOption.text = dwrs.nombre; 
					anOption.value = dwrs.valor;
					cbo.options.add(anOption);
				});
			}
	}
	function jsCobrasEmp(id, idCobra)
	{
		var cboCobra;
		if(idCobra != "lt")
		{
			var vo = document.getElementById('iccobra');
			if(vo == undefined || vo.style.display =='none')
	  	 		return;
			cboCobra = frmCobranza.txtCobra;
		}else{
			cboCobra = frmCobranza.txtCobraLt;
		}
		dwr.util.removeAllOptions(cboCobra);
		if(id == "")
			return;
		fnMensajeProcesandoNew('<%=request.getContextPath()%>');
		cobranza.getCobraEmp(id,function(data){
			wncotizador.close();
			jsFitCombo(cboCobra,data);
			if(idCobra != "")
				cboCobra.value = idCobra;
		});
	}
	

</script>
<title><bean:message key="titulo.cobranza" /></title>
</head>
<body onload="jsLoad();" onKeyDown="javascript:jsVerificarF5()">
	<html:form method="POST" action="Cobranza">
		<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td class="TitPrinc" align="center"><bean:message key="titulo.cobranza" /></td>
		  	</tr>
		  	<tr>
		  		<td>
		  			<table>
		  				<tr>
		  					<td class="datos"><bean:message key="contratoLabel" /></td>
		  					<td>
		  						<html:text styleClass="datosTxtEntrada" onkeypress="return KeyPressNum(0,0,this)" property="txtContrato"/>
		  					</td>
		  					<td class="datos"><bean:message key="consultaComisiones.nombre" /></td>
		  					<td><html:text styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" property="txtCliente"/></td>
	      					<td class="datos"><bean:message key="criterios.paterno" /></td>
	      					<td><html:text styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" property="txtPaterno"/></td>
		      				<td class="datos"><bean:message key="criterios.materno" /></td>
		      				<td><html:text styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" property="txtMaterno"/></td>
		  				</tr>
		  				<tr>
		  					<td class="datos"><bean:message key="Actualiza.cp" /></td>
		  					<td><html:text styleClass="datosTxtEntrada" property="txtCP"/></td>
		  					<td class="datos"><bean:message key="domicilio.estado" /></td>
		  					<td align="left">
		  						<html:select property="cboEstado">
		  							<html:optionsCollection property="lstEdos" label="nombre" value="valor"/>
		  						</html:select>
		  					</td>
		  					<td class="datos"><bean:message key="cargaCobros.impagados" /></td>
		  					<td>
		  						<html:text styleClass="datosTxtEntrada" onkeypress="return KeyPressNum2(10,2,this)"
		  						 property="intImpagados"/>
		  					</td>
		  					<td class="datos"><bean:message key="cobranza.montoImpagado" /></td>
		  					<td nowrap="nowrap">
		  						<html:text styleClass="datosTxtEntrada" onkeypress="return KeyPressNum2(10,2,this)" 
		  							property="minMonto" onfocus="this.value=strQuitaComas(this.value)" onblur="this.value=strPonComas(this.value)" />&nbsp;
		  						<html:text styleClass="datosTxtEntrada" onkeypress="return KeyPressNum2(10,2,this)" 
		  							property="maxMonto" onfocus="this.value=strQuitaComas(this.value)" onblur="this.value=strPonComas(this.value)" />
		  					</td>
		  				</tr>
		  				<tr>
		  					<td class="datos"><bean:message key="cobranza.cartera" /></td>
		  					<td>
		  						<html:select property="cboCartera" onchange="jsCartera(this.value,'')">
		  							<html:optionsCollection property="lstCartes" label="nombre" value="valor"/>
		  						</html:select>
		  					</td>
		  					<td class="datos"><bean:message key="cobranza.empresa" /></td>
		  					<td>
		  						<html:select property="txtEmpCobra" onchange="jsCobrasEmp(this.value,'')">
		  							<html:optionsCollection property="lstEmpsCarte" label="nombre" value="valor"/>
		  						</html:select>
		  					</td>
		  					<td id="ilcobra" class="datos"><bean:message key="cobranza.cobrador" /></td>
		  					<td id="iccobra" >
		  						<html:select property="txtCobra">
		  							<html:optionsCollection property="lstCobras" label="nombre" value="valor"/>
		  						</html:select>
		  					</td>
		  				</tr>
		  			</table>
		  		</td>
		  	</tr>
			<tr><td>
				<table width="90%" border="0" cellpadding="0" cellspacing="0">
					<logic:messagesPresent>
						<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
					</logic:messagesPresent>
					<html:messages id="msg" message="true">
						<tr class="datos"><td><bean:write name="msg"/></td></tr>
					</html:messages>
				</table>
			</td></tr>
			<tr>
		  		<td>
		  			<table>
		  				<tr>
		  					<td>
		  						<logic:equal name="frmCobranza" property="ctable" value="ok">
		  							<html:button property="btnAutoCarte" 
		  						 	 style="width:150px" styleClass="boton" onclick="jsSubmit('autoCarte')">
										<bean:message key="cobranza.AutoAsigna"/>	
									</html:button>
		  						 	 
		  						 </logic:equal>
		  						 <logic:notEqual name="frmCobranza" property="ctable" value="ok">
		  							<logic:equal name="frmCobranza" property="rcable" value="ok">
			  							<html:button property="btnAutoPend" 
			  						 	 style="width:150px" styleClass="boton" onclick="jsSubmit('autoPend')">
											<bean:message key="cobranza.AutoPend"/>	
										</html:button>
			  						 	 
			  						 </logic:equal>
		  						 </logic:notEqual>
		  					</td>
		  					<td>
		  						<html:button property="btnSearch" 
		  						 styleClass="boton" onclick="jsSubmit('search')">
									<bean:message key="boton.consultar"/>	
								</html:button>
		  					</td>
		  					<td>
		  						<html:button property="btnSearch" styleClass="boton" onclick="jsSubmit('expExcel')">
									<bean:message key="expExcel"/>	
								</html:button>
		  					</td>
		  					<td>
		  						<div id="breasigna">
		  							<html:button property="btnAsgManual" styleClass="boton" onclick="jsSubmit('manualCarte')">
										<bean:message key="cobranza.ManualAsigna"/>	
									</html:button>
		  						</div>
		  					</td>
		  					<td>
		  						<html:button property="btnClear" styleClass="boton" onclick="jsClear()">
									<bean:message key="boton.limpiar"/>	
								</html:button>
		  					</td>
		  					<td>
		  						<html:button property="btnClear" styleClass="boton" onclick="jsClear()">
										<bean:message key="boton.limpiar"/>	
									</html:button>
		  					</td>
		  					<td>
		  						<html:button property="btnSim" value="Acta Traspaso Juridico" style="width:180px" styleClass="boton" onclick="jsPopJuridicoPDF('${oper.opera.operDB.prospectoOperaciones.idProsOper}')"/>
	
		  					</td>
		  					
		  				</tr>
		  			</table>
		  		</td>
		  	</tr>
		  	<logic:notEmpty name="frmCobranza" property="lstCobranza">
		  	<tr>
		  		<td>
		  			<table>
		  				<tr>
		  					<td class="datos"><bean:message key="cobranza.cartera" /></td>
		  					<td>
		  						<html:select property="txtCartera" onchange="jsCartera(this.value, 'lt')">
		  							<html:optionsCollection property="lstCartes" label="nombre" value="valor"/>
		  						</html:select>
		  					</td>
		  					<td class="datos"><bean:message key="cobranza.empresa" /></td>
		  					<td><html:select property="txtEmpCobraLt" onchange="jsCobrasEmp(this.value,'lt')" /></td>
		  					<td class="datos"><bean:message key="cobranza.cobrador" /></td>
		  					<td><html:select property="txtCobraLt" /></td>
		  					<td>
		  						<html:button property="btnReaLote" style="width:150px" styleClass="boton" onclick="jsSubmit('reaLote')" >
										<bean:message key="cobranza.AsignaLote"/>	
								</html:button>
		  					</td>
		  				</tr>
		  			</table>
		  		</td>
		  	</tr>
		  	<tr>
		  		<td>
		  			<table width="1100px">
		  			<thead>
		  				<tr>
		  					<th width="100px"><bean:message key="criterios.contrato"/></th>
		  					<th width="330px"><bean:message key="consultaComisiones.nombre"/></th>
		  					<th width="80px"><bean:message key="ConsultaD.numImpagados"/></th>
		  					<th width="100px"><bean:message key="cobroAmortizacion.adeudo"/></th>
		  					<th width="100px"><bean:message key="amortizacion.cobro"/></th>
		  					<th width="100px"><bean:message key="amortizacion.interes"/></th>
		  					<th width="100px"><bean:message key="amortizacion.moratorio"/></th>
		  					<th width="100px"><bean:message key="cobroAmortizacion.fechaCobro"/></th>
		  					<th width="90px"><bean:message key="cobranza.ManualAsigna"/></th>
		  				</tr>
		  			</thead>
		  			</table>
		  			<div style="width:1118px; height:236px; overflow: auto;">
		  			<table width="1100px">
		  			<tbody >
		  				<logic:iterate id="cobra" name="frmCobranza" property="lstCobranza"
		  				 type="finanmadrid.persistencia.pojo.VwConsultaCobranza" indexId="inx">
		  				 <tr class="<%if((i++)%2==0){%>datos1<%}else{%>datos2<%}%>">
		  				 	<td width="100px" align="center">
		  				 		<bean:write name="cobra" property="id.detalleCartera.id.operaciones.numeroContrato" />
		  				 		<html:hidden name="cobra" property="id.detalleCartera.id.operaciones.idOper" indexed="true"/>
		  				 	</td>
		  				 	<td width="325px">
		  				 		<bean:write name="cobra" property="id.vwClientesProspecto.nombre" />&nbsp;
		  				 		<bean:write name="cobra" property="id.vwClientesProspecto.paterno" />&nbsp;
		  				 		<bean:write name="cobra" property="id.vwClientesProspecto.materno" />
		  				 	</td>
		  				 	<td width="80px" align="center"><bean:write name="cobra" property="recibosImpagados" /></td>
		  				 	<td width="100px" align="right">
		  				 		<bean:write name="cobra" property="adeudo" />
		  				 	</td>
		  				 	<td width="100px" align="right">
		  				 		<bean:write name="cobra" property="cobro" />
		  				 	</td>
		  				 	<td width="100px" align="right"><bean:write name="cobra" property="interes" /></td>
		  				 	<td width="100px" align="right"><bean:write name="cobra" property="moratorio" /></td>
		  				 	<td width="100px" align="center"><bean:write name="cobra" property="ultimoCobro" format="dd/MM/yyyy"/></td>
		  				 	<td width="90px" align="center">
		  				 		<a href="javaScript:jsManualAsigna(<bean:write name='cobra'
		  				 		  property='id.detalleCartera.id.operaciones.idOper' />)" >
		  				 		  <bean:message key="cobranza.ManualAsigna" />
		  				 		</a>
		  				 	</td>
		  				 </tr>
		  				</logic:iterate>
		  			</tbody>	
		  			</table>
		  			</div>
		  		</td>
		  	</tr>
		  	</logic:notEmpty>
  		</table>
  		<html:hidden property="op"/>
	</html:form>
</body>
</html>