<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%> 
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

  <script language="javascript" src="<%=request.getContextPath()%>/scripts/util.js"></script>

<script>
		function jsVerificarF5(){
			var tecla=window.event.keyCode;
			if (tecla==116) {
			event.keyCode=0;
			event.returnValue=false;
			}
		}
		
		function jsConsultar() {
			 	 document.getElementById("op").value="consultar";  
			 	document.getElementById("subOp").value="lista";
			 	 mostrarMascara();
				 document.forms[0].submit();
		 }
		 
		 function jsActualizar() {
			 if(document.getElementById("cboStatus").value == ""){
				alert("Elejír Estatus, antes de Actualizar");	 
			 }else{
				document.getElementById("idProsOper").value;
				document.getElementById("op").value="guardar";
				mostrarMascara();
				document.forms[0].submit();
			 }
		 }
		 
		 function jsCargar(idProsOper){
				 document.getElementById("idProsOper").value = idProsOper;
				 document.getElementById("op").value="consultar";
				 document.getElementById("subOp").value="individual";
				 mostrarMascara();
				 document.forms[0].submit();
		 }
		
		 function jsLimpiar(){
				    var cajaDeTexto;
		            cajaDeTexto = document.getElementById("txtContrato");
		            cajaDeTexto.value = "";
		            cajaDeTexto = document.getElementById("txtRfcCli");
		            cajaDeTexto.value = "";
		            cajaDeTexto = document.getElementById("txtNombreCli");
		            cajaDeTexto.value = "";
		            cajaDeTexto = document.getElementById("txtPaternoCli");
		            cajaDeTexto.value = "";
		            cajaDeTexto = document.getElementById("txtMaternoCli");
		            cajaDeTexto.value = "";
		            combo = document.getElementById("cboStatus");
		            combo.selectedIndex = "";
		            document.getElementById("op").value="init";
		            document.forms[0].submit();
		 }
	
	function jsCarga() {}
</script>
<html:form action="/consultas/cambioEstatusAction" method="POST" >
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td class="SubTit">Datos Cliente</td>
    </tr>
    <tr>
      <td style="height:15px"></td>
    </tr>
    <tr>
      <td>
        <table align="left" width="90%" border="0" cellspacing="0" cellpadding="0">
          <tr>
		    <td width="10%" class="datos">Contrato</td>
			<td>
				<html:text styleClass="datosTxtEntrada" onkeypress="return KeyPressNum(0,0,this)" property="txtContrato"/>
			</td>
			<td width="10%" class="datos">RFC</td>
			<td>
				<html:text styleClass="datosTxtEntrada" onkeypress="keyPressStr2(1);" property="txtRfcCli"/>
			</td>
			<td> &nbsp; </td>
            <td> &nbsp; </td>
		  </tr>
		  <tr>
			<td width="10%" class="datos">Nombre</td>
			<td>
				<html:text styleClass="datosTxtEntrada" onkeypress="keyPressStr2(0)" property="txtNombreCli"/>
			</td>
			<td width="10%" class="datos">Apellido Paterno</td>
			<td>
				<html:text property="txtPaternoCli" onkeypress="keyPressStr2(0)" styleClass="datosTxtEntrada"/>
			</td>
			<td width="10%" class="datos">Apellido Materno</td>
			<td>
				<html:text property="txtMaternoCli" onkeypress="keyPressStr2(0)" styleClass="datosTxtEntrada"  />
			</td>
          </tr>
        </table>
      </td>
    </tr>
    <tr>
      <td style="height:25px"></td>
    </tr>
	<tr>
       <td class="SubTit">Estatus</td>
    </tr>
    <tr>
      <td style="height:15px"></td>
    </tr>
    <tr>
      <td>
        <table align="left" width="90%" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td width="10%" class="datos"><bean:message key="menuCriteriosConsulta.status"/></td>
            <td>
                    <nested:select property="cboStatus">
                    	<html:option key="seleccionar" value=""></html:option>
						<nested:optionsCollection label="descripcion" value="cveStatus" property="tipoEstatusLista" />
					</nested:select>
            </td>
          </tr>
        </table>
      </td>
    </tr>
    <tr>
      <td style="height:25px"></td>
    </tr>
	<tr>
	  <td align="center">
	    <a href="#" type="button" class="boton" id="btnBuscar" onclick="jsConsultar();" > Consultar </a>&nbsp;
		<a href="#" type="button" class="boton" id="btnActualiza" onclick="jsActualizar()" > Actualizar </a>&nbsp;
		<a href="#" type="button" class="boton" id="btnLimpiar" onclick="jsLimpiar()" > Limpiar </a>
	  </td>
	</tr>
	<tr>
      <td style="height:25px"></td>
    </tr>	
    <tr>
    	<td class="datos">
 			<nested:write name="siafaForm" property="txtFolioCancelacionPoliza"  />   
    	</td>
    </tr>
	<tr>
	  <td class="datos">
	    <table width="980" align="center" border="0" cellspacing="0" cellpadding="0">
          <tr>
            <td width="50"><br><br></td>
            <td width="970" class="datos" align="center">
		      
		      
		         <display:table  
                  name="siafaForm.consultaLista" 
                  id="identificador" 
                  pagesize="10" 
                  class="EstiloFM" 
                  style="datosConFondo" 
                  requestURI="/consultas/cambioEstatusAction.do?op=init"
                  style="Width:1200px; text-align: center;" 
                  >
		      					<display:column title="Contrato" headerClass="hd11" style="text-align: center; Width:10%">
							   	<a href="javaScript:jsCargar('${identificador.idProsOper}')">
							   	<nested:write name="identificador" property="numeroContrato" />
							    </a>
							    </display:column>
							    
							    <display:column title="Nombre de Cliente " headerClass="hd11" style="text-align: left; Width:25%">
							   	<a href="javaScript:jsCargar('${identificador.idProsOper}')">
							   	<nested:write name="identificador" property="nombreCliente" />
							    </a>
							    </display:column>
							    
							    <display:column title="Fecha Activacion" headerClass="hd11" style="text-align: center; Width:10%">
							   	<a href="javaScript:jsCargar('${identificador.idProsOper}')">
							   	<nested:write name="identificador" property="fechaFormateada" />
							    </a>
							    </display:column>

		      					<display:column title="RFC" headerClass="hd11" style="text-align: center; Width:10%">
							   	<a href="javaScript:jsCargar('${identificador.idProsOper}')">
							   	<nested:write name="identificador" property="rfc" />
							    </a>
							    </display:column>
							    
							    <display:column title="Estatus" headerClass="hd11" style="text-align: center; Width:10%">
							   	<a href="javaScript:jsCargar('${identificador.idProsOper}')">
							   	<nested:write name="identificador" property="estatus" />
							    </a>
							    </display:column>
		      
			  </display:table>
			  
		    </td>
		  </tr>
		</table>
	</td>
	</tr>
  </table>
  <html:hidden property="idProsOper" styleId="idProsOper"/>
  <html:hidden property="op" styleId="op"/>
  <html:hidden property="subOp" styleId="subOp"/>
  <html:hidden property="idProsOper" styleId="idProsOper"/>
  
</html:form>