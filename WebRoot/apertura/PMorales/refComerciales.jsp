

<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
response.setHeader("Cache-Control","no-cache");
response.setHeader("Cache-Control","no-store");
response.setHeader("Pragma","no-cache"); 
response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
	<title>:: FINANMADRID :: Apertura</title>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
	<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css"
		rel="stylesheet" type="text/css">
			<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css"
		rel="stylesheet" type="text/css">
		
	<script language="javascript"
		src="<%=request.getContextPath()%>/scripts/util.js"></script>
	<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
		function jsCarga(){
		  Habilitacombo(frmRefComerciales.cboEstado,false);
		  Habilitacombo(frmRefComerciales.cboCiudad,false);
		}
		
		function jsAgregar(){
		  if (jsValidarRequeridos("txtRazonSocial,cboRelacion,cboCalle,txtCalle,txtNoExt,txtCP,cboColonia,cboTipoTel,txtLada,txtTelefono", frmRefComerciales)){
		  		if (frmRefComerciales.idRefComercial.value == ''){
		  			apertura.estanALimiteLasReferenciasComerciales(frmRefComerciales.hiddenIdProsOper.value, 
		    			function(data){
		    				if (data){
								alert('Solo puede almacenar 3 Referencias Comerciales como máximo');
				   				frmRefComerciales.txtRazonSocial.focus();
				   			} else{
				   			 	jsAlta();
				   			}
				   		}
				   	);
				} else {
					jsAlta();
				}
		    	
		  }
		  else{return;}
		}
		
		function jsAlta(){
			frmRefComerciales.op.value='Alta';
		    frmRefComerciales.opCP.value='';
		    Habilitacombo(frmRefComerciales.cboEstado,true);
		    Habilitacombo(frmRefComerciales.cboCiudad,true);
		    mostrarMascara();    
		    frmRefComerciales.submit();
		}
		
		
		function jsEliminar(){
			if (frmRefComerciales.idRefComercial.value != ''){
				frmRefComerciales.op.value='Eliminar';
				frmRefComerciales.opCP.value='';
				Habilitacombo(frmRefComerciales.cboEstado,true);
				Habilitacombo(frmRefComerciales.cboCiudad,true); 
				mostrarMascara();
				frmRefComerciales.submit();
			} else{
				alert("Primero debe seleccionar una elemento de la lista");
			}
		}
		
		function jsLimpiar(){
		  frmRefComerciales.op.value="Limpiar";
		  frmRefComerciales.opCP.value='';
		  Habilitacombo(frmRefComerciales.cboEstado,true);
		  Habilitacombo(frmRefComerciales.cboCiudad,true); 
		  mostrarMascara();
		  frmRefComerciales.submit();
		}
		
		function enviarRefComercial(valor){
			frmRefComerciales.op.value='Consulta';
			frmRefComerciales.opCP.value='1';
			frmRefComerciales.idRefComercial.value=valor;
			mostrarMascara();
			frmRefComerciales.submit();
		}

		function jsValidaCP(campo)
		{
		  	var CP =  campo.value;
		  	CP =  new String (CP);
		  	CP = trim(CP);
		  	if(CP.length == 0 )
		  		return;
		  	if(CP.length > 0 && CP.length < 5)
		  	{
		    	alert("Verifique: Codigo postal - Longitud Incorrecta")
		    	campo.value = "";
		    	campo.focus();
		       	return;
		  	}
		  	
		  	target=new Array ('cboCiudad','cboColonia','cboEstado');
		  	catalogos.mkCd(CP, function(dwrs){fill(dwrs,target[0])});
			catalogos.mkCol(CP, function(dwrs){
				fill(dwrs,target[1])
				if(document.getElementById(target[1]).options.length == 0)
				{
					alert('No existe el Codigo Postal');
					campo.focus();
				}
			});
			catalogos.mkEdo(CP, function(dwrs){fill(dwrs,target[2])});
		}
		
		function fill(dwrs,target)
		{
			if (dwrs != null && typeof dwrs == 'object')
			{
				dwr.util.removeAllOptions(target);
				dwr.util.addOptions(target, dwrs, 
				function(dwrs)
				{
				  	var anOption = document.createElement("OPTION") 
					var comboTest = document.getElementById(target);
					anOption.text = dwrs.nombre; 
					anOption.value = dwrs.valor;
					comboTest.options.add(anOption);
				});
			} 
		}
		
		function jsSubmit(opt)
		{
		    Habilitacombo(frmRefComerciales.cboEstado,true);
		    Habilitacombo(frmRefComerciales.cboCiudad,true);
		    frmRefComerciales.op.value=opt;
		    mostrarMascara();
		    frmRefComerciales.submit();
		}
		
		function verificaCP(){
		if (frmRefComerciales.cboCiudad.options.length==1){
		  	alert ('El Código Postal no existe');
		  	frmRefComerciales.txtCP.focus();
		  }
		
		}
		
		function jsCambiaCamposC(param)
		{
		  frmRefComerciales.txtCP.value = window.ifrmUbica.ifrmUbica.txCp.value;
		  QuitarTodos(frmRefComerciales.cboEstado);
		  QuitarTodos(frmRefComerciales.cboCiudad);
		  QuitarTodos(frmRefComerciales.cboColonia);
		  Agregar(window.ifrmUbica.ifrmUbica.cboCd,frmRefComerciales.cboCiudad);
		  Agregar(window.ifrmUbica.ifrmUbica.cboEdo,frmRefComerciales.cboEstado);
		  Agregar(window.ifrmUbica.ifrmUbica.cboColonia,frmRefComerciales.cboColonia);
		  posicionaCombo(frmRefComerciales.cboCiudad,window.ifrmUbica.ifrmUbica.strCiudad.value);
		  posicionaCombo(frmRefComerciales.cboEstado,window.ifrmUbica.ifrmUbica.strEstado.value);
		  if (param==0){
		      posicionaCombo(frmRefComerciales.cboColonia,window.ifrmUbica.ifrmUbica.strColonia.value);
		  }  
		}
		
		function jsVerficaCeros(campo){
		  var texto = trim(campo.value);
		  if (texto.length > 0){
		    if(texto * 1 == 0){
		      alert("Verificar los datos");
		      campo.value = "";
		      campo.focus();
		      return false;
		    }
		    else {return true;}
		  }
		  else {return true;}
		}
		
		function jsValidaLongitudTel(aux){
		  var digitos = 0;
		  var lada;
		  var telefono;
		
		  if(aux == 1 ){
		    lada =  frmRefComerciales.txtLada.value;
		    telefono =  frmRefComerciales.txtTelefono.value;
		    ext = frmRefComerciales.txtExtension.value;
		  }
		
		  lada = new String (lada);
		  lada = trim(lada);
		
		  telefono = new String (telefono);
		  telefono = trim(telefono);
		
		  if (lada.length>0 || telefono.length>0){
		    digitos = Number(lada.length) + Number(telefono.length);
		
		    if(digitos < 10 || digitos > 10){
		      alert("Verifique: Lada y Telefono - Longitud Incorrecta")
		      if(aux == 1 ){
		        frmRefComerciales.txtLada.value = "";
		        frmRefComerciales.txtTelefono.value = "";
		        ext = frmRefComerciales.txtExtension.value;
		        frmRefComerciales.txtLada.focus();
		      }
		    }
		  }
		}
		
		function trim(s) {
		  return s.replace( /^\s*/, "" ).replace( /\s*$/, "" );
		}
		
		window.name="refComerciales";
	</script>

	<STYLE type="text/css">
A:link {
	COLOR: red;
	TEXT-DECORATION: none
}

A:visited {
	COLOR: red;
	TEXT-DECORATION: none
}

A:active {
	TEXT-DECORATION: none
}

A:hover {
	COLOR: blue;
	TEXT-DECORATION: underline
}

.Estilo3 {
	color: #FF0000
}
</STYLE>

</head>
<body leftmargin="0" marginwidth="" class="GridItem" onload="jsCarga();iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
	<html:form method="POST" action="/RefComerciales">
		<table align="center" width="95%">
			<tr class="pestana" align="center">
				<td width="100%">
					<table width="100%">
						<tr>
							<td colspan="4" align="center" class="TitPrinc">
								Apertura de Cr&eacute;ditos
							</td>
						</tr>
					</table>
				</td>
			</tr>
			<tr>
				<td>
					<%@include file="../menu.jsp"%>
				</td>
			</tr>
			<tr>
				<td width="100%">
					<table width="95%" border="0" align="center">
						<tr>
							<td>
								<table width="95%" border="0" align="center" cellpadding="5">
									<tr>
										<td colspan="3" class="SubTit">
											Referencias (3 Referencias Minimo)
										</td>
									</tr>
									<tr>
										<td>
											<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center">
												<tr>
													<td>
														<table width="80%" align="left">
															<tr height="27">
																<td width="15%" scope="col" class="datos">
																	Nombre o Raz&oacute;n Social
																</td>
																<td width="85%" scope="col">
																	<html:text property="txtRazonSocial" size="64"
																		onkeypress="keyPressStr2(0);" title="Razon Social"
																		maxlength="150" />
																	<span class="Estilo3">*</span>
																</td>
															</tr>
															<tr>
																<td class="datos">
																	Relaci&oacute;n:
																</td>
																<td class="etiquetaprinc">
																	<html:select property="cboRelacion"
																		title="Opción de Relacion" style="Width:145px;">
																		<html:optionsCollection property="listaRelaciones"
																			label="nombre" value="valor" />
																	</html:select>
																	<span class="Estilo3">*</span>
																</td>
															</tr>
														</table>
													</td>
												</tr>
												<tr>
													<td colspan="6" class="SubTit">
														Direcci&oacute;n
														<span class="Estilo3">*</span>
													</td>
												</tr>
												<tr>
													<td colspan="6">
														<table width="80%" align="left">
															<tr>
																<td class="datos">
																	Domicilio
																</td>
																<td width="35%">
																	<html:select property="cboCalle" styleId="cboCalle"
																		title="Opción de Calle">
																		<html:optionsCollection property="listaCalles"
																			label="nombre" value="valor" />
																	</html:select>
																	<br>
																	<html:text property="txtCalle" styleId="txtCalle"
																		maxlength="30" title="Calle"
																		onkeypress="keyPressStr2(1);" />
																</td>
																<td width="9%" class="datos">
																	No. Ext
																</td>
																<td width="26%">
																	<html:text property="txtNoExt" size="5"
																		styleId="txtNoExt" maxlength="30" title="No. Ext"
																		onkeypress="keyPressStr2(1);" />
																</td>
																<td class="datos">
																	No. Int
																</td>
																<td>
																	<html:text property="txtNoInt" size="5"
																		styleId="txtNoInt" maxlength="30" title="No. Int"
																		onkeypress="keyPressStr2(1);" />
																</td>
															</tr>
															<tr>
																<td class="datos">
																	CP
																</td>
																<td>
																	<html:text property="txtCP" size="6" styleId="txtCP"
																		maxlength="5" title="Codigo Postal"
																		onkeypress="return KeyPressNum(0,0,this)"
																		onblur="jsValidaCP(this);" />
																</td>
																<td class="datos">
																	Estado
																</td>
																<td>
																	<html:select property="cboEstado" 
																		style="Width:165px;" styleId="cboEstado">
																		<html:optionsCollection property="listEdo"
																			label="nombre" value="valor" />
																	</html:select>
																</td>
															</tr>
															<tr>
																<td class="datos">
																	Ciudad
																</td>
																<td>
																	<html:select property="cboCiudad" 
																		style="Width:200px;" styleId="cboCiudad">
																		<html:optionsCollection property="listCd"
																			label="nombre" value="valor" />
																	</html:select>
																</td>
																<td class="datos">
																	Colonia
																</td>
																<td>
																	<html:select property="cboColonia" 
																		style="Width:230px;" styleId="cboColonia">
																		<html:optionsCollection property="listCol"
																			label="nombre" value="valor" />
																	</html:select>
																</td>
															</tr>
														</table>
													</td>
												</tr>
												<tr>
													<td class="SubTit" colspan="6">
														Tel&eacute;fono
														<span class="Estilo3">*</span>
													</td>
												</tr>
												<tr>
													<td colspan="6">
														<table width="70%" align="center">
															<tr>
																<td width="17%" align="center" class="datos">
																	<div align="center">
																		Tipo:
																	</div>
																</td>
																<td width="8%" align="center" class="datos">
																	Lada:
																</td>
																<td width="6%" class="etiqueta">
																	&nbsp;
																</td>
																<td width="14%" align="center" class="datos">
																	N&uacute;mero:
																</td>
																<td width="6%" align="center">
																	&nbsp;
																</td>
																<td width="8%" class="datos">
																	<div align="center">
																		Ext:
																	</div>
																</td>
															</tr>
															<tr>
																<td align="center">
																	<html:select property="cboTipoTel" styleId="cboTipoTel"
																		title="Opción de Telefono" style="Width:100px;">
																		<html:optionsCollection property="listaTelefonos"
																			label="nombre" value="valor" />
																	</html:select>
																</td>
																<td align="center">
																	<html:text property="txtLada" title="Lada" size="5"
																		maxlength="3" onkeypress="KeyPressNum(0,0,this);"
																		onblur="jsVerficaCeros(this);" />
																</td>
																<td align="center">
																	-
																</td>
																<td align="center">
																	<html:text property="txtTelefono" title="Telefono"
																		size="20" maxlength="8"
																		onkeypress="KeyPressNum(0,0,this);"
																		onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel(1);}" />
																</td>
																<td align="center">
																	-
																</td>
																<td class="etiqueta" align="center">
																	<html:text property="txtExtension" size="10"
																		title="Ext" maxlength="5"
																		onkeypress="KeyPressNum(0,0,this);"
																		onblur="jsVerficaCeros(this);" />
																</td>
															</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
									<td>
										<table width="100%" align="center">
											<tr class="etiquetaprinc">
												<td align="left">
													<a href="#" type="button" class="boton"
														onclick="jsAgregar()">Almacenar</a> &nbsp;&nbsp;
													<a href="#" type="button" class="boton"
														onclick="jsEliminar()">Eliminar</a> &nbsp;&nbsp;
													<a href="#" type="button" class="boton"
														onclick="jsLimpiar()">Limpiar</a>
												</td>
											</tr>
										</table>
									</td>
									<tr>
									</tr>
								</table>
								</br>

								<table width="60%" id="tblDatos" align="center">
									<tr class="trHeader">
										<td width="70%" align="center" class="datosConFondo">
											Raz&oacute;n Social
										</td>
										<td width="30%" align="center" class="datosConFondo">
											Relación
										</td>
									</tr>
									<%int i=0; %>
									<logic:notEmpty name="listaValor">
										<logic:iterate id="valorItem" name="listaValor">
											<%if(i%2==0){%>
											<tr class="datos1"
												onClick="javascript:enviarRefComercial('<bean:write name="valorItem" property="idRefComercial"/>');">
												<%}else{ %>
											
											<tr class="datos2"
												onClick="javascript:enviarRefComercial('<bean:write name="valorItem" property="idRefComercial"/>');">
												<%}%>
												<td>
													<bean:write name="valorItem" property="razonSocial" />
												</td>
												<td>
													&nbsp;
													<bean:write name="valorItem"
														property="catRelacionesComerciales.descripcion" />
												</td>
											</tr>
											<%i++; %>
										</logic:iterate>
									</logic:notEmpty>
								</table>
					</table>
				</td>
			</tr>
		</table>
		<html:hidden property="op" />
		<input type="hidden" name="valor" value="" />
		<html:hidden property="idRefComercial" />
		<html:hidden property="opCP" />
		<html:hidden property="idProsOper" styleId="hiddenIdProsOper" />
	</html:form>
	</div>
</body>
</html:html>
