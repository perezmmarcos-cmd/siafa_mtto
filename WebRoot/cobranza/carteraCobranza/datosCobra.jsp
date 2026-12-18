<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@page import="java.util.Locale"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
</script>

<body onKeyDown="javascript:jsVerificarF5()">
	<html:form method="POST" action="DatosCobra">
		<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
		  	<tr>
		  		<td>
		  			<table>
		  				<tr>
		  					<td class="datos"><bean:message key="contratoLabel" /></td>
		  					<td><html:text styleClass="datosTxtEntrada" onkeypress="return KeyPressNum(0,0,this)" property="txtContrato"/></td>
		  					<td class="datos"><bean:message key="consultaComisiones.nombre" /></td>
		  					<td><html:text styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" property="txtCliente"/></td>
	      					<td class="datos"><bean:message key="criterios.paterno" /></td>
	      					<td><html:text styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" property="txtPaterno"/></td>
		      				<td class="datos"><bean:message key="criterios.materno" /></td>
		      				<td><html:text styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" property="txtMaterno"/></td>
		  				</tr>
		  				<tr>
		  					<td class="datos"><bean:message key="Actualiza.cp" /></td>
		  					<td><html:text styleClass="datosTxtEntrada" property="txtCP"/></td>
		  					<td class="datos"><bean:message key="domicilio.estado" /></td>
		  					<td align="left">
		  						<html:select property="cboEstado">
		  							<html:optionsCollection property="lstEdos" label="nombre" value="valor"/>
		  						</html:select>
		  					</td>
		  					<td class="datos"><bean:message key="cargaCobros.impagados" /></td>
		  					<td>
		  						<html:text styleClass="datosTxtEntrada" onkeypress="return KeyPressNum2(10,2,this)"
		  						 property="intImpagados"/>
		  					</td>
		  					<td class="datos"><bean:message key="cobranza.montoImpagado" /></td>
		  					<td nowrap="nowrap">
		  						<html:text styleClass="datosTxtEntrada" onkeypress="return KeyPressNum2(10,2,this)" 
		  							property="minMonto" onfocus="this.value=strQuitaComas(this.value)" onblur="this.value=strPonComas(this.value)" />&nbsp;
		  						<html:text styleClass="datosTxtEntrada" onkeypress="return KeyPressNum2(10,2,this)" 
		  							property="maxMonto" onfocus="this.value=strQuitaComas(this.value)" onblur="this.value=strPonComas(this.value)" />
		  					</td>
		  				</tr>
		  				<tr>
		  					<td class="datos"><bean:message key="cobranza.empresa" /></td>
		  					<td>
		  						<html:select property="txtEmpCobra" onchange="jsCobrasEmp(this.value,'')">
		  							<html:optionsCollection property="lstEmpsCarte" label="nombre" value="valor"/>
		  						</html:select>
		  					</td>
		  					<td id="ilcobra" class="datos"><bean:message key="cobranza.cobrador" /></td>
		  					<td id="iccobra" >
		  						<html:select property="txtCobra"><html:optionsCollection property="lstCobras" label="nombre" value="valor"/></html:select>
		  					</td>
		  				</tr>
		  			</table>
		  		</td>
		  	</tr>
			<tr><td>
				<table width="90%" border="0" cellpadding="0" cellspacing="0">
				<logic:messagesPresent>
					<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
				</logic:messagesPresent>
				<html:messages id="msg" message="true">
					<tr class="datos"><td><bean:write name="msg"/></td></tr>
				</html:messages>
				</table>
			</td></tr>
		  	<tr>
		  		<td>
		  			<table>
		  				<tr>
		  					<td>
		  						<logic:equal name="frmCobranza" property="ctable" value="ok">
		  							<html:button property="btnAutoCarte"
		  						 	 style="width:150px" styleClass="boton" onclick="jsSubmit('autoCarte')">
										<bean:message key="cobranza.AutoAsigna"/>	
									</html:button>
		  						 </logic:equal>
		  						 <logic:notEqual name="frmCobranza" property="ctable" value="ok">
		  							<logic:equal name="frmCobranza" property="rcable" value="ok">
			  							<html:button property="btnAutoPend" 
			  						 	 style="width:150px" styleClass="boton" onclick="jsSubmit('autoPend')">
											<bean:message key="cobranza.AutoPend"/>	
										</html:button>
			  						 </logic:equal>
		  						 </logic:notEqual>
		  					</td>
		  					<td>
		  						<html:button property="btnSearch" styleClass="boton" onclick="jsSubmit('search')">
										<bean:message key="boton.consultar"/>
								</html:button>
		  					</td>
		  					<td>
		  						<html:button property="btnSearch" styleClass="boton" onclick="jsSubmit('expExcel')">
									<bean:message key="expExcel"/>	
								</html:button>
		  					</td>
		  					<td>
		  						<div id="breasigna">
		  							<html:button property="btnAsgManual" styleClass="boton" onclick="jsSubmit('manualCarte')">
										<bean:message key="cobranza.ManualAsigna"/>	
									</html:button>
		  						</div>
		  					</td>
		  					<td>
		  						<html:button property="btnClear" styleClass="boton" onclick="jsClear()">
									<bean:message key="boton.limpiar"/>	
								</html:button>
		  						 
		  					</td>
		  				</tr>
		  			</table>
		  		</td>
		  	</tr>
  		</table>
	</html:form>
</body>
</html>