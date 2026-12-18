<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>

        <table width="100%" height="10%" border="0" cellspacing="0" cellpadding="0">
          <tr height="5">
            	
              <td width="30%" class="datos"><bean:message key="ConsultaD.nombre"/></td>
              <td width="25%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtNombre"/></td>            	
              <td width="12%" class="datos"><bean:message key="ConsultaD.rfc"/></td>
              <td width="20%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtRFC"/></td>
              <td width="15%" class="datos"><bean:message key="ConsultaD.tels"/></td>
              <td width="20%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtTel1"/></td>
           
           </tr>
       </table>