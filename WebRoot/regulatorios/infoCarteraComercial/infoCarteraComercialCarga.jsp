<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<script type="text/javascript">
	
	function jsCancelar(){
		window.parent.jsCloseNuevo(); 			
	}
	
	function jsGuardar(idEmpresa) {
		if (jsValidarRequeridos("archivoCalificacion",siafaForm)) {
			siafaForm.op.value = 'cargarArchivo';
			siafaForm.archivo.value = document.getElementById('archivo').value;
			siafaForm.periodo.value = document.getElementById('periodo').value;
			siafaForm.submit();
		} 	
	}
	
	function jsCarga(){
		if (siafaForm.guardarExito.value == 'true'){
			alert('Los datos se han guardado de forma correcta');
			window.parent.jsAccionBoton('cosultarCalificacion');
		}
	}
	function jsMuestraError(idCargaArchivo, nombreArchivo){
		var url = "<%=request.getContextPath()%>/consultaErroresCargaArchivos.do?";
			url += "op=Listar";
	        url += "&idCargaArchivo=" + idCargaArchivo;
	        url +="&nombreArchivoEntrada=" + nombreArchivo;
	  	window.open(url,"", "menubar=NO,resizable=NO,toolbar=NO,location=NO,width=600,height=550");
		
	}
</script>

<html:form method="POST" action="/infoCarteraComercialCarga" enctype="multipart/form-data">
	<br/>
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
			
				<table border="0" cellspacing="10" align="center">
					<tr height="30px">
						<td class="datosEtiqueta" width="50px">
							Periodo:
						</td>
						<td align="left">
							<bean:write name="siafaForm" property="periodo"/>
						</td>
						<td class=datosEtiqueta width="75px">
							Cartera:
						</td>
						<td align="left">
							COMERCIAL
						</td>
						<td class=datosEtiqueta width="75px">
							Archivo:
						</td>
						<td align="left">
							<bean:write name="siafaForm" property="archivo"/>
						</td>
					</tr>
				</table>			
			
				<table width="650px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="datos" align="left" width="150px">
							Archivo:
						</td>
						<td align="left" width="500px" colspan="3">
							<html:file property="archivoCarteraComercial" styleId="archivoCarteraComercial" size="83" styleClass="datosTxtEntrada" /> 
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				<br/>
			</td>
		</tr>
		<tr>
			<td height="50" align="right" colspan="5"> 
				<table align="right" width="180px">
					<tr>
						<td>
						<html:link href="javaScript:jsGuardar()" styleClass="boton"
							styleId="GuardarBtn">
							<bean:message key="boton.guardar" />
						</html:link>
						</td>
						<td>
						<html:link href="javaScript:jsCancelar()" styleClass="boton"
							styleId="CancelarBtn">
							<bean:message key="boton.cancelar" />
						</html:link>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td>
				<display:table
				    name="siafaForm.cargaArchivosList"
				    pagesize="7" 
				    id="identificador"
				    class="EstiloFM"
				    style="Width: 100%;"
				    requestURI="/infoCarteraComercialCarga.do">
				    <display:column title="Nombre Archivo" headerClass="hd11" style="text-align: center; Width:20%">
				   		<nested:write name="identificador" property="nombreArchivo" />
				    </display:column>
					<display:column title="Fecha Carga" headerClass="hd11" style="text-align: center; Width:10%">
				    	<nested:write name="identificador" property="fechaCreacion" />
				    </display:column>
					<display:column title="Registros Correctos" headerClass="hd11" style="text-align: center; Width:10%">
				    	<nested:write name="identificador" property="registrosCorrectos" />
				    </display:column>
				    <display:column title="Registros Incorrectos" headerClass="hd11" style="text-align: center; Width:10%">
				    	<nested:write name="identificador" property="registrosIncorrectos" />
				    </display:column>
				    
				    <display:column title="Detalle" headerClass="hd11" style="text-align: center; Width:5%">
					    <html:link
							href="javaScript:jsMuestraError('${identificador.idCargaArchivo}','${identificador.nombreArchivo}')">
							<img src="./images/verde.gif" alt="Detalle"
								width="12px" height="12px" border="0" hspace="0"
								vspace="0" />
						</html:link>
					</display:column>
				</display:table>
			</td>
		</tr>
	</table>
	<nested:hidden name="siafaForm" property="op" />		
	<nested:hidden name="siafaForm" property="guardarExito" styleId="guardarExito"/>
	<nested:hidden name="siafaForm" property="archivo" styleId="archivo"/>
	<nested:hidden name="siafaForm" property="periodo" styleId="periodo"/>
</html:form>
