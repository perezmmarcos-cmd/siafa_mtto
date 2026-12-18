package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class ArchivoPago implements java.io.Serializable {
	private Long idOper;
	private Long idProsOper;
	private String ruta;
	private String archivo;
	
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getRuta() {
		return ruta;
	}
	public void setRuta(String ruta) {
		this.ruta = ruta;
	}
	public String getArchivo() {
		return archivo;
	}
	public void setArchivo(String archivo) {
		this.archivo = archivo;
	}
  
	
}
