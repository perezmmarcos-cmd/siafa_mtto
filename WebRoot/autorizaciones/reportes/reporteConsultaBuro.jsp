<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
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
<title>:: FINANMADRID :: Pago Comisión</title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>




<html:form method="POST" action="/reporteConsultaBuro">
	<script type="text/javascript">
	
	function jsConsultar() {
		if(autorizacionesHomeForm.fechaInicial.value=='' || autorizacionesHomeForm.fechaFinal.value==''){
			alert('Indicar rango de fechas.')
		}else{
			autorizacionesHomeForm.op.value = 'Consultar';
			mostrarMascara();
			autorizacionesHomeForm.submit();
		}		
	}

	function jsCarga(){
		// Metodo que se ejecuta al inicializar la carga de la pagina
	}
	
	function jsDetalleSolicitud(idProsOper){
		document.getElementById('idProsOper').value = idProsOper;
		autorizacionesHomeForm.op.value = "Editar";
		mostrarMascara();
		autorizacionesHomeForm.submit();
	}
	
	function jsExportaXLS(){
		autorizacionesHomeForm.op.value = "Exportarexcel";
		autorizacionesHomeForm.submit();
	}
	
</script>

	<table align="center" width="100%">
		<tr class="pestana" align="center">
			<td>
				<table width="100%" border="0">
					<tr>
						<td align="center" class="TitPrinc">
							Consultas Realizadas a Buró de Crédito
						</td>
					</tr>
					<tr>
						<td height="16px"></td>
					</tr>
					<tr>
						<td align="center">
							<table width="600px" align="center" border="0">
								<tr>
									
									<td width="90px" class="datos">Fecha Inicio:</td>
					  				<td align="left">
										<html:text name="autorizacionesHomeForm" property="fechaInicial" styleId="fechaInicial" readonly="true" styleClass="datosTxtEntrada" size="15"/>
										<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario0" border="0"/>             
										<script type="text/javascript">
										  Calendar.setup({
										  inputField     :    "fechaInicial",
										  ifFormat       :    "%d/%m/%Y",
										  button         :    "imgCalendario0"});
										</script>
									</td>
									&nbsp;&nbsp;&nbsp;
									<td width="90px" class="datos">Fecha Final:</td>
					            	<td align="left">
										<html:text name="autorizacionesHomeForm" property="fechaFinal" styleId="fechaFinal" readonly="true" styleClass="datosTxtEntrada" size="15"/>
									<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
										<script type="text/javascript">
										  Calendar.setup({
										  inputField     :    "fechaFinal",
										  ifFormat       :    "%d/%m/%Y",
										  button         :    "imgCalendario1"});
										</script>
									</td>
										
								</tr>
							</table>
						</td>
					</tr>
					<tr>
						<td height="25px"></td>
					</tr>
					<tr>
						<td align="center">
							<table>
								<tr>
									<td align="left" >
										<html:link href="javaScript:jsConsultar();" styleClass="boton"
											styleId="Consultar">Consultar</html:link>
									</td>
									<td align="left" >
										<html:link action="/reporteConsultaBuro"
											styleClass="boton">Limpiar</html:link>
									</td>
									<td >
										<logic:notEmpty name="autorizacionesHomeForm" property="vwBuroCliente" scope="request">
											<html:link href="javaScript:jsExportaXLS();" styleClass="boton"
												styleId="lnkBtnReporte">Exportar a Excel</html:link>
										</logic:notEmpty>
									</td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
			</td>
		</tr>  
		<tr>
						<td height="35px"></td>
					</tr> 
		<tr>  
			<td align="center">
				<div id="tabla" style="display: block">
					<display:table uid="consultaBuro" id="consultaBuro" partialList="false"
						name="autorizacionesHomeForm.vwBuroCliente"
						size="${autorizacionesHomeForm.maxRows}"
						pagesize="15"
						class="EstiloFM"  style="Width: 100%;"
						requestURI="/reporteConsultaBuro.do"
						>
						<display:column title="Fecha (DD/MM/yyyy)" headerClass="hd11"
							style="Width:9%; text-align:center;" >
							<nested:write name="consultaBuro"
								property="fecha"
								format="dd/MM/yyyy" />
						</display:column>
						<display:column title="Usuario" headerClass="hd11"
							style="Width:8%; text-align:center;">
							<nested:write name="consultaBuro"
								property="usuario" />
						</display:column>
						<display:column title="Cliente" headerClass="hd11"
							style="Width:400px; text-align:left;">
							<nested:write name="consultaBuro" property="cliente" />
						</display:column>
						<display:column title="Tipo Prospecto" headerClass="hd11"
							style="Width:10%; text-align:center;">
							<nested:write name="consultaBuro" property="tipoProspecto" />
						</display:column>
						<display:column title="Forma Autenticacion" headerClass="hd11"
							style="Width:200px; text-align:center;">
							<logic:present name="consultaBuro" property="formaAutenticacion">
								<nested:write name="consultaBuro" property="formaAutenticacion" />
							</logic:present>
						</display:column>
						<display:column title="BC" headerClass="hd11"
							style="Width:120px; text-align:center;">
							<logic:notEmpty name="consultaBuro" property="numControl">
								<nested:write name="consultaBuro" property="numControl" />
							</logic:notEmpty>
						</display:column>
						<display:column title="Solicitud" headerClass="hd11"
							style="Width:120px; text-align:center;">
							<nested:write name="consultaBuro"
								property="idProsOper" />
						</display:column>
						<display:column title="Oficina" headerClass="hd11"
							style="Width:10%; text-align:center;">
							<nested:write name="consultaBuro"
								property="oficina" />
						</display:column>
						<display:column title="Asesor" headerClass="hd11"
							style="Width:400px; text-align:left;">
							<nested:write name="consultaBuro"
								property="asesor" />
						</display:column>
						
						<display:column title="Estatus Operacion" headerClass="hd11"
							style="Width:100px; text-align:left;">
							<nested:write name="consultaBuro"
								property="estatusOper" />
						</display:column>
						
					</display:table>
				</div>
			</td>
		</tr>
	</table>
	<html:hidden property="op" styleId="op" />
	<html:hidden property="solicitudBean.idProsOper" styleId="idProsOper" />
</html:form>

