<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
	
	<title>:: FINANMADRID :: Apertura de Crédito</title>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

	<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">	
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" media="all" />	
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />		
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />

	<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/tools.js"></script>

	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/menus.js'></script>
	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/apertura.js'></script>
	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/domicilios.js'></script>
    <script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
	<script type="text/javascript" src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'></script>
	
	<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
	
	<script type="text/javascript" src="<%=request.getContextPath()%>/media/scripts/catalogos/ventanasApertura.js"></script>
	
	<script language="javascript">

	
	function jsVerificarF5(){
		var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}


	window.onload = function(){
  			jsCargarExtranjero();
	}; 


	
	window.name="apertura";
	
			
			function enableCombos(ban) {				
				Habilitacombo(document.getElementById('domicilio.cveEstado'), ban);
				Habilitacombo(document.getElementById('domicilioAnt.cveEstado'), ban);
				Habilitacombo(document.getElementById('domicilioAnt.cveCiudad'), ban);				
				btnAntDomicilio();		
				jsValidaBuro(false);
			}
			
			function jsGuardar(empleoAnterior) {										
				
				if(document.getElementById('prospectoFisico.cveLugNacimiento').value=='33' && document.getElementById('prospectoFisico.cveNacionalidad').value=='1'  ){
					alert("La combinación Extranjero y México no es posible...");
					return;	
				}
				
				if(document.getElementById('prospectoFisico.cveLugNacimiento').value=='33'){
						if((
							document.getElementById('id_documento_migratorio').value == '' ||	
							document.getElementById('num_ident_fiscal').value == '' ||
							document.getElementById('pais_que_asigna').value == '' ||
							document.getElementById('num_pasaporte').value == '' ||
							document.getElementById('fecha_vencimi_pasap').value == '' ||
							document.getElementById('residencia_en_pais').value == '' ||
							
							document.getElementById('anios_residencia').value == '' ||
							document.getElementById('numero_docum_migratorio').value == '' &&
							siafaForm.id_tipo_residencia[0].checked == true  ))
							{
								alert("Al ser Extranjeros se requiere guardar La información completa");
								return;
							}
							else if((
								
								document.getElementById('id_documento_migratorio').value == '' ||	
								document.getElementById('num_ident_fiscal').value == '' ||	
								document.getElementById('pais_que_asigna').value == '' ||
								document.getElementById('num_pasaporte').value == '' ||
								document.getElementById('fecha_vencimi_pasap').value == '' ||
								document.getElementById('residencia_en_pais').value == '' ||
								
								document.getElementById('anios_residencia').value == '' ||
								document.getElementById('numero_docum_migratorio').value == '' &&
								
								siafaForm.id_tipo_residencia[1].checked == true ))
							{
								alert("Al ser Extranjeros se requiere guardar La información completa");
								return;
						    }
				}
				
				
				var maternoValidador =  document.getElementById('cliente.materno').value;
					if(maternoValidador == ""){
						if(!confirm('¿Estás seguro que el cliente no tiene segundo apellido?')){
							return;
						}
					}
					
					if(document.getElementById('idProsOper').value != null) {
						if(document.getElementById('idProsOper').value != "") {
					
							apertura.validarCambioCodigoPostalEnSolicitudConSeguroDanos(document.getElementById('idProsOper').value,document.getElementById('domicilio.cp').value,
								function(result) {
									if(result==true) {
										alert("COTIZAR NUEVAMENTE; debido al cambio de CP se borro el seguro de vehículo y la solicitud esta PARCIAL.");
									}
								}
							);
						}
					}
					
				  	enableCombos(true);
					jsValidaBuro(true);
				  	//Valida el combo de Prescriptor
				    if (document.getElementById('txtDatos').value == "" ){
				      alert("Debe Seleccionar el Prescriptor");
				      document.getElementById('vendedor.idNivel1').focus();
				      enableCombos(false);
				      return;
				    }
				  	
				    //Valida requeridos de datos generales
					if (!jsValidarRequeridos("cliente.nombre,cliente.fechaNacimientoStr,cliente.rfc,prospectoFisico.cveLugNacimiento,prospectoFisico.sexo,prospectoFisico.cveEdoCivil,domicilio.aniosResidencia,"+
					"domicilio.cveTipoCalle,domicilio.calle,domicilio.numeroExt,domicilio.cp,domicilio.cveColonia,telefonoCasa.lada,telefonoCasa.telefono,prospectoFisico.curp,prospectoFisico.cveVivienda,prospectoFisico.correo", siafaForm)) {
						enableCombos(false);
						return;
				  	}
				    
					//Valida requeridos de Domicilio Anterior
					var anios = document.getElementById('domicilio.aniosResidencia').value * 1;
					var meses = document.getElementById('domicilio.mesesResidencia').value;
					
					
					if(anios <= 1 && document.getElementById('btnDireccionAnterior').style.display == 'block') {				    	
					      if(!jsValidarRequeridosDes('domicilioAnt.cveTipoCalle,domicilioAnt.calle,domicilioAnt.numeroExt,domicilioAnt.cp,domicilioAnt.cveColonia',"Domicilio anterior(calle) ,Domicilio anterior(calle),Domicilio anterior(No. Ext),Domicilio anterior(CP),Domicilio anterior(Colonia)", siafaForm)) {			        
						        enableCombos(false);
						        return;
					      }
				    }
				    
				    //Valida valor requerido de Cargo Publico
					if (document.getElementById('prospectoFisico.cveCargoPublico').value == 'S' && !jsValidarRequeridos("prospectoFisico.cargoPublico",siafaForm)) {
						enableCombos(false);
					 	return;
					}
					    
				    //verifica Otro Telefono
				    if(((document.getElementById('telefonoOtro.cveTipoTelefono').value!="" && document.getElementById('telefonoOtro.lada').value.length>0 && document.getElementById('telefonoOtro.telefono').value.length>0)
				   		|| (document.getElementById('telefonoOtro.cveTipoTelefono').value=="" && document.getElementById('telefonoOtro.lada').value.length==0 && document.getElementById('telefonoOtro.telefono').value.length==0)) == false)
				    {
				      alert("Debe Ingresar Todos los Datos de Teléfono");
				      enableCombos(false);
				      return;
				    }
				    
				    //verifica Fax
				    if(((document.getElementById('telefonoFax.lada').value.length>0&&document.getElementById('telefonoFax.telefono').value.length>0)|| (document.getElementById('telefonoFax.lada').value.length==0&&document.getElementById('telefonoFax.telefono').value.length==0))==false) {
				      alert("Debe Ingresar Todos los Datos del Fax");
				      enableCombos(false);
				      return;
				    }	
				    
				    //Valida RFC
				    apertura.existeEnLaMismaOperacion(document.getElementById('idProsOper').value, document.getElementById('idPersona').value, 'FISICA', document.getElementById('cliente.rfc').value,
			    		function(data) {
			    			if (data) {    				
			    				alert('Imposible continuar con la operacion, el RFC ya ha sido registrado para esta operación');
			    				enableCombos(false);
					    	} else {
						    	document.getElementById('op').value	= 'Guardar';
						    	mostrarMascara();
						    	jsCargarExtranjero();
								siafaForm.submit();
					    	}
			    		}
			    	);
			}
			
			
			function jsPldSolicitud(){
				        var url = "<%=request.getContextPath()%>/PldCargaSolicitudAction.do?";
				        url += "idProsOper=" + document.getElementById('idProsOper').value;
				   	window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
			}
			
			
			
	////////////////////////////
	var windPldApertura;
	
	function jsReFresh(){ 
		
		document.getElementById("idProsOper").value;
		document.getElementById("op").value="";
		mostrarMascara();
		jsCargarExtranjero();
		document.forms[0].submit();
  		
	}
	
	function jsPldApertura(){
	var solicitud = document.getElementById('idProsOper').value;
    		uri = '<%=request.getContextPath()%>/PldCargaSolicitudAction.do?op=' + '' + 
			'&idProsOper=' + solicitud;

    	linkTreePldApertura(uri);
		windPldApertura.show().focus();
	}
	
	function generateWinPLDRetirados(url){
    	return new Ext.Window({
               applyTo     : 'ventana',
                layout      : 'fit',
                width       : 1500,
                height      : 800,
                y			: 10,
                closable	: true,
                closeAction: 'hide',
                plain       : true,
                modal		: true,
                draggable	: true,
                expandOnShow  : true,
                html: '<iFrame src="'+url+'" name="windPldApertura" id="windPldApertura"   style="width: 1500px; height: 800px;" frameborder="10"  menubar="NO" resizable="NO" toolbar="NO" scrollbars="NO" overflow:auto></iFrame>',
                buttons: [{
                   text     : 'Cerrar',
                   handler  : function(){
                   windPldApertura.hide();
                   jsReFresh();
                    }
                }
                ]
    	});
    }
	
	function linkTreePldApertura(uri){
		if(!windPldApertura){
			windPldApertura=generateWinPLDRetirados(uri);
		}
		else if(windPldApertura){
			var iframe = Ext.get('windPldApertura');				  		 	
	            iframe.dom.src =uri;
		}
	}
	
	
	
	function jsCargarExtranjero(){
	  		var elem = document.getElementById('dvExtranjero');
			if(document.getElementById('prospectoFisico.cveLugNacimiento').value=='33'){
  					elem.style.display="block";
  	  		}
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
<body leftmargin="0" class="GridItem" onLoad="iniciaMascara();enableCombos(false);jsCargarExtranjero();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv />
	<div id="divBody">
		<html:form method="POST" action="/DatosGenerales">
		<div style="visibility:hidden;" id="ventana"></div>
			<table align="center" width="95%">
				<tr class="pestana" align="center">
					<td>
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
					<td width="100%">
						<tiles:insert attribute="errorMesaje" />
					</td>
				</tr>
				<tr>
					<td>
						<tiles:insert attribute="menuApertura" />
					</td>
				</tr>
				<tr><td>&nbsp;</td></tr>
				<tr>
					<td width="100%">
						<tiles:insert attribute="prescriptor" ignore="true" />
					</td>
				</tr>
				<tr>
					<td width="100%">
						<tiles:insert attribute="cliente" ignore="true" />
					</td>
				</tr>
				<tr>
					<td width="100%">
						<tiles:insert attribute="domicilioAnt" ignore="true" />
					</td>
				</tr>
				<tr>
					<td width="100%">
						<tiles:insert attribute="telefonos" ignore="true" />
					</td>
				</tr>
				
				
				
				
					<tr>
						<td class="SubTit" colspan="10">
							PLD (es necesario ingresar información de Pld Apertura para Imprimir Contrato); GUARDAR DATOS, antes de consultar pld apertura
							<span class="Estilo3"> *</span>
						</td>
					</tr>
			      
			      
			      	<tr align="left">
			        <td>
			          <table width="95%" height="54">
			            <tr>
			                <td class="LabelRed">
								<nested:write name="siafaForm" property="validarInformacionPldApertura" />
							</td>
							<td width="19%">
								<a href="#" type="button" class="boton" id="btnModificar" onclick="jsPldApertura()">PLD APERTURA</a>
							</td>
			            </tr>               
			          </table>
			        </td>
			      </tr>
				
				
				
				<tr>
			        <td>
			          <table width="95%" height="54">
			            <tr>
			                <td width="80%">&nbsp;</td>
			              <td width="20%" align="center"><!-- Botón Guardar  -->
			                <botonTag:imageLink img="save.png" action="GUARDAR DATOS" id="GUARDAR DATOS" call="JavaScript:jsGuardar(false);" page="pgDatos_Generales" key="btnGuardar_DatosGenerales"  />
			              </td>
			            </tr>               
			          </table>
			        </td>
			      </tr>
			      
			</table>
			<html:hidden name="siafaForm" property="idProsOper" styleId="idProsOper"/>
			<html:hidden name="siafaForm" property="idPersona" styleId="idPersona"/>
			<html:hidden name="siafaForm" property="validaBuro" styleId="validaBuro"/>
			<html:hidden name="siafaForm" property="op" styleId="op"/>
		</html:form>
	</div>
</body>
</html:html>