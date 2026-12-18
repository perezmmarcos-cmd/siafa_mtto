<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
	response.setHeader("Cache-Control", "no-cache");
	response.setHeader("Cache-Control", "no-store");
	response.setHeader("Pragma", "no-cache");
	response.setDateHeader("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html:html>
<head>
	<title>:: FINANMADRID :: Autorizaciones</title>
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
	<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css"
		rel="stylesheet" type="text/css">
	<link
		href="<%=request.getContextPath()%>/media/css/EstiloAutorizaciones.css"
		rel="stylesheet" type="text/css">

	<script type="text/javascript"
		src="<%=request.getContextPath()%>/scripts/util.js"></script>
	<script type="text/javascript" src="scripts/tools.js"></script>
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
	<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 
	<script type="text/javascript"
		src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>	
	<link rel="stylesheet" type="text/css"
		href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/forms.css" />
	<script src='<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js'></script>
	<script type="text/javascript">
	var windSolAnt;
	var mask= new Ext.LoadMask(Ext.getBody(), {msg:'Espera...', removeMask:false});
	
	function generateWinSolAnt(url){
			
    	return new Ext.Window(
    		{
                applyTo     : 'ventana',
                layout      : 'fit',
                width       : 1030,
                autoScroll	: true,
                closable: false,
                closeAction: 'hide',                
                height      : 600,                             	
                 y			: 10,              
                modal		: true,             
                draggable	: false,
                expandOnShow  : true ,              
           		html: '<iFrame src="'+url+'" name="treeWind" id="treeWind"   style="width: 1000px; height: 600px;" frameborder="0"></iFrame>' ,              
                buttons: [{
                    text     : 'cerrar',
                   handler  : function(){
                        windSolAnt.hide();
                    }
                }]                                                                                                  
            }
        );
    }
	
	function detalleSolAnterior(idProsOper) {
			windExiste(idProsOper)			
	}
	
	function windExiste(idProsOper){
		var url="detalleSolAnteriores.do?idProsOper="+idProsOper;
		if(!windSolAnt){
			windSolAnt=generateWinSolAnt(url);
		}
		else if(windSolAnt){
				var iframe = Ext.get('treeWind');
	            iframe.dom.src =url;
		}
		windSolAnt.show();
	}
	
	function cerrar(){
	 	windSolAnt.hide();
	}
	
</script>

</head>
<body onLoad="iniciaMascara();">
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
	
</body>
</html:html>
