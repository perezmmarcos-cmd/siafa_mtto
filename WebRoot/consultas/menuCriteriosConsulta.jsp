<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean"%>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<%
      response.setHeader("Cache-Control","no-cache");
      response.setHeader("Cache-Control","no-store");
      response.setHeader("Pragma","no-cache");
      response.setDateHeader ("Expires", 0);
%>

<html>
<head>

  <title><bean:message key="general.titulo"/></title>
  <link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
  <script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
  <link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
  <script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
  <script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
  <script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/dwr/interface/procesosActivos.js"></script>  
  <script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
  <script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
  <script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
  
  <meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
  <script type="text/javascript">
  
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
  
  
		function jsConsultarExportar(op){
			
			if (!jsRequeridoAlMenosUno("contrato,personaBean.rfc,personaBean.nombre,personaBean.paterno,personaBean.materno,cboTipoPlan,cboStatus,cboTipoCliente,fechaInicial,fechaFin",siafaForm)){
				alert('Debe ingresar al menos un criterio de busqueda');
				return;
			} 
			
			cobranza.getValidaFechaGenerica(document.getElementById("fechaInicial").value,document.getElementById("fechaFin").value,function(result){
				if(result != '') {
	                alert(result);
                } else {
                	document.getElementById("op").value = op;
					if (document.getElementById("op").value == "consultar") {
						mostrarMascara();
					} else if (document.getElementById("op").value == "generarArchivo") {
						document.getElementById("subOp").value = "CriterioConsulta";
					}
					siafaForm.submit();
                }
            });
		}
		
		function jsLimpiar(){
            document.getElementById("contrato").value = "";
            document.getElementById("personaBean.rfc").value = "";
            document.getElementById("personaBean.nombre").value = "";
            document.getElementById("personaBean.paterno").value = "";
            document.getElementById("personaBean.materno").value = "";
            document.getElementById("cboTipoPlan").value = "";
            document.getElementById("cboStatus").value = "";
            document.getElementById("cboTipoCliente").value = "";
            document.getElementById("fechaInicial").value = "";
            document.getElementById("fechaFin").value = "";
            document.getElementById("op").value="init";
            siafaForm.submit();
		}

  </script>
</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form  method="POST" action="/criteriosConsulta" >
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td class="TitPrinc"><CENTER><bean:message key="menuCriteriosConsulta.tituloprincipal"/></CENTER></td>
    </tr>
  	<tr>
		<td class="Estilo3" align="left">
			<logic:messagesPresent>
				<html:messages id="error">
					<bean:write name="error" />
				</html:messages>
			</logic:messagesPresent>
		</td>
	</tr>
	<tr>
		<td class="mensaje" align="left">
			<logic:messagesPresent message="true">
				<html:messages id="message" message="true">
					<bean:write name="message" />
				</html:messages>
			</logic:messagesPresent>
		</td>
	</tr>
  </table>
  <br>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td>
        <table width="100%"  border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="menuCriteriosConsulta.clienteAval"/> </td>
          </tr>
        </table>
      </td>
    </tr>
    <tr>
      <td>
        <table align="left" width="90%" border="0" cellspacing="0" cellpadding="0">
          <tr>
              <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.contrato"/></td>
                <td>
                      <nested:text name="siafaForm" property="contrato" styleId="contrato" styleClass="datosTxtEntrada" onkeypress="return KeyPressNum(0,0,this)" onblur="trimEspacios(this);"/>
                </td>
                <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.rfc"/></td>
                <td>
                      <nested:text name="siafaForm" property="personaBean.rfc" styleId="personaBean.rfc" onkeypress="keyPressStr2(1);"  onblur="trimEspacios(this);"  styleClass="datosTxtEntrada"/>
                </td>
                <td class="datos"><bean:message key="menuCriteriosConsulta.tpCliente"/></td>
            <td>
			    <nested:select name="siafaForm" property="cboTipoCliente" styleId="cboTipoCliente">
					<nested:optionsCollection label="descripcion" value="clave" property="tipoClienteLista" />
				</nested:select>
            </td>
              </tr>
              <tr>
                  <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.nombre"/></td>
                  <td>
                        <nested:text name="siafaForm" property="personaBean.nombre" styleId="personaBean.nombre" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" onblur="trimEspacios(this);"/>
                  </td>

                  <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.paterno"/></td>
                  <td>
                        <nested:text name="siafaForm" property="personaBean.paterno" styleId="personaBean.paterno" onkeypress="keyPressStr2(0)" onblur="trimEspacios(this);" styleClass="datosTxtEntrada" />
                  </td>
                  <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.materno"/></td>
                  <td>
                        <nested:text name="siafaForm" property="personaBean.materno" styleId="personaBean.materno" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" onblur="trimEspacios(this);"/>
                  </td>
         	  </tr>
        </table>
      </td>
    </tr>
    <tr><td><br/></td>
    </tr>
      <tr>
        <td>
        <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="menuCriteriosConsulta.tipostatus"/></td>
          </tr>
        </table>
      </td>
    </tr>
    <tr>
      <td>
        <table align="left" width="90%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.tipoPlan"/></td>
            <td>
              	<nested:select name="siafaForm" property="cboTipoPlan">
              		<html:option value="" key="seleccionar" />
					<nested:optionsCollection label="descripcion" value="clave" property="tipoPlanLista" />
				</nested:select>
            </td>
            <td width="10%" class="datos">
            	<bean:message key="menuCriteriosConsulta.status"/>
            </td>
            <td>
                <nested:select name="siafaForm" property="cboStatus">
                	<html:option value="" key="seleccionar" />
					<nested:optionsCollection label="descripcion" value="clave" property="tipoEstatusLista" />
				</nested:select>
            </td>
          </tr>
        </table>
      </td>
    </tr>
    <tr><td><br/></td>
    </tr>
      <tr>
        <td>
       		 <table width="100%" border="0" cellspacing="0" cellpadding="0">
	          <tr>
	            <td class="SubTit"><bean:message key="menuCriteriosConsulta.fechactiva"/></td>
    	      </tr>
        	</table>
	   </td>
    </tr>
    <tr>
      <td>
        <table align="left" width="90%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.fecIni"/></td>
            <td width="30%">
              <html:text name="siafaForm" property="fechaInicial" styleId="fechaInicial" readonly="true" styleClass="datosTxtEntrada" />
              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
                <script type="text/javascript">
                  Calendar.setup({
                  inputField     :    "fechaInicial",
                  ifFormat       :    "%d/%m/%Y",
                  button         :    "imgCalendario1"});
                </script>
            </td>
            <td width="10%" class="datos">
            	<bean:message key="menuCriteriosConsulta.fecFin"/>
            </td>
            <td width="30%">
              <html:text name="siafaForm" property="fechaFin"  styleId="fechaFin" readonly="true" styleClass="datosTxtEntrada" />
              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
                <script type="text/javascript">
                  Calendar.setup({
                  inputField     :    "fechaFin",
                  ifFormat       :    "%d/%m/%Y",
                  button         :    "imgCalendario2"});
                </script>
            </td>
          </tr>
        </table>
      </td>
      </tr>
      <tr>
        <td align="center">
			<a href="#" type="button" class="boton" id="btnBuscar" onclick="javascript:jsConsultarExportar('consultar')">Consultar</a>&nbsp;
            <a href="#" type="button" class="boton" id="btnLimpiar" onclick="javascript:jsLimpiar()" >Limpiar</a>
            
	        <botonTag:boton action="Exportar" id="btnRptGenerar" call="jsConsultarExportar('generarArchivo');" proceso="3" name="siafaForm" />
	        
        </td>
      </tr>
      <tr>
        <td class="datos" align="center">
          <table width="1200" align="center" border="0" cellspacing="0" cellpadding="0">
          <tr>
            
            <td width=100% class="datos" align="center">
            
                  <display:table  uid="criterioConsultaTabla" id="identificador"
		                  name="siafaForm.elementList" partialList="true" 
		                  size="${siafaForm.paginadorCriterios.maxRows}" 
						  pagesize="${siafaForm.paginadorCriterios.pageSize}" 
		                  class="EstiloFM" style="datosConFondo" 
		                  requestURI="/criteriosConsulta.do?op=consultar">
                  
					    <display:column title="Contrato" headerClass="hd11" style="text-align: center; Width:7%">
					   		<nested:write name="identificador" property="numeroContrato" />
					    </display:column>
					    <display:column title="Tipo" headerClass="hd11" style="text-align: center; Width:4%">
					   		<nested:write name="identificador" property="tipoPersona" />
					    </display:column>
					    <display:column title="Nombre de Cliente " headerClass="hd11" style="text-align: left; Width:17%">
					   		<nested:write name="identificador" property="nombreCliente" />
					    </display:column>
					    <display:column title="Fecha Activacion" headerClass="hd11" style="text-align: center; Width:6%">
					   		<nested:write name="identificador" property="fechaFormateada" />
					    </display:column>
					    
					    
					    <display:column title="Amortizacion" headerClass="hd11" style="text-align: center; Width:7%">
					    	<logic:notEqual name="identificador" property="estatus" value="CANCELADO">
					    		<logic:notEqual name="identificador" property="estatus" value="ANULADO">
							    	<html:link href="/siafa/consultas/Tabla.do?idProsOper=${identificador.idProsOper}&idOper=${identificador.id.idOper}" >
							    		amortizacion
							    	</html:link>
						    	</logic:notEqual>
					    	</logic:notEqual>
					  	 </display:column>
					  	<display:column title="Consulta" headerClass="hd11" style="text-align: center; Width:5%">
							    	<html:link href="/siafa/consultas/ConsultaD.do?idProsOper=${identificador.idProsOper}&idOper=${identificador.id.idOper}" >
							    		detalle
							    	</html:link>
					    </display:column>
					  	<display:column title="S. Pagos" headerClass="hd11" style="text-align: center; Width:5%">
					  		<logic:notEqual name="identificador" property="estatus" value="CANCELADO">
					    		<logic:notEqual name="identificador" property="estatus" value="ANULADO">
							    	<html:link href="/siafa/consultas/Simulador.do?idProsOper=${identificador.idProsOper}" >
							    		pagos
							    	</html:link>
						    	</logic:notEqual>
					    	</logic:notEqual>
					    </display:column>
					  	
					  	<display:column title="C. Cobros"  headerClass="hd11" style="text-align: center; Width:5%">
					  		<logic:notEqual name="identificador" property="estatus" value="CANCELADO">
					    		<logic:notEqual name="identificador" property="estatus" value="ANULADO">
							    	<html:link href="/siafa/consultas/ConsultaCobros.do?idProsOper=${identificador.idProsOper}" >
							    		cobros
							    	</html:link>
						    	</logic:notEqual>
					    	</logic:notEqual>
					    </display:column>
					    
					    <display:column title="SubEstatus" headerClass="hed11" style="text-align: center; Width:5%">
					   	<nested:write name="identificador" property="etapaActual" />
					    </display:column>
					    <display:column title="Estatus" headerClass="hed11" style="text-align: center; Width:5%">
					   	<nested:write name="identificador" property="estatus" />
					    </display:column>
					    <display:column title="Importe Financiado" headerClass="hd11" style="text-align: center; Width:6%">
					   	<nested:write name="identificador" property="financiadoFormateado" />
					    </display:column>
					    <display:column title="Saldo Insoluto" headerClass="hd11" style="text-align: center; Width:5%">
					   	<nested:write name="identificador" property="insolutoFormateado" />
					    </display:column>
					    <display:column title="Importe Impagado" headerClass="hd11" style="text-align: center; Width:5%" >
					   	<nested:write name="identificador" property="impagadoFormateado" />
					    </display:column>
					    <display:column title="Deuda Covid" headerClass="hd11" style="text-align: center; Width:5%" >
					   	<nested:write name="identificador" property="deudaCovid" />
					    </display:column>
					    <display:column title="Asesor" headerClass="hd11" style="text-align: center; Width:15%" >
					   	<nested:write name="identificador" property="asesor" />
					    </display:column>
					    <display:column  title="Oficina" headerClass="hd11" style="text-align: center; Width:7%" >
					   	<nested:write name="identificador" property="oficina" />
					    </display:column>
                  </display:table>
                </td>
              </tr>
            </table>
      </td>
      </tr>
  </table>
  <html:hidden name="siafaForm" property="op" styleId="op" />
  <html:hidden name="siafaForm" property="subOp" styleId="subOp" />
  <html:hidden property="idNivel1"/>
</html:form>
</div>
</body>
</html>	