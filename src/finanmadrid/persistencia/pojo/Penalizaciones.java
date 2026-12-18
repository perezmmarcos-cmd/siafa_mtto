package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * Penalizaciones entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class Penalizaciones implements java.io.Serializable {

	// Fields

	private Long idPenalizacion;
	private CatTiposPenalizacion catTiposPenalizacion;
	private Operaciones operaciones;
	private Long aux1;
	private Double importe;
	private Double iva;
	private Double importeAnterior;
	private Date fechaVigencia;
	private Long audUsuario;
	private Date audFecha;
	private Long audUsuarioMasivo;
	private Set<CobrosPenalizacion> cobrosPenalizacions = new HashSet<CobrosPenalizacion>(0);
	// Constructors

	
	public Penalizaciones(Long idPenalizacion ) {
		this.idPenalizacion = idPenalizacion;
	}
	
	
	/** default constructor */
	public Penalizaciones() {
	}

	public  Penalizaciones(Long idUsr, Double imp, Double iva, Long recibo) {
		this.setAudFecha(new Date());
		this.setAudUsuario(idUsr);
		this.setImporte(imp);
		this.setIva(iva);
		this.setImporteAnterior(new Double("0"));
		this.setFechaVigencia(new Date());
		this.setAux1(recibo);
	}
	
	/** minimal constructor */
	public Penalizaciones(Long idPenalizacion,
			CatTiposPenalizacion catTiposPenalizacion, Operaciones operaciones,
			Long aux1, Double importe, Double iva, Double importeAnterior,
			Date fechaVigencia) {
		this.idPenalizacion = idPenalizacion;
		this.catTiposPenalizacion = catTiposPenalizacion;
		this.operaciones = operaciones;
		this.aux1 = aux1;
		this.importe = importe;
		this.iva = iva;
		this.importeAnterior = importeAnterior;
		this.fechaVigencia = fechaVigencia;
	}

	/** full constructor */
	public Penalizaciones(Long idPenalizacion,
			CatTiposPenalizacion catTiposPenalizacion, Operaciones operaciones,
			Long aux1, Double importe, Double iva, Double importeAnterior,
			Date fechaVigencia, Long audUsuario, Date audFecha,
			Set<CobrosPenalizacion> cobrosPenalizacions) {
		this.idPenalizacion = idPenalizacion;
		this.catTiposPenalizacion = catTiposPenalizacion;
		this.operaciones = operaciones;
		this.aux1 = aux1;
		this.importe = importe;
		this.iva = iva;
		this.importeAnterior = importeAnterior;
		this.fechaVigencia = fechaVigencia;
		this.audUsuario = audUsuario;
		this.audFecha = audFecha;
		this.cobrosPenalizacions = cobrosPenalizacions;
	}
	
	
	public Penalizaciones(Long idPenalizacion
			, Long idTipoPenalizacion
			, Long idOper
			, Long aux1
			, Double importe
			, Double iva
			, Double importeAnterior
			, Date fechaVigencia) {
		this.idPenalizacion = idPenalizacion;
		this.catTiposPenalizacion = new CatTiposPenalizacion(idTipoPenalizacion);
		this.operaciones = new Operaciones(idOper);
		this.aux1 = aux1;
		this.importe = importe;
		this.iva = iva;
		this.importeAnterior = importeAnterior;
		this.fechaVigencia = fechaVigencia;
	}

	// Property accessors

	public Long getIdPenalizacion() {
		return this.idPenalizacion;
	}

	public void setIdPenalizacion(Long idPenalizacion) {
		this.idPenalizacion = idPenalizacion;
	}

	public CatTiposPenalizacion getCatTiposPenalizacion() {
		return this.catTiposPenalizacion;
	}

	public void setCatTiposPenalizacion(
			CatTiposPenalizacion catTiposPenalizacion) {
		this.catTiposPenalizacion = catTiposPenalizacion;
	}

	public Operaciones getOperaciones() {
		return this.operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public Long getAux1() {
		return this.aux1;
	}

	public void setAux1(Long aux1) {
		this.aux1 = aux1;
	}

	public Double getImporte() {
		return this.importe;
	}

	public void setImporte(Double importe) {
		this.importe = importe;
	}

	public Double getIva() {
		return this.iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	public Double getImporteAnterior() {
		return this.importeAnterior;
	}

	public void setImporteAnterior(Double importeAnterior) {
		this.importeAnterior = importeAnterior;
	}

	public Date getFechaVigencia() {
		return this.fechaVigencia;
	}

	public void setFechaVigencia(Date fechaVigencia) {
		this.fechaVigencia = fechaVigencia;
	}

	public Long getAudUsuario() {
		return this.audUsuario;
	}

	public void setAudUsuario(Long audUsuario) {
		this.audUsuario = audUsuario;
	}

	public Date getAudFecha() {
		return this.audFecha;
	}
	
	public Long getAudUsuarioMasivo() {
		return audUsuarioMasivo;
	}

	public void setAudUsuarioMasivo(Long audUsuarioMasivo) {
		this.audUsuarioMasivo = audUsuarioMasivo;
	}

	public void setAudFecha(Date audFecha) {
		this.audFecha = audFecha;
	}

	public Set<CobrosPenalizacion> getCobrosPenalizacions() {
		return this.cobrosPenalizacions;
	}

	public void setCobrosPenalizacions(Set<CobrosPenalizacion> cobrosPenalizacions) {
		this.cobrosPenalizacions = cobrosPenalizacions;
	}

}