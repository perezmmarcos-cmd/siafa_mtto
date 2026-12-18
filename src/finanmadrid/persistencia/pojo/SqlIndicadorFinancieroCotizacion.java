/**
 * 
 */
package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("serial")
public class SqlIndicadorFinancieroCotizacion implements Serializable {

	
	private Long idCotizacion;
	private Long idIndicador;
	private String indicador;
	private Double valor;
	private Date fechaCotizacion;
	private String usuario;
	
	public SqlIndicadorFinancieroCotizacion() {
		super();
	}

	public SqlIndicadorFinancieroCotizacion(Long idCotizacion, Long idIndicador, String indicador, Double valor, Date fechaCotizacion, String usuario) {
		super();
		this.idCotizacion = idCotizacion;
		this.idIndicador = idIndicador;
		this.indicador = indicador;
		this.valor = valor;
		this.fechaCotizacion = fechaCotizacion;
		this.usuario = usuario;
	}
	public SqlIndicadorFinancieroCotizacion(Integer idCotizacion, Long idIndicador, String indicador, Double valor, Date fechaCotizacion, String usuario) {
		super();
		this.idCotizacion = idCotizacion.longValue();
		this.idIndicador = idIndicador;
		this.indicador = indicador;
		this.valor = valor;
		this.fechaCotizacion = fechaCotizacion;
		this.usuario = usuario;
	}
	
	public SqlIndicadorFinancieroCotizacion(Long idCotizacion, Integer idIndicador, String indicador, Double valor, Date fechaCotizacion, String usuario) {
		super();
		this.idCotizacion = idCotizacion;
		this.idIndicador = idIndicador.longValue();
		this.indicador = indicador;
		this.valor = valor;
		this.fechaCotizacion = fechaCotizacion;
		this.usuario = usuario;
	}
	public SqlIndicadorFinancieroCotizacion(Integer idCotizacion, Integer idIndicador, String indicador, Double valor, Date fechaCotizacion, String usuario) {
		super();
		this.idCotizacion = idCotizacion.longValue();
		this.idIndicador = idIndicador.longValue();
		this.indicador = indicador;
		this.valor = valor;
		this.fechaCotizacion = fechaCotizacion;
		this.usuario = usuario;
	}

	public Long getIdCotizacion() {
		return idCotizacion;
	}

	public void setIdCotizacion(Long idCotizacion) {
		this.idCotizacion = idCotizacion;
	}

	public Long getIdIndicador() {
		return idIndicador;
	}

	public void setIdIndicador(Long idIndicador) {
		this.idIndicador = idIndicador;
	}

	public String getIndicador() {
		return indicador;
	}

	public void setIndicador(String indicador) {
		this.indicador = indicador;
	}

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}

	public Date getFechaCotizacion() {
		return fechaCotizacion;
	}

	public void setFechaCotizacion(Date fechaCotizacion) {
		this.fechaCotizacion = fechaCotizacion;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	
}
