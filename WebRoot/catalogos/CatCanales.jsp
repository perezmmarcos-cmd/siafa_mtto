<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>


<html>
	<head>
		<title><bean:message key="general.titulo" />
		</title>
		<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
		<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
		<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
		<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
		<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
		<script language="javascript" src="<%=request.getContextPath()%>/media/scripts/catalogos/tarifas.js"></script>	
<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
 function jsprocesaTarifas(op){
  
  if (op=='Actualizar')
  {
  obtenTarifas();
  }

  frmCatCanalesForm.op.value= op;
  fnMensajeProcesandoNew('<%=request.getContextPath()%>');
  frmCatCanalesForm.submit();
} 
function insertar() {
    obj=document.getElementById('cboTarifa');
    if (obj.selectedIndex==-1) return;
    valor=obj.value;
    txt=obj.options[obj.selectedIndex].text;
    obj.options[obj.selectedIndex]=null;
    obj2=document.getElementById('cboTarifa2');
    opc = new Option(txt,valor);
    eval(obj2.options[obj2.options.length]=opc);
}
function eliminar(){
    obj2=document.getElementById('cboTarifa2');
    if (obj2.selectedIndex==-1) return;
    valor=obj2.value;
    txt=obj2.options[obj2.selectedIndex].text;
    obj2.options[obj2.selectedIndex]=null;
    obj1=document.getElementById('cboTarifa');
    opc = new Option(txt,valor);
    eval(obj1.options[obj1.options.length]=opc);
}

function obtenTarifas(){		
  //guarda los elementos en un hidden field, separado por pipes
  obj2 = document.getElementById('cboTarifa2');
  frmCatCanalesForm.hidLstTarifas.value = '';
  var strTar = '';
  for(var i=0; i < obj2.options.length; i++){  
	strTar += obj2.options[i].value + '|';		
  }	
  frmCatCanalesForm.hidLstTarifas.value = strTar;
}

function jsRegresar()
{
document.location.href = '/siafa/catalogos/catTarifas.do?'
}
</script>
		
</head>
<body onKeyDown="javascript:jsVerificarF5()">
  <html:form method="POST" action="/catalogos/catCanales">
	<table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
	  <tr>
		<td>
		  <table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
			  <td class="TitPrinc" align="center"><bean:message key="catcanales.tituloprincipal" /></td>
			</tr>
		  </table>
		</td>
	  </tr>
	</table>
	<br>
	<table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
	  <tr>
		<td>
		  <table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
			  <td class="SubTit"><bean:message key="catcanales.subtitulo" /></td>
			</tr>
		  </table>
		</td>
	  </tr>
	</table>
	        <div align="center">
              <html:select property="cboCanal"  style="Width:240px;" styleClass="datosTxtEntrada" onchange="jsprocesaTarifas('Cargar');">
                <html:optionsCollection property="lstCanal" label="nombre" value="valor"/>
              </html:select><span class="pestana">*</span>
            </div>
   <br>         
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td><div align="right">
        <html:select property="cboTarifa"  style="Width:400px; height :105px;" styleClass="datosTxtEntrada" multiple="true">
          <html:optionsCollection property="lstTarifa" label="nombre" value="valor"/>
        </html:select></div>
      </td>
      <td>
        <div align="center">

          <html:button property="btnConsultar" value="Inserta >>" styleClass="boton" onclick="insertar()"/><br>
          <html:button property="btnConsultar" value="<<Borrar" styleClass="boton" onclick="eliminar()"/><br>

        </div>
      </td>
      <td>
        <div align="center">
          
        </div>
      </td>
      <td><html:select property="cboTarifa2"  style="Width:400px; height :105px;" styleClass="datosTxtEntrada" multiple="true">
                 <html:optionsCollection property="lstTarifa2" label="nombre" value="valor"/>
        </html:select>
      </td>
    </tr>    
  </table>
  <br>
  <table width=990>
  		<tr>
  			<td align="center">
  			<html:button property="btnConsultar" value="Actualizar Usuarios" style="Width:200px;" styleClass="boton" onclick="jsprocesaTarifas('Actualizar');" />
          	</td>
        </tr>
  		<tr>
  			<td align="center">
  			<html:button property="btnConsultar" value="Regresar" style="Width:100px;" styleClass="boton" onclick="jsRegresar();" />
          	</td>
        </tr>
  </table>        
  <br>
  <table width=990>
  		<tr>
  			<td colspan="8" align="center" class="Estilo3">
      				<bean:write name="frmCatCanalesForm" property="msg" />
            </td>
        </tr>  
  </table>        
           
    <html:hidden property="op" />
    <html:hidden property="hidLstTarifas"/>
                      
  </html:form>
</body>
</html>