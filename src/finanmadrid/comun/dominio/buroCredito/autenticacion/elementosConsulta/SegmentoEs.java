package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta;

import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.Etiqueta;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.Segmento;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.TiposEtiquetaSegmento;

public class SegmentoEs extends Segmento {

	public SegmentoEs() {
		super.setTipoEtiquetaSegmento(TiposEtiquetaSegmento.ESIN);

		Etiqueta etiqueta;
		
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("1");
		super.getEtiquetasList().add(etiqueta);
		
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("10");
		super.getEtiquetasList().add(etiqueta);
	}

}
