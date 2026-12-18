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
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/utilstarifas.js'></script>		

<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsAutorizar()
{
   if(window.opener.document.getElementById(frmAutorizaTarifa.txtUsuario.value))
     {
       if(window.opener.document.getElementById(frmAutorizaTarifa.txtUsuario.value).value==frmAutorizaTarifa.txtPassword.value) 
         {
         
         if(window.opener.document.getElementById("txtAutorizando").value=="T")
           {
            window.opener.document.getElementById("txtAutorizaUsr").value=frmAutorizaTarifa.txtUsuario.value;
            window.opener.jsAutorizaTarifa('Autorizar');
           } 
            else
                if(window.opener.document.getElementById("txtAutorizando").value=="C")
                   {
                   window.opener.document.getElementById("txtAutorizaUsr").value=frmAutorizaTarifa.txtUsuario.value;
                   window.opener.jsAutorizaTarifa('GuardarCondicion');
                   }
					else
                        if(window.opener.document.getElementById("txtAutorizando").value=="P")
                          {
                           window.opener.document.getElementById("txtAutorizaUsr").value=frmAutorizaTarifa.txtUsuario.value;
                           window.opener.jsAutorizaTarifa('GuardarPlazos');
                          }
                          else
                              if(window.opener.document.getElementById("txtAutorizando").value=="R")
                                window.opener.jsReporte('TarifasActivas'); 
         window.close();
         }
         else
             {
              alert('USUARIO NO AUTORIZADO');
             } 	
    }
    else
       {
        alert('USUARIO NO AUTORIZADO');
        } 	
}

function jsCancelar(){
  window.close();
}

function jsLimpiaForma()
{
 frmAutorizaTarifa.msj.value='';
}

</script>

</head>

<body onKeyDown="javascript:jsVerificarF5()">
<html:form  method="POST" action="/AutorizaTarifa">
  <table width="300" align="center" border="0" cellspacing="0" cellpadding="0" >
  	<tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center"><bean:message key="catalog.tarifas.tituloAutorizacion"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
 </table>
 <br>
 <table width="300" align="center" border="0" cellspacing="0" cellpadding="0">
  	<tr>
  	  <td width="200" class="datos" align="left" ><bean:message key="catalog.tarifas.usuarioAutorizacion"/></td>
      <td width="100"><html:text property="txtUsuario"  size="20" maxlength="13" styleClass="datosTxtEntrada"/></td>      
  	</tr>
  	<tr>
  	  <td width="200" class="datos" align="left" ><bean:message key="catalog.tarifas.passwordAutorizacion"/></td>
      <td width="100"><html:password property="txtPassword" size="20" styleClass="datosTxtEntrada" 
          maxlength="15" onkeypress=""/></td>      
  	</tr>
  	<tr>
  	  <td colspan="2" align="center" class="Estilo3" height="20"><bean:write name="frmAutorizaTarifa" property="msj"/></td>
  	</tr>
    <tr>
  	  <td colspan="2" align="center">
   	    <a href="#" type="button" class="boton" id="btnConsultar" onclick="jsAutorizar()" >Aceptar</a>&nbsp; 
  	    <a href="#" type="button" class="boton" id="btnConsultar" onclick="jsCancelar()" >Cancelar</a>&nbsp;
  	  </td>
  	</tr>  
  </table>
  <html:hidden property="op"/>   
</html:form>
</body>
</html>
