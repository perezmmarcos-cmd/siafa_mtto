<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html:html>
<head>
<title>Finanmadrid-Menu Principal</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script language="javascript" src="./scripts/util.js"></script>
<link href="Styles.css" rel="stylesheet" type="text/css">

   <SCRIPT LANGUAGE="JavaScript">

function writeMarquee() {
  document.write("<marquee scrolldelay='250' scrollamount='20'>.::FINANMADRID le da la mas cordial Bienvenida::.");
}

function jsVerificaPantalla(pantalla) {
  frmMenuPrincipal.op.value = pantalla;
  frmMenuPrincipal.submit();
}

</script>

<script language="JavaScript" type="text/JavaScript">

function MM_swapImgRestore() { //v3.0
  var i,x,a=document.MM_sr; for(i=0;a&&i<a.length&&(x=a[i])&&x.oSrc;i++) x.src=x.oSrc;
}

function MM_preloadImages() { //v3.0
  var d=document; if(d.images){ if(!d.MM_p) d.MM_p=new Array();
    var i,j=d.MM_p.length,a=MM_preloadImages.arguments; for(i=0; i<a.length; i++)
    if (a[i].indexOf("#")!=0){ d.MM_p[j]=new Image; d.MM_p[j++].src=a[i];}}

}

function MM_findObj(n, d) { //v4.01
  var p,i,x;  if(!d) d=document; if((p=n.indexOf("?"))>0&&parent.frames.length) {
    d=parent.frames[n.substring(p+1)].document; n=n.substring(0,p);}
  if(!(x=d[n])&&d.all) x=d.all[n]; for (i=0;!x&&i<d.forms.length;i++) x=d.forms[i][n];
  for(i=0;!x&&d.layers&&i<d.layers.length;i++) x=MM_findObj(n,d.layers[i].document);
  if(!x && d.getElementById) x=d.getElementById(n); return x;
}

function MM_swapImage(imgprobar) { //v3.0
  pTexto.value="NADA"
  var i,j=0,x,a=MM_swapImage.arguments; document.MM_sr=new Array; for(i=0;i<(a.length-2);i+=3)
   if ((x=MM_findObj(a[i]))!=null){document.MM_sr[j++]=x; if(!x.oSrc) x.oSrc=x.src; x.src=a[i+2];}
}
</script>
<STYLE type="text/css">
  A:link {COLOR: red; TEXT-DECORATION: none}
  A:visited {COLOR: red; TEXT-DECORATION: none}
  A:active {TEXT-DECORATION: none}
  A:hover {COLOR: blue; TEXT-DECORATION: underline} -->
</STYLE>
</head>

<body leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" 
 onLoad="MM_preloadImages('images/main_over5.jpg','images/main_over9.jpg','images/main_over7.jpg','images/main_over10.jpg','images/main_over11.jpg','images/main_over13.jpg','images/main_over12.jpg','images/main_over14.jpg');">
  <html:form method="POST" action="/MenuPrincipal">
    <table width="100%" height="100%" border="0" align="center">
      <tr>
        <td width="20%" align="left"  valign="top">
          <table width="145" border="0" cellspacing="0" cellpadding="0" >
            <tr>
              <td width="145" height="80" colspan="4"></td>
            </tr>
          </table>
        </td>
        <td width="80%" align="center" valign="middle">
          <table width="570" border="0" cellspacing="0" cellpadding="0" align="left" >
            <tr>
              <td colspan="4"   height="46">
                <table width="590" border="0" cellspacing="0" cellpadding="0">
                  <tr>
                    <td width="500" class="pestana" align="center">
                      <SCRIPT LANGUAGE="JavaScript">writeMarquee()</script>
                    </td>
                  </tr>
                </table>
              </td>
            </tr>
            
            <tr>
              <td align="center" colspan="4" valign="top">
                <table align="center" width="0" border="0" cellspacing="0" cellpadding="0">
                  <tr>
                  <td align="center">
                  <logic:iterate id="opciones" name="frmMenuPrincipal" property="listaOpciones" 
                   type="finanmadrid.beans.menu.PantallaBean" indexId="inx">                                          
                      
                      <logic:equal name="opciones" property="idOption" value="1">
                        <logic:equal name="opciones" property="acceso" value="1">
                            <a href='javaScript: jsVerificaPantalla("Catalogo")' 
                             onMouseOut="MM_swapImgRestore();window.status='FM: FINANMADRID|México'; return true" 
                             onMouseOver="MM_swapImage('imgCatalogos','','images/main_over1.jpg',1);window.status='Catalogos'; return true">
                              <img src="images/main1.jpg" name="imgCatalogos" border="0">
                            </a>
                        </logic:equal>
                      </logic:equal>
                      <logic:equal name="opciones" property="idOption" value="2">
                        <logic:equal name="opciones" property="acceso" value="1">
                            <a href='javaScript: jsVerificaPantalla("Tarifas")'
                             onMouseOut="MM_swapImgRestore();window.status='FM: FINANMADRID|México'; return true" 
                             onMouseOver="MM_swapImage('imgTarifas','','images/main_over2.jpg',1);window.status='Tarifas'; return true">
                              <img src="images/main2.jpg" name="imgTarifas" border="0" >
                            </a>
                        </logic:equal>
                      </logic:equal>
                      <logic:equal name="opciones" property="idOption" value="3">
                        <logic:equal name="opciones" property="acceso" value="1">
                            <a href='javaScript: jsVerificaPantalla("Personas")' 
                             onMouseOut="MM_swapImgRestore();window.status='FM: FINANMADRID|México'; return true" 
                             onMouseOver="MM_swapImage('imgPersonas','','images/main_over15.jpg',1);window.status='Personas'; return true">
                              <img src="images/main15.jpg" name="imgPersonas" border="0">
                            </a>
                        </logic:equal>
                      </logic:equal>
                      <logic:equal name="opciones" property="idOption" value="4">
                        <logic:equal name="opciones" property="acceso" value="1">
                            <a href='javaScript: jsVerificaPantalla("Cotizador")' 
                             onMouseOut="MM_swapImgRestore();window.status='FM: FINANMADRID|México'; return true" 
                             onMouseOver="MM_swapImage('imgCotizador','','images/main_over4.jpg',1);window.status='Cotizador'; return true">
                              <img src="images/main4.jpg" name="imgCotizador" border="0">
                            </a>
                        </logic:equal>
                      </logic:equal>
                      <logic:equal name="opciones" property="idOption" value="5">
                        <logic:equal name="opciones" property="acceso" value="1">
                            <a href='javaScript: jsVerificaPantalla("Autorizaciones")' 
                             onMouseOut="MM_swapImgRestore();window.status='FM: FINANMADRID|México'; return true" 
                             onMouseOver="MM_swapImage('imgAutorizaciones','',
                              'images/main_over6.jpg',1);window.status='Autorizaciones'; return true">
                              <img src="images/main6.jpg" name="imgAutorizaciones" border="0">
                            </a>
                        </logic:equal>
                      </logic:equal>
                      <logic:equal name="opciones" property="idOption" value="6">
                        <logic:equal name="opciones" property="acceso" value="1">
                            <a href='javaScript: jsVerificaPantalla("Apertura")' 
                             onMouseOut="MM_swapImgRestore();window.status='FM: FINANMADRID|México'; return true" 
                             onMouseOver="MM_swapImage('imgClientes','','images/main_over7.jpg',1);window.status='Apertura'; return true">
                              <img src="images/main7.jpg" name="imgClientes" border="0" >
                            </a>
                        </logic:equal>
                      </logic:equal>
                      <logic:equal name="opciones" property="idOption" value="7">
                        <logic:equal name="opciones" property="acceso" value="1">
                            <a href='javaScript: jsVerificaPantalla("Activacion")' onMouseOut="MM_swapImgRestore();window.status='FM: FINANMADRID|México'; return true" onMouseOver="MM_swapImage('imgCredito','','images/main_over8.jpg',1);window.status='Activación'; return true"><img src="images/main8.jpg" name="imgCredito" border="0"></a>
                        </logic:equal>
                      </logic:equal>
                      <logic:equal name="opciones" property="idOption" value="8">
                        <logic:equal name="opciones" property="acceso" value="1">
                            <a href='javaScript: jsVerificaPantalla("Consultas")' 
                             onMouseOut="MM_swapImgRestore();window.status='FM: FINANMADRID|México'; return true" 
                             onMouseOver="MM_swapImage('imgConsultas','','images/main_over9.jpg',1);window.status='Consultas'; return true">
                              <img src="images/main9.jpg" name="imgConsultas" border="0">
                            </a>
                        </logic:equal>
                      </logic:equal>
                      <logic:equal name="opciones" property="idOption" value="9">
                        <logic:equal name="opciones" property="acceso" value="1">
                            <a href='javaScript: jsVerificaPantalla("Procesos")' 
                             onMouseOut="MM_swapImgRestore();window.status='FM: FINANMADRID|México'; return true" 
                             onMouseOver="MM_swapImage('imgProcesos','','images/main_over14.jpg',1);window.status='Procesos'; return true">
                              <img src="images/main14.jpg" name="imgProcesos" border="0" >
                            </a>
                        </logic:equal>
                      </logic:equal>
                      <logic:equal name="opciones" property="idOption" value="10">
                        <logic:equal name="opciones" property="acceso" value="1">                          
                            <a href='javaScript: jsVerificaPantalla("Comision")' 
                             onMouseOut="MM_swapImgRestore();window.status='FM: FINANMADRID|México'; return true" 
                             onMouseOver="MM_swapImage('imgComision','','images/main_over10.jpg',1);window.status='Comisión'; return true">
                              <img src="images/main10.jpg" name="imgComision" border="0">
                            </a>
                        </logic:equal>
                      </logic:equal>                      
                  </logic:iterate>
                  </td>
                  </tr>
                </table>
              </td>
            </tr>              
            <tr>
              <td colspan="4" background="images/main17.gif" height="80" align="center">
                <span id="pTexto" style="background-color:#FFFFFF; font-color:#000000 " >FM: FINANMADRID|México</span>
              </td>
            </tr>
          </table>
        </td>
      </tr>
    </table>
    <html:hidden property="op"/>
  </html:form>
</body>
</html:html>