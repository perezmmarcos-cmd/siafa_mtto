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
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
<title>:: FINANMADRID :: Consultas</title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />	
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<script type='text/javascript' src='<%=request.getContextPath()%>/scripts/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
  
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>		
		
		
	<script language="javascript">

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	
		function jsGuardar(){ 
			if (jsValidarRequeridos("txtNombre,txtFechaNacimiento,txtParticipacionPropor", frmDatosGeneralesAccionista)){     
		   
		    	var idProsOper = frmDatosGeneralesAccionista.idProsOper.value;
				var idPersona = frmDatosGeneralesAccionista.idPersonaAccionista.value;
				var rfc = frmDatosGeneralesAccionista.txtCliRfc.value;				
			
				if(!jsValidarPorcentaje(frmDatosGeneralesAccionista.txtParticipacionPropor)){
					frmDatosGeneralesAccionista.txtParticipacionPropor.focus();
					return;
				}
				
				if (frmDatosGeneralesAccionista.cboCargoPublico.value == 'S' && !jsValidarRequeridos("txtCargoPublico",frmDatosGeneralesAccionista)) {
					return;
				}
				apertura.existeEnOtraOperacion(idProsOper, 'FISICA', rfc,
		    		function(data){
		    			if (data){
							if (!confirm('El RFC está asociado a otra(s) operacion(es), ¿Desea continuar?')){
				   				frmDatosGeneralesAccionista.txtPaterno.focus();
				   				return;						   				
				   			}
				    	}
		   				frmDatosGeneralesAccionista.op.value = 'Guardar';
		   				 mostrarMascara();				   				
		   				frmDatosGeneralesAccionista.submit();
		    		}
		    	);
			}
		}
		
		function jsSoloNumeros(cantidadNumeros,element){			
			if (window.event.keyCode == 46 || window.event.keyCode == 45){
				window.event.keyCode = 0;
			} 
			return KeyPressNum2Neg(cantidadNumeros,0,element);
		}
		
		function jsValidarPorcentaje(element) {						
			if (element.value > 100 ||  element.value < 0){				
				alert('La participación debe estar dentro del rango 0-100');	
				return false;			
			}
			if (element.value % 1 != 0){
				alert('La participación debe estar en números enteros');
				return false;
			}
			return true;
		}
		
		function jsFecha() {
			MuestraCalendario(frmDatosGeneralesAccionista.txtFechaNacimiento,'<%=request.getContextPath()%>/general/','false');
			calcularRFC(frmDatosGeneralesAccionista.txtNombre.value, frmDatosGeneralesAccionista.txtPaterno.value, frmDatosGeneralesAccionista.txtMaterno.value, frmDatosGeneralesAccionista.txtFechaNacimiento.value, 'txtCliRfc');
			frmDatosGeneralesAccionista.txtFechaNacimiento.focus();
		}
		
		window.name="datosGeneralesAccionista";
		
		
		function jsFormularioRegimen(){
			var elemRegimen = document.getElementById('hideBotonRegimen');
			elemRegimen.style.display="none";

			if(document.getElementById("idPersonaAccionista").value != ""){
					cobranza.getFormatoMoral(document.getElementById("idProsOper").value,document.getElementById("idPersonaAccionista").value,function(result){
						if(result == true) {
							    elemRegimen.style.display="block";
				        }else{
				        		elemRegimen.style.display="none";
				        }
					});
			}
		}
		
		
		function jsMostrarFormulario(){
					
					var url = "<%=request.getContextPath()%>/FormatoUnicoMoralesAction.do?";
					url += "idProsOper=" + document.getElementById("idProsOper").value+"&idPersona="+frmDatosGeneralesAccionista.idPersonaAccionista.value+"&txtCliRfc="+document.getElementById("txtCliRfc").value;
			        window.open(url,"", "directories=no, location=no, menubar=no, scrollbars=yes, statusbar=no, tittlebar=no, width=1100, height=800");
		}
	
	</script>

	<STYLE type="text/css">
		A:link {
			COLOR: red;
			TEXT-DECORATION: none
		}
		
		A:visited {
			COLOR: red;
			TEXT-DECORATION: none
		}
		
		A:active {
			TEXT-DECORATION: none
		}
		
		A:hover {
			COLOR: blue;
			TEXT-DECORATION: underline
		}
		
		.Estilo3 {
			color: #FF0000
		}
	</STYLE>
</head>
<body leftmargin="0" marginwidth="" class="GridItem" onload="jsFormularioRegimen();iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">	
	<botonTag:maskDiv/>
	<div id="divBody">
	<html:form method="POST" action="/DatosGeneralesAccionista">
		<table align="center" width="95%">
			<tr height="5">
				<td class="Estilo3">
					<logic:messagesPresent>
							<html:messages id="error">
									<bean:write name="error" />
							</html:messages>
					</logic:messagesPresent>
				</td>
			</tr>
			<tr height="5">
				<td class="mensaje">
					<logic:messagesPresent message="true" >
						<html:messages id="message" message="true">
							<bean:write name="message"/>
						</html:messages>
					</logic:messagesPresent>
				</td>
			</tr>
			<tr class="pestana" align="center">
				<td>
					<table width="100%">
						<tr>
							<td colspan="4" align="center" class="TitPrinc">
								Apertura de Cr&eacute;ditos
							</td>
						</tr>
					</table>
				</td>
			</tr>
			<tr>
				<td>
					<table width="95%" border="0" align="center" cellpadding="0"
						cellspacing="0">
						<tr><%@include file="/apertura/menu.jsp"%></tr>
					</table>
				</td>
			</tr>
			<tr>
				<td width="100%">
					<table width="95%" border="0" align="center">
						<tr>
							<td>
								<table width="95%" border="0" align="center" cellpadding="0"
									cellspacing="0">
									<tr>
										<td colspan="3" class="SubTit">
											Datos del Accionista
										</td>
									</tr>
									<tr height="10" />
									<tr>
										<td colspan="3">
											<table width="100%" border="0" cellspacing="0"
												cellpadding="0">
												<tr>
													<td class="datos">
														Paterno
													</td>
													<td>
														<html:text property="txtPaterno" styleId="txtPaterno3"
															maxlength="50" title="Paterno"
															onkeypress="keyPressStr2(0);" onblur="calcularRFC(frmDatosGeneralesAccionista.txtNombre.value, frmDatosGeneralesAccionista.txtPaterno.value, frmDatosGeneralesAccionista.txtMaterno.value, frmDatosGeneralesAccionista.txtFechaNacimiento.value, 'txtCliRfc')" />
														<span class="Estilo3">*</span>
													</td>
													<td class="datos">
														Materno
													</td>
													<td>
														<html:text property="txtMaterno" styleId="txtMaterno3"
															maxlength="50" title="Materno"
															onkeypress="keyPressStr2(0);" onblur="calcularRFC(frmDatosGeneralesAccionista.txtNombre.value, frmDatosGeneralesAccionista.txtPaterno.value, frmDatosGeneralesAccionista.txtMaterno.value, frmDatosGeneralesAccionista.txtFechaNacimiento.value, 'txtCliRfc')" />
													</td>
													<td class="datos">
														Nombre (s)/Razon Social
													</td>
													<td align="left">
														<html:text property="txtNombre" styleId="txtNombre3"
															maxlength="50" title="Nombre"
															onkeypress="keyPressStr2(0);" onblur="calcularRFC(frmDatosGeneralesAccionista.txtNombre.value, frmDatosGeneralesAccionista.txtPaterno.value, frmDatosGeneralesAccionista.txtMaterno.value, frmDatosGeneralesAccionista.txtFechaNacimiento.value, 'txtCliRfc')" />
														<span class="Estilo3"> *</span>
													</td>
												</tr>
												<tr>
													<td width="10%" class="datos">
														Fecha
													</td>
													<td width="22%">
														<html:text property="txtFechaNacimiento" size="13"
															title="Fecha Nacimiento" maxlength="10"
															styleId="txtFechaNacimiento" readonly="true" />
														&nbsp;
														<a href="javascript:jsFecha()"> <IMG
																alt="Indicar la fecha" align="middle" border="0"
																src="<%=request.getContextPath()%>/images/calendar.gif">
														</a>
														<span class="Estilo3">*</span>
													</td>
													<td width="12%" class="datos">
														R.F.C.
														<br>
														<span class="Campo">XXXXAAMMDDXXX</span>
													</td>
													<td width="21%">
														<html:text property="txtCliRfc" styleId="txtCliRfc"
															maxlength="13"  readonly="false"/>
													</td>
													<td />
													<td />
												</tr>
												<tr height="15" />
												<tr>
													<td width="10%" class="datos">
														Participación
													</td>
													<td width="22%" class="datos">
														(%)
														<html:text property="txtParticipacionPropor" 
															onblur="jsValidarPorcentaje(this)"
															onkeypress="jsSoloNumeros(10, this);"
															styleId="txtParticipacionPropor" maxlength="3" size="5"/>
														<span class="Estilo3">*</span>
													</td>
													<td width="12%" class="datos" colspan="2"><br>	
														<!-- 
														($)
														<html:text property="txtParticipacionPesos"
															styleId="txtParticipacionPesos" maxlength="10" />
															 -->
													</td>
													<td />
													<td />
													<td />
												</tr>
												<tr>
													<td width="10%" colspan="3" class="datos">
														¿Ocupa o ha ocupado durante los &uacute;ltimos 6 años
														alg&uacute;n cargo en la funci&oacute;n p&uacute;blica?
													</td>
													<td width="21%">
														<html:select property="cboCargoPublico"
															styleId="cboCargoPublico" onchange="jsValidarCargo(this,frmDatosGeneralesAccionista.txtCargoPublico)"
															style="Width:140px;">
															<html:option value="N">No</html:option>
															<html:option value="S">Si</html:option>
														</html:select>
														<span class="Estilo3"> *</span>
													</td>
													<td width="10%" class="datos">
														Cargo
													</td>
													<td width="25%" align="left">
														<html:text property="txtCargoPublico"
															disabled="${frmDatosGeneralesAccionista.cboCargoPublico == 'N'}"
															styleId="txtCargoPublico" maxlength="40"
															title="Cargopublico" onkeypress="keyPressStr2(1)" />
													</td>
												</tr>
											</table>
										</td>
									</tr>
								</table>
							</td>
						</tr>
						
						<tr>
						<td>
					   
					   
					   <div id="hideBotonRegimen" style="display: none;">
				       
				       <table>
					   <tr>
					   <td>
					   <a href="#" type="button" class="boton" id="btnPrint" 
					   onclick="jsMostrarFormulario()" >Propietario Real</a>
					   </td>  
			 		   </tr>
					   </table>
					   
					   </div>	
					   
				      
						</td>
						</tr>
						
						<tr>
							<td>
								<table width="95%" height="54">
									<tr>										
										<td width="5%">
											<a href="javaScript:jsGuardar();">
												<div align="center">
													<img src="<%=request.getContextPath()%>/images/save.png"
														width="24" height="24" border="0">
												</div>
												<div align="center">
													GUARDAR DATOS
												</div> </a>
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		<html:hidden property="idProsOper" styleId="idProsOper"/>
		<html:hidden property="idPersona" styleId="idPersona" />
		<html:hidden property="tipoPersona" />
		<html:hidden property="idPersonaAccionista" />
		<html:hidden property="op" />
		<html:hidden property="nowDate" />
	</html:form>
		</div>
</body>
</html:html>
