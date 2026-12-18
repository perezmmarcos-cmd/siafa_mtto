<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%
	response.setHeader("Cache-Control", "no-cache");
	response.setHeader("Cache-Control", "no-store");
	response.setHeader("Pragma", "no-cache");
	response.setDateHeader("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<!-- <script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script> -->
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/domicilia.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>
// function jsChoose()
// {
	  
// 	var x=document.getElementById('domBtn');
// 	if(x==undefined || x.value == "Generar")
// 	{
// 		jsDomsAtt2();
// 		return;
// 	}
// 	jsDescarga();
// }
function jsDepuraDecimal(obj) {
	var strDato = strQuitaComas(obj.value);
	
	if(strDato.indexOf(".")==-1){//si no trae punto decimal
		if(strDato.length==0)
			strDato= strDato+"0.00";
		else
   	 		strDato= strDato+".00";
    }else{
		var pos = strDato.indexOf(".");
   	 	var decimal= strDato.substring(pos, strDato.length);
   	 	if(decimal.length==1)
   	 		strDato=strDato+"00";
   	 	if(decimal.length==2)
   	 		strDato=strDato+"0";
    }
	obj.value =strDato;
	 	return;
	
}
 
// function jsDomsAtt2()
// {
// 	var idBancoDom = frmGeneraDomiciliado.cboBancosDomicilia.value; 
 
// 	if (idBancoDom == ""){
// 	 	alert("Seleccione Banco");
// 	 	return;
// 	}
	
// 	mostrarMascara();
// 	var x=document.getElementById('row');
// 	if(x==undefined)
// 	{
// 		iniciaMascara();
// 		return;
// 	}
// 	var dom = new Array();
// 	var j=0;
// 	var registros = new Array();
	
//     for (var i=0;i < document.frmGeneraDomiciliado.numReg.value ;i++) {
    	
//     	var chkModif = document.getElementById('domiciliadoBean['+i+'].modificado');
//     	var chkExcluir = document.getElementById('domiciliadoBean['+i+'].excluir');
    	
//     	var contratoArr = document.getElementById('domiciliadoBean['+i+'].contrato').value;
    	
//     	agrega al arreglo
//     	if(chkModif.checked || chkExcluir.checked ){
//     		dom[j] = new Array();
//     		if(chkModif.checked)
//     			dom[j] = 'S'; //modificado
//     		else if(chkExcluir.checked)
//     			dom[j] = 'X'; //excluido
//     		else
//     			dom[j] = '-'; //invalido
    			
//     		dom[j]    = dom[j] + ','+ document.getElementById('domiciliadoBean['+i+'].numeroRecibo').value;
//     		dom[j]    = dom[j] + ','+'';//document.getElementById('domiciliadoBean['+i+'].fechaExigibilidad').value;
//     		dom[j]    = dom[j] + ','+document.getElementById('domiciliadoBean['+i+'].primaNeta').value; 
// 			dom[j]    = dom[j] + ','+'';//document.getElementById('domiciliadoBean['+i+'].iva').value; 
// 			dom[j]    = dom[j] + ','+'';//document.getElementById('domiciliadoBean['+i+'].numCuenta').value; 
// 			dom[j]    = dom[j] + ','+'';//document.getElementById('domiciliadoBean['+i+'].cveTipoCuenta').value; 
// 			dom[j]    = dom[j] + ','+'';//document.getElementById('domiciliadoBean['+i+'].nombre').value; 
// 			dom[j]    = dom[j] + ','+'';//document.getElementById('domiciliadoBean['+i+'].paterno').value;
// 			dom[j]    = dom[j] + ','+'';//document.getElementById('domiciliadoBean['+i+'].materno').value;
// 			dom[j]    = dom[j] + ','+'';//document.getElementById('domiciliadoBean['+i+'].referenciaUnica').value;
// 			dom[j]    = dom[j] + ','+document.getElementById('domiciliadoBean['+i+'].contrato').value;
// 			dom[j]    = dom[j] + ','+'';//document.getElementById('domiciliadoBean['+i+'].idBanco').value;
// 			dom[j]    = dom[j] + ','+'';//document.getElementById('domiciliadoBean['+i+'].referncia').value;
			
// 			if(i ==document.frmGeneraDomiciliado.numReg.value)
// 				dom[j]    = dom[j] + '|';
// 			j++;
//     	}

//     }
    
    
    
//     document.getElementById('datosSeleccionados').value= dom.toString();
    
//     alert(dom.toString());
    
//     frmGeneraDomiciliado.datosSeleccionados.value = dom.toString();
//     frmGeneraDomiciliado.op.value = 'archivo';
//     frmGeneraDomiciliado.submit();
    
// 	domicilia.genDom(dom, idBancoDom, function(data){
		
// 		 iniciaMascara();
// 		var x=document.getElementById('domBtn');
// 		if(x==undefined)
// 			return;
// 		if(data[1] != "" && data[2] != "")
// 		{
// 			x.value = "Descargar";
// 			frmGeneraDomiciliado.path.value = data[2];
// 			frmGeneraDomiciliado.archivo.value = data[1];
// 		}
		
// 	})
	
// }
function validarBancos(){
	var check  = frmGeneraDomiciliado.selectedBanksList;
// 	var checado= false;
	for (var i = 0; i<check.length;i++){
		if(check[i].checked==true){
			return true;
		}
	}
	return false;
	
}
function jsSubmit(op){
	
	document.getElementById('op').value = op;
	var fechaFin = document.getElementById('idFechaFin').value;
	var fechaIni = document.getElementById('idFechaIni').value;
	
	var comboRIA = document.getElementById('cboRIA').value;
	
	if(op=="Generar" ||op=="ConsGenera"){
		
		if(validarBancos()!=true){
			alert("Debe seleccionar al menos una opcion de banco cliente");
			return;
		}
		
		var idBancoDom = frmGeneraDomiciliado.cboBancosDomicilia.value;
		if (idBancoDom == ""){
		 	alert("Seleccione Banco");
		 	return;
		}
		if(comboRIA==""){
			if(fechaFin=="" &&fechaIni==""){
				alert("Falta indicar fechas");
				return;
			}	
		}
	}if(op=="Consultar"){
		
		if(validarBancos()!=true){
			alert("Debe seleccionar al menos una opcion de banco cliente");
			return;
		}		
		if(comboRIA==""){
			if(fechaFin=="" &&fechaIni==""){
				alert("Falta indicar fechas");
				return;
			}	
		}			
	}
	
	mostrarMascara();
	frmGeneraDomiciliado.submit();
}

function jsDescarga(){
	document.getElementById('muestraGuardar').value='';
	document.getElementById('datosSeleccionados').value='';
	
    document.location="download.jsp?path="+frmGeneraDomiciliado.path.value+"&file="+frmGeneraDomiciliado.archivo.value;  
}

function markChangedMod(chkbox){	
 
  
  mostrarMascara();
  
  if (chkbox.checked){
  
    for (var i=0;i < document.frmGeneraDomiciliado.numReg.value ;i++) {
      var pTag1 = document.getElementById('domiciliadoBean['+i+'].modificado');
      pTag1.checked = true;
    }
  }
  else {
   
    for (var i=0;i < document.frmGeneraDomiciliado.numReg.value ;i++) {
      var pTag1 = document.getElementById('domiciliadoBean['+i+'].modificado');
      pTag1.checked = false;
    }
  }
 
iniciaMascara();
 
}

function buscaLlave(llave){
	var cadena = document.getElementById('datosSeleccionados');
	
	if(cadena !=undefined ){ 
		if(""==cadena.value ){
			return -1;
		}
		
		var llaves = cadena.value.split("&");
		if(llaves.length> 0){
			for(var i=0;i< llaves.length;i++){
		  
				if( llaves[i].indexOf(llave) != -1){//lo encontro
					return i;
		  		}
		  		if(llaves[i]=='')
		  			return -1;
		 	}  
			return -1;
		}else{
			return -1;
		}
	}
	
}

function reemplazaLlave(indice, llave){
	var cadena = document.getElementById('datosSeleccionados');
	
	if(cadena !=undefined ){
		var llaves = cadena.value.split("&");
		if(llaves.length> 0){
			if(indice ==-1){
				
				if(""==cadena.value)//si la cadena esta vacia
					llaves[0]= llave;
				else
					llaves.push(llave);
			}else
				llaves[indice]= llave;
			
			var strCadena='';
			
			for(var i=0;i< llaves.length;i++){
		  		if(i==0)
		  			strCadena = llaves[i];
		  		else
		  			strCadena = strCadena + '&' +llaves[i];
		 	}
			cadena.value = strCadena;
			return 0;
		}else{
			return -1;
		}
	}
}
function reemplazaLlaveEx(indice, llave){
	var cadena = document.getElementById('datosSeleccionados');
	
	if(cadena !=undefined ){ 
		var llaves = cadena.value.split("&");
		if(llaves.length> 0){
			if(indice ==-1){
				if(""==cadena.value)//si la cadena esta vacia
					llaves[0]= llave;
				else
					llaves.push(llave);
			}else
				llaves[indice]= llave;//reemplaza
			
			var strCadena='';
			
			for(var i=0;i< llaves.length;i++){
		  		if(i==0)
		  			strCadena = llaves[i];
		  		else
		  			strCadena = strCadena + '&' +llaves[i];
		 	}
			cadena.value = strCadena;
			
		}else{
			return -1;
		}
	}
}

function eliminaLlave(indice, llave){
	var cadena = document.getElementById('datosSeleccionados');
	
	if(cadena !=undefined ){ 
		var llaves = cadena.value.split("&");
		var arrDefinitivo = new Array();
		
		if(llaves.length> 0){
			for(var i=0;i< llaves.length;i++){
				if(i==indice){
					continue;
				}else{
					arrDefinitivo.push(llaves[i]);
				}
			}
			var strCadena='';
			
			for(var i=0;i< arrDefinitivo.length;i++){
				
		  		if(i==0)
		  			strCadena = arrDefinitivo[i];
		  		else
		  			strCadena = strCadena + '&' +arrDefinitivo[i];
		 	}
			cadena.value = strCadena;
			
		}else{
			return -1;
		}
	}
}
function validaCambio(obj, importe, contrato, recibo){
	  
	  mostrarMascara();
	  
	  var montoVal= obj.value *1;
	  var importeVal = importe *1;
// 	  var reciboVal =recibo*1;
	  contrato = contrato +'';
	  var checkName = 'check_' + contrato + '_' + recibo; 
	  var checkNameEx = 'checkEx_' + contrato + '_' + recibo;
	  
	  var pTag1 = document.getElementById(checkName);
	  var pTagEx = document.getElementById(checkNameEx);
	  if(pTag1!= undefined){
		  
		  
		  var llave= contrato + '_' + recibo;
		  obj.value
		  var valor = contrato + '_' + recibo +'_'+ obj.value+'_M';
		  var indice =buscaLlave(llave);
		  
		  if(importeVal != montoVal){
			  pTag1.checked = true;
			  var respuesta = reemplazaLlave(indice,valor);
			  pTagEx.checked = false;
		  }else{
			  if(pTagEx.checked != true)
				  if(indice !=-1)
					  	eliminaLlave(indice,valor);
			 pTag1.checked = false;
		  }
			  
	  }
	  
	iniciaMascara();
	 
}
function excluyeReg(obj, importe, contrato, recibo){
	  
	  mostrarMascara();
	  
	  var pTag1 = obj;
	  var llave= contrato + '_' + recibo;
	  var valor = contrato + '_' + recibo +'_'+ importe +'_X';
	  var indice =buscaLlave(llave);
	  
	  var checkName = 'check_' + contrato + '_' + recibo; 
	  
	  var pTagModif = document.getElementById(checkName);
	  
	  if(pTag1.checked == true){//agrega o modifica a la lista como excluido
		  reemplazaLlaveEx(indice,valor);
		  pTagModif.checked = false;
	  }else{//quita de la lista 
		  eliminaLlave(indice,valor);
	  }
	  
// 	  var montoVal= obj.value *1;
// 	  var importeVal = importe *1;
//	  var reciboVal =recibo*1;
	  contrato = contrato +'';
	  var checkName = 'check_' + contrato + '_' + recibo; 
	  
	  
	iniciaMascara();
	 
}
function markChangedExc(chkbox){
	  
	  mostrarMascara();
	  
	  if (chkbox.checked){
	  
	    for (var i=0;i < document.frmGeneraDomiciliado.numReg.value ;i++) {
	      var pTag1 = document.getElementById('domiciliadoBean['+i+'].excluir');
	      pTag1.checked = true;
	    }
	  }
	  else {
	   
	    for (var i=0;i < document.frmGeneraDomiciliado.numReg.value ;i++) {
	      var pTag1 = document.getElementById('domiciliadoBean['+i+'].excluir');
	      pTag1.checked = false;
	    }
	  }
	 
	iniciaMascara();
	 
	}

function buscaContrato(){
	elem1 = document.getElementById("divMascara");
    elem1.style.visibility="visible";
    
	var x=document.getElementById('row');
	if(x==undefined)
	{
		return;
	}
	var contrato=document.frmGeneraDomiciliado.txtBuscaContrato;
	if(contrato==undefined)
	{
		return;
	}else{
		if (contrato.value.toString().length == 0){
			return;	
		}
	}
	var existe = false;	
	var indiceCelda = -1;
	var indicePrimaNeta  = -1;
	var indiceRenglon = -1;
	
		
	for(ir=0; ir<x.rows.length; ir++)
	{//alert('entro for filas')
		for(ic=0;ic<x.rows[ir].cells.length;ic++)
		{//alert('entro en for de celdas')
			for(ie=0;ie<x.rows[ir].cells[ic].childNodes.length;ie++)
			{//alert('entro en for de child '+ x.rows[ir].cells[ic].childNodes[ie].name )
				if(x.rows[ir].cells[ic].childNodes[ie].name != undefined)
				{//alert('entro en	 if hijo ' + x.rows[ir].cells[ic].childNodes[ie].name.toString())
					if(x.rows[ir].cells[ic].childNodes[ie].name.indexOf("primaNeta")>-1) {		
						indiceCelda = ic;
						indicePrimaNeta = ie;
						indiceRenglon = ir;				
					}
					if(x.rows[ir].cells[ic].childNodes[ie].name.indexOf("contrato")>-1){
						if (x.rows[ir].cells[ic].childNodes[ie].value.toString().search(contrato.value.toString()) != -1 ){
							existe = true;
						}
					}
				}
			}
		}
		if (existe ){
			if (indicePrimaNeta != -1 ){
				x.rows[ir].cells[indiceCelda].childNodes[indicePrimaNeta].style.backgroundColor='#FFFF99';
				x.rows[ir].cells[indiceCelda].childNodes[indicePrimaNeta].focus();
				return;
			}
		}
	}
	alert ('No se encontro contrato: '  + contrato.value.toString()) ;
}
function validarBotones(){
	var op = document.getElementById('op').value;
	var descarga = document.getElementById('muestraGuardar').value;
	if(descarga !="")
		jsDescarga();
// 		document.location="download.jsp?path="+frmGeneraDomiciliado.path.value+"&file="+frmGeneraDomiciliado.archivo.value;
}
</script>
</head>
<body onLoad="iniciaMascara();validarBotones();">

<div id="divMascara" style="width:100%; height:100%;position: absolute; top:0; left:0;text-align:center;opacity:0.5;filter:alpha(opacity=50); background-color: #000000;">
		<table width="100%" height="100%" border="0" cellpadding="0" cellspacing="0">
			<tr>
				<td valign="middle" align="center">
					<table border="0" cellpadding="0" cellspacing="0">
						<tr><td><img src="<%=request.getContextPath()%>/images/Ventana_procesando.gif"></td></tr>
						<tr><td align="left"><font class="textSub">Cargando página...</font></td></tr>
					</table>
				</td>
			</tr>
		</table>
	</div>
	
	<div id="divBody">
	
	
<html:form method="POST" action="/mdoProcesos/cobros/GeneraDomiciliado">
  
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
  	<tr>
    	<td>
        	<table width="100%" border="0" cellspacing="0" cellpadding="0">
          	<tr>
            	<td class="TitPrinc" align="center"><bean:message key="generaDomiciliado.tituloprincipal"/></td>
          	</tr>
        	</table>
    	</td>      
    </tr>
    <tr>
    	<td>&nbsp;</td>      
    </tr>
    
    <tr>
    	<td>      
        	<table width="100%" border="0" cellspacing="0" cellpadding="0">
          		<tr>
		    		<td colspan="6" class="SubTit"><bean:message key="generaDomiciliado.datosExtraccion"/></td>
		  		</tr>
          		       
             	<tr>
             		<td class="datos"><bean:message key="generaDomiciliado.bancosCliente"/></td>
	          		<td colspan="5">
			            <logic:iterate id="item" property="allBanks" name="frmGeneraDomiciliado">
						   <html:multibox  property="selectedBanksList">
						      <bean:write name="item" property="value"/>
						   </html:multibox>
						   <bean:write name="item" property="label"/> &nbsp; &nbsp; &nbsp;
						</logic:iterate>            
	          		</td>    
	          		 
	          	</tr>
	          	
	          	<tr>        
	          		<td class="datos"><bean:message key="generaDomiciliado.tipoCuenta"/></td>
            		<td width="10%">
			            <html:select property="cboTipoCuenta" style="Width:120px;">
			            	<html:optionsCollection property="lstTipoCuenta" label="nombre" value="valor"/>
			            </html:select>
            		</td>
            		<td class="datos" width="5%"><bean:message key="generaDomiciliado.ria"/></td>
            		<td colspan="3">
			            <html:select property="cboRIA" style="Width:90px;">
			            	<html:optionsCollection property="lstRIA" label="nombre" value="valor"/>
			            </html:select>
            		</td>            		             	
            	</tr>
	          	
	          	<tr> 
            		
            		<td class="datos"><bean:message key="generaDomiciliado.fechaExigibilidad"/></td>
            		<td class="datos"><bean:message key="generaDomiciliado.fecha_exigibilidad_inicio"/></td>
		            <td class="datos" colspan="2">
		              <html:text property="txtFechaExIni" styleId="idFechaIni" size="13" readonly="true" styleClass="datosTxtEntrada"/>&nbsp;
		              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario" border="0"/>              
		                <script type="text/javascript">
		                  Calendar.setup({
		                  inputField     :    "idFechaIni",
		                  ifFormat       :    "%d/%m/%Y",
		                  button         :    "imgCalendario"});
		                </script>
		            </td>
		            <td class="datos" width="5%"><bean:message key="generaDomiciliado.fecha_exigibilidad_fin"/></td>
		            <td class="datos">
		              <html:text property="txtFechaExFin" styleId="idFechaFin" size="13" readonly="true" styleClass="datosTxtEntrada"/>
		              <img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario2" border="0"/>              
		                <script type="text/javascript">
		                  Calendar.setup({
		                  inputField     :    "idFechaFin",
		                  ifFormat       :    "%d/%m/%Y",
		                  button         :    "imgCalendario2"});
		                </script>
		            </td>     
		            	 	                          
	          </tr>
	      </table>
        
      </td>
    </tr>
    
    <tr>  
      <td>
        <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
		    <td class="SubTit" colspan="6"> <bean:message key="generaDomiciliado.datosCliente"/></td>
		  </tr>		  
		  
		  
		   <tr>
            <td class="datos"><bean:message key="generaDomiciliado.nombre"/></td>
            <td>  
              <html:text property="txtNombre" onkeypress="keyPressStr2(0)" size="30"></html:text>
            </td>
            <td class="datos"><bean:message key="generaDomiciliado.paterno"/></td>
            <td>  
              <html:text property="txtPaterno" onkeypress="keyPressStr2(0)" size="30"></html:text>
            </td>
            <td class="datos"><bean:message key="generaDomiciliado.materno"/></td>
            <td>  
              <html:text property="txtMaterno" onkeypress="keyPressStr2(0)" size="30"></html:text>
            </td>
          </tr>
		  
          <tr>              
            <td class="datos"><bean:message key="generaDomiciliado.contrato"/></td>
            <td>
              <html:text property="txtContrato" size="20" styleClass="datosTxtEntrada"/>
            </td> 
            
          	<td class="datos"><bean:message key="ProcesosContables.cartera"/></td>
            <td colspan="3">
            	<html:select property="cboCartera" style="Width:160px;">
                	<html:optionsCollection property="lstCarteras" label="nombre" value="valor"/>
                </html:select>
            </td>
          </tr>
			<tr>
		      <td colspan="2">
		        <table border="0">
		          <tr>
		            <td align="left">
		              <html:button property="btnConsultar" value="Consultar" styleClass="boton" onclick="jsSubmit('Consultar')"/>
		          	</td>
		          	<td align="left">              
		              <html:button property="btnLimpiar" value="Limpiar" styleClass="boton" onclick="jsSubmit('Limpiar')"/>
					</td>
		          </tr>
		        </table>
		      </td>      
		    </tr>
          <tr>
		    <td colspan="6">&nbsp; </td>
		  </tr>			  		    
          <tr>
		    <td class="SubTit" colspan="6"> <bean:message key="generaDomiciliado.Genera"/></td>
		  </tr>			  
          <tr>
          	<td colspan="2">
		        <table border="0">
		          <tr>
		          	<td class="datos" >
			        	<bean:message key="generaDomiciliado.banco"/>
			        </td>
			        <td >
			        	<html:select property="cboBancosDomicilia" style="Width:150px;" >
			            	<html:optionsCollection property="lstBancosDomicilia" label="nombre" value="valor"/></html:select>    
				    </td>
				  </tr>
				  <tr>
					  
			          	<logic:notEqual name="frmGeneraDomiciliado" property="muestraGenerar" value="S">
						    <td align="left" colspan="2">
						    	<html:button property="btnConsultar" value="Consultar / Generar"  styleClass="botonCierre" onclick="jsSubmit('ConsGenera')" />
						    </td>  	 
					    </logic:notEqual>       
					    <logic:equal name="frmGeneraDomiciliado" property="muestraGenerar" value="S">
						    <td colspan="2">
					            <html:button property="btnGenerar" value="Generar" styleClass="boton" onclick="jsSubmit('Generar')" styleId="domBtn"/>	        	                                
				            </td>
						</logic:equal>
		          </tr>
		        </table>
		      </td>     
          </tr>               
          <tr>
            <td colspan="6" class="datos" align="center"><bean:write name="frmGeneraDomiciliado" property="msg"/></td>
          </tr>  
        </table>
        
      </td>      
    </tr>
    <tr>
      <table  width="100%" border="0">
      <logic:notEmpty name="frmGeneraDomiciliado" property="orderList">
          <tr>
		    <td class="SubTit" colspan="10"> <bean:message key="generaDomiciliado.buscaContrato"/></td>
		  </tr>	               
          <tr>
          	<td align="left" width="50px">
          		<html:text property="txtBuscaContrato"  size="15" ></html:text>
          	</td>
            <td align="left" width="50px">
	          	<html:button property="btnBuscaCont" value="Buscar" styleClass="boton" onclick="buscaContrato();iniciaMascara();" styleId="domBtn"/>
	        </td>
	        <td>&nbsp;</td>  
	        <td>&nbsp;</td>  
	        <td>&nbsp;</td>  
	        <td>&nbsp;</td>  
	        <td>&nbsp;</td>  
	        <td>&nbsp;</td>  
	        <td>&nbsp;</td>  
	        <td>&nbsp;</td>  
          </tr>   
          </logic:notEmpty>
      </table>
    </tr>
    <tr height="15">
      <td></td>      
    </tr>
    <tr>
        <td>
          <table width="920" align="center" border="0" cellspacing="0" cellpadding="0">  

	        <tr>
	          <td>
	            <div style="width:1200px; height:160px; overflow: auto;">
	            
           			<display:table name="frmGeneraDomiciliado.orderList" 
           							pagesize="15000" 
           							id="row" 
           							class="EstiloFM" 
           							style="datosConFondo" 
		    						requestURI="/mdoProcesos/cobros/GeneraDomiciliado" style="Width:1000px; text-align: center;">
				    	
				    	<display:column title="contrato" property="contrato" style="text-align: center;" />
				    	
						<display:column title="nombre" property="nomCompleto" style="text-align: center;" />
						
						<display:column title="fechaExigibilidad" property="fechaExigibilidad" style="text-align: center;" />
						
						<display:column title="numeroRecibo" property="numeroRecibo" style="text-align: center;" />
						
						<display:column title="Prima Neta" style="text-align: center;" >
							<html:text size="13" maxlength="14" name ="row" property="primaNeta"
		                   		styleClass="datosTxtEntrada"  
		                   		onchange="jsDepuraDecimal(this);"
		                   		onblur="validaCambio(this,${row.importe}, '${row.contrato}', ${row.numeroRecibo});"
		                   	/>
		                   	
						</display:column>
						<display:column title="Modificado" style="text-align: center;" >
								<html:checkbox name="row" property="modificado" value="N" disabled="true" styleId="check_${row.contrato}_${row.numeroRecibo}"/>
						</display:column>	
						<display:column title="Excluir" style="text-align: center;" >
								<html:checkbox name="row" property="excluir" value="N" styleId="checkEx_${row.contrato}_${row.numeroRecibo}"
									onclick="excluyeReg(this,'${row.importe}', '${row.contrato}', ${row.numeroRecibo});"
									/>
								<html:hidden name="row" property="contrato" />
						</display:column>
		  			</display:table>
			    </div>
		      </td>
	        </tr>	        
          </table>
        </td>
	  </tr>   
  </table>  
  <html:hidden property="op"/>
  <html:hidden property="muestraGuardar" styleId="muestraGuardar"/>
  <html:hidden property="archivo"/>
  <html:hidden property="path"/>
  <html:hidden property="numReg"/>
  <html:hidden property="datosSeleccionados" styleId="datosSeleccionados"  />
</html:form>
</div>
</body>
</html>

