<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/procesosActivos.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>


<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1"><script>
    function jsVerificarF5(){
		var tecla=window.event.keyCode;
			if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
			}
	}
    
	function jsConsultar(){
		if( document.getElementById("nombreCliente").value == "" &&
			document.getElementById("paternoCliente").value == "" &&
			document.getElementById("maternoCliente").value == "" &&
			document.getElementById("fechaCobroInicial").value == "" &&
			document.getElementById("fechaCobroFinal").value == "" &&
			document.getElementById("fechaPromesaRealInicial").value == "" &&
		    document.getElementById("fechaPromesaRealFinal").value == "" &&
			document.getElementById("numeroContrato").value == "" &&
			document.getElementById("comboCartera").value == "" &&
			document.getElementById("comboEmpresa").value == "" &&
			document.getElementById("comboCobrador").value == "" )
		{
			alert("Ingresa información...");
		}else{
			document.getElementById("op").value="consultar";	
			mostrarMascara();
			document.forms[0].submit();		
		}
	}
	
	function jsReporte(){
		if(document.getElementById("nombreCliente").value == "" &&
			document.getElementById("paternoCliente").value == "" &&
			document.getElementById("maternoCliente").value == "" &&
			document.getElementById("fechaPromesaRealInicial").value == "" &&
		    document.getElementById("fechaPromesaRealFinal").value == "" &&
			document.getElementById("fechaCobroInicial").value == "" &&
			document.getElementById("fechaCobroFinal").value == "" &&
			document.getElementById("numeroContrato").value == "" &&
			document.getElementById("comboCartera").value == "" &&
			document.getElementById("comboEmpresa").value == "" &&
			document.getElementById("comboCobrador").value == "" )
		{
			alert("Ingresa información...");
		}else{
		document.getElementById("op").value="generarArchivo";	
		document.getElementById("subOp").value = "reportePromesas";
		document.forms[0].submit();		

		}
	}

	
// logica de combos
	function limpiaCombos2(){
		var i;
 			var indice = frmPromesasAdminCobranza.comboEmpresa.selectedIndex;
			if(indice==0)
		{
			borraCombos=false; 
			for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
		        {
		            frmPromesasAdminCobranza.comboCobrador.options.remove(i);
		        }
			for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
		        {
		            frmPromesasAdminCobranza.comboCobrador.options.remove(i);
		        }
			for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
		        {
				    frmPromesasAdminCobranza.comboCobrador.options.remove(i);
		        }
			for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
		        {
				    frmPromesasAdminCobranza.comboCobrador.options.remove(i);
		        }
			    frmPromesasAdminCobranza.comboCobrador.options.remove(1);
		}
	}




	function limpiaCombos(){
		var i;
 			var indice = frmPromesasAdminCobranza.comboCartera.selectedIndex;
 			if(indice==0)
		{
			borraCombos=false; 
			for(i=1;i<frmPromesasAdminCobranza.comboEmpresa.options.length; i++)
		        {
		            frmPromesasAdminCobranza.comboEmpresa.options.remove(i);
		        }
			for(i=1;i<frmPromesasAdminCobranza.comboEmpresa.options.length; i++)
		        {
		            frmPromesasAdminCobranza.comboEmpresa.options.remove(i);
		        }
			for(i=1;i<frmPromesasAdminCobranza.comboEmpresa.options.length; i++)
		        {
		            frmPromesasAdminCobranza.comboEmpresa.options.remove(i);
		        }
			 frmPromesasAdminCobranza.comboEmpresa.options.remove(1);
		}
	}

	function limpiaCombosSubmit(){

		frmPromesasAdminCobranza.comboCartera.options[0].selected = true
		var i;
 			var indice = frmPromesasAdminCobranza.comboCartera.selectedIndex;
				for(i=1;i<frmPromesasAdminCobranza.comboEmpresa.options.length; i++)
	        {
	            frmPromesasAdminCobranza.comboEmpresa.options.remove(i); 
	        }
		for(i=1;i<frmPromesasAdminCobranza.comboEmpresa.options.length; i++)
	        {
	            frmPromesasAdminCobranza.comboEmpresa.options.remove(i); 
	        }
		for(i=1;i<frmPromesasAdminCobranza.comboEmpresa.options.length; i++)
	        {
	            frmPromesasAdminCobranza.comboEmpresa.options.remove(i); 
	        }
		 frmPromesasAdminCobranza.comboEmpresa.options.remove(1);
	}

	function limpiaCombosSubmit2(){
		var i;
				var indice = frmPromesasAdminCobranza.comboEmpresa.selectedIndex;
		for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
	        {
	            frmPromesasAdminCobranza.comboCobrador.options.remove(i);
	        }
		for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
	        {
	            frmPromesasAdminCobranza.comboCobrador.options.remove(i);
	        }
		for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
	        {
			    frmPromesasAdminCobranza.comboCobrador.options.remove(i);
	        }
		for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
	        {
			    frmPromesasAdminCobranza.comboCobrador.options.remove(i);
	        }
		    frmPromesasAdminCobranza.comboCobrador.options.remove(1);
	}

	function limpiaCombosSubmit2(){
		var i;
 			var indice = frmPromesasAdminCobranza.comboEmpresa.selectedIndex;
		for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
	        {
	            frmPromesasAdminCobranza.comboCobrador.options.remove(i);
	        }
		for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
	        {
	            frmPromesasAdminCobranza.comboCobrador.options.remove(i);
	        }
		for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
	        {
			    frmPromesasAdminCobranza.comboCobrador.options.remove(i);
	        }
		for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
	        {
			    frmPromesasAdminCobranza.comboCobrador.options.remove(i);
	        }
		    frmPromesasAdminCobranza.comboCobrador.options.remove(1);
	}
				
	function borrarDependenciaCombo(){
			var i;
  			var indice = frmPromesasAdminCobranza.comboCartera.selectedIndex;
			for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
		        {
		            frmPromesasAdminCobranza.comboCobrador.options.remove(i);
		        }
			for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
		        {
		            frmPromesasAdminCobranza.comboCobrador.options.remove(i);
		        }
			for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
		        {
				    frmPromesasAdminCobranza.comboCobrador.options.remove(i);
		        }
			for(i=1;i<frmPromesasAdminCobranza.comboCobrador.options.length; i++)
		        {
				    frmPromesasAdminCobranza.comboCobrador.options.remove(i);
		        }
			    frmPromesasAdminCobranza.comboCobrador.options.remove(1);
	}
	
	function jsCartera(idCartera){
		if(idCartera == "")
			return;
		dwr.util.removeAllOptions(frmPromesasAdminCobranza.comboEmpresa);
		
		cobranza.getEmpsCarte(idCartera,function(data){
			if (data != null && typeof data == 'object')
			{	
				dwr.util.addOptions(frmPromesasAdminCobranza.comboEmpresa, data, function(dwrs){
				  	var anOption = document.createElement("OPTION") 
					anOption.text = dwrs.nombre; 
					anOption.value = dwrs.valor;
					frmPromesasAdminCobranza.comboEmpresa.options.add(anOption);
				});
			}
		});
	}
	
	 function jsCobrasEmp(id, idCobra){
		
			var cboCobra;
			cboCobra = frmPromesasAdminCobranza.comboCobrador;
			dwr.util.removeAllOptions(cboCobra);
			if(id == "")
				return;
			
			cobranza.getCobraEmp(id,function(data){
				
				jsFitCombo(cboCobra,data);
				if(idCobra != "")
					cboCobra.value = idCobra;
			});
	
	}
	 
	function jsFitCombo(cbo,data){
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
	
	
	function jsLimpiar(){
		document.getElementById("nombreCliente").value = "";
		document.getElementById("paternoCliente").value = "";
		document.getElementById("maternoCliente").value = "";
		document.getElementById("fechaCobroInicial").value = "";
		document.getElementById("fechaCobroFinal").value = "";
		document.getElementById("fechaPromesaRealInicial").value = "";
		document.getElementById("fechaPromesaRealFinal").value = "";
		document.getElementById("numeroContrato").value = "";
		document.getElementById("comboCartera").value = "";
		document.getElementById("comboEmpresa").value = "";
		document.getElementById("comboCobrador").value = "";
		document.getElementById("op").value = "";
		document.forms[0].submit();
	}
	
	
</script>
</head>
<body onload="limpiaCombos(); limpiaCombos2(); limpiaCombosSubmit(); limpiaCombosSubmit2();iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
	<html:form action="/PromesasCobranza" method="post">
		<table width="100%" align="center">
			<tr>
				<td align="center" class="TitPrinc">
					Reporte Administración Promesas de Pago
				</td>
			</tr>
		</table>
		
		  <table width="100%" align="center">
	      	<tr>
			  <td align="left" class="SubTit">
			  	Parametros de cliente
			  </td>
	      	</tr>
	      </table>
		
		  <table width="100%" align="center">
	 			<tr>
	 			<td class="datos">Contrato</td>
				<td>
					<nested:text name="frmPromesasAdminCobranza" property="numeroContrato" styleId="numeroContrato" styleClass="input-upper" size="20" maxlength="80" onkeypress="return KeyPressNum(0,0,this)" onblur="trimEspacios(this);"/>
				</td>
				<td class="datos">Nombre cliente</td>
				<td>
					<nested:text name="frmPromesasAdminCobranza" property="nombreCliente" styleId="nombreCliente" styleClass="input-upper" size="18" maxlength="18" onkeypress="return keyPressStr2(0)"/>
				</td>
				<td class="datos">Paterno cliente</td>
				<td>
					<nested:text name="frmPromesasAdminCobranza" property="paternoCliente" styleId="paternoCliente" styleClass="input-upper" size="18" maxlength="18" onkeypress="return keyPressStr2(0)"/>
				</td>
				<td class="datos">Materno cliente</td>
				<td>
					<nested:text name="frmPromesasAdminCobranza" property="maternoCliente" styleId="maternoCliente" styleClass="input-upper" size="18" maxlength="18" onkeypress="return keyPressStr2(0)"/>
				</td>
				
			</tr>
			</table>
		
			<table width="100%" align="center">
	      	<tr>
			  <td align="left" class="SubTit">
			  	Parametros de cartera
			  </td>
	      	</tr>
	        </table>
		
		
			<table width="100%" border="0">
	 			<tr>
				<td class="datos">Cartera</td>
				<td>
					<html:select property="comboCartera" onchange="limpiaCombos();borrarDependenciaCombo();jsCartera(this.value,'')">
						<html:optionsCollection property="listaCartera" label="nombre" value="valor"/>
					</html:select>
				</td>
				<td class="datos">Empresa</td>
				<td>
					<html:select property="comboEmpresa" onchange="limpiaCombos2();jsCobrasEmp(this.value,'lt')">
						<html:optionsCollection property="listaEmpresas" label="nombre" value="valor"/>
					</html:select>
				</td>
				<td class="datos">Cobrador</td>
				<td>
					<html:select property="comboCobrador" >
					<html:optionsCollection property="listaCobradores" label="nombre" value="valor"/>
					</html:select>
				</td>
			</tr>
			</table>
		
		
			<table width="100%" align="center">
	      	<tr>
			  <td align="left" class="SubTit">
			  	Parametros de fechas Cobros
			  </td>
	      	</tr>
	        </table>
		
		
		    <table width="100%" border="0">
	 			<tr>
	 			<td class="datos">Fecha Cobro Inicial</td>
                                    <td width="25%">
                                     <html:text property="fechaCobroInicial" styleId="fechaCobroInicial" size="13" readonly="true"
                                      styleClass="datosTxtEntrada"/>&nbsp;
                                     <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>              
                                       <script type="text/javascript">
                                         Calendar.setup({
                                         inputField : "fechaCobroInicial",
                                         ifFormat   : "%d/%m/%Y",
                                         button     : "imgCalendario1"});
                                       </script>
                                   </td>
	 			
				<td class="datos">Fecha Cobro Final</td>
                                    <td width="25%">
                                     <html:text property="fechaCobroFinal" styleId="fechaCobroFinal" size="13" readonly="true"
                                      styleClass="datosTxtEntrada"/>&nbsp;
                                     <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>              
                                       <script type="text/javascript">
                                         Calendar.setup({
                                         inputField : "fechaCobroFinal",
                                         ifFormat   : "%d/%m/%Y",
                                         button     : "imgCalendario2"});
                                       </script>
                                   </td>
                                   
			</tr>
			</table>
			  
			<table width="100%" align="center">
	      	<tr>
			  <td align="left" class="SubTit">
			  	Parametros de fechas Promesas
			  </td>
	      	</tr>
	        </table>  
			  
			  
			<table width="100%" border="0">
	 			<tr>
	 			<td class="datos">Fecha Promesa Inicial</td>
                                    <td width="25%">
                                     <html:text property="fechaPromesaRealInicial" styleId="fechaPromesaRealInicial" size="13" readonly="true"
                                      styleClass="datosTxtEntrada"/>&nbsp;
                                     <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario3" border="0"/>              
                                       <script type="text/javascript">
                                         Calendar.setup({
                                         inputField : "fechaPromesaRealInicial",
                                         ifFormat   : "%d/%m/%Y",
                                         button     : "imgCalendario3"});
                                       </script>
                                   </td>
	 			
				<td class="datos">Fecha Promesa Final</td>
                                    <td width="25%">
                                     <html:text property="fechaPromesaRealFinal" styleId="fechaPromesaRealFinal" size="13" readonly="true"
                                      styleClass="datosTxtEntrada"/>&nbsp;
                                     <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario4" border="0"/>              
                                       <script type="text/javascript">
                                         Calendar.setup({
                                         inputField : "fechaPromesaRealFinal",
                                         ifFormat   : "%d/%m/%Y",
                                         button     : "imgCalendario4"});
                                       </script>
                                   </td>
                                   
			</tr>
			</table>  
			  
			  
			  
			<table width="100%" align="center">
	      	<tr>
			  <td align="left" class="SubTit">
			  	Consulta de Información
			  </td>
	      	</tr>
	        </table>
	        
	        <table width="100%">
				<tr>
                <td class="datos">
                 	Consulta Promesas: <html:button property="btnSearch" value="Consultar" styleClass="boton"  onclick="jsConsultar();"/>
			    </td>
			    <td class="datos">
			    	Reporte XLS Promesas: <botonTag:boton action="Exportar" id="btnPromesas" call="jsReporte();" proceso="3" name="frmPromesasAdminCobranza" />								
			    </td>
			    <td class="datos">
                 	Limpiar Componentes: <html:button property="btnSearch" value="Limpiar" styleClass="boton"  onclick="jsLimpiar();"/>
			    </td>
			    </tr>
			</table>
			
			<table width="100%">
			<tr>
			<td align="left">
				<display:table 
				  name="listaPromesas"
				  id="iterador" 
				  pagesize="10"
				  class="EstiloFM" 
				  style="Width: 100%;"
				  requestURI="/PromesasCobranza.do"
				  >
					<display:column title="NUMERO CONTRATO" headerClass="hd11" style="Width:11.11%; text-align: center;">
						${iterador.numeroContrato}
					</display:column>
					<display:column title="NOMBRE CLIENTE" headerClass="hd11" style="Width:11.11%; text-align: center;" >
						${iterador.nombreCliente}
				    </display:column>
				    <display:column title="EMPRESA COBRANZA"  headerClass="hd11" style="Width:11.11%; text-align: center;">
						${iterador.empresaCobranza}
					</display:column>
					<display:column title="COBRADOR" headerClass="hd11" style="Width:11.11%; text-align: center;">
						${iterador.cobrador}								
					</display:column>
				    
					<display:column title="FECHA COBRO" headerClass="hd6" style="Width:11.11%; text-align: center;">
						<nested:write name="iterador"
				        property="fechaCobro"
				        formatKey="formato.fecha_tiempo" />
					</display:column>
					<display:column title="MONTO COBRO" headerClass="hd6" style="Width:11.11%; text-align: center;">
						<nested:write name="iterador" property="montoCobro" format="$###,##0.00"/>
					</display:column>
					
					<display:column title="FECHA CAPTURA" headerClass="hd6" style="Width:11.11%; text-align: center;">
						<nested:write name="iterador"
				        property="fechaCaptura"
				        formatKey="formato.fecha_tiempo" />
					</display:column>
					
					<display:column title="FECHA PROMESA" headerClass="hd6" style="Width:11.11%; text-align: center;">
						<nested:write name="iterador"
				        property="fechaPromesaReal"
				        formatKey="formato.fecha_tiempo" />
					</display:column>
					
					<display:column title="MONTO PROMESA" headerClass="hd6" style="Width:11.11%; text-align: center;">
						<nested:write name="iterador" property="montoPromesaReal" format="$###,##0.00"/>
					</display:column>
					
				</display:table>
		</td>
		</tr>
			
			
			</table>

		<nested:hidden name="frmPromesasAdminCobranza" property="op" styleId="op" />
		<nested:hidden name="frmPromesasAdminCobranza" property="subOp" styleId="subOp" />

		</html:form>
		</div>
</body>
</html>

