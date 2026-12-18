package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;

public class SqlReporte0419_1Id implements Serializable {

	/**
	 * 
	 * @author MCHAVEZ
	 * 
	 */
	private static final long serialVersionUID = 529271109251136685L;

	private Long idTipoCartera;
	private String diferencia;
	
	
	public SqlReporte0419_1Id() {
		super();
	}


	public SqlReporte0419_1Id(Long idTipoCartera, String diferencia) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.diferencia = diferencia;
	}

	public String getTipoCartera() {
		String etiqueta = "";
		
		TipoCartera tipoCartera = TipoCartera.getById(this.idTipoCartera);
		if (tipoCartera != null) {
			etiqueta = tipoCartera.name();
		}
		
		return etiqueta;
	}

	public Long getIdTipoCartera() {
		return idTipoCartera;
	}

	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	public String getDiferencia() {
		return diferencia;
	}

	public void setDiferencia(String diferencia) {
		this.diferencia = diferencia;
	}

}
