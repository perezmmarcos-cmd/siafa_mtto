
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>


<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html>
<head>

<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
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
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/scoring.js'></script>


<script type="text/javascript">

	function jsInsertarAsiento(){
		
		if(!confirm("¿Desea guardar el Ingreso?")){
			return;
 		}
		
		var validarEntrada = false;
		var tipoOperacion = '';
		
		if(document.getElementById("idCuenta").value != "" && document.getElementById("idCuentaSaneaVencidos").value == "" && 
				document.getElementById("idCuentaSaneaLiquidados").value == "" && document.getElementById("idCuentaSaneaFallidos").value == ""  ){
			validarEntrada = true;
			tipoOperacion = 'normal';
 		}
		
		if(document.getElementById("idCuenta").value == "" && document.getElementById("idCuentaSaneaVencidos").value != "" && 
				document.getElementById("idCuentaSaneaLiquidados").value == "" && document.getElementById("idCuentaSaneaFallidos").value == ""  ){
			validarEntrada = true;
			tipoOperacion = 'vencidos';
 		}
		
		if(document.getElementById("idCuenta").value == "" && document.getElementById("idCuentaSaneaVencidos").value == "" && 
				document.getElementById("idCuentaSaneaLiquidados").value != "" && document.getElementById("idCuentaSaneaFallidos").value == ""  ){
			validarEntrada = true;
			tipoOperacion = 'liquidados';
 		}
		
		if(document.getElementById("idCuenta").value == "" && document.getElementById("idCuentaSaneaVencidos").value == "" && 
				document.getElementById("idCuentaSaneaLiquidados").value == "" && document.getElementById("idCuentaSaneaFallidos").value != ""  ){
			validarEntrada = true;
			tipoOperacion = 'fallidos';
 		}
		
		if(validarEntrada == true){
			
			
				if(tipoOperacion == 'normal'){
					if(document.getElementById("idOper").value == ""   || document.getElementById("idCuenta").value == ""   ||
							document.getElementById("idTransaccion").value == ""   || document.getElementById("importeDinero").value == ""   ||
							document.getElementById("naturaleza").value == ""   || document.getElementById("reciboConta").value == ""   ||
							document.getElementById("reverso").value == "" ){
						
						alert("Ingrese todos los datos obligatorios");
					}else{
							document.getElementById("idOper").value;
							document.getElementById("idCuenta").value;
							document.getElementById("tipoReferencia").value;
							document.getElementById("idTransaccion").value;
							document.getElementById("subIdentificador").value;
							document.getElementById("importeDinero").value;
							document.getElementById("naturaleza").value;
							document.getElementById("reciboConta").value;
							document.getElementById("referencia").value;
							document.getElementById("reverso").value;
							document.getElementById("op").value="insertarAsiento";
							document.forms[0].submit();
					}
				}else if (tipoOperacion == 'liquidados'){
					
					
					 if(document.getElementById("idOper").value == ""   || document.getElementById("idCuentaSaneaLiquidados").value == ""   ||
						document.getElementById("importeDinero").value == ""   ||
						document.getElementById("naturaleza").value == ""   || document.getElementById("reciboConta").value == ""   ||
						document.getElementById("reverso").value == "" ){
					
						alert("Ingrese todos los datos obligatorios");
					}else{
							document.getElementById("idOper").value;
							document.getElementById("idCuentaSaneaLiquidados").value;
							document.getElementById("tipoReferencia").value;
							document.getElementById("idTransaccion").value;
							document.getElementById("subIdentificador").value;
							document.getElementById("importeDinero").value;
							document.getElementById("naturaleza").value;
							document.getElementById("reciboConta").value;
							document.getElementById("referencia").value;
							document.getElementById("reverso").value;
							document.getElementById("op").value="ingresarSaneamientoLiquidados";
							document.forms[0].submit();
					}
					
					
				}else if (tipoOperacion == 'fallidos'){
					
					
						if(document.getElementById("idOper").value == ""   || document.getElementById("idCuentaSaneaFallidos").value == ""   ||
								document.getElementById("importeDinero").value == ""   ||
								document.getElementById("naturaleza").value == ""   || document.getElementById("reciboConta").value == ""   ||
								document.getElementById("reverso").value == "" ){
							
							alert("Ingrese todos los datos obligatorios");
						}else{
								document.getElementById("idOper").value;
								document.getElementById("idCuentaSaneaFallidos").value;
								document.getElementById("tipoReferencia").value;
								document.getElementById("idTransaccion").value;
								document.getElementById("subIdentificador").value;
								document.getElementById("importeDinero").value;
								document.getElementById("naturaleza").value;
								document.getElementById("reciboConta").value;
								document.getElementById("referencia").value;
								document.getElementById("reverso").value;
								document.getElementById("op").value="ingresarSaneamientoFallidos";
								document.forms[0].submit();
						}
						
					}else if (tipoOperacion == 'vencidos'){
						
						 if(document.getElementById("idOper").value == ""   || document.getElementById("idCuentaSaneaVencidos").value == ""   ||
								document.getElementById("importeDinero").value == ""   ||
								document.getElementById("naturaleza").value == ""   || document.getElementById("reciboConta").value == ""   ||
								document.getElementById("reverso").value == "" ){
							
							alert("Ingrese todos los datos obligatorios");
						}else{
								document.getElementById("idOper").value;
								document.getElementById("idCuentaSaneaVencidos").value;
								document.getElementById("tipoReferencia").value;
								document.getElementById("idTransaccion").value;
								document.getElementById("subIdentificador").value;
								document.getElementById("importeDinero").value;
								document.getElementById("naturaleza").value;
								document.getElementById("reciboConta").value;
								document.getElementById("referencia").value;
								document.getElementById("reverso").value;
								document.getElementById("op").value="ingresarSaneamientoVigentesVencidos";
								document.forms[0].submit();
						}
						
					}
			
			
		}else{
			
			
			alert("seleccione solamente un combo de id_cuenta");
			
		}
		

		
	}

	function jsLimpiar(){
		
		
		document.getElementById("idOper").value = "";
		document.getElementById("idCuenta").value= "";
		document.getElementById("tipoReferencia").value= "";
		document.getElementById("idTransaccion").value= "";
		document.getElementById("subIdentificador").value= "";
		document.getElementById("importeDinero").value= "";
		document.getElementById("naturaleza").value= "";
		document.getElementById("reciboConta").value= "";
		document.getElementById("referencia").value= "";
		document.getElementById("reverso").value= "";
		
		document.getElementById("idCuentaSaneaVencidos").value= "";
		document.getElementById("idCuentaSaneaFallidos").value= "";
		document.getElementById("idCuentaSaneaLiquidados").value= "";
		document.getElementById("idContableEliminar").value= "";
		document.getElementById("fechaMes").value= "";
		document.getElementById("idOperElimina").value= "";
		document.getElementById("mensajeExito").value= "";
		document.getElementById("cuentasElimina").value= "";
		
		document.getElementById("numeroCuenta").value= "";
		document.getElementById("numeroCuentaLiquidados").value= "";
		document.getElementById("numeroCuentaFallidos").value= "";
		document.getElementById("numeroCuentaVigentes").value= "";
		document.getElementById("nombreTransaccion").value= "";
		
		document.getElementById("op").value="";
		document.forms[0].submit();
		
	}
	
	function jsAsientosGenerar(){
		if(!confirm("¿Desea generar csv?")){
			return;
 		}
		
		if(document.getElementById("idOper").value == "" ){
			alert("Ingrese el idOper...");
		}else{
			document.getElementById("idOper").value;
			document.getElementById("op").value="generarAsientosContables";
			document.forms[0].submit();
		}
		
	}
	
	function jsEliminarAsiento(){
		if(!confirm("¿Desea remover?")){
			return;
 		}
		
		if(document.getElementById("idContableEliminar").value == "" ){
			alert("Ingrese el idContableEliminar...");
		}else{
			document.getElementById("idContableEliminar").value;
			document.getElementById("op").value="eliminarAsiento";
			document.forms[0].submit();
		}

	}	
	
	
	
	function jsLlenarCuentasConTrnsaccion(){
		if(document.getElementById("idTransaccion").value != ""){
			document.getElementById("idTransaccion").value;
			document.getElementById("numeroCuenta").value = "";
			document.getElementById("op").value="llenarCuentasConTransaccion";
			document.forms[0].submit();
		}
	}
	
	function jsLlenarNumeroCuentaLiquidados(opt){
		if(opt != null){
			document.getElementById("idCuentaSaneaLiquidados").value = opt.value;
			document.getElementById("op").value="llenarCuentasNormalesLiquidados";
			document.forms[0].submit();
		}
	}
	
	function jsLlenarNumeroCuentaFallidos(opt){
		if(opt != null){
			document.getElementById("idCuentaSaneaFallidos").value = opt.value;
			document.getElementById("op").value="llenarCuentasNormalesFallidos";
			document.forms[0].submit();
			}
	}
	
	function jsLlenarNumeroCuentaVigentes(opt){
		if(opt != null){
			document.getElementById("idCuentaSaneaVencidos").value = opt.value;
			document.getElementById("op").value="llenarCuentasNormalesVigentes";
			document.forms[0].submit();
		}
	}
	
	
	
	function jsLlenarNumeroCuenta(opt){
		if(opt != null){
			document.getElementById("numeroCuenta").value = opt.value;
			document.getElementById("op").value="colocarCuentaNumerica";
			document.forms[0].submit();
		}
			
	}
	
	function jsEliminarSaneamientoLiquidados(){
		
		if(!confirm("Desea Eliminar contables saneamiento liquidados ? ")){
			return;
		}
		
		if(document.getElementById("idOperElimina").value == "" || document.getElementById("idOperElimina").value == null  || document.getElementById("cuentasElimina").value == "" || document.getElementById("cuentasElimina").value == null ){
			alert("favor de ingresar idOper y cuentas separado por comas");
		}else{
		    document.getElementById("idOperElimina").value;
		    document.getElementById("cuentasElimina").value;
			document.getElementById("op").value="eliminaSaneamientoLiquidados";
			document.forms[0].submit();
		}
	}
	
	function jsEliminarSaneamientoFallidos(){
		
		if(!confirm("Desea Eliminar contables saneamiento fallidos ? ")){
			return;
		}
		
		if(document.getElementById("idOperElimina").value == "" || document.getElementById("idOperElimina").value == null  || document.getElementById("cuentasElimina").value == "" || document.getElementById("cuentasElimina").value == null  ){
			alert("favor de ingresar idOper y cuentas separado por comas");
		}else{
		    document.getElementById("idOperElimina").value;
		    document.getElementById("cuentasElimina").value;
			document.getElementById("op").value="eliminaSaneamientoFallidos";
			document.forms[0].submit();
		}
	}
	
	function jsEliminarSaneamientoVencidos(){
		
		if(!confirm("Desea Eliminar contables saneamiento vencidos/vigentes ? ")){
			return;
		}
		
		if(document.getElementById("idOperElimina").value == "" || document.getElementById("idOperElimina").value == null  || document.getElementById("cuentasElimina").value == "" || document.getElementById("cuentasElimina").value == null ){
			alert("favor de ingresar idOper y cuentas separado por comas");
		}else{
		    document.getElementById("idOperElimina").value;
		    document.getElementById("cuentasElimina").value;
			document.getElementById("op").value="eliminaSaneamientoVencidos";
			document.forms[0].submit();
		}
	}

	
	function jsConsultarTotalSaneamiento(){
		
		document.getElementById("op").value="consultarTotalSaneamiento";
		document.forms[0].submit();
	}
	
	function jsAuditoria(){
		
		if(document.getElementById("fechaMes").value != ""){
				document.getElementById("fechaMes").value;
				document.getElementById("op").value="consultaAuditoria";
				document.forms[0].submit();
		}else{
			alert("Ingresa fecha");
		}
	}
	
	
</script>
</head>
<body onload="javascript:iniciaMascara();">
<botonTag:maskDiv/>
<div id="divCarga">

<html:form method="POST" action="/mdoProcesos/cobros/AsientosEditablesAction">
  <table >
  	<tr>
  	  <td>
  	    <table>
          <tr>
            <td class="TitPrinc" >Edicion de Contable..........................................................................................................................................................................................................................................................................</td>
          </tr>
        </table>
  	  </td>
  	</tr>
	<tr>
	<td>
	
	  	 <table>
          <tr>
            <td class="LabelRed"><nested:write name="siafaForm" property="mensajeExito" /></td>
          </tr>
        </table>
	<br/>
	<br/>
	<br/>
	</td>
    </tr>
  	
 </table>
 
 
  			<fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
			<legend>
			Ingresar contables individual 
			</legend>
			
			<table>
			<tr>
			<td class="LabelAzul">
			
				- Para ingresar contable es necesario seleccionar solo una opcion de los combos de cuentas, A, B, C o D
			</td>
			</tr>
			</table>
			
			<table>
			<tr>
			<td class="LabelAzul">  PASO 1 </td>
			<td class="datos">
			
					 	<table>
						<tr>
						 <td class="datos">
							IdOper <html:text  name="siafaForm" property="idOper"	styleId="idOper"  onkeypress="return KeyPressNum(0,0,this)" onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
							<span class="Estilo3">*</span>
						</td>
						<td class="datos">
							Recibo: <html:text  name="siafaForm" property="reciboConta"	styleId="reciboConta"  onkeypress="return KeyPressNum(0,0,this)" onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
							<span class="Estilo3">*</span>
						</td>
						</tr>
						
						<tr>
						<td class="datos">
							Importe: <html:text name="siafaForm" property="importeDinero"	styleId="importeDinero" />
							<span class="Estilo3">*</span>
						</td>
						<td class="datos">
							Naturaleza: 
							<nested:select property="naturaleza" styleId="naturaleza"> 
											<html:option value="">seleccionar</html:option>                                                    
											<html:option value="C">C</html:option>
											<html:option value="D">D</html:option>
							</nested:select>
							<span class="Estilo3">*</span>
						</td>
						</tr>

						
						<tr>
						<td class="datos">
							reverso:
							<nested:select property="reverso" styleId="reverso">                                                     
											<html:option value="2">REVERSO</html:option>
											<html:option value="1">NORMAL</html:option>
							</nested:select>
							<span class="Estilo3">*</span>
						</td>
						<td class="datos">
							Referencia: <html:text  name="siafaForm" property="referencia"	styleId="referencia"  onkeypress="return KeyPressNum(0,0,this)" onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
						</td>
						</tr>
						
						
						<tr>
						<td class="datos">
							TipoReferencia: <html:text  name="siafaForm" property="tipoReferencia"	styleId="tipoReferencia"  onkeypress="return KeyPressNum(0,0,this)" onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
						</td>
						<td class="datos">
							SubIdentificador: <html:text  name="siafaForm" property="subIdentificador"	styleId="subIdentificador"  onkeypress="return KeyPressNum(0,0,this)" onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
						</td>
						 </tr>
						
						</table>
			
			
			</td>
			
			<td class="LabelAzul">  PASO 2 </td>
			<td class="datos">
			
						<table>
						<tr>
						<td class="datos">
							A.- IdTransaccion: 
							<nested:select name="siafaForm" property="idTransaccion" styleId="idTransaccion" style="Width:220px;" onblur="jsLlenarCuentasConTrnsaccion();" >
								<html:option value="" key="seleccionar" />
								<html:optionsCollection property="listaTransacciones" label="descripcion" value="clave" />
							</nested:select>
							(<nested:write name="siafaForm" property="nombreTransaccion"  />)
							
							<nested:select name="siafaForm" property="idCuenta" styleId="idCuenta" style="Width:220px;" onblur="jsLlenarNumeroCuenta(this);" >
								<html:option value="" key="seleccionar" />
								<html:optionsCollection property="listaCuentasFormateada" label="descripcion" value="clave" />
							</nested:select>
							IdCuenta normal: 
							(<nested:write name="siafaForm" property="numeroCuenta"  />)
						</td>
						</tr>
						<tr>
						<td class="datos">
							B.- IdCuenta Saneamieto Liquidados: 
							<nested:select name="siafaForm" property="idCuentaSaneaLiquidados" styleId="idCuentaSaneaLiquidados" style="Width:220px;" onblur="jsLlenarNumeroCuentaLiquidados(this);">
								<html:option value="" key="seleccionar" />
								<html:optionsCollection property="listaSaneamientoLiquidados" label="descripcion" value="clave" />
							</nested:select>
							IdCuenta liquidados:
							(<nested:write name="siafaForm" property="numeroCuentaLiquidados"  />)
							
						</td>
						</tr>
						<tr>
						<td class="datos">
							C.- IdCuenta Saneamieto Fallidos: 
							<nested:select name="siafaForm" property="idCuentaSaneaFallidos" styleId="idCuentaSaneaFallidos" style="Width:220px;" onblur="jsLlenarNumeroCuentaFallidos(this);">
								<html:option value="" key="seleccionar" />
								<html:optionsCollection property="listaSaneamientoFallidos" label="descripcion" value="clave" />
							</nested:select>
							IdCuenta fallidos:
							(<nested:write name="siafaForm" property="numeroCuentaFallidos"  />)
						</td>
						</tr>
						<tr>
						<td class="datos">
							D.-IdCuenta Saneamieto Vigente/Vencido: 
							<nested:select name="siafaForm" property="idCuentaSaneaVencidos" styleId="idCuentaSaneaVencidos" style="Width:220px;" onblur="jsLlenarNumeroCuentaVigentes(this);">
								<html:option value="" key="seleccionar" />
								<html:optionsCollection property="listaSaneamientoVigentesVencidos" label="descripcion" value="clave" />
							</nested:select>
							IdCuenta vigentes:
							(<nested:write name="siafaForm" property="numeroCuentaVigentes"  />)
						</td>
						</tr>
						
						<tr>
						<td>
							<html:button property="3_ingresar" value="3_ingresar" styleClass="boton"  onclick="jsInsertarAsiento();"/>
							<html:button property="limpiar" value="limpiar" styleClass="boton"  onclick="jsLimpiar();"/>
						</td>
						</tr>
						</table>
			
			</td>	
			
					
			</tr>
			</table>
			
			
 			</fieldset>
 			
 			
 			
 			<br/>
			<br/>
			<br/>
 			
 			<fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
			<legend>
			consultar contable historico por idOper
			</legend>
 			<table>
			<tr>
			<td class="datos">
			Ingresar idOper para consultar:
			<a href="#" type="button" class="boton" id="btnModificar" onclick="jsAsientosGenerar()">consultar</a>
			</td>
			</tr>
			<tr>
			<td>
			<br/>
			<br/>
			<br/>
			</td>
		    </tr>
			
 			</table>
 			</fieldset>
 			
 			
 			<fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
			<legend>
			remover contable individual
			</legend>
 			<table>
 			<tr>
			<td class="datos">id contable
					 		 <html:text  name="siafaForm" property="idContableEliminar"	styleId="idContableEliminar"  onkeypress="return KeyPressNum(0,0,this)" onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
			</td>
			<td>
					 		<html:button property="remover" value="remover" styleClass="boton"  onclick="jsEliminarAsiento();"/>
			</td>
			</tr>
			<tr>
			<td>
			<br/>
			<br/>
			<br/>
			</td>
		    </tr>
			</table>
 			</fieldset>
 			
 			
 			
 			
 			<fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
			<legend>
			remover contable masivo de saneamiento
			</legend>
 			<table>
 			
 			<tr align="center">
             <td><BR></BR></td>
             
              <td class="LabelAzul">
            	Esta seccion solamente opera despues de ejecutar el saneamiento<br/>
	        </td>
             
            <td class="datos">
            	Consulta saneamiento :<html:button property="consultar" value="consultar " styleClass="boton"  onclick="jsConsultarTotalSaneamiento();"/><br/>
	        </td>
            <td class="datos">
            	Remueve Saneamiento liquidados(257):<html:button property="liquidados" value="liquidados " styleClass="boton"  onclick="jsEliminarSaneamientoLiquidados();"/><br/>
	        </td>
            <td class="datos">
            	Remueve Saneamiento Fallidos(258):<html:button property="fallidos" value="fallidos " styleClass="boton"  onclick="jsEliminarSaneamientoFallidos();"/><br/>
	        </td>
            <td class="datos">
            	Remueve Saneamiento Vigentes/Vencidos(256):<html:button property="vencidos" value="vencidos " styleClass="boton"  onclick="jsEliminarSaneamientoVencidos();"/><br/>
	        </td>
           
            </tr>
			<tr>
           	<td class="datos" align="center">
				idOper separado por comas :
			<nested:textarea name="siafaForm" property="idOperElimina"  styleId="idOperElimina"  cols="50" rows="5"/>
			</td>       
     	    </tr>
     	    <tr>
           	<td class="datos" align="center">
				cuentas separado por comas :
			<nested:textarea name="siafaForm" property="cuentasElimina"  styleId="cuentasElimina"  cols="50" rows="5"/>
			</td>       
     	    </tr>
 			</table>
 			</fieldset>



			 			
 			<fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
			<legend>
			consulta de auditoria
			</legend>
 			<table>
 			
 			<tr align="center">
             <td><BR></BR></td>
             
       		 <td class="datos"> Fecha por mes: </td>
       		 <td width="30%">
			  <html:text name="siafaForm" property="fechaMes" styleId="fechaMes" readonly="true" styleClass="datosTxtEntrada"/>
			  <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario0" border="0"/>             
				<script type="text/javascript">
				  Calendar.setup({
				  inputField     :    "fechaMes",
				  ifFormat       :    "%d/%m/%Y",
				  button         :    "imgCalendario0"
				  });
				</script>
			</td>	
             
			<td>
					 		<html:button property="auditoria" value="auditoria" styleClass="boton"  onclick="jsAuditoria();"/>
			</td>
           
            </tr>

 			</table>
 			</fieldset>

  
  <html:hidden property="op" styleId="op"/>   
  <html:hidden property="nombreTransaccion" styleId="nombreTransaccion"/> 
  <html:hidden property="mensajeExito" styleId="mensajeExito"/> 
  <html:hidden property="numeroCuenta" styleId="numeroCuenta"/> 
  <html:hidden property="numeroCuentaLiquidados" styleId="numeroCuentaLiquidados"/> 
  <html:hidden property="numeroCuentaFallidos" styleId="numeroCuentaFallidos"/> 
  <html:hidden property="numeroCuentaVigentes" styleId="numeroCuentaVigentes"/> 
  
</html:form>
</div>
</body>
</html>