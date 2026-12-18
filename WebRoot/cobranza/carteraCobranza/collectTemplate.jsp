<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@page import="java.util.Locale"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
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
  <script>window.open("<%=request.getContextPath()%>/CobranzaXLS","","menubar=NO,resizable=YES,toolbar=YES,location=NO");</script>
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

function jsInitCbos()
	{
		var tpends = document.getElementById("tpends");
		if(tpends == undefined )
			return;
		for(inx=0; inx<tpends.rows.length; inx++)
		{
			var cboCarte = document.getElementById("cboCartera" + inx);
			if(cboCarte  == undefined || cboCarte.value == "")
				continue;
			jsCartera(cboCarte);
		}	
	}
	
	function compare_dates(fecha, fecha2)
    {
        var xMonth=fecha.substring(3, 5);
        var xDay=fecha.substring(0, 2);
        var xYear=fecha.substring(6,10);
        var yMonth=fecha2.substring(3, 5);
        var yDay=fecha2.substring(0, 2);
        var yYear=fecha2.substring(6,10);
        if (xYear> yYear)
        {
            return(true)
        } else {
          if (xYear == yYear)
          { 
            if (xMonth> yMonth)
            {
                return(true)
            } else { 
              if (xMonth == yMonth)
              {
                if (xDay> yDay)
                  return(true);
                else
                  return(false);
              } else
                return(false);
            }
          } else
            return(false);
        }
    }

	var band=0;
	function validaCalendar(){
		if (frmCobranza.dtSalidaCarte.value == ""){
			band=1;
		} else{
			band=2;
		}
	}
	var menor=0;
	function validarMenorIgualFecha()
	{
		var ingresada=frmCobranza.dtSalidaCarte.value;//fecha de cierre
		var today;
		cobranza.getFechaServidor(function(data){
			today= data;
			/////////////////////////////////////inicio condición	
			if(today == ingresada)
			{
			alert("Fecha Cierre es igual a la fecha actual, Ingrese una fecha mayor");
			frmCobranza.dtSalidaCarte.value = "";
			}
			if (compare_dates(today, ingresada	))
			{
			 alert("Fecha Cierre es menor a la fecha actual, Ingrese una fecha mayor ");
			 frmCobranza.dtSalidaCarte.value = "";
			 menor++;
			}
			if (compare_dates(ingresada, today	))
			{ 
		 		var nulos=false;//en caso de regresar valores nulos
				var fechabase;//fecha de la base
				cobranza.getFechaCierre(function(data){
					fechabase= data;  
					if(fechabase == "")
					{
						//alert("Se colocara fecha de salida")
					} else {
						
						if(fechabase == ingresada )
						{
							frmCobranza.dtSalidaCarte.value = "";
						}
						if (compare_dates(fechabase, ingresada	) )
						{
							 var si=confirm("Fecha Cierre es menor a la fecha de salida, se cambiara del "+fechabase+" a "+ingresada+"."); 	
							 if(!si)
							 {
								 frmCobranza.dtSalidaCarte.value = "";
							 }
						} else {
							 var si=confirm("Fecha Cierre es mayor a la fecha de salida, se cambiara del "+fechabase+" a "+ingresada+".");	
							 if(!si)
							 {
								 frmCobranza.dtSalidaCarte.value = "";
							 }
						}
					}	
				});
			}
	    //////////////fin condición
		});

	}

	function jsSubmitAsignaCartera(op)
	{
		if(op == 'autoCarte' && band == 2 && menor == 0)
		{
			if(!confirm('<%=Mensajes.messages.getMessage("msg.confirmXAct", Mensajes.messages.getMessage("proc.splitCollect"))%>'))
			{
				return;
			}
			frmCobranza.minMonto.value = strQuitaComas(frmCobranza.minMonto.value);
			frmCobranza.maxMonto.value = strQuitaComas(frmCobranza.maxMonto.value);
		  	frmCobranza.op.value = op;
		  	jsSubmit(op);
		}else{
			alert("Antes de realizar la Operación, ingresa 'Fecha Cierre'")
		}
	}
	function jsSubmit(op)
	{
		if(op == 'join')
		{
			window.parent.frames['mainFrame'].location.href = '<%=request.getContextPath()%>/CobranzaJoin.do?op=init';
			return;
		}
		
		frmCobranza.minMonto.value = strQuitaComas(frmCobranza.minMonto.value);
		frmCobranza.maxMonto.value = strQuitaComas(frmCobranza.maxMonto.value);
	  	frmCobranza.op.value = op;
	  	mostrarMascara();
	  	frmCobranza.submit();
	}
	
	function jsClear(){
		
		var cajaDeTexto;
		cajaDeTexto = frmCobranza.dtSalidaCarte.value = "";
		cajaDeTexto.value = "";
		cajaDeTexto = document.getElementById("txtContrato");
		cajaDeTexto.value = "";
		cajaDeTexto = frmCobranza.txtCP.value = "";
		cajaDeTexto.value = "";
		cajaDeTexto = frmCobranza.cboEstado.value = "";
		cajaDeTexto.value = "";
		combo = frmCobranza.txtEmpCobra.value = "";
		cajaDeTexto.value = "";
		combo = frmCobranza.intImpagados.value = "";
		cajaDeTexto.value = "";
		combo = frmCobranza.minMonto.value = "";
		cajaDeTexto.value = "";
		combo = frmCobranza.maxMonto.value = "";
		cajaDeTexto.value = "";
		combo = frmCobranza.txtCliente.value = "";
		cajaDeTexto.value = "";
		combo = frmCobranza.txtPaterno.value = "";
		cajaDeTexto.value = "";
		combo = frmCobranza.txtMaterno.value = "";
		cajaDeTexto.value = "";
		combo = document.getElementById("cboCartera");
		combo.selectedIndex = "";
		combo = document.getElementById("txtEmpCobra");
		combo.selectedIndex = "";
		jsLoad();

	}
	
	function jsManualAsigna(id)
	{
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
	  	 	iniciaMascara();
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
		cobranza.getEmpsCarte(idCartera,function(data){
			jsFitCombo(cboEmpre,data);
			iniciaMascara();
		});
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
		cobranza.getCobraEmp(id,function(data){
			jsFitCombo(cboCobra,data);
			if(idCobra != "")
				cboCobra.value = idCobra;
			iniciaMascara();
		});
	}
	
	function jsPopJuridicoPDF(id){
	
	var contrato = document.getElementById('txtContrato').value;
	var actaJuridico = document.getElementById('txtActaJuridico').value;
	var tamanio = contrato.length;
	var elem = document.getElementById('hideJuridicos');
	var elem2 = document.getElementById('hideJuridicosActa');

	elem.style.display="block";
	elem2.style.display="block";
	
	if(contrato != "" && actaJuridico != ""){
	cobranza.getOperacion(contrato,function(result){
		if(result == 19)
		{
		window.open("<%=request.getContextPath()%>/ActaTraspasoJuridicoPDF.do?op=init&txtContrato="+contrato+"&txtActaJuridico="+actaJuridico,"","menubar=NO,resizable=YES,toolbar=YES,location=NO");
		elem.style.display="none";
		elem2.style.display="none";
		document.getElementById('txtActaJuridico').value = "";
		}else{
			alert("no es contrato valido");
		elem.style.display="none";
		elem2.style.display="none";
		document.getElementById('txtActaJuridico').value = "";
			
		}
	});
	}else{
		alert("Ingresa el contrato y la causa de traspaso");
		
	}
	}

	function jsCambioFechaFin(){
		var elemFecha = document.getElementById('hideFecha');
		if(frmCobranza.fechaCambioPeriodo.value == "" ){
			elemFecha.style.display="block";

		}
		if(frmCobranza.fechaCambioPeriodo.value != "" ){
			elemFecha.style.display="none";
			
			document.getElementById("fechaCambioPeriodo").value;
			document.getElementById("op").value = 'cambiarFechaPeriodo' ;
			document.forms[0].submit();
	  		alert("La fecha Salida cambia a: "+frmCobranza.fechaCambioPeriodo.value);
	  	}
	}
	
	function jsBorrarFecha(){
		document.getElementById("fechaCambioPeriodo").value = "";
	}
	
	function jsMoratorioMensual(){
		if(!confirm("Desea realizar la Asignación Masiva de Moratorios Mensual ? ")){
			return;	
		}else{
			document.getElementById("op").value = "moratorioMensual";
			mostrarMascara();
			document.forms[0].submit();
		}
	}
	
	
	function jsMoratorioDiario(){
		if(!confirm("Desea realizar la Asignación Masiva de Moratorios Diaria ? ")){
			return;	
		}else{
			document.getElementById("op").value = "moratorioDiario";
			mostrarMascara();
			document.forms[0].submit();
		}
	}
	
	
	function jsMoratorioRemover(){
		if(!confirm("Desea realizar la Eliminación Masiva de Moratorios ? ")){
			return;	
		}else{
			document.getElementById("op").value = "moratorioEliminar";
			mostrarMascara();
			document.forms[0].submit();
		}
	}
	
</script>
<title><bean:message key="titulo.cobranza" /></title>
</head>
<body onload="jsLoad();iniciaMascara();jsInitCbos();jsBorrarFecha();" onKeyDown="javascript:jsVerificarF5()">
<botonTag:maskDiv/>
	<div id="divBody">
	<html:form method="POST" action="Cobranza">
		<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td class="TitPrinc" align="center"><bean:message key="titulo.CarteraCobranza" /></td>
		  	</tr>
		  	<tr>
		  		<td>
		  			<table>
		  				<tr>
		  					<td class="datos"><bean:message key="contratoLabel" /></td>
		  					<td><html:text styleClass="datosTxtEntrada" onkeypress="return KeyPressNum(0,0,this)" property="txtContrato" styleId="txtContrato"/></td>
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
		  						<html:text styleClass="datosTxtEntrada" onkeypress="return KeyPressNum2(10,2,this)" property="intImpagados"/>
		  					</td>
		  					<td class="datos"><bean:message key="cobranza.montoImpagado" /></td>
		  					<td nowrap="nowrap">
		  						<html:text styleClass="datosTxtEntrada" onkeypress="return KeyPressNum2(10,2,this)" 
		  							property="minMonto" onfocus="this.value=strQuitaComas(this.value)" onblur="this.value=strPonComas(this.value)" />&nbsp;(min)&nbsp;
		  						<html:text styleClass="datosTxtEntrada" onkeypress="return KeyPressNum2(10,2,this)" 
		  							property="maxMonto" onfocus="this.value=strQuitaComas(this.value)" onblur="this.value=strPonComas(this.value)" />&nbsp;(max)
		  					</td>
		  				</tr>
		  				<tr>
		  					<td class="datos"><bean:message key="cobranza.cartera" /></td>
		  					<td>
		  						<html:select property="cboCartera" styleId="cboCartera" onchange="jsCartera(this.value,'')">
		  							<html:optionsCollection property="lstCartes" label="nombre" value="valor"/>
		  						</html:select>
		  					</td>
		  					<td class="datos"><bean:message key="cobranza.empresa" /></td>
		  					<td>
		  						<html:select property="txtEmpCobra" styleId="txtEmpCobra" onchange="jsCobrasEmp(this.value,'')">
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
							<td class="datos"><bean:message key="cobranza.fechaCierre" /></td>
		  					<td>
								<table>
							  		<tr>
								  		<td>
								  			<html:text property="dtSalidaCarte" styleId="idFecha" size="13" readonly="true"  onchange="validarMenorIgualFecha();" />&nbsp;
											<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario" border="0"/>              
						                	<script type="text/javascript">
							                  Calendar.setup({
							                  inputField : "idFecha",
							                  ifFormat   : "%d/%m/%Y",
							                  button     : "imgCalendario"});
						                	</script>
								  		</td>
									  	<td>	
					  						<botonTag:boton
					  							action="Asignar Cartera" 
					  							id="idAutoAsigna" 
					  							call="JavaScript:validaCalendar();JavaScript:jsSubmitAsignaCartera('autoCarte');"
					  							page="pgCarteraCobranza" 
					  							key="btnAsignarCartera" />
					  					</td>	
					  					<td>
					  						<botonTag:botonPendCobra>
					  						<botonTag:boton
					  							action="Cartera Pendiente" 
					  							id="idPendAsigna" 
					  							call="JavaScript:jsSubmit('autoPend');" 
					  							page="pgCarteraCobranza" 
					  							key="btnCarteraPendiente" />
					  						</botonTag:botonPendCobra>
					  					</td>
									</tr>
								</table>
		  					</td>
		  					<td>
		  						<botonTag:boton 
		  							action="Integracion carteras" 
		  							id="idCobraJoin" 
		  							call="JavaScript:jsSubmit('join');" />
		  					</td>
		  					<td>
		  						<botonTag:boton 
		  							action="Consultar" 
		  							id="idSearch" 
		  							call="JavaScript:jsSubmit('search');" />
		  					</td>
		  					<td>
		  						<botonTag:boton 
		  							action="Excel" 
		  							id="idExcel" 
		  							call="JavaScript:jsSubmit('expExcel');" 
		  							page="pgCarteraCobranza" 
		  							key="btnExcel" />
		  					</td>
		  					<td>
		  						<botonTag:boton 
		  							action="Reasignar" 
		  							id="idReasigna" 
		  							call="JavaScript:jsSubmit('reasignar');" />
		  					</td>
		  					<td>
		  						<botonTag:boton 
		  							action="Limpiar" 
		  							id="idClean" 
		  							call="JavaScript:jsClear();" />
		  					</td>
		  					<td>
	  						<a href="#" type="button" class="boton" onclick="jsPopJuridicoPDF('${oper.opera.operDB.prospectoOperaciones.idProsOper}');">Juridico PDF</a>	
	  					    </td>
	  					    <td>
	  						<a href="#" type="button" class="boton" onclick="jsCambioFechaFin();">Cambio Fecha</a>	
	  					    </td>
		  					<td>
					  		<div  id="ocultaAsignarCartera"  style="display:block;">
							</div>
							</td>	
	  					    
		  				</tr>
		  				<tr>
		  				<td class="datos">
		  				<br/><br/>
		  				<br/><br/>
		  					Asigna Moratorios día 6 :	
		  				</td>
		  				<td>
		  				<br/><br/>
		  				<br/><br/>
		  					<a href="#" type="button" class="boton" onclick="jsMoratorioMensual();">1.- Asignar Moratorios Mensual</a>	
	  					</td>
	  					
	  					<td class="datos">
		  				<br/><br/>
		  				<br/><br/>
		  					Asigna Moratorios 6-30:	
		  				</td>
	  					
	  					<td>
		  				<br/><br/>
		  				<br/><br/>
		  					<a href="#" type="button" class="boton" onclick="jsMoratorioDiario();">2.- Asignar Moratorios Diario</a>	
	  					</td>
	  					
	  					
	  					<td class="datos">
		  				<br/><br/>
		  				<br/><br/>
		  					Remover Moratorios no cobrados:	
		  				</td>
	  					
	  					<td>
		  				<br/><br/>
		  				<br/><br/>
		  					<a href="#" type="button" class="boton" onclick="jsMoratorioRemover();">3.- Remover Moratorios</a>	
	  					</td>
	  					
		  				<td>
		  				&nbsp;&nbsp;&nbsp;&nbsp;
		  				</td>
		  				<td>
		  				&nbsp;&nbsp;&nbsp;&nbsp;
		  				</td>
		  				<td>
		  				&nbsp;&nbsp;&nbsp;&nbsp;
		  				</td>
		  				<td>
		  				&nbsp;&nbsp;&nbsp;&nbsp;
		  				</td>
		  				<td>
		  				&nbsp;&nbsp;&nbsp;&nbsp;
		  				</td>
		  				<td>
		  				<div id="hideJuridicosActa" style="display:none;">
	  					    <table>
	  					    <tr>
			                <td class="datos" align="left"> 
				            Traspaso Juridico
				            </td>
	  					    </tr>
	  					    </table>
	  					</div>
		  				</td>
						<td>
	  					 	<div id="hideJuridicos" style="display:none;">
	  					    <table>
	  					    <tr>
	  					    <td>
	  					    <html:textarea property="txtActaJuridico" rows="2" cols="20" ></html:textarea>
	  					    </td>
	  					    </tr>
	  					    </table>
	  					    </div>
	  					</td>
	  					    <td>
							<div id="hideFecha" style="display:none;">
	  					    <table>
	  					    <tr>
	  					    <td>
	  					    Cambio Fecha Salida
	  					    </td>
	  					    <td>
								  			<html:text property="fechaCambioPeriodo" styleId="fechaCambioPeriodo" size="13" readonly="true"  />&nbsp;
											<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>              
						                	<script type="text/javascript">
							                  Calendar.setup({
							                  inputField : "fechaCambioPeriodo",
							                  ifFormat   : "%d/%m/%Y",
							                  button     : "imgCalendario2"});
						                	</script>
						    </td>
	  					    </tr>
	  					    </table>
	  					    </div>		  					    
							</td>
		  				</tr>
		  			</table>
		  		</td>
		  	</tr>
		  	<tr>
		  		<td>
					<table cellpadding="0" cellspacing="0" border="0" width="100%">
						<tr><td width="100%"><tiles:insert attribute="body" ignore="true"/></td></tr>
					</table>
				</td>
		  	</tr>
  		</table>		
  		<html:hidden property="op"/>
  		<html:hidden property="txtContrato" style="txtContrato"/>
  		<html:hidden property="txtActaJuridico" style="txtActaJuridico"/>
 	</html:form>
</div>
</body>
</html>