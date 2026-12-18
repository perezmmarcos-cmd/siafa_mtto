package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlReferenciasPersonalesDato implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long   identificador; 
	private Long   idProsOper;
	private String numero_contrato;
	private String nommbre_completo;
	private String telefono;
	private String domicilio;
	private Long   id_accesorio; 
	public SqlReferenciasPersonalesDato() {
	
	}
	
	public SqlReferenciasPersonalesDato(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	public SqlReferenciasPersonalesDato(Long identificador, Long idProsOper,
			String numeroContrato, String nommbreCompleto, String telefono,
			String domicilio, Long idAccesorio) {
		super();
		this.identificador = identificador;
		this.idProsOper = idProsOper;
		numero_contrato = numeroContrato;
		nommbre_completo = nommbreCompleto;
		this.telefono = telefono;
		this.domicilio = domicilio;
		id_accesorio = idAccesorio;
	}

	public Long getId_accesorio() {
		return id_accesorio;
	}

	public void setId_accesorio(Long idAccesorio) {
		id_accesorio = idAccesorio;
	}

	public Long getIdentificador() {
		return identificador;
	}

	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getNumero_contrato() {
		return numero_contrato;
	}
	public void setNumero_contrato(String numeroContrato) {
		numero_contrato = numeroContrato;
	}
	public String getNommbre_completo() {
		return nommbre_completo;
	}
	public void setNommbre_completo(String nommbreCompleto) {
		nommbre_completo = nommbreCompleto;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getDomicilio() {
		return domicilio;
	}
	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}
		
}
