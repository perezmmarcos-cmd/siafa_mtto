<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
	int i=0;
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
<script type='text/javascript' src='<%=request.getContextPath()%>/scripts/util.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/interface/cobranza.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/engine.js'></script>
<script type='text/javascript' src='<%=request.getContextPath()%>/dwr/util.js'></script>
<script type="text/javascript">

function jsVerificarF5(){
var tecla=window.event.keyCode;
if (tecla==116) {
event.keyCode=0;
event.returnValue=false;
}
}

function jsSubmit(op)
	{
	  	frmPerfilCobra.op.value = op;
	  	fnMensajeProcesandoNew('<%=request.getContextPath()%>');
	  	frmPerfilCobra.submit();
	}
	
	function jsClean()
	{
		frmPerfilCobra.txtNombre.value = "";
		frmPerfilCobra.txtPaterno.value = "";
		frmPerfilCobra.txtMaterno.value = "";
	}
	
	function jsTagPerfs(data)
	{
		if(data == undefined)
			return;
		var x=document.getElementById('tcobrers');
		if(x==undefined)
		{
			return;
		}
		for(ir=0; ir<x.rows.length; ir++)
		{
			for(ie=0;ie<x.rows[ir].cells[3].childNodes.length;ie++)
			{				
				if(x.rows[ir].cells[3].childNodes[ie].id != undefined && x.rows[ir].cells[3].childNodes[ie].id==data[0])
				{
					x.rows[ir].cells[3].childNodes[ie].innerHTML = data[1];
				}		
			}
		}
	
	}
	function jsPerfUser(perf,user)
	{
		var x=document.getElementById('tcobrers');
		if(x==undefined)
		{
			return;
		}
		for(ir=0; ir<x.rows.length; ir++)
		{
			for(ie=0;ie<x.rows[ir].cells[0].childNodes.length;ie++)
			{
				if(x.rows[ir].cells[0].childNodes[ie].name != undefined && 
					x.rows[ir].cells[0].childNodes[ie].name.indexOf("idUsuario")>-1 &&
					x.rows[ir].cells[0].childNodes[ie].value == user)
				{
					for(ip=0;ip<x.rows[ir].cells[0].childNodes.length;ip++)
					{
						if(x.rows[ir].cells[0].childNodes[ip].name != undefined && 
							x.rows[ir].cells[0].childNodes[ip].name.indexOf("cvePerfil")>-1)
						{
							x.rows[ir].cells[0].childNodes[ip].value = perf;
						}
					}
					
				}		
			}
		}
	}
	
	function jsPosPerfs()
	{
		var x=document.getElementById('tcobrers');
		if(x==undefined)
		{
			return;
		}
		
		for(ir=0; ir<x.rows.length; ir++)
		{
			for(ie=0;ie<x.rows[ir].cells[0].childNodes.length;ie++)
			{
				if(x.rows[ir].cells[0].childNodes[ie].name != undefined && x.rows[ir].cells[0].childNodes[ie].name.indexOf("idUsuario")>-1)
				{	
					cobranza.getPerfUser(x.rows[ir].cells[0].childNodes[ie].value * 1, function(data){jsTagPerfs(data);});
					sleep(5);
				}
			}
		}
	}
	
	function sleep(millisegundos) 
	{
		var inicio = new Date().getTime();
		while ((new Date().getTime() - inicio) < millisegundos){}
	}

	function jsLoad()
	{
		jsPosPerfs();
	}
</script>
<title>FINANMADRID . M&Eacute;XICO</title>
<link href="<%=request.getContextPath()%>/media/css/EstiloFM.css" rel="stylesheet" type="text/css">
</head>
<body onload="jsLoad();" onKeyDown="javascript:jsVerificarF5()">
	<html:form method="POST" action="PerfilCobra">
		<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
			<tr>
				<td class="TitPrinc" align="center"><bean:message key="perfilCobra.titulo" /></td>
			</tr> <!--head-->
			<tr>
				<td>
					<table>
						<tr>
		  					<td class="datos"><bean:message key="consultaComisiones.nombre" /></td>
		  					<td><html:text styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" property="txtNombre"/></td>
	      					<td class="datos"><bean:message key="criterios.paterno" /></td>
	      					<td><html:text styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" property="txtPaterno"/></td>
		      				<td class="datos"><bean:message key="criterios.materno" /></td>
		      				<td><html:text styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" property="txtMaterno"/></td>
						</tr>
					</table>
					<table>
						<tr>
		  					<td>
		  						<html:button property="btnSearch" 
		  						 styleClass="boton" onclick="jsSubmit('search')">
									<bean:message key="boton.consultar"/>	
								</html:button>
		  					</td>
		  					<td>
	  							<html:button property="btnPend" 
	  						 	 styleClass="boton" onclick="jsClean()">
									<bean:message key="boton.limpiar"/>	
								</html:button>
		  					</td>
		  				</tr>
					</table>

				</td>
			</tr> <!--filters-->
			<tr>
				<td>
		<table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
		<logic:messagesPresent>
			<html:messages id="error"><tr><td class="Estilo3"><bean:write name="error" /></td></tr></html:messages>
		</logic:messagesPresent>
		<html:messages id="msg" message="true">
			<tr class="datos"><td><bean:write name="msg"/></td></tr>
		</html:messages>
		</table>
				</td>
			</tr>
			<logic:notEmpty name="frmPerfilCobra" property="datos" >
			<tr>
				<td>
					<table>
						<tr>
							<td>
								<table width="1000px">
									<tr>
										<td width="100px" class="datosConFondo"><bean:message key="cambioContrasenia.usuario"/></td>
										<td width="350px" class="datosConFondo"><bean:message key="consultaComisiones.nombre"/></td>
										<td width="150px" class="datosConFondo"><bean:message key="cobranza.empresa"/></td>
										<td width="400px" class="datosConFondo"><bean:message key="perfilCobra.titulo"/></td>
									</tr>
								</table>
								<div style="width:1000px; height:360px; overflow: auto;" >
								<table align="left" border="0" cellspacing="0" cellpadding="0" id="tcobrers">
									<logic:iterate id="dato" name="frmPerfilCobra" property="datos" indexId="inx" 
									 type="finanmadrid.persistencia.pojo.SqlCobrers">
									<tr class="datos<%if(i%2==0){%>1<%}else{%>2<%}i++;%>">
					  					<td width="100px" class="datos">
					  						${dato.catUsuarios.usuario}
											<html:hidden name="dato" property="idUsuario" indexed="true"/>
											<html:hidden name="dato" property="cvePerfil" indexed="true"/>
											<html:hidden name="dato" property="catUsuarios.usuario" indexed="true"/>
											<html:hidden name="dato" property="datosPerNiveles.nombre" indexed="true"/>
											<html:hidden name="dato" property="datosPerNiveles.paterno" indexed="true"/>
											<html:hidden name="dato" property="datosPerNiveles.materno" indexed="true"/>
					  					</td>
					  					<td width="350px" class="datos">
					  						${dato.datosPerNiveles.nombre}&nbsp;
					  						${dato.datosPerNiveles.paterno}&nbsp;
					  						${dato.datosPerNiveles.materno}
										</td>
					  					<td width="150px" >
					  						<html:select name="dato" property="idEmpresa" indexed="true" 
					  						 value="${dato.cobradores.empresasCartera.idEmpresaCartera}" >
					  							<html:optionsCollection property="empres" label="nombre" value="valor"/>
					  						</html:select>
					  					</td>
										<td width="400px" class="datos"><div id="per${dato.idUsuario}"></div></td>
									</tr>
									</logic:iterate>
								</table>
								</div>
							</td><!--personas-->
							<td valign="top">
								<table>
									<tr>
										<td>
											<html:button property="btnSearch" 
		  						 			 styleClass="boton" onclick="jsSubmit('save')">
												<bean:message key="boton.guardar"/>	
											</html:button>
										</td>
									</tr>
								</table>
							</td>
						</tr>
					</table><!--comands-->
				</td>
			</tr> <!--data-->
			</logic:notEmpty>
		</table>
		<html:hidden property="op"/>
	</html:form>
</body>
</html>
