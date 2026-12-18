<%@ page import="java.util.ArrayList "%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<title><bean:message key="general.titulo"/></title>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/examples/samples.css" />
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />
<style type="text/css">


</style>
<style type="text/css">
    #tree, #tree2 {
    	float:left;
    	margin:20px;    	
    	border:none;
    	width:250px;
    	height:300px;
    	background: transparent;
    	background-color:transparent;	
    	background-image: url(<%=request.getContextPath()%>/media/images/txtCont.jpg);
    }
    .folder .x-tree-node-icon{
		background:transparent url(<%=request.getContextPath()%>/ext-3.2.1/resources/images/default/tree/folder.gif);
			background-image: url(<%=request.getContextPath()%>/media/images/txtCont.jpg);
	}
	.x-tree-node-expanded .x-tree-node-icon{
		background:transparent url(<%=request.getContextPath()%>/ext-3.2.1/resources/images/default/tree/folder-open.gif);
		
	}	
	.x-tree .x-panel-body {
    background-color:transparent;
    	background-image: url(<%=request.getContextPath()%>/media/images/txtCont.jpg);
}
	
	.x-tree .x-panel-ml .x-panel-body { background: transparent; }
	.x-tree .x-panel-ml .x-panel-body {
   		 background: transparent;
   		 	background-image: url(<%=request.getContextPath()%>/media/images/txtCont.jpg);
	}
	.x-column-tree .x-tree-selected {
    background: #d9e8fb;
    	background-image: url(<%=request.getContextPath()%>/media/images/txtCont.jpg);
}


	
	
	
    </style>
    <script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/resources/examples.js"></script><!-- EXAMPLES -->
    
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/objetos.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/scripts/util.js'></script>
<style type="text/css">



</style>
<script type="text/javascript">
/**
* Makes the loading screen appear.
*/

</script>
  <script type="text/javascript">
  
  	function jsVerificarF5(){
	var tecla=window.event.keyCode;
	if (tecla==116) {
	event.keyCode=0;
	event.returnValue=false;
	}
	}
  
  
  var valorCheck=new Array();
  var valorUnCheck=new Array();
  var posicion=-1;
  
  /**
  */
  function isCheck(node){
  		fillValorCheck(node);
  		dropValorUnCheck(node);
  		
  } 
  /**
  */
  function isUnCheck(node){
  //	if(isObject(node)){
  		fillValorUnCheck(node);
  		dropValorCheck(node)
  //		}
  
  }
  /**
  */
  function fillValorCheck(node){
  
   	if(!existBoolean(valorCheck,node.id)){
   		valorCheck.push(node.id)
   	}  	
  }
  /**
  */
  function fillValorUnCheck(node){
  	 	if(!existBoolean(valorUnCheck,node.id)){
   			valorUnCheck.push(node.id)
   		}  
  }
  /*
  **/
  
  function dropValorCheck(node){
  	if(existBoolean(valorCheck,node.id)){
   			valorCheck.splice(posicion,1)
   	}  
  }
  /**
  */
  function dropValorUnCheck(node){
  	if(existBoolean(valorUnCheck,node.id)){
   			valorUnCheck.splice(posicion,1)
   	} 
  }
  /**
  */
  function isObject(node){
  
   var arrayIds=node.id.split("-");
   if(arrayIds.length>2){
   	return true;
   }
   return false;   
  }
  /**
  */
  function existBoolean(arreglo,idNode){  
   posicion=existe(arreglo,idNode);   
  	if(posicion==-1){
  		return false;
  	}
  	return true;
  }
  /**
  */
  function existe(arreglo,idNode){  
  	for(var i=0;i<arreglo.length;i++){  
  		if(arreglo[i]==idNode){
  			return i;
  		}
  	}
  	return -1
  }

  

  Ext.BLANK_IMAGE_URL="<%=request.getContextPath()%>/ext-3.2.1/resources/images/default/s.gif";  
  var nodeG;
  var vari=false;
   
  Ext.onReady(function(){  
      var Tree = Ext.tree;
      var tree = new Tree.TreePanel({
          el: 'tree',
          animate:true,
          autoScroll:true,
          enableDD:false,
          useArrows:true,          
          containerScroll: true,          
 			frame: true,
 			rootVisible:false,
 			hlColor: '#CCC0F0F',
 			listeners: {
            'checkchange': function(node, checked){
            node.expand();
           // tree.expandAll();
          var check=node.getUI().checkbox.checked;
             checkNode(node,check);
             	  			
            }
        },
          dropConfig: {appendOnly:true}
      });
      new Tree.TreeSorter(tree, {folderSort:true});
      var root = new Tree.TreeNode({
          text: 'Permisos Objetos',
          draggable:false, // disable root node dragging
          hlColor : '#000000',
          id:'source',
          iconCls:'transparent background-image: transparent url(<%=request.getContextPath()%>/media/images/txtCont.jpg)',
          cls:'transparent background-image: transparent url(<%=request.getContextPath()%>/media/images/txtCont.jpg)',
           listeners:{ 
      
       }
      });      
     tree.setRootNode(root);
     tree.render();
     root.expand();
     <logic:present name="tree">
     <bean:write name="tree" filter="false"/>
     </logic:present>

      
  });    
	

 function copyDropNode(node){
	var newNode = new Ext.tree.TreeNode(Ext.apply({}, node.attributes));
		for(var i=0; i < node.childNodes.length; i++){
		n = node.childNodes[i];
		if(n){
			newNode.appendChild(copyDropNode(n));
		}
	}
	return newNode;
 }
 
 function getCheckNodes(check,node){
 	if(check){
 		isCheck(node);
 	}
 	else{ 	
 		isUnCheck(node);
 	}
 }
 
 function checkNode(node,check){
 	node.expand();
 	//verifica esi es un nodo o 	
 	if(isObject(node)&&node.getUI().checkbox){
 		getCheckNodes(check,node)
 	}
 	for(var i=0; i < node.childNodes.length; i++){
		n = node.childNodes[i];
		if(n){
			if(n.getUI().checkbox){
				n.getUI().checkbox.checked=check;
				if(isObject(n)){
					getCheckNodes(check,n)
				}
			}
			if(n.childNodes.length>0){
				checkNode(n,check);
			}
		}
	}
 }
 
 
 
 function removeDropNode(node){		
		for(var i=0; i < node.childNodes.length; i++){
			n = node.childNodes[i];
			alert(n.id)
			if(n){
				n.parentNode.removeChild( n );
			}
		}
 }


 function removeNode(node){
        if(node && node.attributes.allowDelete){
            tree.getSelectionModel().selectPrevious();
            node.parentNode.removeChild(n);
       }
 }

 function booleanPutTree(putTree){
	alert(putTree.putNode);
	vari=putTree.putNode;
 }
 </script>
<script>

function jsGuardaRestricciones(op){
 	var cadRestricciones=''; 
	if(valorCheck.length==0&&valorUnCheck.length==0){
		alert("No Existe Obejto para ser modificado");
		return; 
	}
   frmCatPerfilesForm.checks.value=valorCheck;
   frmCatPerfilesForm.unCheck.value=valorUnCheck;      
   jsSubmit(op);
 } 







	function jsSwitch(seccion)
	{
	     if (document.getElementById(seccion).style.display=='none')
	        document.getElementById(seccion).style.display='block'
	     else
	     	document.getElementById(seccion).style.display='none' 

	}
function jsSubmit(op){

	if(op!='Reporte'){
		mostrarMascara();		
	}
	  frmCatPerfilesForm.op.value = op;

	  frmCatPerfilesForm.submit();
	
}

function jsGuardaPer(op){

  if (!manipulaObj("txtNombre, txtDescripcion", document.frmCatPerfilesForm, "V")) { 
  	frmCatPerfilesForm.op.value
  	frmCatPerfilesForm.op.value
    jsSubmit(op);    
  }
}

function jsGuardaObj(op){

  if (!manipulaObj("cboSistema, cboModulo, cboPantalla, cboObjeto", document.frmCatPerfilesForm, "V")) { 
    jsSubmit(op);    
  }
}

function jsCargar(op,id){

  frmCatPerfilesForm.cvePerfil.value = id;
  jsSubmit(op);
}

function jsCargarObjeto(op,cvePerfil,cveObjeto){

  frmCatPerfilesForm.cvePerfil.value = cvePerfil;
  frmCatPerfilesForm.cveObjeto.value = cveObjeto;
  jsSubmit(op);
}



 
</script>
</head>
  <body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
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
	  	<html:form method="POST" action="/catalogos/catPerfiles">
	    <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
	  	  <tr>
	  	    <td>
	  	      <table width="100%" border="0" cellspacing="0" cellpadding="0">
	            <tr>
	              <td class="TitPrinc" align="center"><bean:message key="catPerfiles.title"/></td>
	            </tr>
	          </table>
	  	    </td>
	  	    
	  	  </tr>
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
	    </table> 
	    <br>
		<table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
		  <tr> 
			<td>
			  <table width="100%" border="0" cellspacing="0" cellpadding="0">
				<tr>
				  <td class="SubTit" ><bean:message key="catPerfiles.subtitulo" /></td>
				</tr>
			  </table>
			</td>
		  </tr >
		</table> 
	    <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
	      <tr class="datos" height="28">
	        <td><bean:message key="catPerfiles.cvePerfil"/></td>
		    <td>
	 	      <html:text property="txtCvePerfil" styleClass="datosTxtEntrada" size="10" maxlength="8" onkeypress="KeyPressNum(0,0,this);"/>
	 	    </td>
	        <td><bean:message key="catPerfiles.nombre"/></td>
		    <td>
	 	      <html:text property="txtNombre" styleClass="datosTxtEntrada" size="30" maxlength="20" onkeypress="keyPressStr(1);" />
	 	    </td>
		    <td><bean:message key="catPerfiles.descripcion"/></td>
		    <td>
	 	      <html:text property="txtDescripcion" styleClass="datosTxtEntrada" size="30" maxlength="20" onkeypress="keyPressStr(1);" />
		    </td>
	      </tr>      
	    </table>
	  
	     
	    <logic:equal name="frmCatPerfilesForm" property="mostrarGuardaPerfil" value="S">
	<!-- 
	      <table width="95%" border="0" cellpadding="0" cellspacing="0" align="center">
	        <tr>
	          <td colspan="6" align="center" class="Estilo3"><bean:write name="frmCatPerfilesForm" property="msg"/></td>
	        </tr>
	      </table>
	 -->
	      <table width="95%" border="0" cellspacing="0" cellpadding="0" align="center">
	        <tr>  
	          <td>
	  		    <a href="#" type="button" class="boton" id="btnGuardar" onclick="jsGuardaPer('GuardarPerfil')" >Guardar</a>&nbsp;&nbsp;
		        <logic:equal name="frmCatPerfilesForm" property="mostrarBtnRestric" value="N">
		          <a href="#" type="button" class="boton" id="btnGuardar" onclick="jsSubmit('Consultar')" >Consultar</a>&nbsp;&nbsp;
		        </logic:equal>
		        <logic:equal name="frmCatPerfilesForm" property="mostrarBtnRestric" value="S">
		          <a href="#" type="button" class="boton" id="btnGuardar" onclick="jsSubmit('Condiciones')" >Restricciones</a>&nbsp;&nbsp;
		        </logic:equal>
		        <a href="#" type="button" class="boton" id="btnGuardar" onclick="jsSubmit('Limpiar')" >Limpiar</a>
		        <a href="#" type="button" class="boton" id="btnGuardar" onclick="jsSubmit('Reporte')" >Reporte</a>
		      </td>  
		    </tr>
		  </table>
		  <br>
		  <table width="95%" border="0" cellpadding="0" cellspacing="0" align="center">
	        <tr>  
	          <td align="center">
	            <display:table name="lstPerfiles" id="row" pagesize="5" class="EstiloFM" style="Width:600px; text-align: center;" requestURI="catPerfiles.do">
	              <display:column  title="Clave" style="Width:100px; text-align: center;">
				    <a href="javaScript:jsCargar('CargaPerfil',${row.cvePerfil})" >${row.cvePerfil}</a>
				  </display:column>
				  <display:column  title="Nombre" style="Width:250px; text-align: center;">
				    <a href="javaScript:jsCargar('CargaPerfil',${row.cvePerfil})" >${row.nombre}</a>
				  </display:column>
				  <display:column  title="Descripción" style="Width:250px; text-align: centre;">
				    <a href="javaScript:jsCargar('CargaPerfil',${row.cvePerfil})" >${row.descripcion}</a>
				  </display:column>
		        </display:table>
	          </td>  
		    </tr>
		  </table>
		</logic:equal>
		
		<logic:equal name="frmCatPerfilesForm" property="mostrarObjetos" value="S">
		  <br>
	      <table width="95%" border="0" cellpadding="0" cellspacing="0" align="center">
		    <tr>
		      <td>
		        <logic:equal name="frmCatPerfilesForm" property="mostrarEliminarObj" value="N">
		          <a href="#" type="button" class="boton" id="btnGuardar" onclick="jsGuardaRestricciones('SaveTree')" >Guardar</a>&nbsp;&nbsp;
		        </logic:equal>
		        <logic:equal name="frmCatPerfilesForm" property="mostrarEliminarObj" value="S">
		          <a href="#" type="button" class="boton" id="btnGuardar" onclick="jsSubmit('EliminarObj')" >Eliminar</a>&nbsp;&nbsp;
		        </logic:equal>
		        <a href="#" type="button" class="boton" id="btnGuardar" onclick="jsSubmit('LimpiarObj')" >Limpiar</a>&nbsp;&nbsp;
		        <a href="#" type="button" class="boton"  style="width: 150px;" id="btnGuardar" onclick="jsSubmit('ConsultarPerfiles')">Consultar Perfiles</a>	        
			  </td>	
		    </tr>
		  </table>
		  
	      <br>
		</logic:equal>   
		  <table width="100%"align="center">
	    	<tr>
	    	<td width="20%"></td>
	    		<td  width="50%" colspan="3"  >
	    			<div  	id="tree" style="width: 600px;height: 500px; overflow:auto;background-color: transparent;" ></div>
	    		</td>
	    	</tr>
	    </table> 
	    <html:hidden property="op"/> 
	    <html:hidden property="cvePerfil"/> 
	    <html:hidden property="cveObjeto"/>
	    <html:hidden property="txtRestricciones"/>
	    <html:hidden property="checkSeleconado" styleId="checks"/>
	 	<html:hidden property="checkDeSeleccionado" styleId="unCheck"/>
	 </html:form>
	 
	 
	  
	
	  
	  <table width="95%" border="0" cellpadding="0" cellspacing="0" align="center">
	    <tr>
	        <td colspan="8" align="center" class="Estilo3" style="background-image: url(<%=request.getContextPath()%>/media/images/txtCont.jpg)" ><bean:write name="frmCatPerfilesForm" property="msg"/></td>
		</tr>
	  </table>     
  	</div>
 </body>
 
</html>
  	