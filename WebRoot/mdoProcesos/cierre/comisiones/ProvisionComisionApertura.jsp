<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
	<title>:: FINANMADRID :: </title>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
	<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
	<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
	<script type="text/javascript" src="scripts/tools.js"></script>
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
	<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />
	<script src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'></script>
	<script type="text/javascript">
	
	function jsExportaXLS() {
		if(frmProvisionComisionApertura.periodoSelected.value==''){
			alert('Seleccionar periodo contable.')
		}else{
			frmProvisionComisionApertura.op.value = 'getReporte';
			mostrarMascara();
			frmProvisionComisionApertura.submit();
		}		
	}
	</script>
</head>
<body onLoad="iniciaMascara();">
	<botonTag:maskDiv/>
	<html:form method="POST" action="/procesos/comisiones/apertura/ComisionApertura">
		<table align="center" width="100%">
			<tr class="pestana" align="center">
				<td>
					<table width="100%">
						<tr>
							<td align="center" class="TitPrinc">
								Reporte Provision de Comisión de Apertura
							</td>
						</tr>
						<tr>
							<td height="8px"></td>
						</tr>
						<tr>
							<td height="8px"></td>
						</tr>
						<tr>
							<td align="left">
								<table width="100%">
									<tr>
										<td width="5%"></td>
										<td class="datos" align="center" width="100%" >
											Periodo (YYYYMM): &nbsp;
												<nested:select	property="periodoSelected" styleId="estatusSelect">
													<nested:optionsCollection label="periodo"
													value="idPeriodo" property="periodosContables" />
												</nested:select>
												<html:link href="javaScript:jsExportaXLS();" styleClass="boton"	styleId="lnkBtnReporte">Generar reporte excel</html:link>
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>   
		</table>
		<html:hidden property="op" styleId="op" />
	</html:form>
</body>
</html:html>