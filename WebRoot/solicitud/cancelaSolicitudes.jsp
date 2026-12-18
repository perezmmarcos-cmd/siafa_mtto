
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


<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html>
<head>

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

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/scoring.js'></script>


<script type="text/javascript">

function jsSubmit() {
	
	if(!confirm("¿Desea cancelar las solicitudes?")){
		return;
	}
	
	document.getElementById('op').value = 'cancelar';
	mostrarMascara();
	document.forms[0].submit();
}
	
</script>
</head>
<body onload="javascript:iniciaMascara();">
<botonTag:maskDiv/>
<div id="divCarga">

<html:form method="POST" action="/solicitud/cancelacionSolicitudes">
  <table>
  	<tr>
  	  <td>
  	    <table>
          <tr>
            <td class="TitPrinc" >Cancelaciones Masivas..........................................................................................................................................................................................................</td>
          </tr>
        </table>
  	  </td>
  	</tr>
	<logic:equal name="siafaForm" property="visible" value="ACTIVO">	
  	<tr>
  	  <td>
  	    <table>
  	    
  	        <tr>
				<td>
				<logic:notEmpty name="siafaForm" property="messageGral">
				<tr>
					<td class="Estilo3">
							<bean:write name="siafaForm" property="messageGral"/>
					</td>
				</tr>					
				</logic:notEmpty>
	  	       </td>
           </tr>
           
           <tr>
				<td class="LabelAzul">
						<bean:write name="siafaForm" property="diasImpreso"/>
				</td>
           </tr>
           <tr>
				<td class="LabelAzul">
						<bean:write name="siafaForm" property="mesesAprobado"/>
				</td>
           </tr>
           <tr>
				<td class="LabelAzul">
						<bean:write name="siafaForm" property="mesesParcial"/>
				</td>
           </tr>
           
           <tr>
			<td>
			   <display:table name="listaSolicitudes" pagesize="10" id="row" class="EstiloFM" requestURI="/solicitud/cancelacionSolicitudes.do">
		
			    <display:column title="Entrada/Firma" headerClass="hd11" style="text-align: center; Width:10%">
						<nested:write name="row" property="fechaEntrada" />
			    </display:column>
		
			    <display:column title="Cliente" headerClass="hd11" style="text-align: center; Width:70%">
						<nested:write name="row" property="nombreCliente" />
			    </display:column>
			    <display:column title="Oficina" headerClass="hd11" style="text-align: center; Width:30%">
						<nested:write name="row" property="nombreOficina" />
			    </display:column>
			    <display:column title="Estatus" headerClass="hd11" style="text-align: center; Width:5%">
						<nested:write name="row" property="status" />
			    </display:column>
			    <display:column title="Solicitud" headerClass="hd11" style="text-align: center; Width:5%">
						<nested:write name="row" property="idProsOper" />
			    </display:column>
			</display:table>
			</td>
          </tr>
          
          
	     <tr>
	  	  <td>
	  	    <table>
	          <tr>
         		<td>
         		   <a href="#" type="button" class="boton" onclick="jsSubmit()">Cancelar</a>
				</td>
	          </tr>
	        </table>
	  	  </td>
	  	</tr>
          
          
        </table>
  	  </td>
  	</tr>
  	</logic:equal>
  	<logic:equal name="siafaForm" property="visible" value="INACTIVO">
  	<tr>
 		<td>
  	    <table>
          <tr>
        	 <td class ="LabelRedGrande">
        		   <nested:write name="siafaForm" property="messageGral"  />
			</td>
          </tr>
        </table>
  	  </td>
  	</tr>
  	</logic:equal>
</table>


<html:hidden property="op" />
<html:hidden property="numReg" />
  
</html:form>
</div>
</body>
</html>