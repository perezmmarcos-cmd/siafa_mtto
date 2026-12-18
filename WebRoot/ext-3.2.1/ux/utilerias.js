/* ----------------------------------------------------------------------
 *
 *	
 *	Diseño			
 *	y Construccion:	JESUSECHN
 *	Diciembre 2009
 * ---------------------------------------------------------------------*/

/* 1 - 09 - 2009
 * Devuelve un string que es la cadena JSON que representa todos los registros de un store de EXTJS que recibe.
 */
function convertirJSON(store)
{
	var json = '[';
	var campos = store.fields;
	var registro;
	var campo;
	var i;
	var j;
	var valor;
	var cadena; 
	for(j=0;j<store.getCount();j++)
	{
		if(j>0)
			json += ',';
		registro = store.getAt(j);
		cadena = '{';
		for(i=0;i<campos.length;i++)
		{
			if(i>0)
				cadena += ',';
			campo= campos[i];
			valor = registro.get(campo);
			cadena += '"'+ campo + '":"' + valor + '"';
		}
		cadena += '}';
		json += cadena;
	}
	json += ']';
	return json;
}

/**
 * Para la POP-UP, cuando se pasen parametros por URL
 * @param {Object} store
 * @param {Object} record
 * @return {TypeName} 
 */
function convertirJSONSelectURL(store,record){
	 
	var json = '[';
	var campos = store.fields ;
	var registro;
	var campo;
	var i;
	var j;
	var valor;
	var cadena;
	var registros = record;
		for(j=0;j<registros.length;j++){
			if(j>0)
				json += ",";
			registro = registros[j];
			cadena = "{";
			for(i=0;i<campos.length;i++)
			{			
				if(i>0)
					cadena += ",";
				campo= campos.get(i).name;
				valor = registro.get(campo);
				cadena +=  campo + ":'" + valor + "'";
			}
			cadena += "}";
			json += cadena;
		}
	json += ']';
	return json;
}

/**
 * 
 * @param {Object} store
 * @param {Object} record
 * @return {TypeName} 
 */
function convertirJSONSelect(store,record){
	 
	var json = '[';
	var campos = store.fields ;
	var registro;
	var campo;
	var i;
	var j;
	var valor;
	var cadena;
	var registros = record;
		for(j=0;j<registros.length;j++){
			if(j>0)
				json += ',';
			registro = registros[j];
			cadena = '{';
			for(i=0;i<campos.length;i++)
			{			
				if(i>0)
					cadena += ',';
				campo= campos.get(i).name;
				valor = registro.get(campo);
				cadena += '"'+ campo + '":"' + valor + '"';
			}
			cadena += '}';
			json += cadena;
		}
	json += ']';
	return json;
}

/**
 * 
 * @param {Object} store
 * @param {Object} record
 * @param {Object} condCampo
 * @return {TypeName} 
 */
function convertirJSONSelectWithNull(store,record,condCampo){
	 
	var json = '[';
	var campos = store.fields ;
	var registro;
	var campo;
	var i;
	var j;
	var k=0;
	var valor;
	var cadena;
	var registros = record;
		for(j=0;j<registros.length;j++){
			registro = registros[j];			
			if(registro.get(condCampo)!=null&&registro.get(condCampo)!=""&&registro.get(condCampo)!=" "){
				if(k>0)
					json += ',';
				
				cadena = '{';
				for(i=0;i<campos.length;i++)
				{			
					if(i>0)
						cadena += ',';
					campo= campos.get(i).name;
					valor = registro.get(campo);
					cadena += '"'+ campo + '":"' + valor + '"';
				}
				cadena += '}';
				json += cadena;
				k++;
			}
		}
	json += ']';
	
	return json;
}


/**
 * 
 * @param {Object} store
 * @param {Object} record
 * @param {Object} condCampo
 * @return {TypeName} 
 */
function convertirJSONSelect2Campos(store,record,condCampo,condCampo2,campo2){
	 
	var json = '[';
	var campos = store.fields ;
	var registro;
	var campo;
	var i;
	var j;
	var k=0;
	var valor;
	var cadena;
	var registros = record;
		for(j=0;j<registros.length;j++){
			registro = registros[j];			
			if(registro.get(condCampo)!=null&&registro.get(condCampo)!=""&&registro.get(condCampo)!=" "){
				if(registro.get(campo2)==condCampo2){
						if(k>0)
							json += ',';
						
						cadena = '{';
						for(i=0;i<campos.length;i++)
						{			
							if(i>0)
								cadena += ',';
							campo= campos.get(i).name;
							valor = registro.get(campo);
							cadena += '"'+ campo + '":"' + valor + '"';
						}
						cadena += '}';
						json += cadena;
						k++;
				}
			}
		}
	json += ']';
	
	return json;
}
/*  2 - 9 - 2009
 * Función que regresa una cadena que representa a los registros seleccionados actualmente en un grid de EXTJS recibido,
 * la cadena solo regresa el valor de un atributo por registro, el atributo puede ser cualquiera del registro y se especifica
 * en el atributo recibido 'campo', los valores recibidos son separados por el cáracter ','.  
 */
/**
 * 
 * @param {Object} grid
 * @param {Object} campo
 * @return {TypeName} 
 */
function obtenerStringRegsSeleccionados(grid, campo)
{
	var regsSeleccionados = grid.getSelectionModel().getSelections();
	var cadena = '';
	for(var i=0;i<regsSeleccionados.length;i++)
	{
		if(i>0)
			cadena += ',';
		cadena += regsSeleccionados[i].get(campo);
	}
	return cadena;
}


/* 10 - 10 2009
convertir fecha a formato Año-Mes-Dia
función que recibe una fecha con el formato "D-M-A" Y DEVUELVE UNA CADENA QUE REPRESENTA UNA FECHA CON EL 
formato 'A-M-D'
*/
/**
 * 
 * @param {Object} fecha
 * @param {Object} split
 * @param {Object} split2
 * @return {TypeName} 
 */
function fechaAAMD(fecha, split, split2){
	var arr = fecha.split(split); 
	var fechaAMD = arr[2] + split2 + arr[1] + split2 + arr[0];
	return fechaAMD;	
}
