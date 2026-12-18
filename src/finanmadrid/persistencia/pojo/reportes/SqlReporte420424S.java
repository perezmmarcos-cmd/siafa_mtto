package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;
/**
 * 
 * @author MCHAVEZ
 * 
 */
public class SqlReporte420424S implements Serializable {

	private static final long serialVersionUID = 3326480216598940174L;
	
	private Long idTipoCartera;
	private Integer saldoSalidas;
	
	
	public SqlReporte420424S() {
		super();
	}


	public SqlReporte420424S(Long idTipoCartera, Integer saldoSalidas) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.saldoSalidas = saldoSalidas;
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


	public Integer getSaldoSalidas() {
		return saldoSalidas;
	}


	public void setSaldoSalidas(Integer saldoSalidas) {
		this.saldoSalidas = saldoSalidas;
	}

}
