<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css" />
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">

<script>

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}
function jsSubmit(op){  
  	frmConsultaFormatoPagoTesoreria.op.value = op;
  	//mostrarMascara();
  	frmConsultaFormatoPagoTesoreria.submit();  
}

function jsCargar(op,idProsOper){
	frmConsultaFormatoPagoTesoreria.idProsOper.value = idProsOper;
  	jsSubmit(op);
}

function jsActualizar(op){
  	jsSubmit(op);
}

function jsDescarga(){
        /*alert(
    	"<%=request.getContextPath()%>/mdoProcesos/cobros/download.jsp?path=" +
      document.getElementById("pathReporte").value +
    "&file=" +
    document.getElementById("nombreArchivoRepo").value
    	);*/
    	
    document.location="<%=request.getContextPath()%>/mdoProcesos/cobros/download.jsp?path=" +
     document.getElementById("pathReporte").value+
    "&file=" +
    document.getElementById("nombreArchivoRepo").value;
    
}
</script>
</head>

	<logic:equal name="frmConsultaFormatoPagoTesoreria" property="generaArchivo"  value="false">
		<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	</logic:equal>
											
	<logic:equal name="frmConsultaFormatoPagoTesoreria" property="generaArchivo"  value="true">
		<body onLoad='iniciaMascara();jsDescarga();' onKeyDown="javascript:jsVerificarF5()">
	</logic:equal>
<botonTag:maskDiv/>

<div id="divBody">
<html:form method="POST" action="/catalogos/consultaFormatoPagoTesoreria" >
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
            <td class="TitPrinc" align="center"><bean:message key="operacionespendientesTes.titulo"/></td>
          </tr>
        </table>
  	  </td>
  	</tr>
  </table>
  <br>  
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">	
    <tr>
	  <td>
	    <table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr height="25"><td colspan="6"></td></tr>            
		  <tr height="25">
            <td colspan="6" align="center">
		      <display:table name="lstConsultaFormatoPagoTesoreria" id="row" pagesize="10" class="EstiloFM" style="Width:1000px; text-align: center;"
		       requestURI="consultaFormatoPagoTesoreria.do">
			    <display:column title="Solicitud" style="Width:100px; text-align: center;"  >
					<html:link href="/siafa/MenuActiva.do?idProsOper=${row.idProsOper}&op=activa" >
						${row.idProsOper}
					</html:link>
			    </display:column>
			    <display:column title="Contrato" style="Width:100px; text-align: center;"  >
					<html:link href="/siafa/MenuActiva.do?idProsOper=${row.idProsOper}&op=activa" >
						${row.contrato}
					</html:link>
			    </display:column>
			    <display:column title="Cliente" style="Width:250px; text-align: center;"  >
					<html:link href="/siafa/MenuActiva.do?idProsOper=${row.idProsOper}&op=activa" >
						${row.nombreCliente}
					</html:link>
			    </display:column>

			    <display:column title="Nombre de Agencia" style="Width:250px; text-align: center;"  >
					<html:link href="/siafa/MenuActiva.do?idProsOper=${row.idProsOper}&op=activa" >
						${row.proveedor}
					</html:link>
			    </display:column>
			    <display:column property="totalPagar" title="Pago Agencia" style="Width:100px; text-align: center;" format="$ {0,number,###,###,##0.00}" >
					<html:link href="/siafa/MenuActiva.do?idProsOper=${row.idProsOper}&op=activa" >
						${row.totalPagar}
					</html:link>
			    </display:column>
			    <display:column property="accesorios" title="Accesorios" style="Width:100px; text-align: center;" format="$ {0,number,###,###,##0.00}" >
					<html:link href="/siafa/MenuActiva.do?idProsOper=${row.idProsOper}&op=activa" >
						${row.accesorios}
					</html:link>
			    </display:column>
			    <display:column property="garantiaExt" title="Garantia" style="Width:100px; text-align: center;" format="$ {0,number,###,###,##0.00}" >
					<html:link href="/siafa/MenuActiva.do?idProsOper=${row.idProsOper}&op=activa" >
						${row.garantiaExt}
					</html:link>
			    </display:column>
			    <display:column property="localizador" title="Localizador" style="Width:100px; text-align: center;" format="$ {0,number,###,###,##0.00}" >
					<html:link href="/siafa/MenuActiva.do?idProsOper=${row.idProsOper}&op=activa" >
						${row.localizador}
					</html:link>
			    </display:column>
			    <display:column title="Poliza Auto" style="Width:100px; text-align: center;"  >
					<html:link href="/siafa/MenuActiva.do?idProsOper=${row.idProsOper}&op=activa" >
						${row.polizaAuto}
					</html:link>
			    </display:column>
			    <display:column property="totalFinanciar" title="Total A Financiar" style="Width:100px; text-align: center;" format="$ {0,number,###,###,##0.00}" >
					<html:link href="/siafa/MenuActiva.do?idProsOper=${row.idProsOper}&op=activa" >
						${row.totalFinanciar}
					</html:link>
			    </display:column>
			    <display:column title="Oficina" style="Width:100px; text-align: center;"  >
					<html:link href="/siafa/MenuActiva.do?idProsOper=${row.idProsOper}&op=activa" >
						${row.oficina}
					</html:link>
			    </display:column>
			    <display:column title="Formato" style="Width:10px; text-align: center;"  >
					<img src="<%=request.getContextPath()%>/images/xls.gif" onclick="jsCargar('Excel',${row.idProsOper})">
			    </display:column>
			    <display:column title="Fecha Envío Formalización" style="Width:100px; text-align: center;"  >
					<html:link href="/siafa/MenuActiva.do?idProsOper=${row.idProsOper}&op=activa" >
						${row.fechaTesoreria}
					</html:link>
			    </display:column>
              </display:table>
            </td>
          </tr>
        </table>        
      </td>
    </tr>
    <tr>
    	<td>
    		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  		<tr height="25"><td colspan="1"></td></tr>            
		  		<tr height="25">
            		<td colspan="1" align="center">
            			<a href="#" type="button" class="boton" id="controlador" onclick="jsActualizar('ExcelTodos')" >Todos</a>
            		</td>
            	</tr>
            </table>
    	</td>
    </tr>
  </table>
  <html:hidden property="op"/>
  <html:hidden property="idProsOper"/> 
  <html:hidden property="pathReporte" />
  <html:hidden property="nombreArchivoRepo" />
</html:form>
</div>
</body>
</html>
