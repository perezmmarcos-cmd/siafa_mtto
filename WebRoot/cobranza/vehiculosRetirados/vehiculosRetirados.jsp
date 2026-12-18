<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html:html> 
<head>
	<title><bean:message key="general.titulo" />
	</title>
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
<script>
 
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}


	var windRetirados;
    var uri;
    var operacion;
    var idProsOper;
    var montoVenta;
    function jsRetirados(operacion,idProsOper,montoVenta){
    	
    	uri='vehiculos.do?op=ven&idOper='+operacion+"&idProsOper="+idProsOper+"&montoVenta="+montoVenta;
    	linkTreeRetirados(uri);
		windRetirados.show().focus();
		
	}
    
    function linkTreeRetirados(uri){
		if(!windRetirados){
			windRetirados=generateWinRetirados(uri);
		}
		else if(windRetirados){
			var iframe = Ext.get('windVehiculosRetirados');				  		 	
	            iframe.dom.src =uri;
		}
	}
    
	function generateWinRetirados(url){
    	return new Ext.Window({
               applyTo     : 'ventana',
                layout      : 'fit',
                width       : 800,
                height      : 500,
                y			: 10,
                closable	: true,
                closeAction: 'hide',
                plain       : true,
                modal		: true,
                draggable	: false,
                expandOnShow  : true,
                html: '<iFrame src="'+url+'" name="windVehiculosRetirados" id="windVehiculosRetirados"   style="width: 1000px; height: 465px;" frameborder="10"></iFrame>',
                buttons: [{
                   text     : 'Cerrar',
                   handler  : function(){
                   windRetirados.hide();
                   jsReFresh();
                    }
                }
                ]
    	});
    }
	
	function jsLimpiar()
	{
		frmVehiculosRetirados.contratoField.value = ""; 	
		frmVehiculosRetirados.nombreField.value = "";
 		frmVehiculosRetirados.paternoField.value = "";
		frmVehiculosRetirados.maternoField.value = "";
		return false;
	}	
	
	function jsConsultar()
	{
	    frmVehiculosRetirados.op.value = "searchFilter";
	 	frmVehiculosRetirados.submit();
	}
	
	function jsReFresh()
	{ 
	  location.reload(true);
	}
	function jsMontoValidacion()
	{
		if(frmVehiculosRetirados.montoVenta.value = null)
			{
			alert(frmVehiculosRetirados.montoVenta.value);
			frmVehiculosRetirados.montoVenta.value = 0.00;
			alert(frmVehiculosRetirados.montoVenta.value);	
			}
	}
	

</script>
</head>
<body onload="jsMontoValidacion();" onKeyDown="javascript:jsVerificarF5()">
	<html:form action="/vehiculos" method="post">
		<div style="visibility:hidden;" id="ventana"></div>
		<table width="100%" border="0" cellspacing="0" cellpadding="0"
			align="center">
			<tr>
				<td align="center" class="TitPrinc">
					<bean:message key="titulo.AdminvehiculosRetirados"/>
				</td>
			</tr>
			<tr>
				<td>
					&nbsp;
				</td>
			</tr>
		</table>
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
				<td class="SubTit">
					<bean:message key="titulo.vehiculosRetirados" />
				</td>
			</tr>
		</table>
		<table width="100%">
			<tr>
               <td class="datos" align="left"> 
	           Contrato
	          </td>
	          <td align="left">
	          	<nested:text name="frmVehiculosRetirados" property="contratoField" styleId="usuario" styleClass="input-upper" size="20" maxlength="80" onkeypress="return KeyPressNum(0,0,this)" />
	          </td>
              <td class="datos" align="left"> 
	           Nombre
	          </td>
	          <td align="left">
	          	<nested:text name="frmVehiculosRetirados" property="nombreField" styleId="usuario" styleClass="input-upper" size="20" maxlength="80" onkeypress="return keyPressStr2(0)" />
	          </td>
  			   <td class="datos" align="left"> 
	           Paterno
	          </td>
	       	  <td align="left">
	          	<nested:text name="frmVehiculosRetirados" property="paternoField" styleId="usuario" styleClass="input-upper" size="20" maxlength="80" onkeypress="return keyPressStr2(0);" />
	          </td>
  			   <td class="datos" align="left"> 
	           Materno
	          </td>
	          <td align="left">
	          	<nested:text name="frmVehiculosRetirados" property="maternoField" styleId="usuario" styleClass="input-upper" size="20" maxlength="80" onkeypress="return keyPressStr2(0);"/>
	          </td>
			</tr>
		   </table>
		   <table>
         		  <tr>											          				
		          <td align="left">
		          		<html:link href="javaScript:jsConsultar()" styleClass="boton" styleId="Consultar">Consultar</html:link>														          		
		          </td>
		          <td align="left">
             			<html:link action="vehiculos" onclick="return jsLimpiar();" styleClass="boton">Limpiar</html:link>
		          </td>
				  <td>
			      		<html:link href="javaScript:jsReFresh();" styleClass="boton" styleId="Consultar">Refrescar</html:link>
				  </td>

		          </tr>
          </table>
		 
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
			<tr>
				<TD>
				
				
				
					<display:table
							    uid="uidVehiculos" 
							    partialList="true"
							    id="identificador"
							    size="${frmVehiculosRetirados.paginadorVehiculos.maxRows}" 
								pagesize="${frmVehiculosRetirados.paginadorVehiculos.pageSize}" 
						        excludedParams="*"
								name="frmVehiculosRetirados.paginadorVehiculos.elementList" 
								class="EstiloFM"  style="Width: 100%;"
								requestURI="/vehiculos.do?op=inicio"
								
								>	
							    <display:column title="contrato" headerClass="hd11" style="text-align: center; Width:10%">
							   	<nested:write name="identificador" property="numeroContrato" />
							    </display:column>
								<display:column title="nombre" headerClass="hd11" style="text-align: left; Width:35%">
							    	<nested:write name="identificador" property="nombreFull" />
							    </display:column>
							    <display:column title="vehiculo" headerClass="hd11" style="text-align: left; Width:35%">
							    	<nested:write name="identificador" property="nombreFullAuto" />
							    </display:column>
							    <display:column title="estatus retiro" headerClass="hd11" style="text-align: center; Width:10%">
										
										
										
										
										<!-- en caso de que no halla existido una opcion elejida x el usuario, c pinta una linea punteada  -->
										<logic:empty name="identificador" property="estatus">
										
										<!-- cuando es nulo el montoVenta -->
										<c:if test="${identificador.montoVenta == null }" >
								        <a href="javaScript:jsRetirados(${identificador.idOper},${identificador.idProsOper},'vacio')" >------</a>
										</c:if>
										<!-- cuando es lleno el montoVenta -->
										<c:if test="${identificador.montoVenta != null }" >
								        <a href="javaScript:jsRetirados(${identificador.idOper},${identificador.idProsOper},${identificador.montoVenta})" >------</a>
										</c:if>
										
										</logic:empty>
								    	
								    	
								    	
								    	
								    	
								    	<!-- en caso de que exista una opcion elejida x el usuario  -->
										<logic:notEmpty name="identificador" property="estatus" >
								    	
								    	
								    	<!-- cuando es nulo el montoVenta -->
								    	<c:if test="${identificador.montoVenta == null }" >
								    	<c:if test="${identificador.idStatusDefinitivo == 3 }" >
								    	<a href="javaScript:jsRetirados(${identificador.idOper},${identificador.idProsOper},'vacio')" >
								    	<nested:write name="identificador" property="descripcionEstatusDefinitivo" />
								    	</a>
								    	</c:if>
										</c:if>
										
										<!-- cuando es lleno el montoVenta -->
										<c:if test="${identificador.montoVenta != null }" >
								    	<c:if test="${identificador.idStatusDefinitivo == 3 }" >
								    	<a href="javaScript:jsRetirados(${identificador.idOper},${identificador.idProsOper},${identificador.montoVenta})" >
								    	<nested:write name="identificador" property="descripcionEstatusDefinitivo" />
								    	</a>
								    	</c:if>
										</c:if>
										
										
										<!-- cuando es nulo el montoVenta -->
										<c:if test="${identificador.montoVenta == null }" >
										<c:if test="${identificador.idStatusDefinitivo == 4 }" >
										<a href="javaScript:jsRetirados(${identificador.idOper},${identificador.idProsOper},'vacio')" >
								    	<nested:write name="identificador" property="descripcionEstatusDefinitivo" />
								    	</a>
								    	</c:if>
								    	</c:if>
								    	
								    	<!-- cuando es lleno el montoVenta -->
								    	<c:if test="${identificador.montoVenta != null }" >
								    	<c:if test="${identificador.idStatusDefinitivo == 4 }" >
										<a href="javaScript:jsRetirados(${identificador.idOper},${identificador.idProsOper},${identificador.montoVenta})" >
								    	<nested:write name="identificador" property="descripcionEstatusDefinitivo" />
								    	</a>
								    	</c:if>
								    	</c:if>
								    	

								    	<!-- cuando es nulo el montoVenta -- definitivo-->
								    	
								    	<c:if test="${identificador.montoVenta == null }" >
								    	<c:if test="${identificador.idStatusDefinitivo != 4 && identificador.idStatusDefinitivo != 3 && identificador.idStatusRetirado == 1 }" >
										<a href="javaScript:jsRetirados(${identificador.idOper},${identificador.idProsOper},'vacio')" >
								    	<nested:write name="identificador" property="estatus" />
								    	</a>
								    	</c:if>
								    	</c:if>
								    	
								    	<!-- cuando es lleno el montoVenta -- definitivo -->
								    	
								    	<c:if test="${identificador.montoVenta != null }" >
								    	<c:if test="${identificador.idStatusDefinitivo != 4 && identificador.idStatusDefinitivo != 3 && identificador.idStatusRetirado == 1 }" >
										<a href="javaScript:jsRetirados(${identificador.idOper},${identificador.idProsOper},${identificador.montoVenta})" >
								    	<nested:write name="identificador" property="estatus" />
								    	</a>
								    	</c:if>
								    	</c:if>		
								    	
								    	<!-- cuando es nulo el montoVenta -- garantia-->
								    	<c:if test="${identificador.montoVenta == null }" >
								    	<c:if test="${identificador.idStatusDefinitivo != 4 && identificador.idStatusDefinitivo != 3 && identificador.idStatusRetirado == 2 }" >
										<a href="javaScript:jsRetirados(${identificador.idOper},${identificador.idProsOper},'vacio')" >
								    	<nested:write name="identificador" property="estatus" />
								    	</a>
								    	</c:if>
								    	</c:if>
								    	
								    	<!-- cuando es lleno el montoVenta -- garantia -->
								    	
								    	<c:if test="${identificador.montoVenta != null }" >
								    	<c:if test="${identificador.idStatusDefinitivo != 4 && identificador.idStatusDefinitivo != 3 && identificador.idStatusRetirado == 2 }" >
										<a href="javaScript:jsRetirados(${identificador.idOper},${identificador.idProsOper},${identificador.montoVenta})" >
								    	<nested:write name="identificador" property="estatus" />
								    	</a>
								    	</c:if>
								    	</c:if>							    	
								    	
								    	</logic:notEmpty>
							    </display:column>
							    <display:column title="fecha de venta" headerClass="hd11" style="text-align: center; Width:10%">
							    <nested:write name="identificador" property="fechaTxt" />
							    </display:column>
							 </display:table>
				</TD>
			</tr>
		</table>
		<nested:hidden name="frmVehiculosRetirados" property="idProsOper" styleId="idProsOper"/>
		<nested:hidden name="frmVehiculosRetirados" property="montoVenta" styleId="montoVenta"/>
		<nested:hidden name="frmVehiculosRetirados" property="paginadorVehiculos.maxRows" styleId="paginadorVehiculos.maxRows"/>
		<nested:hidden name="frmVehiculosRetirados" property="idOper" styleId="idOper"/>
		<nested:hidden name="frmVehiculosRetirados" property="op" styleId="op" />
		
		<nested:hidden name="frmVehiculosRetirados" property="montoVentaActualTxt" styleId="montoVentaActualTxt" />
		
	
		</html:form>

</body>
</html:html>

