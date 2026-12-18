package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta;

import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.Etiqueta;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.Segmento;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.TiposEtiquetaSegmento;

public class SegmentoNombre extends Segmento {

	public SegmentoNombre() {
		super.setTipoEtiquetaSegmento(TiposEtiquetaSegmento.PNIN);
		
		Etiqueta etiqueta;
		
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("PN");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("00");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("01");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("02");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("03");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("04");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("05");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("06");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("07");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("08");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("09");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("10");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("11");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("12");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("13");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("14");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("15");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("16");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("17");
		super.getEtiquetasList().add(etiqueta);
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("18");
		super.getEtiquetasList().add(etiqueta);
	}
}
