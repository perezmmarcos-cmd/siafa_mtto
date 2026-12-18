<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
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
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}


function jsClean(){
	frmRefCobra.txtNombre.value = "";
	frmRefCobra.txtPaterno.value = "";
	frmRefCobra.txtMaterno.value = "";
	frmRefCobra.cboTipoTel1.value = "";
	frmRefCobra.txtLada.value = "";
	frmRefCobra.txtTelefono.value = "";
	frmRefCobra.txtExt.value = "";
	frmRefCobra.cboCalle.value = "";
	frmRefCobra.txtDir_mod.value = "";
	frmRefCobra.txtExt_mod.value = "";
	frmRefCobra.txtInt_mod.value = "";
	frmRefCobra.txtCp_mod.value = "";
	frmRefCobra.cboEdo.value = "";
	frmRefCobra.cboCiu.value = "";
	frmRefCobra.cboColonia.value = "";
}


function fill(dwrs,target){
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

function jsValidaCP(campo){
	var CP =  campo.value;
  	CP =  new String (CP);
  
  	target=new Array ('dspCds','dspCols','dspEdos');
  	catalogos.mkCd2(CP, function(dwrs){fill(dwrs,target[0])});
  	catalogos.mkCol2(CP, function(dwrs){
		fill(dwrs,target[1])
		if(document.getElementById(target[1]).options.length == 0)
		{
			alert('No existe el Codigo Postal');
			campo.focus();
		}
	});
	catalogos.mkEdo2(CP, function(dwrs){fill(dwrs,target[2])});
}

function jsMetodoValida(campo){
	if(jsVerficaCeros(campo)){jsValidaCP(campo);}
}

function jsValidaLongitudTel(aux){
		var digitos = 0;
		var lada;
		var telefono;
			
		if(aux == 1 ){
			 lada =  frmActualizarDomicilio.txtLada1.value;
			 telefono =  frmActualizarDomicilio.txtTel1_mod.value;
		}
		if(aux == 2 ){
			 lada =  frmActualizarDomicilio.txtLada2.value;
			 telefono =  frmActualizarDomicilio.txtTel2_mod.value;
		}
			
		lada = new String (lada);
		lada = trim(lada);

		telefono = new String (telefono);
		telefono = trim(telefono);
		if (lada.length>0 || telefono.length>0)
		{
			digitos = Number(lada.length) + Number(telefono.length);
			if(digitos < 10 || digitos > 10){
				if(aux == 1 ){
				  frmActualizarDomicilio.txtLada1.value = "";
				  frmActualizarDomicilio.txtTel1_mod.value = "";
				  frmActualizarDomicilio.txtLada1.focus();
				}
				if(aux == 2 ){
				 frmActualizarDomicilio.txtLada2.value = "";
				 frmActualizarDomicilio.txtTel2_mod.value = "";
				 frmActualizarDomicilio.txtLada2.focus();
				}
				return false;
			}
			return true;
		}
		return false;
}


 function jsColocarDatos(id_accesorio){
	document.getElementById("idProsOper").value;
	document.getElementById("id_accesorio").value = id_accesorio;
	document.getElementById("op").value="llenar";
	document.forms[0].submit();
 }

  function jsGuardar(){
	document.getElementById("estadoPuente").value =document.getElementById("dspEdos").value;
	document.getElementById("ciudadPuente").value = document.getElementById("dspCds").value;
	document.getElementById("idProsOper").value;
	document.getElementById("id_accesorio").value;
	document.getElementById("op").value="guardar";
	document.forms[0].submit();
 }
 
   function jsEliminar(){
	document.getElementById("idProsOper").value;
	document.getElementById("id_accesorio").value;
	document.getElementById("op").value="eliminar";
	document.forms[0].submit();
 }

</script>

</head>
<body leftmargin="0" marginwidth="" class="GridItem" onLoad="jsLoad();" onKeyDown="javascript:jsVerificarF5()">
<html:errors/>

<html:form method="POST" action="/RefCobranza">
<table align="center" width="95%">
  <tr class="pestana" align="center">
    <td>
      <table width="100%">
        <tr>
          <td colspan="4" align="center" class="TitPrinc"><bean:message key="cobranza.referencias"/></td>
        </tr>
      </table>
    </td>
  </tr>
  <tr>
	<td width="100%">
	  <table width="95%" border="0" align="center">
	    <tr>
	      <td align="right">
	      	<table>
	      	  <tr>
	      	  	<td class="datos">Referencias Cobranza</td>
		      	<td class="datosDinamicos3"><bean:write name="frmRefCobra" property="contrato"/></td>
		      	<td class="datosDinamicos3"><bean:write name="frmRefCobra" property="cliente"/></td>
	      	  </tr>
	      	</table>
	      </td>
	    </tr>
		<tr>
          <td>
            <table width="95%"  border="0" align="center" cellpadding="0" cellspacing="0">
              <tr>
                <td colspan="6" class="SubTit"><bean:message key="catusuario.datospersonales"/></td>
              </tr>
              <tr>
                <td class="datos"><bean:message key="criterios.paterno"/></td>
                <td width="200px">
                  <html:text property="txtPaterno" maxlength="30" title="Paterno" onkeypress="keyPressStr2(0);" />
                  <span class="Estilo3">*</span>
                </td>
                <td class="datos"><bean:message key="criterios.materno"/></td>
                <td width="200px">
                  <html:text property="txtMaterno" maxlength="30" title="Materno" onkeypress="keyPressStr2(0);" />
                </td>
                <td class="datos"><bean:message key="criterios.nombre" /></td>
                <td width="200px">
              	<html:text property="txtNombre" maxlength="45"  title="Nombre" onkeypress="keyPressStr2(0);" />
                  <span class="Estilo3">*</span>
                </td>
              </tr>
            </table>
          </td>
         </tr>

        <tr>
          <td>
          	<table width="95%"  border="0" align="center" cellpadding="0" cellspacing="0">
          	  <tr>
                <td class="SubTit" colspan="6">
                  <bean:message key="Actualiza.telefono"/><span class="Estilo3">*</span>
                </td>
              </tr>
              <tr>
                <td colspan="6">
                  <table width="70%" align="center">
                    <tr>
                      <td width="50px" align="center" class="datos"><bean:message key="Actualiza.tipo"/></td>
                      <td width="50px" align="center" class="datos"><bean:message key="Actualiza.lada"/></td>
                      <td width="100px" align="center" class="datos"><bean:message key="Actualiza.numero"/></td>
                      <td width="50px" align="center" class="datos"><bean:message key="telefonos.ext"/></td>
                    </tr>
                    <tr>
                      <td width="50px" align="center">
                        
                     <html:select property="cboTipoTel1" style="Width:90px;" styleId="cboTipoTel1">
		                <html:optionsCollection property="listTipo" label="nombre" value="valor"/>
		              </html:select>
                        
                        
                      </td>
                      <td width="50px" align="center">
                        <html:text property="txtLada" size="5" title="Lada" maxlength="3" onkeypress="KeyPressNum(0,0,this);"
                         onblur="jsVerficaCeros(this);"/>
                      </td>
                      <td width="100px" align="center">
                        <html:text property="txtTelefono" size="20" title="Telefono" maxlength="8" onkeypress="KeyPressNum(0,0,this);"
                         onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel();}"/>
                      </td>
                      <td width="100px" align="center">
                        <html:text property="txtExt" size="20" title="Extension" maxlength="8" onkeypress="KeyPressNum(0,0,this);"
                         onblur="if (jsVerficaCeros(this)){ jsValidaLongitudTel();}"/>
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
            <table width="95%"  border="0" align="center" cellpadding="0" cellspacing="0">
              <tr>
                <td colspan="6" class="SubTit"><bean:message key="Actualiza.domicilio"/></td>
              </tr>
            </table>
          </td>
        </tr>
      </table>
    </td>
  </tr>
  <tr>
	<td>
		<table width="90%" border="0" cellpadding="0" cellspacing="0">
			<logic:messagesPresent>
				<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
			</logic:messagesPresent>
			<html:messages id="msg" message="true">
				<tr class="datos"><td><bean:write name="msg"/></td></tr>
			</html:messages>
		</table>
	</td>
  </tr>

<tr>
             						<td>
             						
             	 <table align="center" width="80%" border="0" cellspacing="0" cellpadding="0">
		          <tr>
		            <td width="10%" class="datos"><bean:message key="Actualiza.calle"/></td>
		            <td>
		              <html:select property="cboCalle" styleId="cboCalle" style="Width:90px;" >
		                <html:optionsCollection property="listCalle" label="nombre" value="valor"/>
		              </html:select>*
		              <html:text property="txtDir_mod" styleId="txtDir_mod" styleClass="datosTxtEntrada"/>*
		            </td> 
		            <td width="22%" class="datos"><bean:message key="Actualiza.ext"/></td>
		            <td><html:text property="txtExt_mod" styleId="txtExt_mod" size="5" styleClass="datosTxtEntrada"/>*</td>
		          </tr>
		          <tr>
		            <td width="22%" class="datos"><bean:message key="Actualiza.int"/></td>
		            <td><html:text property="txtInt_mod" styleId="txtInt_mod" size="5" styleClass="datosTxtEntrada"/></td>
		            <td width="22%" class="datos"><bean:message key="Actualiza.cp"/></td>
		            <td>
						<html:text property="txtCp_mod" size="6" maxlength="5" onkeypress="return KeyPressNum(0,0,this)" styleClass="datosTxtEntrada"
						onblur="if (jsVerficaCeros(this)){ jsValidaCP(this); }" styleId="txtCp_mod"/>*
					</td>
		          </tr>
		          <tr>
		            <td width="22%" class="datos"><bean:message key="Actualiza.estado"/></td>
		            <td>
		              <html:select property="cboEdo" styleId="dspEdos" disabled="true" style="Width:170px;" >
		                <html:optionsCollection property="listEdo" label="nombre" value="valor"/>
		              </html:select>
		            </td>
		            <td width="22%" class="datos"><bean:message key="Actualiza.ciudad"/></td>
		            <td>
		              <html:select property="cboCiu" styleId="dspCds" disabled="true" style="Width:170px;" >
		                <html:optionsCollection property="listCiu" label="nombre" value="valor"/>
		              </html:select>
		            </td>
		          </tr>
		          <tr>
		             <td width="22%" class="datos"><bean:message key="Actualiza.colonia"/></td>
		            <td>
		              <html:select property="cboColonia" styleId="dspCols" style="Width:170px;" >
		                <html:optionsCollection property="listCol" label="nombre" value="valor"/>
		              </html:select>*
		            </td>
		            <td> &nbsp; </td>
		            <td> &nbsp; </td>
		          </tr>
		        </table>
             						
             						
             						
             						
             						</td>
             						</tr>


  <tr>
	<td>
	  <table>
		<tr>
		  <td>
	  		<html:button property="btnAdd"  styleClass="boton" onclick="jsGuardar()">
				<bean:message key="boton.guardar"/>	
			</html:button>
		  </td>
		  <td>
	  		<html:button property="btnDel"  styleClass="boton" onclick="jsEliminar()">
				<bean:message key="comision.eliminar"/>	
			</html:button>
		  </td>
		  <td>
	  		<html:button property="btnClean"  styleClass="boton" onclick="jsClean()">
				<bean:message key="boton.limpiar"/>	
			</html:button>
		  </td>
		</tr>
	  </table>
	</td>
  </tr>
  <tr>
  	<td align="center" class="SubTit"><bean:message key="cobranza.referencias"/></td>
  </tr>
  <tr>
  	<td align="center">
		
		<display:table 
			name="listaCobranza" 
			pagesize="20" 
			id="row" 
			class="EstiloFM" 
			style="datosConFondo" 
	      	requestURI="/RefCobranza.do" >
  			    <display:column title="Nombre" headerClass="hd11" style="text-align: center; Width:10%" >
						<html:link href="javascript:jsColocarDatos(${row.id_accesorio});" >
						<nested:write name="row" property="nommbre_completo" />
			    		</html:link>
			    </display:column>
			    <display:column title="Telefono" headerClass="hd11" style="text-align: center; Width:10%">
						<html:link href="javascript:jsColocarDatos(${row.id_accesorio});" >
						<nested:write name="row" property="telefono" />
			    		</html:link>
			    </display:column>
			    <display:column title="Domicilio" headerClass="hd11" style="text-align: center; Width:10%" >
						<html:link href="javascript:jsColocarDatos(${row.id_accesorio});" >
						<nested:write name="row" property="domicilio" />
			    		</html:link>
			    </display:column>
			    <display:column title="id_accesorio" headerClass="hd11" style="text-align: center; Width:10%" >
						<html:link href="javascript:jsColocarDatos(${row.id_accesorio});" >
						<nested:write name="row" property="id_accesorio" />
			    		</html:link>
			    </display:column>

		</display:table>
		
  	</td>
  </tr>
  <tr>
  	<td align="center" class="SubTit"><bean:message key="tablaRefer.tituloprincipal"/></td>
  </tr>
  <tr>
  	<td align="center">
	<display:table 
			name="listaPersonales" 
			pagesize="20" 
			id="row" 
			class="EstiloFM" 
			style="datosConFondo" 
	      	requestURI="/RefCobranza.do" >
  			    <display:column title="Nombre" headerClass="hd11" style="text-align: center; Width:10%" >
						<nested:write name="row" property="nommbre_completo" />
				</display:column>
			    <display:column title="Telefono" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="telefono" />
			    </display:column>
			    <display:column title="Domicilio" headerClass="hd11" style="text-align: center; Width:10%" >
						<nested:write name="row" property="domicilio" />
			    </display:column>
	</display:table>
  	</td>
  </tr>
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
</table>
<html:hidden property="op" styleId="op"/>
<html:hidden property="idProsOper" styleId="idProsOper"/>
<html:hidden property="id_accesorio" styleId="id_accesorio"/>

<html:hidden property="estadoPuente" styleId="estadoPuente"/>
<html:hidden property="ciudadPuente" styleId="ciudadPuente"/>
</html:form>
</body>
