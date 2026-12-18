<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html:html>
<head>
<title>Catalogo Proveedores</title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/grid.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/RowEditor.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/PagingStore.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/utilerias.js"></script>	
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Format.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Date.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/comision/comision.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<script>

function jsSubmit(op){
	//{
	//	alert("La información de la cuenta es incompleta.");
	//}
	
	document.getElementById("op").value=op;			
	document.forms[0].submit();	
	
}

function jsBorraDato(hdmodif){
	document.getElementById("op").value = 'Cargar';
	document.getElementById("hdmodif").value = hdmodif;
	document.forms[0].submit();	
}

function jsVerficaCeros(campo){
	var texto = campo.value;
    if (texto.length > 0)
    {
		if(texto * 1 == 0)
        {
			alert("Validar datos");
            campo.value = "";
            campo.focus();
            return false;
		} else  {
            return true;
		}
	}else{
		return true;
	}
}

function jsValidaCampos(){
	  texto = 'Ingrese Completos los Datos Requeridos:';
  
  if (document.getElementById("nombreTxt").value  == '')
    texto = texto + '\n    Nombre del Proveedor.';
  if (document.getElementById("contactoTxt").value  == '')
    texto = texto + '\n    Nombre del Contacto.';
  if (document.getElementById("rfcTxt").value  == '')
    texto = texto + '\n    RFC.';
  if (document.getElementById("cboBancos").value  == '' || document.getElementById("cboBancos").value == '---- Seleccionar ----')
    texto = texto + '\n    Banco.';
  if (document.getElementById("cboCalle").value  == '' || document.getElementById("cboCalle").value == '---- Seleccionar ----')
    texto = texto + '\n    Tipo de Calle.'; 
  if (document.getElementById("txtCalle").value  == '')
    texto = texto + '\n    Calle.';
  if (document.getElementById("txtNoExt").value  == '')
    texto = texto + '\n    Numero Exterior.';
  if (document.getElementById("txtCp").value  == '')
    texto = texto + '\n    Codigo Postal.'; 
  if (document.getElementById("cboColonia").value  == '' || document.getElementById("cboColonia").value == '---- Seleccionar ----')
    texto = texto + '\n    Colonia.';
  if (document.getElementById("cboTipoTel1").value  == '' || document.getElementById("cboTipoTel1").value == '---- Seleccionar ----')
    texto = texto + '\n    Tipo de Telefono.';
  if (document.getElementById("txtLada1").value  == '')
    texto = texto + '\n    Lada.';
  if (document.getElementById("txtTel1").value  == '')
    texto = texto + '\n    Telelefono.';
  if (document.getElementById("cboAccesorios").value  == ''  || document.getElementById("cboAccesorios").value == '---- Seleccionar ----')
    texto = texto + '\n    Accesorio.';

if( 
		document.getElementById("txtCuenta1").value == "" ||
		document.getElementById("txtCuenta2").value == "" ||
		document.getElementById("txtCuenta3").value == "" ||
		document.getElementById("txtCuenta4").value == "" ||
		document.getElementById("txtCuenta5").value == "" ||
		document.getElementById("txtCuenta6").value == "" ||
		document.getElementById("txtCuenta7").value == "" ||
		document.getElementById("txtCuenta8").value == "" ||
		document.getElementById("txtCuenta9").value == "" ||
		document.getElementById("txtCuenta10").value == "" ||
		document.getElementById("txtCuenta11").value == "" ||
		document.getElementById("txtCuenta12").value == "" ||
		document.getElementById("txtCuenta13").value == "" ||
		document.getElementById("txtCuenta14").value == "" ||
		document.getElementById("txtCuenta15").value == "" ||
		document.getElementById("txtCuenta16").value == "" ||
		document.getElementById("txtCuenta17").value == "" ||
		document.getElementById("txtCuenta18").value == ""
	)
		texto = texto + '\n    CLABE.';
  
  if (texto!='Ingrese Completos los Datos Requeridos:')
    alert(texto);
  else
	  
    jsSubmit('guardar');
}

function jsValidaCP(campo){

  var CP =  campo.value;
  CP =  new String (CP); 
  if(CP.length > 0 && CP.length < 5){
    alert("Verifique: Codigo postal - Longitud Incorrecta")
    campo.value = "";
    campo.focus();
       return;
  }
  jsSubmit("cargarCP");
}

function jsVerificaTecla(num,obj)
{
	
     var indice=parseInt(num);
     if((window.event.keyCode > 47 && window.event.keyCode < 58)||(window.event.keyCode > 95 && 
       window.event.keyCode < 106))
     {
    	 
	   if(indice!=18)
	  	 indice=indice+1;
	   eval('frmCatalogoProveedores.txtCuenta'+indice+'.focus()');
	   return true;
     }

//     if(window.event.keyCode == 8)
//     {
    	 
//        if(obj=="")
//        {
//           if(indice>4)
//           {
//              indice=indice-1;
//              eval('frmCatalogoProveedores.txtCuenta'+indice+'.value=""');
//              eval('frmCatalogoProveedores.txtCuenta'+indice+'.focus()');
//              return true;
//           }
//        }
//     }
     
}

</script>
</head>
<body>
<html:form method="POST" action="/catalogoProveedores">

<div id="ventana">

  <table width="100%" border="0" cellspacing="0" cellpadding="0">
  	<tr>
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="catproveedores.subtitulo"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td>
        <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="datos"><bean:message key="catproveedores.nombre"/></td>
            <td><html:text property="nombreTxt" size="54" maxlength="70" styleClass="datosTxtEntrada" onkeypress="keyPressStr6();"/><span class="pestana">*</span></td>
            <td class="datos"><bean:message key="catproveedores.contacto"/></td>
            <td><html:text property="contactoTxt" size="54" maxlength="20" styleClass="datosTxtEntrada" onkeypress="keyPressStr6(0);"/><span class="pestana">*</span></td>
            <td class="datos"><bean:message key="catproveedores.provRfc"/></td>
            <td><html:text property="rfcTxt" size="25" maxlength="13" styleClass="datosTxtEntrada" onkeypress="keyPressStr6(1);" /><span class="pestana">*</span></td>
         </tr>
          <tr>
            <td class="datos"><bean:message key="catproveedores.bancos"/></td>
            <td>
              <html:select property="cboBancos" onchange="jsSubmit('banco')" >
                <html:option value="---- Seleccionar ----" ></html:option>
                <html:optionsCollection property="lstBancos" label="descripcion" value="clave"/>
              </html:select><span class="pestana">*</span>
            </td>
            <td class="datos"><bean:message key="catproveedores.numCuenta"/></td>
            <td>
              <html:text property="txtCuenta1"  onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(1,frmCatalogoProveedores.txtCuenta1.value)" style="Width:10px;" 
               maxlength="1" readonly="true" />
              <html:text property="txtCuenta2"  onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(2,frmCatalogoProveedores.txtCuenta2.value)" style="Width:10px;" 
               maxlength="1" readonly="true" />
              <html:text property="txtCuenta3"  onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(3,frmCatalogoProveedores.txtCuenta3.value)" style="Width:10px;" 
               maxlength="1" readonly="true" />
              <html:text property="txtCuenta4" onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(4,frmCatalogoProveedores.txtCuenta4.value)"  style="Width:10px;" 
               maxlength="1" styleId="txtCuenta4"/>
              <html:text property="txtCuenta5" onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(5,frmCatalogoProveedores.txtCuenta5.value)"  style="Width:10px;" 
               maxlength="1" styleId="txtCuenta5"/>
              <html:text property="txtCuenta6" onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(6,frmCatalogoProveedores.txtCuenta6.value)"  style="Width:10px;" 
               maxlength="1" styleId="txtCuenta6"/>
              <html:text property="txtCuenta7" onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(7,frmCatalogoProveedores.txtCuenta7.value)"  style="Width:10px;" 
               maxlength="1" styleId="txtCuenta7"/>
              <html:text property="txtCuenta8" onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(8,frmCatalogoProveedores.txtCuenta8.value)"  style="Width:10px;" 
               maxlength="1" styleId="txtCuenta8"/>
              <html:text property="txtCuenta9" onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(9,frmCatalogoProveedores.txtCuenta9.value)"  style="Width:10px;" 
               maxlength="1" styleId="txtCuenta9"/>
              <html:text property="txtCuenta10" onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(10,frmCatalogoProveedores.txtCuenta10.value)"  style="Width:10px;" 
               maxlength="1" styleId="txtCuenta10"/>
              <html:text property="txtCuenta11" onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(11,frmCatalogoProveedores.txtCuenta11.value)"  style="Width:10px;" 
               maxlength="1" styleId="txtCuenta11"/>
              <html:text property="txtCuenta12" onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(12,frmCatalogoProveedores.txtCuenta12.value)"  style="Width:10px;" 
               maxlength="1" styleId="txtCuenta12"/>
              <html:text property="txtCuenta13" onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(13,frmCatalogoProveedores.txtCuenta13.value)"  style="Width:10px;" 
               maxlength="1" styleId="txtCuenta13"/>
              <html:text property="txtCuenta14" onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(14,frmCatalogoProveedores.txtCuenta14.value)"  style="Width:10px;" 
               maxlength="1" styleId="txtCuenta14"/>
              <html:text property="txtCuenta15" onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(15,frmCatalogoProveedores.txtCuenta15.value)"  style="Width:10px;" 
               maxlength="1" styleId="txtCuenta15"/>
              <html:text property="txtCuenta16" onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(16,frmCatalogoProveedores.txtCuenta16.value)"  style="Width:10px;" 
               maxlength="1" styleId="txtCuenta16"/>
              <html:text property="txtCuenta17" onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(17,frmCatalogoProveedores.txtCuenta17.value)"  style="Width:10px;" 
               maxlength="1" styleId="txtCuenta17"/>
              <html:text property="txtCuenta18" onkeypress="return KeyPressNum(0,0,this)" 
               onkeyup="jsVerificaTecla(18,frmCatalogoProveedores.txtCuenta18.value)"  style="Width:10px;" 
               maxlength="1" styleId="txtCuenta18"/>
              <span class="pestana">*</span>
            </td>
          </tr>
          <tr>  
            <td class="datos">
              <bean:message key="domicilio.domicilio"/>
            </td>
            <td>   
              <html:select property="cboCalle" title="Opci&oacute;n de Calle" style="Width:160px;" styleClass="datosTxtEntrada">
           	    <html:option value="---- Seleccionar ----" ></html:option>
           	    <html:optionsCollection property="lstCalle" label="descripcion" value="clave"/>
          	  </html:select><span class="pestana">*</span><br>
          	  <html:text property="txtCalle" size="54" styleClass="datosTxtEntrada" maxlength="30" onkeypress="keyPressStr6(0);"/><span class="pestana">*</span>
            </td>
            <td class="datos">
              <bean:message key="domicilio.noExt"/>
            </td>  
            <td>
              <html:text property="txtNoExt" styleClass="datosTxtEntrada" maxlength="5" size="5" onkeypress="return KeyPressNum(0,0,this)"/><span class="pestana">*</span>
            </td>       
            <td class="datos">
              <bean:message key="domicilio.noInt"/>
            </td>  
            <td>
              <html:text property="txtNoInt" styleClass="datosTxtEntrada" maxlength="5" size="5" onkeypress="return KeyPressNum(0,0,this)"/>
	        </td>     
          </tr>      
          <tr>  
            <td class="datos">
              <bean:message key="domicilio.cp"/>
            </td>  
            <td>   
              <html:text property="txtCp" size="6" maxlength="5" onkeypress="return KeyPressNum(0,0,this)"
            		   styleClass="datosTxtEntrada" onblur="jsValidaCP(this)"/><span class="pestana">*</span>
            </td>                
            <td class="datos">
              <bean:message key="domicilio.estado"/>
            </td>  
 			<td>
              <html:select property="cboEstado" disabled="true" style="Width:160px;" styleClass="datosTxtEntrada">
               <!--  <html:option value="---- Selecionar ----"></html:option>  -->
                <html:optionsCollection property="lstEstado" label="descripcion" value="clave"/>
              </html:select><span class="pestana">*</span>
            </td> 
          </tr>      
          <tr>  
            <td class="datos">
              <bean:message key="domicilio.ciudad"/>
            </td>  
             <td>   
              <html:select property="cboCiudad" disabled="true" style="Width:150px;" styleClass="datosTxtEntrada">
               <!--  <html:option value="---- Selecionar ----"></html:option> -->
                <html:optionsCollection property="lstCiudad" label="descripcion" value="clave"/>
              </html:select><span class="pestana">*</span>
            </td> 
            <td class="datos">
              <bean:message key="domicilio.colonia"/>
            </td>  
		     <td>
              <html:select property="cboColonia" style="Width:160px;" styleClass="datosTxtEntrada">
                <html:option value="---- Seleccionar ----" ></html:option>
                <html:optionsCollection property="lstColonia" label="descripcion" value="clave"/>
              </html:select><span class="pestana">*</span>
            </td>
          <tr>
            <td class="datos"><bean:message key="catproveedores.correo"/></td>
            <td><html:text property="txtCorreo" maxlength="100" onblur="isEmailAddress(txtCorreo);" size="54" styleClass="datosTxtEntrada"/></td>
            <td class="datos"><bean:message key="catproveedores.accesorio"/></td>
            <td>
              <html:select property="cboAccesorios" >
                <html:option value="---- Seleccionar ----" ></html:option>
                <html:optionsCollection property="lstTipoProd" label="descripcion" value="clave"/>
              </html:select><span class="pestana">*</span>
            </td>
            <td class="datos">Estatus</td>
  			<td class="datos">

				<span class="LabelRed"><nested:write name="frmCatalogoProveedores" property="txtActivo" /></span>
				
  			</td>
              
          </tr>
          <tr><td>&nbsp;</td></tr>
        </table>
         <table width="100%" border="0" cellpadding="0" cellspacing="0" >
          <tr>
            <td colspan="6" class="SubTit"><bean:message key="telefonos.titulo"/></td>
          </tr>
        </table>
        <table width="100%" border="0" cellpadding="0" cellspacing="0" >
          <tr>
            <td colspan="6">
              <table width="50%" align="center">
                <tr>
                  <td width="20%" align="center" class="datosTxtEntrada"><bean:message key="telefonos.tipo"/></td>
                  <td width="10%" align="center" class="etiqueta">&nbsp;</td>
                  <td width="20%" align="center" class="datosTxtEntrada"><bean:message key="telefonos.lada"/></td>
                  <td width="10%" align="center" class="etiqueta">&nbsp;</td>
                  <td width="20%" align="center" class="datosTxtEntrada"><bean:message key="telefonos.numero"/></td>
                  <td width="10%" align="center" class="etiqueta">&nbsp;</td>
                  <td width="20%" align="center" class="datosTxtEntrada"><bean:message key="telefonos.extencion"/></td>
                </tr>
                <tr>
                  <td>
                    <html:select property="cboTipoTel1" style="Width:90px;" styleClass="datosTxtEntrada">
                      <html:optionsCollection property="lstTipoTel1" label="descripcion" value="clave"/>
                    </html:select>
                  </td>
                  <td>-</td>
                  <td>
                    <html:text property="txtLada1" size="5" title="Lada" maxlength="3" styleClass="datosTxtEntrada"
                        onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this);"/><span class="pestana">*</span>
                  </td>
                  <td>-</td>
                  <td>
                    <html:text property="txtTel1" size="10" title="Telefono" maxlength="8" styleClass="datosTxtEntrada"
                        onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this)"/><span class="pestana">*</span>
                  </td>
                  <td>-</td>
                  <td>
                    <html:text property="txtTelExt" size="10" title="Extension" maxlength="8" styleClass="datosTxtEntrada"
                        onkeypress="KeyPressNum(0,0,this);" onblur="jsVerficaCeros(this)"/>
                  </td>
                </tr>           
              </table>
            </td>
          </tr>
        </table>
      </td>      
    </tr>
  </table>
  <table width="100%" border="0" cellpadding="0" cellspacing="0">
    <tr>
      <td>
        <table width="100%" align="center">
          <tr>
            <td colspan="3" class="pestana"><bean:write name="frmCatalogoProveedores" property="msg"/></td>
          </tr>
          <tr>
            <td height="50" align="center">
		      <a href="#" type="button" class="boton" id="btnRegistrar" onclick="jsValidaCampos()" >Guardar</a>
		 	  <a href="#" type="button" class="boton" id="btnLimpiar" onclick="jsSubmit('limpiar')" >Limpiar</a>
            </td>
          </tr>
        </table>
      </td>      
    </tr>
    <tr>
      <td align="center">
  		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr> <td align="center"><div  id="panelDiv" > </div> </td> </tr>
	  	</table>
	  </td>
    </tr>    
  </table>  
  
  
  <table width="95%" border="0" align="center" cellpadding="0" cellspacing="0">
								
								
								<tr>
									<td>
										<table width="90%" border="0" cellpadding="0" cellspacing="0">
											<logic:messagesPresent>
												<html:messages id="error">
													<tr>
														<td class="Estilo3">
															<bean:write name="error" />
														</td>
													</tr>
												</html:messages>
											</logic:messagesPresent>
											<html:messages id="msg" message="true">
													<tr class="Estilo3">
													<td>
														<bean:write name="msg" />
													</td>
												</tr>
											</html:messages>
										</table>
									</td>
								</tr>
  </table>
  
  
  
  </div>
  
  
  <html:hidden property="op" styleId="op"/> 
  <html:hidden property="hdmodif" styleId="hdmodif"/>
  <html:hidden property="selected" styleId="selected"/>
  
</html:form>






</body>
</html:html>