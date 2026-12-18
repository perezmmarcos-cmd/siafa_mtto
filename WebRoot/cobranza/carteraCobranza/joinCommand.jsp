<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<script type="text/javascript">
</script>
<table>
	<tr>
		<td>
			<html:button property="btnSearch" styleClass="boton" onclick="jsSubmit('listar')">
				<bean:message key="boton.consultar"/>	
			</html:button>
		</td>
	</tr>
</table>