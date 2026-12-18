<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<html:html>
<head>
<title><bean:message key="general.titulo"/></title>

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
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>

</head>
<script type="text/javascript">

	function jsVerificarF5(){
		var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}
	
	function jsLimpiar(){
		document.getElementById("idBitacoraConf").value= "";
		document.getElementById("comboTipoReporte").value= "";
		document.getElementById("comboEstatus").value= "";
		document.getElementById("fechaRecepcionInicial").value= "";
		document.getElementById("fechaRecepcionFinal").value= "";
		document.getElementById("op").value= "init";
		mostrarMascara();
		document.forms[0].submit();
	}
	
	function jsConsultar(){
			document.getElementById("op").value="consultar";
			mostrarMascara();
			document.forms[0].submit();

	}
	
	function jsConsultarRpt(idBitacoraConf){
		window.open("<%=request.getContextPath()%>/RptResultConfid.do?op=consultar&idBitacoraConf="+idBitacoraConf,"", "width=900,height=500,scrollbars=YES,modal=yes");
	}
	
	
	
</script>
	<botonTag:maskDiv/>
	<div id="divBody">
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/RptAdminConfid">
	<table width="100%">
		<tr>
			<td align="center" class="SubTit" width="100%" cellspacing="0" cellpadding="0">
				Administración Reportes Confidenciales
			</td>
		</tr>
	</table>

	<table width="100%">
	    <tr>
	      <td>
	        <table width="100%" height="30" border="0" cellspacing="0" cellpadding="0">
			<logic:messagesPresent>
				<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
			</logic:messagesPresent>
			<html:messages id="msg" message="true">
				<tr class="datos"><td><bean:write name="msg"/></td></tr>
			</html:messages>
	        </table>
	      </td>
	    </tr>
	</table>
	
	<table>
	<tr class="pestana" align="center">
			<td>
				<table width="100%">
					<tr>
						<td align="left">
							<table width="100%" >
								<tr>
								<td> 
										<table align="left">
											<tr>
													<td class="datos" align="left">
														No de Reporte :
													</td>
													<td align="left" width="">
	          												<nested:text name="frmRptAdminConfid" property="idBitacoraConf"  styleId="idBitacoraConf" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(1);"/>
													</td>

													<td class="datos" align="left" >
														Fecha de Inicio :
													</td>
										            <td width="30%">
										              <html:text name="frmRptAdminConfid" property="fechaRecepcionInicial" styleId="fechaRecepcionInicial" readonly="true" styleClass="datosTxtEntrada" />
										              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
										                <script type="text/javascript">
										                  Calendar.setup({
										                  inputField     :    "fechaRecepcionInicial",
										                  ifFormat       :    "%d/%m/%Y",
										                  button         :    "imgCalendario1"});
										                </script>
										            </td>
													
													
													<td class="datos" align="left" >
														Fecha de Final :
													</td>
										            <td width="30%">
										              <html:text name="frmRptAdminConfid" property="fechaRecepcionFinal" styleId="fechaRecepcionFinal" readonly="true" styleClass="datosTxtEntrada" />
										              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
										                <script type="text/javascript">
										                  Calendar.setup({
										                  inputField     :    "fechaRecepcionFinal",
										                  ifFormat       :    "%d/%m/%Y",
										                  button         :    "imgCalendario2"});
										                </script>
										            </td>
													
													<td class="datos" align="left" >
														Tipo de Reporte :
													</td>
													<td align="left" width="">
		          										<html:select property="comboTipoReporte" styleId="comboTipoReporte" onchange="jsObtenerInusualPreocupante(this);"> 
														<html:option value="---- Selecionar ----"></html:option>
															<html:optionsCollection property="tipoReporteList" label="descripcion" value="clave"  />
														</html:select>
		          									</td>
													
													<td class="datos" align="left" >
														Estatus :
													</td>
													<td align="left" width="">
														<html:select property="comboEstatus" styleId="comboEstatus" onchange="jsObtenerInusualPreocupante(this);"> 
														<html:option value="---- Selecionar ----"></html:option>
															<html:optionsCollection property="estatusList" label="descripcion" value="clave"  />
														</html:select>
													</td>
											</tr>	
											
											
											<tr>
												<td align="left">
													<html:button property="" value="Consultar" title="Consultar"
														styleClass="boton" onclick="jsConsultar();">
													</html:button>
												</td>
												<td align="left">
													<html:button property="" value="Limpiar" title="Limpiar"
														styleClass="boton" onclick="jsLimpiar();">
													</html:button>
												</td>
										    </tr>
											
										</table>
								</td>
								</tr>
								
								<tr>
								<td>
			<table align="center" >
			<tr>
			<td>
			
			  <display:table name="repoConfiList" pagesize="10" id="row" class="EstiloFM" style="datosConFondo" 
            			   requestURI="RptAdminConfid.do" >

							    <display:column title="Reporte No" headerClass="hd11" style="text-align: center; Width:20%">
									   	<nested:write name="row" property="idBitacoraConf" />
							    </display:column>

							    <display:column title="Fecha Recepción" headerClass="hd11" style="text-align: center; Width:20%">
										<nested:write name="row" property="fechaRecepcion" format="dd/MM/yyyy" />
							    </display:column>

							    <display:column title="Tipo de Reporte" headerClass="hd11" style="text-align: center; Width:40%">
									   	<nested:write name="row" property="rptConfidencial" />
							    </display:column>

							    <display:column title="Estatus" headerClass="hd11" style="text-align: center; Width:20%">
									   	<nested:write name="row" property="estatus" />
							    </display:column>
							    
		 						<display:column title="Fecha de Atención" headerClass="hd11" style="text-align: center; Width:30%">
										   	<nested:write name="row" property="fechaDictamen" />
								</display:column>
							    
							    <display:column title="Detalle" headerClass="hd11" style="text-align: center; Width:10%">
									  <a href="javaScript:jsConsultarRpt(${row.idBitacoraConf})" >Editar</a>
							    </display:column>
							    
			</display:table>
 
            </td>
            </tr>
								<tr>
								   <td class="LabelRed">
										<bean:write name="frmRptAdminConfid" property="mensajeReporte"/>
								   </td>  
								</tr>
			</table>
								</td>
								</tr>
								
								
							</table>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	
	<nested:hidden name="frmRptAdminConfid"  property="op" styleId="op" />
</html:form>
</div>
</body>
</html:html>