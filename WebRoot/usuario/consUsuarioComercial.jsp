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
  frmUsuCom.op.value = op;
  mostrarMascara();
  frmUsuCom.submit();  
}

function jsCargar(op,idUsr,idPer){
  frmUsuCom.idDatosPerNivel.value = idPer; 
  frmUsuCom.idUsuario.value = idUsr;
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

	<logic:equal name="frmUsuCom" property="generaArchivo"  value="false">
		<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	</logic:equal>
											
	<logic:equal name="frmUsuCom" property="generaArchivo"  value="true">
		<body onLoad='iniciaMascara();jsDescarga();'>
	</logic:equal>
<botonTag:maskDiv/>

<div id="divBody">
<html:form method="POST" action="/usuarios/consUsuCom" >
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
            <td class="TitPrinc" align="center"><bean:message key="estrComercial.catusuario"/></td>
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
		  <tr height="25">
	        <td class="datos"><bean:message key="catusuario.nombreusuario"/></td> 
			<td>
			  <html:text property="txtNombreUsuario" size="25" maxlength="45" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(1);"/>
			</td>
			<td class="datos"><bean:message key="catusuario.perfil"/></td> 
			<td>
			  <html:select property="cboPerfil" style="Width:160px;" >
                <html:optionsCollection name="frmUsuCom"  property="lstPerfil" label="nombre" value="valor"/>
              </html:select>
			</td>
			<td class="datos"><bean:message key="catusuario.statususuario"/></td> 
			<td colspan="3">
			  <html:select property="cboStatusUsuario" style="Width:160px;" >
                <html:optionsCollection name="frmUsuCom" property="lstStatusUsuario" label="nombre" value="valor"/>
              </html:select>
			</td>
		  </tr>
		  <tr height="25">
            <td class="datos"><bean:message key="catusuario.nombrecanal"/></td>
            <td><html:text property="txtNombre" size="30" maxlength="45" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0);"/></td>
            <td class="datos"><bean:message key="catusuario.paternocanal"/></td>
            <td><html:text property="txtPaterno" size="30" maxlength="45" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0);"/></td>
            <td class="datos"><bean:message key="catusuario.maternocanal"/></td>
            <td><html:text property="txtMaterno" size="30" maxlength="45" styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0);"/></td>
          </tr>
          <tr height="25">
            <td colspan="6">
              
              <html:button property="btnConsultar" value="Consultar" styleClass="boton" onclick="jsSubmit('consultar')"/>              
              <html:button property="btnLimpiar" value="Limpiar" styleClass="boton" onclick="jsSubmit('limpiar')"/>
            </td>
		  </tr>
		  <tr height="25"><td colspan="6"></td></tr>            
		  <tr height="25">
            <td colspan="6" align="center">
		      <display:table name="lstConsultaUsuarios" id="row" pagesize="10" class="EstiloFM" style="Width:750px; text-align: center;"
		       requestURI="consUsuCom.do">
			    <display:column title="Usuario" style="Width:150px; text-align: center;"  >
			      <a href="javaScript:jsCargar('cargar',${row.idUsuario},${row.idDatosPerNivel})">
			      	${row.usuario}</a>
			    </display:column>
			    <display:column title="Nombre Usuario" style="Width:300px; text-align: center;"  >
			      <a href="javaScript:jsCargar('cargar',${row.idUsuario},${row.idDatosPerNivel})">
                    ${row.nombre}&nbsp;${row.paterno}&nbsp;${row.materno}
                  </a>
			    </display:column>
			    <display:column title="Perfil" style="Width:150px; text-align: center;"  >
			      <a href="javaScript:jsCargar('cargar',${row.idUsuario},${row.idDatosPerNivel})">
                    ${row.perfNombre}
                  </a>
			    </display:column>
			    <display:column title="Status" style="Width:150px; text-align: center;"  >
			      <a href="javaScript:jsCargar('cargar',${row.idUsuario},${row.idDatosPerNivel})">
                    ${row.statusDescripcion}
                  </a>
			    </display:column>			    
              </display:table>
            </td>
          </tr>
          <logic:notEmpty name="frmUsuCom" property="lstConsultaUsuarios"  >
          <tr >
	             <td valign="bottom" align="center" colspan="6"> 
	            	<html:button property="btnExportar" value="Exportar" styleClass="boton" onclick="jsSubmit('exportar')"/>
	             </td>
	      </tr> 
           </logic:notEmpty>
        </table>        
      </td>
    </tr>
  </table>
  <html:hidden property="op"/> 
  <html:hidden property="idDatosPerNivel"/>
  <html:hidden property="idUsuario"/>
  <html:hidden property="pathReporte" />
  <html:hidden property="nombreArchivoRepo" />
</html:form>
</div>
</body>
</html>
