<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<%@ page errorPage="index_error.jsp" %>

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>

<html:html>
<head>

<title>Modulos</title>
<% String strNombreUsuario = (String)session.getAttribute("userName");%>  

<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script language="JavaScript" type="text/JavaScript">

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

<!--
function MM_findObj(n, d) { //v4.01
  var p,i,x;  if(!d) d=document; if((p=n.indexOf("?"))>0&&parent.frames.length) {
    d=parent.frames[n.substring(p+1)].document; n=n.substring(0,p);}
  if(!(x=d[n])&&d.all) x=d.all[n]; for (i=0;!x&&i<d.forms.length;i++) x=d.forms[i][n];
  for(i=0;!x&&d.layers&&i<d.layers.length;i++) x=MM_findObj(n,d.layers[i].document);
  if(!x && d.getElementById) x=d.getElementById(n); return x;
}

function MM_swapImage() { //v3.0
  var i,j=0,x,a=MM_swapImage.arguments; document.MM_sr=new Array; for(i=0;i<(a.length-2);i+=3)
   if ((x=MM_findObj(a[i]))!=null){document.MM_sr[j++]=x; if(!x.oSrc) x.oSrc=x.src; x.src=a[i+2];}
}
//-->
function metodo(name){
        if(name=="operaciones/OperacionesCot.jsp?Cotiza=S")
        	name = "operaciones/OperacionesCot.jsp?Cotiza=S&Estatus=";
        window.parent.frames['mainFrame'].location.href = name;
        //window.parent.frames['mainFrame'].frmInicio.submit();
}

function metodoAp(name){
        window.parent.frames['mainFrame'].location.href = name;
}

function confirmar(valor){
  var x=confirm(valor);
  if (x)
    {
    //   window.location="operaciones/DatosGenerales.jsp"
            metodo('operaciones/ResultadoConsultaCliente.jsp');
    }
  else
    {
      var y=confirm("Desea entrar a Apertura por Personas Morales?");
      if(y){
       //   window.location="operacionesMoral/datosGenerales.jsp"
          metodo('operacionesMoral/consultaCliente.jsp');
       //   metodo('altaCredito/altaSelect.jsp');
        }
      else {
        alert("Para entrar a Apertura necesita elegir entre Personas fisicas y morales");
        }
    }
}

function elegir(){
	
        window.location="opcionApertura.jsp"
}


function cambiarPassword(){
  	cobranza.getNumeroSesiones("Numero_sesiones",function(result){
  		if(result==1){
  			window.open("<%=request.getContextPath()%>/CambioContrasenia.do?validaPopup=true","ventana1","width=400,height=250,scrollbars=YES");
		}else{
			alert("Para cambiar Contraseña, Solo abra una Sesión..");
		}
	});
}

function jsCerrarSesion(){
			window.parent.location="<%=request.getContextPath()%>/Top.do?limpiaSesiones=true";
}
 	
</script>


<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script language="javascript" src="<%=request.getContextPath()%>/scripts/prompt.js"></script>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
</head>

<body class="Header" onKeyDown="javascript:jsVerificarF5()">
  <html:form method="POST" action="/Top">
  <table width="100%"  border="0"  class="Cabezal" cellpadding="0" cellspacing="0">
  <tr>
    <td align="left" ><table height="20px" border="0" cellspacing="0" cellpadding="0">
      <tr>
        <td width="79%">
          <table height="20px" border="0" cellspacing="0" cellpadding="0">
            <tr> 
              <td>&nbsp;&nbsp;</td>
              <td><img src="media/images/flecha1.jpg" width="12" height="16" /></td>
              <td class="usuario">Usuario:</td>
              <td class="nombre"><%= strNombreUsuario %></td>
            </tr>
          </table>
        </td> 
        <td width="21%" align="right">
          <table height="20px" border="0" cellspacing="0" cellpadding="0">
            <tr>       
              <td><img src="<%=request.getContextPath()%>/media/images/flecha1.jpg" width="12" height="16" /></td>
              <td><a href="javascript:cambiarPassword();"  class="btns">CAMBIAR CONTRASE&Ntilde;A </a></td>
              <td>&nbsp;&nbsp;<img src="<%=request.getContextPath()%>/media/images/flecha1.jpg" width="12" height="16" /></td>
              <td><a href="logOut.jsp"  onclick="jsCerrarSesion();"  class="btns" target="_parent">CERRAR SESI&Oacute;N</a>&nbsp;&nbsp;</td>
            </tr>
          </table>
        </td>
      </tr>        
    </table></td>
  </tr>
<tr><td>
<table border="0" align="left" class="CabezalLogo" cellspacing="0" cellpadding="0">
  <tr>
    <td  valign="top" ></td>
  </tr>
</table></td></tr>
<tr><td>
<table border="0" align="left" class="Menu" cellspacing="0" cellpadding="0">
  <tr>
    <td valign="top">
    	<a href="#" onClick="metodo('<%=request.getContextPath()%>/home.jsp');" class="Menu" >Inicio</a>
    </td>
    
    <logic:iterate id="opcionesTop" name="frmIndex" property="listaOpciones" type="finanmadrid.persistencia.pojo.SqlMenus" indexId="inx">
      <td valign="top" id="${opcionesTop.cveObjeto}" >
        <a href="#" onClick="metodo('<%=request.getContextPath()%>${opcionesTop.link}')" class="Menu">${opcionesTop.descripcion}</a>
      </td>
    </logic:iterate>
                    
  </tr>
</table>
</td></tr></table>
  
</html:form>
</body>
</html:html>
