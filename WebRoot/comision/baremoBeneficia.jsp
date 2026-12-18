<%@ page language="java" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="http://displaytag.sf.net" prefix="display"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
 
<script>


  function jsRegresarPrincipal(){
	  document.location.href ='<%=request.getContextPath()%>/comision/BaremoPrincipal.do?op=init';
  }


</script>

<body>
<html:form method="REQUEST" action="/comision/BaremoBeneficia">
  <table width="95%" align="center" border="0" cellspacing="0" cellpadding="0">
  	<tr>
      <td align="center" class="TitPrinc">Incentivos de Comisiones por Beneficia</td>
  	</tr>
  
  	<tr align="center">
  	<td class="LabelRed">
  	</br>
  	</br></br></br>
  	
  		SIN OPERACIÓN
  	</br>
  	</br></br></br>
  	
  	</td>
  	
  	
  	</tr>
  
	<tr>
		<td align="left" width="20%">
			<html:button property="consultar" value="regresar" styleClass="boton"  onclick="jsRegresarPrincipal();"/>
		</td>
	</tr>
   
  
  </table>
  
 
 <html:hidden property="op" styleId="op"/> 
</html:form>
</body>