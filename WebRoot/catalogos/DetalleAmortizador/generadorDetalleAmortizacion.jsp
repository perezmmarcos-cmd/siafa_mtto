<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>	
<script>
	
	function jsProceso1() {
		var continuar = confirm("¿Está seguro que desea Ejecutar el Proceso?");
		if(continuar){
			document.getElementById('op').value = 'consultar';
			document.getElementById('subOp').value = 'uno';
			document.forms[0].submit();
		}
	}

	function jsProceso2() {
		var continuar = confirm("¿Está seguro que desea Ejecutar el Proceso?");
		if(continuar){
			document.getElementById('op').value = 'consultar';
			document.getElementById('subOp').value = 'dos';
			document.forms[0].submit();
		}
	}
		
	function jsProceso3() {
		var continuar = confirm("¿Está seguro que desea Ejecutar el Proceso?");
		if(continuar){
			document.getElementById('op').value = 'consultar';
			document.getElementById('subOp').value = 'tres';
			document.forms[0].submit();
		}
	}
		
	
	function jsProceso4() {
		var continuar = confirm("¿Está seguro que desea Ejecutar el Proceso?");
		if(continuar){
			document.getElementById('op').value = 'consultar';
			document.getElementById('subOp').value = 'cuatro';
			document.forms[0].submit();
		}
	}
	
</script>
<html:form method="POST" action="/GeneradorDetalleAmortizacion">

	<table>
		<tr>
			<td align="center" class="SubTit" >
				Generador Detalle Amortizacion
			</td>
		</tr>	
	</table>
	<table>
		<tr>
			<td class="datos">
				detalle historico: 
			</td>
			<td align="left" width="10%">
				<html:button property="consultar" value="Procesar 1" styleClass="boton"  onclick="jsProceso1();"/>
			</td>
			<td class="datos">
				Detalle Historico Liquidados: 
			</td>
			<td align="left" width="10%">
				<html:button property="consultar" value="Procesar 2" styleClass="boton"  onclick="jsProceso2();"/>
			</td>
			<td class="datos">
				Detalle Historico Por Lote: 
			</td>
			<td align="left" width="10%">
				<html:button property="consultar" value="Procesar 3" styleClass="boton"  onclick="jsProceso3();"/>
			</td>
			<td class="datos">
				Detalle Historico Liquidados: 
			</td>
			<td align="left" width="10%">
				<html:button property="consultar" value="Procesar 4" styleClass="boton"  onclick="jsProceso4();"/>
			</td>
		</tr>
		<tr>
		<td class="LabelRed">
				<nested:write name="siafaForm" property="mensajeExitoProceso"  />
		</td>
		</tr>
	</table>
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
	
</html:form>
