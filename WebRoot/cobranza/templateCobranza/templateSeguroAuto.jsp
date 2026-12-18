<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
			
    	    <table id="toperas">
		    <logic:iterate id="iterador" name="frmVehiculosRetirados"  property="consultaDetalle.lstResidenciaMovtosCotizacion" type="finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion" indexId="inx">	
					<tr>
					<td class="datos">
						<bean:write name="iterador" property="id.catOpcionesAccesorios.catAccesoriosFinanciados.descripcion"/>
					</td>
					<td class="datosDinamicos3">
						$<bean:write name="iterador" property="monto"/>						
					</td>
					</tr>
			</logic:iterate>
			</table>
			<table>
			 <tr>
			 <td width="10%" class="datos"><bean:message key="ConsultaD.accesorios"/></td>
			 <td width="1%"> &nbsp; </td>
             <td width="8%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtAccesorios"/></td>   
             <td width="1%"> &nbsp; </td>
			 </tr>
			 <tr>
			 
			 <td width="10%" class="datos"><bean:message key="ConsultaD.localiza"/></td>
			 <td width="1%"> &nbsp; </td>
             <td width="8%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtLocaliza"/></td>
             <td width="1%"> &nbsp; </td>
			 </tr>
			 <tr>
			 <td width="10%" class="datos"><bean:message key="ConsultaD.garanExt"/></td>
			 <td width="1%"> &nbsp; </td>
             <td width="8%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtGaranExt"/></td>    
             <td width="1%"> &nbsp; </td>       
			 </tr>
			 <tr>
			 <td width="10%" class="datos"><bean:message key="ConsultaD.otros"/></td>
			 <td width="1%"> &nbsp; </td>
             <td width="8%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtOtros"/></td>    
             <td width="1%"> &nbsp; </td>                               
			 </tr>
			 <tr>
			 <td width="10%" class="datos"><bean:message key="ConsultaD.totFinan"/></td>
			 <td width="1%"> &nbsp; </td>
             <td width="8%" class="datosDinamicos3"><bean:write name="frmVehiculosRetirados" property="txtTotalfinancear"/></td>    
             <td width="1%"> &nbsp; </td>
			 </tr>
    	     </table>	 
    	   