<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/niveles.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'></script>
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

function validaCambioEst(){
	var nivelOriginal= 0;
	var nivelFinal = 0;

	if(frmDatosUsuCom.cambioNiveles.value == "CambioNivel"){
			 
		if(frmDatosUsuCom.cboNivel3.value != "")
			nivelFinal = 3;
		else if(frmDatosUsuCom.cboNivel2.value != "")
			nivelFinal = 2;
		else if(frmDatosUsuCom.cboNivel1.value != "")
			nivelFinal = 1;
	
		if(frmDatosUsuCom.nivel3Original.value != "")
			nivelOriginal = 3;
		else if(frmDatosUsuCom.nivel2Original.value != "")
			nivelOriginal = 2;
		else if(frmDatosUsuCom.nivel1Original.value != "")
			nivelOriginal = 1;

		if((nivelOriginal-1) == nivelFinal){
			//alert("cumple");
			//cambioNiveles= "SinCambio";
			return true;
			}
		else{
			if(nivelOriginal == 0 )
				return true;
			else
			//alert("no cumple");
				return false;
			}
	}else if(frmDatosUsuCom.cambioNiveles.value == "ValoresIniciales")
		return true;
	else{
		frmDatosUsuCom.cambioNiveles.value ="SinCambios";
		return true;
	}

} 
function jsSubmit(op){
	if(!validarCambioNiveles())
		return;
	if(frmDatosUsuCom.cboNivel1.value == -1){
		if(! confirm("Se creara una oficina asociada a este usuario, desea continuar?")){
			
			return false;
		}else
			frmDatosUsuCom.cambioNiveles.value = "";
 	}
	if (!validaCambioEst()){
		alert('En cambio de oficina favor de mantener el mismo nivel');
		return false;
	}
	if (!manipulaObj("txtNombreUsuario,cboPerfil, cboStatusUsuario, txtPassword, txtConfirmacionPassword, txtNombre,"+ 
      "txtRfc, radCabecera, cboCanal, cboCalle, txtCalle, txtNoExt, txtCp, cboColonia, radVisible", document.frmDatosUsuCom, "V")) { 
	    frmDatosUsuCom.op.value = op;
	    obtenTarifas();
	    obtenRamos();
	    fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	    frmDatosUsuCom.submit();
  	}
}

function jsRegresar(){
	document.location.href = '/siafa/usuarios/consUsuCom.do?op=init'
}

function insertar() {
    obj=document.getElementById('cboTarifasDisponibles');
    if (obj.selectedIndex==-1) return;
    valor=obj.value;
    txt=obj.options[obj.selectedIndex].text;
    obj.options[obj.selectedIndex]=null;
    obj2=document.getElementById('cboTarifasAsignadas');
    opc = new Option(txt,valor);
    eval(obj2.options[obj2.options.length]=opc);
}
function eliminar(){
    obj2=document.getElementById('cboTarifasAsignadas');
    if (obj2.selectedIndex==-1) return;
    valor=obj2.value;
    txt=obj2.options[obj2.selectedIndex].text;
    obj2.options[obj2.selectedIndex]=null;
    obj1=document.getElementById('cboTarifasDisponibles');
    opc = new Option(txt,valor);
    eval(obj1.options[obj1.options.length]=opc);
}
function vaciar() {
  obj2 = document.getElementById('cboTarifasAsignadas');
  num = obj2.options.length;
  for (i=num-1; i>=0; i--) {
    txt=obj2.options[i].text;
    valor=obj2.options[i].value;
    obj2.options[i]=null;
    obj=document.getElementById('cboTarifasDisponibles');
    opc = new Option(txt,valor);
    eval(obj.options[obj.options.length]=opc);
  }
}
function todos() {
  obj2 = document.getElementById('cboTarifasDisponibles');
  num = obj2.options.length;
  for (i=num-1; i>=0; i--) {
    txt=obj2.options[i].text;
    valor=obj2.options[i].value;
    obj2.options[i]=null;
    obj=document.getElementById('cboTarifasAsignadas');
    opc = new Option(txt,valor);
    eval(obj.options[obj.options.length]=opc);
  }
}

//funciones para ramos
function insertarRamo() {
    obj=document.getElementById('cboRamosDisp');
    if (obj.selectedIndex==-1) return;
    valor=obj.value;
    txt=obj.options[obj.selectedIndex].text;
    obj.options[obj.selectedIndex]=null;
    obj2=document.getElementById('cboRamosAsignado');
    opc = new Option(txt,valor);
    eval(obj2.options[obj2.options.length]=opc);
}
function eliminarRamo(){
    obj2=document.getElementById('cboRamosAsignado');
    if (obj2.selectedIndex==-1) return;
    valor=obj2.value;
    txt=obj2.options[obj2.selectedIndex].text;
    obj2.options[obj2.selectedIndex]=null;
    obj1=document.getElementById('cboRamosDisp');
    opc = new Option(txt,valor);
    eval(obj1.options[obj1.options.length]=opc);
}
	function vaciarRamos() {
	  obj2 = document.getElementById('cboRamosAsignado');
	  num = obj2.options.length;
	  for (i=num-1; i>=0; i--) {
	    txt=obj2.options[i].text;
	    valor=obj2.options[i].value;
	    obj2.options[i]=null;
	    obj=document.getElementById('cboRamosDisp');
	    opc = new Option(txt,valor);
	    eval(obj.options[obj.options.length]=opc);
	  }
	}
	function todosRamos() {
	  obj2 = document.getElementById('cboRamosDisp');
	  num = obj2.options.length;
	  for (i=num-1; i>=0; i--) {
	    txt=obj2.options[i].text;
	    valor=obj2.options[i].value;
	    obj2.options[i]=null;
	    obj=document.getElementById('cboRamosAsignado');
	    opc = new Option(txt,valor);
	    eval(obj.options[obj.options.length]=opc);
	  }
	}
	function validarCambioNiveles(){
		var nivel1 = document.getElementById('dspNivel1');
		var nivel2 = document.getElementById('dspNivel2');
		var nivel3 = document.getElementById('dspNivel3');
		var dependencia = document.getElementById('cboDependencia');
		
		var nivel1Orig= document.getElementById('dspNiv1Original');
		var nivel2Orig= document.getElementById('dspNiv2Original');
		var nivel3Orig= document.getElementById('dspNiv3Original');
		
		if(nivel1.value ==nivel1Orig.value){//si no cambio la oficina
			return true;
		}else{//cambio de oficina
			if(nivel2.value == nivel2Orig.value){
				return true;
			}else{//cambio asesor
				if(nivel1Orig.value!=''){//tiene oficina
					//No se asigno dependencia
					if(dependencia.value==nivel2Orig.value){
						
						if (confirm("No designo dependencias, confirma la desvinculacion de los niveles inferiores?")) {
							return true
						}
						else{
							return false;
						}
					}	
					if(nivel3Orig.value !='' && nivel3.value =='' ){
						alert('No se permite cambio de nivel en prescriptor');
						return;
					}
				}
				
				return true;
			}
		}
	}
function jsNiveles(op,target)
{//alert(op.valueOf());
	if(op == "" || op == -1)
		return;
	var nivel3 = document.getElementById('cboNivel3');
	if(target == 'dspNivel2')//Selecciono oficina
	{
		niveles.getNv2(op.value,function(dwrs){fill(dwrs,target)});
		dwr.util.removeAllOptions('dspNivel3');
		
	}
  	
	if(target == 'dspNivel3')//selecciono asesor
	{
  		//niveles.getNv3(op.value,function(dwrs){fill(dwrs,target)});
  		//niveles.getNv3(op.value,function(dwrs){fill(dwrs,target)});
 		nivel3.value= "";
//   		nivel4.value= "";
// 		nivel5.value= "";
	}
	/*if(target == 'dspNivel4')
	{
  		niveles.getNv4(op.value,function(dwrs){fill(dwrs,target)});
		dwr.util.removeAllOptions('dspNivel5');
	}
	if(target == 'dspNivel5')
  		niveles.getNv5(op.value,function(dwrs){fill(dwrs,target)});
	*/
	
	//Se valida si venia con oficina para marcarlo como cambio de nivel
	if(frmDatosUsuCom.nivel3Original.value == "" && 
			frmDatosUsuCom.nivel2Original.value == "" && 
				frmDatosUsuCom.nivel1Original.value == ""){
		frmDatosUsuCom.cambioNiveles.value = "ValoresIniciales";
		//alert('Campos vacios');
	}else{
		frmDatosUsuCom.cambioNiveles.value = "CambioNivel";
		var nivel1Orig= document.getElementById('dspNiv1Original');
		
		if(target == 'dspNivel2' && op.value!=nivel1Orig.value &&frmDatosUsuCom.nivel3Original.value == ""){
			alert("En cambio de oficina debe seleccionar la dependencia antes de guardar");
		}
	}
		
	//alert(frmDatosUsuCom.cambioNiveles.value);
}

function fill(dwrs,target)
{
	if (dwrs != null && typeof dwrs == 'object')
	{
		dwr.util.removeAllOptions(target);
		dwr.util.addOptions(target, dwrs, 
		function(dwrs)
		{
		  	var anOption = document.createElement("OPTION") 
			var comboTest = document.getElementById(target);
			anOption.text = dwrs.nombre; 
			anOption.value = dwrs.valor;
			comboTest.options.add(anOption);
		});
	} 
}


function obtenTarifas(){		
  //guarda los elementos en un hidden field, separado por pipes
  obj2 = document.getElementById('cboTarifasAsignadas');
  frmDatosUsuCom.hidLstTarifas.value = '';
  var strTar = '';
  for(var i=0; i < obj2.options.length; i++){  
	strTar += obj2.options[i].value + '|';		
  }	
  frmDatosUsuCom.hidLstTarifas.value = strTar;
}
 function obtenRamos(){		
  //guarda los elementos en un hidden field, separado por pipes
  obj2 = document.getElementById('cboRamosAsignado');
  frmDatosUsuCom.hidLstRamos.value = '';
  var strTar = '';
  for(var i=0; i < obj2.options.length; i++){  
	strTar += obj2.options[i].value + '|';		
  }	
  frmDatosUsuCom.hidLstRamos.value = strTar;
}
</script>
</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/comercial/datosUsuCom" >
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
            <td class="TitPrinc" align="center"><bean:message key="estrComercial.titulo"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <br> 
  <table width="80%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
            <td class="Negrita" align="center" width="50%"> NOMBRE: &nbsp
            <bean:write name="frmDatosUsuCom" property="txtNombre"/> &nbsp;
            <bean:write name="frmDatosUsuCom" property="txtPaterno"/> &nbsp;
            <bean:write name="frmDatosUsuCom" property="txtMaterno"/>&nbsp;
            </td>
            <td class="Negrita" align="center" width="30%">EMAIL: &nbsp;
            <bean:write name="frmDatosUsuCom" property="bean.datosPerNiveles.EMail"/>
            </td>
            <td class="Negrita" align="center" width="20%">PERFIL: &nbsp;
            <bean:write name="frmDatosUsuCom" property="descripcionPerfil"/>
            </td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <br> 
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">   
    <tr>
  	  <td>
   	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="catusuario.asignartarifas"/></td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  </br>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td><div align="right">
        <html:select name="frmDatosUsuCom" property="cboTarifasDisponibles"  style="Width:400px; height :105px;" styleClass="datosTxtEntrada" multiple="true">
          <html:optionsCollection name="frmDatosUsuCom" property="lstTarifasDisponibles" label="nombre" value="valor"/>
        </html:select></div>
      </td>
      <td>
        <div align="center">
          <html:button property="btnConsultar" value="Todos" styleClass="boton" onclick="todos()"/><br>
          <html:button property="btnConsultar" value="Inserta >>" styleClass="boton" onclick="insertar()"/><br>
          <html:button property="btnConsultar" value="<<Borrar" styleClass="boton" onclick="eliminar()"/><br>
          <html:button property="btnConsultar" value="Vaciar" styleClass="boton" onclick="vaciar()"/>
        </div>
      </td>
      <td>
        <div align="center">
          
        </div>
      </td>
      <td>
        <html:select name="frmDatosUsuCom" property="cboTarifasAsignadas"  style="Width:400px; height :105px;" styleClass="datosTxtEntrada" multiple="true">
          <html:optionsCollection name="frmDatosUsuCom" property="lstTarifasAsignadas" label="nombre" value="valor"/>
        </html:select>
      </td>
    </tr>    
  </table>
  <br>
    <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">   
    <tr>
  	  <td>
   	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="estrComercial.asignarRamos"/></td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  </br>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td align="right"><div align="right">
        <html:select name="frmDatosUsuCom" property="cboRamosDisp"  style="Width:200px; height :105px;" styleClass="datosTxtEntrada" multiple="true">
          <html:optionsCollection name="frmDatosUsuCom" property="lstRamosDisp" label="nombre" value="valor"/>
        </html:select></div>
      </td>
      <td align="left" style="Width:150px;">
        <div align="center">
          <html:button property="btnConsultar" value="Todos" styleClass="boton" onclick="todosRamos()"/><br>
          <html:button property="btnConsultar" value="Inserta >>" styleClass="boton" onclick="insertarRamo()"/><br>
          <html:button property="btnConsultar" value="<<Borrar" styleClass="boton" onclick="eliminarRamo()"/><br>
          <html:button property="btnConsultar" value="Vaciar" styleClass="boton" onclick="vaciarRamos()"/>
        </div>
      </td>
      <td>
        <div align="center">
          
        </div>
      </td>
      <td>
        <html:select name="frmDatosUsuCom" property="cboRamosAsignado"  style="Width:200px; height :105px;" styleClass="datosTxtEntrada" multiple="true">
          <html:optionsCollection name="frmDatosUsuCom" property="lstRamosAsignados" label="nombre" value="valor"/>
        </html:select>
      </td>
    </tr>    
  </table>
  <br>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
  	  <td>
   	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="catusuario.estructuraorg"/></td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr height="25">
      <td class="datos" width="100px"><bean:message key="catusuario.pais"/></td> 
      <td>
        <html:select property="cboPais" style="Width:100px;" styleClass="datosTxtEntrada">
          <html:optionsCollection name="frmDatosUsuCom" property="lstPais" label="nombre" value="valor"/>
        </html:select><span class="pestana">*</span>
      </td>
      <td class="datos"><bean:message key="catusuario.compania"/></td> 
      <td>
        <html:select property="cboCompania" style="Width:170px;" styleClass="datosTxtEntrada">
          <html:optionsCollection name="frmDatosUsuCom" property="lstCompania" label="nombre" value="valor"/>
        </html:select><span class="pestana">*</span>
      </td>
      <td class="datos">
      </td>
      <td class="datos">
      </td>
      <td class="datos"><bean:message key="catusuario.visible"/><span class="pestana">*</span></td>
      <td class="datos">
        <bean:message key="catusuario.si"/>&nbsp;&nbsp;<html:radio property="radVisible" title="SI" style="vertical-align:bottom" value="S"/><br>
        <bean:message key="catusuario.no"/><html:radio property="radVisible" title="NO" style="vertical-align:bottom" value="N"/>
      </td>
      <td class="datos"><bean:message key="catusuario.asignaDependencia"/>&nbsp;&nbsp;&nbsp;&nbsp;</td> 
      <td>
        <html:select name="frmDatosUsuCom"  property="cboDependencia" styleId="cboDependencia" style="Width:200px;" styleClass="datosTxtEntrada">
          <html:optionsCollection name="frmDatosUsuCom" property="lstDependencia" label="nombre" value="valor"/>
        </html:select>
      </td>
    </tr>
    <tr height="25">
      <td colspan="10">
        <table>
          <tr>
            <td class="datos">Oficina</td>
            <td>
              <html:select name="frmDatosUsuCom" property="cboNivel1" styleId="dspNivel1"  title="Oficina"  onchange="jsNiveles(this, 'dspNivel2');" style="Width:165px;">
              	<html:optionsCollection name="frmDatosUsuCom" property="lstNivel1" label="nombre" value="valor"/>
              	<logic:empty name="frmDatosUsuCom" property="cboNivel1">
                	<html:option  value="-1">-Crea Oficina</html:option>
                </logic:empty>
              </html:select>
            </td>
            <td class="datos">Asesor</td>
            <td>
              <html:select name="frmDatosUsuCom" property="cboNivel2" styleId="dspNivel2" title="Asesor" onchange="jsNiveles(this, 'dspNivel3');" style="Width:165px;">
                <html:optionsCollection name="frmDatosUsuCom" property="lstNivel2" label="nombre" value="valor"/>
              </html:select>
            </td>
            <td class="datos">Prescriptor</td>
            <td>
              <html:select name="frmDatosUsuCom" property="cboNivel3" title="Prescriptor" styleId="dspNivel3" onchange="jsNiveles(this, 'dspNivel4');" style="Width:165px;">
                <html:optionsCollection name="frmDatosUsuCom" property="lstNivel3" label="nombre" value="valor"/>
              </html:select>
            </td>
            <td class="datos">Desvincular</td>
            <td><html:checkbox property="chkDesvincular" styleId="chkDesvincular" ></html:checkbox>
            </td>            
<%--            <td class="datos">Agente</td>--%>
<%--            <td>--%>
<%--              <html:select name="frmDatosUsuCom" property="cboNivel4" title="Agente" styleId="dspNivel4" onchange="jsNiveles(this, 'dspNivel5');" style="Width:165px;">--%>
<%--                <html:optionsCollection name="frmDatosUsuCom" property="lstNivel4" label="nombre" value="valor"/>--%>
<%--              </html:select>--%>
<%--            </td>--%>
<%--            <td class="datos">Tramitador</td>--%>
<%--            <td>--%>
<%--              <html:select name="frmDatosUsuCom" property="cboNivel5" title="Tramitador" onchange="" styleId="dspNivel5" style="Width:165px;">--%>
<%--                <html:optionsCollection name="frmDatosUsuCom" property="lstNivel5" label="nombre" value="valor"/>--%>
<%--              </html:select>--%>
<%--            </td>--%>
            
          </tr>
        </table>      
      </td>      
    </tr>    
  </table>
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">  
    <tr height="20">
      <td colspan="6" align="center" class="Estilo3"><bean:write name="frmDatosUsuCom" property="msg"/></td>
    </tr>  
    <logic:messagesPresent>
		<html:messages id="error">
			<tr>
				<td class="Estilo3"><bean:write name="error" />
				</td>
			</tr>
		</html:messages>
	</logic:messagesPresent>
    <tr>
      <td colspan="6">
        <table width="95%" height="54">
          <tr>
            <td width="88%">&nbsp;</td>
            <td width="5%">
            	<html:button property="btnConsultar" value="Consultar" styleClass="boton" onclick="jsRegresar()"/>
            </td> 
            <td width="2">&nbsp;&nbsp;</td>           
            <td width="5%">
            <html:button property="btnConsultar" value="Guardar" styleClass="boton" onclick="jsSubmit('guardar')"/>
            </td>
          </tr>               
        </table>
      </td>
    </tr>
  </table>
  <html:hidden property="op"/> 
  <html:hidden property="idDatosPerNivel"/>
  <html:hidden property="idUsuario"/>
  <html:hidden property="hidLstTarifas"/>
  <html:hidden property="hidLstRamos"/>
  <html:hidden  property="nivel1Original" styleId="dspNiv1Original"/>
  <html:hidden  property="nivel2Original" styleId="dspNiv2Original"/>
  <html:hidden  property="nivel3Original" styleId="dspNiv3Original"/>
  <html:hidden  property="nivel4Original" styleId="dspNiv4Original"/>
  <html:hidden  property="nivel5Original" styleId="dspNiv5Original"/>
  <html:hidden  property="cambioNiveles" value=""/>
  
<!--   <html:hidden property="cboNivel4" styleId="cboNivel4"/> -->
<!--   <html:hidden property="cboNivel5" styleId="cboNivel5"/> -->
</html:form>
</body>
</html>