<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title><bean:message key="general.titulo"/></title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/adapter/ext/ext-base.js"></script>
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/ext-3.2.1/resources/css/ext-all.css" /> 

<script type='text/javascript' src='<%=request.getContextPath()%>/scripts/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'></script>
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
	
	function jsConsultar(){
			document.getElementById("op").value="consultar";
			document.forms[0].submit();
	}
	
	function jsLimpiar(){
			document.getElementById("nombreArchivo").value= "";
	}
	
	function jsXLS(){
			document.getElementById("op").value="xls";
			document.forms[0].submit();
	}


</script>

</head>
<body onKeyDown="javascript:jsVerificarF5()">
<html:form method="POST" action="/ConsultaRenovacionesSeguros">
	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td>
		    	<table width="100%" height="30" border="0" cellspacing="0" cellpadding="0">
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
						<tr class="datos">
							<td>
								<bean:write name="msg"/>
							</td>
						</tr>
					</html:messages>
				</table>
			</td>
		</tr>
	</table>
   		
	<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td class="TitPrinc">
				<CENTER> CONSULTA RENOVACIONES SEGUROS </CENTER>
			</td>
		</tr>
	</table>

	<table width="100%" border="0">
		<tr>
			<td>
				<table width="100%">   
					<tr>
						<td class="SubTit" colspan="10">
			 				Consulta por archivo
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>			 

	<table width="100%" border="0" cellspacing="0" cellpadding="0">
		<tr>
			<td align="left">
				<table width="650px" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td class="datos" width="10%">
							Nombre Archivo:
						</td>
						<td align="left" width="40%">
	   						<nested:text name="frmConsultaRenovacionesSeguros" property="nombreArchivoEntrada" styleId="nombreArchivoEntrada" styleClass="input-upper" size="50" maxlength="50"/>
						</td>
					</tr>
				</table>
			</td>
		</tr>
	</table>  

	<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center" >
		<tr></tr>
		<tr>
			<td width="10%" class="datos">
          		<html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsConsultar();"/>
			</td>
			<td width="10%" class="datos">
				<html:button property="limpiar" value="Limpiar" styleClass="boton"  onclick="jsLimpiar();"/>
			</td>
			<td width="10%" class="datos">
				<html:button property="xls" value="Generar XLS" styleClass="boton"  onclick="jsXLS();"/>
			</td>
		</tr>
   </table>

	<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center" >			
		<tr>
			<td colspan="6">
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<tr height="25">
						<td colspan="6">
						</td>
					</tr>            
					<tr height="25">
						<td colspan="6" align="center">
							<display:table name="frmConsultaRenovacionesSeguros.sqlResultado"  id="row" pagesize="15" class="Width:10000px; font-size:8px;" style="text-align: center;" requestURI="ConsultaRenovacionesSeguros.do">
	       		
							    <display:column title="Número de Credito" style=" Width:90px;text-align: center;"  >
									${row.numeroContrato}
				    			</display:column>
							    <display:column title="Estatus SIAFA" style=" Width:90px;text-align: center;"  >
									${row.estatusSiafa}
				    			</display:column>
							    <display:column title="Motivo" style=" Width:90px;text-align: center;"  >
									${row.motivo}
				    			</display:column>
							    <display:column title="Número de Poliza Nueva" style="Width:90px; text-align: center;"  >
									${row.polizaNueva}
							    </display:column>
							    <display:column title="Tipo de Poliza" style="Width:90px; text-align: center;"  >
									${row.tipoPoliza}
							    </display:column>							    
							    <display:column title="Prima Neta" style="Width:80px; text-align: center;"  >
									${row.primaNeta}
							    </display:column>
							    <display:column title="Derecho" style="Width:80px;  text-align: center;"  >
									${row.derechoPoliza}
							    </display:column>
							    <display:column title="Iva" style="Width:65px;  text-align: center;"  >
									${row.iva}
							    </display:column>
							    <display:column title="Prima Total" style="Width:80px;  text-align: center;"  >
									${row.primaTotal}
							    </display:column>
							    <display:column title="Aseguradora Actual" style="Width:85px; text-align: center;"  >
									${row.aseguradora}
							    </display:column>
							    <display:column  title="Inicio Vigencia" style="Width:70px; text-align: center;"  >
									${row.vigenciaInicial}
							    </display:column>
							    <display:column title="Fin Vigencia" style="Width:70px; text-align: center;"  >
									${row.vigenciaFinal}
							    </display:column>
							    <display:column title="Número de Poliza Anterior" style="Width:70px;  text-align: center;"  >
									${row.polizaAnterior}
							    </display:column>
							    <display:column title="Plazo Total" style="Width:40px; text-align: center;"  >
									${row.plazoCreditoTotal}
							    </display:column>
							    <display:column title="Mensualidad Anterior" style="Width:85px; text-align: center;"  >
									${row.mensualidadAnterior}
							    </display:column>
							    <display:column title="Mensualidad Nueva" style="Width:85px; text-align: center;"  >
									${row.mensualidadNueva}
							    </display:column>
							    <display:column title="Apellido Paterno" style="Width:190px;text-align: center;"  >
									${row.apellidoPaterno}
							    </display:column>
							    <display:column title="Apeliido Materno" style="Width:190px;text-align: center;"  >
									${row.apellidoMaterno}
							    </display:column>
							    <display:column title="Nombre" style="Width:190px;text-align: center;"  >
									${row.nombre}
							    </display:column>
							    <display:column title="Domicilio" style="Width:150px;text-align: center;"  >
									${row.domicilio}
							    </display:column>
							    <display:column title="Colonia" style="Width:100px; text-align: center;"  >
									${row.colonia}
							    </display:column>
							    <display:column title="Poblacion" style="Width:120px;text-align: center;"  >
									${row.poblacion}
							    </display:column>
							    <display:column title="CP" style="Width:40px;text-align: center;"  >
									${row.cp}
							    </display:column>
							    <display:column title="Estado" style="Width:180px;text-align: center;"  >
									${row.estado}
							    </display:column>
							    <display:column title="Marca" style=" Width:120px; text-align: center;"  >
									${row.marca}
							    </display:column>
							    <display:column title="Tipo" style="Width:90px;text-align: center;"  >
									${row.tipo}
							    </display:column>
							    <display:column title="Subtipo" style="Width:180px;text-align: center;"  >
									${row.subtipo}
							    </display:column>
							    <display:column title="Modelo" style="Width:50px;text-align: center;"  >
									${row.modelo}
							    </display:column>
							    <display:column title="Serie" style="Width:100px;text-align: center;"  >
									${row.serie}
							    </display:column>
							    <display:column title="Telefono Casa" style="Width:80px;text-align: center;"  >
									${row.telCasa}
							    </display:column>			 
							    <display:column title="Telefono Oficina" style="Width:80px; text-align: center;"  >
									${row.telOficina}
							    </display:column>			 
							    <display:column title="Telefono Celular" style=" Width:80px;text-align: center;"  >
									${row.telCelular}
							    </display:column>	
							    <display:column title="E-mail" style="Width:100px; text-align: center;"  >
									${row.email}
							    </display:column>				 			    
              				</display:table>
            			</td>
          			</tr>
        		</table>
			</td>
		</tr>
	</table>
   
   <html:hidden property="op" styleId="op"/>
   
</html:form>
</body>
</html>
