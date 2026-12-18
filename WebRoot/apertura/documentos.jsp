<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
  <link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
  <link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
  <script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
  <script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
  <script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<%@ page contentType="text/html; charset=iso-8859-1" language="java" errorPage="" %>
<%
response.setHeader("Cache-Control","no-cache");
response.setHeader("Cache-Control","no-store");
response.setHeader("Pragma","no-cache"); 
response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
	<title>:: FINANMADRID :: Apertura</title>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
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
	
	
	<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	function VeriFecha()
		{
		  if (getEdad(frmDocumentos.depFechaNacimiento.value) < 18)
		  {
		    frmDocumentos.depFechaNacimiento.focus();
		    frmDocumentos.depFechaNacimiento.value="";
		    alert("Solicitante menor de edad.");
		  }
		}
		function getEdad(nFech)
		{
		   var strFech = "<%=(String) session.getAttribute("fNow")%>";
		   var date = nFech.split("/");//fecha nacio
		   var iniWrk = strFech.split("/");
		   var edad=iniWrk[2] - date[2] - 1;
		   if ( iniWrk[1] < date[1])
		   	return edad;
		   if(iniWrk[1] > date[1])
		   	return edad + 1;
		   if ( iniWrk[0] < date[0])
		      return edad;
		   return edad + 1
		   
		}
		
		function verificaCP(){
		if (frmDocumentos.cboDepCd.options.length==1){
		  	alert ('El Código Postal no existe');
		  	frmDocumentos.depCp.focus();
		  }
		
		}
		function jsValidaCP(campo){
		  var CP =  campo.value;
		  if(CP.length > 0 && CP.length < 5){
		    alert("Verifique: Codigo postal - Longitud Incorrecta")
		    campo.value = "";
		    campo.focus();
		       return;
		  }
		  jsSubmit("data");
		
		}
		function jsVerficaCeros(campo){
		  var texto = campo.value;
		  if (texto.length > 0){
		    if(texto * 1 == 0){
		      alert("Verificar los datos");
		      campo.value = "";
		      campo.focus();
		      return false;
		    }
		    else {return true;}
		  }
		  else {return true;}
		}
		
		function jsValidaLongitudTel(lad, tele){
		  var digitos = 0;
		  var lada;
		  var telefono;
		
		  lada = lad.value;
		  telefono = tele.value;
		  
		  if (lada.length>0 || telefono.length>0)
		  {
		    digitos = Number(lada.length) + Number(telefono.length);
		    if(digitos < 10 || digitos > 10)
		    {
		      alert("Verifique: Lada y Telefono - Longitud Incorrecta");
		     	  lad.value = "";
		     	  tele.value = "";
		        return false;
		    }
		    return true;
		  }
		  return false;
		}
		function calcularRFC()
		{
		  if (frmDocumentos.depNom.value != "" && frmDocumentos.depPat.value != "" && 
		  	frmDocumentos.depFechaNacimiento.value != "" )
		  {
		    //MM_terminaProcesandoInfo();
		    jsSubmit("Rfc");
		  } else {
		    frmDocumentos.depRfc.value = "";
		  }
		}
		
		function jsSubmit(opt)
		{
		    frmDocumentos.op.value=opt;
		    mostrarMascara();
		    frmDocumentos.submit();
		}
		
		
		
		
		
		
		function js_Load()
		{
		  var x = document.forms[0].elements;
		  for (var i=0;i<x.length;i++)
		  {
		  	data = x[i].name.split(".");
		  	if(data[1]!= "cboIdOficial" && data[1]!= "cboDomicilio" && data[1]!= "cboIngreso" && 
		  	  data[1]!= "txtConceptoOtro" && data[1]!= "cboMDomicilio" && data[1]!= "cboMIngreso" && 
		  	  data[1]!= "cboMIdOficial" && data[1]!= "txtMConceptoOtro")
		  	{
		  		continue;
		  	}
		    if(x[i].selectedIndex==-1 || x[i].selectedIndex==0 || x[i].value=="")
		      x[i].style.visibility='hidden';    
		  }
		}
		
		function jsGuardar(){
			
			if(document.getElementById("tipoPersona").value == 1){
				if(frmDocumentos.numeroIdentificacionF.value == "" || frmDocumentos.fechaIdentificacionExpiraF.value == ""){
					alert("Ingresar datos de identificación");
					return;
				}
				
			}else if(document.getElementById("tipoPersona").value == 2){
				if(frmDocumentos.numeroIdentificacionM.value == "" || frmDocumentos.fechaIdentificacionExpiraM.value == ""){
					alert("Ingresar datos de identificación");
					return;
				}
			}
			
			
			frmDocumentos.op.value="Alta";

		  
		  
		  
		  mostrarMascara();
		  frmDocumentos.submit();
		}
		function jsValidaChk(chk)
		{
		  var name = "";
		  var x = document.forms[0].elements;
		  var data = chk.name.split(".");
		  if(data[1]=="chkIdeOficial")
			name = data[0] + ".cboIdOficial";
		  if(data[1]=="chkComDomicilio")
			name = data[0] + ".cboDomicilio";
		  if(data[1]=="chkComIngresos")
			name = data[0] + ".cboIngreso";
		  if(data[1]=="chkOtro")
		    name = data[0] + ".txtConceptoOtro";
		
			if(data[1]=="chkMDomicilio")
				name = data[0] + ".cboMDomicilio";
			
			if(data[1]=="chkMIngreso")
				name = data[0] + ".cboMIngreso";
			
			if(data[1]=="chkMIdentifica")
				name = data[0] + ".cboMIdOficial";
			
			if(data[1]=="chkMOtro")
				name = data[0] + ".txtMConceptoOtro";
		
		
		  for (var i=0;i<x.length;i++)
		  {
		    if(name == x[i].name)
		      txt = x[i];
		  }
		  
		  if(chk.checked)
		  {
			txt.style.visibility='visible';
			txt.value='';
			txt.focus();
		  } else {
		    txt.value='';
		    txt.style.visibility='hidden';
		  }
		}
		
		function jsValidaConcepto(txt){
		  if(txt.value.length==0){
		    alert('Debe Incluir un Concepto del Documento');
			txt.focus();
		  }
		}
		function jsValCbo(idCbo)
		{
		   if(idCbo.selectedIndex==-1 || idCbo.selectedIndex==0)
		   {
		      alert('Debe Incluir un Documento');
		      idCbo.focus();
		   }
		}
		window.name="documentos";
	
		function jsExpediente(){
			jsDigitalizar();
		}
		
		
		function jsDigitalizar(){
			var idProsOper = document.getElementById('idProsOper').value;
			var surl = "<%=request.getContextPath()%>";
			surl += "/consultas/ConsultaDocum.do";
			window.open(surl+"?idProsOper="+idProsOper,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=1300,height=700");
		}		
			
		function jsComprobanteDomicilio(){
			var idProsOper = document.getElementById('idProsOper').value;
			var surl = "<%=request.getContextPath()%>";
			surl += "/ComprobantesDomicilioAction.do";
			window.open(surl+"?idProsOper="+idProsOper,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=1300,height=700");
		}	
		
		
		
		
	</script>

	<STYLE type="text/css">
	  A:link {COLOR: red; TEXT-DECORATION: none}
	  A:visited {COLOR: red; TEXT-DECORATION: none}
	  A:active {TEXT-DECORATION: none}
	  A:hover {COLOR: blue; TEXT-DECORATION: underline}
	</STYLE>

</head>
<body leftmargin="0" marginwidth="" class="GridItem" onLoad="js_Load();iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/Documentos.do">
<div style="visibility:hidden;" id="ventana"></div>  
  <table align="center" width="95%">
    <tr class="pestana" align="center">
      <td width="100%">
        <table width="100%">
          <tr>
            <td colspan="4" align="center" class="TitPrinc">Apertura de Credito</td>
          </tr>
        </table>
      </td>
    </tr>
    <tr>
      <td>
        <%@include file="menu.jsp"%>        
      </td>
    </tr>
    <tr>
      <td width="100%">
        <table width="95%" border="0" align="center">
    <tr><td colspan="4" class="SubTit">Documentacion Aportada</td></tr>    
  
  <logic:equal name="frmDocumentos" property="tipoPersona" value="1">
  
  
    <!-- 
  Iteracion persona Titular Fisico y obligado solidario Moral
   -->
  
  
  <logic:notEmpty name="frmDocumentos" property="fisDoc">
  <tr><td>  
  <logic:iterate id="dataFisDoc" name="frmDocumentos" property="fisDoc" 
   type="finanmadrid.beans.apertura.documentos.FisicaDocBean" indexId="inx">	
	<table border="0">
	  <tr>
	    <td width="4%">&nbsp;<br></td>
	    <td colspan="2">
	      <bean:write name="dataFisDoc" property="comNom"/>
	      <html:hidden name="dataFisDoc" property="comNom" indexed="true"/>
	    <br></td>
	  </tr>
	  <tr>
	    <td width="4%"><br></td>
        <td width="3%">
          <html:checkbox name="dataFisDoc" property="chkAutBuro" indexed="true" value="S"/>
        <br></td>
        <td width="23%" class="datos">Autorizacion Buro <br></td>
        <td width="70%" class="datos">&nbsp;<br></td>
	  </tr>
	  <tr>
	    <td><br></td>
        <td>
          <html:checkbox name="dataFisDoc" property="chkIdeOficial" value="S" indexed="true"  onclick="jsValidaChk(this)"/>
        <br></td>
        <td class="datos">Identificacion Oficial<br></td>
        <td>
			<html:select name="dataFisDoc"  property="cboIdOficial" styleId="cboIdOficial" onblur="jsValCbo(this)" indexed="true">
			<html:option key="seleccionar" value="0"></html:option>
			<html:optionsCollection name="dataFisDoc" property="identificacionListFormateada" label="descripcion" value="clave"  />
			</html:select>
	      
          
        <br>
        </td>
        </tr>
        
        <tr>
	     <td><br><br></td>
	     <td>
        
        </td>
        
        <logic:equal name="dataFisDoc" property="rol" value="1">
        <td>
         - Numero Identificacion: <html:text name="dataFisDoc" property="numeroIdentificacionF" styleId="numeroIdentificacionF" maxlength="20" size="20" indexed="true" onkeypress="keyPressStr2(1);"/>
        <span class="Estilo3"> *</span>
        </td>

        <td>
        - Fecha expiracion Identificacion:
             <html:text name="dataFisDoc" property="fechaIdentificacionExpiraF" styleId="fechaIdentificacionExpiraF" readonly="true" styleClass="datosTxtEntrada" />
             <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
                <script type="text/javascript">
                  Calendar.setup({
                  inputField     :    "fechaIdentificacionExpiraF",
                  ifFormat       :    "%d/%m/%Y",
                  button         :    "imgCalendario1"});
             </script>
         <span class="Estilo3"> *</span>    
        </td>
        </logic:equal>
        
	  </tr>
	  	  <tr>
	    <td><br></td>
        <td>
          <html:checkbox  name="dataFisDoc" property="chkComDomicilio" value="S" indexed="true"
           onclick="jsValidaChk(this)"/>
          <br></td>
          <td class="datos">Comprobante de Domicilio <br></td>
          <td>
          
			<html:select name="dataFisDoc" property="cboDomicilio" styleId="cboDomicilio" onblur="jsValCbo(this)" indexed="true">
			<html:option key="seleccionar" value="0"></html:option>
			<html:optionsCollection name="dataFisDoc"  property="comprobanteListFormateada" label="descripcion" value="clave"  />
			</html:select>
            
            
            
          <br></td>
	  </tr>
	  <tr>
	    <td><br></td>
        <td>
          <html:checkbox name="dataFisDoc" property="chkComIngresos" value="S" indexed="true"
            onclick="jsValidaChk(this)"/>
        <br></td>
        <td class="datos">Comprobante de Ingresos<br></td>
        <td>
          	<html:select name="dataFisDoc" property="cboIngreso" styleId="cboIngreso" onblur="jsValCbo(this)" indexed="true">
			<html:option key="seleccionar" value="0"></html:option>
			<html:optionsCollection name="dataFisDoc"  property="ingresosListFormateada" label="descripcion" value="clave"  />
			</html:select>
          
          
          
        <br></td>
	  </tr>
	  
	  <!-- 
      <tr>
        <td><br></td>
        <td>
          <html:checkbox name="dataFisDoc" property="chkOtro" value="S" indexed="true"
           onclick="jsValidaChk(this)"/>
        <br></td>
        <td class="datos">Otro<br></td>
        <td>
          <html:text name="dataFisDoc" property="txtConceptoOtro" maxlength="50" size="50" indexed="true"
           onkeypress="keyPressStr2(1);" onblur="jsValidaConcepto(this)" />
        <br></td>
      </tr>
       -->
      
	</table>
	<html:hidden name="dataFisDoc" property="idPersona" indexed="true"/>
	<html:hidden name="dataFisDoc" property="idProsOper" styleId="idProsOper" indexed="true"/>
	<html:hidden name="dataFisDoc" property="rol" indexed="true"/>
	
  </logic:iterate>
  </td></tr>
  </logic:notEmpty>
  
  <logic:notEmpty name="frmDocumentos" property="morDoc">
    <tr><td>
    
    
    <logic:iterate id="dataMorDoc" name="frmDocumentos" property="morDoc" 
     type="finanmadrid.beans.apertura.documentos.MoralDocBean" indexId="inx">
	<table>
	  <tr>
	    <td width="4%">&nbsp;<br></td>
	    <td colspan="2">
	      <bean:write name="dataMorDoc" property="razon"/>
	      <html:hidden name="dataMorDoc" property="razon" indexed="true"/>
	    <br></td>
	  </tr>
	  <tr>
        <td><br></td>
        <td><html:checkbox name="dataMorDoc" property="chkMBuro" value="S" indexed="true"/><br></td>
        <td class="datos">Autorizacion Buro<br></td>
      </tr>
      <tr>
        <td><br></td>
        <td>
          <html:checkbox name="dataMorDoc" property="chkMDomicilio" value="S" indexed="true" 
           onclick="jsValidaChk(this)"/><br></td>
        <td class="datos">Comprobante Domicilio Fiscal <br></td>
        <td>
          
          	<html:select name="dataMorDoc" property="cboMDomicilio" styleId="cboMDomicilio" onblur="jsValCbo(this)" indexed="true">
			<html:option key="seleccionar" value="0"></html:option>
			<html:optionsCollection name="dataMorDoc"  property="comprobanteListFormateada" label="descripcion" value="clave"  />
			</html:select>
          
          
          
        <br></td>
      </tr>
      <tr>
        <td><br></td>
        <td>
          <html:checkbox name="dataMorDoc" property="chkMIngreso" indexed="true" value="S" onclick="jsValidaChk(this)"/>
          <br>
        </td>
        <td class="datos">Comprobante ingresos<br></td>
        <td>
            <html:select name="dataMorDoc" property="cboMIngreso" styleId="cboMIngreso" onblur="jsValCbo(this)" indexed="true">
			<html:option key="seleccionar" value="0"></html:option>
			<html:optionsCollection name="dataMorDoc"  property="ingresosListFormateada" label="descripcion" value="clave"  />
			</html:select>
          
          
        <br></td>
      </tr>
      <tr>
        <td><br></td>
        <td>
          <html:checkbox name="dataMorDoc" property="chkMIdentifica" indexed="true" value="S" 
           onclick="jsValidaChk(this)"/><br>
        </td>
		<td class="datos">identificacion<br></td>
		<td>
        	<html:select name="dataMorDoc" property="cboMIdOficial" styleId="cboMIdOficial" onblur="jsValCbo(this)" indexed="true">
			<html:option key="seleccionar" value="0"></html:option>
			<html:optionsCollection name="dataMorDoc" property="identificacionListFormateada" label="descripcion" value="clave"  />
			</html:select>
          
          
        <br></td>

      </tr>
	  <tr>
	  <!-- 
        <td><br></td>
        <td>
          <html:checkbox name="dataMorDoc" property="chkMOtro" indexed="true" value="S"
           onclick="jsValidaChk(this)"/>
        <br></td>
        <td class="datos">Otro<br></td>
        <td>
          <html:text name="dataMorDoc" property="txtMConceptoOtro" maxlength="50" size="50" indexed="true"
            onkeypress="keyPressStr2(1);" onblur="jsValidaConcepto(this)"/>
        <br>
        </td>
      -->
        <!--
        <td>
        numero de Identificacion Aval
        </td>
        <td>
             <html:text name="dataMorDoc" property="numeroIdentificacionMaval" maxlength="20" size="20" indexed="true" onkeypress="keyPressStr2(1);"/>
        </td>
        <td>
        Fecha de Identificacion Aval
        </td>
        <td>
             <html:text name="dataMorDoc" property="fechaIdentificacionExpiraMaval" styleId="fechaIdentificacionExpiraMaval" readonly="true" styleClass="datosTxtEntrada" />
             <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>             
                <script type="text/javascript">
                  Calendar.setup({
                  inputField     :    "fechaIdentificacionExpiraMaval",
                  ifFormat       :    "%d/%m/%Y",
                  button         :    "imgCalendario2"});
             </script>
        </td>
         -->
      </tr>
	</table>
	<html:hidden name="dataMorDoc" property="idPersona" indexed="true"/>
	<html:hidden name="dataMorDoc" property="idProsOper" styleId="idProsOper" indexed="true"/>
	<html:hidden name="dataMorDoc" property="rol" indexed="true"/>
  </logic:iterate>
  </td></tr>
  </logic:notEmpty>  
  </logic:equal>
  
  
  
  
  
  
  
  <!-- 
  Iteracion persona Titular moral y obligado solidario fisico
   -->
  
  <logic:equal name="frmDocumentos" property="tipoPersona" value="2">
    
  <logic:notEmpty name="frmDocumentos" property="morDoc">
    <tr><td>
    <logic:iterate id="dataMorDoc" name="frmDocumentos" property="morDoc" 
     type="finanmadrid.beans.apertura.documentos.MoralDocBean" indexId="inx">
	<table border="0">
	  <tr>
	    <td width="4%">&nbsp;<br></td>
	    <td colspan="2">
	      <bean:write name="dataMorDoc" property="razon"/>
	      <html:hidden name="dataMorDoc" property="razon" indexed="true"/>
	    <br></td>
	  </tr>
	  <tr>
        <td><br></td>
        <td><html:checkbox name="dataMorDoc" property="chkMBuro" value="S" indexed="true"/><br></td>
        <td class="datos">Autorizacion Buro<br></td>
      </tr>
      <tr>
        <td><br></td>
        <td>
          <html:checkbox name="dataMorDoc" property="chkMDomicilio" value="S" indexed="true" 
           onclick="jsValidaChk(this)"/><br></td>
        <td class="datos">Comprobante Domicilio Fiscal <br></td>
        <td>
        
          	<html:select name="dataMorDoc" property="cboMDomicilio" styleId="cboMDomicilio" onblur="jsValCbo(this)" indexed="true">
			<html:option key="seleccionar" value="0"></html:option>
			<html:optionsCollection name="dataMorDoc"  property="comprobanteListFormateada" label="descripcion" value="clave"  />
			</html:select>
          
          
        <br></td>
      </tr>
      <tr>
        <td><br></td>
        <td>
          <html:checkbox name="dataMorDoc" property="chkMIngreso" indexed="true" value="S" onclick="jsValidaChk(this)"/>
          <br>
        </td>
        <td class="datos">Comprobante ingresos<br></td>
        <td>
        
            <html:select name="dataMorDoc" property="cboMIngreso" styleId="cboMIngreso" onblur="jsValCbo(this)" indexed="true">
			<html:option key="seleccionar" value="0"></html:option>
			<html:optionsCollection name="dataMorDoc"  property="ingresosListFormateada" label="descripcion" value="clave"  />
			</html:select>
          
          
        <br></td>
      </tr>
      <tr>
        <td><br></td>
        <td>
          <html:checkbox name="dataMorDoc" property="chkMIdentifica" indexed="true" value="S" 
           onclick="jsValidaChk(this)"/><br>
        </td>
		<td class="datos">Identificacion <br></td>
		<td>
          	<html:select name="dataMorDoc" property="cboMIdOficial" styleId="cboMIdOficial" onblur="jsValCbo(this)" indexed="true">
			<html:option key="seleccionar" value="0"></html:option>
			<html:optionsCollection name="dataMorDoc" property="identificacionListFormateada" label="descripcion" value="clave"  />
			</html:select>
          
          
          
          
        <br></td>
      </tr>
     
     <tr>
     <td><br><br></td>
     <td>
        
      </td>
        <logic:equal name="dataMorDoc" property="rol" value="1">
        <td>
             - Numero Identificacion:<html:text name="dataMorDoc" property="numeroIdentificacionM" styleId="numeroIdentificacionM" maxlength="20" size="20" indexed="true" onkeypress="keyPressStr2(1);"/>
        <span class="Estilo3"> *</span>
        </td>
        <td>
        - Fecha expiracion Identificacion:

             <html:text name="dataMorDoc" property="fechaIdentificacionExpiraM" styleId="fechaIdentificacionExpiraM" readonly="true" styleClass="datosTxtEntrada" />
             <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario3" border="0"/>             
                <script type="text/javascript">
                  Calendar.setup({
                  inputField     :    "fechaIdentificacionExpiraM",
                  ifFormat       :    "%d/%m/%Y",
                  button         :    "imgCalendario3"});
             </script>
      <span class="Estilo3"> *</span>
      <br></td>
      </logic:equal>  
      </tr>
      
      <!-- 
	  <tr>
        <td><br>
      </td>
        <td>
          <html:checkbox name="dataMorDoc" property="chkMOtro" indexed="true" value="S"
           onclick="jsValidaChk(this)"/>
        <br></td>
        <td class="datos">Otro<br></td>
        <td>
          <html:text name="dataMorDoc" property="txtMConceptoOtro" maxlength="50" size="50" indexed="true"
            onkeypress="keyPressStr2(1);" onblur="jsValidaConcepto(this)"/>
        <br></td>
      </tr>
       -->
      
	</table>
	<html:hidden name="dataMorDoc" property="idPersona" indexed="true"/>
	<html:hidden name="dataMorDoc" property="idProsOper" styleId="idProsOper" indexed="true"/>
	<html:hidden name="dataMorDoc" property="rol" indexed="true"/>
  </logic:iterate>
  </td></tr>
  </logic:notEmpty>
  
  
  <logic:notEmpty name="frmDocumentos" property="fisDoc">
  <tr><td>
  <logic:iterate id="dataFisDoc" name="frmDocumentos" property="fisDoc" 
   type="finanmadrid.beans.apertura.documentos.FisicaDocBean" indexId="inx">	
	<table>
	  <tr>
	    <td width="4%">&nbsp;<br></td>
	    <td colspan="2">
	      <bean:write name="dataFisDoc" property="comNom"/>
	      <html:hidden name="dataFisDoc" property="comNom" indexed="true"/>
	    <br></td>
	  </tr>
	  <tr>
	    <td width="4%"><br></td>
        <td width="3%">
          <html:checkbox name="dataFisDoc" property="chkAutBuro" indexed="true" value="S"/>
        <br></td>
        <td width="23%" class="datos">Autorizacion Buro<br></td>
        <td width="70%" class="datos">&nbsp;<br></td>
	  </tr>
	  <tr>
	    <td><br></td>
        <td>
          <html:checkbox name="dataFisDoc" property="chkIdeOficial" value="S" indexed="true"
            onclick="jsValidaChk(this)"/>
        <br></td>
        <td class="datos">Identificacion Oficial<br></td>
        <td>
        
  			<html:select name="dataFisDoc" property="cboIdOficial" styleId="cboIdOficial" onblur="jsValCbo(this)" indexed="true">
			<html:option key="seleccionar" value="0"></html:option>
			<html:optionsCollection name="dataFisDoc" property="identificacionListFormateada" label="descripcion" value="clave"  />
			</html:select>
          
          
          
        <br>
        </td>
        
         <!--  
        <td>
        numero de Identificacion Aval
        </td>
        <td>
             <html:text name="dataFisDoc" property="numeroIdentificacionFaval" maxlength="20" size="20" indexed="true"  onkeypress="keyPressStr2(1);" />
        </td>
        <td>
        Fecha de Identificacion Aval
        </td>
        <td>
             <html:text name="dataFisDoc" property="fechaIdentificacionExpiraFaval" styleId="fechaIdentificacionExpiraFaval" readonly="true" styleClass="datosTxtEntrada" />
             <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario4" border="0"/>             
                <script type="text/javascript">
                  Calendar.setup({
                  inputField     :    "fechaIdentificacionExpiraFaval",
                  ifFormat       :    "%d/%m/%Y",
                  button         :    "imgCalendario4"});
             </script>
             
        </td>
       -->
        	    
	  </tr>
	  	  <tr>
	    <td><br></td>
        <td>
          <html:checkbox  name="dataFisDoc" property="chkComDomicilio" value="S" indexed="true"
           onclick="jsValidaChk(this)"/>
          <br></td>
          <td class="datos">Comprobante de Domicilio <br></td>
          <td>
            <html:select name="dataFisDoc" property="cboDomicilio" styleId="cboDomicilio" onblur="jsValCbo(this)" indexed="true">
			<html:option key="seleccionar" value="0"></html:option>
			<html:optionsCollection name="dataFisDoc"  property="comprobanteListFormateada" label="descripcion" value="clave"  />
			</html:select>
            
            
          <br></td>
	  </tr>
	  <tr>
	    <td><br></td>
        <td>
          <html:checkbox name="dataFisDoc" property="chkComIngresos" value="S" indexed="true"
            onclick="jsValidaChk(this)"/>
        <br></td>
        <td class="datos">Comprobante de Ingresos<br></td>
        <td>
            <html:select name="dataFisDoc" property="cboIngreso" styleId="cboIngreso" onblur="jsValCbo(this)" indexed="true">
			<html:option key="seleccionar" value="0"></html:option>
			<html:optionsCollection name="dataFisDoc"  property="ingresosListFormateada" label="descripcion" value="clave"  />
			</html:select>
          
          
        <br></td>
	  </tr>
	  <!-- 
      <tr>
        <td><br></td>
        <td>
          <html:checkbox name="dataFisDoc" property="chkOtro" value="S" indexed="true"
           onclick="jsValidaChk(this)"/>
        <br></td>
        <td class="datos">Otro<br></td>
        <td>
          <html:text name="dataFisDoc" property="txtConceptoOtro" maxlength="50" size="50" indexed="true"
           onkeypress="keyPressStr2(1);" onblur="jsValidaConcepto(this)" />
        <br></td>
      </tr>
       -->
	</table>
	<html:hidden name="dataFisDoc" property="idPersona" indexed="true"/>
	<html:hidden name="dataFisDoc" property="idProsOper" styleId="idProsOper" indexed="true"/>
	<html:hidden name="dataFisDoc" property="rol" indexed="true"/>
  </logic:iterate>
  </td></tr>
  </logic:notEmpty>
  
  </logic:equal>
  
  
  
   
   <tr>
   <td>
   <table>
   <tr>
   <td>
   <botonTag:boton action="Digitalizar" id="btnDigitaliza" call="JavaScript:jsExpediente();" page="pgDocumentos" key="btnDigitaliza" name="frmDocumentos" />
   </td>
   </tr>
   </table>
   </td>
   </tr>
   
   
   
   
   
   <!-- 
   
   Iteracion para Depositario
    -->
   
  <tr><td><table>
    <tr>
      <td class="TitPrinc">Depositario </td>
      <td align="left">
        <bean:write name="frmDocumentos" property="depo"/>
	    <html:hidden property="depo"/>
      <br></td>
    </tr>
  </table></td></tr>
  
    <tr><td>
      <table>
        <tr>
	      <td colspan="7" class="SubTit">Datos Generales del Depositario<br></td>        	
        </tr>
        <tr>
          <td width="10%" class="datos">Paterno<br></td>
          <td>
            <html:text property="depPat" maxlength="15" title="Paterno" onkeypress="keyPressStr2(0);" 
             onblur="calcularRFC();"/>
             <span class="Estilo3">*</span>
          <br></td>
          <td width="10%" class="datos">Materno<br></td>
          <td>
            <html:text property="depMat" maxlength="15" title="Materno" onkeypress="keyPressStr2(0);" 
             onblur="calcularRFC();"/>
             <span class="Estilo3">*</span>
          <br></td>
          <td width="10%" class="datos">Nombre<br></td>
          <td>
            <html:text property="depNom" maxlength="45"  title="Nombre" onkeypress="keyPressStr2(0);" 
             onblur="calcularRFC();"/>
             <span class="Estilo3">*</span>
          <br></td>
        </tr>
        <tr>
          <td width="10%" class="datos">Fecha de Nacimiento </td>
          <td width="22%">
            <html:text property="depFechaNacimiento" size="13" title="Fecha Nacimiento" maxlength="10" 
             styleId="txtFechaNacimiento" readonly="true"/>
            &nbsp;
            <a href="javascript:MuestraCalendario(frmDocumentos.depFechaNacimiento,
             '<%=request.getContextPath()%>/general/','false');frmDocumentos.depFechaNacimiento.focus();
             VeriFecha(); calcularRFC();">
            <IMG  alt="Indicar la fecha" align="top" border="0" 
             src="<%=request.getContextPath()%>/images/calendar.gif"></a><span class="Estilo3">*</span>
          </td>
          <td class="datos">R.F.C.<br></td>
          <td>
            <html:text property="depRfc" maxlength="13" readonly="true"/>
          <br></td>
        </tr>
        <tr>
          <td class="datos">Domicilio<br></td>          
          <td><table>
          	<tr>
          	  <td>
          	    <html:select property="cboDepTpCalle">
		          <html:option value="-1">Seleccionar una opcion</html:option>
		          <html:optionsCollection property="listTpCalle" label="nombre" value="valor"/>
                </html:select><br>
              </td>
            </tr>
            <tr>
              <td>
          	    <html:text property="depCalle" size="28" maxlength="30" onkeypress="keyPressStr2(1);"/>
          	  </td>
            </tr>
          </table></td>
          <td class="datos">No. Ext<br></td>
          <td>
            <html:text property="depNoExt" size="15" maxlength="30" onkeypress="keyPressStr2(1);"/>
          <br></td>
          <td class="datos">No. Int<br></td>
		  <td>
            <html:text property="depNoInt" size="15" maxlength="30" onkeypress="keyPressStr2(1);"/>
          <br></td>
        </tr>
        <tr>
          <td class="datos">C.P.<br></td>
          <td>
            <html:text property="depCp" size="6" maxlength="5" onkeypress="return KeyPressNum(0,0,this)" 
             onblur="if (jsVerficaCeros(this)){ jsValidaCP(this); }"/>
          <br></td>
          <td class="datos">Estado<br></td>
          <td>
            <html:select property="cboDepEdo" style="Width:165px;">
		      <html:optionsCollection property="listEdo" label="nombre" value="valor"/>
            </html:select>
          <br></td>
        </tr>
        <tr>
          <td class="datos">Ciudad<br></td>
          <td>
            <html:select property="cboDepCd" style="Width:165px;">
		      <html:optionsCollection property="listCd" label="nombre" value="valor"/>
            </html:select>
          <br></td>
          <td class="datos">Colonia<br></td>
          <td>
            <html:select property="cboDepCol" style="Width:165px;">
		      <html:optionsCollection property="listCol" label="nombre" value="valor"/>
            </html:select>
          <br></td>
        </tr>
        <tr>
          <td><br></td>
          <td class="datos">Tipo Telefono<br></td>
          <td class="datos">Lada<br></td>
          <td class="datos">Telefono<br></td>
        </tr>
        <tr>
          <td><br></td>
          <td>
            <html:select property="cboDepTpTel">
		      <html:option value="-1">Seleccione una opcion</html:option>
		      <html:optionsCollection property="listTpTel" label="nombre" value="valor"/>
            </html:select>
          <br></td>
          <td>
            <html:text property="depLada" size="5" title="Lada" maxlength="3" onkeypress="KeyPressNum(0,0,this);" 
             onblur="jsVerficaCeros(this);"/>
          </td>
          <td>	
            <html:text property="depTel" size="20" title="Telefono" maxlength="8" onkeypress="KeyPressNum(0,0,this);"
             onblur="if (jsVerficaCeros(this)) jsValidaLongitudTel(frmDocumentos.depLada,frmDocumentos.depTel);"/>
          </td>
        </tr>
      </table>
    </td></tr>
  
  
  <tr>
   <td>
    <table width="95%" height="54">
      <tr>
        <td width="95%">&nbsp;</td>
        <td width="5%">
         		<div align="center">
         	   <botonTag:imageLink img="save.png"    action="GUARDAR DATOS" id="GUARDAR DATOS" call="JavaScript:jsGuardar();" page="pgDocumentos" key="btnGuardar_DatosDocumentos"  />
                <!-- Botón Guardar  -->
	         </div>
          <html:hidden property="op"/>
        </td>
      </tr>               
    </table>
   </td>
  </tr>  
  </table>
 </td>
</tr>
</table>
	<html:hidden name="frmDocumentos" property="tipoPersona" styleId="tipoPersona"/>

</html:form>
</div>
</body>
</html:html>