
///------------------------Seteo de fechas

function jsActualizarFechasRptPagoComi(){
                           
		if(Ext.getCmp("startdt").getValue()!=""){
				document.getElementById("fechaInicio").value=Ext.getCmp("startdt").getValue().format('d/m/Y');
		}
		else{
				document.getElementById("fechaInicio").value="";
		}
		if(Ext.getCmp("enddt").getValue()!=""){			
				document.getElementById("fechaFin").value=Ext.getCmp("enddt").getValue().format('d/m/Y');
		}
		else{
				document.getElementById("fechaFin").value="";
		}
}

///------------------------Limpiar campos

function jsLimpiarRptPagoComi(){
	document.getElementById("cboHoraIni").value = "";
	document.getElementById("cboMinIni").value = "";
	document.getElementById("cboHoraFin").value = "";
	document.getElementById("cboMinFin").value = "";
	document.getElementById("fechaInicio").value = "";
	document.getElementById("fechaFin").value = "";
	document.getElementById("nombreComi").value = "";
	document.getElementById("paternoComisionista").value = "";
	document.getElementById("maternoComisionista").value = "";
	document.forms[0].target="_self";	
	document.getElementById("op").value="init";			
	document.forms[0].submit();	
	mostrarMascara();

}


	

//-----------------------------------Consulta Comisionistas-----------------------------------

///------------------------GRID

//------------------------------------------------------------------------------------------------
//------------------------------------------------------------------------------------------------



