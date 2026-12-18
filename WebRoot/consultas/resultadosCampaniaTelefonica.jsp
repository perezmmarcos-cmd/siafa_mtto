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
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ext-all-debug.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/grid.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/RowEditor.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/PagingStore.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/ux/utilerias.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Format.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/ext-3.2.1/src/util/Date.js"></script>

<script type='text/javascript' src='<%=request.getContextPath()%>/scripts/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/catalogos.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
  
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>

<link rel="stylesheet" type="text/css" media="all"
	href="<%=request.getContextPath()%>/media/calendar/skins/aqua/theme.css"
	title="Aqua" />
<script type="text/javascript"
	src="<%=request.getContextPath()%>/media/calendar/calendar.js">
</script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/media/calendar/lang/calendar-es.js">
</script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/media/calendar/calendar-setup.js">
</script>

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
		//mostrarMascara();
		document.forms[0].submit();
	}
	
	function jsLimpiar(){
		
			document.getElementById("nombre").value= "";
			document.getElementById("paterno").value= "";
			document.getElementById("materno").value= "";
			document.getElementById("contrato").value= "";
			document.getElementById("fechaInicio").value= "";
			document.getElementById("fechaFin").value= "";
	}
	
	function jsXLS(){
			document.getElementById("op").value="xls";
			//mostrarMascara();
			document.forms[0].submit();
	}


</script>

</head>
<body onKeyDown="javascript:jsVerificarF5()">
<div id="divBody">
	<html:form method="POST" action="/ResultadosCampaniaTelefonica">
		<table width="100%" border="0" cellspacing="0" cellpadding="0">
			<tr>
		    	<td>
		        	<table width="100%" height="30" border="0" cellspacing="0" cellpadding="0">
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
   		
	   	<table width="100%" align="center" border="0" cellspacing="0" cellpadding="0">
			<tr>
		    	<td class="TitPrinc"><CENTER><bean:message key="resultadoCampania.titulo"/></CENTER></td>
			</tr>
		</table>
		<br/>   
		<table width="100%" border="0">
			<tr>
		    	<td>
			    	<table width="100%">   
			 			<tr>
			 				<td class="SubTit" colspan="10">
			 					Filtros
			 				</td>
			 			</tr>
					</table>
				</td>
			</tr>
		</table>			 
     
	<table width="80%" border="0" cellspacing="0" cellpadding="0" align="center" >

		<tr>
			<td width="10%" class="datosEtiqueta">
				<bean:message key="resultadoCampania.nombre" />:&nbsp;&nbsp;
			</td>
			<td width="10%" >
				<html:text name="frmResultadosCampaniaTelefonica" property="nombre" styleId="nombre"
					styleClass="datosTxtEntrada" />
			</td>
			<td width="10%" class="datosEtiqueta">
				<bean:message key="resultadoCampania.paterno" />:&nbsp;&nbsp;
			</td>
			<td width="10%" >
				<html:text name="frmResultadosCampaniaTelefonica" property="paterno" styleId="paterno" styleClass="datosTxtEntrada" />
			</td>
			<td width="12%" class="datosEtiqueta">
				<bean:message key="resultadoCampania.materno" />:&nbsp;&nbsp;
			</td>
			<td width="10%" >
				<html:text name="frmResultadosCampaniaTelefonica" property="materno" styleId="materno" styleClass="datosTxtEntrada" />
			</td>
		</tr>

		<tr>
			<td width="10%" class="datosEtiqueta" align="right">
				<bean:message key="resultadoCampania.contrato" />:&nbsp;&nbsp;
			</td>
			<td  width="15%" >
				<html:text name="frmResultadosCampaniaTelefonica" property="contrato" styleId="contrato" styleClass="datosTxtEntrada" />
			</td>
			<td width="10%" class="datosEtiqueta">Fecha Inicial:&nbsp;&nbsp;
			</td>
			<td width="10%" >
				<input type="text" name="fechaInicio" 
					value="<bean:write name="frmResultadosCampaniaTelefonica"	property="fechaInicio"/>"
						readonly="readonly" id="fechaInicio" class="datosTxtEntrada">
				<img src="/siafa/media/images/calendar.gif" id="imgCalendario1"
										border="0" />
									<script type="text/javascript">
										Calendar.setup( {
											inputField : "fechaInicio",
											ifFormat : "%d/%m/%Y",
											button : "imgCalendario1"
										});
									</script>
			</td>
			<td width="10%" class="datosEtiqueta">Fecha Final:&nbsp;&nbsp;
			</td>
			<td width="10%" >
				<input type="text" name="fechaFin" 
					value="<bean:write name="frmResultadosCampaniaTelefonica"	property="fechaFin"/>"
						readonly="readonly" id="fechaFin" class="datosTxtEntrada">
				<img src="/siafa/media/images/calendar.gif" id="imgCalendario2"
										border="0" />
									<script type="text/javascript">
										Calendar.setup( {
											inputField : "fechaFin",
											ifFormat : "%d/%m/%Y",
											button : "imgCalendario2"
										});
									</script>
			</td>
		</tr>
			
	</table>
	
	<table width="50%" border="0" cellspacing="0" cellpadding="0" align="center" >
		<tr>
			<td width = "10%" class="datos">
          		<html:button property="consultar" value="Consultar" styleClass="boton"  onclick="jsConsultar();"/>
			</td>
			<td width = "10%" class="datos">
				<html:button property="limpiar" value="Limpiar" styleClass="boton"  onclick="jsLimpiar();"/>
			</td>
			<td width = "10%" class="datos">
				<html:button property="xls" value="GenerarXLS" styleClass="boton"  onclick="jsXLS();"/>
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
							<display:table name="frmResultadosCampaniaTelefonica.sqlResultado"  id="row" pagesize="15" class="Width:10000px; font-size:8px;" style="text-align: center;" requestURI="ResultadosCampaniaTelefonica.do">
	       		
							    <display:column title="Número de Credito" style=" Width:90px;text-align: center;"  >
									${row.numeroContrato}
				    			</display:column>
							    <display:column title="Contactado" style=" Width:90px;text-align: center;"  >
									${row.contactado}
				    			</display:column>
							    <display:column title="Tipo de Contacto" style=" Width:90px;text-align: center;"  >
									${row.tipoContacto}
				    			</display:column>
							    <display:column title="Estatus Poliza" style=" Width:90px;text-align: center;"  >
									${row.estatusPoliza}
				    			</display:column>
							    <display:column title="Número de Poliza Vigente" style="Width:90px; text-align: center;"  >
									${row.polizaVigente}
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
									${row.aseguradoraActual}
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
							    <display:column title="Plazo Remanente" style="Width:40px; text-align: center;"  >
									${row.plazoCreditoRemanente}
							    </display:column>
							    <display:column title="Fecha Inicial" style="Width:70px; text-align: center;"  >
									${row.fechaInicialCredito}
							    </display:column>
							    <display:column title="Fecha Final" style="Width:70px; text-align: center;"  >
									${row.fechaFinalCredito}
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
</div>
</body>
</html>
