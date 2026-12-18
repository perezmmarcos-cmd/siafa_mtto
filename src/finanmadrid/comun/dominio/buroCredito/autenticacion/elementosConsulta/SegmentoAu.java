package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta;

import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.Etiqueta;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.Segmento;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.TiposEtiquetaSegmento;

public class SegmentoAu extends Segmento {

	public SegmentoAu() {
		super.setTipoEtiquetaSegmento(TiposEtiquetaSegmento.AUIN);

		Etiqueta etiqueta;

		etiqueta = new Etiqueta("AU", "Tipo de reporte", Etiqueta.TIPO_ALFA,
				Etiqueta.FORMATO_FIJO, "3", "RCN", 1);
		super.getEtiquetasList().add(etiqueta);

		etiqueta = new Etiqueta("00", "Tipo de salida", Etiqueta.TIPO_NUMERICO,
				Etiqueta.FORMATO_FIJO, "1", "1", 2);
		super.getEtiquetasList().add(etiqueta);

		etiqueta = new Etiqueta("01", "Referencia del operador",
				Etiqueta.TIPO_ALFANUMERICO, Etiqueta.FORMATO_FIJO, "25",
				"                         ", 3);
		super.getEtiquetasList().add(etiqueta);

		etiqueta = new Etiqueta();
		etiqueta.setEtiquetaCampo("02");
		super.getEtiquetasList().add(etiqueta);

		etiqueta = new Etiqueta();
		etiqueta.setEtiquetaCampo("04");
		super.getEtiquetasList().add(etiqueta);

		etiqueta = new Etiqueta();
		etiqueta.setEtiquetaCampo("07");
		super.getEtiquetasList().add(etiqueta);

		etiqueta = new Etiqueta();
		etiqueta.setEtiquetaCampo("11");
		super.getEtiquetasList().add(etiqueta);
	}

}
