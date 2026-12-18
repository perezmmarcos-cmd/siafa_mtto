
/*
*   apertura.js
*   Description: Javascript for manipulating objects over JSP on Apertura module 
*
*/
validarMayoriaDeEdad = function (fechaNacimiento, fechaHoy) {
	var edad = getEdad(fechaNacimiento, fechaHoy);
	return (edad >= 18);
};
getEdad = function (nFech, strFech) {
	var date = nFech.split("/");//fecha nacio
	var iniWrk = strFech.split("/");
	var edad = iniWrk[2] - date[2] - 1;
	if (iniWrk[1] < date[1]) {
		return edad;
	}
	if (iniWrk[1] > date[1]) {
		return edad + 1;
	}
	if (iniWrk[0] < date[0]) {
		return edad;
	}
	return edad + 1;
};
