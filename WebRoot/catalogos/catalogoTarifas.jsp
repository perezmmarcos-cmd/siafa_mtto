<%@ page language="java" pageEncoding="ISO-8859-1"%>

<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic"%>
<%@ taglib uri="http://struts.apache.org/tags-tiles" prefix="tiles"%>
<% 
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html:html lang="true">
<head>
	<html:base />

	<title>Catalogo Tarifas</title>
	<link rel="stylesheet" type="text/css"
		href="<%=request.getContextPath()%>/media/css/EstiloFM.css">
	<script language="javascript"
		src="<%=request.getContextPath()%>/scripts/util.js"></script>
	<script language="javascript"
		src="<%=request.getContextPath()%>/media/scripts/catalogos/catalogos.js"></script>
	<script language="javascript"
		src="<%=request.getContextPath()%>/media/scripts/catalogos/tarifas.js"></script>
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
	<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
</script>
</head>

<body onload="setContextPath('<%=request.getContextPath()%>');initDefaultValues();setErrors('<%=request.getAttribute("errors")%>');" onKeyDown="javascript:jsVerificarF5()">
	<html:form>
		<table width="100%" border="0" cellspacing="0" cellpadding="0"
			align="center">
			<tr>
				<td class="TitPrinc">
					<bean:message key="catalog.tarifas.title" />
				</td>
			</tr>
			<tr>
				<td>
					<table width="100%" border="0" cellpadding="2" cellspacing="0">
						<tr class="datos">
							<td width="130">
								<bean:message key="catalog.tarifas.claveTarifa" />
								:
							</td>
							<td width="150">
								<html:text property="cveTarifa" styleClass="datosTxtEntrada"
									size="10" maxlength="8" onblur="validarIntegerOnBlur(this);"
									onkeypress="KeyPressNum(0,0,this);"></html:text>
							</td>
							<td width="130">
								<bean:message key="catalog.tarifas.nombre" />
								:
							</td>
							<td width="200">
								<html:text property="nombre" styleClass="datosTxtEntrada"
									size="30" maxlength="60" onkeypress="upperCase(this);"></html:text>
							</td>
						</tr>
						<tr class="datos">
							<td>
								<bean:message key="catalog.tarifas.fechaIniVig" />
								:
							</td>
							<td>
								<html:text property="fechaInicioVigencia"
									styleClass="datosTxtEntrada" maxlength="10" size="12"
									readonly="true"></html:text>
								&nbsp;
								<img
									src="<%=request.getContextPath()%>/media/images/calendar.gif"
									id="imgCalendario" border="0" />
								<script type="text/javascript">
                  					Calendar.setup({
                  					inputField     :    "fechaInicioVigencia",
                  					ifFormat       :    "%d/%m/%Y",
                  					button         :    "imgCalendario"});
                				</script>
							</td>
							<td>
								<bean:message key="catalog.tarifas.fechaFinVig" />
								:
							</td>
							<td>
								<html:text property="fechaFinVigencia"
									styleClass="datosTxtEntrada" maxlength="10" size="12"
									readonly="true"></html:text>
								&nbsp;
								<img
									src="<%=request.getContextPath()%>/media/images/calendar.gif"
									id="imgCalendario2" border="0" />
								<script type="text/javascript">
                  					Calendar.setup({
                  					inputField     :    "fechaFinVigencia",
                  					ifFormat       :    "%d/%m/%Y",
                  					button         :    "imgCalendario2"});
                				</script>

							</td>
						</tr>
						<tr class="datos">
							<td colspan="4">
								<table align="center">
									<tr>
										<td align="center">
											<html:button property="" value="Limpiar" title="Limpiar"
												styleClass="boton" onclick="limpiarTarifa();"></html:button>
										</td>
										<td align="center">
											<html:button property="" value="Consultar" title="Consultar"
												styleClass="boton" onclick="consultarTarifa();"></html:button>
										</td>
										<td align="center">
											<html:button property="" value="Nueva" title="Nueva"
												styleClass="boton" onclick="crearTarifa();"></html:button>
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
			<logic:present name="editarCondiciones">
				<tr>
					<td class="SubTit">
						<bean:message key="catalog.tarifas.addCondicionTitle"></bean:message>
					</td>
				</tr>
				<tr>
					<td>
						<table width="100%" cellpadding="0" cellspacing="0">
							<tr class="datos">
								<td width="90">
									<bean:message key="catalog.tarifas.plazoInicial" />
									:
								</td>
								<td width="120">
									<html:text property="plazoInicial" styleClass="datosTxtEntrada"
										size="10" maxlength="8" onkeypress="KeyPressNum(0,0,this);"></html:text>
								</td>
								<td width="140">
									<bean:message key="catalog.tarifas.plazoFinal" />
									:
								</td>
								<td width="120">
									<html:text property="plazoFinal" styleClass="datosTxtEntrada"
										size="10" maxlength="8" onkeypress="KeyPressNum(0,0,this);"></html:text>
								</td>
								<td width="140">
									<bean:message key="catalog.tarifas.tasaBase" />
									:
								</td>
								<td width="120">
									<html:text property="tasaBase" styleClass="datosTxtEntrada"
										size="10" maxlength="8" onkeypress="KeyPressNum(0,1,this);"></html:text>
								</td>
								<td width="100">
									<bean:message key="catalog.tarifas.sobreTasa" />
									:
								</td>
								<td width="120">
									<html:text property="sobreTasa" styleClass="datosTxtEntrada"
										size="10" maxlength="8" onkeypress="KeyPressNum(0,1,this);"></html:text>
								</td>
							</tr>
							<tr class="datos">
								<td>
									<bean:message key="catalog.tarifas.enganche" />
									:
								</td>
								<td>
									<html:text property="enganche" styleClass="datosTxtEntrada"
										size="10" maxlength="8" onkeypress="KeyPressNum(0,1,this);"></html:text>
								</td>
								<td>
									<bean:message key="catalog.tarifas.comisionPrescriptor" />
									:
								</td>
								<td>
									<html:text property="comisionPrescriptor"
										styleClass="datosTxtEntrada" size="10" maxlength="8"
										onkeypress="KeyPressNum(0,1,this);"></html:text>
								</td>
								<td>
									<bean:message key="catalog.tarifas.comisionApertura" />
									:
								</td>
								<td>
									<html:text property="comisionApertura"
										styleClass="datosTxtEntrada" size="10" maxlength="8"
										onkeypress="KeyPressNum(0,1,this);"></html:text>
									<html:hidden property="cveTasa" write="false" />
								</td>
							</tr>
							<tr>
								<td colspan="8" align="center">
									<html:button property="" value="Agregar"
										title="Agregar Condicion" styleClass="boton"
										onclick="agregarCondicion();"></html:button>
								</td>
							</tr>
						</table>
					</td>
				</tr>
				<tr>
					<td class="SubTit">
						<bean:message key="catalog.tarifas.condicionesTitle"></bean:message>
					</td>
				</tr>

				<logic:notEmpty property="listCondiciones" name="tarifaCatalog">
					<html:hidden property="sizeListCondiciones" write="false" />
					<tr>
						<td>
							<table width="100%">
								<tr class="datosConFondo">
									<td width="80">
										<bean:message key="catalog.tarifas.plazoInicial"></bean:message>
									</td>
									<td width="100">
										<bean:message key="catalog.tarifas.plazoFinal"></bean:message>
									</td>
									<td width="100">
										<bean:message key="catalog.tarifas.tasaBase"></bean:message>
									</td>
									<td width="100">
										<bean:message key="catalog.tarifas.sobreTasa"></bean:message>
									</td>
									<td width="100">
										<bean:message key="catalog.tarifas.enganche"></bean:message>
									</td>
									<td width="100">
										<bean:message key="catalog.tarifas.comisionPrescriptor"></bean:message>
									</td>
									<td width="100">
										<bean:message key="catalog.tarifas.comisionApertura"></bean:message>
									</td>
								</tr>

								<logic:iterate id="element" name="tarifaCatalog"
									property="listCondiciones" indexId="index">
									<tr align="center">
										<td>
											<html:hidden
												styleId='<%="plazoInicial"
													+ index%>'
												property="plazoInicial" name="element" write="true"></html:hidden>
										</td>
										<td>
											<html:hidden
												styleId='<%="plazoFinal"
															+ index%>'
												property="plazoFinal" name="element" write="true"></html:hidden>
										</td>
										<td>
											<bean:write property="tasaBase" name="element"></bean:write>
										</td>
										<td>
											<bean:write property="sobreTasa" name="element"></bean:write>
										</td>
										<td>
											<bean:write property="enganche" name="element"></bean:write>
										</td>
										<td>
											<bean:write property="comisionPrescriptor" name="element"></bean:write>
										</td>
										<td>
											<bean:write property="comisionApertura" name="element"></bean:write>
										</td>
									</tr>
								</logic:iterate>
							</table>
						</td>
					</tr>
				</logic:notEmpty>
				<logic:empty property="listCondiciones" name="tarifaCatalog">
					<tr>
						<td align="center">
							Tarifa sin condiciones
						</td>
					</tr>
				</logic:empty>
			</logic:present>
		</table>
	</html:form>
</body>
</html:html>
