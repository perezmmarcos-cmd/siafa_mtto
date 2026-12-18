<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsSubmit(op){
  frmCatNivelesForm.op.value = op;
  fnMensajeProcesandoNew('<%=request.getContextPath()%>');
  frmCatNivelesForm.submit();
  frmCatNivelesForm.cboPais.disabled=true;
  frmCatNivelesForm.cboCia.disabled=true;
}

function jsBorraDato(hdmodif){
  frmCatNivelesForm.op.value = 'Cargar';
  frmCatNivelesForm.hdmodif.value = hdmodif;
  fnMensajeProcesandoNew('<%=request.getContextPath()%>');
  frmCatNivelesForm.submit();
}

function jsValidaCampos(){
  texto = 'Ingrese Completos los Datos Requeridos:';
  
  if (frmCatProveedoresForm.txtNombre.value == '')
    texto = texto + '\n    Nombre del Proveedor.';
  if (frmCatProveedoresForm.txtContacto.value == '')
    texto = texto + '\n    Nombre del Contacto.';
  if (frmCatProveedoresForm.txtProvRfc.value == '')
    texto = texto + '\n    RFC.';
  if (frmCatProveedoresForm.cboBancos.value == '')
    texto = texto + '\n    Banco.';
  if (frmCatProveedoresForm.cboCalle.value == '')
    texto = texto + '\n    Tipo de Calle.'; 
  if (frmCatProveedoresForm.txtCalle.value == '')
    texto = texto + '\n    Calle.';
  if (frmCatProveedoresForm.txtNoExt.value == '')
    texto = texto + '\n    Numero Exterior.';
  if (frmCatProveedoresForm.txtCp.value == '')
    texto = texto + '\n    Codigo Postal.'; 
  if (frmCatProveedoresForm.cboColonia.value == '')
    texto = texto + '\n    Colonia.';
  if (frmCatProveedoresForm.cboTipoTel1.value == '')
    texto = texto + '\n    Tipo de Telefono.';
  if (frmCatProveedoresForm.txtLada1.value == '')
    texto = texto + '\n    Lada.';
  if (frmCatProveedoresForm.txtTel1.value == '')
    texto = texto + '\n    Telelefono.';
  
  if (texto!='Ingrese Completos los Datos Requeridos:')
    alert(texto);
  else
    jsSubmit('Registrar');
}

</script>

<logic:equal name="frmCatNivelesForm" property="muestraPDF" value="S">
  <script>
  	window.open("<%=request.getContextPath()%>/PagarePDF","","menubar=NO,resizable=YES,toolbar=YES,location=NO");
  </script>
</logic:equal>

</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/catalogos/catNiveles">
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
  	<tr>
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center"><bean:message key="catniveles.tituloprincipal"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <br>
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
  	<tr>
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="catniveles.subtitulo"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td>
        <table width="23%" align="center" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="datos"><bean:message key="catniveles.niveles"/></td>
            <td>
              <html:select property="cboNiveles" onblur="" style="Width:160px;" styleClass="datosTxtEntrada" onchange="jsSubmit('Mostrar')">
                <html:optionsCollection property="lstNiveles" label="nombre" value="valor"/>
              </html:select>
            </td>
          </tr>
          <tr><td>&nbsp;</td></tr>
          <tr><td>&nbsp;</td></tr>
          <tr><td>&nbsp;</td></tr>
          <tr>  
          	<td class="datos">
              <bean:message key="catniveles.pais"/>
            </td>  
            <td>
              <html:select property="cboPais" disabled="true" style="Width:160px;" styleClass="datosTxtEntrada">
                <html:optionsCollection property="lstPais" label="nombre" value="valor"/>
              </html:select>
            </td>
          </tr>
          <tr>
            <td class="datos">
              <bean:message key="catniveles.cia"/>
            </td>  
            <td>
              <html:select property="cboCia" disabled="true" style="Width:160px;" styleClass="datosTxtEntrada">
                <html:optionsCollection property="lstCia" label="nombre" value="valor"/>
              </html:select>
            </td>
          </tr>
          <tr>
          	<td class="datos">
              <bean:message key="catniveles.nivel1"/>
            </td>  
            <td>
              <logic:equal name="frmCatNivelesForm" property="muestraCbo" value="S">
                <html:select property="cboNivel1" style="Width:160px;" styleClass="datosTxtEntrada" onchange="jsSubmit('')">
                  <html:optionsCollection property="lstNivel1" label="nombre" value="valor"/>
                </html:select>
              </logic:equal>
              <logic:equal name="frmCatNivelesForm" property="muestraTxt" value="S">
              	<html:text property="txtNivel1" size="25" styleClass="datosTxtEntrada"/>
              </logic:equal>&nbsp;
            </td>
          </tr>
          <tr>
          	<td class="datos">
              <bean:message key="catniveles.nivel2"/>
            </td>  
            <td>
              <logic:equal name="frmCatNivelesForm" property="muestraCbo2" value="S">
                <html:select property="cboNivel2" style="Width:160px;" styleClass="datosTxtEntrada" onchange="jsSubmit('')">
                 <html:optionsCollection property="lstNivel2" label="nombre" value="valor"/>
                </html:select>
              </logic:equal>
              <logic:equal name="frmCatNivelesForm" property="muestraTxt2" value="S">
              	<html:text property="txtNivel2" size="25" styleClass="datosTxtEntrada"/>
              </logic:equal>
            </td>
          </tr>
          <tr>
          	<td class="datos">
              <bean:message key="catniveles.nivel3"/>
            </td>  
            <td>
              <logic:equal name="frmCatNivelesForm" property="muestraCbo3" value="S">
                <html:select property="cboNivel3" style="Width:160px;" styleClass="datosTxtEntrada" onchange="jsSubmit('')">
                  <html:optionsCollection property="lstNivel3" label="nombre" value="valor"/>
                </html:select>
              </logic:equal>
              <logic:equal name="frmCatNivelesForm" property="muestraTxt3" value="S">
              	<html:text property="txtNivel3" size="25" styleClass="datosTxtEntrada"/>
              </logic:equal>
            </td>
          </tr>
          <tr>
            <td class="datos">
              <bean:message key="catniveles.nivel4"/>
            </td>  
            <td>
              <logic:equal name="frmCatNivelesForm" property="muestraCbo4" value="S">
                <html:select property="cboNivel4" style="Width:160px;" styleClass="datosTxtEntrada" onchange="jsSubmit('')">
                  <html:optionsCollection property="lstNivel4" label="nombre" value="valor"/>
                </html:select>
              </logic:equal>
              <logic:equal name="frmCatNivelesForm" property="muestraTxt4" value="S">
              	<html:text property="txtNivel4" size="25" styleClass="datosTxtEntrada"/>
              </logic:equal>
            </td>
          </tr>
          <tr>
            <td class="datos">
              <bean:message key="catniveles.nivel5"/>
            </td>  
            <td>
              <logic:equal name="frmCatNivelesForm" property="muestraCbo5" value="S">
                <html:select property="cboNivel5" style="Width:160px;" styleClass="datosTxtEntrada">
                  <html:optionsCollection property="lstNivel5" label="nombre" value="valor"/>
                </html:select>
              </logic:equal>
              <logic:equal name="frmCatNivelesForm" property="muestraTxt5" value="S">
              	<html:text property="txtNivel5" size="25" styleClass="datosTxtEntrada"/>
              </logic:equal>
            </td>
          <tr><td></td></tr>
        </table>
      </td>      
    </tr>
  </table>
  <table width="100%" border="0" cellpadding="0" cellspacing="0">
    <tr>
      <td>
        <table width="100%" align="center">
          <tr>
            <td colspan="3" class="pestana"><bean:write name="frmCatNivelesForm" property="msg"/></td>
          </tr>
          <tr>
            <td height="50" align="center">
              <a href="#" type="button" class="boton" id="btnRegistrar" 
		    	onclick="jsSubmit('Registrar')" >
				Registrar
		 	  </a>&nbsp;
		 	  <a href="#" type="button" class="boton" id="btnLimpiar" 
		    	onclick="jsSubmit('Limpiar')" >
				Limpiar
		 	  </a>
            </td>
          </tr>
        </table>
      </td>      
    </tr>    
  </table>  
  <html:hidden property="op"/> 
  <html:hidden property="hdmodif"/>
  <html:hidden property="muestraCbo"/> 
  <html:hidden property="muestraTxt"/>
  <html:hidden property="muestraCbo2"/> 
  <html:hidden property="muestraTxt2"/>
  <html:hidden property="muestraCbo3"/> 
  <html:hidden property="muestraTxt3"/>
  <html:hidden property="muestraCbo4"/> 
  <html:hidden property="muestraTxt4"/>
  <html:hidden property="muestraCbo5"/> 
  <html:hidden property="muestraTxt5"/>
</html:form>
</body>
</html>