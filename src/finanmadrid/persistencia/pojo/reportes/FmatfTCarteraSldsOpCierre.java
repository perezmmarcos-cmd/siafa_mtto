package finanmadrid.persistencia.pojo.reportes;

import java.util.Date;

import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatEstatusCartera;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * FmatfTCarteraSldsOpCierre entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTCarteraSldsOpCierre implements java.io.Serializable {

	// Fields

	private FmatfTCarteraSldsOpCierreId id;
	private CatPeriodosContables catPeriodosContables;
	private FmatfTCatEstatusCartera fmatfTCatEstatusCartera;
	private Operaciones operaciones;
	private FmatfTCatPropietario fmatfTCatPropietario;
	
	private Long diasAtraso;
	private Long mesesAtraso;
	private Double altaCapital;
	private Double altaComision;
	private Double devengoInteres;
	private Double incrementos;
	private Double cobranzaCapital;
	private Double cobranzaInteres;
	private Double cobranzaComision;
	private Double ventas;
	private Double anulados;
	private Double quebrantos;
	private Double saldoCapital;
	private Double saldoInteres;
	private Double saldoComision;
	private Date fechaCreacion;

	// Constructors

	/** default constructor */
	public FmatfTCarteraSldsOpCierre() {
	}

	/** minimal constructor */
	public FmatfTCarteraSldsOpCierre(FmatfTCarteraSldsOpCierreId id,
			CatPeriodosContables catPeriodosContables,
			FmatfTCatEstatusCartera fmatfTCatEstatusCartera,
			Operaciones operaciones, FmatfTCatPropietario fmatfTCatPropietario,
			Date fechaCreacion) {
		this.id = id;
		this.catPeriodosContables = catPeriodosContables;
		this.fmatfTCatEstatusCartera = fmatfTCatEstatusCartera;
		this.operaciones = operaciones;
		this.fmatfTCatPropietario = fmatfTCatPropietario;
		this.fechaCreacion = fechaCreacion;
	}

	/** full constructor */
	public FmatfTCarteraSldsOpCierre(FmatfTCarteraSldsOpCierreId id,
			CatPeriodosContables catPeriodosContables,
			FmatfTCatEstatusCartera fmatfTCatEstatusCartera,
			Operaciones operaciones, FmatfTCatPropietario fmatfTCatPropietario,
			Double altaCapital, Double altaComision, Double devengoInteres,
			Double incrementos, Double cobranzaCapital, Double cobranzaInteres,
			Double cobranzaComision, Double ventas, Double anulados,
			Double quebrantos, Double saldoCapital, Double saldoInteres,
			Double saldoComision, Date fechaCreacion) {
		this.id = id;
		this.catPeriodosContables = catPeriodosContables;
		this.fmatfTCatEstatusCartera = fmatfTCatEstatusCartera;
		this.operaciones = operaciones;
		this.fmatfTCatPropietario = fmatfTCatPropietario;
		this.altaCapital = altaCapital;
		this.altaComision = altaComision;
		this.devengoInteres = devengoInteres;
		this.incrementos = incrementos;
		this.cobranzaCapital = cobranzaCapital;
		this.cobranzaInteres = cobranzaInteres;
		this.cobranzaComision = cobranzaComision;
		this.ventas = ventas;
		this.anulados = anulados;
		this.quebrantos = quebrantos;
		this.saldoCapital = saldoCapital;
		this.saldoInteres = saldoInteres;
		this.saldoComision = saldoComision;
		this.fechaCreacion = fechaCreacion;
	}

	// Property accessors

	public FmatfTCarteraSldsOpCierreId getId() {
		return this.id;
	}

	public void setId(FmatfTCarteraSldsOpCierreId id) {
		this.id = id;
	}

	public CatPeriodosContables getCatPeriodosContables() {
		return this.catPeriodosContables;
	}

	public void setCatPeriodosContables(
			CatPeriodosContables catPeriodosContables) {
		this.catPeriodosContables = catPeriodosContables;
	}

	public FmatfTCatEstatusCartera getFmatfTCatEstatusCartera() {
		return this.fmatfTCatEstatusCartera;
	}

	public void setFmatfTCatEstatusCartera(
			FmatfTCatEstatusCartera fmatfTCatEstatusCartera) {
		this.fmatfTCatEstatusCartera = fmatfTCatEstatusCartera;
	}

	public Operaciones getOperaciones() {
		return this.operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public FmatfTCatPropietario getFmatfTCatPropietario() {
		return this.fmatfTCatPropietario;
	}

	public void setFmatfTCatPropietario(
			FmatfTCatPropietario fmatfTCatPropietario) {
		this.fmatfTCatPropietario = fmatfTCatPropietario;
	}

	public Long getDiasAtraso() {
		return diasAtraso;
	}

	public void setDiasAtraso(Long diasAtraso) {
		this.diasAtraso = diasAtraso;
	}

	public Long getMesesAtraso() {
		return mesesAtraso;
	}

	public void setMesesAtraso(Long mesesAtraso) {
		this.mesesAtraso = mesesAtraso;
	}

	public Double getAltaCapital() {
		return this.altaCapital;
	}

	public void setAltaCapital(Double altaCapital) {
		this.altaCapital = altaCapital;
	}

	public Double getAltaComision() {
		return this.altaComision;
	}

	public void setAltaComision(Double altaComision) {
		this.altaComision = altaComision;
	}

	public Double getDevengoInteres() {
		return this.devengoInteres;
	}

	public void setDevengoInteres(Double devengoInteres) {
		this.devengoInteres = devengoInteres;
	}

	public Double getIncrementos() {
		return this.incrementos;
	}

	public void setIncrementos(Double incrementos) {
		this.incrementos = incrementos;
	}

	public Double getCobranzaCapital() {
		return this.cobranzaCapital;
	}

	public void setCobranzaCapital(Double cobranzaCapital) {
		this.cobranzaCapital = cobranzaCapital;
	}

	public Double getCobranzaInteres() {
		return this.cobranzaInteres;
	}

	public void setCobranzaInteres(Double cobranzaInteres) {
		this.cobranzaInteres = cobranzaInteres;
	}

	public Double getCobranzaComision() {
		return this.cobranzaComision;
	}

	public void setCobranzaComision(Double cobranzaComision) {
		this.cobranzaComision = cobranzaComision;
	}

	public Double getVentas() {
		return this.ventas;
	}

	public void setVentas(Double ventas) {
		this.ventas = ventas;
	}

	public Double getAnulados() {
		return this.anulados;
	}

	public void setAnulados(Double anulados) {
		this.anulados = anulados;
	}

	public Double getQuebrantos() {
		return this.quebrantos;
	}

	public void setQuebrantos(Double quebrantos) {
		this.quebrantos = quebrantos;
	}

	public Double getSaldoCapital() {
		return this.saldoCapital;
	}

	public void setSaldoCapital(Double saldoCapital) {
		this.saldoCapital = saldoCapital;
	}

	public Double getSaldoInteres() {
		return this.saldoInteres;
	}

	public void setSaldoInteres(Double saldoInteres) {
		this.saldoInteres = saldoInteres;
	}

	public Double getSaldoComision() {
		return this.saldoComision;
	}

	public void setSaldoComision(Double saldoComision) {
		this.saldoComision = saldoComision;
	}

	public Date getFechaCreacion() {
		return this.fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

}