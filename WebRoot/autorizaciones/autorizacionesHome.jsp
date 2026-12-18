<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>

<%
response.setHeader("Cache-Control","no-cache");
response.setHeader("Cache-Control","no-store");
response.setHeader("Pragma","no-cache"); 
response.setDateHeader ("Expires", 0);
%>

<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<title>:: FINANMADRID :: Autorizaciones</title>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>Sistema de Cobranza . FINANMADRID . M&Eacute;XICO</title>
		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
		<link href="<%=request.getContextPath()%>/media/css/EstiloAutorizaciones.css" rel="stylesheet" type="text/css">
		
		<link rel="SHORTCUT ICON" href="<%=request.getContextPath()%>/media/images/logo.ico"/>
		<script type="text/javascript">
		
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
		function jsCarga(){
			if(<bean:write name="autorizacionesHomeForm" property="facultadHabilitada"/> == true){
				//Agregar codigo aqui para inicializar objetos o metodos al cargar la pagina.
				if(<bean:write name="autorizacionesHomeForm" property="diasVigenciaPwdBuro"/> >= 30){
					alert('El password de consulta a buró ha expirado, favor de actualizarlo.')
				}else if(<bean:write name="autorizacionesHomeForm" property="diasVigenciaPwdBuro"/> == 28){
					alert('El password de consulta a buró expira en dos días, favor de actualizarlo.')
				}else if(<bean:write name="autorizacionesHomeForm" property="diasVigenciaPwdBuro"/> == 29){
					alert('El password de consulta a buró expira en un día, favor de actualizarlo.')
				}
			}
		}
</script>
	</head>

	<body  onload="jsCarga();" class="Home" onKeyDown="javascript:jsVerificarF5()">
		<div id="bgTopDiv">
			<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0">
			  <tr>
			    <td align="center" valign="top" >
			    	<table width="98%" border="0" cellpadding="0" cellspacing="0">
			    		<tr>
							<td width="100%" valign="top">
								<tiles:insert attribute="tituloAutorizaciones">
									<tiles:put name="ingresadasReconsiderar" value="Solicitudes: INGRESADAS(${autorizacionesHomeForm.solicitudesIngresadas}), RECONSIDERAR(${autorizacionesHomeForm.solicitudesConsiderar})"/>
								</tiles:insert>
							</td>
						</tr>
						<tr>
							<td width="100%">
								<tiles:insert attribute="menuAutorizaciones" />
							</td>
						</tr>
			    	</table>
			    </td>
			  </tr>
			</table>
		</div>
	</body>
</html>
