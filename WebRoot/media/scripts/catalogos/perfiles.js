
var catalogActions = new Array();
catalogActions["catalogoPerfiles"] = "/catalogoPerfiles.do";
catalogActions["nuevoPerfil"] = "/catalogoPerfilesNuevo.do";
catalogActions["guardarPerfil"] = "/catalogoPerfilesGuardar.do";
catalogActions["consultarPerfil"] = "/catalogoPerfilesConsulta.do";
catalogActions["objetosPerfilGuardar"] = "/catalogoPerfilesObjetos.do";
function limpiarPerfil() {
	document.getElementById("cvePerfil").value = "";
	document.getElementById("nombre").value = "";
	document.getElementById("descripcion").value = "";
	setAction("catalogoPerfiles");
	document.forms[0].submit();
}
function nuevoPerfil() {
	if (validatePerfil()) {
		setAction("nuevoPerfil");
		document.forms[0].submit();
	}
}
function guardarPerfil() {
		var objetosNuevos = leerNuevosObjetos('objectList');
		if (algunCambio(objetosNuevos)) {
			document.getElementById("objectsString").value = objetosNuevos;
			setAction("guardarPerfil");
			document.forms[0].submit();
		}else{
			alert("Debe realizar algun cambio al perfil");
		}
}
function consultarPerfil() {
	if (validateConsultaPerfil()) {
		setAction("consultarPerfil");
		document.forms[0].submit();
	}
}
function validateConsultaPerfil() {
	var nombre = document.getElementById("nombre");
	var descripcion = document.getElementById("descripcion");
	if (!validateField(nombre) && !validateField(descripcion)) {
		return false;
	}
	return true;
}
function validatePerfil() {
	var nombre = document.getElementById("nombre");
	var descripcion = document.getElementById("descripcion");
	if (!validateField(nombre)) {
		return false;
	}
	if (!validateField(descripcion)) {
		return false;
	}
	return true;
}
function changeOptionSelectionSistema() {
	sistemasCatalogList = document.getElementById("sistemasCatalogList");
    //Ninguno seleccionado
	if (sistemasCatalogList.selectedIndex == 0) {
		return;
	}
	selectedOption = sistemasCatalogList.options[sistemasCatalogList.selectedIndex].value;
	url = getContextPath() + "/changeSelectionSistemaAjaxAction.do?optionSelected=" + selectedOption;
	document.getElementById("pantallasCatalogList").options.length = 0;
	document.getElementById("catalogObjectList").options.length = 0;
	changeOptionAjax(url, "modulosCatalogList");
}
function changeOptionSelectionModulo() {
	modulosCatalogList = document.getElementById("modulosCatalogList");
	sistemasCatalogList = document.getElementById("sistemasCatalogList");	
    //Ninguno seleccionado
	if (modulosCatalogList.selectedIndex == 0) {
		return;
	}
	selectedOption = modulosCatalogList.options[modulosCatalogList.selectedIndex].value;
	system = sistemasCatalogList.options[sistemasCatalogList.selectedIndex].value;
	url = getContextPath() + "/changeSelectionModuloAjaxAction.do?optionSelected=" + selectedOption + "&systemSelected=" + system;
	document.getElementById("catalogObjectList").options.length = 0;
	changeOptionAjax(url, "pantallasCatalogList");
}
function changeOptionSelectionPantalla() {
	modulosCatalogList = document.getElementById("modulosCatalogList");
	sistemasCatalogList = document.getElementById("sistemasCatalogList");
	pantallasCatalogList = document.getElementById("pantallasCatalogList");
	
    //Ninguno seleccionado
	if (pantallasCatalogList.selectedIndex == 0) {
		return;
	}
	selectedOption = pantallasCatalogList.options[pantallasCatalogList.selectedIndex].value;
	system = sistemasCatalogList.options[sistemasCatalogList.selectedIndex].value;
	module = modulosCatalogList.options[modulosCatalogList.selectedIndex].value;
	url = getContextPath() + "/changeSelectionPantallaAjaxAction.do?optionSelected=" + selectedOption + "&systemSelected=" + system + "&moduleSelected=" + module;
	changeOptionAjax(url, "catalogObjectList");
}
var objetosDefecto = new Array();
var asigObjetosDefecto = false;
function agregarObjetosPerfil() {
	updateObjetosDefecto();
	moveOptions("catalogObjectList", "objectList");
}
function quitarObjetosPerfil() {
	updateObjetosDefecto();
	removeOptions("objectList", "catalogObjectList");
}
function updateObjetosDefecto() {
	if (asigObjetosDefecto == false) {
		//aun no leidos actualizar
		var index = 0;
		var objectList = document.getElementById("objectList");
		for (var x = objectList.options.length - 1; x >= 0; x--) {
			var op = objectList.options[x];
			objetosDefecto[index++] = op.value;
		}
		asigObjetosDefecto = true;
	} else {
		// objetos ya leidos
		return;
	}
}
var nombrePerfilDefault="";
var descripcionPerfilDefault="";
function initDefaultValues(){
	nombrePerfilDefault = document.getElementById("nombre").value;
	descripcionPerfilDefault = document.getElementById("descripcion").value;
}
function algunCambio(objetosNuevos){
		var nombre = document.getElementById("nombre").value;
		var descripcion = document.getElementById("descripcion").value;
		//validar algun cambio en nombre o descripcion
		if( nombre != nombrePerfilDefault || descripcion != descripcionPerfilDefault){
			document.getElementById("updatePerfil").value = 'true';
			return true;
		}
		//Validar algun nuevo objeto
		if (objetosNuevos!=null && objetosNuevos!='') {
			return true;
		}else{
			return false;
		}
}
function moveOptions(fromID, toID) {
	for (var x = document.getElementById(fromID).options.length - 1; x >= 0; x--) {
		var obj = document.getElementById(fromID).options[x];
		if (obj.selected == true && !isObjectoPresent(obj, toID)) {
			moveOption(fromID, toID, x);
		}
	}
}
function removeOptions(fromID, toID) {
	for (var x = document.getElementById(fromID).options.length - 1; x >= 0; x--) {
		var op = document.getElementById(fromID).options[x];
		if (op.selected == true) {
			if (isObjectoDefecto(op)==false) {
				moveOption(fromID, toID, x);
			}
		} else {
//			alert("Manteniendo valor:" + op.value);
		}
	}
}
function leerNuevosObjetos(fromID){
	var str = "";
	for (var x = document.getElementById(fromID).options.length - 1; x >= 0; x--) {
		var op = document.getElementById(fromID).options[x];
			if (isObjectoDefecto(op) == false) {
				// Agregar a elementos nuevos
				str = str + op.value+";";
			}
	}
	str = str.substr(0,str.length-1);
	return str;
}
function isObjectoDefecto(obj) {
	for (var x = 0; x < objetosDefecto.length; x++) {
		if (objetosDefecto[x] == obj.value) {
			return true;
		}
	}
	return false;
}
function isObjectoPresent(obj, fromID) {
	for (var x = document.getElementById(fromID).options.length - 1; x >= 0; x--) {
		var op = document.getElementById(fromID).options[x];
		if (op.value == obj.value) {
			return true;
		}
	}
	return false;
}
/** ajax code */
var req;
var listaDestinoVar;
function changeOptionAjax(url, listaDestino) {
	listaDestinoVar = listaDestino;
  
    //Llamada Ajax
	if (window.XMLHttpRequest) { // Non-IE browsers
		req = new XMLHttpRequest();
		req.onreadystatechange = populateOptions;
		try {
			req.open("GET", url, true);
		}
		catch (e) {
			alert("E");
		}
		req.send(null);
	} else {
		if (window.ActiveXObject) { // IE      
			req = new ActiveXObject("Microsoft.XMLHTTP");
			if (req) {
				req.onreadystatechange = populateOptions;
				req.open("GET", url, true);
				req.send();
			}
		}
	}
}
  
  //Callback function
function populateOptions() {
	document.getElementById(listaDestinoVar).options.length = 0;
	if (req.readyState == 4) { // Complete
		if (req.status == 200) { // OK response
			textToSplit = req.responseText;
			if (textToSplit == "803") {
				alert("Opci\xf3n seleccionada no disponible");
			}
          //Split the document
			returnElements = textToSplit.split("||");
 
          //Process each of the elements 	
			for (var i = 0; i < returnElements.length; i++) {
				valueLabelPair = returnElements[i].split(";");
				document.getElementById(listaDestinoVar).options[i] = new Option(valueLabelPair[0], valueLabelPair[1]);
			}
		}
	}
}

