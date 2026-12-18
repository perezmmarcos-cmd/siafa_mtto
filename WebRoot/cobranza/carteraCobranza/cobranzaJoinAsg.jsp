<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<%
response.setHeader("Cache-Control","no-cache");
response.setHeader("Cache-Control","no-store");
response.setHeader("Pragma","no-cache"); 
response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
	<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
	<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
	<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
	<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	
	function jsSubmit(op)
	{
	  	frmCobranzaJoin.op.value = op;
	  	frmCobranzaJoin.submit();
	}
	
	function jsFindNameCbo(name, pattern)
	{
		var path = pattern.split(".");
		var tname = path[0] + "." + name;
		var inx = path[0].substring(path[0].indexOf('[')+1, path[0].indexOf(']')) * 1;//row patter
		var toperas = document.getElementById("toperas");
	//alert("path " + path[0] + " tname " + tname + " inx " +inx + "row " + toperas.rows.length + " , "+ toperas.rows[inx].cells.length);
		for(ic=0;ic<toperas.rows[inx].cells.length;ic++)//itera cells
		{
			for(io=0;io<toperas.rows[inx].cells[ic].childNodes.length;io++)//itera objects
			{
	//alert("vo.name " + toperas.rows[inx].cells[ic].childNodes[io].name + " tname " + tname);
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
</head>
<body leftmargin="0" marginwidth="" class="GridItem" onLoad="" onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/CobranzaJoin.do">
  <table align="center" width="95%">
    <tr>
      <td width="100%">
        <table width="95%" border="0" align="center">
  <logic:notEmpty name="frmCobranzaJoin" property="lstOperasClient">
  <tr><td class="TitPrinc" align="center"><bean:write name="frmCobranzaJoin" property="client"/></td></tr>
  <tr><td>  
	<table id="toperas">
  <logic:iterate id="opClient" name="frmCobranzaJoin" property="lstOperasClient" type="finanmadrid.persistencia.pojo.SqlOperacionesCliente" indexId="inx">	
	  <tr>
	    <td>
	      <bean:write name="opClient" property="operaciones.numeroContrato"/>
	      <html:hidden name="opClient" property="idOper" indexed="true"/>
	    </td>
	    <td><bean:write name="opClient" property="cobrador"/></td>
        <td>
          <html:select name="opClient" property="cboCartera" styleId="idCboCartera" onblur="" indexed="true" onchange="jsCartera(this)">
            <html:optionsCollection name="opClient" property="lstCarte" label="nombre" value="valor"/>
          </html:select>
        </td>	    
        <td>
          <html:select name="opClient" property="cboEmpresa" styleId="idCboEmpresa" onblur="" indexed="true" onchange="jsCobrasEmp(this)">
            <html:optionsCollection name="opClient" property="lstEmp" label="nombre" value="valor"/>
          </html:select>
          <br>
        </td>	    
        <td>
          <html:select name="opClient" property="cboCobrador" styleId="idCboCobrador" onblur="" indexed="true">
            <html:optionsCollection name="opClient" property="lstCobra" label="nombre" value="valor"/>
          </html:select>
        </td>	    
	  </tr>
  </logic:iterate>
	</table>
  </td></tr>
  <tr>
	  <td>
	  	<botonTag:boton 
	  		action="Asignar"
	  		id="idasigna"
	  		call="JavaScript:jsSubmit('update');" />
	  </td>
  </tr>
  </logic:notEmpty>
  		</table>
 	  </td>
	</tr>
  </table>
  <html:hidden property="op"/>
</html:form>
</body>
</html:html>
