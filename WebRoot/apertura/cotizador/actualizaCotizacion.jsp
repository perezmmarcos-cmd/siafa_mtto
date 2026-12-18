<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
<title>:: FINANMADRID :: Tipo de Pago</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

  function jsHabilita(op){
    Habilitacombo(document.frmOperaciones.bancos,op);
  	Habilitacombo(document.frmOperaciones.tipoCuenta,op);
  	Habilitatexto(eval(document.frmOperaciones.txtNombreCuenta),op);
  	Habilitatexto(eval(document.frmOperaciones.txtRfc),op);
  	
    for(var i=1 ; i<19 ;i++){
        Habilitatexto(eval("document.frmOperaciones.txtCuenta"+i),op);
        Habilitatexto(eval("document.frmOperaciones.txtValCuenta"+i),op);
        
     }
  }
  
	function js_Load()
	{
		if ( frmOperaciones.domiciliado != undefined && !frmOperaciones.domiciliado[0].checked) 
		{
			Habilitacombo(document.frmOperaciones.bancos,false);
			Habilitacombo(document.frmOperaciones.tipoCuenta,false);
			Habilitacombo(document.frmOperaciones.txtNombreCuenta,false);
			Habilitacombo(document.frmOperaciones.txtRfc,false);
			/*if(document.frmOperaciones.facturado != undefined)
			{	
				Habilitacombo(document.frmOperaciones.facturado[0],false);
				document.frmOperaciones.facturado[1].checked = true;
			}*/
		}else {
			if (document.frmOperaciones.tipoCuenta.value == '3'){  	    
				Habilitatexto(document.frmOperaciones.txtCuenta1,false);
				Habilitatexto(document.frmOperaciones.txtCuenta2,false);
				Habilitatexto(document.frmOperaciones.txtCuenta3,false);
				Habilitatexto(document.frmOperaciones.txtValCuenta1,false);
				Habilitatexto(document.frmOperaciones.txtValCuenta2,false);
				Habilitatexto(document.frmOperaciones.txtValCuenta3,false);
			} else if (document.frmOperaciones.tipoCuenta.value == '2'){
				Habilitacombo(document.frmOperaciones.bancos,false);
				Habilitatexto(document.frmOperaciones.txtCuenta17,false);
				Habilitatexto(document.frmOperaciones.txtCuenta18,false);
				Habilitatexto(document.frmOperaciones.txtValCuenta17,false);
				Habilitatexto(document.frmOperaciones.txtValCuenta18,false);
		  }
		}
		
		if(document.frmOperaciones.bandera == 'ACTIVA'){
			frmOperaciones.domiciliado[0].disabled;
		}
	}

	function jsDomiciliacion()
	{
		document.frmOperaciones.bancos.value = "";
		document.frmOperaciones.tipoCuenta.value = "";
		document.frmOperaciones.txtNombreCuenta.value = "";
		document.frmOperaciones.txtRfc.value = "";
		Habilitacombo(document.frmOperaciones.bancos,true);
		Habilitacombo(document.frmOperaciones.tipoCuenta,true);
		Habilitacombo(document.frmOperaciones.txtNombreCuenta,true);
		Habilitacombo(document.frmOperaciones.txtRfc,true);
		/*if(document.frmOperaciones.facturado != undefined)
			Habilitacombo(document.frmOperaciones.facturado[0],true);*/
		jsCuenta(true);
	}
  
  function jsVerificaTipo(){
    jsHabilita(true);
    if (document.frmOperaciones.tipoCuenta.value == '2'){
      posicionaCombo(document.frmOperaciones.bancos,2);
      Habilitacombo(document.frmOperaciones.bancos,false);
      jsCuenta(true);
      Habilitatexto(document.frmOperaciones.txtCuenta17,false);
      Habilitatexto(document.frmOperaciones.txtCuenta18,false);
      Habilitatexto(document.frmOperaciones.txtValCuenta17,false);
      Habilitatexto(document.frmOperaciones.txtValCuenta18,false);
    }
    else {
      jsCuenta(true);
      document.frmOperaciones.bancos.value = "";
      Habilitacombo(document.frmOperaciones.bancos,true);
      Habilitatexto(document.frmOperaciones.txtCuenta1,false);
      Habilitatexto(document.frmOperaciones.txtCuenta2,false);
      Habilitatexto(document.frmOperaciones.txtCuenta3,false);
      Habilitatexto(document.frmOperaciones.txtValCuenta1,false);
      Habilitatexto(document.frmOperaciones.txtValCuenta2,false);
      Habilitatexto(document.frmOperaciones.txtValCuenta3,false);
    }
  }

  function jsVerificaDom(){
     if (frmOperaciones.domiciliado[0].checked) {
       manipulaObj("bancos,tipoCuenta,txtCuenta1,txtCuenta2,txtCuenta3,txtCuenta4,txtCuenta5,txtCuenta6," +
         "txtCuenta7,txtCuenta8,txtCuenta9,txtCuenta10,txtCuenta11,txtCuenta12,txtCuenta13,txtCuenta14," +
         "txtCuenta15,txtCuenta16,txtCuenta17,txtCuenta18,txtNombreCuenta,txtRfc", document.frmOperaciones, "H");
      return true;
     }else{
       jsBorraDom();
       manipulaObj("bancos,tipoCuenta,txtCuenta1,txtCuenta2,txtCuenta3,txtCuenta4,txtCuenta5,txtCuenta6," + 
         "txtCuenta7,txtCuenta8,txtCuenta9,txtCuenta10,txtCuenta11,txtCuenta12,txtCuenta13,txtCuenta14," +
         "txtCuenta15,txtCuenta16,txtCuenta17,txtCuenta18,txtNombreCuenta,txtRfc",document.frmOperaciones, "I");
	   return true;
     }
  }

	function jsBorraDom()
	{
		document.frmOperaciones.bancos.value = "";
		document.frmOperaciones.tipoCuenta.value = "";
		document.frmOperaciones.txtNombreCuenta.value = "";
		document.frmOperaciones.txtRfc.value = "";
		Habilitacombo(document.frmOperaciones.bancos,false);
		Habilitacombo(document.frmOperaciones.tipoCuenta,false);
		Habilitacombo(document.frmOperaciones.txtNombreCuenta,false);
		Habilitacombo(document.frmOperaciones.txtRfc,false);
		/*if(document.frmOperaciones.facturado != undefined)
		{	
			Habilitacombo(document.frmOperaciones.facturado[0],false);
			document.frmOperaciones.facturado[1].checked = true;
		}*/
		jsCuenta(false);
	}
  
  function jsCuenta(op){
    for(var i=1 ; i<19 ;i++){
        eval("document.frmOperaciones.txtCuenta"+i+".value =''");
        eval("document.frmOperaciones.txtCuenta"+i+".readonly =true");
        eval("document.frmOperaciones.txtValCuenta"+i+".value =''");
        eval("document.frmOperaciones.txtValCuenta"+i+".readonly =true");
     }
  }

  function jsVerificaTecla(num,obj)
  {
     var indice=parseInt(num);
     if((window.event.keyCode > 47 && window.event.keyCode < 58)||(window.event.keyCode > 95 && 
       window.event.keyCode < 106))
     {
	   if(indice!=18)
	  	 indice=indice+1;
	   eval('frmOperaciones.txtCuenta'+indice+'.focus()');
	   return true;
     }
     if(window.event.keyCode == 8)
     {
        if(obj=="")
        {
           if(indice>4)
           {
              indice=indice-1;
              eval('frmOperaciones.txtCuenta'+indice+'.value=""');
              eval('frmOperaciones.txtCuenta'+indice+'.focus()');
              return true;
           }
        }
     }
  }
  
  function jsVerificaTeclaVal(num,obj)
  {
     var indice=parseInt(num);
     if((window.event.keyCode > 47 && window.event.keyCode < 58)||(window.event.keyCode > 95 && 
       window.event.keyCode < 106))
     {
	   if(indice!=18)
	  	 indice=indice+1;
	   eval('frmOperaciones.txtValCuenta'+indice+'.focus()');
	   return true;
     }
     if(window.event.keyCode == 8)
     {
        if(obj=="")
        {
           if(indice>4)
           {
              indice=indice-1;
              eval('frmOperaciones.txtValCuenta'+indice+'.value=""');
              eval('frmOperaciones.txtValCuenta'+indice+'.focus()');
              return true;
           }
        }
     }
  }
  
  function jsGetCondTar(obj,opt)
  {
  	frmOperaciones.focus.value = obj.name;
  	if(frmOperaciones.tarifas.value == -1)
  		return;
  	frmOperaciones.op.value=opt;
  	jsSubmit();
  }
  
  function jsSubmit()
  {
  	jsHabilita(true);
  	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
  	frmOperaciones.submit();
  }
  
  function jsGuardar(band)
  {  
     if ((frmOperaciones.domiciliado == undefined  || frmOperaciones.domiciliado[0].checked )) {
     
       if (frmOperaciones.tipoCuenta.value == '3' &&
          	!jsValidarRequeridos("bancos,tipoCuenta,txtCuenta1,txtCuenta2,txtCuenta3,txtCuenta4,txtCuenta5,txtCuenta6," +
         	"txtCuenta7,txtCuenta8,txtCuenta9,txtCuenta10,txtCuenta11,txtCuenta12,txtCuenta13,txtCuenta14," +
         	"txtCuenta15,txtCuenta16,txtCuenta17,txtCuenta18,txtValCuenta1,txtValCuenta2,txtValCuenta3,txtValCuenta4,txtValCuenta5,txtValCuenta6," +
         	"txtValCuenta7,txtValCuenta8,txtValCuenta9,txtValCuenta10,txtValCuenta11,txtValCuenta12,txtValCuenta13,txtValCuenta14," +
         	"txtValCuenta15,txtValCuenta16,txtValCuenta17,txtValCuenta18,txtNombreCuenta,txtRfc", frmOperaciones)) {
         	return;
       } else if (frmOperaciones.tipoCuenta.value == '2' &&
         	!jsValidarRequeridos("bancos,tipoCuenta,txtCuenta1,txtCuenta2,txtCuenta3,txtCuenta4,txtCuenta5,txtCuenta6," +
         	"txtCuenta7,txtCuenta8,txtCuenta9,txtCuenta10,txtCuenta11,txtCuenta12,txtCuenta13,txtCuenta14," +
         	"txtCuenta15,txtCuenta16,txtValCuenta1,txtValCuenta2,txtValCuenta3,txtValCuenta4,txtValCuenta5,txtValCuenta6," +
         	"txtValCuenta7,txtValCuenta8,txtValCuenta9,txtValCuenta10,txtValCuenta11,txtValCuenta12,txtValCuenta13,txtValCuenta14," +
         	"txtValCuenta15,txtValCuenta16,txtNombreCuenta,txtRfc", frmOperaciones)) {
         	return;
       } else if (!jsValidarRequeridos("bancos,tipoCuenta", document.frmOperaciones)) {
         	return;
       }
       
       if(frmOperaciones.tipoCuenta.value == '3' && 
          document.frmOperaciones.txtCuenta1.value != document.frmOperaciones.txtValCuenta1.value || 
    	  document.frmOperaciones.txtCuenta2.value != document.frmOperaciones.txtValCuenta2.value || 
    	  document.frmOperaciones.txtCuenta3.value != document.frmOperaciones.txtValCuenta3.value || 
    	  document.frmOperaciones.txtCuenta4.value != document.frmOperaciones.txtValCuenta4.value || 
    	  document.frmOperaciones.txtCuenta5.value != document.frmOperaciones.txtValCuenta5.value || 
    	  document.frmOperaciones.txtCuenta6.value != document.frmOperaciones.txtValCuenta6.value || 
    	  document.frmOperaciones.txtCuenta7.value != document.frmOperaciones.txtValCuenta7.value || 
    	  document.frmOperaciones.txtCuenta8.value != document.frmOperaciones.txtValCuenta8.value || 
    	  document.frmOperaciones.txtCuenta9.value != document.frmOperaciones.txtValCuenta9.value || 
    	  document.frmOperaciones.txtCuenta10.value != document.frmOperaciones.txtValCuenta10.value || 
    	  document.frmOperaciones.txtCuenta11.value != document.frmOperaciones.txtValCuenta11.value || 
    	  document.frmOperaciones.txtCuenta12.value != document.frmOperaciones.txtValCuenta12.value || 
    	  document.frmOperaciones.txtCuenta13.value != document.frmOperaciones.txtValCuenta13.value || 
    	  document.frmOperaciones.txtCuenta14.value != document.frmOperaciones.txtValCuenta14.value || 
    	  document.frmOperaciones.txtCuenta15.value != document.frmOperaciones.txtValCuenta15.value || 
    	  document.frmOperaciones.txtCuenta16.value != document.frmOperaciones.txtValCuenta16.value ||
    	  document.frmOperaciones.txtCuenta17.value != document.frmOperaciones.txtValCuenta17.value || 
    	  document.frmOperaciones.txtCuenta18.value != document.frmOperaciones.txtValCuenta18.value  ){
    		alert('El número de cuenta no corresponde al número de cuenta a validar.');
    	   return;	   
		}else if(frmOperaciones.tipoCuenta.value == '2' && 
          document.frmOperaciones.txtCuenta1.value != document.frmOperaciones.txtValCuenta1.value || 
    	  document.frmOperaciones.txtCuenta2.value != document.frmOperaciones.txtValCuenta2.value || 
    	  document.frmOperaciones.txtCuenta3.value != document.frmOperaciones.txtValCuenta3.value || 
    	  document.frmOperaciones.txtCuenta4.value != document.frmOperaciones.txtValCuenta4.value || 
    	  document.frmOperaciones.txtCuenta5.value != document.frmOperaciones.txtValCuenta5.value || 
    	  document.frmOperaciones.txtCuenta6.value != document.frmOperaciones.txtValCuenta6.value || 
    	  document.frmOperaciones.txtCuenta7.value != document.frmOperaciones.txtValCuenta7.value || 
    	  document.frmOperaciones.txtCuenta8.value != document.frmOperaciones.txtValCuenta8.value || 
    	  document.frmOperaciones.txtCuenta9.value != document.frmOperaciones.txtValCuenta9.value || 
    	  document.frmOperaciones.txtCuenta10.value != document.frmOperaciones.txtValCuenta10.value || 
    	  document.frmOperaciones.txtCuenta11.value != document.frmOperaciones.txtValCuenta11.value || 
    	  document.frmOperaciones.txtCuenta12.value != document.frmOperaciones.txtValCuenta12.value || 
    	  document.frmOperaciones.txtCuenta13.value != document.frmOperaciones.txtValCuenta13.value || 
    	  document.frmOperaciones.txtCuenta14.value != document.frmOperaciones.txtValCuenta14.value || 
    	  document.frmOperaciones.txtCuenta15.value != document.frmOperaciones.txtValCuenta15.value || 
    	  document.frmOperaciones.txtCuenta16.value != document.frmOperaciones.txtValCuenta16.value
		  ){
    		alert('El número de cuenta no corresponde al número de cuenta a validar.');
    	   return;	
		}
     
     }
     frmOperaciones.op.value=band;
     jsSubmit();
  }

  function jsIdeBco(banco)
  {
  	if(banco.options[banco.selectedIndex].value == "")
  		return;
  	 frmOperaciones.op.value="preBan";
     jsSubmit();
  }
  
  window.name="Operaciones";

</script>
</head>
<body leftmargin="0" marginwidth="" class="GridItem" onload="js_Load();" onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="actualizaCotizador">
  <table align="center" width="95%" >
    <tr class="pestana" align="center">
      <td width="100%">
        <table width="100%">
          <tr>
            <td colspan="4" align="center" class="TitPrinc">Tipo de Pago</td>
          </tr>
        </table>
      </td>
    </tr>
      <tr>
		<td>
		  <table width="90%" border="0" cellpadding="0" cellspacing="0">
			<logic:messagesPresent><html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages></logic:messagesPresent>
			<html:messages id="msg" message="true"><tr class="datos"><td><bean:write name="msg"/></td></tr></html:messages>
			<logic:notEmpty name="frmOperaciones" property="bandera"><tr><td class="Estilo3"><bean:write name="frmOperaciones" property="bandera" /></td></tr></logic:notEmpty>
		  </table>
		</td>
	  </tr>  
    <tr>
      <td width="100%">
        <table width="95%" border="1" align="center" cellpadding="0" cellspacing="0">
          <tr>
            <td>
              <table width="95%" border="1" cellpadding="0" cellspacing="0" align="center">
                <tr>
                  <td  colspan="3">
                    <table width="100%" border="0" cellpadding="0" cellspacing="0">
                      <tr>
                        <td width="9%" valign="middle" class="datos"><bean:message key="operacion.tipoDomicilia"/></td>
                        <td width="10%"  valign="middle" onclick="">
                            <table width="100%" border="0">
                              <tr>
                                <td width="30%">SI</td>
                                <td>
                                  <html:radio property="domiciliado" title="SI" style="vertical-align:bottom" value="S" onclick="jsDomiciliacion();" />
                                </td>                            
                              </tr>
                              <tr>
                                <td width="30%">NO</td>
                                <td>
                                  <html:radio property="domiciliado" title="NO"  style="vertical-align:bottom" value="N" onclick="jsBorraDom();" />
                                </td>                            
                              </tr>
                            </table>
                        </td>
                      </tr>
                      <tr>
                        <td width="9%" valign="middle" class="datos"><bean:message key="operacion.tipoFactura"/></td>
                        <td width="10%"  valign="middle" onclick="">
                            <table width="100%" border="0">
							<logic:equal name="frmOperaciones" property="mail" value="">
								<tr><td>ingresar mail</td></tr>
							</logic:equal>
							<logic:notEqual name="frmOperaciones" property="mail" value="">
                              <tr>
                                <td width="30%">SI</td>
                                <td>
                                  <html:radio property="facturado" title="SI" style="vertical-align:bottom" value="S" />
                                </td>                            
                              </tr>
                              <tr>
                                <td width="30%">NO</td>
                                <td>
                                  <html:radio property="facturado" title="NO"  style="vertical-align:bottom" value="N" />
                                </td>                            
                              </tr>
							</logic:notEqual>
                            </table>
                        </td>
                      </tr>
                      <tr>
                        <td width="8%" class="datos"><bean:message key="catproveedores.tipoCuenta"/></td>
                        <td width="13%">
                          <html:select property="tipoCuenta" styleId="tipoCuenta" style="Width:110px;" onchange="jsVerificaTipo();">
                            <html:optionsCollection property="listaTipoCta" label="nombre" value="valor"/>
                          </html:select>
                        </td>
                        </tr>
                        <tr>
                        <td width="5%" class="datos"><bean:message key="ConsultaD.banco"/></td>
                        <td colspan="2">
                          <html:select property="bancos" styleId="bancos" style="Width:145px;" onchange="jsIdeBco(this)">
                            <html:optionsCollection property="listaBanco" label="nombre" value="valor"/>
                          </html:select>
                        </td>
                        </tr>
                        <tr>
                        
                        <td width="5%" class="datos"><bean:message key="ConsultaD.cuenta"/></td>
                        <td width="33%">
                          <table>
                            <tr>
                              <td bgcolor="#CCCCCC" align="center" height="25" nowrap>
                                <html:text property="txtCuenta1" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(1,frmOperaciones.txtCuenta1.value)"
                                 style="Width:7px;" maxlength="1"/>
                                <html:text property="txtCuenta2" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(2,frmOperaciones.txtCuenta2.value)"
                                 style="Width:7px;" maxlength="1"/>
                                <html:text property="txtCuenta3" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(3,frmOperaciones.txtCuenta3.value)" 
                                 style="Width:7px;" maxlength="1"/>
                                <html:text property="txtCuenta4" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(4,frmOperaciones.txtCuenta4.value)"
                                 style="Width:7px;" maxlength="1" styleId="txtCuenta4"/>
                                <html:text property="txtCuenta5" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(5,frmOperaciones.txtCuenta5.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtCuenta5"/>
                                <html:text property="txtCuenta6" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(6,frmOperaciones.txtCuenta6.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtCuenta6"/>
                                <html:text property="txtCuenta7" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(7,frmOperaciones.txtCuenta7.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtCuenta7"/>
                                <html:text property="txtCuenta8" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(8,frmOperaciones.txtCuenta8.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtCuenta8"/>
                                <html:text property="txtCuenta9" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(9,frmOperaciones.txtCuenta9.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtCuenta9"/>
                                <html:text property="txtCuenta10" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(10,frmOperaciones.txtCuenta10.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtCuenta10"/>
                                <html:text property="txtCuenta11" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(11,frmOperaciones.txtCuenta11.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtCuenta11"/>
                                <html:text property="txtCuenta12" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(12,frmOperaciones.txtCuenta12.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtCuenta12"/>
                                <html:text property="txtCuenta13" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(13,frmOperaciones.txtCuenta13.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtCuenta13"/>
                                <html:text property="txtCuenta14" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(14,frmOperaciones.txtCuenta14.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtCuenta14"/>
                                <html:text property="txtCuenta15" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(15,frmOperaciones.txtCuenta15.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtCuenta15"/>
                                <html:text property="txtCuenta16" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(16,frmOperaciones.txtCuenta16.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtCuenta16"/>
                                <html:text property="txtCuenta17" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(17,frmOperaciones.txtCuenta17.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtCuenta17"/>
                                <html:text property="txtCuenta18" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTecla(18,frmOperaciones.txtCuenta18.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtCuenta18"/>
                              </td>
                            </tr>                        
                          </table>
                        </td>
                      </tr>
                      
                        <tr>
                        
                        <td width="5%" class="datos"><bean:message key="ConsultaD.cuentaVal"/></td>
                        <td width="33%">
                          <table>
                            <tr>
                              <td bgcolor="#CCCCCC" align="center" height="25" nowrap>
                                <html:text property="txtValCuenta1" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(1,frmOperaciones.txtValCuenta1.value)"
                                 style="Width:7px;" maxlength="1"/>
                                <html:text property="txtValCuenta2" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(2,frmOperaciones.txtValCuenta2.value)"
                                 style="Width:7px;" maxlength="1"/>
                                <html:text property="txtValCuenta3" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(3,frmOperaciones.txtValCuenta3.value)" 
                                 style="Width:7px;" maxlength="1"/>
                                <html:text property="txtValCuenta4" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(4,frmOperaciones.txtValCuenta4.value)"
                                 style="Width:7px;" maxlength="1" styleId="txtValCuenta4"/>
                                <html:text property="txtValCuenta5" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(5,frmOperaciones.txtValCuenta5.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtValCuenta5"/>
                                <html:text property="txtValCuenta6" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(6,frmOperaciones.txtValCuenta6.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtValCuenta6"/>
                                <html:text property="txtValCuenta7" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(7,frmOperaciones.txtValCuenta7.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtValCuenta7"/>
                                <html:text property="txtValCuenta8" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(8,frmOperaciones.txtValCuenta8.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtValCuenta8"/>
                                <html:text property="txtValCuenta9" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(9,frmOperaciones.txtValCuenta9.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtValCuenta9"/>
                                <html:text property="txtValCuenta10" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(10,frmOperaciones.txtValCuenta10.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtValCuenta10"/>
                                <html:text property="txtValCuenta11" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(11,frmOperaciones.txtValCuenta11.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtValCuenta11"/>
                                <html:text property="txtValCuenta12" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(12,frmOperaciones.txtValCuenta12.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtValCuenta12"/>
                                <html:text property="txtValCuenta13" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(13,frmOperaciones.txtValCuenta13.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtValCuenta13"/>
                                <html:text property="txtValCuenta14" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(14,frmOperaciones.txtValCuenta14.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtValCuenta14"/>
                                <html:text property="txtValCuenta15" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(15,frmOperaciones.txtValCuenta15.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtValCuenta15"/>
                                <html:text property="txtValCuenta16" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(16,frmOperaciones.txtValCuenta16.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtValCuenta16"/>
                                <html:text property="txtValCuenta17" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(17,frmOperaciones.txtValCuenta17.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtValCuenta17"/>
                                <html:text property="txtValCuenta18" onkeypress="return KeyPressNum(0,0,this)" onkeyup="jsVerificaTeclaVal(18,frmOperaciones.txtValCuenta18.value)" 
                                 style="Width:7px;" maxlength="1" styleId="txtValCuenta18"/>
                              </td>
                            </tr>                        
                          </table>
                        </td>
                      </tr>
                      
                      <tr>
                        <td width="5%" class="datos"><bean:message key="ConsultaD.nombreCuenta"/></td>
                        <td width="33%">
                        	<html:text property="txtNombreCuenta" style="Width:250px;" maxlength="150" styleId="txtNombreCuenta" onkeypress="keyPressStr2(1);"/>
                        </td>
                      </tr>
                      
                      <tr>
                        <td width="5%" class="datos"><bean:message key="ConsultaD.rfc"/></td>
                        <td width="33%">
                        	<html:text property="txtRfc" style="Width:250px;" maxlength="13" styleId="txtRfc" onkeypress="keyPressStr2(1);"/>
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
              <table width="95%" height="54">
                <tr>
                  <td width="84%">&nbsp;</td>
                  <td width="8%">
                  </td>              
                  <td width="8%">
                    <a href="javaScript: jsGuardar('actualiza')">
                      <div align="center">
                        <img src="<%=request.getContextPath()%>/images/save.png" width="24" height="24"  border=0>
                      </div>
                      <div align="center">GUARDAR DATOS</div>
                    </a>
                  </td>
                </tr>               
              </table>
            </td>
          </tr>        
  	    </table>
      </td>
    </tr>
  </table>
  <html:hidden property="op"/>
  <html:hidden property="focus"/>
  <html:hidden property="textra"/>
  <html:hidden property="idProsOper"/>
  <html:hidden property="tconf"/>
</html:form>
</body>
</html>