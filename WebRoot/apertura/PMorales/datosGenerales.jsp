<%@ taglib uri="/WEB-INF/struts-html.tld" 	prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" 	prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" 	prefix="logic"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<html>
    <head>
        <title>:: FINANMADRID :: Apertura</title>
        <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
        <link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
		<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
		<script language="javascript" src="<%=request.getContextPath()%>/scripts/fm-1.0.0.js"></script>
		
        <script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
        <script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
        <script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>      
	<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css"
		rel="stylesheet" type="text/css">
		
		
	<script language="javascript"
		src="<%=request.getContextPath()%>/scripts/util.js"></script>		
	<script type="text/javascript">
	
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
        function jsCarga(){
	        Habilitacombo(frmDatosGrales.cboEstado,false);
	        Habilitacombo(frmDatosGrales.cboCiudad,false);
	        Habilitacombo(frmDatosGrales.cboTipoTel1,false);
	        Habilitacombo(frmDatosGrales.cboTipoTel2,false);
	        Habilitacombo(frmDatosGrales.cboTipoTel3,false);
	        
	        posicionaCombo(frmDatosGrales.cboTipoTel1,2);
	        posicionaCombo(frmDatosGrales.cboTipoTel2,2);
	        posicionaCombo(frmDatosGrales.cboTipoTel3,5);
	        
		}
		
		function jsValidaLongitudTel(aux) {
			var digitos = 0;
			var lada;
			var telefono;
			if(aux == 1 ){
				lada =  frmDatosGrales.txtLada1.value;
				telefono =  frmDatosGrales.txtTelefono1.value;
			}
			if(aux == 2 ){
				lada =  frmDatosGrales.txtLada2.value;
				telefono =  frmDatosGrales.txtTelefono2.value;
			}
			if(aux == 3 ){
				lada =  frmDatosGrales.txtLada3.value;
				telefono =  frmDatosGrales.txtTelefono3.value;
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
						frmDatosGrales.txtLada1.value = "";
						frmDatosGrales.txtTelefono1.value = "";
						frmDatosGrales.txtExtension1.value = "";
						frmDatosGrales.txtLada1.focus();
					}
					if(aux == 2 ){
						frmDatosGrales.txtLada2.value = "";
						frmDatosGrales.txtTelefono2.value = "";
						frmDatosGrales.txtExtension2.value = "";
						frmDatosGrales.txtLada2.focus();
					}
					if(aux == 3 ){
						frmDatosGrales.txtLada3.value = "";
						frmDatosGrales.txtTelefono3.value = "";
						frmDatosGrales.txtExtension3.value = "";
						frmDatosGrales.txtLada3.focus();
					}
				}
			}
		}
		
		function jsFechaEscrituraPoderes() {
			MuestraCalendario(frmDatosGrales.txtFechaEscrituraPod,'<%=request.getContextPath()%>/general/','false');
			if (validarFechaActual(frmDatosGrales.txtFechaEscrituraPod)){
				if (!FechaMenor(frmDatosGrales.txtFechaEscrituraPub,frmDatosGrales.txtFechaEscrituraPod)) {
					frmDatosGrales.txtFechaEscrituraPod = "";
					frmDatosGrales.txtFechaEscrituraPod.focus();
					
				}
			}
		}
		
		function jsFechaEscrituraPublica() {
			MuestraCalendario(frmDatosGrales.txtFechaEscrituraPub,'<%=request.getContextPath()%>/general/','false'); 
			if (!validarFechaActual(frmDatosGrales.txtFechaEscrituraPub)){
				frmDatosGrales.txtFechaEscrituraPub.focus();
				frmDatosGrales.txtFechaEscrituraPub.value="";
			}
		}
				
		function jsSubmit(op)
		{ 
		    frmDatosGrales.op.value = op ;    
		    Habilitacombo(frmDatosGrales.cboEstado,true);
		    Habilitacombo(frmDatosGrales.cboCiudad,true); 
		    Habilitacombo(frmDatosGrales.cboTipoTel1,true);
		    Habilitacombo(frmDatosGrales.cboTipoTel2,true);
		    Habilitacombo(frmDatosGrales.cboTipoTel3,true); 
		    mostrarMascara();
		    frmDatosGrales.submit();
		}
		
		function jsValidaFechaEscrituraPub(){		    
			var FechaEscrituraPub = document.getElementById("txtFechaEscrituraPub");
			var cFechaEscrituraPub  = document.getElementById("calFechaEscrituraPub");
			if(FechaEscrituraPub.value == "")
			{
				alert('Campo requerido');
				cFechaEscrituraPub.focus();
				return false;
			}	
			else
				return true;
		}
	
		function jsGuardar(){			
			//Prescriptor
			
			if (frmDatosGrales.txtDatos.value ==""){
			  alert("Debe Seleccionar el Prescriptor");			  
  			  if(document.getElementById("cboNivel1").selectedIndex == 0){
			  	frmDatosGrales.cboNivel1.focus();
			    return;
			  }
			  else if(document.getElementById("cboNivel2").selectedIndex == 0){
			  	frmDatosGrales.cboNivel2.focus();
			    return;
			  }
			  else if(document.getElementById("cboNivel3").selectedIndex == 0){
			  	frmDatosGrales.cboNivel3.focus();
			    return;
			  }
			}
		  	if (!jsValidarRequeridos("txtRazonSocial", frmDatosGrales)
				|| !jsValidaFechaEscrituraPub()
				|| !jsValidarRequeridos("txtCliRfc,txtNombreRepresentante," +
					"txtRFCRepresentante,txtEscrituraPub,txtFolioMercantilPub,txtNombreNotarioPub,txtNumNotarioPub,txtEscrituraPod," +
					"txtFechaEscrituraPod,txtFolioMercantilPod,txtNombreNotarioPod,txtNumNotarioPod,cboCalle,txtCalle,txtNoExt,txtCP," +
					"cboColonia,cboTipoTel1,txtLada1,txtTelefono1,comboRegimenFiscal,nombreCorto,txtEmail", frmDatosGrales)){
				return;
			}
		   
		    if (!isRfcMoral(frmDatosGrales.txtCliRfc.value,frmDatosGrales.txtFechaEscrituraPub.value))	{ 
		      alert("Escriba un RFC Persona Moral válido"); return;
		    }
		    if (!isRfcFisico(frmDatosGrales.txtRFCRepresentante.value))	{ 
		      alert("Escriba un RFC Persona Física válido del Representante Legal"); return; 
		    }
		    
	    	var idProsOper = frmDatosGrales.idProsOper.value;
			var idPersona = frmDatosGrales.idPersona.value;
			var rfc = frmDatosGrales.txtCliRfc.value;				
			
			 apertura.existeEnLaMismaOperacion(idProsOper, idPersona, 'MORAL', rfc,
	    		function(data){
	    			if (data){    				
	    				alert('Imposible continuar con la operacion, el RFC ya ha sido registrado para esta operación');
			    	} else {
			    		apertura.existeEnOtraOperacion(idProsOper, 'MORAL', rfc,
				    		function(data){
				    			if (data){
									if (!confirm('El RFC está asociado a otra(s) operacion(es), ¿Desea continuar?')){
						   				frmDatosGralesAval.txtPaterno.focus();
						   				return;
						   			} 
						    	}
								jsSubmit('Guardar');
				    		}
				    	);
			    	} 
	    		}
	    	);
		}
		
		window.name="datosGenerales";
		
		function blinklink(objToBlink)
		{
		if (document.getElementById(objToBlink).style.visibility=="hidden")
			{
			document.getElementById(objToBlink).style.visibility="visible";
			}
		else
			{
			document.getElementById(objToBlink).style.visibility="hidden";
			}
		timer=setTimeout("blinklink('" + objToBlink + "')",750);
		}
		
		function stoptimer()
		{
		clearTimeout(timer);
		}
	</script> 
	<STYLE type="text/css">
		A:link {COLOR: red; TEXT-DECORATION: none}
		A:visited {COLOR: red; TEXT-DECORATION: none}
		A:active {TEXT-DECORATION: none}
		A:hover {COLOR: blue; TEXT-DECORATION: underline}
		.Estilo3 {color: #FF0000}
	</STYLE>              
</head>
<body onload="jsCarga();iniciaMascara();" class="GridItem" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form action="/DatosGeneralesM" method="POST" styleId="frmDatosGrales">
  <table align="center" width="100%">
    <tr class="pestana" align="center">
      <td width="100%">
        <table width="100%">
          <tr>
            <td colspan="4" align="center" class="TitPrinc">Apertura de Cr&eacute;ditos</td>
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
        <table width="95%" border="0" align="center" cellpadding="0" cellspacing="0">
          <tr>
            <td>
              <table width="95%" align="center">
                <tr>
                  <td colspan="6">
                    <table width="100%"  cellspacing="0" cellpadding="0" border="0">
                    <tr>
				     <td colspan="6">
                      <table>
                        <tr>
                        	<td colspan="10" class="SubTit">Datos&nbsp;del&nbsp;Prescriptor</td>                                                
                		</tr>
                		<tr>
                    	 	<td height="4" colspan="10"></td>
                  	    </tr>
                        <tr>
                          <td class="datos">Oficinas</td>
                          <td>
                            <html:select property="cboNivel1" styleId="cboNivel1" title="Oficinas" onchange="jsNiveles(this, 'cboNivel2','txtDatos');" style="Width:165px;">
                              <html:optionsCollection property="lstNivel1" label="nombre" value="valor"/>
                            </html:select>
                          </td>
                          <td class="datos">Asesor</td>
                          <td>
                            <html:select property="cboNivel2" styleId="cboNivel2" title="Asesor" onchange="jsNiveles(this, 'cboNivel3','txtDatos');" style="Width:165px;">
                              <html:optionsCollection property="lstNivel2" label="nombre" value="valor"/>
                            </html:select>
                          </td>
                          <td class="datos">Prescriptor</td>
                          <td>
                            <html:select property="cboNivel3" styleId="cboNivel3" title="Prescriptor" onchange="jsNiveles(this, 'cboNivel4','txtDatos');" style="Width:165px;">
                              <html:optionsCollection property="lstNivel3" label="nombre" value="valor"/>
                            </html:select>
                          </td>
                          <td class="datos">Agente</td>
                          <td>
                            <html:select property="cboNivel4" styleId="cboNivel4" title="Agente" onchange="jsNiveles(this, '','txtDatos');" style="Width:165px;">
                              <html:optionsCollection property="lstNivel4" label="nombre" value="valor"/>
                            </html:select>
                          </td>
                          <td class="datos">Tramitador</td>
                          <td>
                            <html:select property="cboNivel5" styleId="" title="Tramitador" onchange="" style="Width:165px;">
                              <html:optionsCollection property="lstNivel5" label="nombre" value="valor"/>
                            </html:select>
                          </td>
                        </tr>
                        <tr>
                         <td class="datos">Datos</td>
                          <td colspan="4">
                            <html:text property="txtDatos" title="Prescriptor" readonly="true" size="60"/>
                          </td>           
                          <td colspan="5"></td>               
                        </tr>
                        <tr>                         
                          <td colspan="10" height="4"></td>           
                        </tr>                         
                      </table>
                    </td>
                	</tr>
                    <tr>
                        <td colspan="6" class="SubTit">Datos&nbsp;del&nbsp;Cliente</td>                                                
                	</tr>  
                	              	
                    <tr>
                        <td class="datos">Raz&oacute;n&nbsp;Social</td>
                        <td>
                          <html:text property="txtRazonSocial" maxlength="100" size="50" title="Raz&oacute;n&nbsp;Social"
                           onkeypress="keyPressStr6()"/>
                          <span class="Estilo3">*</span>
                        </td>
                        <td class="datos">Fecha&nbsp;de&nbsp;Acta&nbsp;Constitutiva</td>
                        <td>
                          <html:text property="txtFechaEscrituraPub" styleId="txtFechaEscrituraPub" maxlength="10" size="15" title="Fecha&nbsp;de&nbsp;Acta&nbsp;Constitutiva" readonly="true"/>
                            <a onfocus="javascript:blinklink('reqFechaEscrituraPub');"
                    			onblur="javascript:stoptimer();" name="calFechaEscrituraPub" 
                    			href="javascript:jsFechaEscrituraPublica();">
                              <img alt="Indicar la fecha" align="middle" border="0" src="<%=request.getContextPath()%>/images/calendar.gif">
                            </a>
                          <span id="reqFechaEscrituraPub" class="Estilo3">*</span>                   
                        </td>
                        <td class="datos">R.F.C.<br><span class="Campo">XXXAAMMDDXXX</span></td>
                        <td>
                          <html:text property="txtCliRfc" styleId="" maxlength="12" size="17" title="R.F.C." onkeypress="keyPressStr6();" onblur=""/>
                          <span class="Estilo3">*</span>
                        </td>
                      </tr>    
                      <tr>
                      
                  		<td class="datos"><strong>Nombre Corto</strong></td>
                        <td>
                         <strong><html:text property="nombreCorto" styleId="nombreCorto" maxlength="60" size="50" title="Nombre corto Razon social" onkeypress="keyPressStr2(0)" onblur=""></html:text> 
                         <span class="Estilo3">*</span></strong>
                        </td>  
                   		<td class="datos" >Email</td>
                   		<td>
                   		  <html:text property="txtEmail" styleId="" maxlength="100" size="40" title="Email" onkeypress="" onblur="isEmailAddress(txtEmail)"/>
                   		  <span class="Estilo3">*</span>
                   		</td>
                   		<td class="datos">P&aacute;gina Web</td>
                   		<td valign="top" colspan="3">
                   		  <div align="left"> 
       	                    http://
       	                    <html:text property="txtWeb" styleId="txtWeb" size="38" maxlength="100" title="Página Web" 
       	                    onblur="jsInitWeb(txtWeb);" />
       	                  </div>
                         </td>    
                       </tr>
                       
                      <tr>
                   		            <td width="75" class="datos">Regimen Fiscal: <br></td>
									<td>
										<html:select property="comboRegimenFiscal" styleId="comboRegimenFiscal">
										<html:optionsCollection property="listaRegimenFiscal" label="nombre" value="valor" />
										</html:select>
									<span class="Estilo3">*</span>	
									</td>
		     					
				         
                       </tr>
                       
                      <tr>
                        <td colspan="6" height="8"></td>                                              
                      </tr>                                        
                      <tr>
                        <td colspan="6" class="SubTit">&nbsp;Datos&nbsp;del&nbsp;Representante&nbsp;Legal</td>                                              
                      </tr>                      
                      <tr >
                        <td class="datos"><strong>Nombre</strong></td>
                        <td>
                          <strong><html:text property="txtNombreRepresentante" maxlength="60" size="50" title="Nombre del Representante Legal" onkeypress="keyPressStr2(0)" onblur=""></html:text> 
                          <span class="Estilo3">*</span></strong>
                        </td>  
                        <td class="datos"><strong>R.F.C.<br><span class="Campo">XXXXAAMMDDXXX</span></strong></td>
                        <td>
                          <strong><html:text property="txtRFCRepresentante"  maxlength="13" size="15" title="R.F.C." onkeypress="keyPressStr2(1);" onblur=""></html:text> 
                          <span class="Estilo3">*</span></strong>
                        </td>  
                        <td colspan="2"></td>                                      
                      </tr> 
                                         
                      <tr>
                        <td colspan="6" class="SubTit">&nbsp;Escritura&nbsp;P&uacute;blica&nbsp;(Acta Constitutiva))</td>                                              
                      </tr>
                      <tr>
                    	<td height="8" colspan="6"></td>
                  	  </tr>
                      <tr>
                        <td colspan="6">
                          <table width="80%" border="0" cellspacing="0" cellpadding="0">
                            <tr>
                              <td class="datos">N&ordm;&nbsp;Escritura&nbsp;P&uacute;blica</td>
                              <td>
                                <html:text property="txtEscrituraPub" styleId="txtEscrituraPub" maxlength="20" size="15" title="N&ordm;&nbsp;Escritura&nbsp;P&uacute;blica" onkeypress="return KeyPressNum(0,0,this)" onblur=""/>
                                <span class="Estilo3">*</span>
                              </td>
                              <td class="datos">Folio&nbsp;Mercantil</td>
                              <td>
                                <html:text property="txtFolioMercantilPub" styleId="txtFolioMercantilPub" maxlength="15" size="17" title="Folio&nbsp;Mercantil" onkeypress="keyPressStr5()" onblur=""/>
                                <span class="Estilo3">*</span>
                              </td>
                            </tr>
                            <tr>
                            <td class="datos">Nombre&nbsp;de&nbsp;Notario</td>
                              <td><html:text property="txtNombreNotarioPub" styleId="" maxlength="100" size="64" title="Nombre&nbsp;de&nbsp;Notario" onkeypress="keyPressStr2(0)" onblur=""/><span class="Estilo3">*</span></td>
                              <td class="datos">N&ordm;&nbsp;de&nbsp;Notario</td>
                              <td><html:text property="txtNumNotarioPub" styleId="" maxlength="10" size="12" title="N&ordm;&nbsp;de&nbsp;Notario" onkeypress="return KeyPressNum(0,0,this)" onblur=""/><span class="Estilo3">*</span></td>
                            </tr>
                          </table>
                        </td>                                              
                      </tr>
                      <tr>
                    	<td height="8" colspan="6"></td>
                  	  </tr>
                      <tr>
                        <td colspan="6" class="SubTit">&nbsp;Escritura&nbsp;P&uacute;blica&nbsp;de&nbsp;Poderes</td>                                              
                      </tr>
                      <tr>
                    	<td height="8" colspan="6"></td>
                  	  </tr>
                      <tr>
                        <td colspan="6">
                          <table width="100%" border="0" cellspacing="0" cellpadding="0">
                            <tr>
                              <td class="datos">N&ordm;&nbsp;Escritura&nbsp;P&uacute;blica</td>
                              <td><html:text property="txtEscrituraPod" styleId="" maxlength="20" size="21" title="N&ordm;&nbsp;Escritura&nbsp;P&uacute;blica" onkeypress="return KeyPressNum(0,0,this)" onblur=""/><span class="Estilo3">*</span></td>
                              <td class="datos">Fecha</td>
                              <td>
                                <html:text property="txtFechaEscrituraPod" styleId="" maxlength="10" size="15" title="Fecha" onkeypress="" onblur="" readonly="true"/>
                                <a href="javascript:jsFechaEscrituraPoderes();">
                                	<img alt="Indicar la fecha" align="middle" border="0" src="<%=request.getContextPath()%>/images/calendar.gif">
                                </a>
                                <span class="Estilo3">*</span>
                              </td>
                              <td class="datos">Folio&nbsp;Mercantil</td>
                              <td><html:text property="txtFolioMercantilPod" styleId="" maxlength="15" size="17" title="Folio&nbsp;Mercantil" onkeypress="keyPressStr5()" onblur="" /><span class="Estilo3">*</span></td>
                            </tr>
                            <tr>
                              <td class="datos">Nombre&nbsp;de&nbsp;Notario</td>
                              <td><html:text property="txtNombreNotarioPod" styleId="txtNombreNotarioPod" maxlength="100" size="64" title="Nombre&nbsp;de&nbsp;Notario" onkeypress="keyPressStr2(0)" onblur=""/><span class="Estilo3">*</span></td>
                              <td class="datos">N&ordm;&nbsp;de&nbsp;Notario</td>
                              <td><html:text property="txtNumNotarioPod" styleId="txtNumNotarioPod" maxlength="15" size="17" title="N&ordm;&nbsp;de&nbsp;Notario" onkeypress="return KeyPressNum(0,0,this)" onblur=""/><span class="Estilo3">*</span></td>
                            </tr>
                          </table>
                        </td>                                              
                      </tr>
                      <tr>
                    	<td height="8" colspan="6"></td>
                  	  </tr>
                      <tr>
                        <td colspan="6" class="SubTit">Direcci&oacute;n</td>                                              
                      </tr>
                      <tr>
                    	<td height="8" colspan="6"></td>
                  	  </tr>
                      <tr>
                        <td colspan="4">
                          <table width="100%" border="0" cellspacing="0" cellpadding="0">
                            <tr>
                              <td class="datos">Domicilio</td>
                              <td>
                                <html:select property="cboCalle" styleId="cboCalle" title="Opción de Calle">
                      		      <html:optionsCollection property="listaCalles" label="nombre" value="valor"/>
                    	        </html:select>
                                <span class="Estilo3">*</span>
                                <br/>
                                <html:text property="txtCalle" styleId="" maxlength="60" size="50" title="Calle" onkeypress="keyPressStr2(1)" onblur=""/>
                                <span class="Estilo3">*</span>                                    	                          
                              </td>
                              <td class="datos">N&ordm; Ext.</td>
                              <td>
                                <html:text property="txtNoExt" styleId="" maxlength="10" size="5" title="N&ordm; Ext." onkeypress="keyPressStr2(1)" onblur=""/>
                                <span class="Estilo3">*</span>
                              </td>
                              <td class="datos">N&ordm; Int.</td>
                              <td>
                                <html:text property="txtNoInt" styleId="" maxlength="10" size="5" title="N&ordm; Int." onkeypress="keyPressStr2(1)" onblur=""/>
                              </td>
                            </tr>
                            
                                                        <tr>
                              <td class="datos">CP</td>
                          	  <td>
                          	    <html:text property="txtCP" size="6" maxlength="5" onkeypress="return KeyPressNum(0,0,this)"
                            		onblur="if (jsVerficaCeros(this)){ jsValidarCodigoPostal(this,frmDatosGrales.cboEstado, frmDatosGrales.cboCiudad, frmDatosGrales.cboColonia); }" 
                            		title="Codigo Postal"/>
                            		<span class="Estilo3">*</span>
                        	  </td>
                        	  <td class="datos">Estado</td>
                              <td colspan="3">
                    	        <html:select property="cboEstado" styleId="dspEdos" onchange="" style="Width:165px;">
                     	          <html:optionsCollection property="listEdo" label="nombre" value="valor"/>
                    	        </html:select>
                  		      </td>
                            </tr>
                	        <tr>
                        	  <td class="datos">Ciudad</td>
                  		      <td>
                   		        <html:select property="cboCiudad" styleId="dspCds" onchange="" style="Width:100px;">
                    	          <html:optionsCollection property="listCd" label="nombre" value="valor"/>
                   		        </html:select>
                  		      </td>
                        	  <td class="datos">Colonia</td>
                  		      <td colspan="3">
                    	        <html:select property="cboColonia" styleId="dspCols" onchange="" style="Width:100px;">                     
                          	      <html:optionsCollection property="listCol" label="nombre" value="valor"/>
                    	        </html:select>
                    	        <span class="Estilo3">*</span>
                              </td>
                              
                              	<td class="datos">
									Tipo Domicilio
								</td>
								<td>
									<html:select property="comboTipoDomicilio" styleId="comboTipoDomicilio" style="Width:100px;">
										<html:optionsCollection property="listTipoDomicilio" label="nombre" value="valor"/>
									</html:select>
									<span class="Estilo3">*</span>
								</td>
                              
                              
                            </tr>       
                          </table>
                        </td>                                              
                      </tr>
                      <tr>
                    	<td height="8" colspan="6"></td>
                  	  </tr>
                      <tr>
                        <td colspan="6">
                          <table width="100%" >
                            <tr>
                              <td class="SubTit" colspan="4">Telefonos <span class="Estilo3">*</span> (Incluir 1 como m&iacute;nimo)</td>
                            </tr>
                            <tr>
                    			<td height="8" colspan="6"></td>
                  	  		</tr>
                            <tr>                            
                              <td colspan="6">
                                <table width="50%" align="left">
                                  <tr>                                    
                                    <td class="trHeader" width="10%"><div align="center">Tipo:</div></td>
                                    <td align="center" class="trHeader" width="8%">Lada:</td>
                                    <td class="etiqueta" width="2%">&nbsp;</td>
                                    <td align="center" class="trHeader" width="15%">N&uacute;mero:</td>
                                    <td align="center" width="6%">&nbsp;</td>
                                    <td class="trHeader" width="8%"><div align="center">Ext:</div></td>
                                  </tr>
                                  <tr>                                    
                                    <td align="left">
                                      <html:select property="cboTipoTel1" title="Opción de Telefono" style="Width:100px;" >                            	        
                            		    <html:optionsCollection property="listaTelefonos" label="nombre" value="valor"/>
                    	        	  </html:select>
                              		</td>
                                	<td align="left">
                                      <html:text property="txtLada1" title="Lada" size="5" maxlength="3"
                                        onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this);"/>
                                      <span class="Estilo3">*</span>
                                    </td>
                                    <td align="center">-</td>
                                    <td align="left">
                                      <html:text property="txtTelefono1" title="Telefono" size="20" maxlength="8"
                                        onkeypress="KeyPressNum(0,0,this);" onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel(1);}"/>
                                      <span class="Estilo3">*</span>
                                    </td>
                                    <td align="center">-</td>
                                    <td class="etiqueta" align="center">
                                      <html:text property="txtExtension1" size="10" title="Ext" maxlength="5" 
                                        onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this);"/>
                                    </td>
                                  </tr>
                                  <tr>                                    
                                    <td align="left">
                                      <html:select property="cboTipoTel2" title="Opción de Telefono" style="Width:100px;" >                            	        
                            		    <html:optionsCollection property="listaTelefonos" label="nombre" value="valor"/>
                    	        	  </html:select>
                              		</td>
                                	<td align="left">
                                      <html:text property="txtLada2" title="Lada" size="5" maxlength="3"
                                        onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this);"/>
                                    </td>
                                    <td align="center">-</td>
                                    <td align="left">
                                      <html:text property="txtTelefono2" title="Telefono" size="20" maxlength="8"
                                        onkeypress="KeyPressNum(0,0,this);" onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel(1);}"/>
                                    </td>
                                    <td align="center">-</td>
                                    <td class="etiqueta" align="center">
                                      <html:text property="txtExtension2" size="10" title="Ext" maxlength="5" 
                                        onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this);"/>
                                    </td>
                                  </tr>
                                  <tr>                                    
                                    <td align="left">
                                      <html:select property="cboTipoTel3" title="Opción de Telefono" style="Width:100px;" >                            	        
                            		    <html:optionsCollection property="listaTelefonos" label="nombre" value="valor"/>
                    	        	  </html:select>
                              		</td>
                                	<td align="left"><html:text property="txtLada3" title="Lada" size="5" maxlength="3"
                                        onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this);"/>
                                    </td>
                                    <td align="center">-</td>
                                    <td align="left"><html:text property="txtTelefono3" title="Telefono" size="20" maxlength="8"
                                        onkeypress="KeyPressNum(0,0,this);" onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel(1);}"/>
                                    </td>
                                    <td align="center">-</td>
                                    <td class="etiqueta" align="center"><br>
                                      
                                    </td>
                                  </tr>     
                                  <tr>
                    				<td colspan="7"/>
                  	  			  </tr>                
                                </table>
                        	  </td>
                      		</tr>
                      		<tr>
                              <td colspan="6" align="right">
                                <table width="95%" height="54">
                                  <tr>
                                    <td width="95%">&nbsp;</td>
                                    <td width="5%" align="center">
                                      <div align="center">
	                                      <strong><a href="javaScript: jsGuardar();"> 
	                                        <img width="24" height="24" border="0" src="<%=request.getContextPath()%>/images/save.png"> 
	                                        GUARDAR DATOS 
	                                      </a></strong>
                                      </div>
                                    </td>
                                  </tr>               
                                </table>
                              </td>
                            </tr>               
                    	  </table>                                   
                    	  <html:hidden property="idProsOper"/>
                    	  <html:hidden property="idPersona"/>
                    	  <html:hidden property="op"/>
  		      			  <html:hidden property="hdDatosNvl"/>
                      </td>
                    </tr>                            
                  </table>
                </td>
              </tr>
            </table>
          </td>
        </tr>
      </table>       
     </td>
    </tr>
  </table>  
</html:form>    
</div>
</body>
</html>