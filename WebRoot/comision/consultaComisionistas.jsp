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

<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>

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
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>

	<script language="javascript">
	function jsCarga(){
	}
		
var grdConsulComi;
var confJSONConsulComi;

function jsGridConsultaComi(){	
	 
	Ext.Ajax.timeout = 5000000; // 50 seg de espera 
    if(!confJSONConsulComi){
    	confJSONConsulComi = {     
         'element'      : 'grdConsulComi',
         'url'          : 'ConsultaComisionista.do',
         'baseParams'   :  getParameterConsulComi(),
	 	'loadMask'		: true ,    						
         'fields'       : ['numeroContrato', 'fechaActi', 'cliente', 'prescriptor', 'asesor', 'oficina','tarifa','tasa','comisionPrescriptor','plazoFinal','montoFinan','comiCedida','comisionista','impPago','montoAutoFt','montoSegVidaFt','montoSegAutoFt','montoComiApeFt','montoGaraExtFt','montoAccesoriosFt','fechaPagoFt','porcentaje'],         
         
         'cols':
         [
         
          {
            header    : "Contrato",
            dataIndex : 'numeroContrato',
            width     : 100,
            align     : 'center',
            sortable : true
 
         
         },{
            header    : "Fecha Activacion",
            dataIndex : 'fechaActi',
            width     : 120,
            align     : 'center',
            sortable : true
 
    
         },{
            header    : "Cliente",
            dataIndex : 'cliente',
            width     : 260,
            align     : 'left',
            sortable : true
 
    
         },{
            header    : "Prescriptor",
            dataIndex : 'prescriptor',
            width     : 260,
            align     : 'left',
            sortable : true
 
    
         },{
            header    : "Asesor",
            dataIndex : 'asesor',
            width     : 260,
            align     : 'left',
            sortable : true
 
    
         },{
            header    : "Oficina",
            dataIndex : 'oficina',
            width     : 140,
            align     : 'center',
            sortable : true
 
    
         },{
            header    : "Tarifa",
            dataIndex : 'tarifa',
            width     : 220,
            align     : 'left',
            sortable : true
    
         },{
            header    : "Tasa",
            dataIndex : 'tasa',
            width     : 80,
            align     : 'center',
            sortable : true
    
         },{
            header    : "Comision Prescriptor",
            dataIndex : 'comisionPrescriptor',
            width     : 150,
            align     : 'center',
            sortable : true
    
         },{
            header    : "Plazo Final",
            dataIndex : 'plazoFinal',
            width     : 80,
            align     : 'center',
            sortable : true
    
         },{
            header    : "Monto Financiado",
            dataIndex : 'montoFinan',
            width     : 140,
            align     : 'center',
            sortable : true
    
         },{
            header    : "Comision Cedida",
            dataIndex : 'comiCedida',
            width     : 110,
            align     : 'center',
            sortable : true
    
         },{
            header    : "Importe Auto",
            dataIndex : 'montoAutoFt',
            width     : 140,
            align     : 'center',
            sortable : true
    
         },{
            header    : "Importe Seguro Vida",
            dataIndex : 'montoSegVidaFt',
            width     : 140,
            align     : 'center',
            sortable : true
    
         },{
            header    : "Importe Seguro Auto",
            dataIndex : 'montoSegAutoFt',
            width     : 140,
            align     : 'center',
            sortable : true
    
         },{
            header    : "Comision Apertura",
            dataIndex : 'montoComiApeFt',
            width     : 140,
            align     : 'center',
            sortable : true
    
         },{
            header    : "Garantia Extendida",
            dataIndex : 'montoGaraExtFt',
            width     : 140,
            align     : 'center',
            sortable : true
         },{
            header    : "Accesorios",
            dataIndex : 'montoAccesoriosFt',
            width     : 140,
            align     : 'center',
            sortable : true
    
         },{
            header    : "Comisionista",
            dataIndex : 'comisionista',
            width     : 260,
            align     : 'left',
            sortable : true
    
         },{
            header    : "Fecha de Pago",
            dataIndex : 'fechaPagoFt',
            width     : 140,
            align     : 'center',
            sortable : true
    
         },{
            header    : "Importe Pagado",
            dataIndex : 'impPago',
            width     : 140,
            align     : 'center',
            sortable : true
    
         },{
            header    : "Porcentaje",
            dataIndex : 'porcentaje',
            width     : 140,
            align     : 'center',
            sortable : true
    
         }
         
         ],
         'root'          : 'regs',
         'totalProperty' : 'numReg',
         'pagina'        : true, 
         'height'        : 350,     
         'width'         : 1300,       
         'editable'		 : true,
         'remoteSort'    : false,
         'pageSize'      :  20,
        //  'paginable': true,
         'singleSelect'  : false
      }    
    	
	    grdConsulComi = creaGrid(confJSONConsulComi);
    	    	

    	grdConsulComi.getStore().load({params:getParameterConsulComi(),callback:   function(record, options, success) {                     
                    	 
                    }      
     	});
    	    	

	     grdConsulComi.render('panelDivConsulComi');
	 
    }
	  else{		 
		  grdConsulComi.store.removeAll()		  
		  grdConsulComi.store.reload({params:getParameterConsulComi(),  callback:   function(record, options, success) {			  
			  		
            	  }
    		});	 
		  
	  }
}
function getParameterConsulComi(){
	return {"op": "fillGrid",'contrato': document.getElementById("contrato").value
    						,'fechaInicio': document.getElementById("fechaInicio").value
    						,'fechaFin': document.getElementById("fechaFin").value
    						,'nombreComisionista': document.getElementById("nombreComisionista").value
							,'paternoComisionista': document.getElementById("paternoComisionista").value
							,'maternoComisionista': document.getElementById("maternoComisionista").value
							,'nombrePrescriptor': document.getElementById("nombrePrescriptor").value
							,'paternoPrescriptor': document.getElementById("paternoPrescriptor").value
							,'maternoPrescriptor': document.getElementById("maternoPrescriptor").value
    						};
    						
	
}


///------------------------Limpiar campos

	function jsLimpiarConsultaComi()
	{
		document.getElementById("contrato").value = "";
		document.getElementById("fechaInicio").value = "";
		document.getElementById("fechaFin").value = "";
		document.getElementById("nombreComisionista").value = "";
		document.getElementById("paternoComisionista").value = "";
		document.getElementById("maternoComisionista").value = "";
		document.getElementById("nombrePrescriptor").value = "";
		document.getElementById("paternoPrescriptor").value = "";
		document.getElementById("maternoPrescriptor").value = "";
	  	document.forms[0].target="_self";	
		document.getElementById("op").value="init";			
		document.forms[0].submit();	
		
	}
	
///------------------------Exportar xls
	function jsXLSConsultaComi()
	{
 		document.getElementById("op").value="generaXLS";			
		document.forms[0].submit();	
	}
	
	
	
	</script>

<html:form method="REQUEST" action="/ConsultaComisionista">
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
  	      <tr>
            <td class="SubTit">Consulta Comisionistas</td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
  	      <tr>
            <td class="SubTit"><bean:message key="consultaComisiones.cliente"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
	<br>
	
	<table  width="95%" cellspacing="0" cellpadding="0" border="0" > 
	<tr>
	<td> 
	<table> 
	<tr>
		<td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td><td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
		<td class="datos" align="left">Contrato</td>
		<td><nested:text name="frmConsultaComisionista" property="contrato" styleId="usuario" styleClass="input-upper" size="20" maxlength="80" onkeypress="return KeyPressNum(0,0,this)"></nested:text></td>
		<td class="datos" align="left">Fecha Inicio</td>
		<td>
		
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
 	  		   <tr>
            	<td width="1%"></td>
            	
            	
            	<td width="20%">
					<html:text name="frmConsultaComisionista" property="fechaInicio" styleId="fechaInicio" readonly="true" styleClass="datosTxtEntrada" size="15"/>
				<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario0" border="0"/>             
					<script type="text/javascript">
					  Calendar.setup({
					  inputField     :    "fechaInicio",
					  ifFormat       :    "%d/%m/%Y",
					  button         :    "imgCalendario0"});
					</script>
				</td>
	           
	           </tr>
        
	    </table>
	    </td>
		<td class="datos" align="left">Fecha Fin</td>
		<td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="left">
 	  		   <tr>
            	<td width="1%"></td>
            	
            	<td width="20%">
					<html:text name="frmConsultaComisionista" property="fechaFin" styleId="fechaFin" readonly="true" styleClass="datosTxtEntrada" size="15"/>
				<img src="<%=request.getContextPath()%>/media/images/calendar.gif" id="imgCalendario1" border="0"/>             
					<script type="text/javascript">
					  Calendar.setup({
					  inputField     :    "fechaFin",
					  ifFormat       :    "%d/%m/%Y",
					  button         :    "imgCalendario1"});
					</script>
				</td>
	          
	           </tr>
 	    </table>
	    </td>
	</tr>
	</table>
	</td>
	</tr>
	</table>
  <br>
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit">Comisionista</td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
	<br>
	<table width="90%" cellspacing="0" cellpadding="0"> 
	<tr>
	<td> 
	<table> 
	<tr>
		<td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td><td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
		<td class="datos" align="left">Nombre/Razón Social</td>
		<td><nested:text name="frmConsultaComisionista" property="nombreComisionista" styleId="usuario" styleClass="input-upper" size="20" maxlength="80" onkeypress="return keyPressStr2(0)"></nested:text></td>
		<td class="datos" align="left">Paterno</td>
		<td><nested:text name="frmConsultaComisionista" property="paternoComisionista" styleId="usuario" styleClass="input-upper" size="20" maxlength="80" onkeypress="return keyPressStr2(0)"></nested:text></td>
		<td class="datos" align="left">Materno</td>
		<td><nested:text name="frmConsultaComisionista" property="maternoComisionista" styleId="usuario" styleClass="input-upper" size="20" maxlength="80" onkeypress="return keyPressStr2(0)"></nested:text></td>
	</tr>
	</table>
	</td>
	</tr>
	</table>
  <br>	
  <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr height="12">
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="consultaComisiones.prescriptor"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <br>
  
  <table width="90%" cellspacing="0" cellpadding="0"> 
	<tr>
	<td> 
	<table> 
	<tr>
		<td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td><td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
		<td class="datos" align="left">Nombre/Razón Social</td>
		<td><nested:text name="frmConsultaComisionista" property="nombrePrescriptor" styleId="usuario" styleClass="input-upper" size="20" maxlength="80" onkeypress="return keyPressStr2(0)"></nested:text></td>
		<td class="datos" align="left">Paterno</td>
		<td><nested:text name="frmConsultaComisionista" property="paternoPrescriptor" styleId="usuario" styleClass="input-upper" size="20" maxlength="80" onkeypress="return keyPressStr2(0)"></nested:text></td>
		<td class="datos" align="left">Materno</td>
		<td><nested:text name="frmConsultaComisionista" property="maternoPrescriptor" styleId="usuario" styleClass="input-upper" size="20" maxlength="80" onkeypress="return keyPressStr2(0)"></nested:text></td>
	</tr>
	</table>
	</td>
	</tr>
  </table>
  <br>
	<table>	        	
    <tr>
     <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td><td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
      <td>
       	 <html:button property="btnConsultar" value="Consultar" styleClass="boton" onclick="jsGridConsultaComi()"/>
         <html:button property="btnLimpiar" value="Limpiar" styleClass="boton" onclick="jsLimpiarConsultaComi()"/>
 	     <html:button property="btnEnviar" value="Exportar" styleClass="boton" onclick="jsXLSConsultaComi()"/>
      </td>

	</tr>
	</table>
	
	<br>
  		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr> <td align="center"><div  id="panelDivConsulComi" > </div> </td> </tr>
	  	</table>
  
<nested:hidden name="frmConsultaComisionista" property="op" styleId="op" />
</html:form>


