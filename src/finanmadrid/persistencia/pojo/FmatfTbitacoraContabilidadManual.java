package finanmadrid.persistencia.pojo;

import java.util.Date;


public class FmatfTbitacoraContabilidadManual implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	private Long idContabilidadManual;
	private Long idContable;
	private Double importe;
	private String naturaleza;
	private Long idOper;
	private Long idCuenta;
	private Long referencia;
	private Long numeroRecibo;
	private Long idTransaccion;
	private Long idTipoReferencia;
	private Long reverso;
	private Long idContabilidad;
	private Long idSubidentificador;
	private String tipoBitacora;
	private Date fecha;
	private CatUsuarios catUsuarios;

	public FmatfTbitacoraContabilidadManual() {
		super();
	}
	

	

	public FmatfTbitacoraContabilidadManual(Long idContabilidadManual,
			Long idContable, Double importe, String naturaleza, Long idOper,
			Long idCuenta, Long referencia, Long numeroRecibo,
			Long idTransaccion, Long idTipoReferencia, Long reverso,
			Long idContabilidad, Long idSubidentificador, String tipoBitacora,
			Date fecha, CatUsuarios catUsuarios) {
		super();
		this.idContabilidadManual = idContabilidadManual;
		this.idContable = idContable;
		this.importe = importe;
		this.naturaleza = naturaleza;
		this.idOper = idOper;
		this.idCuenta = idCuenta;
		this.referencia = referencia;
		this.numeroRecibo = numeroRecibo;
		this.idTransaccion = idTransaccion;
		this.idTipoReferencia = idTipoReferencia;
		this.reverso = reverso;
		this.idContabilidad = idContabilidad;
		this.idSubidentificador = idSubidentificador;
		this.tipoBitacora = tipoBitacora;
		this.fecha = fecha;
		this.catUsuarios = catUsuarios;
	}




	public Long getIdContabilidadManual() {
		return idContabilidadManual;
	}

	public void setIdContabilidadManual(Long idContabilidadManual) {
		this.idContabilidadManual = idContabilidadManual;
	}

	public Long getIdContable() {
		return idContable;
	}

	public void setIdContable(Long idContable) {
		this.idContable = idContable;
	}

	public Double getImporte() {
		return importe;
	}

	public void setImporte(Double importe) {
		this.importe = importe;
	}

	public String getNaturaleza() {
		return naturaleza;
	}

	public void setNaturaleza(String naturaleza) {
		this.naturaleza = naturaleza;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdCuenta() {
		return idCuenta;
	}

	public void setIdCuenta(Long idCuenta) {
		this.idCuenta = idCuenta;
	}

	public Long getReferencia() {
		return referencia;
	}

	public void setReferencia(Long referencia) {
		this.referencia = referencia;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Long getIdTransaccion() {
		return idTransaccion;
	}

	public void setIdTransaccion(Long idTransaccion) {
		this.idTransaccion = idTransaccion;
	}

	public Long getIdTipoReferencia() {
		return idTipoReferencia;
	}

	public void setIdTipoReferencia(Long idTipoReferencia) {
		this.idTipoReferencia = idTipoReferencia;
	}

	public Long getReverso() {
		return reverso;
	}

	public void setReverso(Long reverso) {
		this.reverso = reverso;
	}

	public Long getIdContabilidad() {
		return idContabilidad;
	}

	public void setIdContabilidad(Long idContabilidad) {
		this.idContabilidad = idContabilidad;
	}

	public Long getIdSubidentificador() {
		return idSubidentificador;
	}

	public void setIdSubidentificador(Long idSubidentificador) {
		this.idSubidentificador = idSubidentificador;
	}

	public String getTipoBitacora() {
		return tipoBitacora;
	}

	public void setTipoBitacora(String tipoBitacora) {
		this.tipoBitacora = tipoBitacora;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}
	
}