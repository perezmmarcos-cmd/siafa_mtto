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
  frmConsultaUsuarios.op.value = op;
  mostrarMascara();
  frmConsultaUsuarios.submit();  
}

function jsCargar(op,idUsr,idPer){
  frmConsultaUsuarios.idDatosPerNivel.value = idPer; 
  frmConsultaUsuarios.idUsuario.value = idUsr;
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

	<logic:equal name="frmConsultaUsuarios" property="generaArchivo"  value="false">
		<body onLoad="iniciaMascara();" onKeyDown="javascript:jsVerificarF5()">
	</logic:equal>
											
	<logic:equal name="frmConsultaUsuarios" property="generaArchivo"  value="true">
		<body onLoad='iniciaMascara();jsDescarga();' onKeyDown="javascript:jsVerificarF5()">
	</logic:equal>
<botonTag:maskDiv/>

<div id="divBody">
<html:form method="POST" action="/catalogos/consultaUsuarios" >
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
	<tr>
	  <td>
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
            <td class="TitPrinc" align="center"><bean:message key="catusuario.catusuario"/></td>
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
                <html:optionsCollection property="lstPerfil" label="nombre" value="valor"/>
              </html:select>
			</td>
			<td class="datos"><bean:message key="catusuario.statususuario"/></td> 
			<td colspan="3">
			  <html:select property="cboStatusUsuario" style="Width:160px;" >
                <html:optionsCollection property="lstStatusUsuario" label="nombre" value="valor"/>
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
              <logic:equal name="frmConsultaUsuarios" property="mostrarBtnModifica" value="N">
                <html:button property="btnConsultar" value="Nuevo" styleClass="boton" onclick="jsSubmit('Nuevo')"/>
              </logic:equal> 
              <html:button property="btnConsultar" value="Consultar" styleClass="boton" onclick="jsSubmit('Consultar')"/>
              <logic:equal name="frmConsultaUsuarios" property="mostrarBtnModifica" value="S">  
                <html:button property="btnConsultar" value="Modificar" styleClass="boton" onclick="jsSubmit('Modificar')"/>
              </logic:equal>        
              <html:button property="btnLimpiar" value="Limpiar" styleClass="boton" onclick="jsSubmit('Limpiar')"/>
            </td>
		  </tr>
		  <tr height="25"><td colspan="6"></td></tr>            
		  <tr height="25">
            <td colspan="6" align="center">
		      <display:table name="lstConsultaUsuarios" id="row" pagesize="10" class="EstiloFM" style="Width:750px; text-align: center;"
		       requestURI="consultaUsuarios.do">
			    <display:column title="Usuario" style="Width:150px; text-align: center;"  >
			      <a href="javaScript:jsCargar('Cargar',${row.id.catUsuarios.idUsuario},${row.id.datosPerNiveles.idDatosPerNivel})">
			      	${row.id.catUsuarios.usuario}</a>
			    </display:column>
			    <display:column title="Nombre Usuario" style="Width:300px; text-align: center;"  >
			      <a href="javaScript:jsCargar('Cargar',${row.id.catUsuarios.idUsuario},${row.id.datosPerNiveles.idDatosPerNivel})">
                    ${row.id.datosPerNiveles.nombre}&nbsp;${row.id.datosPerNiveles.paterno}&nbsp;${row.id.datosPerNiveles.materno}
                  </a>
			    </display:column>
			    <display:column title="Perfil" style="Width:150px; text-align: center;"  >
			      <a href="javaScript:jsCargar('Cargar',${row.id.catUsuarios.idUsuario},${row.id.datosPerNiveles.idDatosPerNivel})">
                    ${row.id.catPerfiles.nombre}
                  </a>
			    </display:column>
			    <display:column title="Status" style="Width:150px; text-align: center;"  >
			      <a href="javaScript:jsCargar('Cargar',${row.id.catUsuarios.idUsuario},${row.id.datosPerNiveles.idDatosPerNivel})">
                    ${row.id.catUsuarios.catStatusUsuario.descripcion}
                  </a>
			    </display:column>
			    <display:column title="Estatus Bloqueo" style="Width:150px; text-align: center;"  >
			      <a href="javaScript:jsCargar('Cargar',${row.id.catUsuarios.idUsuario},${row.id.datosPerNiveles.idDatosPerNivel})">
			        ${row.descripcion}
			      </a>
			    </display:column>
			    <display:column title="Fecha Ultima Modificación" style="Width:150px; text-align: center;"  >
			      <a href="javaScript:jsCargar('Cargar',${row.id.catUsuarios.idUsuario},${row.id.datosPerNiveles.idDatosPerNivel})">
			        ${row.fechaUltimaModificacion}
			      </a>
			    </display:column>
			    <display:column title="Usuario Ultima Modificación" style="Width:150px; text-align: center;"  >
			      <a href="javaScript:jsCargar('Cargar',${row.id.catUsuarios.idUsuario},${row.id.datosPerNiveles.idDatosPerNivel})">
			        ${row.usuarioUltimaModificacion}
			      </a>
			    </display:column>
              </display:table>
            
            </td>
          </tr>
          <logic:notEmpty name="frmConsultaUsuarios" property="lstConsultaUsuarios"  >
          <tr >
	             <td valign="bottom" align="center" colspan="6"> 
	            	<html:button property="btnExportar" value="Exportar" styleClass="boton" onclick="jsSubmit('Exportar')"/>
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
