<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>

<table width="100%" border="0" cellpadding="0" cellspacing="0" align="center" >
	<tr>
		<td align="center">
			<table border="0" cellpadding="0" cellspacing="5">
				<tr>
					<td width="60px" class="datos3">
						<bean:message key="cattarifas.nombre" />
					</td>
					<td width="350px" colspan="3" class="input-upper">
						<bean:write name="siafaForm" property="nombre"  />
					</td>	
					<td class="datos3">
						<bean:message key="cattarifas.tipoPlan" />
					</td>
					<td class="datos" colspan="3">
						<bean:write name="siafaForm" property="tipoPlan" />
					</td>	
				</tr>
			</table>
		</td>					
	</tr>	
	<tr>
		<td align="center">
			<table border="0" cellpadding="0" cellspacing="5">
				<tr>
					<td align="left" class="datos3">
						<bean:message key="cattarifas.tipoAuto" />
					</td>
					<td width="60px" class="datos">
						<bean:write name="siafaForm" property="tipoAutoTarifa"  />
					</td>
					<td align="left" class="datos3">
						<bean:message key="cattarifas.antiguedad" />
					</td>
					<td width="50px" class="datos">
						<bean:write name="siafaForm" property="antiguedad"  />
					</td>
					<td width="65px" align="right" class="datos3c">
						<bean:message key="cattarifas.empleado" />
					</td>
					<td width="40px" align="right" class="datos">
						<bean:write name="siafaForm" property="clienteEmpleado"  />
					</td>
					<td width="70px" align="left" class="datos3">
						<bean:message key="cattarifas.vencimiento" />
					</td>
					<td align="left" class="datos">
						<bean:write name="siafaForm" property="fechaFinVigencia" format="dd/MM/yyyy" />
					</td>
					
					<td width="60px" align="right" class="datos3c">
						<bean:message key="cattarifas.status" />
					</td>
					<td align="left" class="input-upper">
						<bean:write name="siafaForm" property="estatusTarifa" />
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
<html:hidden name="siafaForm" property="nombre" styleId="nombre"  />
<html:hidden name="siafaForm" property="fechaFinVigencia" styleId="fechaFinVigencia"  />
<html:hidden name="siafaForm" property="idEstatusTarifa" styleId="idEstatusTarifa"  />
<html:hidden name="siafaForm" property="antiguedad" styleId="antiguedad"  />
