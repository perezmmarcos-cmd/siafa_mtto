<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Carga contable</title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
</head>
<body>
	<table width="50%" align="center" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td class="datosConFondo">Cuenta</td>
			<td class="datosConFondo">Archivo</td>
			<td class="datosConFondo">Saldo</td>
		</tr>
		<logic:iterate id="idCarga" name="frmAsientosContablesCierre" property="listCarga" type="finanmadrid.persistencia.pojo.SqlCargaContable">
		<tr>
			<td align="center"><bean:write name="idCarga" property="id.cuenta.idCuenta"/></td>
			<td><bean:write name="idCarga" property="id.archivo"/></td>
			<td align="right"><bean:write name="idCarga" property="id.saldo"/></td>
		</tr>
		</logic:iterate>
	</table>
</body>
</html>