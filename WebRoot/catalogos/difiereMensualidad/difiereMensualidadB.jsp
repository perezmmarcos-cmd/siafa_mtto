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
	
	function jsConsultar() {
		var continuar = confirm("¿Está seguro que desea Ejecutar el Proceso?");
		if(continuar){
			document.getElementById('op').value = 'cargarArchivo';
			document.forms[0].submit();
		}
	}
		
	
	function jsVerificar() {
		document.getElementById('op').value = 'consultar';
		document.forms[0].submit();
	}	
	function jsgenerarToken(subOp) {
		document.getElementById('op').value = 'cancelar';
		document.getElementById('subOp').value =subOp +"" ;
		document.forms[0].submit();
	}	
	
	function jsGenerar() {
		document.getElementById('op').value = 'generarArchivo';
// 		 if(document.getElementById("seguroGratis").checked == true){
			 
// 		 }
		document.forms[0].submit();
	}
	
	function jsAjustarFechas() {
		var continuar = confirm("¿Está seguro que desea modificar los recibos rstantes?");
		if(continuar){
			document.getElementById('op').value = 'guardar';
			document.forms[0].submit();
		}
	}
	
</script>
<html:form method="POST" action="/DifiereMensualidadBatch" enctype="multipart/form-data">

	<table>
		<tr>
			<td align="center" class="SubTit" >
				Difiere mensualidad 
			</td>
		</tr>	
	</table>
	<table border="1">
		<tr>
			<td class="datos" width="15%">
				contratos:
			</td>
			<td align="left" width="70%" colspan="3">
				<html:file property="archivoRechazados" styleId="archivoRechazados" size="83" styleClass="datosTxtEntrada" /> 
			</td>
			<td align="left" width="15%">
				<html:button property="consultar" value="Ejecutar" styleClass="boton"  onclick="jsConsultar();"/>
			</td>
		</tr>
		
		<tr><td align="left" colspan="3">
		<nested:notEmpty name="siafaForm" property="cargaArchivo">
		<table border="1">
			<tr>
			<td align="center" class="datos" >Archivo procesado:</td>
			<td align="center"><bean:write name="siafaForm" property="cargaArchivo.nombreArchivo" /></td>
			<td align="center" class="datos">Correctos:</td>
			<td align="center"><bean:write name="siafaForm" property="cargaArchivo.registrosCorrectos" /></td>
			<td align="center" class="datos">Incorrectos:</td>
			<td align="center"><bean:write name="siafaForm" property="cargaArchivo.registrosIncorrectos" /></td>
			<td align="center" class="datos">Fecha procesamiento:</td>
			<td align="center"><bean:write name="siafaForm" property="cargaArchivo.fechaCreacion" /></td>
			</tr>
		</table>
		</nested:notEmpty>
		</td>
		</tr>
		<tr>
			<td align="left" colspan="3">
				<display:table  id="error" 
					name="siafaForm.detalleErroresList" partialList="false"
					size="siafaForm.attPagErrorescarga.maxRows"
					pagesize="500"
					requestURI="/DifiereMensualidadBatch.do"
					class="EstiloFM"  style="Width: 100%;">
					<display:column title="Id" headerClass="hd11" style="Width:5%;">
						<nested:write name="error" property="idCargaArchivoErrores" />
					</display:column>
					<display:column title="Fila" headerClass="hd11" style="Width:11%;">
						<nested:write name="error" property="fila" />
				    </display:column>
				    <display:column title="Campo" headerClass="hd11" style="Width:11%;">
						<nested:write name="error" property="campo" />
				    </display:column>							    
					<display:column title="Descripcion" headerClass="hd11" style="Width:25%; text-align: left;">
						<nested:write name="error" property="descripcion" />
					</display:column>
				</display:table>
			</td>
		</tr>
		
		<tr>
		<td class="datos" width="15%">
				Generar archivo:
			</td>
			<td align="left" width="70%" colspan="3">
				<html:radio property="archivo" title="Saldos" style="vertical-align:bottom" value="Saldo"   />Saldos
				<html:radio property="archivo" title="Demografico" style="vertical-align:bottom" value="Demografico"   />Demograficos
				<html:radio property="archivo" title="Inicial" style="vertical-align:bottom" value="Inicial"   />Carga inicial
			<html:checkbox name="siafaForm" property="enviaFtp"   />Enviar Ftp
			</td>
			<td align="left" width="15%">
				<html:button property="consultar" value="Generar" styleClass="boton"  onclick="jsGenerar();"/>
			</td>
		</tr>
		<tr>
			<td class="datos" width="15%">
				buscar contrato:
			</td>
			<td align="left" width="70%" colspan="3">
				<html:text property="txtContratos"></html:text>
			</td>
			<td align="left" width="15%">
				<html:button property="consultar" value="Buscar" styleClass="boton"  onclick="jsVerificar();"/>
			</td>
		</tr>
		<tr>
			<td class="datos" width="15%">
				Consultar cliente:
			</td>
			<td align="left" width="15%" >
				<html:text property="txtSolicitud" value="199235" ></html:text>
			</td>
			<td align="left" width="70%" colspan="2">
				<html:radio property="operacion" title="Token" style="vertical-align:bottom" value="Token"   />Token
				<html:radio property="operacion" title="ConsultaDocs" style="vertical-align:bottom" value="ConsultaDocs"   />Consulta Docs
				<html:radio property="operacion" title="RecuperaDoc" style="vertical-align:bottom" value="RecuperaDoc"   />RecuperaDoc
				<html:radio property="operacion" title="Consulta" style="vertical-align:bottom" value="Consulta"   />Consulta
				<html:radio property="operacion" title="RecuperaPersona" style="vertical-align:bottom" value="RecuperaPersona"   />RecuperaP
				<html:radio property="operacion" title="Alta" style="vertical-align:bottom" value="Alta"   />Alta
			</td>
			<td align="left" width="15%">
				<html:button property="generar" value="generar" styleClass="boton"  onclick="jsgenerarToken('');"/>
			</td>
		</tr>
		<tr>
			<td class="datos" colspan="4" width="100%">
				<html:textarea name="siafaForm" property="txtRespuesta" styleId="txtRespuesta" rows="10" cols="120" 
				></html:textarea>
			</td>
			
		</tr>
		
		<tr>
			<td class="datos" width="15%">
				Alta cliente:
			</td>
			<td align="left" width="70%" colspan="3">
				
			</td>
			<td align="left" width="15%">
				<html:button property="generar" value="generar" styleClass="boton"  onclick="jsgenerarToken('');"/>
			</td>
		</tr>
		<logic:present name="siafaForm" property="fechaAplicacionDif">
			<tr>
				<td class="datos">Fecha Aplicacion:
				</td>
				<td class="LabelRed"><nested:write name="siafaForm" property="fechaAplicacionDif"  />
				</td>
			</tr>
			<tr>
				<td class="datos">Meses:
				</td>
				<td class="LabelRed"><nested:write name="siafaForm" property="mesesDif"  />
				</td>
				<td width="20%">
					<html:checkbox name="siafaForm" property="chkModConting" styleId="chkModConting" value="S">Modifica Datos Contingencia</html:checkbox>
				</td>
			</tr>
			<tr>
				<td class="datos">Fecha Inicio:
				</td>
				<td class="LabelRed"><nested:write name="siafaForm" property="fechaInicioDif"  />
				</td>
				<td></td>
			</tr>
			<tr>
				<td class="datos">Fecha Fin:
				</td>
				<td class="LabelRed"><nested:write name="siafaForm" property="fechaFinDif"  />
				</td>
				<td></td>
			</tr>
			<tr>
				<td colspan="2">
					<table border="1">
						<tr>
							<td class="datos">Recibo:</td>
							<td class="datos">Fecha Inicio </td>
							<td class="datos">Fecha Fin:</td>
							<td class="datos">Recorrer Meses</td>
							<td class="datos">Recibo inicial</td>
							<td class="datos">Ejecutar</td>
						</tr>
						<tr>
							<td class="LabelRed"><nested:write name="siafaForm" property="numeroRecibo"  /></td>
							<td class="LabelRed"><nested:write name="siafaForm" property="fechaInicioAmortiza"  /></td>
							<td class="LabelRed"><nested:write name="siafaForm" property="fechaFinAmortiza"  /></td>
							
							
							<td class="LabelRed">
								<html:text name="siafaForm"  property="mesesRecorrer"></html:text>
							</td>
							<td class="LabelRed">
								<html:text name="siafaForm"  property="reciboRecorrer"></html:text>
							</td>
							<td align="left" width="15%">
								<html:button property="consultar" value="Modificar" styleClass="boton"  onclick="jsAjustarFechas();"/>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</logic:present>
		<tr>
			<td class="datos" width="10%">
				Reconstruir tablas:
			</td>
			<td align="left" width="10%" >
				idOper<html:text property="txtIdOper" ></html:text>
			</td>
			<td align="left" width="10%" >
				monto a Financiar<html:text property="txtMontoAFinanciar" ></html:text>
			</td>
			<td align="left" width="10%" >
				Recibo<html:text property="txtNumeroRecibo" ></html:text>
			</td>
			<td align="left" width="10%" >
				Fecha inicio(dd/mm/yyyy)<html:text property="txtFechaInicio" ></html:text>
			</td>
			<td align="left" width="15%">
				<html:button property="generar" value="validar" styleClass="boton"  onclick="jsgenerarToken('valida');"/>
			</td>
			<td align="left" width="15%">
				<html:button property="generar" value="CrearTablas" styleClass="boton"  onclick="jsgenerarToken('tablas');"/>
			</td>
		</tr>
		<tr>
			<td class="LabelRed" colspan="7">
					<nested:write name="siafaForm" property="mensajeExitoProceso"  />
			</td>
		</tr>
	</table>
	<html:hidden name="siafaForm" property="op" styleId="op" />
	<html:hidden name="siafaForm" property="subOp" styleId="subOp" />
	
</html:form>
