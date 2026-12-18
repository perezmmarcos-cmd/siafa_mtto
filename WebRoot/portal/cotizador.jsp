<html>
<head>
<title>.::FINANMADRID-FINANCIAMIENTO::.</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<!--Fireworks MX 2004 Dreamweaver MX 2004 target.  Created Tue Jan 11 12:34:57 GMT-0600 (Mexico Standard Time) 2005-->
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
</script>

<%
	String rutaCotizador = "";
        rutaCotizador = "../operaciones/OperacionesCot.jsp?Cotiza=P&Estatus=";
%>
<link href="styleindex.css" rel="stylesheet" type="text/css">
</head>
<body bgcolor="#ffffff" background="images/fondolinea.gif" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" onLoad="MM_preloadimages('images/index_over2.gif','images/index_over3.gif','images/index_over4.gif','images/index_over5.gif','images/index_over6.gif','images/index_over7.gif','images/index_over9.jpg','images/index_over1.gif')">
<table background="images/fondotabpag.gif" width="770" height="100%" border="0" align="center" bgcolor= "#C72723">
  <tr>
    <td height="21" align="center" valign="middle"><table border="0" cellpadding="0" cellspacing="0" width="770">
        <!-- fwtable fwsrc="prop1.png" fwbase="index.gif" fwstyle="Dreamweaver" fwdocid = "1621085481" fwnested="1" -->
        <tr>
          <td><a href="index.htm" target="_self" onMouseOver="MM_swapImage('Image18','','images/index_over1.jpg',1)" onMouseOut="MM_swapImgRestore()"><img src="images/index1.jpg" name="Image18" width="770" height="107" border="0"></a></td>
        </tr>
        <tr>
          <td><table align="left" border="0" cellpadding="0" cellspacing="0" width="770">
              <tr>
                <td><a href="quienes.htm" target="_self" onMouseOver="MM_swapImage('Image11','','images/index_over2.gif',1)" onMouseOut="MM_swapImgRestore()"><img src="images/index2.gif" name="Image11" width="159" height="23" border="0"></a></td>
                <td><a href="servicios.htm" target="_self" onMouseOver="MM_swapImage('Image12','','images/index_over3.gif',1)" onMouseOut="MM_swapImgRestore()"><img src="images/index3.gif" name="Image12" width="119" height="23" border="0"></a></td>
                <td><a href="actividad.htm" target="_self" onMouseOver="MM_swapImage('Image13','','images/index_over4.gif',1)" onMouseOut="MM_swapImgRestore()"><img src="images/index4.gif" name="Image13" width="119" height="23" border="0"></a></td>
                <td><a href="/FinanMadrid/index.jsp" target="_blank" onMouseOver="MM_swapImage('Image14','','images/index_over5.gif',1)" onMouseOut="MM_swapImgRestore()"><img src="images/index5.gif" name="Image14" width="118" height="23" border="0"></a></td>
                <td><a href="contacto.jsp" target="_self" onMouseOver="MM_swapImage('Image15','','images/index_over6.gif',1)" onMouseOut="MM_swapImgRestore()"><img src="images/index6.gif" name="Image15" width="119" height="23" border="0"></a></td>
                <td><img src="images/index_over7.gif" width="136" height="23"></td>
              </tr>
            </table></td>
        </tr>
        <tr>
          <td><table align="left" border="0" cellpadding="0" cellspacing="0" class="textindex">
              <tr>
                <td  background="images/fon_pag_interior.jpg" valign="top">
              	<table width="100%" align="center" cellpadding="0" cellspacing="0" class="textindex" >
                    <tr>
                    <td valign="top"  align="center" class="contenido"><br>
			<iframe   src=<%=rutaCotizador%> height="400" width="92%" title="Cotizador" name="IfrmCotizador" frameborder="no"> </iframe>
                    </td>
                  </tr>
                  </table>
			    </td>
        </tr>
        <tr>
          <td><img src="images/index_over9.gif" width="770" height="60"></td>
        </tr>
      </table></td>
  </tr>
  </table>
</table>
</body>
</html>
