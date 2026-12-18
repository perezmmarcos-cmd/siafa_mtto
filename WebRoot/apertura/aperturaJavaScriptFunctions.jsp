<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/niveles.js'></script>
	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'></script>
	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/apertura.js'></script>
	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/domicilios.js'></script>
	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
	<script language="javascript">
	
	function calcularCurp(nombre, paterno, materno,nombrefecha, sexo, entidad, combo){
		catalogos.calcCurp(nombre, paterno, materno,nombrefecha, sexo, entidad ,
			function(data){ 
				dwr.util.setValue(combo,data);
			}
		);
	}
	
	function calcularRFC(nombre, paterno, materno, fechaNaciimento, combo) {
		//Todos llenos
		if (nombre != "" && paterno != "" && materno !=""  && fechaNaciimento != "" ) {
			catalogos.calcRFC(nombre, paterno, materno, fechaNaciimento,
				function(data) {
					dwr.util.setValue(combo,data);
				}
			);
			//paterno vacio
		} else if (nombre != "" && paterno == "" && materno != "" && fechaNaciimento != "" ) {
			catalogos.calcRFC(nombre, " ", materno, fechaNaciimento,
				function(data) { 
					dwr.util.setValue(combo,data);
				}
			);
			//materno vacio
		} else if (nombre != "" && paterno != "" &&  materno == "" && fechaNaciimento != "" ) {
			catalogos.calcRFC(nombre, paterno, " ", fechaNaciimento,
				function(data) {
					dwr.util.setValue(combo,data);
				}
			);
		} else {
		    dwr.util.setValue(combo,'');
		}
	}
	
	function fill(dwrs,target) {
		if (dwrs != null && typeof dwrs == 'object') {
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
	
		function fillClaveDescripcionSelectAll(dwrs,comboTest) {
		if (dwrs != null && typeof dwrs == 'object')
		{
			dwr.util.removeAllOptions(comboTest.id);
			dwr.util.addOptions(comboTest.id, dwrs, 
			function(dwrs)
			{
			  	var anOption = document.createElement("OPTION") 
				anOption.text = dwrs.descripcion; 
				anOption.value = dwrs.clave;
				comboTest.options.add(anOption);
			});
		}
	}
	
	function fillClaveDescripcionSelect(dwrs,target) {
		if (dwrs != null && typeof dwrs == 'object')
		{
			dwr.util.removeAllOptions(target);
						
			
			var selectOption = document.createElement("OPTION")
			selectOption.text = '---- Selecccionar ----'; 
			selectOption.value = '';						
			var comboTarget = document.getElementById(target);
			comboTarget.options.add(selectOption);
			
			
			dwr.util.addOptions(target, dwrs, 
			function(dwrs)
			{
			  	var anOption = document.createElement("OPTION") 
				var comboTest = document.getElementById(target);
				anOption.text = dwrs.descripcion; 
				anOption.value = dwrs.clave;
				comboTest.options.add(anOption);
			});
		}
	}
	
	

	
	function jsInitWeb(pagWeb)
	{	
		if(pagWeb.value == "")
		  return;
		urlData = pagWeb.value;
		pagWeb.value = "http://" + pagWeb.value
		if(pagWeb.value == "" ||!validarURL(pagWeb))
		{
			pagWeb.focus();
		}
		pagWeb.value = urlData;
		   
	}
		
	function jsNiveles(op,target,txtDatos)
	{
		if(op == "" || op == -1)
			return;
		if(target == 'cboNivel2')
		{
			niveles.getNv2(op.value,function(dwrs){fill(dwrs,target)});
			dwr.util.removeAllOptions('cboNivel3');
			dwr.util.removeAllOptions('cboNivel4');
			dwr.util.removeAllOptions('');
			dwr.util.setValue(txtDatos,'');
			
		}
	  	
		if(target == 'cboNivel3')
		{
	  		niveles.getNv3(op.value,function(dwrs){fill(dwrs,target)});
			dwr.util.removeAllOptions('cboNivel4');
			dwr.util.removeAllOptions('');
			dwr.util.setValue(txtDatos,'');
		}
		if(target == 'cboNivel4')
		{
	  		niveles.getNv4(op.value,function(dwrs){fill(dwrs,target)});
			dwr.util.removeAllOptions('');
			dwr.util.setValue(txtDatos,'');
		}
		if(target == '')
	  		niveles.getNv5(op.value,function(dwrs){fill(dwrs,target)});
	  	var comboTest = document.getElementById('cboNivel3');
	  
	  	if(comboTest.value != "" && comboTest.options.length > 0)
	  	{	
	  		dwr.util.setValue(txtDatos,comboTest.options[comboTest.selectedIndex].text);
	  	}
	}	
	
	function  validarPunto(txt){
		var cadena; 
		cadena = txt.value;
		
		var uno = cadena.substring(0,1);
		var dos = cadena.substring(0,2);
		var tres = cadena.substring(0,3);
		var cuatro = cadena.substring(0,4);
		var cinco = cadena.substring(0,5);
		var seis = cadena.substring(0,6);
		var siete = cadena.substring(0,7);
		var ocho = cadena.substring(0,8);
		var nueve = cadena.substring(0,9);
		var diez = cadena.substring(0,10);
		
		if(diez==".........."){
		cadena=cadena.substring(10,cadena.length)
		txt.value=cadena;
		}
		else if(nueve=="........."){
		cadena=cadena.substring(9,cadena.length)
		txt.value=cadena;
		}
		else if(ocho=="........"){
		cadena=cadena.substring(8,cadena.length)
		txt.value=cadena;
		}
		else if(siete=="......."){
		cadena=cadena.substring(7,cadena.length)
		txt.value=cadena;
		}
		else if(seis=="......"){
		cadena=cadena.substring(6,cadena.length)
		txt.value=cadena;
		}
		else if(cinco=="....."){
		cadena=cadena.substring(5,cadena.length)
		txt.value=cadena;
		}
		else if(cuatro=="...."){
		cadena=cadena.substring(4,cadena.length)
		txt.value=cadena;
		}
		else if(tres=="..."){
		cadena=cadena.substring(3,cadena.length)
		txt.value=cadena;
		}
		else if(dos==".."){
		cadena=cadena.substring(2,cadena.length)
		txt.value=cadena;
		}else if(uno=="."){
		cadena=cadena.substring(1,cadena.length)
		txt.value = cadena;
		}
		else{}
		quitarArticulos(txt);
	}// fin de metodo
		
	
	function quitarArticulos(txt) {
		
		var cade2;
		
		var cade = txt.value; 
		cade = cade.substring(0,3);
		
		if(cade == "CP.") {
			alert("No puedes ingresar este articulo:" + cade)
			cade2 = txt.value.substring(4,txt.value.size);  
			txt.value = cade2;
		}
		
		var cadenaArticulo2;
		var cadenaArticulo = txt.value;
		cadenaArticulo = cadenaArticulo.substring(0,4);
		
		if(cadenaArticulo == "ING.") {
			alert("No puedes ingresar este articulo:" + cadenaArticulo);
			cadenaArticulo2 = txt.value.substring(5,txt.value.size); 
			txt.value = cadenaArticulo2;
		}
		
		if(cadenaArticulo == "DOC.") {
			alert("No puedes ingresar este articulo:" + cadenaArticulo);
			cadenaArticulo2 = txt.value.substring(5,txt.value.size); 
			txt.value = cadenaArticulo2;
		}
		
		if(cadenaArticulo == "ARQ.") {
			alert("No puedes ingresar este articulo:" + cadenaArticulo);
			cadenaArticulo2 = txt.value.substring(5,txt.value.size); 
			txt.value = cadenaArticulo2;
		}
		
		if(cadenaArticulo == "LIC.") {
			alert("No puedes ingresar este articulo:" + cadenaArticulo);
			cadenaArticulo2 = txt.value.substring(5,txt.value.size);  
			txt.value = cadenaArticulo2;
		}
	}
		
	function dobleEspacio(txt) {
		var retorno;
		retorno = txt.value.replace(/[" "]+/g, " "); 
		txt.value=retorno;
	}
		
	function jsValidarAnios(theElement) {
	  var s = theElement.value;
	  var anios = 0;
	  if (s.length > 0 ) {
	    if (s * 1 == 0) {
	      alert('Debe Ingresar Un Número Mayor a 0');
	      theElement.value="";
	      theElement.focus();
	      return true;
	    }
	    else{
	      theElement.value = Number(s);
	    }
	  }
	}

	// Valida la tecla oprimida y si es Enter, lanza el evento click del boton indicado
	function jsValidaEnter(boton) {
		if(window.event.keyCode == 13) { 
			 document.getElementById(boton).click();
		}
	}
	
	function jsValidarCargo(cboCargoPublico,cargoPublico){			
		
		if(cboCargoPublico.value == 'S' ){
	    	cargoPublico.disabled = false;
	    } else if(cboCargoPublico.value == 'N' ){ 
	        cargoPublico.disabled = true;
	        cargoPublico.value="";
	    }
	}
	
	function jsValidarCodigoPostal(tagCp, cboEstado, cboCiudad, cboColonia) {
		if (tagCp.value != '') {
			if (jsValidarLongitudCP(tagCp)) {
				domicilios.isCodigoPostal(tagCp.value,
					function(data) {
						if (data) {
							catalogos.mkEdo(tagCp.value,function(dwrs){fill(dwrs, cboEstado.id)});
							catalogos.mkCd(tagCp.value, function(dwrs){fill(dwrs, cboCiudad.id)});
							catalogos.mkCol(tagCp.value, function(dwrs){fill(dwrs, cboColonia.id)});
						} else {
							tagCp.value = "";
							alert('No existe el Codigo Postal');
						}
					}); 
			} else {
				tagCp.value = "";
		    	alert("Verifique: Codigo postal - Longitud Incorrecta")
			}
		}
	}
	
	function jsValidaDependientes(theElement){
		var s = theElement.value;
		if (s.length == 0 ) return true;
		if (s=='0') {
			alert('Debe Ingresar Un Número Mayor a 0');
			theElement.value="";
			theElement.focus();
			return true;
		}
	}
	
	function validarFechaActual(txtFec){
       	var inicio = txtFec.value.substring(6,10) + "/" + txtFec.value.substring(3,5) + "/" + txtFec.value.substring(0,2);
 			var dFechaHoy = new Date();
 			var dFecha = new Date(inicio);
		if(dFecha > dFechaHoy) {
			txtFec.value="";
			alert("No puede ingresar una fecha mayor a la de hoy");
			return false;
		}
		return true;
	}
	
	function jsValidarLongitudCP(tagCp){
		var CP =  tagCp.value;
	  	CP =  new String (CP);
	  	CP = trim(CP);
	  	return (CP.length == 5);
	}
	
	function jsValidarImporteMayorACero(pstrCampos, pfrmForma){
		var intCampos = pfrmForma.elements.length;
		var elementos = pfrmForma.elements;
		if (pstrCampos.length != 0) {
		  	var strSeparada = pstrCampos.split(',');
		    for(j = 0; j < strSeparada.length; j++) {
		    	for (var i = 0; i < intCampos; i++) {
			        var nombreElemento = elementos[i].name;			        
			        if (strTrim(strSeparada[j]) == nombreElemento) {
					  	if (elementos[i].type == 'text' || elementos[i].type == 'textarea') {
					       if (strQuitaComas(strTrim(elementos[i].value)) == '0.00') {
			         		  alert('El Importe Debe Ser Mayor a 0')
					          elementos[i].focus();
					          return false;
					        }
					    }
					}
				}
			}		
		}
		return true;
	}
	
	
	/**
		@deprecated
		Utilizar jsValidarRequeridosDes(pstrCampos, pstrDescripcion, pfrmForma) en su lugar.
	**/
	function jsValidarRequeridos(pstrCampos, pfrmForma){
		var intCampos = pfrmForma.elements.length;
		var elementos = pfrmForma.elements;
		if (pstrCampos.length != 0) {
		  	var strSeparada = pstrCampos.split(',');
		    for(j = 0; j < strSeparada.length; j++) {
		    	for (var i = 0; i < intCampos; i++) {		    		
			        var nombreElemento = elementos[i].name;
			        if (strTrim(strSeparada[j]) == nombreElemento) {
					  	if (elementos[i].type == 'text' || elementos[i].type == 'textarea' || elementos[i].type == 'password') {			  		
					       if (strTrim(elementos[i].value) == '') {
			         		  alert('Campo requerido');
					          elementos[i].focus();
					          return false;
					        }
					    } else if(elementos[i].type == 'select-one') {					    	
				            if (elementos[i].selectedIndex <= 0 &&  (elementos[i].value <= 0 || elementos[i].value == '' || elementos[i].value == 'null')) {
				              alert("Campo requerido");
				              elementos[i].focus();
				              return false;
				            }
				        } else if (elementos[i].type == 'select-multiple'){
				        	if (elementos[i].options.length <= 0 ) {
				              alert("Campo requerido");
				              elementos[i].focus();
				              return false;
				            }
				        }
				        else if (elementos[i].type == 'checkbox') {
				            if (elementos[i].checked == false) {
				              alert("Campo requerido");
				              elementos[i].focus();
				              return false;
				            }
				        }
					}
				}
			}		
		}
		return true;
	}
	
	function jsValidarRequeridosUno(pstrCampos, pfrmForma){
		var intCampos = pfrmForma.elements.length;
		var elementos = pfrmForma.elements;
		var ban = true;
		if (pstrCampos.length != 0) {
		  	var strSeparada = pstrCampos.split(',');
		    for(j = 0; j < strSeparada.length; j++) {
		    	for (var i = 0; i < intCampos; i++) {		    		
			        var nombreElemento = elementos[i].name;
			        if (strTrim(strSeparada[j]) == nombreElemento) {
					  	if (elementos[i].type == 'text' || elementos[i].type == 'textarea' || elementos[i].type == 'password') {			  		
					       if (strTrim(elementos[i].value) != '') {
					    	   ban =  false;
					        }
					    } else if(elementos[i].type == 'select-one') {					    	
				            if (elementos[i].selectedIndex > 0 ||  (elementos[i].value > 0 && elementos[i].value != '' && elementos[i].value != 'null')) {
				            	ban =  false;
				            }
				        } else if (elementos[i].type == 'select-multiple'){
				        	if (elementos[i].options.length > 0 ) {
				        		ban = false;
				            }
				        }
				        else if (elementos[i].type == 'checkbox') {
				            if (elementos[i].checked != false) {				             
				        		ban = false;
				        	}
				        }
					}
				}
			}		
		    
		    if (ban == true) {
		    	 alert("Se requiere la captura de almenos un campo para proceder");
		    	 return false;
		    }
		}
		return true;
	}
	
	/**
	Se incluye variante para describir el campo que falta.
	**/
	function jsValidarRequeridosDes(pstrCampos, pstrDescripcion, pfrmForma) {
		var intCampos = pfrmForma.elements.length;
		var elementos = pfrmForma.elements;
		if (pstrCampos.length != 0) {
		  	var strSeparada = pstrCampos.split(',');
		  	var strDesSeparada = pstrDescripcion.split(',');
		    for(j = 0; j < strSeparada.length; j++) {
		    	for (var i = 0; i < intCampos; i++) {
			        var nombreElemento = elementos[i].name;			        
			        if (strTrim(strSeparada[j]) == nombreElemento) {
					  	if (elementos[i].type == 'text' || elementos[i].type == 'textarea' || elementos[i].type == 'password') {			  		
					       if (strTrim(elementos[i].value) == '') {
			         		  alert('Campo requerido ('+strDesSeparada[j]+')');
			         		  try{
					          	elementos[i].focus();
					          }catch(err){};
					          return false;
					        }
					    } else if(elementos[i].type == 'select-one') {					    					            
				            if (elementos[i].selectedIndex <= 0 &&  (elementos[i].value <= 0 || elementos[i].value == '' || elementos[i].value == 'null')) {	
				              alert('Campo requerido('+strDesSeparada[j]+')');
				              try{
				              	elementos[i].focus();
				              }catch(err){};
				              return false;
				            }
				        }
				        else if (elementos[i].type == 'checkbox') {
				            if (elementos[i].checked == false) {
				              alert('Campo requerido('+strDesSeparada[j]+')');
				              try{
				              	elementos[i].focus();
				              }catch(err){};
				              return false;
				            }
				        }
					}
				}
			}		
		}
		return true;
	}
	
	function jsValidarMayoriaDeEdad(fechaNacimiento, fechaHoy) {
		var edad = getEdad(fechaNacimiento, fechaHoy);
		return (edad >= 18);
	}
	
	function jsValidarMayoriaDeEdad2(fechaNacimiento) {
		var edad = getEdad2(fechaNacimiento);
		return (edad >= 18);
	}
	
	function jsVerificaLugarNacimiento(clave, cboNacionalidad) {
		if(clave != "" && clave != -1) {
	    	catalogos.mkNacio(clave, 
	    		function(dwrs) {
	    			fill(dwrs,cboNacionalidad)
	    		}
	    	);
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
	
	
	function getEdad2(nFech) {
		var date = nFech.split("/");//fecha nacio
		var today = new Date();
		var dd = today.getDate();
		var mm = today.getMonth()+1; //January is 0!
		var yyyy = today.getFullYear();
				
		
		var edad = yyyy - date[2] - 1;
		
		if (yyyy < date[1]) {
			return edad;
		}
		if (mm > date[1]) {
			return edad + 1;
		}
		if (dd < date[0]) {
			return edad;
		}
		return edad + 1;
	}
	
	function getEdad(nFech, strFech) {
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
	}
	
	function trim(s) {
    	return s.replace( /^\s*/, "" ).replace( /\s*$/, "" );
  	}
	
	function jsValidaAnios(theElement){
		var s = theElement.value;
		if (s.length == 0 ) return true;
		if (s=='0') {
			alert('Debe Ingresar Un Número Mayor a 0');
			theElement.value="";
			theElement.focus();
			return true;
		}
	}  	
	</script>
