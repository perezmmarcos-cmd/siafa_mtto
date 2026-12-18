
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

function jsConsultarBuro(){
	if(!confirm("¿Desea consultar buro para formalizar?")){
		return;
	}
	siafaForm.op.value = 'consultarBuroFormalizador';
	mostrarMascara();
	siafaForm.submit();
}
		
</script>
</head>
<body onload="javascript:iniciaMascara();">
<botonTag:maskDiv/>
<div id="divCarga">

<html:form method="POST" action="/BuroFormalizadorAction">
  <table >
  	<tr>
  	  <td>
  	    <table>
          <tr>
            <td class="TitPrinc" >Buro de Formalizacion..........................................................................................................................................................................................................................................................................</td>
          </tr>
        </table>
  	  </td>
  	</tr>
  	
  	<tr>
  	  <td>
  	    <table>
          <tr>
 			<td class="datos">
			<a href="#" type="button" class="boton" onclick="jsConsultarBuro()">consultarBuro</a>
			</td>
          </tr>
        </table>
  	  </td>
  	</tr>
  	
	<tr>
	<td>
	
	  	 <table>
          <tr>
            <td>
                 <display:table name="siafaForm.listaBurosAutenticadosForma" pagesize="10" id="row" class="EstiloFM" requestURI="BuroFormalizadorAction.do" >
						    <display:column title="Forma Autenticacion" headerClass="hd11" style="text-align: center; Width:10%">
								   	<nested:write name="row" property="catFormaAutenticacion.descripcion" />
						    </display:column>
						    <display:column title="Estatus Autenticacion" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="catEstatusAutenticacion.descripcion" />
						    </display:column>
						     <display:column title="Fecha Autenticacion" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="fechaAutenticacion" />
						    </display:column>

						    <display:column title="Usuario" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="usuario"/>
						    </display:column>
						    
						    <display:column title="Num control" headerClass="hd11" style="text-align: center; Width:10%">
									<nested:write name="row" property="numControlBc"/>
						    </display:column>
						    
						    <display:column title="id Autenticacion" headerClass="hd11" style="text-align: center; Width:10%">
								   	<nested:write name="row" property="idAutentFormaliza" />
						    </display:column>
			</display:table>
            
            </td>
          </tr>
        </table>
	<br/>
	<br/>
	<br/>
	</td>
    </tr>
    
     <tr>
  	  <td>
  	    <table>
          <tr>
 			<td class="datos">
			<nested:write name="siafaForm" property="mensajeExito"  />
			</td>
          </tr>
        </table>
  	  </td>
  	</tr>
  	
 </table>
<br/>
<br/>
<br/>

  
  <html:hidden name="siafaForm" property="op" styleId="op"/>   
  <html:hidden name="siafaForm" property="idProsOper" styleId="idProsOper"/> 
  <html:hidden name="siafaForm" property="mensajeExito" styleId="mensajeExito"/> 
  
</html:form>
</div>
</body>
</html>