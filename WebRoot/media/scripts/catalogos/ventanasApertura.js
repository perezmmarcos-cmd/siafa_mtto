
function generateWin(win, panel, ancho, alto){
    return new Ext.Window({
applyTo     : win,
layout      : 'fit',
width       : ancho,
x			: 200,
y			: 200,
height      : alto,
closeAction :'hide',
plain       : true,
modal       : true,
resizable   : true,
 items: new Ext.TabPanel({
        applyTo: panel,
        autoTabs:true,
        activeTab:0,
        deferredRender:false,
        border:false
    })
                                     
});
}