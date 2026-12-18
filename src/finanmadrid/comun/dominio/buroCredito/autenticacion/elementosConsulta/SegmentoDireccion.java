package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta;

import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.Etiqueta;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.Segmento;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementos.TiposEtiquetaSegmento;

public class SegmentoDireccion extends Segmento{
	
	public SegmentoDireccion(){
		super.setTipoEtiquetaSegmento(TiposEtiquetaSegmento.PAIN);
		
		Etiqueta etiqueta;
		
		etiqueta= new Etiqueta();
		etiqueta.setEtiquetaCampo("PA");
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
		etiqueta.setEtiquetaCampo("13");
		super.getEtiquetasList().add(etiqueta);
	}
}
