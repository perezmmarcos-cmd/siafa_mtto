<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html:html>
<head>
<title>catalogo de proveedores</title>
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
<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/comision/comision.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<script>


var windCatProvee;
var grdCataProvee;
var confJSONCataProvee;

function jsGridCataPagoProvee(){
	var checkBoxSelMod = new Ext.grid.CheckboxSelectionModel( {width:30,singleSelect:false,id:'check'});
	mostrarMascara();
	Ext.Ajax.timeout = 5000000; // 50 seg de espera 
	if(!confJSONCataProvee){
    	confJSONCataProvee = {     
         'element'      : 'grdCataProvee',
         'url'          : 'catalogoProveedores.do',
         'baseParams'   :  getParameterCataPagoProvee(),
	 	 'loadMask'		: true ,    						
         'fields'       : ['idProveedor','nombre', 'contacto', 'rfc', 'email', 'numCuenta','activo'],         
         'sm': new Ext.grid.CheckboxSelectionModel({
	    	    header:'Sel', 			 
 			    listeners: {
	 				rowselect: function(sm, row, rec){        	  			
	 				}, 				
	 				rowdeselect:function(sm, row, rec){
	 					
	 				}
 			   }
 		    }),
         
         'cols':
         [checkBoxSelMod,
         {
           header    : "idPro",
           dataIndex : 'idProveedor',
           hidden:true,
           sortable : true
          
          }
         ,{
            header    : "Proveedor",
            dataIndex : 'nombre',
            width     : 250,
            align     : 'left',
           sortable : true
         
         },{
            header    : "Contacto",
            dataIndex : 'contacto',
            width     : 250,
            align     : 'left',
           sortable : true
    
         },{
            header    : "RFC Proveedor",
            dataIndex : 'rfc',
            width     : 150,
            align     : 'left',
           sortable : true
    
         },{
            header    : "Correo Electronico",
            dataIndex : 'email',
            width     : 200,
            align     : 'left',
           sortable : true
    
         },{
            header    : "Numero de Cuenta",
            dataIndex : 'numCuenta',
            width     : 140,
            align     : 'left',
           sortable : true
    
         },{
            header    : "Estatus",
            dataIndex : 'activo',
            width     : 60,
            align     : 'left',
           sortable : true
    
         }
         ],
         'root'          : 'regs',
         'totalProperty' : 'numReg',
         'pagina'        : true, 
         'height'        : 350,     
         'width'         : 1100,       
          'editable'	 : true,
         'remoteSort'    : false,
         'pageSize'      :  20,
         'singleSelect'  : false
      }    
	     grdCataProvee = creaGrid(confJSONCataProvee);
    	 grdCataProvee.getStore().load({params:getParameterCataPagoProvee(),callback:   function(record, options, success) {                     
                    iniciaMascara();	 
                    }      
     	 });
	     grdCataProvee.render('panelDiv');
	     
    }
	  else{		 
		  grdCataProvee.store.removeAll()		  
		  grdCataProvee.store.reload({params:getParameterCataPagoProvee(),  callback:   function(record, options, success) {
			  		iniciaMascara();
            	  }
    		});	 
		  
	  }
	
	
}

function getParameterCataPagoProvee(){
	return { "op": "consultar",'nombreTxt': document.getElementById("nombreTxt").value
    						  ,'contactoTxt': document.getElementById("contactoTxt").value
    						  ,'rfcTxt': document.getElementById("rfcTxt").value
    						  ,'txtCorreo': document.getElementById("txtCorreo").value
    						  ,'comboEstatus': document.getElementById("comboEstatus").value
    						  ,'txtCuenta': document.getElementById("txtCuenta").value
    						  
    						};
}

function jsVentanaEdicionProveedores(op){
		if(grdCataProvee==null){
		alert("debe realizar una consulta");
		return;
	    }
		var record=grdCataProvee.getSelectionModel().getSelections();
		if(record.length==0){
		alert("debe seleccionar un registro");
		return;
	    }
		if(record.length>1){
		alert("debe seleccionar solo un registro");
		return;
	    }
 		var store=grdCataProvee.store;
        var json =convertirJSONSelectURL(store,record);
		document.getElementById("selected").value=json;
		var paramSelected = document.getElementById("selected").value;
        var uri = "catalogoProveedores.do?op="+op+"&selected="+paramSelected;
     	linkTreeCatProvee(uri);
		windCatProvee.show().focus();
}

function jsVentanaEdicionProveedoresRegistrar(op){
        var uri = "catalogoProveedores.do?op="+op;
     	linkTreeCatProvee(uri);
		windCatProvee.show().focus();
}
    
    
function linkTreeCatProvee(uri){
		if(!windCatProvee){
			windCatProvee=generateWinCatProvee(uri);
		}
		else if(windCatProvee){
			var iframe = Ext.get('windC');				  		 	
	            iframe.dom.src =uri;
		}
}

function generateWinCatProvee(url){
    	return new Ext.Window({
               applyTo     : 'ventana',
                layout      : 'fit',
                width       : 1000,
                height      : 500,
                y			: 10,
                closable	: true,
                closeAction: 'hide',
                plain       : true,
                modal		: true,
                draggable	: false,
                expandOnShow  : true,
                html: '<iFrame src="'+url+'" name="windC" id="windC"   style="width: 1000px; height: 465px;" frameborder="10"></iFrame>',
                buttons: [{
                   text     : 'Cerrar',
                   handler  : function(){
                   windCatProvee.hide();
                   
                    }
                }
                ]
    	});
}




function jsReFresh(){ 
  location.reload(true);
}

function jsLimpiar(){
	document.getElementById("nombreTxt").value = "";
	document.getElementById("contactoTxt").value = "";
	document.getElementById("rfcTxt").value = "";
	document.getElementById("txtCorreo").value = "";
	document.getElementById("comboEstatus").value = "";
	document.getElementById("txtCuenta").value = "";
	document.getElementById("op").value = "init";
	document.forms[0].submit();	
	
}


function jsSubmit(op){

		if(op == "eliminar")
		{
			
		    	document.forms[0].target="_self";
		    	if(grdCataProvee==null){
				alert("debe realizar una consulta");
				return;
			    }
		    	var record=grdCataProvee.getSelectionModel().getSelections();
				if(record.length==0){
				alert("debe seleccionar un registro");
				return;
			    }
				if(record.length>1){
				alert("debe seleccionar solo un registro");
				return;
			    }
		 		var store=grdCataProvee.store;
		        var json =convertirJSONSelect(store,record);
				document.getElementById("selected").value=json;
				
				document.getElementById("op").value=op;			
				document.forms[0].submit();	
				alert("Se ejecuto el proceso!");
			
	    }
	
}

function jsBorraMensaje(pintar){
	if(pintar == "pintar")
	{
		var elem111 = document.getElementById('ocultarMensaje');
		elem111.style.display="block";
		//alert("El Proveedor se borro correctamente!");
	}
	else if(pintar == "NOpintar")
	{
		var elem111 = document.getElementById('ocultarMensaje');
		elem111.style.display="none";		
	}
}



</script>
</head>
<body onload="iniciaMascara();">
<botonTag:maskCobran/>
<div id="divBody">
<html:form method="POST" action="/catalogoProveedores">
<div style="visibility:hidden;" id="ventana"></div>
	<table>
	      <tr>
	        <td colspan="3" class="pestana"><bean:write name="frmCatalogoProveedores" property="mensajePreventivo"/></td>
	      </tr>
	</table>
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
	<tr>
		<td width="90%">
		  <table width="100%" border="0" cellpadding="0" cellspacing="0">
			<logic:messagesPresent>
				<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
			</logic:messagesPresent>
			<html:messages id="msg" message="true">
				<tr class="LabelRed"><td><bean:write name="msg"/></td></tr>
			</html:messages>
		  </table>
		</td>
	 </tr>
  	<tr>
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="TitPrinc" align="center">Cat&aacute;logo de Proveedores</td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <br>
  <br>
  
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
  	<tr>
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="SubTit"><bean:message key="catproveedores.subtitulo"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td>
        <table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td class="datos"><bean:message key="catproveedores.nombre"/></td>
            <td><html:text property="nombreTxt" size="54" maxlength="70" styleClass="datosTxtEntrada" onkeypress="keyPressStr6();"/><span class="pestana"></span></td>
            <td class="datos"><bean:message key="catproveedores.contacto"/></td>
            <td><html:text property="contactoTxt" size="54" maxlength="20" styleClass="datosTxtEntrada" onkeypress="keyPressStr6();"/><span class="pestana"></span></td>
            <td class="datos"><bean:message key="catproveedores.provRfc"/></td>
            <td><html:text property="rfcTxt" size="25" maxlength="13" styleClass="datosTxtEntrada" onkeypress="keyPressStr6();"/><span class="pestana"></span></td>
          </tr>
          <tr>
            <td class="datos"><bean:message key="catproveedores.correo"/></td>
            <td><html:text property="txtCorreo" maxlength="100" onblur="isEmailAddress(txtCorreo);" size="54" styleClass="datosTxtEntrada"/></td>
            <td class="datos">Estatus</td>
  			
  			<td>
	  			<html:select property="comboEstatus" styleId="comboEstatus" > 
				<html:option value="---- Selecionar ----"></html:option>
					<option value="S">Activos</option>
					<option value="N">Inactivos</option>
				</html:select>
  			</td>
  			<td class="datos">Cuenta</td>
            <td><html:text property="txtCuenta" styleId="txtCuenta" maxlength="25"  size="25" styleClass="datosTxtEntrada"/></td>
  			
          </tr>
        </table>
      
      </td>      
    </tr>
  </table>
  <table width="100%" border="0" cellpadding="0" cellspacing="0">
    <tr>
      <td>
      <div id="ocultarMensaje" style="display:none;" >
      <table>
          <tr>
            <td colspan="3" class="pestana"><bean:write name="frmCatalogoProveedores" property="msg"/></td>
          </tr>
      </table>
      
      </div>
        <table width="100%" align="center">
          <tr>
            <td height="50" align="center">
            <logic:notEqual name="frmCatalogoProveedores" property="mostrarSoloConsulta" value="true">
		 	  <a href="#" type="button" class="boton" id="btnConsultar" onclick="jsGridCataPagoProvee();jsBorraMensaje('NOpintar')" >Consultar</a>
              <a href="#" type="button" class="boton" id="btnRegistrar" onclick="jsVentanaEdicionProveedores('editar');jsBorraMensaje('NOpintar')" >Editar</a>
		 	  <a href="#" type="button" class="boton" id="btnConsultar" onclick="jsVentanaEdicionProveedoresRegistrar('registrar');jsBorraMensaje('NOpintar')" >Registrar</a>
		 	  <a href="#" type="button" class="boton" id="btnBorrar" onclick="jsSubmit('eliminar');jsBorraMensaje('pintar')" >Desactivar|Activar</a>
		 	  <a href="#" type="button" class="boton" id="btnLimpiar" onclick="jsLimpiar();jsBorraMensaje('NOpintar')" >Limpiar</a>
		 	</logic:notEqual >
            </td>
          </tr>
        </table>
      </td>      
    </tr>
    <tr>
      <td align="center">
  		<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
				<tr> <td align="center"><div  id="panelDiv" > </div> </td> </tr>
	  	</table>
	  </td>
    </tr>    
  </table>  
  <html:hidden property="op"       styleId="op"/> 
  <html:hidden property="hdmodif"  styleId="hdmodif"/>
  <html:hidden property="selected" styleId="selected"/>
  
  
</html:form>
</div>
</body>
</html:html>