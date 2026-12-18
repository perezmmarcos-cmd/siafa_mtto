<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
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
function jsSubmit(op){
  frmCargaCobros.op.value = op;
  mostrarMascara();//fnMensajeProcesandoNew('<=request.getContextPath()>');
  frmCargaCobros.submit();
}

function jsDescarga(archivo){
  if (archivo=="BITACORA")
    document.location="download.jsp?path="+frmCargaCobros.path.value+"&file="+frmCargaCobros.archivo.value;
  else if (archivo=="NC")
    document.location="download.jsp?path="+frmCargaCobros.path.value+"&file="+frmCargaCobros.archivoNC.value;
}
</script>
</head>
<body onLoad="iniciaMascara();">
<botonTag:maskDiv/>
<html:form method="POST" action="/mdoProcesos/cobros/CargaCobros" enctype="multipart/form-data">
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td>
        <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center"><bean:message key="cargaCobros.tituloprincipal"/></td>
          </tr>
        </table>
      </td>      
    </tr>
    <tr>
      <td>
        <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td width="8%" class="datos"><bean:message key="cargaCobros.fecha_pago"/></td>
            <td width="1%"></td>
            <td width="91%">
              <html:text property="txtFechaPago" size="13" readonly="true" styleClass="datosTxtEntrada" styleId="idFechaPago"/>&nbsp;
              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario" border="0"/>              
                <script type="text/javascript">
                  Calendar.setup({
                  inputField     :    "idFechaPago",
                  ifFormat       :    "%d/%m/%Y",
                  button         :    "imgCalendario"});
                </script>
            </td>                        
          </tr>
          <tr>
            <td class="datos"><bean:message key="cargaCobros.banco"/></td>
            <td></td>
            <td>
              <html:select property="cboBancos" style="Width:170px;" styleClass="datos" onchange="jsSubmit('Banco')">
                <html:optionsCollection property="lstBancos" label="nombre" value="valor"/>
              </html:select>
            </td>                        
          </tr>
          <logic:equal name="frmCargaCobros" property="muestraTipo" value="S">          
            <tr>
              <td class="datos"><bean:message key="cargaCobros.tipo_archivo"/></td>
              <td></td>
              <td>
                <html:select property="cboTipoArchivo" style="Width:110px;" >
                  <html:optionsCollection property="lstTipoArchivo" label="nombre" value="valor"/>
                </html:select>
              </td>                        
            </tr>
          </logic:equal>                    
          <tr>
            <td class="datos"><bean:message key="cargaCobros.archivo"/></td>
            <td></td>
            <td><html:file property="theFile" size="70" styleClass="datosTxtEntrada" /></td>                        
          </tr>          
          <tr><td colspan="3" class="datos"><bean:write name="frmCargaCobros" property="msg"/></td></tr>  
        </table>
      </td>      
    </tr>
    <tr>
      <td>
        <table>
          <tr>
            <td>
              <botonTag:boton   action="Cargar" id="Cargar" call="JavaScript:jsSubmit('Cargar');" page="pgCarga_Cobros_Archivos_Bancos" key="btnCargar"  />
			  <!-- Botón Cargar -->
			  <botonTag:boton   action="Limpiar" id="Limpiar" call="JavaScript:jsSubmit('Limpiar');" page="pgCarga_Cobros_Archivos_Bancos" key="btnLimpiarArchivoCarga"  />
			  <!-- Botón Limpiar -->
              <logic:equal name="frmCargaCobros" property="muestraBitacora" value="S">
                <html:button property="btnBitacora" value="Bitacora" styleClass="boton" onclick="jsDescarga('BITACORA')"/>
              </logic:equal>
              <logic:equal name="frmCargaCobros" property="muestraNC" value="S">
                <html:button property="btnNoCobrados" value="No Cobrados" styleClass="boton" onclick="jsDescarga('NC')"/>
              </logic:equal>              
			</td>
          </tr>
        </table>
      </td>      
    </tr>    
  </table>  
  <html:hidden property="op"/>  
  <html:hidden property="nombreArchivo"/>
  <html:hidden property="archivo"/>
  <html:hidden property="archivoNC"/>
  <html:hidden property="path"/>
  <html:hidden property="muestraTipo"/>
  <html:hidden property="muestraBitacora"/>
  <html:hidden property="muestraNC"/>
</html:form>
</body>
</html>
