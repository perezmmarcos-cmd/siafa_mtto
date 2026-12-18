<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ page import="finanmadrid.comun.dominio.Mensajes"%>
<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>

			<table border="0">
			<tr>
			<td class="datos" width="10%"><bean:message key="ConsultaD.contrato"/></td>
		    <td class="datosDinamicos3" width="10%"><bean:write name="frmVehiculosRetirados" property="txtContrato"/></td>
			</tr>
		     <tr> 
             <td width="10%" class="datos"><bean:message key="ConsultaD.cimpagadas"/></td>
	         <td width="10%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtNumImpag"/></td>    
           </tr>
	       <tr> 
             <td width="10%" class="datos"><bean:message key="ConsultaD.iimpagado"/></td>
	         <td width="10%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtImpImpag"/></td>       
           </tr>
            <tr>
             <td width="8%" class="datos"><bean:message key="ConsultaD.fechaini"/></td>
	         <td width="8%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtFechaini"/></td>
           </tr>
            <tr>
             <td width="10%" class="datos"><bean:message key="calculaMoratorios.peor"/></td> 
	         <td width="10%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="peorCartera"/></td>  
           </tr>
           </table>