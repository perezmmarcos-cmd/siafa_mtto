var grdCorreo;
var grdFactura;
var confGridJSON;
var confJSONFactura;
var fechaIni;
var windFact;
var fechaFin;

//Add the additional 'advanced' VTypes -- [Begin]
Ext.apply(Ext.form.VTypes, {
	daterange : function(val, field) {
		var date = field.parseDate(val);

		if(!date){
			return;
		}
		if (field.startDateField && (!this.dateRangeMax || (date.getTime() != this.dateRangeMax.getTime()))) {
			var start = Ext.getCmp(field.startDateField);
			start.setMaxValue(date);
			start.validate();
			this.dateRangeMax = date;
		} 
		else if (field.endDateField && (!this.dateRangeMin || (date.getTime() != this.dateRangeMin.getTime()))) {
			var end = Ext.getCmp(field.endDateField);
			end.setMinValue(date);
			end.validate();
			this.dateRangeMin = date;
		}	
		return true;
	}
});


/**
 * 
 */
function init(){
	//if(document.getElementById("op").value=="enviarCorreosFaltantes"){		
					if(document.getElementById("fechaIni").value!=""){
						Ext.getCmp("startdt").setValue(document.getElementById("fechaIni").value);
					}					
					if(document.getElementById("fechaFin").value!=""){
						Ext.getCmp("enddt").setValue(document.getElementById("fechaFin").value);
					}					
					if(document.getElementById("fechaIniCobros").value!=""){
						Ext.getCmp("startdt2").setValue(document.getElementById("fechaIniCobros").value);
					}					
					if(document.getElementById("fechaFinCobros").value!=""){
						Ext.getCmp("enddt2").setValue(document.getElementById("fechaFinCobros").value);
					}
					//generarGrid()
	//	}	
}
/**
 * 
 * @param seleccionados
 * @param selected
 * @return
 */
function findStack(seleccionados,selected){
	for(i=0;i<seleccionados.length;i++){
			if(seleccionados[i]==selected){			
				return true 
			}			
	}
	return false;	
}
/**
 * 
 * @return
 */
function dropStack(){

}
/**
 * 
 * @return
 */
function prueba(){
	
	//alert(convertirJSONSelect(grdCorreo.getStore(),grdCorreo.getSelectionModel().getSelections()))
}
function limpiaError(){
	document.getElementById('error').innerHTML ="";
}
/**
 * 
 * @return
 */
function generarGrid(){
    
    var parameter;    
    var checkBoxSelMod = new Ext.grid.CheckboxSelectionModel( {width:30,singleSelect:false,id:'check'});
    mostrarMascara();   
    var editor = new Ext.ux.grid.RowEditor({
        saveText: 'Update'
    });
    document.getElementById("item").style.visibility="visible";
    document.getElementById("accionesGrid").style.visibility="visible";   
    if(!confGridJSON){
    	params=getParameter('fillGrid',true);
     confGridJSON = {     
         'element'      : 'grdCorreo',
         'url'          : 'factura.do',
         'baseParams'   :  params,
         'loadMask'		: true ,
         'fields'       : ['idFactura','idOper','fechaCobro', 'nombre','contrato','correo','fechaFactura','tipoPersona','fechaEntrega','pagada'],         
          'sm': new Ext.grid.CheckboxSelectionModel({
	    	    header:'Sel', 			 
 			    listeners: {
	 				rowselect: function(sm, row, rec){        	  			
	        	  			//stack.push(rec.get("correo"));
	 				}, 				
	 				rowdeselect:function(sm, row, rec){
	 					
	 				}
 			   }
 		    }),
         'cols':
         [checkBoxSelMod,
          {
             header    : "factura",
             dataIndex : 'idFactura',
           hidden:true,
           sortable : true
          
          }
         ,{
            header    : "Nombre Persona",
            dataIndex : 'nombre',
            width     : 150,
            align     : 'left',
            sortable : true
    
         }
          ,{
            header    : "Contrato",
            dataIndex : 'contrato',
            width     : 150,
            align     : 'left',
            sortable : true
         
         }
         ,{
            header    : "mail",
            dataIndex : 'correo',
            width     : 150,
            align     : 'left',
            sortable : true
        
         }
         ,{
             header    : "Fecha Cobro",
             dataIndex : 'fechaCobro',
             width     : 150,
             align     : 'left',
             sortable : true
         
          }
          ,{
             header    : "Factura Pagada",
             dataIndex : 'pagada',
             width     : 150,
             align     : 'left',            
             sortable : true
         
          }
         ,{
             header    : "Facturado",
             dataIndex : 'fechaFactura',
             width     : 150,
             align     : 'left',
             sortable : true
         
          },{
              header    : "Enviado",
              dataIndex : 'fechaEntrega',
              width     : 150,
              align     : 'left'
          
           }
         ],
         'root'          : 'regs',
         'totalProperty' : 'numReg',  
		 'pagina'        : true, 
         'height'        : 350,     
         'width'         : 1000,       
         'editable'		 : true,
         'pageSize'      :  20,
         'remoteSort'    : false,		       
         'singleSelect'  : false
         
      }    
     grdCorreo = creaGrid(confGridJSON);
     grdCorreo.getStore().load({params:params,
        callback:   function(record, options, success) {                     
                    	 iniciaMascara();
                    }      
     });
     grdCorreo.render('panelCorreo');
    }
	  else{		 
		  params=getParameter('fillGrid',true);
		 // grdCorreo.store.removeAll()
		  grdCorreo.store.reload({params:params,			  
			  callback:   function(record, options, success) {			  
			  		iniciaMascara();
              	//	windFact.show();
			  
              }});	 
	  }

    
}



/**
 * 
 * @return
 */
function generarGridFactura(op){	
	
	
    if(document.getElementById("search").value==""||document.getElementById("search").value.length<3){
    	alert("Debes ingresar contrato a buscar.");
    	return ;
    }
    
    var checkBoxSelMod = new Ext.grid.CheckboxSelectionModel( {header:'Sel',width:30,singleSelect:false,id:'check'});
    
    if(!confJSONFactura){
    	confJSONFactura = {     
         'element'      : 'grdFactura',
         'url'          : 'factura.do',
         'baseParams'   :  {"op": "fillGridNota",'search': document.getElementById("search").value, 'tipo': document.getElementById("tipo").value,'clase':document.getElementById("clase").value },
         'paginable': true,
         'fields'       : ['contrato', 'idOper','idFactura','idDeatalle','numRecibo','interes','iva','nota','fechaEmision'],         
          'sm': new Ext.grid.CheckboxSelectionModel({
	    	    header:'Sel', 			 
 			    listeners: {
 				rowselect: function(sm, row, rec){        	  			        	 
 				}, 				
 				rowdeselect:function(sm, row, rec){   					
 				}
 		    }
 		    }),
         'cols':
         [checkBoxSelMod,
         
          {
            header    : "#",
            dataIndex : 'contrato',
            width     : 30,
            align     : 'center'
         
         },{
            header    : "Operacion",
            dataIndex : 'idOper',
            width     : 150,
            align     : 'left'
    
         },{
            header    : "Numero Recibo ",
            dataIndex : 'numRecibo',
            width     : 150,
            align     : 'left'
           
         },
         {
             header    : "Interes ",
             dataIndex : 'interes',
             width     : 150,
             align     : 'left'
             	
          },
          {
              header    : "IVA ",
              dataIndex : 'iva',
              width     : 150,
              align     : 'left'
              	
           },
          {
              header    : "Fecha Emisión Factura ",
              dataIndex : 'fechaEmision',
              width     : 150,
              align     : 'left'
              	
           }
         ],
         'root'          : 'regs',
         'totalProperty' : 'numReg',
         'pagina'        : true, 
         'height'        : 350,     
         'width'         : 900,       
         'editable'		 : true,
         'pageSize'      :  20,
         'singleSelect'  : false
      }    
    	grdFactura = creaGrid(confJSONFactura);    	
    	grdFactura.render('panelFactura');
    }
	  else{		 
		  params=getParameterNota();		  
		  grdFactura.store.removeAll()		  
		  grdFactura.store.reload({params:params});	 
	  }
}
/**
 * 
 * @return
 */
function getParameterNota(op){
	var grid=""	
	return{'op': 'fillGridNota','search': document.getElementById("search").value, 'tipo': document.getElementById("tipo").value,'clase':document.getElementById("clase").value };
}

/**
 * 
 * @return
 */
function getParameter(op,count){
	var grid=""	
		var fecha1="";
		var fecha2="";
		var fechac1="";
		var fechac2="";
		var envioFactura="0";
		var bandCobroMasiva = false;
		var tipofactura = document.getElementById('tipo').value;
		if(document.getElementById("todos").checked==true){
		}
		else if(document.getElementById("enviados").checked==true){
			envioFactura="1";
		}
		else if(document.getElementById("noEnviados").checked==true){
			envioFactura="2";
		}		
		if(Ext.getCmp("startdt").getValue()!=""){
			fecha1=Ext.getCmp("startdt").getValue().format('d/m/Y');
		}
		if(Ext.getCmp("enddt").getValue()!=""){
			fecha2=Ext.getCmp("enddt").getValue().format('d/m/Y');
		}
		if(Ext.getCmp("startdt2").getValue()!=""){
			switch(tipofactura)
				 {
				 case '3': case '4': case '7':case '8':
					break;
				 default:
					bandCobroMasiva = true
				 }
			fechac1=Ext.getCmp("startdt2").getValue().format('d/m/Y');
		}
		if(Ext.getCmp("enddt2").getValue()!=""){
			switch(tipofactura)
				 {
				 case '3': case '4': case '7':case '8':
					break;
				 default:
					bandCobroMasiva = true
				 }
			fechac2=Ext.getCmp("enddt2").getValue().format('d/m/Y');
		}
	if(bandCobroMasiva){
		alert("No se tomara en cuenta las fechas de cobro para Masivas")
	}
	return {'op': op,"search":document.getElementById("search").value,'fechaIni':fecha1,'fechaFin':fecha2,'fechaIniCobros':fechac1,'fechaFinCobros':fechac2,'tipo':tipofactura,'envioFactura':envioFactura,'count':count};
}
function limpiaError(){
	document.getElementById('error').innerHTML ="";
}
/**
 * 
 * @return
 */
function test(){
	
}
/**
 * 
 * @param obj
 * @return
 */
function muestraCancela(obj){
  try{

		obj.style.visibility = "visible";
		obj.style.display="block";
        }catch (e){
			alert(e);
        }
	}

/**
 * 
 * @return
 */
	
function muestraPrueba(){

	if( document.forms[0].accion.options[1].selected==true){
		oculta(document.getElementById("AGRUPACION"));
		muestraCancela(document.getElementById("CANCELACION"));
		oculta(document.getElementById("zonaNaturaleza"));
		oculta(document.getElementById("emisionVarias"));
	}
	if( document.forms[0].accion.options[2].selected==true){
		oculta(document.getElementById("CANCELACION"));
		muestraCancela(document.getElementById("AGRUPACION"));
		muestraCancela(document.getElementById("zonaNaturaleza"));
		oculta(document.getElementById("emisionVarias"));

		}
	}

	/**
	 * 
	 * @return
	 */

	function muestraOcultaEmision(){
		if( document.forms[0].agrupacion.options[1].selected==true){
		oculta(document.getElementById("emisionVarias"));
		muestraCancela(document.getElementById("zonaNaturaleza"));
		}
		if( document.forms[0].agrupacion.options[2].selected==true){
		oculta(document.getElementById("zonaNaturaleza"));
		muestraCancela(document.getElementById("emisionVarias"));
		}

	}
	
	/**
	 * 
	 * @return
	 */
	function muestraOcultaEMISCANCCORREO(){
		
		if( document.forms[0].modulo.options[1].selected==true){
			oculta(document.getElementById("CORREO"));
			muestraCancela(document.getElementById("EMISCANCCORREO"));
		}
		if( document.forms[0].modulo.options[2].selected==true){
			oculta(document.getElementById("EMISCANCCORREO"));
			muestraCancela(document.getElementById("CORREO"));
		}
		if( document.forms[0].modulo.options[0].selected==true){
			oculta(document.getElementById("CORREO"));
			oculta(document.getElementById("EMISCANCCORREO"));
		}
	}
	
	
/**
 * 
 * @param obj
 * @return
 */

function oculta(obj){
		try{
			obj.style.visibility = "hidden";
			obj.style.display="none";
		}
		catch (e){
		}
	}

/**
 * 
 * @return
 */
function visible(){
	
	if(getValueFromCombo("clase")==1){
		oculta(document.getElementById("divSearch"));
		oculta(document.getElementById("panelFactura"));
	}
	if(getValueFromCombo("clase")==2){
		muestraCancela(document.getElementById("divSearch"));
		muestraCancela(document.getElementById("panelFactura"));
	}	
}


/**
 * 
 * @return
 */
function limpia(){
		oculta(document.getElementById("CANCELACION"));
		oculta(document.getElementById("AGRUPACION"));
		oculta(document.getElementById("zonaNaturaleza"));
		oculta(document.getElementById("emisionVarias"));
}
/**
 * 
 */
function buscaCorreo(){	
    if(grdCorreo){	
    	var record=buscaRecords(grdCorreo,'contrato', document.getElementById("serachGridItem").value);
    	grdCorreo.getSelectionModel().selectRecords(record);
    	//selecionaRecords(grdCorreo,record);     	
    }    
}
/***
 * 
 * @param {Object} grid
 * @param {Object} record
 */
function selecionaRecords(grid,record){
	grid.selectRecords(record);	
}
/**
 * 
 * @param {Object} record
 * @return {TypeName} 
 */
function tieneCorreo(record){	
	
	var registro;
	for(j=0;j<record.length;j++){
		registro = record[j];
		var tem=registro.get("correo");		
		if(tem==null||tem==""||tem==" "){			
				return false;
				
		}	
	}
    return true;
}
/***
 * 
 * @param {Object} grid
 * @param {Object} campo
 * @param {Object} valor
 * @return {TypeName} 
 */

function buscaRecords(grid,campo, valor){
	
	var values =  new Array() ;
	var i=0;
	grid.store.each(function(record){
	       var tem=record.get(campo);	      
					if(inStr( tem,valor)!=0){			
						values.push(record);
					}						
	},grid);
	
	return values;
}

/***
 * 
 * @return {TypeName} 
 */
function buscaCorreoContrato(){
	limpiaError();
	if(Ext.getCmp("startdt").getValue()==""&&Ext.getCmp("enddt").getValue()==""&&Ext.getCmp("startdt2").getValue()==""&&Ext.getCmp("enddt2").getValue()==""&&document.getElementById("serachConCorr").value==""){
		if(confirm("Para un mejor funcionamiento seleccione un rago de fechas \"cobros\" o  \"emision\" o \" escriba un contrato\"")){
			 return; 
		}		
	}				
	document.getElementById("search").value=document.getElementById("serachConCorr").value;
	generarGrid();
}
/***
 * 
 * @return {TypeName} 
 */
function enviaCorreoFactura(){		
		var record=grdCorreo.getSelectionModel().getSelections();
		var store=grdCorreo.store;
		//alert("la cadena es "+convertirJSONSelectWithNull(store,record,'correo'))
			var json =convertirJSONSelect2Campos(store,record,'correo','Sí','pagada');
			if(json!="[]"){
				getDateForm();
				document.getElementById("op").value="evioCorreo";			
				document.getElementById("selected").value=json;				
				document.forms[0].submit();		
				mostrarMascara()
				alert("Solo se enviaran aquellos registros que contengan correo.")
			}

		else{
			alert("Los registros seleccionados deben tener un correo electronico para poder ser enviados.")
			return;
		}
}

/**
 * 
 */
function getDateForm(){
	
					if(Ext.getCmp("startdt").getValue()!=""){
						document.getElementById("fechaIni").value=Ext.getCmp("startdt").getValue().format('d/m/Y');
					}
					else{
						document.getElementById("fechaIni").value="";
					}
					if(Ext.getCmp("enddt").getValue()!=""){
						document.getElementById("fechaFin").value=Ext.getCmp("enddt").getValue().format('d/m/Y');
					}
					else{
						document.getElementById("fechaFin").value="";
					}
					if(Ext.getCmp("startdt2").getValue()!=""){
						document.getElementById("fechaIniCobros").value=Ext.getCmp("startdt2").getValue().format('d/m/Y');
					}
					else{
						document.getElementById("fechaIniCobros").value="";
					}
					if(Ext.getCmp("enddt2").getValue()!=""){
						document.getElementById("fechaFinCobros").value=Ext.getCmp("enddt2").getValue().format('d/m/Y');
					}
					else{
						document.getElementById("fechaFinCobros").value="";
					}
}

/**
 * 
 * @return {TypeName} 
 */
function enviaCorreoNoEnviadas(){	
					getDateForm();
					document.getElementById("op").value="enviarCorreosFaltantes";									
					if (confirm("Se  enviaran todas las  facturas pendientes que existen en el sistema para los  filtros seleccionados, desea continuar?")) {}
					else{
						
						return ;
					}										
					mostrarMascara();
					document.forms[0].submit();				
}

/**
 * 
 * @return {TypeName} 
 */

function mostrarFactura(){
	limpiaError();
	document.forms[0].target="_self";		
	var record=grdCorreo.getSelectionModel().getSelections();
	if(record.length==0){
		alert("debe seleccionar un registro");
		return;
	}
	if(record.length>1){
		alert("Solo se puede seleccionar una sola factura para ser mostrada")
		return;
	}		
	
	var store=grdCorreo.store;
	var json =convertirJSONSelect(store,record);		
	document.getElementById("op").value="mostrarFactura";		
	document.getElementById("selected").value=json;	
	document.getElementById("busqReg").style.visibility = "visible";
	document.getElementById("busqReg").style.display="block";
	document.getElementById("selected");
	
	winFactura();
	
	document.forms[0].target="windFactura";
	document.forms[0].submit();
	
}


/**
 * 
 */

function generarInforme(){

	isComplete=true;

	if(document.getElementById("infDetalle").checked==true){
		if(document.getElementById("tipoFacturacion").value==0 || document.getElementById("idPeriodoFacturacion").value==0){
			isComplete=false;
		}
		if(isComplete==false){
			mensaje='Seleccionar tipo y periodo de facturación para generar informe.'
		}
		
		document.getElementById("search").value=getTextFromCombo("tipoFacturacion");
		document.getElementById("op").value="generarInformeDetalle";
	}else if(document.getElementById("infEnvios").checked==true){
		if(document.getElementById("clienteEnviadas").value=='' && document.getElementById("contratoEnviadas").value==''){
			isComplete=false;
		}
		if(isComplete==false){
			mensaje='Debe indicar el valor de al menos un campo cliente ó contrato para generar informe.'
		}
		document.getElementById("op").value="generarInformeEnvio";
		
		
	}

	if(isComplete==true){
		document.forms[0].submit();		
	}else{
		alert(mensaje);
	}

}
/***
 * 
 */
function load(){		
	Ext.Ajax.timeout = 390000;   
	Ext.BLANK_IMAGE_URL="<%=request.getContextPath()%>/ext-3.2.1/resources/images/default/s.gif";
	getDate();
	if(document.getElementById("op").value=="evioCorreo"){
		init();		
		generarGrid();
		mostrarMascara();
	}
}
/**
 * 
 */
function ocultaCorreo(){
	if(document.getElementById("enviados").checked==true){
		document.getElementById("EnviarCorreo").style.visibility = "hidden";
	}
	else{
		document.getElementById("EnviarCorreo").style.visibility = "visible"
	}
}

/**
 * 
 */

function getDate(){

	var fechaIni= new Ext.form.DateField({
			format: 'd/m/Y', 
			fieldLabel: '',
			id: 'startdt',		    
			name: 'startdt',
			width:140,
			vtype: 'daterange',
            endDateField: 'enddt'// id of the 'To' date field
		});
		
	var fechaFin =new Ext.form.DateField({
			format: 'd/m/Y', 
			fieldLabel: '',
			id: 'enddt',
			name: 'enddt',		
			width:140,		
			vtype: 'daterange',			
            startDateField: 'startdt'// id of the 'From' date field
		});	
	
	fechaIni.render('fechaInicial');
	fechaFin.render('fechaFinal');
	fechaIni.setEditable(false);
	fechaFin.setEditable(false);
	
	

	var fechaIniCobros= new Ext.form.DateField({
		format: 'd/m/Y', 
		fieldLabel: '',
		id: 'startdt2',
		name: 'startdt2',
		//readOnly :true,
		width:140,
		vtype: 'daterange',
        endDateField: 'enddt2'// id of the 'To' date field
	});
	
var fechaFinCobros =new Ext.form.DateField({
		format: 'd/m/Y', 
		fieldLabel: '',
		id: 'enddt2',
		name: 'enddt2',
	//	readOnly :true,
		width:140,		
		vtype: 'daterange',			
        startDateField: 'startdt2'// id of the 'From' date field
	});	


fechaIniCobros.render('fechaInicialCobros');
fechaFinCobros.render('fechaFinalCobros');
fechaIniCobros.setEditable(false);
fechaFinCobros.setEditable(false);

}
 
/**
 * 
 * @return {TypeName} 
 */
function generateWin(){
	return new Ext.Window({
            applyTo     : 'ventana1',
            layout      : 'fit',
            width       : 1025,
            height      : 500,
            y			: 10,
            closable	: true,
            closeAction: 'hide',
            plain       : true,
            modal		: true,
            draggable	: false,
          
            expandOnShow  : true,
            html: '<iFrame name="windFactura" id="windFactura"   style="width: 1000px; height: 465px;" frameborder="0"></iFrame>'
        });
}
/**
 * 
 */
function winFactura(){	
	if(!windFact){
		windFact=generateWin();
		
	}	
	windFact.show()
}
/**
 * 
 */
function limpiar(){
	
	document.getElementById("fechaIni").value="";								
	document.getElementById("fechaFin").value="";				
	document.getElementById("fechaIniCobros").value="";				
	document.getElementById("fechaFinCobros").value="";				
	document.forms[0].target="_self";	
	document.getElementById("op").value="init";			
	document.forms[0].submit();	
	mostrarMascara();
}
/**
 * 
 */
function emisionFacturas(){
	document.forms[0].target="_self";
	if(confirm("Esta seguro que quiere ejecutar la emisión de facturas")){
		document.getElementById("op").value="executeFactura";			
		document.forms[0].submit();	
		mostrarMascara();		
	}	
	
}


 