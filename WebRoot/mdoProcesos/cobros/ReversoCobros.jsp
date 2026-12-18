<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ include file="/apertura/aperturaJavaScriptFunctions.jsp" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<link rel="stylesheet" type="text/css" media="all" href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css" title="Aqua" />
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js"></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script>
function jsSubmit(op){
	
	 frmReversoCobros.op.value = op;
	  mostrarMascara();
	  frmReversoCobros.submit();
	
 
}

function jsCargar(op,id,estatus){
  frmReversoCobros.idOper.value = id;
 	jsSubmit(op);
}

function jsAmortizacion()
{
    var idOper = frmReversoCobros.idOper.value;
	window.open("<%=request.getContextPath()%>/consultas/Tabla.do?idOper="+idOper,"","menubar=NO,status=yes,resizable=YES,toolbar=YES,location=NO");
}

function jsReversar(op) {  
	
 	
		  var str = "";
		  if (frmReversoCobros.opReverso.value == 'Cobros' && frmReversoCobros.radTemporal[0].checked) 
		    str = " Temporal, Importe: " + frmReversoCobros.importe.value;
		  else if (frmReversoCobros.opReverso.value == 'Cobros' && frmReversoCobros.radTemporal[1].checked) 
		    str = " Definitivo, Importe:" + frmReversoCobros.importe.value;
		  else if (frmReversoCobros.opReverso.value == 'Facturacion')
		    str = " Recibo " + frmReversoCobros.idReverso.value;
		  else if (frmReversoCobros.opReverso.value == 'Alta')
		    str = " Insoluto: " + frmReversoCobros.importe.value;
		  if(!confirm("Confirma Reversar "+ frmReversoCobros.opReverso.value + str)) {
			return;
		  }
		 	jsSubmit(op);
	   
}

</script>
</head>
<body onLoad="iniciaMascara();">
	<botonTag:maskDiv/>
<html:form method="POST" action="/procesos/cobros/ReversoCobros">

  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td class="TitPrinc" align="center"><bean:message key="ReversoCobros.tituloPrincipal"/></td>
  	</tr>
  	<tr><td>&nbsp;</td></tr> 	  	        
  	<tr>
  	  <td>
  	    <table width="100%" border="0" cellspacing="0" cellpadding="0" >
  		  <tr>
  		    <td class="SubTit"><bean:message key="ReversoCobros.subtituloOperacion"/></td>  							
  		  </tr>
  		  <tr>
  		    <td>
  			  <table width="100%" border="0" cellspacing="0" cellpadding="0" >
  				<tr height="25">
  				  <td class="datos" width="10%"><bean:message key="ReversoCobros.contrato"/></td>
  			 	  <td width="20%"><html:text property="txtContrato" styleId="txtContrato"  styleClass="datosTxtEntrada"  size="20" onkeypress="return jsSoloNumeros(2,this);"/></td>
  			 	  <td width="5%">&nbsp;</td>
  			 	  <td class="datos" width="10%">
  			 	  <logic:notEmpty name="frmReversoCobros" property="txtEstatus">
  			 	  		<bean:message key="ReversoCobros.estatus.operacion"/>&nbsp;
  			 	  </logic:notEmpty>
  			 	  </td>
  			 	  <td class="datos" width="20%">
  			 	  <logic:notEmpty name="frmReversoCobros" property="txtEstatus">
  			 	  		<bean:write name="frmReversoCobros" property="txtEstatus"/>&nbsp;
  			 	  </logic:notEmpty>
  			 	  </td>
  			 	  <td width="5%">&nbsp;</td>
  			 	  <td width="10%">&nbsp;</td>
  			 	  <td width="20%">&nbsp;</td>
  			 	</tr>
  			 	<tr height="25">  			 	
  				  <td class="datos"><bean:message key="ReversoCobros.nombre"/></td>
  				  <td><html:text property="txtNombre"  styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"/></td>
  				  <td width="5%">&nbsp;</td>
  			 	  <td class="datos"><bean:message key="ReversoCobros.paterno"/></td>
  			 	  <td><html:text property="txtPaterno" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"/></td>
  			 	  <td width="5%">&nbsp;</td>
  			 	  <td class="datos"><bean:message key="ReversoCobros.materno"/></td>
  			 	  <td><html:text property="txtMaterno" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" size="30"/></td>
  				</tr>  						
  			  </table>
  			</td>  					
  		  </tr>  				
  		</table>  			
      </td>
    </tr>
    <logic:equal name="frmReversoCobros" property="muestraPagos" value="N">
      <tr>
        <td>
          <logic:equal name="frmReversoCobros" property="muestraConsultar" value="S">
            <html:button property="btnConsultar" value="Consultar" styleClass="boton" onclick="jsSubmit('consulta')"/>
          </logic:equal>
          <logic:equal name="frmReversoCobros" property="muestraConsultar" value="N">
            <html:button property="btnPagos" value="Pagos" styleClass="boton" onclick="jsSubmit('pagos')"/>
          </logic:equal>
          <html:button property="btnConsultar" value="Limpiar" styleClass="boton" onclick="jsSubmit('limpiar')"/>
        </td>
      </tr>
    </logic:equal>
    <logic:equal name="frmReversoCobros" property="muestraConsultar" value="S">
      <tr>
        <td align="center">
          <table width="100%" border="0" cellspacing="0" cellpadding="0" >    			   
    	    <tr>
    	      <td>
			    <display:table name="lstContratos" pagesize="10" id="row" class="EstiloFM" style="Width:700px; text-align: center;" requestURI="ReversoCobros.do">
			      <display:column title="Contrato" style="Width:100px; text-align: center;"  >
			        <a href="javaScript:jsCargar('CargaCliente',${row.idOper},${row.cveStatus})">${row.numeroContrato}</a>
		          </display:column>
		          <display:column title="Fecha Activación" style="Width:100px; text-align: center;">
			        <a href="javaScript:jsCargar('CargaCliente',${row.idOper},${row.cveStatus})">${row.fechaActivacion}</a>
		          </display:column>
		          <display:column title="Cliente" style="Width:300px; text-align: left;"  >
			        <a href="javaScript:jsCargar('CargaCliente',${row.idOper},${row.cveStatus})">
			          ${row.nombre}&nbsp;${row.paterno}&nbsp;${row.materno}
			        </a>
		          </display:column>
		          <display:column title="Imp. Financiado" style="Width:100px; text-align: center;"  >
			        <a href="javaScript:jsCargar('CargaCliente',${row.idOper},${row.cveStatus})">${row.montoFinanciado}</a>
		          </display:column>
			      <display:column title="Estatus" style="Width:100px; text-align: center;">
			        <a href="javaScript:jsCargar('CargaCliente',${row.idOper},${row.cveStatus})">${row.estatus}</a>
		          </display:column>
			    </display:table>    			
    		  </td>
    	    </tr>		
    	  </table>
        </td>
      </tr>
    </logic:equal>
      	    <html:hidden property="txtEstatus" name="frmReversoCobros"/>
  	<logic:equal name="frmReversoCobros" property="muestraPagos" value="S">
      <tr>
  	    <td>
  	      <table width="100%" border="0" cellspacing="0" cellpadding="0" >
  		    <tr>
  		      <td class="SubTit"><bean:message key="ReversoCobros.subtituloCobros"/></td>  							
  		    </tr>
  		  </table>
  		</td>
      </tr>          
      <tr>
  	    <td>
  	    <br/>
  	      <table width="100%" border="0" cellspacing="0" cellpadding="0" >
  		    <tr>
  		      <logic:notEqual value="LIQUIDADO" property="txtEstatus" name="frmReversoCobros">
  		      <logic:notEqual value="LIQUIDACION POR SINIESTRO" property="txtEstatus" name="frmReversoCobros">
  		      <logic:notEqual value="LIQUIDACION X REFINANCIAMIENTO" property="txtEstatus" name="frmReversoCobros">
  		    
	  		      <td class="datos" width="6%" align="left"><bean:message key="ReversoCobros.reverso"/></td>
	  		      <td class="datos" width="5%" align="left"><bean:message key="ReversoCobros.temporal"/><br><bean:message key="ReversoCobros.definitivo"/></td>
	  		      <td class="datos" width="5%" align="left"><html:radio property="radTemporal" title="SI" style="vertical-align:bottom" value="S"/><br>
	  		        <html:radio property="radTemporal" title="NO" style="vertical-align:bottom" value="N"/>
	  		      </td>
	  		   </logic:notEqual>
  		       </logic:notEqual>
  		       </logic:notEqual>
	  		      
  		      <td width="84%" align="left">
	   		       <logic:notEqual value="LIQUIDADO" property="txtEstatus" name="frmReversoCobros">
	  		       <logic:notEqual value="LIQUIDACION POR SINIESTRO" property="txtEstatus" name="frmReversoCobros">
	  		       <logic:notEqual value="LIQUIDACION X REFINANCIAMIENTO" property="txtEstatus" name="frmReversoCobros">
	  		       <logic:notEmpty property="lstDatosRever" name="frmReversoCobros">
		  		        <a href="#" type="button" class="boton" id="btnReversar" onclick="jsReversar('reversar')" >Reversar</a>
		  		   </logic:notEmpty>      
	  		       </logic:notEqual>
	  		       </logic:notEqual>
	  		       </logic:notEqual>
		            <a href="#" type="button" class="boton" id="btnAmortizacion" onclick="jsAmortizacion()" >Amortización</a>
		            <a href="#" type="button" class="boton" id="btnConsultar" onclick="jsSubmit('consultar')" >Consultar</a>
  		      </td>			
  		    </tr>
  		    <tr height="20">
              <td colspan="4" align="center" class="Estilo3"><bean:write name="frmReversoCobros" property="msg"/></td>
            </tr>
  		  </table>
  		</td>
      </tr>
      <tr>
        <td align="center">
          <table width="100%" border="0" cellspacing="0" cellpadding="0" >    			   
    	    <tr>
    	      <td>
			    <display:table name="lstDatosRever" pagesize="25" id="row" class="EstiloFM" style="Width:1150px; text-align: center;" requestURI="ReversoCobros.do">
			      <display:column title="Recibo" style="Width:50px; text-align: center;">${row.numeroRecibo}</display:column>
			      <display:column title="Vencimiento" style="Width:100px; text-align: center;">${row.fechaVencimiento}</display:column>
			      <display:column title="Fecha Cobro" style="Width:100px; text-align: center;">${row.fechaCobro}</display:column>
			      <display:column title="Imp. Pagado" style="Width:100px; text-align: center;">${row.impPagado}</display:column>
			      <display:column title="Imp. Disperso" style="Width:100px; text-align: center;">${row.impDisperso}</display:column>
			      <display:column title="Tipo Aplicación" style="Width:200px; text-align: center;">${row.tipoAplicacion}</display:column>
			      <display:column title="Banco" style="Width:200px; text-align: center;">${row.descBanco}</display:column>
			      <display:column title="Fecha Firma" style="Width:100px; text-align: center;">${row.fechaFirma}</display:column>
			      <display:column title="Total Financiar" style="Width:100px; text-align: center;">${row.totalFinanciar}</display:column>
			      <display:column title="Tipo" style="Width:100px; text-align: center;">${row.descTipo}</display:column>
			    </display:table>    			
    		  </td>
    	    </tr>		
    	  </table>
        </td>
      </tr>                
    </logic:equal>  
  </table>
  <html:hidden property="op"/>  
  <html:hidden property="idOper"/>
  <html:hidden property="opReverso"/>
  <html:hidden property="idReverso"/>   
  <html:hidden property="importe"/> 
</html:form>
</body>
</html>
