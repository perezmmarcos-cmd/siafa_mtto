<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>

        <table width="100%" height="10%" border="0" cellspacing="0" cellpadding="0">
           <tr height="5">
              <td width="12%" class="datos"><bean:message key="ConsultaD.direccion"/></td>
		      <td width="20%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtDireccion"/></td>
		      <td class="datos"><bean:message key="ConsultaD.referencia"/></td>
              <td class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtReferencia"/></td>
              <td class="datos"><bean:message key="catproveedores.correo"/></td>
              <td class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="mail"/></td>
           </tr>
        </table>