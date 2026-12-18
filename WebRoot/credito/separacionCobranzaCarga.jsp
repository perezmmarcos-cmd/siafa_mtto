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
		if (jsValidarRequeridos("theFileErp",siafaForm)) {
			siafaForm.op.value = 'cargarArchivo';
			mostrarMascara();
			siafaForm.submit();
		} 	
	}
	
	function jsMuestraError(idCargaArchivo, nombreArchivo){
		var url = "<%=request.getContextPath()%>/consultaErroresCargaArchivos.do?";
			url += "op=Listar";
	        url += "&idCargaArchivo=" + idCargaArchivo;
	        url +="&nombreArchivoEntrada=" + nombreArchivo;
	  	window.open(url,"", "menubar=NO,resizable=NO,toolbar=NO,location=NO,width=600,height=550");
		
	}
	
	function jsCargaEstimativa() {
		document.getElementById("op").value="cargarArchivo";
		
		var nFile = document.getElementById("theFileErp").value;
		var extension = (/[.]/.exec(nFile)) ? /[^.]+$/.exec(nFile) : undefined;
		
		document.getElementById("ext").value = extension;
		document.forms[0].submit();
	}
</script>

<html:form method="POST" action="/credito/separacionCobranzaCarga" enctype="multipart/form-data">
	<br/>
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="center">
				<table width="650px" border="0" cellspacing="10px" cellpadding="10px">
					<tr>
						<td width="150px" class="datosEtiqueta">
							Propietario:
						</td>
						<td align="left" width="150px">
							<bean:write name="siafaForm" property="propietarioDescripcion"/>
						</td>
						<td width="100px" class="datosEtiqueta">
							Periodo:
						</td>
						<td align="left">
							<bean:write name="siafaForm" property="periodoDescripcion"/>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td height="20px">
			</td>
		</tr>
		<tr>
			<td align="center">
				<table width="650px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="datos" align="left" width="150px">
							Archivo:
						</td>
						<td align="left" width="500px" colspan="3">
							<html:file property="theFileErp" styleId="theFileErp" size="83" styleClass="datosTxtEntrada" /> 
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td height="20px">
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
				    requestURI="/regulatorios/eprcCarga.do">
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
							<img src="../images/verde.gif" alt="Detalle"
								width="12px" height="12px" border="0" hspace="0"
								vspace="0" />
						</html:link>
					</display:column>
				</display:table>
			</td>
		</tr>
	</table>
	<nested:hidden name="siafaForm" property="op" />
	<nested:hidden name="siafaForm" property="idPropietario" />	
	<nested:hidden name="siafaForm" property="periodo" />		
	<nested:hidden name="siafaForm" property="guardarExito" styleId="guardarExito"/>
</html:form>
