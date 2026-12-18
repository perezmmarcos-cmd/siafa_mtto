	<%@page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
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
<title>:: FINANMADRID :: Activaciones </title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/impresion.js'></script>

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/poliza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/impresion.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>


<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script language="javascript" src="<%=request.getContextPath()%>/scripts/valida.js"></script>

<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

</head>
<logic:iterate id="doc" name="frmMenuActiva" property="pdf" type="finanmadrid.beans.activacion.DocumentPdfBean" indexId="inx">
  <script>
	  window.open("<%=request.getContextPath()%>/<bean:write name='doc' property='name' />idOper=<bean:write name='doc' property='idOper' />",
		"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
  </script>  
</logic:iterate>
<script>

	function jsVerificarF5(){
		var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}
	

	function jsValidaFechas(){
		cobranza.getFechaVencimientoPoliza(document.getElementById("fecFirma").value,document.getElementById("fechaVigenciaPoliza").value,function(result){
			if(result != '') {
				   document.getElementById("fechaVigenciaPoliza").value = "";
	               alert(result);
	        }
		});
	} 

	function obtenerFechaVigencia(){
		cobranza.getVigenciaPoliza(document.getElementById("fecFirma").value,document.getElementById("idProsOper").value,function(result){
		document.getElementById("fechaVigenciaPoliza").value = result;
		});
	}
	
	
	

	function jsAlfaNum()
	{
		if ((event.keyCode > 32 && event.keyCode < 48) || (event.keyCode > 57 && event.keyCode < 65) || 
			(event.keyCode > 90 && event.keyCode < 97))  
		{
			event.keyCode = 0;
			return;
		}
		if(event.keyCode > 96)
		{
			event.keyCode = event.keyCode - 32;
		}
	}
	
	function jsActiva(numSol)
	{
		frmMenuActiva.idProsOper.value = numSol;
		jsAction('selMenu'); 
    }
	
	function descarga(ruta,archivo) {
		//var url= ruta + archivo;
		  
		if (archivo != "-") {     
	        //window.open(url,'Download');
	        
		  document.getElementById('opera').value = 'descargaPago';
		  document.getElementById('pathPdfPago').value = ruta;
		  document.getElementById('nombrePdfPago').value = archivo;
			
		  frmMenuActiva.submit();
			  
	        
		} else {
			alert("No existe docuento de pago");  
		}
    }

    function jsPrint(opt)
    {
    	if(frmMenuActiva.idProsOper.value == "")
    		return;
    	jsAction(opt);
    }
    
    function jsOpera(opt)
    {
		frmMenuActiva.opera.value = opt;
		if (frmMenuActiva.txtNombre.value == "")
		{
		    alert("Faltan Datos de Cliente");
		    return; 
		} else {			
    	    jsAction('');
		}
	}


    function jsAction(opt)
	{
		if(opt == "activaOpera")
		{
			
		    
			  if(document.getElementById("polizaSeguro").value == "" || document.getElementById("polizaSeguro").value == "0" 
					|| document.getElementById("polizaSeguro").value == null || document.getElementById("polizaSeguro").value == undefined)
			   {
				alert("Se requiere numero de Póliza de Seguro");
				return;
			   }			

			if(frmMenuActiva.fecFirma.value == "")
			{
				alert("<%=Mensajes.messages.getMessage("msg.fechaErr")%>");
				return;
			}			
			if(!confirm("confirma activacion: " + <bean:write name='frmMenuActiva' property='txtContrato'/> + " en fecha: " + 
				frmMenuActiva.fecFirma.value))
			{
				return;
			}
				
		}	
		if(opt == "act" && frmMenuActiva.fecFirma.value == "")
		{
			alert("<%=Mensajes.messages.getMessage("msg.fechaErr")%>");
			return;
		}
		if(opt == "svSer")
		{
//			if(frmMenuActiva.nciRepuve.value.length ==0 ){
//				alert("<%=Mensajes.messages.getMessage("msg.noNCI")%>");
//				return;
//			}
//			if(frmMenuActiva.nciRepuve.value.length < 8  ){
//				alert("<%=Mensajes.messages.getMessage("msg.noNCIComp")%>");
//				return;
//			}

			if(frmMenuActiva.txtSerie.value.length != 17)
			{
				alert("<%=Mensajes.messages.getMessage("msg.noSerie")%>");
				return;
			}
			if(!confirm("salvar serie: " + frmMenuActiva.txtSerie.value))
				return;
		}
		
 		frmMenuActiva.op.value = opt;
		mostrarMascara();
    	frmMenuActiva.submit();
	}
    
        
    function jsPolizaVida(){
    	poliza.existePolizaSegurosVida(document.getElementById("idProsOper").value,function(poliza){
    		if(poliza[0]!=""){
    			
    			if(poliza[0].toUpperCase()=="FINANMADRID"){
    				window.open(
    	    			"<%=request.getContextPath()%>/SeguroVidaPDF?idOper=" + poliza[1],
    					"", 
    					"menubar=NO,resizable=YES,toolbar=YES,location=NO");
    				return;
    			}
    			
    				window.open( poliza[2]+poliza[0]+"&strEndoso=0&strNegocio=FINANMADRID" ,
 		     		"polizaSegVida", 
     	     		"menubar=NO,resizable=YES,toolbar=YES,location=NO");
       		}else{	
       		 	alert("No existe una poliza generada");
       		}
    	})

    }
    	
   	function jsBotonVigencia(){
   		var elem = document.getElementById('hideFechaVigencia');
   		var elem0 = document.getElementById('hideAseguradora');
   		
    		cobranza.getSeguroAutoExterno(document.getElementById("idProsOper").value,function(result){
    			//condicional para aplicar solo en accion de impresion
    			if(document.getElementById("opera").value == "doctos"){
    				if(result == true){
						elem.style.display='block';
						elem0.style.display='block';

					}
    			}
			});
	}
   	
   	
   	
    	
    function jsGuardarFechaFirma(){
    	
    	
 		impresion.validarEstatus(document.getElementById("idProsOper").value,function(result) {
 			
 			if(result != "") {
 				
 				alert(result);
				return;
				
 			} else {
 				
 				impresion.validarRangoFechaFirmaImpresion(document.getElementById("fecFirma").value,function(result) {
 		 			
 					if(result != "") {
 						
 		 				alert(result);
 						return;
 						
 		 			} else {
 		 				
 		 				
 		 				
 		 				
 		 					
	 						 	
	 							frmMenuActiva.op.value = 'saveSign';
	 							mostrarMascara();
	 					    	frmMenuActiva.submit();

	 					    	cobranza.getValidaCuentas(document.getElementById("idProsOper").value,function(result){
	 	 		 			   		if("CON_CUENTAS" != result){
	 	 		 			   			alert("CLIENTE SIN HISTORIAL CREDITICIO,  SE DEBE PRESENTAR  REPORTE DE VISITA OCULAR");	
	 	 		 			   		}
	 	 		 			   	});
	 					    	
	 						
 		 				
 		 			}
 		 		});	 				
 			}
 		});
    }
    
    
    
    function jsEstatusValidoImpresion(){
    	var elemEstatus = document.getElementById('hideImpresion');
    	elemEstatus.style.display="none";
    	
    	cobranza.getEstatusValidoImpresion(document.getElementById("idProsOper").value,function(result){   
    		
    		if(result == true){
    			//si puede visualizar la impresión
    			elemEstatus.style.display="block";
    		}else{
    			//no puede visualziar la impresión
    			elemEstatus.style.display="none";
    		}
    		
    	});
    }
    
    function jsbotonLotantFirma(){
    	//genera polizas
    	var elemEmisionLorant = document.getElementById('hideEmisionLorant');
    	var elemEmisionMurguia = document.getElementById('hideEmisionMurguia');

    	elemEmisionLorant.style.display="none";
		elemEmisionMurguia.style.display="none";
    	
    	cobranza.getIdBroker(document.getElementById("idProsOper").value,function(result){   
    		if(result == 1){
   			    //si se puede visualizar el boton de mapfre
    			//no se muestran botones de emisión
    			elemEmisionLorant.style.display="none";
    			elemEmisionMurguia.style.display="none";

    		}else if(result == 2){
    			//si puede visualizar el boton de multicotizaciones contrato
    			//se muestra boton de emisión de lorant
    			elemEmisionLorant.style.display="block";
 				elemEmisionMurguia.style.display="none";
    		}else if(result == 4){
    			//si puede visualizar el boton de multicotizaciones contrato
    			//se muestra boton de emisión de lorant
    			elemEmisionLorant.style.display="none";
 				elemEmisionMurguia.style.display="block";
    		}
    		
    	});
    }
    
    
    function jsbotonLotantVida(){
    	var elemEstatusLorant = document.getElementById('hideBotonVLorant');
    	var elemEstatusMurguia = document.getElementById('hideBotonVMurguia');
    	
    	elemEstatusLorant.style.display="none";
    	elemEstatusMurguia.style.display="none";
    	
    	cobranza.getIdBroker(document.getElementById("idProsOper").value,function(result){  
    		if(result == 1){
   			    //si se puede visualizar el boton de mapfre
    			elemEstatusLorant.style.display="none";
				elemEstatusMurguia.style.display="none";
    		}else if(result == 2){
    			//si puede visualizar el boton de lorant
    			elemEstatusLorant.style.display="block";
    			elemEstatusMurguia.style.display="none";
    		}else if(result == 4){
    			//si puede visualizar el boton de murguia
    			elemEstatusLorant.style.display="none";
    			elemEstatusMurguia.style.display="block";
    		}
    		
    	});
    }
    
    
    function jsbotonLotantAuto(){
    	var elemEstatusLorant = document.getElementById('hideBotonALorant');
    	var elemEstatusMurguia = document.getElementById('hideBotonAMurguia');

    	elemEstatusLorant.style.display="none";
    	elemEstatusMurguia.style.display="none";

    	cobranza.getIdBroker(document.getElementById("idProsOper").value,function(result){  
    		if(result == 1){
   			    //si se puede visualizar el boton de mapfre
    			elemEstatusMapfre.style.display="block";
    			elemEstatusLorant.style.display="none";
    		}else if(result == 2){
    			//si puede visualizar el boton de lorant
    			elemEstatusLorant.style.display="block";
    			elemEstatusMurguia.style.display="none";
    		}else if(result == 4 ){
    		    //si se puede visualizar el boton de murguia
    			elemEstatusLorant.style.display="none";
    			elemEstatusMurguia.style.display="block";
    		}
    		
    	});
    }
    
    
    function jsPolizaVidaLorant(){
    	
		cobranza.getValidaCartaSeguroVida(document.getElementById("idProsOper").value,function(result2){  
    	if(result2 == true ){
    		
					var tipoPersona = document.getElementById("tpPersona").value;    
					cobranza.getIdBroker(document.getElementById("idProsOper").value,function(result){  
					if(result == 2 && tipoPersona== 1){
						var url = "<%=request.getContextPath()%>/SeguroVidaMurguiaMetLifePDF.do?";
						url += "idProsOper=" + document.getElementById("idProsOper").value;
						window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
					}else{
						alert("no se genero pdf de Lorant");
					}
				});	
				
			}else{
					
					var tipoPersona = document.getElementById("tpPersona").value;    
					cobranza.getIdBroker(document.getElementById("idProsOper").value,function(result){  
						if(result == 2 && tipoPersona== 1){
							var url = "<%=request.getContextPath()%>/SeguroVidaMurguiaZurichPDF.do?";
							url += "idProsOper=" + document.getElementById("idProsOper").value;
							window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
						}else{
							alert("no se genero pdf de Lorant");
						}
					});
				}
    	});
    	
    }
    
    
    function jsImprimirAutoLorant(){
    	
    	cobranza.getCaratulaPolizaAuto(document.getElementById("idProsOper").value,function(result){
    		if(result != ""){
    			window.open(result,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
    		}else{
    			alert("falta URL de auto"); 		
    		}
    	});
    }
    
    function jsEmitirPolizasLorant(){
 		alert("emitir poliza lorant");	   	
    	document.getElementById("op").value="emitirPolizasMultiple";
		document.getElementById("idProsOper").value;
		mostrarMascara();
		document.forms[0].submit();
    }

    function jsEmitirPolizasMurguia(){
 		alert("emitir poliza Murguia");	   	
    	document.getElementById("op").value="emitirPolizasMultiple";
		document.getElementById("idProsOper").value;
		mostrarMascara();
		document.forms[0].submit();
    }

    function jsPolizaVidaMurguia(){
    	
    	cobranza.getValidaCartaSeguroVida(document.getElementById("idProsOper").value,function(result2){  
    	if(result2 == true ){
    		
    		var tipoPersona = document.getElementById("tpPersona").value;    
	    	cobranza.getIdBroker(document.getElementById("idProsOper").value,function(result){  
	    		if(result == 4 && tipoPersona== 1){
					var url = "<%=request.getContextPath()%>/SeguroVidaMurguiaMetLifePDF.do?";
			        url += "idProsOper=" + document.getElementById("idProsOper").value;
					window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
	    		}else{
	    			alert("no se genero pdf de murguia");
	    		}
			});
	    	
    	}else{
    		
    		var tipoPersona = document.getElementById("tpPersona").value;    
	    	cobranza.getIdBroker(document.getElementById("idProsOper").value,function(result){  
	    		if(result == 4 && tipoPersona== 1){
					var url = "<%=request.getContextPath()%>/SeguroVidaMurguiaZurichPDF.do?";
			        url += "idProsOper=" + document.getElementById("idProsOper").value;
					window.open(url,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
	    		}else{
	    			alert("no se genero pdf de murguia");
	    		}
			});
    		}
    	
    	});
    	
    	
    }

    function jsImprimirAutoMurguia(){
    	cobranza.getCaratulaPolizaAuto(document.getElementById("idProsOper").value,function(result){
    		if(result != ""){
    			window.open(result,"", "menubar=NO,resizable=YES,toolbar=YES,location=NO");
    		}else{
    			alert("falta URL de auto"); 		
    		}
    	});

    }
    
    
    
    
</script>
<body marginwidth="" class="GridItem" onLoad="iniciaMascara();jsBotonVigencia();jsEstatusValidoImpresion();jsbotonLotantFirma();jsbotonLotantVida();jsbotonLotantAuto();"><br>
	<botonTag:maskDiv/>
	<div id="divBody">
		  <html:form method="post" action="MenuActiva" enctype="multipart/form-data">
		    <table width="90%" border="0" cellspacing="0" cellpadding="0" align="center" >
		      <tr>
                <td class="Estilo3">	                             
                       <bean:write name="frmMenuActiva" property="mensajeNoActivarXPeriodoConta"/><br>
                </td>
			  </tr>
			   <tr>
			 				  <td class="Estilo3">
			 				 	<bean:write name="frmMenuActiva" property="mensajeCandadosApertura"/><br>
							  </td>
			  </tr>

		      <tr>
		        <td  align="center"  height="20" class="TitPrinc">Activación de Operaciones<br></td>
		      </tr>
			  <tr>
				<td>
					<table width="90%" border="0" cellpadding="0" cellspacing="0">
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
		    <table width="90%" border="0" align="center" class="gris">       
		      <tr align="center">
		        <td>
				  <table width="100%" border="0" cellspacing="0" cellpadding="0" class="blanco">
		            <tr height="28">
		              <td class="datos">Solicitud<br><br></td>
		              <td><html:text property="idProsOper" styleId="idProsOper"  onkeypress="return KeyPressNum(0,0,this)" onblur="trimTextBox(this);eliminarDobleEspacio(this);"/><br><br></td>
		              <td class="datos">Contrato<br><br></td>
		              <td><html:text property="txtContrato" onkeypress="return KeyPressNum(0,0,this)" readonly="true"/><br><br></td>
		              <td class="datos">Nombre<br><br></td>
		              <td><html:text property="txtNombre" onkeypress="keyMayus(this);"/><br><br></td>
		              <td class="datos">Paterno<br><br></td>
		              <td><html:text property="txtPaterno" onkeypress="keyMayus(this);"/><br><br></td>
		              <td class="datos">Materno<br><br></td>
		              <td><html:text property="txtMaterno" onkeypress="keyMayus(this);"/><br><br></td>
		            </tr>
		          </table>
		        <br></td>
		      </tr>
			  <tr>
			    <td  align="right" >
			      <table cellpadding="0" cellspacing="0">
			        <tr> 
				      <td>&nbsp;<br></td>
				      <td>
				        <botonTag:boton   action="Consultar" id="Consultar" call="JavaScript:jsAction('find');jsEstatusValidoImpresion();" page="pgGeneral" key="btnConsultarGeneral"  />
						<!-- Botón Consultar -->
				      <td>&nbsp;&nbsp;
				        <botonTag:boton   action="Limpiar" id="Limpiar" call="JavaScript:jsAction('clean');" page="pgGeneral" key="btnLimpiarGeneral"  />
				        <!-- Botón Limpiar -->
				    <br></td>
			        </tr>
			      </table>
			    <br></td>
			  </tr>  
		      <tr>
		        <td>
		          <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center"  class="GridItem">
		            <tr>
		              <td width="21%" id="Image1">                
		                <table class="opciones" cellpadding="0" cellspacing="0">
		                  <tr>
		                      <td class="GridItem">
		                    	<botonTag:imageLink img="DatosVehi.jpg"  width="61" height="39"  action="Datos del Vehiculo" id="Datos del Vehiculo" call="JavaScript:jsOpera('series');" page="pgActiva" key="btnseries"  />
		                    </td>                 
		                  </tr>
		                </table>
		              <br></td>
		              <td width="79%">
		                <logic:equal name="frmMenuActiva" property="opera" value="series">	  
				          <table width="100%" border="0" cellpadding="0" cellspacing="0" align="right">
						    <tr>
						      <td width="10%" class="datos">No. Factura<br></td>
                              <td width="24%"><html:text property="txtFactura" size="25" maxlength="17" onkeypress="jsAlfaNum()"/><br><br></td>
						      <td width="10%" class="datos">No. Serie<br></td>
						      <td width="24%"><html:text property="txtSerie" size="25" maxlength="17" onkeypress="jsAlfaNum()"/><br><br></td>
						      <td width="7%" class="datos">Motor<br></td>
						      <td width="24%"><html:text property="txtMotor" size="25" maxlength="20"  onkeypress="jsAlfaNum()"/><br><br></td>
						      <td width="8%" class="datos">Placas<br></td>
						      <td width="16%"><html:text property="txtPlaca" size="15" maxlength="10" onkeypress="jsAlfaNum()"/><br><br></td>
						      <td width="11%" align="left">
						    	 <botonTag:boton   action="Guardar" id="Guardar" call="JavaScript:jsAction('svSer');" page="pgDatos_del_Vehiculo" key="btnGuardar"  />
							    <!-- Botón Guardar -->
						      <br>
						      <br></td>
						    </tr>
						    <tr>
						      <td width="10%" class="datos">NCI<br></td>
                              <td width="24%"><html:text property="nciRepuve" size="15" maxlength="8" onkeypress="jsAlfaNum()"/><br><br></td>
                            </tr>
					      </table> 
				        </logic:equal>
		              <br></td>
		            </tr>
		            <tr>
		              <td id="Image2">
		                <table class="opciones" cellpadding="0" cellspacing="0">
		                  <tr>
		                    <td class="GridItem">
		                    <botonTag:imageLink img="impresion.jpg"  width="61" height="39"  action="Impresión" id="Impresión" call="JavaScript:jsOpera('doctos');" page="pgActiva" key="btndoctos"  />
		                    </td>               
		                  </tr>
		                </table>
		              <br>
		              </td>
		              <td>
		                <logic:equal name="frmMenuActiva" property="opera" value="doctos">
		                  <table width="100%" border="0">
		                    <tr align="center" valign="middle">
		                      <!--1- espacio --> 
		                      <td width="20" rowspan="3"><br></td>

		                      <!--2- Botón Contrato 1-9 -->   
		                      <td align="center" >
		                        <table class="opciones" cellpadding="0" cellspacing="0">
		                          <tr>
		                          	<botonTag:imageLink img="Contrato.jpg"  width="45" height="25"  action="Contrato H.1-15" id="Contrato" call="JavaScript:jsPrint('contra');" page="pgImpresion" key="btnContrato"  />
		                          </tr>
		                        </table>
		                      <br>
		                      </td>
		                      
		                      <!--3- espacio-->  
		                      <td width="20" rowspan="3"><br></td>
		                      
		                      <!--4- Botón Contrato  10-11 -->
		                      <td align="center" >
		                        <table class="opciones" cellpadding="0" cellspacing="0">
		                          <tr>
		                          	<botonTag:imageLink img="Contrato.jpg"  width="45" height="25"  action="Contrato H.16-17" id="Contrato" call="JavaScript:jsPrint('anexos');" page="pgImpresion" key="btnContrato"  />
		                          </tr>
		                        </table>
		                      <br></td>
		                      
		                      <!--5- espacio-->	
		                      <td  width="20" rowspan="3"><br></td>
		                      
		                      <!--6- Contrato Anexos-->
		                      <td align="center" >
		                        <table class="opciones" cellpadding="0" cellspacing="0">
		                          <tr>
		                            <botonTag:imageLink img="Contrato.jpg"  width="45" height="25"  action="Contrato Anexos" id="Contrato" call="JavaScript:jsPrint('anexos2');" page="pgImpresion" key="btnContrato"  />
		                          </tr>
		                        </table>
		                      <br></td>
		                      
		                       <!--7- espacio-->	
		                      <td  width="20" rowspan="3"><br></td>
		                      
		                      <!--8- Localizador  -->	
		                      <td align="center" >
		                        <table class="opciones" cellpadding="0" cellspacing="0">
		                          <tr>
		                            <botonTag:imageLink img="AnContrato.jpg"  width="45" height="25"  action="Localizador" id="Anexo" call="JavaScript:jsPrint('anexo');" page="pgImpresion" key="btnAnexo"  />
		                          </tr>
		                        </table>
		                      <br></td>
		                      
		                       <!--9- Otros Accesorios  -->	
		                      <td  width="20" rowspan="3"><br></td>
		                      
		                      <!--10- Otros Accesorios  -->	
		                      <td align="center" >
		                        <table class="opciones" cellpadding="0" cellspacing="0">
		                          <tr>
		                            <botonTag:imageLink img="AnContrato.jpg"  width="45" height="25"  action="Otros Accesorios" id="Anexo" call="JavaScript:jsPrint('beneficia');" page="pgImpresion" key="btnAnexo"  />
		                          </tr>
		                        </table>
		                      <br></td>
		                      
		                      <!--11 espacio -->	
		                      <td  width="20" rowspan="3"><br></td>
		                      <!--12- Botón Preceptos Pagare  -->	
		                      <td align="center" >
		                        <table class="opciones" cellpadding="0" cellspacing="0">
		                          <tr>
		                            <botonTag:imageLink img="AnContrato.jpg"  width="45" height="25"  action="Precentos y Pagare " id="Anexo" call="JavaScript:jsPrint('preceptos');" page="pgImpresion" key="btnAnexo"  />
		                          </tr>
		                        </table>
		                      <br></td>
		                      
		                      <!--13- espacio-->	
		                      <td  width="20" rowspan="3"><br></td>
		                      
		                      <!--14- Botón Aviso de Privacidad  -->
		                      <td align="center" >
		                        <table class="opciones" cellpadding="0" cellspacing="0">
		                          <tr>
		                            <botonTag:imageLink img="AnContrato.jpg"  width="45" height="25"  action="Aviso de Privacidad" id="Anexo" call="JavaScript:jsPrint('avisoPrivacidad');" page="pgImpresion" key="btnAnexo"  />
		                          </tr>
		                        </table>
		                      <br></td>
		                      
		                      <!-- Botón Póliza Vida MAPFRE  --> 
		                      <!--  
		                      <td  width="10" ><br></td>
		                      <td align="center">
		                      <div id="hideBotonVMapfre" style="display:none;" >
		                        <table class="opciones" cellpadding="0" cellspacing="0">
		                          <tr>
		                              <td class="GridItem" rowspan="3">  
		                              <botonTag:imageLink img="Poliza.jpg"  width="45" height="25"  
		                              action="P_Vida_M" id="Póliza Vida" call="JavaScript:jsPolizaVida();" 
		                              page="pgImpresion" key="btnPoliza"  />
		                              </td>
		                          </tr>
		                        </table>
		                       </div> 
		                      <br></td>
		                      -->
		                      <!--15- Botón Póliza Vida LORANT  --> 
		                      <td align="center">
		                      <div id="hideBotonVLorant" style="display:none;" >
		                        <table class="opciones" cellpadding="0" cellspacing="0">
		                          <tr>
		                              <td class="GridItem" rowspan="3">  
		                              <botonTag:imageLink img="Poliza.jpg"  width="45" height="25"  
		                              action="P_Vida_L" id="Póliza Vida" call="JavaScript:jsPolizaVidaLorant();" 
		                              page="pgImpresion" key="btnPoliza"  />
		                              </td>
		                          </tr>
		                        </table>
		                       </div> 
		                      <br></td>
		                      
		                      <!--16- Botón Póliza Vida MURGUIA  --> 
		                      <td align="center">
		                      <div id="hideBotonVMurguia" style="display:none;" >
		                        <table class="opciones" cellpadding="0" cellspacing="0">
		                          <tr>
		                              <td class="GridItem" rowspan="3">  
		                              <botonTag:imageLink img="Poliza.jpg"  width="45" height="25"  
		                              action="P_Vida_Mu" id="Póliza Vida" call="JavaScript:jsPolizaVidaMurguia();" 
		                              page="pgImpresion" key="btnPoliza"  />
		                              </td>
		                          </tr>
		                        </table>
		                       </div> 
		                      <br></td>
		                      
		                      <!-- Botón Póliza Auto MAPFRE -->
		                      <!--
		                      <td  width="10" ><br></td>
		                      <td align="center">
		                      <div id="hideBotonAMapfre" style="display:none;" >
		                        <table class="opciones" cellpadding="0" cellspacing="0">
		                          <tr>
		                              <td class="GridItem">
		                              <botonTag:imageLink img="Poliza.jpg"  width="45" height="25"  
		                              action="P_Auto_M" id="Póliza Auto" call="JavaScript:jsPrint('poliz');" 
		                              page="pgImpresion" key="btnPoliza"  />
		                            </td>             
		                          </tr>
		                        </table>
		                        </div>
		                      <br></td>
		                      -->
		                      
		                       <!--17- Botón Póliza Auto LORANT -->
		                      <td align="center">
		                     	 <div id="hideBotonALorant" style="display:none;" >
			                        <table class="opciones" cellpadding="0" cellspacing="0">
			                          <tr>
			                              <td class="GridItem">
			                              <botonTag:imageLink img="Poliza.jpg"  width="45" height="25"  
			                              action="P_Auto_L" id="Póliza Auto" call="JavaScript:jsImprimirAutoLorant();" 
			                              page="pgImpresion" key="btnPoliza"  />
			                            </td>             
			                          </tr>
			                        </table>
		                    	 </div>
		                      <br></td>
		                      <!--18- Botón Póliza Auto MURGUIA -->
		                      <td align="center">
		                      <div id="hideBotonAMurguia" style="display:none;" >
			                        <table class="opciones" cellpadding="0" cellspacing="0">
			                          <tr>
			                              <td class="GridItem">
			                              <botonTag:imageLink img="Poliza.jpg"  width="45" height="25"  
			                              action="P_Auto_Mu" id="Póliza Auto" call="JavaScript:jsImprimirAutoMurguia();" 
			                              page="pgImpresion" key="btnPoliza"  />
			                            </td>             
			                          </tr>
			                        </table>
		                       </div>
		                      <br></td>
		                    </tr>
<!-- 		                    segunda fila botones impresion -->
		                    <tr>
			 				  <td colspan="18" class="Estilo3">
			 				 	<bean:write name="frmMenuActiva" property="mensajeValidaSeguroExterno"/><br>
							  </td>
			  				</tr>
		                    
		                    <tr>
		                      <td  colspan="18" align="left"><br/>
		                      <div id="hideImpresion" style="display:none;">
		                        <table  cellpadding="0" cellspacing="0" border="0">
		                          <tr>
		                          
		                          	<!--1  -->
		                            <td class="datos"> Fecha firma: </td>
		           
		           					<!--2  -->
									<td width="30%">
									  <html:text name="frmMenuActiva" property="fecFirma" styleId="fecFirma" readonly="true" styleClass="datosTxtEntrada"  onchange="obtenerFechaVigencia();" />
									  <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario0" border="0"/>             
										<script type="text/javascript">
										  Calendar.setup({
										  inputField     :    "fecFirma",
										  ifFormat       :    "%d/%m/%Y",
										  button         :    "imgCalendario0"
										  });
										</script>
									</td>	
		                                      
		                            <!--3  -->            
		                      		<td width="200">
			                          	<div id="hideFechaVigencia" style="display:none;" >
		 									<table width="30" border="0">
		 									<tr>
				                      			<td class="datos">Vencimiento Póliza Auto:<br></td>
		
												<td width="30%">
												  <html:text name="frmMenuActiva" property="fechaVigenciaPoliza" styleId="fechaVigenciaPoliza" readonly="true" styleClass="datosTxtEntrada" onchange="jsValidaFechas();" />
												  <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
													<script type="text/javascript">
													  Calendar.setup({
													  inputField     :    "fechaVigenciaPoliza",
													  ifFormat       :    "%d/%m/%Y",
													  button         :    "imgCalendario1"});
													</script>
												</td>		                      			  	
					                    	</tr>
											</table>
										</div>
		                            </td>   
		                            
		                            <!--4  -->     
		                            <td>
			                            <div id="hideAseguradora" style="display:none;" >
		 									<table width="75" border="0">
				                            <tr>
					                            <td width="75" class="datos">Origen: <br></td>
												<td>
													<html:select property="comboOrigenExterno">
													<html:option key="seleccionar" value="0"></html:option>
													<html:optionsCollection property="listaOrigenExterno" label="descripcion" value="clave"  />
													</html:select>
												</td>
					                            <td width="75" class="datos">Broker: <br></td>
												<td>
													<html:select property="comboBrokerExterno">
													<html:option key="seleccionar" value="0"></html:option>
													<html:optionsCollection property="listaBrokerExterno" label="descripcion" value="clave"  />
													</html:select>
												</td>
					                            <td width="75" class="datos">Aseguradora: <br></td>
												<td>
													<html:select property="comboAseguradoras">
													<html:option key="seleccionar" value="0"></html:option>
													<html:optionsCollection property="listaAseguradoras" label="descripcion" value="clave"  />
													</html:select>
												</td>
				                            
				                            </tr>
				                            <tr>
					                            <td width="75" class="datos">Prima Neta:<br></td>
												<td>
													<html:text property="primaNetaExterno" onkeypress="return KeyPressNum2(9,2,this)" />
												</td>
					                            <td width="75" class="datos">IVA Prima Neta:<br></td>
												<td>
													<html:text property="ivaPrimaExterno" onkeypress="return KeyPressNum2(9,2,this)"/>
												</td>
					                            <td width="75" class="datos">Derecho de poliza: <br></td>
												<td>
													<html:text property="derechoPolExterno" onkeypress="return KeyPressNum2(9,2,this)"/>
												</td>
				                            </tr>
				                            <tr>
				                            </table>
			                            </div>
		                            </td>	
		                           
		                            <!--5  -->    
		                            <td width="100" align="left">
		                                 <table>
											<tr>
												<td><botonTag:boton action="contrato_M"
														id="Procesar"
														call="JavaScript:jsGuardarFechaFirma();"
														page="pgImpresion" key="btnProcesar" /> <br>
												</td>
											</tr>
										</table>
									</td>
		                            	
		                            <!--6  -->   
		                            <td width="100" align="left">
		                            </td>
		                            
		                            <!--7  -->   
		                            <td width="100" align="left">
		                                <div id="hideEmisionLorant" style="display:none;" >
			                                 <table>
			                                 <tr>
			                                 <td>
			                                 <botonTag:boton   action="polizas_L" id="PolizasL" call="JavaScript:jsEmitirPolizasLorant();" page="pgImpresion" key="btnProcesar"  />
										  
			                                 <br>
			                            	 </td>
			                            	 </tr>
			                            	 </table>
		                            	 </div>
		                            </td>
		                            
		                            <!--8  -->   
		                            <td width="100" align="left">
		                                <div id="hideEmisionMurguia" style="display:none;" >
			                                 <table>
			                                 <tr>
			                                 <td>
			                                 <botonTag:boton   action="polizas_Mu" id="PolizasMu" call="JavaScript:jsEmitirPolizasMurguia();" page="pgImpresion" key="btnProcesar"  />
										  
			                                 <br>
			                            	 </td>
			                            	 </tr>
			                            	 </table>
		                            	 </div>
		                            </td>
		                            
		                            <!--9  -->   
		                            <td class="LabelRed">
		                           		<nested:write name="frmMenuActiva" property="nombreAseguradoraTxt" />
									</td>
		                            
		                          </tr>
									
		                        </table>
		                        </div>
		                      <br></td>
		                    </tr>
		                  </table> 
		                </logic:equal>
		             	 <br>
		             </td>
		            </tr>
		            <tr>
		              <td id="Image3">
		                <table class="opciones" cellpadding="0" cellspacing="0">
		                  <tr>
		                     <td class="GridItem">
		                    <botonTag:imageLink img="Activacion.jpg"  width="61" height="39"  action="Activación" id="Activación" call="JavaScript:jsOpera('activa');" page="pgActiva" key="btnactiva"  />
		                    </td>
		                    <!-- Botón Activación  -->                 
		                  </tr>
		                </table>
		              <br></td>
		              <td>
		                <logic:equal name="frmMenuActiva" property="opera" value="activa">
		                  <table cellpadding="0" cellspacing="0" width="100%" border="0">  
		                    <tr height="26">
		                      <td width="10%" class="datos">Proveedor:<br></td>
		                      <td width="30%" class="titulo2" colspan="4"><bean:write name="frmMenuActiva" property="proveedor"/><br></td>
		                      <td width="2%">&nbsp;<br></td>
		                      <td width="14%" class="datos">Fecha Firma:<br></td>
		                      <td width="1%" class="titulo2" colspan="4">

							  <td width="30%">
									<html:text name="frmMenuActiva" property="fecFirma" styleId="fecFirma" readonly="true" styleClass="datosTxtEntrada" size="15"/>
								<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario3" border="0" />             
									<script type="text/javascript">
									  Calendar.setup({
									  inputField     :    "fecFirma",
									  ifFormat       :    "%d/%m/%Y",
									  button         :    "imgCalendario3",
									  disableFunc: function(date) {
				          				var now= new Date();
				        				return (date.getTime() >= (now.getTime() + 604800000));
				        			  }
									  });
									</script>
							   
							   <botonTag:boton action="Activar" id="activar" call="JavaScript:jsAction('activaOpera');" page="pgActiva" key="btnActivar"  />
							   </td>


		                       <br></td>
		                    </tr> 
		                    <tr height="26">
			                      <td class="datos">Pago Proveedor:<br></td>
			                      <td class="titulo2"><bean:write name="frmMenuActiva" property="pagoProveedor"/><br></td>
			                      <td>&nbsp;<br></td>
			                      <td class="datos">Localizador:<br></td>
			                      <td class="titulo2"><bean:write name="frmMenuActiva" property="pagoLocalizador"/><br></td>
			                      <td>&nbsp;<br></td>
			                      <td class="datos">Seguro Vida:<br></td>
			                      <td class="titulo2"><bean:write name="frmMenuActiva" property="seguroVida"/><br></td>
			                      <td width="2%">&nbsp;<br></td>
			                      <td class="datos">Seguro Auto:<br></td>
			                      <td class="titulo2"><bean:write name="frmMenuActiva" property="seguroAuto"/><br></td>            
		                    </tr>
		                    <tr>
			                     <td class="datos">Proveedor de Seguro:<br></td>
			                     <td class="titulo2"><bean:write name="frmMenuActiva" property="proveedorSeguro"/><br></td>
			                     <td class="datos">Póliza de Auto:
			                	 <br>
			                     </td>
	                             <td>
	                             <nested:text property="polizaSeguro" size="20" maxlength="20"></nested:text>
	                             </td>
		                    </tr> 
			              </table>
		                </logic:equal>
		      		  <br></td>
		            </tr>
		            <tr>
		              <td id="Image4">
		                <table class="opciones" cellpadding="0" cellspacing="0">
		                  <tr>
		                      <td class="GridItem">
		                    <botonTag:imageLink img="PagodeOp.jpg"  width="61" height="39"  action="Pago de Operaciones" id="Pago de Operaciones" call="JavaScript:jsOpera('upload');" page="pgActiva" key="btnupload"  />
		                    </td>
		                    <!-- Botón Pago de Operaciones  -->                    
		                  </tr>
		                </table>
		              <br></td>
		              <td>
		                <logic:equal name="frmMenuActiva" property="opera" value="upload">
					      <table width="51%" cellpadding="0" cellspacing="0">  
						    <tr>
						      <td width="31%" class="datos">Archivo de Pago<br></td>
						      <td width="46%"><br><html:file property="pago"/><br></td>
						      <td width="23%" align="right">
						        <botonTag:boton action="Guardar" id="Guardar" call="JavaScript:jsAction('svPag');" page="pgPago_de_Operaciones" key="btnArchivos_Pagos"  />
		                      </td>
		                      <td align="left" colspan="2" class="LabelRed">
								<b><nested:write name="frmMenuActiva" property="mensajeGuardadoArchivo"  /></b>
							  </td>
		                    
						    </tr>
					      </table>
			            </logic:equal>
		              </td>
		            </tr>
		          </table>
		        </td>
		      </tr>
			  </table>
			<BR/>
			<table cellpadding="0" cellspacing="0" align="center"> 
			  <tr>
			    <td>
			        <display:table name="lstDatos" id="row" pagesize="10" class="EstiloFM"  requestURI="MenuActiva.do" >
			        <display:column property="idProsOper" title="Solicitud"  href="/siafa/MenuActiva.do?op=selMenu&" paramId="idProsOper"
			         paramProperty="idProsOper"  />
			        <display:column property="operaciones.numeroContrato" title="Contrato" style="Width:110px; text-align: center; " href="/siafa/MenuActiva.do?op=selMenu&"
			         paramId="idProsOper" paramProperty="idProsOper" />	
			        <display:column property="prospectoOperaciones.catStatusOperacion.descripcion" title="Estatus" style="Width:140px; text-align: center;"
			         href="/siafa/MenuActiva.do?op=selMenu&" paramId="idProsOper" paramProperty="idProsOper" />
				    <display:column title="Prospecto" style="Width:300px; text-align: left;" href="/siafa/MenuActiva.do?op=selMenu&" paramId="idProsOper" paramProperty="idProsOper">
		              ${row.nombre} &nbsp; ${row.paterno} &nbsp; ${row.materno}					
				    </display:column>
				    <display:column title="Prescriptor" style="Width:300px; text-align: left;" href="/siafa/MenuActiva.do?op=selMenu&" paramId="idProsOper" paramProperty="idProsOper" >
		              ${row.prospectoOperaciones.datosPerNiveles.nombre} &nbsp; ${row.prospectoOperaciones.datosPerNiveles.paterno} &nbsp; ${row.prospectoOperaciones.datosPerNiveles.materno}
				    </display:column>	    
			        <display:column property="monto" title="Importe a Financiar" format="$ {0,number,0,000.00}" style="Width:150px; text-align: right;"
			         href="/siafa/MenuActiva.do?op=selMenu&" paramId="idProsOper" paramProperty="idProsOper" />
			        <display:column title="Documento" style="Width:110px; text-align: center;"  >
		               <a href="javaScript:descarga('${row.ruta}','${row.archivo}')"> ${row.archivo}</a>
		            </display:column>  
			      </display:table>
				</td>
			  </tr>
			</table> 
		    <html:hidden name="frmMenuActiva" property="op" styleId="op"/>
		    <html:hidden name="frmMenuActiva" property="opera" styleId="opera"/>
		    <html:hidden name="frmMenuActiva" property="tipoSeguro" styleId="tipoSeguro"/>
		    <html:hidden name="frmMenuActiva" property="idProsOper" styleId="idProsOper"/>
		    <html:hidden name="frmMenuActiva" property="polizaSeguro" styleId="polizaSeguro"/>
		    <html:hidden name="frmMenuActiva" property="permiteEmisionMultiple" styleId="permiteEmisionMultiple"/>
		    <html:hidden name="frmMenuActiva" property="tpPersona" styleId="tpPersona"/>
		    
		    <html:hidden name="frmMenuActiva" property="nombrePdfPago" styleId="nombrePdfPago"/>
		    <html:hidden name="frmMenuActiva" property="pathPdfPago" styleId="pathPdfPago"/>
		    
		</html:form>
	</div>
</body>
</html>