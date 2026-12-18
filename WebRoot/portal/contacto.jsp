
<%
	String strEnviado = request.getParameter("booEnviado");
   	if(strEnviado==null)strEnviado="NO";
%>
<html>
<head>
<title>.::FINANMADRID-FINANCIAMIENTO::.</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<!--Fireworks MX 2004 Dreamweaver MX 2004 target.  Created Tue Jan 11 12:34:57 GMT-0600 (Mexico Standard Time) 2005-->
<script language="javascript" src="../scripts/util.js"></script>
<script language="JavaScript" type="text/JavaScript">
<!--
function MM_preloadimages() { //v3.0
var d=document; if(d.images){ if(!d.MM_p) d.MM_p=new Array();
var i,j=d.MM_p.length,a=MM_preloadimages.arguments; for(i=0; i<a.length; i++)
if (a[i].indexOf("#")!=0){ d.MM_p[j]=new Image; d.MM_p[j++].src=a[i];}}
}

function MM_findObj(n, d) { //v4.01
var p,i,x;  if(!d) d=document; if((p=n.indexOf("?"))>0&&parent.frames.length) {
d=parent.frames[n.substring(p+1)].document; n=n.substring(0,p);}
if(!(x=d[n])&&d.all) x=d.all[n]; for (i=0;!x&&i<d.forms.length;i++) x=d.forms[i][n];
for(i=0;!x&&d.layers&&i<d.layers.length;i++) x=MM_findObj(n,d.layers[i].document);
if(!x && d.getElementById) x=d.getElementById(n); return x;
}

function MM_swapImgRestore() { //v3.0
var i,x,a=document.MM_sr; for(i=0;a&&i<a.length&&(x=a[i])&&x.oSrc;i++) x.src=x.oSrc;
}

function MM_swapImage() { //v3.0
var i,j=0,x,a=MM_swapImage.arguments; document.MM_sr=new Array; for(i=0;i<(a.length-2);i+=3)
if ((x=MM_findObj(a[i]))!=null){document.MM_sr[j++]=x; if(!x.oSrc) x.oSrc=x.src; x.src=a[i+2];}
}

function MM_preloadImages() { //v3.0
var d=document; if(d.images){ if(!d.MM_p) d.MM_p=new Array();
var i,j=d.MM_p.length,a=MM_preloadImages.arguments; for(i=0; i<a.length; i++)
if (a[i].indexOf("#")!=0){ d.MM_p[j]=new Image; d.MM_p[j++].src=a[i];}}
}
//-->

function jsCambio(combo){
fnMensajeProcesando();
switch(combo){
case 'anho':       QuitarTodos(window.IfrmMarca.frmMarca.cboMarca);
                   QuitarTodos(window.IfrmModelo.frmModelo.cboModelo);
                   window.IfrmMarca.frmMarca.cboAnho.value=frmContacto.cboAnho.options(frmContacto.cboAnho.selectedIndex).COD_ANIO;
                   window.IfrmMarca.frmMarca.submit();
                   break;
case 'marca':
                   QuitarTodos(window.IfrmModelo.frmModelo.cboModelo);
                  //alert("1" + window.IfrmModelo.frmModelo.cboMarca.value);
                   frmContacto.cboMarca.value = window.IfrmMarca.frmMarca.cboMarca.options(window.IfrmMarca.frmMarca.cboMarca.selectedIndex).text;
                   window.IfrmModelo.frmModelo.cboMarca.value=window.IfrmMarca.frmMarca.cboMarca.options(window.IfrmMarca.frmMarca.cboMarca.selectedIndex).COD_MARCA;
                   window.IfrmModelo.frmModelo.cboAnho.value=frmContacto.cboAnho.options(frmContacto.cboAnho.selectedIndex).COD_ANIO;
                   window.IfrmModelo.frmModelo.submit();
                   break;
case 'modelo':
	           frmContacto.cboModelo.value = window.IfrmModelo.frmModelo.cboModelo.options( window.IfrmModelo.frmModelo.cboModelo.selectedIndex).text;
 		   break;
case 'ciudad':
                  frmContacto.txtCiudad.value = frmContacto.cboCiudad.options(frmContacto.cboCiudad.selectedIndex).text;
                  break;
case 'estado': QuitarTodos(document.frmContacto.cboCiudad)
                   window.IfrmPoblacion.frmPoblacion.submit();
                   Agregar(window.IfrmPoblacion.frmPoblacion.cboPoblacion,document.frmContacto.cboCiudad);
                   frmContacto.txtEstado.value = frmContacto.cboEstado.options(frmContacto.cboEstado.selectedIndex).text;
                   break;
}

MM_terminaProcesandoInfo();
}
function pausecomp(Amount){

	d = new Date() //today's date
	while (1){
		mill=new Date() // Date Now
		diff = mill-d //difference in milliseconds
	if( diff > Amount ) {break;}
}
}
function jsCambiaCamposC(booValor){
	fnMensajeProcesando();
        frmContacto.txtEstado.value = frmContacto.cboEstado.options(frmContacto.cboEstado.selectedIndex).text;
	if(booValor)
		window.IfrmPoblacion.frmPoblacion.strEstado.value = "0";
	else
		window.IfrmPoblacion.frmPoblacion.strEstado.value = frmContacto.cboEstado.options(frmContacto.cboEstado.selectedIndex).value;
	window.IfrmPoblacion.frmPoblacion.submit();
}
function jsCargaComboCiudad(){
	//remoer todo del destino
	QuitarTodos(document.frmContacto.cboCiudad);
	//agregar los nuevos
	Agregar(window.IfrmPoblacion.frmPoblacion.cboPoblacion,document.frmContacto.cboCiudad);
	MM_terminaProcesandoInfo();
}
function jsValida(){

	strMensaje ="";
	if(frmContacto.txtNombre.value == "")
   		    strMensaje += "Nombre \n "
	if(frmContacto.txtEmail.value == "" && frmContacto.txtTelefono1.value == "")
			strMensaje += "Email y/o Teléfono\n "
	if(frmContacto.txtMonto.value == "")
			strMensaje += "Monto a Financiar \n "
	if(strMensaje != ""){
		alert("Los siguientes datos son requeridos: \n" + strMensaje)
		return false;
	}
  	return validarEmail(frmContacto.txtEmail);
}
</script>
<link href="styleindex.css" rel="stylesheet" type="text/css">
</head>
<body bgcolor="#ffffff" background="images/fondolinea.gif" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" onLoad="MM_preloadimages('images/index_over2.gif','images/index_over3.gif','images/index_over4.gif','images/index_over5.gif','images/index_over6.gif','images/index_over7.gif','images/index_over9.jpg','images/index_over1.gif','images/index_over1.jpg')">
<table background="images/fondotabpag.gif"  width="770" height="100%" border="0" align="center" bgcolor="#C72723">
  <tr>
    <td height="21" align="center" valign="middle"> <table border="0" cellpadding="0" cellspacing="0" width="770">
        <!-- fwtable fwsrc="prop1.png" fwbase="index.gif" fwstyle="Dreamweaver" fwdocid = "1621085481" fwnested="1" -->
        <tr>
          <td width="770"><a href="index.htm" target="_self" onMouseOver="MM_swapImage('Image18','','images/index_over1.jpg',1)" onMouseOut="MM_swapImgRestore()"><img src="images/index1.jpg" name="Image18" width="770" height="107" border="0"></a></td>
        </tr>
        <tr>
          <td> <table align="left" border="0" cellpadding="0" cellspacing="0" width="770">
              <tr>
                <td><a href="quienes.htm" target="_self" onMouseOver="MM_swapImage('Image11','','images/index_over2.gif',1)" onMouseOut="MM_swapImgRestore()"><img src="images/index2.gif" name="Image11" width="159" height="23" border="0"></a></td>
                <td><a href="servicios.htm" target="_self" onMouseOver="MM_swapImage('Image12','','images/index_over3.gif',1)" onMouseOut="MM_swapImgRestore()"><img src="images/index3.gif" name="Image12" width="119" height="23" border="0"></a></td>
                <td><a href="actividad.htm" target="_self" onMouseOver="MM_swapImage('Image13','','images/index_over4.gif',1)" onMouseOut="MM_swapImgRestore()"><img src="images/index4.gif" name="Image13" width="119" height="23" border="0"></a></td>
                <td><a href="/FinanMadrid/index.jsp" target="_blank" onMouseOver="MM_swapImage('Image14','','images/index_over5.gif',1)" onMouseOut="MM_swapImgRestore()"><img src="images/index5.gif" name="Image14" width="118" height="23" border="0"></a></td>
                <td><img src="images/index_over6.gif" width="119" height="23"></td>
                <td><a href="cotizador.jsp" target="_self" onMouseOver="MM_swapImage('Image16','','images/index_over7.gif',1)" onMouseOut="MM_swapImgRestore()"><img src="images/index7.gif" name="Image16" width="136" height="23" border="0"></a></td>
              </tr>
            </table></td>
        </tr>
        <tr>
          <td> <table align="left" border="0" cellpadding="0" cellspacing="0" width="770" class="textindex">
              <tr>
                <td  background="images/fondocontacto.jpg" height="410"  valign="top" width="770"> <table width="90%"  height="402" align="center" cellpadding="0" cellspacing="0" class="textindex">
                    <tr>
                      <td  class="contenido" valign="top"><br>
                        <!-- aqui empieza la forma -->
                        <% if(strEnviado.equals("SI")){ %>
                        <center><span class="titulo"><br><br><br><br><br><br> GRACIAS, SU MENSAJE HA SIDO RECIBIDO </span>
	                         <span class="titulo"><br><br> EN BREVE NOS PONDREMOS EN CONTACTO </span>
                        </center>
                        <% } else { %>
                        <form action="../Contacto" name="frmContacto" onsubmit="return jsValida()">
                          <table width="80%"  border="0" align="center" cellpadding="0" cellspacing="0" class="textindex">
                            <tr>
                              <td colspan="5"><p><span class="titulo">&iquest;QUIERE ESTRENAR COCHE?<br>
                                  </span>ENV&Iacute;ENOS SUS DATOS, NUESTRO PERSONAL ESPECIALIZADO SE PONDR&Aacute; EN CONTACTO CON USTED PARA AYUDARLE EN LOS TRAMITES. <br>
                                  <br>
                                </p></td>
                            </tr>
                            <tr>
                              <td colspan="5"><span class="etiquetaprinc"><img src="images/flecha.gif" width="9" height="11"></span> DATOS <br>
                                <br></td>
                            </tr>
                            <tr valign="top">
                              <td width="14%" class="etiquetaprinc">Nombre/Raz&oacute;n Social </td>
                              <td></td>
                              <td> <input name="txtNombre" type="text" id="txtNombre" maxlength="45"onKeyPress="keyMayus(this);" style="Width:100%;"></td>
                              <td colspan="9">&nbsp;&nbsp;&nbsp;&nbsp;</td>
                            </tr>
                            <tr  valign="middle">
                              <td><span class="etiquetaprinc">Paterno </span></td>
                              <td></td>
                              <td class="etiquetaprinc"><input name="txtApaterno" type="text" id="txtApaterno" maxlength="15" onKeyPress="keyMayus(this);" style="width:100% "></td>
                              <td class="etiquetaprinc">&nbsp;</td>
                              <td>&nbsp;</td>
                            </tr>
                            <tr  valign="middle">
                              <td class="etiquetaprinc">Materno</td>
                              <td></td>
                              <td><input name="txtAmaterno" type="text" id="txtAmaterno" maxlength="15" style="width:100%" onKeyPress="keyMayus(this);"></td>
                              <td>&nbsp;</td>
                              <td class="etiquetaprinc">&nbsp;</td>
                              <td width="34%">&nbsp;</td>
                            </tr>
                            <tr>
                              <td class="etiquetaprinc" valign="middle">Calle</td>
                              <td></td>
                              <td colspan="3" valign="top"><select name="cboCalleFia" id="select2">
                                  <option value=""> </option>
                                  <option value="Avenida   ">Avenida</option>
                                  <option value="Boulevard ">Boulevard</option>
                                  <option value="Calle     ">Calle</option>
                                  <option value="Cerrada   ">Cerrada</option>
                                  <option value="Lote      ">Lote</option>
                                  <option value="Manzana   ">Manzana</option>
                                </select>
                                <input name="txtCalle" type="text" id="txtCalle" maxlength="30" onKeyPress="keyMayus(this);"></td>
                            </tr>
                            <tr>
                              <td  valign="middle"><span class="etiquetaprinc">No.Ext</span></td>
                              <td></td>
                              <td><input name="txtNoExt" type="text" id="txtNoExt" maxlength="15" style="width:100% " onKeyPress="keyMayus(this);"></td>
                              <td>&nbsp;</td>
                              <td class="etiquetaprinc"  valign="middle">No.Int</td>
                              <td valign="middle"> <input name="txtNoInt" type="text" id="txtNoInt" maxlength="15" onKeyPress="keyMayus(this);"></td>
                            </tr>
                            <tr>
                              <td class="etiquetaprinc" valign="middle">Colonia</td>
                              <td></td>
                              <td valign="top"><input name="txtColonia" type="text" id="txtColonia" maxlength="40" style=" width:100% " onKeyPress="keyMayus(this);"></td>
                              <td>&nbsp;</td>
                              <td class="etiquetaprinc">Estado</td>
                              <td><select name="cboEstado" id="select3" style="Width:100%;" onChange="jsCambiaCamposC(false);">
                                  
                                </select>
                              </td>
                            </tr>
                            <tr>
                              <td class="etiquetaprinc">Ciudad</td>
                              <td></td>
                              <td><select name="cboCiudad" class="etiquetaprinc" id="select4" style="Width:100%;" title="Ciudad" onchange="jsCambio('ciudad')"> </select></td>
                              <td>&nbsp;</td>
                              <td><span class="etiquetaprinc">C.P.</span></td>
                              <td class="etiquetaprinc"><input name="txtCP" type="text" id="txtCP" maxlength="5" onKeyPress="return KeyPressNum(0,0,this)"> </td>
                            </tr>
                            <tr>
                              <td class="etiquetaprinc">Tel&eacute;fono 1</td>
                              <td>&nbsp;</td>
                              <td><input name="txtTelefono1" type="text" id="txtTelefono1" maxlength="15"  style="width:100% "onKeyPress="keyMayus(this);"></td>
                              <td>&nbsp;</td>
                              <td><span class="etiquetaprinc">Tel&eacute;fono 2</span></td>
                              <td class="etiquetaprinc"><input name="txtTelefono2" type="text" id="txtTelefono2" maxlength="15" onKeyPress="keyMayus(this);"></td>
                            </tr>
                            <tr>
                              <td class="etiquetaprinc">Fax</td>
                              <td></td>
                              <td><input name="txtFax" type="text" id="txtFax" maxlength="15" onKeyPress="keyMayus(this);"></td>
                              <td>&nbsp;</td>
                              <td class="etiquetaprinc">Email</td>
                              <td><input name="txtEmail" type="text" id="txtEmail" maxlength="50"></td>
                            </tr>
                            <tr>
                              <td colspan="6" height="10"></td>
                            </tr>
                            <tr valign="top" height="15px"><br>
                              <br>
                              <td  valign="top"><img src="images/flecha.gif" width="9" height="11"> A&Ntilde;O <br></td>
                              <td></td>
                              <td width="26%" valign="top"><select name="cboAnho"  class="etiqueta" id="select5" style="WIDTH: 100%" onChange="jsCambio('anho')">
                                  <option value="-1">Seleccione una opción</option>
                                  <option COD_ANIO="1975">1975</option>
                                  <option COD_ANIO="1976">1976</option>
                                  <option COD_ANIO="1977">1977</option>
                                  <option COD_ANIO="1978">1978</option>
                                  <option COD_ANIO="1979">1979</option>
                                  <option COD_ANIO="1980">1980</option>
                                  <option COD_ANIO="1981">1981</option>
                                  <option COD_ANIO="1982">1982</option>
                                  <option COD_ANIO="1983">1983</option>
                                  <option COD_ANIO="1984">1984</option>
                                  <option COD_ANIO="1985">1985</option>
                                  <option COD_ANIO="1986">1986</option>
                                  <option COD_ANIO="1987">1987</option>
                                  <option COD_ANIO="1988">1988</option>
                                  <option COD_ANIO="1989">1989</option>
                                  <option COD_ANIO="1990">1990</option>
                                  <option COD_ANIO="1991">1991</option>
                                  <option COD_ANIO="1992">1992</option>
                                  <option COD_ANIO="1993">1993</option>
                                  <option COD_ANIO="1994">1994</option>
                                  <option COD_ANIO="1995">1995</option>
                                  <option COD_ANIO="1996">1996</option>
                                  <option COD_ANIO="1997">1997</option>
                                  <option COD_ANIO="1998">1998</option>
                                  <option COD_ANIO="1999">1999</option>
                                  <option COD_ANIO="2000">2000</option>
                                  <option COD_ANIO="2001">2001</option>
                                  <option COD_ANIO="2002">2002</option>
                                  <option COD_ANIO="2003">2003</option>
                                  <option COD_ANIO="2004">2004</option>
                                  <option COD_ANIO="2005">2005</option>
                                  <option COD_ANIO="2006">2006</option>
                                </select></td>
                              <td width="11%">&nbsp;</td>
                              <td width="15%" valign="top"><img src="images/flecha.gif" width="9" height="11"> MARCA</td>
                              <td valign="top"><IFRAME src="/FinanMadrid/general/IfrmMarca.jsp" TITLE="Marca" scrolling="no" name="IfrmMarca"  height="20px" align="left" frameborder="0"></IFRAME></td>
                            </tr>
                            <tr>
                              <td></td>
                              <td colspan="3">&nbsp;</td>
                            </tr>
                            <tr valign="top">
                              <td width="15%"><img src="images/flecha.gif" width="9" height="11"> MODELO</td>
                              <td></td>
                              <td valign="top"><iframe src="/FinanMadrid/general/IfrmModelo.jsp" title="Modelo" scrolling="no" name="IfrmModelo"  height="20px"  align="left" frameborder="0"></iframe></td>
                              <td></td>
                              <td><img src="images/flecha.gif" width="9" height="11"> MONTO A FINANCIAR</td>
                              <td colspan="1" valign="top"><input type="text" name="txtMonto" size=23></td>
                            </tr>
                            <tr valign="middle">
                              <td colspan="3" align="center" valign="middle"> OBSERVACIONES<br>
                                (forma de contacto)</td>
                              <td colspan="2" align="right"><br>
                                <textarea name="txtObservaciones" cols="40"></textarea></td>
                              <td colspan="3" align="right"> <input name="enviar" type="submit" value="enviar" size=1   class="input-button"></td>
                            </tr>
                          </table>
                          <input type="hidden" name="cboMarca">
                          <input type="hidden" name="cboModelo">
                          <input type="hidden" name="txtEstado">
                          <input type="hidden" name="txtCiudad">
                        </form>
                        <iframe   style="visibility:hidden" src="/FinanMadrid/general/IfrmCiudad.jsp" title="Catálogo de Uso" scrolling="no" name="IfrmPoblacion" width="1px" height="1px" align="left" frameborder="0"> </iframe>
                        <% } %>
                        <!-- aqui termina la forma --></td>
                    </tr>
                  </table></td>
              </tr>
              <tr>
                <td><img src="images/index_over9.gif" width="770" height="60"></td>
              </tr>
            </table></td>
        </tr>
      </table></td>
  </tr>
</table>

</body>
</html>
