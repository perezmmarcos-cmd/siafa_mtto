
/*
 * Defines actions for catalogs.
 */
var contextPath;
/**   Funciones Utileria **/
function validarNuloVacio(str) {
	if (str == null || str == "") {
		return false;
	} else {
		return true;
	}
}
function validarDoubleOnBlur(obj) {
	var str = obj.value;
	if (validarNuloVacio(str)) {
		if (!validarDouble(str)) {
			alert("Formato incorrecto");
			obj.focus();
		}
	}
}
function validarIntegerOnBlur(obj) {
	var str = obj.value;
	if (validarNuloVacio(str)) {
		if (!validarInteger(str)) {
			alert("Formato incorrecto debe ser entero");
			obj.focus();
		}
	}
}
function validarDouble(str) {
	var regexp = new RegExp("[-+]?([0-9]*\\.)?[0-9]+");
	if (regexp.test(str)) {
		return true;
	} else {
		return false;
	}
}
function validarInteger(str) {
	var regexp = new RegExp("[0-9]+");
	if (regexp.test(str)) {
		return true;
	} else {
		return false;
	}
}
function validarDoubleField(obj) {
	var str = obj.value;
	if (!validarDouble(str)) {
		alert("Formato incorrecto");
		return false;
	}
	return true;
}
function validateField(obj) {
	var str = obj.value;
	if (!validarNuloVacio(str)) {
		obj.focus();
		return false;
	}
	return true;
}
function validateIntegerField(obj) {
	var str = obj.value;
	if (!validarInteger(str)) {
		alert("Formato incorrecto debe ser entero");
		return false;
	}
	return true;
}
function deleteOptions(fromID) {
	for (var x = document.getElementById(fromID).options.length - 1; x >= 0; x--) {
		if (document.getElementById(fromID).options[x].selected == true) {
			deleteOption(fromID, x);
		}
	}
}
function moveOption(fromID, toID, idx) {
	if (isNaN(parseInt(idx))) {
		var i = document.getElementById(fromID).selectedIndex;
	} else {
		var i = idx;
	}
	var o = document.getElementById(fromID).options[i];
//alert("moviendo:"+o.text+":"+o.value);
	var theOpt = new Option(o.text, o.value, false, false);
	document.getElementById(toID).options[document.getElementById(toID).options.length] = theOpt;
	document.getElementById(fromID).options[i] = null;
}
function deleteOption(fromID, idx) {
	if (isNaN(parseInt(idx))) {
		var i = document.getElementById(fromID).selectedIndex;
	} else {
		var i = idx;
	}
	document.getElementById(fromID).options[i] = null;
}
function setAction(value) {
	document.forms[0].action = getContextPath() + catalogActions[value];
}
/*
 * setter method for property contextPath
 */
function setContextPath(value) {
	contextPath = value;
}
/*
 * getter method for property contextPath
 */
function getContextPath() {
	return contextPath;
}
function upperCase(obj) {
	var str = obj.value;
	str = str.toUpperCase();
	obj.value = str;
}
function setErrors(error) {
	if (error != null && error != "" && error != "null") {
		alert(error);
	}
}

