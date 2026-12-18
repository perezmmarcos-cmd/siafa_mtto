package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;

import org.hibernate.annotations.Immutable;

@Entity
@Immutable
public class SqlSeguimientoCobranza implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private SqlSeguimientoCobranzaId id; 
	
	private String numeroContrato;
	private Long idProsOper;
	private BigDecimal saldosImpagados;
	private BigDecimal recibosImpagados;
	private Long numReciboRia;
	
	private Long idPersona;
	private String nombre;
	private String paterno;
	private String materno;
	private String rfc;
	private Long tp;
	
	private Date nextGestion;
	private Date lastGestion;
	private Date fechaMovto;
	
	private Integer idCartera;
	private String nombreCartera;
	
	private Integer idEmpresaCartera;
	private String nombreEmpresaCartera;

	private Integer idCobrador;
	private Integer idUsuarioCobrador;
	private String usuarioCobrador;
	
	
	
	public SqlSeguimientoCobranza() {
		super();
	}

	public SqlSeguimientoCobranza(SqlSeguimientoCobranzaId id) {
		super();
		this.id = id;
	}

	public SqlSeguimientoCobranza(SqlSeguimientoCobranzaId id,
			String numeroContrato, Long idProsOper, BigDecimal saldosImpagados,
			BigDecimal recibosImpagados, Long numReciboRia, Long idPersona,
			String nombre, String paterno, String materno, String rfc, Long tp,
			Date nextGestion, Date lastGestion, Date fechaMovto,
			Integer idEmpresaCartera, String nombreEmpresaCartera,
			Integer idCobrador, Integer idUsuarioCobrador,
			String usuarioCobrador) {
		super();
		this.id = id;
		this.numeroContrato = numeroContrato;
		this.idProsOper = idProsOper;
		this.saldosImpagados = saldosImpagados;
		this.recibosImpagados = recibosImpagados;
		this.numReciboRia = numReciboRia;
		this.idPersona = idPersona;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.rfc = rfc;
		this.tp = tp;
		this.nextGestion = nextGestion;
		this.lastGestion = lastGestion;
		this.fechaMovto = fechaMovto;
		this.idEmpresaCartera = idEmpresaCartera;
		this.nombreEmpresaCartera = nombreEmpresaCartera;
		this.idCobrador = idCobrador;
		this.idUsuarioCobrador = idUsuarioCobrador;
		this.usuarioCobrador = usuarioCobrador;
	}

	@EmbeddedId	
	public SqlSeguimientoCobranzaId getId() {
		return id;
	}

	public void setId(SqlSeguimientoCobranzaId id) {
		this.id = id;
	}


	@Column(name="numero_contrato")
	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	@Column(name="id_pros_oper")
	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	@Column(name="saldos_impagados")
	public BigDecimal getSaldosImpagados() {
		return saldosImpagados;
	}

	public void setSaldosImpagados(BigDecimal saldosImpagados) {
		this.saldosImpagados = saldosImpagados;
	}

	@Column(name="recibos_impagados")
	public BigDecimal getRecibosImpagados() {
		return recibosImpagados;
	}

	public void setRecibosImpagados(BigDecimal recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}

	@Column(name="num_recibo_ria")
	public Long getNumReciboRia() {
		return numReciboRia;
	}

	public void setNumReciboRia(Long numReciboRia) {
		this.numReciboRia = numReciboRia;
	}

	@Column(name="id_persona")
	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	@Column(name="nombre")
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Column(name="paterno")
	public String getPaterno() {
		return paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	@Column(name="materno")
	public String getMaterno() {
		return materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	@Column(name="rfc")
	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	@Column(name="tp")
	public Long getTp() {
		return tp;
	}

	public void setTp(Long tp) {
		this.tp = tp;
	}

	@Column(name="next_gestion")
	public Date getNextGestion() {
		return nextGestion;
	}

	public void setNextGestion(Date nextGestion) {
		this.nextGestion = nextGestion;
	}

	@Column(name="last_gestion")
	public Date getLastGestion() {
		return lastGestion;
	}

	public void setLastGestion(Date lastGestion) {
		this.lastGestion = lastGestion;
	}

	@Column(name="fecha_movto")
	public Date getFechaMovto() {
		return fechaMovto;
	}

	public void setFechaMovto(Date fechaMovto) {
		this.fechaMovto = fechaMovto;
	}

	@Column(name="id_cartera")
	public Integer getIdCartera() {
		return idCartera;
	}

	public void setIdCartera(Integer idCartera) {
		this.idCartera = idCartera;
	}

	@Column(name="nombre_cartera")
	public String getNombreCartera() {
		return nombreCartera;
	}

	public void setNombreCartera(String nombreCartera) {
		this.nombreCartera = nombreCartera;
	}

	@Column(name="id_empresa_cartera")
	public Integer getIdEmpresaCartera() {
		return idEmpresaCartera;
	}

	public void setIdEmpresaCartera(Integer idEmpresaCartera) {
		this.idEmpresaCartera = idEmpresaCartera;
	}

	@Column(name="nombre_empresa_cartera")
	public String getNombreEmpresaCartera() {
		return nombreEmpresaCartera;
	}

	public void setNombreEmpresaCartera(String nombreEmpresaCartera) {
		this.nombreEmpresaCartera = nombreEmpresaCartera;
	}

	@Column(name="id_cobrador")
	public Integer getIdCobrador() {
		return idCobrador;
	}

	public void setIdCobrador(Integer idCobrador) {
		this.idCobrador = idCobrador;
	}

	@Column(name="id_usuario_cobrador")
	public Integer getIdUsuarioCobrador() {
		return idUsuarioCobrador;
	}

	public void setIdUsuarioCobrador(Integer idUsuarioCobrador) {
		this.idUsuarioCobrador = idUsuarioCobrador;
	}

	@Column(name="usuario_cobrador")
	public String getUsuarioCobrador() {
		return usuarioCobrador;
	}

	public void setUsuarioCobrador(String usuarioCobrador) {
		this.usuarioCobrador = usuarioCobrador;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
