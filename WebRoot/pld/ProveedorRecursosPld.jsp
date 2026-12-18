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

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/menus.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/domicilios.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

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



function jsValidaLongitudTel(aux){
			  var digitos = 0;
			  var lada;
			  var telefono;
			
			  if(aux == 1 ) {
			     lada =  document.getElementById('lada').value;
			     telefono =  document.getElementById('telefono').value;
			  }
			
			  lada = new String (lada);
			  lada = trim(lada);
			
			  telefono = new String (telefono);
			  telefono = trim(telefono);
			  if (lada.length>0 || telefono.length>0){
			    digitos = Number(lada.length) + Number(telefono.length);
			    if(digitos < 10 || digitos > 10){
			      alert("Verifique: Lada y Telefono - Longitud Incorrecta");
			        if(aux == 1 ){
			          document.getElementById('telefono').focus();
			        }
			        return false;
			    }
			    return true;
			  }
			  return false;
			}



function jsCargarExtranjero(){
  		var elem = document.getElementById('dvExtranjero');
		if(document.getElementById('cboNacionalidad').value!='1'){
			elem.style.display="block";
		}else{
			elem.style.display="none";
		}	
}

function jsMuestraExtranjero(){
		var elem = document.getElementById('dvExtranjero');
		if(document.getElementById('cboNacionalidad').value!='1'){
			elem.style.display="block";
		}else{
			elem.style.display="none";
		}		
}



	function jsFechaNacimiento(fecha) {
				MuestraCalendario(fecha,'<%=request.getContextPath()%>/general/','false');
				    cobranza.getEdad(fecha.value,function(result){
			    		if(result < 100){
			 	    			if (jsValidarMayoriaDeEdad2(fecha.value)) {
									calcularRFC(document.getElementById('nombre').value, document.getElementById('paterno').value, document.getElementById('materno').value, document.getElementById('fechaNacimientoStr').value, 'rfc');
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






function jsVerificarF5(){
var tecla=window.event.keyCode;
	if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
	}
}

function jsGuardar(){
	
	if(
		document.getElementById("comboTipoProveedorRecursos").value == "" ||
		document.getElementById("otrosEspecificar").value == "" ||
		document.getElementById("paterno").value == "" ||
		document.getElementById("materno").value == "" ||
		document.getElementById("nombre").value == "" ||
		document.getElementById("rfc").value == "" ||
		document.getElementById("cboNacionalidad").value == "" ||
		document.getElementById("cboCalle").value == "" ||
		document.getElementById("comboPais").value == "" ||
		document.getElementById("txtCalle").value == "" ||
		document.getElementById("txtNoExt").value == "" ||
		document.getElementById("txtNoInt").value == "" ||
		document.getElementById("txtCP").value == "" ||
		document.getElementById("cboEstado").value == "" ||
		document.getElementById("cboCiudad").value == "" ||
		document.getElementById("cboColonia").value == "" ||
	    document.getElementById("numeroIdentificacionFiscal").value == "" ||
	    document.getElementById("cboEmpleoInegi").value == ""  ||
	    document.getElementById("cboActividadCnbv").value == ""  ||
	    document.getElementById("cboParientesPep").value == "" ||
	    document.getElementById("fechaNacimientoStr").value == "" ||
	    document.getElementById("curpTerceros").value == ""
	    
	    
	){
		alert("Para Guardar se requiere llenar todos los campos..");
	}else{
		document.getElementById("idProsOper").value;
		document.getElementById("op").value="Guardar";
		mostrarMascara();
		document.forms[0].submit();
	}
	
	

}

function jsLimpiar(){
	document.getElementById("comboTipoProveedorRecursos").value = "";
	document.getElementById("otrosEspecificar").value = "";
	document.getElementById("paterno").value = "";
	document.getElementById("materno").value = "";
	document.getElementById("nombre").value = "";
	document.getElementById("rfc").value = "";
	document.getElementById("cboNacionalidad").value = "";
	document.getElementById("eFirma").value = "";
	document.getElementById("cboCalle").value = "";
	document.getElementById("comboPais").value = "";
	document.getElementById("txtCalle").value = "";
	document.getElementById("txtNoExt").value = "";
	document.getElementById("txtNoInt").value = "";
	document.getElementById("txtCP").value = "";
	document.getElementById("cboEstado").value = "";
	document.getElementById("cboCiudad").value = "";
	document.getElementById("cboColonia").value = "";
	document.getElementById("numeroIdentificacionFiscal").value = "";
	document.getElementById("cboEmpleoInegi").value = "";
	document.getElementById("cboActividadCnbv").value = "";
	document.getElementById("cboParientesPep").value  = "";
	document.getElementById("fechaNacimientoStr").value  = "";
	document.getElementById("curpTerceros").value  = "";
}


	var cboTipoPersona = document.getElementById("cliente.tipoPersona").value;
	var idProsOper = document.getElementById("solicitud.idProsOper").value;

	if (cboTipoPersona == 1) {
		window.open( "<%=request.getContextPath()%>/SolOperaFisicaPDF.do?op=init&idProsOper="+ idProsOper, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
	} else if (cboTipoPersona == 2) {
		window.open( "<%=request.getContextPath()%>/SolOperaMoralPDF.do?op=init&idProsOper="+ idProsOper, "","menubar=NO,resizable=YES,toolbar=YES,location=NO");
	}



function jsCarga(){
    Habilitacombo(document.getElementById('domicilio.cveEstado'), false);
	Habilitacombo(document.getElementById('domicilioAnt.cveEstado'), false);
	Habilitacombo(document.getElementById('domicilioAnt.cveCiudad'), false);				
	jsCPFound();
}

function jsCPFound(){
  var msgCP = '<%=(String) session.getAttribute("msgCP")%>';	
  if (msgCP == '0'){
    alert('No existe el Codigo Postal');
    frmProveedorRecursosPld.txtCP.focus();
    return;
  } 
  if (msgCP == '1'){
    frmProveedorRecursosPld.cboColonia.focus();
    
  }  
}
			function jsValidarCP(tagCp, cboEstado, cboCiudad, cboColonia) {
				if (tagCp.value != '') {
					if (jsValidarLongitudCP(tagCp)) {
						domicilios.isCodigoPostal(tagCp.value,
							function(data) {
								if (data) {
									domicilios.consultarEstados(tagCp.value,function(dwrs){fillClaveDescripcionSelectAll(dwrs, cboEstado)});
									domicilios.consultarCiudades(tagCp.value, function(dwrs){fillClaveDescripcionSelectAll(dwrs, cboCiudad)});
									domicilios.consultarColonias(tagCp.value, function(dwrs){fillClaveDescripcionSelectAll(dwrs, cboColonia)});
								} else {
									tagCp.value = "";
									alert('No existe el Codigo Postal');
								}
							}); 
					} else {
						tagCp.value = "";
				    	alert("Verifique: Codigo postal - Longitud Incorrecta")
					}
				}
			}
	

</script>
</head>
<body onLoad="iniciaMascara();jsCargarExtranjero();jsCarga()" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/ProveedorRecursosPldAction">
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
		<td colspan="2">
		<table>
				<tr>
				 	<td align="left" class="SubTit" colspan="10">
				 		Datos Proveedor de Recursos
				 	</td>
			 	</tr>   
			    <tr>
				 	<td class="datos">
				 		Tipo de proveedor recursos
				 	</td>
				 	<td>
				 			<nested:select name="frmProveedorRecursosPld" property="comboTipoProveedorRecursos" styleId="comboTipoProveedorRecursos" 
								style="Width:100px;" styleClass="datosTxtEntrada">
								<html:option key="seleccionar" value=""></html:option>
								<html:optionsCollection property="listaTipoProveedorRecursos" label="descripcion" value="clave" />
							</nested:select>
					</td>
				</tr>
				<tr>
				 	<td class="datos">
				 		Otros(Especificar):
				 	</td>
				 	<td class="datos">
			 			<nested:textarea name="frmProveedorRecursosPld" property="otrosEspecificar" styleId="otrosEspecificar" styleClass="input-upper" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" cols="100" rows="3"/>
			 		</td>				
				</tr>
				<tr>
				 	<td class="datos">
				 		Empleo INEGI :
				 	</td>
				 	<td class="datos">
							<nested:select name="frmProveedorRecursosPld" property="cboEmpleoInegi" styleId="cboEmpleoInegi" 
								style="Width:100px;" styleClass="datosTxtEntrada">
								<html:option key="seleccionar" value=""></html:option>
								<html:optionsCollection property="listaEmpleoInegi" label="descripcion" value="clave" />
							</nested:select>		
							<span class="Estilo3">*</span>	 		
					</td>				
				</tr>
				<tr>
				 	<td class="datos">
				 		Actividad Cnbv :
				 	</td>
				 	<td class="datos">
							<nested:select name="frmProveedorRecursosPld" property="cboActividadCnbv" styleId="cboActividadCnbv" 
								style="Width:100px;" styleClass="datosTxtEntrada">
								<html:option key="seleccionar" value=""></html:option>
								<html:optionsCollection property="listaActividadCnbv" label="descripcion" value="clave" />
							</nested:select>	
							<span class="Estilo3">*</span>		 		
					</td>				
				</tr>
				<tr>
				 	<td class="datos">
				 		Parentesco :
				 	</td>
				 	<td class="datos">
							<nested:select name="frmProveedorRecursosPld" property="cboParientesPep" styleId="cboParientesPep" 
								style="Width:100px;" styleClass="datosTxtEntrada">
								<html:option key="seleccionar" value=""></html:option>
								<html:optionsCollection property="listaParientesPep" label="descripcion" value="clave" />
							</nested:select>	
							<span class="Estilo3">*</span>		 		
					</td>	
								
				</tr>
				<tr>
				<td class="datos">
							Documentos:
						</td>
						<td>
							<html:select property="cboDocumentos" styleId="cboDocumentos" style="Width:140px;">
								<html:option value="">Seleccione</html:option>
								<html:option value="1">Nacional con Documentos Nacionales</html:option>
								<html:option value="3">Extranjero con Documentos Nacionales</html:option>
								<html:option value="4">Extranjero con Documentos Extranjeros</html:option>
							</html:select>
							<span class="Estilo3">*</span>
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
				 		<nested:text name="frmProveedorRecursosPld" property="paterno" styleId="paterno" styleClass="input-upper" onblur="trimTextBox(this);eliminarDobleEspacio(this);" onkeypress="return keyPressStr2(0)" />
				 	</td>

					<td class="datos">
				 		Materno:
				 	</td>
				 	
				 	<td>
				 		<nested:text name="frmProveedorRecursosPld" property="materno" styleId="materno" styleClass="input-upper"  onblur="trimTextBox(this);eliminarDobleEspacio(this);" onkeypress="return keyPressStr2(0)"/>
				 	</td>
				 	<td class="datos">
				 		Nombre
				 	</td>
					<td>
				 		<nested:text name="frmProveedorRecursosPld" property="nombre" styleId="nombre" styleClass="input-upper"  onblur="trimTextBox(this);eliminarDobleEspacio(this);" onkeypress="return keyPressStr2(0)" />
				 	</td>	
				 	
				 	<td width="10%" class="datos">
						Fecha de Nacimiento
					</td>
					<td width="22%">
						<nested:text name="frmProveedorRecursosPld" property="fechaNacimientoStr" styleId="fechaNacimientoStr" 
							title="Fecha Nacimiento" maxlength="10" size="13" readonly="true" />
						 
						<html:link styleId="calendario" href="javascript:jsFechaNacimiento(document.getElementById('fechaNacimientoStr'));" >
							<IMG alt="Indicar la fecha" align="middle" border="0" src="<%=request.getContextPath()%>/images/calendar.gif"/>
						</html:link>	 
						<span class="Estilo3">*</span>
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
		 		Rfc: <nested:text name="frmProveedorRecursosPld" property="rfc" styleId="rfc" styleClass="input-upper" onblur="trimTextBox(this);eliminarDobleEspacio(this);trimEspacios(this);" onkeypress="keyPressStr2(1);"	/>
		 	</td>
		 	<td class="datos">
		 		Nu. Iden. fiscal:<nested:text name="frmProveedorRecursosPld" property="numeroIdentificacionFiscal" styleId="numeroIdentificacionFiscal" styleClass="input-upper" onkeypress="return KeyPressNum(0,0,this)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" size="15" maxlength="15" />
		 	</td>
		 	<td>
		 		Curp:<nested:text name="frmProveedorRecursosPld" property="curpTerceros" styleId="curpTerceros" styleClass="input-upper"  onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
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
					Nacionalidad:
				</td>
				<td>
					<nested:select property="cboNacionalidad" styleId="cboNacionalidad" onchange="jsMuestraExtranjero();">
						<html:option value="" key="seleccionar"/>
						<nested:optionsCollection property="listaNacionalidad" label="descripcion" value="clave" />
					</nested:select>
					<br>
				</td>
				<td class="datos">
					efirma:
				</td>
				<td>
					<nested:text property="eFirma" styleId="eFirma" onkeypress="keyMayus(this);keyPressStr2(1);" onblur="trimEspacios(this);" size="15" maxlength="15"/>
				</td>
				<td class="datos">
					Genero
				</td>
				<td>
					<html:select property="cboSexo" styleId="cboSexo" style="Width:140px;">
						<html:option value="">Seleccione</html:option>
						<html:option value="2">Masculino</html:option>
						<html:option value="1">Femenino</html:option>
					</html:select>
					<span class="Estilo3">*</span>
				</td>
				
		</tr>
		</table>
		</td>		
	    </tr>	
				
				
				
	<tr>
	<td colspan="2">
	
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
						<nested:text name="frmProveedorRecursosPld" property="num_ident_fiscal" styleId="num_ident_fiscal" size="15"  
							maxlength="15" title="num_ident_fiscal" onkeypress="keyPressStr2(1);"/>
					</td>
					
					<td colspan="3"  class="datos">
						Pais asignado:
						<span class="Estilo3">*</span>
					</td>
					<td >
						<nested:select name="frmProveedorRecursosPld" property="pais_que_asigna"
							style="Width:165px;" title="Nacionalidad">
							<html:optionsCollection property="listNacioExtranjero" label="descripcion" value="clave" />
						</nested:select>
					</td>
					
					<td class="datos">
						Pasaporte:
					</td>
					<td class="datos">
						<nested:text name="frmProveedorRecursosPld" property="num_pasaporte" styleId="num_pasaporte" size="10"  
							maxlength="10" title="num_pasaporte" onkeypress="keyPressStr2(1);"/>
					</td>
					
					<td colspan="2" class="datos">
						Fecha de vencimiento de Pasaporte
					</td>
					<td class="datos" >
								<html:text name="frmProveedorRecursosPld" property="fecha_vencimi_pasap" styleId="fecha_vencimi_pasap" readonly="true" styleClass="datosTxtEntrada" />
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
				<nested:text name="frmProveedorRecursosPld" property="anios_residencia" styleId="anios_residencia" size="2"  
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
						<nested:text name="frmProveedorRecursosPld" property="numero_docum_migratorio" styleId="numero_docum_migratorio" size="15"  
							maxlength="15" title="numero_docum_migratorio" onkeypress="keyPressStr2(1);"/>
					</td>
					<td colspan="6" class="datos">
						Fecha de Vencimiento o Expedición (solo aplicable a forma migratoria no inmigrante)
					</td>
				
					<td class="datos" >
								<html:text name="frmProveedorRecursosPld" property="fecha_vencimi_forma_mig" styleId="fecha_vencimi_forma_mig" readonly="true" styleClass="datosTxtEntrada" />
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
	</table>
	
		<tr>
				<td>
					<fieldset style="width: 1200%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					</fieldset>				
				</td>
		</tr>	
		
		
		
		<tr>
			<td>
			<table>
			<tr>
									<td class="datos">
										Tipo de Domicilio
									</td>
									<td>
										<nested:select property="comboTipoDomicilio" styleId="comboTipoDomicilio" title="Opci&oacute;n de Calle">
											<html:option value="" key="seleccionar"/>
											<nested:optionsCollection property="listaTipoDomicilio" label="descripcion" value="clave" />
										</nested:select>
										<br>
									</td>
				
				
			</tr>
				
				<tr>
									<td class="datos">
										Pais
									</td>
									<td>
										<nested:select property="comboPais" styleId="comboPais" title="Opci&oacute;n de Calle">
											<html:option value="" key="seleccionar"/>
											<nested:optionsCollection property="listaPais" label="descripcion" value="clave" />
										</nested:select>
										<br>
									</td>
				
				
				</tr>










				<tr>
								<td class="datos">
									<bean:message key="Actualiza.calle" />
								</td>
								<td>
									<nested:select name="frmProveedorRecursosPld" property="cboCalle"
										styleId="cboCalle" title="Opci&oacute;n de Calle">
										<html:option value="" key="seleccionar" />
										<html:optionsCollection name="frmProveedorRecursosPld" property="listaCalles"
											label="descripcion" value="clave" />
									</nested:select>
									<span class="Estilo3">*</span>
									<br>
								</td>
								<td valign="middle" colspan="2" align="left">
									<nested:text name="frmProveedorRecursosPld" property="txtCalle" styleId="txtCalle" size="28" maxlength="60"
										onkeypress="keyPressStr2(1);" />
									<span class="Estilo3">*</span>
								</td>
			 </tr>
							<tr>
								<td class="datos">
									No Ext:
								</td>
								<td>
									<nested:text name="frmProveedorRecursosPld" property="txtNoExt"
										styleId="txtNoExt" maxlength="30" size="15"
										onkeypress="keyPressStr2(1);" />
									<span class="Estilo3">*</span>
								</td>
								<td class="datos">
									<bean:message key="domicilio.noInt" />
								</td>
								<td>
									<nested:text name="frmProveedorRecursosPld" property="txtNoInt"
										styleId="txtNoInt" size="15" maxlength="30"
										onkeypress="keyPressStr2(1);" />
								</td>
							</tr>
							<tr>
								<td class="datos">
									<bean:message key="domicilio.cp" />
								</td>
								<td>
									<nested:text name="frmProveedorRecursosPld" property="txtCP"
										styleId="txtCP" size="6" maxlength="5"
										onkeypress="return KeyPressNum(0,0,this)"
										onblur="if (jsVerficaCeros(this)){ jsValidarCP(this,document.getElementById('cboEstado'), document.getElementById('cboCiudad'), document.getElementById('cboColonia')); }" />
									<span class="Estilo3">*</span>
								</td>
								<td class="datos">
									<bean:message key="domicilio.estado" />
								</td>
								<td>
									<nested:select name="frmProveedorRecursosPld" property="cboEstado" styleId="cboEstado" style="Width:165px;">
										<html:optionsCollection property="listEdo" label="nombre"
											value="valor" />
									</nested:select>
								</td>
							</tr>
							<tr>
								<td class="datos">
									CIUDAD
								</td>
								<td>
									<html:select name="frmProveedorRecursosPld" property="cboCiudad" styleId="cboCiudad" 
										style="Width:200px;">
										<html:optionsCollection property="listCd" label="nombre"
											value="valor" />
									</html:select>
								</td>
								<td class="datos">
									<bean:message key="domicilio.colonia" />
								</td>
								<td>
									<html:select name="frmProveedorRecursosPld" property="cboColonia" styleId="cboColonia" 
										style="Width:220px;">
										<html:optionsCollection property="listCol" label="nombre" value="valor" />
									</html:select>
									<span class="Estilo3">*</span>
								</td>
							</tr>
							
							<tr>
								<td class="datos">
									Arraigo Años:
								</td>
								<td>
						 		<nested:text name="frmProveedorRecursosPld" property="arraigoAnios" styleId="arraigoAnios" styleClass="input-upper"  onkeypress="KeyPressNum(0,0,this);"  />
							    </td>
								<td class="datos">
									Arraigo Meses:
								</td>
								<td>
						 		<nested:text name="frmProveedorRecursosPld" property="arraigoMeses" styleId="arraigoMeses" styleClass="input-upper"  onkeypress="KeyPressNum(0,0,this);"  />
								</td>
							</tr>
							
							
                			<tr>
								<td class="datos">
									Lada:
								</td>
								<td>
						 		<nested:text name="frmProveedorRecursosPld" property="lada" styleId="lada" styleClass="input-upper" size="5" title="Lada" maxlength="3" onkeypress="KeyPressNum(0,0,this);" onblur="trimEspacios(this);jsVerficaCeros(this);"  />
							    </td>
							  <td class="datos">
									Telefono Particular:
								</td>
								<td>
						 		<nested:text name="frmProveedorRecursosPld" property="telefono" styleId="telefono" styleClass="input-upper"  size="20" title="Telefono" maxlength="8" onkeypress="KeyPressNum(0,0,this);" onblur="trimEspacios(this);if (jsVerficaCeros(this)) jsValidaLongitudTel(1);"  />
								</td>
								<td>
									Ext:
								</td>
								<td>
						 		<nested:text name="frmProveedorRecursosPld" property="extension" styleId="extension" styleClass="input-upper"  size="5" title="Lada" maxlength="4" onkeypress="KeyPressNum(0,0,this);" onblur="trimEspacios(this);jsVerficaCeros(this);"  />
								</td>
							</tr>
                
									
									
									
							<tr>		
									
								<td>
									Email Personal:
								</td>
								<td>
						 		<nested:text name="frmProveedorRecursosPld" property="email" styleId="email" styleClass="input-upper"  maxlength="60" size="24" onblur="isEmailAddress(email);" />
								</td>
							</tr>
									
					<tr>
						<td class="datos">
							<nested:write name="frmProveedorRecursosPld" property="mensajeDatos" />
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
			</td>
		</tr>




			
				
				
			



	
			
			


				
				
			
			 

   <html:hidden property="op" styleId="op" />
   <html:hidden property="idProsOper" styleId="idProsOper" />
   
   <html:hidden property="cboCalle" styleId="cboCalle" />
   <html:hidden property="cboCiudad" styleId="cboCiudad" />
   <html:hidden property="cboEstado" styleId="cboEstado" />
   <html:hidden property="cboColonia" styleId="cboColonia" />
   <html:hidden property="comboTipoDomicilio" styleId="comboTipoDomicilio" />
   
</html:form>
</div>
</body>
</html>