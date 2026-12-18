<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>


<%@page import="java.util.Locale"%>
<%@ taglib uri="/WEB-INF/Parser.tld" prefix="parserTag"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
	int i=1;
%>
<script type="text/javascript">
	function jsFindNameCbo(name, pattern)
	{
		var path = pattern.split(".");
		var tname = path[0] + "." + name;
		var inx = path[0].substring(path[0].indexOf('[')+1, path[0].indexOf(']')) * 1;//row patter
		var toperas = document.getElementById("toperas");
		for(ic=0;ic<toperas.rows[inx].cells.length;ic++)//itera cells
		{
			for(io=0;io<toperas.rows[inx].cells[ic].childNodes.length;io++)//itera objects
			{
				if(toperas.rows[inx].cells[ic].childNodes[io].name == tname )
				{
					return toperas.rows[inx].cells[ic].childNodes[io];
				}
			}
		}
		
	}
	
	function jsFndRstCbo(ncboTarget, ncboSource) //find reset cbo
	{
		var cboTarget = jsFindNameCbo(ncboTarget, ncboSource);
		if(cboTarget  == undefined)
			return;
		dwr.util.removeAllOptions(cboTarget);
		return cboTarget;
	}
	
	function jsCartera(cboCartera)
	{
		if(cboCartera == undefined)
			return;
		var cboCobra= jsFndRstCbo("cobrador",cboCartera.name);
		if(cboCobra  == undefined)
			return;
		var cboEmpre = jsFndRstCbo("empresa",cboCartera.name);
		if(cboEmpre== undefined)
			return;
		cobranza.getEmpsCarte(cboCartera.value,function(data){
			jsFitCombo(cboEmpre,data);
		});
	}
	function jsCobrasEmp(cboEmpresa)
	{
		if(cboEmpresa == undefined)
			return;
		var cboCobra= jsFndRstCbo("cobrador",cboEmpresa.name);
		if(cboCobra  == undefined)
			return;
		cobranza.getCobraEmp(cboEmpresa.value,function(data)
		{
			jsFitCombo(cboCobra,data);
		});
	}
	
	
	
</script>
<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
  	<tr>
  		<td>
  			<table width="1200px" border="0">
  			<thead>
  				<tr>
  					<td width="79px" class="datos"><bean:message key="criterios.contrato" /><html:checkbox name="frmCobranza" property="checkboxTipoOrder" value="S" /></td>
  					<td width="148px" class="datos"><bean:message key="consultaComisiones.nombre" /></td>
  					<td width="49px" class="datos"><bean:message key="cobranza.impagados" /></td>
  					<td width="60px" class="datos"><bean:message key="cobroAmortizacion.adeudo" /></td>
  					<td width="56px" class="datos"><bean:message key="amortizacion.cobro" /></td>
  					<td width="54px" class="datos"><bean:message key="cobroAmortizacion.fechaCobro" /></td>
  					<td width="67px" class="datos">Cobrador Asignado</td>
  				 	<td width="150px" class="datos"><bean:message key="cobranza.cartera" /></td>
  					<td width="150px" class="datos"><bean:message key="cobranza.empresa" /></td>
  					<td width="150px" class="datos"><bean:message key="cobranza.cobrador" /></td>
  				</tr>
  			</thead>
  			</table>
  			<div style="width:1200px; height:236px; overflow: auto;">
  			<table width="1200px" id="toperas" border="0">
  			<tbody >
  				<logic:iterate id="cobra" name="frmCobranza" property="lstCobranza" type="finanmadrid.persistencia.pojo.VwConsultaCobranza" indexId="inx">
  				 <tr class="<%if((i++)%2==0  ) {%>datos1<%}else{%>datos2<%}%>">
  				 	<td width="83px">
  				 		<bean:write name="cobra" property="id.detalleCartera.id.operaciones.numeroContrato" />
  				 		<html:hidden name="cobra" property="id.detalleCartera.id.operaciones.idOper" indexed="true"/>
  				 	</td>
  				 	<td width="150px">
  				 		<bean:write name="cobra" property="id.vwClientesProspecto.nombre" />&nbsp;
  				 		<bean:write name="cobra" property="id.vwClientesProspecto.paterno" />&nbsp;
  				 		<bean:write name="cobra" property="id.vwClientesProspecto.materno" />
  				 	</td>
  				 	<td width="63px" align="center"><bean:write name="cobra" property="recibosImpagados" /></td>
  				 	<td width="65px" align="right"><parserTag:tagCurrency>${cobra.id.detalleCartera.monto}</parserTag:tagCurrency></td>
  				 	<td width="60px" align="right"><parserTag:tagCurrency>${cobra.cobro}</parserTag:tagCurrency></td>
  				 	<td width="60px" align="right"><bean:write name="cobra" property="ultimoCobro" format="dd/MM/yyyy"/></td>
  				 	<td width="<%if(i <= 7) {%>72<% }else{%>8<%}%>px" align="center">${cobra.cobradores.catUsuarios.usuario}</td>
  					<td width="100px">
  						<html:select name="cobra" property="cartera" onchange="jsCartera(this)" style="Width:150px;" indexed="true">
  							<html:optionsCollection property="lstCartes" label="nombre" value="valor"/>
  						</html:select>
  					</td>
  					<td width="150px"><html:select name="cobra" property="empresa" onchange="jsCobrasEmp(this)" style="Width:150px;" indexed="true"/></td>
  					<td width="150px"><html:select name="cobra" property="cobrador" style="Width:150px;" indexed="true"/></td>
  				 </tr>  				 
  				</logic:iterate>
  			</tbody>	
  			</table>
  			</div>
  		</td>
  	</tr>
  	<tr>
  		<td>
			<botonTag:boton 
				action="Asignar Lote"
				id="idAsgLote" 
				call="JavaScript:jsSubmit('reaLote');" 
				page="pgCarteraCobranza" />
  		</td>
  	</tr>
</table>
