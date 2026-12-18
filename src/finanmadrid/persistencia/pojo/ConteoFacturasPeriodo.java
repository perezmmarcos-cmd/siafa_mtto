package finanmadrid.persistencia.pojo;

import java.io.Serializable;

/**
 * @since 25/01/2018
 * @author MCHAVEZ
 * Conteo de facturas emitidas por periodo
 */

public class ConteoFacturasPeriodo implements Serializable {

	private static final long serialVersionUID = 8104861285192708153L;
	
	private Long conteoEmitidas;
	private Long conteoSinEmitir;
	private Long idPeriodo;
	private String propietario;
	
	public ConteoFacturasPeriodo(){
		super();
	}

	public ConteoFacturasPeriodo(Long conteoEmitidas, Long conteoSinEmitir,
			Long idPeriodo, String propietario) {
		super();
		this.conteoEmitidas = conteoEmitidas;
		this.conteoSinEmitir = conteoSinEmitir;
		this.idPeriodo = idPeriodo;
		this.propietario = propietario;
	}

	public Long getConteoEmitidas() {
		return conteoEmitidas;
	}

	public void setConteoEmitidas(Long conteoEmitidas) {
		this.conteoEmitidas = conteoEmitidas;
	}

	public Long getConteoSinEmitir() {
		return conteoSinEmitir;
	}

	public void setConteoSinEmitir(Long conteoSinEmitir) {
		this.conteoSinEmitir = conteoSinEmitir;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	
}
