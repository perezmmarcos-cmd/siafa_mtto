package finanmadrid.persistencia.pojo.cobros;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;

import org.hibernate.annotations.Immutable;

/**
 * 
 * @author AMARROQUIN
 *
 */
@Entity
@Immutable
public class SqlCobroAplicado implements Serializable {

	private static final long serialVersionUID = -8171707382161721606L;
	
	private SqlCobroAplicadoId id;
	private Long idOper;
	private Long idTipoPenalizacion;
	private Long idTipoAplicacionCobro;	
	private Long idUsuario; 
	private Long reverso;
	private Date fechaCobro;
	private Date fechaAplicacion;
	private Double importeTotal;
	private Double amortizacion;
	private Double interes;
	private Double iva;
	private Double moratorio;
	private Double ivaMora;
	private Double saldoCapNoVencido;
	private Double saldoCapVencido;
	
	public SqlCobroAplicado() {
		super();
	}
	
	public SqlCobroAplicado(SqlCobroAplicadoId id, Long idOper, Long idTipoPenalizacion, Long idTipoAplicacionCobro, Long idUsuario, Long reverso, Date fechaCobro, Date fechaAplicacion, Double importeTotal,
			Double amortizacion, Double interes, Double iva, Double moratorio, Double ivaMora, Double saldoCapNoVencido, Double saldoCapVencido) {
		super();
		this.id = id;
		this.idOper = idOper;
		this.idTipoPenalizacion = idTipoPenalizacion;
		this.idTipoAplicacionCobro = idTipoAplicacionCobro;
		this.idUsuario = idUsuario;
		this.reverso = reverso;
		this.fechaCobro = fechaCobro;
		this.fechaAplicacion = fechaAplicacion;
		this.importeTotal = importeTotal;
		this.amortizacion = amortizacion;
		this.interes = interes;
		this.iva = iva;
		this.moratorio = moratorio;
		this.ivaMora = ivaMora;
		this.saldoCapNoVencido = saldoCapNoVencido;
		this.saldoCapVencido = saldoCapVencido;
	}



	@EmbeddedId	
	public SqlCobroAplicadoId getId() {
		return id;
	}

	public void setId(SqlCobroAplicadoId id) {
		this.id = id;
	}

	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	@Column(name="id_tipo_penalizacion")
	public Long getIdTipoPenalizacion() {
		return idTipoPenalizacion;
	}

	public void setIdTipoPenalizacion(Long idTipoPenalizacion) {
		this.idTipoPenalizacion = idTipoPenalizacion;
	}

	@Column(name="id_tipo_aplicacion_cobro")
	public Long getIdTipoAplicacionCobro() {
		return idTipoAplicacionCobro;
	}

	public void setIdTipoAplicacionCobro(Long idTipoAplicacionCobro) {
		this.idTipoAplicacionCobro = idTipoAplicacionCobro;
	}

	@Column(name="id_usuario")
	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	@Column(name="reverso")
	public Long getReverso() {
		return reverso;
	}

	public void setReverso(Long reverso) {
		this.reverso = reverso;
	}

	@Column(name="fecha_cobro")
	public Date getFechaCobro() {
		return fechaCobro;
	}

	public void setFechaCobro(Date fechaCobro) {
		this.fechaCobro = fechaCobro;
	}

	@Column(name="fecha_aplicacion")
	public Date getFechaAplicacion() {
		return fechaAplicacion;
	}

	public void setFechaAplicacion(Date fechaAplicacion) {
		this.fechaAplicacion = fechaAplicacion;
	}

	@Column(name="importe_total")
	public Double getImporteTotal() {
		return importeTotal;
	}

	public void setImporteTotal(Double importeTotal) {
		this.importeTotal = importeTotal;
	}

	@Column(name="amortizacion")
	public Double getAmortizacion() {
		return amortizacion;
	}

	public void setAmortizacion(Double amortizacion) {
		this.amortizacion = amortizacion;
	}

	@Column(name="interes")
	public Double getInteres() {
		return interes;
	}

	public void setInteres(Double interes) {
		this.interes = interes;
	}

	@Column(name="iva")
	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	@Column(name="moratorio")
	public Double getMoratorio() {
		return moratorio;
	}

	public void setMoratorio(Double moratorio) {
		this.moratorio = moratorio;
	}

	@Column(name="iva_mora")
	public Double getIvaMora() {
		return ivaMora;
	}

	public void setIvaMora(Double ivaMora) {
		this.ivaMora = ivaMora;
	}

	@Column(name="Saldo_Cap_No_Vencido")
	public Double getSaldoCapNoVencido() {
		return saldoCapNoVencido;
	}

	public void setSaldoCapNoVencido(Double saldoCapNoVencido) {
		this.saldoCapNoVencido = saldoCapNoVencido;
	}

	@Column(name="Saldo_Cap_Vencido")
	public Double getSaldoCapVencido() {
		return saldoCapVencido;
	}

	public void setSaldoCapVencido(Double saldoCapVencido) {
		this.saldoCapVencido = saldoCapVencido;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
}
