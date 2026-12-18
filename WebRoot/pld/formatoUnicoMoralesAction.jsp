<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>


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
<script type="text/javascript"  src="<%=request.getContextPath()%>/scripts/util.js"></script>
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
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type="text/javascript">

function jsVerificarF5(){
var tecla=window.event.keyCode;
	if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
	}
}

function jsLimpiar(){
	document.getElementById('idProsOper').value = "";
		document.getElementById('paterno').value = "";
		document.getElementById('materno').value = "";
		document.getElementById('nombre').value = "";
		document.getElementById('genero').value = "";
		document.getElementById('fechaNacimiento').value = "";
		document.getElementById('cboNacionalidad').value = "";
		document.getElementById('cboEstadoNacimiento').value = "";
		document.getElementById('curp').value = "";
		document.getElementById('rfc').value = "";
		document.getElementById('efirma').value = "";
		document.getElementById('identificacionTipo').value = "";
		document.getElementById('identificacionNumero').value = "";
		document.getElementById('identificacionVencimiento').value = "";
		document.getElementById('actividad').value = "";
		document.getElementById('comboPais').value = "";
		document.getElementById('txtCalle').value = "";
		document.getElementById('comboTipoCalle').value = "";
		document.getElementById('txtNoInt').value = "";
		document.getElementById('txtNoExt').value = "";
		document.getElementById('txtCP').value = "";
		document.getElementById('cboCiudad').value = "";
		document.getElementById('cboEstado').value = "";
		document.getElementById('cboColonia').value = "";
		document.getElementById('txtCP').value = "";
		document.getElementById('antiguedad').value = "";
		document.getElementById('comboTipoDomicilio').value = "";
		
		document.getElementById('telefono_domicilio').value = "";
		document.getElementById('telefono_celular').value = "";
		document.getElementById('telefono_trabajo').value = "";
		
		document.getElementById('email_personal').value = "";
		document.getElementById('email_trabajo').value = "";
		
		document.getElementById('num_ident_fiscal').value = "";
		document.getElementById('pais_que_asigna').value = "";
		document.getElementById('num_pasaporte').value = "";
		document.getElementById('fecha_vencimi_pasap').value = "";
		document.getElementById('residencia_en_pais').value = "";
		document.getElementById('id_tipo_residencia').value = "";
		document.getElementById('anios_residencia').value = "";
		
		document.getElementById('id_documento_migratorio').value = "";
		document.getElementById('numero_docum_migratorio').value = "";
		document.getElementById('fecha_vencimi_forma_mig').value = "";
		
	}


	var cboTipoPersona = document.getElementById("cliente.tipoPersona").value;
	var idProsOper = document.getElementById("solicitud.idProsOper").value;

	if (cboTipoPersona == 1) {
		window.open( "<%=request.getContextPath()%>/SolOperaFisicaPDF.do?op=init&idProsOper="+ idProsOper, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
	} else if (cboTipoPersona == 2) {
		window.open( "<%=request.getContextPath()%>/SolOperaMoralPDF.do?op=init&idProsOper="+ idProsOper, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
	}



	function jsFechaNacimiento(fecha) {
				MuestraCalendario(fecha,'<%=request.getContextPath()%>/general/','false');
				    cobranza.getEdad(fecha.value,function(result){
			    		if(result < 100){
			 	    			if (jsValidarMayoriaDeEdad2(fecha.value)) {
									calcularRFC(document.getElementById('nombre').value, document.getElementById('paterno').value, document.getElementById('materno').value, document.getElementById('fechaNacimiento').value, 'rfc');
								} else {
									fecha.value = "";
									alert("Solicitante menor de edad.");
									fecha.focus();
								}	
			    		}else{
			    			alert(" El Solicitante debe ser menor de 100 años.");
			    			document.getElementById('cliente.fechaNacimiento').value = "";
			    			fecha.focus();
			    		}
				});
			}

	
	function jsGuardar(){
		
		if(     
			    document.getElementById('idProsOper').value == "" ||
				document.getElementById('paterno').value == "" ||
				document.getElementById('materno').value == "" ||
				document.getElementById('nombre').value == "" ||
				document.getElementById('genero').value == "" ||
				document.getElementById('fechaNacimiento').value == "" ||
				document.getElementById('cboNacionalidad').value == "" ||
				document.getElementById('cboEstadoNacimiento').value == "" ||
				document.getElementById('curp').value == "" ||
				document.getElementById('rfc').value == "" ||
				document.getElementById('actividad').value == "" ||
				document.getElementById('comboPais').value == "" ||
				document.getElementById('txtCalle').value == "" ||
				document.getElementById('comboTipoCalle').value == "" ||
				document.getElementById('txtNoInt').value == "" ||
				document.getElementById('txtNoExt').value == "" ||
				document.getElementById('txtCP').value == "" ||
				document.getElementById('cboCiudad').value == "" ||
				document.getElementById('cboEstado').value == "" ||
				document.getElementById('cboColonia').value == "" ||
				document.getElementById('txtCP').value == "" ||
				document.getElementById('antiguedad').value == "" ||
				document.getElementById('comboTipoDomicilio').value == ""
				
				
		){
			alert("Existen campos por llenar..");
		}else{
			
					document.getElementById('idProsOper').value;
					document.getElementById('paterno').value;
					document.getElementById('materno').value;
					document.getElementById('nombre').value;
					document.getElementById('genero').value;
					document.getElementById('fechaNacimiento').value;
					document.getElementById('cboNacionalidad').value;
					document.getElementById('cboEstadoNacimiento').value;
					document.getElementById('curp').value;
					document.getElementById('rfc').value;
					document.getElementById('efirma').value;
					document.getElementById('identificacionTipo').value;
					document.getElementById('identificacionNumero').value;
					document.getElementById('identificacionVencimiento').value;
					document.getElementById('actividad').value;
					document.getElementById('comboPais').value;
					document.getElementById('txtCalle').value;
					document.getElementById('comboTipoCalle').value;
					document.getElementById('txtNoInt').value;
					document.getElementById('txtNoExt').value;
					document.getElementById('txtCP').value;
					document.getElementById('cboCiudad').value;
					document.getElementById('cboEstado').value;
					document.getElementById('cboColonia').value;
					document.getElementById('txtCP').value;
					document.getElementById('antiguedad').value;
					document.getElementById('comboTipoDomicilio').value;
					
					document.getElementById('telefono_domicilio').value;
					document.getElementById('telefono_celular').value;
					document.getElementById('telefono_trabajo').value;
					
					document.getElementById('email_personal').value;
					document.getElementById('email_trabajo').value;
					document.getElementById('idPersona').value;
					document.getElementById("op").value="Guardar";
					mostrarMascara();
					document.forms[0].submit();
		}

	}
	
	
	function jsValidaEstado(){
		if(document.getElementById('cboEstadoNacimiento').value != 33 && document.getElementById('cboNacionalidad').value != 1){
			document.getElementById('cboEstadoNacimiento').value = 0;
			document.getElementById('cboNacionalidad').value = 0;
			alert("Estado de Nacimiento Extranjero y Nacionalidad México es incorrrecta");
		}
	}
	
	
	function jsMuestraExtranjero(){
		var elem = document.getElementById('dvExtranjero');
		if(document.getElementById('cboEstadoNacimiento').value=='33'){
			elem.style.display="block";
		}else{
			elem.style.display="none";
		}
	}
			
	window.onload = function(){
  			jsCargarExtranjero();
	}; 
	
	
	function jsCargarExtranjero(){
	  		var elem = document.getElementById('dvExtranjero');
			if(document.getElementById('cboEstadoNacimiento').value=='33'){
  					elem.style.display="block";
  	  		}
	}
	

	
	
</script>

<body onLoad="iniciaMascara();jsCargarExtranjero();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/FormatoUnicoMoralesAction">
		  <table width="100%" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td>
		        <table width="100%" height="30" border="0" cellspacing="0" cellpadding="0">
				<logic:messagesPresent>
					<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
				</logic:messagesPresent>
				<html:messages id="msg" message="true">
					<tr class="datos"><td><bean:write name="msg"/></td></tr>
				</html:messages>
		        </table>
		      </td>
		    </tr>
		   </table>

    <table border="0">
		
		
		<tr>
		<td>
		<table>
				<tr>
				 	<td align="left" class="SubTit" >
				 		.....................................................................Formulario para Formato Unico Propietario Real.....................................................................
				 	</td>
			 	</tr>   
		</table>
		</td>
		</tr>
		
		<tr>
		<td >
		<table>
				<tr>
				    <td  class="datos">
				 		Paterno:
				 	</td>

					<td class="datos">
				 		<nested:text name="frmFormatoUnicoMorales" property="paterno" styleId="paterno" styleClass="input-upper" onblur="trimTextBox(this);eliminarDobleEspacio(this);" onkeypress="return keyPressStr2(0)" size="20" maxlength="20" />
				 	</td>

					<td class="datos">
				 		Materno:
				 	</td>
				 	
				 	<td>
				 		<nested:text name="frmFormatoUnicoMorales" property="materno" styleId="materno" styleClass="input-upper"  onblur="trimTextBox(this);eliminarDobleEspacio(this);" onkeypress="return keyPressStr2(0)" size="20" maxlength="20" />
				 	</td>
				 	<td class="datos">
				 		Nombre
				 	</td>
					<td>
				 		<nested:text name="frmFormatoUnicoMorales" property="nombre" styleId="nombre" styleClass="input-upper"  onblur="trimTextBox(this);eliminarDobleEspacio(this);" onkeypress="return keyPressStr2(0)" size="50" maxlength="50" />
				 	</td>	
				 	
				</tr>
		</table>
		</td>
		</tr>
	
	
	<tr>
		<td >
		<table>
				<tr>
				    <td  class="datos">
				 		Genero:
				 	</td>

				 	<td class="datos">
						<html:select property="genero" styleId="genero"  > 
							<html:option value="" key="seleccionar"/>
							<html:option value="Masculino">MASCULINO</html:option>
							<html:option value="Femenino">FEMENINO</html:option>
						</html:select>
				 	</td>

					<td class="datos">
				 		Fecha Nacimiento:
				 	</td>
				 	
				 	<td width="22%">
						<nested:text name="frmFormatoUnicoMorales" property="fechaNacimiento" styleId="fechaNacimiento" 
							title="Fecha Nacimiento" maxlength="10" size="13" readonly="true" />
						&nbsp;
						<html:link styleId="calendario" href="javascript:jsFechaNacimiento(document.getElementById('fechaNacimiento'));" >
							<IMG alt="Indicar la fecha" align="middle" border="0" src="<%=request.getContextPath()%>/images/calendar.gif"/>
						</html:link>	 
						<span class="Estilo3">*</span>
					</td>
				 	
				 	
				 	
				 	
				 	<td class="datos">
				 		Nacionalidad
				 	</td>
					<td>
						<nested:select property="cboNacionalidad" styleId="cboNacionalidad" title="Opci&oacute;n de Calle" onchange="jsValidaEstado();">
							<html:option value="" key="seleccionar"/>
							<nested:optionsCollection property="listaNacionalidad" label="descripcion" value="clave" />
						</nested:select>
						<br>
					</td>
				 	
				</tr>
		</table>
		</td>
		</tr>
	
	
	
		<tr>
		<td>
		<table>
				<tr>
					<td  class="datos">
				 		Estado de Nacimiento:
				 	</td>
					<td>
						<nested:select property="cboEstadoNacimiento" title="Opci&oacute;n de Calle"  onchange="jsValidaEstado();jsMuestraExtranjero();">
							<html:option value="" key="seleccionar"/>
							<nested:optionsCollection property="listEdoNacimiento" label="descripcion" value="clave" />
						</nested:select>
						<br>
					</td>


					<td class="datos">
				 		Curp:
				 	</td>
				 	<td>
				 		<nested:text name="frmFormatoUnicoMorales" property="curp" styleId="curp" styleClass="input-upper"  onkeypress="keyMayus(this);keyPressStr2(1);" onblur="trimEspacios(this);" size="18" maxlength="18"/>
				 	</td>
				
				</tr>
		</table>
		</td>
		</tr>
	
	
		<tr>
		<td>
		<div id="dvExtranjero" style="display: none;">
		<table>
		<tr>
		<td>

		
		<fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
		<legend>
			TRATANDOSE DE SOLICITANTE EXTRANJERO
		</legend>
		
		
		<table>
		<tr>
					<td colspan="3"  class="datos">
						No Identif Fiscal:
						<span class="Estilo3">*</span>
					</td>
					<td >
						<nested:text name="frmFormatoUnicoMorales" property="num_ident_fiscal" styleId="num_ident_fiscal" size="15"  
							maxlength="15" title="num_ident_fiscal" onkeypress="keyPressStr2(1);"/>
					</td>
					
					<td colspan="3"  class="datos">
						Pais asignado:
						<span class="Estilo3">*</span>
					</td>
					<td >
						<nested:select name="frmFormatoUnicoMorales" property="pais_que_asigna"
							style="Width:165px;" title="Nacionalidad">
							<html:optionsCollection property="listNacioExtranjero" label="descripcion" value="clave" />
						</nested:select>
					</td>
					
					<td class="datos">
						Pasaporte:
					</td>
					<td class="datos">
						<nested:text name="frmFormatoUnicoMorales" property="num_pasaporte" styleId="num_pasaporte" size="10"  
							maxlength="10" title="num_pasaporte" onkeypress="keyPressStr2(1);"/>
					</td>
					
					<td colspan="2" class="datos">
						Fecha de vencimiento de Pasaporte
					</td>
					<td class="datos" >
								<html:text name="frmFormatoUnicoMorales" property="fecha_vencimi_pasap" styleId="fecha_vencimi_pasap" readonly="true" styleClass="datosTxtEntrada" />
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
								<script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fecha_vencimi_pasap",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario1"});
				                </script>
						<span class="Estilo3">*</span>
					</td>
					
		</tr>
		
		<tr>
			<td colspan="7" class="datos">
					¿Cuenta con Residencia en el Pais?:
					SI<html:radio property="residencia_en_pais"
					styleId="residencia_en_pais" title="residencia_en_pais"
					style="vertical-align:bottom"
					value="SI" />
					
					NO<html:radio property="residencia_en_pais"
					styleId="residencia_en_pais" title="residencia_en_pais"
					style="vertical-align:bottom" 
					value="NO" />
					<span class="Estilo3">*</span>
			</td>
			
						
			<td colspan="4" class="datos">
				Si cuenta con Residencia ¿Que Tipo?:
							PERMANENTE
				<html:radio property="id_tipo_residencia"
					styleId="id_tipo_residencia" title="PERMANENTE"
					style="vertical-align:bottom"
					value="1" />
					
							TEMPORAL
				<html:radio property="id_tipo_residencia"
					styleId="id_tipo_residencia" title="TEMPORAL"
					style="vertical-align:bottom" 
					value="2" />	
				<span class="Estilo3">*</span>
			</td>

					
			<td class="datos">
				Años de residencia:
			<span class="Estilo3">*</span>
			</td>
			<td>
				<nested:text name="frmFormatoUnicoMorales" property="anios_residencia" styleId="anios_residencia" size="2"  
					maxlength="2" title="anios_residencia"  onblur="validaAnios_residencia();"/>
			</td>
					
					
		</tr>
		<tr>
					<td colspan="12" class="datos">
						Documento de calidad migratoria presentado:
						
									FORMA MIGRATORIA NO INMIGRANTE
										<html:radio property="id_documento_migratorio"
											styleId="id_documento_migratorio" title="id_documento_migratorio"
											style="vertical-align:bottom"
											value="1" />
									FORMA MIGRATORIA DE INMIGRADO
								
										<html:radio property="id_documento_migratorio"
											styleId="id_documento_migratorio" title="id_documento_migratorio"
											style="vertical-align:bottom" 
											value="2" />		
									TARJETA DE VISITANTE Y RESIDENTE
										<html:radio property="id_documento_migratorio"
											styleId="id_documento_migratorio" title="id_documento_migratorio"
											style="vertical-align:bottom" 
											value="3" />	
					<span class="Estilo3">*</span>
					</td>
					
					
		</tr>
		<TR>
		
					<td colspan="4" class="datos">
						No de Documento de Calidad Migratoria:
					<span class="Estilo3">*</span>
					</td>
					<td>
						<nested:text name="frmFormatoUnicoMorales" property="numero_docum_migratorio" styleId="numero_docum_migratorio" size="15"  
							maxlength="15" title="numero_docum_migratorio" onkeypress="keyPressStr2(1);"/>
					</td>
					<td colspan="6" class="datos">
						Fecha de Vencimiento o Expedición (solo aplicable a forma migratoria no inmigrante)
					</td>
				
					<td class="datos" >
								<html:text name="frmFormatoUnicoMorales" property="fecha_vencimi_forma_mig" styleId="fecha_vencimi_forma_mig" readonly="true" styleClass="datosTxtEntrada" />
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
								<script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "fecha_vencimi_forma_mig",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario2"});
				                </script>
						<span class="Estilo3">*</span>
					</td>
		
		</TR>
		</table>	
		</fieldset>
		</td>
		</tr>
	</table>
	</div>
		</td>
		</tr>
	


		<tr>
		<td>
		<fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
		</fieldset>
		</td>
		</tr>
	
		<tr>
		<td>
		<BR>
		<BR>
		</td>
		</tr>
		
		<tr>
		<td>
		
		<fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
		<legend>
			Datos Adicionales del Propietario Real
		</legend>
		
		<table>
				<tr>
					<td  class="datos">
				 		RFC(Con homoclave):
				 	</td>

					<td class="datos">
				 		<nested:text name="frmFormatoUnicoMorales" property="rfc" styleId="rfc" styleClass="input-upper" onkeypress="keyPressStr2(1);" size="13" maxlength="13" />
				 	</td>

					<td class="datos">
				 		e.firma (antes FIEL) :
				 	</td>
				 	<td>
				 		<nested:text name="frmFormatoUnicoMorales" property="efirma" styleId="efirma" styleClass="input-upper"  onkeypress="keyPressStr2(1);" size="15" maxlength="15"/>
				 	</td>
				
				</tr>
		</table>
		</fieldset>
		</td>
		</tr>
	
	
		<tr>
		<td>
		<table>
				<tr>
					<td  class="datos">
				 		Identificación
				 	</td>

					<td class="datos">
					 		Tipo:
					 	   <nested:select name="frmFormatoUnicoMorales" property="identificacionTipo" styleId="identificacionTipo">
								<html:option value="" key="seleccionar"/>
				            <nested:optionsCollection  name="frmFormatoUnicoMorales" property="listDocumentos" label="descripcion" value="clave" />
				          </nested:select>
				 	</td>

					<td class="datos">
				 		Numero:<nested:text name="frmFormatoUnicoMorales" property="identificacionNumero" styleId="identificacionNumero" styleClass="input-upper"  onkeypress="return KeyPressNum(0,0,this)" onblur="trimTextBox(this);eliminarDobleEspacio(this);"/>
				 	</td>
				 	
					<td class="datos" >
					Vencimiento: 
								<html:text name="frmFormatoUnicoMorales" property="identificacionVencimiento" styleId="identificacionVencimiento" readonly="true" styleClass="datosTxtEntrada" />
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario3" border="0"/>             
								<script type="text/javascript">
				                  Calendar.setup({
				                  inputField     :    "identificacionVencimiento",
				                  ifFormat       :    "%d/%m/%Y",
				                  button         :    "imgCalendario3"});
				                </script>
					</td>
				
				

				
				</tr>
		</table>
		</td>
		</tr>
	
	
	
		<tr>
		<td>
		<table>
				<tr>
									<td class="datos">
										Actividad
									</td>
									<td>
									    <nested:text name="frmFormatoUnicoMorales" property="actividad" styleId="actividad" styleClass="input-upper" onblur="trimTextBox(this);eliminarDobleEspacio(this);" onkeypress="return keyPressStr2(0)" />
									</td>
				</tr>
		</table>
		</td>
		</tr>
	
	
		<tr>
		<td>
		<BR>
		<BR>
		</td>
		</tr>
	
			
		<tr>
		<td>
		<fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
		<legend>
			Domicilio del Propietario Real
		</legend>
		
		<table>

		<tr>
		<td>
		<table>
				<tr>
									<td class="datos">
										Pais:
									</td>
									
									
									<td>
										<nested:select property="comboPais" styleId="comboPais" title="Opci&oacute;n de Calle">
											<html:option value="" key="seleccionar"/>
											<nested:optionsCollection property="listaNacionalidad" label="descripcion" value="clave" />
										</nested:select>
										<br>
									</td>
									
				</tr>
		</table>
		</td>
		</tr>


		<tr>

									<td class="datos">
									Calle:
										<nested:select property="comboTipoCalle" styleId="comboTipoCalle" title="Opci&oacute;n de Calle">
											<html:option value="" key="seleccionar"/>
											<nested:optionsCollection property="listaTipoCalle" label="descripcion" value="clave" />
										</nested:select>
										<br>
									</td>
									<td valign="middle" colspan="2" align="left">
										<nested:text property="txtCalle" styleId="txtCalle"
											size="28" maxlength="60" onkeypress="keyPressStr2(1);" />
									</td>
									<td class="datos">
										No Ext
									</td>
									<td>
										<nested:text property="txtNoExt" size="5"
											styleId="txtNoExt" maxlength="30"
											onkeypress="keyPressStr2(1);" />
									</td>
									<td class="datos">
										No Int
									</td>
									<td>
										<nested:text property="txtNoInt" size="5"
											styleId="txtNoInt" maxlength="30"
											onkeypress="keyPressStr2(1);" />
									</td>
		</tr>
				
				
		<tr>
									<td class="datos">
									Cod. Post.
									</td>
									<td>
										<nested:text property="txtCP" size="6" maxlength="5"
											onkeypress="return KeyPressNum(0,0,this)"
											onblur="if (jsVerficaCeros(this)){ jsValidarCodigoPostal(this,frmFormatoUnicoMorales.cboEstado, frmFormatoUnicoMorales.cboCiudad, frmFormatoUnicoMorales.cboColonia); }" />
									</td>
									<td class="datos">
										<bean:message key="domicilio.estado"/>
									</td>
									<td>
										<nested:select property="cboEstado" styleId="cboEstado"
											onchange="" style="Width:165px;">
											<nested:optionsCollection property="listEdo"
												label="nombre" value="valor" />
										</nested:select>																	
									</td>
		</tr>
		<tr>
									<td class="datos">
										<bean:message key="domicilio.ciudad"/>
									</td>
									<td>
										<nested:select property="cboCiudad" styleId="cboCiudad"
											onchange="" style="Width:200px;">
											<nested:optionsCollection property="listCd"
												label="nombre" value="valor" />
										</nested:select>																	
									</td>
									<td class="datos">
										colonia:
									</td>
									<td>
										<nested:select property="cboColonia" styleId="cboColonia"
											onchange="" style="Width:200px;">
											<nested:optionsCollection property="listCol"
												label="nombre" value="valor" />
										</nested:select>
									</td>
									<td class="datos">
										<nested:write name="frmFormatoUnicoMorales" property="mensajeColonia"  />
									</td>
									
		</tr>
			</table>
			</fieldset>
		</td>
		</tr>
	
	
	
	
	
	
	
	
	
		<tr>
			<td>
			<table>
			<tr>
									<td class="datos">
										Antiguedad de Vivienda
									</td>
									<td>
										<nested:text name="frmFormatoUnicoMorales" property="antiguedad" styleId="antiguedad" styleClass="input-upper" onkeypress="return KeyPressNum(0,0,this)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" size="2" maxlength="2" />
									</td>
			</tr>
	
	
				
			<tr>
									<td class="datos">
										Tipo de Vivienda
									</td>
									<td>
										<nested:select property="comboTipoDomicilio" styleId="comboTipoDomicilio" title="Opci&oacute;n de Calle">
											<html:option value="" key="seleccionar"/>
											<nested:optionsCollection property="listaTipoDomicilio" label="descripcion" value="clave" />
										</nested:select>
										<br>
									</td>
				
				
			</tr>

			</table>
			</td>
		</tr>



			<tr>
			<td>
			<BR>
			<BR>
			</td>
			</tr>



			<tr>
			<td>
			<fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
			<legend>
				Telefonos y Correos del Propietario Real
			</legend>
				
			<table>
			<tr>
									<td class="datos">
										Telefonos:
									</td>
									<td class="datos">
										Domicilio:<nested:text property="telefono_domicilio" 
											styleId="telefono_domicilio" size="10" maxlength="10"
											onblur="trimEspacios(this);if (jsVerficaCeros(this)){ jsValidaLongitudTel(1);}"/>
									</td>
									<td class="datos">
										Celular:<nested:text property="telefono_celular" 
											styleId="telefono_celular" size="10" maxlength="10"
											onblur="trimEspacios(this);if (jsVerficaCeros(this)){ jsValidaLongitudTel(1);}"/>
									</td>
									<td class="datos">
										Trabajo:<nested:text property="telefono_trabajo" 
											styleId="telefono_trabajo" size="10" maxlength="10"
											onblur="trimEspacios(this);if (jsVerficaCeros(this)){ jsValidaLongitudTel(1);}"/>
									</td>
									
									
			</tr>
	
	
				
			<tr>
									<td class="datos">
										e-mail
									</td>
									<td class="datos">
										Personal:<nested:text property="email_personal" size="25"
											styleId="email_personal" maxlength="25"
											onblur="isEmailAddress(document.getElementById('email_personal'));"  />
									</td>
				
									<td class="datos">
										Trabajo:<nested:text property="email_trabajo" size="25"
											styleId="email_trabajo" maxlength="25"
											onblur="isEmailAddress(document.getElementById('email_trabajo'));"  />
									</td>
			</tr>


					<tr>
						<td class="LabelRed">
							<nested:write name="frmFormatoUnicoMorales" property="mensajeDatos" />
						</td>
					</tr>	



				<tr>
							<td align="left" width="10%">
     									<html:button property="consultar" value="Guardar" styleClass="boton"  onclick="jsGuardar();"/>

							</td>
							<td align="left" width="10%">
     									<html:button property="limpiar" value="Limpiar" styleClass="boton"  onclick="jsLimpiar();"/>
							</td>
			  </tr>


			</table>
			</fieldset>
			</td>
		</tr>

			
				
				
			



	
			
			


				
				
			
				
			
   </table>			 

   <html:hidden property="op" styleId="op" />
   <html:hidden property="idProsOper" styleId="idProsOper" />
   <html:hidden property="cboEstadoNacimiento" styleId="cboEstadoNacimiento" />
   <html:hidden property="idPersona" styleId="idPersona" />
   <html:hidden property="txtCliRfc" styleId="txtCliRfc" />
   
   
</html:form>
</div>
</body>
</html>