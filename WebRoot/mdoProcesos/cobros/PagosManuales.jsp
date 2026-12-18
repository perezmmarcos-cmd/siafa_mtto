<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

<script type="text/javascript">
var today = new Date();

function doCompareDate(dateIni) {
	//var dateInitial = document.getElementById('myID');
	var DateHoy=new Date();	
	var dateInitial = dateIni.value;
	var day = Number(dateIni.substring(0,2));
	var month = Number(dateIni.substring(3,5));
	var year = Number(dateIni.substring(6,10));
	DateHoy.setFullYear(year,month-1,day);
	
	if (DateHoy>dateInitial) {
		alert('La fecha de pago no puede ser mayo a la fecha actual');
		return false;
	}
	else {
	  alert('La fecha de pago no puede ser mayo a la fecha actual');
	  return true;}
}

</script>



<script>

function jsSubmit(op){
	if(op == "Masiva"){
		if(document.getElementById("archivoCobros").value == ""){
			alert("No se ha seleccionado el archivo de carga");
			return;
		}
	}
	
  frmPagosManuales.op.value = op;
  fnMensajeProcesandoNew('<%=request.getContextPath()%>');
  frmPagosManuales.submit();
}

function jsBorraDato(hdmodif){
  frmPagosManuales.op.value = 'Cargar';
  frmPagosManuales.hdmodif.value = hdmodif;
  fnMensajeProcesandoNew('<%=request.getContextPath()%>');
  frmPagosManuales.submit();
}

function jsValidaCampos(){
  var texto = 'Verifique los Siguientes Datos:';
  
  if (document.frmPagosManuales.cboBancos.selectedIndex==0)
    { texto = texto+'\nBanco';}
    
  if (document.frmPagosManuales.txtFechaPago.value=='')
    {texto = texto+'\nFecha de Pago';}
    
  if (frmPagosManuales.txtImporte.value=='')
    {texto = texto+'\nImporte';}
    
  if (frmPagosManuales.txtContrato.value=='')
    {texto = texto+'\nContrato';}
    
  if (document.frmPagosManuales.cboAbono.selectedIndex==0)
    {texto = texto+'\nAbono';}
  
  if (texto=='Verifique los Siguientes Datos:')
    {jsSubmit('Registrar');}
  else {alert(texto);}
  
}


//Hide status bar msg II script- by javascriptkit.com
//Visit JavaScript Kit (http://javascriptkit.com) for script
//Credit must stay intact for use

function hidestatus(){
	window.status=''
	return true
}

if (document.layers)
document.captureEvents(Event.MOUSEOVER | Event.MOUSEOUT)

document.onmouseover=hidestatus
document.onmouseout=hidestatus

function jsVer(idOper)
{
	window.open("<%=request.getContextPath()%>/mdoProcesos/cobros/CalculaMoratorios.do?idOper="+idOper,"","menubar=NO,status=yes,resizable=YES,toolbar=YES,location=NO");
}

function jsVerAmortiza(idOper)
{
	window.open("<%=request.getContextPath()%>/consultas/Tabla.do?idOper="+idOper,"","menubar=NO,status=yes,resizable=YES,toolbar=YES,location=NO");
}


function jsLimpiar(){
	document.getElementById("archivoCobros").value="";
	document.getElementById("op").value="";
	mostrarMascara();
	document.forms[0].submit();

}


function jsMuestraError(idCargaArchivo, nombreArchivo){
	var url = "<%=request.getContextPath()%>/consultaErroresCargaArchivos.do?";
		url += "op=Listar";
        url += "&idCargaArchivo=" + idCargaArchivo;
        url +="&nombreArchivoEntrada=" + nombreArchivo;
  	window.open(url,"", "menubar=NO,resizable=NO,toolbar=NO,location=NO,width=1000,height=900");
	
}


  function jsBotonMasiva(){
	var elemDisplayCobros = document.getElementById('hideDisplayCobros');
	var elemDisplayCobros2 = document.getElementById('hideDisplayCobros_dos');
	elemDisplayCobros.style.display="block";
	elemDisplayCobros2.style.display="block";
  }


</script>
</head>
<body>
<html:form method="POST" action="/procesos/cobros/PagosManuales" enctype="multipart/form-data">
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    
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
    
    
    <tr>
      <td>
        <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td  align="center" class="TitPrinc"><bean:message key="pagosman.tituloprincipal"/></td>
          </tr>
        </table>
      </td>      
    </tr>
    <tr>
      <td>
        <table width="70%" align="center" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td width="10%" class="datos"><bean:message key="pagosman.banco"/></td>
            <td></td>
            <td>
              <html:select property="cboBancos" style="Width:170px;" >
                <html:optionsCollection property="lstBancos" label="nombre" value="valor"/>
              </html:select>
            </td> 
            <td width="2%"></td>
            <td width="15%" class="datos"><bean:message key="pagosman.fecha_pago"/></td>
            <td width="1%"></td>
            <td width="30%">
              <html:text property="txtFechaPago" styleId="idFechaPago" size="13" readonly="true" styleClass="datosTxtEntrada"/>&nbsp;
              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario" border="0"/>              
                <script type="text/javascript">
                  Calendar.setup({
                  inputField : "idFechaPago",
                  ifFormat   : "%d/%m/%Y",
                  button     :  "imgCalendario"});
                </script>
            </td> 
            <td  width="10%" class="datos" align="left" ><bean:message key="pagosman.importe"/></td>
            <td width="70"><html:text property="txtImporte" size="20" styleClass="datosTxtEntrada"/></td>                       
          </tr>  
          <tr>
            <td width="50" class="datos" align="left" ><bean:message key="pagosman.contrato"/></td>
            <td width="1%"></td>
            <td width="100"><html:text property="txtContrato" maxlength="14" size="20" styleClass="datosTxtEntrada"/></td>
            <td></td>
            <td class="datos"><bean:message key="pagosman.abono"/></td>
            <td width="1%"></td>
            <td>
              <html:select property="cboAbono" style="Width:230px;" >
                <html:optionsCollection property="lstAbonos" label="nombre" value="valor"/>
              </html:select>
            </td> 
            <td class="datos">Tipo Pago</td>
            <td>
              <html:select property="comboTipoPago" style="Width:230px;" >
                <html:optionsCollection property="listaTipoPago" label="nombre" value="valor"/>
              </html:select>
            </td> 
            
            <td width="10%"></td>
            <td width="70"></td>
          </tr>         
     
        </table>
      </td>      
    </tr>
    <tr>
      <td>
        <table width="70%" align="center">
          <tr class="pestana">
            <td colspan="3" class="datos"><bean:write name="frmPagosManuales" property="msg"/></td>
          </tr>
          <tr>
            <td height="50" align="center">
              <html:button property="btnRegistrar" value="Registrar" styleClass="boton" onclick="jsValidaCampos()"/>
              <html:button property="btnBorrar" value="Borrar" styleClass="boton" onclick="jsSubmit('Borrar')"/>
              <html:button property="btnLimpiar" value="Limpiar" styleClass="boton" onclick="jsSubmit('Limpiar')"/> 
              <html:button property="btnConsultar" value="Consultar" styleClass="boton" onclick="jsSubmit('Consultar')"/>
              <html:button property="btnConsultar" value="Masiva" styleClass="boton" onclick="jsBotonMasiva()"/>
            
            </td>
          </tr>
          
          
          
          
          <tr>
			
			<td align="left">
			<div id="hideDisplayCobros_dos" style="display:none;" >
				<table width="800px" border="0">
					<tr>
						<td class="datos" align="left" width="150px">
						Archivo
						</td>
						<td align="left" width="500px" colspan="3">
							<html:file property="archivoCobros" styleId="archivoCobros" size="83" styleClass="datosTxtEntrada" /> 
						</td>
						<td>
							<html:link href="javaScript:jsSubmit('Masiva')" styleClass="boton"
								styleId="Agregar">
								Guardar
							</html:link>
						</td>
					</tr>
				</table>
			</div>
			</td>
		</tr>
          
          <tr>
          <td>
          
          
          
		  <table width="980" align="center" border="0" cellspacing="0" cellpadding="0">
          <tr>
          <td width="50" align="center"></td>
          <td width="1200" class="datos" align="center">
            <div id="hideDisplayCobros" style="display:none;" >
                  <display:table
							    name="cargaCobrosList"
							    pagesize="5" 
							    id="identificador"
							    class="EstiloFM"
							    style="Width: 100%;"
							    requestURI="/procesos/cobros/PagosManuales.do"
							  	>	
							    <display:column title="NOMBRE DE ARCHIVO VALIDADO" headerClass="hd11" style="text-align: center; Width:20%">
								       		<nested:write name="identificador" property="nombreArchivo" />
							    </display:column>

								<display:column title="Registros Correctos" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="registrosCorrectos" />
							    </display:column>
							    <display:column title="Registros Incorrectos" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="registrosIncorrectos" />
							    </display:column>
							    <display:column title="Fecha Creacion" headerClass="hd11" style="text-align: center; Width:10%">
							    	<nested:write name="identificador" property="fechaCreacion" />
							    </display:column>
							    <display:column title="Id" headerClass="hd11" style="text-align: center; Width:5%">							    	
							    	<a href="javaScript:jsMuestraError('${identificador.idCargaArchivo}','${identificador.nombreArchivo}')" >
									   		<nested:write name="identificador" property="idCargaArchivo"/>
								    </a>
							    </display:column>
							 
 					</display:table>
				</div>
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
        <table width="980" align="center" border="0" cellspacing="0" cellpadding="0">
          <tr>  
            <td align="center">
              <display:table  name="lstDatos" id="row" pagesize="10" class="EstiloFM" style="datosConFondo" requestURI="PagosManuales.do" style="Width:850px; text-align: center;">
			    <display:column property="banco" title="Banco" style="Width:250px; text-align: center;" href="/siafa/procesos/cobros/PagosManuales.do?op=Cargar&" paramId="hdmodif" paramProperty="idDetCobro" />
			    <display:column property="fechaPago" title="Fecha Pago" style="Width:200px; text-align: center;" href="/siafa/procesos/cobros/PagosManuales.do?op=Cargar&" paramId="hdmodif" paramProperty="idDetCobro" />
			    <display:column property="impPago" format="$ {0,number,#,###,###.00}" title="Importe Pago" style="Width:200px; text-align: center;" href="/siafa/procesos/cobros/PagosManuales.do?op=Cargar&" paramId="hdmodif" paramProperty="idDetCobro"/>   
			    <display:column property="referencia" title="No. Referencia" style="Width:200px; text-align: center;" href="/siafa/procesos/cobros/PagosManuales.do?op=Cargar&" paramId="hdmodif" paramProperty="idDetCobro" />
			    <display:column title="Impagados" style="Width:100px; text-align: center;" >
					<a href="javaScript:jsVer('${row.idOper}')">${row.impagadosVer}</a>						
				</display:column>
				<display:column title="Amortizacion" style="Width:100px; text-align: center;" >
					<a href="javaScript:jsVerAmortiza('${row.idOper}')">${row.impagadosVer}</a>						
				</display:column>
              </display:table>
            </td> 
          </tr>
        </table>
      </td> 
    </tr>    
  </table>  
  <html:hidden property="op"/> 
  <html:hidden property="hdmodif"/>
</html:form>
</body>
</html>
