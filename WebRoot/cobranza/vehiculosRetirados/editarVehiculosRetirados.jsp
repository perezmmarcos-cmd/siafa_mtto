<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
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
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<script>
function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
	function jsQuitaComas()
	{
		frmVehiculosRetirados.txtMontoVenta.value=strQuitaComas(frmVehiculosRetirados.txtMontoVenta.value);
		frmVehiculosRetirados.txtMontoVenta.value = strQuitaComas(frmVehiculosRetirados.txtMontoVenta.value);
    }
	function jsPonComas()
	{
		frmVehiculosRetirados.txtMontoVenta.value= frmVehiculosRetirados.txtMontoVenta.value;
		frmVehiculosRetirados.txtMontoVenta.value = strPonComas(frmVehiculosRetirados.txtMontoVenta.value);
	}
	
	function strQuitaComas( pstrNumformateado )
	{
		   var strDato="";
		   var intl = pstrNumformateado.length;
		     for( ; intl > 0; intl-- ){
		          if( "0123456789.-".indexOf( pstrNumformateado.substring( intl - 1, intl )) > -1 )
		               strDato = pstrNumformateado.substring( intl - 1, intl ) + strDato;
		              }
		   return strDato;
    }

	function jsGuardarGarantia()
		{
			var operacion=frmVehiculosRetirados.idOper.value;
			var indexCombo = frmVehiculosRetirados.cboRetirados.selectedIndex;
			
			cobranza.getDefinitivo(operacion,function(data){
			if (frmVehiculosRetirados.cboRetirados.selectedIndex == 0 || frmVehiculosRetirados.cboRetirados.selectedIndex == 1  )
			{
			alert("No puede guardar retiro en Garantia, hasta seleccionar Estatus Garantia" );
			}
			else if(data == 1 && indexCombo != 1)
			{
			alert("no puedes cambiar estatus de definitivo a garantia!!");
			}
			else{
		    frmVehiculosRetirados.op.value = "guarda";
		 	frmVehiculosRetirados.submit();
		 	}
				});
		}
	
	function jsGuardarDefinitiva()
		{
			var operacion=frmVehiculosRetirados.idOper.value;
			var indexCombo = frmVehiculosRetirados.cboRetirados.selectedIndex;
			
			cobranza.getDefinitivaGarantia(operacion,function(data){
		if (frmVehiculosRetirados.cboRetirados.selectedIndex == 0 || frmVehiculosRetirados.cboRetirados.selectedIndex == 2  )
			{
			alert("No puede guardar retiro definitivo, hasta seleccionar Estatus Definitivo" );
			}
		else if(frmVehiculosRetirados.cboRetirados2.selectedIndex == 1 || frmVehiculosRetirados.cboRetirados2.selectedIndex == 2)
			{
			alert("No puede guardar retiro definitivo, hasta deseleccionar Estatus Definitivo" );
			frmVehiculosRetirados.txtMontoVenta.value = "";
			frmVehiculosRetirados.txtIdProsOper.value = "";
			}
		/*else if(frmVehiculosRetirados.txtMontoVenta.value != "")
			{
			alert("No puede guardar estatus definitivo, si Monto Venta tiene valores, ahora puede guardar" );
			frmVehiculosRetirados.txtMontoVenta.value = "";
			}*/
		else if (frmVehiculosRetirados.txtIdProsOper.value != "")
			{
		    alert("No puede guardar estatus definitivo, si Solicitud tiene valores, ahora puede guardar" );
			frmVehiculosRetirados.txtIdProsOper.value = "";
			}
		else if (data == "yesdatesReferencia")
			{
			alert("No puede guardar el estatus a definitivo, debido a que ya existe el estatus de Venta Referenciada" );
			}
		else
			{
			frmVehiculosRetirados.op.value = "guarda";
			frmVehiculosRetirados.submit();
		 	return;
			}
		});
		}
	
	function jsShowDependencias()
		{
			var ban=0;
			var indexCombo = frmVehiculosRetirados.cboRetirados.selectedIndex;
		 	var elem1 = document.getElementById('ocultaDefinitiva');
		    var elem2 = document.getElementById('ocultarGarantia');
		    var elem0 = document.getElementById('ocultarGarantiaElimina');
		    var elem3 = document.getElementById('ocultarCombo');
		    var indexCombo2 = frmVehiculosRetirados.cboRetirados2.selectedIndex;
		  	var elem11 = document.getElementById('ocultarDirecta');
		    var elem22 = document.getElementById('ocultarFinan');

			if(indexCombo == 2 && ban != 2)//garantia
			    {
				   elem1.style.display="none";
			       elem2.style.display="block";
			       elem0.style.display="block";
			       elem22.style.display="none";//-->
			       elem11.style.display="none";//-->
			       elem3.style.display="none";
			       ban=1;
			       return false;
			    }
		    else if(indexCombo == 1 && ban != 1)//definitiva
		    	{
	    		if(indexCombo2 == 0)
	    		{
			    	elem22.style.display="none";//-->
				    elem11.style.display="none";//-->
	    		}
	    		else if(indexCombo2 == 1)
	    		{
				    elem22.style.display="none";//-->directa
				    
	    		}
	    		else if(indexCombo2 == 2)
	    		{
				    elem11.style.display="none";//-->
	    		}
		    	elem2.style.display="none";
		    	elem0.style.display="none";
		    	elem1.style.display="block";
				elem3.style.display="block";
				ban=2;
		    	return false;
		       }
		}
	
	function jsCombo2()
			{
				var bar=0;
			    var indexCombo2 = frmVehiculosRetirados.cboRetirados2.selectedIndex;
			  	var elem11 = document.getElementById('ocultarDirecta');
			    var elem22 = document.getElementById('ocultarFinan');
			    if(indexCombo2 == 0)//
					{
				       elem11.style.display="none";
				       elem22.style.display="none";
					}
			 	if(indexCombo2 == 1 && bar != 22)//directa
				    {	
				       elem11.style.display="block"; 
				       elem22.style.display="none";
				       bar=11;
				       return false;
				    }
			    if(indexCombo2 == 2 && bar != 11 )//refinanciar
			    	{
			    	elem22.style.display="block";
			    	elem11.style.display="none";
			    	bar=22;
			    	return false;
			    	}

		}
	
	function jsGuardarReFinanciar()
		{
		var operacion=frmVehiculosRetirados.idOper.value;
		cobranza.getDefinitivaGarantia(operacion,function(data){
		sizeString = frmVehiculosRetirados.txtIdProsOper.value;
		if(frmVehiculosRetirados.txtMontoVenta.value != "")
			    {
				alert("El campo Monto de Venta tiene datos, se limpiara Monto Venta, Ahora puede guardar la solicitud ")
				frmVehiculosRetirados.txtMontoVenta.value = "";
			    }
		else if(frmVehiculosRetirados.txtIdProsOper.value == "")
				{
				alert("Verifique que el campo Solicitud este lleno ")
			 	}
		else if(frmVehiculosRetirados.cboRetirados2.selectedIndex == 0)
				{
				alert("Verifique que exista la seleccion de Estatus Definitivos")
				}
		else if(frmVehiculosRetirados.cboRetirados2.selectedIndex == 1)
				{
				alert("Verifique que la seleccion sea Venta Directa ")
				}
		else if(data == "yesdatesDirecta")
				{
				alert("No puede cambiar el estatus a Venta Referenciada, debido a que ya existe una Venta Directa ")
				}
		else if (sizeString.length > 6)
				{
					alert("Ingrese una solicitud adecuada ")
				}
			else
				{
				frmVehiculosRetirados.op.value = "guarda";
			 	frmVehiculosRetirados.submit();
			 	frmVehiculosRetirados.txtIdProsOper.value="";
				}
		});
		}
	
	function jsGuardarDirecta()
		{
		var operacion=frmVehiculosRetirados.idOper.value;
		var indexCombo = frmVehiculosRetirados.cboRetirados.selectedIndex;

		cobranza.getDefinitivaGarantia(operacion,function(data){
		
		if(frmVehiculosRetirados.txtMontoVenta.value == "")
			{
				alert("Verifique que el campo Monto Venta este lleno")
		 	}
		else if(frmVehiculosRetirados.txtIdProsOper.value != "")
			{
				alert("El campo de Solicitud tiene datos, se limpiara campo de Solicitud, Ahora puede guardar el Monto")
				frmVehiculosRetirados.txtIdProsOper.value="";
		 	}
		else if(frmVehiculosRetirados.cboRetirados2.selectedIndex == 0)
				{
				alert("Verifique que exista la seleccion de Estatus Definitivos")
				}
		else if(frmVehiculosRetirados.cboRetirados2.selectedIndex == 2)
				{
				alert("Verifique que la seleccion sea Venta Referenciada ")
				}
		else if(data == "yesdatesReferencia")
				{
				alert("No puede cambiar el estatus a Venta Directa, debido a que ya existe una Venta Referenciada ")
				}
			else
				{
				frmVehiculosRetirados.op.value = "guarda";
				jsQuitaComas();
				frmVehiculosRetirados.submit();
			 	frmVehiculosRetirados.txtMontoVenta.value="";
				}
		
				});
		}
	
	function CerrarWin()
		{
			document.close();
			document.location.href = "<%=request.getContextPath()%>/vehiculos.do?op=inicio";
		}

	function jsLimpia()
	{
		frmVehiculosRetirados.txtIdProsOper.value = "";
		frmVehiculosRetirados.txtMontoVenta.value = "";
		frmVehiculosRetirados.cboRetirados2.options[0].selected = true
	}

	function jsDivs()
	{
		var elem11 = document.getElementById('ocultarDirecta');
	    var elem22 = document.getElementById('ocultarFinan');
	    var elem2 = document.getElementById('ocultarGarantia');
	    var elem0 = document.getElementById('ocultarGarantiaElimina');
	 	var elem1 = document.getElementById('ocultaDefinitiva');
	
		if(frmVehiculosRetirados.cboRetirados2.selectedIndex == 1)
			{
		  		elem11.style.display="block";
			} 
		if(frmVehiculosRetirados.cboRetirados2.selectedIndex == 2)
			{
			  	elem22.style.display="block";
			}
		var elem3 = document.getElementById('ocultarCombo');
		var indexCombo = frmVehiculosRetirados.cboRetirados.selectedIndex;
		if(indexCombo == 0)
	 		{
		var elem11 = document.getElementById('ocultarDirecta');
	    var elem22 = document.getElementById('ocultarFinan');
	    var elem2 = document.getElementById('ocultarGarantia');
	    var elem0 = document.getElementById('ocultarGarantiaElimina');
	 	var elem1 = document.getElementById('ocultaDefinitiva');
	 		}
		
		if(indexCombo == 2)
			{
			 	elem1.style.display="none";
			}
	 	if(indexCombo == 0 || indexCombo == 2)
	 		{
	 	        elem3.style.display="none";
	   	        elem2.style.display="none";
	   	        elem0.style.display="none";
	   	        elem1.style.display="none";
	   		}
	 	if(indexCombo == 1)
	 		{
	 		elem2.style.display="none";
	 		elem0.style.display="none";
	 		}
	 	
	}
	
	function jsDeleteGarantia()
	{
		var operacion=frmVehiculosRetirados.idOper.value;
		var indexCombo = frmVehiculosRetirados.cboRetirados.selectedIndex;
		cobranza.getDefinitivo(operacion,function(data){
			cobranza.getGarantia(operacion,function(data2){
			
		if(data == 1 && indexCombo != 1)
		{
			alert("no puedes eliminar el estatus debido a que el estatus actual es definitivo!!");
		}
		else if(data2 == null || data2 == 0)
			{
			alert("no puedes eliminar el estatus debido a que el estatus actual es nulo");
			}
		else
		{
			frmVehiculosRetirados.op.value = "deleteGarantia";
		    frmVehiculosRetirados.submit();
		}
		});
		});
	}
	
	function jsShowGarantiaButon()
	{
		var indexCombo = frmVehiculosRetirados.cboRetirados.selectedIndex;
		if(indexCombo == 2)
			{
		var elem2 = document.getElementById('ocultarGarantia');
		var elem0 = document.getElementById('ocultarGarantiaElimina');
		elem2.style.display="block";
		elem0.style.display="block";
	  	    }
	}
	
	function jsClean()
	{
		var operacion = frmVehiculosRetirados.idOper.value;
		var indexCombo = frmVehiculosRetirados.cboRetirados.selectedIndex;
		var indexCombo2 = frmVehiculosRetirados.cboRetirados2.selectedIndex;
		var elem11 = document.getElementById('ocultarDirecta');
	    var elem22 = document.getElementById('ocultarFinan');
		var elem2 = document.getElementById('ocultarGarantia');
		var elem1 = document.getElementById('ocultaDefinitiva');
		var elem44 = document.getElementById('ocultaDefinitivaSelect');
		var elem77 = document.getElementById('ocultarbotonGuardarDirecta');
		var elem88 = document.getElementById('ocultarFinanBoton');
		cobranza.getDefinitivaGarantia(operacion,function(data){
			
		if(data == "yesdatesDirecta")
		{
		    elem2.style.display="none";
		    frmVehiculosRetirados.cboRetirados.disabled = true;
		    frmVehiculosRetirados.cboRetirados2.disabled = true;
		    elem77.style.display="none";
		    elem88.style.display="none";
		}
		if(data == "yesdatesReferencia")
		{
			elem2.style.display="none";
			frmVehiculosRetirados.cboRetirados.disabled = true;
		    frmVehiculosRetirados.cboRetirados2.disabled = true;
		    elem77.style.display="none";
		    elem88.style.display="none";
		}
		
		if( data == "yesdatesReferencia")
		{
			elem11.style.display="none";
			elem1.style.display="none";
			elem44.style.display="none";
			frmVehiculosRetirados.cboRetirados.disabled = true;
		    frmVehiculosRetirados.cboRetirados2.disabled = true;
		    elem77.style.display="none";
		    elem88.style.display="none";

		}
		if(data == "yesdatesDirecta")
		{
			elem22.style.display="none";
			elem1.style.display="none";
			elem44.style.display="none";
			frmVehiculosRetirados.cboRetirados.disabled = true;
		    frmVehiculosRetirados.cboRetirados2.disabled = true;
		    elem77.style.display="none";
		    elem88.style.display="none";
		}
			
		if(indexCombo == 2 && data == "yesdatesDirecta")
		{
			  elem2.style.display="none";
			  elem77.style.display="block";
		      elem88.style.display="block";
		}
		if(indexCombo == 2 && data == "yesdatesReferencia")
		{
			elem2.style.display="none";
			elem77.style.display="block";
		    elem88.style.display="block";
			
		}
		
		if(indexCombo2 == 1 && data == "yesdatesReferencia")
		{
			elem11.style.display="none";
			elem1.style.display="none";
			elem44.style.display="none";
			elem77.style.display="block";
		    elem88.style.display="block";
			

		}
		if(indexCombo2 == 2 && data == "yesdatesDirecta")
		{
			elem22.style.display="none";
			elem1.style.display="none";
			elem44.style.display="none";
			elem77.style.display="block";
		    elem88.style.display="block";
			
		}
		
		});
		
		cobranza.getDefinitivo(operacion,function(data2){
			if(data2 == 1)
				{
				 elem2.style.display="none";
				}
		});
		
	
	}
	
	function jsBorraMensaje()
	{
		var elem111 = document.getElementById('ocultarMensaje');
		elem111.style.display="none";		
	}
	function jsHabilitaBoton()
	{
		var indexCombo = frmVehiculosRetirados.cboRetirados.selectedIndex;
		var indexCombo2 = frmVehiculosRetirados.cboRetirados2.selectedIndex;
		var operacion=frmVehiculosRetirados.idOper.value;
		var elem77 = document.getElementById('ocultarbotonGuardarDirecta');
		var elem88 = document.getElementById('ocultarFinanBoton');

		var elem11 = document.getElementById('ocultarDirecta');
	    var elem22 = document.getElementById('ocultarFinan');
		var elem2 = document.getElementById('ocultarGarantia');
		var elem0 = document.getElementById('ocultarGarantiaElimina');
		var elem1 = document.getElementById('ocultaDefinitiva');
		var elem44 = document.getElementById('ocultaDefinitivaSelect');
		
		
		elem77.style.display="block";
		elem88.style.display="block";
		if(indexCombo == 1)
			{
			elem77.style.display="none";
			elem88.style.display="none";
			}
		if(indexCombo == 2)
			{
			elem77.style.display="none";
			elem88.style.display="none";
			}
		if(indexCombo == 0)
			{
			elem77.style.display="none";
			elem88.style.display="none";
			elem11.style.display="none";
			elem22.style.display="none";
			elem2.style.display="none";
			elem0.style.display="none";
			elem1.style.display="none";
			//elem44.style.display="none";

			}
		if(indexCombo2 == 2)
			{
			elem77.style.display="none";
			elem88.style.display="block";
			}
		if(indexCombo2 == 1)
			{
			elem88.style.display="none";
			elem77.style.display="block";
			}
			cobranza.getGarantia(operacion,function(data2){
			if(data2 == null || data2 == 0)
			{
				var elem0 = document.getElementById('ocultarGarantiaElimina');
				elem0.style.display="none";
			}
			});

	}
	
	
		   
</script>
</head>
<body onload="jsDivs(); jsPonComas();jsShowGarantiaButon();jsClean();" onKeyDown="javascript:jsVerificarF5()">
	<html:form action="/vehiculos" method="post">

				
   <table width="100%" >
   
   <tr>
       <td>
         <table width="100%">
           <tr>
             <td class="SubTit">Datos de Operacion</td>
           </tr>
         </table>
       </td>
   </tr>
   <tr> 
       <td>  
         <table width="100%">
         <tr>
         <td>
         </td>
         </tr>
           <tr>
           <td>
           <table width="90%"  border="0" >
            <tr> 
 			<td class="datos">
 			 <table width="70%"  border="0">	
 			    <tr>
				<td width="7%" class="datos" width="10%"><bean:message key="ConsultaD.contrato"/></td>
				<td width="1%"> &nbsp; </td>
			    <td width="7%" class="datosNumero" width="10%"><bean:write name="frmVehiculosRetirados" property="txtContrato"/></td>
				</tr>
	 	 		 <tr>
	 			 <td width="7%" class="datos"><bean:message key="ConsultaD.pvehiculo"/></td>
	 			 <td width="1%"> &nbsp; </td>
			     <td width="7%" class="datosNumero"><bean:write name="frmVehiculosRetirados" property="txtPvehiculo"/></td>
	 			 </tr>
				 <tr>
				 <td width="7%" class="datos"><bean:message key="ConsultaD.saldoFinan"/></td>
				 <td width="1%"> &nbsp; </td>
	             <td width="7%" class="datosNumero"><bean:write name="frmVehiculosRetirados" property="txtTotalfinancear"/></td>    
				 </tr>
				 <tr>
				 <td width="7%" class="datos"><bean:message key="ConsultaD.amort"/></td >
				 <td width="1%"> &nbsp; </td>
	             <td width="7%" class="datosNumero"><bean:write name="frmVehiculosRetirados" property="txtPagosrealizados"/></td>   
				 </tr>
				 <tr>
				 <td width="7%" class="datos"><bean:message key="ConsultaD.insoluto"/></td>
				 <td width="1%"> &nbsp; </td>
	             <td width="7%" class="datosNumero"><bean:write name="frmVehiculosRetirados" property="txtNoDevengado"/></td>
				 </tr>
				 <tr>
				 <td width="7%" class="datos"><bean:message key="ConsultaD.saldovencido"/></td>
				 <td width="1%"> &nbsp; </td>
	             <td width="7%" class="datosNumero"><bean:write name="frmVehiculosRetirados" property="txtVencido"/></td>
				 </tr>
				 <tr>
				 <td width="7%" class="datos">Total Pendiente</td>
				 <td width="1%"> &nbsp; </td>
	             <td width="7%" class="datosNumero"><bean:write name="frmVehiculosRetirados" property="txtInsoluto"/></td>
	        	 </tr>
			</table>		
 			</td> 	
			<td class="datos">
 		   <table width="70%" border="0">	
 		   		<tr>
				<td width="7%" class="datos">Cliente</td>
		 		<td width="10%" class="datosNumero"><bean:write name="frmVehiculosRetirados" property="txtNombre"/></td>
				</tr>
			   <tr> 
	             <td width="7%" class="datos"><bean:message key="ConsultaD.cimpagadas"/></td>
		         <td width="10%" class="datosNumero"><bean:write name="frmVehiculosRetirados" property="txtNumImpag"/></td>    
	           </tr>
		       <tr> 
	             <td width="7%" class="datos"><bean:message key="ConsultaD.iimpagado"/></td>
		         <td width="10%" class="datosNumero"><bean:write name="frmVehiculosRetirados" property="txtImpImpag"/></td>       
	           </tr>
	            <tr>
	             <td width="7%" class="datos"><bean:message key="ConsultaD.fechaini"/></td>
		         <td width="10%" class="datosNumero"><bean:write name="frmVehiculosRetirados" property="txtFechaini"/></td>
	           </tr>
	            <tr>
	             <td width="7%" class="datos"><bean:message key="calculaMoratorios.peor"/></td> 
		         <td width="10%" class="datosNumero"><bean:write name="frmVehiculosRetirados" property="peorCartera"/></td>  
	           </tr>
			   <tr>
				 <td width="7%" class="datos"><bean:message key="ConsultaD.pagosReali"/></td>
			     <td width="10%" class="datosNumero"><bean:write name="frmVehiculosRetirados" property="txtPagosReali"/></td>
	        	</tr>
				 <tr>
				 <td width="7%" class="datos"><bean:message key="ConsultaD.incidencias"/></td>
			     <td width="10%" class="datosNumero"><bean:write name="frmVehiculosRetirados" property="txtIncidencias"/></td>
	        	</tr>
			</table>		
 			</td> 	
           </tr>
           
           </table>
           </td>
           </tr>
         </table>
         </td>
      </tr> 
      
   </table>




		<div id="ventana">
<div id="hideAllDefinitivos" style="display:block;">
			<table width="100%" >
			<tr>
			<td class="SubTit">
			Cambio de Estatus
			</td>
			</tr>
			<tr><td>&nbsp;</td></tr>
			</table>
			<table >
			<tr>
			<td>
			<div  id="ocultaDefinitivaSelect"  style="display:block;">
			<table width="100%" border="0">
			<tr>
			<td class="datos" width="90%" >
		         <bean:message key="retirados.CambioEstatusRetirado"/>
			</td>
			<td width="10%">
				<html:select property="cboRetirados"  onchange="jsLimpia();jsShowDependencias();jsClean();jsBorraMensaje();jsHabilitaBoton();"> 
				<html:option value="---- Selecionar ----"></html:option>
					<html:optionsCollection property="lstRetirados" label="descripcion" value="clave"  />
				</html:select>
			</td>
			</tr>	
			</table>
			</div>
			</td>
			<td >


		   <div  id="ocultaDefinitiva"  style="display:block;">
		   
		   <table border="0" cellspacing="0" width="100%">	        	
			                  	<tr>
			                  	<td width="100%">
			                  	<html:button property="btnSearch" value="Guardar" styleClass="boton"  onclick="jsGuardarDefinitiva();"/>
						        </td>
						        </tr>
		   </table>	 
		   
		   </div>      
		  </td>
		  </tr>
		  </table>
  		  <div  id="ocultarGarantia" style="display:block;" >

	   		    <table border="0">	
	   			<tr>
				<td>
	                <html:button property="btnSearch" value="Guardar" styleClass="boton"  onclick="jsGuardarGarantia();"/>
				</td>
				</tr>

				</table>
				
         </div>
  		  <div  id="ocultarGarantiaElimina" style="display:block;" >

	   		    <table border="0">	
				<tr>
                  	<td width="100%">
                  	<html:button property="btnSearch" value="eliminar" styleClass="boton"  onclick="jsDeleteGarantia();"/>
			        </td>
				</tr>
				</table>
				
         </div>
          
         
         
          <div  id="ocultarCombo" style="display:block;" >

			   	<table border="0">	
			   	<tr>
			   	<td class="datos" >
					<bean:message key="retirados.CambioEstatusRetiradoDefinitivo"/>
				</td>
				<td >
					<html:select property="cboRetirados2" onchange="jsCombo2();jsClean();jsBorraMensaje();jsHabilitaBoton();" >
						<html:option value="---- Selecionar ----"></html:option> 	
						<html:optionsCollection property="lstRetirados2" label="descripcion" value="clave"/>
					</html:select>
				</td>
				</tr>
				</table>

	   	  </div>
	      <div id="ocultarDirecta" style="display:none;" >

          <table border="0">	        	
 						<tr>
 						<td  class="datos">
 				      	    <bean:message key="retirados.MontoVenta"/>
	                  	</td>
	                    
						 <td  class="datos">
						 
				             <html:text 
				             name="frmVehiculosRetirados"
				             property="txtMontoVenta" 
				             styleClass="datosTxtEntrada" 
				             size="13" 
						     onkeypress="return KeyPressNum2(10,2,this);" 
							 onblur="this.value=strPonComas(this.value);"
							 onfocus="this.value=strQuitaComas(this.value);" 
						/>
							 
						 </td>
      			            </tr>	
      			            <tr>
      			            </tr>
         </table>

         </div>
         
         <div id="ocultarbotonGuardarDirecta" style="display:none;" >

          <table border="0">	        	
 						<tr>
      			          	<td>
      			      		    <html:link href="javaScript:jsGuardarDirecta();" styleClass="boton" styleId="Consultar">Guardar</html:link>														          		
			          	</td>
      			            </tr>	
      			            <tr>
      			            </tr>
         </table>

         </div>
         
         
         <div id="ocultarFinan" style="display:none;" >
			 <table>	        	
	                  	<tr>
	                  	<td class="datos" >
	                  	    <bean:message key="retirados.Solicitud"/>
	                  	</td>
				        <td> 
				          	<html:text maxlength="6" size="14" styleClass="datosTxtEntrada" onkeypress="return KeyPressNum(0,0,this)" name="frmVehiculosRetirados" property="txtIdProsOper" />
				        </td>
				        </tr>
				        <tr>
				        </tr>
			</table>
		</div>
		<div id="ocultarFinanBoton" style="display:none;" >
			 <table>	        	
	                  	<tr>

				        <td>
		          			<html:link href="javaScript:jsGuardarReFinanciar();" styleClass="boton" styleId="Consultar">Guardar</html:link>														          		
			          	</td>
				        </tr>
				        <tr>
				        </tr>
			</table>
		</div>
		<div id="ocultarMensaje" style="display:block;" >
		<table width="100%" >
	   <tr>
		<td width="100%">
		
		  <table width="100%" border="0" cellpadding="0" cellspacing="0">
			<logic:messagesPresent>
				<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
			</logic:messagesPresent>
			<html:messages id="msg" message="true">
				<tr class="datos"><td><bean:write name="msg"/></td></tr>
			</html:messages>
		  </table>
		  
		</td>
	  </tr> 
		</table>
		</div>

</div>
		</div>
		<nested:hidden name="frmVehiculosRetirados" property="fechaVentaTxt" styleId="fechaVentaTxt"/>
		<nested:hidden name="frmVehiculosRetirados" property="montoVenta" styleId="montoVenta"/>
		<nested:hidden name="frmVehiculosRetirados" property="idProsOper" styleId="idProsOper"/>		
		<nested:hidden name="frmVehiculosRetirados" property="op" styleId="op" />
		<nested:hidden name="frmVehiculosRetirados" property="idOper" styleId="idOper"/>
				
    
	</html:form>
</body>
</html:html>

