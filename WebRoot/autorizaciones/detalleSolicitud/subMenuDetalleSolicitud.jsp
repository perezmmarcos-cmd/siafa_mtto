<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<script type="text/javascript">
	function jsLimpiarOp(target){
		autorizacionesHomeForm.op.value = '';
		submitForm(target);
	}
</script>
<table width="100%"  border="0" align="left" cellpadding="0" cellspacing="0">
  <tr>
   <td width="100%" align="left">  
	<div id="menuAutorizaciones" style="width:100%; ">
        <ul id="secondary" style="width:100%; "> 
               <logic:present name="subMenuDetalleSolicitud">
             <logic:iterate id="itemDet" name="subMenuDetalleSolicitud">
                
                <logic:equal value="calificacion" name="itemDet" property="link">
		             <logic:equal value="true" name="autorizacionesHomeForm" property="mostrarCalificar">
		             	<li>                
		                	<html:link  href="JavaScript: jsLimpiarOp('${itemDet.link}.do');">
		                		<span>
		                    		<bean:write name="itemDet" property="descripcion"/>
		                    	</span>
		                	</html:link>
		                </li>
					</logic:equal>
               </logic:equal>
               
                <logic:notEqual value="calificacion" name="itemDet" property="link">
	                <li>                
	                	<html:link  href="JavaScript: jsLimpiarOp('${itemDet.link}.do');">
	                		<span>
	                    		<bean:write name="itemDet" property="descripcion"/>
	                    	</span>
	                	</html:link>
	                </li>
                </logic:notEqual>
            </logic:iterate>
          </logic:present> 
        </UL>
      </div> 
    </td>
  </tr>
  <tr><td height="1px" bgcol	or="#8D0B0B" width="100%" align="left"></td></tr>
</table>