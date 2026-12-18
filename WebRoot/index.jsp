<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page language="java"%>
<%@ page errorPage="index_error.jsp" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<html:html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<title>Finanmadrid-Acceso a Usuarios</title>
<script language="JavaScript" type="text/JavaScript">
function js_carga() {
if (window.parent.location!=window.location)
	window.parent.location = "index.jsp"

}
function valida()
{
   if(frmlogin.txtuid.value==""||frmlogin.txtpwd.value=="")
   {
     alert("Verificar usuario y password");
     return;
   }
   /*
   pattern = /[a-zA-Z0-9]/;
   if(pattern.test(frmlogin.txtuid.value) == false || pattern.test(frmlogin.txtpwd.value) == false)
   {
     alert("Verificar usuario y password");
     return;
   }
   pattern = /[,'¿!¡;:\.\?\s]/;
   if(pattern.test(frmlogin.txtuid.value) == true || pattern.test(frmlogin.txtpwd.value) == true)
   {
     alert("Verificar usuario y password");
     return;
   }*/
   frmlogin.op.value="Valida";
   frmlogin.submit();
}

function setFoco(){
	frmlogin.txtuid.focus();
}
</script>
<link rel="SHORTCUT ICON" href="<%=request.getContextPath()%>/media/images/logo.ico"/>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
</head>
<body  class="Home" onload="setFoco();">
<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0" >
  <tr>
    <td align="center" valign="top">
    	<table height="700px" cellpadding="0" cellspacing="0"  class="PantallaLogin" >
      <tr>
        <td align="center" valign="top">	
        	
			<div class="Valida">
	 			<html:form method="POST" action="/Index" onsubmit="return valida()" style="autocomplete:off">
					<table width="430"  border="0" cellspacing="0" cellpadding="0">
			          <tr>
			            <td width="220">&nbsp;</td>
			            <td width="210" height="189">&nbsp;</td>
			          </tr>
			          <tr>
			            <td height="19">&nbsp;</td>
			            <td class="Negrita">Usuario</td>
			          </tr>
			          <tr>
			            <td>&nbsp;</td>
			            <td>
			            <input type="text" name="txtuid" size="35" maxlength="15" autocomplete ="off"
								value="<bean:write name="frmlogin" property="txtuid"/>"
								id="txtuid" onkeypress="if ((window.event.keyCode >= 65 && window.event.keyCode <= 90) ||
			               		(window.event.keyCode >= 97 && window.event.keyCode <= 122)||
			                    (window.event.keyCode >= 48 && window.event.keyCode <= 57 ))
			                    event.returnValue = true; else event.returnValue = false;">
			            </td>
			          </tr>
			          <tr>
			            <td rowspan="2">&nbsp;</td>
			            <td height="21" class="Negrita">Contrase&ntilde;a</td>
			          </tr>
			          <tr>
			            <td align="right">    

			            
			            <input type="password" name="txtpwd" size="35" maxlength="15" autocomplete ="off"
								value="<bean:write name="frmlogin" property="txtpwd"/>"
								id="txtpwd" 
								onkeypress="">			                                  
						</td>
			            </tr>
			          <tr>
			            <td rowspan="3">&nbsp;</td>
			            <td height="19" align="right">&nbsp;</td>
			          </tr>
			          <tr>
			          	<td height="30" align="right"> 
			            	<a href="#" type="button" class="botonesCopia" id="btnEnviar" onclick="valida()" >&nbsp;&nbsp;Entrar&nbsp;&nbsp;</a>
			            </td>
			          </tr>
					  <tr>
							<td class="Estilo3" align="left">
								<logic:messagesPresent>
									<html:messages id="error">
										<bean:write name="error" />
									</html:messages>
								</logic:messagesPresent>
							</td>
						</tr>
						<tr>
							<td class="mensaje" align="left">
								<logic:messagesPresent message="true">
									<html:messages id="message" message="true">
										<bean:write name="message" />
									</html:messages>
								</logic:messagesPresent>
							</td>
						</tr>
			        </table>    
			  		<html:hidden property="op"/>
	            </html:form>      
	          </div>
          	<p align="center">&nbsp;</p>
          </td>
	      </tr>
	    </table>
    </td>
  </tr>
</table>
</body>
</html:html>
