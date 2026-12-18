
/**
 * muestra un registro que a sido  oculto
 * @param obj
 * @return
 */
function muestra(obj){
	try{
		obj.style.visibility = "visible";
		obj.style.display="block"
	}catch (e){
		alert(e);
	}
}
/**
 * oculta el objeto 
 * @param obj
 * @return
 */
function oculta(obj){
	try{
		obj.style.visibility = "hidden";
		obj.style.display="none"
	}catch (e){
	}
}
/**
 * envia submit a una forma
 * @param action
 * @param numForm
 * @return
 */
function submitForm(action,numForm){	
		document.forms[numForm].action=action;
		document.forms[numForm].submit();	
}
/**
 * envio submit de la forma 0
 * @param action
 * @param numForm
 * @return
 */
function submitForm(action){
		document.forms[0].action=action;
		document.forms[0].submit();	
}
