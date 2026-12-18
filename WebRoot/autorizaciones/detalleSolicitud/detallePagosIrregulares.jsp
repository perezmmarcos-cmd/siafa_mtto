<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="boton"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">

<html>
	<head>
		<title>Detalle de Pagos Irregulares</title>
		<meta http-equiv="Content-Type"
			content="text/html; charset=iso-8859-1">
		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css"
			rel="stylesheet" type="text/css">
		<link
			href="<%=request.getContextPath()%>/media/css/EstiloAutorizaciones.css"
			rel="stylesheet" type="text/css">
		<!--
	<link rel="stylesheet" type="text/css" href="styles.css">
	-->
	</head>
	<body>
		<table width="100%" border="0" align="center">
			<tr>
				<td width="100%" align="left" class="SubTit" colspan="2">
					Detalle de Pagos Irregulares
				</td>
			</tr>
			<tr>
				<td width="4%"></td>
				<td align="center" width="96%">
					<display:table pagesize="10" class="EstiloFM" style="datosConFondo" style="Width:100%; text-align: center;"
						name="autorizacionesHomeForm.pagosIrregulares" id="irregulares">

						<display:column title="Fecha" headerClass="hd8" style="Width:50%; text-align: center;">
							<nested:write name="irregulares" property="strVence" formatKey="formato.fechas" />
						</display:column>
						
						<display:column title="Monto" headerClass="hd8" style="Width:50%; text-align: center;">
							<nested:write name="irregulares" property="importePago" format="$ #,##0.00" />
						</display:column>
					</display:table>
				</td>
			</tr>
		</table>
	</body>
</html>
