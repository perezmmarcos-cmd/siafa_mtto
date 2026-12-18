<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
      response.setHeader("Cache-Control","no-cache");
      response.setHeader("Cache-Control","no-store");
      response.setHeader("Pragma","no-cache"); 
      response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/procesosActivos.js"></script>
<script type="text/javascript">
	function jsGeneraPre() {
		if (document.getElementById("fechaInicio").value == "") {
			alert("La fecha es un valor requerido");
			return;
		}
		if (document.getElementById("fechaFin").value == "") {
			alert("La fecha es un valor requerido");
			return;
		}
		if(!validaRangoFechas(document.getElementById('fechaInicio'), 
						 document.getElementById('fechaFin'), 
						 document.getElementById('fechaTemp')) )
		{
			return ;
		}
	
		document.getElementById("Msjs").innerHTML = " ";
		document.getElementById("op").value = "cargarArchivo";
		document.getElementById("subOp").value = "consultaXls";
		document.forms[0].submit();
	}
	
	function jsLocalizadores() {
		if (document.getElementById("fechaInicio").value == "") {
			alert("La fecha es un valor requerido");
			return;
		}
		if (document.getElementById("fechaFin").value == "") {
			alert("La fecha es un valor requerido");
			return;
		}
		
		document.getElementById("Msjs").innerHTML = " ";
		document.getElementById("op").value = "cargarArchivo";
		document.getElementById("subOp").value = "consultaCsv";
		document.forms[0].submit();
	}
	
	
	
</script>

<html:form method="POST" action="/ReporteLocalizadores">
	<table width="100%" align="center" border="1" cellspacing="0"
		cellpadding="0">
		<tr>
			<td class="SubTit" align="center">Reporte Localizadores</td>
		</tr>
		<tr>
		</tr>
	</table>
	<table width="95%" align="center" border="0" cellspacing="0"
		cellpadding="0">
		<tr>
			<td>
				<table width="50%" border="0" align="center">
					<tr>
						<td class="datos" height="20"><DIV id="Msjs">
								<bean:write name="siafaForm" property="msj" />
							</DIV></td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td>
				<table width="50%"  align="center" border="0">
					<tr><td width="25%" class="datosEtiqueta"  >
							Fecha Inicio: &nbsp;
						</td>
						<td width="25%"><html:text name="siafaForm"
								property="fechaInicio" styleId="fechaInicio" readonly="true"
								styleClass="datosTxtEntrada" size="15" /> <img
							src="<%=request.getContextPath()%>/media/images/calendar.gif"
							id="imgCalendario8" border="0" /> <script type="text/javascript">
								Calendar.setup({
									inputField : "fechaInicio",
									ifFormat : "%d/%m/%Y",
									button : "imgCalendario8"
								});
							</script>
						</td>
						<td width="25%" class="datosEtiqueta"  >
							Fecha Fin: &nbsp;
						</td>
						<td width="25%"><html:text name="siafaForm"
								property="fechaFin" styleId="fechaFin" readonly="true"
								styleClass="datosTxtEntrada" size="15" /><img
							src="<%=request.getContextPath()%>/media/images/calendar.gif"
							id="imgCalendario9" border="0" /> <script type="text/javascript">
								Calendar.setup({
									inputField : "fechaFin",
									ifFormat : "%d/%m/%Y",
									button : "imgCalendario9"
								});
							</script>
						</td>
					</tr>
				</table>
			</td>
		</tr>
		<logic:equal name="siafaForm" property="perfilesReporteLocalizadores" value="true">
		<tr>
			<td>
				<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center">
					
					
					     <tr>
					      <td class="datos" align="left" valign="center">
					      	 &nbsp; &nbsp; Operaciones: &nbsp; &nbsp;
					      </td>
					      <td class="datos" align="left" valign="top">
					      	<i><font color="brown">* Ingresar los folios de las operaciones delimitados por coma(,)</font></i>
							<html:textarea  name="siafaForm" property="idOperaciones" style="border:0px;text:center" cols="60" rows="2"></html:textarea>		      
					      </td>
					    </tr>
					
					
					
					
					<tr class="datos" align="left">
						<td><br> &nbsp; <html:button property="btnXLS"
								value="Genera CSV" styleClass="boton" onclick="jsLocalizadores()" /></td>
					</tr>
				</table>
			</td>
		</tr>
		</logic:equal>
		<tr>
			<td>
				<table width="50%" border="0" cellspacing="0" cellpadding="0"
					align="center">
					<tr class="datos" align="left">
						<td><br> &nbsp; <html:button property="btnXLS"
								value="Genera XLS" styleClass="boton" onclick="jsGeneraPre()" /></td>
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td><br></td>
		</tr>
	</table>
	<nested:hidden name="siafaForm" property="op" styleId="op" />
	<nested:hidden name="siafaForm" property="subOp" styleId="subOp" />
	
	<html:hidden property="fechaTemp" />
</html:form>
