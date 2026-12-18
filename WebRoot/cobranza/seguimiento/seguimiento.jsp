<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

var cont=0;
		function jsDeshabilita()
		{	
			if(document.frmSegCobra.pendientes.checked  == true && frmSegCobra.txtFecha.value != ""){
				cont=1;
			}
			else{
				cont=0;
				return false;
			}
		}
	    function jsDeshabilita2(){
	    		if(document.frmSegCobra.pendientes.checked  == true && frmSegCobra.txtFecha.value != "" ){
	    			  alert("Solo ingresa datos para Fecha Gestion o Gestiones Pendientes")
	    			  frmSegCobra.txtFecha.value="";
	    			   for (i=0; i < frmSegCobra.elements.length; i++)
					  {
				      document.frmSegCobra.elements[i].checked = 0;
				      }
	    		}
	    }
		function limpiaCombos(){
				var i;
	  			var indice = frmSegCobra.cboCartera.selectedIndex;
      					if(indice==0)
							{
								borraCombos=false; 
								for(i=1;i<frmSegCobra.txtCobra.options.length; i++)
							        {
							            frmSegCobra.txtCobra.options.remove(i);
							        }
								for(i=1;i<frmSegCobra.txtCobra.options.length; i++)
							        {
							            frmSegCobra.txtCobra.options.remove(i);
							        }
								for(i=1;i<frmSegCobra.txtCobra.options.length; i++)
							        {
							            frmSegCobra.txtCobra.options.remove(i);
							        }
								 frmSegCobra.txtCobra.options.remove(1);
							}
	}
	function limpiaCombosSubmit(){

				frmSegCobra.cboCartera.options[0].selected = true
				var i;
	  			var indice = frmSegCobra.cboCartera.selectedIndex;
      							for(i=1;i<frmSegCobra.txtCobra.options.length; i++)
							        {
							            frmSegCobra.txtCobra.options.remove(i); 
							        }
								for(i=1;i<frmSegCobra.txtCobra.options.length; i++)
							        {
							            frmSegCobra.txtCobra.options.remove(i); 
							        }
								for(i=1;i<frmSegCobra.txtCobra.options.length; i++)
							        {
							            frmSegCobra.txtCobra.options.remove(i); 
							        }
								 frmSegCobra.txtCobra.options.remove(1);
	}
	function limpiaCombos2(){
				var i;
	  			var indice = frmSegCobra.txtCobra.selectedIndex;
     					if(indice==0)
							{
								borraCombos=false; 
								for(i=1;i<frmSegCobra.txtCobraLt.options.length; i++)
							        {
							            frmSegCobra.txtCobraLt.options.remove(i);
							        }
								for(i=1;i<frmSegCobra.txtCobraLt.options.length; i++)
							        {
							            frmSegCobra.txtCobraLt.options.remove(i);
							        }
								for(i=1;i<frmSegCobra.txtCobraLt.options.length; i++)
							        {
									    frmSegCobra.txtCobraLt.options.remove(i);
							        }
								for(i=1;i<frmSegCobra.txtCobraLt.options.length; i++)
							        {
									    frmSegCobra.txtCobraLt.options.remove(i);
							        }
								    frmSegCobra.txtCobraLt.options.remove(1);
							}
	}
	function limpiaCombosSubmit2(){
				var i;
	  			var indice = frmSegCobra.txtCobra.selectedIndex;
  								for(i=1;i<frmSegCobra.txtCobraLt.options.length; i++)
							        {
							            frmSegCobra.txtCobraLt.options.remove(i);
							        }
								for(i=1;i<frmSegCobra.txtCobraLt.options.length; i++)
							        {
							            frmSegCobra.txtCobraLt.options.remove(i);
							        }
								for(i=1;i<frmSegCobra.txtCobraLt.options.length; i++)
							        {
									    frmSegCobra.txtCobraLt.options.remove(i);
							        }
								for(i=1;i<frmSegCobra.txtCobraLt.options.length; i++)
							        {
									    frmSegCobra.txtCobraLt.options.remove(i);
							        }
								    frmSegCobra.txtCobraLt.options.remove(1);
	}
				
	function borrarDependenciaCombo(){
				var i;
	  			var indice = frmSegCobra.cboCartera.selectedIndex;
  								for(i=1;i<frmSegCobra.txtCobraLt.options.length; i++)
							        {
							            frmSegCobra.txtCobraLt.options.remove(i);
							        }
								for(i=1;i<frmSegCobra.txtCobraLt.options.length; i++)
							        {
							            frmSegCobra.txtCobraLt.options.remove(i);
							        }
								for(i=1;i<frmSegCobra.txtCobraLt.options.length; i++)
							        {
									    frmSegCobra.txtCobraLt.options.remove(i);
							        }
								for(i=1;i<frmSegCobra.txtCobraLt.options.length; i++)
							        {
									    frmSegCobra.txtCobraLt.options.remove(i);
							        }
								    frmSegCobra.txtCobraLt.options.remove(1);
	}
	
	function jsOperData(id)
	{
		frmSegCobra.idOper.value = id;
		frmSegCobra.tipoCartera.checked = document.getElementById("tipoCartera").checked;
		document.getElementById("tipoCarteraId").value=document.getElementById("tipoCartera").checked;
		jsSubmit("dataOper");
	}
	/**
	*/ 
	function jsSubmit(op){
		if('srchOperas' == op){
			if(frmSegCobra.cboCartera.options[0].selected == false ||
						frmSegCobra.txtContrato.value != ""  || frmSegCobra.txtCliente.value != "" || 
							frmSegCobra.txtPaterno.value != "" || frmSegCobra.txtMaterno.value != ""
			){
				document.getElementById("tipoCarteraId").value=document.getElementById("tipoCartera").checked;
			  	frmSegCobra.op.value = op;
			  	mostrarMascara();
			  	frmSegCobra.submit();
			}else{
				alert("Para consultar necesitas seleccionar una cartera...");
			}
		}
		
		if('buscaLlamada' == op || 'dataOper' == op ){
				document.getElementById("tipoCarteraId").value=document.getElementById("tipoCartera").checked;
			  	frmSegCobra.op.value = op;
			  	mostrarMascara();
			  	frmSegCobra.submit();
		}

	}
	
	
	function jsVerDetalle()
	{
// 	  	frmSegCobra.idOper.value = frmSegCobra.idOperLlamada.value;
		if(frmSegCobra.idOperLlamada.value!=""){
			frmSegCobra.idOper.value = frmSegCobra.idOperLlamada.value;
			frmSegCobra.tipoCartera.checked = document.getElementById("tipoCartera").checked;
			document.getElementById("tipoCarteraId").value=document.getElementById("tipoCartera").checked;
			
		}
		jsSubmit("buscaLlamada");
// 		else{
// 			alert("no hay idoper");
// 			jsSubmit("buscaLlamada");
// 		}
	}
	
	function jsClean()
	{
		frmSegCobra.txtContrato.value = "";
		frmSegCobra.txtCliente.value = "";
		frmSegCobra.txtPaterno.value = "";
		frmSegCobra.txtMaterno.value = "";
		frmSegCobra.txtCobra.value = "";
		frmSegCobra.txtFecha.value = "";
		for (i=0; i < frmSegCobra.elements.length; i++)
		  {
	      document.frmSegCobra.elements[i].checked = 0;
	      }
	}
	
	function jsCartera(idCartera)
	{
		if(idCartera == "")
			return;
		dwr.util.removeAllOptions(frmSegCobra.txtCobra);
		mostrarMascara();
		cobranza.getEmpsCarte(idCartera,function(data){
			iniciaMascara();
			if (data != null && typeof data == 'object')
			{	
				dwr.util.addOptions(frmSegCobra.txtCobra, data, function(dwrs){
				  	var anOption = document.createElement("OPTION") 
					anOption.text = dwrs.nombre; 
					anOption.value = dwrs.valor;
					frmSegCobra.txtCobra.options.add(anOption);
				});
			}
		});
	}

 		function jsCobrasEmp(id, idCobra){
		
			var cboCobra;
			cboCobra = frmSegCobra.txtCobraLt;
			dwr.util.removeAllOptions(cboCobra);
			if(id == "")
				return;
			mostrarMascara();
			cobranza.getCobraEmp(id,function(data){
				iniciaMascara();
				jsFitCombo(cboCobra,data);
				if(idCobra != "")
					cboCobra.value = idCobra;
			});
	
	}


	function jsFitCombo(cbo,data){
		if (data != null && typeof data == 'object')
			{	
				dwr.util.addOptions(cbo, data, function(dwrs){
				  	var anOption = document.createElement("OPTION") 
					anOption.text = dwrs.nombre; 
					anOption.value = dwrs.valor;
					cbo.options.add(anOption);
				});
			}
	}
	
	
	/*function initCheck(){	
		document.getElementById("tipoCartera").checked = true;
	}*/
</script>
<title><bean:message key="titulo.cobranza" /></title>
</head>
<body onload="limpiaCombos(); limpiaCombos2(); limpiaCombosSubmit(); limpiaCombosSubmit2(); iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
	<html:form method="POST" action="SegCobra">
		<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
		    <tr>
		      <td class="TitPrinc" align="center"><bean:message key="titulo.segCobranza" /></td>
		  	</tr>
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
		  					<td class="datos"><bean:message key="cobranza.cartera" /></td>
		  					<td>
		  						<html:select property="cboCartera" onchange="limpiaCombos();borrarDependenciaCombo();jsCartera(this.value,'')">
		  							<html:option key="msg.seleccione" value="" />
		  							<html:optionsCollection property="lstCartes" label="nombre" value="valor"/>
		  						</html:select>
		  					</td>
		  					<td class="datos"><bean:message key="cobranza.empresa" /></td>
		  					<td>
		  						<html:select property="txtCobra" onchange="limpiaCombos2();jsCobrasEmp(this.value,'lt')">
		  							<html:option key="msg.seleccione" value="" />
		  							<html:optionsCollection property="lstCobras" label="nombre" value="valor"/>
		  						</html:select>
		  					</td>
		  					<td class="datos"><bean:message key="cobranza.cobrador" /></td>
		  					<td>
		  						<html:select property="txtCobraLt" >
		  							<html:option key="msg.seleccione" value="" />
		  							<html:optionsCollection property="lstCobrador" label="nombre" value="valor"/>
		  						</html:select>
		  					</td>
		  					
		  					<td class="datos"><bean:message key="segCobra.fGestion" /></td>
		  					<td width="135">
				              <html:text property="txtFecha" styleId="idFecha" size="13" readonly="false" styleClass="datosTxtEntrada" onchange="jsDeshabilita2();"/>&nbsp;
				              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario" border="0"/>              
				                <script type="text/javascript">
				                  Calendar.setup({
				                  inputField : "idFecha",
				                  ifFormat   : "%d/%m/%Y",
				                  button     : "imgCalendario"});
				                </script>
				            </td> 
		  				</tr>
		  			</table>
		  			<table>
		  			<tr>
		  					<td class="datos">
					           	<bean:message key="segCobra.pendiente"/>
	                            <html:checkbox name="frmSegCobra" property="pendientes" value="true" onclick="jsDeshabilita2();" />
		  					</td>
		  					<td>
		  					   	Cartera Activa
	                            <html:checkbox name="frmSegCobra" property="tipoCartera" styleId="tipoCartera"/>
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
		  			<table border="0">
		  				<tr>
		  					<td>
	  							<html:button property="btnSearch" styleClass="boton"  onclick="jsSubmit('srchOperas')">
									<bean:message key="boton.consultar"/>	
								</html:button>
		  					</td>
		  					<td>
	  							<html:button property="btnPend" styleClass="boton" onclick="jsClean()">
									<bean:message key="boton.limpiar"/>	
								</html:button>
		  					</td>
		  					 <td> 
			 		  			<table border="0"> 
			 		  				<tr> 
	 		  					<td width="156px"> 
	 	  							<html:button property="btnSearch" style="Width:155px; " styleClass="boton"  onclick="jsVerDetalle();">
	 	  							Contrato en llamada 
	 								</html:button> 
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
			    	<display:table  uid="grdSeguimiento" 
			    		name="frmSegCobra.seguimientoList" 
			    		id="seguimiento"
			    		pagesize="10" 
			    		partialList="true"  
						size="${frmSegCobra.attPagSeguimiento.maxRows}" 
			    		class="EstiloFM" style="datosConFondo" style="Width:1100px; text-align: center;"
			    		requestURI="SegCobra.do">
			       		<display:column  headerClass="hd8" style="Width:100px; text-align: center;" titleKey="contratoLabel">
			       			<a href="javaScript:jsOperData('${seguimiento.id.idOper}')" >
			       				${seguimiento.numeroContrato}
			       			</a>
			       		</display:column>
				  		<display:column  headerClass="text-align: center" style="Width:500px; text-align: left;" titleKey="consultaComisiones.nombre" >
				  			<a href="javaScript:jsOperData('${seguimiento.id.idOper}')" >
					  			${seguimiento.nombre}&nbsp;
					  			${seguimiento.paterno}&nbsp;
					  			${seguimiento.materno}
					  		</a>
				  		</display:column>
				  		<display:column headerClass="hd1" style="Width:300px; text-align: center;" titleKey="cobranza.cartera">
				  			<a href="javaScript:jsOperData('${seguimiento.id.idOper}')" >
				  				${seguimiento.nombreCartera}
				  			</a>	
				  		</display:column>
				  		<display:column headerClass="hd1" style="Width:300px; text-align: center;" title="Siguente Gestion" >
				  			<a href="javaScript:jsOperData('${seguimiento.id.idOper}')" >
				  				<nested:write name="seguimiento" property="nextGestion" formatKey="formato.fechas"/>
				  			</a>
				  		</display:column>
				  		<display:column headerClass="hd1" style="Width:300px; text-align: center;" title="Ultima Gestion"  >
				  			<a href="javaScript:jsOperData('${seguimiento.id.idOper}')" >
				  				<nested:write name="seguimiento" property="lastGestion" formatKey="formato.fechas"/>
				  			</a>
				  		</display:column>
				  		<display:column headerClass="hd1" style="Width:300px; text-align: left;" titleKey="amortizacion.fechaMovto" >
				  			<a href="javaScript:jsOperData('${seguimiento.id.idOper}')" >
				  				<nested:write name="seguimiento" property="fechaMovto" formatKey="formato.fechas"/> 
				  			</a>
				  		</display:column>
				  		<display:column headerClass="hd1" style="Width:300px; text-align: right;" titleKey="pagosman.impagado" >
				  			<a href="javaScript:jsOperData('${seguimiento.id.idOper}')" >
				  				<nested:write name="seguimiento" property="saldosImpagados" format="$###,##0.00" />
				  			</a>
				  		</display:column>
				  		<display:column headerClass="hd1" style="Width:300px; text-align: center;" title="Cobrador" >
				  			<a href="javaScript:jsOperData('${seguimiento.id.idOper}')" >
				  				${seguimiento.usuarioCobrador}
				  			</a>
				  		</display:column>
			      	</display:table>
		  		</td>
		  	</tr>
  		</table>
  		<html:hidden property="op"/>
  		<html:hidden property="idOper"/>
  		<html:hidden property="idOperLlamada" styleId="idOperLlamada"/>		
  		<html:hidden property="tipoCartera"  property="tipoCartera" styleId="tipoCarteraId"/>
  		<html:hidden property="idLlamada"  styleId="idLlamada"/>
	</html:form>
</div>
</body>
</html>