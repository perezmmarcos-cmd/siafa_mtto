<%@ taglib uri="/WEB-INF/struts-tiles.tld" prefix="tiles"%>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic"%>
<%@ taglib uri="/WEB-INF/struts-nested.tld" prefix="nested"%>
<%@ taglib uri="/WEB-INF/boton.tld" prefix="botonTag"%>

<script type="text/javascript">

	function llenar(dwrs,target) {
		if (dwrs != null && typeof dwrs == 'object') {
			dwr.util.removeAllOptions(target);				
			
			dwr.util.addOptions(target, dwrs, 
			function(dwrs) {
			  	var anOption = document.createElement("OPTION") 
				var comboTest = document.getElementById(target);
				anOption.text = dwrs.descripcion; 
				anOption.value = dwrs.clave;
				comboTest.options.add(anOption);
			});
		}
	}
	
	function jsCatalogoNivel(op, target , prescriptorNombre) {
		if(op == "" || op == -1) {
			return;
		}
		 
		var elementosEnNivel3 = 0;
		if(target == 'vendedor.idNivel2') {
			niveles.getCatalogoNivel(2,op.value,function(dwrs) {
					llenar(dwrs,target)
				}
			);
			dwr.util.removeAllOptions('vendedor.idNivel3');
			dwr.util.removeAllOptions('vendedor.idNivel4');
			dwr.util.removeAllOptions('vendedor.idNivel5');
			dwr.util.setValue(prescriptorNombre,'');
			
		} else if(target == 'vendedor.idNivel3') {
	  		niveles.getCatalogoNivel(3,op.value,function(dwrs){
	  				elementosEnNivel3 = dwrs.length;
	  				llenar(dwrs,target);	  				
  				}
	  		);
			dwr.util.removeAllOptions('vendedor.idNivel4');
			dwr.util.removeAllOptions('vendedor.idNivel5');
			dwr.util.setValue(prescriptorNombre,'');
			
		} else if(target == 'vendedor.idNivel4') {
	  		niveles.getCatalogoNivel(4,op.value,function(dwrs){
  					llenar(dwrs,target);
  					
  				}
	  		);
			dwr.util.removeAllOptions('vendedor.idNivel5');
			dwr.util.setValue(prescriptorNombre,'');
			
		} else if(target == '') {
	  		niveles.getCatalogoNivel(5,op.value,function(dwrs){
	  				llenar(dwrs,target);
	  			}
	  		);
	  	}
		
	  	var comboTest = document.getElementById('vendedor.idNivel3');
	  	
	  	if(comboTest.value > 0 && comboTest.options.length > 0) {	
	  		dwr.util.setValue(prescriptorNombre,comboTest.options[comboTest.selectedIndex].text);
	  	}
	}
</script>


<table width="100%">
	<tr>
		<td colspan="10" class="SubTit">
			Datos&nbsp;del&nbsp;Prescriptor
		</td>
	</tr>
	<tr>
		<td colspan="10" height="4"></td>
	</tr>
	<tr>
		<td class="datos">
			Oficina
		</td>
		<td>
			<html:select  property="vendedor.idNivel1" styleId="vendedor.idNivel1" title="Oficina"
				onchange="jsCatalogoNivel(this, 'vendedor.idNivel2','txtDatos');" style="Width:165px;">				
				<html:optionsCollection property="lstNivel1" label="descripcion" value="clave" />
			</html:select>
		</td>
		<td class="datos">
			Asesor
		</td>
		<td>
			<html:select property="vendedor.idNivel2" styleId="vendedor.idNivel2" title="Asesor"
				onchange="jsCatalogoNivel(this, 'vendedor.idNivel3','txtDatos');" style="Width:165px;">
				<html:optionsCollection property="lstNivel2" label="descripcion" value="clave" />
			</html:select>
		</td>
		<td class="datos">
			Prescriptor
		</td>
		<td>
			<html:select property="vendedor.idNivel3" styleId="vendedor.idNivel3" title="Prescriptor" 
				onchange="jsCatalogoNivel(this, 'vendedor.idNivel4','txtDatos');" style="Width:165px;">
				<html:optionsCollection property="lstNivel3" label="descripcion" value="clave" />
			</html:select>
		</td>
		<td class="datos">
			Agente
		</td>
		<td>
			<html:select property="vendedor.idNivel4" styleId="vendedor.idNivel4" title="Agente" 
				onchange="jsCatalogoNivel(this, '','txtDatos');" style="Width:165px;">
				<html:optionsCollection property="lstNivel4" label="descripcion" value="clave" />
			</html:select>
		</td>
		<td class="datos">
			Tramitador
		</td>
		<td>
			<html:select property="vendedor.idNivel5" styleId="vendedor.idNivel5" title="Tramitador" 
				 style="Width:165px;">
				<html:optionsCollection property="lstNivel5" label="descripcion" value="clave" />
			</html:select>
		</td>
	</tr>
	<tr>
		<td class="datos">
			Datos
		</td>
		<td colspan="9">
			<html:text property="txtDatos" styleId="txtDatos" title="Prescriptor" readonly="true"
				size="60" />
		</td>
	</tr>
</table>


