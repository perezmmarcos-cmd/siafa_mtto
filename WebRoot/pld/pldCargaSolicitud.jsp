<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>


<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 

<script type='text/javascript' src='<%=request.getContextPath()%>/scripts/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
  
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
	if (tecla==116) {
		event.keyCode=0;
		event.returnValue=false;
	}
}

function jsGuardar(){
		document.getElementById("idProsOper").value;
		document.getElementById("op").value="Guardar";
		mostrarMascara();
		document.forms[0].submit();
}


function jsGuardaRel(){
	if(document.getElementById("paternoRels").value != '' || document.getElementById("maternoRels").value != '' || document.getElementById("nombreRels").value != '' 
			||  document.getElementById("cboParientesPep").value != '0' ){
		document.getElementById("idProsOper").value;
		document.getElementById("op").value="GuardarRel";
		mostrarMascara();
		document.forms[0].submit();
	}else{
		alert("Es obligatorio capturar nombres y pariente pep");
	}
}



function jsLimpiar(){
	
	
		document.getElementById("entidad").value= "";
		document.getElementById("paternoRels").value= "";
		document.getElementById("maternoRels").value= "";
		document.getElementById("nombreRels").value= "";
		document.getElementById("relacionExtranjeroRels").value= "";
	
		document.getElementById("tipoManejoEfectivo").value= "";
		document.getElementById("recursoDestinatario").value= "";
		document.getElementById("relacionClienteTercero").value= "";
		document.getElementById("razonTercero").value= "";
		document.getElementById("aportacionUnicaTercero").value= "";
		document.getElementById("clientePoliExpuesto").value= "";
		document.getElementById("avalPoliExpuesto").value= "";
		document.getElementById("nombreAsociaExpuestoAval").value= "";
		document.getElementById("cargoAsociaExpuestoAval").value= "";

		document.getElementById("comboOrigenRecursosTitular").value= "1";
		document.getElementById("comboEfectivoOtros").value= "EFECTIVO";
		document.getElementById("comboPropiedadClientesTerceros").value= "PROPIEDAD_DEL_CLIENTE";
		document.getElementById("cboParientesPep").value= "35";
		document.getElementById("cboPuestoPep").value= "21";
		document.getElementById("cboPuestoPepExtranjero").value= "9";
		document.getElementById("comboOrigenRecursosAval").value= "1";
		
		document.getElementById("combopolitiExpTitular_SI_NO").value= "NO";
		document.getElementById("combopolitiExpSocio_SI_NO").value= "NO";
		document.getElementById("combopolitiExpAval_SI_NO").value= "NO";
		document.getElementById("combopolitiExpSocio_aval_SI_NO").value= "NO";
		
		document.getElementById("op").value="";
		//mostrarMascara();
		//document.forms[0].submit();
}

function jsMostrarTerceros(){
		if(document.getElementById("comboPropiedadClientesTerceros").value == 'PROPIEDAD_DE_TERCEROS'){
			var url = "<%=request.getContextPath()%>/ProveedorRecursosPldAction.do?";
			url += "op=consultar";
	        url += "&idProsOper=" + document.getElementById("idProsOper").value;
	        window.open(url,"", "directories=no, location=no, menubar=no, scrollbars=yes, statusbar=no, tittlebar=no, width=1200, height=500");
		}
}


function jsVentanaPeps(){
		document.getElementById("idProsOper").value;
		document.getElementById("op").value="GuardarPep";
		document.forms[0].submit();
	
		if(document.getElementById("combopolitiExpTitular_SI_NO").value == 'SI'){
			var url = "<%=request.getContextPath()%>/PepsPldAction.do?";
			url += "op=consultar";
	        url += "&idProsOper=" + document.getElementById("idProsOper").value;
	        window.open(url,"", "directories=no, location=no, menubar=no, scrollbars=yes, statusbar=no, tittlebar=no, width=1100, height=600");
		}
}


function jsTercerosFormulario(){
			var url = "<%=request.getContextPath()%>/ProveedorRecursosPldAction.do?";
			url += "op=consultar";
	        url += "&idProsOper=" + document.getElementById("idProsOper").value;
	        window.open(url,"", "directories=no, location=no, menubar=no, scrollbars=yes, statusbar=no, tittlebar=no, width=1200, height=500");
}

function jsPepesFormulario(){
			var url = "<%=request.getContextPath()%>/PepsPldAction.do?";
			url += "op=consultar";
	        url += "&idProsOper=" + document.getElementById("idProsOper").value;
	        window.open(url,"", "directories=no, location=no, menubar=no, scrollbars=yes, statusbar=no, tittlebar=no, width=1100, height=600");
}


function jsPepesMostrar(){
		var elem = document.getElementById('dvPepFormulario');
		cobranza.getBotonPeps(document.getElementById("idProsOper").value,function(result){
			if(result=="SI"){
			elem.style.display="block";
			}	
	});
}

function jsTercerosMostrar(){
		var elem = document.getElementById('dvTerceroFormulario');
		cobranza.getBotonRecursos(document.getElementById("idProsOper").value,function(result){
			if(result=="PROPIEDAD_DE_TERCEROS"){
			elem.style.display="block";
			}	
	});
}






</script>

</head>
<body onLoad="iniciaMascara();jsPepesMostrar();jsTercerosMostrar();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/PldCargaSolicitudAction">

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
				 	<td align="left" class="SubTit" colspan="15">
				 		PLD Apertura Titular
				 	</td>
			 	</tr>   
	</table>

    <table border="0">

  					<tr>
							<td class="LabelRed" align="left" >
     									<bean:write name="frmPldCargaSolicitud" property="mensajeValidacionCamposPld" />

							</td>
					</tr>
	</table>



    <table border="0">
			    	
				<tr>
					 	<td class="datos" width="15%">
					 		Origen de los recursos
					 	</td>
					 	<td>
					 		 	<html:select property="comboOrigenRecursosTitular" > 
									<html:optionsCollection property="listaOrigenRecursos" label="descripcion" value="clave"  />
								</html:select>
						<br/>		
					 	</td>

				 	<td class="datos" width="15%">
				 		El cliente tiene la intención de manejar principalmente:
				 	</td>
				 	
				 	<td class="datos">
						<html:select property="comboEfectivoOtros" > 
							<html:option value="EFECTIVO">EFECTIVO</html:option>
							<html:option value="OTROS_INSTRUMENTOS">OTROS_INSTRUMENTOS</html:option>
						</html:select>
				 	</td>
					<td class="datos" width="15%">
				 		Especifique:
				 	</td>
				 	
				 	<td>
				 		<nested:textarea name="frmPldCargaSolicitud" property="tipoManejoEfectivo" styleClass="input-upper" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" rows="3" cols="20" />
				 	<br/>
				 	</td>
				  	</tr>
				  	


					<tr>
						<td class="LabelRed" colspan="7">
					 		* En caso de guardar propiedad de TERCEROS se mostrará un boton con FORMULARIO para ingresar datos del tercero:
					 	</td>
					</tr>
				
					<tr>
				
						<td class="datos" width="15%">
					 		Los recursos que se destinarán a la operación del producto o servicio solicitado son:
					 	</td>
					 	
					 	
					 	<td class="datos" >
							<html:select property="comboPropiedadClientesTerceros"> 
								<html:option value="PROPIEDAD_DEL_CLIENTE">PROPIEDAD_DEL_CLIENTE</html:option>
								<html:option value="PROPIEDAD_DE_TERCEROS">PROPIEDAD_DE_TERCEROS</html:option>
							</html:select>
					 	</td>
 						<td align="left" width="10%">
						<div id="dvTerceroFormulario" style="display: none;">
										<html:button property="consultar" value="Formulario" styleClass="boton"  onclick="jsTercerosFormulario();"/>
						</div>
						
						
						</td>
						<td class="datos" width="15%">
					 		(Especifique el porque de este modo de operar):
					 	</td>
					 	
					 	<td>
					 		<nested:textarea name="frmPldCargaSolicitud" property="recursoDestinatario" styleClass="input-upper"  onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" rows="3" cols="20"/>
					 	<br/>
					 	</td>
					</tr>
									  	
				  	
				  	
				  	<tr>
					 	<td class="datos" width="15%">
					 		En su caso, ¿Cuál es la relación existente entre el cliente y el tercero que aportaría los recursos?
					 	</td>
					 	<td>
					 		<nested:textarea name="frmPldCargaSolicitud" property="relacionClienteTercero" styleClass="input-upper"  onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" rows="3" cols="20"/>
					 	<br/>
					 	</td>
					 	<td class="datos" width="15%">
					 		En su caso, ¿Por qué razón el tercero proporcional al cliente los recursos para contratar los productos o servicios? 
					 	</td>
					 	<td width="10%">
					 		<nested:textarea name="frmPldCargaSolicitud" property="razonTercero" styleClass="input-upper" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" rows="3" cols="20"/>
					 	<br/>
					 	</td>
					 	<td class="datos" width="15%">
					 		En su caso, ¿La aportación del tercero es por única ocasión?, en caso afirmativo, indicar el monto. 
					 	</td>
					 	<td>
					 		<nested:textarea name="frmPldCargaSolicitud" property="aportacionUnicaTercero" styleClass="input-upper"  onkeypress="keyPressStr2(1);" rows="3" cols="20"/>
					 	<br/>
					 	</td>
				  	</tr>
					 
					 
				<tr>
				<td>
					<fieldset style="width: 800%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					</fieldset>				
				</td>
				</tr>
					 
					 <tr>
						<td class="LabelRed" colspan="7">
					 		* En caso de guardar SI en persona politicamente expuesto se mostrará un boton para ingresar datos del PEPS por medio de FORMULARIO:
					 	</td>
					 </tr>
					 
					<tr>
					
					
					 	<td class="datos" width="15%">
					 		¿El cliente es, o ha sido durante el último año una persona políticamente expuesta nacional o extranjera?; indique SI o NO, 
					 	</td>
					 	<td class="datos">
							<html:select property="combopolitiExpTitular_SI_NO"> 
								<html:option value="NO">NO</html:option>
								<html:option value="SI">SI</html:option>
							</html:select>
					 	</td>
					 	<td align="left" width="10%">
	     				<div id="dvPepFormulario" style="display: none;">
								<html:button property="consultar" value="Formulario" styleClass="boton"  onclick="jsPepesFormulario();"/>
						</div>
						</td>
					 	<td class="datos" width="15%">
					 		indicar puesto o razon por lo cuál tiene tal carácter:
					 	</td>
					 	<td>
					 		<nested:textarea name="frmPldCargaSolicitud" property="clientePoliExpuesto" styleClass="input-upper"  onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" rows="3" cols="20"/>
					 	</td>
						<td>
							indicar Entidad:
					 		<nested:textarea name="frmPldCargaSolicitud" property="entidad" styleId="entidad" styleClass="input-upper"  onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" rows="3" cols="20"/>
						</td>
				  	</tr>	

				<tr>
				<td>
					<fieldset style="width: 800%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
					</fieldset>				
				</td>
				</tr>


					 <tr>
						<td class="LabelRed" colspan="7">
					 		* En caso de SI tener (RELACION) con PEP, ingrese NOMBRE, PATERNO, MATERNO y PARIENTE.
					 	</td>
					 </tr>


					<tr>
						<td class="datos" width="15%">
					 		¿El cliente tiene (RELACION), es socio, asociado, cónyuge o familiar consanguíneo o por afinidad hasta en segundo grado de un PEP nacional o extranjera?, indique SI o NO,  
					 	</td>
					 	<td class="datos">
							<html:select property="combopolitiExpSocio_SI_NO" > 
								<html:option value="NO">NO</html:option>
								<html:option value="SI">SI</html:option>
							</html:select>
					 	</td>
					</tr>
					
					
					<tr>
					<td class="datos">
					Paterno:
						<nested:text name="frmPldCargaSolicitud" property="paternoRels" size="20" 
							maxlength="80" title="Paterno" onkeypress="keyPressStr3(0)"
							onblur="trimEspacios(this);"  />
					</td > 
					<td class="datos">
					Materno:
						<nested:text name="frmPldCargaSolicitud" property="maternoRels" size="20"  
							maxlength="80" title="Materno" onkeypress="keyPressStr3(0)"
							onblur="trimEspacios(this);" />
					</td>
					<td class="datos">
					Nombre:
						<nested:text name="frmPldCargaSolicitud" property="nombreRels" size="20"  
							maxlength="80" title="Nombre" onkeypress="keyPressStr3(0)"
							onblur="trimEspacios(this);" />
					</td>
					
					<td class="datos">
					Pariente Pep:
						<html:select property="cboParientesPep" > 
									<html:option value="0" key="seleccionar" />
									<html:optionsCollection property="listaParientesPep" label="descripcion" value="clave"  />
						</html:select>
					</td>
					<td class="datos">
					Puesto Pep:
						<html:select property="cboPuestoPep" > 
									<html:option value="0" key="seleccionar" />
									<html:optionsCollection property="listaPuestoPep" label="descripcion" value="clave"  />
								</html:select>
					</td>
					<td class="datos">
					Puesto Extranjero:
						<html:select property="cboPuestoPepExtranjero" > 
									<html:option value="0" key="seleccionar" />			
									<html:optionsCollection property="listaPuestoPepExtranjero" label="descripcion" value="clave"  />
						</html:select>
					</td>
					<td class="datos">
					Relacion Extranjero:
						<nested:text property="relacionExtranjeroRels" size="20"  
							maxlength="80" title="Materno" onkeypress="keyPressStr3(0)"
							onblur="trimEspacios(this);" />
					</td>
					<!--
					<td align="left" width="10%">
     									<html:button property="GuardarRel" value="GuardarRel" styleClass="boton"  onclick="jsGuardaRel();"/>
					</td>
					 -->
					</tr>
				  	
					<tr>
					 	<td align="left" class="SubTit" colspan="10">
					 		PLD Apertura Obligado Solidario
					 	</td>
				 	</tr>   
					 	
					
	 				<tr>
					 	<td class="datos" width="15%">
					 		Origen de los recursos
					 	</td>
					 	<td>
 								<html:select property="comboOrigenRecursosAval" > 
									<html:optionsCollection property="listaOrigenRecursos" label="descripcion" value="clave"  />
								</html:select>
					 	<br/>
					 	</td>
				 	</tr>
		 	
			 	
			 		<tr>
					 	<td class="datos" width="15%">
					 		¿El obligado solidario es, o ha sido durante el ultimo año una persona politicamente expuesta nacional o extranjera?; indique SI o NO, 
					 	</td>
					 	
					 	<td class="datos">
							<html:select property="combopolitiExpAval_SI_NO" > 
								<html:option value="NO">NO</html:option>
								<html:option value="SI">SI</html:option>
							</html:select>
					 	</td>
					 	<td class="datos" width="15%">
					 		 en caso de ser afirmativo, indicar puesto o razon por lo cuál tiene tal carácter:  
					 	</td>
	
					 	<td>
					 		<nested:textarea name="frmPldCargaSolicitud" property="avalPoliExpuesto" styleClass="input-upper" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" rows="3" cols="20"/>
					 	<br/>
					 	</td>				 	
					 	
					 	
				  	</tr>	
				  	
				  	
					<tr>


					 	<td class="datos" width="15%">
					 		¿El aval es socio, asociado, conyuge o familiar consanguineo o por afinidad hasta en segundo grado de una persona politicamente expuesta nacional o extranjera?, indique SI o NO,   
					 	</td>
					 	
					 	<td class="datos">
							<html:select property="combopolitiExpSocio_aval_SI_NO" > 
								<html:option value="NO">NO</html:option>
								<html:option value="SI">SI</html:option>
							</html:select>
					 	</td>					
						<td class="datos" width="15%">
					 		En caso de ser afirmativo, coloque nombre y cargo de la persona 
					 	</td>
					 	
					 	<td>
					 		Nombre: <nested:textarea name="frmPldCargaSolicitud" property="nombreAsociaExpuestoAval" styleClass="input-upper"  onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" rows="3" cols="20"/>
					 	</td>
					 	<td>
					 		Cargo: <nested:textarea name="frmPldCargaSolicitud" property="cargoAsociaExpuestoAval" styleClass="input-upper"  onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" rows="3" cols="20"/>
					 	</td>
					
					
					</tr>

				  	
					<tr>
							<logic:equal name="frmPldCargaSolicitud" property="ocultaGuardar"	value="ACTIVO">	
					
							<td align="left" width="10%">
     									<html:button property="consultar" value="Guardar" styleClass="boton"  onclick="jsGuardar();"/>

							</td>
							 
							<td align="left" width="10%">
     									<html:button property="limpiar" value="Limpiar" styleClass="boton"  onclick="jsLimpiar();"/>
							</td>
							
							</logic:equal>
					</tr>
				  	
				  	
				  	<tr>
							<td class="LabelRed" align="left" >
     									<bean:write name="frmPldCargaSolicitud" property="mensajeValidacionCamposPld" />

							</td>
					</tr>
				  	
			 	
			
   </table>			 
   
   



   <html:hidden property="op" styleId="op" />
   <html:hidden property="idProsOper" styleId="idProsOper" />
   
   <html:hidden property="paternoRels" styleId="paternoRels" />
   <html:hidden property="maternoRels" styleId="maternoRels" />
   <html:hidden property="nombreRels" styleId="nombreRels" />
   <html:hidden property="cboParientesPep" styleId="cboParientesPep" />
   <html:hidden property="cboPuestoPepExtranjero" styleId="cboPuestoPepExtranjero" />
   <html:hidden property="relacionExtranjeroRels" styleId="relacionExtranjeroRels" />

   <html:hidden property="entidad" styleId="entidad" />
   <html:hidden property="tipoManejoEfectivo" styleId="tipoManejoEfectivo" />
   <html:hidden property="recursoDestinatario" styleId="recursoDestinatario" />
   <html:hidden property="relacionClienteTercero" styleId="relacionClienteTercero" />
   <html:hidden property="razonTercero" styleId="razonTercero" />
   <html:hidden property="aportacionUnicaTercero" styleId="aportacionUnicaTercero" />
   <html:hidden property="clientePoliExpuesto" styleId="clientePoliExpuesto" />
   <html:hidden property="avalPoliExpuesto" styleId="avalPoliExpuesto" />
   <html:hidden property="nombreAsociaExpuestoAval" styleId="nombreAsociaExpuestoAval" />
   <html:hidden property="cargoAsociaExpuestoAval" styleId="cargoAsociaExpuestoAval" />
   <html:hidden property="comboEfectivoOtros" styleId="comboEfectivoOtros" />
     
</html:form>
</div>
</body>
</html>
