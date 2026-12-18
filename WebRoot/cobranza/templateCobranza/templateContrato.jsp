<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>


		  <table width="100%" >
		  
		      <tr>
		      <td>
		        <table width="75%">
		          <tr>
		              <td class="datos" width="10%"><bean:message key="ConsultaD.contrato"/></td>
		              <td class="datosDinamicos3" width="10%"><bean:write name="frmVehiculosRetirados" property="txtContrato"/></td>
                      <td class="datos" width="15%"><bean:message key="ConsultaD.nombre"/></td>
 		              <td class="datosDinamicos3" width="15%"><bean:write name="frmVehiculosRetirados" property="txtNombre"/></td>
		              <td class="datos" width="15%"><bean:message key="ConsultaD.pvehiculo"/></td>
		              <td class="datosDinamicos3" width="10%"><bean:write name="frmVehiculosRetirados" property="txtPvehiculo"/></td>
		              
		          </tr>
		        </table>
		      </td>
		    </tr>
        </table>
