function creaGrid(confGridJSON)
{
   var bBar=null;
   var sBar=null;
   var tBar=new Ext.Toolbar();
   var listeners ={};
   if(confGridJSON.tBar!=null){
	   tBar=confGridJSON.tBar;
   }
   //Validación de parametros
   
   if (confGridJSON.pageSize == null){ 
      confGridJSON.pageSize = 20;   
   }
   if (confGridJSON.cols == null){ 
      Ext.Msg.alert('Error', 'Se requiere configurar columnas para el grid.');
   }
   if (confGridJSON.url == null){ 
      Ext.Msg.alert('Error', 'Se requiere url para llenado del grid.');
   }
   if (confGridJSON.width == null){
      confGridJSON.width = 640;
   }
      
   if (confGridJSON.height == null){ 
      confGridJSON.height = 480;
   } 
      
   if (confGridJSON.region == null)
      confGridJSON.region = 'center';
      
   if (confGridJSON.baseParams == null)
      confGridJSON.baseParams = {};
      
   if (confGridJSON.buscar == true)
   {
      if (confGridJSON.fields == null)
         Ext.Msg.alert('Error', 'No existe definición de campos para la busqueda en el grid.');
   }
   
   if (confGridJSON.singleSelect ==null){
      confGridJSON.singleSelect = false;
   }
   
   if (confGridJSON.collapsible ==null){
      confGridJSON.collapsible = false;
   }
   if(confGridJSON.listeners!=null){
	   listeners=confGridJSON.listeners
   }
   
   if(confGridJSON.buscar)
   {
      sBar = [new Ext.ux.grid.Search(
      {
         mode           :'remote',
         iconCls        :false,
         dateFormat     :'m/d/Y',
         minLength      :1,
         position       :'top',
         align          :'left',
         width          :250,
         disableIndexes :'id',
         checkIndexes   : confGridJSON.filterFields
      })];      
      tBar = new Ext.Toolbar();
   }
   
   if(confGridJSON.filters){
      sBar = confGridJSON.filters
   }
         

            
   function errorAjax(t,o,e)
   {
      alert(e.responseText);
   }
   if(confGridJSON.paginable){
	   
	   var store = new Ext.ux.data.PagingJsonStore(
			   {
			      url            : confGridJSON.url,
			      method		 : 'POST',
			      root           : confGridJSON.root,
			      totalProperty  : confGridJSON.totalProperty,
			      id             : 'id',      
			      fields         : confGridJSON.fields,
			      remoteSort     : confGridJSON.remoteSort,
			      baseParams     : confGridJSON.baseParams,
			      listeners      :listeners,
			      lastOptions: {params: {start: 0, limit: 20}}
			      
			   });
   }else{
	   var store = new Ext.data.JsonStore(
			   {
			      url            : confGridJSON.url,
			      method		 : 'POST',
			      root           : confGridJSON.root,
			      totalProperty  : confGridJSON.totalProperty,
			      id             : 'id',      
			      fields         : confGridJSON.fields,
			      remoteSort     : confGridJSON.remoteSort,
			      baseParams     : confGridJSON.baseParams,
			      listeners      :listeners 
			   });	   
   }
   

   
           
   function showerr(){
	  // store.removeAll();
	   Ext.Msg.alert('Error', 'Error No existen datos para mostrar grid.');       
   }
   
   store.on("loadexception",showerr);        
   //store.setDefaultSort(confGridJSON.sortField, 'asc');
   //store.on('loadexception', errorAjax);
            
   if(confGridJSON.pagina)
   {
      bBar = new Ext.PagingToolbar(
      {
         pageSize    : confGridJSON.pageSize,
         store       : store,
         displayInfo : true,
         displayMsg  : 'Registros {0}-{1} de {2}',
         emptyMsg : "No hay registros"
          		
      });
   }

   if (confGridJSON.sm != null){
    var sm = confGridJSON.sm;
   }else{
       if(confGridJSON.showCheckBox)
       {
          var cfgObj;
          if (confGridJSON.singleSelect) 
             cfgObj = {singleSelect:true,
                       header: null};
          else
             cfgObj = {};
          var sm = new Ext.grid.CheckboxSelectionModel(cfgObj);
          confGridJSON.cols.unshift(sm);
       }else{
          var sm = new Ext.grid.RowSelectionModel({singleSelect: confGridJSON.singleSelect});
       }
   }

   
   Ext.override(Ext.grid.GridView,
   {
      scrollTop : function()
      {
         this.scroller.dom.scrollTop = 0;
         this.scroller.dom.scrollLeft = 0;
      },
      scrollToTop : Ext.emptyFn
   });            
   
   var cm = new Ext.grid.ColumnModel(confGridJSON.cols);
   cm.defaultSortable = true;
   var grid;
   if (confGridJSON.editable!=null &&
       confGridJSON.editable==true) {
      grid = new Ext.grid.EditorGridPanel(
      {
         id             : confGridJSON.id,
         title          : confGridJSON.title,
         collapsible    : confGridJSON.collapsible,
         region         : confGridJSON.region,
         width          : confGridJSON.width,
         height         : confGridJSON.height,
         stripeRows     : true,
         enableDragDrop : true,
         ddGroup        : 'TreeDD',
         store          : store,
         sm             :  sm,
         cm             : cm,
         trackMouseOver :true,      
         loadMask       : confGridJSON.loadMask,
         viewConfig     :
         {
            forceFit       :false,
            enableRowBody  :false,
            showPreview    :false
         },
         listeners      :listeners, 
         bbar           : bBar,
         tbar           : tBar,
         plugins        : sBar
      });
   } else {
      grid = new Ext.grid.GridPanel(
      {
         id             : confGridJSON.id,
         title          : confGridJSON.title,
         region         : confGridJSON.region,
         collapsible    : confGridJSON.collapsible,
         width          : confGridJSON.width,
         height         : confGridJSON.height,
         stripeRows     : true,
         
         enableDragDrop : true,
         enableColumnHide : false,
         sm             : sm,
         ddGroup        : 'TreeDD',
         store          : store,
         cm             : cm,
         trackMouseOver :true,
       
         loadMask       : confGridJSON.loadMask,
         viewConfig     :
         {
            forceFit       :false,
            enableRowBody  :false,
            showPreview    :false
         },
        
         bbar           : bBar,
         tbar           : tBar,
         plugins        : sBar
      });
   }
   //reload para paginacion
   if(confGridJSON.paginable){
		   store.load({
		       callback:   function(record, options, success) {	 
			   //grdFactura.store.removeAll()	
			  // alert("apaginanado")
		     //   store.reload();
		       },
		       add:false		
		   }); 
   }
   else{
	   store.load({	     
	       add:false		
	   }); 
   }
   //lastOptions = store.lastOptions
   //store.reload();
  // store.on('load', function(){alert("aqui toy load ");} )
  // store.on('beforeload', function(){alert("aqui toy")} );
   return grid;
}