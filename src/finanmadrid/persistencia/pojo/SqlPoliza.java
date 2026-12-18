package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

/**
 * Objeto utilizado para la identificacion del tipo de financiamiento, plazo y monto  
 * 
 * @author AMARROQUIN
 *
 */
public class SqlPoliza implements Serializable {

	private static final long serialVersionUID = -4129435262965943887L;

	private Long idOper;
	private Long idCotizacionSeguro;
	private Long idTipoBroker;
	private Long idTipoSeguro;
	private Long idAseguradora;
	
	private String poliza;
	private String urlEmision;	
	private Date fechaInicioVig;
	private Date fechaFinVig;
	private Date fechaAplicacion;
	private Long folioCancelacionPoliza;
	
	public SqlPoliza() {
		super();
	}

	public SqlPoliza(Long idOper, Long idCotizacionSeguro, Long idTipoBroker, Long idTipoSeguro, Long idAseguradora, String poliza, String urlEmision, Date fechaInicioVig, Date fechaFinVig,
			Date fechaAplicacion, Long folioCancelacionPoliza) {
		super();
		this.idOper = idOper;
		this.idCotizacionSeguro = idCotizacionSeguro;
		this.idTipoBroker = idTipoBroker;
		this.idTipoSeguro = idTipoSeguro;
		this.idAseguradora = idAseguradora;
		this.poliza = poliza;
		this.urlEmision = urlEmision;
		this.fechaInicioVig = fechaInicioVig;
		this.fechaFinVig = fechaFinVig;
		this.fechaAplicacion = fechaAplicacion;
		this.folioCancelacionPoliza = folioCancelacionPoliza;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdCotizacionSeguro() {
		return idCotizacionSeguro;
	}

	public void setIdCotizacionSeguro(Long idCotizacionSeguro) {
		this.idCotizacionSeguro = idCotizacionSeguro;
	}

	public Long getIdTipoBroker() {
		return idTipoBroker;
	}

	public void setIdTipoBroker(Long idTipoBroker) {
		this.idTipoBroker = idTipoBroker;
	}

	public Long getIdTipoSeguro() {
		return idTipoSeguro;
	}

	public void setIdTipoSeguro(Long idTipoSeguro) {
		this.idTipoSeguro = idTipoSeguro;
	}

	public Long getIdAseguradora() {
		return idAseguradora;
	}

	public void setIdAseguradora(Long idAseguradora) {
		this.idAseguradora = idAseguradora;
	}

	public String getPoliza() {
		return poliza;
	}

	public void setPoliza(String poliza) {
		this.poliza = poliza;
	}

	public String getUrlEmision() {
		return urlEmision;
	}

	public void setUrlEmision(String urlEmision) {
		this.urlEmision = urlEmision;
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

	public Date getFechaAplicacion() {
		return fechaAplicacion;
	}

	public void setFechaAplicacion(Date fechaAplicacion) {
		this.fechaAplicacion = fechaAplicacion;
	}

	public Long getFolioCancelacionPoliza() {
		return folioCancelacionPoliza;
	}

	public void setFolioCancelacionPoliza(Long folioCancelacionPoliza) {
		this.folioCancelacionPoliza = folioCancelacionPoliza;
	}

}