package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta;

import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.Etiqueta;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.Segmento;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.TiposEtiquetaSegmento;

public class SegmentoEncabezado extends Segmento {

	public SegmentoEncabezado(String usuario, String password) {
		
		
		//"ZM24251001"
		//"QDysHLpJ"
		
		super.setTipoEtiquetaSegmento(TiposEtiquetaSegmento.INTLIN);
		
		Etiqueta etiqueta;
		
		etiqueta= new Etiqueta("1", "Etiqueta del segmento", Etiqueta.TIPO_ALFA,Etiqueta.FORMATO_FIJO, "4","INTL",1);
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta("5", "Versión", Etiqueta.TIPO_ALFANUMERICO,Etiqueta.FORMATO_FIJO, "2","11",2);
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta("7", "Número de referencia del operador", Etiqueta.TIPO_ALFANUMERICO, Etiqueta.FORMATO_FIJO, "25","                         ",3);
		super.getEtiquetasList().add(etiqueta);
		
//		etiqueta= new Etiqueta("32", "Producto requerido", Etiqueta.TIPO_NUMERICO, Etiqueta.FORMATO_FIJO, "3","001",4);
		//se cambia a 007 para recuperar el BCSCORE
		etiqueta= new Etiqueta("32", "Producto requerido", Etiqueta.TIPO_NUMERICO, Etiqueta.FORMATO_FIJO, "3","007",4);
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta("35", "Clave de país", Etiqueta.TIPO_ALFA, Etiqueta.FORMATO_FIJO, "2","MX",5);
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta("37", "Identificador de buró", Etiqueta.TIPO_NUMERICO, Etiqueta.FORMATO_FIJO, "4","0000",6);
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta("41", "Clave de usuario", Etiqueta.TIPO_ALFANUMERICO, Etiqueta.FORMATO_FIJO, "10", usuario,7);
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta("51", "Contraseña de acceso", Etiqueta.TIPO_ALFANUMERICO, Etiqueta.FORMATO_FIJO, "8", password,8);
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta("59", "Indicador de tipo de consulta", Etiqueta.TIPO_ALFA, Etiqueta.FORMATO_FIJO, "1","I",9);
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta("60", "Tipo de contrato", Etiqueta.TIPO_ALFA, Etiqueta.FORMATO_FIJO, "2","AU",10);
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta("62", "Clave de unidad monetaria", Etiqueta.TIPO_ALFA, Etiqueta.FORMATO_FIJO, "2","MX",11);
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta("64", "Importe del contrato", Etiqueta.TIPO_NUMERICO, Etiqueta.FORMATO_FIJO, "9","000000000",12);
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta("73", "Idioma", Etiqueta.TIPO_ALFA, Etiqueta.FORMATO_FIJO, "2","SP",13);
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta("75", "Tipo de salida", Etiqueta.TIPO_NUMERICO, Etiqueta.FORMATO_FIJO, "2","01",14);
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta("77", "Tamaño del bloque", Etiqueta.TIPO_ALFA, Etiqueta.FORMATO_FIJO, "1","S",15);
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta("78", "Identificacion de la impresora", Etiqueta.TIPO_ALFANUMERICO, Etiqueta.FORMATO_FIJO, "4","    ",16);
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta("82", "Uso futuro", Etiqueta.TIPO_NUMERICO, Etiqueta.FORMATO_FIJO, "7","0000000",17);
		super.getEtiquetasList().add(etiqueta);

	}

}
