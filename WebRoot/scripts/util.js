// Title: Utilerias
// Autor: Hildebrando
// Fecha: Junio de 2003
//

	function jsRequeridoAlMenosUno(pstrCampos, pfrmForma) {
		
		var intCampos = pfrmForma.elements.length;
		var elementos = pfrmForma.elements;
		
		if (pstrCampos.length != 0) {
		  	var strSeparada = pstrCampos.split(',');
		    for(j = 0; j < strSeparada.length; j++) {
		    	for (var i = 0; i < intCampos; i++) {		    		
			        var nombreElemento = elementos[i].name;
			        if (strTrim(strSeparada[j]) == nombreElemento) {
					  	if (elementos[i].type == 'text' || elementos[i].type == 'textarea' || elementos[i].type == 'password') {			  		
					       if (strTrim(elementos[i].value) != '') {			         		  
					          return true;
					        }
					    } else if(elementos[i].type == 'select-one') {		
				            if (elementos[i].selectedIndex > 0 ||  (elementos[i].value > 0 && elementos[i].value != '' && elementos[i].value != 'null')) {
				              return true;
				            }
				        } else if (elementos[i].type == 'select-multiple') {
				        	if (elementos[i].options.length > 0 ) {
				        	  return true;
				            }
				        }
				        else if (elementos[i].type == 'checkbox') {
				            if (elementos[i].checked != false) {
				             return true;
				            }
				        }
					}
				}
			}
		}
		
		return false;
	}
	
	function jsRequeridosTodos(pstrCampos, pfrmForma) {
		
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
					          return false;
					        }
					    } else if(elementos[i].type == 'select-one') {					    	
				            if (elementos[i].selectedIndex <= 0 &&  (elementos[i].value <= 0 || elementos[i].value == '' || elementos[i].value == 'null')) {
				              return false;
				            }
				        } else if (elementos[i].type == 'select-multiple') {
				        	if (elementos[i].options.length > 0 ) {
				        		for (m=0; m < elementos[i].options.length; m++) {
				        			var ban = false;
							    	if (elementos[i].options[m].selected) {
							      		ban = true;
							      		break;
							    	}
							  	}
				        		if (!ban){
				        			return false;	
				        		}
				            }
				        }
				        else if (elementos[i].type == 'checkbox') {
				            if (elementos[i].checked == false) {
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
	 *  Elimina espacios al inicio y al final de la cadena con expresion regular
	 * 
	 * @param {Object} txt
	 */
	function trimEspacios(txt) {
		var retorno;
		retorno = txt.value.replace(/^\s+/g,"");
		retorno = retorno.replace(/\s+$/g,"");
		txt.value = retorno;
	}
	
	/** 
	 *  Elimina doble espacio con expresion regular
	 * @param {Object} txt
	 */
	function dobleEspacio(txt) {
		var retorno;
		retorno = txt.value.replace(/[" "]+/g, " "); 
		txt.value = retorno;
	}

	/**
	 * rellenar el combo del parametro con la lista data.
	 * @param {Object} cbo
	 * @param {Object} data
	 */
	function jsFitCombo(cbo,data)
	{
		if (data != null && typeof data == 'object')
			{	
				dwr.util.addOptions(cbo, data, function(dwrs){
				  	var anOption = document.createElement("OPTION") 
					anOption.text = dwrs.nombre; 
					anOption.value = dwrs.valor;
					cbo.options.add(anOption);
				});
			}
	}

//posiciona el combo o lista en un registro a traves de su clave
function posicionaCombo(objCombo,strClave) {
    var i;
    if(strClave == "" )
        return;

    for (i=0; i < objCombo.options.length; i++) {
        if (objCombo.options(i).value == strClave) {
            objCombo.options(i).selected = true;
            break;
        }
    }

}
//posiciona el combo o lista en un registro a traves de su clave y su propiedad
function posicionaComboWS(objCombo,strPropiedad,strClave) {
    var i;
    if(strClave == "" )
        return;
    strPropiedad = strPropiedad.toString();
    for (i=0; i < objCombo.options.length; i++) {
        if (eval("objCombo.options[i]."+strPropiedad) == strClave) {
            objCombo.options[i].selected = true;
            break;
        }
    }

}

	function primLet(palabra)
	{
		var pal=palabra.toUpperCase();
		return pal.charAt(0);
	}

	function primCons(palabra)
	{
		var cons="BCDFGHJKLMN�PQRSTVWXYZ";
		var bandera='';
		var pal=palabra.toUpperCase();
		for(i=0;i<pal.length;i++)
			for(j=0;j<cons.length; j++)
			{
				//alert('palabra'+palabra+' '+pal.charAt(i)+'-'+cons.charAt(j));
				if(pal.charAt(i)==cons.charAt(j))
				{
					//alert('encontrado'+pal.charAt(i));
					return pal.charAt(i);
					bandera=pal.charAt(i);
					break;
				}
			}
		if(bandera!='')
			return bandera;
		else
			return "";
	}
	function segCons(palabra)
	{
		var cons="BCDFGHJKLMN�PQRSTVWXYZ";
		var pal=palabra.toUpperCase();
		for(i=1;i<pal.length;i++)
			for(j=0;j<cons.length; j++)
				if(pal.charAt(i)==cons.charAt(j))
					return pal.charAt(i);
		 return "";
	}


	function segVoc(palabra)
	{
		var voc="AEIOU�����";
		var pal=palabra.toUpperCase();
		for(i=1;i<pal.length;i++)
			for(j=0;j<voc.length; j++)
				if(pal.charAt(i)==voc.charAt(j))
					return pal.charAt(i);
		 return "";
	}

	function primVoc(palabra)
	{
		var pal=palabra.toUpperCase();
		var voc="AEIOU�����";
		for(i=0;i<pal.length;i++)
			for(j=0;j<voc.length; j++)
				if(pal.charAt(i)==voc.charAt(j))
					return pal.charAt(i);
		return "";
	}

function quitaAcentos(palabra)
{
	palabra=palabra.toUpperCase();
	var i=0;

	for(i=0; i<palabra.length;i++) {
		if(palabra.charAt(i)=='�')
			palabra.charAt(i)='A';
		else if(palabra.charAt(i)=='�')
			palabra.charAt(i)='E';
		else if(palabra.charAt(i)=='�')
			palabra.charAt(i)='I';
		else if(palabra.charAt(i)=='�')
			palabra.charAt(i)='O';
		else if(palabra.charAt(i)=='�')
			palabra.charAt(i)='U';
	}
	return palabra;
}

function nomCve(ApellidoP,ApellidoM,Nombre)
	{
	   	var Arrpalobsc = "|CACA|PUTO|PITO|CULO|PENE|CO�O|";
          	var Apat=ApellidoP.value
          	var Amat=ApellidoP.value
          	var Nom=Nombre.value
		var strRFC="";
                if (Apat.length>1&&Apat.length>0&&Nom.length>0)
                {
			strRFC=primLet(ApellidoP.value);
			strRFC+=segVoc(ApellidoP.value);
			strRFC+=primLet(ApellidoM.value);
                        arrtemp = strRFC + primLet(Nombre.value)
			intPos = Arrpalobsc.indexOf(arrtemp);
                        if (intPos==-1)
				strRFC+=primLet(Nombre.value);
                        else
                        	strRFC+="X";
                        }
		if (strRFC.length==4)
                	return strRFC;
              	else
                	return "";
	}



//click derecho de combos o listas
function cmb_onClickDerecho(objCombo,clave,clavePadre,descripcion,table,filtro,fechaInicio,fechaFin,Titulo,NombreCombo,strUrl,claveOrigen) {
    var strItemSelec;
    var Url=strUrl;
    var strRuta;
    var strWindow;
    var strParametros;
    if (window.event.button == 2 || window.event.button == 0) {
        strItemSelec = "";
        if (objCombo.value != "-1") {
            strItemSelec = objCombo.value;
        }
        strParametros = "ItemSelec=" + strItemSelec + "&clave=" + clave;
        strParametros += "&clavePadre=" + clavePadre + "&descripcion=" + descripcion;
        strParametros += "&table=" + table + "&filtro=" + filtro;
        strParametros += "&fechaInicio=" + fechaInicio + "&fechaFin=" + fechaFin;
        strParametros += "&Titulo=" + Titulo + "&NombreCombo=" + NombreCombo;
        strParametros += "&claveOrigen=" + claveOrigen;
        var p;

        AnchoScreen = screen.width;
        AltoScreen = screen.height;

        Ancho = 600;
        Alto = 350;

        LeftPosition = (AnchoScreen) ? (AnchoScreen-Ancho)/2 : 0;
        TopPosition = (AltoScreen) ? (AltoScreen-Alto)/2 : 0;

        strRuta = Url + "?" + strParametros;
         p = "toolbar=0, location=0, menubar=0, status=1, resizable=0, ";
         p += "top = " + TopPosition + " , left = " + LeftPosition + ", width = " + Ancho +",     height = " + Alto;
        var x = window.open(strRuta,"Catalogos",p,true);
    }
}

//click derecho de combos o listas
function cmb_creaArbol(objCombo,clave,clavePadre,descripcion,table,filtro,fechaInicio,fechaFin,Titulo,NombreCombo,strUrl,claveOrigen) {
    var strItemSelec;
    var Url=strUrl;
    var strRuta;
    var strWindow;
    var strParametros;
    if (window.event.button == 2 || window.event.button == 0) {
        strItemSelec = "";
        if (objCombo.value != "-1") {
            strItemSelec = objCombo.value;
        }
        strParametros = "ItemSelec=" + strItemSelec + "&clave=" + clave;
        strParametros += "&clavePadre=" + clavePadre + "&descripcion=" + descripcion;
        strParametros += "&table=" + table + "&filtro=" + filtro;
        strParametros += "&fechaInicio=" + fechaInicio + "&fechaFin=" + fechaFin;
        strParametros += "&Titulo=" + Titulo + "&NombreCombo=" + NombreCombo;
        strParametros += "&claveOrigen=" + claveOrigen;
        var p;

        AnchoScreen = screen.width;
        AltoScreen = screen.height;

        Ancho = 450;
        Alto = 300;

        LeftPosition = (AnchoScreen) ? (AnchoScreen-Ancho)/2 : 0;
        TopPosition = (AltoScreen) ? (AltoScreen-Alto)/2 : 0;

        strRuta = Url + "?" + strParametros;
        p="";
        p = "toolbar=0, location=0, menubar=0, status=0, resizable=0";
        p += "top = " + TopPosition + " , left = " + LeftPosition + ", width = " + Ancho +",     height = " + Alto;
        var x = window.open(strRuta,"Catalogos",p,true);
    }
}

//regresa si el item seleccionado esta vigente o no esta vigente -para combo o lista-
function ItemVigente(objCombo) {
    var strTexto="";
    var iPos=-1;
    var booRegreso=true;

    strTexto = objCombo.options(objCombo.selectedIndex).text;
    iPos = strTexto.indexOf("*");
    if (iPos >= 0) {
        booRegreso = false;
    }
    return booRegreso;
}

//agrega uno o mas elementos seleccionados de una lista a otra
function Agregar(objFuente,objDestino) {
    var oOption;
    var i;
    var largo;

    largo = objFuente.length;
    for(i=0;i<largo;i++) {
                oOption = document.createElement("OPTION");
                oOption.text= objFuente.options(i).text;
                oOption.value=objFuente.options(i).value;
                objDestino.add(oOption);
    }

}

/**
Descripci�n: Agrega los elementos del combo de fuente a un combo destino
@param objFuente
@param  objDestino
@param  strPropiedad propiedad que deseamos copiar al value del destino
*/
function AgregarWS(objFuente,objDestino,strPropiedad) {
    var oOption;
    var i;
    var largo;
    strPropiedad = strPropiedad.toString();
    largo = objFuente.length;
    for(i=0;i<largo;i++) {
        oOption = document.createElement("OPTION");
        oOption.text= objFuente.options(i).text;
        if(i==0)
            oOption.value=objFuente.options[i].value;
        else
            oOption.value=eval("objFuente.options[i]."+strPropiedad);
        objDestino.add(oOption);
    }

}



 function agrega(cmbOrigen,cmbDestino,filtro) {
    var oOption;
    var i;
    var largo;
    var strText = "";
    largo = cmbDestino.length - 1
    for (i=largo;i>=0;i--)
      cmbDestino.remove(i);

    largo = cmbOrigen.length;
    if (filtro == "vigentes") {
      for(i=0;i<largo;i++) {
        strText = cmbOrigen.options(i).text;
        if (strText.indexOf("*") < 0) {
          oOption = document.createElement("OPTION");
          oOption.text= strText;
          oOption.value=cmbOrigen.options(i).value;
          cmbDestino.add(oOption);
        }
      }
    } else if (filtro == "no vigentes") {
      for(i=0;i<largo;i++) {
        strText = cmbOrigen.options(i).text;
        if (strText.indexOf("*") >=0) {
          oOption = document.createElement("OPTION");
          oOption.text= strText;
          oOption.value=cmbOrigen.options(i).value;
          cmbDestino.add(oOption);
        }
      }
    } else { //todos
      for(i=0;i<largo;i++) {
        oOption = document.createElement("OPTION");
        oOption.text= cmbOrigen.options(i).text;
        oOption.value=cmbOrigen.options(i).value;
        cmbDestino.add(oOption);
      }
    }
  }

  function posiciona(cmbOrigen,objCombo,strClave) {
    var i;
    var regreso = false;

    if ((strClave != "-1") && (strClave != "")) {
      for (i=0; i < objCombo.options.length; i++) {
        if (objCombo.options(i).value == strClave) {
          objCombo.options(i).selected = true;
          regreso = true;
          break;
        }
      }
    }
    if (regreso == false) { //si no esta en la lista, lo agregamos
      for (i=0; i < cmbOrigen.options.length; i++) {
        if (cmbOrigen.options(i).value == strClave) {
          oOption = document.createElement("OPTION");
          oOption.text= cmbOrigen.options(i).text;
          oOption.value=cmbOrigen.options(i).value;
          objCombo.add(oOption);

          objCombo.options((objCombo.options.length-1)).selected = true;
          regreso = true;
          break;
        }
      }
    }
    return regreso;
  }


//quita uno o mas elementos seleccionados de una lista
function Quitar(objDestino) {
    var i;
    var largo;

    largo = objDestino.length - 1
    for (i=largo;i>=0;i--) {
        if (objDestino.options(i).selected == true) {
            objDestino.remove(i);

        }
    }
}

//quita todos los elementos de la lista
function QuitarTodos(objDestino) {
    var i;
    var largo;

    largo = objDestino.length - 1
    for (i=largo;i>=0;i--) {
            objDestino.remove(i);
    }
}



//verifica si un item dado existe en una lista
function Existe(objDestino,valor) {
    var i;
    var largo;
    var bBandera=false;

    largo = objDestino.length;
    for(i=0;i<largo;i++) {
        if (objDestino.options(i).value == valor) {
            bBandera = true;
            break;
        }
    }
    objDestino.selectedIndex = -1;
    return bBandera;
}

//habilita o deshabilita un text box de html
function Habilitatexto(obj,valor) {
 if (valor == true) {
   obj.readOnly = false;
   obj.style.backgroundColor = "";
 } else {
   obj.readOnly = true;
   obj.style.backgroundColor = "#DCDCDC";
 }
}

function Habilitacombo(obj,valor) {
 if (valor == true) {
   obj.disabled = false;
   obj.style.backgroundColor = "";
 } else {
   obj.disabled = true;
   obj.style.backgroundColor = "";
 }
}

function comboVisible(obj,valor) {
   obj.style.visibility  = valor;
   if (valor == 'hidden'){
   		obj.style.display = 'none'; 
   } else if (valor == 'visible'){
	   obj.style.display = 'block';
   }
}

//
/* Descripci�n: La funci�n buscaCadena busca una cadena dentro de otra separada por comas
   @param String strMenor "cadena a buscar"
   @param String strMayor "cadena en la cual se va a buscar"
   @return bool          "Regresa true si la encuentra" */

function buscaCadena(strMenor,strMayor){
    var strSeparada = strMayor.split(',');
    for(j=0;j < strSeparada.length; j++)
    {
        if(strSeparada[j]==strMenor)
            return true;
    }
return false;
}


/* Descripci�n: La funci�n strTrimRight elimina los espacios que se encuentren al final de la cadena
   @param String pstrCadena "cadena con la que se va a trabajar"
   @return String           "Cadena sin espacios al final" */
function strTrimRight( pstrCadena ) {
   var resultStr = "";
   var i = 0;

   // Retorna inmediatamente si un valor inv�lido es pasado
   if (pstrCadena+"" == "undefined" || pstrCadena == null)
      return null;

   // Convierte el argumento a string
   pstrCadena += "";
   if( pstrCadena.length == 0 )
      resultStr = "";
   else {
      // Barre los caracteres del string
      i = pstrCadena.length - 1;
      while ((i >= 0) && (pstrCadena.charAt(i) == " "))
         i--;
      resultStr = pstrCadena.substring(0, i + 1);
   }
   return resultStr;
}

/* Descripci�n: La funci�n strTrimLeft elimina los espacios que se encuentren al inicio de la cadena
   @param String pstrCadena "cadena con la que se va a trabajar"
   @return String           "Cadena sin espacios al inicio" */
function strTrimLeft( pstrCadena ) {
   var resultStr = "";
   var i = len = 0;

   // Retorna inmediatamente si un valor inv�lido es pasado
   if (pstrCadena+"" == "undefined" || pstrCadena == null)
      return null;

   // Convierte el argumento a string
   pstrCadena += "";
   if (pstrCadena.length == 0)
      resultStr = "";
   else {
     // Barre los caracteres del string
      len = pstrCadena.length;
      while ((i <= len) && (pstrCadena.charAt(i) == " "))
         i++;
      resultStr = pstrCadena.substring(i, len);
   }
   return resultStr;
}


/* Descripci�n: La funci�n strTrimLeft elimina los espacios que se encuentren al inicio y final de la cadena
   @param String pstrCadena "cadena con la que se va a trabajar"
   @return String           "Cadena sin espacios al inicio" */
function strTrim( pstrCadena ){
   return strTrimLeft( strTrimRight( pstrCadena ));
}

/* Descripci�n: La funci�n KeyMayus convierte a mayusculas el oficio capturado
   @param object obj Campo de texto
   @return void */
function keyMayus(obj){
    //FHE 050804
    //Si es la tecla izquierda
    if(window.event.keyCode == 37)return;
    //Si es la tecla derecha
    if(window.event.keyCode == 39)return;
    //Si es la tecla back
    if(window.event.keyCode == 8)return;
    //Si es la tecla supr
    if(window.event.keyCode == 46)return;
    window.event.keyCode = String.fromCharCode(quitaCaracteresLatinos(event.keyCode)).toUpperCase().charCodeAt(0);
}
/* Descripci�n: En base al c�digo unicode que recibe la funci�n regresa el
*				mismo caracter pero sin acentos. En el caso de la �/� regresa
*				el caracter '%'
*	@param keyCode C�digo UNICODE a revisar
*	@return C�digo Unicode del caracter sin acento o del caracter '%' en el caso
*    de la �/�
*/
function quitaCaracteresLatinos(keyCode){
    //�����
    if(keyCode >= 224 && keyCode <= 228)
        return 97;
    //����
    if(keyCode >= 232 && keyCode <= 235)
        return 101;
    //����
    if(keyCode >= 236 && keyCode <= 239)
        return 105;
    //�����
    if(keyCode >= 242 && keyCode <= 246)
        return 111;
    //����
    if(keyCode >= 249 && keyCode <= 252)
        return 117;
    //�����
    if(keyCode >= 192 && keyCode <= 196)
        return 65;
    //����
    if(keyCode >= 200 && keyCode <= 203)
        return 69;
    //����
    if(keyCode >= 204 && keyCode <= 207)
        return 73;
    //�����
    if(keyCode >= 210 && keyCode <= 214)
        return 79;
    //����
    if(keyCode >= 217 && keyCode <= 220)
        return 83;
/*    //��
    if(keyCode == 241 || keyCode == 209)
        return 37;*/
    return keyCode;
}

function ValFechaOnKeyPress(Elem) {
        var kIntroducido;
        window.event.keyCode = String.fromCharCode(event.keyCode).toUpperCase().charCodeAt(0);
        kIntroducido = window.event.keyCode ;

    if (Elem.value.length > 10) {
        return false;
    }
    switch(Elem.value.length) {
        case 0:
            if (!booEsNumero(kIntroducido)) {
                return false;
            }
            break;
        case 1:
            if (!booEsNumero(kIntroducido)) {
                return false;
            }
            break;
        case 2:
            if (kIntroducido != 47) {
                if (booEsNumero(kIntroducido)|| booEsLetra(kIntroducido)) {
                    Elem.value += "/";
                }
            }
            break;
        case 3:
        if (!booEsNumero(kIntroducido)) {
            if (!booEsLetra(kIntroducido)) {
                return false;
            }
        }
        break;
        case 4:
            if ("0123456789".indexOf(Elem.value.substring(3, 4)) > -1) {
                if (!booEsNumero(kIntroducido)) {
                    return false;
                }
            }
            else {
                if (!booEsLetra(kIntroducido)) {
                    return false;
                }
            }
            break;
        case 5:
            if (kIntroducido != 47) {
                if ("0123456789".indexOf(Elem.value.substring(3, 4)) > -1) {
                    if (!booEsNumero(kIntroducido)) {
                        return false;
                    }
                    Elem.value += "/";
                }
                else {
                    if (!booEsLetra(kIntroducido)) {
                        return false;
                    }
                }
            }
            break;
        case 6:
            if (kIntroducido != 47) {
                if ("0123456789".indexOf(Elem.value.substring(3, 4)) > -1) {
                    if (!booEsNumero(kIntroducido)) {
                        return false;
                    }
                }
                else {
                    if (booEsLetra(kIntroducido)) {
                        return false;
                    }
                    Elem.value += "/";
                }
            }
            break;
        case 7:
            if (!booEsNumero(kIntroducido)) {
                return false;
            }
            break;
        case 8:
            if (!booEsNumero(kIntroducido)) {
                return false;
            }
            break;
        case 9:
            if (!booEsNumero(kIntroducido)) {
                return false;
            }
            break;
        case 10:
            if ("0123456789".indexOf(Elem.value.substring(3, 4)) > -1) {
                return false;
            }
            break;
   }
}

function KeyPressHora(obj) {
    //rbc
    var  intKeyAscii;   // Valor del ASCII pulsado
    var  strCar;        // Caracter pulsado
    var  booAcepta;     // Bandera que acepta el caracter pulsado
    var  intAntCar;     // Anterior caracter
    var  strDato;
    var intHora;
    var intMinuto;
    var intPosI;
    var intPosF;

    intKeyAscii = window.event.keyCode;
    strDato = obj.value;

    strCar = String.fromCharCode(intKeyAscii).toUpperCase();

    var intCaracter = strCar.charCodeAt(0);

    var intLonCadena = strDato.length;

    booAcepta = true;

    if( intLonCadena > 1 )
      intAntCar = strDato.substring(intLonCadena - 1, intLonCadena ).charCodeAt(0);

    switch( intLonCadena ) {
        case 0:
            if( booEsNumero( intCaracter ) )
                strDato = strCar;
            break;
        case 1:
            if( booEsNumero( intCaracter ) )
                strDato = strDato + strCar + ":";
            break;
        case 3:
            if( booEsNumero( intCaracter ) )
                strDato = strDato + strCar;
            break;
        case 4:
            if( booEsNumero( intCaracter ) )
                strDato = strDato + strCar;
            break;
    }

    intPosI = 0;
    intPosF = parseInt(strDato.indexOf(":"));
    intHora = parseInt(strDato.substring(intPosI, intPosF));
    intPosI = intPosF;

    intMinuto = parseInt(strDato.substring(intPosI + 1, intPosF + 3));

    if (intHora > 23) {
        alert("La hora no puede ser mayor a 23");
        strDato = "";
        obj.focus();
    }
    else if (intHora == 23) {
        if (intMinuto > 59) {
            alert("Los minutos no pueden ser mayor a 59");
            strDato = "";
            obj.focus();
        }
    }
    else {
        if (intMinuto > 59) {
            alert("Los minutos no pueden ser mayor a 59");
            strDato = "";
            obj.focus();
        }
    }

    obj.value = strDato;
    window.event.keyCode = 0;
    return false;

}

/* Descripci�n: La funci�n KeyPressNum permite s�lo la captura de n�mero de un objeto de tipo text
   @param int lnDig contiene el n�mero total de digitos
                       lnDig - lnDec son el n�mero de posiciones antes del punto
                    Si lnDig = 0 no se valida el m�ximo de posiciones de enteros
   @param int lnDec contiene el n�mero de posiciones a partir del punto decimal
                    Si lnDec = 0 no acepta decimales
                    Si lnDec = 1 acepta decimales
   @param object obj Campo de texto
   @return void */
function KeyPressNum(lnDig,lnDec, obj){
   var lnDecimales; // N�mero de decimales del campo
   var booPunto = false;
   var lnEnteros;    //N�mero de digitos enteros
   var strDato;

    if(obj.value.indexOf(".") >= 0)
        booPunto = true;


   lnDecimales = strDecimales( obj );
   lnEnteros = strEnteros( obj );
   if(booPunto && window.event.keyCode == 46){
       window.event.returnValue=false;
         return;
   }
  if((window.event.keyCode < 48 || window.event.keyCode > 57) && window.event.keyCode != 46){
         window.event.keyCode = 0;
      }
   if( lnDec != 0 && lnDecimales >= lnDec )
      window.event.keyCode = 0;
   else if(lnDig != 0){
       if(lnEnteros != 0 && lnEnteros >= lnDig && !booPunto && window.event.keyCode != 46)
       window.event.keyCode = 0;
   }else{
    if(window.event.keyCode == 46){
         if( lnDec != 0 ){
            strDato = obj.value;
            if( strDato.indexOf(".") > 0 )
               window.event.keyCode = 0;
         }else{
            window.event.keyCode = 0;
         }
      }
   }
   //
   if (window.event.keyCode == 0) {
     return false;
   } else {
     return true;
   }
}



function KeyPressNum2(lnDig,lnDec, obj){
   var lnDecimales; // N�mero de decimales del campo
   var booPunto = false;
   var lnEnteros;    //N�mero de digitos enteros
   var strDato;

    if(obj.value.indexOf(".") >= 0)
        booPunto = true;


   lnDecimales = strDecimales( obj );
   lnEnteros = strEnteros( obj );
   if(booPunto && window.event.keyCode == 46){
       window.event.returnValue=false;
         return;
   }
  if((window.event.keyCode < 48 || window.event.keyCode > 57) && window.event.keyCode != 46){
         window.event.keyCode = 0;
      }
   if( lnDec != 0 && lnDecimales >= lnDec && lnEnteros >= lnDig-lnDec||lnEnteros + lnDecimales >= lnDig )
      window.event.keyCode = 0;
   else if(lnDig != 0){
       if(lnEnteros != 0 && lnEnteros >= lnDig-lnDec||lnEnteros + lnDecimales >= lnDig )
        if (!booPunto && window.event.keyCode != 46)
           window.event.keyCode = 0;
                  else
                  if (booPunto&&lnDecimales >= lnDec)
                   window.event.keyCode = 0;
   }else{
    if(window.event.keyCode == 46){
         if( lnDec != 0 ){
            strDato = obj.value;
            if( strDato.indexOf(".") > 0 )
               window.event.keyCode = 0;
         }else{
            window.event.keyCode = 0;
         }
      }
   }
   //
   if (window.event.keyCode == 0) {
     return false;
   } else {
     return true;
   }
}

function jsSoloNumeros(cantidadNumeros,element) {			
	if (window.event.keyCode == 46 || window.event.keyCode == 45){
		window.event.keyCode = 0;
	} 
	return KeyPressNum2Neg(cantidadNumeros,0,element);
}

function KeyPressNum2Neg(lnDig,lnDec, obj){
   var lnDecimales; // N�mero de decimales del campo
   var booPunto = false;
   var lnEnteros;    //N�mero de digitos enteros
   var strDato;

    if(obj.value.indexOf(".") >= 0)
        booPunto = true;


   lnDecimales = strDecimales( obj );
   lnEnteros = strEnteros( obj );
   if(booPunto && window.event.keyCode == 46){
       window.event.returnValue=false;
         return;
   }
  if((window.event.keyCode < 48 || window.event.keyCode > 57) && window.event.keyCode != 46 && window.event.keyCode != 45){
         window.event.keyCode = 0;
      }
   if( lnDec != 0 && lnDecimales >= lnDec && lnEnteros >= lnDig-lnDec||lnEnteros + lnDecimales >= lnDig )
      window.event.keyCode = 0;
   else if(lnDig != 0){
       if(lnEnteros != 0 && lnEnteros >= lnDig-lnDec||lnEnteros + lnDecimales >= lnDig )
        if (!booPunto && window.event.keyCode != 46)
           window.event.keyCode = 0;
                  else
                  if (booPunto&&lnDecimales >= lnDec)
                   window.event.keyCode = 0;
   }else{
    if(window.event.keyCode == 46){
         if( lnDec != 0 ){
            strDato = obj.value;
            if( strDato.indexOf(".") > 0 )
               window.event.keyCode = 0;
         }else{
            window.event.keyCode = 0;
         }
      }
   }
   //
   if (window.event.keyCode == 0) {
     return false;
   } else {
     return true;
   }
}


/* Descripci�n: La funci�n strDecimales determina los decimales pulsados hasta el momento
   @param Object obj  "Campo de captura"
   @return int "N�mero de decimales capturados" */
function strDecimales( obj ){
   var intPosPunto;  //Posici�n del punto
   var strDecimales;
   var strDato;

   strDato = obj.value.trim();
   intPosPunto = strDato.indexOf(".");
   if( intPosPunto < 0 ) // No existen decimales
      return 0;
   strDecimales = strDato.substring(++intPosPunto);
   if( !isNaN( parseFloat( strDecimales )))
      return strDecimales.length;
   else
      return 0;
}


/* Descripci�n: La funci�n strEnteros determina los enteros pulsados hasta el momento
   @param Object obj  "Campo de captura"
   @return int "N�mero de decimales capturados"
*/
function strEnteros( obj ){
   var intPosPunto;  //Posici�n del punto
   var strEnteros;
   var strDato;

   strDato = obj.value.trim();
   intPosPunto = strDato.indexOf(".");
   if( intPosPunto < 0 ){ // No existen decimales
      return strDato.length;
   }
   strEnteros = strDato.substring(0,intPosPunto);
   if( !isNaN( parseFloat( strEnteros ))){
      return strEnteros.length;
   }
   else
      return 0;
}

/* Descripci�n: La funci�n strPonComas formatea el n�mero con comas.
   @param String pstrEnteros "N�mero entero"
   @return String            "Cadena formateado"  */
function strPonComas( pstrEnteros ){
   var bytBandera = 0;
   var strDato="", strDecimales="000";
   var intl=0,int2=0;
   if(Number(pstrEnteros)==0||pstrEnteros==".")
         return "$0.00"
     if (pstrEnteros.indexOf(".")>0)
     {
       intl = pstrEnteros.indexOf(".");
       int2 = pstrEnteros.indexOf(".");;
     }
     else
     {
       intl = pstrEnteros.length;
       int2 = pstrEnteros.length;
     }
     for( ; intl > 0; intl-- ){
        strDato = pstrEnteros.substring( intl - 1, intl ) + strDato;
        bytBandera++;
        if(( bytBandera % 3) == 0 )
           if( bytBandera < int2 )
              if( "0123456789".indexOf( pstrEnteros.substring( intl - 1, intl )) > -1 )
                {
                  if(( bytBandera % 6) == 0 )
                   strDato = "'" + strDato;
                  else
                   strDato = "," + strDato;
                }
              }
      if (pstrEnteros.length!=int2)
      {
        if (pstrEnteros.length-int2<3)
        {
          pstrEnteros= pstrEnteros + strDecimales;
          strDato = strDato + pstrEnteros.substring(int2,int2+3);
        }
        else
          strDato = strDato + pstrEnteros.substring(int2);
      }
      else if (pstrEnteros.indexOf(".")<0)
        strDato = strDato + ".00";

      strDato = "$" + strDato;

     return strDato;
  }


/* Descripci�n: La funci�n strQuitaComas convierte el n�mero con comas a una cadena numerica .
   @param String pstrNumformateado "Cadena formateado"
   @return String            "N�mero entero "  */
function strQuitaComas( pstrNumformateado ){
   var strDato="";
   var intl = pstrNumformateado.length;
     for( ; intl > 0; intl-- ){
          if( "0123456789.-".indexOf( pstrNumformateado.substring( intl - 1, intl )) > -1 )
               strDato = pstrNumformateado.substring( intl - 1, intl ) + strDato;
              }
   return strDato;
  }

/* Descripci�n: La funci�n lostFocusNum formatea el n�mero capturado en el objeto
   @param Object obj  "Campo de captura"
   @param int pintDecimal "N�mero de decimales"
   @return String                "Cadena formateada"  */
function lostFocusNum( obj, pintDecimal ){
   var intl;          // Contador
   var strCar;        // Caracter de lectura
   var strEnteros;    // Enteros capturados
   var strDecimales;  // Decimales capturados
   var intPosPuntos;
   var strDato;

   strDato = obj + "";
   if( strDato == "-" || strDato == "." || strDato == "-." || strDato == "" )
     return strDato;

   //Determinamos los enteros y decimales
   intPosPunto = strDato.indexOf(".");
   if( intPosPunto < 0 ) intPosPunto = strDato.length;

   strEnteros = strDato.substring(0, intPosPunto );
   if( intPosPunto < strDato.length )
      strDecimales = strDato.substring(intPosPunto + 1);
   else
      strDecimales = "";

   if( !isNaN( parseInt( strEnteros ))){
      strEnteros = Math.abs( strTrim( strEnteros ));
   }
   if( !isNaN( parseInt( strDecimales )))
      strDecimales = strTrim( strDecimales );

   if(( strEnteros == "" && strDecimales == "" ) || ( isNaN( parseInt( strEnteros )) && isNaN( parseInt( strDecimales ))))
      return obj + "";

   // Se completa los decimales al n�mero especificado si le hace falta
   for(intl = strDecimales.length + 1; intl <= pintDecimal; intl++ ){
      strDecimales += "0";
   }

   if( isNaN( parseInt( strEnteros )))
      strEnteros = "0";
   strEnteros += "";
   strEnteros = strPonComas( strEnteros );
   if( pintDecimal > 0 ){
      return strEnteros + "." + strDecimales;
   }else{
      return strEnteros;
   }
}

/* ---------------------------------------------------------------- */
/* Funciones para los objetos de tipo text que solo permiten string */
/* ---------------------------------------------------------------- */

/* Descripci�n: La funci�n keyPressStr permite capturar caracteres y letras en un campo de tipo text.
   @param int pintOpcion  "Indica si permite n�mero o no pintOpcion = 1 Si permite n�mero"
                                                        "pintOpcion = 0 No permite n�mero"
   @return String            "Cadena formateado"  */
function keyPressStr( pintOpcion ){
   var intConvertir;

   intConvertir = 1;
   //No acepta ap�strofe
   if( window.event.keyCode == 39 ){
      window.event.keyCode = 0;
      intConvertir = 0;
   }
   if( pintOpcion == 0 )
      if(window.event.keyCode >= 48 && window.event.keyCode <= 57 )
         window.event.keyCode = 0;

   if( intConvertir == 1 )
      if( window.event.keyCode >= 97 && window.event.keyCode <= 122 )
         window.event.keyCode = window.event.keyCode - 32;

   if (window.event.keyCode == 0) {
     return false;
   } else {
     return true;
   }
}

/* ---------------------------------------------------------------- */
/* Funciones para los objetos de tipo text de fecha                 */
/* ---------------------------------------------------------------- */


/* Descripci�n: La funci�n keyDownDate valida que los caracteres capturados sean parte de la fecha.
   @param Object obj   "Campo de captura"
   @return void  */
function keyDownDate( obj ){
   var  intKeyAscii;   // Valor del ASCII pulsado
   var  strCar;        // Caracter pulsado
   var  booAcepta;     // Bandera que acepta el caracter pulsado
   var  intAntCar;     // Anterior caracter
   var  strDato;

    //FHE 050807
    //Si es la recla izquierda
    if(window.event.keyCode == 37)return;
    //Si es la tecla derecha
    if(window.event.keyCode == 39)return;
    //Si es la tecla back
    if(window.event.keyCode == 8)return;
    //Si es la tecla supr
    if(window.event.keyCode == 46)return;

   intKeyAscii = window.event.keyCode;
   strDato = obj.value;



   strCar = String.fromCharCode( intKeyAscii ).toUpperCase();

   var intCaracter = strCar.charCodeAt(0);

   var intLonCadena = strDato.length;

   booAcepta = true;

   if( intLonCadena > 1 )
      intAntCar = strDato.substring(intLonCadena - 1, intLonCadena ).charCodeAt(0);
   switch( intLonCadena ){

      case 0:
         if( booEsNumero( intCaracter ) )
            strDato = strCar;
         break;
      case 1:
         if( booEsNumero( intCaracter ) )
            strDato = strDato + strCar + "/";
         break;
      case 2:
         if( intCaracter != 47 ){  // Tercer caracter pulsado
            if( booEsNumero( intCaracter ) || booEsLetra( intCaracter ))
               strDato += "/";
         }else
            strDato += "/";
         break;
      case 3:
        if( !booEsNumero( intCaracter ) ){  // Se pulsa un n�mero
           if( booEsLetra( intCaracter )){
              strDato += strCar;
           }
        }else{
           strDato += strCar;
        }
        break;
      case 4:
         if( booEsNumero( intCaracter ) && booEsNumero( intAntCar ) )
            strDato = strDato + strCar + "/";
         else
            if( booEsLetra( intCaracter ) && booEsLetra( intAntCar ) )
               strDato += strCar;
         break;
      case 5:
         if( intCaracter != 47 ){
            if( booEsNumero( intCaracter ) && booEsNumero( intAntCar ))
               strDato = strDato + "/" + strCar;
            if( booEsLetra( intCaracter ) && booEsLetra( intAntCar ))
               strDato = strDato + strCar + "/";
         }else
            booAcepta = booEsNumero( intAntCar );
         break;
      case 6:
         if( intCaracter != 47 )   // Tercer caracter
            if( booEsNumero( intCaracter ))
               if( intAntCar != 47 )
                  strDato = strDato + "/" + strCar;
               else
                  strDato += strCar;
          break;
      default:
         if( booEsNumero( intCaracter ) ){
            if( intLonCadena < 10 )
               strDato += strCar;
            else if( intLonCadena == 10 ){
               if( booEsLetra(strDato.substring(3,4).charCodeAt(0)) && booEsLetra(strDato.substring(4,5).charCodeAt(0)))
                  strDato += strCar;
            }
         }
   }
   obj.value = strDato;
   window.event.keyCode = 0;
   return false;
}

/* Descripci�n: La funci�n booEsNumero valida si el c�digo ASCII representa un n�mero en caracter
   @param int pintCar  "C�digo ASCII"
   @return String      "true:si es un n�mero, false:si no   */
function booEsNumero( pintCar ){
   var booExito = false;

   if( pintCar >= 48 ) // Por desempe�o se divide el IF en dos
      if( pintCar <= 57 )
         booExito = true;

   return booExito;
}

/* Descripci�n: La funci�n booEsNumero valida si el c�digo ASCII representa una letra en caracter
   @param int pintCar  "C�digo ASCII"
   @return String      "true:si es un n�mero, false:si no   */
function booEsLetra( pintCar ){
   var booExito = false;

   if( pintCar >= 65 ) // Por desempe�o se divide el IF en dos
      if( pintCar <= 90 )
         booExito = true;

   return booExito;
}

/* Descripci�n: La funci�n lostFocusDate verifica que la fecha capturada en el objeto sea v�lida.
                Despliega un mensaje informando si el d�a mes o a�o no son correctos.
   @param Object obj  "Campo de texto"
   @return void */
function lostFocusDate( objCampo ){
   var strPaso;
   var intRetorno;   // Contiene el estado de retorno de validaci�n de la fecha
   var strDato;

   strDato = objCampo.value
   if(strDato == "" )
      return;
   strPaso = ifStrFechaValida( strDato );
   if( strPaso.length < 2 ){
      intRetorno = fechaInvalida( Number( strPaso ));
      objCampo.value = "";
      objCampo.focus();
   }else{
      objCampo.value = strPaso;
   }
}


/* Descripci�n: La funci�n VerificaDate verifica que la fecha capturada en el objeto sea v�lida.
   @param Object obj  "Campo de texto"
   @return void */
function VerificaDate( objCampo ){
   var strPaso;
   var intRetorno;   // Contiene el estado de retorno de validaci�n de la fecha
   var strDato;

   strDato = objCampo.value
   if(strDato == "" )
      return true;
   strPaso = ifStrFechaValida( strDato );
   if( strPaso.length < 2 ){
      //intRetorno = fechaInvalida( Number( strPaso ));
      objCampo.value = "";
      objCampo.focus();
      return false;
   }else{
      objCampo.value = strPaso;
      return true;
   }
}


/* Descripci�n: La funci�n FechaMenor verifica que la primer fecha sea menor o igual a la segunda.
                retorna falso en caso de no cumplirse esta condici�n
   @param Object Fecha  "Campo de texto"
   @param Object Fecha2  "Campo de texto"
   @return void */
function FechaMenor( Fecha, Fecha2 ) {
   var strPaso;
   var intRetorno;          // Contiene el estado de retorno de validaci�n de la fecha
   var strFecha, strFecha2;
   var strMeses             // Meses del a�o
   var strMes               // Mes digitado
   var strYY                // A�o digitado
   var int1, int2, intAux;  //Posiciones de las diagonales
   var intAnio1, intAnio2;  // A�o digitado convertido ha num�rico
   var intMes1, intMes2;    // Mes digitado convertido ha num�rico

   strFecha = Fecha.value
   if(strFecha == "" )
      return true;
   strPaso = ifStrFechaValida( strFecha );
   if( strPaso.length < 2 ){
      Fecha.value = "";
      return false;
   }

   strFecha2 = Fecha2.value
   if(strFecha2 == "" )
      return true;
   strPaso = ifStrFechaValida( strFecha2 );
   //Si no se proporciona la fecha actual, entonces se retorna verdadero
   if( strPaso.length < 2 ){
      return true;
   }


   // Verificaci�n del a�o
   int2 = strFecha.lastIndexOf("/");
   strYY = strFecha.substring( int2 + 1 );
   if( strYY.length < 3 ) {
      if( Number( strYY ) <= 20 )
         strYY = "20" + strYY;
      else
         strYY = "19" + strYY;
      intAnio1 = Number(strYY);
    }
   else
      intAnio1 = Number(strYY);

   intAux = strFecha2.lastIndexOf("/");
   strYY = strFecha2.substring( intAux + 1 );
   if( strYY.length < 3 ) {
      if( Number( strYY ) <= 79 )
         strYY = "20" + strYY;
      else
         strYY = "19" + strYY;
      intAnio2 = Number(strYY);
    }
   else
      intAnio2 = Number(strYY);

   if (intAnio1 > intAnio2) {
      alert("Fecha invalida, verifique el a�o")
      return false;
   }




   // Verificaci�n del mes
   int1 = strFecha.indexOf("/");
   strMes = strFecha.substring( int1 + 1, int2 );
   strMeses = "ENE|FEB|MAR|ABR|MAY|JUN|JUL|AGO|SEP|OCT|NOV|DIC|";
   if( !isNaN( parseFloat( strMes ))){ // Mes num�rico
      intMes1 = Number( strMes );
   }else{
      strMes = strMes.toUpperCase();
      intPos = strMeses.indexOf(strMes + "|");
      if( intPos < 0 || strMes.length != 3 )
         return "2";
      intMes1 = ( intPos + 4 ) / 4;
   }

   int1 = strFecha2.indexOf("/");
   strMes = strFecha2.substring( int1 + 1, intAux );
   strMeses = "ENE|FEB|MAR|ABR|MAY|JUN|JUL|AGO|SEP|OCT|NOV|DIC|";
   if( !isNaN( parseFloat( strMes ))){ // Mes num�rico
      intMes2 = Number( strMes );
   }else{
      strMes = strMes.toUpperCase();
      intPos = strMeses.indexOf(strMes + "|");
      if( intPos < 0 || strMes.length != 3 )
         return "2";
      intMes2 = ( intPos + 4 ) / 4;
   }

   if (intMes1 > intMes2 && intAnio2==intAnio1) {
      alert("Fecha invalida, verifique el mes")

      return false;
   }


   //Verificacion del dia
   strDia = strFecha.substring(0, strFecha.indexOf("/") );
   intDia1 = Number( strDia );
   strDia = strFecha2.substring(0, strFecha2.indexOf("/") );
   intDia2 = Number( strDia );

   if (intDia1 > intDia2 & intMes1==intMes2 && intAnio2==intAnio1) {
      alert("Fecha invalida, verifique el d�a")
      return false;
   }
   return true;
}



/* Descripci�n: La funci�n IfEsMayor verifica que la primer fecha sea menor o igual a la segunda.
                retorna falso en caso de no cumplirse esta condici�n
   @param Object Fecha  "Campo de texto"
   @param Object Fecha2  "Campo de texto"
   @return void */
function IfEsMayor( Fecha, Fecha2 ) {
   var strPaso;
   var intRetorno;          // Contiene el estado de retorno de validaci�n de la fecha
   var strFecha, strFecha2;
   var strMeses             // Meses del a�o
   var strMes               // Mes digitado
   var strYY                // A�o digitado
   var int1, int2, intAux;  //Posiciones de las diagonales
   var intAnio1, intAnio2;  // A�o digitado convertido ha num�rico
   var intMes1, intMes2;    // Mes digitado convertido ha num�rico

   strFecha = Fecha.value
   if(strFecha == "" )
      return true;
   strPaso = ifStrFechaValida( strFecha );
   if( strPaso.length < 2 ){
      Fecha.value = "";
      Fecha.focus();
      return false;
   }

   strFecha2 = Fecha2.value
   if(strFecha2 == "" )
      return true;
   strPaso = ifStrFechaValida( strFecha2 );
   //Si no se proporciona la fecha actual, entonces se retorna verdadero
   if( strPaso.length < 2 ){
      return true;
   }


   // Verificaci�n del a�o
   int2 = strFecha.lastIndexOf("/");
   strYY = strFecha.substring( int2 + 1 );
   if( strYY.length < 3 ) {
      if( Number( strYY ) <= 79 )
         strYY = "20" + strYY;
      else
         strYY = "19" + strYY;
      intAnio1 = Number(strYY);
    }
   else
      intAnio1 = Number(strYY);

   intAux = strFecha2.lastIndexOf("/");
   strYY = strFecha2.substring( intAux + 1 );
   if( strYY.length < 3 ) {
      if( Number( strYY ) <= 79 )
         strYY = "20" + strYY;
      else
         strYY = "19" + strYY;
      intAnio2 = Number(strYY);
    }
   else
      intAnio2 = Number(strYY);

   if (intAnio1 > intAnio2) {
      Fecha.focus();
      return false;
   }
   else if (intAnio1 < intAnio2)
      return true;




   // Verificaci�n del mes
   int1 = strFecha.indexOf("/");
   strMes = strFecha.substring( int1 + 1, int2 );
   strMeses = "ENE|FEB|MAR|ABR|MAY|JUN|JUL|AGO|SEP|OCT|NOV|DIC|";
   if( !isNaN( parseFloat( strMes ))){ // Mes num�rico
      intMes1 = Number( strMes );
   }else{
      strMes = strMes.toUpperCase();
      intPos = strMeses.indexOf(strMes + "|");
      if( intPos < 0 || strMes.length != 3 )
         return "2";
      intMes1 = ( intPos + 4 ) / 4;
   }

   int1 = strFecha2.indexOf("/");
   strMes = strFecha2.substring( int1 + 1, intAux );
   strMeses = "ENE|FEB|MAR|ABR|MAY|JUN|JUL|AGO|SEP|OCT|NOV|DIC|";
   if( !isNaN( parseFloat( strMes ))){ // Mes num�rico
      intMes2 = Number( strMes );
   }else{
      strMes = strMes.toUpperCase();
      intPos = strMeses.indexOf(strMes + "|");
      if( intPos < 0 || strMes.length != 3 )
         return "2";
      intMes2 = ( intPos + 4 ) / 4;
   }

   if (intMes1 > intMes2) {
      Fecha.focus();
      return false;
   }
   else if (intMes1 < intMes2)
      return true;


   //Verificacion del dia
   strDia = strFecha.substring(0, strFecha.indexOf("/") );
   intDia1 = Number( strDia );
   strDia = strFecha2.substring(0, strFecha2.indexOf("/") );
   intDia2 = Number( strDia );

   if (intDia1 > intDia2) {
      Fecha.focus();
      return false;
   }
   else if (intDia1 < intDia2)
      return true;


   //En otro caso retorna verdadero...
   return true;
}

/* Descripci�n: La funci�n booEsBisiesto indica si se trata de un a�o bisiesto o no.
   @param int          pintAnio  "A�o a verificar"
   @return boolean  "Verdarero si es bisiesto */
function booEsBisiesto( pintAnio ) {
   if ((( pintAnio % 4 == 0 ) && pintAnio % 100 != 0 ) || pintAnio % 400 == 0 )
      return true;
  return false;
}

function comparaFechas(pstrFecha1,pstrFecha2) {
    var strFecha1	// Fecha a comparar
    var strFecha2	// Fecha patr�n
    var intDia1		// D�a a comparar
    var intDia2		// D�a patr�n
    var intMes1		// Mes a comparar
    var intMes2		// Mes patr�n
    var intYY1		// A�o a comparar
    var intYY2		// A�o patr�n
    var intHor1		// Hora a comparar
    var intHor2		// Hora patr�n
    var intMin1		// Minuto a comparar
    var intMin2		// Minuto patr�n
    var intSeg1		// Segundo a comparar
    var intSeg2		// Segundo patr�n
    var strMes1		// Mes digitado convertido a num�rico
    var strMes2		// Mes digitado convertido a num�rico
    var intPosI		// Posici�n inicial del dato
    var intPosF		// Posici�n final del dato

    strFecha1 = pstrFecha1;
    strFecha2 = pstrFecha2;
    intPosI = Number(strFecha2.lastIndexOf("/"));
    intPosF = intPosI + 5;
    // Verificaci�n del a�o de las Fechas
    intYY1 = strFecha1.substring(intPosI + 1, intPosF);
    intYY2 = strFecha2.substring(intPosI + 1, intPosF);

    // Verificaci�n del d�a de las Fechas
    intDia1 = Number(strFecha1.substring(0, strFecha1.indexOf("/") ));
    intDia2 = Number(strFecha2.substring(0, strFecha2.indexOf("/") ));

    // Verificaci�n de la hora de las Fechas
    intPosI = strFecha2.indexOf(" ");
    intPosF = strFecha2.indexOf(":");
    intHor1 = Number(strFecha1.substring(intPosI + 1, intPosF));
    intHor2 = Number(strFecha2.substring(intPosI + 1, intPosF));

    // Verificaci�n de los minutos de las Fechas
    intPosI = strFecha2.indexOf(":");
    intPosF = strFecha2.lastIndexOf(":");
    intMin1 = Number(strFecha1.substring(intPosI + 1, intPosF));
    intMin2 = Number(strFecha2.substring(intPosI + 1, intPosF));

    // Verificaci�n de los segundos de las Fechas
    intPosI = strFecha2.lastIndexOf(":");
    intPosF = Number(strFecha2.lastIndexOf(":")) + 3;
    intSeg1 = Number(strFecha1.substring(intPosI + 1, intPosF));
    intSeg2 = Number(strFecha2.substring(intPosI + 1, intPosF));

    // Verificaci�n de los meses de las fechas
    intPosI = strFecha1.indexOf("/");
    intPosF = strFecha1.lastIndexOf("/");
    strMes1 = strFecha1.substring(intPosI + 1, intPosF);
    strMes2 = strFecha2.substring(intPosI + 1, intPosF);

    strMeses = "ENE|FEB|MAR|ABR|MAY|JUN|JUL|AGO|SEP|OCT|NOV|DIC|";
    if (!isNaN( parseFloat( strMes1 ))) { // Mes num�rico
        intMes1 = Number( strMes1 );
        if (intMes1 > 12 || intMes1 < 1)
            return "2";
        strMes1 = strMeses.substring(4 * intMes1 - 4, 4 * intMes1 - 1)
    }
    else {
        strMes1 = strMes1.toUpperCase();
        intPosI = strMeses.indexOf(strMes1 + "|");
        if (intPosI < 0 || strMes1.length != 3)
            return "2";
        intMes1 = ( intPosI + 4 ) / 4;
    }

    if (!isNaN( parseFloat( strMes2 ))) { // Mes num�rico
        intMes2 = Number( strMes2 );
        if( intMes2 > 12 || intMes2 < 1 )
            return "2";
        strMes2 = strMeses.substring( 4 * intMes2 - 4, 4 * intMes2 - 1 )
    }
    else {
        strMes2 = strMes2.toUpperCase();
        intPosI = strMeses.indexOf(strMes2 + "|");
        if( intPosI < 0 || strMes2.length != 3 )
            return "2";
        intMes2 = ( intPosI + 4 ) / 4;
    }

/*
  -1 f1 > f2
        0 f1 = f2
            1 f1 < f2  */
    if(intYY1>intYY2)
        return -1;
    if((intMes1>intMes2) && (intYY1==intYY2))
        return -1;
    if((intDia1>intDia2) && (intMes1==intMes2) && (intYY1==intYY2))
        return -1;
    if((intDia1==intDia2) && (intMes1==intMes2) && (intYY1==intYY2) && (intHor1>intHor2))
        return -1;
    if((intDia1==intDia2) && (intMes1==intMes2) && (intYY1==intYY2) && (intHor1==intHor2) &&
       (intMin1>intMin2))
        return -1;
    if((intDia1==intDia2) && (intMes1==intMes2) && (intYY1==intYY2) && (intHor1==intHor2) &&
       (intMin1==intMin2) && (intSeg1>intSeg2))
        return -1;

    if(intYY1<intYY2)
        return 1;
    if((intMes1<intMes2) && (intYY1==intYY2))
        return 1;
    if((intDia1<intDia2) && (intMes1==intMes2) && (intYY1==intYY2))
        return 1;
    if((intDia1==intDia2) && (intMes1==intMes2) && (intYY1==intYY2) && (intHor1<intHor2))
        return 1;
    if((intDia1==intDia2) && (intMes1==intMes2) && (intYY1==intYY2) && (intHor1==intHor2) &&
       (intMin1<intMin2))
        return 1;
    if((intDia1==intDia2) && (intMes1==intMes2) && (intYY1==intYY2) && (intHor1==intHor2) &&
       (intMin1==intMin2) && (intSeg1<intSeg2))
        return 1;

    if((intYY1==intYY2) && (intMes1==intMes2) && (intDia1==intDia2))
        return 0;

}

/* Descripci�n: La funci�n compara 2 fechas y regresa los valores dependiendo de la comparacion
   @param String pstrFecha1,pstrFecha2  "Fechas a comparar"
   @return int                      "Indica los siguiente estatus:
                                     -1 f1 > f2
                                     0 f1 = f2
                                     1 f1 < f2
                                                             */
function compara(pstrFecha1,pstrFecha2)
{

   var strFecha1
   var strFecha2
   var intDia1   // D�a digitado en formato num�rico
   var intMes1   // D�a digitado en formato num�rico
   var strMes1    // Mes digitado convertido ha num�rico
   var strYY1     // A�o digitado
   var intDia2   // D�a digitado en formato num�rico
   var strMes2    // Mes digitado convertido ha num�rico
   var strYY1     // A�o digitado
   var strYY2     // A�o digitado
   var intYY1     // A�o digitado
   var intYY2     // A�o digitado
   var intRes1
   var intRes2

   strFecha1 = pstrFecha1;
   strFecha2 = pstrFecha2;

   // Verificaci�n del d�a de la Fecha 1
   intDia1 = Number(strFecha1.substring(0, strFecha1.indexOf("/") ));
   // Verificaci�n del d�a de la Fecha 2
   intDia2 = Number(strFecha2.substring(0, strFecha2.indexOf("/") ));

     int1 = strFecha1.indexOf("/");
     int2 = strFecha1.lastIndexOf("/");
   // Verificaci�n del mes1
   strMes1 = strFecha1.substring( int1 + 1, int2 );
   strMes2 = strFecha2.substring( int1 + 1, int2 );

   strMeses = "ENE|FEB|MAR|ABR|MAY|JUN|JUL|AGO|SEP|OCT|NOV|DIC|";
   if( !isNaN( parseFloat( strMes1 ))){ // Mes num�rico
      intMes1 = Number( strMes1 );
      if( intMes1 > 12 || intMes1 < 1 )
         return "2";
      strMes1 = strMeses.substring( 4 * intMes1 - 4, 4 * intMes1 - 1 )
   }else{
      strMes1 = strMes1.toUpperCase();
      intPos = strMeses.indexOf(strMes1 + "|");
      if( intPos < 0 || strMes1.length != 3 )
         return "2";
      intMes1 = ( intPos + 4 ) / 4;
   }

   if( !isNaN( parseFloat( strMes2 ))){ // Mes num�rico
   intMes2 = Number( strMes2 );
   if( intMes2 > 12 || intMes2 < 1 )
         return "2";
      strMes2 = strMeses.substring( 4 * intMes2 - 4, 4 * intMes2 - 1 )
   }else{
      strMes2 = strMes2.toUpperCase();
      intPos = strMeses.indexOf(strMes2 + "|");
      if( intPos < 0 || strMes2.length != 3 )
         return "2";
      intMes2 = ( intPos + 4 ) / 4;
   }

  intYY1 = Number(strFecha1.substring( int2 + 1 ));
  intYY2 = Number(strFecha2.substring( int2 + 1 ));
/*
  -1 f1 > f2
        0 f1 = f2
            1 f1 < f2  */

  if(intYY1>intYY2)
       return -1;
  if((intMes1>intMes2) && (intYY1==intYY2))
     return -1;
  if((intDia1>intDia2) && (intMes1==intMes2) && (intYY1==intYY2))
     return -1;

  if(intYY1<intYY2)
       return 1;
  if((intMes1<intMes2) && (intYY1==intYY2))
     return 1;
  if((intDia1<intDia2) && (intMes1==intMes2) && (intYY1==intYY2))
     return 1;

   if((intYY1==intYY2) && (intMes1==intMes2) && (intDia1==intDia2))
     return 0;

}

/* Descripci�n: La funci�n ifStrFechaValida verifica si el contenido de la cadena es una fecha v�lida.
   @param String pstrFechaDigitada  "cadena a verificar"
   @return int                      "Indica los siguiente estatus:
                                     0 = Fecha V�lida
                                     1 = D�a inv�lido
                                     2 = Mes inv�lido
                                     3 = A�o inv�lido
                                     4 = Fecha inv�lida        */
function ifStrFechaValida( pstrFechaDigitada ){
   var strFecha
   var strDia    // D�a digitado
   var intDia    // D�a digitado en formato num�rico
   var strMes    // Mes digitado
   var intMes    // Mes digitado convertido ha num�rico
   var strYY     // A�o digitado
   var int1      // Primer slash
   var int2      // Segundo slash
   var strMeses  // Meses del a�o
   var intPos    // Posici�n del mes en la cadena de meses
   var dtmPrueba // Valor para probar fecha

   strFecha = pstrFechaDigitada;
   // Verifica que la cadena introducida en el objeto sea una fecha v�lida
   if( strFecha.length < 7 || strFecha.length > 10)
      return "4";

   // Verificaci�n del d�a
   strDia = strFecha.substring(0, strFecha.indexOf("/") );

   //FHE 100804
   if(isNaN(Number(strDia)))
       return "4";

   intDia = Number( strDia );
   if( intDia > 31  || intDia < 1 )
      return "1";
   if( intDia >= 1 && intDia <= 9 )
      strDia = "0" + intDia

   int1 = strFecha.indexOf("/");
   if( int1 < 2 )
      return "4";
   int2 = strFecha.lastIndexOf("/");
   if( int2 < 4 )
      return "4";

   // Verificaci�n del mes
   strMes = strFecha.substring( int1 + 1, int2 );
   //strMeses = "ENE|FEB|MAR|ABR|MAY|JUN|JUL|AGO|SEP|OCT|NOV|DIC|";
   if( !isNaN( parseFloat( strMes ))){ // Mes num�rico
      intMes = Number( strMes );
      if( intMes > 12 || intMes < 1 )
         return "2";
      //strMes = strMeses.substring( 4 * intMes - 4, 4 * intMes - 1 )
   }/*else{
      strMes = strMes.toUpperCase();
      intPos = strMeses.indexOf(strMes + "|");
      if( intPos < 0 || strMes.length != 3 )
         return "2";
      intMes = ( intPos + 4 ) / 4;
   }*/

   // Verificaci�n del a�o
   strYY = strFecha.substring( int2 + 1 );
    //FHE 100804
   if(isNaN(Number(strYY)))
       return "4";
   if( strYY.length < 3 )
      if( Number( strYY ) <= 19 )
         strYY = "20" + strYY;
      else
         strYY = "19" + strYY;
   if( Number( strYY ) <= 1753 )
      return "3";
   if( Number( strYY ) > 9999 )
      return "5";
   if( Number( strYY ) == 9999 )
      if( intMes == 12 )
         if( intDia == 31 )
            return "5";

   // Valida que el d�a sea v�lido
   intDia = Number( strDia );
   intYY = Number( strYY );

   if (( intDia < 1 || intDia > 31 ) || ( intMes == 4 && intDia > 30 ) || ( intMes == 6 && intDia > 30 ) || ( intMes == 9 && intDia > 30 ) || ( intMes == 11 && intDia > 30 ) ||
      ( intMes == 2 && booEsBisiesto( intYY ) && intDia > 29 ) || ( intMes == 2 && !booEsBisiesto( intYY ) && intDia > 28 ))
      return "1";

   return strDia + "/" + strMes + "/" + strYY;
}


/* Descripci�n: La funci�n fechaInvalida presenta el mensaje de error de fecha.
   @param int pintError  "N�mero de error"
   @return void   */
function fechaInvalida( pintError ){
   var strError;

   switch( pintError ){
      case 1:
         strError = "Fecha inv�lida";
      case 2:
        strError = "Fecha inv�lida";
      case 3:
        strError = "Fecha inv�lida";
      default:
        strError = "Fecha inv�lida";
   }
   alert( strError );
}

/* Descripci�n: La funci�n mascaraOnClick presenta la mascara cuando la propiedad readOnly es false.
   @param Object txtCampo  "Text box de captura"
   @param String strMascara  "Mascara del campo de captura"
   @return void   */
function mascaraOnClick( txtCampo, strMascara ){
   if( txtCampo.readOnly == false ){
      if( txtCampo.value == "" ){
         txtCampo.value = strTrim( strMascara );
      }
   }
}

/* Descripci�n: La funci�n mascaraOnFocus presenta la mascara cuando la propiedad readOnly es false.
   @param Object txtCampo  "Text box de captura"
   @param String strMascara  "Mascara del campo de captura"
   @return void   */
function mascaraOnFocus( txtCampo, strMascara ){
   if( txtCampo.readOnly == false ){
      if( txtCampo.value == "" ){
         txtCampo.value = strTrim( strMascara );
      }
   }
}


/* Descripci�n: La funci�n mascaraOnBlur elimina el dato del campo en caso de que la longitud de la mascara sea igual al dato capturado..
   @param Object txtCampo  "Text box de captura"
   @param String strMascara  "Mascara del campo de captura"
   @return void   */
function mascaraOnBlur( txtCampo, strMascara ){
   var intMascarilla;
   var strDato;

   intMascarilla = strMascara.length;
   strDato = txtCampo.value;

   if( strDato.length == intMascarilla ){
      txtCampo.value = "";
   }
}


/** Descripci�n: La funci�n abre una ventana nueva que presentar� la ayuda solicitada.
 * @param String  URL donde se encuentra la ayuda.
 * @return void.
*/
function despliegaAyuda(pstrURL){
     window.open(pstrURL, "", "directories=No, menubar=No, resizable=Yes, status=No, toolbar=No, Height=600, Width=800, screenX=212, screenY=284");
}



//**************************************************************************************************************
//==============================================================================================================
//                         LA SIGUIENTE SECCION SE UTILIZA PARA TRABAJAR CON GRIDS
//==============================================================================================================
//**************************************************************************************************************

var sRen = ""; // Variable que indica el rengl�n que est� seleccionado para modificar sus datos.
var sRenAnt = ""; // Variable que indica el rengl�n anteriormente seleccionado.
var nTotRen = 0; // Total de renglones en la tabla
var nContRess = 0; // Total de renglones mostrados en el grid de resoluciones
var nContImpuestos = 0; // Total de Impuestos

//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Funci�n que crea din�micamente una tabla.
// @param strFrm    Nombre del form que contiene la tabla.
// @param strId     Nombre de la tabla a generar.
// @param arrCols   Arreglo que contiene los nombres de columnas.
// @return void.
//-----------------------------------------------------------------------------------------------------------------------------------
function creaTabla( strFrm, strId, arrCols ){

    var newFrm = document.getElementById( strFrm );

    var newTable = document.createElement("TABLE");
    newTable.setAttribute( "id", strId );
    newTable.setAttribute("name", strId );
    newTable.setAttribute("cols", arrCols.length );

//    newTable.setAttribute("onMouseOver", mouseOver( strId ) );
//    newTable.setAttribute( 'onMouseOver', alert( strId ) );


//    newTable.setAttribute( "onMouseOut", "mouseOut( strId )" );
//    newTable.onmouseout = mouseOut( strId );
//    newTable.setAttribute( "onDblClick", "sRen=getRowValue()" );

   var newTbody = document.createElement("tbody");

    var newTr = document.createElement( "TR" );
    newTr.setAttribute( "bgColor", "#669999" );
    newTr.style.border = "0px solid rgb(0,0,0)";
    newTr.style.borderColor = "#669999"
    newTr.style.borderColorDark = "#669999"
    newTr.style.borderColorLight = "#ffffff"
    var newTd;
    for( var i = 0; i < arrCols.length; i++ ){
        newTd = document.createElement( "TD" );
        newTd.style.border = "1px solid rgb(0,0,0)";
        newTd.setAttribute( "align", "center" );
        newTd.style.color = "black";
        newTd.style.fontWeight = "bold";
        newTd.className = "texto";
        newTd.style.fontSize = "13";
        newTd.appendChild(document.createTextNode( arrCols[ i ] ));
    newTr.appendChild( newTd );
    }
    newTbody.appendChild( newTr )
    newTable.appendChild( newTbody )

    newFrm.appendChild( newTable ) ;

}


//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Marca con color el rengl�n seleccionado y desmarca el rengl�n seleccionado anteriormente.
// @param pstrRenAnt     Rengl�n anteriormente seleccionado
// @param e              Evento
// @return               Rengl�n seleccionado.
//-----------------------------------------------------------------------------------------------------------------------------------
function selRenglonImp( pstrRenAnt, e ) {
    var tmp = event.srcElement.id;

    var strRen = tmp.substring( tmp.indexOf( 'rImp' ) + 4, tmp.indexOf( 'cImp' ) );

    var strCol = tmp.substr( tmp.indexOf( 'cImp' ) + 4 )

    if( parseInt( strRen + strCol ) >= 0 ) {
        rowColor( "rImp" + strRen, "gray","white");
        if( parseInt( pstrRenAnt ) >= 0 && strRen != pstrRenAnt ){
            if( pstrRenAnt % 2 == 0 ){
                rowColor( "rImp" + pstrRenAnt, "rgb(186,202,220)", "black");
            }else{
                rowColor( "rImp" + pstrRenAnt, "#ccdfe0", "black");
            }
        }
        return strRen;
    }else{
        return pstrRenAnt;
    }
}

//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Funci�n que agrega renglones a una tabla.
// @param id        Nombre de la tabla.
// @param arrDatos  Arreglo que contiene los datos a cargar en el grid.
// @param arrTipo   Arreglo que contiene el tipo de dato de las columnas.
// @return void.
// NOTA: La longitud de arrTipo, servir� para determinar el n�mero de columnas visibles en la tabla.
//       Los elementos del arreglo de datos que se encuentren despu�s, ser�n ocultos.
//-----------------------------------------------------------------------------------------------------------------------------------
function addRowImp(id, arrDatos, arrTipo, arrWidths){
    var tbody = document.getElementById(id).getElementsByTagName("TBODY")[0];
    var row;
    var td;
    var sDato;
    var sAux;
    nTotRen = 0;
    var tableMe = document.getElementById(id);
     //nTotRen= tableMe.
    for( var i = 0; i < arrDatos.length; i++){
        row = document.createElement("TR");
        row.id = "rImp" + ( i + nTotRen );
        if( i%2 == 0 ){
                    row.setAttribute("bgColor","rgb(186,202,220)");
        }else{
                row.setAttribute("bgColor","#ccdfe0");
        }
        for( var j = 0; j < arrTipo[0].length; j++){
            td = document.createElement( "TD" );
            td.setAttribute( "id", 'rImp' + ( i + nTotRen ) + 'cImp' + j );
            if( j < arrTipo[0].length ){ // Se verifica si el campo ser� visible o no
                td.style.border ="0px solid rgb(0,0,0)";
                td.style.color = "#000099";
                td.style.width = arrWidths[0][j];
                td.style.fontWeight = "normal";
            }else{
                td.style.visibility = "hidden";
            }
            td.className = "texto";
            td.style.fontSize = "11";

            sDato = arrDatos[i][j];
            if( arrTipo[0][j] == "cadena" ){
                td.setAttribute("align","left" );
            }
            else if( arrTipo[0][j] == "numero" ){
                td.setAttribute("align","right" );
                sDato = lostFocusNum( sDato, 2 );
            }
            else if( arrTipo[0][j] == "negrita" ){
                td.setAttribute("align","center" );
                td.style.fontWeight="700";

            }
            else if( arrTipo[0][j] == "moneda" ){
                td.setAttribute("align","right" );
                sDato = formatMoneda(sDato);

            }
            else if( arrTipo[0][j] == "fecha" ){
                td.setAttribute("align","center" );
                sAux = ifStrFechaValida( sDato );
                if ( "123456".indexOf( sAux ) == -1 ){
                    sDato = sAux;
                }
            }
            sDato += "";
            if(arrWidths[0][j]!="0px"){
                td.appendChild(document.createTextNode( sDato ));
                row.appendChild(td);
            }
        }
        tbody.appendChild(row);
    }
    nTotRen = i + nTotRen
}

//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Funci�n que agrega renglones a una tabla.
// @param id        Nombre de la tabla.
// @param arrDatos  Arreglo que contiene los datos a cargar en el grid.
// @param arrTipo   Arreglo que contiene el tipo de dato de las columnas.
// @return void.
// NOTA: La longitud de arrTipo, servir� para determinar el n�mero de columnas visibles en la tabla.
//       Los elementos del arreglo de datos que se encuentren despu�s, ser�n ocultos.
//-----------------------------------------------------------------------------------------------------------------------------------
function addRow(id, arrDatos, arrTipo, arrWidths){
    var tbody = document.getElementById(id).getElementsByTagName("TBODY")[0];
    var row;
    var td;
    var sDato;
    var sAux;
    var tableMe = document.getElementById(id);
     //nTotRen= tableMe.
    for( var i = 0; i < arrDatos.length; i++){
        row = document.createElement("TR");
        row.id = "r" + ( i + nTotRen );
        if( i%2 == 0 ){
            row.className = "GridItem";
        }else{
            row.className = "GridSelectedItem";
        }
        for( var j = 0; j < arrTipo[0].length; j++){
            td = document.createElement( "TD" );
            td.setAttribute( "id", 'r' + ( i + nTotRen ) + 'c' + j );
            sDato = arrDatos[i][j];
            if( arrTipo[0][j] == "cadena" ){
                td.setAttribute("align","left" );
            }
            else if( arrTipo[0][j] == "numero" ){
                td.setAttribute("align","right" );
                sDato = lostFocusNum( sDato, 2 );
            }
             else if( arrTipo[0][j] == "moneda" ){
                td.setAttribute("align","right" );
                sDato = formatMoneda(sDato);
            }
            else if( arrTipo[0][j] == "fecha" ){
                td.setAttribute("align","center" );
                sAux = ifStrFechaValida( sDato );
                if ( "123456".indexOf( sAux ) == -1 ){
                    sDato = sAux;
                }
            }
            sDato +="";
            td.appendChild(document.createTextNode( sDato ));
            row.appendChild(td);
        }
        tbody.appendChild(row);
    }
    nTotRen = i + nTotRen
}
//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Funci�n que agrega renglones a una tabla dependiendo del filtro.
// @param id        Nombre de la tabla.
// @param arrDatos  Arreglo que contiene los datos a cargar en el grid.
// @param arrTipo   Arreglo que contiene el tipo de dato de las columnas.
// @param filtro    Elemento que permite identificar los registros a desplegar en la tabla.
// @return void.
// NOTA: La longitud de arrTipo, servir� para determinar el n�mero de columnas visibles en la tabla.
//       Los elementos del arreglo de datos que se encuentren despu�s, ser�n ocultos.
//-----------------------------------------------------------------------------------------------------------------------------------
function addSelectedRows(id, arrDatos, arrTipo, arrWidths){
    var tbody = document.getElementById(id).getElementsByTagName("TBODY")[0];
    var row;
    var td;
    var sDato;
    var sAux;
    var tableMe = document.getElementById(id);

    nContRess = 0;
    for( var i = 0; i < arrDatos.length; i++){
        row = document.createElement("TR");
        row.id = "r" + ( i + nTotRen );

        if(arrDatos[i][1] == "3") {
            row.setAttribute("bgColor","#fa9a98");
        } else {
            if( i < 20 ){
                row.setAttribute("bgColor","#ccdfe0");
            } else {
                row.setAttribute("bgColor","rgb(186,202,220)");
            }
        }
        if(arrDatos[i][1] == "1" || arrDatos[i][1] == "3") {
            nContRess++;
            for( var j = 11; j < arrDatos[i].length; j++){
                td = document.createElement( "TD" );
                td.setAttribute( "id", 'r' + ( i + nTotRen ) + 'c' + j );
                if( j < arrTipo[0].length ){ // Se verifica si el campo ser� visible o no
                    td.style.border ="0px solid rgb(0,0,0)";
                    td.style.color = "#000099";
                    td.style.width = arrWidths[0][j];
                    td.style.fontWeight = "normal";
                } else {
                    td.style.visibility = "hidden";
                }
                td.className = "texto";
                td.style.fontSize = "11";
                sDato = arrDatos[i][j];
                if( arrTipo[0][j] == "cadena" ){
                    td.setAttribute("align","left" );
                }
                else if( arrTipo[0][j] == "numero" ){
                    td.setAttribute("align","right" );
                    sDato = lostFocusNum( sDato, 2 );
                }
                else if( arrTipo[0][j] == "fecha" ){
                    td.setAttribute("align","center" );
                    sAux = ifStrFechaValida( sDato );
                    if ( "123456".indexOf( sAux ) == -1 ){
                        sDato = sAux;
                    }
                }
                sDato += "";
                td.appendChild(document.createTextNode( sDato ));
                row.appendChild(td);
            }
            tbody.appendChild(row);
        }
    }
}



//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Funci�n que agrega renglones a una tabla dependiendo del filtro.
// @param id        Nombre de la tabla.
// @param arrDatos  Arreglo que contiene los datos a cargar en el grid.
// @param arrTipo   Arreglo que contiene el tipo de dato de las columnas.
// @param filtro    Elemento que permite identificar los registros a desplegar en la tabla.
// @return void.
// NOTA: La longitud de arrTipo, servir� para determinar el n�mero de columnas visibles en la tabla.
//       Los elementos del arreglo de datos que se encuentren despu�s, ser�n ocultos.
//-----------------------------------------------------------------------------------------------------------------------------------
function addRowsFiltro(id, arrDatos, arrTipo, arrWidths,filtro){
    var tbody = document.getElementById(id).getElementsByTagName("TBODY")[0];
    var row;
    var td;
    var sDato;
    var sAux;
    var tableMe = document.getElementById(id);

    for( var i = 0; i < arrDatos.length; i++){
        row = document.createElement("TR");
        row.id = "r" + ( i + nTotRen );
        if( i%2 == 0 ){
            row.setAttribute("bgColor","rgb(186,202,220)");
        }else{
            row.setAttribute("bgColor","#ccdfe0");
        }

        if( filtro.indexOf( arrDatos[i][2] ) >-1 ) {
           for( var j = 0; j < arrTipo[0].length; j++){
            td = document.createElement( "TD" );
            td.setAttribute( "id", 'r' + ( i + nTotRen ) + 'c' + j );
            if( j < arrTipo[0].length ){ // Se verifica si el campo ser� visible o no
                td.style.border ="0px solid rgb(0,0,0)";
                td.style.color = "#000099";
                td.style.width = arrWidths[0][j];
                td.style.fontWeight = "normal";
            }else{
                td.style.visibility = "hidden";
            }
            td.className = "texto";
            td.style.fontSize = "11";

            sDato = arrDatos[i][j];
            if( arrTipo[0][j] == "cadena" ){
                td.setAttribute("align","left" );
            }
            else if( arrTipo[0][j] == "numero" ){
                td.setAttribute("align","right" );
                sDato = lostFocusNum( sDato, 2 );
            }
            else if( arrTipo[0][j] == "negrita" ){
                td.setAttribute("align","center" );
                td.style.fontWeight="700";

            }
             else if( arrTipo[0][j] == "moneda" ){
                td.setAttribute("align","right" );
                sDato = formatMoneda(sDato);

            }
            else if( arrTipo[0][j] == "fecha" ){
                td.setAttribute("align","center" );
                sAux = ifStrFechaValida( sDato );
                if ( "123456".indexOf( sAux ) == -1 ){
                    sDato = sAux;
                }
            }
            sDato += "";
            if(arrWidths[0][j]!="0px"){
                td.appendChild(document.createTextNode( sDato ));
                row.appendChild(td);
            }
         }
        tbody.appendChild(row);

        }//if

    }//for
    nTotRen = i + nTotRen


}


//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Funci�n que agrega el encabezado de una tabla.
// @param id         Nombre de la tabla.
// @param arrTextos  Arreglo que contiene los textos de encabezado.
// @param arrWidths  Arreglo que contiene el ancho de las columnas.
// @return void.
//-----------------------------------------------------------------------------------------------------------------------------------
function addCabecera(id, arrTextos, arrWidths){
    var tbody = document.getElementById(id).getElementsByTagName("TBODY")[0];
    var row;
    var td;
    var sDato;
    var sAux;
    var tableMe = document.getElementById(id);


        row = document.createElement("TR");
        row.id = "rCabecera";

        row.setAttribute("border","1");
        row.setAttribute("bgColor","#003399");
        row.setAttribute("bordercolor","#ffffff");
        row.setAttribute("bordercolordark","#ffffff");
        row.setAttribute("bordercolorlight","#ffffff");

        for( var j = 0; j < arrTextos[0].length; j++){
            td = document.createElement( "TD" );
            td.setAttribute( "id", 'r' + ( i + nTotRen ) + 'c' + j );
            td.style.border ="1px solid rgb(0,0,0)";
            td.setAttribute("align","center" );
            td.style.width = arrWidths[0][j];
            td.style.color = "white";
            td.style.fontWeight = "bold";
            sDato = arrTextos[0][j];

            if(arrWidths[0][j]!="0px"){
                td.appendChild(document.createTextNode( sDato ));
                row.appendChild(td);
               }
         }
    tbody.appendChild(row);

}

//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Convierte d�as y n�meros para propiedades de arreglos.
// @param cValue    Dato a convertir.
// @return obj      El dato convertido.
//-----------------------------------------------------------------------------------------------------------------------------------
function setDataType(cValue) {
    // Esta funci�n convierte d�as y n�meros para propiedades de arreglos
    var isDate = new Date(cValue);
    if (isDate == "NaN") {
        if (isNaN(cValue)) {
            // El valor es una cadena, lo convierte a mayusculas para sortear de la A-Z
            cValue = cValue.toUpperCase();
            return cValue;
        }else{
            // El valor es un n�mero, para prevenir un sorteo por cadena del n�mero
            // adiciona un d�gito que es la suma del d�gito m�s la longitud del
            // n�mero cuando este es una cadena
            var myNum;
            myNum = String.fromCharCode(48 + cValue.length) + cValue;
            return myNum;
        }
    }else{
        // El valor a sortear es una fecha, remueve todo de la puntuaci�n y retorna el n�mero de la cadena
        // ( 1 - 10 - 11 - 2 - 3 - 4 - 41 - 5  etc.)
        var myDate = new String();
        myDate = isDate.getFullYear() + " " ;
        myDate = myDate + isDate.getMonth() + " ";
        myDate = myDate + isDate.getDate(); + " ";
        myDate = myDate + isDate.getHours(); + " ";
        myDate = myDate + isDate.getMinutes(); + " ";
        myDate = myDate + isDate.getSeconds();
        //myDate = String.fromCharCode(48 + myDate.length) + myDate;
        return myDate ;
    }
}


//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Funci�n que ordena los renglones de una tabla, de acuerdo a una columna seleccionada.
// @param col           No. de columna por la que se va a ordenar.
// @param tableToSort   Tabla que ser� ordenada.
// @return void.
//-----------------------------------------------------------------------------------------------------------------------------------
function sortTable(col, tableToSort, arrTipo) {
    var iCurCell = col + tableToSort.cols;
    var totalRows = tableToSort.rows.length;
    var bSort = 0;
    var colArray = new Array();
    var oldIndex = new Array();
    var indexArray = new Array();
    var bArray = new Array();
    var newRow;
    var newCell;
    var i;
    var c;
    var j;

    // ** Popula el arreglo "colArray" con el contenido de la columna seleccionada
    for ( i=1; i < tableToSort.rows.length; i++ ) {
        colArray[ i - 1 ] = setDataType( tableToSort.cells( iCurCell ).innerText );
        iCurCell = iCurCell + tableToSort.cols;
    }
    // ** Copia el arreglo para comparar despu�s del sorteo
    for (i=0; i < colArray.length; i++) {
        bArray[i] = colArray[i];
    }
    // ** Sortea los renglones de la columna
    colArray.sort();
    for (i=0; i < colArray.length; i++) { // Recorre atravez del nuevo arreglo sorteado
        indexArray[i] = (i+1);
        for(j=0; j < bArray.length; j++) { // Recorre atravez del arreglo viejo
            if (colArray[i] == bArray[j]) {  // Cuando el elemento en el viejo y nuevo arreglo empatan almacena el
                // n�mero de renglon actual en la posici�n en el nuevo arreglo ordenado. tambi�n los renglones pueden ser movidos....
                // Estar seguro que el n�mero de rengl�n actual no est� listo en el nuevo arreglo ordenado
                for (c=0; c<i; c++) {
                    if ( oldIndex[c] == (j+1) ) {
                      bSort = 1;
                    }
                }
                if (bSort == 0) {
                    oldIndex[i] = (j+1);
                }
                bSort = 0;
            }
        }
    }
    // ** Para el sorteado completo, adiciona un nuevo rengl�n para base de la tabla ....
    for ( i=0; i<oldIndex.length; i++ ) {
        newRow = tableToSort.insertRow();
        newRow.setAttribute( "id", "r" + i );
        if( i%2 == 0 ){
            newRow.setAttribute("bgColor","rgb(186,202,220)");
        }else{
            newRow.setAttribute("bgColor","#ccdfe0");
        }
        for (c=0; c<tableToSort.cols; c++) {
            newCell = newRow.insertCell();
            newCell.setAttribute("id", 'r' + i+'c'+c );
            if( c < arrTipo[0].length ){ // Se verifica si el campo ser� visible o no
                newCell.style.border ="0px solid rgb(0,0,0)";
                newCell.style.color = "#000099";
                newCell.style.fontWeight = "normal";
            }else{
                newCell.style.visibility = "hidden";
            }
            newCell.appendChild(document.createTextNode( tableToSort.rows(oldIndex[i]).cells(c).innerHTML ));
            newCell.className = "texto";
            newCell.style.fontSize = "11";
        }
    }
    //Mover el nuevo rengl�n al tope de la tabla ....
    for (i=1; i<totalRows; i++) {
        tableToSort.moveRow((tableToSort.rows.length -1),1);
    }
    //Elimina los renglones viejos del inferior de la tabla ....
    for (i=1; i<totalRows; i++) {
        tableToSort.deleteRow();
    }
}


//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Funci�n le pone color al font y al fondo.
// @param id         id del objeto.
// @param backColor  Color de fondo.
// @param fontColor  Color del font.
// @return void.
//-----------------------------------------------------------------------------------------------------------------------------------
function rowColor(id,backColor,fontColor) {
        document.getElementById(id).style.backgroundColor = backColor;
        document.getElementById(id).style.color = fontColor;
        document.getElementById(id).style.fontweight = "lighter";
}


//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Funci�n que verifica si se encuentra sobre alguna celda del table.
// @param e     Evento
// @return void.
//-----------------------------------------------------------------------------------------------------------------------------------
function mouseOver( strTable, e) {
    var tmp = event.srcElement.id;
    var strRen = tmp.substring( tmp.indexOf( 'r' ) + 1, tmp.indexOf( 'c' ) );
    var strCol = tmp.substr( tmp.indexOf( 'c' ) + 1 )
    if( parseInt( strRen + strCol ) >= 0 ) {
        rowColor( "r" + strRen, "gray","white");
    }
}




//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Funci�n que verifica cuando pierde el foco la celda del table.
// @param e     Evento
// @return void.
//-----------------------------------------------------------------------------------------------------------------------------------
function mouseOut( strTable, e) {
    var tmp = event.srcElement.id;
    var strRen = tmp.substring( tmp.indexOf( 'r' ) + 1, tmp.indexOf( 'c' ) );
    var strCol = tmp.substr( tmp.indexOf( 'c' ) + 1 )
    if( parseInt( strRen + strCol ) >= 0 ) {
        if( strRen % 2 == 0 ){
            rowColor( "r" + strRen, "rgb(186,202,220)", "black");
        }else{
            rowColor( "r" + strRen, "#ccdfe0", "black");
        }
    }
}
function deselRenglon(pstrRenAnt, e)
{
        if(sRen+"" == "undefined" || sRen.toString() == "" )
            return "";
        var strRen = sRen;

        rowColor( "r" + strRen, "gray","white");
        if( parseInt( strRen ) >= 0 ){
            if( pstrRenAnt % 2 == 0 ){
                    rowColor( "r" + strRen, "#D2B8B7", "black");
            }else{
                    rowColor( "r" + strRen, "#ffffff", "black");
            }
        }
        return "";
}
var colorAnt="";
function retColorAnt(arreglo,e){
var tmp = event.srcElement.id;
var strRen = tmp.substring( tmp.indexOf( 'r' ) + 1, tmp.indexOf( 'c' ) );

if(arreglo[strRen][18] == "S")
    colorAnt=document.getElementById("r" + strRen).getAttribute("bgColor");
else
    colorAnt="";
}
//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Marca con color el rengl�n seleccionado y desmarca el rengl�n seleccionado anteriormente.
// @param pstrRenAnt     Rengl�n anteriormente seleccionado
// @param e              Evento
// @return               Rengl�n seleccionado.
//-----------------------------------------------------------------------------------------------------------------------------------
function selRenglon( pstrRenAnt, e) {
    var tmp = event.srcElement.id;
    var strRen = tmp.substring( tmp.indexOf( 'r' ) + 1, tmp.indexOf( 'c' ) );
    var strCol = tmp.substr( tmp.indexOf( 'c' ) + 1 )
    if( parseInt( strRen + strCol ) >= 0 ) {
        rowColor( "r" + strRen, "gray","white");
        if( parseInt( pstrRenAnt ) >= 0 && strRen != pstrRenAnt ){
            if( pstrRenAnt % 2 == 0 ){
                    rowColor( "r" + pstrRenAnt, "#DFDFDF", "black");
            }else{
                    rowColor( "r" + pstrRenAnt, "transparent", "black");
            }
        }
        return strRen;
    }else{
        return pstrRenAnt;
    }
}


//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Marca con color el rengl�n seleccionado y desmarca el rengl�n seleccionado anteriormente.
// @param pstrRenAnt     Rengl�n anteriormente seleccionado
// @param e              Evento
// @return               Rengl�n seleccionado.
//-----------------------------------------------------------------------------------------------------------------------------------
function selRowIndex( pstrRenAnt, e ) {
    var tmp = event.srcElement.id;
    var strRen = tmp.substring( tmp.indexOf( 'r' ) + 1, tmp.indexOf( 'c' ) );
/*    var strCol = tmp.substr( tmp.indexOf( 'c' ) + 1 )
    if( parseInt( strRen + strCol ) >= 0 ) {
        rowColor( "r" + strRen, "gray","white");
        if( parseInt( pstrRenAnt ) >= 0 && strRen != pstrRenAnt ){
            if( pstrRenAnt % 2 == 0 ){
                rowColor( "r" + pstrRenAnt, "rgb(186,202,220)", "black");
            }else{
                rowColor( "r" + pstrRenAnt, "#ccdfe0", "black");
            }
        }*/
        return strRen;
/*    }else{
        return pstrRenAnt;
    }*/
}


//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Funci�n que obtiene los valores del registro y los presenta en los campos de captura.
// @param e     Evento
// @return void.
// NOTA: Todos los objetos que se quieran incluir en la sincron�a con el grid, deber�
//            comenzar el nombre con "_".
//-----------------------------------------------------------------------------------------------------------------------------------
function getRowValue(e) {
  var tmp = event.srcElement.id;
  var strRen = tmp.substring( tmp.indexOf( 'r' ) + 1, tmp.indexOf( 'c' ) );
  var strCol = tmp.substr( tmp.indexOf( 'c' ) + 1 );
  if( parseInt( strRen + strCol ) >= 0 ){
      var sAux;
      for(var i = 0; i < document.forms[0].length; i++) {
          sAux = document.forms[0].elements[i].name;
          if( sAux.substring( 0, 1) == "_" ){
              document.forms[0].elements[i].value = document.getElementById( 'r' + strRen + 'c' + i ).firstChild.nodeValue;
          }
      }
      selectedCell = tmp.substr( tmp.indexOf( 'c' ) + 1 );
      setTimeout("document.forms[0].elements[selectedCell].select()",100);
      return strRen;
  }else{
      return "";
  }
}


//-----------------------------------------------------------------------------------------------------------------------------------
// Obtiene el n�mero de rengl�n seleccionado.
//-----------------------------------------------------------------------------------------------------------------------------------
// modificado
function getRow(e) {
    var tmp = event.srcElement.id;
    var strRen = tmp.substring( tmp.indexOf( 'r' ) + 1, tmp.indexOf( 'c' ) );
    var strCol = tmp.substr( tmp.indexOf( 'c' ) + 1 );
    if( parseInt( strRen + strCol ) >= 0 ){
        return strRen;
    }else{
        return "";
    }
}


//-----------------------------------------------------------------------------------------------------------------------------------
// Descripci�n: Funci�n que actualiza los datos de los campos al grid.
// @param String     Renglon a modificar
// @param String     Arreglo que contiene el tipo de dato de cada columna
// @return void.
//-----------------------------------------------------------------------------------------------------------------------------------
function changeRow( psRen, arrTipo ) {
  var sAux;
  if(psRen == "" || psRen == null ) return;

  for( var i = 0, j = 0; i < document.forms[ 0 ].length; i++ ) {
      sAux = document.forms[0].elements[i].name;
      if( sAux.substring( 0, 1) == "_" ){
          if( document.getElementById( 'r' + psRen + 'c' + i ).firstChild.nodeValue != document.forms[ 0 ].elements[ i ].value && i >= 0 ) {
              if(arrTipo[0][ j ] == "numero" ){
                  document.getElementById( 'r' + psRen + 'c' + i ).firstChild.nodeValue = lostFocusNum(document.forms[ 0 ].elements[ i ].value, 2);
//                  document.getElementById( 'r' + psRen + 'c' + (arrTipo[0].length ) ).firstChild.nodeValue = "X";
                  j++;
              }else if(arrTipo[0][ j ] == "cadena" ){
                  document.getElementById( 'r' + psRen + 'c' + i ).firstChild.nodeValue = document.forms[ 0 ].elements[ i ].value;
//                  document.getElementById( 'r' + psRen + 'c' + (arrTipo[0].length ) ).firstChild.nodeValue = "X";
                  j++;
              }else if(arrTipo[0][j] == "fecha" ){
                  document.getElementById( 'r' + psRen + 'c' + i ).firstChild.nodeValue = lostFocusDate( document.forms[ 0 ].elements[ i ].value );
//                  document.getElementById( 'r' + psRen + 'c' + (arrTipo[0].length ) ).firstChild.nodeValue = "X";
                  j++;
              }
          }
      }
  }
}
/** Descripci�n: Muestra el jsp para el manejo de listbox
 * @return
 */
function openManejoLists(strVentana,lstName1,lstTitulo1,lstName2,lstTitulo2,strClaveCatalogo,strDesCatalogo,strCatalogo,strFechaInicio,strFechaFin,strFiltroCatalogo,strClaveTabla,strTabla,strFiltroTabla,txtDestino,txtClavesInicio,concluido,padre)
{
        var paramsList =   "?strVentana="+strVentana+"&" +
                         "lstName1="+lstName1+"&" +
                         "lstTitulo1="+lstTitulo1+"&" +
                         "lstName2="+lstName2+"&" +
                         "lstTitulo2="+lstTitulo2+"&" +
                         "strClaveCatalogo="+strClaveCatalogo+"&" +
                         "strDesCatalogo="+strDesCatalogo+"&" +
                         "strCatalogo="+strCatalogo+"&" +
                         "strFechaInicio="+strFechaInicio+"&"+
                         "strFechaFin="+strFechaFin+"&" +
                         "strFiltroCatalogo= "+strFiltroCatalogo+"&"+
                         "strClaveTabla="+strClaveTabla+"&"+
                         "strTabla="+strTabla+"&"+
                         "strFiltroTabla="+strFiltroTabla+"&"+
                         "txtDestino="+txtDestino+"&"+
                         "txtClavesInicio="+txtClavesInicio+"&"+
                         "concluido="+concluido+"&"+
                         "padre="+padre;
        var url = "../general/manejoLists.jsp"+paramsList;
        var p;

        AnchoScreen = screen.width;
        AltoScreen = screen.height;

          Ancho = 720;
        Alto = 230;

        LeftPosition = (AnchoScreen) ? (AnchoScreen-Ancho)/2 : 0;
        TopPosition = (AltoScreen) ? (AltoScreen-Alto)/2 : 0;

        p = "toolbar=0, location=0, menubar=0, status=0, resizable=0, ";
        p += "top = " + TopPosition + " , left = " + LeftPosition + ", width = " + Ancho +",     height = " + Alto;
        var x = window.open(url, "", p, true);
}

/** Descripci�n: Muestra el jsp de download
 * @return
 */
function openDownload(intControl,strExpediente,strNomQuejoso,intPestana,strNumAsunto)
{
        var paramsList =   "?intControl="+intControl +
                            "&strExpediente="+strExpediente+
                           "&strNomQuejoso="+strNomQuejoso+
                           "&intPestana="+intPestana+
                           "&strNumAsunto="+strNumAsunto;

        var url = "../general/download.jsp"+paramsList;
        var p;

        AnchoScreen = screen.width;
        AltoScreen = screen.height;

          Ancho =380;
        Alto = 150;

        LeftPosition = (AnchoScreen) ? (AnchoScreen-Ancho)/2 : 0;
        TopPosition = (AltoScreen) ? (AltoScreen-Alto)/2 : 0;

        p = "toolbar=0, location=0, menubar=0, status=0, resizable=0, ";
        p += "top = " + TopPosition + " , left = " + LeftPosition + ", width = " + Ancho +",     height = " + Alto;

        var x = window.open(url, "", p, true);
}
function ocultaVentana(wnd){
wnd.moveTo(2000,2000);
}
function muestraVentana(wnd){
wnd.moveTo(0,0);
//wnd.focus();
}

function formatMoneda(num) {
    if(num.toString()=="")
        return "";

    num = num.toString().replace(/\$|\,/g,'');
    if(isNaN(num))
    num = "0";
    sign = (num == (num = Math.abs(num)));
    num = Math.floor(num*100+0.50000000001);
    cents = num%100;
    num = Math.floor(num/100).toString();
    if(cents<10)
    cents = "0" + cents;
    for (var i = 0; i < Math.floor((num.length-(1+i))/3); i++)
    num = num.substring(0,num.length-(4*i+3))+','+
    num.substring(num.length-(4*i+3));

    return (((sign)?'':'-') +  num + '.' + cents);
}

function formatFolio(num) {
    if(num.toString()=="")
        return "";

    num = num.toString().replace(/\$|\,/g,'');
    if(isNaN(num))
    num = "0";
    sign = (num == (num = Math.abs(num)));
    num = Math.floor(num*100+0.50000000001);
    cents = num%100;
    num = Math.floor(num/100).toString();
    if(cents<10)
    cents = "0" + cents;

    return num;

}


function replaceAll(oldStr,findStr,repStr) {
  if(oldStr == "" || oldStr == null)
      return;

  var srchNdx = 0;  // srchNdx will keep track of where in the whole line
                    // of oldStr are we searching.
  var newStr = "";  // newStr will hold the altered version of oldStr.
  while (oldStr.indexOf(findStr,srchNdx) >= 0)
                    // As long as there are strings to replace, this loop
                    // will run.
  {
    newStr += oldStr.substring(srchNdx,oldStr.indexOf(findStr,srchNdx));
                    // Put it all the unaltered text from one findStr to
                    // the next findStr into newStr.
    newStr += repStr;
                    // Instead of putting the old string, put in the
                    // new string instead.
    srchNdx = (oldStr.indexOf(findStr,srchNdx) + findStr.length);
                    // Now jump to the next chunk of text till the next findStr.
  }
  newStr += oldStr.substring(srchNdx,oldStr.length);
                    // Put whatever's left into newStr.
  return newStr;
}

/** Descripcion: M�todo que permite iniciar nueva session
* 	@return
**/
function iniciar(){
    var p;
    var url;

    AnchoScreen = screen.width;
    AltoScreen = screen.height;
    Ancho = AnchoScreen-10;
    Alto = AltoScreen-170;
    LeftPosition = 0;
    TopPosition = 0;
    p = "toolbar=1, location=1, menubar=1, status=1, resizable=1, scrollbars= 1, ";
    p += "top = 0 , left =0, width = " + Ancho +", height = " + Alto;
    var locacion = self.parent.location;
    var locacionAux = locacion.toString().substring(0,locacion.toString().indexOf("ampcont/"));

    //Si se desea iniciar sesi�n desde index.jsp
    if(locacion.toString().indexOf("index.jsp")>-1){
        window.document.form1.reset();
        return;
    }

    //En otro caso se env�a a index.jsp
    url = locacionAux + "ampcont/";
    var x = window.open(url,"", p, true);
    x.focus();
    window.self.parent.close();
}

/** Descripcion: M�todo que ejecuta la salida de la aplicacion
* 	@return
**/
function salir(){
    var locacion = self.parent.location;
    //Si se desea terminar sesi�n desde index.jsp
    if(locacion.toString().indexOf("index.jsp")>-1){
        window.opener=self;
        window.close();
    }else{
        window.self.parent.close();
    }
}

/** Descripcion: M�todo que ejecuta la ayuda de la aplicacion
* 	@return
**/
function ayuda(){
    alert("Ayuda");
}


/** Descripcion: M�todo para guardar datos
*
*/
function guardar(){
    window.parent.mainFrame.booValidaGuardar();
}

/** Descripcion: M�todo para limpiar datos
*
*/
function limpiar(){
}

/** Descripcion: M�todo para regresar a la pagina de busqueda
*
*/
function consulta(){
    window.parent.mainFrame.location="frmInicio.jsp"
}

/** Descripcion: M�todo para regresar a la pagina de resultados
*
*/
function resultados(){
    window.parent.mainFrame.location="frmResultados.jsp"
}


/** Descripcion: M�todo que regarga el frame de encabezado
*
*/
function cargaEncabezado(){
    window.parent.topFrame.document.execCommand('refresh');
}

/** Descripci�n: M�todo que valida fechas requeridas previa a la de captura
* @param fechaIni: objeto con la fecha previa requerida a la de captura actual
* @param fechaFin: objeto con la fecha de captura actual
* @param mensaje: cadena de mensaje a desplegar
* @retur
*/
function fechaPrevia(fechaIni,fechaFin,mensaje){
    if(fechaFin.value != "" && fechaIni.value == ""){
        alert(mensaje);
        fechaIni.focus();
    }
}


/** Descripci�n : M�todo que compara fechas
* @param fechaIni: objeto con la fecha inicial con formato dd/MMM/yyyy
* @param fechaFin: objeto con la fecha final con formato dd/MMM/yyyy
* @param mensaje:  cadena de mensaje a desplegar
* @return
*/
function comparaFecha(fechaIni,fechaFin,mensaje){
    if(!booComparaFecha(fechaIni,fechaFin)){
        alert(mensaje);
        fechaFin.value="";
        fechaFin.focus();
        return false;
    }
    return true;

}

/* Descripci�n: M�todo que verifica que la primer fecha sea menor o igual a la segunda
* @param FechaIni: objeto con la fecha inicial
* @param FechaFin: Objeto con la fecha final
* @return true  si FechaFin mayor o igual a FechaIni, false en caso contrario
*/
function booComparaFecha( FechaIni, FechaFin ) {

    if(FechaFin.value == "")
        return true;

    var strFechaIni = FechaIni.value.split("/");
    var strFechaFin = FechaFin.value.split("/");
    //var strMeses = "ENE|FEB|MAR|ABR|MAY|JUN|JUL|AGO|SEP|OCT|NOV|DIC|";

    //compara a�os
    if(Number(strFechaIni[2]) > Number(strFechaFin[2]) ){
        return false;
    }
    if(Number(strFechaIni[2]) < Number(strFechaFin[2]) )
        return true;

    //compara meses
    /*if ( ( (strMeses.indexOf(strFechaIni[1] + "|") + 4 ) / 4 ) >
         ( (strMeses.indexOf(strFechaFin[1] + "|") + 4 ) / 4 ) )
         return false;
    if ( ( (strMeses.indexOf(strFechaIni[1] + "|") + 4 ) / 4 ) <
         ( (strMeses.indexOf(strFechaFin[1] + "|") + 4 ) / 4 ) )
         return true;
    */
    //compara meses
    if(Number(strFechaIni[1]) > Number(strFechaFin[1]))
        return false;
    if(Number(strFechaIni[1]) < Number(strFechaFin[1]))
        return true;


    //compara dias
    if(Number(strFechaIni[0]) > Number(strFechaFin[0]) ){
        return false;
    }
    if(Number(strFechaIni[0]) < Number(strFechaFin[0]) ){
        return true;
    }

    //son iguales
    return true;
}

/** Descripci�n: M�todo que manipula un objeto de una forma.
* @param pstrTipoObjeto: Tipo del objeto a manipular
* @param pstrCamposOcultos: Objetos que no se van a manipular
* @param : tipo Forma padre
* @param pstrAccion: L = Limpiar  H = Habilitar  I = Inhabilitar  O =
Ocultar  P = Presentar  V = Validar
* @return
*/
function manipulaObj(pstrCampos, pfrmForma, pstrAccion) {
  var intCampos = pfrmForma.elements.length;
  var elementos = pfrmForma.elements;
  if (pstrCampos.length == 0) {
    for (var i = 0; i < intCampos; i++) {
      if (elementos[i].type != 'hidden') {
        if (pstrAccion == "L") {
          if(elementos[i].type == 'select-one') {
            elementos[i].selectedIndex = -1;
          }
          else if (elementos[i].type == 'text') {
            elementos[i].value == "";
          }
          else if (elementos[i].type == 'checkbox' || elementos[i].type =='radio') {
            elementos[i].checked = false;
          }
        }
        if (pstrAccion == "H") {
          if(elementos[i].type == 'select-one') {
            elementos[i].style.backgroundColor = "#AAAAAA";
            elementos[i].disabled = false;
          }else if (elementos[i].type == 'text' || elementos[i].type == 'textarea') {
            elementos[i].readOnly = false;
          }else
            elementos[i].disabled = false;
        }
        if (pstrAccion == "I") {
          if(elementos[i].type == 'select-one') {
            elementos[i].style.backgroundColor = "#DCDCDC";
            elementos[i].disabled = true;
          }else if (elementos[i].type == 'text' || elementos[i].type == 'textarea') {
            elementos[i].readOnly = true;
          }else
            elementos[i].disabled = true;
        }
        if (pstrAccion == "O") {
          elementos[i].style.visibility = 'hidden';
        }
        if (pstrAccion == "P") {
          elementos[i].style.visibility = 'visible';
        }
        if (pstrAccion == "VV") {
          if(elementos[i].type == 'select-one') {
            if(elementos[i].options[elementos[i].selectedIndex].text.indexOf("*") >= 0) {
              alert("El concepto no puede utilizarse, dado que su vigencia expir�");
              elementos[i].focus();
              return true;
            }
          }
        }
        if (pstrAccion == "V") {
          if(elementos[i].type == 'select-one') {
            if (elementos[i].selectedIndex == -1) {
              alert("Campo requerido");
              elementos[i].focus();
              return true;
            }
          }
          else if (elementos[i].type == 'text' || elementos[i].type == 'textarea') {
            if (elementos[i].value == "") {
              alert("Campo requerido");
              elementos[i].focus();
              return true;
            }
          }
          else if (elementos[i].type == 'checkbox') {
            if (elementos[i].checked == false) {
              alert("Campo requerido");
              elementos[i].focus();
              return true;
            }
          }
        }
        if (pstrAccion == "F") {
            if (elementos[i].type == 'text') {
                elementos[i].value = elementos[i].value.replace(/\$|\,/g,'')
                elementos[i].value = elementos[i].value.replace(/\./g,'.')
            }
        }
      }
    }
  }
  else {
    var strSeparada = pstrCampos.split(',');
    for(j = 0; j < strSeparada.length; j++) {
      for (var i = 0; i < intCampos; i++) {
        var nombreElemento = elementos[i].name;
        if (strTrim(strSeparada[j]) == nombreElemento) {
          if (elementos[i].type != 'hidden') {
            if (pstrAccion == "L") {
              if(elementos[i].type == 'select-one') {
                elementos[i].selectedIndex = -1;
                break;
              }
              else if (elementos[i].type == 'text' || elementos[i].type == 'textarea') {
                elementos[i].value = "";
                break;
              }
              else if (elementos[i].type == 'checkbox' || elementos[i].type =='radio') {
                elementos[i].checked = false;
                break;
              }
            }
            if (pstrAccion == "H") {
              if(elementos[i].type == 'select-one') {
                elementos[i].style.backgroundColor = "#751513";
                elementos[i].disabled = false;
              }else if (elementos[i].type == 'text' || elementos[i].type == 'textarea') {
                elementos[i].readOnly = false;
              }else
                elementos[i].disabled = false;
              break;
            }
            if (pstrAccion == "I") {
              if(elementos[i].type == 'select-one') {
                elementos[i].style.backgroundColor = "#DCDCDC";
                elementos[i].disabled = true;
              }else if (elementos[i].type == 'text' || elementos[i].type == 'textarea') {
                elementos[i].readOnly = true;
              }else
                elementos[i].disabled = true;
              break;
            }
            if (pstrAccion == "O") {
              elementos[i].style.visibility = 'hidden';
              break;
            }
            if (pstrAccion == "P") {
              elementos[i].style.visibility = 'visible';
              break;
            }
            if (pstrAccion == "VV") {
              if(elementos[i].type == 'select-one') {
                if(elementos[i].options[elementos[i].selectedIndex].text.indexOf("*") >= 0) {
                  alert("El concepto no puede utilizarse, dado que su vigencia expir�");
                  elementos[i].focus();
                  return true;
                }
              }
            }
            if (pstrAccion == "V") {
              if(elementos[i].type == 'select-one') {
                if (elementos[i].selectedIndex == -1 || elementos[i].selectedIndex== 0) {
                  alert("Campo requerido");
                  elementos[i].focus();
                  return true;
                }
              }
              else if (elementos[i].type == 'text' || elementos[i].type == 'textarea') {
                if (elementos[i].value == "") {
                  alert("Campo requerido");
                  elementos[i].focus();
                  return true;
                }
              }
              else if (elementos[i].type == 'checkbox') {
                if (elementos[i].checked == false) {
                  alert("Campo requerido");
                  elementos[i].focus();
                  return true;
                }
              }
            }
            if (pstrAccion == "F") {
                if (elementos[i].type == 'text') {
                    elementos[i].value = elementos[i].value.replace(/\$|\,/g,'')
                elementos[i].value = elementos[i].value.replace(/\../g,'.')
                }
            }
          }
        }
      }
    }
  }
}

	function jsRequeridos(pstrCampos, pfrmForma){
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
					          return false;
					        }
					    } else if(elementos[i].type == 'select-one') {
				            if (elementos[i].selectedIndex <= 0) {
				              return false;
				            }
				        }
				        else if (elementos[i].type == 'checkbox') {
				            if (elementos[i].checked == false) {
				              return false;
				            }
				        }
					}
				}
			}		
		}
		return true;
	}

function encuentraValor(pstrPatron, pstrValorBusqueda) {
    var strSeparada = pstrPatron.split(',');
    for(j = 0; j < strSeparada.length; j++) {
        if (strTrim(strSeparada[j]) == pstrValorBusqueda) {
                return true;
        }
    }
    return false;
}

 /** Descripcion: M�todo que implementa la seguridad.
 *  @param  seguridad La cadena que contiene los objetos que implican seguridad
 */
 function js_ValidaRestricciones(form1,strObjetos,strRestricciones){
    if(strObjetos == "" || strRestricciones == "")
              return;
           var arrObjetos = strObjetos.split(',');
           var arrRestricciones = strRestricciones.split(',');
    for(i=0;i<arrObjetos.length;i++){
            if(form1 == "") obj = eval(arrObjetos[i]);
            else obj = eval(form1.name + "." +arrObjetos[i]);
            if(arrRestricciones[i] == "I"){
                    if(obj != null)
                    obj.style.visibility = "hidden";
            }
            else if(arrRestricciones[i] == "D"){
                if(obj != null){
                        obj.disabled = true;
                        obj.onclick = deshabilita;
                }
            }
    }

}
function deshabilita(){
   return false;
}
/**
*	Descripci�n: M�todo que valida el monto maximo capturable
*/
function jsValidaMontoMaximo(objMonto,objMontoAnterior,intMontoMaximo,objComboMateria){

    var intMontoAnteriorAux;
    var intValorMonto = objMonto.value;


    if(intValorMonto !="" && !objMonto.disabled && !objMonto.readOnly){
        //Se eliminan los caracteres de formato moneda
        intValorMonto=replaceAll(intValorMonto,",","");
        intValorMonto=replaceAll(intValorMonto,"$","");

        intMontoAnteriorAux = objMontoAnterior.value;
        objMontoAnterior.value = intValorMonto;

        if(Number(intValorMonto) > Number(intMontoMaximo)){
            if(Number(intMontoAnteriorAux) == Number(intValorMonto)){
                intValorMonto = Number(intValorMonto);
            }else{
                intValorMonto = "";
                if(!objMonto.disabled && !objMonto.readOnly){
                    //Si es requerido el campo segun el tipo de materia del juicio
                    //if (objComboMateria.options(objComboMateria.selectedIndex).id == "S") {
                        //Si est� borrado el campo por exceder el parametro suc_paramsis.d_valcharpar donde n_idparam=39
                        if (intValorMonto == "") {
                            alert("Favor de confirmar monto proporcionado, capt�relo nuevamente");
                            objMonto.focus();
                        }
                    //}
                }
            }
        }
    }
    return intValorMonto;
}


/**
*	Descripci�n: M�todo que env�a un mensaje si el monto es requerido y excedi� el valor
*	indicado por el par�metro suc_paramsis.d_valcharpar donde n_idparam=39
*/
function js_ValidaMensajeRequerido(objMonto, objComboMateria){

    var intValorMonto = objMonto.value;

    if(!objMonto.disabled && !objMonto.readOnly){
        //Si es requerido el campo segun el tipo de materia del juicio
        if (objComboMateria.options(objComboMateria.selectedIndex).id == "S") {
            //Si est� borrado el campo por exceder el parametro suc_paramsis.d_valcharpar donde n_idparam=39
            if (intValorMonto == "") {
                alert("Favor de confirmar monto proporcionado, capt�relo nuevamente");
                //objMonto.focus();
            }
        }
    }

}


/**
* Descripci�n: M�todo que ejecuta la llamada al calendario
*/
function MuestraCalendario(obj,Path,booRestringe)
{
      if(booRestringe == true) strPagina = "calendario.jsp";
       else strPagina = "calendario_nv.jsp";
    //objFecha = obj;
    if (Path != null) var strURL = Path + strPagina + "?booRestringe="+booRestringe;
    else var strURL = strPagina + "?booRestringe="+booRestringe;
    //var winCalendario= window.showModalDialog (strURL,"winCalendario","width=250,Height=200");
    var winCalendario = window.showModalDialog (strURL,self,"dialogHeight: 185px; dialogWidth: 180px; center: on; resizable: no; status: no;");

    if (typeof strFecha != 'undefined'){
    	if(strFecha != null) obj.value = strFecha; //document.all[objFecha].value = strFecha
    }
}

/**
* Descripci�n: M�todo que ejecuta la llamada al calendario
*/
function MuestraCalendarios(obj,Path,booRestringe)
{
    if(booRestringe == true) {
    	strPagina = "calendariovar.jsp";
    } else{ 
    	strPagina = "calendariovar_nv.jsp";
    }
    //objFecha = obj;
    
    if (Path != null){
    	 var strURL = Path + strPagina + "?booRestringe="+booRestringe;
    } else { 
    	var strURL = strPagina + "?booRestringe="+booRestringe;
    }
    //var winCalendario= window.showModalDialog (strURL,"winCalendario","width=250,Height=200");
    var winCalendario = window.showModalDialog (strURL,self,"dialogHeight: 225px; dialogWidth: 190px; center: on; resizable: no; status: no;");
    if(strFecha != null) 
    	obj.value = strFecha; //document.all[objFecha].value = strFecha
}

/**
 * Descripci�n: M�todo que se encarga de hacer la validacion de una direccion mail
 * @return boolean
 */
function validarEmail(email) {
 if(email.disabled || email.readOnly)
     return;

  var valor = email.value;
  valor = valor.replace(/[ ]+/g, "");//remplaza varios blancos
  valor = valor.replace(/^ /,"");//remplaza el primer caracter en blanco
  valor = valor.replace(/ $/,"");//remplaza el ultimo carcter en blanco
  if (/^\w+([\.-]?\w+)*@\w+([\.-]?\w+)*(\.\w{2,3})+$/.test(valor)){
    return true;
  } else {
    alert("La direcci�n de email es incorrecta:" + valor);
    email.value = "";
    return false;
  }
}

//Valida si un valor es mayor a cero
function booMayorCero(dato){
    var valor= dato.value;
    if(valor == "")
        return false;
    valor=parseFloat(valor);
    return (valor>0 ? true : false);
}

//Valida si un valor es mayor o igual a cero
function booMayorIgualCero(dato){
    var valor= dato.value;
    if(valor == "")
        return false;
    valor=parseFloat(valor);
    return (valor>=0 ? true : false);
}
var arrComponente = new Array();
var wncotizador = null;
function MM_procesandoInfo() {
    var i = 0;
    var j = 0;

    while(document.forms[0].elements[i] != null) {

        if(!document.forms[0].elements[i].disabled) {
            arrComponente[j] = document.forms[0].elements[i];
            j++;
        }
        i++;
    }

    for(i =0; i< arrComponente.length ; i++) {
            arrComponente[i].oldOnClick = arrComponente[i].onclick;
                arrComponente[i].onclick = null;
                 arrComponente[i].onchange = null;
    }

}

function MM_terminaProcesandoInfo() {
      if(wncotizador != null)
          wncotizador.close();
    /*var i = 0;
    for(i =0; i< arrComponente.length ; i++) {
        arrComponente[i].disabled = false;
    }*/
}
function fnMensajeProcesando() {
    var OSversion;
    OSversion = navigator.userAgent
    //MM_procesandoInfo();
//	if(wncotizador == null) {
        var izq = (screen.width-210)/2;		//ancho de la pantalla - ancho del popup / 2
        var arr = (screen.height-257)/2;	//alto de la pantalla - alta del popup / 2
        if (OSversion.indexOf("Windows 98") != -1)
        {
            wncotizador = window.open('../general/procesando.htm','wncotiza','width=210px,height=257px,left=' + izq + 'px,top=' + arr + 'px');
        }
        else
        {
            wncotizador = window.showModelessDialog('../general/procesando.htm','wncotiza','help:No; resizable:No; status:No; dialogwidth:210px; dialogheight:233px; dialogleft:' + izq + 'px;dialogtop:' + arr + 'px');
        }
/*	}
    else {
        wncotizador.focus();
    }*/
    return true;
}


/**
*funcion que formatea el texto eliminando espacios y trasformando la cadena a mayusculas
*/
String.prototype.formatrfc = function( ){
    var x = this;
    x = x.replace(/\s/g, "");
    x = x.toUpperCase();
    return x;
}

function echeck(str) {

var at="@"
var dot="."
var lat=str.indexOf(at)
var lstr=str.length
var ldot=str.indexOf(dot)
if (str.indexOf(at)==-1){
alert("Verifique el Email")
return false
}

if (str.indexOf(at)==-1 || str.indexOf(at)==0 || str.indexOf(at)==lstr){
alert("Verifique el Email")
return false
}

if (str.indexOf(dot)==-1 || str.indexOf(dot)==0 || str.indexOf(dot)==lstr){
alert("Verifique el Email")
return false
}

if (str.indexOf(at,(lat+1))!=-1){
alert("Verifique el Email")
return false
}

if (str.substring(lat-1,lat)==dot || str.substring(lat+1,lat+2)==dot){
alert("Verifique el Email")
return false
}

if (str.indexOf(dot,(lat+2))==-1){
alert("Verifique el Email")
return false
}

if (str.indexOf(" ")!=-1){
alert("Verifique el Email")
return false
}

return true
}


/** Descripci�n: M�todo que contiene la versi�n de la clase.
 * @return
 */
function ver_util(){
   var drversion_util = "@(#)ANAC03453JU_:3.0.1.1 MODULO util.js";
   return;
}



function getDate() {
    var mifecha;
    var fecha = new Date();
    var dia = fecha.getDate();
    var mes = fecha.getMonth();
    var anyo = fecha.getFullYear();

    switch(dia){
        case 1: 	dia = "01"; 	break;
        case 2: 	dia = "02"; 	break;
        case 3: 	dia = "03"; 	break;
        case 4: 	dia = "04"; 	break;
        case 5: 	dia = "05"; 	break;
        case 6: 	dia = "06"; 	break;
        case 7: 	dia = "07";	break;
        case 8: 	dia = "08";	break;
        case 9: 	dia = "09"; 	break;
    }

    switch(mes){
        case 0: 	mes = "01"; 	break;
        case 1: 	mes = "02"; 	break;
        case 2: 	mes = "03"; 	break;
        case 3: 	mes = "04"; 	break;
        case 4: 	mes = "05"; 	break;
        case 5: 	mes = "06"; 	break;
        case 6: 	mes = "07";	break;
        case 7: 	mes = "08";	break;
        case 8: 	mes = "09"; 	break;
        case 9: 	mes = "10"; 	break;
        case 10: 	mes = "11"; 	break;
        case 11: 	mes = "12";	break;
        default: 	mes = ""; 	break;
    }
    mifecha=dia+"/"+mes+"/"+anyo;
    return mifecha;
}

/* Descripci�n: La funci�n redondear permite redondear un numero.
   @param cantidad = El numero a redondear
   @param decimales = El numero de decimales a redondear
   @return numero redondeado  */

function redondear(cantidad, decimales) {
  var cantidad = parseFloat(cantidad);
  var decimales = parseFloat(decimales);
  decimales = (!decimales ? 2 : decimales);
  return Math.round(cantidad * Math.pow(10, decimales)) / Math.pow(10, decimales);
}

/* Descripci�n: La funci�n keyPressStr permite capturar solo letras en un campo de tipo text.
caracteres restringidos: !"#$%&'()*+<=>?[\]^_`{|}~
@param int pintOpcion  "Indica si permite n�mero o no pintOpcion = 1 Si permite n�mero"
                                                     "pintOpcion = 0 No permite n�mero"
@return String            "Cadena formateado"  */
function jsSoloNumeros(cantidadNumeros,element){			
	if (window.event.keyCode == 46 || window.event.keyCode == 45){
		window.event.keyCode = 0;
	} 
	return KeyPressNum2Neg(cantidadNumeros,0,element);
} 

/* Descripci�n: La funci�n keyPressStr permite capturar solo letras en un campo de tipo text.
   caracteres restringidos: !"#$%&'()*+<=>?[\]^_`{|}~
   @param int pintOpcion  "Indica si permite n�mero o no pintOpcion = 1 Si permite n�mero"
                                                        "pintOpcion = 0 No permite n�mero"
   @return String            "Cadena formateado"  */
function keyPressStr2( pintOpcion ){
   var intConvertir;

   intConvertir = 1;
   //No acepta ap�strofe
   if((window.event.keyCode >= 33 && window.event.keyCode <= 43) ||
      (window.event.keyCode >= 60 && window.event.keyCode <= 64) ||
      (window.event.keyCode >= 91 && window.event.keyCode <= 96) ||
      (window.event.keyCode >= 123 && window.event.keyCode <= 126)||
       window.event.keyCode ==45 || window.event.keyCode ==47||
       window.event.keyCode ==191 || window.event.keyCode ==161){
      window.event.keyCode = 0;
      intConvertir = 0;
   }
   if( pintOpcion == 0 )
      if(window.event.keyCode >= 48 && window.event.keyCode <= 57 )
         window.event.keyCode = 0;

   if( intConvertir == 1 )
      if( window.event.keyCode >= 97 && window.event.keyCode <= 122 )
         window.event.keyCode = window.event.keyCode - 32;

   if (window.event.keyCode == 0) {
     return false;
   } else {
     return true;
   }
}

/* Descripci�n: La funci�n isEmailAddress verifica si el campo contiene un email valido.
   @param theElement = nombre del campo
   @return true/false  */
function isEmailAddress(theElement){
  var s = theElement.value;
  var filterComa=/[,]/  
  var filter = /^([a-zA-Z0-9_.-])+@(([a-zA-Z0-9-])+.)+([a-zA-Z0-9]{2,4})+$/;
  
  
  if (s.length == 0 ) return true;
  if(filterComa.test(s)){
	     alert("El correo electr�nico no puede llevar comas.")
	     return false;
	 }
  else{
  	if (filter.test(s))
    	return true;
  	else{
    	theElement.value='';
    	alert("Ingrese una direcci�n de correo v�lida");    
  	}
  }
  theElement.focus();
  return false;
}

/* Descripci�n: La funci�n validarURL verifica si el campo contiene una pagina web valida.
   @param theElement = nombre del campo
   @return true/false  */
function validarURL(theElement){
  var s = theElement.value;
  if (s != ""){
    var filter=/^http:\/\/\w+(\.\w+)*\.\w{2,3}$/;
    ///^w+([.-]?w+)*.w+([.-]?w+)*(.w{2,3})+$/
    if (s.length == 0 ) return true;
    if (filter.test(s))
      return true;
    else
      alert("Ingrese una direcci�n web v�lida");
    theElement.focus();
    return false;
  }
  else return false;
}

function fnMensajeProcesandoNew(URL) {
    var OSversion;
    OSversion = navigator.userAgent
        var izq = (screen.width-210)/2;		//ancho de la pantalla - ancho del popup / 2
        var arr = (screen.height-257)/2;	//alto de la pantalla - alta del popup / 2
        if (OSversion.indexOf("Windows 98") != -1)
        {
            wncotizador = window.open('../images/cargandoDatos.jpg','wncotiza','width=225px,height=225px,left=' + izq + 'px,top=' + arr + 'px');
        }
        else
        {
            wncotizador = window.showModelessDialog(URL+'/images/cargandoDatos.jpg','wncotiza','help:No; resizable:No; status:No; dialogwidth:220px; dialogheight:200px; dialogleft:' + izq + 'px;dialogtop:' + arr + 'px');
        }
    return true;
}

/* A diferencia de keyPressStr2 en esta funci�n si se acepta el gui�n como caracter*/
function keyPressStr3( pintOpcion ){
   var intConvertir;

   intConvertir = 1;
   //Acepta el asterisco
   if((window.event.keyCode >= 33 && window.event.keyCode <= 43) ||
      (window.event.keyCode >= 60 && window.event.keyCode <= 64) ||
      (window.event.keyCode >= 91 && window.event.keyCode <= 96) ||
      (window.event.keyCode >= 123 && window.event.keyCode <= 126)||
       window.event.keyCode ==47|| window.event.keyCode ==46 ||
       window.event.keyCode ==191 || window.event.keyCode ==161){
      window.event.keyCode = 0;
      intConvertir = 0;
   }
   if( pintOpcion == 0 )
      if(window.event.keyCode >= 48 && window.event.keyCode <= 57 )
         window.event.keyCode = 0;

   if( intConvertir == 1 )
      if( window.event.keyCode >= 97 && window.event.keyCode <= 122 )
         window.event.keyCode = window.event.keyCode - 32;

   if (window.event.keyCode == 0) {
     return false;
   } else {
     return true;
   }
}

function keyPressStr4( pintOpcion ){
   var intConvertir;
   intConvertir = 1;
   //Acepta el asterisco
   if((window.event.keyCode >= 33 && window.event.keyCode <= 41) ||
      (window.event.keyCode >= 60 && window.event.keyCode <= 64) ||
      (window.event.keyCode >= 91 && window.event.keyCode <= 96) ||
      (window.event.keyCode >= 123 && window.event.keyCode <= 126)||
       window.event.keyCode == 43 || window.event.keyCode ==47||
       window.event.keyCode ==191 || window.event.keyCode ==161){
      window.event.keyCode = 0;
      intConvertir = 0;
   }
   if( pintOpcion == 0 )
      if(window.event.keyCode >= 48 && window.event.keyCode <= 57 )
         window.event.keyCode = 0;

   if( intConvertir == 1 )
      if( window.event.keyCode >= 97 && window.event.keyCode <= 122 )
         window.event.keyCode = window.event.keyCode - 32;

   if (window.event.keyCode == 0) {
     return false;
   } else {
     return true;
   }
}

function keyPressStr5( pintOpcion ){
   intConvertir = 0;
   //Acepta el asterisco
   if((window.event.keyCode >= 48 && window.event.keyCode <= 57) ||
      (window.event.keyCode >= 65 && window.event.keyCode <= 90) ||
      (window.event.keyCode >= 97 && window.event.keyCode <= 122)||
       window.event.keyCode == 45){
      intConvertir = 1;
   }
   else {
      window.event.keyCode = 0;
   }

   if( intConvertir == 1 )
      if( window.event.keyCode >= 97 && window.event.keyCode <= 122 )
         window.event.keyCode = window.event.keyCode - 32;

   if (window.event.keyCode == 0) {
     return false;
   } else {
     return true;
   }
}

/* Descripci�n: La funci�n keyPressStr permite capturar solo letras y numeros junto con [&-]
   @param int pintOpcion  "Indica si permite n�mero o no pintOpcion = 1 Si permite n�mero"
                                                        "pintOpcion = 0 No permite n�mero"
   @return String            "Cadena formateado"  */
function keyPressStr6(  ){
   
    //Convierte minusculas a Mayusculas
      if( window.event.keyCode >= 97 && window.event.keyCode	 <= 122)
    	{
         window.event.keyCode = window.event.keyCode - 32;
      	}
      //Convierte la � minuscula a Mayuscula �
      if( window.event.keyCode == 241)
    	{
         window.event.keyCode = 209;
      	}
		if(	!(
				//solo numeros
				(window.event.keyCode >= 48 && window.event.keyCode <= 57) ||
				//solo Mayusculas
				(window.event.keyCode >= 65 && window.event.keyCode	 <= 90) ||
				//Solo los caracteres especiales que yo quiera {& = 38 , - = 45 , 32 = ' ' , 209 = �}
				( window.event.keyCode == 38)  ||
				( window.event.keyCode == 45 ) ||
				( window.event.keyCode == 32 ) ||
				( window.event.keyCode == 209 ) 
			)
		)
		{
			window.event.keyCode = 0;
		}
   if (window.event.keyCode == 0) {
     return false;
   } else {
     return true;
   }
}



/**
* Makes the loading screen appear.
*/
function startMask(text,img) {
	
	if(!Ext.get('mask-message')) {
		var mascara='		<div id="loading-mask">&nbsp;</div>';
		mascara=mascara+'	<div id="loading">';
		mascara=mascara+'		<img src="'+img+'" border="0" align="absmiddle">';
		mascara=mascara+'		<div class="loading-indicator" align="absmiddle">';
		mascara=mascara+'			<font class="textSub">'+text+'</font>';
		mascara=mascara+'		</div>';
		mascara=mascara+'	</div>';
		Ext.DomHelper.insertFirst(document.body, mascara);
	}
	
	var loading = Ext.get('loading');
	var mask = Ext.get('loading-mask');
	mask.setWidth("100%");
	mask.setHeight("100%");
	mask.setLeftTop(0,0);
	mask.setOpacity(.8);
	mask.show();
	loading.show();
}


/**
* Makes the loading screen disappear.
*/
function endMask() {
	var loading = Ext.get('loading');
	var mask = Ext.get('loading-mask');
	if(mask == undefined || mask == null)
		return;
	mask.setOpacity(.8);
	mask.shift({
		xy:loading.getXY(),
		width:loading.getWidth(),
		height:loading.getHeight(), 
		remove:false,
		duration:1,
		opacity:.3,
		easing:'bounceOut',
		callback : function(){
					loading.fadeOut({duration:.2,remove:false, callback:function() {
					loading.hide();
					mask.hide();
					}});
				}
		});
}


// Valida que al menos un checkbox con el nombre nameCheckBox sea seleccionado en el formulario form
function checkSeleccionados(form, nameCheckBox){
	var seleccionadas = 0;
	for(var i = 0; i < form.length; i++)		
		if(form.elements[i].name == nameCheckBox)
			if(form.elements[i].checked == true)
				seleccionadas++;
	return seleccionadas;
}

//Invocar en m�todo onBlur="trim(this) de objeto textbox";
//Elimina espacios al principio y al final de una cadena en textbox
function trimTextBox(textBox){
	textBox.value= trim(textBox.value);
}

// Elimina espacios al principio y al final de una cadena
function trim(cadena){
	return cadena.replace(/^\s*|\s*$/g,"");
}


// Invocar en m�todo onBlur="eliminarDobleEspacio(this) de objeto textbox";
// Elimina dobles espacios
function eliminarDobleEspacio(textBox){
	textBox.value= textBox.value.replace(/(\s\s+)+/g," ");
}

// Valida un rango de fechas
// recibe como parametros : textBox fechaInicio, textBox fechaFin, hidden
function validaRangoFechas(fechaInicial,fechaFinal, fechaActual){
	fechaActual.value=getDate();
	if(fechaInicial.value!=''&&fechaFinal.value==''){
		alert("Rango de fecha incorrecto, favor de indicar fecha final.")
		return false;
	}
	if(fechaFinal.value!=''&&fechaInicial.value==''){
		alert("Rango de fecha incorrecto, favor de indicar fecha inicial")
		return false;
	}
	if(fechaFinal.value!=''&&fechaInicial.value!=''){
		if(!((booComparaFecha(fechaInicial,fechaActual))&&(booComparaFecha(fechaFinal,fechaActual )))){
			alert("Rango de fecha incorrecto, no puede incluir fechas mayores al d�a actual.")
			fechaInicial.value='';
			fechaFinal.value='';
			return false;
		}
		if(!(booComparaFecha(fechaInicial,fechaFinal))){
			alert("Rango de fecha incorrecto, fecha final debe ser mayor � igual que fecha inicial.")
			fechaFinal.value='';
			return false;
		}
		return true;
	}
	return true;
}

function iniciaMascara() {
    var elem1 = document.getElementById("divMascara");
    elem1.style.visibility="hidden";
}

function mostrarMascara() {
	var elem1 = document.getElementById("divMascara");
    elem1.style.visibility="visible";
}



/**************************************************************
InStr: Returns a Long specifying the position of the first 
       occurrence of one string within another. Is String1
       or String2 are null, false is returned.

Parameters:
     String1 = String expression being searched.
     String2 = String expression sought

Returns: Integer
***************************************************************/
function inStr(String1, String2)
{
	var a = 0;

	if (String1 == null || String2 == null)
		return (false);

	String1 = String1.toLowerCase();
	String2 = String2.toLowerCase();

	a = String1.indexOf(String2);
	if (a == -1)
		return 0;
	else
		return a + 1;
}

//jesusechn
function getValueFromCombo(comboName){
	var obj = document.getElementById(comboName);
	try{
		return obj.options[obj.selectedIndex].value;
	}catch(e){
		alert(e);
		return "COMBO NO VALIDO";
	}
}
//jesusechn
function getTextFromCombo(comboName){
	var obj = document.getElementById(comboName);
	try{
		return obj.options[obj.selectedIndex].text;
	}catch(e){
		alert(e);
		return "COMBO NO VALIDO";
	}
}

	function jsDatosArreglo(select){
		for (i=0; i<select.options.length; i++) {
	    	select.options[i].selected = true;
	  	}
	}
	
	function obtenerArregloDeValores(select){
		var array = new Array(select.length);
		var i = 0;
		for (i=0;i<select.length;i++){
	      array[i] = select.options[i].value;
	  	}
		return array;
	}
	function moverTodosElementos(selOrigen,selDestino) {	  
	  var i;
	  for (i=0; i<selOrigen.options.length; i++) {
	      selDestino.add(new Option(selOrigen.options[i].text, selOrigen.options[i].value));
	  }
	   eliminarTodosElementos(selOrigen);
	}
	
	function eliminarTodosElementos(select) {
  	  var i;
	  for (i=select.options.length-1; i>=0; i--) {
	      select.remove(i);
	  }
	}
	
	function moverElementos(selOrigen,selDestino) {
	  var i;
	  for (i=0; i<selOrigen.options.length; i++) {
	    if (selOrigen.options[i].selected) {
	      selDestino.add(new Option(selOrigen.options[i].text, selOrigen.options[i].value));
	    }
	  }
	  for (i=selOrigen.options.length-1; i>=0; i--) {
		  if (selOrigen.options[i].selected) {
	      	selOrigen.remove(i);
		  }
	  }
	}

/**************************************************************
InStr: Returns a Long specifying the position of the first 
       occurrence of one string within another. Is String1
       or String2 are null, false is returned.

Parameters:
     String1 = String expression being searched.
     String2 = String expression sought

Returns: Integer
***************************************************************/
function inStr(String1, String2)
{
	var a = 0;

	if (String1 == null || String2 == null)
		return (false);

	String1 = String1.toLowerCase();
	String2 = String2.toLowerCase();

	a = String1.indexOf(String2);
	if (a == -1)
		return 0;
	else
		return a + 1;
}

	function jsInsertarTodos(selOrigen, selDestino, btnInTodos, btnInSel, btnElTodos, btElSel) {
		moverTodosElementos(selOrigen, selDestino);
		jsValidarBotonesMultiSelector(selOrigen,selDestino,btnInTodos,btnInSel,btnElTodos,btElSel);
	}
	
	function jsInsertar(selOrigen, selDestino, btnInTodos, btnInSel, btnElTodos, btElSel) {
		moverElementos(selOrigen, selDestino);
		jsValidarBotonesMultiSelector(selOrigen, selDestino,btnInTodos,btnInSel,btnElTodos,btElSel);
	}
	
	function jsEliminar(selOrigen, selDestino, btnInTodos, btnInSel, btnElTodos, btElSel) {
		moverElementos(selDestino,selOrigen);
		jsValidarBotonesMultiSelector(selOrigen, selDestino,btnInTodos,btnInSel,btnElTodos,btElSel);
	}
	
	function jsVaciar(selOrigen, selDestino, btnInTodos, btnInSel, btnElTodos, btElSel) {
		moverTodosElementos(selDestino,selOrigen);
		jsValidarBotonesMultiSelector(selOrigen, selDestino,btnInTodos,btnInSel,btnElTodos,btElSel);
		
	}
	
	function jsValidarBotonesMultiSelector(selOrigen ,selDestino ,btnInTodos , btnInSel, btnElTodos, btElSel){
		if (selOrigen.options.length <= 0 && selDestino.options.length <= 0) {
			btnInTodos.style.visibility = "hidden";
			btnInSel.style.visibility = "hidden";
			btnElTodos.style.visibility = "hidden";
			btElSel.style.visibility = "hidden";
		}
		if (selOrigen.options.length > 0 && selDestino.options.length <= 0) {
			btnInTodos.style.visibility = "visible";
			btnInSel.style.visibility = "visible";
			btnElTodos.style.visibility = "hidden";
			btElSel.style.visibility = "hidden";
		}
		if (selOrigen.options.length <= 0 && selDestino.options.length > 0) {
			btnInTodos.style.visibility = "hidden";
			btnInSel.style.visibility = "hidden";
			btnElTodos.style.visibility = "visible";
			btElSel.style.visibility = "visible";
		}
		if (selOrigen.options.length > 0 && selDestino.options.length > 0) {
			btnInTodos.style.visibility = "visible";
			btnInSel.style.visibility = "visible";
			btnElTodos.style.visibility = "visible";
			btElSel.style.visibility = "visible";
		}
	}
	
	 
	
	function formatoNumerico(element) {
		var cantidad;
		cantidad = redondear(element.value, 2);
		element.value = cantidad;
		element.value = strPonComas(element.value);
	}
	function quitaFormatoNumerico(text) {
		var cantidad;
		cantidad = strQuitaComas(text.value);
		text.value = cantidad.substring(0,cantidad.indexOf("."));		
	}
	function esDecimal(textValue){
		return !(textValue.indexOf(".") == -1);
	}
	
	//jesusechn
	function getValueFromCombo(comboName){
		var obj = document.getElementById(comboName);
		try{
			return obj.options[obj.selectedIndex].value;
		}catch(e){
			alert(e);
			return "COMBO NO VALIDO";
		}
	}
	//jesusechn
	function getTextFromCombo(comboName){
		var obj = document.getElementById(comboName);
		try{
			return obj.options[obj.selectedIndex].text;
		}catch(e){
			alert(e);
			return "COMBO NO VALIDO";
		}
	}

/*
 * 
 * @param {Object} fecha con formato dd/mm/yyyy
 * @return {TypeName} Boolean, devuelve true si la fecha pasada como parametro es menor a la fecha actual
 */
	function validafechaAntHoy(fecha){
		
		var fechaPar 	= new Date();
		var hoy 		= new Date();
		var fechaParSplit 	=  fecha.split("/");
		
		var dia=fechaParSplit[0];
		var mes=(parseInt(fechaParSplit[1],10)-1);
		var anio=parseInt(fechaParSplit[2],10);
		var fechaPar = new Date(anio,mes,dia,hoy.getHours(),hoy.getMinutes(),hoy.getSeconds(),hoy.getMilliseconds());
		
		if(fechaPar >= hoy){
			return false;	
		}
		else{
			return true;	
		}
	}
/*
 * 
 * @param {Object} fecha con formato dd/mm/yyyy
 * @return {TypeName} numerico, devuelve el numero de dias hasta la fecha actual 
 */
	function devuelveDiasHastaHoy(fecha){
		var fechaPar 	= new Date();
		var hoy 		= new Date();
		var fechaParSplit 	=  fecha.split("/");
		
		
		var dia=fechaParSplit[0];
		var mes=(parseInt(fechaParSplit[1],10)-1);
		var anio=parseInt(fechaParSplit[2],10);
		
		var fechaPar = new Date(anio,mes,dia,hoy.getHours(),hoy.getMinutes(),hoy.getSeconds(),hoy.getMilliseconds());
		var milisecXDia = 1000*60*60*24;
		var numDias = Math.abs(Math.ceil((hoy.getTime()-fechaPar.getTime())/milisecXDia));
		return numDias;
	}
	
	/*
	 * 
	 * @param {Object} fecha con formato dd/mm/yyyy
	 * @return {TypeName} numerico, devuelve el numero de dias hasta la fecha actual 
	 */
		function devuelveDias(fecha1,fecha2){
			var fechaPar 	= new Date();
			var hoy 		= new Date();
			var fecha1ParSplit 	=  fecha1.split("/");
			var fecha2ParSplit 	=  fecha2.split("/");
			
			var sfecha1 = Date.UTC(fecha1ParSplit[2],fecha1ParSplit[1]-1,fecha1ParSplit[0]); 
			var sfecha2 = Date.UTC(fecha2ParSplit[2],fecha2ParSplit[1]-1,fecha2ParSplit[0]);
			
			var milisecXDia = 1000*60*60*24;
			var dif = sfecha2 - sfecha1;
			var numDias = Math.abs(Math.ceil(dif/milisecXDia));
			return numDias;
		}	