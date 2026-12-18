<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%
response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
 %>
<script>
function jsImprimePDF(idDoc){
      if(idDoc==0) {
        window.open("<%=request.getContextPath()%>/SolicitudBuroTMora.do","",
          "menubar=NO,resizable=YES,toolbar=YES,location=NO");
      } else if(idDoc==1) {
        window.open("<%=request.getContextPath()%>/SolicitudBuroAMora.do","",
          "menubar=NO,resizable=YES,toolbar=YES,location=NO");
      } else if(idDoc==2) {
        window.open("<%=request.getContextPath()%>/Confia.do","",
          "menubar=NO,resizable=YES,toolbar=YES,location=NO");
      }
   }

  window.name="cuestionarioBuro";

</script>

<table width="100%"  border="0" align="left" cellpadding="0" cellspacing="0">
  <tr>
    <td >
      <div id="header">
        <ul id="primary"> 
          <logic:notEmpty name="menuPrincipal">
            <logic:iterate id="valorPrincipal" name="menuPrincipal">
              <logic:equal name="valorPrincipal" property="tag" value="0">
                <li id='<bean:write name="valorPrincipal" property="seleccionado"/>' >                
                  <a href='<bean:write name="valorPrincipal" property="link"/>'>
                    <span>      
                      <img src='<bean:write name="valorPrincipal" property="imagen"/>' border=0>                 
                      <bean:write name="valorPrincipal" property="descripcion"/>
                    </span>
                  </a>
                </li>                                
              </logic:equal>
              <logic:equal name="valorPrincipal" property="tag" value="1">
                <li id='<bean:write name="valorPrincipal" property="seleccionado"/>' >                
                  <a>
                    <span>      
                      <img src='<bean:write name="valorPrincipal" property="imagen"/>' border=0>                 
                      <bean:write name="valorPrincipal" property="descripcion"/>
                    </span>
                  </a>
                </li>                                
              </logic:equal>  
            </logic:iterate>  
  		  </logic:notEmpty>       
        </UL>
      </div>
    </td>
    <td>
    	<table>
    		<tr>
    			<td class="datos">
    				Solicitud:
    			</td>
    			<td>
    				<bean:write name="idProsOper" scope="session" />
    			</td>
    		</tr>
    	</table>
    	
    </td>
  </tr>
  <tr>
    <td colspan="4" height="21">
     <div id="main">
     <table width="95%"  border="0" cellspacing="0" cellpadding="0">
        <tr>
          <td width="2%">&nbsp;</td>
          <td>
            <logic:notEmpty name="subMenu">
              <logic:iterate id="valorMenu" name="subMenu">
                <logic:equal name="valorMenu" property="seleccionado" value="1">
                  <img src='<bean:write name="valorMenu" property="imagen"/>' border=0>                  
                  <u><bean:write name="valorMenu" property="descripcion"/></u>
                  <logic:equal name="valorMenu" property="tag" value="1">
                  	|  
                  </logic:equal>                
                </logic:equal>
                <logic:equal name="valorMenu" property="seleccionado" value="0">
                  <img src='<bean:write name="valorMenu" property="imagen"/>' border=0>
                  <a href='<bean:write name="valorMenu" property="link"/>'>
                    <bean:write name="valorMenu" property="descripcion"/>
                  </a>
                  <logic:equal name="valorMenu" property="tag" value="1">
                   |  
                  </logic:equal>
                </logic:equal> 
                <logic:equal name="valorMenu" property="seleccionado" value="2">
                  <img src='<bean:write name="valorMenu" property="imagen"/>' border=0>                  
                    <bean:write name="valorMenu" property="descripcion"/>                  
                  <logic:equal name="valorMenu" property="tag" value="1">
                   |  
                  </logic:equal>                  
                </logic:equal>
                <logic:equal name="valorMenu" property="seleccionado" value="3">                  
                  |
                  <a href='javaScript: jsImprimePDF(<bean:write name="valorMenu" property="tag"/>)'>                                   
                  <bean:write name="valorMenu" property="descripcion"/> 
                  </a>                
                </logic:equal>
              </logic:iterate>  
  		    </logic:notEmpty>                         
          </td>
        </tr>
      </table>
      </div>
     </td>
  </tr>
</table>
