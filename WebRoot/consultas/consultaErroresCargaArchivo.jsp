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


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 

<script type='text/javascript' src='<%=request.getContextPath()%>/scripts/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'></script>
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
	
	function jsConsultar(){
			document.getElementById("op").value="consultar";
			document.forms[0].submit();
	}
	
	function jsLimpiar(){
			document.getElementById("nombreArchivo").value= "";
	}
	
	function jsXLS(){
			document.getElementById("op").value="xls";
			document.forms[0].submit();
	}
	function jsCerrar(){
		window.close();
	}

</script>

</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/consultaErroresCargaArchivos">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td>
		    	<table width="100%" height="30" border="0" cellspacing="0" cellpadding="0">
					<logic:messagesPresent>
						<html:messages id="error">
							<tr>
								<td class="Estilo3">
									<bean:write name="error" />
								</td>
							</tr>
						</html:messages>
					</logic:messagesPresent>
					<html:messages id="msg" message="true">
						<tr class="datos">
							<td>
								<bean:write name="msg"/>
							</td>
						</tr>
					</html:messages>
				</table>
			</td>
		</tr>
	</table>
   		
	<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td class="TitPrinc">
				<CENTER> Archivo de detalle de errores: <bean:write name="frmConsultaErroresRenovaSeguros" property="nombreArchivoEntrada"/> </CENTER>
			</td>
		</tr>
	</table>			  

	<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center" >			
		<tr>
			<td colspan="6">
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<tr height="25">
						<td colspan="6">
						</td>
					</tr>            
					<tr height="25">
						<td colspan="6" align="center">
							<display:table name="frmConsultaErroresRenovaSeguros.sqlResultado"  id="row" pagesize="25" class="Width:10000px; font-size:8px;" style="text-align: center;" requestURI="consultaErroresCargaArchivos.do">
	       		
							    <display:column title="Fila en EXCEL" style=" Width:90px;text-align: center;"  >
									${row.fila}
				    			</display:column>
							    <display:column title="Campo" style=" Width:300px;text-align: center;"  >
									${row.campo}
				    			</display:column>
							    <display:column title="Descripcion" style=" Width:300px;text-align: center;"  >
									${row.descripcion}
				    			</display:column>
		 			    
              				</display:table>
            			</td>
          			</tr>
        		</table>
			</td>
		</tr>
	</table>

	<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center" >
		<tr></tr>
		<tr>
			<td width="10%" class="datos">
          		&nbsp;
			</td>
			<td width="10%" class="datos">
				<html:button property="Cerrar" value="Cerrar" styleClass="boton"  onclick="jsCerrar();"/>
				
			</td>
			<td width="10%" class="datos">
				&nbsp;
			</td>
		</tr>
   </table>
   
   <html:hidden property="op" styleId="op"/>
   <html:hidden property="nombreArchivoEntrada" styleId="nombreArchivoEntrada"/>

</html:form>
</body>
</html>
