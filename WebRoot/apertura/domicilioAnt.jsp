<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

	<script type="text/javascript">
			var windFact;
			
			function jsValidaAnioResidencia(anios, bMsg) {
				
				   if(document.getElementById('domicilio.aniosResidencia').value == ""){
						    		   document.getElementById('domicilio.aniosResidencia').value = 0;
   				   }	
				
					  if (document.getElementById('cliente.fechaNacimiento').value != "") {
					    if (document.getElementById('domicilio.aniosResidencia').value != "") {
				
						      anios = Number(anios.value);
						      var resid = anios;
						      var edad = getEdad2(document.getElementById('cliente.fechaNacimiento').value);
						      
						      if (resid <= edad){
						    	
						    	   var anios = document.getElementById('domicilio.aniosResidencia').value;
				
							        //
							        var mesess = document.getElementById('domicilio.mesesResidencia').value;
							        if(  (anios <= 1 && mesess < 1) || (anios == 0 && mesess <= 11) ){
								          winDomicilio();
								          windFact.show();
								          document.getElementById('btnDireccionAnterior').style.display="block"
						        	} else {
							       		document.getElementById('btnDireccionAnterior').style.display="none";
							        }
						      } else {
							        document.getElementById('domicilio.aniosResidencia').value = "";
							        document.getElementById('domicilio.aniosResidencia').focus();
							        if(bMsg == true) {
							        	alert('Verificar Años de Residencia');
							        }
						      }
					    } else {
					      document.getElementById('tbDomAnt').style.display='none';
					      document.getElementById('btnDireccionAnterior').style.display="none"
					   	}
				  } else {
					    document.getElementById('domicilio.aniosResidencia').value = "";
					    if(bMsg == true) {
					    	alert('Debe Capturar Antes Fecha de Nacimiento');
					    }
				  }
			}
			
			function  showVentana() {
				if(windFact) {
					windFact.show();
				}
				if(!windFact) {
		   			document.getElementById('tbDomAnt').style.display="block"
					windFact=generateWin('direccionAnte','panel',900,450);
					windFact.show();
				}
		    }
			
			function btnAntDomicilio() {
				if (document.getElementById('domicilio.aniosResidencia').value != "") {
				    var anios = document.getElementById('domicilio.aniosResidencia').value;
				    var mesess = document.getElementById('domicilio.mesesResidencia').value;
				    
				    if(parseInt(anios) <= 1 && parseInt(mesess) < 1) {
				          document.getElementById('btnDireccionAnterior').style.display="block";
					}
				    if(parseInt(anios) == 0 && parseInt(mesess) <= 11) {
				          document.getElementById('btnDireccionAnterior').style.display="block";
					}
				}
			}
			
			function winDomicilio() {
				if(!windFact) {
			   		document.getElementById('tbDomAnt').style.display="block"
					windFact = generateWin('direccionAnte',"panel",900,500);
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
			
			
	function jsValidaMeses(){
		var mesesNumerico; 
		mesesNumerico = Number(document.getElementById('domicilio.mesesResidencia').value);
		if(mesesNumerico>11){
			document.getElementById('domicilio.mesesResidencia').value = 0;
			document.getElementById('domicilio.mesesResidencia').focus();
			alert("El valor de meses, debe ser menor o igual a 11")
		}
		
	}
			
	
	function jsValidarIdColonia(cp,estado,ciudad,idCp){
		apertura.getValidaIdColonia(idCp.value,function(result){
			if(result==true){
				alert("Agregar ID de colonia, Reportar con su Depto de Sistemas");
			}
		});
	}
	
	
	</script>
<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center">
	<tr>
		<td>
			<div id="direccionAnte">
				<div id="panel">
					<table width="100%" id="tbDomAnt" style="display:none;">
						<tr>
						<td colspan="6">
							<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center" id="tbDom">
								<tr>
									<td class="SubTit" colspan="6">
										<bean:message key="domicilio.titulo.anterior"/>
									</td>
								</tr>
								<tr>
									<td width="10%">
										&nbsp;
									</td>
									<td class="datos" align="left" width="25%" valign="bottom">
										<strong><bean:message key="domicilio.calle.tipo"/></strong>
									</td>
									<td class="datos" align="left" width="7%" valign="bottom" colspan="3">
										<strong><bean:message key="domicilio.calle.nombre"/></strong>
									</td>
								</tr>
								<tr>
									<td class="datos">
										<bean:message key="Actualiza.calle"/>
									</td>
									<td>
										<nested:select name="siafaForm" property="domicilioAnt.cveTipoCalle" styleId="domicilioAnt.cveTipoCalle" title="Opci&oacute;n de Calle">
											<html:option value="" key="seleccionar"/>
											<html:optionsCollection name="siafaForm" property="listaCalles" label="descripcion" value="clave" />
										</nested:select>
										<span class="Estilo3">*</span>
										<br>
									</td>
									<td valign="middle" colspan="2" align="left">
										<nested:text name="siafaForm" property="domicilioAnt.calle" styleId="domicilioAnt.calle"
											size="28" maxlength="60" onkeypress="keyPressStr2(1);" />
										<span class="Estilo3">*</span>
									</td>
								</tr>
								<tr>
									<td class="datos">
										<bean:message key="domicilio.noExt"/>
									</td>
									<td>
										<nested:text name="siafaForm" property="domicilioAnt.numeroExt" styleId="domicilioAnt.numeroExt" 
											maxlength="30" size="15" onkeypress="keyPressStr2(1);" />
										<span class="Estilo3">*</span>
									</td>
									<td class="datos">
										<bean:message key="domicilio.noInt"/>
									</td>
									<td>
										<html:text name="siafaForm" property="domicilioAnt.numeroInt" styleId="domicilioAnt.numeroInt"  
											size="15" maxlength="30" onkeypress="keyPressStr2(1);" />
									</td>
								</tr>
								<tr>
									<td class="datos">
										<bean:message key="domicilio.cp"/>
									</td>
									<td>
										<nested:text name="siafaForm" property="domicilioAnt.cp" styleId="domicilioAnt.cp" 
											size="6" maxlength="5" onkeypress="return KeyPressNum(0,0,this)"
											onblur="if (jsVerficaCeros(this)){ jsValidarCP(this,document.getElementById('domicilioAnt.cveEstado'), document.getElementById('domicilioAnt.cveCiudad'), document.getElementById('domicilioAnt.cveColonia')); }" />
											<span class="Estilo3">*</span>
									</td>
									<td class="datos">
										<bean:message key="domicilio.estado"/>
									</td>
									<td>
										<nested:select name="siafaForm" property="domicilioAnt.cveEstado" styleId="domicilioAnt.cveEstado"
											onchange="" style="Width:165px;">
											<html:optionsCollection property="listEdoOld"
												label="nombre" value="valor" />
										</nested:select>																	
									</td>
								</tr>
								<tr>
									<td class="datos">
										CIUDAD
									</td>
									<td>
										<html:select name="siafaForm" property="domicilioAnt.cveCiudad" styleId="domicilioAnt.cveCiudad"
											onchange="" style="Width:200px;">
											<html:optionsCollection property="listCdOld"
												label="nombre" value="valor" />
										</html:select>
									</td>
									<td class="datos">
										<bean:message key="domicilio.colonia"/>
									</td>
									<td>
										<html:select name="siafaForm" property="domicilioAnt.cveColonia" styleId="domicilioAnt.cveColonia"
											onchange="" style="Width:220px;">
											<html:optionsCollection property="listColOld"
												label="nombre" value="valor" />
										</html:select>
												<span class="Estilo3">*</span>
											</td>
											
								<td class="datos">
									Tipo de Domicilio.
								</td>
								<td>
									<html:select property="domicilioAnt.tipoDomicilio" styleId="domicilioAnt.tipoDomicilio"
										onchange="" style="Width:220px;">
										<html:optionsCollection property="listTipoDomicilio"
											label="nombre" value="valor" />
									</html:select>
									<span class="Estilo3">*</span>
								</td>	
											
										</tr>
										<tr>
											<td colspan="4" height="4"></td>
										</tr>
									</table>
								</td>
							</tr>
					</table>
				</div>
			</div>
		</td>
	</tr>
	<tr>
		<td>
			<table width="100%" border="0">
				<tr>
					<td colspan="6">
						<table width="100%" border="0" cellpadding="0" cellspacing="0"
							align="center" id="tbDom">
							<tr>
								<td class="SubTit" colspan="6">
									<bean:message key="domicilio.titulo.actual" />
								</td>
							</tr>
							<tr>
								<td width="10%">
									&nbsp;
								</td>
								<td class="datos" align="left" width="25%" valign="bottom">
									<strong><bean:message key="domicilio.calle.tipo" />
									</strong>
								</td>
								<td class="datos" align="left" width="7%" valign="bottom">
									<strong><bean:message key="domicilio.calle.nombre" />
									</strong>
								</td>
								<td width="35%" align="center" colspan="2">
									<table>
										<tr>
											<td width="20%" height="5%" id="btnDireccionAnterior" style="display: none;">
												<botonTag:boton action="Dirección Anterior"
													id="btnInformeFacturacion" call="javascript:showVentana();" />
											</td>
										</tr>
									</table>
								</td>
							</tr>
							<tr>
								<td class="datos">
									<bean:message key="Actualiza.calle" />
								</td>
								<td>
									<nested:select name="siafaForm" property="domicilio.cveTipoCalle"
										styleId="domicilio.cveTipoCalle" title="Opci&oacute;n de Calle">
										<html:option value="" key="seleccionar" />
										<html:optionsCollection name="siafaForm" property="listaCalles"
											label="descripcion" value="clave" />
									</nested:select>
									<span class="Estilo3">*</span>
									<br>
								</td>
								<td valign="middle" colspan="2" align="left">
									<nested:text name="siafaForm" property="domicilio.calle" styleId="domicilio.calle" size="28" maxlength="60"
										onkeypress="keyPressStr2(1);" />
									<span class="Estilo3">*</span>
								</td>
							</tr>
							<tr>
								<td class="datos">
									<bean:message key="domicilio.noExt" />
								</td>
								<td>
									<nested:text name="siafaForm" property="domicilio.numeroExt"
										styleId="domicilio.numeroExt" maxlength="30" size="15"
										onkeypress="keyPressStr2(1);" />
									<span class="Estilo3">*</span>
								</td>
								<td class="datos">
									<bean:message key="domicilio.noInt" />
								</td>
								<td>
									<nested:text name="siafaForm" property="domicilio.numeroInt"
										styleId="domicilio.numeroInt" size="15" maxlength="30"
										onkeypress="keyPressStr2(1);" />
								</td>
							</tr>
							<tr>
								<td class="datos">
									<bean:message key="domicilio.cp" />
								</td>
								<td>
									<nested:text name="siafaForm" property="domicilio.cp"
										styleId="domicilio.cp" size="6" maxlength="5"
										onkeypress="return KeyPressNum(0,0,this)"
										onblur="if (jsVerficaCeros(this)){ jsValidarCP(this,document.getElementById('domicilio.cveEstado'), document.getElementById('domicilio.cveCiudad'), document.getElementById('domicilio.cveColonia')); }" />
									<span class="Estilo3">*</span>
								</td>
								<td class="datos">
									<bean:message key="domicilio.estado" />
								</td>
								<td>
									<nested:select name="siafaForm" property="domicilio.cveEstado" styleId="domicilio.cveEstado" style="Width:165px;">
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
									<html:select name="siafaForm" property="domicilio.cveCiudad" styleId="domicilio.cveCiudad" 
										style="Width:200px;">
										<html:optionsCollection property="listCd" label="nombre"
											value="valor" />
									</html:select>
								</td>
								<td class="datos">
									<bean:message key="domicilio.colonia" />
								</td>
								<td>
									<html:select name="siafaForm" property="domicilio.cveColonia" styleId="domicilio.cveColonia" style="Width:220px;" 
									onblur="jsValidarIdColonia(document.getElementById('domicilio.cp')
									, document.getElementById('domicilio.cveEstado')
									, document.getElementById('domicilio.cveCiudad')
									, document.getElementById('domicilio.cveColonia'));">
										<html:optionsCollection property="listCol" label="nombre" value="valor" />
									</html:select>
									<span class="Estilo3">*</span>
								</td>
							</tr>
							<tr>
								<td class="datos">
									Antiguedad
								</td>
								<td>
									<nested:text name="siafaForm" property="domicilio.aniosResidencia" styleId="domicilio.aniosResidencia" 
										maxlength="2" size="5"
										onkeypress="KeyPressNum(0,0,this);"/>
									<span class="Estilo3">*</span>
									Años
									<nested:text name="siafaForm" property="domicilio.mesesResidencia" styleId="domicilio.mesesResidencia" 
										maxlength="2" size="5"
										onkeypress="KeyPressNum(0,0,this);" onblur="jsValidaMeses();jsValidaAnioResidencia(this,true);" />
									<span class="Estilo3">*</span>
									Meses
								</td>

								
								<td class="datos">
									Tipo de Domicilio
								</td>
								<td>
									<html:select property="domicilio.tipoDomicilio" styleId="domicilio.tipoDomicilio"
										onchange="" style="Width:220px;">
										<html:optionsCollection property="listTipoDomicilio"
											label="nombre" value="valor" />
									</html:select>
									<span class="Estilo3">*</span>
								</td>
								
							</tr>
							
							
							
							
						</table>
					</td>
				</tr>
			</table>
		</td>
	</tr>	
</table>
<nested:hidden name="siafaForm" property="domicilio.idDomicilio" styleId="domicilio.idDomicilio"></nested:hidden>
<nested:hidden name="siafaForm" property="domicilioAnt.idDomicilio" styleId="domicilioAnt.idDomicilio"></nested:hidden>