package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;
/**
 * 
 * @author MCHAVEZ
 * 
 */
public class SqlReporte420424E implements Serializable {


	private static final long serialVersionUID = -472066117116453917L;

	private Long idTipoCartera;
	private Integer saldoEntradas;
	
	
	public SqlReporte420424E() {
		super();
	}


	public SqlReporte420424E(Long idTipoCartera, Integer saldoEntradas) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.saldoEntradas = saldoEntradas;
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


	public Integer getSaldoEntradas() {
		return saldoEntradas;
	}


	public void setSaldoEntradas(Integer saldoEntradas) {
		this.saldoEntradas = saldoEntradas;
	}

}
