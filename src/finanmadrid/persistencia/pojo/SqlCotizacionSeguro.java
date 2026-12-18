package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

/**
 * Objeto utilizado para la identificacion del tipo de financiamiento, plazo y monto  
 * 
 * @author AMARROQUIN
 *
 */
public class SqlCotizacionSeguro implements Serializable {

	private static final long serialVersionUID = -4129435262965943887L;

	private Long id;
	private Long idFormaPago;
	private Long idPropietarioSeg;
	private Long tipoFinanciamiento;
	private Long tipoSeguro;
	private Date fechaInicioVig;
	private Date fechaFinVig;
	private Double montoAnual;
	private Double montoTotal;
	
	public SqlCotizacionSeguro() {
		super();
	}

	public SqlCotizacionSeguro(Long id) {
		super();
		this.id = id;
	}



	public SqlCotizacionSeguro(Long id, Long idFormaPago, Long idPropietarioSeg, Long tipoFinanciamiento, Long tipoSeguro, Date fechaInicioVig, Date fechaFinVig, Double montoAnual, Double montoTotal) {
		super();
		this.id = id;
		this.idFormaPago = idFormaPago;
		this.idPropietarioSeg = idPropietarioSeg;
		this.tipoFinanciamiento = tipoFinanciamiento;
		this.tipoSeguro = tipoSeguro;
		this.fechaInicioVig = fechaInicioVig;
		this.fechaFinVig = fechaFinVig;
		this.montoAnual = montoAnual;
		this.montoTotal = montoTotal;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getIdFormaPago() {
		return idFormaPago;
	}

	public void setIdFormaPago(Long idFormaPago) {
		this.idFormaPago = idFormaPago;
	}

	public Long getIdPropietarioSeg() {
		return idPropietarioSeg;
	}

	public void setIdPropietarioSeg(Long idPropietarioSeg) {
		this.idPropietarioSeg = idPropietarioSeg;
	}

	public Long getTipoFinanciamiento() {
		return tipoFinanciamiento;
	}

	public void setTipoFinanciamiento(Long tipoFinanciamiento) {
		this.tipoFinanciamiento = tipoFinanciamiento;
	}

	public Long getTipoSeguro() {
		return tipoSeguro;
	}

	public void setTipoSeguro(Long tipoSeguro) {
		this.tipoSeguro = tipoSeguro;
	}

	public Date getFechaInicioVig() {
		return fechaInicioVig;
	}

	public void setFechaInicioVig(Date fechaInicioVig) {
		this.fechaInicioVig = fechaInicioVig;
	}

	public Date getFechaFinVig() {
		return fechaFinVig;
	}

	public void setFechaFinVig(Date fechaFinVig) {
		this.fechaFinVig = fechaFinVig;
	}

	public Double getMontoAnual() {
		return montoAnual;
	}

	public void setMontoAnual(Double montoAnual) {
		this.montoAnual = montoAnual;
	}

	public Double getMontoTotal() {
		return montoTotal;
	}

	public void setMontoTotal(Double montoTotal) {
		this.montoTotal = montoTotal;
	}
	
}
