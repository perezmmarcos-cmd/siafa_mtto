/*
*   fm-1.0.0.js
*   Description: Javascript for manipulating objects over JSP on 
*
*/

aboutSubmit = function (op,frm) {

    var option = document.getElementById("hdop");    
    if (typeof option == 'undefined') {
    	option = document.getElementById("op");
    }
    option.value = op;   
    document.getElementById(frm).submit();
};

b4Submit = function (op,frm) {
    document.getElementById("cboEstado").disabled = false;
    document.getElementById("cboCiudad").disabled = false;
    document.getElementById("cboTipoTel1").disabled = false;
    document.getElementById("cboTipoTel2").disabled = false;
    document.getElementById("cboTipoTel3").disabled = false;
	
	var option = document.getElementById("hdop");
	
	var cboPresRfc 				= document.getElementById("cboPresRfc").options[document.getElementById("cboPresRfc").selectedIndex].value;
	var txtRazonSocial 			= document.getElementById("txtRazonSocial").value;
	var txtFechaEscrituraPub 	= document.getElementById("txtFechaEscrituraPub").value;
	var txtCliRfc 				= document.getElementById("txtCliRfc").value;
	var txtNombreRepresentante 	= document.getElementById("txtNombreRepresentante").value;
	var txtRFCRepresentante 	= document.getElementById("txtRFCRepresentante").value;
	var txtEscrituraPub 		= document.getElementById("txtEscrituraPub").value;
	var txtFolioMercantilPub	= document.getElementById("txtFolioMercantilPub").value;
	var txtNombreNotarioPub		= document.getElementById("txtNombreNotarioPub").value;
	var txtNumNotarioPub		= document.getElementById("txtNumNotarioPub").value;
	var txtEscrituraPod			= document.getElementById("txtEscrituraPod").value;
	var txtFechaEscrituraPod	= document.getElementById("txtFechaEscrituraPod").value;
	var txtFolioMercantilPod	= document.getElementById("txtFolioMercantilPod").value;
	var txtNombreNotarioPod		= document.getElementById("txtNombreNotarioPod").value;
	var txtNumNotarioPod		= document.getElementById("txtNumNotarioPod").value;
	var cboCalle				= document.getElementById("cboCalle").options[document.getElementById("cboCalle").selectedIndex].value;
	var txtCalle				= document.getElementById("txtCalle").value;	
	var txtNoExt				= document.getElementById("txtNoExt").value;
	var txtNoInt				= document.getElementById("txtNoInt").value;
	var txtCP					= document.getElementById("txtCP").value;
	var cboEstado				= document.getElementById("cboEstado").options[document.getElementById("cboEstado").selectedIndex].value;
	var cboCiudad				= document.getElementById("cboCiudad").options[document.getElementById("cboCiudad").selectedIndex].value;
	var cboColonia				= document.getElementById("cboColonia").options[document.getElementById("cboColonia").selectedIndex].value;
	var txtEmail				= document.getElementById("txtEmail").value;
	var txtWeb					= document.getElementById("txtWeb").value;
	var cboTipoTel1				= document.getElementById("cboTipoTel1").options[document.getElementById("cboTipoTel1").selectedIndex].value;
	var txtLada1				= document.getElementById("txtLada1").value;
	var txtTelefono1			= document.getElementById("txtTelefono1").value;
	var txtExtension1			= document.getElementById("txtExtension1").value;	
	
	var msg = "ATENCIÓN verifique los siguentes datos: \n";
	var ok = true;	
	if (cboPresRfc == -1) 								{ msg += "\n\tSeleccione un Prescriptor"; ok = false; }	
	if (txtRazonSocial == "") 							{ msg += "\n\tEscriba una Razón Social"; ok = false; }
	if (txtFechaEscrituraPub == "") 					{ msg += "\n\tEscriba una Fecha de Acta Constitutiva"; ok = false; }
	if (!isRfcMoral(txtCliRfc,txtFechaEscrituraPub))	{ msg += "\n\tEscriba un RFC Persona Moral válido"; ok = false; }
	if (txtNombreRepresentante == "") 					{ msg += "\n\tEscriba un Nombre del Representante Legal"; ok = false; }
	if (!isRfcFisico(txtRFCRepresentante))				{ msg += "\n\tEscriba un RFC Persona Física válido del Representante Legal"; ok = false; }
	if (txtEscrituraPub == "") 							{ msg += "\n\tEscriba un No. de Escritura Pública"; ok = false; }
	if (txtFolioMercantilPub == "") 					{ msg += "\n\tEscriba un Folio Mercantil"; ok = false; }
	if (txtNombreNotarioPub == "") 						{ msg += "\n\tEscriba un Nombre de Notario Público"; ok = false; }
	if (txtNumNotarioPub == "") 						{ msg += "\n\tEscriba un No. de Notario Público"; ok = false; }
	if (txtEscrituraPod == "")							{ msg += "\n\tEscriba un No. de Escritura de Poderes"; ok = false; }
	if (txtFechaEscrituraPod == "") 					{ msg += "\n\tEscriba una Fecha de Escritura de Poderes"; ok = false; }
	if (txtFolioMercantilPod == "") 					{ msg += "\n\tEscriba un Folio Mercantil de Poderes"; ok = false; }
	if (txtNombreNotarioPod == "") 						{ msg += "\n\tEscriba un Nombre de Notario Público de Poderes"; ok = false; }
	if (txtNumNotarioPod == "") 						{ msg += "\n\tEscriba un No. de Notario de Poderes"; ok = false; }
	if (cboCalle == "") 								{ msg += "\n\tSeleccione el tipo de Calle"; ok = false; }
	if (txtCalle == "") 								{ msg += "\n\tEscriba una calle"; ok = false; }
	if (txtNoExt == "") 								{ msg += "\n\tEscriba un número exterior"; ok = false; }
	//if (txtNoInt == "")									{ msg += "\n\tEscriba un número interior"; ok = false; }
	if (txtCP == "") 									{ msg += "\n\tEscriba un Código Postal"; ok = false; }
	if (cboEstado == -1) 								{ msg += "\n\tSeleccione un Estado"; ok = false; }
	if (cboCiudad == -1) 								{ msg += "\n\tSeleccione una Ciudad"; ok = false; }
	if (cboColonia == -1)								{ msg += "\n\tSeleccione una Colonia"; ok = false; }
	//if (txtEmail == "") 								{ msg += "\n\tEscriba una dirección de correo electrónico"; ok = false; }
	//if (txtWeb == "")									{ msg += "\n\tEscriba una dirección electrónica"; ok = false; }
	if (cboTipoTel1 == "") 								{ msg += "\n\tSeleccione un tipo de telefono"; ok = false; }
	if (txtLada1 == "") 								{ msg += "\n\tEscriba una clave Lada"; ok = false; }
	if (txtTelefono1 == "") 							{ msg += "\n\tEscriba un No. Telefónico"; ok = false; }
		
	if (ok) { aboutSubmit(op,frm); }
	else { 
		document.getElementById("cboEstado").disabled = true;
	    document.getElementById("cboCiudad").disabled = true;
	    document.getElementById("cboTipoTel1").disabled = true;
	    document.getElementById("cboTipoTel2").disabled = true;
	    document.getElementById("cboTipoTel3").disabled = true;
		alert (msg); 
	}	
};

validarRequeridos = function (frm) {
	
	document.getElementById("cboEstado").disabled = false;
    document.getElementById("cboCiudad").disabled = false;
    document.getElementById("cboTipoTel1").disabled = false;
    document.getElementById("cboTipoTel2").disabled = false;
    document.getElementById("cboTipoTel3").disabled = false;
    
    
    var option = document.getElementById("hdop");	
	var txtRazonSocial 			= document.getElementById("txtRazonSocial").value;
	var txtFechaEscrituraPub 	= document.getElementById("txtFechaEscrituraPub").value;
	var txtCliRfc 				= document.getElementById("txtCliRfc").value;
	var txtNombreRepresentante 	= document.getElementById("txtNombreRepresentante").value;
	var txtRFCRepresentante 	= document.getElementById("txtRFCRepresentante").value;
	var txtEscrituraPub 		= document.getElementById("txtEscrituraPub").value;
	var txtFolioMercantilPub	= document.getElementById("txtFolioMercantilPub").value;
	var txtNombreNotarioPub		= document.getElementById("txtNombreNotarioPub").value;
	var txtNumNotarioPub		= document.getElementById("txtNumNotarioPub").value;
	var txtEscrituraPod			= document.getElementById("txtEscrituraPod").value;
	var txtFechaEscrituraPod	= document.getElementById("txtFechaEscrituraPod").value;
	var txtFolioMercantilPod	= document.getElementById("txtFolioMercantilPod").value;
	var txtNombreNotarioPod		= document.getElementById("txtNombreNotarioPod").value;
	var txtNumNotarioPod		= document.getElementById("txtNumNotarioPod").value;
	
	var cboCalle				= document.getElementById("cboCalle").value;
	//var cboCalle				= document.getElementById("cboCalle").options[document.getElementById("cboCalle").selectedIndex].value;
	
	var txtCalle				= document.getElementById("txtCalle").value;	
	var txtNoExt				= document.getElementById("txtNoExt").value;
	var txtNoInt				= document.getElementById("txtNoInt").value;
	var txtCP					= document.getElementById("txtCP").value;
	
	var cboEstado				= document.getElementById("cboEstado").value;
	var cboCiudad				= document.getElementById("cboCiudad").value;
	var cboColonia				= document.getElementById("cboColonia").value;
	
	//var cboEstado				= document.getElementById("cboEstado").options[document.getElementById("cboEstado").selectedIndex].value;
	//var cboCiudad				= document.getElementById("cboCiudad").options[document.getElementById("cboCiudad").selectedIndex].value;
	//var cboColonia			= document.getElementById("cboColonia").options[document.getElementById("cboColonia").selectedIndex].value;
	
	var txtEmail				= document.getElementById("txtEmail").value;
	var txtWeb					= document.getElementById("txtWeb").value;
	var cboTipoTel1				= document.getElementById("cboTipoTel1").options[document.getElementById("cboTipoTel1").selectedIndex].value;
	var txtLada1				= document.getElementById("txtLada1").value;
	var txtTelefono1			= document.getElementById("txtTelefono1").value;
	var txtExtension1			= document.getElementById("txtExtension1").value;	
	
    var msg = "";
	
	if (txtRazonSocial == "") 							{ msg += "\n\tEscriba una Razón Social"; }
	if (txtFechaEscrituraPub == "") 					{ msg += "\n\tEscriba una Fecha de Acta Constitutiva"; }
	if (!isRfcMoral(txtCliRfc,txtFechaEscrituraPub))	{ msg += "\n\tEscriba un RFC Persona Moral válido"; }
	if (txtNombreRepresentante == "") 					{ msg += "\n\tEscriba un Nombre del Representante Legal"; }	
	if (!isRfcFisico(txtRFCRepresentante))				{ msg += "\n\tEscriba un RFC Persona Física válido del Representante Legal"; }
	if (txtEscrituraPub == "") 							{ msg += "\n\tEscriba un No. de Escritura Pública"; }
	if (txtFolioMercantilPub == "") 					{ msg += "\n\tEscriba un Folio Mercantil"; }
	if (txtNombreNotarioPub == "") 						{ msg += "\n\tEscriba un Nombre de Notario Público"; }
	if (txtNumNotarioPub == "") 						{ msg += "\n\tEscriba un No. de Notario Público"; }
	if (txtEscrituraPod == "")							{ msg += "\n\tEscriba un No. de Escritura de Poderes"; }
	if (txtFechaEscrituraPod == "") 					{ msg += "\n\tEscriba una Fecha de Escritura de Poderes"; }
	if (txtFolioMercantilPod == "") 					{ msg += "\n\tEscriba un Folio Mercantil de Poderes"; }
	if (txtNombreNotarioPod == "") 						{ msg += "\n\tEscriba un Nombre de Notario Público de Poderes"; }
	if (txtNumNotarioPod == "") 						{ msg += "\n\tEscriba un No. de Notario de Poderes"; }
	if (cboCalle == "") 								{ msg += "\n\tSeleccione el tipo de Calle"; }
	if (txtCalle == "") 								{ msg += "\n\tEscriba una calle"; }
	if (txtNoExt == "") 								{ msg += "\n\tEscriba un número exterior"; }
	if (txtCP == "") 									{ msg += "\n\tEscriba un Código Postal"; }
	if (cboEstado == -1) 								{ msg += "\n\tSeleccione un Estado"; }
	if (cboCiudad == -1) 								{ msg += "\n\tSeleccione una Ciudad"; }
	if (cboColonia == -1 || cboColonia == "")			{ msg += "\n\tSeleccione una Colonia"; }
	if (cboTipoTel1 == "") 								{ msg += "\n\tSeleccione un tipo de telefono"; }
	if (txtLada1 == "") 								{ msg += "\n\tEscriba una clave Lada"; }
	if (txtTelefono1 == "") 							{ msg += "\n\tEscriba un No. Telefónico"; }
	
    if (msg != "") { 
		document.getElementById("cboEstado").disabled = true;
	    document.getElementById("cboCiudad").disabled = true;
	    document.getElementById("cboTipoTel1").disabled = true;
	    document.getElementById("cboTipoTel2").disabled = true;
	    document.getElementById("cboTipoTel3").disabled = true;
	} 
	return msg;
		
};

isRfcMoral = function (txt, fecha) {
	var ok = true;
	if (txt == "") 													{ ok = false; }
	if (txt.length < 12)											{ ok = false; }
	if (txt.substring(0,3).search(/[a-zA-Z]{3}/) == -1)				{ ok = false; }
	if (txt.substring(3,9).search(/\d{6}/) == -1)	 				{ ok = false; }
	if (txt.substring(9,12).search(/[a-zA-Z0-9]{3}/) == -1)		{ ok = false; }
	var arrFecha = "";
	if (fecha == "")												{ ok = false; } 
	else { 
		arrFecha = fecha.split("/"); 
		if (arrFecha[0] != txt.substring(7,9)) 					{ ok = false; }
		if (arrFecha[1] != txt.substring(5,7)) 						{ ok = false; }
		if (arrFecha[2].substring(2,4) != txt.substring(3,5)) 		{ ok = false; }	
	}	
	return ok;
};

isRfcMoral = function (txt) {
	var ok = true;
	if (txt == "") 													{ ok = false; }
	if (txt.length < 12)											{ ok = false; }
	/**if (txt.substring(0,3).search(/[a-zA-Z]{3}/) == -1)				{ ok = false; }**/
	if (txt.substring(3,9).search(/\d{6}/) == -1)	 				{ ok = false; }
	if (txt.substring(9,12).search(/[a-zA-Z0-9]{3}/) == -1)		{ ok = false; }
	return ok;
};

isRfcFisico = function (txt) {
	var ok = true;
	if (txt == "") 													{ ok = false; }
	if (txt.length < 13)											{ ok = false; }
	if (txt.substring(0,4).search(/[a-zA-Z]{4}/) == -1)				{ ok = false; }
	if (txt.substring(4,10).search(/\d{6}/) == -1)	 				{ ok = false; }
	if (txt.substring(10,13).search(/[a-zA-Z0-9]{3}/) == -1)		{ ok = false; }
	return ok;
};


// Functions from Hildebrando//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
function jsPrint(){
  if(sRen.toString()===""){
    alert("Seleccione un registro");
    return true;
  }
  var varStatus = "";
  var Status = arrDatos[sRen][17];
  /*if(varStatus == "17"){
    alert("No se puede imprimir la solicitud, porque la operación esta en estatus PARCIAL.");
    return;
  }*/
  top.frmApertura.txtIdProsOper.value= arrDatos[sRen][13];
  window.open("../SolicitudFisicaPDF?pID="+top.frmApertura.txtIdProsOper.value,"","menubar=NO,resizable=NO,toolbar=YES,location=NO");
}

//window.name="menuApertura";
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////