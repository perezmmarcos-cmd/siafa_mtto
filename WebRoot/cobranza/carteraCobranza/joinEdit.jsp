<%@ page contentType="text/html; charset=iso-8859-1" language="java"%>
<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>
<%
	response.setHeader("Cache-Control","no-cache");
	response.setHeader("Cache-Control","no-store");
	response.setHeader("Pragma","no-cache"); 
	response.setDateHeader ("Expires", 0);
%>
<script type="text/javascript">
	
	function findComboName(name, pattern){
		var path = pattern.split(".");
		var tname = path[0] + "." + name;
		return document.getElementById(tname);			

	}	


	function returnID(ncboSource){
		var path = ncboSource.split(".");		
		var inx = path[0].substring(path[0].indexOf('[')+1, path[0].indexOf(']')) * 1
		return inx
	}
	
	
	function jsFndRstCbo(ncboTarget, ncboSource) //find reset cbo
	{	
		var path = ncboSource.split(".");
		var tname = path[0] + "." + ncboTarget;
		var inx = path[0].substring(path[0].indexOf('[')+1, path[0].indexOf(']')) * 1		
		var cboTarget = document.getElementById(ncboTarget+inx)				
		if(cboTarget  == undefined)
			return;		
		dwr.util.removeAllOptions(ncboTarget+inx);		
		return cboTarget;
	}
	
	function jsCartera(cboCartera)
	{		
	
		var id=returnID(cboCartera.name)
	
		if(cboCartera == undefined)
			return;
		var cboCobra= jsFndRstCbo("cboCobrador",cboCartera.name);
		if(cboCobra  == undefined)
			return;
		var cboEmpre = jsFndRstCbo("cboEmpresa",cboCartera.name);
		if(cboEmpre== undefined)
			return;
	
			cobranza.getEmpsCarte(cboCartera.value,function(data){			
			dwr.util.addOptions("cboEmpresa"+id,data,"valor","nombre");
	
		});
	}
	function jsCobrasEmp(cboEmpresa)
	{
		var id=returnID(cboEmpresa.name)
		if(cboEmpresa == undefined)
			return;
		var cboCobra= jsFndRstCbo("cboCobrador",cboEmpresa.name);
		if(cboCobra  == undefined)
			return;
		cobranza.getCobraEmp(cboEmpresa.value,function(data){
			dwr.util.addOptions("cboCobrador"+id,data,"valor","nombre");			
		});
	}
	
	
	/*
	*
	*/
	function jsCobradoresChange(cobradores){
	check=document.getElementById("sel").checked
	
	if(check){
		var id=returnID(cobradores.name)
		comboCobrador=document.getElementById("cboCobrador"+id);
		comboEmpresa=document.getElementById("cboEmpresa"+id);
		var valueCobrador=getValueFromCombo("cboCobrador"+id);		
		var valueEmpresa=getValueFromCombo("cboEmpresa"+id);
		var valueCartera=getValueFromCombo("cboCartera"+id);
		var toperas = document.getElementById("toperas");	
		var lng=toperas.rows.length-1;	
		fillCombo(comboCobrador.options,id,"cboCobrador",lng);		
		fillCombo(comboEmpresa.options,id,"cboEmpresa",lng);
		selectCombo(valueCobrador,id, "cboCobrador" ,lng);
		selectCombo(valueEmpresa,id, "cboEmpresa" ,lng);
		selectCombo(valueCartera,id, "cboCartera" ,lng);
		}
	}
	
	function selectCombo(value,id, name ,length){
		for(j=0;j<length;j++){
			if(j!=id){
				combotem=document.getElementById(name+j);
				posicionaCombo(combotem,value)
			}
		}
	}
	
	function fillCombo(options,id,name,length){	
				
		for(j=0;j<length;j++){		
			if(j!=id){			
				dwr.util.removeAllOptions(name+j);
				combotem=document.getElementById(name+j);
				for (i=0;i<options.length;i++){			    	
			    	var anOption = document.createElement("OPTION") 				
						anOption.text = options[i].text; 
						anOption.value =options[i].value;
						combotem.add(anOption)
		  		}
	    	}
	    	
	    }
	    
		
	}
	function getBack(op){
		frmCobranzaJoin.op.value = op;
		frmCobranzaJoin.submit();
	}

	 
</script>
<table align="center" width="95%">
    <tr>
      <td width="100%">
        <table width="95%" border="0" align="center">
		<logic:notEmpty name="frmCobranzaJoin" property="lstOperasClient">
			<tr><td class="TitPrinc" align="center"><bean:write name="frmCobranzaJoin" property="client"/></td></tr>
			<tr><td>  
				<table id="toperas">
					<tr class="datosConFondo">
						<td>Contrato</td>
						<td>Cobrador Actual</td>
						<td>Cartera </td>	    
						<td>Empresa Cobranza</td>	    
						<td>Cobrador Integrado <input type="checkbox" name="sel" id="sel"></td>	    
					</tr>
				<logic:iterate id="opClient" name="frmCobranzaJoin" property="lstOperasClient" type="finanmadrid.persistencia.pojo.SqlOperacionesCliente" indexId="inx">	
					<tr>
						<td>
							<bean:write name="opClient" property="operaciones.numeroContrato"/>
							<html:hidden name="opClient" property="idOper" indexed="true"/>
						</td>
						<td align="left"><bean:write name="opClient" property="cobrador"/></td>
						<td>
							<html:select name="opClient" property="cboCartera"  onblur="" styleId="cboCartera${inx}" indexed="true" onchange="jsCartera(this)" >
								<html:optionsCollection name="opClient" property="lstCarte" label="nombre" value="valor"/>
							</html:select>
						</td>	    
						<td>
							<html:select name="opClient" property="cboEmpresa" styleId="cboEmpresa${inx}"  onblur="" indexed="true" onchange="jsCobrasEmp(this)" >
								<html:optionsCollection name="opClient" property="lstEmp" label="nombre" value="valor"/>
							</html:select>
						</td>	    
						<td>
							<html:select name='opClient' property='cboCobrador'  styleId='cboCobrador${inx}' onblur=''  indexed='true' onchange="jsCobradoresChange(this)">
								<html:optionsCollection name="opClient" property="lstCobra" label="nombre" value="valor"/>
							</html:select>
						</td>	    
					</tr>
			</logic:iterate>
			</table>
		</td></tr>
		<tr>
			<td align="left">
				
				
				
				<botonTag:boton 
					action="Asignar"
					id="idasigna"
					call="JavaScript:jsSubmit('update');" />
				<botonTag:boton 
					action="Regresar"
					id="idRegresar"
					call="JavaScript:getBack('listar');" />
			</td>
		</tr>
		</logic:notEmpty>
  		</table>
 	  </td>
	</tr>
 </table>
