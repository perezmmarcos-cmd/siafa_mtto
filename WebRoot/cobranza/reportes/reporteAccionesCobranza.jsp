<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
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
<title>:: FINANMADRID :: Reporte Acciones</title>

<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">



<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/utilerias.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Format.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Date.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/procesosActivos.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<script>
//Add the additional 'advanced' VTypes -- [Begin]

/*
*
*/
//Add the additional 'advanced' VTypes -- [Begin]
	
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	
Ext.apply(Ext.form.VTypes, {
	daterange : function(val, field) {
		var date = field.parseDate(val);
		if(!date){
			return;
		}
		if (field.startDateField && (!this.dateRangeMax || (date.getTime() != this.dateRangeMax.getTime()))) {
			var start = Ext.getCmp(field.startDateField);
			start.setMaxValue(date);
			start.validate();
			this.dateRangeMax = date;
		} 
		else if (field.endDateField && (!this.dateRangeMin || (date.getTime() != this.dateRangeMin.getTime()))) {
			var end = Ext.getCmp(field.endDateField);
			end.setMinValue(date);
			end.validate();
			this.dateRangeMin = date;
		}	
		return true;
	}
});
/**
*
*/
function getDate(){
	var fechaIni= new Ext.form.DateField({
				format: 'd/m/Y', 
				fieldLabel: '',
				id: 'startdt',		    
				name: 'startdt',
				width:140,
				vtype: 'daterange',
	            endDateField: 'enddt'// id of the 'To' date field
			});
		
	var fechaFin =new Ext.form.DateField({
			format: 'd/m/Y', 
			fieldLabel: '',
			id: 'enddt',
			name: 'enddt',		
			width:140,		
			vtype: 'daterange',			
            startDateField: 'startdt'// id of the 'From' date field
		});		
	fechaIni.render('fechaInicial');
	fechaFin.render('fechaFinal');
	
	if(document.getElementById("administrador").value=='false'){
		document.getElementById("fechaIniTxt").style.visibility = "hidden";
		document.getElementById("fechaFinTxt").style.visibility = "hidden";
		fechaIni.setVisible(false);
		fechaFin.setVisible(false); 
	}
	fechaIni.setEditable(false);
	fechaFin.setEditable(false);
}
/*
*
*/
function generarReporte(){
    var tipoReporte=document.getElementById("reporte").value;
    
    
	if(Ext.getCmp("startdt").getValue()!=""){
			document.getElementById("fechaInicio").value=Ext.getCmp("startdt").getValue().format('d/m/Y');
	}
	else{
				document.getElementById("fechaInicio").value="";
	}
	if(Ext.getCmp("enddt").getValue()!=""){			
			document.getElementById("fechaFin").value=Ext.getCmp("enddt").getValue().format('d/m/Y');
	}
	else{
			document.getElementById("fechaFin").value="";
	}
	if(tipoReporte==1){
		document.getElementById("op").value="generarArchivo";
		document.getElementById("subOp").value="generarReporteAccionCobranza";

	}else if(tipoReporte==2){
		document.getElementById("op").value="generarArchivo";
		document.getElementById("subOp").value="generarReporteAccionCobranza";
	}else{
		alert("Debe seleccionar un tipo archivo.")
		return;
	}
	
	document.forms[0].submit();
}
/*
*
*/
function onClickCartera(){
	
		var idCartera =document.getElementById("idCartera").value;
		if(document.getElementById("administrador").value=='true'){
			cobranza.getEmpsCarte(idCartera,fillEmpresa);	
		}else{
			cobranza.getEmpsCartePerfil(idCartera,fillEmpresa);
		}
		
		
}

/*
*
*/
function onClickEmpres(){
	var idEmpresa =document.getElementById("idEmpresa").value;
	if(document.getElementById("administrador").value=='true'){
		cobranza.getCobraEmp(idEmpresa,fillCobrador);
	}
	else{
		cobranza.getCobraEmpPerfil(idEmpresa,fillCobrador);
	}
}
/*
*
*/
function fillEmpresa(list){
		dwr.util.removeAllOptions("idEmpresa", list);
		dwr.util.removeAllOptions("idCobrador", list);
		dwr.util.addOptions("idEmpresa",list,"valor","nombre");
}

/*
*
*/
function fillCobrador(list){
		dwr.util.removeAllOptions("idCobrador", list);
		dwr.util.addOptions("idCobrador",list,"valor","nombre");
}		
function limpiar(){
	document.getElementById("op").value="init";
	document.forms[0].submit();
}
</script>
</head>
<body leftmargin="0" marginwidth=""  onload="iniciaMascara();getDate();onClickCartera();" onKeyDown="javascript:jsVerificarF5()">
<botonTag:maskCobran/>
  		
<div id="divBody">
<html:form method="POST" action="RptAccCobraXLS" >
  <table align="center" width="95%" >  			
    <tr>
    	<td>
    			<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
					<tr>
						<td class="Estilo3" align="left" id="error">
							<logic:messagesPresent>
								<html:messages id="error">
									<bean:write name="error" />
								</html:messages>
							</logic:messagesPresent>
						</td>
					</tr>
					<tr>
						<td class="mensaje" align="left" id="mesaje">
							<logic:messagesPresent message="true">
								<html:messages id="message" message="true">
									<bean:write name="message" />
								</html:messages>
							</logic:messagesPresent>
						</td>
					</tr>			 	  				
  				</table>
    	</td>
    </tr>

	<tr>
		<td colspan="2 width="100%">
			<div id="" >
				<table width="100%">
		    <tr>
		      <td class="TitPrinc" align="center"><bean:message key="titulo.ReportesCobranza" /></td>
		  	</tr>
					<tr>
						<td width="100%">
								<br>
							<table width="61%" border="0" cellpadding="0" cellspacing="0">
								
			  					<tr>
			  							<td class="datos" >Contrato</td>
			  							<td>
			  								<html:text property="contrato"></html:text>
			  							</td>
			  							
			  								<td class="datos" id="fechaIniTxt">Fecha Inicial</td>
			  								<td><div id="fechaInicial"></div></td>
			  								<td class="datos" id="fechaFinTxt">Fecha Final</td>
			  								<td><div id="fechaFinal"></div></td>
			  							 
			    					
					             	</tr>
					             	<tr>
					             	<td>
					             		&nbsp;
					             	</td>
					             	</tr>
					             	
					             	<tr>
					             		<td width="9%" class="datos" nowrap="nowrap">
			    							Cartera
			    						</td>
			    						<td width="42%" nowrap="nowrap"> 			    						
			    							<html:select property="tipoCartera"   styleId="idCartera" onchange="onClickCartera();">			    							
			    								<html:option value="0"><bean:message key="msg.seleccione"/></html:option>
			    								<logic:present name="carteras">
			        							<html:optionsCollection name="carteras" value="idCartera" label="descripcion"/>
			        							</logic:present>
			      							</html:select>			      						
			      					 	</td>
			      					 	<td class="datos" nowrap="nowrap"><bean:message key="cobranza.empresa" /></td>
		  								<td nowrap="nowrap">
		  									<html:select property="idEmpresa" styleId="idEmpresa" onchange="onClickEmpres();">		  									
		  									</html:select>
		  								</td>
		  								<td class="datos" nowrap="nowrap"><bean:message key="cobranza.cobrador" /></td>
		  								<td nowrap="nowrap">
		  								<html:select property="idCobrador" styleId="idCobrador" >		  									
		  								</html:select>
		  							</td>
					             		
					             	</tr>
					             	<tr>
					             	<td>
					             		&nbsp;
					             	</td>
					             	</tr>
					             	<tr>
					             	<td colspan="4"></td>
					             	<td width="20%" align="left" class="datos" nowrap="nowrap">Tipo Reporte</td>																				
						<td><select id="reporte">
							<option value="0">--Seleccione--</option>
   							<option value="1">Acciones</option>
   							<option value="2">Acciones Pendientes</option>   											   										   
 							</select>
						</td>
						<td width="10">
							<botonTag:boton action="Generar" id="btnAccionesCobranza" call="generarReporte();" proceso="3" name="Generar Reporte" />								
						</td>
						 	
						 	<td><botonTag:boton name="Limpiar" action="Limpiar" id="Limpiar" call="javascript:limpiar();"/></td>
					             	</tr>
						</table>
						</td>
					</tr>
					
					<tr>
					    </tr>
						
</table>
<div id="ventana1"></div>
<html:hidden property="fechaInicio" styleId="fechaInicio"/>
<html:hidden property="fechaFin" styleId="fechaFin"/>
<html:hidden property="administrador" styleId="administrador"/>
<html:hidden property="op" styleId="op"/>
<html:hidden property="subOp" styleId="subOp"/>

</html:form>
</div>
</body>
</html>
