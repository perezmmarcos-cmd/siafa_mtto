<%@ page contentType="text/html; charset=iso-8859-1" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>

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
<title>:: FINANMADRID :: Consultas</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css"
 title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
</head>
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script language="javascript" src="<%=request.getContextPath()%>/scripts/valida.js"></script>

  <script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
     window.name="menuCriterios";
    var sRen;
    var sRenAnt;
			
    function jsConsultar(){
        frmCriterios.op.value = "CONSULTAR";
        frmCriterios.submit();
    }

    /**
     * funcion que formatea el texto eliminando espacios y trasformando la cadena a mayusculas
     */

  

</script>

<body leftmargin="0" marginwidth="" class="GridItem" onKeyDown="javascript:jsVerificarF5()">
<html:form styleId="frmCriterios" method="post" action="/CiteQuery">
<table width="100%"   height="50% "border="0" align="center" cellpadding="0" cellspacing="0">
  <tr>
    <td  align="center" class="TitPrinc"><bean:message key="criterios.tituloprincipal"/></td>
  </tr>
  <tr><td>
    <table width="100%" border="0" class="GridItem" align="center">
      <tr><td class="SubTit" id="tFecha"><bean:message key="criterios.subtitulooperacion"/></td></tr>
      <tr>
        <td>
          <table width="90%" border="0" cellpadding="0" cellspacing="0">
            <tr>
              <td>
                <table width="100%" border="0" cellpadding="0" cellspacing="0">
                  <tr>
                    <td width="8%" class="datos"><bean:message key="criterios.contrato"/></td>
                    <td>
                      <html:text property="txtContrato" maxlength="15" title="Contrato" onkeypress="return KeyPressNum(0,0,this);"/>
                    </td>
                    <td width="25%">&nbsp;</td>
                    <td width="17%" class="datos">&nbsp;&nbsp;<bean:message key="criterios.fechainicio"/></td>
                    <td width="17%" class="etiqueta">
                      <html:text property="txtFecIni" size="10" maxlength="10" readonly="true"/>
                      <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario" border="0"/>              
                      <script type="text/javascript">
                       Calendar.setup({
                       inputField     :    "txtFecIni",
                       ifFormat       :    "%d/%m/%Y",
                       button         :    "imgCalendario"});
                      </script>
                    </td>
                    <td width="15%" class="datos"><bean:message key="criterios.fechafin"/></td>
                    <td width="20%" class="etiqueta">
                      <html:text property="txtFecFin" size="10" maxlength="10" readonly="true"/>
                      <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendarioF" border="0"/>              
                      <script type="text/javascript">
                       Calendar.setup({
                       inputField     :    "txtFecFin",
                       ifFormat       :    "%d/%m/%Y",
                       button         :    "imgCalendarioF"});
                      </script>
                    </td>
                    <td width="40%">&nbsp;</td>
                  </tr>
                </table>
              </td>
            </tr>
          </table>
        </td>
      </tr>
    <tr>
      <td width="100%" class="SubTit"><bean:message key="criterios.subtitulocliente"/></td>
    </tr>
    <tr>
     <td width="100%">
      <table width="90%"  border="0" cellpadding="0" cellspacing="0">
       <tr>
       	<td width="3%">&nbsp;</td>
        <td width="4%" class="datos"><bean:message key="criterios.rfc"/></td>
        <td>
          <html:text property="txtRfcCli" maxlength="15" title="Rfc cliente" onkeypress="keyMayus(this);"/>
        </td>
        <td>&nbsp;</td>
        <td class="datos"><bean:message key="criterios.nombre"/></td>
        <td>
          <html:text property="txtNombreCli" onkeypress="keyMayus(this);"/>
        </td>
        <td>&nbsp;</td>
        <td class="datos"><bean:message key="criterios.paterno"/></td>
        <td>
          <html:text property="txtPaternoCli" onkeypress="keyMayus(this);"/>
        </td>
        <td>&nbsp;</td>
        <td class="datos"><bean:message key="criterios.materno"/></td>
        <td>
          <html:text property="txtMaternoCli" onkeypress="keyMayus(this);"/>
        </td>
       </tr>
     </table>
    </td>
    </tr>
        <tr>
          <td width="80%" class="SubTit"><bean:message key="criterios.subtituloprescriptor"/></td>
        </tr>
        <tr><td width="80%"><table width="90%"  border="0" cellpadding="0" cellspacing="0">
      <tr>
        <td width="3%">&nbsp;</td>
        <td width="4%" class="datos"><bean:message key="criterios.rfc"/></td>
        <td>
          <html:text property="txtRfcPres" onkeypress="keyMayus(this);"/>
        </td>
        <td>&nbsp;</td>
        <td class="datos"><bean:message key="criterios.nombre"/></td>
        <td>
          <html:text property="txtNombrePres" onkeypress="keyMayus(this);"/>
        </td>
        <td>&nbsp;</td>
        <td class="datos"><bean:message key="criterios.paterno"/></td>
        <td>
          <html:text property="txtPaternoPres" onkeypress="keyMayus(this);"/>
        </td>
        <td>&nbsp;</td>
        <td class="datos"><bean:message key="criterios.materno"/></td>
        <td>
          <html:text property="txtMaternoPres" onkeypress="keyMayus(this);"/>
        </td>
      </tr>
    </table></td></tr>
        <tr>
          <td>
            <table width="100%" "border="0" cellpadding="0" cellspacing="0">
              <tr>
                <td width="50%" class="SubTit"><bean:message key="criterios.subtituloproveedor"/></td>
                <td width="50%" class="SubTit"><bean:message key="criterios.subtitulotipoestatus"/></td>     
              </tr>
             </table>
          </td>
         </tr>
              <tr>
                <td>
                  <table width="97%" border="0" cellpadding="0" cellspacing="0">
                    <tr>
                      <td width="8%">&nbsp;</td>
                      <td class="datos" width="9%"><bean:message key="criterios.rfc"/></td>
                      <td width="8%">
                        <html:text property="txtRfcProv" onkeypress="keyMayus(this);"/>
                      </td>
                      <td width="7%">&nbsp;</td>
                      <td class="datos"><bean:message key="criterios.nombre"/></td>
                      <td width="3%">&nbsp;</td>
                      <td>
                        <html:text property="txtNombreProv" size="40"  onkeypress="keyMayus(this);"/>
                      </td>
                      <td width="14%">&nbsp;</td>                    
                      <td class="datos" width="11%"><bean:message key="criterios.tipoplan"/></td>                      
                      <td>
                        <html:select property="cboType" style="Width:150px;" styleClass="datos">
                          <html:optionsCollection property="lsPlan" label="nombre" value="valor"/>
                        </html:select>
                      </td>
                      <td width="10%">&nbsp;</td>
                        <td width="10%" class="datos"><bean:message key="criterios.estatus"/></td>
                        <td width="15%">
                          <table id="tSFace" style="display:block;">
                            <tr>
                              <td>
                                <html:select style="Width:210px;" property="cboStatus" onchange="jsValidaEdo(this)" styleClass="datos">
                                <html:optionsCollection property="lsStatus" label="nombre" value="valor"/>
                                </html:select>
                              </td>
                            </tr>
                          </table>
                          <table id="tSPlan" style="display:none;">
                            <tr>
                              <td>
                                <html:select property="cboSConfia">
                                  <!-- tipo="combo" clavePadre="" clave="cve_status" descripcion="descripcion" 
                                   table="status_operacion" fechaInicio="" fechaFin=""  selectedIndex="" claveOrigen="" filtro=""/ -->
                                </html:select>
                                <html:select property="cboSGene">
                                </html:select>
                              </td>
                            </tr>
                          </table>
                        </td>
                        <td width="40%">
                          <table id="idNInv" style="display:block;"><tr><td>&nbsp;</td></tr></table>
                          <table id="idInv" style="display:none;">
                            <tr>
                              <td><bean:message key="criterios.empresas"/></td>
                              <td align="center">
                                <html:select property="cboEmpInv">
                                </html:select>
                              </td>
                            </tr>
                          </table>
                        </td>
                    </tr>
                  </table>
                </td>
              </tr>
            </table>                    
    <tr><td>&nbsp;</td></tr>
    <tr><td>&nbsp;</td></tr>
    <tr>    
      <td align="center">
        <table>
          <tr>
            <td><a href="#" type="button" class="boton" onclick="jsConsultar()"><bean:message key="criterios.consultar"/></a></td>
            <td><a href="#" type="button" class="boton" onclick="jsEmpInves()"><bean:message key="criterios.empresas"/></a></td>
            <td><a href="#" type="button" class="boton" onclick="jsDetalle();"><bean:message key="criterios.detalle"/></a></td>
            <td><a href="#" type="button" class="boton" onClick="jsSimuPagos()"><bean:message key="simuladorP.tituloprincipal"/></a></td>
            <td><a href="#" type="button" class="boton" onclick="jsCarta();"><bean:message key="criterios.carta"/></a></td>
          </tr>
        </table>
      </td>
    </tr>
    <tr>
      <td>
        <table width="100%" border="0">
          <tr>
            <td>
              <display:table name="lstDatos" id="row" pagesize="10" class="EstiloFM" style="datosConFondo" 
               requestURI="CiteQuery.do">
				<display:column property="id.numeroContrato" title="Contrato" headerClass="hd1" style="Width:110px;" />
                
              </display:table>
            </td>
          </tr>          
        </table>
      </td>
    </tr>
  </table>

<html:hidden property="hdTFecha"/>
<html:hidden property="op"/>
</html:form>
</body>
</html>
