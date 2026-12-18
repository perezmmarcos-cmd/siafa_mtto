<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<display:table 
 name="requestScope.frmCobranzaJoin.lstOperasClient" 
 id="row" 
 pagesize="15" 
 class="EstiloFM" 
 style="datosConFondo" 
 requestURI="/CobranzaJoin.do" 
 style="Width:970px; text-align: center;">
	<display:column title="Contrato" style="Width:80px;" headerClass="hd11" sortable="true" >
		<a href="#" onclick="javascript:jsAsignaRfc('${row.operaciones.prospectoOperaciones.rfc}'); return false;">${row.operaciones.numeroContrato}</a>
	</display:column> 
	<display:column title="Cliente" style="Width:350px;" headerClass="hd11" sortable="true" >
		<a href="#" onclick="javascript:jsAsignaRfc('${row.operaciones.prospectoOperaciones.rfc}'); return false;">${row.cliente}</a>
	</display:column> 
	<display:column title="Empresa Cobranza" style="Width:150px;" headerClass="hd11" sortable="true" >
		<a href="#" onclick="javascript:jsAsignaRfc('${row.operaciones.prospectoOperaciones.rfc}'); return false;">${row.empresasCartera.nombre}</a>
	</display:column>
	<display:column title="Cobrador" style="Width:250px;" headerClass="hd11" sortable="true" >
		<a href="#" onclick="javascript:jsAsignaRfc('${row.operaciones.prospectoOperaciones.rfc}'); return false;">${row.cobrador}</a>
	</display:column> 
</display:table>
<botonTag:boton 
					action="Regresar"
					id="idRegresar"
					call="JavaScript:jsSubmit('getback');" />
