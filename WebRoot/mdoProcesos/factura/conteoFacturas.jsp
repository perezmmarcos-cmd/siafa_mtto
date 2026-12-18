<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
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
  <meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
  <script type="text/javascript">

//Conteo Facturas
function jsSubmit(){
	//alert("Si entre con idPeriodo: "+id);
	document.getElementById("op").value = "generarReporte";
	document.forms[0].submit();
}


</script>

<body>
	<html:form method="POST" action="/ConteoFacturas">
    	<table width="100%" height="50% "border="0" align="center" cellpadding="0" cellspacing="0">
      		<tr class="pestana" align="center">
      			<td width="100%">
        			<table width="100%">
          				<tr>
            				<td colspan="4" align="center" class="TitPrinc">Facturación FINANMADRID<br></td>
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
      		  				<td width="80%" class="SubTit">Conteo Facturas</td>
      		  				
    					</tr>
    					<tr>
    						<td align="center" width="10%">
    							<table width="25%">
    								<tr>
    									<td align="center">
											<a href="#" type="button" class="boton" id="btnReporteConteo" onclick="jsSubmit()" >Generar_Reporte</a>
    									</td>
    								</tr>
    								<tr>
    									<td>
			              					<display:table name="frmConteoFactura.propietarios" id="row" class="EstiloFM" style="Width:100px; text-align: center;" requestURI="ConteoFactura.do" >
				          						<display:column title="Propietario" style="Width:100px; text-align: center;"  >
				          							${row.descripcion}
			             						</display:column>
	             							</display:table>
	             						</td>
    									<td>
			              					<display:table name="frmConteoFactura.facturasTotal" id="row" class="EstiloFM" style="Width:100px; text-align: center;" requestURI="ConteoFactura.do" >
				          						<display:column title="Total Facturas" style="Width:100px; text-align: center;"  >
				          							${row.facturas}
			             						</display:column>
	             							</display:table>
	             						</td>
    									<td>
			              					<display:table name="frmConteoFactura.facturasEmitidas" id="row" class="EstiloFM" style="Width:100px; text-align: center;" requestURI="ConteoFactura.do" >
				          						<display:column title="Emitidas" style="Width:100px; text-align: center;"  >
				          							${row.facturas}
			             						</display:column>
	             							</display:table>
	             						</td>
    									<td>
			              					<display:table name="frmConteoFactura.facturasNoEmitidas" id="row" class="EstiloFM" style="Width:100px; text-align: center;" requestURI="ConteoFactura.do" >
				          						<display:column title="No Emitidas" style="Width:100px; text-align: center;"  >
				          							${row.facturas}
			             						</display:column>
	             							</display:table>
	             						</td>
             						</tr>
								</table>
             				</td>
             			</tr>
    				</table>
    			</td>
			</tr>    			
    		
		</table>
		<nested:hidden name="frmConteoFactura" property="op" styleId="op" />
		<nested:hidden name="frmConteoFactura" property="subOp" styleId="op" />
		<nested:hidden name="frmConteoFactura" property="periodo" styleId="op" />
	</html:form>
</body>
</html:html>