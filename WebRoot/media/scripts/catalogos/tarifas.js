
var catalogActions = new Array();
catalogActions["catalogoTarifa"] = "/catalogoTarifas.do";
catalogActions["crearTarifa"] = "/catalogoTarifasNuevo.do";
catalogActions["consultarTarifa"] = "/catalogoTarifasConsulta.do";
catalogActions["condicionTarifa"] = "/catalogoTarifasNuevaCondicion.do";
var req;
var which;
function limpiarTarifa() {
	document.getElementById("cveTarifa").value = "";
	document.getElementById("nombre").value = "";
	document.getElementById("fechaFinVigencia").value = "";
	document.getElementById("fechaInicioVigencia").value = "";
	setAction("catalogoTarifa");
	document.forms[0].submit();
}
function crearTarifa() {
	var numCondiciones = document.getElementById("sizeListCondiciones");
	if (numCondiciones != null) {
		limpiarTarifa();
	} else {
		if (validateTarifa()) {
			setAction("crearTarifa");
			document.forms[0].submit();
		}
	}
}
function consultarTarifa() {
	if (validateConsultaTarifa()) {
		setAction("consultarTarifa");
		document.forms[0].submit();
	}
}
function agregarCondicion() {
	if (validateCondicion()) {
		setAction("condicionTarifa");
		document.forms[0].submit();
	}
}
function validateConsultaTarifa() {
	var cveTarifa = document.getElementById("cveTarifa");
	var nombre = document.getElementById("nombre");
	var fechaFinVigencia = document.getElementById("fechaFinVigencia");
	var fechaInicioVigencia = document.getElementById("fechaInicioVigencia");
	if (!validateField(cveTarifa) && !validateField(nombre) && !validateField(fechaInicioVigencia) && !validateField(fechaFinVigencia)) {
		return false;
	}
	return true;
}
function validateTarifa() {
	var cveTarifa = document.getElementById("cveTarifa");
	var nombre = document.getElementById("nombre");
	var fechaFinVigencia = document.getElementById("fechaFinVigencia");
	var fechaInicioVigencia = document.getElementById("fechaInicioVigencia");
	if (!validateField(cveTarifa)) {
		return false;
	}
	if (!validateField(nombre)) {
		return false;
	}
	if (!validateField(fechaInicioVigencia)) {
		return false;
	}
	if (!validateField(fechaFinVigencia)) {
		return false;
	}
	return true;
}
function validateCondicion() {
	var plazoInicial = document.getElementById("plazoInicial");
	var plazoFinal = document.getElementById("plazoFinal");
	var tasaBase = document.getElementById("tasaBase");
	var sobreTasa = document.getElementById("sobreTasa");
	var enganche = document.getElementById("enganche");
	var comisionPrescriptor = document.getElementById("comisionPrescriptor");
	var comisionApertura = document.getElementById("comisionApertura");
	
// plazoInicial
	if (!validateField(plazoInicial) || !validarDoubleField(plazoInicial)) {
		return false;
	}
// plazoFinal
	if (!validateField(plazoFinal) || !validarDoubleField(plazoFinal)) {
		return false;
	}
// tasaBase
	if (!validateField(tasaBase) || !validarDoubleField(tasaBase)) {
		return false;
	}
// sobreTasa
	if (!validateField(sobreTasa) || !validarDoubleField(sobreTasa)) {
		return false;
	}
// enganche
	if (!validateField(enganche) || !validarDoubleField(enganche)) {
		return false;
	}
// comisionPrescriptor
	if (!validateField(comisionPrescriptor) || !validarDoubleField(comisionPrescriptor)) {
		return false;
	}
// comisionApertura
	if (!validateField(comisionApertura) || !validarDoubleField(comisionApertura)) {
		return false;
	}	
	// Validar Rango de Plazo
	if (!validarRangoNuevaCondicion(plazoInicial, plazoFinal)) {
		return false;
	}
	return true;
}
function validarRangoNuevaCondicion(pInicial, pFinal) {
	var Ci = parseInt(pInicial.value);
	var Cf = parseInt(pFinal.value);
	if (Ci >= Cf) {
		alert("Plazo inicial debe ser menor que plazo final");
		return false;
	}
	var numCondiciones = document.getElementById("sizeListCondiciones").value;
	for (var i = 0; i < numCondiciones; i++) {
		var Pi = parseInt(document.getElementById("plazoInicial" + i).value);
		var Pf = parseInt(document.getElementById("plazoFinal" + i).value);
		if (Ci > Pf || Cf < Pi) {
			continue;
		} else {
			alert("Rango de nueva condici\xf3n incorrecto");
			return false;
		}
	}
	return true;
}

  function requestToServer(url) {

  var i=0;

  // Valida dirección no vacia 
     if (url != "") 
        {
  // Determina el tipo de navegador para instanciar el componente XMLHttpRequest
	     if (window.ActiveXObject) // Si el Navegador es Internet Explorer
	        { 
	          req = new ActiveXObject("Msxml2.XMLHTTP");
	          if (req)
	             {
	              req.onreadystatechange = processStateChange;
	              req.open("GET", url, true);
	              req.send();
	             }
	         }    
	      else 
		     if (window.XMLHttpRequest) // Otros Navegadores  
		         { 
		          req = new XMLHttpRequest();
		          req.onreadystatechange = processStateChange;
		          try {
		              req.open("GET", url, true);
		              } 
		          catch (e) 
		              {
		              alert(e);
		              }
		          req.send(null);
		         } 
          }
}

function processStateChange() {
		 alert(req.status);
         alert(req.readyState);
      if (req.readyState == 4) // Verifica la respuesta del objeto
         { 
          if (req.status == 200) // Respuesta correcta dela servidor 
             { 
              alert(req.responseText);
             }
         }
}