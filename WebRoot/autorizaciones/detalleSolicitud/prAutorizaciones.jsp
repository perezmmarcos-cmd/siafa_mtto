<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
	response.setHeader("Cache-Control", "no-cache");
	response.setHeader("Cache-Control", "no-store");
	response.setHeader("Pragma", "no-cache");
	response.setDateHeader("Expires", 0);
%>
<html>
<head>
		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
	  	<script language="javascript"
		src="<%=request.getContextPath()%>/scripts/util.js"></script>
			<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
	<link rel="stylesheet" type="text/css"
		href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" />
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
	<link rel="stylesheet" type="text/css"
		href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
	<link rel="stylesheet" type="text/css"
		href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />
		<script type="text/javascript"
		src="<%=request.getContextPath()%>/media/scripts/catalogos/ventanasApertura.js"></script>
	<script src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'></script>


<script language="javascript">
	

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsGuardar(){
		if(document.getElementById("comboPr").value == "---- Seleccionar ----" ){
			alert("Ingrese dato");	
		}else{
			document.getElementById("op").value="prGuardar";
			document.getElementById("comboPr").value;
			document.getElementById("idProsOper").value;
			mostrarMascara();
			document.forms[0].submit();
		}
}
	



		
</script>
</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/PrAutorizacionesAction">
<table align="left" width="100%" cellspacing="0" cellpadding="0"
	border="0">
	<tr>
		<td width="100%">
				<table width="100%">
					<tr>
						<td >
							<table width="100%">
								<tr>
									<td align="left" class="SubTit">
										Autorizacion PR || PRR
									</td>
								</tr>
							
								<tr>

								</tr>
								
								<tr>
									<td>
											<table border="0" width="95%" align="center" bgcolor="#CCCCCC">
												<tr>
													<td width="10%" class="datos">Tipo de PR:</td>
													<td align="left" width="15%">
														<html:select name="prAutorizacionesForm" property="comboPr" styleId="comboPr" >
														<html:option value="---- Seleccionar ----"></html:option>
														<html:optionsCollection property="listaPr" label="descripcion" value="clave"  />
														</html:select>
														
													</td>
												</tr>
												
												<tr>
											   	<td>
											    <a href="#" type="button" class="boton" id="btnPrint" onclick="jsGuardar()" >Guardar</a>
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
<html:hidden property="op" />
<html:hidden property="idProsOper" styleId="idProsOper" />
</html:form>
</div>
</body>
</html>

