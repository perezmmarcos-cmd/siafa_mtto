package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.fmm.archivos.batch.ObjetoLoteable;

import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatAseguradoras;

/**
 * Operaciones entity. @author MyEclipse Persistence Tools
 */
public class Operaciones implements java.io.Serializable, GuiableOperacion, ObjetoLoteable {

	private static final long serialVersionUID = 6995150226718225244L;
	
	private Long idOper;
	private ProspectoOperaciones prospectoOperaciones;
	private FmatfTCatPropietario fmatfTCatPropietario;
	private FmatfTCatEstatusCartera fmatfTCatEstatusCartera;
	private CatTiposReneg catTiposReneg;
	private FmatfTCatValidaExpediente fmatfTCatValidaExpediente;
	
	private String numeroContrato;
	private String poliza;
	private String referenciaUnica;
	private Date fechaFirma;
	private Date fechaPago;
	private Date fechaActivacion;
	private Double mensualidad;
	private Double comisionCedida;
	private FmatfTCatTiposCartera fmatfTCatTiposCartera;
	private FmatfTCatControlExpediente fmatfTCatControlExpediente;
	private Date fechaVencimientoPoliza;
	private FmatfTCatAseguradoras fmatfTCatAseguradoras;
	private String identificadorCnbv;
	private Long consecutivoCnbv;
	private Long folioCancelacionPoliza;
	
	private Set<Penalizaciones> penalizacioneses = new HashSet<Penalizaciones>(0);
	private Set<SeguimientosVehiculo> seguimientosVehiculos = new HashSet<SeguimientosVehiculo>(0);
	private Set<AsientosContables> asientosContableses = new HashSet<AsientosContables>(0);
	private Set fmatfTDetFacturas = new HashSet(0);
	private Set<DetalleCartera> detalleCarteras = new HashSet<DetalleCartera>(0);
	private Set<CambiosStatus> cambiosStatuses = new HashSet<CambiosStatus>(0);
	private Set<RelComisionistaOperaciones> relComisionistaOperacioneses = new HashSet<RelComisionistaOperaciones>(0);
	private Set<FmatfTEstadoCuenta> fmatfTEstadoCuentas = new HashSet<FmatfTEstadoCuenta>(0);
	private Set<Amortizaciones> amortizacioneses = new HashSet<Amortizaciones>(0);

	// Constructors

	/** default constructor */
	public Operaciones() {
	}

	/** minimisimal constructor */
	public Operaciones(Long idOper) {
		this.idOper = idOper;
	}
	
	/** minimal constructor */
	public Operaciones(Long idOper, ProspectoOperaciones prospectoOperaciones, FmatfTCatPropietario fmatfTCatPropietario, String numeroContrato) {
		this.idOper = idOper;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fmatfTCatPropietario = fmatfTCatPropietario;
		this.numeroContrato = numeroContrato;
	}

	/** full constructor */
	public Operaciones(Long idOper, ProspectoOperaciones prospectoOperaciones, FmatfTCatPropietario fmatfTCatPropietario, String numeroContrato, String poliza, String referenciaUnica, Date fechaFirma, Date fechaPago, Date fechaActivacion, Double mensualidad, Double comisionCedida,
			Set<Penalizaciones> penalizacioneses, Set<SeguimientosVehiculo> seguimientosVehiculos, Set<AsientosContables> asientosContableses, Set fmatfTDetFacturas, Set<DetalleCartera> detalleCarteras, Set<CambiosStatus> cambiosStatuses, Set<RelComisionistaOperaciones> relComisionistaOperacioneses, Set<FmatfTEstadoCuenta> fmatfTEstadoCuentas, Set<Amortizaciones> amortizacioneses) {
		this.idOper = idOper;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fmatfTCatPropietario = fmatfTCatPropietario;
		this.numeroContrato = numeroContrato;
		this.poliza = poliza;
		this.referenciaUnica = referenciaUnica;
		this.fechaFirma = fechaFirma;
		this.fechaPago = fechaPago;
		this.fechaActivacion = fechaActivacion;
		this.mensualidad = mensualidad;
		this.comisionCedida = comisionCedida;
		this.penalizacioneses = penalizacioneses;
		this.seguimientosVehiculos = seguimientosVehiculos;
		this.asientosContableses = asientosContableses;
		this.fmatfTDetFacturas = fmatfTDetFacturas;
		this.detalleCarteras = detalleCarteras;
		this.cambiosStatuses = cambiosStatuses;
		this.relComisionistaOperacioneses = relComisionistaOperacioneses;
		this.fmatfTEstadoCuentas = fmatfTEstadoCuentas;
		this.amortizacioneses = amortizacioneses;
	}
	
	

	// Property accessors

	public Operaciones(Long idOper, ProspectoOperaciones prospectoOperaciones, FmatfTCatPropietario fmatfTCatPropietario, FmatfTCatEstatusCartera fmatfTCatEstatusCartera, CatTiposReneg catTiposReneg,
			String numeroContrato, String poliza, String referenciaUnica, Date fechaFirma, Date fechaPago, Date fechaActivacion, Double mensualidad, Double comisionCedida,
			FmatfTCatTiposCartera fmatfTCatTiposCartera, FmatfTCatControlExpediente fmatfTCatControlExpediente, Date fechaVencimientoPoliza, FmatfTCatAseguradoras fmatfTCatAseguradoras, String identificadorCnbv,
			Long consecutivoCnbv, Set<Penalizaciones> penalizacioneses, Set<SeguimientosVehiculo> seguimientosVehiculos, Set<AsientosContables> asientosContableses, Set fmatfTDetFacturas,
			Set<DetalleCartera> detalleCarteras, Set<CambiosStatus> cambiosStatuses, Set<RelComisionistaOperaciones> relComisionistaOperacioneses, Set<FmatfTEstadoCuenta> fmatfTEstadoCuentas,
			Set<Amortizaciones> amortizacioneses) {
		super();
		this.idOper = idOper;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fmatfTCatPropietario = fmatfTCatPropietario;
		this.fmatfTCatEstatusCartera = fmatfTCatEstatusCartera;
		this.catTiposReneg = catTiposReneg;
		this.numeroContrato = numeroContrato;
		this.poliza = poliza;
		this.referenciaUnica = referenciaUnica;
		this.fechaFirma = fechaFirma;
		this.fechaPago = fechaPago;
		this.fechaActivacion = fechaActivacion;
		this.mensualidad = mensualidad;
		this.comisionCedida = comisionCedida;
		this.fmatfTCatTiposCartera = fmatfTCatTiposCartera;
		this.fmatfTCatControlExpediente = fmatfTCatControlExpediente;
		this.fechaVencimientoPoliza = fechaVencimientoPoliza;
		this.fmatfTCatAseguradoras = fmatfTCatAseguradoras;
		this.identificadorCnbv = identificadorCnbv;
		this.consecutivoCnbv = consecutivoCnbv;
		this.penalizacioneses = penalizacioneses;
		this.seguimientosVehiculos = seguimientosVehiculos;
		this.asientosContableses = asientosContableses;
		this.fmatfTDetFacturas = fmatfTDetFacturas;
		this.detalleCarteras = detalleCarteras;
		this.cambiosStatuses = cambiosStatuses;
		this.relComisionistaOperacioneses = relComisionistaOperacioneses;
		this.fmatfTEstadoCuentas = fmatfTEstadoCuentas;
		this.amortizacioneses = amortizacioneses;
	}

	public Long getIdOper() {
		return this.idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return this.prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public FmatfTCatPropietario getFmatfTCatPropietario() {
		return this.fmatfTCatPropietario;
	}

	public void setFmatfTCatPropietario(FmatfTCatPropietario fmatfTCatPropietario) {
		this.fmatfTCatPropietario = fmatfTCatPropietario;
	}

	public FmatfTCatEstatusCartera getFmatfTCatEstatusCartera() {
		return this.fmatfTCatEstatusCartera;
	}

	public void setFmatfTCatEstatusCartera(FmatfTCatEstatusCartera fmatfTCatEstatusCartera) {
		this.fmatfTCatEstatusCartera = fmatfTCatEstatusCartera;
	}
	
	public CatTiposReneg getCatTiposReneg() {
		return this.catTiposReneg;
	}

	public void setCatTiposReneg(CatTiposReneg catTiposReneg) {
		this.catTiposReneg = catTiposReneg;
	}

	
	public String getNumeroContrato() {
		return this.numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getPoliza() {
		return this.poliza;
	}

	public void setPoliza(String poliza) {
		this.poliza = poliza;
	}

	public String getReferenciaUnica() {
		return this.referenciaUnica;
	}

	public void setReferenciaUnica(String referenciaUnica) {
		this.referenciaUnica = referenciaUnica;
	}

	public Date getFechaFirma() {
		return this.fechaFirma;
	}

	public void setFechaFirma(Date fechaFirma) {
		this.fechaFirma = fechaFirma;
	}

	public Date getFechaPago() {
		return this.fechaPago;
	}

	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}

	public Date getFechaActivacion() {
		return this.fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	public Double getMensualidad() {
		return this.mensualidad;
	}

	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}

	public Double getComisionCedida() {
		if (comisionCedida == null){
			comisionCedida = 0.0;
		}
		return this.comisionCedida;
	}

	public void setComisionCedida(Double comisionCedida) {
		this.comisionCedida = comisionCedida;
	}

	public Set<Penalizaciones> getPenalizacioneses() {
		return this.penalizacioneses;
	}

	public void setPenalizacioneses(Set<Penalizaciones> penalizacioneses) {
		this.penalizacioneses = penalizacioneses;
	}

	public Set<SeguimientosVehiculo> getSeguimientosVehiculos() {
		return this.seguimientosVehiculos;
	}

	public void setSeguimientosVehiculos(Set<SeguimientosVehiculo> seguimientosVehiculos) {
		this.seguimientosVehiculos = seguimientosVehiculos;
	}

	public Set<AsientosContables> getAsientosContableses() {
		return this.asientosContableses;
	}

	public void setAsientosContableses(Set<AsientosContables> asientosContableses) {
		this.asientosContableses = asientosContableses;
	}

	public Set getFmatfTDetFacturas() {
		return this.fmatfTDetFacturas;
	}

	public void setFmatfTDetFacturas(Set fmatfTDetFacturas) {
		this.fmatfTDetFacturas = fmatfTDetFacturas;
	}

	public Set<DetalleCartera> getDetalleCarteras() {
		return this.detalleCarteras;
	}

	public void setDetalleCarteras(Set<DetalleCartera> detalleCarteras) {
		this.detalleCarteras = detalleCarteras;
	}

	public Set<CambiosStatus> getCambiosStatuses() {
		return this.cambiosStatuses;
	}

	public void setCambiosStatuses(Set<CambiosStatus> cambiosStatuses) {
		this.cambiosStatuses = cambiosStatuses;
	}

	public Set<RelComisionistaOperaciones> getRelComisionistaOperacioneses() {
		return this.relComisionistaOperacioneses;
	}

	public void setRelComisionistaOperacioneses(Set<RelComisionistaOperaciones> relComisionistaOperacioneses) {
		this.relComisionistaOperacioneses = relComisionistaOperacioneses;
	}

	public Set<FmatfTEstadoCuenta> getFmatfTEstadoCuentas() {
		return this.fmatfTEstadoCuentas;
	}

	public void setFmatfTEstadoCuentas(Set<FmatfTEstadoCuenta> fmatfTEstadoCuentas) {
		this.fmatfTEstadoCuentas = fmatfTEstadoCuentas;
	}

	public Set<Amortizaciones> getAmortizacioneses() {
		return this.amortizacioneses;
	}

	public void setAmortizacioneses(Set<Amortizaciones> amortizacioneses) {
		this.amortizacioneses = amortizacioneses;
	}

	public FmatfTCatTiposCartera getFmatfTCatTiposCartera() {
		return fmatfTCatTiposCartera;
	}

	public void setFmatfTCatTiposCartera(FmatfTCatTiposCartera fmatfTCatTiposCartera) {
		this.fmatfTCatTiposCartera = fmatfTCatTiposCartera;
	}

	@Override
	public Long getReferencia() {
		return null;
	}

	@Override
	public Long getNumeroRecibo() {
		return null;
	}

	@Override
	public Long getTipoReferencia() {
		return null;
	}

	@Override
	public Long getIdBanco() {
		return null;
	}

	public FmatfTCatControlExpediente getFmatfTCatControlExpediente() {
		return fmatfTCatControlExpediente;
	}

	public void setFmatfTCatControlExpediente(
			FmatfTCatControlExpediente fmatfTCatControlExpediente) {
		this.fmatfTCatControlExpediente = fmatfTCatControlExpediente;
	}

	public Date getFechaVencimientoPoliza() {
		return fechaVencimientoPoliza;
	}

	public void setFechaVencimientoPoliza(Date fechaVencimientoPoliza) {
		this.fechaVencimientoPoliza = fechaVencimientoPoliza;
	}

	public FmatfTCatAseguradoras getFmatfTCatAseguradoras() {
		return fmatfTCatAseguradoras;
	}

	public void setFmatfTCatAseguradoras(FmatfTCatAseguradoras fmatfTCatAseguradoras) {
		this.fmatfTCatAseguradoras = fmatfTCatAseguradoras;
	}

	public String getIdentificadorCnbv() {
		return identificadorCnbv;
	}

	public void setIdentificadorCnbv(String identificadorCnbv) {
		this.identificadorCnbv = identificadorCnbv;
	}

	public Long getConsecutivoCnbv() {
		return consecutivoCnbv;
	}

	public void setConsecutivoCnbv(Long consecutivoCnbv) {
		this.consecutivoCnbv = consecutivoCnbv;
	}

	public FmatfTCatValidaExpediente getFmatfTCatValidaExpediente() {
		return fmatfTCatValidaExpediente;
	}

	public void setFmatfTCatValidaExpediente(
			FmatfTCatValidaExpediente fmatfTCatValidaExpediente) {
		this.fmatfTCatValidaExpediente = fmatfTCatValidaExpediente;
	}

	public Long getFolioCancelacionPoliza() {
		return folioCancelacionPoliza;
	}

	public void setFolioCancelacionPoliza(Long folioCancelacionPoliza) {
		this.folioCancelacionPoliza = folioCancelacionPoliza;
	}


	@Override
	public Long getIdEstatusCartera() {
		return null;
	}

	@Override
	public Long getIdTipoCartera() {
		return null;
	}


	@Override
	public String identificador() {
		return numeroContrato;
	}

	
}