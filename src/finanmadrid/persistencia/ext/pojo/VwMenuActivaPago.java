package finanmadrid.persistencia.ext.pojo;

import finanmadrid.persistencia.pojo.VwMenuActiva;
public class VwMenuActivaPago extends VwMenuActiva{

	private String ruta;
	private String archivo;
	public String getRuta() {
		return ruta;
	}
	public void setRuta(String ruta) {
		this.ruta = ruta;
	}
	public String getArchivo() {
		return archivo;
	}
	public void setArchivo(String archvio) {
		this.archivo = archvio;
	}
	
	
}
