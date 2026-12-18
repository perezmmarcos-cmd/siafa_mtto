<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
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
<title>:: FINANMADRID :: Apertura</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css"/>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />

<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/vehiculos.js'></script>



<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

	function jsCdByEdo(option)
  	{
		if(option.value == "" || option.value == "-1")
  			return;
  		catalogos.mkCiudad(option.value, function(dwrs){fillClaveDescripcionSelect(dwrs,'cboCiudad');});
  	}
  	
  	function jsMarcaByYear(option)
  	{
		if(option.value == "" || option.value == "-1")
  			return;
  		if(frmDatosVeh.cboRamo.value  == "" || frmDatosVeh.cboRamo.value  == "-1")
  			return;
  		vehiculos.mkCboTpVehiculo(frmDatosVeh.cboRamo.value, function(dwrs)
  		{
  			fillClaveDescripcionSelect(dwrs,'cboTipoVehiculo');
  		});  		
  		var marca= document.getElementById('cveMarcaGuardada').value;
  		vehiculos.mkMarcasAP(frmDatosVeh.cboRamo.value, option.value,marca, function(dwrs)
  		{
  			fillClaveDescripcionSelect(dwrs,'cboMarca');
  			dwr.util.removeAllOptions('cboModelo');
  		});
  	}
  	
  	function jsModelsByMarca(option)
  	{
		if(option.value == "" || frmDatosVeh.cboRamo.value == "" || 
			frmDatosVeh.cboRamo.value == "-1" || frmDatosVeh.cboAnio.value == "" || frmDatosVeh.cboAnio.value == "-1" )
  			return;
		
		var broker =1;
		
		if (document.getElementById('radBrokerMur').checked) {
			broker = 4;
		}
		if (document.getElementById('radBrokerLor').checked) {
			broker = 2;
		}
		/*
		if (document.getElementById('radBrokerMap').checked) {
			broker = 1;
		}
		*/
		
		//var broker = true; //PARA BROKER LORANT
  		vehiculos.mkModels(frmDatosVeh.cboAnio.value, frmDatosVeh.cboRamo.value, option.value,broker,function(dwrs)
  		{
  			fillClaveDescripcionSelect(dwrs,'cboModelo');
  		});
  	}

  	function jsYearByRamo(option)
  	{
		if(option.value == "" || option.value == "-1")
  			return;
  		var usado = 0;
  		for(i=0;i<frmDatosVeh.radUsado.length;i++)
  		{
  			if(frmDatosVeh.radUsado[i].checked)
  			{
  				usado = frmDatosVeh.radUsado[i].value;
  			}	
  		}
  		if(usado == 0)
  			return;

  		if(frmDatosVeh.tipoPersona.value != 1 && frmDatosVeh.tipoPersona.value != 2)
  			return;
  		vehiculos.mkYears(frmDatosVeh.tipoPersona.value, option.value, usado,function(dwrs)
  		{
  			fillClaveDescripcionSelect(dwrs,'cboAnio');
  			dwr.util.removeAllOptions('cboMarca');
  			dwr.util.removeAllOptions('cboModelo');
  		});
  	}  	
  	

var open = false;

function jsGuardar() {
  if (jsValidarRequeridos("cboRamo, cboAnio,  cboMarca, cboModelo, cboEstado, cboCiudad", frmDatosVeh))
  { 	  
    if (frmDatosVeh.hdusado.value == 'S')
    {
      if (!jsValidarRequeridos("txtFechaFact", document.frmDatosVeh))
      {     
      	alert(3); 
        return;
      }
    }
    frmDatosVeh.op.value='Alta';
    fnMensajeProcesandoNew('<%=request.getContextPath()%>');
    frmDatosVeh.submit();
  }
}

function choosefmCombo() {
  frmDatosVeh.op.value='';
  fnMensajeProcesandoNew('<%=request.getContextPath()%>');
  frmDatosVeh.submit();
}

function changeDivUsed() 
{
	if(document.frmDatosVeh.cboRamo.options.length > 0)
    	document.frmDatosVeh.cboRamo[0].selected = true;
    if(document.frmDatosVeh.cboAnio.options.length > 0)
    	document.frmDatosVeh.cboAnio[0].selected = true;
  	if(frmDatosVeh.radUsado[0].checked)
  	{
	    document.frmDatosVeh.txtFechaFact.value = '';
	    document.getElementById('tbFactura').style.display='none';
	    frmDatosVeh.hdusado.value = 'N';
  	} else {
	    document.getElementById('tbFactura').style.display='block';
	    frmDatosVeh.hdusado.value = 'S';
  	}
	dwr.util.removeAllOptions('cboTipoVehiculo');	
	dwr.util.removeAllOptions('cboModelo');
	dwr.util.removeAllOptions('cboAnio');
	dwr.util.removeAllOptions('cboMarca');
	dwr.util.removeAllOptions('cboModelo');
}

function verificaUsed() {
  frmDatosVeh.radUsado[1].checked = false;
  frmDatosVeh.radUsado[0].checked = false;
  if(frmDatosVeh.hdusado.value == 'S'){
    frmDatosVeh.radUsado[1].checked = true;
    document.getElementById('tbFactura').style.display='block';
  } else {
    frmDatosVeh.radUsado[0].checked = true;
    document.getElementById('tbFactura').style.display='none';
  }
  var habilita = document.getElementById('habilitaUsadosPM');
  if(habilita.value==""){
	  if(frmDatosVeh.tipoPersona.value == '2'){
	   document.getElementById('tbUsado').style.display='none'; 
	   document.getElementById('tbFactura').style.display='none';
	 }	  
  }
}


function validaFechaActual(txtFec){
  var inicio=txtFec.value.substring(6,10)
    +"/"+txtFec.value.substring(3,5)
    +"/"+txtFec.value.substring(0,2)
  var dFechaHoy = new Date();
  var dFecha = new Date(inicio);
  if(dFecha > dFechaHoy) {
    alert("No puede ingresar una fecha mayor a la de hoy");
    txtFec.value="";
  }
}
function jsMuestraUSo(check){	
	frmDatosVeh.cboRamo.value = 0; 
	
	dwr.util.removeAllOptions('cboTipoVehiculo');	
	dwr.util.removeAllOptions('cboModelo');
	dwr.util.removeAllOptions('cboAnio');
	dwr.util.removeAllOptions('cboMarca');
	dwr.util.removeAllOptions('cboModelo');
	dwr.util.removeAllOptions('cboUsoVehiculo');
}
function jsCargaUso(tipoVehiculo) {

	var tipo = tipoVehiculo.value;
 	//alert(frmDatosVeh.radBroker[0].value);
		var broker =1;
		if (document.getElementById('radBrokerMur').checked) {
			broker = 4;
		}
		if (document.getElementById('radBrokerLor').checked) {
			broker = 2;
		}
		/*
		if (document.getElementById('radBrokerMap').checked) {
			broker = 1;
		}
		*/
	//var broker = 2; // PARA BROKER LORANT
	vehiculos.mkUso(tipo,broker,  function(dwrs) {
		fillClaveDescripcionSelect(dwrs, 'cboUsoVehiculo');
	});

}

</script>

<STYLE type="text/css">
  A:link {COLOR: red; TEXT-DECORATION: none}
  A:visited {COLOR: red; TEXT-DECORATION: none}
  A:active {TEXT-DECORATION: none}
  A:hover {COLOR: blue; TEXT-DECORATION: underline}
.Estilo3 {color: #FF0000}
</STYLE>

</head>
<body leftmargin="0" marginwidth="" class="GridItem" onLoad="verificaUsed();" onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/DatosVehiculo">
  <table align="center" width="95%" >
    <tr class="pestana" align="center">
      <td width="100%">
        <table width="100%">
          <tr>
            <td colspan="4" align="center" class="TitPrinc">Apertura de Cr&eacute;ditos</td>
          </tr>
        </table>
      </td>
    </tr>
    <tr>
      <td>        
        <%@include file="../menu.jsp"%>    
      </td>
    </tr>
    <tr>
      <td width="100%">
        <table width="95%" border="0" align="center" cellpadding="0" cellspacing="0">
          <tr>
            <td>
              <table width="95%" border="0" cellpadding="0" cellspacing="0" align="center">
                <tr>
                  <td  colspan="3">
                    <table width="100%" border="0" cellpadding="0" cellspacing="0">
                      <tr class="etiquetaprinc">
                        <td colspan="5" class="SubTit">Vehículo<span class="Estilo3"> *</span></td>
                      </tr>
	                  <tr>
	                        <td colspan="5">
		                        <table width="35%" border="0">
	                            <tr>
		                            <td class="datos" width="10%%">Murguia <html:radio  property="radBroker" styleId="radBrokerMur" value="4" onclick="jsMuestraUSo(this)" /></td>
		                            <td class="datos" width="10%%">Lorant<html:radio  property="radBroker" styleId="radBrokerLor" value="2" onclick="jsMuestraUSo(this)" /></td>
		                            <!-- <td class="datos" width="10%">Mapfre<html:radio property="radBroker" styleId="radBrokerMap" value="1" onclick="jsMuestraUSo(this)"/> -->
	                            </tr>
	                            </table>		                       	
	                       	</td>
	                  </tr>  
                      <tr class="etiquetaprinc">
                        <td colspan="5" height="28">
                          <table>
                            <tr>
                              <td>					  
							      Nuevo
							      <html:radio property="radUsado" styleId="radUsado" value="N" onclick="changeDivUsed()"/>                           						        
                              </td>
                              <td id="tbUsado" style="display:block;">
							      Seminuevo
							      <html:radio property="radUsado" styleId="radUsado" value="S" onclick="changeDivUsed()"/>
						      </td>  
                            </tr>
                          </table>
						</td>
                      </tr>
                      <tr>
                        <td width="110" height="28" class="datos">Ramo<br></td>
                        <td>
                          <html:select property="cboRamo" styleId="cboRamo" onchange="jsYearByRamo(this)" styleClass="etiquetaprinc" style="Width:250px;;">
                            <html:option key="msg.seleccione" value="0"></html:option>
						    <html:optionsCollection property="listaRamo" label="descripcion" value="clave"/>  	
						  </html:select>
                        </td>
                        <td>&nbsp;</td>
                        <td class="datos">A&ntilde;o</td>
                        <td>
                          <html:select property="cboAnio" styleId="cboAnio" onchange="jsMarcaByYear(this)" styleClass="etiquetaprinc" style="Width:100px;;">
							<html:optionsCollection property="listaAnio" label="descripcion" value="clave"/> 	
						  </html:select>
                        </td>
                      </tr>
                      <tr class="etiquetaprinc">
                        <td height="28" class="datos">Tipo Veh&iacute;culo<br></td>
                        <td>
                          <html:select property="cboTipoVehiculo" styleId="cboTipoVehiculo"  onchange="jsCargaUso(this)" styleClass="etiquetaprinc" style="Width:250px;;">
							<html:optionsCollection property="listaTipoVehiculo" label="descripcion" value="clave"/> 		
						  </html:select>
                        </td>
                        <td>&nbsp;</td>
                        <td class="datos">Uso Veh&iacute;culo<br></td>
                        <td>
                          <html:select property="cboUsoVehiculo" styleId="cboUsoVehiculo" styleClass="etiquetaprinc" style="Width:250px;;">                          	
							<html:optionsCollection property="listaUsoVehiculo" label="descripcion" value="clave"/> 		
						  </html:select>
                        </td>
                      </tr>
                      <tr class="etiquetaprinc">
                        <td height="28" class="datos">Marca<br></td>
                        <td>
                          <html:select property="cboMarca" styleId="cboMarca" onchange="jsModelsByMarca(this)" styleClass="etiquetaprinc" style="Width:250px;;">
                            <html:option key="seleccionar" value="0"></html:option>
						    <html:optionsCollection property="listaMarca" label="descripcion" value="clave"/> 				
						  </html:select>
                        </td>
                        <td>&nbsp;</td>
                        <td class="datos">Modelo</td>
                        <td>
                          <html:select property="cboModelo" styleId="cboModelo" onchange="" styleClass="etiquetaprinc" style="Width:250px;;">
							<html:optionsCollection property="listaModelo" label="descripcion" value="clave"/> 			
						  </html:select>
                        </td>
                      </tr>
                      <tr class="etiquetaprinc">
                        <td colspan="5" class="SubTit">Datos de Contratante<span class="Estilo3"> *</span></td>
                      </tr>
                      <tr class="etiquetaprinc">
                        <td height="30" class="datos">Estado<br></td>
                        <td>
                          <html:select property="cboEstado" styleId="cboEstado" onchange="jsCdByEdo(this)" styleClass="etiquetaprinc" style="Width:250px;;">
                            <html:option key="seleccionar" value="0"></html:option>
							<html:optionsCollection property="listaEstado" label="descripcion" value="clave"/> 					
						  </html:select>
                        </td>
                        <td>&nbsp;</td>
                        <td class="datos">Delegación o Municipio</td>
                        <td>
                          <html:select property="cboCiudad" styleId="cboCiudad" onchange="" styleClass="etiquetaprinc" style="Width:250px;;">                            
							<html:optionsCollection property="listaCiudad" label="descripcion" value="clave"/> 					
						  </html:select> 
                        </td>
                      </tr> 
                    </table>
                    <table width="100%" border="0" cellpadding="0" cellspacing="0" id="tbFactura" style="display:none;">
                      <tr class="etiquetaprinc">
                        <td colspan="2">&nbsp;<br></td>
                      </tr>
                      <tr class="etiquetaprinc">
                        <td colspan="2" class="trHeader">Datos&nbsp;de&nbsp;la&nbsp;Cotizaci&oacute;n<br></td>
                      </tr>
                      <tr class="etiquetaprinc">
                        <td width = "110" height="30">Fecha Factura Original<br><br></td>
                        
                    </tr>
                      
                    <tr>  
                    <td width="20%" align="left">
					<html:text name="frmDatosVeh" property="txtFechaFact" styleId="txtFechaFact" readonly="true" styleClass="datosTxtEntrada" size="15" onblur="validaFechaActual(document.frmDatosVeh.txtFechaFact);" />
					<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario0" border="0"/>             
						<script type="text/javascript">
						  Calendar.setup({
						  inputField     :    "txtFechaFact",
						  ifFormat       :    "%d/%m/%Y",
						  button         :    "imgCalendario0"});
						</script>
					</td>
                    </tr> 
                      
                    </table> 
                  </td>
                </tr>
              </table>             
            </td>
          </tr>
          <tr class="pestana" height="40">
            <td  colspan="6" align="center"><%=(String) session.getAttribute("msg")%></td>
          </tr>          
          <tr>
            <td>
              <table width="95%" height="54">
                <tr>
                  <td width="80%">&nbsp;</td>
                  <td width="20%">&nbsp;
                    <botonTag:imageLink img="save.png"    action="GUARDAR DATOS" id="GUARDAR DATOS" call="JavaScript:jsGuardar();" page="pgDatos_Vehiculo" key="btnGuardar_DatosVehiculo"  />
                    <!-- Botón Guardar  -->
                  </td>
                </tr>               
              </table>
            </td>
          </tr>          
        </table>
      </td>
    </tr>
  </table>
  <html:hidden property="hdsession"/>
  <html:hidden property="op"/>
  <html:hidden property="hdidvehiculo"/>
  <html:hidden property="hdfeccmb"/>
  <html:hidden property="hdusado"/>
  <html:hidden property="tipoPersona"/>
  <html:hidden property="habilitaUsadosPM" styleId="habilitaUsadosPM"/>
  <html:hidden property="cveMarcaGuardada" styleId="cveMarcaGuardada"/>
</html:form>
</body>
</html>
