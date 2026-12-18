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
<script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>




	<script type="text/javascript">
	
	var windsRIVER;
	function jsReporteBuroRIVER(idSolicitud){
		var uri='reporteBuroDeCredito.do?idSolicitud=' + idSolicitud;
		linkTreeRIVER(uri);
		windsRIVER.show().focus();
	}
	
	function ventanaReporteRIVER(url){
    	return new Ext.Window({
                 applyTo     : 'ventanita',
                layout      : 'fit',
                width       : 1000,
                autoScroll	: true,
                closable: false,
                closeAction: 'hide',                
                height      : 550,                             	
                 y			: 10,              
                modal		: true,             
                draggable	: true,
                expandOnShow  : true ,              
           		html: '<iFrame src="'+url+'" name="treeRIVER" id="treeRIVER"   style="width: 965px; height: 700px;" frameborder="0"></iFrame>' ,  
                buttons: [{
                    text     : 'Cerrar',
                   handler  : function(){
                        windsRIVER.hide();
                    }
                },{
                    text     : 'Export PDF',
                   handler  : function(){
                 					treeRIVER.setContentAsParam('Exportar pdf');
                   			}
                }]  
            });
    }
	
	function linkTreeRIVER(uri){
		if(!windsRIVER){
			windsRIVER=ventanaReporteRIVER(uri);
		}
		else if(windsRIVER){
			var iframe = Ext.get('treeRIVER');				  		 	
	            iframe.dom.src =uri;
		}
	}
	
	
	function jsVerificarF5(){
	var tecla=window.event.keyCode;
		if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
		}
	}
		
	
	
	
	
	</script>
	
</head>

<body onLoad="" onKeyDown="javascript:jsVerificarF5()">


	<html:form action="/CalidadInfoAction" method="POST">
			
			<div style="visibility:hidden;" id="ventanita"></div>
			<div style="visibility:hidden;" id="ventanaEstudioPDF"></div>
			
			
				<table width="100%">   
			 	<tr>
			 	<td class="SubTit" colspan="10">
			 	Información General
			 	</td>
			 	</tr>
			 	
				</table>
			
			<table>
				<tr>
				   <td>
				   <fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
				   Telefonos:
				   </fieldset>
				   </td>
				</tr>
				<tr>
					<td class="datos">
						<bean:write name="frmCalidadInfoForm" property="telefonoTitular"/>
				   </td>  
				</tr>


				<tr>
				   <td>
				   <fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
				   Vehiculo:
				   </fieldset>
				   </td>
				</tr>
				<tr>
				   <td class="datos">
						<bean:write name="frmCalidadInfoForm" property="vehiculo"/>
				   </td>  
				</tr>
				
				
				<tr>
				   <td>
				   <fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
				   Cliente:
				   </fieldset>
				   </td>
				</tr>
				<tr>
				   <td class="datos">
						<bean:write name="frmCalidadInfoForm" property="nombre"/>
				   </td>  
				</tr>
				
				
				
				<tr>
				   <td>
				   <fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
				   Domicilio:
				   </fieldset>
				   </td>
				</tr>
				<tr>
				   <td class="datos">
						<bean:write name="frmCalidadInfoForm" property="domicilio"/>
				   </td>  
				</tr>
				
				
				<tr>
				   <td>
				   <fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
				   Dirección Laboral:
				   </fieldset>
				   </td>
				</tr>
				
				<tr>
				   <td class="datos">
						<bean:write name="frmCalidadInfoForm" property="direccionLaboral"/>
				   </td>  
				</tr>
				
				<tr>
				   <td>
				   <fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
				   Empleo:
				   </fieldset>
				   </td>
				</tr>
				
				<tr>
				   <td class="datos">
						<bean:write name="frmCalidadInfoForm" property="laborales"/>
				   </td>  
				</tr>	
			</table>
			
			<table border="0">
				
				<tr>
				   <td>
				   <fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
				   Buro de Credito:
				   </fieldset>
				   </td>
				</tr>
			
				<tr>
				
				<tr>
				<td>
													<display:table name="frmCalidadInfoForm.buroSolicitudesAnteriores" id="anteriores" class="EstiloFM"
														style="datosConFondo" requestURI="CalidadInfoAction.do">
														<display:column title="Num. Control" headerClass="hd8" style="Width:90px; text-align: left; no-wrap;">
															<html:link href="javascript:jsReporteBuroRIVER('${anteriores.idConsulta}');">
																${anteriores.numControlBuro}
															</html:link>
														</display:column>
														<display:column title="Num. Solicitud" headerClass="hd8" style="Width:90px; text-align: left; no-wrap;">
															<html:link href="javascript:jsReporteBuroRIVER('${anteriores.idConsulta}');">
																${anteriores.solicitud}
															</html:link>
														</display:column>
														<display:column title="Tipo" headerClass="hd2" style="Width:50px; text-align: left; no-wrap;">
															<html:link href="javascript:jsReporteBuroRIVER('${anteriores.idConsulta}');">
																${anteriores.tipo}
															</html:link>
														</display:column>
														<display:column title="RFC" headerClass="hd8" style="Width:100px; text-align: left; no-wrap;">
															<html:link href="javascript:jsReporteBuroRIVER('${anteriores.idConsulta}');">
																${anteriores.rfc}
															</html:link>
														</display:column>
														<display:column title="Fecha de Consulta" style="Width:150px; text-align: left; no-wrap;" headerClass="hd8">
															<html:link href="javascript:jsReporteBuroRIVER('${anteriores.idConsulta}');">
																${anteriores.fechaConsulta}
															</html:link>
														</display:column>
														<display:column title="Usuario" style="Width:100px; text-align: left; no-wrap;" headerClass="hd8">
															<html:link href="javascript:jsReporteBuroRIVER('${anteriores.idConsulta}');">
																${anteriores.usuario}
															</html:link>
														</display:column>
														<display:column title="Estatus Autenticacion" style="Width:100px; text-align: left; no-wrap;" headerClass="hd8">
															<html:link href="javascript:jsReporteBuroRIVER('${anteriores.idConsulta}');">
																${anteriores.estatusAutenticacion}
															</html:link>
														</display:column>
														<display:column title="Forma Autenticacion" style="Width:100px; text-align: left; no-wrap;" headerClass="hd8">
															<html:link href="javascript:jsReporteBuroRIVER('${anteriores.idConsulta}');">
																${anteriores.formaAutenticacion}
															</html:link>
														</display:column>
														<display:column title="Activo" style="Width:100px; text-align: left; no-wrap;" headerClass="hd8">
															<html:link href="javascript:jsReporteBuroRIVER('${anteriores.idConsulta}');">
																${anteriores.activo}
															</html:link>
														</display:column>
													    <display:column title="Consulta de Reporte"
															style="Width:200px; text-align: center; no-wrap;" headerClass="hd8">
															<ul id="secondary">
																<html:link href="JavaScript: javascript:jsReporteBuroRIVER('${anteriores.idConsulta}');" styleClass="boton"
																styleId="Pdf">Pdf</html:link>
															</ul>
														</display:column>
													</display:table>
												</td>
			</tr>
		</table>
			
			<table>
				<tr>
				   <td>
				   <fieldset style="width: 100%; border-top-color: #8D0B0B; border-top-style: solid; border-top-width: 2px; border-bottom: none; border-right: none; border-left: none; border-center: none;">
				   Referencias Personales:
				   </fieldset>
				   </td>
				</tr>
			
			<tr>
			<td>
			
			<display:table uid="refPersona" id="refPersonales"
															name="frmCalidadInfoForm.listaReferencias"
															class="EstiloFM" style="Width: 100%;"
															requestURI="/CalidadInfoAction.do">

															<display:column title="Nombre" headerClass="hd11"
																style="Width:20%; text-align: left; no-wrap;">
																<nested:write name="refPersonales"
																	property="refPersonal.nombre" />&nbsp;<nested:write
																	name="refPersonales" property="refPersonal.paterno" />&nbsp;
																		<nested:write name="refPersonales"
																	property="refPersonal.materno" />
															</display:column>

															<display:column title="Parentesco" headerClass="hd11"
																style="Width:10%; text-align: center;">
																<nested:write name="refPersonales"
																	property="refPersonal.catParentescos.descripcion" />
															</display:column>

															<display:column title="Direccion" headerClass="hd11"
																style="Width:30%; text-align: center;">
																<logic:present name="refPersonales"
																	property="domicilio.catEstados">
																	<logic:notEmpty name="refPersonales"
																		property="domicilio.catTiposCalle">
																		<bean:write name="refPersonales"
																			property="domicilio.catTiposCalle.descripcion" />
																	</logic:notEmpty>
																	<bean:write name="refPersonales"
																		property="domicilio.calle" />
																&nbsp;
																No. Ext. <bean:write name="refPersonales"
																		property="domicilio.numeroExt" />
																	<logic:notEmpty name="refPersonales"
																		property="domicilio.numeroInt">
																, No. Int. <bean:write name="refPersonales"
																			property="domicilio.numeroInt" />
																	</logic:notEmpty>
																,&nbsp; Col.
																<logic:notEmpty name="refPersonales" property="cp">
																	<bean:write name="refPersonales" property="cp.asenta" ignore="true"/>
																</logic:notEmpty>
																	<logic:equal name="refPersonales"
																		property="domicilio.catEstados.cveEstado" value="9">
																	, Del.
																</logic:equal>
																	<logic:notEqual name="refPersonales"
																		property="domicilio.catEstados.cveEstado" value="9">
																	, Mpio.
																</logic:notEqual>
																	<bean:write name="refPersonales"
																		property="domicilio.catCiudades.descripcion" />
																,&nbsp; Edo.
																<bean:write name="refPersonales"
																		property="domicilio.catEstados.descripcion" />
																,&nbsp; CP
																<bean:write name="refPersonales" property="domicilio.cp" />
																</logic:present>
															</display:column>

															<display:column title="Telefono" headerClass="hd11"
																style="Width:20%; text-align: right;">
																<nested:write name="refPersonales"
																	property="telefono.catTipoTelefonos.descripcion" />&nbsp;
																	    (<nested:write name="refPersonales"
																	property="telefono.lada" />)&nbsp;
																	    <nested:write name="refPersonales"
																	property="telefono.telefono" />&nbsp;
																	    Ext. <nested:write name="refPersonales"
																	property="telefono.extension" />
															</display:column>

															<display:column title="Tiempo de Conocerlo"
																headerClass="hd11"
																style="Width:20%; text-align: center;">
																<nested:write name="refPersonales"
																	property="refPersonal.aniosConocer" />&nbsp;Años
																	</display:column>
														</display:table>
			
			
			</td>
			</tr>
			</table>
			
			
			
			
			
			<html:hidden property="idProsOper" styleId="idProsOper" />
			<html:hidden property="op" styleId="op" />
	</html:form>
</body>
