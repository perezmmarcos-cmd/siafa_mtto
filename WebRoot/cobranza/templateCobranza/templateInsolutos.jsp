<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>

			 <table border="0" width="100%">	
			<tr>
			<td width="10%" class="datos">cliente</td>
	 		<td width="1%"> &nbsp; </td>
	 		<td width="10%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtNombre"/></td>
			</tr>
			 <tr>
			 <td width="10%" class="datos"><bean:message key="ConsultaD.saldoFinan"/></td>
			 <td width="1%"> &nbsp; </td>
             <td width="10%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtTotalfinancear"/></td>    
			 </tr>
			 <tr>
			 <td width="10%" class="datos"><bean:message key="ConsultaD.amort"/></td >
			 <td width="1%"> &nbsp; </td>
             <td width="10%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtPagosrealizados"/></td>   
			 </tr>
			 <tr>
			 <td width="10%" class="datos"><bean:message key="ConsultaD.insoluto"/></td>
			 <td width="1%"> &nbsp; </td>
             <td width="10%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtNoDevengado"/></td>
			 </tr>
			 <tr>
			 <td width="10%" class="datos"><bean:message key="ConsultaD.saldovencido"/></td>
			 <td width="1%"> &nbsp; </td>
             <td width="40%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtVencido"/></td>
			 </tr>

			 <tr>
			 <td width="10%" class="datos"></td>
			 <td width="1%"> &nbsp; </td>
             <td width="40%" class="datosDinamicos3"></td>
			 </tr>
			 <tr>
			 <td width="10%" class="datos"></td>
			 <td width="1%"> &nbsp; </td>
             <td width="40%" class="datosDinamicos3"></td>
			 </tr>

			</table>

