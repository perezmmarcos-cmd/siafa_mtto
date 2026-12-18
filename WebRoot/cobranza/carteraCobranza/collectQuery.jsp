<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ page import="java.util.Locale"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
	int i=1;
%>
<display:table 
 name="requestScope.frmCobranza.lstCobranza" 
 id="row" 
 pagesize="15" 
 class="EstiloFM" 
 style="datosConFondo" 
 requestURI="/Cobranza.do" 
 style="Width:1000px; text-align: center;">
    <display:column 
    	property="id.detalleCartera.id.operaciones.numeroContrato" 
    	titleKey="criterios.contrato"
    	headerClass="hd8" style="Width:100px; text-align: center;" sortable="true" />
	<display:column titleKey="consultaComisiones.nombre" style="Width:250px; text-align: left;" headerClass="hd11" sortable="true" >
		${row.id.vwClientesProspecto.nombre} &nbsp; ${row.id.vwClientesProspecto.paterno} &nbsp; ${row.id.vwClientesProspecto.materno}
	</display:column>
    <display:column 
    	property="recibosImpagados" 
     	titleKey="ConsultaD.numImpagados"
    	headerClass="hd8" style="Width:70px; text-align: right;" sortable="true" />
    <display:column property="id.detalleCartera"
    	titleKey="cobroAmortizacion.adeudo"
    	decorator="finanmadrid.comun.dominio.decora.ColumnAdeudoDeco" 
    	headerClass="hd8" style="Width:80px; text-align: right;" sortable="true"/>
    <display:column property="cobro"  
    	titleKey="amortizacion.cobro"
    	decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator" 
    	headerClass="hd8" style="Width:80px; text-align: right;" sortable="true" /> 
    <display:column property="cobroInteres"
     	titleKey="amortizacion.interes"
     	decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator"   
     	headerClass="hd8" style="Width:80px; text-align: right;" sortable="true" />
    <display:column property="cobroMoratorio"
    	titleKey="amortizacion.moratorio"
    	decorator="finanmadrid.comun.dominio.decora.ImpColumnDecorator"  
    	headerClass="hd8" style="Width:80px; text-align: right;" sortable="true" />
    <display:column 
    	property="ultimoCobro" 
    	titleKey="cobroAmortizacion.fechaCobro"
    	headerClass="hd8" style="Width:120px; text-align: center;" sortable="true" />
</display:table>