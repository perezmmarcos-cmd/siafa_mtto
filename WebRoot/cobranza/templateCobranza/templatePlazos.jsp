<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>

			 <table>
			 <tr>
			 <td width="8%" class="datos"><bean:message key="ConsultaD.pfinanciado"/></td>
			 <td width="1%"> &nbsp; </td>
             <td width="8%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtPfinanciado"/></td>  
			 <td width="1%"> &nbsp; </td>
			 </tr>
			 <tr>
			 <td width="8%" class="datos"><bean:message key="ConsultaD.plazo"/></td>
			 <td width="1%"> &nbsp; </td>
             <td width="8%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtPlazo"/></td>
			 <td width="1%"> &nbsp; </td>
			 </tr>
			 <tr>
			 <td width="8%" class="datos"><bean:message key="ConsultaD.plazoAct"/></td>
			 <td width="1%"> &nbsp; </td>
             <td width="8%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtPlazoAct"/></td>
			 <td width="1%"> &nbsp; </td>
			 </tr>
			 <tr>
			 <td width="8%" class="datos"><bean:message key="ConsultaD.tasa"/></td>
			 <td width="1%"> &nbsp; </td>
             <td width="8%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtTasa"/> %</td>
			 <td width="1%"> &nbsp; </td>
			 </tr>
			 <tr>
			 <td width="8%" class="datos"><bean:message key="ConsultaD.mensIni"/></td>
			 <td width="1%"> &nbsp; </td>
             <td width="8%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtMensIni"/></td>
             <td width="1%"> &nbsp; </td>               
			 </tr>
			 <tr>
			 <td width="8%" class="datos"><bean:message key="ConsultaD.mactual"/></td>
			 <td> &nbsp; </td>
             <td width="8%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtMactual"/></td> 
             <td width="1%"> &nbsp; </td>
			 </tr>
			 <tr>
			 <td width="8%" class="datos"><bean:message key="ConsultaD.finContIni"/></td>
			 <td width="1%"> &nbsp; </td>
             <td width="8%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtFinContIni"/></td>
             <td width="1%"> &nbsp; </td>             
			 </tr>
			 <tr>
			 <td width="8%" class="datos"><bean:message key="ConsultaD.finContAct"/></td>
			 <td> &nbsp; </td>
             <td width="8%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtFinContAct"/></td>        
             <td width="1%"> &nbsp; </td>
			 </tr>
			 <tr>
			 <td width="8%" class="datos"><bean:message key="ConsultaD.comiCedida"/></td>
			 <td> &nbsp; </td>
             <td width="8%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtComiCedida"/></td>        
             <td width="1%"> &nbsp; </td>
			 </tr>
			</table>