<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@page import="java.util.Locale"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/Parser.tld" prefix="parser"%>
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
		var inx = path[0].substring(path[0].indexOf('[')+1, path[0].indexOf(']')) * 1;//row patter
		return document.getElementById(name + inx);
	}
	
	function jsFndRstCbo(ncboTarget, ncboSource) //find reset cbo
	{
		var cboTarget = jsFindNameCbo(ncboTarget, ncboSource);
		if(cboTarget == undefined)
			return;
		dwr.util.removeAllOptions(cboTarget);
		return cboTarget;
	}
	
	function jsCartera(cboCartera)
	{
		if(cboCartera == undefined)
			return;
		var cboCobra= jsFndRstCbo("cboCobrador",cboCartera.name);
		if(cboCobra  == undefined)
			return;
		var cboEmpre = jsFndRstCbo("cboEmpresa",cboCartera.name);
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
		var cboCobra= jsFndRstCbo("cboCobrador",cboEmpresa.name);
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
  			<table width="1100px" border="0">
  			<thead>
  				<tr>
  					<td width="74px"   class="datos"><bean:message key="criterios.contrato" /></td>
  					<td width="195px"  class="datos">nombre</td>
  					<td width="60px"   class="datos"><bean:message key="cobranza.impagados" /></td>
  					<td width="56px"   class="datos"><bean:message key="cobroAmortizacion.adeudo" /></td>
  				 	<td width="100px"  class="datos"><bean:message key="cobranza.cartera" /></td>
  					<td width="100px"  class="datos"><bean:message key="cobranza.empresa" /></td>
  					<td width="100px"  class="datos"><bean:message key="cobranza.cobrador" /></td>
  				</tr>
  			</thead>
  			</table>
  			<div style="width:1100px; height:236px; overflow: auto;">
  			<table width="1100px" id="tpends" border="0">
  			<tbody >
  				<logic:iterate id="pend" name="frmCobranza" property="lstPend" type="finanmadrid.beans.cobranza.CarteraBean" indexId="inx">
  				 <tr class="<%if((i++)%2==0){%>datos1<%}else{%>datos2<%}%>">
  				 	<td width="48px" align="center">
  				 		<bean:write name="pend" property="impa.operaciones.numeroContrato" />
  				 		<html:hidden name="pend" property="impa.idOper" indexed="true"/>
  				 	</td>
			 	    <td width="186px" align="center">
  				 		<bean:write name="pend" property="client.nombreCompletoN" />
  				 	</td>
  				 	<td width="63px" align="right"><bean:write name="pend" property="impa.recibosImpagados" /></td>
  				 	<td width="60px" align="right"><parser:tagCurrency><bean:write name="pend" property="monto" /></parser:tagCurrency></td>
  					<td width="100px">
  						<html:select name="pend" property="cartera.idCartera" styleId="cboCartera${inx}" onchange="jsCartera(this)" style="Width:100px;" indexed="true">
  							<html:optionsCollection property="lstCartes" label="nombre" value="valor"/>
  						</html:select>
  					</td>
  					<td width="100px">
  						<html:select name="pend" property="empresa.idEmpresaCartera" styleId="cboEmpresa${inx}" onchange="jsCobrasEmp(this)" style="Width:100px;" indexed="true"/>
  					</td>
  					<td width="100px">
  						<html:select name="pend" property="cobra.idCobrador" styleId="cboCobrador${inx}" style="Width:100px;" indexed="true"/>
  					</td>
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
				call="JavaScript:jsSubmit('reaPend');" 
				page="pgCarteraCobranza" />
  		</td>
  	</tr>
</table>
