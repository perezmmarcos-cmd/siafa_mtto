<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/apertura.js'></script>


<script type="text/javascript">

			function jsFechaNacimiento(fecha) {
				MuestraCalendario(fecha,'<%=request.getContextPath()%>/general/','false');
				    cobranza.getEdad(fecha.value,function(result){
			    		if(result < 100){
			 	    			if (jsValidarMayoriaDeEdad2(fecha.value)) {
									calcularRFC(document.getElementById('cliente.nombre').value, document.getElementById('cliente.paterno').value, document.getElementById('cliente.materno').value, document.getElementById('cliente.fechaNacimiento').value, 'cliente.rfc');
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
			
			
			function jsFechaNormal(fecha) {
				MuestraCalendario(fecha,'<%=request.getContextPath()%>/general/','false');
			    cobranza.getEdad(fecha.value,function(result){
    			document.getElementById('cliente.fechaNacimiento').value = "";
    			fecha.focus();
				});
			}
			
			
			function jsValidaBuro(ban) {

				
			}
			
			function jsCurpValida() {
				var curp = document.getElementById('prospectoFisico.curp').value;
				if (curp.length != 18) {
					alert("El curp se conforma de 18 caracteres!!");
					document.getElementById('prospectoFisico.curp').value = "";
				}
			}	
			
			function jsGenraRfcCurp(){
				calcularRFC(document.getElementById('cliente.nombre').value, document.getElementById('cliente.paterno').value, document.getElementById('cliente.materno').value, document.getElementById('cliente.fechaNacimiento').value, 'cliente.rfc');
				calcularCurp(document.getElementById('cliente.nombre').value, document.getElementById('cliente.paterno').value, document.getElementById('cliente.materno').value, document.getElementById('cliente.rfc').value,document.getElementById('prospectoFisico.sexo').value,document.getElementById('prospectoFisico.cveLugNacimiento').value, 'prospectoFisico.curp');
			}
			
			
	function jsMuestraExtranjero(){
		var elem = document.getElementById('dvExtranjero');
		if(document.getElementById('prospectoFisico.cveLugNacimiento').value=='33'){
			elem.style.display="block";
		}else{
			elem.style.display="none";
		}
	}
			

	
	
	function validaNacionalidad(clave, nacionalidad){
			if(document.getElementById('prospectoFisico.cveLugNacimiento').value == 33){
						document.getElementById('prospectoFisico.cveNacionalidad').value = 4;
						document.getElementById('pais_que_asigna').value = 4;
			}else{
				jsVerificaLugarNacimiento(clave, nacionalidad);
			}
	}
	
	
	function validaPaisAsignado(){
			if(document.getElementById('prospectoFisico.cveLugNacimiento').value == 33){
				document.getElementById('pais_que_asigna').value = document.getElementById('prospectoFisico.cveNacionalidad').value;
			}
	}
		
	function validaAnios_residencia(){
		if(document.getElementById('anios_residencia').value > 100){
				alert("Los años de residencia no pueden exceder a 99");
				document.getElementById('anios_residencia').value = 0;
		}
		
		cobranza.getEdad(document.getElementById('cliente.fechaNacimiento').value,function(result){
				if(result < document.getElementById('anios_residencia').value){
						alert("Los años de residencia no pueden ser mayores a la edad del titular");
						document.getElementById('anios_residencia').value = "";
				}

		});
	}
	
	function jsNoNacional(){
			if(document.getElementById('prospectoFisico.cveLugNacimiento').value == 33){
				document.getElementById('pais_que_asigna').value = 4;
				document.getElementById('prospectoFisico.cveNacionalidad').value = 4;
			}
	}
	
	
</script>

<table width="100%">
	<tr>
		<td colspan="3" class="SubTit">
			Datos del Cliente
		</td>
	</tr>
	<tr>
		<td height="8"></td>
	</tr>
	<tr>
		<td colspan="3">
			<table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
					<td class="datos">
						Paterno
					</td>
					<td>
						<nested:text name="siafaForm" property="cliente.paterno" styleId="cliente.paterno" size="20" 
							maxlength="80" title="Paterno" onkeypress="keyPressStr3(0)"
							onblur="trimEspacios(this); 
							calcularRFC(document.getElementById('cliente.nombre').value, document.getElementById('cliente.paterno').value, document.getElementById('cliente.materno').value, document.getElementById('cliente.fechaNacimiento').value, 'cliente.rfc');
							calcularCurp(document.getElementById('cliente.nombre').value, document.getElementById('cliente.paterno').value, document.getElementById('cliente.materno').value, document.getElementById('cliente.rfc').value,document.getElementById('prospectoFisico.sexo').value,document.getElementById('prospectoFisico.cveLugNacimiento').value, 'prospectoFisico.curp');" />
					<span class="Estilo3">*</span>
					</td>
					<td class="datos">
						Materno
					</td>
					<td>
						<nested:text name="siafaForm" property="cliente.materno" styleId="cliente.materno" size="20"  
							maxlength="80" title="Materno" onkeypress="keyPressStr3(0)"
							onblur="trimEspacios(this); 
							calcularRFC(document.getElementById('cliente.nombre').value, document.getElementById('cliente.paterno').value, document.getElementById('cliente.materno').value, document.getElementById('cliente.fechaNacimiento').value, 'cliente.rfc');
							calcularCurp(document.getElementById('cliente.nombre').value, document.getElementById('cliente.paterno').value, document.getElementById('cliente.materno').value, document.getElementById('cliente.rfc').value,document.getElementById('prospectoFisico.sexo').value,document.getElementById('prospectoFisico.cveLugNacimiento').value, 'prospectoFisico.curp');" />
					</td>
					<td class="datos">
						Nombre (s)
					</td>
					<td>
						<nested:text name="siafaForm" property="cliente.nombre" styleId="cliente.nombre" size="20" 
							maxlength="80" title="Nombre" onkeypress="keyPressStr2(0);"
							onblur="trimEspacios(this); quitarArticulos(this); dobleEspacio(this); validarPunto(this); 
							calcularRFC(document.getElementById('cliente.nombre').value, document.getElementById('cliente.paterno').value, document.getElementById('cliente.materno').value, document.getElementById('cliente.fechaNacimiento').value, 'cliente.rfc');										
							calcularCurp(document.getElementById('cliente.nombre').value, document.getElementById('cliente.paterno').value, document.getElementById('cliente.materno').value, document.getElementById('cliente.rfc').value, document.getElementById('prospectoFisico.sexo').value, document.getElementById('prospectoFisico.cveLugNacimiento').value, 'prospectoFisico.curp');" />
						<span class="Estilo3"> *</span>
					</td>
				</tr>
				<tr>
					<td width="10%" class="datos">
						Fecha de Nacimiento
					</td>
					<td width="22%">
						<nested:text name="siafaForm" property="cliente.fechaNacimientoStr" styleId="cliente.fechaNacimiento" 
							title="Fecha Nacimiento" maxlength="10" size="13" readonly="true" />
						&nbsp;
						<html:link styleId="calendario" href="javascript:jsFechaNacimiento(document.getElementById('cliente.fechaNacimiento'));" >
							<IMG alt="Indicar la fecha" align="middle" border="0" src="<%=request.getContextPath()%>/images/calendar.gif"/>
						</html:link>	 
						<span class="Estilo3">*</span>
					</td>
					<td width="12%" class="datos">
						R.F.C.
						<br>
						<span class="Campo">XXXXAAMMDDXXX</span>
					</td>
					<td width="22%" colspan="3">
						<nested:text name="siafaForm" property="cliente.rfc" styleId="cliente.rfc" size="20" 
							maxlength="13" onkeypress="keyPressStr2(1);"
							onblur="calcularCurp(document.getElementById('cliente.nombre').value, document.getElementById('cliente.paterno').value, document.getElementById('cliente.materno').value, document.getElementById('cliente.rfc').value,document.getElementById('prospectoFisico.sexo').value,document.getElementById('prospectoFisico.cveLugNacimiento').value, 'prospectoFisico.curp');" />
					<span class="Estilo3">*</span>
					</td>
					
				</tr>
				<tr>
					<td class="datos">
						Sexo
					</td>
					<td>
						<nested:select name="siafaForm" property="prospectoFisico.sexo" styleId="prospectoFisico.sexo"
							style="Width:140px;"
							onblur="calcularCurp(document.getElementById('cliente.nombre').value, document.getElementById('cliente.paterno').value, document.getElementById('cliente.materno').value, document.getElementById('cliente.rfc').value,document.getElementById('prospectoFisico.sexo').value,document.getElementById('prospectoFisico.cveLugNacimiento').value, 'prospectoFisico.curp');">
							<html:option value="" key="seleccionar" />
							<html:option value="M">Masculino</html:option>
							<html:option value="F">Femenino</html:option>
						</nested:select>
						<span class="Estilo3">*</span>
					</td>
					<td class="datos">
						Estado Civil
					</td>
					<td>
						<nested:select name="siafaForm" property="prospectoFisico.cveEdoCivil" styleId="prospectoFisico.cveEdoCivil" style="Width:220px;">
							<html:option value="" key="seleccionar" />
							<html:optionsCollection property="listEdoCiv" label="descripcion" value="clave" />
						</nested:select>
						<span class="Estilo3">*</span>
					</td>
					<td width="14%" class="datos">
						Nacionalidad
					</td>
					<td width="21%">
						<nested:select name="siafaForm" property="prospectoFisico.cveNacionalidad" styleId="prospectoFisico.cveNacionalidad"
							style="Width:165px;" title="Nacionalidad"  onchange="validaPaisAsignado();">
							<html:optionsCollection property="listNacio" label="descripcion" value="clave" />
						</nested:select>
						<span class="Estilo3">*</span>
					</td>
				</tr>

				<tr>
					<td class="datos">
						Grado Maximo de Estudios
					</td>
					<td>
						<nested:select name="siafaForm"  property="prospectoFisico.cveGradoEstudios" styleId="prospectoFisico.cveGradoEstudios" style="Width:165px;">
							<html:option value="" key="seleccionar" />
							<html:optionsCollection property="listaStudy" label="descripcion" value="clave" />
						</nested:select>
					</td>
					<td class="datos">
						Lugar de Nacimiento
					</td>
					<td>
						<nested:select name="siafaForm"  property="prospectoFisico.cveLugNacimiento" styleId="prospectoFisico.cveLugNacimiento" style="Width:165px;"
							onblur="calcularCurp(document.getElementById('cliente.nombre').value, document.getElementById('cliente.paterno').value, document.getElementById('cliente.materno').value, document.getElementById('cliente.rfc').value, document.getElementById('prospectoFisico.sexo').value, document.getElementById('prospectoFisico.cveLugNacimiento').value, 'prospectoFisico.curp');"
							onchange="validaNacionalidad(document.getElementById('prospectoFisico.cveLugNacimiento').value,'prospectoFisico.cveNacionalidad');jsMuestraExtranjero();jsNoNacional();"
							>
							<html:option value="" key="seleccionar" />
							<html:optionsCollection property="listEdoNac" label="descripcion" value="clave" />
						</nested:select>
						<span class="Estilo3">*</span>
					</td>
					<td class="datos">
						Dependientes (Incluyendo el cliente)
					</td>
					<td>
						<nested:text name="siafaForm" property="prospectoFisico.dependientes" styleId="prospectoFisico.dependientes"
							size="5" maxlength="2" onkeypress="KeyPressNum(0,0,this);" />
						
					</td>
				</tr>
				<tr>
					<td width="14%" class="datos">
						CURP
					</td>
					<td width="21%" colspan="${siafaForm.idRol==1?9:0}">
						<nested:text name="siafaForm" property="prospectoFisico.curp" styleId="prospectoFisico.curp" size="25"
							maxlength="18" onkeypress="keyPressStr2(1);"
							onblur="jsCurpValida();" />
					<span class="Estilo3">*</span>	
					</td>
					<logic:equal name="siafaForm" property="idRol" value="2">
						<td width="14%" class="datos">
							Parentesco
						</td>
						<td width="21%" colspan="7">
							<nested:select name="siafaForm" property="cliente.cveParentesco" styleId="cliente.cveParentesco" style="Width:170px;">
								<html:option value="" key="seleccionar" />
								<html:optionsCollection property="listaParentescos" label="descripcion" value="clave" />
							</nested:select>
							<span class="Estilo3">*</span>
						</td>
					</logic:equal>
				</tr>
				<tr>
					<td colspan="3" class="datos" align="left" >
						¿Ocupa o ha ocupado durante los &uacute;ltimos 6 años alg&uacute;n
						cargo en la funci&oacute;n p&uacute;blica?
						&nbsp;&nbsp;&nbsp;&nbsp;
						<nested:select name="siafaForm"  property="prospectoFisico.cveCargoPublico" styleId="prospectoFisico.cveCargoPublico"
							onchange="jsValidarCargo(this, document.getElementById('prospectoFisico.cargoPublico'))"
							style="Width:140px;">
							<html:option value="N">No</html:option>
							<html:option value="S">Si</html:option>
						</nested:select>
						<span class="Estilo3">*</span>
					</td>
					<td colspan="7" class="datos" align="right">
						Cargo
						&nbsp;&nbsp;&nbsp;&nbsp;
						<nested:text name="siafaForm" property="prospectoFisico.cargoPublico" 
							disabled="${siafaForm.prospectoFisico.cveCargoPublico == 'N'}"
							styleId="prospectoFisico.cargoPublico" size="50" maxlength="80"
							title="Cargo Publico" onkeypress="keyPressStr2(1)" />
					</td>
				</tr>
				<tr>
					<td class="datos" align="left">
						Email
					</td>
					<td align="left">
						<nested:text name="siafaForm" property="prospectoFisico.correo" size="30" styleId="prospectoFisico.correo"
							maxlength="100" onblur="isEmailAddress(document.getElementById('prospectoFisico.correo'));" />
					<span class="Estilo3">*</span>
					</td>
					<td class="datos" align="left">
						Situacion Vivienda
					</td>
					<td align="left" colspan="7">
						<nested:select name="siafaForm" property="prospectoFisico.cveVivienda" styleId="prospectoFisico.cveVivienda" style="Width:200px;">
							<html:option value="" key="seleccionar" />
							<html:optionsCollection property="listSitViven" label="descripcion" value="clave" />
						</nested:select>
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
						<nested:text name="siafaForm" property="num_ident_fiscal" styleId="num_ident_fiscal" size="15"  
							maxlength="15" title="num_ident_fiscal" onkeypress="keyPressStr2(1);"/>
					</td>
					
					<td colspan="3"  class="datos">
						Pais asignado:
						<span class="Estilo3">*</span>
					</td>
					<td >
						<nested:select name="siafaForm" property="pais_que_asigna"
							style="Width:165px;" title="Nacionalidad">
							<html:optionsCollection property="listNacioExtranjero" label="descripcion" value="clave" />
						</nested:select>
					</td>
					<td colspan="3"  class="datos">
						Estado del Pais donde nacio:
						<span class="Estilo3">*</span>
					</td>
					<td>
					<nested:text name="siafaForm" property="estadoExtranjero" styleId="estadoExtranjero" size="25" maxlength="25" title="estadoExtranjero" onkeypress="keyPressStr3(0)" onblur="trimEspacios(this);"  />
					</td>
					
					
					<td class="datos">
						Pasaporte:
					</td>
					<td class="datos">
						<nested:text name="siafaForm" property="num_pasaporte" styleId="num_pasaporte" size="10"  
							maxlength="10" title="num_pasaporte" onkeypress="keyPressStr2(1);"/>
					</td>
					
					<td colspan="2" class="datos">
						Fecha de vencimiento de Pasaporte
					</td>
					<td class="datos" >
								<html:text name="siafaForm" property="fecha_vencimi_pasap" styleId="fecha_vencimi_pasap" readonly="true" styleClass="datosTxtEntrada" />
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
				<nested:text name="siafaForm" property="anios_residencia" styleId="anios_residencia" size="2"  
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
						<nested:text name="siafaForm" property="numero_docum_migratorio" styleId="numero_docum_migratorio" size="15"  
							maxlength="15" title="numero_docum_migratorio" onkeypress="keyPressStr2(1);"/>
					</td>
					<td colspan="6" class="datos">
						Fecha de Vencimiento o Expedición (solo aplicable a forma migratoria no inmigrante)
					</td>
				
					<td class="datos" >
								<html:text name="siafaForm" property="fecha_vencimi_forma_mig" styleId="fecha_vencimi_forma_mig" readonly="true" styleClass="datosTxtEntrada" />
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
	
	
<nested:hidden name="siafaForm" property="cliente.idPersona" styleId="cliente.idPersona"/>
<nested:hidden name="siafaForm" property="prospectoFisico.idProsFisico" styleId="prospectoFisico.idProsFisico"/>
<nested:hidden name="siafaForm" property="validaBuro" styleId="validaBuro"/>
<nested:hidden name="siafaForm" property="pais_que_asigna" styleId="pais_que_asigna" />


