<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%> 
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html:html>
<head>
<title><bean:message key="general.titulo"/></title>
  <link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
  <script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
  <link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
  <script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
  <script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
  <script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
  <meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
  <script type="text/javascript"></script>
  
<script>
function jsConsultar(){
  frmConsultaAutentica.op.value = "consultar";
  frmConsultaAutentica.submit();
}

function jsLimpiar(){
  frmConsultaAutentica.op.value = "init";
  frmConsultaAutentica.submit();
}

function jsGenerarXLS(){
  frmConsultaAutentica.op.value = "generarReporteXLS";
  frmConsultaAutentica.submit();  
}
</script>
</head>
<body leftmargin="0" marginwidth="" class="GridItem" onKeyDown="javascript:jsVerificarF5()" >
  <html:form method="POST" action="/ConsultaAutenticaciones">
    <table width="100%"   height="50% "border="0" align="center" cellpadding="0" cellspacing="0">
      <tr class="pestana" align="center">
      <td width="100%">
        <table width="100%">
          <tr>
            <td colspan="4" align="center" class="TitPrinc">Consulta Autenticaciones Buro<br></td>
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
      </td>
    </tr>
      <tr>
        <td>
          <table width="100%" border="0" class="GridItem" align="center">
            <tr>
              <td width="80%">&nbsp;</td>
            </tr>
            <tr>
      		  <td width="80%" class="SubTit">Cliente</td>
    		</tr>
            <tr>
              <td width="80%">
                <table width="90%"  border="0" align="center" cellpadding="0" cellspacing="0">      		      
                  <tr>
        		    <td class="datos">Nombre</td>
        			<td><html:text name="frmConsultaAutentica" property="txtNombreC" styleClass="datosTxtEntrada" styleId="" maxlength="50" size="20" 
        			      title="Nombre" onkeypress="keyPressStr2(0)"/>
        			</td>
        			<td>&nbsp;</td>
        			<td class="datos">Apellido Paterno</td>
        			<td><html:text name="frmConsultaAutentica" property="txtPaternoC" styleClass="datosTxtEntrada" styleId="" maxlength="50" size="20" 
        			      title="Apellido Paterno" onkeypress="keyPressStr2(0)"/>
        			</td>
        			<td>&nbsp;</td>
                	<td class="datos">Apellido Materno</td>
                	<td><html:text name="frmConsultaAutentica" property="txtMaternoC" styleClass="datosTxtEntrada" styleId="" maxlength="50" size="20" 
        			      title="Apellido Materno" onkeypress="keyPressStr2(0)"/>
        			</td>
      			  </tr>
    			</table>
              </td>
            </tr>
            <tr>
      		  <td width="80%" class="SubTit">Prescriptor</td>
    		</tr>
            <tr>
              <td width="80%">
                <table width="90%"  border="0" align="center" cellpadding="0" cellspacing="0">      		      
                  <tr>
        		    <td class="datos">Nombre</td>
        			<td><html:text name="frmConsultaAutentica" property="txtNombreP" styleClass="datosTxtEntrada" styleId="" maxlength="50" size="20" 
        			      title="Nombre" onkeypress="keyPressStr2(0)"/>
        			</td>
        			<td>&nbsp;</td>
        			<td class="datos">Apellido Paterno</td>
        			<td><html:text name="frmConsultaAutentica" property="txtPaternoP" styleClass="datosTxtEntrada" styleId="" maxlength="50" size="20" 
        			      title="Apellido Paterno" onkeypress="keyPressStr2(0)"/>
        			</td>
        			<td>&nbsp;</td>
                	<td class="datos">Apellido Materno</td>
                	<td><html:text name="frmConsultaAutentica" property="txtMaternoP" styleClass="datosTxtEntrada" styleId="" maxlength="50" size="20" 
        			      title="Apellido Materno" onkeypress="keyPressStr2(0)"/>
        			</td>
      			  </tr>
    			</table>
              </td>
            </tr>           
            <tr>
              <td class="SubTit">Fecha de Consulta Buro</td>
            </tr>
			<tr>
              <td>
                <table width="90%"  border="0" align="center" cellpadding="0" cellspacing="0">
                  <tr>
                    <td>
                      <table width="100%"  border="0" align="center" cellpadding="0" cellspacing="0">
                        <tr>
                          <td class="datos">Fecha Inicio </td>
                          <td>
                          	<html:text name="frmConsultaAutentica" property="txtFecIni" size="13" readonly="true" styleClass="datosTxtEntrada"/>&nbsp;
              					<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario" border="0"/>              
                				<script type="text/javascript">
                  					Calendar.setup({
                  					inputField     :    "txtFecIni",
                  					ifFormat       :    "%d/%m/%Y",
                  					button         :    "imgCalendario"});
                				</script>
						  </td>                          
                          <td width="10%">&nbsp;</td>
                          <td class="datos">Fecha Fin </td>
                          <td>
                          	<html:text name="frmConsultaAutentica" property="txtFecFin" size="13" readonly="true" styleClass="datosTxtEntrada"/>&nbsp;
              					<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>              
                				<script type="text/javascript">
                  					Calendar.setup({
                  					inputField     :    "txtFecFin",
                  					ifFormat       :    "%d/%m/%Y",
                  					button         :    "imgCalendario2"});
                				</script>
						  </td>
                        </tr>
                      </table>
                    </td>                    
                  </tr>
                </table>
              </td>
            </tr>
            <tr>
              <td align="center" height="40">
              	<a href="#" type="button" class="boton" id="btnConsultar" 
					onclick="jsConsultar()">
					Consultar
				</a>&nbsp;&nbsp;
				<a href="#" type="button" class="boton" id="btnLimpiar" 
					onclick="jsLimpiar()" >
					Limpiar
				</a>&nbsp;&nbsp;
				<a href="#" type="button" class="boton" id="btnGenerarXLS" 
					onclick="jsGenerarXLS()" >
					GenerarXLS
				</a>&nbsp;
              </td>
            </tr>  
          </table>
          <table width="90%"  border="0" align="center" cellpadding="0" cellspacing="0">
            <tr>
              <td width="50"></td>
              <td width="970" class="datos" align="center">                    
                  <display:table name="frmConsultaAutentica.lstAutenticaciones"  id="row" pagesize="10" class="EstiloFM" style="datosConFondo" style="Width:990px; text-align: center;" requestURI="ConsultaAutenticaciones.do?op=consultar">
				    <display:column title="N&uacute;mero Solicitud" style="Width:80px; text-align: center;">${row.numeroSolicitud}</display:column>
				    <display:column title="Fecha" style="Width:120px; text-align: center;">${row.fecha}</display:column>
				    <display:column title="Hora" style="Width:50px; text-align: center;">${row.hora}</display:column>
				    <display:column title="Cliente" style="Width:300px; text-align: left;">${row.nombre}&nbsp;${row.paterno}&nbsp;${row.materno}</display:column>
				    <display:column title="Prescriptor" style="Width:300px; text-align: left;">${row.nombrePres}&nbsp;${row.paternoPres}&nbsp;${row.maternoPres}</display:column>    
				    <display:column title="Id Autentica" style="Width:80px; text-align: center;">${row.autentica}</display:column>
                  </display:table>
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