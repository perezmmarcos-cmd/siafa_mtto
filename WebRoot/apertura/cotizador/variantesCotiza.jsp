<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
	int i=1;
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<body>
<html:form method="POST" action="Variante">
<table id="planes">
<logic:iterate id="plan" name="frmVariante" property="planes" type="java.lang.String" indexId="inx">
<tr>
	<td>
	<logic:equal name="plan" value="2">
      <table width="100%">
      	<tr>
      	  <td class="SubTit" colspan="4" align="left">
      	    <a href="javaScript: jsExtraTable();" class="textSub" >Pagos Extraordinarios</a> 
      	  </td>
      	</tr>
      </table>
      <table width="100%" id="extab">
        <tr>
		<td class="LabelAzul" align="left">
			NO se coloca extra en recibo 1
		</td>
		</tr>
		<tr>
		<td class="LabelAzul" align="left">
			NO se coloca extra en recibo final
		</td>
		</tr>
        <tr>
          <td class="datos">Mensualidad sin pagos extraorinarios</td>
          <td>
            <html:text styleId="sinPagos" property="monthSinPagos" size="17" maxlength="15" onkeypress="return KeyPressNum(0,0,this)"/>
          </td>
          <td class="datos">Mensualidad con pagos extraordinarios</td>
          <td>
            <html:text styleId="conPagos" property="monthConPagos" size="17" maxlength="15" onkeypress="return KeyPressNum(0,0,this)"/>
          </td>
        </tr>
        <tr>
          <td colspan="4">
            <table width="80%">
              <tr>
                <td width="10%" class="datosConFondo">Pago</td>
	            <td width="20%" class="datosConFondo">Fecha exigibilidad</td>
	            <td width="20%" class="datosConFondo">Pago extraordinario</td>
	            <td width="20%" class="datosConFondo">Mensualidad</td>
	          </tr>
            </table>
	        <div id="amortiza" style="width:880px; height:150px; overflow: auto;">
              <table width="80%" id="tpagos">
	          <logic:iterate id="pago" name="frmVariante" property="pagos" type="finanmadrid.beans.amortizador.PagoBean" indexId="inx2">
	            <tr class="<%if(i%2==0){%>datos1<%}else{%>datos2<%}%>">
     	          <td width="10%"><%=i++%></td>
     	          <td width="20%"><bean:write name="pago" property="strVence"/></td>
                  <td width="20%">
    	            <html:text name="pago" property="extra" indexed="true" onblur="jsVarianza()" 
    	             onfocus="this.value=strQuitaComas(this.value)" onkeypress="return KeyPressNum(0,0,this)" />
    	          </td>
    	          <td width="20%">
    	            $ <div id="imensual" /><bean:write name="pago" property="mensual"/> 
    	            <html:text name="pago" property="mensual" indexed="true" readonly="true"/>
    	          </td>
    	        </tr>
  	  	        </logic:iterate>
  	          </table>
  	        </div>
  	      </td>
        </tr>  
        <tr>
          <td></td>
          <td></td>
          <td></td>
          <td><a href="#" type="button" class="boton" onclick="jsRstExtra();">Reiniciar Pagos</a></td>
        </tr>
      </table>
      </logic:equal>
    </td>
  </tr>
  <tr>
    <td>
    <logic:equal name="plan" value="1">
      <table width="100%" id="conf">
        <tr><td colspan="2" class="SubTit">Plan Confianza</td></tr>
        <tr>
          <td class="datos">Gastos de Investigacion</td>
          <td><html:text name="frmVariante" property="montoConfia" readonly="true"/></td>
        </tr>  
      </table>  
    </logic:equal>
    </td>
  </tr>
</logic:iterate>
</table>
</html:form>
</body>
</html>