<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>

<head>
<title>:: FINANMADRID :: Pago Comisión</title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>



<script>

	function jsVerificaTecla(num,obj) {
	    var indice=parseInt(num);
	    if((window.event.keyCode > 47 && window.event.keyCode < 58)||(window.event.keyCode > 95 && window.event.keyCode < 106)) {
			if(indice!=18) {
		  		indice = indice + 1;
		   	}
		   	eval('siafaForm.txtCuenta'+indice+'.focus()');
		   	return true;
	    }
     
     	if(window.event.keyCode == 8) {
	        if(obj=="") {
	           if(indice>4) {
	              indice=indice-1;
	              eval('siafaForm.txtCuenta'+indice+'.value=""');
	              eval('siafaForm.txtCuenta'+indice+'.focus()');
	              return true;
	           }
	        }
	     }
  	}

	
  function jsVerificaTeclaVal(num,obj){
     var indice=parseInt(num);
     if((window.event.keyCode > 47 && window.event.keyCode < 58)||(window.event.keyCode > 95 && 
       window.event.keyCode < 106))
     {
	   if(indice!=18)
	  	 indice=indice+1;
	   eval('siafaForm.txtValCuenta'+indice+'.focus()');
	   return true;
     }
     if(window.event.keyCode == 8)
     {
        if(obj=="")
        {
           if(indice>4)
           {
              indice=indice-1;
              eval('siafaForm.txtValCuenta'+indice+'.value=""');
              eval('siafaForm.txtValCuenta'+indice+'.focus()');
              return true;
           }
        }
     }
  }
   
	
function jsConsultarCatalogo(){
	
	if(
	    document.getElementById("txtMaternoBitacora").value=="" &&
		document.getElementById("txtPaternoBitacora").value=="" &&
		document.getElementById("txtNombreBitacora").value=="" &&
		document.getElementById("txtContratoBitacora").value=="" &&
		document.getElementById("txtRfcBitacora").value=="" &&
		document.getElementById("tipoCuenta").value=="" &&
		document.getElementById("bancos").value=="" &&
		document.getElementById("txtRfcBitacora").value == ""
	
	){
		
		alert("Tienes que seleccionar alguna opción");
	}else{
		document.getElementById("op").value="consultar";
		document.getElementById("subOp").value="consultarCatalogo";
		document.getElementById("txtMaternoBitacora").value;
		document.getElementById("txtPaternoBitacora").value;
		document.getElementById("txtNombreBitacora").value;
		document.getElementById("txtContratoBitacora").value;
		document.getElementById("txtRfcBitacora").value;
		document.getElementById("tipoCuenta").value;
		document.getElementById("bancos").value;
		document.getElementById("txtRfcBitacora").value;
		document.getElementById("txtCuenta1").value;
		document.getElementById("txtCuenta2").value;
		document.getElementById("txtCuenta3").value;
		document.getElementById("txtCuenta4").value;
		document.getElementById("txtCuenta5").value;
		document.getElementById("txtCuenta6").value;
		document.getElementById("txtCuenta7").value;
		document.getElementById("txtCuenta8").value;
		document.getElementById("txtCuenta9").value;
		document.getElementById("txtCuenta10").value;
		document.getElementById("txtCuenta11").value;
		document.getElementById("txtCuenta12").value;
		document.getElementById("txtCuenta13").value;
		document.getElementById("txtCuenta14").value;
		document.getElementById("txtCuenta15").value;
		document.getElementById("txtCuenta16").value;
		document.getElementById("txtCuenta17").value;
		document.getElementById("txtCuenta18").value;
		document.getElementById("txtValCuenta1").value;
		document.getElementById("txtValCuenta2").value;
		document.getElementById("txtValCuenta3").value;
		document.getElementById("txtValCuenta4").value;
		document.getElementById("txtValCuenta5").value;
		document.getElementById("txtValCuenta6").value;
		document.getElementById("txtValCuenta7").value;
		document.getElementById("txtValCuenta8").value;
		document.getElementById("txtValCuenta9").value;
		document.getElementById("txtValCuenta10").value;
		document.getElementById("txtValCuenta11").value;
		document.getElementById("txtValCuenta12").value;
		document.getElementById("txtValCuenta13").value;
		document.getElementById("txtValCuenta14").value;
		document.getElementById("txtValCuenta15").value;
		document.getElementById("txtValCuenta16").value;
		document.getElementById("txtValCuenta17").value;
		document.getElementById("txtValCuenta18").value;
		mostrarMascara();
		document.forms[0].submit();
	}

  }

 	function jsGuardarCatalogo(){
 		//bancomer
 		if(siafaForm.bancos.value != '3'){
		 			if ( siafaForm.tipoCuenta.value == '3' &&
		          	!jsValidarRequeridos("txtContratoBitacora,txtCuenta1,txtCuenta2,txtCuenta3,txtCuenta4,txtCuenta5,txtCuenta6," +
		         	"txtCuenta7,txtCuenta8,txtCuenta9,txtCuenta10,txtCuenta11,txtCuenta12,txtCuenta13,txtCuenta14," +
		         	"txtCuenta15,txtCuenta16,txtCuenta17,txtCuenta18,txtValCuenta1,txtValCuenta2,txtValCuenta3,txtValCuenta4,txtValCuenta5,txtValCuenta6," +
		         	"txtValCuenta7,txtValCuenta8,txtValCuenta9,txtValCuenta10,txtValCuenta11,txtValCuenta12,txtValCuenta13,txtValCuenta14," +
		         	"txtValCuenta15,txtValCuenta16,txtValCuenta17,txtValCuenta18,maternoBitacora,paternoBitacora,nombreBitacora,txtRfcBitacora", siafaForm)) {
		 			
		 			
		 	     	return;
		 	   		}
 			
 		}
 		else if (siafaForm.tipoCuenta.value == '2' &&
         	!jsValidarRequeridos("txtContratoBitacora,txtCuenta1,txtCuenta2,txtCuenta3,txtCuenta4,txtCuenta5,txtCuenta6," +
         	"txtCuenta7,txtCuenta8,txtCuenta9,txtCuenta10,txtCuenta11,txtCuenta12,txtCuenta13,txtCuenta14," +
         	"txtCuenta15,txtCuenta16,txtValCuenta1,txtValCuenta2,txtValCuenta3,txtValCuenta4,txtValCuenta5,txtValCuenta6," +
         	"txtValCuenta7,txtValCuenta8,txtValCuenta9,txtValCuenta10,txtValCuenta11,txtValCuenta12,txtValCuenta13,txtValCuenta14," +
         	"txtValCuenta15,txtValCuenta16,maternoBitacora,paternoBitacora,nombreBitacora,txtRfcBitacora", siafaForm)) {
         	return;
       } else if (!jsValidarRequeridos("bancos,tipoCuenta", document.siafaForm)) {
    	    
         	return;
       }
 	   if(siafaForm.tipoCuenta.value == '3' && 
          document.siafaForm.txtCuenta1.value != document.siafaForm.txtValCuenta1.value || 
    	  document.siafaForm.txtCuenta2.value != document.siafaForm.txtValCuenta2.value || 
    	  document.siafaForm.txtCuenta3.value != document.siafaForm.txtValCuenta3.value || 
    	  document.siafaForm.txtCuenta4.value != document.siafaForm.txtValCuenta4.value || 
    	  document.siafaForm.txtCuenta5.value != document.siafaForm.txtValCuenta5.value || 
    	  document.siafaForm.txtCuenta6.value != document.siafaForm.txtValCuenta6.value || 
    	  document.siafaForm.txtCuenta7.value != document.siafaForm.txtValCuenta7.value || 
    	  document.siafaForm.txtCuenta8.value != document.siafaForm.txtValCuenta8.value || 
    	  document.siafaForm.txtCuenta9.value != document.siafaForm.txtValCuenta9.value || 
    	  document.siafaForm.txtCuenta10.value != document.siafaForm.txtValCuenta10.value || 
    	  document.siafaForm.txtCuenta11.value != document.siafaForm.txtValCuenta11.value || 
    	  document.siafaForm.txtCuenta12.value != document.siafaForm.txtValCuenta12.value || 
    	  document.siafaForm.txtCuenta13.value != document.siafaForm.txtValCuenta13.value || 
    	  document.siafaForm.txtCuenta14.value != document.siafaForm.txtValCuenta14.value || 
    	  document.siafaForm.txtCuenta15.value != document.siafaForm.txtValCuenta15.value || 
    	  document.siafaForm.txtCuenta16.value != document.siafaForm.txtValCuenta16.value ||
    	  document.siafaForm.txtCuenta17.value != document.siafaForm.txtValCuenta17.value || 
    	  document.siafaForm.txtCuenta18.value != document.siafaForm.txtValCuenta18.value  ){
 		   
    		alert('El número de cuenta no corresponde al número de cuenta a validar.');
    	   return;	   
		}else if(siafaForm.tipoCuenta.value == '2' && 
          document.siafaForm.txtCuenta1.value != document.siafaForm.txtValCuenta1.value || 
    	  document.siafaForm.txtCuenta2.value != document.siafaForm.txtValCuenta2.value || 
    	  document.siafaForm.txtCuenta3.value != document.siafaForm.txtValCuenta3.value || 
    	  document.siafaForm.txtCuenta4.value != document.siafaForm.txtValCuenta4.value || 
    	  document.siafaForm.txtCuenta5.value != document.siafaForm.txtValCuenta5.value || 
    	  document.siafaForm.txtCuenta6.value != document.siafaForm.txtValCuenta6.value || 
    	  document.siafaForm.txtCuenta7.value != document.siafaForm.txtValCuenta7.value || 
    	  document.siafaForm.txtCuenta8.value != document.siafaForm.txtValCuenta8.value || 
    	  document.siafaForm.txtCuenta9.value != document.siafaForm.txtValCuenta9.value || 
    	  document.siafaForm.txtCuenta10.value != document.siafaForm.txtValCuenta10.value || 
    	  document.siafaForm.txtCuenta11.value != document.siafaForm.txtValCuenta11.value || 
    	  document.siafaForm.txtCuenta12.value != document.siafaForm.txtValCuenta12.value || 
    	  document.siafaForm.txtCuenta13.value != document.siafaForm.txtValCuenta13.value || 
    	  document.siafaForm.txtCuenta14.value != document.siafaForm.txtValCuenta14.value || 
    	  document.siafaForm.txtCuenta15.value != document.siafaForm.txtValCuenta15.value || 
    	  document.siafaForm.txtCuenta16.value != document.siafaForm.txtValCuenta16.value
		  ){
			
    		alert('El número de cuenta no corresponde al número de cuenta a validar.');
    	   return;	
		}
 		
 	    document.getElementById("op").value="guardar";
 	    document.getElementById("subOp").value="guardarCatalogo";
		document.getElementById("txtContratoBitacora").value;
 	    document.getElementById("txtMaternoBitacora").value;
		document.getElementById("txtPaternoBitacora").value;
		document.getElementById("txtNombreBitacora").value;
		document.getElementById("txtRfcBitacora").value;
		mostrarMascara();
		document.forms[0].submit();
 	}	



  function jsVerificaTipo(){
    jsHabilita(true);
    if (document.siafaForm.tipoCuenta.value == '2'){
      posicionaCombo(document.siafaForm.bancos,2);
      Habilitacombo(document.siafaForm.bancos,false);
      jsCuenta(true);
      Habilitatexto(document.siafaForm.txtCuenta17,false);
      Habilitatexto(document.siafaForm.txtCuenta18,false);
      Habilitatexto(document.siafaForm.txtValCuenta17,false);
      Habilitatexto(document.siafaForm.txtValCuenta18,false);
    }
    else {
      jsCuenta(true);
      document.siafaForm.bancos.value = "";
      Habilitacombo(document.siafaForm.bancos,true);
      Habilitatexto(document.siafaForm.txtCuenta1,false);
      Habilitatexto(document.siafaForm.txtCuenta2,false);
      Habilitatexto(document.siafaForm.txtCuenta3,false);
      Habilitatexto(document.siafaForm.txtValCuenta1,false);
      Habilitatexto(document.siafaForm.txtValCuenta2,false);
      Habilitatexto(document.siafaForm.txtValCuenta3,false);
    }
  }


  function jsIdeBco(banco){
  	if(banco.options[banco.selectedIndex].value == "")
  		return;
  	 document.getElementById("subOp").value="preBan";
  	 document.getElementById("op").value="consultar";
  	 mostrarMascara();
  	 document.forms[0].submit();
  }
  

function jsVerificarF5(){
	var tecla=window.event.keyCode;
		if (tecla==116) { 
			event.keyCode=0;
			event.returnValue=false;
	}
}


 function jsDocumentum(idProsOper){
	document.getElementById('idProsOper').value=idProsOper;
	
	var surl = "<%=request.getContextPath()%>";
	surl += "/consultas/ConsultaDocum.do";
	window.open(surl+"?idProsOper="+document.getElementById('idProsOper').value,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=1300,height=700");
 }

 	
 
	function jsLimpiarCatalogo(){
		document.getElementById("op").value="obtenerDatosInicilizacionPantalla";
		document.getElementById("txtContratoBitacora").value = "";
		document.getElementById("txtNombreBitacora").value = "";
		document.getElementById("txtPaternoBitacora").value = "";
		document.getElementById("txtMaternoBitacora").value = "";
		document.getElementById("txtRfcBitacora").value = "";
		document.getElementById("tipoCuenta").value = "";
		document.getElementById("bancos").value = "";
		document.getElementById("txtCuenta1").value="";
		document.getElementById("txtCuenta2").value="";
		document.getElementById("txtCuenta3").value="";
		document.getElementById("txtCuenta4").value="";
		document.getElementById("txtCuenta5").value="";
		document.getElementById("txtCuenta6").value="";
		document.getElementById("txtCuenta7").value="";
		document.getElementById("txtCuenta8").value="";
		document.getElementById("txtCuenta9").value="";
		document.getElementById("txtCuenta10").value="";
		document.getElementById("txtCuenta11").value="";
		document.getElementById("txtCuenta12").value="";
		document.getElementById("txtCuenta13").value="";
		document.getElementById("txtCuenta14").value="";
		document.getElementById("txtCuenta15").value="";
		document.getElementById("txtCuenta16").value="";
		document.getElementById("txtCuenta17").value="";
		document.getElementById("txtCuenta18").value="";
		document.getElementById("txtValCuenta1").value="";
		document.getElementById("txtValCuenta2").value="";
		document.getElementById("txtValCuenta3").value="";
		document.getElementById("txtValCuenta4").value="";
		document.getElementById("txtValCuenta5").value="";
		document.getElementById("txtValCuenta6").value="";
		document.getElementById("txtValCuenta7").value="";
		document.getElementById("txtValCuenta8").value="";
		document.getElementById("txtValCuenta9").value="";
		document.getElementById("txtValCuenta10").value="";
		document.getElementById("txtValCuenta11").value="";
		document.getElementById("txtValCuenta12").value="";
		document.getElementById("txtValCuenta13").value="";
		document.getElementById("txtValCuenta14").value="";
		document.getElementById("txtValCuenta15").value="";
		document.getElementById("txtValCuenta16").value="";
		document.getElementById("txtValCuenta17").value="";
		document.getElementById("txtValCuenta18").value="";
		mostrarMascara();
		document.forms[0].submit();
	}

function jsCargar(idSaldosDevolucion,idProsOper){
	document.getElementById("op").value="consultar";
	document.getElementById("subOp").value="cargarCatalogo";
	document.getElementById("idProsOper").value=idProsOper;
	document.getElementById("idSaldosDevolucion").value=idSaldosDevolucion;
	mostrarMascara();
	document.forms[0].submit();
	
}	
	

 function jsDocumentum(idProsOper){
	document.getElementById('idProsOper').value=idProsOper;
	
	var surl = "<%=request.getContextPath()%>";
	surl += "/consultas/ConsultaDocum.do";
	window.open(surl+"?idProsOper="+document.getElementById('idProsOper').value,"","menubar=yes,status=yes,resizable=YES,toolbar=YES,location=NO,scrollbars=yes,width=1300,height=700");
 }

 
 function jsCambioEstatus(idSaldosDevolucion,idOper){
	document.getElementById("op").value="guardar";
	document.getElementById("subOp").value="cambioEstatus";
	document.getElementById("idOper").value=idOper;
	document.getElementById("idSaldosDevolucion").value=idSaldosDevolucion;
	mostrarMascara();
	document.forms[0].submit();
 }
 

</script>
</head>
<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	<botonTag:maskDiv/>
	<div id="divBody">
<html:form method="POST" action="/saldosAfavorCatalogoAction">

<table align="center" border="0">
	
		<tr>
		<td>
			<table width="90%" border="0" cellpadding="0" cellspacing="0">
				<logic:messagesPresent>
					<html:messages id="error">
						<tr>
							<td class="Estilo3">
								<bean:write name="error" />
							</td>
						</tr>
					</html:messages>
				</logic:messagesPresent>
				<html:messages id="msg" message="true">
						<tr class="Estilo3">
						<td>
							<bean:write name="msg" />
						</td>
					</tr>
				</html:messages>
			</table>
	</td>
	</tr>
	
	<tr>
		<td class="SubTit" align="left" >Catalogo de Clientes</td>
	</tr>
	<tr>
	<td>
		<table align="center" border="0">
		<tr>
				<td class="datos">
					Contrato:
				</td>
				<td>
					<nested:text name="siafaForm" property="txtContratoBitacora" styleClass="input-upper" size="20" maxlength="80" onkeypress="return KeyPressNum(0,0,this)" />
				</td>
		
				<td class="datos">
					Nombre:
				</td>
				<td>
					<nested:text name="siafaForm" property="txtNombreBitacora" styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);"/>
				</td>
		
				<td class="datos">
					Paterno:
				</td>
				<td>
					<nested:text name="siafaForm" property="txtPaternoBitacora"  styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);" />
				</td>
				
		
				<td class="datos">
					Materno:
				</td>
				<td>
					<nested:text name="siafaForm" property="txtMaternoBitacora"  styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);" />
				</td>
		</tr>
		</table>
	</td>
	</tr>
	
	
	
	<tr>
	<td>
	<table align="center" border="0">
	<tr>
		<td class="datos">
			RFC:
		</td>
		<td>
			<nested:text name="siafaForm" property="txtRfcBitacora" styleId="txtRfcBitacora" styleClass="input-upper" size="20" maxlength="80" onkeypress="keyMayus(this);" />
		</td>

		<td class="datos">
			Tipo Cuenta:
		</td>
		<td>
			<nested:select name="siafaForm" property="tipoCuenta" styleId="tipoCuenta" 
				style="Width:100px;" styleClass="datosTxtEntrada" onchange="jsVerificaTipo();">
				<html:option key="seleccionar" value=""></html:option>
				<html:optionsCollection property="listaTipoCta" label="descripcion" value="clave" />
			</nested:select>
		</td>
		<td class="datos">
			Banco:
		</td>
		<td>
			<nested:select name="siafaForm" property="bancos" styleId="bancos" 
				style="Width:100px;" styleClass="datosTxtEntrada" onchange="jsIdeBco(this)">
				<html:option key="seleccionar" value=""></html:option>
				<html:optionsCollection property="listaBanco" label="descripcion" value="clave" />
			</nested:select>
		</td>
		
	</tr>
	</table>
	</td>
	</tr>
	
	<tr>
                        
                        <td>
                          <table align="center" border="0">
                            <tr>
                              <td class="datos"><bean:message key="ConsultaD.cuenta"/></td>
                              <td bgcolor="#CCCCCC" align="center" height="25" nowrap>
                                
                                <html:text property="txtCuenta1" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(1,siafaForm.txtCuenta1.value)"
                                 style="Width:12px;" maxlength="1"/>
                                
                                <html:text property="txtCuenta2" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(2,siafaForm.txtCuenta2.value)"
                                 style="Width:12px;" maxlength="1"/>
                                <html:text property="txtCuenta3" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(3,siafaForm.txtCuenta3.value)" 
                                 style="Width:12px;" maxlength="1"/>
                                <html:text property="txtCuenta4" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(4,siafaForm.txtCuenta4.value)"
                                 style="Width:12px;" maxlength="1" styleId="txtCuenta4"/>
                                <html:text property="txtCuenta5" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(5,siafaForm.txtCuenta5.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtCuenta5"/>
                                <html:text property="txtCuenta6" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(6,siafaForm.txtCuenta6.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtCuenta6"/>
                                <html:text property="txtCuenta7" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(7,siafaForm.txtCuenta7.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtCuenta7"/>
                                <html:text property="txtCuenta8" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(8,siafaForm.txtCuenta8.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtCuenta8"/>
                                <html:text property="txtCuenta9" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(9,siafaForm.txtCuenta9.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtCuenta9"/>
                                <html:text property="txtCuenta10" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(10,siafaForm.txtCuenta10.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtCuenta10"/>
                                <html:text property="txtCuenta11" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(11,siafaForm.txtCuenta11.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtCuenta11"/>
                                <html:text property="txtCuenta12" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(12,siafaForm.txtCuenta12.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtCuenta12"/>
                                <html:text property="txtCuenta13" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(13,siafaForm.txtCuenta13.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtCuenta13"/>
                                <html:text property="txtCuenta14" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(14,siafaForm.txtCuenta14.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtCuenta14"/>
                                <html:text property="txtCuenta15" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(15,siafaForm.txtCuenta15.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtCuenta15"/>
                                <html:text property="txtCuenta16" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(16,siafaForm.txtCuenta16.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtCuenta16"/>
                                <html:text property="txtCuenta17" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(17,siafaForm.txtCuenta17.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtCuenta17"/>
                                <html:text property="txtCuenta18" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(18,siafaForm.txtCuenta18.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtCuenta18"/>
                              </td>
                            </tr>                        
                          </table>
                        </td>
       </tr>

	   <tr>
	   					
                        <td>
                          <table align="center" border="0">
                            <tr>
                            	<td class="datos"><bean:message key="ConsultaD.cuenta"/></td>
                            	<td bgcolor="#CCCCCC" align="center" height="25" nowrap>
                                <html:text property="txtValCuenta1" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(1,siafaForm.txtValCuenta1.value)"
                                 style="Width:12px;" maxlength="1"/>
                                <html:text property="txtValCuenta2" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(2,siafaForm.txtValCuenta2.value)"
                                 style="Width:12px;" maxlength="1"/>
                                <html:text property="txtValCuenta3" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(3,siafaForm.txtValCuenta3.value)" 
                                 style="Width:12px;" maxlength="1"/>
                                <html:text property="txtValCuenta4" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(4,siafaForm.txtValCuenta4.value)"
                                 style="Width:12px;" maxlength="1" styleId="txtValCuenta4"/>
                                <html:text property="txtValCuenta5" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(5,siafaForm.txtValCuenta5.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtValCuenta5"/>
                                <html:text property="txtValCuenta6" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(6,siafaForm.txtValCuenta6.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtValCuenta6"/>
                                <html:text property="txtValCuenta7" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(7,siafaForm.txtValCuenta7.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtValCuenta7"/>
                                <html:text property="txtValCuenta8" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(8,siafaForm.txtValCuenta8.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtValCuenta8"/>
                                <html:text property="txtValCuenta9" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(9,siafaForm.txtValCuenta9.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtValCuenta9"/>
                                <html:text property="txtValCuenta10" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(10,siafaForm.txtValCuenta10.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtValCuenta10"/>
                                <html:text property="txtValCuenta11" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(11,siafaForm.txtValCuenta11.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtValCuenta11"/>
                                <html:text property="txtValCuenta12" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(12,siafaForm.txtValCuenta12.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtValCuenta12"/>
                                <html:text property="txtValCuenta13" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(13,siafaForm.txtValCuenta13.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtValCuenta13"/>
                                <html:text property="txtValCuenta14" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(14,siafaForm.txtValCuenta14.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtValCuenta14"/>
                                <html:text property="txtValCuenta15" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(15,siafaForm.txtValCuenta15.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtValCuenta15"/>
                                <html:text property="txtValCuenta16" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(16,siafaForm.txtValCuenta16.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtValCuenta16"/>
                                <html:text property="txtValCuenta17" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(17,siafaForm.txtValCuenta17.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtValCuenta17"/>
                                <html:text property="txtValCuenta18" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(18,siafaForm.txtValCuenta18.value)" 
                                 style="Width:12px;" maxlength="1" styleId="txtValCuenta18"/>
                              </td>
                            </tr>                        
                          </table>
                        </td>
	</tr>
	
	<tr>
	<td>
	<table align="center" border="0">
	

	</table>
	</td>
	</tr>
	
	
	<tr>
	<td>
	<table align="center" border="0">
	<tr>
	        <td>
           <html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsConsultarCatalogo()"/>
           </td>
           <td>
           <html:button property="guardar" value="Guardar" styleClass="boton"  onclick="jsGuardarCatalogo()"/>
           </td>
		   <td>
           <html:button property="limpiar" value="Limpiar" styleClass="boton"  onclick="jsLimpiarCatalogo()"/>
           </td>
	</tr>
	</table>
	</td>
	</tr>
	
	<tr>
		<td>
           <display:table name="consultaBitacoralist" pagesize="10" id="row" class="EstiloFM" style="datosConFondo" 
           			   requestURI="saldosAfavorCatalogoAction.do" >

		    <display:column title="Contrato" headerClass="hd11" style="text-align: center; Width:10%">
				   	<nested:write name="row" property="numeroContrato" />
		    </display:column>
		    <display:column title="Fecha de Liquidacion" headerClass="hd11" style="text-align: center; Width:10%">
				   	<nested:write name="row" property="fechaLiquidacion" />
		    </display:column>
		     <display:column title="Fecha de Notificacion" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="fechaNotificacion" />
		    </display:column>
		    <display:column title="Saldo a Favor" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="saldosAfavor" format="$ ###,##0.00"/>
		    </display:column>
		    <display:column title="Saldo Pagado" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="saldoPagado" format="$ ###,##0.00"/>
		    </display:column>
		     <display:column title="Saldo por Pagar" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="saldoPorPagar" format="$ ###,##0.00"/>
		    </display:column>
		     <display:column title="Fecha Saldo a Pagar" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="fechaPago" />
		    </display:column>
		    
		    <display:column title="Nombre" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="nombreCompletoTitular" />
		    </display:column>
		    
		    <display:column title="Estatus Saldos" headerClass="hd11" style="text-align: center; Width:10%">
					<nested:write name="row" property="estatusNotificacion" />
		    </display:column>
		    
		    
		    <c:if test="${row.banco != null }">
		    <display:column title="Banco" headerClass="hd11" style="text-align: center; Width:10%">
					<a href="javaScript:jsCargar(${row.idSaldosDevolucion},${row.idProsOper})"><nested:write name="row" property="banco" /></a>
		    </display:column>		     
		    </c:if>
		    <c:if test="${row.banco == null }">
		    <display:column title="Banco T" headerClass="hd11" style="text-align: center; Width:10%">
					<a href="javaScript:jsCargar(${row.idSaldosDevolucion},${row.idProsOper})">----</a>
		    </display:column>		     
		    </c:if>
		    
		    
		    <c:if test="${row.cuenta != null }">
		    <display:column title="Cuenta" headerClass="hd11" style="text-align: center; Width:10%">
					<a href="javaScript:jsCargar(${row.idSaldosDevolucion},${row.idProsOper})"><nested:write name="row" property="cuenta" /></a>
		    </display:column>		     
		    </c:if>
		    <c:if test="${row.cuenta == null }">
		    <display:column title="Cuenta" headerClass="hd11" style="text-align: center; Width:10%">
					<a href="javaScript:jsCargar(${row.idSaldosDevolucion},${row.idProsOper})">----</a>
		    </display:column>		     
		    </c:if>

		    
		    <c:if test="${row.tipoCuenta != null }">
		    <display:column title="Tipo Cuenta" headerClass="hd11" style="text-align: center; Width:10%">
					<a href="javaScript:jsCargar(${row.idSaldosDevolucion},${row.idProsOper})"><nested:write name="row" property="tipoCuenta" /></a>
		    </display:column>
		    </c:if>
		    <c:if test="${row.tipoCuenta == null }">
		    <display:column title="Tipo Cuenta" headerClass="hd11" style="text-align: center; Width:10%">
					<a href="javaScript:jsCargar(${row.idSaldosDevolucion},${row.idProsOper})">----</a>
		    </display:column>
		    </c:if>
		    
		    
		     
  			<c:if test="${row.rfc != null }">
		    <display:column title="Rfc" headerClass="hd11" style="text-align: center; Width:10%">
					<a href="javaScript:jsCargar(${row.idSaldosDevolucion},${row.idProsOper})"><nested:write name="row" property="rfc" /></a>
		    </display:column>		 
		    </c:if>
		    <c:if test="${row.rfc == null }">
		    <display:column title="Rfc" headerClass="hd11" style="text-align: center; Width:10%">
					<a href="javaScript:jsCargar(${row.idSaldosDevolucion},${row.idProsOper})">----</a>
		    </display:column>		 
		    </c:if>
		    
  			<display:column title="Expediente" headerClass="hd11" style="text-align: center; Width:10%">
				   	<html:hidden property="idProsOper" styleId="idProsOper" />
		    		<a href="javaScript:jsDocumentum(${row.idProsOper});" >VER</a>
		    </display:column>
		    
		    <display:column title="Cambio Estatus" headerClass="hd11" style="text-align: center; Width:10%">
				   	<html:hidden property="idProsOper" styleId="idProsOper" />
		    		<a href="javaScript:jsCambioEstatus(${row.idSaldosDevolucion},${row.idOper});" ><nested:write name="row" property="estatusNotificacion" /></a>
		    </display:column>
		    
			</display:table>
        </td>
	</tr>
	<tr>
	<td class="LabelRed">
		<nested:write name="siafaForm" property="mensajeGuardarCatalogo" />
	</td> 
	</tr>
</table>



<nested:hidden name="siafaForm" property="idProsOper" styleId="idProsOper" />
<nested:hidden name="siafaForm" property="idOper" styleId="idOper" />
<nested:hidden name="siafaForm" property="op" styleId="op" />
<nested:hidden name="siafaForm" property="subOp" styleId="subOp" />
<nested:hidden name="siafaForm" property="idSaldosDevolucion" styleId="idSaldosDevolucion" />
</html:form>
</div>
</body>