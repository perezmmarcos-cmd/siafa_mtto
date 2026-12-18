package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatSectorEmpresa  implements Serializable{
	private Long    idCatSectorEmpresa;
	private String  descripcion;
	private Long    identificadorCnbv;
	
	public FmatfTCatSectorEmpresa() {		
	}
	
	public FmatfTCatSectorEmpresa(Long idCatSectorEmpresa) {		
		this.idCatSectorEmpresa = idCatSectorEmpresa;
	}
	
	public FmatfTCatSectorEmpresa(Long idCatSectorEmpresa, String descripcion,
			Long identificadorCnbv) {		
		this.idCatSectorEmpresa = idCatSectorEmpresa;
		this.descripcion = descripcion;
		this.identificadorCnbv = identificadorCnbv;
	}

	public Long getIdCatSectorEmpresa() {
		return idCatSectorEmpresa;
	}

	public void setIdCatSectorEmpresa(Long idCatSectorEmpresa) {
		this.idCatSectorEmpresa = idCatSectorEmpresa;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Long getIdentificadorCnbv() {
		return identificadorCnbv;
	}

	public void setIdentificadorCnbv(Long identificadorCnbv) {
		this.identificadorCnbv = identificadorCnbv;
	}
	
	
}
