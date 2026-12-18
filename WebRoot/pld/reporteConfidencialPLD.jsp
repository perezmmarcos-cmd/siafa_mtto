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

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html:html>
<head>
<title><bean:message key="general.titulo"/></title>

<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/grid.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/RowEditor.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/PagingStore.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/utilerias.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Format.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Date.js"></script>
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
</head>
<script type="text/javascript">

	function jsVerificarF5(){
		var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}

	function jsLimpiar(){
		document.getElementById("comboReporteConfidencial").value= "";
		document.getElementById("inusualPreocupante").value= "";
		document.getElementById("comboInusualidadPrincipal").value= "";
		document.getElementById("numeroContrato").value= "";
		document.getElementById("idProsOper").value= "";
		document.getElementById("nombreTitular").value= "";
		document.getElementById("descripcion").value= "";
		document.getElementById("op").value="init";
		mostrarMascara();
		document.forms[0].submit();
	}
	
	function jsGuardarConfidencial(){
		var descripcionV = trim(document.getElementById("descripcion").value);
		var inusualPreocupanteV = trim(document.getElementById("inusualPreocupante").value);
		if(frmReporteConfidencial.comboReporteConfidencial.options[0].selected || 
					frmReporteConfidencial.comboInusualidadPrincipal.options[0].selected ||
						descripcionV.length <= 0 || inusualPreocupanteV.length <= 0){
			alert("Ingresar información");
			return false;
		}else{
			document.getElementById("op").value="guardar";
			mostrarMascara();
			document.forms[0].submit();
		}
	}
	
	function jsObtenerInusualPreocupante(confidencial){
		if(confidencial.options[confidencial.selectedIndex].value != 1 || 
				confidencial.options[confidencial.selectedIndex].value != 2){
			
			cobranza.getInusualPreocupante(confidencial.options[confidencial.selectedIndex].value,function(result){
					if(confidencial.options[confidencial.selectedIndex].value == 1){
						document.getElementById("inusualPreocupante").value=result;
						jsObtenerInusualPrincipal(confidencial.options[confidencial.selectedIndex].value);
					}
					else if(confidencial.options[confidencial.selectedIndex].value == 2){
						document.getElementById("inusualPreocupante").value=result;
						jsObtenerInusualPrincipal(confidencial.options[confidencial.selectedIndex].value);
					}
					else{
						document.getElementById("inusualPreocupante").value="";
					}
				
			});
			
			}
	}
	
	
	function jsObtenerInusualPrincipal(id){
		if(id==1){
			document.getElementById("comboReporteConfidencial").value=id;
			document.getElementById("op").value="ejecutarPrimario";
			mostrarMascara();
			document.forms[0].submit();
		}else if(id==2){
			document.getElementById("comboReporteConfidencial").value=id;
			document.getElementById("op").value="ejecutarSecundario";
			mostrarMascara();
			document.forms[0].submit();
		}
	}

	function jsObtenerNombreContrato(){
		var contratoV = document.getElementById("numeroContrato").value;
		contratoV = trim(contratoV);
		if (contratoV.length > 0){
			cobranza.getNombreClienteXcontrato(contratoV,function(result){
				if(result == 'CONTRATO INEXISTENTE'){
					alert("CONTRATO INEXISTENTE");
				}
				document.getElementById("nombreTitular").value = result;
				
			});
		}
	}
	
	function jsObtenerNombreSolicitud(){
		var solicitudV = document.getElementById("idProsOper").value;
		solicitudV = trim(solicitudV);
		if (solicitudV.length > 0){
			cobranza.getNombreClienteXsolicitud(solicitudV,function(result){
				if(result == 'SOLICITUD INEXISTENTE'){
					alert("SOLICITUD INEXISTENTE");
				}
				document.getElementById("nombreTitular").value = result;
				
			});
		}
	}
	
	
</script>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/ReporteConfidencialAction">
	  <table width="100%" border="0" cellspacing="0" cellpadding="0">
	    <tr>
	      <td>
	        <table width="100%" height="30" border="0" cellspacing="0" cellpadding="0">
			<logic:messagesPresent>
				<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
			</logic:messagesPresent>
			<html:messages id="msg" message="true">
				<tr class="datos"><td><bean:write name="msg"/></td></tr>
			</html:messages>
	        </table>
	      </td>
	    </tr>
	   </table>


	<table align="center" width="80%" cellspacing="0" cellpadding="0" >
		<tr>
			<td align="center" class="SubTit" colspan="2">
				Reporte Anónimo de Operaciónes Inusuales y/o Preocupantes
			</td>
		</tr>
		
		<tr class="pestana" align="center">
			<td>
				<table width="90%">
					<tr>
						<td align="left">
							<table width="90%" >
								<tr>
										</br>
								<td>
										<table align="left" >
											<tr>
													<td class="datos" align="left" width="">
														Tipo de Reporte :       
														<span class="Estilo3">*</span>
													</td>
													<td align="left" width="">
													<html:select property="comboReporteConfidencial" onchange="jsObtenerInusualPreocupante(this);"> 
													<html:option value="---- Selecionar ----"></html:option>
														<html:optionsCollection property="reporteConfidencialList" label="descripcion" value="clave"  />
													</html:select>
													</td>
													<td align="left" width="">
														<nested:text name="frmReporteConfidencial" property="inusualPreocupante" styleId="inusualPreocupante" styleClass="input-upper" size="70" maxlength="70" onkeypress="return keyPressStr2(0)" />
													</td>
											</tr>
										</table>
								</td>
								</tr>
								
								
								<tr>
								<td>
										<table align="left" >
											<tr>
													<td class="datos" align="left" width="">
														Num. de Contrato :
													</td>
													<td align="left" width="">
	          												<nested:text name="frmReporteConfidencial" property="numeroContrato" 
	          												styleId="numeroContrato" 
	          												styleClass="input-upper" size="15" maxlength="15" 
	          												onkeypress="return KeyPressNum(0,0,this)"
	          												onblur="jsObtenerNombreContrato();trimEspacios(this);"/>
													</td>
													<td class="datos" align="left" width="">
														Solicitud :
													</td>
													<td align="left" width="">
	          												<nested:text name="frmReporteConfidencial" property="idProsOper" styleId="idProsOper" 
	          												styleClass="input-upper" size="6" maxlength="6" 
	          												onkeypress="return KeyPressNum(0,0,this)"
	          												onblur="jsObtenerNombreSolicitud();trimTextBox(this);eliminarDobleEspacio(this);"  />
													</td>
													
											</tr>
										</table>
								</td>
								</tr>
								<tr>
								<td>
										<table align="left" >
											<tr>
													<td class="datos" align="left" width="">
														Nombre de titular :
													</td>
													<td align="left" width="">
	          												<nested:text name="frmReporteConfidencial" property="nombreTitular" styleId="nombreTitular" styleClass="input-upper" size="50" maxlength="50" onkeypress="return keyPressStr2(0)" onblur="trimTextBox(this);eliminarDobleEspacio(this);" />
													</td>
											</tr>
										</table>
								</td>
								</tr>

								<tr>
								<td>
										<table align="left" >
											<tr>
													<td class="datos" align="left" width="">
														Inusualidad Principal Detectada :
														<span class="Estilo3">*</span>
													</td>
													<td align="left" width="">
													<html:select property="comboInusualidadPrincipal" > 
														<html:optionsCollection property="inusualidadPrincipalList" label="descripcion" value="clave"  />
													</html:select>
													</td>
										</table>
								</td>
								</tr>
								
								<tr>
								<td> 
										<table align="left" width="">
											<tr>
													<td class="datos" align="left" >
														Descripción :
														<span class="Estilo3">*</span>
													</td>
													
													<td align="left" width="">
	          												<nested:textarea name="frmReporteConfidencial" property="descripcion"  styleId="descripcion"  cols="100" rows="10" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(1);"/>
													</td>
													
											</tr>	
										</table>
								</td>
								</tr>
								
								
								<tr>
								<td>
										<table align="left" >
											<tr>
													<td align="left" width="10%">
	          											<html:button property="guardar" value="Guardar" styleClass="boton"  onclick="jsGuardarConfidencial();"/>

													</td>
													<td align="left" width="10%">
	          											<html:button property="limpiar" value="Limpiar" styleClass="boton"  onclick="jsLimpiar();"/>
	          											
													</td>
											</tr>
											<tr>
											   <td class="LabelRed">
													<bean:write name="frmReporteConfidencial" property="mensajeReporte"/>
											   </td>  
											</tr>
										</table>
								</td>
								</tr>
								
								
							</table>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>
	
	<nested:hidden name="frmReporteConfidencial" property="op" styleId="op" />
</html:form>
</div>
</body>
</html:html>