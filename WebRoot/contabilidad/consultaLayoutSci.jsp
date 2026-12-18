<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html:html>
<head>
	<title><bean:message key="general.titulo" />
	</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

	
<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
		
	function jsExportarMapeadas(){
	    document.getElementById("op").value = "exportarMapa";
        document.frmConsultaLayoutSci.submit();
	}
	
	function jsActivaEstatus(idBitacotaSci){
		
		if(!confirm("¿Desea cambiar el estatus?")){
			return;
 		}
		document.getElementById("idBitacoraSciParametro").value = idBitacotaSci;
	    document.getElementById("op").value = "guardar";
        document.frmConsultaLayoutSci.submit();
	}
	
	function jsExportarCuentasFinan(){
	    document.getElementById("op").value = "exportarCuentasFinan";
        document.frmConsultaLayoutSci.submit();
	}

	function jsExportarTransacciones(){
	    document.getElementById("op").value = "exportarTransacciones";
        document.frmConsultaLayoutSci.submit();
	}
	
	function jsExportarGuia(){
	    document.getElementById("op").value = "exportarGuia";
        document.frmConsultaLayoutSci.submit();
	}
</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form action="/ConsultaLayoutSci" method="post" >
		
	<tr>
	<td>
		<table>
			<tr>
				<td class="TitPrinc">
					Consulta Layout Sci....................................................................................................................................................................................................................................................................................................</td>
			</tr>
		</table>
	
	</td>
	</tr>
	
	
	<tr>
	<td>
		<table>
			<tr>
				<td class="LabelRed">
				<nested:write name="frmConsultaLayoutSci"  property="mensajeExito"  />
				</td>
			</tr>
		</table>
	
	</td>
	</tr>
	
	
		
			<tr>
		<td>
						<display:table
							    id="identificador"
								pagesize="13" 
						        name="frmConsultaLayoutSci.lstBitacoraSci" 
								class="EstiloFM"  
								style="Width: 100%;"
								requestURI="/ConsultaLayoutSci.do?op=init"
								>	
							    <display:column title="No de Archivo" headerClass="hd11" style="text-align: center;">
							   		<nested:write name="identificador" property="idBitacotaSci" />
							    </display:column>
								<display:column title="Id Periodo" headerClass="hd11" style="text-align: center;">
							    	<nested:write name="identificador" property="idPeriodoPoliza" />
							    </display:column>
							    <display:column title="Periodo Contable" headerClass="hd11" style="text-align: center;">
							    	<nested:write name="identificador" property="periodoPoliza" />
							    </display:column>
							    <display:column title="Consecutivo Poliza (reseteo)" headerClass="hd11" style="text-align: center;">
							    	<nested:write name="identificador" property="consecutivoPoliza" />
							    </display:column>
							    <display:column title="Estatus de Generacion" headerClass="hd11" style="text-align: center;">
							    	<nested:write name="identificador" property="estatusGenerar" />
							    </display:column>
							    <display:column title="Proceso" headerClass="hd11" style="text-align: center;">
							    	<nested:write name="identificador" property="catProcesos.descripcion" />
							    </display:column>
					     
							    <display:column title="Activa/Desactiva" headerClass="hd11" style="text-align: center;">
							     <html:link href="javaScript:jsActivaEstatus('${identificador.idBitacotaSci}')" >
										<img src="<%=request.getContextPath()%>/media/images/asignar.png" width="20" height="18">
								 </html:link>		
							    </display:column>		


	

						</display:table>
				</TD>
			</tr>
			
			
	<tr>
	<td>
		<table>
			<tr>
				<td class="TitPrinc">
					Catalogos de cuentas........................................................................................................................................................................................................................................................................................................
				</td>
			</tr>
		</table>
	
	</td>
	</tr>

	<tr> 
		<td>
				<BR/>
				<BR/>
		 </td>	
	</tr>
		
	<tr> 
		<td>
				<html:link href="javaScript:jsExportarMapeadas()" styleClass="boton">Cuentas mapeadas</html:link>
		 </td>	
		<td>
				<html:link href="javaScript:jsExportarCuentasFinan()" styleClass="boton">Cuentas finanmadrid</html:link>
		 </td>	
		<td>
				<html:link href="javaScript:jsExportarTransacciones()" styleClass="boton">Transacciones</html:link>
		</td>	
		<td>
				<html:link href="javaScript:jsExportarGuia()" styleClass="boton">Guia</html:link>
		</td>	

	</tr>
		
	<html:hidden property="op" styleId="op"/>
	<html:hidden property="idBitacoraSciParametro" styleId="idBitacoraSciParametro"/>
</html:form>
</body>
</html:html>